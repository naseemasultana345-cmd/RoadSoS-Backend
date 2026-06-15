package com.roadsos.service;

import com.roadsos.entity.User;
import com.roadsos.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class RegisterService {

    @Autowired
    private UserRepository repo;

    public String register(User user) {

        if (repo.findByEmail(user.getEmail()).isPresent()) {
            return "Email already exists";
        }

        repo.save(user);
        return "User registered successfully";
    }
}