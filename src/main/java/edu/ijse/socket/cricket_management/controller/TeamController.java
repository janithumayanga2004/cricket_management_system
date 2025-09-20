package edu.ijse.socket.cricket_management.controller;

import edu.ijse.socket.cricket_management.dto.TeamDto;
import edu.ijse.socket.cricket_management.service.TeamService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/teams")

public class TeamController {

    @Autowired
    private TeamService teamService;

    // Create Team (POST)
    @PostMapping("/create")
    public ResponseEntity<TeamDto> createTeam(@RequestBody TeamDto teamDto) {
        TeamDto savedTeam = teamService.createTeam(teamDto);
        return ResponseEntity.ok(savedTeam);
    }

    // Get All Teams (GET)
    @GetMapping("/getAll")
    public ResponseEntity<List<TeamDto>> getAllTeams() {
        return ResponseEntity.ok(teamService.getAllTeams());
    }

    // Get Team by ID (GET)
    @GetMapping("search/{id}")
    public ResponseEntity<TeamDto> getTeamById(@PathVariable Long id) {
        return ResponseEntity.ok(teamService.getTeamById(id));
    }

    // Update Team (PUT)
    @PutMapping("update/{id}")
    public ResponseEntity<TeamDto> updateTeam(@PathVariable Long id, @RequestBody TeamDto teamDto) {
        return ResponseEntity.ok(teamService.updateTeam(id, teamDto));
    }

    // Delete Team (DELETE)
    @DeleteMapping("delete/{id}")
    public ResponseEntity<String> deleteTeam(@PathVariable Long id) {
        teamService.deleteTeam(id);
        return ResponseEntity.ok("Team deleted successfully");
    }
}
