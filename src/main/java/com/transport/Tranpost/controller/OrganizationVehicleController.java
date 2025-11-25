package com.transport.Tranpost.controller;

import com.transport.Tranpost.service.OrganizationVehicleService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.Map;

@RestController
@RequestMapping("/organizationvehicle")
public class OrganizationVehicleController {

    @Autowired
    OrganizationVehicleService organizationVehicleService;

    @PostMapping("/add")
    public String addOrganizationVehicle(@RequestBody Map<String,String> request)
    {
        return organizationVehicleService.addOrganizationVehicle(request.get("data"));
    }

    @PostMapping("/get")
    public String getOrganizationVehicle(@RequestBody Map<String,String> request)
    {
        return organizationVehicleService.getOrganizationVehicle();
    }
}
