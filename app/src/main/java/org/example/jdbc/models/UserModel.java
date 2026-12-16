package org.example.jdbc.models;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;
import java.sql.Statement;

import org.example.jdbc.domain.ports.ConnectionPool;
import org.example.jdbc.entities.User;

public class UserModel extends Model<User> {

    public UserModel(ConnectionPool pool) {
        super(pool);
    }

    @Override
    public void init() throws SQLException, InterruptedException {
        Connection conn = this.pool.getConnection();
        try (Statement st = conn.createStatement()) {
            st.execute(
                "CREATE TABLE IF NOT EXISTS user (" +
                "id uuid PRIMARY KEY DEFAULT uuidv7()," +
                "name text NOT NULL," +
                "subs INT NOT NULL," +
                "videos INT NOT NULL" +
                ")"
            );
        }
        this.pool.setConnection(conn);
    }

    @Override
    public boolean create(User entity) throws SQLException, InterruptedException {
        Connection conn = this.pool.getConnection();
        try (PreparedStatement st = conn.prepareStatement(
            "INSERT INTO user(name, subs, videos) VALUES (?, ?, ?)"
        )) {
            st.setString(2, entity.getName());
            st.setInt(3, entity.getSubs());
            st.setInt(4, entity.getVideos());
            
            this.pool.setConnection(conn);
            return st.execute();
        }
    }
}
