package com.movieapp.service;

import com.movieapp.daoimpl.DirectorDaoImpl;
import com.movieapp.vo.Director;
import java.util.List;

public class DirectorService {
    public List<Director> getAllDirectors() {
        return new DirectorDaoImpl().getAllDirectors();
    }
    public Director getDirectorById(int id) {
        return new DirectorDaoImpl().getDirectorById(id);
    }
    public int addDirector(Director director) {
        return new DirectorDaoImpl().insertDirector(director);
    }
    public int updateDirector(Director director) {
        return new DirectorDaoImpl().updateDirector(director);
    }
    public int deleteDirector(int id) {
        return new DirectorDaoImpl().deleteDirector(id);
    }
}