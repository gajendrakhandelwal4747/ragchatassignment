package com.example.ragchatstorageapplication.dto;

import lombok.Getter;
import lombok.Setter;

import java.time.OffsetDateTime;

@Getter
@Setter
public class SessionDto {

    public Long id;
    public String userId;
    public String name;
    public boolean favorite;
    public OffsetDateTime createdAt;
    public OffsetDateTime updatedAt;
}
