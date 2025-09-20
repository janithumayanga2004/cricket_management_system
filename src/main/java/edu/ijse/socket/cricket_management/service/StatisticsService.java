package edu.ijse.socket.cricket_management.service;

import edu.ijse.socket.cricket_management.dto.StatisticsDto;

import java.util.List;

public interface StatisticsService {
    List<StatisticsDto> getAllPlayerStatistics();
}
