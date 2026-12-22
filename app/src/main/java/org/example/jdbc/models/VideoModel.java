package org.example.jdbc.models;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.List;

import org.example.jdbc.entities.Video;

public class VideoModel extends Model<Video> {
    public VideoModel(Connection conn) {
        super(conn);
    }

    @Override
    public void init() throws SQLException, InterruptedException {
        try (Statement st = this.conn.createStatement()) {
            st.execute(
                "CREATE TABLE IF NOT EXISTS video (" +
                "id uuid PRIMARY KEY DEFAULT gen_random_uuid()," +
                "title text NOT NULL," +
                "description text NOT NULL," +
                "upload_date DATE NOT NULL DEFAULT CURRENT_DATE," +
                "likes INT NOT NULL DEFAULT 0 CHECK (likes >= 0)," +
                "dislikes INT NOT NULL DEFAULT 0 CHECK (dislikes >= 0)," +
                "link text NOT NULL," +
                "user_id UUID REFERENCES users(id)" +
                ");"
            );
        }
    }

    @Override
    public boolean create(Video entity) throws SQLException, InterruptedException {
        try (PreparedStatement st = this.conn.prepareStatement(
            "INSERT INTO video(title, description, link, user_id) VALUES (?, ?, ?, ?);"
        )) {
            st.setString(1, entity.getTitle());
            st.setString(2, entity.getDescription());
            st.setString(3, entity.getLink());
            st.setString(4, entity.getUserId());

            return st.execute();
        }
    }

    @Override
    public List<Video> retrieve() throws SQLException, InterruptedException {
        List<Video> results = new ArrayList<>();
        try (
            Statement st = this.conn.createStatement();
            ResultSet r = st.executeQuery("SELECT * FROM videos;");
        ) {
            while (r.next()) {
                results.add(new Video(
                    r.getString(2), r.getString(3), r.getDate(4), r.getInt(5), r.getInt(6), r.getString(7)
                ));
            }

            return results;
        }
    }
}
