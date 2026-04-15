package com.vgbhfive.v_rule.service.impl;

import com.baomidou.mybatisplus.core.conditions.update.UpdateWrapper;
import com.vgbhfive.v_rule.common.constants.Constant;
import com.vgbhfive.v_rule.common.enums.ProductType;
import com.vgbhfive.v_rule.common.exception.DataBaseException;
import com.vgbhfive.v_rule.common.utils.NoGenerateUtil;
import com.vgbhfive.v_rule.common.utils.RequestHolder;
import com.vgbhfive.v_rule.dto.PageResponse;
import com.vgbhfive.v_rule.dto.ResponseContent;
import com.vgbhfive.v_rule.dto.deploy.SceneStruct;
import com.vgbhfive.v_rule.dto.product.ProductDynamicLimitListDto;
import com.vgbhfive.v_rule.dto.product.ProductQueryParam;
import com.vgbhfive.v_rule.entity.ProductDynamicLimitEntity;
import com.vgbhfive.v_rule.entity.ProductEntity;
import com.vgbhfive.v_rule.mapper.ProductDynamicLimitMapper;
import com.vgbhfive.v_rule.mapper.ProductMapper;
import com.vgbhfive.v_rule.service.ProductDynamicLimitService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import javax.annotation.Resource;
import java.util.*;

/**
 * @Author vgbhfive
 * @Date 2026/3/31 17:39
 */
@Service
public class ProductDynamicLimitServiceImpl implements ProductDynamicLimitService {

    @Autowired
    private ProductMapper productMapper;
    @Autowired
    private ProductDynamicLimitMapper productDynamicLimitMapper;
    @Resource
    private NoGenerateUtil noGenerateUtil;

    @Override
    public ResponseContent queryList(ProductQueryParam param) {
        List<String> lineList = (List<String>) RequestHolder.get().get(Constant.LINE_PERMISSION_SET);
        param.setLineNoList(lineList);
        int start = (param.getCurrPage() - 1) * param.getLimit();
        int limit = param.getLimit();

        List<ProductDynamicLimitListDto> productDynamicLimitListDtoList = Objects.isNull(lineList) || !lineList.isEmpty() ?
                productDynamicLimitMapper.queryList(param, start, limit) : new ArrayList<>();
        int totalCount = Objects.isNull(lineList) || !lineList.isEmpty() ?
                productDynamicLimitMapper.queryTotalCount(param) : 0;

        int totalPage = (totalCount - 1) / limit + 1;
        PageResponse<ProductDynamicLimitListDto> result = new PageResponse<>(param.getCurrPage(), limit, totalCount, totalPage, productDynamicLimitListDtoList);
        return ResponseContent.success(result);
    }

    @Override
    public ResponseContent create(ProductDynamicLimitEntity productDynamicLimitEntity, boolean isUpdate) {
        Date now = new Date();
        if (isUpdate) {
            productDynamicLimitEntity.setVersion(productDynamicLimitEntity.getVersion() + 1);
        } else {
            productDynamicLimitEntity.setProductNo(noGenerateUtil.generateNo(Constant.NO_DED));
            productDynamicLimitEntity.setVersion(1);
            productDynamicLimitEntity.setCreateAt(now);
        }
        productDynamicLimitEntity.setId(null);
        productDynamicLimitEntity.setIsDelete(0);
        productDynamicLimitEntity.setUpdateAt(now);
        int insertDynamicLimit = productDynamicLimitMapper.insert(productDynamicLimitEntity);
        if (insertDynamicLimit < 1) {
            throw new DataBaseException("新增动态额度产品失败");
        }
        ProductEntity productEntity = buildProductEntity(productDynamicLimitEntity);
        int insert = productMapper.insert(productEntity);
        if (insert < 1) {
            throw new DataBaseException("新增动态额度产品失败");
        }
        return ResponseContent.success(String.format("%s动态额度产品成功", isUpdate ? "修改" : "新增"));
    }

    @Override
    public ResponseContent update(ProductDynamicLimitEntity productDynamicLimitEntity) {
        ProductEntity oldProductEntity = new ProductEntity();
        oldProductEntity.setId(productDynamicLimitEntity.getId());
        oldProductEntity.setIsDelete(1);
        int update = productMapper.update(oldProductEntity,
                new UpdateWrapper<ProductEntity>().eq("id", productDynamicLimitEntity.getId()).eq("is_delete", 0));
        if (update < 1) {
            throw new DataBaseException("修改动态额度产品失败");
        }
        ProductDynamicLimitEntity oldProductDynamicLimitEntity = new ProductDynamicLimitEntity();
        oldProductDynamicLimitEntity.setProductNo(productDynamicLimitEntity.getProductNo());
        oldProductDynamicLimitEntity.setIsDelete(1);
        int updateLimit = productDynamicLimitMapper.update(oldProductDynamicLimitEntity,
                new UpdateWrapper<ProductDynamicLimitEntity>().eq("product_no", productDynamicLimitEntity.getProductNo()).eq("is_delete", 0));
        if (updateLimit < 1) {
            throw new DataBaseException("修改动态额度产品失败");
        }
        return this.create(productDynamicLimitEntity, true);
    }

    private ProductEntity buildProductEntity(ProductDynamicLimitEntity productDynamicLimitEntity) {
        ProductEntity entity = new ProductEntity();
        entity.setId(null);
        entity.setLineNo(productDynamicLimitEntity.getLineNo());
        entity.setProductName(productDynamicLimitEntity.getProductName());
        entity.setProductNo(productDynamicLimitEntity.getProductNo());
        entity.setType(ProductType.DYNAMIC_LIMIT.getType());
        entity.setRemark(productDynamicLimitEntity.getRemark());
        entity.setVersion(productDynamicLimitEntity.getVersion());
        entity.setIsValid(productDynamicLimitEntity.getIsValid());
        entity.setIsDelete(0);
        entity.setCreateAt(productDynamicLimitEntity.getCreateAt());
        entity.setUpdateAt(new Date());
        return entity;
    }

    /**
     * TODO 动态额度产品
     * @param productNos
     * @return
     */
    @Override
    public List<SceneStruct.DynamicProductLimit> queryDynamicLimitByProductNos(Set<String> productNos) {
        return Collections.emptyList();
    }

}
