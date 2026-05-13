
package com.mb.common.service;

public interface EmailService {

    void sendWelcomeEmail(String toEmail, String name, String tempPassword);

    void sendOtpEmail(String toEmail, String name, String otp);

    void sendPasswordResetEmail(String toEmail, String name, String tempPassword);

    void sendEmail(String toEmail, String toName, String subject, String body);

}