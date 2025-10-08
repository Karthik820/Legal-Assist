package com.legalassist.service;

import com.legalassist.model.ChatMessage;
import com.legalassist.model.ChatSession;
import com.legalassist.model.User;

import java.util.List;

public interface ChatService {
    ChatSession createChatSession(User user, String title);
    ChatSession getChatSessionById(Long id);
    List<ChatSession> getUserChatSessions(User user);
    ChatMessage sendMessage(Long sessionId, User user, String content);
    List<ChatMessage> getChatMessages(Long sessionId);
    void deleteChatSession(Long sessionId);
}