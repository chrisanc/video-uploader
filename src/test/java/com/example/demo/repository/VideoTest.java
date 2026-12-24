package com.example.demo.repository;

import java.util.List;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.data.jpa.test.autoconfigure.DataJpaTest;

import com.example.demo.domain.dto.response.VideoResponse;
import com.example.demo.domain.entities.User;
import com.example.demo.domain.entities.Video;
import com.example.demo.domain.repositories.UserRepository;
import com.example.demo.domain.repositories.VideoRepository;

@DataJpaTest
public class VideoTest {
    @Autowired
    private UserRepository userRepository;

    @Autowired
    private VideoRepository videoRepository;

    @Test
    public void testVideo() {
        User user = User
            .builder()
            .email("chrisemail@gmail.com")
            .username("mcboi")
            .name("chris sanchez")
            .subscribers(130)
            .totalVideos(5)
            .build();
        user = this.userRepository.save(user);
        Video video = Video
            .builder()
            .title("My first video ever")
            .description("Follow me :)")
            .link("amazons3.link.com")
            .views(13)
            .likes(11)
            .dislikes(2)
            .user(user)
            .build();

        video = this.videoRepository.save(video);

        VideoResponse response = this.videoRepository.findVideoById(video.getId()).orElse(null);
        assert response != null;

        System.out.println(response.getTitle());
    }

    @Test
    public void testGetUserVideos() {
        User user = User
            .builder()
            .email("chrisemail@gmail.com")
            .username("mcboi")
            .name("chris sanchez")
            .subscribers(130)
            .totalVideos(5)
            .build();
        user = this.userRepository.save(user);
        Video video = Video
            .builder()
            .title("My first video ever")
            .description("Follow me :)")
            .link("amazons3.link.com")
            .views(13)
            .likes(11)
            .dislikes(2)
            .user(user)
            .build();
        video = this.videoRepository.save(video);

        List<VideoResponse> videos = this.videoRepository.findVideosByUserId(user.getId());

        videos.forEach(v -> System.out.println(v.getTitle()));
    }
}
