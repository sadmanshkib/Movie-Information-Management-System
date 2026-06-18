package com.movieapp.servlet;

import com.movieapp.service.UserService;
import com.movieapp.vo.User;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;
import java.io.IOException;

@WebServlet("/AdminLoginServlet")
public class AdminLoginServlet extends HttpServlet {
    protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        String username = request.getParameter("username");
        String password = request.getParameter("userpass");

        if (username == null || password == null) {
            request.setAttribute("msg", "Username and password required.");
            request.getRequestDispatcher("admin.jsp").forward(request, response);
            return;
        }

        // use existing UserService login (plaintext for now)
        User user = new User();
        user.setUsername(username);
        user.setUserpass(password);
        UserService us = new UserService();
        if (us.login(user)) {
            com.movieapp.daoimpl.UserDaoImpl dao = new com.movieapp.daoimpl.UserDaoImpl();
            com.movieapp.vo.User dbUser = dao.queryByUsername(username);
            String role = (dbUser != null && dbUser.getRole() != null) ? dbUser.getRole() : "Viewer";
            if ("Admin".equalsIgnoreCase(role)) {
                HttpSession session = request.getSession(true);
                session.setAttribute("username", username);
                session.setAttribute("role", role);
                response.sendRedirect("AdminDashboard");
                return;
            } else {
                request.setAttribute("msg", "Access denied: admin only.");
                request.getRequestDispatcher("admin.jsp").forward(request, response);
                return;
            }
        } else {
            request.setAttribute("msg", "Invalid username or password");
            request.getRequestDispatcher("admin.jsp").forward(request, response);
        }
    }

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        req.getRequestDispatcher("admin.jsp").forward(req, resp);
    }
}
