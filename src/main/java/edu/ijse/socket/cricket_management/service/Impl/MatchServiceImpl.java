package edu.ijse.socket.cricket_management.service.Impl;

import edu.ijse.socket.cricket_management.dto.MatchDto;
import edu.ijse.socket.cricket_management.dto.MatchUpdateDTO;
import edu.ijse.socket.cricket_management.entity.Match;
import edu.ijse.socket.cricket_management.entity.Team;
import edu.ijse.socket.cricket_management.repository.MatchRepository;
import edu.ijse.socket.cricket_management.repository.TeamRepository;
import edu.ijse.socket.cricket_management.service.MatchService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;
  
@Service
@RequiredArgsConstructor
public class MatchServiceImpl implements MatchService {

    private final MatchRepository matchRepository;
    private final TeamRepository teamRepository;

    private MatchDto mapToDto(Match match) {
        return MatchDto.builder()
                .id(match.getId())
                .teamAId(match.getTeamA().getId())
                .teamBId(match.getTeamB().getId())
                .teamAName(match.getTeamA().getName())
                .teamBName(match.getTeamB().getName())
                .date(match.getDate())
                .location(match.getLocation())
                .result(match.getResult())
                .resultWickets(match.getResultWickets()) // ✅ include in response
                .build();
    }

    @Override
    public MatchDto createMatch(MatchDto matchDto) {
        Team teamA = teamRepository.findById(matchDto.getTeamAId())
                .orElseThrow(() -> new RuntimeException("Team A not found"));
        Team teamB = teamRepository.findById(matchDto.getTeamBId())
                .orElseThrow(() -> new RuntimeException("Team B not found"));

        Match match = Match.builder()
                .teamA(teamA)
                .teamB(teamB)
                .date(matchDto.getDate())
                .location(matchDto.getLocation())
                .result(matchDto.getResult() != null ? matchDto.getResult() : "Pending")
                .resultWickets(matchDto.getResultWickets() != null ? matchDto.getResultWickets() : 0) // ✅ save with default
                .build();

        return mapToDto(matchRepository.save(match));
    }

    @Override
    public List<MatchDto> getAllMatches() {
        return matchRepository.findAll().stream()
                .map(this::mapToDto)
                .collect(Collectors.toList());
    }

    @Override
    public MatchDto getMatchById(Long id) {
        return matchRepository.findById(id)
                .map(this::mapToDto)
                .orElseThrow(() -> new RuntimeException("Match not found"));
    }

    @Override
    public MatchDto updateMatch(Long id, MatchDto matchDto, Long teamId) {
        Match existing = matchRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Match not found"));

        Team teamA = teamRepository.findById(matchDto.getTeamAId())
                .orElseThrow(() -> new RuntimeException("Team A not found"));
        Team teamB = teamRepository.findById(matchDto.getTeamBId())
                .orElseThrow(() -> new RuntimeException("Team B not found"));

        Team winTeam = teamRepository.findTeamById(teamId);
        //update wins +1
        winTeam.setWins(winTeam.getWins()+1);
        teamRepository.save(winTeam);

        existing.setTeamA(teamA);
        existing.setTeamB(teamB);
        existing.setDate(matchDto.getDate());
        existing.setLocation(matchDto.getLocation());
        existing.setResult(matchDto.getResult());
        existing.setResultWickets(matchDto.getResultWickets() != null ? matchDto.getResultWickets() : 0); // ✅ update field

        return mapToDto(matchRepository.save(existing));
    }

    @Override
    public MatchDto updateMatch(Long id, MatchUpdateDTO matchDto) {
        Match existing = matchRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Match not found"));

        Team teamA = teamRepository.findById(matchDto.getTeamAId())
                .orElseThrow(() -> new RuntimeException("Team A not found"));
        Team teamB = teamRepository.findById(matchDto.getTeamBId())
                .orElseThrow(() -> new RuntimeException("Team B not found"));

        existing.setTeamA(teamA);
        existing.setTeamB(teamB);
        existing.setDate(matchDto.getDate());
        existing.setLocation(matchDto.getLocation());
        existing.setResult(matchDto.getResult());
        return mapToDto(matchRepository.save(existing));
    }

    @Override
    public void deleteMatch(Long id) {
        if (!matchRepository.existsById(id)) {
            throw new RuntimeException("Match not found");
        }
        matchRepository.deleteById(id);
    }
}
