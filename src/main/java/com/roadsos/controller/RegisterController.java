package com.roadsos.controller;

import com.roadsos.entity.User;
import com.roadsos.service.RegisterService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/register")
@CrossOrigin("*")
public class RegisterController {

    @Autowired
    private RegisterService service;

    @PostMapping
    public String register(@RequestBody User user) {
        return service.register(user);
    }
}