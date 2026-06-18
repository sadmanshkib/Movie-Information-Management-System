package com.movieapp.servlet;

import com.movieapp.service.MovieService;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.*;
import java.io.IOException;

@WebServlet("/DeleteMovieServlet")
public class DeleteMovieServlet extends HttpServlet {
    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        int movieId = Integer.parseInt(req.getParameter("id"));
        MovieService ms = new MovieService();
        int i = ms.deleteMovie(movieId);
        req.setAttribute("msg", i + " movie deleted.");
        String returnUrl = req.getParameter("returnUrl");
        if (returnUrl == null || returnUrl.isBlank()) {
            returnUrl = req.getHeader("Referer");
        }
        if (returnUrl != null && !returnUrl.isBlank()) req.setAttribute("returnUrl", returnUrl);
        req.getRequestDispatcher("afterEdit.jsp").forward(req, resp);
    }
}
