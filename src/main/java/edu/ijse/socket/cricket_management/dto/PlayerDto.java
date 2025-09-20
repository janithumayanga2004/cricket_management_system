package edu.ijse.socket.cricket_management.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class PlayerDto {
    private Long id;        // Player ID
    private String name;    // Player Name
    private String role;    // Batsman / Bowler
    private Long teamId;    // Team reference (must be Long)
    private String teamName; // Optional (UI display)
}
