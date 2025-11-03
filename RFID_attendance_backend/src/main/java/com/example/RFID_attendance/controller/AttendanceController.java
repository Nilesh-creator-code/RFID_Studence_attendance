//package com.example.RFID_attendance.controller;
//
//import com.example.RFID_attendance.dto.AttendanceResponse;
//import com.example.RFID_attendance.entity.AttendanceLog;
//import com.example.RFID_attendance.service.impl.AttendanceServiceImpl;
//import org.springframework.beans.factory.annotation.Autowired;
//import org.springframework.web.bind.annotation.*;
//
//import java.util.List;
//
//@RestController
//@RequestMapping("/api/student")
//@CrossOrigin(origins = "http://localhost:5173")   // allow frontend access
//public class AttendanceController {
//
//    @Autowired
//    private AttendanceServiceImpl attendanceService;
//
//    // ✅ 1. Get logs of a student
//    @GetMapping("/logs/{userId}")
//    public List<AttendanceLog> getLogs(@PathVariable Long userId) {
//        return attendanceService.getLogsByUser(userId);
//    }
//
//    // ✅ 2. Get summary (total days, present days, percentage)
//    @GetMapping("/summary/{userId}")
//    public AttendanceResponse getSummary(@PathVariable Long userId) {
//        return attendanceService.getAttendanceSummary(userId);
//    }
//}