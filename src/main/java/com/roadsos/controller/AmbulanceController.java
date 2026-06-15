package com.roadsos.controller;

import com.roadsos.entity.Ambulance;
import com.roadsos.service.AmbulanceService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/ambulance")
@CrossOrigin("*")
public class AmbulanceController {

    @Autowired
    private AmbulanceService service;

    @GetMapping
    public List<Ambulance> getAll() {
        return service.getAllAmbulances();
    }

    @GetMapping("/city/{city}")
    public List<Ambulance> getByCity(@PathVariable String city) {
        return service.getByCity(city);
    }

    @GetMapping("/search/{name}")
    public List<Ambulance> search(@PathVariable String name) {
        return service.searchByName(name);
    }

    @PostMapping
    public Ambulance add(@RequestBody Ambulance ambulance) {
        return service.addAmbulance(ambulance);
    }
}