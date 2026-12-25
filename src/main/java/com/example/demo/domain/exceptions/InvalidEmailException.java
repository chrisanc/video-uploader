package com.example.demo.domain.exceptions;

import com.example.demo.domain.exceptions.base.InvalidResourceException;

public class InvalidEmailException extends InvalidResourceException {
    public InvalidEmailException(String email) {
        super("email", email);
    }
}
