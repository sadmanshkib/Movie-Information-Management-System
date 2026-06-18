package com.movieapp.servlet;

import com.movieapp.service.DirectorService;
import com.movieapp.vo.Director;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.*;
import java.io.IOException;

@WebServlet("/admin/DirectorAddServlet")
public class DirectorAddServlet extends HttpServlet {
    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        String name = req.getParameter("name");
        Director d = new Director();
        d.setName(name);
        int i = new DirectorService().addDirector(d);
        req.setAttribute("msg", i + " director added.");
        String returnUrl = req.getParameter("returnUrl");
        if (returnUrl == null || returnUrl.isBlank()) returnUrl = req.getHeader("Referer");
        if (i > 0) {
            if (returnUrl != null && !returnUrl.isBlank()) resp.sendRedirect(returnUrl);
            else resp.sendRedirect(req.getContextPath() + "/admin/DirectorListServlet");
        } else {
            req.setAttribute("error", "Failed to add director.");
            req.getRequestDispatcher("/admin/addDirector.jsp").forward(req, resp);
        }
    }
}