package com.example.demo.domain.dto.request;

import java.util.UUID;

import lombok.Builder;
import lombok.Data;

@Data
@Builder
public class CreateVideoRequest {
    private String title;
    private String description;
    private UUID userId;
}
