package edu.ijse.socket.cricket_management.dto;

import lombok.Data;

@Data
public class AuthDTO {
    private String username;
    private String password;
    private String token;
    private String role;
}
