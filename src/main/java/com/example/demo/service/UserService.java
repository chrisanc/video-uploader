package com.example.demo.service;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

import org.springframework.stereotype.Service;

import com.example.demo.domain.dto.response.UserResponse;
import com.example.demo.domain.dto.response.VideoResponse;
import com.example.demo.domain.repositories.UserRepository;

@Service
public class UserService {
    private UserRepository userRepository;
    private VideoService videoService;

    public UserService(UserRepository userRepository, VideoService videoService) {
        this.userRepository = userRepository;
        this.videoService = videoService;
    }

    public Optional<UserResponse> getUserById(UUID id) {
        return this.userRepository.findUserById(id);
    }

    public List<VideoResponse> findMoviesByUserId(UUID userId) {
        return this.videoService.findMoviesByUserId(userId);
    }
}
