package com.example.payroll.controller;

import com.example.payroll.model.Attendance;
import com.example.payroll.service.AttendanceService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/attendance")
public class AttendanceController {
    private final AttendanceService service;

    public AttendanceController(AttendanceService service){ this.service = service; }

    @PostMapping
    public ResponseEntity<Attendance> add(@RequestBody Attendance a){
        return ResponseEntity.status(201).body(service.save(a));
    }

    @GetMapping
    public ResponseEntity<List<Attendance>> all(){ return ResponseEntity.ok(service.all()); }
}
