package edu.ijse.socket.cricket_management.repository;

import edu.ijse.socket.cricket_management.entity.Team;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface TeamRepository extends JpaRepository<Team, Long> {
    Optional<Team> findByName(String name);

    List<Team> findByWinsGreaterThan(int wins);

    // Get teams sorted by wins (best performance first)
    List<Team> findAllByOrderByWinsDesc();

    // Custom JPQL query (id, name, wins only)
    @Query("SELECT t FROM Team t WHERE t.wins IS NOT NULL ORDER BY t.wins DESC")
    List<Team> getTeamsWithWins();

    Team findTeamById(Long id);

}
