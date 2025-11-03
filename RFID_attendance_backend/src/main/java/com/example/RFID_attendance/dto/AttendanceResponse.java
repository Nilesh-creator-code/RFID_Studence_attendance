package com.example.RFID_attendance.dto;

import lombok.Builder;
import lombok.Data;

@Data
@Builder
public class AttendanceResponse {
    private Long studentId;
    private Long totalDays;
    private Long presentDays;
    private double attendancePercentage;
}
