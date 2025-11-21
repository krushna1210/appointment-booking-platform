package com.booking.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class ServiceProviderRequest {
    @NotNull(message = "User ID is required")
    private Long userId;
    
    @NotBlank(message = "Business name is required")
    private String businessName;
    
    private String businessAddress;
    private String businessPhone;
    
    @NotBlank(message = "Category is required")
    private String category;
    
    private String description;
}
