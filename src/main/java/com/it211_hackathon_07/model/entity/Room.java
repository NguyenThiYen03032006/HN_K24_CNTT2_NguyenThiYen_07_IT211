package com.it211_hackathon_07.model.entity;

import jakarta.persistence.*;
import lombok.*;

@Entity
@Table(name = "rooms")
@AllArgsConstructor
@NoArgsConstructor
@Data
@Builder
public class Room {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "room_number")
    private String roomNumber;

    @Column(name = "room_type")
    private String roomType;

    @Column(name = "price_per_night")
    private Double pricePerNight;
    private StatusType status;
    private Boolean isDeleted;
}
