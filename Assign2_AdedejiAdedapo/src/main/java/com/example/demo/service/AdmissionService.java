package com.example.demo.service;

import java.util.List;
import com.example.demo.model.Admission;

public interface AdmissionService {
    List<Admission> findAll();
    Admission findById(int id);
    String add(Admission admission);
    String update(int id, Admission admission);
    String delete(int id);
}
