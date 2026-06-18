package com.movieapp.dao;

import com.movieapp.vo.Actor;
import java.util.List;

public interface ActorDao {
    List<Actor> getAllActors();
    Actor getActorById(int id);
    int insertActor(Actor actor);
    int updateActor(Actor actor);
    int deleteActor(int id);
}
