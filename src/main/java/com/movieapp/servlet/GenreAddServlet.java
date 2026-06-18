package com.movieapp.servlet;

import com.movieapp.service.GenreService;
import com.movieapp.vo.Genre;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.*;
import java.io.IOException;

@WebServlet("/admin/GenreAddServlet")
public class GenreAddServlet extends HttpServlet {
    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        String name = req.getParameter("name");
        if (name == null || name.trim().isEmpty()) {
            req.setAttribute("error", "Name is required.");
            req.getRequestDispatcher("/admin/addGenre.jsp").forward(req, resp);
            return;
        }
        name = name.trim();
        Genre g = new Genre();
        g.setName(name);
        int i = new GenreService().addGenre(g);
        if (i > 0) {
            resp.sendRedirect(req.getContextPath() + "/admin/GenreListServlet");
        } else {
            req.setAttribute("error", "Failed to add genre. It may already exist or a DB error occurred.");
            req.getRequestDispatcher("/admin/addGenre.jsp").forward(req, resp);
        }
    }
}