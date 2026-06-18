package com.movieapp.service;

import com.movieapp.daoimpl.MovieDaoImpl;
import com.movieapp.vo.Movie;
import java.util.List;
import java.util.Comparator;
import java.util.stream.Collectors;

public class MovieService {

    public int addMovie(Movie movie, List<Integer> actorIds, List<Integer> genreIds) {
        return new MovieDaoImpl().insertMovie(movie, actorIds, genreIds);
    }

    public int updateMovie(Movie movie, List<Integer> actorIds, List<Integer> genreIds) {
        return new MovieDaoImpl().updateMovie(movie, actorIds, genreIds);
    }

    public int deleteMovie(int movieId) {
        return new MovieDaoImpl().deleteMovie(movieId);
    }

    public Movie getMovieById(int movieId) {
        return new MovieDaoImpl().queryByMovieId(movieId);
    }

    public List<Movie> getAllMovies(String username) {
        return new MovieDaoImpl().queryAllMovies(username);
    }

    public List<Movie> getAllMoviesGlobal() {
        return new MovieDaoImpl().queryAllMoviesGlobal();
    }

    public List<Movie> searchMovies(String keyword, String username) {
        return new MovieDaoImpl().searchMoviesByTitle(keyword, username);
    }

    public List<Movie> advancedSearch(String title, Integer directorId, Integer actorId, Integer genreId,
                                      Integer yearFrom, Integer yearTo, Double ratingFrom, Double ratingTo, String username) {
        return new MovieDaoImpl().advancedSearch(title, directorId, actorId, genreId, yearFrom, yearTo, ratingFrom, ratingTo, username);
    }

    // Return top N movies by rating for a user (highest rating first). Keeps original order for ties.
    public List<Movie> getTopMovies(String username, int limit) {
        List<Movie> all = getAllMovies(username);
        if (all == null || all.isEmpty() || limit <= 0) return java.util.Collections.emptyList();
        return all.stream()
                .sorted(Comparator.comparing((Movie m) -> {
                    // rating is BigDecimal; convert to double for comparison, handle nulls
                    return m.getRating() == null ? java.math.BigDecimal.ZERO : m.getRating();
                }).reversed())
                .limit(limit)
                .collect(Collectors.toList());
    }

    public int deleteAllMoviesForUser(String username) {
        return new MovieDaoImpl().deleteAllMoviesForUser(username);
    }
}
