package com.transport.Tranpost.repository;

import com.transport.Tranpost.entity.TotalCalculationEntity;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.CrudRepository;
import org.springframework.data.repository.query.Param;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDate;
import java.util.List;

public interface TotalCalculationRepo extends CrudRepository<TotalCalculationEntity,Long> {

    @Query(value = "select * from total_calculation where user_id = :userId", nativeQuery = true)
    List<TotalCalculationEntity> findByUserId(@Param("userId") Long userId);

    @Modifying
    @Transactional
    @Query(value = "insert into total_calculation(user_id, vehicle_id, from_to, trip_rate, diesel, diesel_rate, total_diesel, driver, maintenance, paper, grand_total, selected_date, month, year) " +
            "values(:userId, :vehicleId, :fromTo, :tripRate, :diesel, :dieselRate, :totalDiesel, :driver, :maintenance, :paper, :grandTotal, :selectedDate, :month, :year)", nativeQuery = true)
    void addTotal(@Param("userId") Long userId,
                  @Param("vehicleId") Long vehicleId,
                  @Param("fromTo") String fromTo,
                  @Param("tripRate") Double tripRate,
                  @Param("diesel") Double diesel,
                  @Param("dieselRate") Double dieselRate,
                  @Param("totalDiesel") Double totalDiesel,
                  @Param("driver") Double driver,
                  @Param("maintenance") Double maintenance,
                  @Param("paper") Double paper,
                  @Param("grandTotal") Double grandTotal,
                  @Param("selectedDate") LocalDate selectedDate,
                  @Param("month") Integer month,
                  @Param("year") Integer year);
}
