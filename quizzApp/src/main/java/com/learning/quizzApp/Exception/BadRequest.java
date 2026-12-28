package com.learning.quizzApp.Exception;

public class BadRequest extends RuntimeException{
    public BadRequest(String msg){
        super(msg);
    }
}
