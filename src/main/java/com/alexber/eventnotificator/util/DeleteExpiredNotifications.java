package com.alexber.eventnotificator.util;

import com.alexber.eventnotificator.repository.EventKafkaRepository;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Component;
import org.springframework.transaction.annotation.Transactional;

@Component
public class DeleteExpiredNotifications {

    private final Logger logger = LoggerFactory.getLogger(DeleteExpiredNotifications.class);
    private final EventKafkaRepository eventKafkaRepository;

    public DeleteExpiredNotifications(EventKafkaRepository eventKafkaRepository) {
        this.eventKafkaRepository = eventKafkaRepository;
    }

    @Transactional
    @Scheduled(cron = "${notifications.stats.cron}")
    public void deleteNotifications() {
        logger.info("Deleting notifications}");
        eventKafkaRepository.deleteExpiredNotifications();
        logger.info("Notifications were deleted!");
    }
}
