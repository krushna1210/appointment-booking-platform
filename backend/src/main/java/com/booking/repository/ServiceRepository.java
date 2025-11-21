package com.booking.repository;

import com.booking.entity.Service;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface ServiceRepository extends JpaRepository<Service, Long> {
    List<Service> findByProviderId(Long providerId);
    
    List<Service> findByProviderIdAndIsActive(Long providerId, Boolean isActive);
    
    List<Service> findByCategory(String category);
    
    List<Service> findByNameContainingIgnoreCaseOrDescriptionContainingIgnoreCase(String name, String description);
    
    List<Service> findByIsActiveTrue();
}
