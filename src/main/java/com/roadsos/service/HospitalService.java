package com.roadsos.service;

import com.roadsos.entity.Hospital;
import com.roadsos.repository.HospitalRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class HospitalService {

    @Autowired
    private HospitalRepository repo;

    public List<Hospital> getAllHospitals() {
        return repo.findAll();
    }

    public List<Hospital> getByCity(String city) {
        return repo.findByCity(city);
    }

    public Hospital addHospital(Hospital hospital) {
        return repo.save(hospital);
    }

    // ✅ NEW: search by name
    public List<Hospital> searchByName(String name) {
        return repo.findByNameContainingIgnoreCase(name);
    }
}