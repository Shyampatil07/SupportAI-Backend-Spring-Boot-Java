package com.supportai.service;

import java.util.List;

import com.supportai.dto.KnowledgeDocumentCreateRequest;
import com.supportai.dto.KnowledgeDocumentResponse;
import com.supportai.dto.KnowledgeDocumentUpdateRequest;
import com.supportai.dto.KnowledgeSearchResult;

public interface KnowledgeDocumentService {

    KnowledgeDocumentResponse create(
            KnowledgeDocumentCreateRequest request
    );

    List<KnowledgeDocumentResponse> getAll();

    KnowledgeDocumentResponse getById(Long id);

    KnowledgeDocumentResponse update(
            Long id,
            KnowledgeDocumentUpdateRequest request
    );

    void delete(Long id);
    
    List<KnowledgeSearchResult> search(String query);
}