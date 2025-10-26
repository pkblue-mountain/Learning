package com.example.department_service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/departments")
public class DepartmentController {
    @Autowired
    private DepartmentRepository repo;

    @GetMapping("/health")
    public String health() {
        return "Department Service is healthy";
    }

    @PostMapping("/create")
    public Department save(@RequestBody Department dept) {
        return repo.save(dept);
    }

    @GetMapping
    public List<Department> getAll() {
        return repo.findAll();
    }

    @GetMapping("/{id}")
    public Department getById(@PathVariable Long id) {
        return repo.findById(id).orElseThrow();
    }
}
