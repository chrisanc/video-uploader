package com.example.demo.domain.exceptions;

import com.example.demo.domain.exceptions.base.ResourceNotFoundException;

public class UserNotFoundException extends ResourceNotFoundException {
    public UserNotFoundException(Object userId) {
        super("User", userId);
    }
}
