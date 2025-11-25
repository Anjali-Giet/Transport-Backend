package com.transport.Tranpost.controller;

import com.transport.Tranpost.service.TotalCalculationService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.Map;

@RestController
@RequestMapping("/totalcalculation")
public class TotalCalculationController {
    @Autowired
    TotalCalculationService totalCalculationService;

    @PostMapping("/add")
    public String addTotalCalculation(@RequestBody Map<String,String> request)
    {
        return totalCalculationService.addTotalCalculation(request.get("data"));

    }

    @PostMapping("/get")
    public String getTotalCalculation(@RequestBody Map<String,String> request)
    {
        return totalCalculationService.getTotalCalculation();

    }
}
