package com.example.demo.service;

import org.springframework.stereotype.Service;
import org.springframework.beans.factory.annotation.Autowired;

import java.util.Optional;

import com.example.demo.repository.UserRepository;
import com.example.demo.model.User;

@Service
public class AuthService {

    @Autowired
    private UserRepository repo;

    public String signup(User user) {
        if (repo.findByEmail(user.getEmail()).isPresent()) {
            return "User already exists";
        }

        repo.save(user);
        return "Signup successful";
    }

    public String login(String email, String password) {
        Optional<User> user = repo.findByEmail(email);

        if (user.isPresent() && user.get().getPassword().equals(password)) {
            return "Login success";
        }

        return "Invalid credentials";
    }
}