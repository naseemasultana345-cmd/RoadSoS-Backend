package com.roadsos.service;

import com.roadsos.entity.User;
import com.roadsos.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.Optional;

@Service
public class LoginService {

    @Autowired
    private UserRepository repo;

    public User login(String email, String password) {

        Optional<User> userOpt = repo.findByEmail(email);

        if (userOpt.isEmpty()) {
            return null;
        }

        User user = userOpt.get();

        if (!user.getPassword().equals(password)) {
            return null;
        }

        user.setPassword(null);

        return user;
    }
}