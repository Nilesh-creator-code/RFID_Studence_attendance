package com.example.RFID_attendance.repository;


import java.util.List;
import java.util.Optional;

import jakarta.transaction.Transactional;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import com.example.RFID_attendance.entity.User;

import javax.swing.text.html.parser.Entity;

public interface UserRepository extends JpaRepository<User, Long> {

    Optional<User> findByEmail(String email);
    Optional<User> findByRfidTag(String rfidTag);

    List<User> findAllByRoleOrderByRollNumberAsc(String role);

    @Query("SELECT MAX(CAST(u.rollNumber AS int)) FROM User u WHERE u.role = 'STUDENT'")
    Integer findMaxRollNumber();

}
