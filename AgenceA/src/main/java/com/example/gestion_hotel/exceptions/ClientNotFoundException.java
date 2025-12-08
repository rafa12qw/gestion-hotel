package com.example.gestion_hotel.exceptions;

public class ClientNotFoundException extends ClientException{
    public ClientNotFoundException() {}
    public ClientNotFoundException(String message) {
        super(message);
    }
}
