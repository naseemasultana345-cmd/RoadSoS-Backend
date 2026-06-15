package com.roadsos.service;

import com.roadsos.entity.Rescue;
import com.roadsos.repository.RescueRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class RescueService {

    @Autowired
    private RescueRepository repo;

    public List<Rescue> getAllRescueServices() {
        return repo.findAll();
    }

    public List<Rescue> getByCity(String city) {
        return repo.findByCity(city);
    }

    public Rescue addRescue(Rescue rescue) {
        return repo.save(rescue);
    }
}