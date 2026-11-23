package com.vgbhfive.v_rule.service.impl;

import com.baomidou.mybatisplus.core.conditions.update.UpdateWrapper;
import com.vgbhfive.v_rule.common.constants.Constant;
import com.vgbhfive.v_rule.common.enums.ProductType;
import com.vgbhfive.v_rule.common.exception.DataBaseException;
import com.vgbhfive.v_rule.common.utils.CompareUtil;
import com.vgbhfive.v_rule.common.utils.NoGenerateUtil;
import com.vgbhfive.v_rule.common.utils.RequestHolder;
import com.vgbhfive.v_rule.dto.PageResponse;
import com.vgbhfive.v_rule.dto.ResponseContent;
import com.vgbhfive.v_rule.dto.deploy.DetailCompareResult;
import com.vgbhfive.v_rule.dto.deploy.SceneStruct;
import com.vgbhfive.v_rule.dto.deploy.VersionDiffDetail;
import com.vgbhfive.v_rule.dto.product.ProductDynamicPeriodListDto;
import com.vgbhfive.v_rule.dto.product.ProductQueryParam;
import com.vgbhfive.v_rule.entity.ProductDynamicPeriodEntity;
import com.vgbhfive.v_rule.entity.ProductEntity;
import com.vgbhfive.v_rule.mapper.ProductDynamicPeriodMapper;
import com.vgbhfive.v_rule.mapper.ProductMapper;
import com.vgbhfive.v_rule.service.ProductDynamicPeriodService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import jakarta.annotation.Resource;
import java.util.*;

/**
 * @Author vgbhfive
 * @Date 2026/3/31 20:10
 */
@Service
public class ProductDynamicPeriodServiceImpl implements ProductDynamicPeriodService {

    @Autowired
    private ProductMapper productMapper;
    @Autowired
    private ProductDynamicPeriodMapper productDynamicPeriodMapper;
    @Resource
    private NoGenerateUtil noGenerateUtil;

    @Override
    public ResponseContent queryList(ProductQueryParam param) {
        List<String> lineList = (List<String>) RequestHolder.get().get(Constant.LINE_PERMISSION_SET);
        param.setLineNoList(lineList);
        int start = (param.getCurrPage() - 1) * param.getLimit();
        int limit = param.getLimit();

        List<ProductDynamicPeriodListDto> productDynamicPeriodListDtoList = Objects.isNull(lineList) || !lineList.isEmpty() ?
                productDynamicPeriodMapper.queryList(param, start, limit) : new ArrayList<>();
        int totalCount = Objects.isNull(lineList) || !lineList.isEmpty() ?
                productDynamicPeriodMapper.queryTotalCount(param) : 0;

        int totalPage = (totalCount - 1) / limit + 1;
        PageResponse<ProductDynamicPeriodListDto> result = new PageResponse<>(param.getCurrPage(), limit, totalCount, totalPage, productDynamicPeriodListDtoList);
        return ResponseContent.success(result);
    }

    @Override
    public ResponseContent create(ProductDynamicPeriodEntity productDynamicPeriodEntity, boolean isUpdate) {
        Date now = new Date();
        if (isUpdate) {
            productDynamicPeriodEntity.setVersion(productDynamicPeriodEntity.getVersion() + 1);
        } else {
            productDynamicPeriodEntity.setProductNo(noGenerateUtil.generateNo(Constant.NO_DZQ));
            productDynamicPeriodEntity.setVersion(1);
            productDynamicPeriodEntity.setCreateAt(now);
        }
        productDynamicPeriodEntity.setId(null);
        productDynamicPeriodEntity.setIsDelete(0);
        productDynamicPeriodEntity.setUpdateAt(now);
        int insertDynamicLimit = productDynamicPeriodMapper.insert(productDynamicPeriodEntity);
        if (insertDynamicLimit < 1) {
            throw new DataBaseException("新增动态账期产品失败");
        }
        ProductEntity productEntity = buildProductEntity(productDynamicPeriodEntity);
        int insert = productMapper.insert(productEntity);
        if (insert < 1) {
            throw new DataBaseException("新增动态账期产品失败");
        }
        return ResponseContent.success(String.format("%s动态账期产品成功", isUpdate ? "修改" : "新增"));
    }

