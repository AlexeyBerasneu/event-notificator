package com.alexber.eventnotificator.kafka.entity;

public record FieldChangeInteger(
        Integer oldField,
        Integer newField
) {
}
