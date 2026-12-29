package com.example.demo.config;

import java.net.URI;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import software.amazon.awssdk.regions.Region;
import software.amazon.awssdk.services.s3.S3Client;

@Configuration(proxyBeanMethods = false)
public class AwsConfig {
    @Bean
    public S3Client s3Client(@Value("${aws.endpoint.url}") String bucketUrl) {
        return S3Client
            .builder()
            .region(Region.US_EAST_1)
            .endpointOverride(
                URI.create(bucketUrl)
            )
            .forcePathStyle(true)
            .build();
    }
}