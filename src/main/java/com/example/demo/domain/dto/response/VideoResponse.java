package com.example.demo.domain.dto.response;

import java.time.Instant;
import java.util.UUID;

import lombok.AllArgsConstructor;
import lombok.Data;

@Data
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
}
