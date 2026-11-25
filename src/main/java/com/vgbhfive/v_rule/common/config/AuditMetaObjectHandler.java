package com.vgbhfive.v_rule.common.config;

import com.baomidou.mybatisplus.core.handlers.MetaObjectHandler;
import com.vgbhfive.v_rule.common.constants.Constant;
import com.vgbhfive.v_rule.common.utils.RequestHolder;
import com.vgbhfive.v_rule.dto.user.UserInfo;
import com.vgbhfive.v_rule.entity.BaseEntity;
import org.apache.ibatis.reflection.MetaObject;
import org.springframework.stereotype.Component;

import java.util.Date;
import java.util.Map;

/**
 * 审计字段自动填充
 *
 * @author vgbhfive
 */
@Component
public class AuditMetaObjectHandler implements MetaObjectHandler {

    private static final Integer SYSTEM_USER_ID = 0;

    private static final String SYSTEM_USER_NAME = "system";

    @Override
    public void insertFill(MetaObject metaObject) {
        Object entity = metaObject.getOriginalObject();
        if (entity instanceof BaseEntity) {
            fillInsert((BaseEntity) entity);
        }
    }

    @Override
    public void updateFill(MetaObject metaObject) {
        Object entity = metaObject.getOriginalObject();
        if (entity instanceof BaseEntity) {
            fillUpdate((BaseEntity) entity);
        }
    }

    /**
     * 填充创建及更新审计字段，同时供批量插入使用。
     */
    public void fillInsert(BaseEntity entity) {
        UserInfo userInfo = getCurrentUser();
        Date now = new Date();
        entity.setCreateById(getOperatorId(userInfo));
        entity.setCreateBy(getOperatorName(userInfo));
        entity.setCreateAt(now);
        entity.setUpdateById(getOperatorId(userInfo));
        entity.setUpdateBy(getOperatorName(userInfo));
        entity.setUpdateAt(now);
    }

    /**
     * 填充更新审计字段，创建字段保持不变。
     */
    public void fillUpdate(BaseEntity entity) {
        UserInfo userInfo = getCurrentUser();
        entity.setUpdateById(getOperatorId(userInfo));
        entity.setUpdateBy(getOperatorName(userInfo));
        entity.setUpdateAt(new Date());
    }

    private UserInfo getCurrentUser() {
        Map<String, Object> context = RequestHolder.get();
        if (context == null) {
            return null;
        }
        Object userInfo = context.get(Constant.USER_INFO);
        return userInfo instanceof UserInfo ? (UserInfo) userInfo : null;
    }

    private Integer getOperatorId(UserInfo userInfo) {
        return userInfo == null || userInfo.getId() == null ? SYSTEM_USER_ID : userInfo.getId();
    }

    private String getOperatorName(UserInfo userInfo) {
        return userInfo == null || userInfo.getName() == null || userInfo.getName().isEmpty()
                ? SYSTEM_USER_NAME : userInfo.getName();
    }

}
