package com.medisuply.notifications.config;

import jakarta.mail.MessagingException;
import jakarta.mail.internet.MimeMessage;
import lombok.AllArgsConstructor;
import org.springframework.mail.javamail.JavaMailSender;
import org.springframework.mail.javamail.MimeMessageHelper;
import org.springframework.stereotype.Component;

@Component
@AllArgsConstructor
public class SmtpMailSender {

    JavaMailSender javaMailSender;

    public void send(String to, String subject, String body) throws MessagingException {
        MimeMessage message = javaMailSender.createMimeMessage();
        MimeMessageHelper helper = new MimeMessageHelper(message,true);//true indica que el mensaje es multipart
        helper.setTo(to);
        helper.setSubject(subject );
        helper.setText(body,true);//true indica que es un cuerpo en html
        javaMailSender.send(message);
    }
}
