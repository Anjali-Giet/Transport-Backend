package com.transport.Tranpost.dto;

import lombok.Data;

import java.util.List;

@Data
public class DashboardResponseDto {
    private List<DashboardVehicleDto> vehicleDtos;
    private DashboardVehicleDto grandTotal;
}
