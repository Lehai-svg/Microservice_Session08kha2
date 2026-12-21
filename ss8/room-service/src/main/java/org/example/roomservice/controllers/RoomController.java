package org.example.roomservice.controllers;

import lombok.RequiredArgsConstructor;
import org.example.roomservice.models.entities.Room;
import org.example.roomservice.models.services.RoomService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/v1/rooms")
@RequiredArgsConstructor
public class RoomController {
    private final RoomService roomService;

    @GetMapping("/{roomId}")
    public ResponseEntity<Room> findById(@PathVariable Long roomId) {
        return ResponseEntity.ok(roomService.findById(roomId));
    }
}
