package com.alexber.eventnotificator.kafka.listener;

import com.alexber.eventnotificator.kafka.entity.KafkaEvent;
import com.alexber.eventnotificator.service.EventNotificatorService;
import org.apache.kafka.clients.consumer.ConsumerRecord;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Component;

@Component
public class EventKafkaListener {

    private final Logger logger = LoggerFactory.getLogger(EventKafkaListener.class);
    private final EventNotificatorService eventNotificatorService;

    public EventKafkaListener(EventNotificatorService eventNotificatorService) {
        this.eventNotificatorService = eventNotificatorService;
    }

    @KafkaListener(topics = "${kafka.topics.event-changes}", containerFactory = "containerFactory")
    public void listenEvent(ConsumerRecord<Long, KafkaEvent> record) {
        logger.info("Received record {}", record.value());
        eventNotificatorService.createEventNotification(record.value());
    }
}
