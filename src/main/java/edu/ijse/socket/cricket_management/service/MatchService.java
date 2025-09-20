package edu.ijse.socket.cricket_management.service;

import edu.ijse.socket.cricket_management.dto.MatchDto;
import edu.ijse.socket.cricket_management.dto.MatchUpdateDTO;

import java.util.List;

public interface MatchService {
    MatchDto createMatch(MatchDto matchDto);
    List<MatchDto> getAllMatches();
    MatchDto getMatchById(Long id);
    MatchDto updateMatch(Long id, MatchDto matchDto, Long teamId);
    MatchDto updateMatch(Long id, MatchUpdateDTO matchDto);
    void deleteMatch(Long id);
}
