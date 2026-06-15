package com.roadsos.controller;

import com.roadsos.entity.EmergencyRequest;
import com.roadsos.service.EmergencyService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/emergency")
@CrossOrigin("*")
public class EmergencyController {

    @Autowired
    private EmergencyService service;

    // CREATE SOS

    @PostMapping("/sos")
    public EmergencyRequest sendSOS(
            @RequestBody EmergencyRequest request) {

        return service.createSOS(request);

    }

    // GET ALL SOS

    @GetMapping("/all")
    public List<EmergencyRequest> getAllSOS() {

        return service.getAllSOS();

    }

    // GET ACTIVE SOS

    @GetMapping("/active")
    public List<EmergencyRequest> getActiveSOS() {

        return service.getActiveSOS();

    }

    // GET USER SOS HISTORY

    @GetMapping("/user/{userId}")
    public List<EmergencyRequest> getUserSOS(
            @PathVariable Long userId) {

        return service.getUserSOS(userId);

    }

    // UPDATE STATUS

    @PutMapping("/status/{id}")
    public EmergencyRequest updateStatus(
            @PathVariable Long id,
            @RequestParam String status) {

        return service.updateStatus(id, status);

    }
}