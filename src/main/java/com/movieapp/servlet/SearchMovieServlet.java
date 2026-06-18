package com.movieapp.servlet;

import com.movieapp.service.MovieService;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.*;
import java.io.IOException;
import java.util.List;

@WebServlet("/SearchMovieServlet")
public class SearchMovieServlet extends HttpServlet {
    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        String username = (String) req.getSession().getAttribute("username");
        String action = req.getParameter("action");
        String keyword = req.getParameter("keyword");
        MovieService ms = new MovieService();
        List<?> movies;

        if ("all".equals(action)) {
            movies = ms.getAllMovies(username);
        } else {
            movies = ms.searchMovies(keyword, username);
        }
        req.setAttribute("movies", movies);
        req.getRequestDispatcher("showMovies.jsp").forward(req, resp);
    }
}
