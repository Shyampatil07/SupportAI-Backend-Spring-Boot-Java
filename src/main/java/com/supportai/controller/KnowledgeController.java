package com.supportai.controller;

import java.util.List;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.supportai.dto.KnowledgeSearchResult;
import com.supportai.service.KnowledgeDocumentService;

import lombok.RequiredArgsConstructor;

@RestController
@RequestMapping("/api/knowledge")
@RequiredArgsConstructor
public class KnowledgeController {

    private final KnowledgeDocumentService knowledgeDocumentService;

    @GetMapping("/search")
    public List<KnowledgeSearchResult> search(
            @RequestParam String query) {

        return knowledgeDocumentService.search(query);
    }
}