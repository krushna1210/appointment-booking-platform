package com.booking.repository;

import com.booking.entity.ServiceProvider;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface ServiceProviderRepository extends JpaRepository<ServiceProvider, Long> {
    Optional<ServiceProvider> findByUserId(Long userId);
    
    List<ServiceProvider> findByCategory(String category);
    
    List<ServiceProvider> findByIsVerifiedTrue();
    
    List<ServiceProvider> findByIsVerifiedAndIsActive(Boolean isVerified, Boolean isActive);
    
    List<ServiceProvider> findByIsActive(Boolean isActive);
}
