package com.example.demo.domain.exceptions;

import com.example.demo.domain.exceptions.base.DuplicateResourceException;

public class DuplicateUsernameException extends DuplicateResourceException {
    public DuplicateUsernameException(String username) {
        super("username", username);
    }
}
