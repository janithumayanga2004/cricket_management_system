package edu.ijse.socket.cricket_management.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class StatisticsDto {
    private Long playerId;
    private String playerName;
    private String teamName;
    private Long matchesPlayed;
}
