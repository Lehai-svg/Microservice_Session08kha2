package org.example.roomservice.models.entities;

import jakarta.persistence.*;
import lombok.*;
import org.example.roomservice.models.constants.RoomStatus;

@Entity
@Table(name = "rooms")
@NoArgsConstructor
@AllArgsConstructor
@Getter
@Setter
@Builder
public class Room {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "name")
    private String name;

    @Column(name = "status")
    @Enumerated(EnumType.STRING)
    private RoomStatus status;
}
