package com.example.demo.controller;

import java.util.List;
import java.util.UUID;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.demo.domain.dto.response.UserResponse;
import com.example.demo.domain.dto.response.VideoResponse;
import com.example.demo.service.UserService;

@RestController
@RequestMapping("/users")
public class UserController {
    private UserService userService;

    public UserController(UserService userService) {
        this.userService = userService;
    }

    @GetMapping("/{id}/movies")
    public ResponseEntity<List<VideoResponse>> findMoviesByUserId(@PathVariable UUID id) {
        return ResponseEntity.ok(this.userService.findMoviesByUserId(id));
    }

    @GetMapping("/{id}")
    public ResponseEntity<UserResponse> findUserById(@PathVariable UUID id) {
        return ResponseEntity.of(this.userService.getUserById(id));
    }
}
