package com.movieapp.servlet;

import com.movieapp.service.ActorService;
import com.movieapp.vo.Actor;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.*;
import java.io.IOException;

@WebServlet("/admin/ActorEditServlet")
public class ActorEditServlet extends HttpServlet {
    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        int id = Integer.parseInt(req.getParameter("id"));
        Actor a = new ActorService().getActorById(id);
        req.setAttribute("actor", a);
        req.getRequestDispatcher("/admin/editActor.jsp").forward(req, resp);
    }
}