package com.movieapp.servlet;

import com.movieapp.service.GenreService;
import com.movieapp.vo.Genre;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.*;
import java.io.IOException;

@WebServlet("/admin/GenreUpdateServlet")
public class GenreUpdateServlet extends HttpServlet {
    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        int id = Integer.parseInt(req.getParameter("id"));
        String name = req.getParameter("name");
        Genre g = new Genre();
        g.setGenreId(id);
        g.setName(name);
        int i = new GenreService().updateGenre(g);
        req.setAttribute("msg", i + " genre updated.");
        resp.sendRedirect("GenreListServlet");
    }
}