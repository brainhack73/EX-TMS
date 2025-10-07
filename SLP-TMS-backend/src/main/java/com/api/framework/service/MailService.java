package com.api.framework.service;

import lombok.RequiredArgsConstructor;
import org.springframework.mail.SimpleMailMessage;
import org.springframework.mail.javamail.JavaMailSender;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class MailService {

    private final JavaMailSender mailSender;

    public void sendMail(String to, String subject, String text) {
        SimpleMailMessage message = new SimpleMailMessage();
        message.setFrom("yourgmail@gmail.com");  // 보내는 사람
        message.setReplyTo("noreply@slp.com");
        message.setTo(to);                      // 받는 사람
        message.setSubject(subject);            // 제목
        message.setText(text);                  // 본문
        mailSender.send(message);
    }
}
