package com.example.controller;

import com.example.service.EmailService;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class MailController {

    private final EmailService emailService;

    public MailController(EmailService emailService) {
        this.emailService = emailService;
    }

    @GetMapping("/sendMail")
    public String sendMail() {
        emailService.sendEmail("rathoreaniket70@gmail.com",
                "Hello from Spring Boot",
                "This is a test mail!");
        return "Mail Sent Successfully!";
    }
}
