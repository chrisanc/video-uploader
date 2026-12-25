package com.example.demo.domain.exceptions;

import com.example.demo.domain.exceptions.base.DuplicateResourceException;

public class DuplicateEmailException extends DuplicateResourceException {
    public DuplicateEmailException(String email) {
        super("email", email);
    }
}
