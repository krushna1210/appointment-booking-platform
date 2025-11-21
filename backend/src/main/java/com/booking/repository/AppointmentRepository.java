package com.booking.repository;

import com.booking.entity.Appointment;
import com.booking.enums.AppointmentStatus;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.time.LocalDateTime;
import java.util.List;

@Repository
public interface AppointmentRepository extends JpaRepository<Appointment, Long> {
    List<Appointment> findByCustomerId(Long customerId);
    
    List<Appointment> findByServiceProviderId(Long providerId);
    
    List<Appointment> findByCustomerIdAndStatus(Long customerId, AppointmentStatus status);
    
    List<Appointment> findByStatus(AppointmentStatus status);
    
    List<Appointment> findByCustomerIdAndAppointmentTimeAfter(Long customerId, LocalDateTime time);
    
    @Query("SELECT a FROM Appointment a WHERE a.customer.id = :customerId " +
           "AND a.status IN :statuses " +
           "AND ((a.appointmentTime >= :startTime AND a.appointmentTime < :endTime) " +
           "OR (a.appointmentTime <= :startTime AND a.appointmentTime >= :startTime))")
    List<Appointment> findByCustomerIdAndStatusInAndAppointmentTimeBetween(
            @Param("customerId") Long customerId,
            @Param("statuses") List<AppointmentStatus> statuses,
            @Param("startTime") LocalDateTime startTime,
            @Param("endTime") LocalDateTime endTime
    );
}
