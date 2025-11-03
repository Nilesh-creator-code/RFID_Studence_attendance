package com.example.RFID_attendance.controller;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.RFID_attendance.dto.AttendanceResponse;
import com.example.RFID_attendance.dto.StudentDTO;
import com.example.RFID_attendance.entity.AttendanceLog;
import com.example.RFID_attendance.entity.User;
import com.example.RFID_attendance.service.impl.AdminServiceImpl;
import com.example.RFID_attendance.service.impl.AttendanceServiceImpl;
import com.example.RFID_attendance.service.impl.StudentServiceImpl;

@RestController
@RequestMapping("/api/admin")
@CrossOrigin(origins = "http://localhost:5173")  // allow frontend access
public class AdminController {

    @Autowired
    private  AdminServiceImpl adminService;


    @Autowired
    private AttendanceServiceImpl attendanceService;

    @Autowired
    private StudentServiceImpl studentService;


    //Add a student
    @PostMapping("/students")
    public ResponseEntity<User> addStudent(@RequestBody StudentDTO student) {
        User newUser =  adminService.addStudent(student);
        return ResponseEntity.ok(newUser);
    }

    // ✅ 2. Update student details
    @PutMapping("/students/{id}")
    public ResponseEntity<User> updateStudent(@PathVariable Long id, @RequestBody StudentDTO student) {
        User updatedUser = adminService.updateStudent(id, student);
        return ResponseEntity.ok(updatedUser);
    }

    // Get student by id
    @GetMapping("/students/{id}")
    public ResponseEntity<Optional<User>> getStudentById(@PathVariable Long id) {
        Optional<User> student = adminService.getStudentById(id);
        return ResponseEntity.ok(student);
    }

    @DeleteMapping("/students/{id}")
    public ResponseEntity<String> deleteStudent(@PathVariable Long id) {
        adminService.deleteStudent(id);
        String message =  "Student deleted successfully!";
        return ResponseEntity.ok(message);
    }

    @GetMapping("/students")
    public ResponseEntity<List<User>> getAllStudents() {
        List<User> students = adminService.getAllStudents();
        return ResponseEntity.ok(students);
    }


    // ✅ 1. Get all attendance logs
    @GetMapping("/logs")
    public List<AttendanceLog> getAllLogs() {
        return adminService.getAllAttendanceLogs();
    }

    // ✅ 2. Get attendance logs for specific student/user
    @GetMapping("/logs/{userId}")
    public List<AttendanceLog> getLogsByUser(@PathVariable Long userId) {
        return attendanceService.getLogsByUser(userId);
    }

    // ✅ 3. Get attendance summary for a student
    @GetMapping("/summary/{userId}")
    public AttendanceResponse getSummary(@PathVariable Long userId) {
        return attendanceService.getAttendanceSummary(userId);
    }

    // ✅ 4. Reset all attendance logs and restart log_id from 1
    @DeleteMapping("/logs/reset")
    public ResponseEntity<String> resetAttendanceLogs() {
        adminService.resetAttendanceLogs();
        return ResponseEntity.ok("All attendance logs have been cleared and log_id reset to start from 1.");
    }

//    // ✅ 5. Simulate manual entry/exit
//    @PostMapping("/mark-entry/{userId}")
//    public AttendanceLog markEntry(@PathVariable Long userId) {
//        return attendanceService.markEntry(userId);
//    }

//    @PostMapping("/mark-exit/{userId}")
//    public AttendanceLog markExit(@PathVariable Long userId) {
//        return attendanceService.markExit(userId);
//    }


    //Reset all the useres record
    @DeleteMapping("/reset-database")
    public ResponseEntity<String> resetDatabase() {
        try {
            adminService.resetAllTables();
            return ResponseEntity.ok("✅ Database reset successful: all tables cleared and auto-increment counters reset.");
        } catch (Exception e) {
            e.printStackTrace();
            return ResponseEntity.internalServerError()
                    .body("❌ Database reset failed: " + e.getMessage());
        }
    }

}
