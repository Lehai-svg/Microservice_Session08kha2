package org.example.bookingservice.models.services;

import org.example.bookingservice.models.dto.responses.BookingRes;

public interface BookingService {
    BookingRes findById(Long id);
}
