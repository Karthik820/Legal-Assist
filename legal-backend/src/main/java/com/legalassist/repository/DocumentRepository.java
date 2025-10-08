package com.legalassist.repository;

import com.legalassist.model.Document;
import com.legalassist.model.User;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface DocumentRepository extends JpaRepository<Document, Long> {
    List<Document> findByUserOrderByUpdatedAtDesc(User user);
    List<Document> findByDocumentType(String documentType);
}