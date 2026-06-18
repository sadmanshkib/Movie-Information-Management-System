package com.movieapp.daoimpl;

import com.movieapp.dao.ActorDao;
import com.movieapp.util.DbTool;
import com.movieapp.vo.Actor;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class ActorDaoImpl implements ActorDao {
    @Override
    public List<Actor> getAllActors() {
        List<Actor> list = new ArrayList<>();
        String sql = "SELECT * FROM actor ORDER BY name";
        try (Connection conn = DbTool.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {
            java.util.Set<String> seen = new java.util.HashSet<>();
            while (rs.next()) {
                String name = rs.getString("name");
                if (seen.contains(name)) continue; // skip duplicate names
                seen.add(name);
                Actor a = new Actor();
                a.setActorId(rs.getInt("actor_id"));
                a.setName(name);
                list.add(a);
            }
        } catch (SQLException e) { e.printStackTrace(); }
        return list;
    }

    @Override
    public Actor getActorById(int id) {
        String sql = "SELECT * FROM actor WHERE actor_id=?";
        try (Connection conn = DbTool.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, id);
            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    Actor a = new Actor();
                    a.setActorId(rs.getInt("actor_id"));
                    a.setName(rs.getString("name"));
                    return a;
                }
            }
        } catch (SQLException e) { e.printStackTrace(); }
        return null;
    }

    @Override
    public int insertActor(Actor actor) {
        String sql = "INSERT INTO actor (name) VALUES (?)";
        try (Connection conn = DbTool.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {
            ps.setString(1, actor.getName());
            int rows = ps.executeUpdate();
            try (ResultSet rs = ps.getGeneratedKeys()) {
                if (rs.next()) {
                    actor.setActorId(rs.getInt(1));
                }
            }
            return rows;
        } catch (SQLException e) { e.printStackTrace(); }
        return 0;
    }

    @Override
    public int updateActor(Actor actor) {
        String sql = "UPDATE actor SET name = ? WHERE actor_id = ?";
        try (Connection conn = DbTool.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, actor.getName());
            ps.setInt(2, actor.getActorId());
            return ps.executeUpdate();
        } catch (SQLException e) { e.printStackTrace(); }
        return 0;
    }

    @Override
    public int deleteActor(int id) {
        String sql = "DELETE FROM actor WHERE actor_id = ?";
        try (Connection conn = DbTool.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, id);
            return ps.executeUpdate();
        } catch (SQLException e) { e.printStackTrace(); }
        return 0;
    }
}
