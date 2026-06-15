package com.roadsos.service;

import com.roadsos.entity.Police;
import com.roadsos.repository.PoliceRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class PoliceService {

    @Autowired
    private PoliceRepository repo;

    public List<Police> getAllPoliceStations() {
        return repo.findAll();
    }

    public List<Police> getByCity(String city) {
        return repo.findByCity(city);
    }

    public Police addPoliceStation(Police police) {
        return repo.save(police);
    }
}