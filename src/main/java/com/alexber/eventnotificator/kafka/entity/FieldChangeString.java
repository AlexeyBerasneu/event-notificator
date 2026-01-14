package com.alexber.eventnotificator.kafka.entity;

public record FieldChangeString(
        String oldField,
        String newField
) {
}
