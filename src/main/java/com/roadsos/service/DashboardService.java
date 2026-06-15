package com.roadsos.service;

import com.roadsos.dto.DashboardResponse;
import com.roadsos.repository.EmergencyRepository;
import com.roadsos.repository.HospitalRepository;
import com.roadsos.repository.UserRepository;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class DashboardService {

    @Autowired
    private UserRepository userRepository;

    @Autowired
    private HospitalRepository hospitalRepository;

    @Autowired
    private EmergencyRepository emergencyRepository;

    public DashboardResponse getDashboardData() {

        long totalUsers = userRepository.count();

        long totalHospitals =
                hospitalRepository.count();

        long totalSOS =
                emergencyRepository.count();

        long activeSOS =
                emergencyRepository
                        .findByStatus("ACTIVE")
                        .size();

        long resolvedSOS =
                emergencyRepository
                        .findByStatus("RESOLVED")
                        .size();

        return new DashboardResponse(
                totalUsers,
                totalHospitals,
                totalSOS,
                activeSOS,
                resolvedSOS
        );
    }
}