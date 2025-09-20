package edu.ijse.socket.cricket_management.service;

import edu.ijse.socket.cricket_management.dto.PlayerDto;
import java.util.List;

public interface PlayerService {
    PlayerDto createPlayer(PlayerDto playerDto);
    List<PlayerDto> getAllPlayers();
    PlayerDto getPlayerById(Long id);
    PlayerDto updatePlayer(Long id, PlayerDto playerDto);
    void deletePlayer(Long id);
}
