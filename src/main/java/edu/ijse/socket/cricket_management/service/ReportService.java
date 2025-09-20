//package edu.ijse.socket.cricket_management.service;
//
//import edu.ijse.socket.cricket_management.dto.MatchDto;
//import edu.ijse.socket.cricket_management.dto.TeamDto;
//import edu.ijse.socket.cricket_management.entity.Match;
//import edu.ijse.socket.cricket_management.entity.Team;
//import edu.ijse.socket.cricket_management.repository.MatchRepository;
//import edu.ijse.socket.cricket_management.repository.TeamRepository;
//import lombok.RequiredArgsConstructor;
//import org.springframework.stereotype.Service;
//
//import java.util.List;
//
//@Service
//@RequiredArgsConstructor
//public class ReportService {
//
//    private final MatchRepository matchRepository;
//    private final TeamRepository teamRepository;
//
//    public List<MatchDto> getWinningMatches() {
//        List<MatchDto> matches = matchRepository.findByResultContainingIgnoreCase("wins")
//                .stream()
//                .map(m -> {
//                    MatchDto dto = new MatchDto(
//                            m.getId(),
//                            m.getTeamA().getId(),
//                            m.getTeamB().getId(),
//                            m.getTeamA().getName(),
//                            m.getTeamB().getName(),
//                            m.getDate().toString(),
//                            m.getLocation(),
//                            m.getResult(),
//                            m.getResultWickets()
//                    );
//                    // ✅ Debug log
//                    System.out.println("MATCH DTO CREATED → " + dto);
//                    return dto;
//                })
//                .toList();
//
//        System.out.println("TOTAL WINNING MATCHES: " + matches.size());
//        return matches;
//    }
//
//    public List<TeamDto> getTeamsPerformance() {
//        System.out.println("gtgtgtfbbtb");
//        List<TeamDto> teams = teamRepository.findAllByOrderByWinsDesc()
//                .stream()
//                .map(t -> {
//                    TeamDto dto = new TeamDto();
//                    dto.setId(t.getId());
//                    dto.setName(t.getName());
//                    dto.setWins(t.getWins() != 0 ? t.getWins() : 0); // avoid null
//                    System.out.println("TEAM DTO CREATED → " + dto);
//                    return dto;
//                })
//                .toList();
//
//        System.out.println("TOTAL TEAMS: " + teams.size());
//        return teams;
//    }
//}

package edu.ijse.socket.cricket_management.service;

import edu.ijse.socket.cricket_management.dto.MatchDto;
import edu.ijse.socket.cricket_management.dto.TeamDto;
import edu.ijse.socket.cricket_management.entity.Match;
import edu.ijse.socket.cricket_management.entity.Team;
import edu.ijse.socket.cricket_management.repository.MatchRepository;
import edu.ijse.socket.cricket_management.repository.TeamRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class ReportService {

    private final MatchRepository matchRepository;
    private final TeamRepository teamRepository;

    // ✅ Winning matches list
    public List<MatchDto> getWinningMatches() {
        return matchRepository.findAll().stream()
                .filter(m -> m.getResult() != null && !m.getResult().equalsIgnoreCase("Pending"))
                .map(m -> MatchDto.builder()
                        .id(m.getId())
                        .teamAId(m.getTeamA().getId())
                        .teamBId(m.getTeamB().getId())
                        .teamAName(m.getTeamA().getName())
                        .teamBName(m.getTeamB().getName())
                        .date(m.getDate())
                        .location(m.getLocation())
                        .result(m.getResult())
                        .resultWickets(m.getResultWickets())
                        .build()
                )
                .collect(Collectors.toList());
    }

    // ✅ Team ranking by wins
    public List<TeamDto> getTeamsPerformance() {
        return teamRepository.findAll().stream()
                .map(t -> {
                    TeamDto dto = new TeamDto();
                    dto.setId(t.getId());
                    dto.setName(t.getName());
                    dto.setWins(t.getWins() != 0 ? t.getWins() : 0);
                    return dto;
                })
                .sorted((t1, t2) -> Integer.compare(t2.getWins(), t1.getWins())) // sort desc by wins
                .collect(Collectors.toList());
    }
}
