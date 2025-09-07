package com.example.kata.pp2.dao;


import com.example.kata.pp2.model.User;

import java.util.List;

public interface UserDao {
    void saveUser(User user);
    List<User> getAllUsers();
    User getUserById(Long id);
    void editUser(User user);
    void deleteUser(Long id);
}
