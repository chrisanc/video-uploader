package com.example.demo.domain.entities;

import java.time.Instant;
import java.util.UUID;

import org.hibernate.annotations.ColumnDefault;
import org.hibernate.annotations.DynamicInsert;

import jakarta.persistence.CheckConstraint;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Index;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;
import jakarta.persistence.UniqueConstraint;
import lombok.AccessLevel;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity(name="Video")
@Table(name="video", check = {
        @CheckConstraint(name="chk_users_likes_positive", constraint="likes >= 0"),
        @CheckConstraint(name="chk_users_dislikes_positive", constraint="dislikes >= 0"),
        @CheckConstraint(name="chk_users_views_positive", constraint = "views >= 0")
    }, uniqueConstraints = @UniqueConstraint(
        name="uk_video_link", columnNames = {"link"}
    ),
    indexes = {
        @Index(
            name = "idx_users_video_created_at",
            columnList = "created_at DESC, id DESC",
            unique = false
        )
    }
)
@DynamicInsert
@Builder
@Data
@NoArgsConstructor(access = AccessLevel.PROTECTED)
@AllArgsConstructor(access = AccessLevel.PROTECTED)
public class Video {
    @Id
    @GeneratedValue(strategy=GenerationType.UUID)
    @Column(name="id")
    private UUID id;

    @Column(nullable=false)
    private String title;
    
    @Column(nullable=false)
    @ColumnDefault(value="''")
    @Builder.Default
    private String description = new String();

    @Column(unique=true, nullable=false)
    private String link;

    @Builder.Default
    @Column(name = "created_at", updatable = false, nullable = false)
    private Instant createdAt = Instant.now();

    @Column(nullable = false)
    @ColumnDefault(value="0")
    @Builder.Default
    private Integer views = 0;

    @Column(nullable=false)
    @ColumnDefault(value="0")
    @Builder.Default
    private Integer likes = 0;

    @Column(nullable=false)
    @ColumnDefault(value="0")
    @Builder.Default
    private Integer dislikes = 0;

    @ManyToOne(targetEntity=User.class)
    @JoinColumn(name="user_id", nullable=false)
    private User user;
}
