package org.example.exception;

import lombok.extern.slf4j.Slf4j;
import org.example.pojo.Result;
import org.springframework.dao.DuplicateKeyException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;
@Slf4j
@RestControllerAdvice
public class exceptionAdvir {
    @ExceptionHandler
    public Result handleException(Exception e) {
        log.error("程序出错了");
        return Result.error(e.getMessage());
    }
    @ExceptionHandler
    public Result handleDuplicateKeyException(DuplicateKeyException e) {
        log.error("程序出错了");
        int i =e.getMessage().indexOf("Duplicate Key");
        String msg = e.getMessage().substring(i);
        String[] arr=msg.split("");
        return Result.error(arr[2]);
    }


}
