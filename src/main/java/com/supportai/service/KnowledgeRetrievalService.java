package com.supportai.service;

import java.util.List;

import com.supportai.dto.KnowledgeSearchResult;

public interface KnowledgeRetrievalService {

    List<KnowledgeSearchResult> retrieve(String question);
}