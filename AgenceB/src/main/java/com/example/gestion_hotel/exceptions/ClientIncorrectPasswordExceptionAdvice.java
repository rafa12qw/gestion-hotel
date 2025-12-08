package com.example.gestion_hotel.exceptions;

import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.ResponseBody;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestControllerAdvice;

@RestControllerAdvice
public class ClientIncorrectPasswordExceptionAdvice {
    @ExceptionHandler(ClientIncorrectPasswordException.class)
    @ResponseBody
    @ResponseStatus(HttpStatus.UNAUTHORIZED)
    public String clientIncorrectPassword(ClientNotFoundException e) {
        return String.format("{\"%s\": \"%s\"}", "error", e.getMessage());
    }
}
