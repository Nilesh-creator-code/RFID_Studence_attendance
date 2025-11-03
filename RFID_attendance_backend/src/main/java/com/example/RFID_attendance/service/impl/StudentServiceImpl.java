package com.example.RFID_attendance.service.impl;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.RFID_attendance.dto.AttendanceResponse;
import com.example.RFID_attendance.entity.AttendanceLog;
import com.example.RFID_attendance.entity.User;
import com.example.RFID_attendance.repository.AttendanceLogRepository;
import com.example.RFID_attendance.repository.UserRepository;
import com.example.RFID_attendance.service.StudentService;

@Service
public class StudentServiceImpl implements StudentService {

    @Autowired
    private UserRepository studentRepository;

    @Autowired
    private AttendanceLogRepository attendanceRepository;

    //Get student by id
    @Override
    public User getStudentById(Long id) {
        return studentRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Student not found with ID: " + id));
    }

    //student attendance
    @Override
    public List<AttendanceLog> getAttendanceLogs(Long studentId) {
        return attendanceRepository.findByUser_UserIdOrderByScanTimeAsc(studentId);
    }

    @Override
    public List<User> getAllStudents() {
        return studentRepository.findAll();
    }

    @Override
    public void deleteStudent(Long id) {
        studentRepository.deleteById(id);
    }

    //Get all attendance summary
    @Override
    public AttendanceResponse getAttendanceSummary(Long studentId) {
        Long totalDays = attendanceRepository.countDistinctDatesByUserId(studentId);
        Long presentDays = attendanceRepository.countDaysWithEntry(studentId);

        double percentage = totalDays > 0 ? (presentDays * 100.0) / totalDays : 0.0;
        return AttendanceResponse.builder()
                .studentId(studentId)
                .totalDays(totalDays)
                .presentDays(presentDays)
                .attendancePercentage(percentage)
                .build();
    }

    public Optional<User> getStudentByEmail(String email) {
        return studentRepository.findByEmail(email);
    }
}