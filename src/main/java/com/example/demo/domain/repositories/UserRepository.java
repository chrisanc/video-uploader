package com.example.demo.domain.repositories;

import java.util.Optional;
import java.util.UUID;

import com.example.demo.domain.dto.response.UserResponse;
import com.example.demo.domain.entities.User;
import com.example.demo.domain.repositories.base.BaseRepository;

public interface UserRepository extends BaseRepository<User, UUID> {
    boolean existsByEmailIgnoreCase(String email);
    boolean existsByUsernameIgnoreCase(String username);
    Optional<UserResponse> findUserById(UUID id);
    User getReferenceById(UUID id);
}