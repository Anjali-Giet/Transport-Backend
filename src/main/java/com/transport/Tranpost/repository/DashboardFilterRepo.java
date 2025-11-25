package com.transport.Tranpost.repository;

import com.transport.Tranpost.entity.TotalCalculationEntity;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.CrudRepository;
import org.springframework.data.repository.query.Param;

import java.util.List;

public interface DashboardFilterRepo extends CrudRepository<TotalCalculationEntity,Long> {
    @Query(value = "select vehicle_id,"+"COALESCE(SUM(trip_rate),0) as rate_total,"+"COALESCE(SUM(diesel),0) as diesel_total,"+"COALESCE(SUM(driver),0) as driver_total," + "COALESCE(SUM(maintenance),0) as maintenance_total,"+
    "COALESCE(SUM(paper),0) as paper_total,"+"COALESCE(SUM(diesel+driver+maintance+paper),0) as expences_total"+"Count(*) as trip_count," + "from total_calculation"+"where user_id = :userId AND month = :month AND year=:year"+"Group By vehicle_id",nativeQuery = true)
    List<Object[]> getVehicleWiseMTD(@Param("userId") Long useID,
                                     @Param("month") int month,
                                     @Param("year") int year);


    @Query(value = "select vehicle_id,"+"COALESCE(SUM(trip_rate),0) as rate_total,"+"COALESCE(SUM(diesel),0) as diesel_total,"+"COALESCE(SUM(driver),0) as driver_total," + "COALESCE(SUM(maintenance),0) as maintenance_total,"+
            "COALESCE(SUM(paper),0) as paper_total,"+"COALESCE(SUM(diesel+driver+maintance+paper),0) as expences_total"+"Count(*) as trip_count," + "from total_calculation"+"where user_id = :userId AND month <= :month AND year=:year"+"Group By vehicle_id",nativeQuery = true)
    List<Object[]> getVehicleWiseYTD(@Param("userId") Long useID,
                                     @Param("month") int month,
                                     @Param("year") int year);

}
