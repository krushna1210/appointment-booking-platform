package com.booking.controller;

import com.booking.dto.TimeSlotDTO;
import com.booking.enums.SlotStatus;
import com.booking.service.TimeSlotService;
import lombok.RequiredArgsConstructor;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDateTime;
import java.util.List;

/**
 * REST Controller for Time Slot management
 */
@RestController
@RequestMapping("/api/timeslots")
@RequiredArgsConstructor
@CrossOrigin(origins = "*")
public class TimeSlotController {

    private final TimeSlotService timeSlotService;

    @PostMapping
    public ResponseEntity<?> createTimeSlot(@RequestBody TimeSlotDTO timeSlotDTO) {
        try {
            TimeSlotDTO created = timeSlotService.createTimeSlot(timeSlotDTO);
            return ResponseEntity.ok(created);
        } catch (Exception e) {
            return ResponseEntity.badRequest().body(e.getMessage());
        }
    }

    @GetMapping("/{id}")
    public ResponseEntity<?> getTimeSlot(@PathVariable Long id) {
        try {
            TimeSlotDTO slot = timeSlotService.getSlotById(id);
            return ResponseEntity.ok(slot);
        } catch (Exception e) {
            return ResponseEntity.notFound().build();
        }
    }

    @GetMapping("/provider/{providerId}")
    public ResponseEntity<List<TimeSlotDTO>> getSlotsByProvider(@PathVariable Long providerId) {
        return ResponseEntity.ok(timeSlotService.getSlotsByProvider(providerId));
    }

    @GetMapping("/provider/{providerId}/available")
    public ResponseEntity<List<TimeSlotDTO>> getAvailableSlots(
            @PathVariable Long providerId,
            @RequestParam @DateTimeFormat(iso = DateTimeFormat.ISO.DATE_TIME) LocalDateTime from,
            @RequestParam @DateTimeFormat(iso = DateTimeFormat.ISO.DATE_TIME) LocalDateTime to) {
        return ResponseEntity.ok(timeSlotService.getAvailableSlots(providerId, from, to));
    }

    @PutMapping("/{id}/status")
    public ResponseEntity<?> updateSlotStatus(@PathVariable Long id, @RequestParam SlotStatus status) {
        try {
            TimeSlotDTO updated = timeSlotService.updateSlotStatus(id, status);
            return ResponseEntity.ok(updated);
        } catch (Exception e) {
            return ResponseEntity.badRequest().body(e.getMessage());
        }
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<?> deleteTimeSlot(@PathVariable Long id) {
        try {
            timeSlotService.deleteTimeSlot(id);
            return ResponseEntity.ok("Time slot deleted successfully");
        } catch (Exception e) {
            return ResponseEntity.badRequest().body(e.getMessage());
        }
    }
}
