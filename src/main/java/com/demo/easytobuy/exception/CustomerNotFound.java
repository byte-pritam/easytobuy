package com.demo.easytobuy.exception;

public class CustomerNotFound extends RuntimeException{

    public CustomerNotFound(String str){
        super(str);
    }
}
