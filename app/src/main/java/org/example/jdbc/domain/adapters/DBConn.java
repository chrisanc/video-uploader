package org.example.jdbc.domain.adapters;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

import io.github.cdimascio.dotenv.Dotenv;

public class DBConn implements AutoCloseable {
    private Connection conn;
    private String url;
    private String user;
    private String pwd;

    public DBConn() {}

    public DBConn(Dotenv env) {
        this.url = env.get("DATABASE_URL");
        this.user = env.get("DATABASE_USER");
        this.pwd = env.get("DATABASE_PWD");
    }

    public Connection getConnection() throws SQLException {
        if (this.conn == null) {
            this.conn = DriverManager.getConnection(this.url, this.user, this.pwd);
        }

        return this.conn;
    }

    @Override
    public void close() throws Exception {
        this.conn.close();
    }
}
