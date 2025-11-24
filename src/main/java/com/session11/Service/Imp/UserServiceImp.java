package com.session11.Service.Imp;

import com.session11.Model.User;
import com.session11.Repository.UserRepository;
import com.session11.Service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class UserServiceImp implements UserService {
    @Autowired
    private UserRepository userRepository;
    @Override
    public List<User> findAll() {
        return userRepository.findAll();
    }

    @Override
    public boolean checkUser(String name, String password) {
        List<User> users = userRepository.findAll();
        return users.stream()
                .anyMatch(user -> user.getName().equals(name) &&
                        user.getPassword().equals(password));
    }

    @Override
    public boolean add(User user) {
        boolean result= userRepository.add(user);
        if (result){
            return true;
        }
        return false;
    }

    @Override
    public boolean delete(int id) {
        boolean result= userRepository.delete(id);
        if (result){
            return true;
        }return false;
    }

    @Override
    public boolean update(User user) {
        boolean result= userRepository.update(user);
        if (result){
            return true;
        }return false;
    }

    @Override
    public User findById(int id) {
        return userRepository.findById(id);
    }
}
