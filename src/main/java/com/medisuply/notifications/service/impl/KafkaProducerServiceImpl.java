package com.medisuply.notifications.service.impl;

import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.medisuply.notifications.dto.EventoDTO;
import com.medisuply.notifications.service.KafkaProducerService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.stereotype.Service;

@Service
public class KafkaProducerServiceImpl implements KafkaProducerService {
    @Autowired
    private ObjectMapper objectMapper;

    private final KafkaTemplate<String, String> kafkaTemplate;
    private final String topicName;

    public KafkaProducerServiceImpl(KafkaTemplate<String, String> kafkaTemplate,
                                @Value("${app.kafka.topic-name:FalloCadenaDeFrio}") String topicName) {
        this.kafkaTemplate = kafkaTemplate;
        this.topicName = topicName;
    }
    @Override
    public void enviarEvento(EventoDTO eventoDTO) {
        try {
            String json = objectMapper.writeValueAsString(eventoDTO);
            kafkaTemplate.send(topicName, json)
                    .whenComplete((result, ex) -> {
                        if (ex != null) {
                            System.err.println("❌ Error al enviar mensaje a Kafka: " + ex.getMessage());
                        } else {
                            System.out.println("✅ Mensaje enviado al topic " + topicName +
                                    " [offset=" + result.getRecordMetadata().offset() + "]");
                        }
                    });
        } catch (JsonProcessingException ej) {
            System.out.println(ej.getMessage());
        }

    }
}
