package com.example.demo.domain.exceptions.base;

public class InvalidResourceException extends RuntimeException {
    public InvalidResourceException(String resource, Object value) {
        super(String.format("The given %s '%s' format is invalid", resource, value.toString()));
    }
}
