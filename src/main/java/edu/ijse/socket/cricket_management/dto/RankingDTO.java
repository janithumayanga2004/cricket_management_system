package edu.ijse.socket.cricket_management.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class RankingDTO {
    private String teamName;
    private int matchesPlayed;
    private int wins;
    private int losses;
    private int points;
}
