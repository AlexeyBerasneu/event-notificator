package com.alexber.eventnotificator.entity.eventnotification;

import java.util.List;

public record MarkNotificationsReadRequest(
        List<Long> notificationIds
) {
}
