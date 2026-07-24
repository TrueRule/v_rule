package com.vgbhfive.v_rule.common.aop;

import org.aspectj.lang.ProceedingJoinPoint;
import org.aspectj.lang.annotation.Around;
import org.aspectj.lang.annotation.Aspect;
import org.aspectj.lang.annotation.Pointcut;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.core.annotation.Order;
import org.springframework.stereotype.Component;

import java.util.Map;

/**
 * @projectName: v_rule
 * @author: vgbhfive
 * @date: 2025/11/23 22:56
 */
@Aspect
@Component
@Order(1)
public class LogAspect {

    private static final Logger logger = LoggerFactory.getLogger(LogAspect.class);

    @Pointcut("@annotation(com.vgbhfive.v_rule.common.aop.Log)")
    public void pointCut() {}

    @Around("pointCut()")
    public Object around(ProceedingJoinPoint point) throws Throwable {
        processInputArg(point.getArgs());
        //调用执行目标方法
        return point.proceed();
    }

    /**
     * 处理输入参数
     * @param args 入参列表
     */
    private void processInputArg(Object[] args) {
        for (Object arg : args) {
            if (arg instanceof Map) {
                Map paramVO = (Map) arg;
                logger.info("input params = {}", paramVO.toString());
            } else if (arg instanceof String) {
                logger.info("input params = {}", arg);
            } else {
                logger.info("input params = {}", arg);
            }
        }
    }

}
