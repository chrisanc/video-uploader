package com.example.demo.controller;

import java.util.UUID;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.multipart.MultipartFile;

import com.example.demo.domain.dto.request.CreateVideoRequest;
import com.example.demo.domain.dto.response.VideoResponse;
import com.example.demo.service.VideoService;

@RestController
@RequestMapping("/api/videos")
public class VideoController {
    private final VideoService videoService;

    public VideoController(VideoService videoService) {
        this.videoService = videoService;
    }

    @PostMapping
    public ResponseEntity<VideoResponse> save(
        @RequestBody CreateVideoRequest request,
        @RequestParam MultipartFile file
    ) {
        return ResponseEntity.ok(this.videoService.save(request, file));
    }

    @GetMapping("/{id}")
    public ResponseEntity<VideoResponse> findVideoById(@PathVariable UUID id) {
        return ResponseEntity.ok(this.videoService.findVideoById(id));
    }
}
