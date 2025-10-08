package com.legalassist.controller;

import com.legalassist.model.Document;
import com.legalassist.model.User;
import com.legalassist.payload.request.DocumentRequest;
import com.legalassist.payload.response.DocumentResponse;
import com.legalassist.payload.response.MessageResponse;
import com.legalassist.repository.UserRepository;
import com.legalassist.service.DocumentService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.web.bind.annotation.*;

import jakarta.validation.Valid;
import java.util.List;
import java.util.stream.Collectors;

@CrossOrigin(origins = "*", maxAge = 3600)
@RestController
@RequestMapping("/api/documents")
public class DocumentController {

    @Autowired
    private DocumentService documentService;

    @Autowired
    private UserRepository userRepository;

    private User getCurrentUser() {
        Authentication authentication = SecurityContextHolder.getContext().getAuthentication();
        String username = authentication.getName();
        return userRepository.findByUsername(username)
                .orElseThrow(() -> new RuntimeException("User not found"));
    }

    @GetMapping("/types")
    @PreAuthorize("hasRole('USER') or hasRole('LAWYER') or hasRole('ADMIN')")
    public ResponseEntity<?> getDocumentTypes() {
        List<String> documentTypes = documentService.getAvailableDocumentTypes();
        return ResponseEntity.ok(documentTypes);
    }

    @PostMapping
    @PreAuthorize("hasRole('USER') or hasRole('LAWYER') or hasRole('ADMIN')")
    public ResponseEntity<?> createDocument(@Valid @RequestBody DocumentRequest documentRequest) {
        User currentUser = getCurrentUser();
        
        Document document = documentService.createDocument(
                currentUser,
                documentRequest.getTitle(),
                documentRequest.getDocumentType(),
                documentRequest.getFormData()
        );
        
        DocumentResponse response = new DocumentResponse(
                document.getId(),
                document.getTitle(),
                document.getDocumentType(),
                document.getContent(),
                document.getCreatedAt(),
                document.getUpdatedAt()
        );
        
        return ResponseEntity.ok(response);
    }

    @GetMapping
    @PreAuthorize("hasRole('USER') or hasRole('LAWYER') or hasRole('ADMIN')")
    public ResponseEntity<?> getUserDocuments() {
        User currentUser = getCurrentUser();
        List<Document> documents = documentService.getUserDocuments(currentUser);
        
        List<DocumentResponse> responses = documents.stream()
                .map(doc -> new DocumentResponse(
                        doc.getId(),
                        doc.getTitle(),
                        doc.getDocumentType(),
                        doc.getContent(),
                        doc.getCreatedAt(),
                        doc.getUpdatedAt()
                ))
                .collect(Collectors.toList());
        
        return ResponseEntity.ok(responses);
    }

    @GetMapping("/{id}")
    @PreAuthorize("hasRole('USER') or hasRole('LAWYER') or hasRole('ADMIN')")
    public ResponseEntity<?> getDocument(@PathVariable Long id) {
        Document document = documentService.getDocumentById(id);
        
        // Check if the document belongs to the current user
        User currentUser = getCurrentUser();
        if (!document.getUser().getId().equals(currentUser.getId())) {
            return ResponseEntity
                    .badRequest()
                    .body(new MessageResponse("Error: You don't have permission to access this document"));
        }
        
        DocumentResponse response = new DocumentResponse(
                document.getId(),
                document.getTitle(),
                document.getDocumentType(),
                document.getContent(),
                document.getCreatedAt(),
                document.getUpdatedAt()
        );
        
        return ResponseEntity.ok(response);
    }

    @PutMapping("/{id}")
    @PreAuthorize("hasRole('USER') or hasRole('LAWYER') or hasRole('ADMIN')")
    public ResponseEntity<?> updateDocument(@PathVariable Long id, @Valid @RequestBody DocumentRequest documentRequest) {
        // Check if the document belongs to the current user
        Document existingDocument = documentService.getDocumentById(id);
        User currentUser = getCurrentUser();
        
        if (!existingDocument.getUser().getId().equals(currentUser.getId())) {
            return ResponseEntity
                    .badRequest()
                    .body(new MessageResponse("Error: You don't have permission to update this document"));
        }
        
        Document updatedDocument = documentService.updateDocument(
                id,
                documentRequest.getTitle(),
                existingDocument.getContent() // Keep the original content
        );
        
        DocumentResponse response = new DocumentResponse(
                updatedDocument.getId(),
                updatedDocument.getTitle(),
                updatedDocument.getDocumentType(),
                updatedDocument.getContent(),
                updatedDocument.getCreatedAt(),
                updatedDocument.getUpdatedAt()
        );
        
        return ResponseEntity.ok(response);
    }

    @DeleteMapping("/{id}")
    @PreAuthorize("hasRole('USER') or hasRole('LAWYER') or hasRole('ADMIN')")
    public ResponseEntity<?> deleteDocument(@PathVariable Long id) {
        // Check if the document belongs to the current user
        Document document = documentService.getDocumentById(id);
        User currentUser = getCurrentUser();
        
        if (!document.getUser().getId().equals(currentUser.getId())) {
            return ResponseEntity
                    .badRequest()
                    .body(new MessageResponse("Error: You don't have permission to delete this document"));
        }
        
        documentService.deleteDocument(id);
        return ResponseEntity.ok(new MessageResponse("Document deleted successfully"));
    }
}