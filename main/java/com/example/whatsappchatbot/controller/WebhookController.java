package com.example.whatsappchatbot.controller;

import com.example.whatsappchatbot.model.ChatRequest;
import com.example.whatsappchatbot.model.ChatResponse;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class WebhookController {

    private static final Logger logger = LoggerFactory.getLogger(WebhookController.class);

    @PostMapping("/webhook")
    public ResponseEntity<ChatResponse> handleWebhook(@RequestBody ChatRequest request) {
        String message = request != null ? request.getMessage() : null;
        logger.info("Incoming message: {}", message);

        String reply;
        if ("Hi".equals(message)) {
            reply = "Hello";
        } else if ("Bye".equals(message)) {
            reply = "Goodbye";
        } else {
            reply = "I don't understand";
        }

        return ResponseEntity.ok(new ChatResponse(reply));
    }
}
