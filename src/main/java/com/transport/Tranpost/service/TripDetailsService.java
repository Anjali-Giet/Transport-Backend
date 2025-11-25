package com.transport.Tranpost.service;

import com.transport.Tranpost.dto.TripDetailsDto;
import com.transport.Tranpost.entity.TripDetailsEntity;
import com.transport.Tranpost.entity.UsersEntity;
import com.transport.Tranpost.repository.TripDetailsRepo;
import com.transport.Tranpost.repository.UserRepo;
import com.transport.Tranpost.util.EncryptionUtil;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class TripDetailsService {

    @Autowired
    private TripDetailsRepo tripDetailsRepo;

    @Autowired
    private UserRepo userRepo;

    @Autowired
    EncryptionUtil encryptionUtil;

    public  String addTrip(String encryptedData)
    {
        TripDetailsDto dto = encryptionUtil.decryptToObject(encryptedData, TripDetailsDto.class);

        Authentication auth = SecurityContextHolder.getContext().getAuthentication();

        String username = auth.getName();

        UsersEntity user = userRepo.getUserByUsername(username).get(0);

        tripDetailsRepo.addTrip(user.getId(), dto.getVehicleId(), dto.getFromTo(),dto.getTripRate(), dto.getDriverRate());

        return encryptionUtil.base64Encode("New Trip details added");

    }

    public  String getTrips()
    {
        Authentication auth = SecurityContextHolder.getContext().getAuthentication();

        String username = auth.getName();

        UsersEntity user = userRepo.getUserByUsername(username).get(0);

        List<TripDetailsEntity> trips = (List<TripDetailsEntity>) tripDetailsRepo.findByUserId(user.getId());

        String json = trips.stream()
                .map(t -> "{\"vehicleId\":" + t.getVehicleId() +
                        ",\"fromTo\":\"" + t.getFromTo() +
                        "\",\"tripRate\":" + t.getTripRate() +
                        ",\"driverRate\":" + t.getDriverRate() + "}")
                .collect(Collectors.toList())
                .toString();


        return encryptionUtil.base64Encode(json);
    }
}
