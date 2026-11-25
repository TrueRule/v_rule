package com.vgbhfive.v_rule.common.aop;

import java.lang.annotation.Documented;
import java.lang.annotation.Retention;
import java.lang.annotation.Target;

import static java.lang.annotation.ElementType.METHOD;
import static java.lang.annotation.RetentionPolicy.RUNTIME;

/**
 * @author: vgbhfive
 * @date: 2026/7/20 21:55
 */
@Documented
@Target(METHOD)
@Retention(RUNTIME)
public @interface OperationLog {

    String type() default "N/A";

    boolean missingBody() default false;

}
