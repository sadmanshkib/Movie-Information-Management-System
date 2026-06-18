package com.movieapp.servlet;

import com.movieapp.service.GenreService;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.*;
import java.io.IOException;

@WebServlet("/admin/GenreDeleteServlet")
public class GenreDeleteServlet extends HttpServlet {
    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        int id = Integer.parseInt(req.getParameter("id"));
        int i = new GenreService().deleteGenre(id);
        resp.sendRedirect(req.getContextPath() + "/admin/GenreListServlet");
    }
}