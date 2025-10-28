package com.example.employee_service;

import java.util.List;

import org.springframework.cloud.client.ServiceInstance;
import org.springframework.cloud.client.discovery.DiscoveryClient;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.client.RestClient;

@RestController
@RequestMapping("/employees")
public class EmployeeController {
    private EmployeeRepository employeeRepository;
    private DiscoveryClient discoveryClient;
    private RestClient restClient = RestClient.create();

    public EmployeeController(EmployeeRepository employeeRepository, DiscoveryClient discoveryClient) {
        this.employeeRepository = employeeRepository;
        this.discoveryClient = discoveryClient;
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
        ServiceInstance serviceInstance = discoveryClient.getInstances("department-service").get(0);
        String BASE_URL = serviceInstance.getUri() + "/departments";
        // String BASE_URL = "http://localhost:8081/departments";
        Employee employee = employeeRepository.findById(id).get();
        
        return restClient.get()
                .uri(BASE_URL + "/{deptId}", employee.getDepartmentId())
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
