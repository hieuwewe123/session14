package org.example.session14.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.mail.SimpleMailMessage;
import org.springframework.mail.javamail.JavaMailSender;
import org.springframework.stereotype.Service;

@Service
public class EmailService {

    @Autowired
    private JavaMailSender mailSender;

    @Value("${spring.mail.username}")
    private String fromEmail;

    public void sendOtpEmail(String toEmail, String otp) {
        SimpleMailMessage message = new SimpleMailMessage();
        message.setFrom(fromEmail);
        message.setTo(toEmail);
        message.setSubject("Mã OTP kích hoạt tài khoản - Session14");
        message.setText(
                "Xin chào,\n\n" +
                        "Mã OTP để kích hoạt tài khoản của bạn là: **" + otp + "**\n" +
                        "Mã này có hiệu lực trong 5 phút.\n\n" +
                        "Nếu bạn không đăng ký tài khoản, vui lòng bỏ qua email này.\n\n" +
                        "Trân trọng,\nTeam Session14"
        );

        mailSender.send(message);
    }
}