package com.example.gestion_hotel.exceptions;

public class ClientIncorrectPasswordException extends ClientException{
    public ClientIncorrectPasswordException() {}
    public ClientIncorrectPasswordException(String message) {
        super(message);
    }
}
