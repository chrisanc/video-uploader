package org.example.infra.controllers;

import java.io.Serializable;
import java.nio.charset.StandardCharsets;
import java.sql.Connection;
import java.util.logging.Logger;

import org.example.jdbc.domain.ports.ConnectionPool;
import org.example.jdbc.models.Model;

import com.google.gson.Gson;
import com.sun.net.httpserver.HttpExchange;

public abstract class Controller<T extends Serializable> implements HttpMethod<T> {
    private final Gson gson;
    private final Model<T> model;

    public Controller(Model<T> model, Gson gson) {
        this.gson = gson;
        this.model = model;
        try {
            this.model.init();
        } catch (Exception e) {
            Logger.getLogger(Controller.class.getName()).severe(e.getMessage());
        }
    }

    /**
     * Gets the whole context for the web server to use with
     * @param exchange
     */
    public void getContext(HttpExchange exchange, ConnectionPool pool) throws Exception {
        Connection conn = null;
        try {
            String method = exchange.getRequestMethod();
            String response;

            // Set the new connection
            conn = pool.getConnection();
            this.getModel().setConnection(conn);
            
            switch (method) {
                case "POST" -> {
                    T entity = this.toEntity(exchange.getRequestBody().readAllBytes());
                    if (entity == null) return;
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
        } catch (Exception e) {
            byte[] bytes = e.getMessage().getBytes();
            exchange.sendResponseHeaders(500, bytes.length);
            exchange.getResponseBody().write(bytes);
        } finally {
            pool.setConnection(conn);
            exchange.close();
        }
    }

    public String fromEntity(T entity) {
        return this.gson.toJson(entity, this.getType());
    }

    public <U> String fromEntity(U entity, Class<U> clazz) {
        return this.gson.toJson(entity, clazz);
    }

    private T toEntity(byte[] bytes) {
        return this.gson.fromJson(
            new String(bytes, StandardCharsets.UTF_8), this.getType()
        );
    }

    public Model<T> getModel() {
        return this.model;
    }

    abstract protected Class<T> getType();
}
