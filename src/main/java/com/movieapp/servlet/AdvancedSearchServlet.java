package com.movieapp.servlet;

import com.movieapp.service.ActorService;
import com.movieapp.service.DirectorService;
import com.movieapp.service.GenreService;
import com.movieapp.service.MovieService;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.*;
import java.io.IOException;
import java.util.List;

@WebServlet("/AdvancedSearchServlet")
public class AdvancedSearchServlet extends HttpServlet {
    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        // Show the search form
        req.setAttribute("directors", new DirectorService().getAllDirectors());
        req.setAttribute("actors", new ActorService().getAllActors());
        req.setAttribute("genres", new GenreService().getAllGenres());
        req.getRequestDispatcher("searchForm.jsp").forward(req, resp);
    }

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        String username = (String) req.getSession().getAttribute("username");
        String title = req.getParameter("title");
        String directorIdStr = req.getParameter("directorId");
        String actorIdStr = req.getParameter("actorId");
        String genreIdStr = req.getParameter("genreId");
        String yearFromStr = req.getParameter("yearFrom");
        String yearToStr = req.getParameter("yearTo");
        String ratingFromStr = req.getParameter("ratingFrom");
        String ratingToStr = req.getParameter("ratingTo");

        Integer directorId = (directorIdStr != null && !directorIdStr.isEmpty()) ? Integer.parseInt(directorIdStr) : null;
        Integer actorId = (actorIdStr != null && !actorIdStr.isEmpty()) ? Integer.parseInt(actorIdStr) : null;
        Integer genreId = (genreIdStr != null && !genreIdStr.isEmpty()) ? Integer.parseInt(genreIdStr) : null;
        Integer yearFrom = (yearFromStr != null && !yearFromStr.isEmpty()) ? Integer.parseInt(yearFromStr) : null;
        Integer yearTo = (yearToStr != null && !yearToStr.isEmpty()) ? Integer.parseInt(yearToStr) : null;
        Double ratingFrom = (ratingFromStr != null && !ratingFromStr.isEmpty()) ? Double.parseDouble(ratingFromStr) : null;
        Double ratingTo = (ratingToStr != null && !ratingToStr.isEmpty()) ? Double.parseDouble(ratingToStr) : null;

        MovieService ms = new MovieService();
        List<?> results = ms.advancedSearch(title, directorId, actorId, genreId, 
                                            yearFrom, yearTo, ratingFrom, ratingTo, username);
        req.setAttribute("movies", results);
        req.getRequestDispatcher("showMovies.jsp").forward(req, resp);
    }
}