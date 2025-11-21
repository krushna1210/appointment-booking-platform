package com.booking.service;

import com.booking.dto.AppointmentDTO;
import com.booking.dto.AppointmentRequest;
import com.booking.entity.Appointment;
import com.booking.entity.TimeSlot;
import com.booking.entity.User;
import com.booking.enums.AppointmentStatus;
import com.booking.enums.SlotStatus;
import com.booking.repository.AppointmentRepository;
import com.booking.repository.ServiceRepository;
import com.booking.repository.TimeSlotRepository;
import com.booking.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.util.List;

/**
 * Service for managing Appointments with business logic
 */
@Service
@RequiredArgsConstructor
public class AppointmentService {

    private final AppointmentRepository appointmentRepository;
    private final UserRepository userRepository;
    private final ServiceRepository serviceRepository;
    private final TimeSlotRepository timeSlotRepository;
    private final EmailService emailService;

    @Transactional
    public AppointmentDTO createAppointment(AppointmentRequest request) {
        User customer = userRepository.findById(request.getCustomerId())
                .orElseThrow(() -> new RuntimeException("Customer not found"));

        com.booking.entity.Service service = serviceRepository.findById(request.getServiceId())
                .orElseThrow(() -> new RuntimeException("Service not found"));

        TimeSlot timeSlot = timeSlotRepository.findById(request.getTimeSlotId())
                .orElseThrow(() -> new RuntimeException("Time slot not found"));

        // Check if slot is available
        if (timeSlot.getStatus() != SlotStatus.AVAILABLE) {
            throw new RuntimeException("Time slot is not available");
        }

        // Check for conflicting appointments
        List<Appointment> conflicts = appointmentRepository.findByCustomerIdAndStatusInAndAppointmentTimeBetween(
                request.getCustomerId(),
                List.of(AppointmentStatus.PENDING, AppointmentStatus.CONFIRMED),
                timeSlot.getStartTime(),
                timeSlot.getEndTime()
        );

        if (!conflicts.isEmpty()) {
            throw new RuntimeException("You have another appointment at this time");
        }

        // Create appointment
        Appointment appointment = Appointment.builder()
                .customer(customer)
                .service(service)
                .timeSlot(timeSlot)
                .appointmentTime(timeSlot.getStartTime())
                .status(AppointmentStatus.PENDING)
                .notes(request.getNotes())
                .build();

        // Mark slot as booked
        timeSlot.setStatus(SlotStatus.BOOKED);
        timeSlotRepository.save(timeSlot);

        appointment = appointmentRepository.save(appointment);

        // Send notification email
        emailService.sendAppointmentConfirmation(customer.getEmail(), appointment);

        return convertToDTO(appointment);
    }

    public AppointmentDTO getAppointmentById(Long id) {
        Appointment appointment = appointmentRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Appointment not found"));
        return convertToDTO(appointment);
    }

    public List<AppointmentDTO> getAppointmentsByCustomer(Long customerId) {
        return appointmentRepository.findByCustomerId(customerId).stream()
                .map(this::convertToDTO)
                .toList();
    }

    public List<AppointmentDTO> getAppointmentsByProvider(Long providerId) {
        return appointmentRepository.findByServiceProviderId(providerId).stream()
                .map(this::convertToDTO)
                .toList();
    }

    public List<AppointmentDTO> getUpcomingAppointments(Long customerId) {
        return appointmentRepository.findByCustomerIdAndAppointmentTimeAfter(customerId, LocalDateTime.now())
                .stream()
                .map(this::convertToDTO)
                .toList();
    }

    public List<AppointmentDTO> getAppointmentsByStatus(AppointmentStatus status) {
        return appointmentRepository.findByStatus(status).stream()
                .map(this::convertToDTO)
                .toList();
    }

    @Transactional
    public AppointmentDTO updateAppointmentStatus(Long id, AppointmentStatus status, String providerNotes) {
        Appointment appointment = appointmentRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Appointment not found"));

        AppointmentStatus oldStatus = appointment.getStatus();
        appointment.setStatus(status);
        
        if (providerNotes != null) {
            appointment.setProviderNotes(providerNotes);
        }

        // If rejected or cancelled, free up the time slot
        if (status == AppointmentStatus.REJECTED || status == AppointmentStatus.CANCELLED) {
            TimeSlot slot = appointment.getTimeSlot();
            slot.setStatus(SlotStatus.AVAILABLE);
            timeSlotRepository.save(slot);
        }

        appointment = appointmentRepository.save(appointment);

        // Send notification
        emailService.sendStatusUpdate(appointment.getCustomer().getEmail(), appointment, oldStatus, status);

        return convertToDTO(appointment);
    }

    @Transactional
    public void cancelAppointment(Long id, Long userId) {
        Appointment appointment = appointmentRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Appointment not found"));

        if (!appointment.getCustomer().getId().equals(userId)) {
            throw new RuntimeException("Unauthorized to cancel this appointment");
        }

        appointment.setStatus(AppointmentStatus.CANCELLED);
        appointmentRepository.save(appointment);

        // Free up the time slot
        TimeSlot slot = appointment.getTimeSlot();
        slot.setStatus(SlotStatus.AVAILABLE);
        timeSlotRepository.save(slot);

        emailService.sendCancellationNotification(appointment.getCustomer().getEmail(), appointment);
    }

    @Transactional
    public void deleteAppointment(Long id) {
        appointmentRepository.deleteById(id);
    }

    private AppointmentDTO convertToDTO(Appointment appointment) {
        return AppointmentDTO.builder()
                .id(appointment.getId())
                .customerId(appointment.getCustomer().getId())
                .customerName(appointment.getCustomer().getFirstName() + " " + appointment.getCustomer().getLastName())
                .serviceId(appointment.getService().getId())
                .serviceName(appointment.getService().getName())
                .providerId(appointment.getService().getProvider().getId())
                .providerName(appointment.getService().getProvider().getBusinessName())
                .timeSlotId(appointment.getTimeSlot().getId())
                .appointmentTime(appointment.getAppointmentTime())
                .duration(appointment.getService().getDuration())
                .price(appointment.getService().getPrice())
                .status(appointment.getStatus().toString())
                .notes(appointment.getNotes())
                .providerNotes(appointment.getProviderNotes())
                .createdAt(appointment.getCreatedAt())
                .build();
    }
}
