package org.example.jdbc.models;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;
import java.sql.Statement;

import org.example.jdbc.entities.User;

public class UserModel extends Model<User> {
    
    public UserModel(Connection conn) {
        super(conn);
    }

    @Override
    public void init() throws SQLException, InterruptedException {
        try (Statement st = this.conn.createStatement()) {
            st.execute(
                "CREATE TABLE IF NOT EXISTS user (" +
                "id uuid PRIMARY KEY DEFAULT uuidv7()," +
                "name text NOT NULL," +
                "subs INT NOT NULL," +
                "videos INT NOT NULL" +
                ");"
            );
        }
    }

    @Override
    public boolean create(User entity) throws SQLException, InterruptedException {
        try (PreparedStatement st = this.conn.prepareStatement(
            "INSERT INTO user(name, subs, videos) VALUES (?, ?, ?);"
        )) {
            st.setString(1, entity.getName());
            st.setInt(2, entity.getSubs());
            st.setInt(3, entity.getVideos());
            return st.execute();
        }
    }
}
