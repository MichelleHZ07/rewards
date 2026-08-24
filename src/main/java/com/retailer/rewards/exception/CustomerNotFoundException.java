package com.retailer.rewards.exception;

import org.springframework.web.bind.annotation.RestControllerAdvice;

public class CustomerNotFoundException extends RuntimeException {
    public CustomerNotFoundException(String message){
        super(message);
    }
}
