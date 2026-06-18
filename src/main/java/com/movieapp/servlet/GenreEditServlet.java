package com.movieapp.servlet;

import com.movieapp.service.GenreService;
import com.movieapp.vo.Genre;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.*;
import java.io.IOException;

@WebServlet("/admin/GenreEditServlet")
public class GenreEditServlet extends HttpServlet {
    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        int id = Integer.parseInt(req.getParameter("id"));
        Genre g = new GenreService().getGenreById(id);
        req.setAttribute("genre", g);
        req.getRequestDispatcher("/admin/editGenre.jsp").forward(req, resp);
    }
}