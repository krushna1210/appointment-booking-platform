package com.booking.service;

import com.booking.dto.ServiceDTO;
import com.booking.entity.Service;
import com.booking.entity.ServiceProvider;
import com.booking.repository.ServiceProviderRepository;
import com.booking.repository.ServiceRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

/**
 * Service for managing Services
 */
@org.springframework.stereotype.Service
@RequiredArgsConstructor
public class ServiceService {

    private final ServiceRepository serviceRepository;
    private final ServiceProviderRepository providerRepository;

    @Transactional
    public ServiceDTO createService(ServiceDTO serviceDTO) {
        ServiceProvider provider = providerRepository.findById(serviceDTO.getProviderId())
                .orElseThrow(() -> new RuntimeException("Provider not found"));

        Service service = Service.builder()
                .name(serviceDTO.getName())
                .description(serviceDTO.getDescription())
                .category(serviceDTO.getCategory())
                .duration(serviceDTO.getDuration())
                .price(serviceDTO.getPrice())
                .provider(provider)
                .isActive(true)
                .build();

        service = serviceRepository.save(service);
        return convertToDTO(service);
    }

    public ServiceDTO getServiceById(Long id) {
        Service service = serviceRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Service not found"));
        return convertToDTO(service);
    }

    public List<ServiceDTO> getAllServices() {
        return serviceRepository.findAll().stream()
                .map(this::convertToDTO)
                .toList();
    }

    public List<ServiceDTO> getServicesByProvider(Long providerId) {
        return serviceRepository.findByProviderId(providerId).stream()
                .map(this::convertToDTO)
                .toList();
    }

    public List<ServiceDTO> getServicesByCategory(String category) {
        return serviceRepository.findByCategory(category).stream()
                .map(this::convertToDTO)
                .toList();
    }

    public List<ServiceDTO> searchServices(String keyword) {
        return serviceRepository.findByNameContainingIgnoreCaseOrDescriptionContainingIgnoreCase(keyword, keyword)
                .stream()
                .map(this::convertToDTO)
                .toList();
    }

    @Transactional
    public ServiceDTO updateService(Long id, ServiceDTO serviceDTO) {
        Service service = serviceRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Service not found"));

        if (serviceDTO.getName() != null) service.setName(serviceDTO.getName());
        if (serviceDTO.getDescription() != null) service.setDescription(serviceDTO.getDescription());
        if (serviceDTO.getCategory() != null) service.setCategory(serviceDTO.getCategory());
        if (serviceDTO.getDuration() != null) service.setDuration(serviceDTO.getDuration());
        if (serviceDTO.getPrice() != null) service.setPrice(serviceDTO.getPrice());
        if (serviceDTO.getIsActive() != null) service.setIsActive(serviceDTO.getIsActive());

        service = serviceRepository.save(service);
        return convertToDTO(service);
    }

    @Transactional
    public void deleteService(Long id) {
        serviceRepository.deleteById(id);
    }

    private ServiceDTO convertToDTO(Service service) {
        return ServiceDTO.builder()
                .id(service.getId())
                .name(service.getName())
                .description(service.getDescription())
                .category(service.getCategory())
                .duration(service.getDuration())
                .price(service.getPrice())
                .providerId(service.getProvider().getId())
                .providerName(service.getProvider().getBusinessName())
                .isActive(service.getIsActive())
                .build();
    }
}
