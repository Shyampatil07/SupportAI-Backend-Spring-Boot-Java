package com.supportai.service.impl;

import java.util.List;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.supportai.dto.KnowledgeDocumentCreateRequest;
import com.supportai.dto.KnowledgeDocumentResponse;
import com.supportai.dto.KnowledgeDocumentUpdateRequest;
import com.supportai.dto.KnowledgeSearchResult;
import com.supportai.entity.KnowledgeDocument;
import com.supportai.exception.ResourceNotFoundException;
import com.supportai.repository.KnowledgeDocumentRepository;
import com.supportai.service.KnowledgeDocumentService;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
@Transactional
public class KnowledgeDocumentServiceImpl
        implements KnowledgeDocumentService {

    private final KnowledgeDocumentRepository knowledgeDocumentRepository;

    @Override
    public KnowledgeDocumentResponse create(
            KnowledgeDocumentCreateRequest request) {

        KnowledgeDocument document =
                KnowledgeDocument.builder()
                        .title(request.getTitle())
                        .content(request.getContent())
                        .category(request.getCategory())
                        .build();

        KnowledgeDocument saved =
                knowledgeDocumentRepository.save(document);

        return mapToResponse(saved);
    }

    @Override
    @Transactional(readOnly = true)
    public List<KnowledgeDocumentResponse> getAll() {

        return knowledgeDocumentRepository.findAll()
                .stream()
                .map(this::mapToResponse)
                .toList();
    }

    @Override
    @Transactional(readOnly = true)
    public KnowledgeDocumentResponse getById(Long id) {

        KnowledgeDocument document =
                knowledgeDocumentRepository.findById(id)
                        .orElseThrow(() ->
                                new ResourceNotFoundException(
                                        "Knowledge document not found with id: " + id
                                )
                        );

        return mapToResponse(document);
    }

    @Override
    public KnowledgeDocumentResponse update(
            Long id,
            KnowledgeDocumentUpdateRequest request) {

        KnowledgeDocument document =
                knowledgeDocumentRepository.findById(id)
                        .orElseThrow(() ->
                                new ResourceNotFoundException(
                                        "Knowledge document not found with id: " + id
                                )
                        );

        if (request.getTitle() != null) {
            document.setTitle(request.getTitle());
        }

        if (request.getContent() != null) {
            document.setContent(request.getContent());
        }

        if (request.getCategory() != null) {
            document.setCategory(request.getCategory());
        }

        KnowledgeDocument updated =
                knowledgeDocumentRepository.save(document);

        return mapToResponse(updated);
    }

    @Override
    public void delete(Long id) {

        KnowledgeDocument document =
                knowledgeDocumentRepository.findById(id)
                        .orElseThrow(() ->
                                new ResourceNotFoundException(
                                        "Knowledge document not found with id: " + id
                                )
                        );

        knowledgeDocumentRepository.delete(document);
    }

    private KnowledgeDocumentResponse mapToResponse(
            KnowledgeDocument document) {

        return KnowledgeDocumentResponse.builder()
                .id(document.getId())
                .title(document.getTitle())
                .content(document.getContent())
                .category(document.getCategory())
                .createdAt(document.getCreatedAt())
                .updatedAt(document.getUpdatedAt())
                .build();
    }
    
    
    @Override
    @Transactional(readOnly = true)
    public List<KnowledgeSearchResult> search(String query) {

        if (query == null || query.isBlank()) {
            return List.of();
        }

        return knowledgeDocumentRepository
                .searchByKeyword(query.trim())
                .stream()
                .map(document -> KnowledgeSearchResult.builder()
                        .id(document.getId())
                        .title(document.getTitle())
                        .content(document.getContent())
                        .category(document.getCategory())
                        .build())
                .toList();
    } 
    
}