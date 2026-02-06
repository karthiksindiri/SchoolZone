package com.school.attendance_service.controller;


import com.school.attendance_service.model.Attendance;
import com.school.attendance_service.service.AttendanceService;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDate;
import java.util.List;

@RestController
@RequestMapping("/attendance")
public class AttendanceController {
    private final AttendanceService service;

    public AttendanceController(AttendanceService service) {
        this.service = service;
    }

    @PostMapping
    public Attendance markAttendance(@RequestBody Attendance attendance) {
        return service.markAttendance(attendance);
    }

    @GetMapping("/student/{registrationNumber}")
    public List<Attendance> getByStudent(
            @PathVariable int registrationNumber) {
        return service.getByRegistrationNumber(registrationNumber);
    }

    @GetMapping("/date")
    public List<Attendance> getByDate(
            @RequestParam @DateTimeFormat(iso = DateTimeFormat.ISO.DATE)
            LocalDate date) {
        return service.getByDate(date);
    }
}
