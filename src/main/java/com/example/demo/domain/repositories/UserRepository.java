package com.example.demo.domain.repositories;

import java.util.Optional;

import com.example.demo.domain.dto.UserDto;
import com.example.demo.domain.entities.User;
import com.example.demo.domain.repositories.base.BaseRepository;

public interface UserRepository extends BaseRepository<User, String> {
    Optional<UserDto> findUserDtoById(String id);
}