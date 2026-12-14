package com.supportai.controller;

import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import com.supportai.dto.KnowledgeDocumentCreateRequest;
import com.supportai.dto.KnowledgeDocumentResponse;
import com.supportai.dto.KnowledgeDocumentUpdateRequest;
import com.supportai.service.KnowledgeDocumentService;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;

@RestController
@RequestMapping("/api/admin/knowledge")
@RequiredArgsConstructor
@PreAuthorize("hasRole('ADMIN')")
public class KnowledgeDocumentAdminController {

    private final KnowledgeDocumentService knowledgeDocumentService;

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public KnowledgeDocumentResponse create(
            @Valid @RequestBody KnowledgeDocumentCreateRequest request) {

        return knowledgeDocumentService.create(request);
    }

    @GetMapping
    public List<KnowledgeDocumentResponse> getAll() {

        return knowledgeDocumentService.getAll();
    }

    @GetMapping("/{id}")
    public KnowledgeDocumentResponse getById(
            @PathVariable Long id) {

        return knowledgeDocumentService.getById(id);
    }

    @PatchMapping("/{id}")
    public KnowledgeDocumentResponse update(
            @PathVariable Long id,
            @Valid @RequestBody KnowledgeDocumentUpdateRequest request) {

        return knowledgeDocumentService.update(id, request);
    }

    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void delete(
            @PathVariable Long id) {

        knowledgeDocumentService.delete(id);
    }
}