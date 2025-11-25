package com.transport.Tranpost.controller;

import com.transport.Tranpost.service.TripDetailsService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.Map;

@RestController
@RequestMapping("/trip")
public class TripDetailsController {
    @Autowired
    TripDetailsService tripDetailsService;

    @PostMapping("/add")
    public String addTrip(@RequestBody Map<String,String> request)
    {
        return tripDetailsService.addTrip(request.get("data"));
    }

    @PostMapping("/get")
    public String getTrip(@RequestBody Map<String,String> request)
    {
        return tripDetailsService.getTrips();
    }
}
