package com.roadsos.controller;

import com.roadsos.entity.Hospital;
import com.roadsos.service.HospitalService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/hospitals")
@CrossOrigin(origins = "*")
public class HospitalController {

    @Autowired
    private HospitalService service;

    // GET ALL
    @GetMapping
    public List<Hospital> getAll() {
        return service.getAllHospitals();
    }

    // GET BY CITY
    @GetMapping("/city/{city}")
    public List<Hospital> getByCity(@PathVariable String city) {
        return service.getByCity(city);
    }

    // ✅ NEW: SEARCH BY NAME
    @GetMapping("/search/{name}")
    public List<Hospital> searchByName(@PathVariable String name) {
        return service.searchByName(name);
    }

    // ADD HOSPITAL
    @PostMapping
    public Hospital add(@RequestBody Hospital hospital) {
        return service.addHospital(hospital);
    }
}