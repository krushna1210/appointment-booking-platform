package com.booking.controller;

import com.booking.dto.ServiceProviderDTO;
import com.booking.dto.ServiceProviderRequest;
import com.booking.service.ServiceProviderService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.util.List;

/**
 * REST Controller for Service Provider management
 */
@RestController
@RequestMapping("/api/providers")
@RequiredArgsConstructor
@CrossOrigin(origins = "*")
public class ServiceProviderController {

    private final ServiceProviderService providerService;

    @PostMapping
    public ResponseEntity<?> createProvider(@RequestBody ServiceProviderRequest request) {
        try {
            ServiceProviderDTO provider = providerService.createProvider(request);
            return ResponseEntity.ok(provider);
        } catch (Exception e) {
            return ResponseEntity.badRequest().body(e.getMessage());
        }
    }

    @GetMapping("/{id}")
    public ResponseEntity<?> getProvider(@PathVariable Long id) {
        try {
            ServiceProviderDTO provider = providerService.getProviderById(id);
            return ResponseEntity.ok(provider);
        } catch (Exception e) {
            return ResponseEntity.notFound().build();
        }
    }

    @GetMapping("/user/{userId}")
    public ResponseEntity<?> getProviderByUserId(@PathVariable Long userId) {
        try {
            ServiceProviderDTO provider = providerService.getProviderByUserId(userId);
            return ResponseEntity.ok(provider);
        } catch (Exception e) {
            return ResponseEntity.notFound().build();
        }
    }

    @GetMapping
    public ResponseEntity<List<ServiceProviderDTO>> getAllProviders() {
        return ResponseEntity.ok(providerService.getAllProviders());
    }

    @GetMapping("/category/{category}")
    public ResponseEntity<List<ServiceProviderDTO>> getProvidersByCategory(@PathVariable String category) {
        return ResponseEntity.ok(providerService.getProvidersByCategory(category));
    }

    @GetMapping("/verified")
    public ResponseEntity<List<ServiceProviderDTO>> getVerifiedProviders() {
        return ResponseEntity.ok(providerService.getVerifiedProviders());
    }

    @PutMapping("/{id}")
    public ResponseEntity<?> updateProvider(@PathVariable Long id, @RequestBody ServiceProviderRequest request) {
        try {
            ServiceProviderDTO updated = providerService.updateProvider(id, request);
            return ResponseEntity.ok(updated);
        } catch (Exception e) {
            return ResponseEntity.badRequest().body(e.getMessage());
        }
    }

    @PutMapping("/{id}/verify")
    @PreAuthorize("hasRole('ADMIN')")
    public ResponseEntity<?> verifyProvider(@PathVariable Long id) {
        try {
            ServiceProviderDTO verified = providerService.verifyProvider(id);
            return ResponseEntity.ok(verified);
        } catch (Exception e) {
            return ResponseEntity.badRequest().body(e.getMessage());
        }
    }

    @DeleteMapping("/{id}")
    @PreAuthorize("hasRole('ADMIN')")
    public ResponseEntity<?> deleteProvider(@PathVariable Long id) {
        try {
            providerService.deleteProvider(id);
            return ResponseEntity.ok("Provider deleted successfully");
        } catch (Exception e) {
            return ResponseEntity.badRequest().body(e.getMessage());
        }
    }
}
