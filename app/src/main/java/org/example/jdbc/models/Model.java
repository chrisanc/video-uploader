package org.example.jdbc.models;

import java.sql.Connection;
import java.sql.SQLException;

public abstract class Model<T> {
    protected Connection conn;

    public Model(Connection conn) {
        this.conn = conn;
    }

    protected void setConnection(Connection conn) {
        this.conn = conn;
    }

    public abstract void init() throws SQLException, InterruptedException;
    public abstract boolean create(T entity) throws SQLException, InterruptedException;
}
