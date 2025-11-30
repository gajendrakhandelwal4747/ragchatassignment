package com.example.ragchatstorageapplication.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class CreateMessageRequest {
    @NotNull
    public Long sessionId;


    @NotBlank
    public String sender;


    @NotBlank
    public String content;


    public String contextJson;
}
