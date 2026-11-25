package com.vgbhfive.v_rule.common.aop;

import com.google.gson.Gson;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.vgbhfive.v_rule.common.constants.Constant;
import com.vgbhfive.v_rule.common.utils.RequestHolder;
import com.vgbhfive.v_rule.dto.user.UserInfo;
import com.vgbhfive.v_rule.entity.OperationLogEntity;
import com.vgbhfive.v_rule.service.OperationLogService;
import org.aspectj.lang.ProceedingJoinPoint;
import org.aspectj.lang.annotation.Around;
import org.aspectj.lang.annotation.Aspect;
import org.aspectj.lang.annotation.Pointcut;
import org.aspectj.lang.reflect.MethodSignature;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.core.annotation.Order;
import org.springframework.stereotype.Component;

import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.Map;
import java.util.Objects;
import java.util.Set;

/**
 * @author: vgbhfive
 * @date: 2026/7/20 21:56
 */
@Aspect
@Component
@Order(4)
public class OperationLogAspect {

    @Autowired
    private OperationLogService operationLogService;
    @Autowired
    private Gson gson;

    private static final Logger logger = LoggerFactory.getLogger(OperationLogAspect.class);

    /**
     * 落库前需要脱敏的字段名，避免明文密钥/密码进入操作日志
     */
    private static final Set<String> SENSITIVE_FIELDS = Set.of(
            "keyValue", "key_value", "password", "oldPassword", "newPassword", "newDupPassword", "salt");

    @Pointcut("@annotation(com.vgbhfive.v_rule.common.aop.OperationLog)")
    public void pointCut() {}

    @Around("pointCut()")
    public Object around(ProceedingJoinPoint point) throws Throwable {
        long start = System.currentTimeMillis();
        MethodSignature signature = (MethodSignature) point.getSignature();
        Method method = signature.getMethod();
        OperationLog operationLog = method.getAnnotation(OperationLog.class);

        Object obj = null;
        Throwable error = null;
        try {
            obj = point.proceed();
            return obj;
        } catch (Throwable t) {
            error = t;
            throw t;
        } finally {
            // 目标方法成功或抛异常都记录操作日志，失败操作也可追溯
            if (Objects.nonNull(operationLog)) {
                try {
                    processOutPutObj(point.getArgs(), obj, start, operationLog.type(),
                            operationLog.missingBody(), error);
                } catch (Exception e) {
                    logger.error("[操作日志记录失败]", e);
                }
            }
        }
    }


    /**
     * 处理返回对象，可以加一些额外需要处理的逻辑
     * @param args 函数入参列表
     * @param obj 函数返回的对象
     * @param start 函数开始执行的时间
     * @param error 目标方法抛出的异常（成功时为 null）
     */
    private void processOutPutObj(Object[] args, Object obj, long start, String type, boolean missingBody, Throwable error) {
        UserInfo userInfo = currentUser();
        OperationLogEntity entity = new OperationLogEntity();
        entity.setType(type);
        entity.setRequest(missingBody ? "" : gson.toJson(maskSensitive(args)));
        entity.setResponse(error == null
                ? gson.toJson(obj)
                : "异常: " + (error.getMessage() == null ? error.getClass().getSimpleName() : error.getMessage()));
        entity.setCost((System.currentTimeMillis() - start));
        entity.setOperatorId(userInfo == null || userInfo.getId() == null ? 0 : userInfo.getId());
        entity.setOperatorName(userInfo == null ? "system" : userInfo.getName());
        operationLogService.insertLog(entity);
    }

    private UserInfo currentUser() {
        Map<String, Object> context = RequestHolder.get();
        if (context == null) {
            return null;
        }
        Object userInfo = context.get(Constant.USER_INFO);
        return userInfo instanceof UserInfo ? (UserInfo) userInfo : null;
    }

    /**
     * 递归脱敏：将入参中命中敏感字段名的值替换为 ***，避免明文密钥/密码落库
     */
    private Object maskSensitive(Object[] args) {
        if (args == null) {
            return null;
        }
        JsonElement tree = gson.toJsonTree(args);
        maskTree(tree);
        return tree;
    }

    private void maskTree(JsonElement element) {
        if (element == null || element.isJsonNull()) {
            return;
        }
        if (element.isJsonObject()) {
            JsonObject obj = element.getAsJsonObject();
            for (String key : new ArrayList<>(obj.keySet())) {
                if (SENSITIVE_FIELDS.contains(key)) {
                    obj.addProperty(key, "***");
                } else {
                    maskTree(obj.get(key));
                }
            }
        } else if (element.isJsonArray()) {
            for (JsonElement item : element.getAsJsonArray()) {
                maskTree(item);
            }
        }
    }

}
