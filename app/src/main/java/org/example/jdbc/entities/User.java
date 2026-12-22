package org.example.jdbc.entities;

import java.io.Serializable;

public class User implements Serializable {
    private String id;
    private String email;
    private String username;
    private String name;
    private Integer subs;
    private Integer videos;

    public User(String id, String name, String email, String username, Integer subs, Integer videos) {
        this.id = id;
        this.email = email;
        this.username = username;
        this.name = name;
        this.subs = subs;
        this.videos = videos;
    }

    public String getId() {
        return this.id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public String getEmail() {
        return this.email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getUsername() {
        return this.username;
    }

    public void setUsername(String username) {
        this.username = username;
    }

    public String getName() {
        return this.name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public Integer getSubs() {
        return this.subs;
    }

    public void setSubs(Integer subs) {
        this.subs = subs;
    }

    public Integer getVideos() {
        return this.videos;
    }

    public void setVideos(Integer videos) {
        this.videos = videos;
    }
}
