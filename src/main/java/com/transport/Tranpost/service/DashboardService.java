package com.transport.Tranpost.service;

import com.google.gson.Gson;
import com.transport.Tranpost.dto.*;
import com.transport.Tranpost.entity.UsersEntity;
import com.transport.Tranpost.repository.DashboardFilterRepo;
import com.transport.Tranpost.repository.UserRepo;
import com.transport.Tranpost.util.EncryptionUtil;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;

@Service
public class DashboardService {

    @Autowired
    private DashboardFilterRepo dashboardRepo;

    @Autowired
    private UserRepo userRepo;

    @Autowired
    private EncryptionUtil encryptionUtil;

    private final Gson gson = new Gson();

    public String getDashboard(String encryptedData) {
        // decrypt filter
        DashboardFilterDto filter = encryptionUtil.decryptToObject(encryptedData, DashboardFilterDto.class);
        int month = filter.getMonth();
        int year = filter.getYear();
        String mode = filter.getMode() != null ? filter.getMode().toUpperCase() : "MTD";

        // get logged-in user id
        Authentication auth = SecurityContextHolder.getContext().getAuthentication();
        String username = auth.getName();
        UsersEntity user = userRepo.getUserByUsername(username).get(0);
        Long userId = user.getId();

        List<Object[]> rows;
        if ("YTD".equals(mode)) {
            rows = dashboardRepo.getVehicleWiseYTD(userId, month, year);
        } else {
            rows = dashboardRepo.getVehicleWiseMTD(userId, month, year);
        }

        List<DashboardVehicleDto> vehicles = new ArrayList<>();
        DashboardVehicleDto grand = new DashboardVehicleDto();
        // init grand totals
        grand.setVehicleID(-1L);
        grand.setRateTotal(0.0);
        grand.setDieselTotal(0.0);
        grand.setDriverTotal(0.0);
        grand.setMaintenanceTotal(0.0);
        grand.setPaperTotal(0.0);
        grand.setExpensesTotal(0.0);
        grand.setTripCount(0L);
        grand.setEarning(0.0);

        for (Object[] r : rows) {
            // careful with types: nativeQuery returns BigInteger / BigDecimal depending on DB driver
            Long vehicleId = ((Number) r[0]).longValue();
            Double rateTotal = r[1] == null ? 0.0 : ((Number) r[1]).doubleValue();
            Double dieselTotal = r[2] == null ? 0.0 : ((Number) r[2]).doubleValue();
            Double driverTotal = r[3] == null ? 0.0 : ((Number) r[3]).doubleValue();
            Double maintenanceTotal = r[4] == null ? 0.0 : ((Number) r[4]).doubleValue();
            Double paperTotal = r[5] == null ? 0.0 : ((Number) r[5]).doubleValue();
            Double expensesTotal = r[6] == null ? 0.0 : ((Number) r[6]).doubleValue();
            Long tripCount = ((Number) r[7]).longValue();

            DashboardVehicleDto v = new DashboardVehicleDto();
            v.setVehicleID(vehicleId);
            v.setRateTotal(round(rateTotal));
            v.setDieselTotal(round(dieselTotal));
            v.setDriverTotal(round(driverTotal));
            v.setMaintenanceTotal(round(maintenanceTotal));
            v.setPaperTotal(round(paperTotal));
            v.setExpensesTotal(round(expensesTotal));
            v.setTripCount(tripCount);
            double earning = round(rateTotal - expensesTotal);
            v.setEarning(earning);

            // accumulate grand
            grand.setRateTotal(grand.getRateTotal() + v.getRateTotal());
            grand.setDieselTotal(grand.getDieselTotal() + v.getDieselTotal());
            grand.setDriverTotal(grand.getDriverTotal() + v.getDriverTotal());
            grand.setMaintenanceTotal(grand.getMaintenanceTotal() + v.getMaintenanceTotal());
            grand.setPaperTotal(grand.getPaperTotal() + v.getPaperTotal());
            grand.setExpensesTotal(grand.getExpensesTotal() + v.getExpensesTotal());
            grand.setTripCount(grand.getTripCount() + v.getTripCount());
            grand.setEarning(round(grand.getEarning() + v.getEarning()));

            vehicles.add(v);
        }

        DashboardResponseDto resp = new DashboardResponseDto();
        resp.setVehicleDtos(vehicles);
        resp.setGrandTotal(grand);

        String json = gson.toJson(resp);
        return encryptionUtil.base64Encode(json);
    }

    private double round(Double v) {
        if (v == null) return 0.0;
        BigDecimal bd = BigDecimal.valueOf(v).setScale(2, BigDecimal.ROUND_HALF_UP);
        return bd.doubleValue();
    }
}
