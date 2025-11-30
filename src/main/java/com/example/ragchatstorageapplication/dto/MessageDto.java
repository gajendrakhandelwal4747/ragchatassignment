package com.example.ragchatstorageapplication.dto;

import lombok.Getter;
import lombok.Setter;

import java.time.OffsetDateTime;

@Getter
@Setter
public class MessageDto {
    public Long id;
    public Long sessionId;
    public String sender;
    public String content;
    public String contextJson;
    public OffsetDateTime createdAt;
}
