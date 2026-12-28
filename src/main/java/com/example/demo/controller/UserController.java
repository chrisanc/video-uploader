package com.example.demo.controller;

import java.time.Instant;
import java.util.List;
import java.util.UUID;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.example.demo.domain.dto.request.CreateUserRequest;
import com.example.demo.domain.dto.response.UserResponse;
import com.example.demo.domain.dto.response.VideoResponse;
import com.example.demo.service.UserService;

@RestController
@RequestMapping("/api/users")
public class UserController {
    private UserService userService;

    public UserController(UserService userService) {
        this.userService = userService;
    }

    @PostMapping
    public ResponseEntity<UserResponse> save(@RequestBody CreateUserRequest request) {
        return ResponseEntity.ok(this.userService.save(request));
    }

    @GetMapping("/{id}/videos")
    public ResponseEntity<List<VideoResponse>> findVideosByUserId(
        @PathVariable UUID id, @RequestParam(required = false) UUID cursorId,
        @RequestParam(required = false) Instant cursorCreatedAt
    ) {
        return ResponseEntity.ok(this.userService.findVideosByUserId(id, cursorId, cursorCreatedAt));
    }

    @GetMapping("/{id}")
    public ResponseEntity<UserResponse> findUserById(@PathVariable UUID id) {
        return ResponseEntity.ok(this.userService.findUserById(id));
    }
}
