package com.movieapp.servlet;

import com.movieapp.service.ActorService;
import com.movieapp.vo.Actor;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.*;
import java.io.IOException;

@WebServlet("/admin/ActorAddServlet")
public class ActorAddServlet extends HttpServlet {
    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        String name = req.getParameter("name");
        Actor a = new Actor();
        a.setName(name);
        int i = new ActorService().addActor(a);
        
        String returnUrl = req.getParameter("returnUrl");
        if (returnUrl == null || returnUrl.isBlank()) returnUrl = req.getHeader("Referer");
        
        if (i > 0) {
            if (returnUrl != null && !returnUrl.isBlank()) {
                resp.sendRedirect(returnUrl);
            } else {
                resp.sendRedirect(req.getContextPath() + "/admin/ActorListServlet");
            }
        } else {
            req.setAttribute("error", "Failed to add actor.");
            req.getRequestDispatcher("/admin/addActor.jsp").forward(req, resp);
        }
    }
}