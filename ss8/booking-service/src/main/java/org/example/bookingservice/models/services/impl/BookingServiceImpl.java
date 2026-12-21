package org.example.bookingservice.models.services.impl;

import feign.FeignException;
import io.github.resilience4j.circuitbreaker.CallNotPermittedException;
import io.github.resilience4j.circuitbreaker.annotation.CircuitBreaker;
import io.github.resilience4j.ratelimiter.RequestNotPermitted;
import io.github.resilience4j.ratelimiter.annotation.RateLimiter;
import io.github.resilience4j.retry.annotation.Retry;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.example.bookingservice.clients.RoomClient;
import org.example.bookingservice.exceptions.HttpNotFoundException;
import org.example.bookingservice.models.dto.responses.BookingRes;
import org.example.bookingservice.models.dto.responses.RoomRes;
import org.example.bookingservice.models.entities.Booking;
import org.example.bookingservice.models.repositories.BookingRepository;
import org.example.bookingservice.models.services.BookingService;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

@Slf4j
@Service
@RequiredArgsConstructor
public class BookingServiceImpl implements BookingService {
    private final BookingRepository bookingRepository;
    private final RoomClient roomClient;

    @Override
    @Retry(
            name = "retryFindById",
            fallbackMethod = "retryFallback"
    )
    @CircuitBreaker(
            name = "circuitBreakerFindById",
            fallbackMethod = "circuitBreakerFallback"
    )
    @RateLimiter(
            name = "rateLimiterFindById",
            fallbackMethod = "rateLimiterFallback"
    )
    public BookingRes findById(Long id) {
        Booking booking = bookingRepository.findById(id)
                .orElseThrow(() -> new HttpNotFoundException("Booking not found with id = " + id));

        RoomRes room;
        try {
            room = roomClient.findById(booking.getRoomId());
        } catch (FeignException ex) {
            log.warn("Gọi Room thất bại, room={}, status={}", id, ex.status());
            throw ex;
        }

        return new BookingRes(booking.getId(), booking.getCustomerName(), room);
    }

    public BookingRes circuitBreakerFallback(Long id, CallNotPermittedException ex) {
        log.warn("Circuit Breakers chặn lời gọi từ Room, booking={}", id);

        throw new ResponseStatusException(
                HttpStatus.SERVICE_UNAVAILABLE,
                "Room call blocked by Circuit Breakers",
                ex
        );
    }

    public BookingRes retryFallback(Long id, FeignException ex) {
        throw new ResponseStatusException(
                HttpStatus.SERVICE_UNAVAILABLE,
                "Room không thể retry được nữa",
                ex
        );
    }

    public BookingRes rateLimiterFallback(Long id, RequestNotPermitted ex) {
        log.warn("Rate limiter từ chối request, booking={}", id);

        throw new ResponseStatusException(
                HttpStatus.SERVICE_UNAVAILABLE,
                "Too many availability requests",
                ex
        );
    }
}
