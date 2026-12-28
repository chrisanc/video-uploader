package com.example.demo.service;

import java.time.Instant;
import java.util.List;
import java.util.UUID;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.example.demo.domain.dto.response.VideoResponse;
import com.example.demo.domain.exceptions.VideoNotFoundException;
import com.example.demo.domain.repositories.VideoRepository;

@Service
public class VideoService {
    private VideoRepository videoRepository;

    public VideoService(VideoRepository videoRepository) {
        this.videoRepository = videoRepository;
    }

    @Transactional(readOnly = true)
    public List<VideoResponse> findVideosByUserId(UUID userId, UUID cursorId, Instant cursorCreatedAt) {
        return this.videoRepository.findVideosByUserId(userId, cursorId, cursorCreatedAt);
    }

    @Transactional(readOnly = true)
    public VideoResponse findVideoById(UUID id) {
        return this.videoRepository.findVideoById(id).orElseThrow(
            () -> new VideoNotFoundException(id)
        );
    }
}
