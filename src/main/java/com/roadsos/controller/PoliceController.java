package com.roadsos.controller;

import com.roadsos.entity.Police;
import com.roadsos.service.PoliceService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/police")
@CrossOrigin(origins = "*")
public class PoliceController {

    @Autowired
    private PoliceService service;

    @GetMapping
    public List<Police> getAll() {
        return service.getAllPoliceStations();
    }

    @GetMapping("/city/{city}")
    public List<Police> getByCity(@PathVariable String city) {
        return service.getByCity(city);
    }

    @PostMapping
    public Police add(@RequestBody Police police) {
        return service.addPoliceStation(police);
    }
}