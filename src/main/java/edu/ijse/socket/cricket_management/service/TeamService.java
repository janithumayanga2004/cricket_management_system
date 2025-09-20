package edu.ijse.socket.cricket_management.service;

import edu.ijse.socket.cricket_management.dto.TeamDto;
import java.util.List;

public interface TeamService {
    TeamDto createTeam(TeamDto teamDto);
    List<TeamDto> getAllTeams();
    TeamDto getTeamById(Long id);
    TeamDto updateTeam(Long id, TeamDto teamDto);
    void deleteTeam(Long id);
}
