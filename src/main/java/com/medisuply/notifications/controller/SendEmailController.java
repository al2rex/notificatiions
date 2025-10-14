package com.medisuply.notifications.controller;

import com.medisuply.notifications.dto.EmailDTO;
import com.medisuply.notifications.service.SendEmailService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.HashMap;
import java.util.Map;

@RestController
@RequestMapping("/api/send")
@RequiredArgsConstructor
@CrossOrigin(origins = "*")
public class SendEmailController {

    private final SendEmailService sendEmailService;

    @PostMapping("/email")
    public ResponseEntity<?> sendEmailNotificacion(@RequestBody EmailDTO emailDTO){
        Map<String, Object> response = new HashMap<>();
        System.out.println("probando imagen aldo");
        try {
            sendEmailService.sendEmail(emailDTO);
        } catch (Exception e) {
            response.put("mensaje", "Error al enviar notificacion");
            response.put("errors", e.getMessage());

            return new ResponseEntity<Map<String, Object>>(response, HttpStatus.INTERNAL_SERVER_ERROR);
        }

        response.put("mensaje", "notificacion enviada con exito - event");
        return new ResponseEntity<Map<String, Object>>(response, HttpStatus.OK);
    }
}
