package com.roadsos.controller;

import com.roadsos.entity.Rescue;
import com.roadsos.service.RescueService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/rescue")
@CrossOrigin(origins = "*")
public class RescueController {

    @Autowired
    private RescueService service;

    @GetMapping
    public List<Rescue> getAll() {
        return service.getAllRescueServices();
    }

    @GetMapping("/city/{city}")
    public List<Rescue> getByCity(@PathVariable String city) {
        return service.getByCity(city);
    }

    @PostMapping
    public Rescue add(@RequestBody Rescue rescue) {
        return service.addRescue(rescue);
    }
}