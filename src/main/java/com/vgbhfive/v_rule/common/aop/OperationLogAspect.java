package com.vgbhfive.v_rule.common.aop;

import com.google.gson.Gson;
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
import java.util.Date;
import java.util.Objects;

/**
 * @author: vgbhfive
 * @date: 2026/7/20 21:56
 */
@Aspect
@Component
@Order(3)
public class OperationLogAspect {

    @Autowired
    private OperationLogService operationLogService;
    @Autowired
    private Gson gson;

    private static final Logger logger = LoggerFactory.getLogger(OperationLogAspect.class);

    @Pointcut("@annotation(com.vgbhfive.v_rule.common.aop.OperationLog)")
    public void pointCut() {}

    @Around("pointCut()")
    public Object around(ProceedingJoinPoint point) throws Throwable {
        long start = System.currentTimeMillis();
        //调用执行目标方法
        Object obj = point.proceed();

        MethodSignature signature = (MethodSignature) point.getSignature();
        Method method = signature.getMethod();
        OperationLog operationLog = method.getAnnotation(OperationLog.class);
        if (Objects.nonNull(operationLog)) {
            // 目标方法执行后的逻辑
            processOutPutObj(point.getArgs(), obj, start, operationLog.type());
        }
        return obj;
    }


    /**
     * 处理返回对象，可以加一些额外需要处理的逻辑
     * @param obj 函数返回的对象
     * @param start 函数开始执行的时间
     */
    private void processOutPutObj(Object[] args, Object obj, long start, String type) {
        UserInfo userInfo = (UserInfo) RequestHolder.get().get(Constant.USER_INFO);
        OperationLogEntity entity = new OperationLogEntity();
        entity.setType(type);
        entity.setRequest(gson.toJson(args));
        entity.setResponse(gson.toJson(obj));
        entity.setCost((System.currentTimeMillis() - start));
        entity.setOperatorId(userInfo.getId());
        entity.setOperatorName(userInfo.getName());
        entity.setCreateAt(new Date());
        operationLogService.insertLog(entity);
    }

}
