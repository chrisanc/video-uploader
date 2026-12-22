package org.example.infra.controllers;

import java.io.IOException;
import java.sql.SQLException;
import java.util.List;

import org.example.jdbc.entities.User;
import org.example.jdbc.models.Model;

import com.google.gson.Gson;

public class UserController extends Controller<User> {
    public UserController(Model<User> model, Gson gson) {
        super(model, gson);
    }

    @Override
    public String doPost(User entity) throws Exception {
        if (entity.getSubs() < 0 || entity.getSubs() > Integer.MAX_VALUE) {
            throw new IOException("The subscribers value is not a valid unsigned integer");
        }
        if (!this.getModel().create(entity)) {
            throw new SQLException("The query wasn't executed successfully");
        }
        return this.fromEntity(entity);
    }

    @Override
    public String doGet() throws Exception {
        List<User> results = this.getModel().retrieve();
        if (results.isEmpty()) return "[]";
        return this.fromEntity(results, List.class);
    }

    @Override
    protected Class<User> getType() {
        return User.class;
    }
}
