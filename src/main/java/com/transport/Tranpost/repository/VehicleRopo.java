package com.transport.Tranpost.repository;

import com.transport.Tranpost.entity.VehicleEntity;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.CrudRepository;
import org.springframework.data.repository.query.Param;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

public interface VehicleRopo extends CrudRepository<VehicleEntity,Long> {

    @Query(value = "select * from vehicles where user_id = :userId",nativeQuery = true)
    List<VehicleEntity> findByUserId(@Param("userId") Long userId);

    @Modifying
    @Transactional
    @Query(value = "insert into vehicles(user_id,vehicle_no) values(:userId,:vehicleNo)",nativeQuery = true)
    void addVehicle(@Param("userId") Long userId,@Param("vehicleNo") String vehicleNo );
}
