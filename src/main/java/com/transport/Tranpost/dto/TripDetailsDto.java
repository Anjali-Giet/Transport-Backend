package com.transport.Tranpost.dto;


import lombok.Data;

@Data
public class TripDetailsDto {

    private Long vehicleId;
    private  String fromTo;
    private Double tripRate;
    private Double driverRate;
}
