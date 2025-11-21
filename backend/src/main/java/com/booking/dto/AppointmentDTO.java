package com.booking.dto;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class AppointmentDTO {
    private Long id;
    private Long customerId;
    private String customerName;
    private Long serviceId;
    private String serviceName;
    private Long providerId;
    private String providerName;
    private Long timeSlotId;
    private LocalDateTime appointmentTime;
    private Integer duration;
    private Double price;
    private String status;
    private String notes;
    private String providerNotes;
    private LocalDateTime createdAt;
}
