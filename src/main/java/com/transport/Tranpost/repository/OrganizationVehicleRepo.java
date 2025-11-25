package com.transport.Tranpost.repository;

import com.transport.Tranpost.entity.OrganizationVehicleEntity;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.CrudRepository;
import org.springframework.data.repository.query.Param;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

public interface OrganizationVehicleRepo extends CrudRepository<OrganizationVehicleEntity,Long> {

    @Query(value = "select * from organization_link_with_vehicle where user_id = :userId",nativeQuery = true)
    List<OrganizationVehicleEntity> findByUserId(@Param("userId") Long userId);

    @Modifying
    @Transactional
    @Query(value = "insert into organization_link_with_vehicle(user_id, vehicle_id, organization_name) values(:userId, :vehicleId, :organizationName)",nativeQuery = true)
    void addOrganizationVehicle(@Param("userId") Long userId,
                                @Param("vehicleId") Long vehicleId,
                                @Param("organizationName") String organizationName);

}
