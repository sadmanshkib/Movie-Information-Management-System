package com.movieapp.filter;

import javax.servlet.*;
import javax.servlet.annotation.WebFilter;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;
import java.io.IOException;

@WebFilter({"/admin/*", "/DirectorListServlet", "/DirectorAddServlet",
        "/DirectorUpdateServlet", "/DirectorDeleteServlet",
        "/ActorListServlet", "/ActorAddServlet", "/ActorUpdateServlet", "/ActorDeleteServlet",
        "/GenreListServlet", "/GenreAddServlet", "/GenreUpdateServlet", "/GenreDeleteServlet"})
public class AdminFilter implements Filter {
    @Override
    public void doFilter(ServletRequest req, ServletResponse res, FilterChain chain)
            throws IOException, ServletException {
        HttpServletRequest request = (HttpServletRequest) req;
        HttpServletResponse response = (HttpServletResponse) res;
        HttpSession session = request.getSession(false);
        String role = (session != null) ? (String) session.getAttribute("role") : null;
        if (role != null && "Admin".equalsIgnoreCase(role)) {
            chain.doFilter(req, res);
        } else {
            response.sendRedirect("login.jsp");
        }
    }
}