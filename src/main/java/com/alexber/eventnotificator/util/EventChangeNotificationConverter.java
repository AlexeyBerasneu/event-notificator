package com.alexber.eventnotificator.util;

import com.alexber.eventnotificator.entity.eventnotification.EventChangeNotificationDto;
import com.alexber.eventnotificator.entity.eventnotification.EventNotificationEntity;
import com.alexber.eventnotificator.kafka.entity.FieldChangeDateTime;
import com.alexber.eventnotificator.kafka.entity.FieldChangeInteger;
import com.alexber.eventnotificator.kafka.entity.FieldChangeLong;
import com.alexber.eventnotificator.kafka.entity.FieldChangeString;
import org.springframework.stereotype.Component;

@Component
public class EventChangeNotificationConverter {

    public EventChangeNotificationDto toEventChangeNotificationDto(EventNotificationEntity event) {
        return new EventChangeNotificationDto(
                event.getEventId(),
                compareFieldString(event.getName()) ? null : event.getName(),
                compareFieldInteger(event.getMaxPlaces()) ? null : event.getMaxPlaces(),
                compareFieldDateTime(event.getDate()) ? null : event.getDate(),
                compareFieldInteger(event.getCost()) ? null : event.getCost(),
                compareFieldInteger(event.getDuration()) ? null : event.getDuration(),
                compareFieldLong(event.getLocationId()) ? null : event.getLocationId()
        );
    }

    private boolean compareFieldInteger(FieldChangeInteger fieldChangeInteger) {
        return fieldChangeInteger.oldField().equals(fieldChangeInteger.newField());
    }

    private boolean compareFieldLong(FieldChangeLong fieldChangeLong) {
        return fieldChangeLong.oldField().equals(fieldChangeLong.newField());
    }

    private boolean compareFieldString(FieldChangeString fieldChangeString) {
        return fieldChangeString.oldField().equals(fieldChangeString.newField());
    }

    private boolean compareFieldDateTime(FieldChangeDateTime fieldChangeDateTime) {
        return fieldChangeDateTime.oldField().equals(fieldChangeDateTime.newField());
    }


}
