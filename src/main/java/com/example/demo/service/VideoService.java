package com.example.demo.service;

import java.time.Instant;
import java.util.List;
import java.util.UUID;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.multipart.MultipartFile;

import com.example.demo.domain.dto.request.CreateVideoRequest;
import com.example.demo.domain.dto.response.VideoResponse;
import com.example.demo.domain.entities.User;
import com.example.demo.domain.entities.Video;
import com.example.demo.domain.exceptions.VideoNotFoundException;
import com.example.demo.domain.repositories.VideoRepository;

@Service
public class VideoService {
    private VideoRepository videoRepository;
    private UserLookupService userLookupService;
    private AwsService awsService;

    public VideoService(VideoRepository videoRepository, UserLookupService userLookupService, AwsService awsService) {
        this.videoRepository = videoRepository;
        this.userLookupService = userLookupService;
        this.awsService = awsService;
    }

    @Transactional
    public VideoResponse save(CreateVideoRequest request, MultipartFile file) {
        User user = this.userLookupService.getReferenceById(request.getUserId());
        String link = this.awsService.toS3(file);

        return VideoResponse.from(
            this.videoRepository.save(
                Video
                .builder()
                .title(request.getTitle())
                .description(request.getDescription())
                .user(user)
                .link(link)
                .build()
            )
        );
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
