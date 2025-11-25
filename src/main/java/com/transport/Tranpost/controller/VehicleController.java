package com.transport.Tranpost.controller;

import com.transport.Tranpost.service.VehicleService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.Map;

@RestController
@RequestMapping("/vehicle")
public class VehicleController {

    @Autowired
    VehicleService vehicleService;
    @PostMapping("/add")
    public String addVehicle(@RequestBody Map<String,String> request)
    {
        return vehicleService.addVehicle(request.get("data"));
    }

    @PostMapping("/get")
    public  String getVehicle()
    {
        return vehicleService.getVehicle();
    }
}
