package com.roadsos.repository;

import com.roadsos.entity.Hospital;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

public interface HospitalRepository extends JpaRepository<Hospital, Long> {

    List<Hospital> findByCity(String city);

    // ✅ NEW: search by name
    List<Hospital> findByNameContainingIgnoreCase(String name);
}