package com.movieapp.service;

import com.movieapp.daoimpl.GenreDaoImpl;
import com.movieapp.vo.Genre;
import java.util.List;

public class GenreService {
    public List<Genre> getAllGenres() {
        return new GenreDaoImpl().getAllGenres();
    }
    public Genre getGenreById(int id) {
        return new GenreDaoImpl().getGenreById(id);
    }
    public int addGenre(Genre genre) {
        return new GenreDaoImpl().insertGenre(genre);
    }
    public int updateGenre(Genre genre) {
        return new GenreDaoImpl().updateGenre(genre);
    }
    public int deleteGenre(int id) {
        return new GenreDaoImpl().deleteGenre(id);
    }
}
