package com.example.RFID_attendance.attendance_api;

import com.example.RFID_attendance.entity.DailyAttendanceSummary;
import com.example.RFID_attendance.service.impl.AttendanceServiceImpl;
import lombok.RequiredArgsConstructor;

import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/attendance")
@RequiredArgsConstructor
public class StudentAttendanceLogController {

    private final AttendanceServiceImpl attendanceService;

    @PostMapping("/scan")
    public DailyAttendanceSummary scanRfid(@RequestParam String rfidTag) {
        // Automatically decide ENTRY or EXIT based on last scan
        return attendanceService.processRfidScan(rfidTag);
    }
}
