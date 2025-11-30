package com.example.ragchatstorageapplication.dto;

import jakarta.validation.constraints.NotBlank;
import lombok.Getter;
import lombok.Setter;
import org.springframework.data.web.config.EnableSpringDataWebSupport;

@Getter
@Setter
public class CreateSessionRequest {
    @NotBlank
    public String userId;
    public String name;
}
