package com.booking.dto;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class ServiceDTO {
    private Long id;
    private Long providerId;
    private String providerName;
    private String name;
    private String description;
    private Double price;
    private Integer duration; // duration in minutes
    private String category;
    private Boolean isActive;
}
