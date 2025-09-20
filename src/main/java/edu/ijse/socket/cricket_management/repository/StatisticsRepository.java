package edu.ijse.socket.cricket_management.repository;

import edu.ijse.socket.cricket_management.dto.StatisticsDto;
import edu.ijse.socket.cricket_management.entity.Statistics;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface StatisticsRepository extends JpaRepository<Statistics, Long> {

    @Query("SELECT new edu.ijse.socket.cricket_management.dto.StatisticsDto(" +
            "p.id, p.name, p.team.name, COUNT(m.id) + COUNT(m2.id)) " +
            "FROM Player p " +
            "LEFT JOIN Match m ON m.teamA = p.team " +
            "LEFT JOIN Match m2 ON m2.teamB = p.team " +
            "GROUP BY p.id, p.name, p.team.name")
    List<StatisticsDto> getPlayerStatistics();
}
