package com.example.gestion_hotel.exceptions;

public class ClientException extends Exception{
    public ClientException() {
    }
    public ClientException(String message){
        super(message);
    }
}
