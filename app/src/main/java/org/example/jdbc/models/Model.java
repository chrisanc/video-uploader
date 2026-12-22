package org.example.jdbc.models;

import java.sql.Connection;
import java.sql.SQLException;
import java.util.List;

public abstract class Model<T> {
    protected Connection conn;

    public Model(Connection conn) {
        this.conn = conn;
    }

    public void setConnection(Connection conn) {
        this.conn = conn;
    }

    public Connection getConnection() {
        return this.conn;
    }

    public abstract void init() throws SQLException, InterruptedException;
    public abstract boolean create(T entity) throws SQLException, InterruptedException;
    public abstract List<T> retrieve() throws SQLException, InterruptedException;
}
