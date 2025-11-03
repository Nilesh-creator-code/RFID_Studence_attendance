package com.example.RFID_attendance.entity;

import jakarta.persistence.*;
import lombok.*;
import java.time.LocalDate;
import java.time.LocalDateTime;

@Entity
@Table(name = "daily_attendance_summary",
        uniqueConstraints = {@UniqueConstraint(columnNames = {"user_id", "date"})})
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class DailyAttendanceSummary {
    @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long summaryId;

    @ManyToOne
    @JoinColumn(name = "user_id")
    private User user;

    private LocalDate date;
    private LocalDateTime firstEntry;
    private LocalDateTime lastExit;
    private Double totalHours;
    private String status; // PRESENT or ABSENT

    public DailyAttendanceSummary(String s, LocalDateTime now, String name) {
    }
}
