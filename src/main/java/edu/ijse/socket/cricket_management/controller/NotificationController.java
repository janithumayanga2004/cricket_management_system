package edu.ijse.socket.cricket_management.controller;

import edu.ijse.socket.cricket_management.entity.Notification;
import edu.ijse.socket.cricket_management.service.NotificationService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/notifications")
@CrossOrigin("*")
public class NotificationController {
    private final NotificationService service;
    public NotificationController(NotificationService service) { this.service = service; }

    @GetMapping("/getAll")
    public List<Notification> getAll() { return service.getAllNotifications(); }

    @PostMapping("/create")
    public Notification create(@RequestBody Notification notification) {
        return service.createNotification(notification.getType(),notification.getMessage());
    }
}
