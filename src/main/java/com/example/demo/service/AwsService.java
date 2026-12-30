package com.example.demo.service;

import java.io.IOException;
import java.util.UUID;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import software.amazon.awssdk.core.sync.RequestBody;
import software.amazon.awssdk.services.s3.S3Client;
import software.amazon.awssdk.services.s3.model.ObjectCannedACL;
import software.amazon.awssdk.services.s3.model.PutObjectRequest;

@Service
public class AwsService {
    private final S3Client s3Client;
    @Value("${aws.s3.bucket-name}")
    private String bucketName;

    public AwsService(S3Client s3Client) {
        this.s3Client = s3Client;
    }

    public String toS3(MultipartFile file) {
        String key = String.format("videos/%s-%d", file.getOriginalFilename(), UUID.randomUUID());
        PutObjectRequest request = PutObjectRequest
            .builder()
            .bucket(bucketName)
            .key(key)
            .contentType(file.getContentType())
            .acl(ObjectCannedACL.PUBLIC_READ)
            .build();
        try {
            this.s3Client.putObject(request, RequestBody.fromInputStream(file.getInputStream(), file.getSize()));
        } catch (IOException e) {
            throw new RuntimeException(String.format("Error uploading the file %s", file.getOriginalFilename()));
        }
        
        return this.s3Client.utilities().getUrl(
            r -> r.bucket(bucketName).key(key)
        ).toExternalForm();
    }
}
