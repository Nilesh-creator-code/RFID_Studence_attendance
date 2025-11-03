package com.example.RFID_attendance.service;

import java.util.List;

import com.example.RFID_attendance.dto.AttendanceResponse;
import com.example.RFID_attendance.entity.AttendanceLog;
import com.example.RFID_attendance.entity.User;

public interface StudentService {
    User getStudentById(Long id);
    List<AttendanceLog> getAttendanceLogs(Long studentId);
    List<User> getAllStudents();
    void deleteStudent(Long id);
    AttendanceResponse getAttendanceSummary(Long studentId);
}