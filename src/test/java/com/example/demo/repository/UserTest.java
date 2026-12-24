package com.example.demo.repository;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.data.jpa.test.autoconfigure.DataJpaTest;

import com.example.demo.domain.dto.response.UserResponse;
import com.example.demo.domain.entities.User;
import com.example.demo.domain.repositories.UserRepository;

@DataJpaTest
public class UserTest {
    @Autowired
    private UserRepository userRepository;

    @Test
    public void shouldReturnValidResponse() {
        User user = User
            .builder()
            .email("chrisemail@gmail.com")
            .username("mcboi")
            .name("chris sanchez")
            .subscribers(130)
            .totalVideos(5)
            .build();
        
        user = userRepository.save(user);
        UserResponse response = this.userRepository.findUserById(user.getId()).orElse(null);
        assert response != null;

        assertEquals(response.getName(), user.getName());
        assertEquals(response.getUsername(), user.getUsername());
        assertEquals(response.getSubscribers(), user.getSubscribers());
        assertEquals(response.getTotalVideos(), user.getTotalVideos());
    }
}
