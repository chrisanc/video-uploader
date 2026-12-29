package com.example.demo.domain.dto.request;

import java.util.UUID;

import org.springframework.web.multipart.MultipartFile;

import lombok.Builder;
import lombok.Data;

@Data
@Builder
public class CreateVideoRequest {
    private String title;
    private String description;
    private UUID userId;
    private MultipartFile file;
}
