package org.example.infra.controllers;

import org.example.jdbc.entities.Video;
import org.example.jdbc.models.Model;

import com.google.gson.Gson;

public class VideoController extends Controller<Video> {
    public VideoController(Model<Video> model, Gson gson) {
        super(model, gson);
    }

    @Override
    public String doPost(Video entity) throws Exception {
        return "";
    }

    @Override
    public String doGet() throws Exception {
        return "";
    }

    @Override
    protected Class<Video> getType() {
        return Video.class;
    }
}
