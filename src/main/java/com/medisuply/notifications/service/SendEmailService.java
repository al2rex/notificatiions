package com.medisuply.notifications.service;

import com.medisuply.notifications.dto.EmailDTO;

public interface SendEmailService {

    void sendEmail(EmailDTO emailDTO);


}
