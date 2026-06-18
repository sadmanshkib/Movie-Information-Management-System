package com.movieapp.servlet;

import com.movieapp.service.UserService;
import com.movieapp.vo.User;
import com.movieapp.daoimpl.UserDaoImpl;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;
import java.io.IOException;

@WebServlet("/LoginServlet")
public class LoginServlet extends HttpServlet {
    protected void processRequest(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        String username = request.getParameter("username");
        String password = request.getParameter("userpass");

        User user = new User();
        user.setUsername(username);
        user.setUserpass(password);

        UserService us = new UserService();
        // validate existence
        if (!us.validateUser(user)) {
            request.setAttribute("msg", "Username not found");
            request.getRequestDispatcher("login.jsp").forward(request, response);
            return;
        }
        // authenticate
        if (us.login(user)) {
            // get full user with role
            User fullUser = new UserDaoImpl().queryByUsername(username);
            HttpSession session = request.getSession(true);
            session.setAttribute("username", username);
            session.setAttribute("role", fullUser != null && fullUser.getRole() != null ? fullUser.getRole() : "Viewer"); // store role
            response.sendRedirect("index.jsp");
        } else {
            request.setAttribute("msg", "Invalid username or password");
            request.getRequestDispatcher("login.jsp").forward(request, response);
        }
    }

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        processRequest(req, resp);
    }
}
