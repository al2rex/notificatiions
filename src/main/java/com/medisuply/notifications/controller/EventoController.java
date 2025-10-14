package com.medisuply.notifications.controller;

import com.medisuply.notifications.dto.EventoDTO;
import com.medisuply.notifications.service.KafkaProducerService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/eventos")
public class EventoController {
    private final KafkaProducerService kafkaProducerService;

    public EventoController(KafkaProducerService kafkaProducerService) {
        this.kafkaProducerService = kafkaProducerService;
    }

    @PostMapping("/fallo-cadena-frio")
    public ResponseEntity<String> generarEvento(@RequestBody EventoDTO eventoDTO) {
        kafkaProducerService.enviarEvento(eventoDTO);
        return ResponseEntity.ok("Evento enviado al topic FalloCadenaDeFrio");
    }
}
