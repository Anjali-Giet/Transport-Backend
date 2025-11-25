// DashboardController.java
package com.transport.Tranpost.controller;

import com.transport.Tranpost.service.DashboardService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.Map;

@RestController
@RequestMapping("/dashboard")
public class DashboardController {

    @Autowired
    private DashboardService dashboardService;

    @PostMapping
    public String getDashboard(@RequestBody Map<String, String> request) {
        String encryptedData = request.get("data");
        return dashboardService.getDashboard(encryptedData);
    }
}
