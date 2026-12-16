package com.example.demo;

import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;
import org.springframework.dao.DuplicateKeyException;

@RestControllerAdvice
public class GlobalExceptionHandler {
    @ExceptionHandler(DuplicateKeyException.class)
    public Result<Object> handlerDuplicatekey(DuplicateKeyException e){
        return Result.error("名字已经存在");
    }

    @ExceptionHandler(Exception.class)
    public Result<Object> handlerException(Exception e){
        return Result.error("服务器出错"+e.getMessage());
    }

    @ExceptionHandler(BusinessException.class)
    public Result<Object> handleBusiness(BusinessException e){
        return Result.error(e.getMessage());
    }
}
