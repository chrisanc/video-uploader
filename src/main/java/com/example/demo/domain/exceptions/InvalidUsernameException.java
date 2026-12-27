package com.example.demo.domain.exceptions;

import com.example.demo.domain.exceptions.base.InvalidResourceException;

public class InvalidUsernameException extends InvalidResourceException {
    public InvalidUsernameException(String username) {
        super("username", username);
    }
}
