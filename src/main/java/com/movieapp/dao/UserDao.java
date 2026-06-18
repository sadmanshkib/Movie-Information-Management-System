package com.movieapp.dao;

import com.movieapp.vo.User;

public interface UserDao {
    User queryByUsername(String username);
    boolean queryByUsernameAndPassword(String username, String password);
    void insertUser(User user);
    int deleteUser(String username);
}
