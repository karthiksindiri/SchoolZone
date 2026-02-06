package com.school.attendance_service.repository;

import com.school.attendance_service.model.Attendance;
import org.springframework.data.jpa.repository.JpaRepository;

import java.time.LocalDate;
import java.util.List;


public interface AttendanceRepository extends JpaRepository<Attendance ,Long> {

    List<Attendance> findByRegistrationNumber(int registrationNumber);

    List<Attendance> findByDate(LocalDate date);
}
