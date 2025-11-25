package com.transport.Tranpost.dto;

import lombok.Data;

@Data
public class TotalCalculationDto {
    private String date;
    private Long vehicleId;
    private String fromTo;
    private Double diesel;
    private Double dieselRate;
    private Double driver;
    private Double maintenance;
    private Double paper;
}
