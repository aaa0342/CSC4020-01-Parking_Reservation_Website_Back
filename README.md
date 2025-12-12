# Parking Backend (Full, All Tables Used)

이 프로젝트는 주어진 9개 테이블(users, vehicals, parkinglot, parkingspace, manager,
fee, blacklist, reservation, log)을 모두 JPA 엔티티로 매핑하고,
프론트엔드에서 활용할 수 있는 API들을 최대한 구현한 Spring Boot 백엔드입니다.

## 사용 기술
- Spring Boot 3.2.2
- Spring Web
- Spring Data JPA
- MySQL (기존 스키마 그대로 사용, ddl-auto=none)

## 주요 기능 (요구사항 대응)

1. **홈 화면: 이름/주소 검색으로 주차장 검색**
   - `GET /api/parkinglots/search?q=&start=&end=`
   - 검색어(name, address LIKE) + 해당 시간대에 예약 가능한 자리(can_res=1 && 예약 겹침 없음)가 1개 이상인 주차장만 반환

2. **지역별/위치별 검색에서 예약 가능 여부 반영**
   - `GET /api/parkinglots/region?province=&city=&district=&dong=&start=&end=`
   - `GET /api/parkinglots/map?minLat=&maxLat=&minLng=&maxLng=&start=&end=`
   - 주소/좌표 필터 → 예약 가능 자리 1개 이상인 주차장만 반환

3. **지역별 검색에서 지역 필터링**
   - `province/city/district/dong` 값이 "전체" 혹은 빈 값이면 해당 조건은 무시
   - LIKE 검색으로 필터링

4. **위치별 검색: 지도 위 마커 클릭 시 정보** (구현 취소)
   - 2,3번 API의 응답이 `ParkingLotDto(id, name, address, availableSpots, basePrice)` 형태라
     지도 마커 클릭 시 상세 정보 팝업에 그대로 사용 가능

5. **예약하기 눌렀을 때 자리 정보 조회**
   - `GET /api/parkinglots/{parkingLotId}/spaces?start=&end=`
   - 해당 주차장의 예약 가능한 자리 목록 + 각 자리별 해당 시간대 예약 가능 여부 반환

6. **로그인 기능**
   - `POST /api/auth/login` (Body: `{ "email": "...", "password": "..." }`)
   - 현재 스키마에 별도 비밀번호 컬럼이 없으므로, `users.email` 존재 여부로 로그인 처리
   - 응답: `UserDto(userId, name, email, phone)` → 프론트에서 userId 로 세션 관리

7. **마이페이지: 예약 현황 & 최근 이용한 주차장/자리**
   - 예약 목록: `GET /api/users/{userId}/reservations`
     - `reservation` 테이블 기반, 최신 예약 순으로 정렬
   - 최근 이용 로그: `GET /api/users/{userId}/logs`
     - `log` + `reservation` 조인
     - 사용자가 실제로 입차 처리한 최근 10개의 기록 반환

8. **요금(fee) 테이블 활용**
   - `ParkingSearchService` 에서 주차장별 가장 저렴한 `unit_price` 를 찾아 `basePrice` 로 내려줌
   - 예약 생성 시, `fee` 을 이용하여 다음과 같이 예상 요금 계산:
     - 기본 단위: `unit_min` 분당 `unit_price`
     - 추가 시간: `after_price` 사용 (after_price <= 0 이면 unit_price 계속 사용)
     - 올림 계산으로 단위 시간 수를 산정

9. **블랙리스트(blacklist) 활용**
   - 예약 생성 시(`POST /api/reservations`) 다음 조건 검사:
     - 해당 주차장 + 사용자에 대해 `delete_at IS NULL` 인 블랙리스트 레코드가 있으면 예약 불가
     - 에러 메시지: "해당 주차장에서 예약이 제한된 사용자입니다."

10. **관리자(manager) 정보 조회**
    - `GET /api/parkinglots/{parkingLotId}/manager`
    - 주차장 상세 화면에서 "관리자 이름/전화번호/근무시간" 등을 보여줄 때 사용 가능

11. **입출차 로그(log) 관리**
    - 입차: `POST /api/logs/enter` (Body: `{ reservationId, inTime }`)
    - 출차: `POST /api/logs/exit` (Body: `{ logId, outTime }`)
    - 마이페이지에 "최근 이용한 주차장/자리" 섹션 구성 시 `GET /api/users/{userId}/logs` 사용

## 실행 방법

1. `src/main/resources/application.yml` 에서 MySQL 접속 정보 수정
2. 이미 존재하는 DB `test` 안에 주어진 9개 테이블이 생성되어 있어야 함
3. 프로젝트 루트에서 실행:

```bash
mvn spring-boot:run
```

프론트엔드에서는 `/api/...` 엔드포인트들을 기준으로 연동하면 됩니다.
