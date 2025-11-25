package com.transport.Tranpost.entity;


import jakarta.persistence.*;
import lombok.Data;

import java.time.LocalDateTime;

@Entity
@Data
@Table(name = "organization_link_with_vehicle")
public class OrganizationVehicleEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private  Long id;

    private Long userId;
    private  Long vehicleId;
    private  String organizationName;

    private LocalDateTime createdAt = LocalDateTime.now();
}
