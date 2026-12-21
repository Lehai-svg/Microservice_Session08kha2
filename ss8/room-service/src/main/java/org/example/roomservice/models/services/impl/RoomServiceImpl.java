package org.example.roomservice.models.services.impl;

import lombok.RequiredArgsConstructor;
import org.example.roomservice.exceptions.HttpNotFoundException;
import org.example.roomservice.models.entities.Room;
import org.example.roomservice.models.repositories.RoomRepository;
import org.example.roomservice.models.services.RoomService;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class RoomServiceImpl implements RoomService {
    private final RoomRepository roomRepository;

    @Override
    public Room findById(Long id) {
        return roomRepository.findById(id).orElseThrow(() -> new HttpNotFoundException("Room not found with id = " + id));
    }
}
