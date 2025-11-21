package com.booking.service;

import com.booking.dto.TimeSlotDTO;
import com.booking.entity.ServiceProvider;
import com.booking.entity.TimeSlot;
import com.booking.enums.SlotStatus;
import com.booking.repository.ServiceProviderRepository;
import com.booking.repository.TimeSlotRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.util.List;

/**
 * Service for managing Time Slots
 */
@Service
@RequiredArgsConstructor
public class TimeSlotService {

    private final TimeSlotRepository timeSlotRepository;
    private final ServiceProviderRepository providerRepository;

    @Transactional
    public TimeSlotDTO createTimeSlot(TimeSlotDTO timeSlotDTO) {
        ServiceProvider provider = providerRepository.findById(timeSlotDTO.getProviderId())
                .orElseThrow(() -> new RuntimeException("Provider not found"));

        // Check for overlapping slots
        List<TimeSlot> overlapping = timeSlotRepository.findByProviderIdAndStartTimeBetween(
                timeSlotDTO.getProviderId(),
                timeSlotDTO.getStartTime(),
                timeSlotDTO.getEndTime()
        );

        if (!overlapping.isEmpty()) {
            throw new RuntimeException("Time slot overlaps with existing slot");
        }

        TimeSlot timeSlot = TimeSlot.builder()
                .provider(provider)
                .startTime(timeSlotDTO.getStartTime())
                .endTime(timeSlotDTO.getEndTime())
                .status(SlotStatus.AVAILABLE)
                .build();

        timeSlot = timeSlotRepository.save(timeSlot);
        return convertToDTO(timeSlot);
    }

    public List<TimeSlotDTO> getAvailableSlots(Long providerId, LocalDateTime from, LocalDateTime to) {
        return timeSlotRepository.findByProviderIdAndStatusAndStartTimeBetween(
                providerId, SlotStatus.AVAILABLE, from, to
        ).stream().map(this::convertToDTO).toList();
    }

    public List<TimeSlotDTO> getSlotsByProvider(Long providerId) {
        return timeSlotRepository.findByProviderId(providerId).stream()
                .map(this::convertToDTO)
                .toList();
    }

    public TimeSlotDTO getSlotById(Long id) {
        TimeSlot slot = timeSlotRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Time slot not found"));
        return convertToDTO(slot);
    }

    @Transactional
    public TimeSlotDTO updateSlotStatus(Long id, SlotStatus status) {
        TimeSlot slot = timeSlotRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Time slot not found"));
        slot.setStatus(status);
        slot = timeSlotRepository.save(slot);
        return convertToDTO(slot);
    }

    @Transactional
    public void deleteTimeSlot(Long id) {
        timeSlotRepository.deleteById(id);
    }

    private TimeSlotDTO convertToDTO(TimeSlot slot) {
        return TimeSlotDTO.builder()
                .id(slot.getId())
                .providerId(slot.getProvider().getId())
                .providerName(slot.getProvider().getBusinessName())
                .startTime(slot.getStartTime())
                .endTime(slot.getEndTime())
                .status(slot.getStatus())
                .build();
    }
}
