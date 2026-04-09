package com.example.demo2.Exceptions;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.ErrorResponse;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.ResponseStatus;

@ControllerAdvice
public class SubjectGlobalExceptionHandler {

    @ExceptionHandler(value = NoSubjectFoundException.class)
    @ResponseStatus(HttpStatus.NOT_FOUND)
    public ErrorResponse handleNoSUbException(NoSubjectFoundException ex){
        return ErrorResponse.create(ex,HttpStatus.NOT_FOUND,ex.getMessage());
    }

    @ExceptionHandler(value = NoUpdationFoundException.class)
    @ResponseStatus(HttpStatus.NOT_MODIFIED)
    public ErrorResponse handleNoUpdateFoundEx(NoUpdationFoundException ex){
        return ErrorResponse.create(ex,HttpStatus.NOT_MODIFIED,ex.getMessage());
    }

    @ExceptionHandler(value = Exception.class)
    @ResponseStatus(HttpStatus.CONFLICT)
    public ErrorResponse handleAllException(Exception ex){
        return ErrorResponse.create(ex, HttpStatus.CONFLICT,ex.getMessage());
    }

}
