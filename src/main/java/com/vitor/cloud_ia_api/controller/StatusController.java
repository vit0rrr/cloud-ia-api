package com.vitor.cloud_ia_api.controller;

import com.vitor.cloud_ia_api.service.AiService;
import org.springframework.web.bind.annotation.*;

@RestController
public class StatusController {

    private final AiService aiService;

    public StatusController(AiService aiService) {
        this.aiService = aiService;
    }

    @GetMapping("/status")
    public String getStatus() {
        return "API is running";
    }

    @GetMapping("/ai/test")
    public String testAi(@RequestParam(value = "msg") String msg) {
        if (msg == null || msg.isBlank()) {
            return "Mensagem não pode ser vazia.";
        }
        return aiService.analisarDocumento(msg);
    }
}