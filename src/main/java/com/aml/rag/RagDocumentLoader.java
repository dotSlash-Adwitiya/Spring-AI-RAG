package com.aml.rag;

import jakarta.annotation.PostConstruct;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.ai.document.Document;
import org.springframework.ai.embedding.EmbeddingModel;
import org.springframework.ai.transformer.splitter.TokenTextSplitter;
//import org.springframework.ai.vectorstore.simple.SimpleVectorStore;
import org.springframework.ai.vectorstore.SimpleVectorStore;
import org.springframework.core.io.ClassPathResource;
import org.springframework.stereotype.Component;

import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.util.List;

@Slf4j
@Component
@RequiredArgsConstructor
public class RagDocumentLoader {

    private final SimpleVectorStore vectorStore;

    @PostConstruct
    public void loadDocuments() throws IOException {
        log.info("Loading AML documents into vector store...");

        String content = new ClassPathResource("rag-docs/fatf_aml.txt")
                .getContentAsString(StandardCharsets.UTF_8);

        Document document = new Document(content);

        List<Document> chunks = new TokenTextSplitter(500, 100, 5, 10000, true)
                .apply(List.of(document));

        vectorStore.add(chunks);
        log.info("Loaded {} chunks into vector store", chunks.size());
    }
}