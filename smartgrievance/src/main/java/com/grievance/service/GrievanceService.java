package com.grievance.service;

import com.grievance.model.Grievance;
import com.grievance.repository.GrievanceRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class GrievanceService {

    @Autowired
    private GrievanceRepository repository;

    // SUBMIT
    public Grievance submitGrievance(Grievance grievance) {
        grievance.setStatus("SUBMITTED");
        return repository.save(grievance);
    }

    // GET ALL
    public List<Grievance> getAllGrievances() {
        return repository.findAll();
    }

    // ✅ GET BY ID (FOR STATUS CHECK)
    public Grievance getById(Long id) {
        return repository.findById(id).orElse(null);
    }

    // MARK RESOLVED
    public Grievance markResolved(Long id) {
        Grievance g = repository.findById(id).orElse(null);
        if (g != null) {
            g.setStatus("RESOLVED");
            return repository.save(g);
        }
        return null;
    }
}
