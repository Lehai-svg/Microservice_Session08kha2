package org.example.bookingservice.clients;

import org.example.bookingservice.models.dto.responses.RoomRes;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

@FeignClient(
        name = "room-service",
        path = "/api/v1/rooms"
)
public interface RoomClient {

    @GetMapping("/{roomId}")
    RoomRes findById(@PathVariable Long roomId);

}
