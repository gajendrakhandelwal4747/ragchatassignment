package com.example.ragchatstorageapplication.controller;

import com.example.ragchatstorageapplication.dto.CreateMessageRequest;
import com.example.ragchatstorageapplication.dto.MessageDto;
import com.example.ragchatstorageapplication.entity.ChatMessage;
import com.example.ragchatstorageapplication.service.ChatMessageService;
import org.springframework.data.domain.Page;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.stream.Collectors;

@RestController
@RequestMapping("/api/messages")
public class MessageController {
    private final ChatMessageService service;


    public MessageController(ChatMessageService service) {
        this.service = service;
    }


    @PostMapping
    public ResponseEntity<MessageDto> add(@Validated @RequestBody CreateMessageRequest req) {
        ChatMessage m = service.addMessage(req);
        return ResponseEntity.ok(toDto(m));
    }


    @GetMapping("/session/{sessionId}")
    public ResponseEntity<List<MessageDto>> list(@PathVariable Long sessionId,
                                                 @RequestParam(defaultValue = "0") int page,
                                                 @RequestParam(defaultValue = "50") int size) {
        Page<ChatMessage> p = service.listMessages(sessionId, page, size);
        List<MessageDto> list = p.stream().map(this::toDto).collect(Collectors.toList());
        return ResponseEntity.ok(list);
    }


    private MessageDto toDto(ChatMessage m) {
        MessageDto d = new MessageDto();
        d.id = m.getId();
        d.sessionId = m.getSession().getId();
        d.sender = m.getSender();
        d.content = m.getContent();
        d.contextJson = m.getContextJson();
        d.createdAt = m.getCreatedAt();
        return d;
    }
}
