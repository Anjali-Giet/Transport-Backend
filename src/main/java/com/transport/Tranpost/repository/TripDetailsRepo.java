package com.transport.Tranpost.repository;


import com.transport.Tranpost.entity.TripDetailsEntity;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.CrudRepository;
import org.springframework.data.repository.query.Param;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

public interface TripDetailsRepo extends CrudRepository<TripDetailsEntity,Long> {

    @Query(value = "select * from trip_details where user_id = :userId",nativeQuery = true)
    List<TripDetailsEntity> findByUserId(@Param("userId") Long UserId);

    @Query(value = "select * from trip_details where from_to = :fromTo and vehicle_id=:vehicleId",nativeQuery = true)
    List<TripDetailsEntity> findByfromTo(@Param("fromTo") String fromTo,@Param("vehicleId") Long vehicleId);

    @Modifying
    @Transactional
     @Query(value = "insert into trip_details(user_id, vehicle_id, from_to, trip_rate, driver_rate) values(:userId, :vehicleId, :fromTo, :tripRate, :driverRate)",nativeQuery = true)
    void addTrip(@Param("userId") Long userId,
                 @Param("vehicleId") Long vehicleId,
                 @Param("fromTo") String fromTo,
                 @Param("tripRate") Double tripRate,
                 @Param("driverRate") Double driverRate);
}
