package com.booking.repository;

import com.booking.entity.TimeSlot;
import com.booking.enums.SlotStatus;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.time.LocalDateTime;
import java.util.List;

@Repository
public interface TimeSlotRepository extends JpaRepository<TimeSlot, Long> {
    List<TimeSlot> findByProviderId(Long providerId);
    
    List<TimeSlot> findByProviderIdAndStatus(Long providerId, SlotStatus status);
    
    List<TimeSlot> findByProviderIdAndStatusAndStartTimeBetween(
            Long providerId, SlotStatus status, LocalDateTime start, LocalDateTime end);
    
    @Query("SELECT ts FROM TimeSlot ts WHERE ts.provider.id = :providerId " +
           "AND ((ts.startTime >= :startTime AND ts.startTime < :endTime) " +
           "OR (ts.endTime > :startTime AND ts.endTime <= :endTime) " +
           "OR (ts.startTime <= :startTime AND ts.endTime >= :endTime))")
    List<TimeSlot> findByProviderIdAndStartTimeBetween(
            @Param("providerId") Long providerId,
            @Param("startTime") LocalDateTime startTime,
            @Param("endTime") LocalDateTime endTime
    );
}
