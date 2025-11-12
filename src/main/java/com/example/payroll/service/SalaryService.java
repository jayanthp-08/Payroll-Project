package com.example.payroll.service;

import com.example.payroll.model.Employee;
import com.example.payroll.model.SalaryRecord;
import com.example.payroll.repository.SalaryRecordRepository;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

@Service
public class SalaryService {

    private final SalaryRecordRepository repo;

    public SalaryService(SalaryRecordRepository repo) {
        this.repo = repo;
    }

    // ✅ Generate salary for an employee
    public SalaryRecord generateFor(Employee emp, LocalDate month) {
        SalaryRecord r = new SalaryRecord();
        r.setEmployee(emp);
        double gross = emp.getBasicSalary() == null ? 0.0 : emp.getBasicSalary();
        double deductions = gross * 0.12; // Example PF
        double net = gross - deductions;
        r.setGrossSalary(gross);
        r.setDeductions(deductions);
        r.setNetSalary(net);
        r.setMonth(month.withDayOfMonth(1));
        return repo.save(r);
    }

    // ✅ Get a salary record by ID
    public Optional<SalaryRecord> getSalaryRecordById(Long id) {
        return repo.findById(id);
    }

    // ✅ Get all salary records
    public List<SalaryRecord> getAllSalaryRecords() {
        return repo.findAll();
    }

    // ✅ Generate payslip as PDF bytes
    public byte[] generatePayslipPdfBytes(SalaryRecord record) {
        try {
            return com.example.payroll.util.PdfGenerator.generatePayslipPdf(record.getEmployee(), record);
        } catch (Exception e) {
            throw new RuntimeException("Error generating PDF", e);
        }
    }
}
