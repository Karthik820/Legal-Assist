package com.legalassist.service.impl;

import com.legalassist.model.ChatMessage;
import com.legalassist.model.ChatSession;
import com.legalassist.model.User;
import com.legalassist.repository.ChatMessageRepository;
import com.legalassist.repository.ChatSessionRepository;
import com.legalassist.service.ChatService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
public class ChatServiceImpl implements ChatService {

    @Autowired
    private ChatSessionRepository chatSessionRepository;

    @Autowired
    private ChatMessageRepository chatMessageRepository;

    @Override
    @Transactional
    public ChatSession createChatSession(User user, String title) {
        ChatSession session = new ChatSession(user, title);
        return chatSessionRepository.save(session);
    }

    @Override
    public ChatSession getChatSessionById(Long id) {
        return chatSessionRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Chat session not found"));
    }

    @Override
    public List<ChatSession> getUserChatSessions(User user) {
        return chatSessionRepository.findByUserOrderByUpdatedAtDesc(user);
    }

    @Override
    @Transactional
    public ChatMessage sendMessage(Long sessionId, User user, String content) {
        ChatSession session = getChatSessionById(sessionId);
        
        // Save user message
        ChatMessage userMessage = new ChatMessage(user, content, true, session);
        chatMessageRepository.save(userMessage);
        
        // Generate AI response
        String aiResponse = generateAIResponse(content);
        
        // Save AI response
        ChatMessage aiMessage = new ChatMessage(user, aiResponse, false, session);
        return chatMessageRepository.save(aiMessage);
    }

    @Override
    public List<ChatMessage> getChatMessages(Long sessionId) {
        ChatSession session = getChatSessionById(sessionId);
        return chatMessageRepository.findByChatSessionOrderByTimestampAsc(session);
    }

    @Override
    @Transactional
    public void deleteChatSession(Long sessionId) {
        chatSessionRepository.deleteById(sessionId);
    }
    
    // Temporary method to generate AI responses
    // In a real implementation, this would call an external AI service like GPT API
    private String generateAIResponse(String userMessage) {
        // Simple rule-based responses for demonstration
        userMessage = userMessage.toLowerCase();
        
        if (userMessage.contains("hello") || userMessage.contains("hi")) {
            return "Hello! How can I assist you with legal matters today?";
        } else if (userMessage.contains("divorce") || userMessage.contains("separation")) {
            return "Divorce proceedings can be complex. In most jurisdictions, you'll need to file a petition for divorce, " +
                   "address property division, and potentially deal with child custody matters. Would you like more specific information?";
        } else if (userMessage.contains("tenant") || userMessage.contains("landlord") || userMessage.contains("rent")) {
            return "Landlord-tenant laws vary by location, but generally cover lease agreements, security deposits, " +
                   "maintenance responsibilities, eviction procedures, and tenant rights. What specific aspect are you concerned about?";
        } else if (userMessage.contains("will") || userMessage.contains("testament") || userMessage.contains("inheritance")) {
            return "Estate planning is important to ensure your assets are distributed according to your wishes. " +
                   "A basic will should include beneficiaries, an executor, guardians for minor children, and specific bequests. " +
                   "Would you like information on how to create a legally valid will in your jurisdiction?";
        } else if (userMessage.contains("contract") || userMessage.contains("agreement")) {
            return "Contracts require offer, acceptance, consideration, legal purpose, and capable parties to be valid. " +
                   "It's important to clearly define terms, obligations, payment details, and dispute resolution procedures. " +
                   "Would you like guidance on a specific type of contract?";
        } else {
            return "Thank you for your question. To provide accurate legal information, I'd need more specific details about your situation. " +
                   "Please note that this is general information and not legal advice. For advice tailored to your circumstances, " +
                   "consulting with a qualified attorney is recommended.";
        }
    }
}