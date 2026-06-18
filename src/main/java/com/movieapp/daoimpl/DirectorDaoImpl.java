package com.movieapp.daoimpl;

import com.movieapp.dao.DirectorDao;
import com.movieapp.util.DbTool;
import com.movieapp.vo.Director;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class DirectorDaoImpl implements DirectorDao {
    @Override
    public List<Director> getAllDirectors() {
        List<Director> list = new ArrayList<>();
        String sql = "SELECT * FROM director ORDER BY name";
        try (Connection conn = DbTool.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {
        java.util.Set<String> seen = new java.util.HashSet<>();
            while (rs.next()) {
                String name = rs.getString("name");
                if (seen.contains(name)) continue; // skip duplicate names
                seen.add(name);
                Director d = new Director();
                d.setDirectorId(rs.getInt("director_id"));
                d.setName(name);
                list.add(d);
            }
        } catch (SQLException e) { e.printStackTrace(); }
        return list;
    }

    @Override
    public Director getDirectorById(int id) {
        String sql = "SELECT * FROM director WHERE director_id=?";
        try (Connection conn = DbTool.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, id);
            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    Director d = new Director();
                    d.setDirectorId(rs.getInt("director_id"));
                    d.setName(rs.getString("name"));
                    return d;
                }
            }
        } catch (SQLException e) { e.printStackTrace(); }
        return null;
    }
    @Override
    public int insertDirector(Director director) {
        String sql = "INSERT INTO director (name) VALUES (?)";
        try (Connection conn = DbTool.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {
            ps.setString(1, director.getName());
            int rows = ps.executeUpdate();
            try (ResultSet rs = ps.getGeneratedKeys()) {
                if (rs.next()) {
                    director.setDirectorId(rs.getInt(1));
                }
            }
            return rows;
        } catch (SQLException e) { e.printStackTrace(); }
        return 0;
    }

    @Override
    public int updateDirector(Director director) {
        String sql = "UPDATE director SET name = ? WHERE director_id = ?";
        try (Connection conn = DbTool.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, director.getName());
            ps.setInt(2, director.getDirectorId());
            return ps.executeUpdate();
        } catch (SQLException e) { e.printStackTrace(); }
        return 0;
    }

    @Override
    public int deleteDirector(int id) {
        String sql = "DELETE FROM director WHERE director_id = ?";
        try (Connection conn = DbTool.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, id);
            return ps.executeUpdate();
        } catch (SQLException e) { e.printStackTrace(); }
        return 0;
    }
}
