package com.vgbhfive.v_rule.service.impl;

import com.baomidou.mybatisplus.core.conditions.update.UpdateWrapper;
import com.vgbhfive.v_rule.common.constants.Constant;
import com.vgbhfive.v_rule.common.enums.ProductType;
import com.vgbhfive.v_rule.common.exception.DataBaseException;
import com.vgbhfive.v_rule.common.exception.ParamException;
import com.vgbhfive.v_rule.common.utils.CompareUtil;
import com.vgbhfive.v_rule.common.utils.NoGenerateUtil;
import com.vgbhfive.v_rule.common.utils.RequestHolder;
import com.vgbhfive.v_rule.dto.PageResponse;
import com.vgbhfive.v_rule.dto.ResponseContent;
import com.vgbhfive.v_rule.dto.deploy.DetailCompareResult;
import com.vgbhfive.v_rule.dto.deploy.SceneStruct;
import com.vgbhfive.v_rule.dto.deploy.VersionDiffDetail;
import com.vgbhfive.v_rule.dto.product.ProductInterestListDto;
import com.vgbhfive.v_rule.dto.product.ProductQueryParam;
import com.vgbhfive.v_rule.entity.ProductEntity;
import com.vgbhfive.v_rule.entity.ProductInterestEntity;
import com.vgbhfive.v_rule.mapper.ProductInterestMapper;
import com.vgbhfive.v_rule.mapper.ProductMapper;
import com.vgbhfive.v_rule.service.ProductInterestService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import jakarta.annotation.Resource;
import java.util.*;

/**
 * @projectName: v_rule
 * @author: vgbhfive
 * @date: 2025/11/27 23:06
 */
@Service
public class ProductInterestServiceImpl implements ProductInterestService {

    @Autowired
    private ProductMapper productMapper;
    @Autowired
    private ProductInterestMapper productInterestMapper;
    @Resource
    private NoGenerateUtil noGenerateUtil;

    @Override
    public ResponseContent queryList(ProductQueryParam param) {
        List<String> lineList = (List<String>) RequestHolder.get().get(Constant.LINE_PERMISSION_SET);
        param.setLineNoList(lineList);
        int start = (param.getCurrPage() - 1) * param.getLimit();
        int limit = param.getLimit();

        List<ProductInterestListDto> productInterestListDtoList = Objects.isNull(lineList) || !lineList.isEmpty() ?
                productInterestMapper.queryList(param, start, limit) : new ArrayList<>();
        int totalCount = Objects.isNull(lineList) || !lineList.isEmpty() ?
                productInterestMapper.queryTotalCount(param) : 0;

        int totalPage = totalCount == 0 ? 0 : (totalCount - 1) / limit + 1;
        PageResponse<ProductInterestListDto> result = new PageResponse<>(param.getCurrPage(), limit, totalCount, totalPage, productInterestListDtoList);
        return ResponseContent.success(result);
    }

    @Override
    @Transactional(rollbackFor = Exception.class)
    public ResponseContent create(ProductInterestEntity productInterestEntity, boolean isUpdate) {
        if (isUpdate) {
            productInterestEntity.setVersion(productInterestEntity.getVersion() + 1);
        } else {
            productInterestEntity.setProductNo(noGenerateUtil.generateNo(Constant.NO_LL));
            productInterestEntity.setVersion(1);
        }
        productInterestEntity.setId(null);
        productInterestEntity.setIsDelete(0);
        Integer insertInterest = productInterestMapper.insert(productInterestEntity);
        if (insertInterest < 1) {
            throw new DataBaseException("创建利率产品失败");
        }
        ProductEntity productEntity = buildProductEntity(productInterestEntity);
        Integer insert = productMapper.insert(productEntity);
        if (insert < 1) {
            throw new DataBaseException("创建利率产品失败");
        }
        return ResponseContent.success(String.format("%s利率产品成功", isUpdate ? "修改" : "新增"));
    }

