package com.ems.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import com.ems.DTO.EmployeeDTO;
import com.ems.entity_model.Employee;
import com.ems.service.EmployeeService;

import jakarta.validation.Valid;

@RestController
@RequestMapping("/api/employees")
@Validated
public class EmployeeController {

    @Autowired
    private EmployeeService service;

    // ADD EMPLOYEE
    @PostMapping("/add")
    public ResponseEntity<Employee> addEmployee(
            @Valid @RequestBody EmployeeDTO dto) {

        return ResponseEntity.ok(service.addEmployee(dto));
    }

    // GET BY ID
    @GetMapping("/{id}")
    public ResponseEntity<Employee> getEmployee(@PathVariable Long id) {
        return ResponseEntity.ok(service.getEmployeeById(id));
    }

    // GET ALL
    @GetMapping
    public ResponseEntity<List<Employee>> getAllEmployees() {
        return ResponseEntity.ok(service.getAllEmployees());
    }

    // UPDATE
    @PutMapping("/{id}")
    public ResponseEntity<Employee> updateEmployee(
            @PathVariable Long id,
            @Valid @RequestBody EmployeeDTO dto) {

        return ResponseEntity.ok(service.updateEmployee(id, dto));
    }

    // DELETE
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteEmployee(@PathVariable Long id) {
        service.deleteEmployee(id);
        return ResponseEntity.noContent().build();
    }

    // BY DEPARTMENT
    @GetMapping("/by-department/{deptName}")
    public ResponseEntity<List<Employee>> getByDepartment(
            @PathVariable String deptName) {

        return ResponseEntity.ok(service.getEmployeesByDept(deptName));
    }

    // SORT + PAGINATION
    @GetMapping("/sort")
    public ResponseEntity<Page<Employee>> getSortedEmployees(
            @RequestParam int page,
            @RequestParam int size,
            @RequestParam String sortBy,
            @RequestParam String direction) {

        return ResponseEntity.ok(
            service.getSortedEmployees(page, size, sortBy, direction)
        );
    }

    // MULTI SORT
    @GetMapping("/multisort")
    public ResponseEntity<Page<Employee>> getSortedMultiple(
            @RequestParam int page,
            @RequestParam int size,
            @RequestParam String[] sortFields,
            @RequestParam String[] directions) {

        return ResponseEntity.ok(
            service.getSortedEmployeesMultiple(page, size, sortFields, directions)
        );
    }
}
