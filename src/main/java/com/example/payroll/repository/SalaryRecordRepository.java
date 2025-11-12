package com.example.payroll.repository;

import com.example.payroll.model.SalaryRecord;
import org.springframework.data.jpa.repository.JpaRepository;

public interface SalaryRecordRepository extends JpaRepository<SalaryRecord, Long> {
}
