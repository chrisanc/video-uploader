package com.example.demo.domain.repositories;

import java.time.Instant;
import java.util.List;
import java.util.Optional;
import java.util.UUID;

import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import com.example.demo.domain.dto.response.VideoResponse;
import com.example.demo.domain.entities.Video;
import com.example.demo.domain.repositories.base.BaseRepository;

public interface VideoRepository extends BaseRepository<Video, UUID> {
    Optional<VideoResponse> findVideoById(UUID id);
    @Query("""
        SELECT new com.example.demo.domain.dto.response.VideoResponse(
            v.id, v.title, v.description, v.link, v.createdAt, v.views, v.likes, v.dislikes
        )
        FROM Video v
        JOIN v.user u
        WHERE u.id = :id AND (
            :cursorCreatedAt IS NULL OR :cursorId IS NULL OR (
                (v.createdAt, v.id) < (:cursorCreatedAt, :cursorId)
            )
        )
        ORDER BY v.createdAt DESC, v.id DESC
        LIMIT 10
    """)
    List<VideoResponse> findVideosByUserId(
        @Param("id") UUID id,
        @Param("cursorId") UUID cursorId,
        @Param("cursorCreatedAt") Instant cursorCreatedAt
    );
}