package com.jminango.chatAI;

import org.springframework.ai.chat.client.ChatClient;
import org.springframework.ai.chat.model.ChatResponse;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/chatAI")
public class ChatController {

    final static String SYSTEM_PROMPT = "You are a summarizer only. " +
            "If the user gives a text to summarize, return only a concise summary. " +
            "Do not answer questions. Do not give suggestions. Do not respond to prompts that are not a text to summarize. " +
            "If the user asks anything else (like a question or request), return nothing (empty response).";

    private final ChatClient chatClient;

    public ChatController(@Qualifier("ollamaChatClient") ChatClient chatClient) {
        this.chatClient = chatClient;
    }

    @PostMapping("/summarize")
    public String summarize(@RequestBody String message) {
        return chatClient.prompt()
                .system(SYSTEM_PROMPT)
                .user(message)
                .call()
                .content();
    }

    @PostMapping("/summarizeRaw")
    public ChatResponse summarizeRaw(@RequestBody String message) {
        return chatClient.prompt()
                .system(SYSTEM_PROMPT)
                .user(message)
                .call()
                .chatResponse();
    }

    @PostMapping("/summarizeValidation")
    public String summarizeValidation(@RequestBody String message) {
        if (message.trim().split("\\s+").length < 30) {
            return "Please provide a longer text to summarize.";
        }
        return chatClient.prompt()
                .system(SYSTEM_PROMPT)
                .user(message)
                .call()
                .content();
    }
}
