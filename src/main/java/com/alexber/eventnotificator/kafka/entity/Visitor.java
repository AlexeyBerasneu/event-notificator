package com.alexber.eventnotificator.kafka.entity;

public record Visitor(
        Long id,
        String login,
        Integer age
) {
}
