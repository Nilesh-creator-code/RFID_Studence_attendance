package com.example.RFID_attendance.service.impl;

import java.util.List;
import java.util.Optional;

import com.example.RFID_attendance.repository.DatabaseResetRepository;
import jakarta.transaction.Transactional;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.RFID_attendance.dto.AdminLoginRequest;
import com.example.RFID_attendance.dto.AdminLoginResponse;
import com.example.RFID_attendance.dto.StudentDTO;
import com.example.RFID_attendance.entity.AttendanceLog;
import com.example.RFID_attendance.entity.User;
import com.example.RFID_attendance.repository.AttendanceLogRepository;
import com.example.RFID_attendance.repository.UserRepository;
import com.example.RFID_attendance.service.AdminService;

@Service
public class AdminServiceImpl implements AdminService{

    @Autowired
    private UserRepository studentRepository;

    @Autowired
    private AttendanceLogRepository attendanceLogRepository;

    @Autowired
    private  DatabaseResetRepository resetRepository;

    @Override
    public AdminLoginResponse loginAdmin(AdminLoginRequest adminLoginRequest) {
        return null;
    }

    //Add student
    public User addStudent(StudentDTO studentDTO) {
        User student = new User();
        student.setName(studentDTO.getName());
        // Auto-assign roll number
        Integer maxRoll = studentRepository.findMaxRollNumber();
        int nextRoll = (maxRoll != null) ? maxRoll + 1 : 1;
        student.setRollNumber(String.format("%03d", nextRoll)); // e.g., "001", "002"
        student.setEmail(studentDTO.getEmail());
        student.setPassword(studentDTO.getPassword());
        student.setRfidTag(studentDTO.getRfidNumber());
        student.setRole("STUDENT");
        return studentRepository.save(student);
    }

    //update student
    public User updateStudent(Long id, StudentDTO studentDTO) {
        User student = studentRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Student not found"));
        student.setName(studentDTO.getName());
        student.setEmail(studentDTO.getEmail());
        student.setPassword(studentDTO.getPassword());
        student.setRfidTag(studentDTO.getRfidNumber());
        // Roll number remains unchanged during update
        student.setRole("STUDENT");
        return studentRepository.save(student);
    }

    public void deleteStudent(Long id) {
        studentRepository.deleteById(id);
        // Reassign roll numbers to remaining students consecutively
        List<User> students = studentRepository.findAllByRoleOrderByRollNumberAsc("STUDENT");
        for (int i = 0; i < students.size(); i++) {
            User student = students.get(i);
            student.setRollNumber(String.format("%03d", i + 1));
            studentRepository.save(student);
        }
    }

    public List<User> getAllStudents() {
        // fetch all users (students)
        return studentRepository.findAll();
    }

    //Reset all the Users attendance
    public List<AttendanceLog> getAllAttendanceLogs() {
        return attendanceLogRepository.findAll();
    }

    public void resetAttendanceLogs() {
        attendanceLogRepository.truncateTable();
    }

    public Optional<User> getStudentById(Long id) {
        return studentRepository.findById(id);
    }

    @Transactional
    public void resetAllTables() {
        resetRepository.disableFK();
        resetRepository.truncateLogs();
        resetRepository.truncateSummary();
        resetRepository.truncateUsers();
        resetRepository.enableFK();
    }


}
