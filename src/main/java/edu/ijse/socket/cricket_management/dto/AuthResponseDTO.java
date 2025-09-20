package edu.ijse.socket.cricket_management.dto;

import lombok.AllArgsConstructor;
import lombok.Data;

@Data
@AllArgsConstructor

public class AuthResponseDTO {
    private String accessToken;
    private String role;
}
