package com.alexber.eventnotificator.security;

import jakarta.validation.constraints.NotBlank;

public record UserCredentials(
        @NotBlank
        String login,
        @NotBlank
        String password
) {
}
