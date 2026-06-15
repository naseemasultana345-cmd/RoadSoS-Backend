package com.roadsos.repository;

import com.roadsos.entity.Ambulance;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface AmbulanceRepository extends JpaRepository<Ambulance, Long> {

    List<Ambulance> findByCity(String city);

    List<Ambulance> findByNameContainingIgnoreCase(String name);
}