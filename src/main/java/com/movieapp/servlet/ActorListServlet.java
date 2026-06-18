package com.movieapp.servlet;

import com.movieapp.service.ActorService;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.*;
import java.io.IOException;

@WebServlet("/admin/ActorListServlet")
public class ActorListServlet extends HttpServlet {
    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        req.setAttribute("actors", new ActorService().getAllActors());
        req.getRequestDispatcher("/admin/actorList.jsp").forward(req, resp);
    }
}