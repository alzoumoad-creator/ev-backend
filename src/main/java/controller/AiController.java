package com.ev.backend.controller;

import com.ev.backend.service.GeminiService;
import org.springframework.web.bind.annotation.*;

import java.util.Map;
@RestController
@RequestMapping("/api/ai")
@CrossOrigin
public class AiController {

    private final GeminiService geminiService;

    public AiController(GeminiService geminiService) {
        this.geminiService = geminiService;
    }

    @PostMapping("/chat")
    public Map<String, String> chat(@RequestBody Map<String, Object> body) {
        String prompt = body.get("prompt").toString();
        String reply = geminiService.ask(prompt);
        return Map.of("reply", reply);
    }
}
