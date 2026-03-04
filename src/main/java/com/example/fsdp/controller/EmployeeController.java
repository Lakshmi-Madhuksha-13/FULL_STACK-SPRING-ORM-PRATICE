package com.example.fsdp.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import com.example.fsdp.entity.Employee;
import com.example.fsdp.repository.EmployeeRepository;

import java.util.List;
import java.util.Optional;

@RestController
public class EmployeeController {

    @Autowired
    private EmployeeRepository repository;

    // READ
    @GetMapping("/read")
    public List<Employee> readEmployees() {
        return repository.findAll();
    }

    // CREATE
    @PostMapping("/create")
    public Employee createEmployee(@RequestBody Employee employee) {
        return repository.save(employee);
    }

    // UPDATE
    @PutMapping("/update/{id}")
    public Employee updateEmployee(@PathVariable int id,
                                   @RequestBody Employee emp) {

        Optional<Employee> existing = repository.findById(id);

        if (existing.isPresent()) {
            Employee e = existing.get();
            e.setName(emp.getName());
            e.setDepartment(emp.getDepartment());
            e.setSalary(emp.getSalary());
            return repository.save(e);
        }

        return null;
    }

    // DELETE
    @DeleteMapping("/delete/{id}")
    public String deleteEmployee(@PathVariable int id) {
        repository.deleteById(id);
        return "Employee deleted successfully";
    }
}