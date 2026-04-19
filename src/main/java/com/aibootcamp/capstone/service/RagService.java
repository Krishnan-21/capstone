package com.aibootcamp.capstone.service;

import lombok.RequiredArgsConstructor;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.ai.chat.client.ChatClient;
import org.springframework.ai.document.Document;
import org.springframework.ai.vectorstore.VectorStore;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.core.io.Resource;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class RagService {
    private static final Logger logger = LoggerFactory.getLogger(RagService.class);

    private final ChatClient chatClient;
    private final VectorStore vectorStore;

    @Value("classpath:/rag-prompt-template.st")
    private Resource ragPromptTemplate;

    public ResponseEntity<String> retrieveInstructions(String query) {

        logger.info("Received query for RAG: {}", query);

        try {

            List<Document> results = vectorStore.similaritySearch(query).stream()
                    .limit(3)
                    .toList();

            if (results.isEmpty()) {
                return ResponseEntity.ok("No relevant instructions found for query: " + query);
            }

            StringBuilder responseBuilder = new StringBuilder("Top instructions for query: " + query + "\n\n");
            for (Document doc : results) {
                responseBuilder.append("- ").append(doc.getText()).append("\n");
            }

//            String LLMResponse = chatClient.prompt()
//                    .user(u -> u.text(ragPromptTemplate)
//                            .param("query", query)
//                            .param("context", responseBuilder.toString()))
//                    .call()
//                    .content();

//            return ResponseEntity.ok(LLMResponse);
            return ResponseEntity.ok(responseBuilder.toString());


        } catch (Exception e) {
            logger.error("Error retrieving instructions: ", e);
            return ResponseEntity.status(500).body("Error retrieving instructions");
        }
    }
}
