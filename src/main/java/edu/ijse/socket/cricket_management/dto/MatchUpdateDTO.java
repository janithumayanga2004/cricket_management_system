package edu.ijse.socket.cricket_management.dto;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class MatchUpdateDTO {
    private Long teamAId;
    private Long teamBId;
    private String date;
    private String location;
    private String result;
}
