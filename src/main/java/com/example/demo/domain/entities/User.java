package com.example.demo.domain.entities;

import java.util.List;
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
import jakarta.persistence.OneToMany;
import jakarta.persistence.Table;
import jakarta.persistence.UniqueConstraint;
import lombok.AccessLevel;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity(name = "User")
@Table(name = "users", uniqueConstraints = {
        @UniqueConstraint(name="uq_users_email", columnNames = {"email"}),
        @UniqueConstraint(name="uq_users_uname", columnNames = {"username"})
    },
    indexes = {
        @Index(name="idx_users_email", columnList = "email"),
        @Index(name="idx_users_username", columnList = "username")
    }
)
@DynamicInsert
@Builder
@Data
@NoArgsConstructor(access = AccessLevel.PROTECTED)
@AllArgsConstructor(access = AccessLevel.PROTECTED)
public class User {
    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    @Column(name="id")
    private UUID id;

    @Column(name="email", unique=true, nullable=false)
    private String email;

    @Column(name="username", unique=true, nullable=false)
    private String username;

    @Column(nullable=false)
    private String name;

    @Column(name="subscribers", check = @CheckConstraint(
        name="subscribers_min",
        constraint="subscribers >= 0"
    ), nullable=false)
    @ColumnDefault(value="0")
    @Builder.Default
    private Integer subscribers = 0;

    @Column(
        name="total_videos", nullable=false, check= @CheckConstraint(
            name="total_videos_min",
            constraint="total_videos >=0"
        )
    )
    @ColumnDefault(value="0")
    @Builder.Default
    private Integer totalVideos = 0;

    @OneToMany(mappedBy="user")
    private List<Video> videos;
}
