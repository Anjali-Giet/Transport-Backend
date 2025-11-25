package com.transport.Tranpost.service;

import com.transport.Tranpost.dto.VehicleDto;
import com.transport.Tranpost.entity.UsersEntity;
import com.transport.Tranpost.entity.VehicleEntity;
import com.transport.Tranpost.repository.UserRepo;
import com.transport.Tranpost.repository.VehicleRopo;
import com.transport.Tranpost.util.EncryptionUtil;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class VehicleService {

    @Autowired
    private VehicleRopo vehicleRopo;

    @Autowired
    private UserRepo userRepo;


    @Autowired
    private EncryptionUtil encryptionUtil;

    public  String addVehicle(String encryptedData)
    {
        VehicleDto vehicleDto = encryptionUtil.decryptToObject(encryptedData, VehicleDto.class);

        Authentication auth = SecurityContextHolder.getContext().getAuthentication();
        String username = auth.getName();

        UsersEntity user = userRepo.getUserByUsername(username).get(0);

        vehicleRopo.addVehicle(user.getId(),vehicleDto.getVehicleNo());
        return encryptionUtil.base64Encode("Vehicle added successfully");

    }

    public  String getVehicle()
    {
        Authentication auth = SecurityContextHolder.getContext().getAuthentication();
        String username = auth.getName();

        UsersEntity user = userRepo.getUserByUsername(username).get(0);

        List<VehicleEntity> vehicles = vehicleRopo.findByUserId(user.getId());

        String json = vehicles.stream()
                .map(v->"{\"vehicleNo\":\"" + v.getVehicleNo()+"\"}")
                .collect(Collectors.toList())
                .toString();

        return encryptionUtil.base64Encode(json);
    }
}
