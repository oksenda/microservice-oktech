package com.oktech.notification_service.listeners;

import com.oktech.base_module.dtos.event.UserRegisteredEvent;
import com.oktech.base_module.utilities.BaseApplicationConstant;
import com.oktech.notification_service.services.email.EmailService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Component;

@Slf4j
@Component
@RequiredArgsConstructor
public class UserRegisteredListener {

    private final EmailService emailService;

    @KafkaListener(topics = BaseApplicationConstant.Kafka.USER_REGISTERED_TOPIC,
            groupId = BaseApplicationConstant.Kafka.NOTIFICATION_SERVICE_GROUP)
    public void handleUserRegistered(UserRegisteredEvent event) {
        log.info("Received user registered event: {}", event.getEmail());
        emailService.sendWelcomeEmail(event.getEmail(), event.getFullName());
    }
}
