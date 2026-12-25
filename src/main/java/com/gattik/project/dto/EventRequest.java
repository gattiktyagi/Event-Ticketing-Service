package com.gattik.project.dto;

import jakarta.validation.constraints.Future;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import jakarta.validation.constraints.Size;
import java.time.LocalDateTime;

public record EventRequest(
        @NotBlank(message = "Event title is required")
        @Size(max = 150, message = "Event title cannot exceed 150 characters")
        String eventTitle,

        @Size(max = 1000, message = "Description cannot exceed 1000 characters")
        String eventDescription,

        @NotNull(message = "Event date is required")
        @Future(message = "Event date must be in the future")
        LocalDateTime eventDate,

        @NotNull(message = "Total seats is required")
        @Positive(message = "Total seats must be greater than zero")
        Integer totalSeats
) {}
