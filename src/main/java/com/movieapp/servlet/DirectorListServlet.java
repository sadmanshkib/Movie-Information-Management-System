package com.movieapp.servlet;

import com.movieapp.service.DirectorService;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.*;
import java.io.IOException;

@WebServlet("/admin/DirectorListServlet")
public class DirectorListServlet extends HttpServlet {
    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        req.setAttribute("directors", new DirectorService().getAllDirectors());
        req.getRequestDispatcher("/admin/directorList.jsp").forward(req, resp);
    }
}