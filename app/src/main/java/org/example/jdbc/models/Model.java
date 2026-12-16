package org.example.jdbc.models;

import java.sql.SQLException;

import org.example.jdbc.DBConn;

public abstract class Model<T> {
    protected final DBConn db;

    public Model(DBConn db) {
        this.db = db;
    }

    abstract void init() throws SQLException;

    abstract boolean create(T entity) throws SQLException;
}
