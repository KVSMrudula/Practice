package com.example.loginapp.service;

import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.loginapp.entity.User;
import com.example.loginapp.repository.UserRepository;

@Service
public class LoginService {

    @Autowired
    private UserRepository userRepository;

    public String registerUser(User user) {
        if (userRepository.existsByEmail(user.getEmail())) {
            return "Email already exists";
        }

        if (userRepository.existsByName(user.getName())) {
            return "Username already exists";
        }

        userRepository.save(user);
        return "Registration successful";
    }

    public boolean validateLogin(String name, String password) {
        Optional<User> user = userRepository.findByNameAndPassword(name, password);
        return user.isPresent();
    }

    public User getUserByName(String name) {
        return userRepository.findByName(name).orElse(null);
    }
}