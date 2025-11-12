package com.example.payroll.controller;

import com.example.payroll.model.Employee;
import com.example.payroll.model.SalaryRecord;
import com.example.payroll.repository.EmployeeRepository;
import com.example.payroll.service.SalaryService;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.http.HttpHeaders;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/api/salary")
public class SalaryController {

    private final SalaryService service;
    private final EmployeeRepository employeeRepository;

    public SalaryController(SalaryService service, EmployeeRepository employeeRepository) {
        this.service = service;
        this.employeeRepository = employeeRepository;
    }

    @PostMapping("/generate/{empId}")
    public ResponseEntity<SalaryRecord> generate(
            @PathVariable Long empId,
            @RequestParam("month")
            @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate month) {

        Optional<Employee> eOpt = employeeRepository.findById(empId);
        if (eOpt.isEmpty()) return ResponseEntity.notFound().build();

        Employee emp = eOpt.get();
        SalaryRecord r = service.generateFor(emp, month);
        return ResponseEntity.ok(r);
    }

    @GetMapping("/payslip/download/{id}")
    public ResponseEntity<byte[]> downloadPayslip(@PathVariable Long id) {
        Optional<SalaryRecord> rOpt = service.getSalaryRecordById(id);
        if (rOpt.isEmpty()) return ResponseEntity.notFound().build();

        SalaryRecord r = rOpt.get();
        byte[] pdf = service.generatePayslipPdfBytes(r);

        return ResponseEntity.ok()
                .contentType(MediaType.APPLICATION_PDF)
                .header(HttpHeaders.CONTENT_DISPOSITION,
                        "attachment; filename=Payslip_" + r.getId() + ".pdf")
                .body(pdf);
    }

    @GetMapping("/records")
    public ResponseEntity<List<SalaryRecord>> records() {
        List<SalaryRecord> all = service.getAllSalaryRecords();
        return ResponseEntity.ok(all);
    }
}
