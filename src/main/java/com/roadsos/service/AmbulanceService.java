package com.roadsos.service;

import com.roadsos.entity.Ambulance;
import com.roadsos.repository.AmbulanceRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class AmbulanceService {

    @Autowired
    private AmbulanceRepository repo;

    public List<Ambulance> getAllAmbulances() {
        return repo.findAll();
    }

    public List<Ambulance> getByCity(String city) {
        return repo.findByCity(city);
    }

    public List<Ambulance> searchByName(String name) {
        return repo.findByNameContainingIgnoreCase(name);
    }

    public Ambulance addAmbulance(Ambulance ambulance) {
        return repo.save(ambulance);
    }
}