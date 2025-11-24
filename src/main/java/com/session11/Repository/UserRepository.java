package com.session11.Repository;

import com.session11.Model.User;

import java.util.List;

public interface UserRepository {
    List<User> findAll();
    boolean add(User user);
    User findById(int id);
    boolean delete(int id);
    boolean update(User user);
}
