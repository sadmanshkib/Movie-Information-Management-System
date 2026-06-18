package com.movieapp.servlet;

import com.movieapp.service.DirectorService;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.*;
import java.io.IOException;

@WebServlet("/admin/DirectorDeleteServlet")
public class DirectorDeleteServlet extends HttpServlet {
    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        int id = Integer.parseInt(req.getParameter("id"));
        int i = new DirectorService().deleteDirector(id);
        req.setAttribute("msg", i + " director deleted.");
        resp.sendRedirect("DirectorListServlet");
    }
}