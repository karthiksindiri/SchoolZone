package com.school.attendance_service.service;

import com.school.attendance_service.client.StudentClient;
import com.school.attendance_service.model.Attendance;
import com.school.attendance_service.repository.AttendanceRepository;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.util.List;

@Service
public class AttendanceService {

    private final AttendanceRepository attendanceRepository;
    private final StudentClient studentClient;


    public AttendanceService(AttendanceRepository attendanceRepository, StudentClient studentClient) {
        this.attendanceRepository = attendanceRepository;
        this.studentClient = studentClient;
    }

    public Attendance markAttendance(Attendance attendance) {

        boolean exists =
                studentClient.isStudentExists(
                        attendance.getRegistrationNumber());

        if (!exists) {
            throw new RuntimeException(
                    "Student not found with registration number "
                            + attendance.getRegistrationNumber());
        }

        return attendanceRepository.save(attendance);
    }

    public List<Attendance> getByRegistrationNumber(int regNo) {
        return attendanceRepository.findByRegistrationNumber(regNo);
    }

    public List<Attendance> getByDate(LocalDate date) {
        return attendanceRepository.findByDate(date);
    }
}
