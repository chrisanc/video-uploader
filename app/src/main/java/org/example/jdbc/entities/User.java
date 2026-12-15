package org.example.jdbc.entities;

import java.io.Serializable;

public class User implements Serializable {
    private String id;
    private String name;
    private Integer subs;
    private Integer videos;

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
