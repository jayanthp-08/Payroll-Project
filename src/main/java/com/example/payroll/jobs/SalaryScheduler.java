package com.example.payroll.jobs;

import com.example.payroll.model.Employee;
import com.example.payroll.repository.EmployeeRepository;
import com.example.payroll.service.SalaryService;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Component;

import java.time.LocalDate;
import java.util.List;

@Component
public class SalaryScheduler {

    private final EmployeeRepository employeeRepository;
    private final SalaryService salaryService;

    public SalaryScheduler(EmployeeRepository employeeRepository, SalaryService salaryService){
        this.employeeRepository = employeeRepository;
        this.salaryService = salaryService;
    }

    // Run at 1 AM on the 1st day of every month
    @Scheduled(cron = "0 0 1 1 * ?")
    public void generateMonthlySalaries(){
        List<Employee> all = employeeRepository.findAll();
        LocalDate month = LocalDate.now().withDayOfMonth(1);
        for(Employee e : all){
            salaryService.generateFor(e, month);
        }
    }
}
