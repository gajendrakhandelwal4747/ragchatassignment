package com.example.ragchatstorageapplication.service;

import com.example.ragchatstorageapplication.dto.CreateMessageRequest;
import com.example.ragchatstorageapplication.entity.ChatMessage;
import com.example.ragchatstorageapplication.entity.ChatSession;
import com.example.ragchatstorageapplication.repository.ChatMessageRepository;
import com.example.ragchatstorageapplication.repository.ChatSessionRepository;
import jakarta.transaction.Transactional;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.stereotype.Service;

import java.time.OffsetDateTime;

@Service
public class ChatMessageService {

    private final ChatMessageRepository messageRepository;
    private final ChatSessionRepository sessionRepository;


    public ChatMessageService(ChatMessageRepository messageRepository, ChatSessionRepository sessionRepository) {
        this.messageRepository = messageRepository;
        this.sessionRepository = sessionRepository;
    }


    @Transactional
    public ChatMessage addMessage(CreateMessageRequest req) {
        ChatSession session = sessionRepository.findById(req.sessionId)
                .orElseThrow(() -> new RuntimeException("Session not found"));


        ChatMessage msg = new ChatMessage();
        msg.setSession(session);
        msg.setSender(req.sender);
        msg.setContent(req.content);
        msg.setContextJson(req.contextJson);
        msg.setCreatedAt(OffsetDateTime.now());
        ChatMessage saved = messageRepository.save(msg);
        session.getMessages().add(saved);
        session.setUpdatedAt(OffsetDateTime.now());
        sessionRepository.save(session);
        return saved;
    }


    public Page<ChatMessage> listMessages(Long sessionId, int page, int size) {
        ChatSession session = sessionRepository.findById(sessionId)
                .orElseThrow(() -> new RuntimeException("Session not found"));
        return messageRepository.findBySessionOrderByCreatedAtAsc(session, PageRequest.of(page, size));
    }
}
