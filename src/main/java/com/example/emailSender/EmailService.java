package com.example.emailSender;



import jakarta.mail.MessagingException;
import jakarta.mail.internet.MimeMessage;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.mail.javamail.JavaMailSender;
import org.springframework.mail.javamail.MimeMessageHelper;
import org.springframework.stereotype.Service;
import org.thymeleaf.TemplateEngine;
import org.thymeleaf.context.Context;

@Service
public class EmailService {

    @Autowired
    private JavaMailSender mailSender;

    @Autowired
    private TemplateEngine templateEngine;

    public void sendEmailWithTemplate(String to, String subject, String name, String messageText) throws MessagingException {

        // 1️⃣ Create Thymeleaf context and set variables
        Context context = new Context();
        context.setVariable("name", name);
        context.setVariable("message", messageText);

        // 2️⃣ Process template into HTML string
        String htmlContent = templateEngine.process("email-template", context);

        // 3️⃣ Create a MIME message (supports HTML)
        MimeMessage mimeMessage = mailSender.createMimeMessage();
        MimeMessageHelper helper = new MimeMessageHelper(mimeMessage, "utf-8");

        helper.setTo(to);
        helper.setSubject(subject);
        helper.setFrom("your_email@gmail.com");
        helper.setText(htmlContent, true); // true = HTML

        // 4️⃣ Send the mail
        mailSender.send(mimeMessage);
        System.out.println("✅ HTML Email sent successfully to " + to);
    }
}