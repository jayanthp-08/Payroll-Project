package com.example.payroll.controller;

import com.example.payroll.model.Employee;
import com.example.payroll.repository.EmployeeRepository;
import com.example.payroll.service.SalaryService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/api/admin")
public class AdminController {

    private final EmployeeRepository employeeRepository;
    private final SalaryService salaryService;

    public AdminController(EmployeeRepository employeeRepository, SalaryService salaryService) {
        this.employeeRepository = employeeRepository;
        this.salaryService = salaryService;
    }

    @GetMapping("/employees")
    public ResponseEntity<List<Employee>> list() {
        return ResponseEntity.ok(employeeRepository.findAll());
    }

    @PostMapping("/employees")
    public ResponseEntity<Employee> add(@RequestBody Employee e) {
        return ResponseEntity.status(201).body(employeeRepository.save(e));
    }

    @DeleteMapping("/employees/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id) {
        employeeRepository.deleteById(id);
        return ResponseEntity.noContent().build();
    }

    @PostMapping("/salary/generate/{empId}")
    public ResponseEntity<?> generate(@PathVariable Long empId, @RequestParam("month") String monthStr) {
        Optional<Employee> eOpt = employeeRepository.findById(empId);
        if (eOpt.isEmpty()) return ResponseEntity.notFound().build();
        LocalDate month = LocalDate.parse(monthStr);
        return ResponseEntity.ok(salaryService.generateFor(eOpt.get(), month));
    }
}
