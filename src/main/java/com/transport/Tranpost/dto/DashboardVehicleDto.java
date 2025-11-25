package com.transport.Tranpost.dto;

import lombok.Data;

@Data
public class DashboardVehicleDto {
    private Long vehicleID;
    private Double earning;
    private Double rateTotal;
    private Double expensesTotal;
    private  Long tripCount;
    private Double dieselTotal;
    private Double driverTotal;
    private Double maintenanceTotal;
    private Double paperTotal;
}
