package edu.ijse.socket.cricket_management.repository;

import edu.ijse.socket.cricket_management.entity.Match;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface MatchRepository extends JpaRepository<Match, Long> {
    List<Match> findByResultContainingIgnoreCase(String keyword);

    // 2. Get all winning matches (JPQL version)
    @Query("SELECT m FROM Match m WHERE LOWER(m.result) LIKE %:keyword%")
    List<Match> findWinningMatches(String keyword);

    // 3. Get matches won by a specific team
    @Query("SELECT m FROM Match m WHERE m.result LIKE %:teamName%")
    List<Match> findMatchesWonByTeam(String teamName);

}
