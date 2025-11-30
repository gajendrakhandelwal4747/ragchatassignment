package com.example.ragchatstorageapplication.service;

import com.example.ragchatstorageapplication.dto.CreateSessionRequest;
import com.example.ragchatstorageapplication.entity.ChatSession;
import com.example.ragchatstorageapplication.repository.ChatSessionRepository;
import jakarta.transaction.Transactional;
import org.springframework.stereotype.Service;

import java.time.OffsetDateTime;
import java.util.List;
import java.util.Optional;

@Service
public class ChatSessionService {

    private final ChatSessionRepository repository;


    public ChatSessionService(ChatSessionRepository repository) {
        this.repository = repository;
    }


    @Transactional
    public ChatSession createSession(CreateSessionRequest req) {
        ChatSession s = new ChatSession();
        s.setUserId(req.userId);
        s.setName(req.name == null || req.name.isBlank() ? "New chat" : req.name);
        s.setCreatedAt(OffsetDateTime.now());
        s.setUpdatedAt(OffsetDateTime.now());
        return repository.save(s);
    }


    public Optional<ChatSession> findById(Long id) {
        return repository.findById(id);
    }


    public List<ChatSession> listByUser(String userId) {
        return repository.findByUserIdOrderByUpdatedAtDesc(userId);
    }


    @Transactional
    public ChatSession rename(Long id, String name) {
        ChatSession s = repository.findById(id).orElseThrow(() -> new RuntimeException("Session not found"));
        s.setName(name);
        s.setUpdatedAt(OffsetDateTime.now());
        return repository.save(s);
    }


    @Transactional
    public ChatSession markFavorite(Long id, boolean favorite) {
        ChatSession s = repository.findById(id).orElseThrow(() -> new RuntimeException("Session not found"));
        s.setFavorite(favorite);
        s.setUpdatedAt(OffsetDateTime.now());
        return repository.save(s);
    }


    @Transactional
    public void deleteSession(Long id) {
        repository.deleteById(id);
    }
}
