package com.example.ragchatstorageapplication;

import com.example.ragchatstorageapplication.dto.CreateSessionRequest;
import com.example.ragchatstorageapplication.service.ChatSessionService;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;

@SpringBootTest
class RagchatstorageapplicationApplicationTests {

    @Autowired
    ChatSessionService service;


    @Test
    public void createSession() {
        CreateSessionRequest r = new CreateSessionRequest();
        r.userId = "testuser";
        r.name = "my chat";
        var s = service.createSession(r);
        assertNotNull(s.getId());
        assertEquals("testuser", s.getUserId());
    }

}
