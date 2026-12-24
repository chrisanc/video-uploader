package com.example.demo.domain.repositories;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

import com.example.demo.domain.dto.response.VideoResponse;
import com.example.demo.domain.entities.Video;
import com.example.demo.domain.repositories.base.BaseRepository;

public interface VideoRepository extends BaseRepository<Video, UUID> {
    Optional<VideoResponse> findVideoById(UUID id);
    List<VideoResponse> findVideosByUserId(UUID id);
}