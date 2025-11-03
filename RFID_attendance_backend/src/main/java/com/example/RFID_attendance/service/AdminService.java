package com.example.RFID_attendance.service;

import com.example.RFID_attendance.dto.AdminLoginRequest;
import com.example.RFID_attendance.dto.AdminLoginResponse;
import com.example.RFID_attendance.dto.StudentDTO;
import com.example.RFID_attendance.entity.AttendanceLog;
import com.example.RFID_attendance.entity.User;
import org.springframework.boot.autoconfigure.kafka.KafkaProperties;

import java.util.List;
import java.util.Optional;

public interface AdminService {
    AdminLoginResponse loginAdmin(AdminLoginRequest adminLoginRequest);

    User addStudent(StudentDTO studentDTO);

    void deleteStudent(Long id);

    List<User> getAllStudents();

    List<AttendanceLog> getAllAttendanceLogs();

    Optional<User> getStudentById(Long id);
}
