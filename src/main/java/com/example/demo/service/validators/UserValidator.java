package com.example.demo.service.validators;

import java.util.regex.Pattern;

import org.springframework.stereotype.Component;

import com.example.demo.domain.dto.request.CreateUserRequest;
import com.example.demo.domain.exceptions.DuplicateEmailException;
import com.example.demo.domain.exceptions.DuplicateUsernameException;
import com.example.demo.domain.exceptions.InvalidEmailException;
import com.example.demo.domain.exceptions.InvalidUsernameException;
import com.example.demo.domain.exceptions.base.InvalidResourceException;
import com.example.demo.domain.repositories.UserRepository;

@Component
public class UserValidator {
    private final UserRepository userRepository;
    private final Pattern emailPattern = Pattern.compile("^[a-zA-Z0-9._%+-]+@[a-zA-Z0-9.-]+\\.[a-zA-Z]{2,}$");
    private final Pattern usernamePattern = Pattern.compile("^[a-zA-Z]+[a-zA-Z0-9]{4,}$");

    public UserValidator(UserRepository userRepository) {
        this.userRepository = userRepository;
    }

    public void validateForRegistration(CreateUserRequest request) {
        if (this.emailExists(request.getEmail())) {
            throw new DuplicateEmailException(request.getEmail());
        }
        if (!this.validEmail(request.getEmail())) {
            throw new InvalidEmailException(request.getEmail());
        }
        if (!this.validUsername(request.getUsername())) {
            throw new InvalidUsernameException(request.getUsername());
        }
        if (this.usernameExists(request.getUsername())) {
            throw new DuplicateUsernameException(request.getUsername());
        }
        if (request.getName().isEmpty()) throw new InvalidResourceException("name", request.getName());
    }

    private boolean emailExists(String email) {
        return this.userRepository.existsByEmailIgnoreCase(email);
    }

    private boolean usernameExists(String username) {
        return this.userRepository.existsByUsernameIgnoreCase(username);
    }

    private boolean validEmail(String email) {
        return this.emailPattern.matcher(email).matches();
    }

    private boolean validUsername(String username) {
        return this.usernamePattern.matcher(username).matches();
    }
}
