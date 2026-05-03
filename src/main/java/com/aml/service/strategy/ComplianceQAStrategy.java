package com.aml.service.strategy;

import com.aml.model.ChatMessage;
import com.aml.rag.RagQueryService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.ai.chat.client.ChatClient;
import org.springframework.ai.chat.messages.AssistantMessage;
import org.springframework.ai.chat.messages.Message;
import org.springframework.ai.chat.messages.SystemMessage;
import org.springframework.ai.chat.messages.UserMessage;
import org.springframework.ai.chat.prompt.Prompt;
import org.springframework.stereotype.Component;

import java.util.ArrayList;
import java.util.List;

@Slf4j
@Component
@RequiredArgsConstructor
public class ComplianceQAStrategy
        implements AmlAnalysisStrategy<ChatMessage, String> {

    private final ChatClient chatClient;
    private final RagQueryService ragQueryService;

    @Override
    public String getStrategyName() {
        return "COMPLIANCE_QA";
    }

    @Override
    public String analyze(ChatMessage request) {
        log.debug("Processing compliance Q&A with RAG: {}", request.getMessage());

        // retrieve relevant AML context
        String ragContext = ragQueryService.retrieveContext(request.getMessage());

        // system prompt with RAG context injected
        String systemPrompt = """
                You are an AML compliance expert assistant.
                Answer questions based on the following regulatory context.
                If the answer is not in the context, say so clearly.
                Always cite which regulation or guideline you are referencing.
                
                REGULATORY CONTEXT:
                """ + ragContext;

        List<Message> messages = new ArrayList<>();
        messages.add(new SystemMessage(systemPrompt));

        // conversation history
        if (request.getHistory() != null) {
            for (ChatMessage.MessageEntry entry : request.getHistory()) {
                if ("user".equals(entry.getRole())) {
                    messages.add(new UserMessage(entry.getContent()));
                } else {
                    messages.add(new AssistantMessage(entry.getContent()));
                }
            }
        }

        messages.add(new UserMessage(request.getMessage()));

        return chatClient.prompt(new Prompt(messages))
                .call()
                .content();
    }
}