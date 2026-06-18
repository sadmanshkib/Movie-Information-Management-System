package com.movieapp.servlet;

import com.movieapp.service.UserService;
import com.movieapp.vo.User;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.*;
import java.io.IOException;

@WebServlet("/RegisterServlet")
public class RegisterServlet extends HttpServlet {
    protected void processRequest(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        String username = request.getParameter("username");
        String password = request.getParameter("userpass");

        User user = new User();
        user.setUsername(username);
        user.setUserpass(password);

        UserService us = new UserService();
        if (us.validateUser(user)) {
            request.setAttribute("msg", "Username already taken!");
            request.getRequestDispatcher("register.jsp").forward(request, response);
        } else {
            // default role = Viewer
            user.setRole("Viewer");
            us.register(user);
            request.setAttribute("msg", "Registration successful! Please login.");
            request.getRequestDispatcher("login.jsp").forward(request, response);
        }
    }
    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        processRequest(req, resp);
    }
}
