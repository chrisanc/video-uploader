package org.example.jdbc.models;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;
import java.sql.Statement;

import org.example.jdbc.DBConn;
import org.example.jdbc.entities.User;

public class UserModel extends Model<User> {

    public UserModel(DBConn db) {
        super(db);
    }

    @Override
    public void init() throws SQLException {
        Connection conn = this.db.getConnection();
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
    }

    @Override
    public boolean create(User entity) throws SQLException {
        boolean r;
        Connection conn = this.db.getConnection();
        try (PreparedStatement st = conn.prepareStatement(
            "INSERT INTO users VALUES (?, ?, ?)"
        )) {
            st.setString(2, entity.getName());
            st.setInt(3, entity.getSubs());
            st.setInt(4, entity.getVideos());

            r = st.execute();
        }

        return r;
    }
}
