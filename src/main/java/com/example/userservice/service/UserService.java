package com.example.userservice.service;

import com.example.userservice.entity.User;

public interface UserService {

    User registerUser(User user);

    String loginUser(String email, String password);

    User getUserById(Long id);

    User updateUser(Long id, User user);

    void deleteUser(Long id);
}