    private ProductEntity buildProductEntity(ProductInterestEntity productInterestEntity) {
        ProductEntity productEntity = new ProductEntity();
        productEntity.setId(null);
        productEntity.setLineNo(productInterestEntity.getLineNo());
        productEntity.setProductName(productInterestEntity.getProductName());
        productEntity.setProductNo(productInterestEntity.getProductNo());
        productEntity.setType(ProductType.INTEREST.getType());
        productEntity.setRemark(productInterestEntity.getRemark());
        productEntity.setVersion(productInterestEntity.getVersion());
        productEntity.setIsValid(productInterestEntity.getIsValid());
        productEntity.setIsDelete(0);
        return productEntity;
    }

    @Override
    @Transactional(rollbackFor = Exception.class)
    public ResponseContent update(ProductInterestEntity productInterestEntity) {
        if (Objects.isNull(productInterestEntity.getVersion())) {
            throw new ParamException("版本号不能为空");
        }
        ProductEntity current = productMapper.selectById(productInterestEntity.getId());
        if (current == null || !Integer.valueOf(0).equals(current.getIsDelete())) {
            throw new DataBaseException("更新利率产品失败");
        }
        if (!Objects.equals(current.getVersion(), productInterestEntity.getVersion())) {
            throw new ParamException("数据已被修改，请刷新后重试");
        }
        ProductEntity oldProductEntity = new ProductEntity();
        oldProductEntity.setIsDelete(1);
        Integer update = productMapper.update(oldProductEntity,
                new UpdateWrapper<ProductEntity>().eq("id", productInterestEntity.getId()).eq("is_delete", 0));
        ProductInterestEntity oldProductInterestEntity = new ProductInterestEntity();
        oldProductInterestEntity.setIsDelete(1);
        Integer updateInterest = productInterestMapper.update(oldProductInterestEntity,
                new UpdateWrapper<ProductInterestEntity>().eq("product_no", productInterestEntity.getProductNo()).eq("is_delete", 0));
        if (update < 1 || updateInterest < 1) {
            throw new DataBaseException("更新利率产品失败");
        }
        return this.create(productInterestEntity, true);
    }

    @Override
    public List<SceneStruct.ProductInterest> queryInterestByProductNos(Set<String> productNos) {
        if (productNos.isEmpty()) {
            return new ArrayList<>();
        }
        return productInterestMapper.queryInterestByProductNos(productNos);
    }

    @Override
    public List<VersionDiffDetail> queryDeployDiff(List<SceneStruct.ProductInterest> productInterestList, List<SceneStruct.ProductInterest> lastProductInterestList) throws Exception {
        List<VersionDiffDetail> versionDiffDetailList = new ArrayList<>();
        Map<String, SceneStruct.ProductInterest> lastProductInterestMap = new HashMap<>();
        lastProductInterestList.forEach(lastProductInterest -> lastProductInterestMap.put(lastProductInterest.getNo(), lastProductInterest));

        List<String> ignoreList = new ArrayList<>();
        ignoreList.add("version");
        for (SceneStruct.ProductInterest productInterest : productInterestList) {
            List<DetailCompareResult> detailCompareResultList;
            if (lastProductInterestMap.containsKey(productInterest.getNo())) {
                SceneStruct.ProductInterest lastProductInterest = lastProductInterestMap.get(productInterest.getNo());
                detailCompareResultList = CompareUtil.compare(lastProductInterest, productInterest, ignoreList);
                lastProductInterestList.remove(lastProductInterest);
            } else {
                detailCompareResultList = CompareUtil.compare(null, productInterest, null);
            }
            if (!detailCompareResultList.isEmpty()) {
                versionDiffDetailList.add(new VersionDiffDetail(productInterest.getNo(), productInterest.getName(), detailCompareResultList));
            }
        }

        for (SceneStruct.ProductInterest lastProductInterest : lastProductInterestList) {
            List<DetailCompareResult> detailCompareResultList = CompareUtil.compare(lastProductInterest, null, null);
            versionDiffDetailList.add(new VersionDiffDetail(lastProductInterest.getNo(), lastProductInterest.getName(), detailCompareResultList));
        }
        return versionDiffDetailList;
    }

}
