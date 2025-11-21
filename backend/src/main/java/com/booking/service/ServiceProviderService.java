package com.booking.service;

import com.booking.dto.ServiceProviderDTO;
import com.booking.dto.ServiceProviderRequest;
import com.booking.entity.ServiceProvider;
import com.booking.entity.User;
import com.booking.repository.ServiceProviderRepository;
import com.booking.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.HashSet;
import java.util.List;

/**
 * Service for managing Service Providers
 */
@Service
@RequiredArgsConstructor
public class ServiceProviderService {

    private final ServiceProviderRepository providerRepository;
    private final UserRepository userRepository;

    @Transactional
    public ServiceProviderDTO createProvider(ServiceProviderRequest request) {
        User user = userRepository.findById(request.getUserId())
                .orElseThrow(() -> new RuntimeException("User not found"));

        // Add SERVICE_PROVIDER role
        user.getRoles().add("SERVICE_PROVIDER");
        userRepository.save(user);

        ServiceProvider provider = ServiceProvider.builder()
                .user(user)
                .businessName(request.getBusinessName())
                .businessAddress(request.getBusinessAddress())
                .businessPhone(request.getBusinessPhone())
                .category(request.getCategory())
                .description(request.getDescription())
                .isVerified(false)
                .isActive(true)
                .build();

        provider = providerRepository.save(provider);
        return convertToDTO(provider);
    }

    public ServiceProviderDTO getProviderById(Long id) {
        ServiceProvider provider = providerRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Provider not found"));
        return convertToDTO(provider);
    }

    public ServiceProviderDTO getProviderByUserId(Long userId) {
        ServiceProvider provider = providerRepository.findByUserId(userId)
                .orElseThrow(() -> new RuntimeException("Provider not found for this user"));
        return convertToDTO(provider);
    }

    public List<ServiceProviderDTO> getAllProviders() {
        return providerRepository.findAll().stream()
                .map(this::convertToDTO)
                .toList();
    }

    public List<ServiceProviderDTO> getProvidersByCategory(String category) {
        return providerRepository.findByCategory(category).stream()
                .map(this::convertToDTO)
                .toList();
    }

    public List<ServiceProviderDTO> getVerifiedProviders() {
        return providerRepository.findByIsVerifiedTrue().stream()
                .map(this::convertToDTO)
                .toList();
    }

    @Transactional
    public ServiceProviderDTO updateProvider(Long id, ServiceProviderRequest request) {
        ServiceProvider provider = providerRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Provider not found"));

        if (request.getBusinessName() != null) provider.setBusinessName(request.getBusinessName());
        if (request.getBusinessAddress() != null) provider.setBusinessAddress(request.getBusinessAddress());
        if (request.getBusinessPhone() != null) provider.setBusinessPhone(request.getBusinessPhone());
        if (request.getCategory() != null) provider.setCategory(request.getCategory());
        if (request.getDescription() != null) provider.setDescription(request.getDescription());

        provider = providerRepository.save(provider);
        return convertToDTO(provider);
    }

    @Transactional
    public ServiceProviderDTO verifyProvider(Long id) {
        ServiceProvider provider = providerRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Provider not found"));
        provider.setIsVerified(true);
        provider = providerRepository.save(provider);
        return convertToDTO(provider);
    }

    @Transactional
    public void deleteProvider(Long id) {
        providerRepository.deleteById(id);
    }

    private ServiceProviderDTO convertToDTO(ServiceProvider provider) {
        return ServiceProviderDTO.builder()
                .id(provider.getId())
                .userId(provider.getUser().getId())
                .username(provider.getUser().getUsername())
                .businessName(provider.getBusinessName())
                .businessAddress(provider.getBusinessAddress())
                .businessPhone(provider.getBusinessPhone())
                .category(provider.getCategory())
                .description(provider.getDescription())
                .isVerified(provider.getIsVerified())
                .isActive(provider.getIsActive())
                .build();
    }
}
