package com.gattik.project.dto;

import java.time.LocalDateTime;
import java.util.UUID;

public record EventResponse(
        UUID eventId,
        String eventTitle,
        String eventDescription,
        LocalDateTime eventDate,
        Integer totalSeats,
        Integer availableSeats
) {
}
