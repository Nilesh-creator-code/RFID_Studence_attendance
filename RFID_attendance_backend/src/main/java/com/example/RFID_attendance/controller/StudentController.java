package com.example.RFID_attendance.controller;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.RFID_attendance.dto.AttendanceResponse;
import com.example.RFID_attendance.entity.AttendanceLog;
import com.example.RFID_attendance.entity.User;
import com.example.RFID_attendance.service.impl.StudentServiceImpl;

@RestController
@RequestMapping("/api/students")
@CrossOrigin(origins = "http://localhost:5173") 
public class StudentController {

    @Autowired
    private StudentServiceImpl studentService;

    //Getting a student by the email
    @GetMapping("/{email}")
    public Optional<User> getStudentByEmail(@PathVariable String email) {
        return studentService.getStudentByEmail(email);
    }

    @GetMapping("/getStudentById/{id}")
    public User getStudentById(@PathVariable Long id) {
        return studentService.getStudentById(id);
    }


    @GetMapping("/summary/{userId}")
    public AttendanceResponse getStudentSummary(@PathVariable Long userId) {
        return studentService.getAttendanceSummary(userId);
    }

    @GetMapping("/logs/{userId}")
    public List<AttendanceLog> getStudentAttendanceLogs(@PathVariable Long userId) {
        return studentService.getAttendanceLogs(userId);
    }

}
