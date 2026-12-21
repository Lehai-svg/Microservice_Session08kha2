package org.example.bookingservice.models.dto.responses;

public record BookingRes(
        Long id,
        String customerName,
        RoomRes room
) {
}
