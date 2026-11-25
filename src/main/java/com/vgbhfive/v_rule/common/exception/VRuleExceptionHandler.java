package com.vgbhfive.v_rule.common.exception;

import com.vgbhfive.v_rule.dto.ResponseContent;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.http.HttpStatus;
import org.springframework.validation.FieldError;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.ResponseBody;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestControllerAdvice;

/**
 * @Author vgbhfive
 * @Date 2026/1/28 13:19
 */
@RestControllerAdvice
public class VRuleExceptionHandler {

    private static final Logger logger = LoggerFactory.getLogger(VRuleExceptionHandler.class);

    @ExceptionHandler(UnauthorizedException.class)
    @ResponseStatus(HttpStatus.UNAUTHORIZED)
    @ResponseBody
    public ResponseContent handle(UnauthorizedException e) {
        logger.warn("[未授权] {}", e.getMessage());
        return ResponseContent.error(401, e.getMessage());
    }

    @ExceptionHandler(ParamException.class)
    @ResponseStatus(HttpStatus.BAD_REQUEST)
    @ResponseBody
    public ResponseContent handle(ParamException e) {
        logger.warn("[参数异常] {}", e.getMessage());
        return ResponseContent.error(400, e.getMessage());
    }

    @ExceptionHandler(DataBaseException.class)
    @ResponseStatus(HttpStatus.INTERNAL_SERVER_ERROR)
    @ResponseBody
    public ResponseContent handle(DataBaseException e) {
        logger.error("[数据库异常]", e);
        return ResponseContent.error(500, e.getMessage());
    }

    @ExceptionHandler(MethodArgumentNotValidException.class)
    @ResponseStatus(HttpStatus.BAD_REQUEST)
    @ResponseBody
    public ResponseContent handle(MethodArgumentNotValidException e) {
        String msg = e.getBindingResult().getFieldErrors().stream()
                .map(FieldError::getDefaultMessage)
                .filter(m -> m != null && !m.isEmpty())
                .findFirst()
                .orElse("参数校验失败");
        logger.warn("[参数校验失败] {}", msg);
        return ResponseContent.error(400, msg);
    }

    @ExceptionHandler(value = Exception.class)
    @ResponseStatus(HttpStatus.INTERNAL_SERVER_ERROR)
    @ResponseBody
    public ResponseContent handle(Exception e) {
        logger.error("[系统异常]", e);
        return ResponseContent.error(500, "系统异常");
    }

}
