package edu.ijse.socket.cricket_management.controller;

import edu.ijse.socket.cricket_management.dto.RankingDTO;
import edu.ijse.socket.cricket_management.service.RankingService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/rankings")
public class RankingController {

    private final RankingService rankingService;

    public RankingController(RankingService rankingService) {
        this.rankingService = rankingService;
    }

    @GetMapping("/getAll")
    public List<RankingDTO> getAllRankings() {
        return rankingService.getRankings();
    }

    @PostMapping("/save")
    public RankingDTO saveRanking(@RequestBody RankingDTO dto) {
        return rankingService.saveRanking(dto);
    }
}
