package com.movieapp.servlet;

import com.movieapp.service.ActorService;
import com.movieapp.service.DirectorService;
import com.movieapp.service.GenreService;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.*;
import java.io.IOException;

@WebServlet("/PrepareAddMovie")
public class PrepareAddMovieServlet extends HttpServlet {
    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        DirectorService ds = new DirectorService();
        ActorService as = new ActorService();
        GenreService gs = new GenreService();

        req.setAttribute("directors", ds.getAllDirectors());
        req.setAttribute("actors", as.getAllActors());
        req.setAttribute("genres", gs.getAllGenres());
        // carry return URL so user can be redirected back to the page they came from
        String returnUrl = req.getHeader("Referer");
        if (returnUrl != null && !returnUrl.isBlank()) req.setAttribute("returnUrl", returnUrl);
        req.getRequestDispatcher("addMovie.jsp").forward(req, resp);
    }
}
