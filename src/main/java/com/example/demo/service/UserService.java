package com.example.demo.service;

import java.time.Instant;
import java.util.List;
import java.util.UUID;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.example.demo.domain.dto.request.CreateUserRequest;
import com.example.demo.domain.dto.response.UserResponse;
import com.example.demo.domain.dto.response.VideoResponse;
import com.example.demo.domain.entities.User;
import com.example.demo.domain.repositories.UserRepository;
import com.example.demo.service.validators.UserValidator;
import com.example.demo.domain.exceptions.UserNotFoundException;

@Service
public class UserService {
    private final UserRepository userRepository;
    private final UserValidator userValidator;
    private final UserLookupService userLookupService;

    public UserService(UserRepository userRepository, UserValidator userValidator, UserLookupService userLookupService) {
        this.userRepository = userRepository;
        this.userValidator = userValidator;
        this.userLookupService = userLookupService;
    }

    @Transactional
    public UserResponse save(CreateUserRequest request) {
        this.userValidator.validateForRegistration(request);
        User user = this.userRepository.save(
            User
            .builder()
            .email(request.getEmail())
            .username(request.getUsername())
            .name(request.getName())
            .build()
        );

        return UserResponse.from(user);
    } 

    @Transactional(readOnly = true)
    public UserResponse findUserById(UUID id) {
        return this.userRepository.findUserById(id).orElseThrow(
            () -> new UserNotFoundException(id)
        );
    }

    public List<VideoResponse> findVideosByUserId(UUID userId, UUID cursorId, Instant cursorCreatedAt) {
        return this.userLookupService.findVideosByUserId(userId, cursorId, cursorCreatedAt);
    }
}
