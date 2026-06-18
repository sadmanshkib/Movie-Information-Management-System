package com.movieapp.servlet;

import com.movieapp.util.DbTool;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;
import java.io.IOException;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

@WebServlet("/AdminDashboard")
public class AdminDashboardServlet extends HttpServlet {
    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        HttpSession session = req.getSession(false);
        if (session == null || session.getAttribute("role") == null || !"Admin".equalsIgnoreCase((String)session.getAttribute("role"))) {
            resp.sendRedirect("admin.jsp");
            return;
        }

        Map<String, Integer> genreCounts = new HashMap<>();
        List<Map<String, Object>> users = new ArrayList<>();
        int totalMovies = 0;
        int totalUsers = 0;
        int totalDirectors = 0;
        List<Map<String, Object>> topMovies = new ArrayList<>();

        try (Connection conn = DbTool.getConnection()) {
            // total movies
            String tmsql = "SELECT COUNT(*) AS cnt FROM movie";
            try (PreparedStatement ps = conn.prepareStatement(tmsql);
                 ResultSet rs = ps.executeQuery()) {
                if (rs.next()) totalMovies = rs.getInt("cnt");
            }

            // total users
            String tusql = "SELECT COUNT(*) AS cnt FROM userinfo";
            try (PreparedStatement ps = conn.prepareStatement(tusql);
                 ResultSet rs = ps.executeQuery()) {
                if (rs.next()) totalUsers = rs.getInt("cnt");
            }

            // total directors
            String tdsql = "SELECT COUNT(*) AS cnt FROM director";
            try (PreparedStatement ps = conn.prepareStatement(tdsql);
                 ResultSet rs = ps.executeQuery()) {
                if (rs.next()) totalDirectors = rs.getInt("cnt");
            }

            // genre counts
            String gsql = "SELECT g.name, COUNT(mg.movie_id) AS cnt FROM genre g LEFT JOIN movie_genre mg ON g.genre_id=mg.genre_id GROUP BY g.name ORDER BY cnt DESC";
            try (PreparedStatement ps = conn.prepareStatement(gsql);
                 ResultSet rs = ps.executeQuery()) {
                while (rs.next()) {
                    genreCounts.put(rs.getString("name"), rs.getInt("cnt"));
                }
            }

            // users list (for admin actions)
            String usql = "SELECT username, role FROM userinfo ORDER BY username";
            try (PreparedStatement ups = conn.prepareStatement(usql);
                 ResultSet urs = ups.executeQuery()) {
                while (urs.next()) {
                    Map<String, Object> u = new HashMap<>();
                    u.put("username", urs.getString("username"));
                    String r = urs.getString("role");
                    if (r == null) r = "Viewer";
                    u.put("role", r);
                    users.add(u);
                }
            }

            // top movies by rating (top 5)
            String topSql = "SELECT movie_id, title, rating FROM movie WHERE rating IS NOT NULL ORDER BY rating DESC FETCH FIRST 5 ROWS ONLY";
            try (PreparedStatement ps = conn.prepareStatement(topSql);
                 ResultSet rs = ps.executeQuery()) {
                while (rs.next()) {
                    Map<String,Object> m = new HashMap<>();
                    m.put("movieId", rs.getInt("movie_id"));
                    m.put("title", rs.getString("title"));
                    m.put("rating", rs.getDouble("rating"));
                    topMovies.add(m);
                }
            }

            // set attributes
            req.setAttribute("genreCounts", genreCounts);
            req.setAttribute("users", users);
            req.setAttribute("totalMovies", totalMovies);
            req.setAttribute("totalUsers", totalUsers);
            req.setAttribute("totalDirectors", totalDirectors);
            req.setAttribute("topMovies", topMovies);

        } catch (Exception e) {
            e.printStackTrace();
            req.setAttribute("error", e.getMessage());
        }

        req.getRequestDispatcher("adminDashboard.jsp").forward(req, resp);
    }
}
