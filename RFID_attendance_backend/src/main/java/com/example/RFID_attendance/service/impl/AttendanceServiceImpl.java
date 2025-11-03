package com.example.RFID_attendance.service.impl;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.temporal.ChronoUnit;
import java.util.List;
import java.util.Optional;

import org.springframework.stereotype.Service;

import com.example.RFID_attendance.dto.AttendanceResponse;
import com.example.RFID_attendance.entity.AttendanceLog;
import com.example.RFID_attendance.entity.DailyAttendanceSummary;
import com.example.RFID_attendance.entity.ScanType;
import com.example.RFID_attendance.entity.User;
import com.example.RFID_attendance.repository.AttendanceLogRepository;
import com.example.RFID_attendance.repository.DailyAttendanceSummaryRepository;
import com.example.RFID_attendance.repository.UserRepository;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class AttendanceServiceImpl {

    private final UserRepository userRepo;
    private final AttendanceLogRepository logRepo;
    private final DailyAttendanceSummaryRepository summaryRepo;

    public DailyAttendanceSummary processRfidScan(String rfidTag) {
        User student = userRepo.findByRfidTag(rfidTag)
                .orElseThrow(() -> new RuntimeException("RFID not registered"));

        LocalDate today = LocalDate.now();
        LocalDateTime now = LocalDateTime.now();

        Optional<AttendanceLog> lastScan = logRepo.findTopByUserAndScanTimeBetweenOrderByScanTimeDesc(
                student, today.atStartOfDay(), today.plusDays(1).atStartOfDay());

        // ✅ Find or create today's summary
        DailyAttendanceSummary summary = summaryRepo.findByUserAndDate(student, today)
                .orElse(DailyAttendanceSummary.builder()
                        .user(student)
                        .date(today)
                        .build());

        AttendanceLog log;

        // ✅ If no log yet today → create new log with ENTRY
        if (lastScan.isEmpty()) {
            log = AttendanceLog.builder()
                    .user(student)
                    .scanTime(now)
                    .entry(ScanType.ENTRY)
                    .exitType(null)
                    .build();
            logRepo.save(log);
            summary.setFirstEntry(now);
            summary.setStatus("PRESENT");
        }
        // ✅ If last scan has ENTRY but no EXIT → update existing log with EXIT
        else if (lastScan.get().getEntry() == ScanType.ENTRY && lastScan.get().getExitType() == null) {
            log = lastScan.get();
            log.setExitTime(now);
            log.setExitType(ScanType.EXIT);
            logRepo.save(log);
            summary.setLastExit(now);
            if (summary.getFirstEntry() != null && summary.getLastExit() != null) {
                long mins = ChronoUnit.MINUTES.between(summary.getFirstEntry(), summary.getLastExit());
                summary.setTotalHours(mins / 60.0);
            }
        }
        // ✅ If already EXIT → reject further scans
        else {
            throw new RuntimeException("Attendance already marked for today.");
        }

        summaryRepo.save(summary);

        return summary;
    }



    // ✅ 2. Get attendance logs for specific student
    public List<AttendanceLog> getLogsByUser(Long userId) {
        User student = userRepo.findById(userId)
                .orElseThrow(() -> new RuntimeException("User not found"));
        return logRepo.findByUser(student);
    }

    // ✅ 3. Get attendance summary for specific student
    public AttendanceResponse getAttendanceSummary(Long userId) {
        User student = userRepo.findById(userId)
                .orElseThrow(() -> new RuntimeException("User not found"));

        Long totalDays = summaryRepo.countDistinctByUser(student);
        Long presentDays = summaryRepo.countByUserAndStatus(student, "PRESENT");

        double percentage = totalDays > 0 ? (presentDays * 100.0) / totalDays : 0.0;

        return AttendanceResponse.builder()
                .studentId(userId)
                .totalDays(totalDays)
                .presentDays(presentDays)
                .attendancePercentage(percentage)
                .build();
    }
}