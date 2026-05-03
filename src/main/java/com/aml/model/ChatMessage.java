package com.aml.model;

import jakarta.validation.constraints.NotBlank;
import lombok.Data;
import java.util.List;

@Data
public class ChatMessage {

    @NotBlank
    private String message;

    // full conversation history sent from frontend
    // each entry: {"role": "user/assistant", "content": "..."}
    private List<MessageEntry> history;

    @Data
    public static class MessageEntry {
        private String role;
        private String content;
    }
}