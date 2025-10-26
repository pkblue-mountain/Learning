package com.example.employee_service;

import java.util.List;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.client.RestClient;

@RestController
@RequestMapping("/employees")
public class EmployeeController {
    private EmployeeRepository employeeRepository;
    private RestClient restClient = RestClient.create();

    public EmployeeController(EmployeeRepository employeeRepository) {
        this.employeeRepository = employeeRepository;
    }

    @GetMapping("/health")
    public ResponseEntity<String> health() {
        return ResponseEntity.ok("Employee Service is healthy");
    }

    @PostMapping("/create")
    public ResponseEntity<Employee> create(@RequestBody Employee employee) {
        Employee savedEmployee = employeeRepository.save(employee);
        return ResponseEntity.ok(savedEmployee);
    }

    @GetMapping
    public List<Employee> employees() {
        return employeeRepository.findAll();
    }

    @GetMapping("/{id}")
    public ResponseEntity<Employee> employee(@PathVariable Integer id) {
        Employee employee = employeeRepository.findById(id).get();
        return ResponseEntity.ok(employee);
    }

    @GetMapping("/{id}/department")
    public DepartmentDTO getEmployeeDepartment(@PathVariable Integer id) {
        Employee employee = employeeRepository.findById(id).get();
        
        return restClient.get()
                .uri("http://localhost:8081/departments/{deptId}", employee.getDepartmentId())
                .retrieve()
                .body(DepartmentDTO.class);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Integer id) {
        Employee employee = employeeRepository.findById(id).get();
        employeeRepository.delete(employee);
        return ResponseEntity.noContent().build();
    }
}
