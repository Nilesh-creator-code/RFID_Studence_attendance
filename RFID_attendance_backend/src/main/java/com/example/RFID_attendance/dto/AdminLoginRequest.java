package com.example.RFID_attendance.dto;


import jakarta.validation.constraints.Email;
import lombok.Data;

@Data
public class AdminLoginRequest {
    private Email email;
    private String userName;
    private String password;
}
