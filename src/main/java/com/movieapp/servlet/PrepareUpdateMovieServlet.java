package com.movieapp.servlet;

import com.movieapp.service.*;
import com.movieapp.vo.Movie;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.*;
import java.io.IOException;

@WebServlet("/PrepareUpdateMovie")
public class PrepareUpdateMovieServlet extends HttpServlet {
    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        int movieId = Integer.parseInt(req.getParameter("id"));
        MovieService ms = new MovieService();
        Movie movie = ms.getMovieById(movieId);
        req.setAttribute("movie", movie);
        req.setAttribute("directors", new DirectorService().getAllDirectors());
        req.setAttribute("actors", new ActorService().getAllActors());
        req.setAttribute("genres", new GenreService().getAllGenres());
        // carry returnUrl so update form can redirect back after saving
        String returnUrl = req.getHeader("Referer");
        if (returnUrl != null && !returnUrl.isBlank()) req.setAttribute("returnUrl", returnUrl);
        req.getRequestDispatcher("updateMovie.jsp").forward(req, resp);
    }
}
