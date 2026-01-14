package com.alexber.eventnotificator.kafka.entity;

public record FieldChangeLong(
        Long oldField,
        Long newField
) {
}
