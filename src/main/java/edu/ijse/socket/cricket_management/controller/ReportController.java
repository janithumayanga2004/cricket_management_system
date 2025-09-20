package edu.ijse.socket.cricket_management.controller;

import edu.ijse.socket.cricket_management.dto.MatchDto;
import edu.ijse.socket.cricket_management.dto.TeamDto;
import edu.ijse.socket.cricket_management.service.ReportService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/api/reports")
@RequiredArgsConstructor
public class ReportController {

    private final ReportService reportService;

    @GetMapping("/matches")
    public List<MatchDto> getWinningMatches() {
        return reportService.getWinningMatches();
    }

    @GetMapping("/teams")
    public List<TeamDto> getTeamsPerformance() {
        return reportService.getTeamsPerformance();
    }
}
