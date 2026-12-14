package com.supportai.service.impl;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

import org.springframework.stereotype.Service;
import org.springframework.web.client.RestClient;

import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.supportai.dto.KnowledgeSearchResult;
import com.supportai.service.KnowledgeAnswerService;
import com.supportai.service.KnowledgeRetrievalService;
import com.supportai.service.OllamaService;
import com.supportai.config.AiProperties;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class KnowledgeAnswerServiceImpl
        implements KnowledgeAnswerService {

    private final KnowledgeRetrievalService knowledgeRetrievalService;
    private final AiProperties aiProperties;
    private final OllamaService ollamaService;
//    private final ObjectMapper objectMapper;

    @Override
    public String answerQuestion(
            String question,
            String conversationContext) {

        String retrievalQuery =
                buildRetrievalQuery(
                        question,
                        conversationContext
                );

        List<KnowledgeSearchResult> documents =
                knowledgeRetrievalService.retrieve(
                        retrievalQuery
                );
        
//        System.out.println(
//                "RAG Retrieval Query: " + retrievalQuery
//        );
        
        if (documents.isEmpty()) {
            return "I don't have enough information in the knowledge base to answer that question.";
        }

        String knowledgeContext =
                buildKnowledgeContext(documents);

        String prompt =
                buildPrompt(
                        question,
                        conversationContext,
                        knowledgeContext
                );

//        return callOllama(prompt);
        return ollamaService.generate(prompt);
    }
    
    private String buildRetrievalQuery(
            String question,
            String conversationContext) {

        if (conversationContext == null
                || conversationContext.isBlank()) {

            return question;
        }

        return conversationContext
                + "\n"
                + question;
    }

    private String buildKnowledgeContext(
            List<KnowledgeSearchResult> documents) {

        StringBuilder context = new StringBuilder();

        for (KnowledgeSearchResult document : documents) {

            context.append("Title: ")
                    .append(document.getTitle())
                    .append("\n");

            context.append("Category: ")
                    .append(document.getCategory())
                    .append("\n");

            context.append("Content: ")
                    .append(document.getContent())
                    .append("\n\n");
        }

        return context.toString();
    }

    private String buildPrompt(
            String question,
            String conversationContext,
            String knowledgeContext) {

        return """
                You are SupportAI, a customer support assistant.

                Your task is to answer the user's CURRENT QUESTION.

                IMPORTANT RULES:

                1. Use the CONVERSATION HISTORY only to understand
                   what the user is referring to.

                2. Use the KNOWLEDGE BASE as the only source of
                   factual information for the answer.

                3. Do not invent information.

                4. Do not use outside knowledge.

                5. If the knowledge base does not contain enough
                   information to answer the question, say:
                   "I don't have enough information in the knowledge base
                   to answer that question."

                6. Previous assistant messages are conversation context,
                   not authoritative knowledge.

                7. Answer the current question directly and concisely.

                CONVERSATION HISTORY:
                ---------------------
                %s
                ---------------------

                KNOWLEDGE BASE:
                ----------------
                %s
                ----------------

                CURRENT USER QUESTION:
                %s

                ANSWER:
                """.formatted(
                        conversationContext,
                        knowledgeContext,
                        question
                );
    }

    private String callOllama(String prompt) {

        RestClient restClient =
                RestClient.builder()
                        .baseUrl(aiProperties.getBaseUrl())
                        .build();

        Map<String, Object> request =
                new HashMap<>();

        request.put(
                "model",
                aiProperties.getModel()
        );

        request.put(
                "prompt",
                prompt
        );

        request.put(
                "stream",
                false
        );

        Map<?, ?> response =
                restClient.post()
                        .uri("/api/generate")
                        .body(request)
                        .retrieve()
                        .body(Map.class);

        if (response == null || response.get("response") == null) {
            throw new IllegalStateException(
                    "Invalid response received from Ollama"
            );
        }

        return response.get("response").toString().trim();
    }
}