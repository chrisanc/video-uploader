package com.example.demo.domain.dto.response;

import com.example.demo.domain.entities.User;

import lombok.Builder;

@Builder
public record UserResponse(String username, String name, Integer subscribers, Integer totalVideos) {
    public static UserResponse from(User user) {
        return UserResponse
            .builder()
            .username(user.getUsername())
            .name(user.getEmail())
            .subscribers(user.getSubscribers())
            .totalVideos(user.getTotalVideos())
            .build();
    }
}
