package com.example.demo.repository;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.List;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.data.jpa.test.autoconfigure.DataJpaTest;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.context.annotation.Import;
import org.springframework.mock.web.MockMultipartFile;
import org.springframework.web.multipart.MultipartFile;

import com.example.demo.domain.dto.request.CreateVideoRequest;
import com.example.demo.domain.dto.response.VideoResponse;
import com.example.demo.domain.entities.User;
import com.example.demo.domain.entities.Video;
import com.example.demo.domain.repositories.UserRepository;
import com.example.demo.domain.repositories.VideoRepository;
import com.example.demo.service.VideoService;

@SpringBootTest
public class VideoTest {
    @Autowired
    private UserRepository userRepository;

    @Autowired
    private VideoRepository videoRepository;

    @Autowired
    private VideoService videoService;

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
        final int EXPECTED_LENGTH = 10;
        User user = User
            .builder()
            .email("chrisemail@gmail.com")
            .username("mcboi")
            .name("chris sanchez")
            .subscribers(130)
            .totalVideos(5)
            .build();
        user = this.userRepository.save(user);
        for (int i = 0; i < 15; i++) {
            Video video = Video
                .builder()
                .title("My first video ever")
                .description("Follow me :)")
                .link(String.format("amazons3-%d.link.com", i))
                .views(13)
                .likes(11)
                .dislikes(2)
                .user(user)
                .build();
            this.videoRepository.save(video);
        }

        List<VideoResponse> response = this.videoRepository.findVideosByUserId(user.getId(), null, null);
        System.out.println(response.size());
        assertEquals(response.size(), EXPECTED_LENGTH);
        for (VideoResponse r : response) {
            System.out.println(r.getCreatedAt());
        }

        System.out.println("\n\n");
        response = this.videoRepository.findVideosByUserId(user.getId(), response.getLast().getId(), response.getLast().getCreatedAt());
        System.out.println(response.size());

        for (VideoResponse r : response) {
            System.out.println(r.getCreatedAt());
        }
    }


    @Test
    public void testSaveVideo() {
        User user = User
            .builder()
            .email("chrisemail@gmail.com")
            .username("mcboi")
            .name("chris sanchez")
            .subscribers(130)
            .totalVideos(5)
            .build();
        user = this.userRepository.save(user);

        this.videoService.save(
            CreateVideoRequest
            .builder()
            .title("Magic adventures")
            .description("Adventures with my friends (chapter 1)")
            .userId(user.getId())
            .file(
                new MockMultipartFile(
                    "file",
                    "video.mp4",
                    "video/mp4",
                    "sdalsjdjalksdjaklodjaklsdjlaksd".getBytes()
                )
            )
            .build()
        );
    }
}
