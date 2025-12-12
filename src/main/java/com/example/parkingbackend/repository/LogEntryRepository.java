package com.example.parkingbackend.repository;

import com.example.parkingbackend.domain.LogEntry;
import com.example.parkingbackend.domain.User;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.util.List;

public interface LogEntryRepository extends JpaRepository<LogEntry, Long> {

    @Query("select l from LogEntry l " +
           "join l.reservation r " +
           "where r.user = :user " +
           "order by l.inTime desc")
    List<LogEntry> findTop10ByUserOrderByInTimeDesc(@Param("user") User user);
}
