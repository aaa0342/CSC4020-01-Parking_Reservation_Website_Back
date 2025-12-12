package com.example.parkingbackend.service;

import com.example.parkingbackend.domain.Fee;
import com.example.parkingbackend.domain.ParkingLot;
import com.example.parkingbackend.domain.ParkingSpace;
import com.example.parkingbackend.dto.ParkingLotDto;
import com.example.parkingbackend.dto.ParkingSpaceDto;
import com.example.parkingbackend.repository.FeeRepository;
import com.example.parkingbackend.repository.ParkingLotRepository;
import com.example.parkingbackend.repository.ParkingSpaceRepository;
import com.example.parkingbackend.repository.ReservationRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

@Service
@Transactional(readOnly = true)
public class ParkingSearchService {

    private final ParkingLotRepository parkingLotRepository;
    private final ParkingSpaceRepository parkingSpaceRepository;
    private final ReservationRepository reservationRepository;
    private final FeeRepository feeRepository;

    public ParkingSearchService(ParkingLotRepository parkingLotRepository,
                                ParkingSpaceRepository parkingSpaceRepository,
                                ReservationRepository reservationRepository,
                                FeeRepository feeRepository) {
        this.parkingLotRepository = parkingLotRepository;
        this.parkingSpaceRepository = parkingSpaceRepository;
        this.reservationRepository = reservationRepository;
        this.feeRepository = feeRepository;
    }

    /**
     * 키워드(이름/주소)로 주차장 검색
     */
    public List<ParkingLotDto> searchByKeyword(String keyword,
                                               LocalDateTime start,
                                               LocalDateTime end) {
        List<ParkingLot> lots = parkingLotRepository.searchByNameOrAddress(keyword);
        return filterLotsByAvailability(lots, start, end);
    }

    /**
     * 지역(시/도, 구, 동 등)으로 주차장 검색
     */
    public List<ParkingLotDto> searchByRegion(String province,
                                              String city,
                                              String district,
                                              String dong,
                                              LocalDateTime start,
                                              LocalDateTime end) {
        List<ParkingLot> lots = parkingLotRepository.searchByRegion(
                emptyToNull(province),
                emptyToNull(city),
                emptyToNull(district),
                emptyToNull(dong)
        );
        return filterLotsByAvailability(lots, start, end);
    }

    /**
     * 지도 영역(Bounding Box)로 주차장 검색
     */
    public List<ParkingLotDto> searchByMap(Float minLat,
                                           Float maxLat,
                                           Float minLng,
                                           Float maxLng,
                                           LocalDateTime start,
                                           LocalDateTime end) {
        List<ParkingLot> lots = parkingLotRepository.searchByBoundingBox(
                minLat, maxLat, minLng, maxLng
        );
        return filterLotsByAvailability(lots, start, end);
    }

    /**
     * 특정 주차장의 개별 주차면 목록 조회
     * - 온라인 예약 가능(canRes=true)인 자리 중에서,
     *   선택한 시간대에 예약이 하나도 없는 경우만 available=true
     * - canRes=false(현장석)도 함께 내려준다.
     */
    public List<ParkingSpaceDto> getSpacesForLot(Long lotId,
                                                 LocalDateTime start,
                                                 LocalDateTime end) {
        ParkingLot lot = parkingLotRepository.findById(lotId)
                .orElseThrow(() -> new IllegalArgumentException("주차장을 찾을 수 없습니다."));

        // 🔹 현장석까지 포함해서 전체 면 리스트를 가져온다.
        List<ParkingSpace> spaces = parkingSpaceRepository.findByParkingLot(lot);

        List<ParkingSpaceDto> result = new ArrayList<>();
        for (ParkingSpace space : spaces) {
            long count = reservationRepository
                    .countBySpaceAndStartDateLessThanAndEndDateGreaterThan(space, end, start);

            // canRes=true 이고, 겹치는 예약이 하나도 없을 때만 true
            boolean available = space.isCanRes() && (count == 0);

            result.add(ParkingSpaceDto.from(space, available));
        }
        return result;
    }

    /**
     * 검색 결과 주차장 리스트에 대해,
     * 선택한 시간대에 예약 가능한 면이 1개 이상 있는 주차장만 필터링.
     * (이때는 온라인 예약 가능(canRes=true)인 자리만 카운트)
     */
    private List<ParkingLotDto> filterLotsByAvailability(List<ParkingLot> lots,
                                                         LocalDateTime start,
                                                         LocalDateTime end) {
        List<ParkingLotDto> result = new ArrayList<>();
        for (ParkingLot lot : lots) {
            List<ParkingSpace> spaces =
                    parkingSpaceRepository.findByParkingLotAndCanResTrue(lot);

            int availableCount = 0;
            for (ParkingSpace space : spaces) {
                long count = reservationRepository
                        .countBySpaceAndStartDateLessThanAndEndDateGreaterThan(space, end, start);
                if (count == 0) {
                    availableCount++;
                }
            }

            if (availableCount > 0) {
                int basePrice = feeRepository
                        .findTopByParkingLotOrderByUnitPriceAsc(lot)
                        .map(Fee::getUnitPrice)
                        .orElse(0);
                result.add(ParkingLotDto.from(lot, availableCount, basePrice));
            }
        }
        return result;
    }

    private String emptyToNull(String v) {
        if (v == null) return null;
        String t = v.trim();
        return t.isEmpty() || "전체".equals(t) ? null : t;
    }
}
