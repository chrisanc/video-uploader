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
            "INSERT INTO users(name, subs, videos) VALUES (?, ?, ?);"
        )) {
            st.setString(1, entity.getName());
            st.setInt(2, entity.getSubs());
            st.setInt(3, entity.getVideos());
            st.execute();
        }

        return true;
    }

    @Override
    public List<User> retrieve() throws SQLException, InterruptedException {
        List<User> results = new ArrayList<>();
        try (Statement st = this.conn.createStatement()) {
            ResultSet r = st.executeQuery("SELECT * FROM users;");
            while (r.next()) {
                results.add(new User(
                    r.getString(1), r.getString(2), r.getInt(3), r.getInt(4)
                ));
            }
        }
        return results;
    }
}
