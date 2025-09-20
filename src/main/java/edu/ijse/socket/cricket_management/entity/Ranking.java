package edu.ijse.socket.cricket_management.entity;

import edu.ijse.socket.cricket_management.entity.Team;
import jakarta.persistence.*;
import lombok.Data;

@Entity
@Table(name = "ranking")
@Data
public class Ranking {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "matches_played")
    private int matchesPlayed;

    private int wins;
    private int losses;
    private int points;
    private Integer position;

    @ManyToOne
    @JoinColumn(name = "team_id", nullable = false)
    private Team team;
}
