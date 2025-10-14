package com.medisuply.notifications.service;

import com.medisuply.notifications.dto.EventoDTO;

public interface KafkaProducerService {
    void enviarEvento(EventoDTO eventoDTO);
}
