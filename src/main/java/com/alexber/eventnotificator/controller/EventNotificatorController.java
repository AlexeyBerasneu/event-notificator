package com.alexber.eventnotificator.controller;

import com.alexber.eventnotificator.entity.eventnotification.EventChangeNotificationDto;
import com.alexber.eventnotificator.entity.eventnotification.MarkNotificationsReadRequest;
import com.alexber.eventnotificator.entity.user.User;
import com.alexber.eventnotificator.service.EventNotificatorService;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/notifications")
public class EventNotificatorController {

    private final Logger logger = LoggerFactory.getLogger(EventNotificatorController.class);
    private final EventNotificatorService eventNotificatorService;

    public EventNotificatorController(EventNotificatorService eventNotificatorService) {
        this.eventNotificatorService = eventNotificatorService;
    }

    @GetMapping
    public List<EventChangeNotificationDto> getEventNotifications(@AuthenticationPrincipal User user) {
        logger.info("Get notifications for {}", user);
        return eventNotificatorService.getEventNotifications(user.id());
    }

    @PostMapping
    public ResponseEntity<Void> markNotificationsRead(@RequestBody MarkNotificationsReadRequest notificationIds,
                                                     @AuthenticationPrincipal User user) {
        logger.info("Mark notification read for {}", user);
        eventNotificatorService.markNotificationsRead(user.id(),notificationIds.notificationIds());
        return ResponseEntity.ok().build();
    }
}
