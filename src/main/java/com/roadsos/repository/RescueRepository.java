package com.roadsos.repository;

import com.roadsos.entity.Rescue;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface RescueRepository extends JpaRepository<Rescue, Long> {

    List<Rescue> findByCity(String city);

}