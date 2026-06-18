package com.movieapp.dao;

import com.movieapp.vo.Director;
import java.util.List;

public interface DirectorDao {
    List<Director> getAllDirectors();
    Director getDirectorById(int id);
    int insertDirector(Director director);
    int updateDirector(Director director);
    int deleteDirector(int id);
}