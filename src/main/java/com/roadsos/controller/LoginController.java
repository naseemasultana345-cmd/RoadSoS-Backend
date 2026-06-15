package com.roadsos.controller;

import com.roadsos.entity.User;
import com.roadsos.service.LoginService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/login")
@CrossOrigin("*")
public class LoginController {

    @Autowired
    private LoginService service;

    @PostMapping
    public Object login(@RequestBody User user) {

        User loggedUser =
                service.login(
                        user.getEmail(),
                        user.getPassword()
                );

        if (loggedUser == null) {
            return "Invalid Credentials";
        }

        return loggedUser;
    }
}