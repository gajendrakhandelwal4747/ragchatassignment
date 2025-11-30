package com.example.ragchatstorageapplication.controller;

import com.example.ragchatstorageapplication.dto.CreateSessionRequest;
import com.example.ragchatstorageapplication.dto.SessionDto;
import com.example.ragchatstorageapplication.entity.ChatSession;
import com.example.ragchatstorageapplication.service.ChatSessionService;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.stream.Collectors;

@RestController
@RequestMapping("/api/sessions")
public class SessionController {
    private final ChatSessionService service;


    public SessionController(ChatSessionService service) {
        this.service = service;
    }


    @PostMapping
    public ResponseEntity<SessionDto> create(@Validated @RequestBody CreateSessionRequest req) {
        ChatSession s = service.createSession(req);
        return ResponseEntity.ok(toDto(s));
    }


    @GetMapping("/user/{userId}")
    public ResponseEntity<List<SessionDto>> listByUser(@PathVariable String userId) {
        return ResponseEntity.ok(service.listByUser(userId).stream().map(this::toDto).collect(Collectors.toList()));
    }


    @PatchMapping("/{id}/rename")
    public ResponseEntity<SessionDto> rename(@PathVariable Long id, @RequestParam String name) {
        return ResponseEntity.ok(toDto(service.rename(id, name)));
    }


    @PatchMapping("/{id}/favorite")
    public ResponseEntity<SessionDto> favorite(@PathVariable Long id, @RequestParam boolean favorite) {
        return ResponseEntity.ok(toDto(service.markFavorite(id, favorite)));
    }


    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id) {
        service.deleteSession(id);
        return ResponseEntity.noContent().build();
    }


    private SessionDto toDto(ChatSession s) {
        SessionDto d = new SessionDto();
        d.id = s.getId();
        d.userId = s.getUserId();
        d.name = s.getName();
        d.favorite = s.isFavorite();
        d.createdAt = s.getCreatedAt();
        d.updatedAt = s.getUpdatedAt();
        return d;
    }
}
