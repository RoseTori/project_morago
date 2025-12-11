package com.spring.springboot.exceptions;

import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.ResponseStatus;

@ResponseStatus(HttpStatus.BAD_REQUEST)
public class InvalidCallTransitionException extends RuntimeException{
    public InvalidCallTransitionException(String message) {
        super(message);
    }
}
