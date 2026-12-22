package org.example.jdbc.models;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.List;

import org.example.jdbc.entities.User;

public class UserModel extends Model<User> {
    
    public UserModel(Connection conn) {
        super(conn);
    }

    @Override
    public void init() throws SQLException, InterruptedException {
        try (Statement st = this.conn.createStatement()) {
            st.execute(
                "CREATE TABLE IF NOT EXISTS users (" +
                "id uuid PRIMARY KEY DEFAULT gen_random_uuid()," +
                "email text UNIQUE NOT NULL," +
                "username text UNIQUE NOT NULL," +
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
            "INSERT INTO users(email, username, name, subs, videos) VALUES (?, ?, ?, ?, ?);"
        )) {
            st.setString(1, entity.getEmail());
            st.setString(2, entity.getUsername());
            st.setString(3, entity.getName());
            st.setInt(4, entity.getSubs());
            st.setInt(5, entity.getVideos());
            return st.execute();
        }
    }

    @Override
    public List<User> retrieve() throws SQLException, InterruptedException {
        List<User> results = new ArrayList<>();
        try (
            Statement st = this.conn.createStatement();
            ResultSet r = st.executeQuery("SELECT * FROM users;");
        ) {
            while (r.next()) {
                results.add(new User(
                    r.getString(1), r.getString(2), r.getString(3), r.getString(4), r.getInt(5), r.getInt(6)
                ));
            }
        }
        return results;
    }
}
