package edu.ijse.socket.cricket_management.controller;

import edu.ijse.socket.cricket_management.dto.MatchDto;
import edu.ijse.socket.cricket_management.dto.MatchUpdateDTO;
import edu.ijse.socket.cricket_management.service.MatchService;
import edu.ijse.socket.cricket_management.service.NotificationService;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/matches")
@CrossOrigin(origins = "*") // allow requests from frontend
@RequiredArgsConstructor
public class MatchController {

    private final MatchService matchService;
    private final NotificationService notificationService;

    // Create match
    @PostMapping("/create")
    public ResponseEntity<?> createMatch(@RequestBody MatchDto matchDto) {
        try {
            MatchDto createdMatch = matchService.createMatch(matchDto);

            // Create notification
            String message = createdMatch.getTeamAName() + " vs " + createdMatch.getTeamBName() + " on "
                    + createdMatch.getDate() + " at " + createdMatch.getLocation();
            notificationService.createNotification("Match", message);

            return ResponseEntity.ok(createdMatch);
        } catch (Exception e) {
            e.printStackTrace();
            return ResponseEntity.status(500).body("Error creating match: " + e.getMessage());
        }
    }

    // Get all matches
    @GetMapping("/getAll")
    public ResponseEntity<List<MatchDto>> getAllMatches() {
        return ResponseEntity.ok(matchService.getAllMatches());
    }

    // Get match by ID
    @GetMapping("/search/{id}")
    public ResponseEntity<?> getMatch(@PathVariable Long id) {
        try {
            return ResponseEntity.ok(matchService.getMatchById(id));
        } catch (Exception e) {
            return ResponseEntity.status(404).body(e.getMessage());
        }
    }

    // Update match result or match data
    @PutMapping("/update/{id}/{teamid}")
    public ResponseEntity<?> updateMatch(@PathVariable Long id, @PathVariable Long teamid, @RequestBody MatchDto matchDto) {
        try {
            MatchDto updatedMatch = matchService.updateMatch(id, matchDto, teamid);

            // Create notification for result update
            String message = updatedMatch.getTeamAName() + " vs " + updatedMatch.getTeamBName() + " result updated: " + updatedMatch.getResult();
            notificationService.createNotification("Result", message);

            return ResponseEntity.ok(updatedMatch);
        } catch (Exception e) {
            return ResponseEntity.status(500).body(e.getMessage());
        }
    }

    // Update other match fields
    @PutMapping("/update-match/{id}")
    public ResponseEntity<?> updateMatchData(
            @PathVariable Long id,
            @RequestBody MatchUpdateDTO matchDto,
            HttpServletRequest request,
            HttpServletResponse response) {
        try {
            MatchDto updatedMatch = matchService.updateMatch(id, matchDto);

            // Create notification for updated match info
            String message = updatedMatch.getTeamAName() + " vs " + updatedMatch.getTeamBName() + " match info updated";
            notificationService.createNotification("Match", message);

            return ResponseEntity.ok(updatedMatch);
        } catch (Exception e) {
            e.printStackTrace();
            return ResponseEntity.status(500).body(e.getMessage());
        }
    }

    // Delete match
    @DeleteMapping("/delete/{id}")
    public ResponseEntity<?> deleteMatch(@PathVariable Long id) {
        try {
            MatchDto deletedMatch = matchService.getMatchById(id); // fetch for notification
            matchService.deleteMatch(id);

            // Create notification for deleted match
            String message = deletedMatch.getTeamAName() + " vs " + deletedMatch.getTeamBName() + " match deleted";
            notificationService.createNotification("Match", message);

            return ResponseEntity.ok("Match deleted successfully");
        } catch (Exception e) {
            return ResponseEntity.status(500).body(e.getMessage());
        }
    }
}
