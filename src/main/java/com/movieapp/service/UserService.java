package com.movieapp.service;

import com.movieapp.daoimpl.UserDaoImpl;
import com.movieapp.vo.User;

public class UserService {

    // Check if username already exists in database
    public boolean validateUser(User user) {
        UserDaoImpl dao = new UserDaoImpl();
        return dao.queryByUsername(user.getUsername()) != null;
    }

    // Check if username AND password match
    public boolean login(User user) {
        UserDaoImpl dao = new UserDaoImpl();
        return dao.queryByUsernameAndPassword(user.getUsername(), user.getUserpass());
    }

    // Register a new user
    public void register(User user) {
        UserDaoImpl dao = new UserDaoImpl();
        dao.insertUser(user);
    }

    // Delete a user and their movies
    public int deleteUser(String username) {
        UserDaoImpl dao = new UserDaoImpl();
        return dao.deleteUser(username);
    }
}
