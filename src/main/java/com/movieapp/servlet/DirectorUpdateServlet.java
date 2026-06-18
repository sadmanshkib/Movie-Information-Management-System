package com.movieapp.servlet;

import com.movieapp.service.DirectorService;
import com.movieapp.vo.Director;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.*;
import java.io.IOException;

@WebServlet("/admin/DirectorUpdateServlet")
public class DirectorUpdateServlet extends HttpServlet {
    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        int id = Integer.parseInt(req.getParameter("id"));
        String name = req.getParameter("name");
        Director d = new Director();
        d.setDirectorId(id);
        d.setName(name);
        int i = new DirectorService().updateDirector(d);
        req.setAttribute("msg", i + " director updated.");
        resp.sendRedirect("DirectorListServlet");
    }
}