package org.talis.exception;

import lombok.extern.slf4j.Slf4j;
import org.springframework.dao.DuplicateKeyException;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;
import org.talis.pojo.Result;

import java.util.Arrays;

@RestControllerAdvice
@Slf4j
public class GlobalExceptionHandler {
    @ExceptionHandler
    public Result handleException(Exception e)
    {
        log.error(e.getMessage());
        return Result.error("Something went wrong");
    }
    @ExceptionHandler
    public Result handleDuplicateException(DuplicateKeyException e)
    {
        log.error("Duplicate Key");
        String message = e.getMessage();
        int i= message.indexOf("Duplicate entry");
        String errorMsg = message.substring(i);
        String[] s = errorMsg.split(" ");

        return Result.error(s[2]+"duplicated");
    }
}
