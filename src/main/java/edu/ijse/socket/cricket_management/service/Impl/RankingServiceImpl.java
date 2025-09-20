package edu.ijse.socket.cricket_management.service.Impl;

import edu.ijse.socket.cricket_management.dto.RankingDTO;
import edu.ijse.socket.cricket_management.entity.Match;
import edu.ijse.socket.cricket_management.entity.Ranking;
import edu.ijse.socket.cricket_management.entity.Team;
import edu.ijse.socket.cricket_management.repository.MatchRepository;
import edu.ijse.socket.cricket_management.repository.RankingRepository;
import edu.ijse.socket.cricket_management.repository.TeamRepository;
import edu.ijse.socket.cricket_management.service.RankingService;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;

@Service
public class RankingServiceImpl implements RankingService {

    private final TeamRepository teamRepository;
    private final MatchRepository matchRepository;
    private final RankingRepository rankingRepository;

    // ✅ FIXED: include rankingRepository in the constructor
    public RankingServiceImpl(TeamRepository teamRepository,
                              MatchRepository matchRepository,
                              RankingRepository rankingRepository) {
        this.teamRepository = teamRepository;
        this.matchRepository = matchRepository;
        this.rankingRepository = rankingRepository;
    }

    @Override
    public List<RankingDTO> getRankings() {
        List<Team> teams = teamRepository.findAll();
        List<Match> matches = matchRepository.findAll();

        List<RankingDTO> rankings = new ArrayList<>();

        for (Team team : teams) {
            int wins = 0;
            int losses = 0;

            for (Match match : matches) {
                if (match.getResult() == null || match.getResult().equalsIgnoreCase("Pending")) continue;

                if (match.getResult().equalsIgnoreCase(team.getName() + " Won")) {
                    wins++;
                } else if (match.getTeamA().getId().equals(team.getId())
                        && match.getResult().equalsIgnoreCase(match.getTeamB().getName() + " Won")) {
                    losses++;
                } else if (match.getTeamB().getId().equals(team.getId())
                        && match.getResult().equalsIgnoreCase(match.getTeamA().getName() + " Won")) {
                    losses++;
                }
            }

            int played = wins + losses;
            int points = wins * 2; // 2 points per win
            rankings.add(new RankingDTO(team.getName(), played, wins, losses, points));
        }

        // Sort descending by points
        rankings.sort(Comparator.comparingInt(RankingDTO::getPoints).reversed());
        return rankings;
    }

    @Override
    public RankingDTO saveRanking(RankingDTO dto) {
        Ranking ranking = new Ranking();
        ranking.setMatchesPlayed(dto.getMatchesPlayed());
        ranking.setWins(dto.getWins());
        ranking.setLosses(dto.getLosses());
        ranking.setPoints(dto.getPoints());

        // ⚠️ You probably need to fetch Team from teamRepository
        Team team = teamRepository.findByName(dto.getTeamName())
                .orElseThrow(() -> new RuntimeException("Team not found"));
        ranking.setTeam(team);

        Ranking saved = rankingRepository.save(ranking);

        return new RankingDTO(
                saved.getTeam().getName(),
                saved.getMatchesPlayed(),
                saved.getWins(),
                saved.getLosses(),
                saved.getPoints()
        );
    }
}
