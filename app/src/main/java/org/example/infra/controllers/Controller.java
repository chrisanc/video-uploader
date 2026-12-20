package org.example.infra.controllers;

import java.io.Serializable;
import java.nio.charset.StandardCharsets;

import org.example.jdbc.models.Model;

import com.google.gson.Gson;
import com.sun.net.httpserver.HttpExchange;

public abstract class Controller<T extends Serializable> {
    private final Gson gson;
    private final Model<T> model;

    public Controller(Model<T> model) {
        this.gson = new Gson();
        this.model = model;
    }

    /**
     * Gets the whole context for the web server to use with
     * @param exchange
     */
    public abstract void getContext(HttpExchange exchange) throws Exception;

    public T toEntity(byte[] bytes, Class<T> clazz) {
        return this.gson.fromJson(
            new String(bytes, StandardCharsets.UTF_8), clazz
        );
    }

    public Model<T> getModel() {
        return this.model;
    }
}
