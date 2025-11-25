package com.transport.Tranpost.entity;


import jakarta.persistence.*;
import lombok.Data;

import java.time.LocalDate;

@Entity
@Data
@Table(name = "total_calculation")
public class TotalCalculationEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private Long userId;
    private  Long vehicleId;
    private String fromTo;
    private Double tripRate;
    private Double diesel;
    private Double dieselRate;
    private Double totalDiesel;
    private Double Driver;
    private  Double maintenance;
    private  Double paper;
    private  Double grandTotal;

    private LocalDate selectedDate;
    private  Integer month;
    private Integer year;

}
