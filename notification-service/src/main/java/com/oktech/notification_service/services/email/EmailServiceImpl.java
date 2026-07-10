package com.oktech.notification_service.services.email;


import org.springframework.mail.SimpleMailMessage;
import org.springframework.mail.javamail.JavaMailSender;
import org.springframework.stereotype.Service;

@Service
public class EmailServiceImpl implements EmailService {
    private final JavaMailSender mailSender;

    public EmailServiceImpl(JavaMailSender mailSender) {
        this.mailSender = mailSender;
    }

    @Override
    public void sendWelcomeEmail(String to, String fullName) {
        var message = new SimpleMailMessage();
        message.setTo(to);
        message.setSubject("Selamat Datang, " + fullName + "!");
        message.setText("Halo " + fullName + ", akun kamu berhasil dibuat.");
        mailSender.send(message);
    }
}
