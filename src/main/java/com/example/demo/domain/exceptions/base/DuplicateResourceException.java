package com.example.demo.domain.exceptions.base;

public class DuplicateResourceException extends RuntimeException {
    public DuplicateResourceException(String resource, Object value) {
        super(String.format("The given %s '%s' is already registered", resource, value.toString()));
    }
}
