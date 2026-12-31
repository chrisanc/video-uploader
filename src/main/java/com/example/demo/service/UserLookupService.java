package com.example.demo.service;

import java.time.Instant;
import java.util.List;
import java.util.UUID;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.example.demo.domain.dto.response.VideoResponse;
import com.example.demo.domain.entities.User;
import com.example.demo.domain.repositories.UserRepository;
import com.example.demo.domain.repositories.VideoRepository;

@Service
public class UserLookupService {
    private UserRepository userRepository;
    private VideoRepository videoRepository;

    public UserLookupService(UserRepository userRepository, VideoRepository videoRepository) {
        this.userRepository = userRepository;
        this.videoRepository = videoRepository;
    }

    @Transactional(readOnly = true)
    public List<VideoResponse> findVideosByUserId(UUID userId, UUID cursorId, Instant cursorCreatedAt) {
        return this.videoRepository.findVideosByUserId(userId, cursorId, cursorCreatedAt);
    }

    @Transactional(readOnly = true)
    public User getReferenceById(UUID id) {
        return this.userRepository.getReferenceById(id);
    }
}
