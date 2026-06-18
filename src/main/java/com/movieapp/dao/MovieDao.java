package com.movieapp.dao;

import com.movieapp.vo.Movie;
import java.util.List;

public interface MovieDao {
    int insertMovie(Movie movie, List<Integer> actorIds, List<Integer> genreIds);
    int updateMovie(Movie movie, List<Integer> actorIds, List<Integer> genreIds);
    int deleteMovie(int movieId);
    Movie queryByMovieId(int movieId);
    List<Movie> queryAllMovies(String username);
    List<Movie> searchMoviesByTitle(String keyword, String username);
    List<Movie> advancedSearch(String title, Integer directorId, Integer actorId, Integer genreId,
                               Integer yearFrom, Integer yearTo, Double ratingFrom, Double ratingTo, String username);
    List<Movie> queryAllMoviesGlobal();
}
