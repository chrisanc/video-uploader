package org.example.infra.controllers;

import org.example.jdbc.entities.User;
import org.example.jdbc.models.Model;

import com.sun.net.httpserver.HttpExchange;

public class UserController extends Controller<User> implements HttpMethod<User> {

    public UserController(Model<User> model) {
        super(model);
    }

    @Override
    public void getContext(HttpExchange exchange) throws Exception {
        String method = exchange.getRequestMethod();
        String response;
        
        User entity = this.toEntity(exchange.getRequestBody().readAllBytes(), User.class);
        switch (method) {
            case "POST" -> response = this.doPost(entity);
            case "GET"  -> response = this.doGet();
            default     -> throw new AssertionError();
        }

        exchange.getResponseBody().write(response.getBytes());
        exchange.close();
    }

    @Override
    public String doPost(User entity) {
        return "";
    }

    @Override
    public String doGet() {
        return "";
    }
}
