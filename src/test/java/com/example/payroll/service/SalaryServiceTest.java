package com.example.payroll.service;

import com.example.payroll.model.Employee;
import com.example.payroll.model.SalaryRecord;
import com.example.payroll.repository.SalaryRecordRepository;
import org.junit.jupiter.api.Test;
import org.mockito.Mockito;

import java.time.LocalDate;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.any;

public class SalaryServiceTest {

    @Test
    public void testGenerateFor() {
        SalaryRecordRepository repo = Mockito.mock(SalaryRecordRepository.class);
        Mockito.when(repo.save(any())).thenAnswer(i -> i.getArgument(0));
        SalaryService service = new SalaryService(repo);

        Employee e = new Employee();
        e.setBasicSalary(50000.0);

        SalaryRecord r = service.generateFor(e, LocalDate.of(2025, 11, 1));
        assertEquals(50000.0, r.getGrossSalary());
        assertEquals(50000.0 * 0.12, r.getDeductions());
        assertEquals(50000.0 - 50000.0*0.12, r.getNetSalary());
    }
}
