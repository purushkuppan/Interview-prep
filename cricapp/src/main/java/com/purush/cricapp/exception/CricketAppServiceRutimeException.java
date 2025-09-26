package com.purush.cricapp.exception;

import lombok.Data;

@Data
public class CricketAppServiceRutimeException extends RuntimeException{

    private String errorCode;

    public CricketAppServiceRutimeException(String message, String errorCode) {
        super(message);
        this.errorCode = errorCode;
    }
}
