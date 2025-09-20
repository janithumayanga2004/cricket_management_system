package edu.ijse.socket.cricket_management.controller;

import edu.ijse.socket.cricket_management.dto.StatisticsDto;
import edu.ijse.socket.cricket_management.service.StatisticsService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/statistics")
@RequiredArgsConstructor
@CrossOrigin(origins = "*")
public class StatisticsController {

    private final StatisticsService statisticsService;

    @GetMapping("/players")
    public ResponseEntity<List<StatisticsDto>> getPlayerStatistics() {
        return ResponseEntity.ok(statisticsService.getAllPlayerStatistics());
    }
}
