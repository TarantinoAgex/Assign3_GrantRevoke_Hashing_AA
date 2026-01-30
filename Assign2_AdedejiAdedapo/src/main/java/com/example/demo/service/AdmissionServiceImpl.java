package com.example.demo.service;

import java.util.ArrayList;
import java.util.List;

import org.springframework.stereotype.Service;

import com.example.demo.model.Admission;

@Service
public class AdmissionServiceImpl implements AdmissionService {

    private final List<Admission> admissions = new ArrayList<>();

    public AdmissionServiceImpl() {
        admissions.add(new Admission(1, "2026-01-27", "John Doe", "Fever and headache"));
        admissions.add(new Admission(2, "2026-01-28", "Jane Smith", "Routine check"));
    }

    @Override
    public List<Admission> findAll() { return admissions; }

    @Override
    public Admission findById(int id) {
        return admissions.stream().filter(a -> a.getId() == id).findFirst().orElse(null);
    }

    @Override
    public String add(Admission admission) {
        boolean exists = admissions.stream().anyMatch(a -> a.getId() == admission.getId());
        if (exists) return "Admission with this id already exists";
        admissions.add(admission);
        return "Admission added";
    }

    @Override
    public String update(int id, Admission updated) {
        for (int i = 0; i < admissions.size(); i++) {
            if (admissions.get(i).getId() == id) {
                updated.setId(id);
                admissions.set(i, updated);
                return "Admission updated";
            }
        }
        return "Admission not found";
    }

    @Override
    public String delete(int id) {
        boolean removed = admissions.removeIf(a -> a.getId() == id);
        return removed ? "Admission deleted" : "Admission not found";
    }
}
