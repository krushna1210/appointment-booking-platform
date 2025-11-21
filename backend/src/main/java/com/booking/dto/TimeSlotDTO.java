package com.booking.dto;

import com.booking.enums.SlotStatus;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class TimeSlotDTO {
    private Long id;
    private Long providerId;
    private String providerName;
    private LocalDateTime startTime;
    private LocalDateTime endTime;
    private SlotStatus status;
}
