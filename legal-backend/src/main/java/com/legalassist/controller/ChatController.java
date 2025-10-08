package com.legalassist.controller;

import com.legalassist.model.ChatMessage;
import com.legalassist.model.ChatSession;
import com.legalassist.model.User;
import com.legalassist.payload.request.ChatMessageRequest;
import com.legalassist.payload.request.ChatSessionRequest;
import com.legalassist.repository.UserRepository;
import com.legalassist.security.services.UserDetailsImpl;
import com.legalassist.service.ChatService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@CrossOrigin(origins = "*", maxAge = 3600)
@RestController
@RequestMapping("/api/chat")
public class ChatController {

    @Autowired
    private ChatService chatService;
    
    @Autowired
    private UserRepository userRepository;
    
    // Create a new chat session
    @PostMapping("/sessions")
    @PreAuthorize("hasRole('USER') or hasRole('LAWYER') or hasRole('ADMIN')")
    public ResponseEntity<?> createChatSession(@RequestBody ChatSessionRequest sessionRequest) {
        User user = getCurrentUser();
        ChatSession session = chatService.createChatSession(user, sessionRequest.getTitle());
        return ResponseEntity.ok(session);
    }
    
    // Get all chat sessions for current user
    @GetMapping("/sessions")
    @PreAuthorize("hasRole('USER') or hasRole('LAWYER') or hasRole('ADMIN')")
    public ResponseEntity<?> getUserChatSessions() {
        User user = getCurrentUser();
        List<ChatSession> sessions = chatService.getUserChatSessions(user);
        return ResponseEntity.ok(sessions);
    }
    
    // Get a specific chat session
    @GetMapping("/sessions/{sessionId}")
    @PreAuthorize("hasRole('USER') or hasRole('LAWYER') or hasRole('ADMIN')")
    public ResponseEntity<?> getChatSession(@PathVariable Long sessionId) {
        ChatSession session = chatService.getChatSessionById(sessionId);
        return ResponseEntity.ok(session);
    }
    
    // Delete a chat session
    @DeleteMapping("/sessions/{sessionId}")
    @PreAuthorize("hasRole('USER') or hasRole('LAWYER') or hasRole('ADMIN')")
    public ResponseEntity<?> deleteChatSession(@PathVariable Long sessionId) {
        chatService.deleteChatSession(sessionId);
        return ResponseEntity.ok().build();
    }
    
    // Get messages for a chat session
    @GetMapping("/sessions/{sessionId}/messages")
    @PreAuthorize("hasRole('USER') or hasRole('LAWYER') or hasRole('ADMIN')")
    public ResponseEntity<?> getChatMessages(@PathVariable Long sessionId) {
        List<ChatMessage> messages = chatService.getChatMessages(sessionId);
        return ResponseEntity.ok(messages);
    }
    
    // Send a message in a chat session
    @PostMapping("/sessions/{sessionId}/messages")
    @PreAuthorize("hasRole('USER') or hasRole('LAWYER') or hasRole('ADMIN')")
    public ResponseEntity<?> sendMessage(
            @PathVariable Long sessionId,
            @RequestBody ChatMessageRequest messageRequest) {
        User user = getCurrentUser();
        ChatMessage aiResponse = chatService.sendMessage(sessionId, user, messageRequest.getContent());
        return ResponseEntity.ok(aiResponse);
    }
    
    // Helper method to get current authenticated user
    private User getCurrentUser() {
        Authentication authentication = SecurityContextHolder.getContext().getAuthentication();
        UserDetailsImpl userDetails = (UserDetailsImpl) authentication.getPrincipal();
        return userRepository.findById(userDetails.getId())
                .orElseThrow(() -> new RuntimeException("User not found"));
    }
}