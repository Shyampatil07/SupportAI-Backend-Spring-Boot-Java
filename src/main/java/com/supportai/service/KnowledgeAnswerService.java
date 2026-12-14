package com.supportai.service;

public interface KnowledgeAnswerService {

    String answerQuestion(
            String question,
            String conversationContext
    );
}