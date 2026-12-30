package com.example.demo;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.mock.web.MockMultipartFile;

import com.example.demo.service.AwsService;

@SpringBootTest
public class AwsTests {
    @Autowired
    private AwsService awsService;

    @Test
    public void testS3StorageService() {
        MockMultipartFile file = new MockMultipartFile(
            "file", "clip.mp4", "video/mp4", "video content".getBytes()
        );

        System.out.println(this.awsService.toS3(file));
    }
}
