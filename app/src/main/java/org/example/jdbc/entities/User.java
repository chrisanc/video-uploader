package org.example.jdbc.entities;

import java.io.Serializable;

public class User implements Serializable {
    private String id;
    private String name;
    private Integer subs;
    private Integer videos;

    public User(String id, String name, Integer subs, Integer videos) {
        this.id = id;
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
