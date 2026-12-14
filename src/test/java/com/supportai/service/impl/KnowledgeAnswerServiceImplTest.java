package com.supportai.service.impl;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.anyString;
import static org.mockito.ArgumentMatchers.contains;
import static org.mockito.Mockito.*;

import java.util.List;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import com.supportai.dto.KnowledgeSearchResult;
import com.supportai.service.KnowledgeRetrievalService;
import com.supportai.service.OllamaService;

@ExtendWith(MockitoExtension.class)
class KnowledgeAnswerServiceImplTest {

    @Mock
    private KnowledgeRetrievalService knowledgeRetrievalService;

    @Mock
    private OllamaService ollamaService;

    @InjectMocks
    private KnowledgeAnswerServiceImpl knowledgeAnswerService;
    
    @Test
    void shouldGenerateGroundedAnswerFromKnowledge() {

        KnowledgeSearchResult paymentDocument =
                KnowledgeSearchResult.builder()
                        .id(1L)
                        .title("Payment Failed")
                        .content(
                                "If money was deducted but payment failed, "
                                + "the amount will be refunded."
                        )
                        .category("PAYMENT")
                        .build();

        when(knowledgeRetrievalService.retrieve(anyString()))
                .thenReturn(List.of(paymentDocument));

        when(ollamaService.generate(anyString()))
                .thenReturn(
                        "If your payment failed after money was deducted, "
                        + "the amount will be refunded."
                );

        String answer =
                knowledgeAnswerService.answerQuestion(
                        "My payment failed and money was deducted.",
                        ""
                );

        assertNotNull(answer);

        assertTrue(
                answer.toLowerCase()
                        .contains("refunded")
        );

        verify(knowledgeRetrievalService)
                .retrieve(anyString());

        verify(ollamaService)
                .generate(anyString());
    }
    
    
    
    @Test
    void shouldUseConversationContextForRetrieval() {

        KnowledgeSearchResult paymentDocument =
                KnowledgeSearchResult.builder()
                        .id(1L)
                        .title("Payment Failed")
                        .content(
                                "If money was deducted but payment failed, "
                                + "the amount will be refunded."
                        )
                        .category("PAYMENT")
                        .build();

        when(knowledgeRetrievalService.retrieve(anyString()))
                .thenReturn(List.of(paymentDocument));

        when(ollamaService.generate(anyString()))
                .thenReturn(
                        "Please wait for the automatic refund."
                );

        String answer =
                knowledgeAnswerService.answerQuestion(
                        "What should I do?",
                        "USER: My payment failed and money was deducted."
                );

        assertNotNull(answer);

        verify(knowledgeRetrievalService)
                .retrieve(
                        contains("payment failed")
                );

        verify(ollamaService)
                .generate(anyString());
    }
    
    
    @Test
    void shouldReturnFallbackWhenKnowledgeNotFound() {

        when(knowledgeRetrievalService.retrieve(anyString()))
                .thenReturn(List.of());

        String answer =
                knowledgeAnswerService.answerQuestion(
                        "How do I book a flight?",
                        ""
                );

        assertEquals(
                "I don't have enough information in the knowledge base to answer that question.",
                answer
        );

        verify(knowledgeRetrievalService)
                .retrieve(anyString());

        verifyNoInteractions(ollamaService);
    }
    
    @Test
    void shouldPassKnowledgeContextToOllama() {

        KnowledgeSearchResult passwordDocument =
                KnowledgeSearchResult.builder()
                        .id(2L)
                        .title("Updated Password Reset Guide")
                        .content(
                                "Click Forgot Password and follow "
                                + "the instructions sent to your email."
                        )
                        .category("ACCOUNT")
                        .build();

        when(knowledgeRetrievalService.retrieve(anyString()))
                .thenReturn(List.of(passwordDocument));

        when(ollamaService.generate(anyString()))
                .thenReturn(
                        "Click Forgot Password and follow "
                        + "the email instructions."
                );

        String answer =
                knowledgeAnswerService.answerQuestion(
                        "How can I reset my password?",
                        ""
                );

        assertNotNull(answer);

        verify(ollamaService)
                .generate(
                        argThat(prompt ->
                                prompt.contains(
                                        "Updated Password Reset Guide"
                                )
                        )
                );
    }
    
    
    
    
}
    
    
    
    
    