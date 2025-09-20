package edu.ijse.socket.cricket_management.service;

import edu.ijse.socket.cricket_management.dto.RankingDTO;
import java.util.List;

public interface RankingService {
    List<RankingDTO> getRankings();

    RankingDTO saveRanking(RankingDTO rankingDTO);
}
