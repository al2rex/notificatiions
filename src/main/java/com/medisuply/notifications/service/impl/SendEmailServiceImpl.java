package com.medisuply.notifications.service.impl;

import com.medisuply.notifications.config.SmtpMailSender;
import com.medisuply.notifications.dto.EmailDTO;
import com.medisuply.notifications.service.SendEmailService;
import jakarta.mail.MessagingException;
import lombok.Getter;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@Getter
@RequiredArgsConstructor
public class SendEmailServiceImpl implements SendEmailService {

    private final SmtpMailSender smtpMailSender;

    @Override
    public void sendEmail(EmailDTO emailDTO) {
        try {
            smtpMailSender.send(emailDTO.getTo(), emailDTO.getSubject(), emailDTO.getContent());
        } catch (MessagingException e) {
            throw new RuntimeException("Error al enviar correo", e);
        }
    }
}
