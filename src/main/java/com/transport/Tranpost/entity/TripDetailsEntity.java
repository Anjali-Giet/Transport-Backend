package com.transport.Tranpost.entity;


import jakarta.persistence.*;
import lombok.Data;

import java.time.LocalDateTime;

@Entity
@Data
@Table(name = "trip_details")
public class TripDetailsEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private  Long id;

    private Long userId;
    private  Long vehicleId;
    private  String fromTo;
    private Double tripRate;
    private Double driverRate;

    private LocalDateTime createdAt = LocalDateTime.now();
}
