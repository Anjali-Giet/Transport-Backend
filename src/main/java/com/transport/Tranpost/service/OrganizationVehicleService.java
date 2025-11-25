package com.transport.Tranpost.service;


import com.transport.Tranpost.dto.OrganizationVehicleDto;
import com.transport.Tranpost.entity.OrganizationVehicleEntity;
import com.transport.Tranpost.entity.UsersEntity;
import com.transport.Tranpost.repository.OrganizationVehicleRepo;
import com.transport.Tranpost.repository.UserRepo;
import com.transport.Tranpost.util.EncryptionUtil;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class OrganizationVehicleService
{
    @Autowired
    OrganizationVehicleRepo organizationVehicleRepo;

    @Autowired
    UserRepo userRepo;

    @Autowired
    EncryptionUtil encryptionUtil;

    public String addOrganizationVehicle(String encryptedData)
    {
        OrganizationVehicleDto dto = encryptionUtil.decryptToObject(encryptedData, OrganizationVehicleDto.class);

        Authentication auth = SecurityContextHolder.getContext().getAuthentication();
        String username = auth.getName();

        UsersEntity users = userRepo.getUserByUsername(username).get(0);

        organizationVehicleRepo.addOrganizationVehicle(users.getId(), dto.getVehicleId(), dto.getOrganizationName());
        return  encryptionUtil.base64Encode("New Entry added");
    }

    public String getOrganizationVehicle()
    {
        Authentication auth = SecurityContextHolder.getContext().getAuthentication();
        String username = auth.getName();

        UsersEntity users = userRepo.getUserByUsername(username).get(0);

        List<OrganizationVehicleEntity> organizationVehicleEntities = organizationVehicleRepo.findByUserId(users.getId());

        String json = organizationVehicleEntities.stream()
                .map(o-> "{\"vehicleId\":" +o.getVehicleId() +
                        ",\"organizationname\":\"" + o.getOrganizationName() + "}")
                .collect(Collectors.toList())
                .toString();
        return encryptionUtil.base64Encode(json);
    }
}
