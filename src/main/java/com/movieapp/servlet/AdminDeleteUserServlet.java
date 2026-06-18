package com.movieapp.servlet;

import com.movieapp.service.MovieService;
import com.movieapp.service.UserService;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;
import java.io.IOException;

@WebServlet("/admin/DeleteUser")
public class AdminDeleteUserServlet extends HttpServlet {
    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        HttpSession session = req.getSession(false);
        if (session == null || session.getAttribute("role") == null || !"Admin".equalsIgnoreCase((String)session.getAttribute("role"))) {
            resp.sendRedirect(req.getContextPath() + "/admin.jsp");
            return;
        }

        String username = req.getParameter("username");
        if (username == null || username.isBlank()) {
            req.setAttribute("error", "Missing username");
            req.getRequestDispatcher("AdminDashboard").forward(req, resp);
            return;
        }

        try {
            // Delete all movies for the user first
            MovieService ms = new MovieService();
            ms.deleteAllMoviesForUser(username);
            
            // Then delete the user
            UserService us = new UserService();
            int rows = us.deleteUser(username);
            if (rows > 0) {
                resp.sendRedirect(req.getContextPath() + "/AdminDashboard?msg=user_deleted");
            } else {
                req.setAttribute("error", "Failed to delete user: " + username);
                req.getRequestDispatcher("AdminDashboard").forward(req, resp);
            }
        } catch (Exception e) {
            req.setAttribute("error", "Error deleting user: " + e.getMessage());
            req.getRequestDispatcher("AdminDashboard").forward(req, resp);
        }
    }
}
