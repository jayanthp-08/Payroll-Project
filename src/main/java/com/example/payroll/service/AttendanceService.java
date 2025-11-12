package com.example.payroll.service;

import com.example.payroll.model.Attendance;
import com.example.payroll.repository.AttendanceRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class AttendanceService {
    private final AttendanceRepository repo;

    public AttendanceService(AttendanceRepository repo){
        this.repo = repo;
    }

    public Attendance save(Attendance a){
        return repo.save(a);
    }

    public List<Attendance> all(){ return repo.findAll(); }
}
