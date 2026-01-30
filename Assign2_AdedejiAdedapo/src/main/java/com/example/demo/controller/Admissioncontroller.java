package com.example.demo.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import com.example.demo.model.Admission;
import com.example.demo.service.AdmissionService;

@RestController
@RequestMapping("/api/admission")
public class Admissioncontroller {

    @Autowired
    private AdmissionService admissionService;

    @GetMapping("/findall")
    public List<Admission> findAll() {
        return admissionService.findAll();
    }

    @GetMapping("/findbyid/{id}")
    public Admission findById(@PathVariable int id) {
        return admissionService.findById(id);
    }

    @PostMapping("/add")
    public String add(@RequestBody Admission admission) {
        return admissionService.add(admission);
    }

    @PutMapping("/update/{id}")
    public String update(@PathVariable int id, @RequestBody Admission admission) {
        return admissionService.update(id, admission);
    }

    @DeleteMapping("/delete/{id}")
    public String delete(@PathVariable int id) {
        return admissionService.delete(id);
    }
}
