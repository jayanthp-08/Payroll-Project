package com.example.payroll.controller;

import com.example.payroll.model.Employee;
import com.example.payroll.model.SalaryRecord;
import com.example.payroll.model.User;
import com.example.payroll.repository.EmployeeRepository;
import com.example.payroll.repository.SalaryRecordRepository;
import com.example.payroll.repository.UserRepository;
import com.example.payroll.service.SalaryService;
import com.example.payroll.service.UserService;
import org.springframework.http.HttpHeaders;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

@RestController
@RequestMapping("/api/employee")
public class EmployeeUserController {

    private final UserRepository userRepository;
    private final EmployeeRepository employeeRepository;
    private final SalaryRecordRepository salaryRecordRepository;
    private final SalaryService salaryService;

    public EmployeeUserController(UserRepository userRepository, EmployeeRepository employeeRepository,
                                  SalaryRecordRepository salaryRecordRepository, SalaryService salaryService) {
        this.userRepository = userRepository;
        this.employeeRepository = employeeRepository;
        this.salaryRecordRepository = salaryRecordRepository;
        this.salaryService = salaryService;
    }

    private String getCurrentUsername(){
        Object principal = SecurityContextHolder.getContext().getAuthentication().getPrincipal();
        if(principal instanceof UserDetails) return ((UserDetails) principal).getUsername();
        return principal.toString();
    }

    // List payslips for current employee (matching by employee name == username)
    @GetMapping("/payslips")
    public ResponseEntity<List<SalaryRecord>> myPayslips(){
        String username = getCurrentUsername();
        List<Employee> emps = employeeRepository.findAll().stream()
                .filter(e -> username.equalsIgnoreCase(e.getName()))
                .collect(Collectors.toList());
        if(emps.isEmpty()) return ResponseEntity.ok(List.of());
        Employee emp = emps.get(0);
        List<SalaryRecord> records = salaryRecordRepository.findAll().stream()
                .filter(r -> r.getEmployee() != null && r.getEmployee().getId().equals(emp.getId()))
                .collect(Collectors.toList());
        return ResponseEntity.ok(records);
    }

    @GetMapping("/payslip/download/{id}")
    public ResponseEntity<byte[]> downloadPayslip(@PathVariable Long id){
        Optional<SalaryRecord> rOpt = salaryRecordRepository.findById(id);
        if(rOpt.isEmpty()) return ResponseEntity.notFound().build();
        SalaryRecord r = rOpt.get();
        // verify the current user owns this payslip
        String username = getCurrentUsername();
        if(r.getEmployee() == null || !username.equalsIgnoreCase(r.getEmployee().getName())){
            return ResponseEntity.status(403).build();
        }
        byte[] pdf = salaryService.generatePayslipPdfBytes(r);
        return ResponseEntity.ok()
                .contentType(MediaType.APPLICATION_PDF)
                .header(HttpHeaders.CONTENT_DISPOSITION, "attachment; filename=Payslip_" + r.getId() + ".pdf")
                .body(pdf);
    }
}
