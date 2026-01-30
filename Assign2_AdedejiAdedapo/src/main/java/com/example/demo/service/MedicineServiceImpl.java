package com.example.demo.service;

import java.util.ArrayList;
import java.util.List;

import org.springframework.stereotype.Service;

import com.example.demo.model.Medicine;

@Service
public class MedicineServiceImpl implements MedicineService {

    private final List<Medicine> medicines = new ArrayList<>();

    public MedicineServiceImpl() {
        medicines.add(new Medicine(1, "Paracetamol", "Pain relief", "10", "2026-12-31"));
        medicines.add(new Medicine(2, "Amoxicillin", "Antibiotic", "25", "2026-10-01"));
    }

    @Override
    public List<Medicine> findAll() { return medicines; }

    @Override
    public Medicine findById(int id) {
        return medicines.stream().filter(m -> m.getId() == id).findFirst().orElse(null);
    }

    @Override
    public String add(Medicine medicine) {
        boolean exists = medicines.stream().anyMatch(m -> m.getId() == medicine.getId());
        if (exists) return "Medicine with this id already exists";
        medicines.add(medicine);
        return "Medicine added";
    }

    @Override
    public String update(int id, Medicine updated) {
        for (int i = 0; i < medicines.size(); i++) {
            if (medicines.get(i).getId() == id) {
                updated.setId(id);
                medicines.set(i, updated);
                return "Medicine updated";
            }
        }
        return "Medicine not found";
    }

    @Override
    public String delete(int id) {
        boolean removed = medicines.removeIf(m -> m.getId() == id);
        return removed ? "Medicine deleted" : "Medicine not found";
    }
}
