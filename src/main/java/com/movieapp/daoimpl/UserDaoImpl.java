package com.movieapp.daoimpl;

import com.movieapp.dao.UserDao;
import com.movieapp.util.DbTool;
import com.movieapp.vo.User;
import java.sql.*;

public class UserDaoImpl implements UserDao {
    @Override
    public User queryByUsername(String username) {
        String sql = "SELECT username, userpass, role FROM userinfo WHERE username=?";
        try (Connection conn = DbTool.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, username);
            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    User u = new User();
                    u.setUsername(rs.getString("username"));
                    u.setUserpass(rs.getString("userpass"));
                    u.setRole(rs.getString("role"));
                    return u;
                }
            }
        } catch (SQLException e) { e.printStackTrace(); }
        return null;
    }

    @Override
    public boolean queryByUsernameAndPassword(String username, String password) {
        String sql = "SELECT * FROM userinfo WHERE username=? AND userpass=?";
        try (Connection conn = DbTool.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, username);
            ps.setString(2, password);
            try (ResultSet rs = ps.executeQuery()) {
                return rs.next();
            }
        } catch (SQLException e) { e.printStackTrace(); }
        return false;
    }

    @Override
    public void insertUser(User user) {
        String sql = "INSERT INTO userinfo (username, userpass, role) VALUES (?, ?, 'user')";
        try (Connection conn = DbTool.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, user.getUsername());
            ps.setString(2, user.getUserpass());
            ps.setString(3, user.getRole() == null ? "Viewer" : user.getRole());
            ps.executeUpdate();
        } catch (SQLException e) {
            // if role column doesn't exist, fallback to old insert (compatibility)
            try (Connection conn = DbTool.getConnection();
                 PreparedStatement ps2 = conn.prepareStatement("INSERT INTO userinfo (username, userpass) VALUES (?, ?)") ) {
                ps2.setString(1, user.getUsername());
                ps2.setString(2, user.getUserpass());
                ps2.executeUpdate();
            } catch (SQLException ex) { ex.printStackTrace(); }
        }
    }

    @Override
    public int deleteUser(String username) {
        String getMoviesSql = "SELECT movie_id FROM movie WHERE username=?";
        String deleteMovieActor = "DELETE FROM movie_actor WHERE movie_id=?";
        String deleteMovieGenre = "DELETE FROM movie_genre WHERE movie_id=?";
        String deleteMovie = "DELETE FROM movie WHERE movie_id=?";
        String deleteUserSql = "DELETE FROM userinfo WHERE username=?";

        try (Connection conn = DbTool.getConnection()) {
            conn.setAutoCommit(false);
            try (PreparedStatement ps = conn.prepareStatement(getMoviesSql)) {
                ps.setString(1, username);
                try (ResultSet rs = ps.executeQuery()) {
                    while (rs.next()) {
                        int mid = rs.getInt("movie_id");
                        try (PreparedStatement pa = conn.prepareStatement(deleteMovieActor)) {
                            pa.setInt(1, mid);
                            pa.executeUpdate();
                        }
                        try (PreparedStatement pg = conn.prepareStatement(deleteMovieGenre)) {
                            pg.setInt(1, mid);
                            pg.executeUpdate();
                        }
                        try (PreparedStatement pm = conn.prepareStatement(deleteMovie)) {
                            pm.setInt(1, mid);
                            pm.executeUpdate();
                        }
                    }
                }
            }
            int rows;
            try (PreparedStatement pu = conn.prepareStatement(deleteUserSql)) {
                pu.setString(1, username);
                rows = pu.executeUpdate();
            }
            conn.commit();
            return rows;
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return 0;
    }
}
