package com.roadsos.service;

import com.roadsos.entity.EmergencyRequest;
import com.roadsos.repository.EmergencyRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;

@Service
public class EmergencyService {

    @Autowired
    private EmergencyRepository repo;

    // CREATE SOS
    public EmergencyRequest createSOS(EmergencyRequest request) {

        request.setType("SOS");
        request.setStatus("ACTIVE");
        request.setCreatedAt(LocalDateTime.now());

        return repo.save(request);
    }

    // GET ALL SOS
    public List<EmergencyRequest> getAllSOS() {

        return repo.findAll();

    }

    // GET ACTIVE SOS
    public List<EmergencyRequest> getActiveSOS() {

        return repo.findByStatus("ACTIVE");

    }

    // GET USER SOS HISTORY
    public List<EmergencyRequest> getUserSOS(Long userId) {

        return repo.findByUserId(userId);

    }

    // UPDATE SOS STATUS
    public EmergencyRequest updateStatus(Long id, String status) {

        EmergencyRequest req =
                repo.findById(id).orElse(null);

        if (req != null) {

            req.setStatus(status);

            return repo.save(req);
        }

        return null;
    }
}