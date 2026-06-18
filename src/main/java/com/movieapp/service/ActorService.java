package com.movieapp.service;

import com.movieapp.daoimpl.ActorDaoImpl;
import com.movieapp.vo.Actor;
import java.util.List;

public class ActorService {

    public List<Actor> getAllActors() {
        return new ActorDaoImpl().getAllActors();
    }

    public Actor getActorById(int id) {
        return new ActorDaoImpl().getActorById(id);
    }

    public int addActor(Actor actor) {
        return new ActorDaoImpl().insertActor(actor);
    }

    public int updateActor(Actor actor) {
        return new ActorDaoImpl().updateActor(actor);
    }

    public int deleteActor(int id) {
        return new ActorDaoImpl().deleteActor(id);
    }
}
