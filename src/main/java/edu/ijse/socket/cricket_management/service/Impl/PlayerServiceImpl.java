package edu.ijse.socket.cricket_management.service.Impl;

import edu.ijse.socket.cricket_management.dto.PlayerDto;
import edu.ijse.socket.cricket_management.entity.Player;
import edu.ijse.socket.cricket_management.entity.Team;
import edu.ijse.socket.cricket_management.repository.PlayerRepository;
import edu.ijse.socket.cricket_management.repository.TeamRepository;
import edu.ijse.socket.cricket_management.service.PlayerService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class PlayerServiceImpl implements PlayerService {

    private final PlayerRepository playerRepository;
    private final TeamRepository teamRepository;

    private PlayerDto mapToDto(Player player) {
        return new PlayerDto(
                player.getId(),
                player.getName(),
                player.getRole(),
                player.getTeam().getId(),
                player.getTeam().getName()
        );
    }

    private Player mapToEntity(PlayerDto dto) {
        Team team = teamRepository.findById(dto.getTeamId())
                .orElseThrow(() -> new RuntimeException("Team not found with ID: " + dto.getTeamId()));

        return Player.builder()
                .id(dto.getId())
                .name(dto.getName())
                .role(dto.getRole())
                .team(team)
                .build();
    }

    @Override
    public PlayerDto createPlayer(PlayerDto playerDto) {
        Player player = mapToEntity(playerDto);
        return mapToDto(playerRepository.save(player));
    }

    @Override
    public List<PlayerDto> getAllPlayers() {
        return playerRepository.findAll()
                .stream()
                .map(this::mapToDto)
                .collect(Collectors.toList());
    }

    @Override
    public PlayerDto getPlayerById(Long id) {
        Player player = playerRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Player not found with ID: " + id));
        return mapToDto(player);
    }

    @Override
    public PlayerDto updatePlayer(Long id, PlayerDto playerDto) {
        Player existingPlayer = playerRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Player not found with ID: " + id));

        existingPlayer.setName(playerDto.getName());
        existingPlayer.setRole(playerDto.getRole());

        Team team = teamRepository.findById(playerDto.getTeamId())
                .orElseThrow(() -> new RuntimeException("Team not found with ID: " + playerDto.getTeamId()));

        existingPlayer.setTeam(team);

        return mapToDto(playerRepository.save(existingPlayer));
    }

    @Override
    public void deletePlayer(Long id) {
        if (!playerRepository.existsById(id)) {
            throw new RuntimeException("Player not found with ID: " + id);
        }
        playerRepository.deleteById(id);
    }
}
