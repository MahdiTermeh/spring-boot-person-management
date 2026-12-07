package com.mftplus.springboot07.exception;

import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;

@ControllerAdvice
public class GlobalExceptionHandler {
    @ExceptionHandler(PersonNotFoundException.class)
    public String handlePersonNotFoundException (PersonNotFoundException ex){
        return "User does not exist";
    }
}
