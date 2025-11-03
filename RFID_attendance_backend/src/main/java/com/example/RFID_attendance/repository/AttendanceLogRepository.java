package com.example.RFID_attendance.repository;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;
import org.springframework.transaction.annotation.Transactional;

import com.example.RFID_attendance.entity.AttendanceLog;
import com.example.RFID_attendance.entity.ScanType;
import com.example.RFID_attendance.entity.User;

@Repository
public interface AttendanceLogRepository extends JpaRepository<AttendanceLog, Long> {

    // ================= Existing Queries =================
    List<AttendanceLog> findByUserAndScanTimeBetween(User user, LocalDateTime start, LocalDateTime end);
    List<AttendanceLog> findByUser(User user);
    Long countByUser_UserId(Long userId);
    Long countByUser_UserIdAndEntry(Long userId, ScanType entry);
    List<AttendanceLog> findByUser_UserIdOrderByScanTimeAsc(Long userId);

    @Query("SELECT COUNT(DISTINCT DATE(a.scanTime)) FROM AttendanceLog a WHERE a.user.id = :userId AND a.entry = 'ENTRY'")
    Long countDaysWithEntry(@Param("userId") Long userId);

    @Query("SELECT COUNT(DISTINCT DATE(a.scanTime)) FROM AttendanceLog a WHERE a.user.id = :userId")
    Long countDistinctDatesByUserId(@Param("userId") Long userId);

    Optional<AttendanceLog> findTopByUserAndScanTimeBetweenOrderByScanTimeDesc(
            User user, LocalDateTime startOfDay, LocalDateTime endOfDay
    );

    // ================= New Queries for Reset =================

    /**
     * Deletes all data and resets auto-increment counter.
     * Fast and clean, but will fail if foreign key constraints exist.
     */

    @Modifying
    @Transactional
    @Query(value = "ALTER TABLE attendance_logs AUTO_INCREMENT = 1", nativeQuery = true)
    void resetLogId();

    @Modifying
    @Transactional
    @Query(value = "TRUNCATE TABLE attendance_logs", nativeQuery = true)
    void truncateTable();

    /**
     * Safe fallback if TRUNCATE fails due to FK constraints.
     */
    @Modifying
    @Transactional
    @Query(value = "DELETE FROM attendance_logs", nativeQuery = true)
    void deleteAllLogs();

    @Modifying
    @Transactional
    @Query(value = "ALTER TABLE attendance_logs AUTO_INCREMENT = 1", nativeQuery = true)
    void resetAutoIncrement();
}
