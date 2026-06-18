package com.movieapp.servlet;

import com.movieapp.service.ActorService;
import com.movieapp.vo.Actor;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.*;
import java.io.IOException;

@WebServlet("/admin/ActorUpdateServlet")
public class ActorUpdateServlet extends HttpServlet {
    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        int id = Integer.parseInt(req.getParameter("id"));
        String name = req.getParameter("name");
        Actor a = new Actor();
        a.setActorId(id);
        a.setName(name);
        int i = new ActorService().updateActor(a);
        req.setAttribute("msg", i + " actor updated.");
        resp.sendRedirect("ActorListServlet");
    }
}