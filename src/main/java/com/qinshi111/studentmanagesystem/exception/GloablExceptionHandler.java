package com.qinshi111.studentmanagesystem.exception;

import com.qinshi111.studentmanagesystem.utils.Result;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

@RestControllerAdvice
public class GloablExceptionHandler {
    @ExceptionHandler(value = Exception.class)
    public Result exceptionHandler(Exception e){
        return Result.fail("发生异常"+e.getMessage());
    }
}
