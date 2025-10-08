package com.legalassist.model;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;

@Entity
@Table(name = "chat_messages")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class ChatMessage {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    
    @ManyToOne
    @JoinColumn(name = "user_id")
    private User user;
    
    @Column(columnDefinition = "TEXT")
    private String content;
    
    private boolean isUserMessage;
    
    private LocalDateTime timestamp;
    
    @ManyToOne
    @JoinColumn(name = "chat_session_id")
    private ChatSession chatSession;
    
    // Constructor for creating new messages
    public ChatMessage(User user, String content, boolean isUserMessage, ChatSession chatSession) {
        this.user = user;
        this.content = content;
        this.isUserMessage = isUserMessage;
        this.timestamp = LocalDateTime.now();
        this.chatSession = chatSession;
    }
}