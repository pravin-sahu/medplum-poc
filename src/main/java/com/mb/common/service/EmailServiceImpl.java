
package com.mb.common.service;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.scheduling.annotation.Async;
import org.springframework.scheduling.annotation.EnableAsync;
import org.springframework.stereotype.Service;

import com.mb.common.config.SendGridConfig;
import com.sendgrid.Method;
import com.sendgrid.Request;
import com.sendgrid.Response;
import com.sendgrid.SendGrid;
import com.sendgrid.helpers.mail.Mail;
import com.sendgrid.helpers.mail.objects.Content;
import com.sendgrid.helpers.mail.objects.Email;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;

@Slf4j
@RequiredArgsConstructor
@Service
public class EmailServiceImpl implements EmailService {

    private final SendGrid sendGrid;

    @Value("${sendgrid.from-email}")
    private String fromEmail;

    @Value("${sendgrid.from-name}")
    private String fromName;


    @Async
    public void sendWelcomeEmail(String toEmail, String name, String tempPassword) {
        String subject = "Welcome to LabFlow — Your Login Credentials";
        String body = "Hi " + name + ",\n\n"
                + "Your account has been created on LabFlow.\n\n"
                + "Email   : " + toEmail + "\n"
                + "Password: " + tempPassword + "\n\n"
                + "Please login and change your password immediately.\n\n"
                + "Regards,\nLabFlow Team";

        sendEmail(toEmail, name, subject, body);
    }

    @Async
    public void sendOtpEmail(String toEmail, String name, String otp) {
        String subject = "LabFlow — Password Reset OTP";
        String body = "Hi " + name + ",\n\n"
                + "Your OTP for password reset is:\n\n"
                + "   " + otp + "\n\n"
                + "This OTP is valid for 10 minutes.\n"
                + "If you did not request this, please ignore this email.\n\n"
                + "Regards,\nLabFlow Team";

        sendEmail(toEmail, name, subject, body);
    }


    @Async
    public void sendPasswordResetEmail(String toEmail, String name, String tempPassword) {
        String subject = "LabFlow — Your Password Has Been Reset";
        String body = "Hi " + name + ",\n\n"
                + "Your password has been reset by the admin.\n\n"
                + "Temporary Password: " + tempPassword + "\n\n"
                + "Please login and change your password immediately.\n\n"
                + "Regards,\nLabFlow Team";

        sendEmail(toEmail, name, subject, body);
    }

    @Override
    public void sendEmail(String toEmail, String toName, String subject, String body) {
        Email from = new Email(fromEmail, fromName);
        Email to = new Email(toEmail, toName);
        Content content = new Content("text/plain", body);
        Mail mail = new Mail(from, subject, to, content);

        Request request = new Request();
        try {
            request.setMethod(Method.POST);
            request.setEndpoint("mail/send");
            request.setBody(mail.build());

            Response response = sendGrid.api(request);
            log.info("Email sent to {} | Status: {}", toEmail, response.getStatusCode());

        } catch (Exception e) {
            log.error("Failed to send email to {}: {}", toEmail, e.getMessage());

        }

    }
}