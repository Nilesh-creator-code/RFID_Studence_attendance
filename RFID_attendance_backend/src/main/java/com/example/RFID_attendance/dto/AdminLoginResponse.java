package com.example.RFID_attendance.dto;


import jakarta.validation.constraints.Email;
import lombok.Data;

@Data
public class AdminLoginResponse {
    private Email email;
    private String userName;
    private String password;
}
