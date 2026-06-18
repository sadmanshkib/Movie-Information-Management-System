package com.movieapp.daoimpl;

import com.movieapp.dao.GenreDao;
import com.movieapp.util.DbTool;
import com.movieapp.vo.Genre;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class GenreDaoImpl implements GenreDao {
    @Override
    public List<Genre> getAllGenres() {
        List<Genre> list = new ArrayList<>();
        String sql = "SELECT * FROM genre ORDER BY name";
        try (Connection conn = DbTool.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {
            java.util.Set<String> seen = new java.util.HashSet<>();
            while (rs.next()) {
                String name = rs.getString("name");
                if (seen.contains(name)) continue; // skip duplicate names
                seen.add(name);
                Genre g = new Genre();
                g.setGenreId(rs.getInt("genre_id"));
                g.setName(name);
                list.add(g);
            }
        } catch (SQLException e) { e.printStackTrace(); }
        return list;
    }

    @Override
    public Genre getGenreById(int id) {
        String sql = "SELECT * FROM genre WHERE genre_id=?";
        try (Connection conn = DbTool.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, id);
            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    Genre g = new Genre();
                    g.setGenreId(rs.getInt("genre_id"));
                    g.setName(rs.getString("name"));
                    return g;
                }
            }
        } catch (SQLException e) { e.printStackTrace(); }
        return null;
    }

    @Override
    public int insertGenre(Genre genre) {
        String sql = "INSERT INTO genre (name) VALUES (?)";
        try (Connection conn = DbTool.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {
            ps.setString(1, genre.getName());
            int rows = ps.executeUpdate();
            try (ResultSet rs = ps.getGeneratedKeys()) {
                if (rs.next()) {
                    genre.setGenreId(rs.getInt(1));
                }
            }
            return rows;
        } catch (SQLException e) { e.printStackTrace(); }
        return 0;
    }

    @Override
    public int updateGenre(Genre genre) {
        String sql = "UPDATE genre SET name = ? WHERE genre_id = ?";
        try (Connection conn = DbTool.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, genre.getName());
            ps.setInt(2, genre.getGenreId());
            return ps.executeUpdate();
        } catch (SQLException e) { e.printStackTrace(); }
        return 0;
    }

    @Override
    public int deleteGenre(int id) {
        String sqlDeleteMovieGenre = "DELETE FROM movie_genre WHERE genre_id = ?";
        String sqlDeleteGenre = "DELETE FROM genre WHERE genre_id = ?";
        
        try (Connection conn = DbTool.getConnection()) {
            // First delete from movie_genre table (remove genre from all movies)
            try (PreparedStatement ps1 = conn.prepareStatement(sqlDeleteMovieGenre)) {
                ps1.setInt(1, id);
                ps1.executeUpdate();
            }
            
            // Then delete the genre itself
            try (PreparedStatement ps2 = conn.prepareStatement(sqlDeleteGenre)) {
                ps2.setInt(1, id);
                return ps2.executeUpdate();
            }
        } catch (SQLException e) { e.printStackTrace(); }
        return 0;
    }
}
