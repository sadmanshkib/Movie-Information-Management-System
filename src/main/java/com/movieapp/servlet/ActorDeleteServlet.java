package com.movieapp.servlet;

import com.movieapp.service.ActorService;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.*;
import java.io.IOException;

@WebServlet("/admin/ActorDeleteServlet")
public class ActorDeleteServlet extends HttpServlet {
    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        int id = Integer.parseInt(req.getParameter("id"));
        int i = new ActorService().deleteActor(id);
        req.setAttribute("msg", i + " actor deleted.");
        resp.sendRedirect("ActorListServlet");
    }
}