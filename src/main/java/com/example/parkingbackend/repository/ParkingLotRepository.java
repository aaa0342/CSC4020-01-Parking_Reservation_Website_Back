package com.example.parkingbackend.repository;

import com.example.parkingbackend.domain.ParkingLot;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.util.List;

public interface ParkingLotRepository extends JpaRepository<ParkingLot, Long> {

    @Query("select p from ParkingLot p " +
           "where (:query is null or :query = '' or p.name like concat('%',:query,'%') or p.address like concat('%',:query,'%'))")
    List<ParkingLot> searchByNameOrAddress(@Param("query") String query);

    @Query("select p from ParkingLot p " +
           "where (:province is null or p.address like concat('%',:province,'%')) " +
           "and (:city is null or p.address like concat('%',:city,'%')) " +
           "and (:district is null or p.address like concat('%',:district,'%')) " +
           "and (:dong is null or p.address like concat('%',:dong,'%'))")
    List<ParkingLot> searchByRegion(@Param("province") String province,
                                    @Param("city") String city,
                                    @Param("district") String district,
                                    @Param("dong") String dong);

    @Query("select p from ParkingLot p " +
           "where (:minLat is null or p.lat >= :minLat) and (:maxLat is null or p.lat <= :maxLat) " +
           "and (:minLng is null or p.lng >= :minLng) and (:maxLng is null or p.lng <= :maxLng)")
    List<ParkingLot> searchByBoundingBox(@Param("minLat") Float minLat,
                                         @Param("maxLat") Float maxLat,
                                         @Param("minLng") Float minLng,
                                         @Param("maxLng") Float maxLng);
}
