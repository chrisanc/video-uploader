package com.example.demo.config;

import java.net.URI;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import software.amazon.awssdk.auth.credentials.AwsBasicCredentials;
import software.amazon.awssdk.auth.credentials.StaticCredentialsProvider;
import software.amazon.awssdk.regions.Region;
import software.amazon.awssdk.services.s3.S3Client;

@Configuration(proxyBeanMethods = false)
public class AwsConfig {
    @Bean
    public S3Client s3Client(
        @Value("${aws.endpoint.url}") String bucketUrl,
        @Value("${aws.access.key.id}") String accessKeyId,
        @Value("${aws.secret.access.key}") String secretAccessKey
    ) {
        return S3Client
            .builder()
            .region(Region.US_EAST_1)
            .endpointOverride(URI.create(bucketUrl))
            .credentialsProvider(
                StaticCredentialsProvider.create(
                    AwsBasicCredentials.create(accessKeyId, secretAccessKey)
                )
            )
            .forcePathStyle(true)
            .build();
    }
}