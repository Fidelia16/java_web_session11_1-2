package com.session11.Service;

import com.session11.Model.User;

import java.util.List;

public interface UserService {
    List<User> findAll();
    boolean checkUser(String username, String password);
    boolean add(User user);
    boolean delete(int id);
    boolean update(User user);
    User findById(int id);
}
