package edu.ijse.socket.cricket_management.repository;

import edu.ijse.socket.cricket_management.entity.Player;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface PlayerRepository extends JpaRepository<Player, Long> {
    @Query("SELECT p FROM Player p WHERE p.team.id = :teamId")
    List<Player> findPlayersByTeam(Long teamId);
}
