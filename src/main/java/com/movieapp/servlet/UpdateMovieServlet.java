package com.movieapp.servlet;

import com.movieapp.service.MovieService;
import com.movieapp.vo.Movie;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.*;
import java.io.IOException;
import java.math.BigDecimal;
import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;

@WebServlet("/UpdateMovieServlet")
public class UpdateMovieServlet extends HttpServlet {
    protected void processRequest(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {
        int movieId = Integer.parseInt(req.getParameter("movieId"));
        String title = req.getParameter("title");
        int year = Integer.parseInt(req.getParameter("releaseYear"));
        BigDecimal rating = new BigDecimal(req.getParameter("rating"));
        String posterUrl = req.getParameter("posterUrl");
        String description = req.getParameter("description");
        int directorId = Integer.parseInt(req.getParameter("directorId"));
        String username = (String) req.getSession().getAttribute("username");

        String[] actorIdsStr = req.getParameterValues("actorIds");
        String[] genreIdsStr = req.getParameterValues("genreIds");
        List<Integer> actorIds = (actorIdsStr != null) ?
                Arrays.stream(actorIdsStr).map(Integer::parseInt).collect(Collectors.toList()) : List.of();
        List<Integer> genreIds = (genreIdsStr != null) ?
                Arrays.stream(genreIdsStr).map(Integer::parseInt).collect(Collectors.toList()) : List.of();

        Movie movie = new Movie();
        movie.setMovieId(movieId);
        movie.setTitle(title);
        movie.setReleaseYear(year);
        movie.setRating(rating);
        movie.setPosterUrl(posterUrl);
        movie.setDescription(description);
        movie.setDirectorId(directorId);
        movie.setUsername(username);

        MovieService ms = new MovieService();
        int i = ms.updateMovie(movie, actorIds, genreIds);
        req.setAttribute("msg", i + " movie updated!");
        String returnUrl = req.getParameter("returnUrl");
        if (returnUrl == null || returnUrl.isBlank()) {
            returnUrl = req.getHeader("Referer");
        }
        if (returnUrl != null && !returnUrl.isBlank()) req.setAttribute("returnUrl", returnUrl);
        req.getRequestDispatcher("afterEdit.jsp").forward(req, resp);
    }
    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        processRequest(req, resp);
    }
}
