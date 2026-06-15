package com.roadsos.repository;

import com.roadsos.entity.Police;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface PoliceRepository extends JpaRepository<Police, Long> {

    List<Police> findByCity(String city);

}