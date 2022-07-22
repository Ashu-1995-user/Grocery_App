package com.grocery.exception;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.ResponseBody;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import java.util.logging.Logger;

import static org.springframework.http.ResponseEntity.status;

@RestControllerAdvice
public class AppExceptionHandler {
    private static final Logger LOG = Logger.getLogger(AppExceptionHandler.class.getName());

    @ExceptionHandler
    @ResponseBody
    public ResponseEntity<AppErrorMessage> handleException(AppException ex) {
        return status(ex.getStatus()).body(new AppErrorMessage(ex.getMessage()));
    }
}
