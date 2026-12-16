package org.example.jdbc.models;

import java.sql.SQLException;

import org.example.jdbc.domain.ports.ConnectionPool;

public abstract class Model<T> {
    protected final ConnectionPool pool;

    public Model(ConnectionPool pool) {
        this.pool = pool;
    }

    abstract void init() throws SQLException, InterruptedException;

    abstract boolean create(T entity) throws SQLException, InterruptedException;
}
