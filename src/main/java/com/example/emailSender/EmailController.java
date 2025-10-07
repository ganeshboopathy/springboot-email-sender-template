package com.example.emailSender;


import jakarta.mail.MessagingException;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.Map;

@RestController
@RequestMapping("/api/email")
public class EmailController {

    @Autowired
    private EmailService emailService;

    @PostMapping("/send-template")
    public String sendEmailWithTemplate(@RequestBody Map<String, String> request) throws MessagingException {
        String to = request.get("to");
        String subject = request.get("subject");
        String name = request.get("name");
        String message = request.get("message");

        emailService.sendEmailWithTemplate(to, subject, name, message);
        return "✅ Email sent successfully to " + to;
    }
}