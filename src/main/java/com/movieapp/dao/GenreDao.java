package com.movieapp.dao;

import com.movieapp.vo.Genre;
import java.util.List;

public interface GenreDao {
    List<Genre> getAllGenres();
    Genre getGenreById(int id);
    int insertGenre(Genre genre);
    int updateGenre(Genre genre);
    int deleteGenre(int id);
}
