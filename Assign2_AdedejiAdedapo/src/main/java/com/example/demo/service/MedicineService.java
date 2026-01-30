package com.example.demo.service;

import java.util.List;
import com.example.demo.model.Medicine;

public interface MedicineService {
    List<Medicine> findAll();
    Medicine findById(int id);
    String add(Medicine medicine);
    String update(int id, Medicine medicine);
    String delete(int id);
}
