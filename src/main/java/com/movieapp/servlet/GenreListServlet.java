package com.movieapp.servlet;

import com.movieapp.service.GenreService;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.*;
import java.io.IOException;

@WebServlet("/admin/GenreListServlet")
public class GenreListServlet extends HttpServlet {
    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        req.setAttribute("genres", new GenreService().getAllGenres());
        req.getRequestDispatcher("/admin/genreList.jsp").forward(req, resp);
    }
}