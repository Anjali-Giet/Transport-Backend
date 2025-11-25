package com.transport.Tranpost.service;

import com.transport.Tranpost.dto.TotalCalculationDto;
import com.transport.Tranpost.entity.TotalCalculationEntity;
import com.transport.Tranpost.entity.TripDetailsEntity;
import com.transport.Tranpost.entity.UsersEntity;
import com.transport.Tranpost.repository.TotalCalculationRepo;
import com.transport.Tranpost.repository.TripDetailsRepo;
import com.transport.Tranpost.repository.UserRepo;
import com.transport.Tranpost.util.EncryptionUtil;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.util.List;
import java.util.stream.Collectors;

@Service
public class TotalCalculationService {
    @Autowired
    TotalCalculationRepo totalCalculationRepo;

    @Autowired
    UserRepo userRepo;

    @Autowired
    TripDetailsRepo tripDetailsRepo;

    @Autowired
    EncryptionUtil encryptionUtil;

    public String addTotalCalculation(String encryptedData)
    {
        TotalCalculationDto dto = encryptionUtil.decryptToObject(encryptedData, TotalCalculationDto.class);

        Authentication auth = SecurityContextHolder.getContext().getAuthentication();

        String username = auth.getName();

        UsersEntity user = userRepo.getUserByUsername(username).get(0);


        List<TripDetailsEntity> list =
                tripDetailsRepo.findByfromTo(dto.getFromTo(), dto.getVehicleId());

        if (list.isEmpty()) {
            throw new RuntimeException("Trip details not found");
        }

        TripDetailsEntity tripDetailsEntity = list.get(0);
        double tripRate = tripDetailsEntity!=null ? tripDetailsEntity.getTripRate() :0.0;

        double totalDiesel = dto.getDiesel() + dto.getDieselRate();
        double grandTotal = tripRate + totalDiesel + dto.getDriver() +dto.getPaper()+ dto.getPaper();

        LocalDate selectDate = LocalDate.parse(dto.getDate());

        int month = selectDate.getMonthValue();
        int year = selectDate.getYear();

        totalCalculationRepo.addTotal(user.getId(),dto.getVehicleId(),dto.getFromTo(),tripRate,dto.getDiesel(),dto.getDieselRate(),totalDiesel,dto.getDriver(),dto.getMaintenance(),dto.getPaper(),grandTotal,selectDate,month,year);

        return encryptionUtil.base64Encode("Total calcultion saved successfully");

    }

    public String getTotalCalculation()
    {
        Authentication auth = SecurityContextHolder.getContext().getAuthentication();
        String username = auth.getName();

        UsersEntity users = userRepo.getUserByUsername(username).get(0);

        List<TotalCalculationEntity> total =  totalCalculationRepo.findByUserId(users.getId());

        String json = total.stream()
                .map(t -> "{" +
                        "\"vehicleId\":" + t.getVehicleId() +
                        ",\"fromTo\":\"" + t.getFromTo() + "\"" +
                        ",\"diesel\":" + t.getDiesel() +
                        ",\"dieselRate\":" + t.getDieselRate() +
                        ",\"totalDiesel\":" + t.getTotalDiesel() +
                        ",\"driver\":" + t.getDriver() +
                        ",\"paper\":" + t.getPaper() +
                        ",\"maintenance\":" + t.getMaintenance() +
                        ",\"grandTotal\":" + t.getGrandTotal() +
                        ",\"date\":\"" + t.getSelectedDate() + "\"" +
                        ",\"month\":" + t.getMonth() +
                        ",\"year\":" + t.getYear() +
                        "}")
                .collect(Collectors.toList())
                .toString();


        return encryptionUtil.base64Encode(json);

    }
}
