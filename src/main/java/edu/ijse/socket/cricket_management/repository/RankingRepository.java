package edu.ijse.socket.cricket_management.repository;

import edu.ijse.socket.cricket_management.entity.Ranking;
import edu.ijse.socket.cricket_management.entity.Team;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface RankingRepository extends JpaRepository<Ranking, Long> {
}
