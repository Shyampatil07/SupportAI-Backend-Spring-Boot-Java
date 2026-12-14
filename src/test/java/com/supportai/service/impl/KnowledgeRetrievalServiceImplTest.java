package com.supportai.service.impl;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

import java.util.List;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import com.supportai.entity.KnowledgeDocument;
import com.supportai.repository.KnowledgeDocumentRepository;

@ExtendWith(MockitoExtension.class)
class KnowledgeRetrievalServiceImplTest {

    @Mock
    private KnowledgeDocumentRepository knowledgeDocumentRepository;

    @InjectMocks
    private KnowledgeRetrievalServiceImpl knowledgeRetrievalService;

    private KnowledgeDocument passwordDocument;
    private KnowledgeDocument paymentDocument;

    @BeforeEach
    void setUp() {

        passwordDocument =
                KnowledgeDocument.builder()
                        .id(1L)
                        .title("Updated Password Reset Guide")
                        .content(
                                "Click Forgot Password and follow " +
                                "the instructions sent to your email."
                        )
                        .category("ACCOUNT")
                        .build();

        paymentDocument =
                KnowledgeDocument.builder()
                        .id(2L)
                        .title("Payment Failed")
                        .content(
                                "If money was deducted but payment " +
                                "failed, the amount will be refunded."
                        )
                        .category("PAYMENT")
                        .build();


    }

    
   

    

   

    @Test
    void shouldReturnEmptyListForBlankQuestion() {

        var results =
                knowledgeRetrievalService.retrieve(
                        "   "
                );

        assertTrue(results.isEmpty());
    }

    @Test
    void shouldReturnEmptyListForNullQuestion() {

        var results =
                knowledgeRetrievalService.retrieve(
                        null
                );

        assertTrue(results.isEmpty());
    }
}