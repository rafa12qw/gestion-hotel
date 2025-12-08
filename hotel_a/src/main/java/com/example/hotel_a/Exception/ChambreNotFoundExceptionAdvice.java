package com.example.hotel_a.Exception;

import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.ResponseBody;
import org.springframework.web.bind.annotation.ResponseStatus;

@ControllerAdvice
public class ChambreNotFoundExceptionAdvice {
    @ExceptionHandler(ChambreNotFound.class)
    @ResponseBody
    @ResponseStatus(HttpStatus.NOT_FOUND)
    public String clientNotFoundException(ChambreNotFound e) {
        return String.format("{\"%s\": \"%s\"}", "error", e.getMessage());
    }
}
