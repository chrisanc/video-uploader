package com.example.demo.service;

import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import software.amazon.awssdk.services.s3.S3Client;
import software.amazon.awssdk.services.s3.model.PutObjectRequest;

@Service
public class AwsService {
    private final S3Client s3Client;

    public AwsService(S3Client s3Client) {
        this.s3Client = s3Client;
    }

    public String toS3(MultipartFile file) {
        PutObjectRequest request = PutObjectRequest
            .builder()
            .bucket("video-uploader")
            .key(String.format("videos/%s", file.getOriginalFilename()))
            .contentType(file.getContentType())
            .build();
        return "";
    }
}
