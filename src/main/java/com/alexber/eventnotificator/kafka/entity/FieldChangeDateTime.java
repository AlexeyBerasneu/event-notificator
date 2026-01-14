package com.alexber.eventnotificator.kafka.entity;

public record FieldChangeDateTime(
        String oldField,
        String newField
) {
}
