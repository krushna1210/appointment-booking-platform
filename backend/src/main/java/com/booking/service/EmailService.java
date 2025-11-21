package com.booking.service;

import com.booking.entity.Appointment;
import com.booking.enums.AppointmentStatus;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.mail.SimpleMailMessage;
import org.springframework.mail.javamail.JavaMailSender;
import org.springframework.stereotype.Service;

import java.time.format.DateTimeFormatter;

/**
 * Email notification service
 */
@Service
@RequiredArgsConstructor
@Slf4j
public class EmailService {

    private final JavaMailSender mailSender;

    @Value("${spring.mail.username:noreply@booking.com}")
    private String fromEmail;

    @Value("${app.email.enabled:false}")
    private boolean emailEnabled;

    public void sendAppointmentConfirmation(String toEmail, Appointment appointment) {
        if (!emailEnabled) {
            log.info("Email disabled. Would send confirmation to: {}", toEmail);
            return;
        }

        try {
            SimpleMailMessage message = new SimpleMailMessage();
            message.setFrom(fromEmail);
            message.setTo(toEmail);
            message.setSubject("Appointment Booking Confirmation");
            message.setText(buildConfirmationMessage(appointment));
            
            mailSender.send(message);
            log.info("Sent confirmation email to: {}", toEmail);
        } catch (Exception e) {
            log.error("Failed to send email to: {}", toEmail, e);
        }
    }

    public void sendStatusUpdate(String toEmail, Appointment appointment, 
                                 AppointmentStatus oldStatus, AppointmentStatus newStatus) {
        if (!emailEnabled) {
            log.info("Email disabled. Would send status update to: {}", toEmail);
            return;
        }

        try {
            SimpleMailMessage message = new SimpleMailMessage();
            message.setFrom(fromEmail);
            message.setTo(toEmail);
            message.setSubject("Appointment Status Update");
            message.setText(buildStatusUpdateMessage(appointment, oldStatus, newStatus));
            
            mailSender.send(message);
            log.info("Sent status update email to: {}", toEmail);
        } catch (Exception e) {
            log.error("Failed to send email to: {}", toEmail, e);
        }
    }

    public void sendCancellationNotification(String toEmail, Appointment appointment) {
        if (!emailEnabled) {
            log.info("Email disabled. Would send cancellation to: {}", toEmail);
            return;
        }

        try {
            SimpleMailMessage message = new SimpleMailMessage();
            message.setFrom(fromEmail);
            message.setTo(toEmail);
            message.setSubject("Appointment Cancelled");
            message.setText(buildCancellationMessage(appointment));
            
            mailSender.send(message);
            log.info("Sent cancellation email to: {}", toEmail);
        } catch (Exception e) {
            log.error("Failed to send email to: {}", toEmail, e);
        }
    }

    private String buildConfirmationMessage(Appointment appointment) {
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("MMM dd, yyyy 'at' hh:mm a");
        
        return String.format("""
            Dear %s,
            
            Your appointment has been booked successfully!
            
            Details:
            Service: %s
            Provider: %s
            Date & Time: %s
            Duration: %d minutes
            Price: $%.2f
            Status: %s
            
            %s
            
            Thank you for choosing our service!
            
            Best regards,
            Booking Platform Team
            """,
            appointment.getCustomer().getFirstName(),
            appointment.getService().getName(),
            appointment.getService().getProvider().getBusinessName(),
            appointment.getAppointmentTime().format(formatter),
            appointment.getService().getDuration(),
            appointment.getService().getPrice(),
            appointment.getStatus(),
            appointment.getNotes() != null ? "Notes: " + appointment.getNotes() : ""
        );
    }

    private String buildStatusUpdateMessage(Appointment appointment, 
                                           AppointmentStatus oldStatus, 
                                           AppointmentStatus newStatus) {
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("MMM dd, yyyy 'at' hh:mm a");
        
        return String.format("""
            Dear %s,
            
            Your appointment status has been updated.
            
            Service: %s
            Provider: %s
            Date & Time: %s
            
            Previous Status: %s
            New Status: %s
            
            %s
            
            Best regards,
            Booking Platform Team
            """,
            appointment.getCustomer().getFirstName(),
            appointment.getService().getName(),
            appointment.getService().getProvider().getBusinessName(),
            appointment.getAppointmentTime().format(formatter),
            oldStatus,
            newStatus,
            appointment.getProviderNotes() != null ? "Provider Notes: " + appointment.getProviderNotes() : ""
        );
    }

    private String buildCancellationMessage(Appointment appointment) {
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("MMM dd, yyyy 'at' hh:mm a");
        
        return String.format("""
            Dear %s,
            
            Your appointment has been cancelled.
            
            Service: %s
            Provider: %s
            Date & Time: %s
            
            If you have any questions, please contact us.
            
            Best regards,
            Booking Platform Team
            """,
            appointment.getCustomer().getFirstName(),
            appointment.getService().getName(),
            appointment.getService().getProvider().getBusinessName(),
            appointment.getAppointmentTime().format(formatter)
        );
    }
}
