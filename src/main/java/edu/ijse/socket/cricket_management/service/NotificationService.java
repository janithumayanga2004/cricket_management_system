package edu.ijse.socket.cricket_management.service;

import edu.ijse.socket.cricket_management.entity.Notification;
import edu.ijse.socket.cricket_management.repository.NotificationRepository;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;

@Service
public class NotificationService {
    private final NotificationRepository repository;
    public NotificationService(NotificationRepository repository) { this.repository = repository; }

    public List<Notification> getAllNotifications() { return repository.findAll(); }
    public Notification createNotification(String type, String message) {
        Notification notification = new Notification(type, message, LocalDateTime.now());
        return repository.save(notification);
    }
}
