package org.example.infra.controllers;

import java.io.Serializable;
import java.nio.charset.StandardCharsets;

import org.example.jdbc.models.Model;

import com.google.gson.Gson;
import com.sun.net.httpserver.HttpExchange;

public abstract class Controller<T extends Serializable> implements HttpMethod<T> {
    private final Gson gson;
    private final Model<T> model;

    public Controller(Model<T> model, Gson gson) {
        this.gson = gson;
        this.model = model;
    }

    /**
     * Gets the whole context for the web server to use with
     * @param exchange
     */
    public void getContext(HttpExchange exchange, Class<T> clazz) throws Exception {
        String method = exchange.getRequestMethod();
        String response;
        
        switch (method) {
            case "POST" -> {
                T entity = this.toEntity(exchange.getRequestBody().readAllBytes(), clazz);
                response = this.doPost(entity);
            }
            case "GET"  -> response = this.doGet();
            default     -> throw new AssertionError();
        }

        byte[] bytes = response.getBytes();
        
        // Build and send the response to the client
        exchange.getResponseHeaders()
        .set("Content-Type", "application/json; charset=UTF-8");

        exchange.sendResponseHeaders(200, bytes.length);

        exchange.getResponseBody().write(bytes);
        exchange.close();
    }

    public T toEntity(byte[] bytes, Class<T> clazz) {
        return this.gson.fromJson(
            new String(bytes, StandardCharsets.UTF_8), clazz
        );
    }

    public Model<T> getModel() {
        return this.model;
    }
}
