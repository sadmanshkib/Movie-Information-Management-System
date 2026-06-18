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

@WebServlet("/AddMovieServlet")
public class AddMovieServlet extends HttpServlet {
    protected void processRequest(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        String title = request.getParameter("title");
        String yearStr = request.getParameter("releaseYear");
        String ratingStr = request.getParameter("rating");
        String posterUrl = request.getParameter("posterUrl");
        String description = request.getParameter("description");
        String directorIdStr = request.getParameter("directorId");
        String username = (String) request.getSession().getAttribute("username");

        // Basic validation
        if (title == null || title.trim().isEmpty()) {
            request.setAttribute("msg", "Title is required.");
            request.getRequestDispatcher("addMovie.jsp").forward(request, response);
            return;
        }

        int year = 0;
        try {
            if (yearStr != null && !yearStr.trim().isEmpty()) {
                year = Integer.parseInt(yearStr.trim());
            }
        } catch (NumberFormatException e) {
            request.setAttribute("msg", "Invalid release year.");
            request.getRequestDispatcher("addMovie.jsp").forward(request, response);
            return;
        }

        BigDecimal rating = BigDecimal.ZERO;
        try {
            if (ratingStr != null && !ratingStr.trim().isEmpty()) {
                rating = new BigDecimal(ratingStr.trim());
            }
        } catch (NumberFormatException e) {
            request.setAttribute("msg", "Invalid rating value.");
            request.getRequestDispatcher("addMovie.jsp").forward(request, response);
            return;
        }

        int directorId = 0;
        try {
            if (directorIdStr != null && !directorIdStr.trim().isEmpty()) {
                directorId = Integer.parseInt(directorIdStr.trim());
            }
        } catch (NumberFormatException e) {
            request.setAttribute("msg", "Invalid director selection.");
            request.getRequestDispatcher("addMovie.jsp").forward(request, response);
            return;
        }

        String[] actorIdsStr = request.getParameterValues("actorIds");
        String[] genreIdsStr = request.getParameterValues("genreIds");
        List<Integer> actorIds = (actorIdsStr != null) ?
                Arrays.stream(actorIdsStr)
                        .filter(s -> s != null && !s.isEmpty() && s.matches("\\d+"))
                        .map(Integer::parseInt)
                        .collect(Collectors.toList()) : List.of();
        List<Integer> genreIds = (genreIdsStr != null) ?
                Arrays.stream(genreIdsStr)
                        .filter(s -> s != null && !s.isEmpty() && s.matches("\\d+"))
                        .map(Integer::parseInt)
                        .collect(Collectors.toList()) : List.of();

        // Ensure user is logged in
        if (username == null || username.trim().isEmpty()) {
            request.setAttribute("msg", "Please login before adding a movie.");
            request.getRequestDispatcher("login.jsp").forward(request, response);
            return;
        }

        Movie movie = new Movie();
        movie.setTitle(title);
        movie.setReleaseYear(year);
        movie.setRating(rating);
        movie.setPosterUrl(posterUrl);
        movie.setDescription(description);
        movie.setDirectorId(directorId);
        movie.setUsername(username);

        MovieService ms = new MovieService();
        int i = ms.addMovie(movie, actorIds, genreIds);
        if (i == -1) {
            // duplicate movie detected - show popup on add page
            request.setAttribute("duplicate", true);
            request.setAttribute("dupMsg", "This movie already exists in your collection.");
            // reload selection lists
            request.setAttribute("directors", new com.movieapp.service.DirectorService().getAllDirectors());
            request.setAttribute("actors", new com.movieapp.service.ActorService().getAllActors());
            request.setAttribute("genres", new com.movieapp.service.GenreService().getAllGenres());
            request.getRequestDispatcher("addMovie.jsp").forward(request, response);
        } else {
            request.setAttribute("msg", i + " movie added successfully!");
            // keep user on the same page after action
            String returnUrl = request.getParameter("returnUrl");
            if (returnUrl == null || returnUrl.isBlank()) {
                returnUrl = request.getHeader("Referer");
            }
            if (returnUrl != null && !returnUrl.isBlank()) request.setAttribute("returnUrl", returnUrl);
            request.getRequestDispatcher("afterEdit.jsp").forward(request, response);
        }
    }
    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        processRequest(req, resp);
    }
}
