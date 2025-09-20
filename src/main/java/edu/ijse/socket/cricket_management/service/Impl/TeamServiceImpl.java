package edu.ijse.socket.cricket_management.service.Impl;

import edu.ijse.socket.cricket_management.dto.TeamDto;
import edu.ijse.socket.cricket_management.entity.Team;
import edu.ijse.socket.cricket_management.repository.TeamRepository;
import edu.ijse.socket.cricket_management.service.TeamService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class TeamServiceImpl implements TeamService {

    private final TeamRepository teamRepository;

    // Convert Team -> TeamDto
    private TeamDto mapToDto(Team team) {
        return new TeamDto(team.getId(), team.getName(), team.getCoach(),team.getWins());//team=wins filed eka add kra
    }

    // Convert TeamDto -> Team
    private Team mapToEntity(TeamDto dto) {
        return Team.builder()
                .id(dto.getId())
                .name(dto.getName())
                .coach(dto.getCoach())
                .build();
    }

    @Override
    public TeamDto createTeam(TeamDto teamDto) {
        Team team = mapToEntity(teamDto);
        Team savedTeam = teamRepository.save(team);
        return mapToDto(savedTeam);
    }

    @Override
    public List<TeamDto> getAllTeams() {
        return teamRepository.findAll()
                .stream()
                .map(this::mapToDto)
                .collect(Collectors.toList());
    }

    @Override
    public TeamDto getTeamById(Long id) {
        Team team = teamRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Team not found with ID: " + id));
        return mapToDto(team);
    }

    @Override
    public TeamDto updateTeam(Long id, TeamDto teamDto) {
        Team existingTeam = teamRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Team not found with ID: " + id));

        existingTeam.setName(teamDto.getName());
        existingTeam.setCoach(teamDto.getCoach());

        Team updatedTeam = teamRepository.save(existingTeam);
        return mapToDto(updatedTeam);
    }

    @Override
    public void deleteTeam(Long id) {
        if (!teamRepository.existsById(id)) {
            throw new RuntimeException("Team not found with ID: " + id);
        }
        teamRepository.deleteById(id);
    }
}
