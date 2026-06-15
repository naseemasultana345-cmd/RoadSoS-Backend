package com.roadsos.controller;

import com.roadsos.dto.LoginRequest;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/admin")
@CrossOrigin("*")
public class AdminController {

    @PostMapping("/login")
    public String login(@RequestBody LoginRequest req) {

        if (req.getEmail().equals("admin@gmail.com")
                && req.getPassword().equals("admin123")) {
            return "SUCCESS";
        }

        return "FAIL";
    }
}