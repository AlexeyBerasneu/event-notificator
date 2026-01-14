package com.alexber.eventnotificator.entity.eventnotification;

import com.alexber.eventnotificator.kafka.entity.FieldChangeDateTime;
import com.alexber.eventnotificator.kafka.entity.FieldChangeInteger;
import com.alexber.eventnotificator.kafka.entity.FieldChangeLong;
import com.alexber.eventnotificator.kafka.entity.FieldChangeString;
import com.fasterxml.jackson.annotation.JsonInclude;

@JsonInclude(JsonInclude.Include.NON_NULL)
public record EventChangeNotificationDto(
        Long eventId,
        FieldChangeString name,
        FieldChangeInteger maxPlaces,
        FieldChangeDateTime date,
        FieldChangeInteger cost,
        FieldChangeInteger duration,
        FieldChangeLong locationId
) {
}
