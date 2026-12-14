package com.supportai.controller;

import java.util.List;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.supportai.dto.KnowledgeSearchResult;
import com.supportai.service.KnowledgeRetrievalService;

import lombok.RequiredArgsConstructor;

@RestController
@RequestMapping("/api/knowledge")
@RequiredArgsConstructor
public class KnowledgeRetrievalController {

    private final KnowledgeRetrievalService knowledgeRetrievalService;

    @GetMapping("/retrieve")
    public List<KnowledgeSearchResult> retrieve(
            @RequestParam String question) {

        return knowledgeRetrievalService.retrieve(question);
    }
}