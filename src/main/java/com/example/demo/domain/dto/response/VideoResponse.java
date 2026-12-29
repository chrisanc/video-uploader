package com.example.demo.domain.dto.response;

import java.time.Instant;
import java.util.UUID;

import com.example.demo.domain.entities.Video;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;

@Data
@Builder
@AllArgsConstructor
public class VideoResponse {
    private UUID id;
    private String title;
    private String description;
    private String link;
    private Instant createdAt;
    private Integer views;
    private Integer likes;
    private Integer dislikes;

    public static VideoResponse from(Video video) {
        return VideoResponse
            .builder()
            .title(video.getTitle())
            .description(video.getDescription())
            .build();
    }
}
