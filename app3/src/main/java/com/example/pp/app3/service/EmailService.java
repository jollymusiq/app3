package com.example.pp.app3.service;

import org.springframework.mail.javamail.JavaMailSender;
import org.springframework.mail.javamail.MimeMessageHelper;
import org.springframework.stereotype.Service;

import jakarta.mail.MessagingException;
import jakarta.mail.internet.MimeMessage;

@Service
public class EmailService {

    private final JavaMailSender mailSender;
    
    public EmailService(JavaMailSender mailSender) {
        this.mailSender = mailSender;
    }

    public void sendVerificationEmail(String toEmail) {
        try {
            MimeMessage message = mailSender.createMimeMessage();
            MimeMessageHelper helper = new MimeMessageHelper(message, true);

            helper.setTo(toEmail);
            helper.setSubject("Verify your email");
            helper.setFrom("joeytisbudarko@gmail.com"); // Change to your app's sender

            // TODO: Generate the actual verification link here
            String verificationLink = "https://your-app.com/verify?email=" + toEmail;

            String htmlContent = String.format("""
                <html>
                    <body style="font-family: Arial, sans-serif; padding: 20px; background: #f9f9f9;">
                        <div style="max-width: 600px; margin: auto; background: white; padding: 30px; border-radius: 10px;">
                            <h2 style="color: #4CAF50;">Welcome to Our App!</h2>
                            <p>Thank you for registering. Please click the button below to verify your email:</p>
                            <a href="%s" 
                               style="display: inline-block; padding: 12px 20px; background-color: #4CAF50; color: white; text-decoration: none; border-radius: 5px;">
                                Verify Email
                            </a>
                            <p>If you didn’t create an account, you can ignore this email.</p>
                            <p style="font-size: 12px; color: #999;">&copy; 2025 OurApp Inc.</p>
                        </div>
                    </body>
                </html>
            """, verificationLink);

            helper.setText(htmlContent, true); // Enable HTML

            mailSender.send(message);
        } catch (MessagingException e) {
            e.printStackTrace(); // Or use logging
        }
    }
}
