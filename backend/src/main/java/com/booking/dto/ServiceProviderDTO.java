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
public class ServiceProviderDTO {
    private Long id;
    private Long userId;
    private String username;
    private String businessName;
    private String businessAddress;
    private String businessPhone;
    private String category;
    private String description;
    private Boolean isVerified;
    private Boolean isActive;
    private Double rating;
    private Integer totalReviews;
}
