package com.mcp.app.controller;

import com.mcp.app.services.ChatService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/ai")
public class AiController {

    private ChatService chatService;

    public AiController(ChatService chatService) {
        this.chatService = chatService;

    }

    @PostMapping("/chat/search")
    public ResponseEntity<String> getAiResponse(
            @RequestParam(value = "q", required = true) String query) {

        return ResponseEntity.ok(this.chatService.getResponse(query));

    }

}
