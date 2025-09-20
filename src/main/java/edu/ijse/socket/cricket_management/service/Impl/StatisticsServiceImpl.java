package edu.ijse.socket.cricket_management.service.Impl;

import edu.ijse.socket.cricket_management.dto.StatisticsDto;
import edu.ijse.socket.cricket_management.repository.StatisticsRepository;
import edu.ijse.socket.cricket_management.service.StatisticsService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class StatisticsServiceImpl implements StatisticsService {

    private final StatisticsRepository statisticsRepository;

    @Override
    public List<StatisticsDto> getAllPlayerStatistics() {
        return statisticsRepository.getPlayerStatistics();
    }
}
