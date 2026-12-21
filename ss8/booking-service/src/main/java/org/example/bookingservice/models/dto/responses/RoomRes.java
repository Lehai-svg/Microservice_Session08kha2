package org.example.bookingservice.models.dto.responses;

import org.example.bookingservice.models.constants.RoomStatus;

public record RoomRes(
        Long id,
        String name,
        RoomStatus status
) {
}
