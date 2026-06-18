package com.movieapp.servlet;

import com.movieapp.service.MovieService;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.util.List;

@WebServlet("/AllMovies")
public class AllMoviesServlet extends HttpServlet {
    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        MovieService ms = new MovieService();
        List<?> movies = ms.getAllMoviesGlobal();
        req.setAttribute("movies", movies);
        // build set of current user's movie keys so we can show Owned state on global list
        String username = (String) req.getSession().getAttribute("username");
        java.util.Set<String> myKeys = new java.util.HashSet<>();
        if (username != null) {
            java.util.List<com.movieapp.vo.Movie> myMovies = ms.getAllMovies(username);
            for (com.movieapp.vo.Movie m : myMovies) {
                String key = (m.getTitle() == null ? "" : m.getTitle().trim().toLowerCase()) + "|" + m.getReleaseYear();
                myKeys.add(key);
            }
        }
        req.setAttribute("myMovieKeys", myKeys);
        req.getRequestDispatcher("allMovies.jsp").forward(req, resp);
    }
}
