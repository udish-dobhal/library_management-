package com.in.Library_Management.ExceptionHandling;

public class UserAlreadyRegisterException extends RuntimeException{
    public UserAlreadyRegisterException(String message){
        super(message);
    }
}
