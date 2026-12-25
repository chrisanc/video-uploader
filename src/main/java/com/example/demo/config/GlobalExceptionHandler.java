package com.example.demo.config;

import org.springframework.http.HttpStatus;
import org.springframework.http.ProblemDetail;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import com.example.demo.domain.exceptions.base.DuplicateResourceException;
import com.example.demo.domain.exceptions.base.InvalidResourceException;
import com.example.demo.domain.exceptions.base.ResourceNotFoundException;

@RestControllerAdvice
public class GlobalExceptionHandler {
    @ExceptionHandler(value = ResourceNotFoundException.class)
    public ProblemDetail resourceNotFound(ResourceNotFoundException e) {
        ProblemDetail problem = ProblemDetail.forStatusAndDetail(
            HttpStatus.NOT_FOUND,
            e.getMessage()
        );
        problem.setTitle("Resource Not Found");
        return problem;
    }

    @ExceptionHandler(value = InvalidResourceException.class)
    public ProblemDetail invalidEmail(InvalidResourceException e) {
        ProblemDetail problem = ProblemDetail.forStatusAndDetail(
            HttpStatus.CONFLICT,
            e.getMessage()
        );

        return problem;
    }

    @ExceptionHandler(value = DuplicateResourceException.class)
    public ProblemDetail duplicateResource(DuplicateResourceException e) {
        ProblemDetail problem = ProblemDetail.forStatusAndDetail(
            HttpStatus.CONFLICT,
            e.getMessage()
        );
        return problem;
    }
}
