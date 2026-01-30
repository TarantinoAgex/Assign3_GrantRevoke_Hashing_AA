package com.example.demo.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import com.example.demo.model.Medicine;
import com.example.demo.service.MedicineService;

@RestController
@RequestMapping("/api/medicine")
public class Medicinecontroller {

    @Autowired
    private MedicineService medicineService;

    @GetMapping("/findall")
    public List<Medicine> findAll() {
        return medicineService.findAll();
    }

    @GetMapping("/findbyid/{id}")
    public Medicine findById(@PathVariable int id) {
        return medicineService.findById(id);
    }

    @PostMapping("/add")
    public String add(@RequestBody Medicine medicine) {
        return medicineService.add(medicine);
    }

    @PutMapping("/update/{id}")
    public String update(@PathVariable int id, @RequestBody Medicine medicine) {
        return medicineService.update(id, medicine);
    }

    @DeleteMapping("/delete/{id}")
    public String delete(@PathVariable int id) {
        return medicineService.delete(id);
    }
}
