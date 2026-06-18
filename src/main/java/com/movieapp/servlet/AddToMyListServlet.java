package com.movieapp.servlet;

import com.movieapp.service.MovieService;
import com.movieapp.vo.Movie;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

@WebServlet("/AddToMyList")
public class AddToMyListServlet extends HttpServlet {
    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        HttpSession session = req.getSession(false);
        if (session == null || session.getAttribute("username") == null) {
            resp.sendRedirect(req.getContextPath() + "/login.jsp");
            return;
        }
        String username = (String) session.getAttribute("username");
        String movieIdStr = req.getParameter("movieId");
        if (movieIdStr == null || movieIdStr.isBlank()) {
            resp.sendRedirect(req.getContextPath() + "/AllMovies?msg=missingId");
            return;
        }
        int movieId = Integer.parseInt(movieIdStr);
        MovieService ms = new MovieService();
        Movie m = ms.getMovieById(movieId);
        if (m == null) {
            resp.sendRedirect(req.getContextPath() + "/AllMovies?msg=notfound");
            return;
        }
        // prepare a copy for the current user
        Movie copy = new Movie();
        copy.setTitle(m.getTitle());
        copy.setReleaseYear(m.getReleaseYear());
        copy.setRating(m.getRating());
        copy.setPosterUrl(m.getPosterUrl());
        copy.setDescription(m.getDescription());
        copy.setDirectorId(m.getDirectorId());
        copy.setUsername(username);
        // actor and genre ids
        List<Integer> actorIds = new ArrayList<>();
        if (m.getActors() != null) for (com.movieapp.vo.Actor a : m.getActors()) actorIds.add(a.getActorId());
        List<Integer> genreIds = new ArrayList<>();
        if (m.getGenres() != null) for (com.movieapp.vo.Genre g : m.getGenres()) genreIds.add(g.getGenreId());

        int res = ms.addMovie(copy, actorIds, genreIds);
        String returnUrl = req.getParameter("returnUrl");
        if (returnUrl == null || returnUrl.isBlank()) {
            returnUrl = req.getHeader("Referer");
        }

        // normalize return target: if it points to a JSP, map to the servlet that prepares that page
        String target = null;
        if (returnUrl != null && !returnUrl.isBlank()) {
            String lower = returnUrl.toLowerCase();
            if (lower.contains("allmovies.jsp") || lower.contains("/allmovies")) {
                target = req.getContextPath() + "/AllMovies";
            } else if (lower.contains("showmovies.jsp") || lower.contains("/showmovies")) {
                // prefer SearchMovieServlet to render the page
                target = req.getContextPath() + "/SearchMovieServlet?action=all";
            } else if (lower.contains("index.jsp") || lower.endsWith("/")) {
                target = req.getContextPath() + "/index.jsp";
            } else {
                // assume it's a servlet or full URL; keep as-is
                target = returnUrl;
            }
        }

        if (res > 0) {
            if (target != null && !target.isBlank()) resp.sendRedirect(target + (target.contains("?") ? "&" : "?") + "msg=added");
            else resp.sendRedirect(req.getContextPath() + "/AllMovies?msg=added");
        } else if (res == -1) {
            if (target != null && !target.isBlank()) resp.sendRedirect(target + (target.contains("?") ? "&" : "?") + "msg=duplicate");
            else resp.sendRedirect(req.getContextPath() + "/AllMovies?msg=duplicate");
        } else {
            if (target != null && !target.isBlank()) resp.sendRedirect(target + (target.contains("?") ? "&" : "?") + "msg=error");
            else resp.sendRedirect(req.getContextPath() + "/AllMovies?msg=error");
        }
    }
}
