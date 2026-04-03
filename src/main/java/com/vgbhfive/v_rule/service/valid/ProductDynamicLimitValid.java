package com.vgbhfive.v_rule.service.valid;

import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.vgbhfive.v_rule.common.aop.Valid;
import com.vgbhfive.v_rule.common.enums.ElementTypes;
import com.vgbhfive.v_rule.common.exception.ParamException;
import com.vgbhfive.v_rule.entity.ProductDynamicLimitEntity;
import com.vgbhfive.v_rule.entity.ProductEntity;
import com.vgbhfive.v_rule.mapper.ProductMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Objects;

/**
 * @Author vgbhfive
 * @Date 2026/3/31 17:36
 */
@Service
@Valid(type = ElementTypes.PRODUCT_DYNAMIC_LIMIT)
public class ProductDynamicLimitValid implements ValidService<ProductDynamicLimitEntity> {

    @Autowired
    private ProductMapper productMapper;

    @Override
    public void checkParams(ProductDynamicLimitEntity productDynamicLimitEntity, boolean isUpdate) {
        List<ProductEntity> objectList = productMapper.selectList(new QueryWrapper<ProductEntity>()
                .eq("product_name", productDynamicLimitEntity.getProductName()).eq("line_no", productDynamicLimitEntity.getLineNo()).eq("is_delete", 0));
        if (isUpdate) {
            for (ProductEntity entity : objectList) {
                if (!productDynamicLimitEntity.getId().equals(entity.getId())) {
                    throw new ParamException("同一业务线下不允许名称相同:" + productDynamicLimitEntity.getProductName());
                }
            }
        } else {
            // 新增
            if (Objects.nonNull(objectList) && !objectList.isEmpty()) {
                throw new ParamException("同一业务线下不允许名称相同:" + productDynamicLimitEntity.getProductName());
            }
        }
    }

}
