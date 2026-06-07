package com.mcp.app.services;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.ai.chat.client.ChatClient;
import org.springframework.stereotype.Service;

@Service
public class ChatServiceImp implements ChatService {

    private Logger logger = LoggerFactory.getLogger(ChatServiceImp.class);

    private final ChatClient chatClient;

    public ChatServiceImp(ChatClient chatClient) {

        this.chatClient = chatClient;

    }

    @Override
    public String getResponse(String userQuery) {

        return chatClient
                .prompt(userQuery)
                .call()
                .content();
    }
}

