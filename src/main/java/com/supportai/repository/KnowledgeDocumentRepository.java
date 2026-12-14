package com.supportai.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import com.supportai.entity.KnowledgeDocument;

public interface KnowledgeDocumentRepository
        extends JpaRepository<KnowledgeDocument, Long> {

    List<KnowledgeDocument> findByCategoryIgnoreCase(String category);

    List<KnowledgeDocument> findByTitleContainingIgnoreCase(String title);

    @Query("""
            SELECT k
            FROM KnowledgeDocument k
            WHERE LOWER(k.title) LIKE LOWER(CONCAT('%', :keyword, '%'))
               OR LOWER(k.content) LIKE LOWER(CONCAT('%', :keyword, '%'))
            """)
    List<KnowledgeDocument> searchByKeyword(
            @Param("keyword") String keyword
    );
}