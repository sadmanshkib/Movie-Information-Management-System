package com.movieapp.servlet;

import com.movieapp.service.DirectorService;
import com.movieapp.vo.Director;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.*;
import java.io.IOException;

@WebServlet("/admin/DirectorEditServlet")
public class DirectorEditServlet extends HttpServlet {
    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        int id = Integer.parseInt(req.getParameter("id"));
        Director d = new DirectorService().getDirectorById(id);
        req.setAttribute("director", d);
        req.getRequestDispatcher("/admin/editDirector.jsp").forward(req, resp);
    }
}