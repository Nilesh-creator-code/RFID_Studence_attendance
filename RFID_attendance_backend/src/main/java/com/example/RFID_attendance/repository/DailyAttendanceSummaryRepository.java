package com.example.RFID_attendance.repository;

import com.example.RFID_attendance.entity.DailyAttendanceSummary;
import com.example.RFID_attendance.entity.User;
import org.springframework.data.jpa.repository.JpaRepository;

import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

public interface DailyAttendanceSummaryRepository extends JpaRepository<DailyAttendanceSummary, Long> {
    Optional<DailyAttendanceSummary> findByUserAndDate(User user, LocalDate date);
    List<DailyAttendanceSummary> findByUser(User user);

    Long countDistinctByUser(User student);

    Long countByUserAndStatus(User student, String present);
}