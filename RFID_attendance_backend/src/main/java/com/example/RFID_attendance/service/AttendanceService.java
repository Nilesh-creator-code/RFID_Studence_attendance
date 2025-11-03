package com.example.RFID_attendance.service;

import com.example.RFID_attendance.dto.AttendanceResponse;
import com.example.RFID_attendance.entity.AttendanceLog;

import java.util.List;

public interface AttendanceService {
    AttendanceLog markEntry(Long userId);

    AttendanceLog markExit(Long userId);

    List<AttendanceLog> getLogsByUser(Long userId);

    AttendanceResponse getAttendanceSummary(Long userId);
}
