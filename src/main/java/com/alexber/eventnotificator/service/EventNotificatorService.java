package com.alexber.eventnotificator.service;

import com.alexber.eventnotificator.entity.eventnotification.EventChangeNotificationDto;
import com.alexber.eventnotificator.entity.eventnotification.EventNotificationEntity;
import com.alexber.eventnotificator.kafka.entity.KafkaEvent;
import com.alexber.eventnotificator.repository.EventKafkaRepository;
import com.alexber.eventnotificator.repository.UserRepository;
import com.alexber.eventnotificator.util.EventChangeNotificationConverter;
import com.alexber.eventnotificator.util.KafkaConverter;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class EventNotificatorService {

    private final Logger logger = LoggerFactory.getLogger(EventNotificatorService.class);
    private final EventKafkaRepository eventKafkaRepository;
    private final UserRepository userRepository;
    private final KafkaConverter kafkaConverter;
    private final EventChangeNotificationConverter eventChangeNotificationConverter;

    public EventNotificatorService(EventKafkaRepository eventKafkaRepository, UserRepository userRepository, KafkaConverter kafkaConverter, EventChangeNotificationConverter eventChangeNotificationConverter) {
        this.eventKafkaRepository = eventKafkaRepository;
        this.userRepository = userRepository;
        this.kafkaConverter = kafkaConverter;
        this.eventChangeNotificationConverter = eventChangeNotificationConverter;
    }

    public EventNotificationEntity createEventNotification(KafkaEvent kafkaEvent) {
        logger.info("Creating event notification for event with id = {}", kafkaEvent.eventId());
        return eventKafkaRepository.save(kafkaConverter.convertToEntity(kafkaEvent));
    }

    public List<EventChangeNotificationDto> getEventNotifications(Long userId) {
        return eventKafkaRepository.findUnreadByVisitorId(userId).stream()
                .map(eventChangeNotificationConverter::toEventChangeNotificationDto)
                .collect(Collectors.toList());
    }

    @Transactional
    public void markNotificationsRead(Long userId, List<Long> notificationIds) {
        if (notificationIds.isEmpty()) {
            return;
        }
        eventKafkaRepository.markReadForVisitor(userId,notificationIds);
    }
}