    @Override
    public ResponseContent update(ProductDynamicPeriodEntity productDynamicPeriodEntity) {
        ProductEntity oldProductEntity = new ProductEntity();
        oldProductEntity.setId(productDynamicPeriodEntity.getId());
        oldProductEntity.setIsDelete(1);
        int update = productMapper.update(oldProductEntity,
                new UpdateWrapper<ProductEntity>().eq("id", productDynamicPeriodEntity.getId()).eq("is_delete", 0));
        if (update < 1) {
            throw new DataBaseException("修改动态账期产品失败");
        }
        ProductDynamicPeriodEntity oldProductDynamicPeriodEntity = new ProductDynamicPeriodEntity();
        oldProductDynamicPeriodEntity.setProductNo(productDynamicPeriodEntity.getProductNo());
        oldProductDynamicPeriodEntity.setIsDelete(1);
        int updateLimit = productDynamicPeriodMapper.update(oldProductDynamicPeriodEntity,
                new UpdateWrapper<ProductDynamicPeriodEntity>().eq("product_no", productDynamicPeriodEntity.getProductNo()).eq("is_delete", 0));
        if (updateLimit < 1) {
            throw new DataBaseException("修改动态账期产品失败");
        }
        return this.create(productDynamicPeriodEntity, true);
    }

    private ProductEntity buildProductEntity(ProductDynamicPeriodEntity productDynamicPeriodEntity) {
        ProductEntity entity = new ProductEntity();
        entity.setId(null);
        entity.setLineNo(productDynamicPeriodEntity.getLineNo());
        entity.setProductName(productDynamicPeriodEntity.getProductName());
        entity.setProductNo(productDynamicPeriodEntity.getProductNo());
        entity.setType(ProductType.DYNAMIC_PERIOD.getType());
        entity.setRemark(productDynamicPeriodEntity.getRemark());
        entity.setVersion(productDynamicPeriodEntity.getVersion());
        entity.setIsValid(productDynamicPeriodEntity.getIsValid());
        entity.setIsDelete(0);
        entity.setCreateAt(productDynamicPeriodEntity.getCreateAt());
        entity.setUpdateAt(new Date());
        return entity;
    }

    @Override
    public List<SceneStruct.ProductDynamicPeriod> queryDynamicPeriodByProductNos(Set<String> productNos) {
        if (productNos.isEmpty()) {
            return new ArrayList<>();
        }
        return productDynamicPeriodMapper.queryDynamicPeriodByProductNos(productNos);
    }

    @Override
    public List<VersionDiffDetail> queryDeployDiff(List<SceneStruct.ProductDynamicPeriod> productDynamicPeriodList, List<SceneStruct.ProductDynamicPeriod> lastProductDynamicPeriodList) throws Exception {
        List<VersionDiffDetail> versionDiffDetailList = new ArrayList<>();
        Map<String, SceneStruct.ProductDynamicPeriod> lastProductDynamicPeriodMap = new HashMap<>();
        lastProductDynamicPeriodList.forEach(dynamicProductPeriod -> lastProductDynamicPeriodMap.put(dynamicProductPeriod.getNo(), dynamicProductPeriod));

        List<String> ignoreList = new ArrayList<>();
        ignoreList.add("version");
        for (SceneStruct.ProductDynamicPeriod productDynamicPeriod : productDynamicPeriodList) {
            List<DetailCompareResult> detailCompareResultList;
            if (lastProductDynamicPeriodMap.containsKey(productDynamicPeriod.getNo())) {
                SceneStruct.ProductDynamicPeriod lastProductDynamicPeriod = lastProductDynamicPeriodMap.get(productDynamicPeriod.getNo());
                detailCompareResultList = CompareUtil.compare(lastProductDynamicPeriod, productDynamicPeriod, ignoreList);
                lastProductDynamicPeriodList.remove(lastProductDynamicPeriod);
            } else {
                detailCompareResultList = CompareUtil.compare(null, productDynamicPeriod, null);
            }
            if (!detailCompareResultList.isEmpty()) {
                versionDiffDetailList.add(new VersionDiffDetail(productDynamicPeriod.getNo(), productDynamicPeriod.getName(), detailCompareResultList));
            }
        }

        for (SceneStruct.ProductDynamicPeriod lastProductDynamicPeriod : lastProductDynamicPeriodList) {
            List<DetailCompareResult> detailCompareResultList = CompareUtil.compare(lastProductDynamicPeriod, null, null);
            versionDiffDetailList.add(new VersionDiffDetail(lastProductDynamicPeriod.getNo(), lastProductDynamicPeriod.getName(), detailCompareResultList));
        }
        return versionDiffDetailList;
    }

}
