package org.example.bookingservice.controllers;

import lombok.RequiredArgsConstructor;
import org.example.bookingservice.models.dto.responses.BookingRes;
import org.example.bookingservice.models.services.BookingService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/v1/bookings")
@RequiredArgsConstructor
public class BookingController {
    private final BookingService bookingService;

    @GetMapping("/{bookingId}")
    public ResponseEntity<BookingRes> findById(@PathVariable Long bookingId) {
        return ResponseEntity.ok(bookingService.findById(bookingId));
    }

}
