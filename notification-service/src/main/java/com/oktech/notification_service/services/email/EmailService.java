package com.oktech.notification_service.services.email;

public interface EmailService {
    void sendWelcomeEmail(String to, String fullName);
}
