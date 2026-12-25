package com.example.demo.domain.dto.request;

import lombok.Data;

@Data
public class CreateUserRequest {
    private String email;
    private String username;
    private String name;
}
