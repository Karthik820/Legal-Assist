package com.legalassist.service;

import com.legalassist.model.Document;
import com.legalassist.model.User;

import java.util.List;
import java.util.Map;

public interface DocumentService {
    Document createDocument(User user, String title, String documentType, Map<String, String> formData);
    Document getDocumentById(Long id);
    List<Document> getUserDocuments(User user);
    List<String> getAvailableDocumentTypes();
    Document updateDocument(Long id, String title, String content);
    void deleteDocument(Long id);
}