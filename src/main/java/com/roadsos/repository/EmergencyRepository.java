package com.roadsos.repository;

import com.roadsos.entity.EmergencyRequest;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface EmergencyRepository extends JpaRepository<EmergencyRequest, Long> {

    List<EmergencyRequest> findByStatus(String status);

    List<EmergencyRequest> findByUserId(Long userId);

}