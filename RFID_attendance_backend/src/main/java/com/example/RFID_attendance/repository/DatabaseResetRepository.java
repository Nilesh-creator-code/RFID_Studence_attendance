package com.example.RFID_attendance.repository;

import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;
import org.springframework.transaction.annotation.Transactional;

@Repository
public interface DatabaseResetRepository {

    @Modifying
    @Transactional
    @Query(value = "SET FOREIGN_KEY_CHECKS = 0", nativeQuery = true)
    void disableFK();

    @Modifying
    @Transactional
    @Query(value = "TRUNCATE TABLE attendance_logs", nativeQuery = true)
    void truncateLogs();

    @Modifying
    @Transactional
    @Query(value = "TRUNCATE TABLE daily_attendance_summary", nativeQuery = true)
    void truncateSummary();

    @Modifying
    @Transactional
    @Query(value = "TRUNCATE TABLE users", nativeQuery = true)
    void truncateUsers();

    @Modifying
    @Transactional
    @Query(value = "SET FOREIGN_KEY_CHECKS = 1", nativeQuery = true)
    void enableFK();
}
