package com.alexber.eventnotificator.util;

import com.alexber.eventnotificator.entity.eventnotification.EventNotificationEntity;
import com.alexber.eventnotificator.kafka.entity.KafkaEvent;
import org.springframework.stereotype.Component;

@Component
public class KafkaConverter {

    public EventNotificationEntity convertToEntity(KafkaEvent kafkaEvent) {
        return new EventNotificationEntity(
                kafkaEvent.eventId(),
                kafkaEvent.changedBy(),
                kafkaEvent.ownerId(),
                kafkaEvent.name(),
                kafkaEvent.maxPlaces(),
                kafkaEvent.date(),
                kafkaEvent.cost(),
                kafkaEvent.duration(),
                kafkaEvent.locationId(),
                kafkaEvent.visitors()
        );
    }
}
