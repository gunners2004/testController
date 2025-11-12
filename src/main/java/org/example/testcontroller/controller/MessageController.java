package org.example.testcontroller.controller;

import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;
import java.util.List;

@RestController
@RequestMapping("/api/messages")
public class MessageController {
    private final List<Message> messages = new ArrayList<>();
    @GetMapping
    public List<Message> getAllMessages() {
        return messages;
    }
    @PostMapping
    public Message addMessage(@RequestBody Message message) {
        messages.add(message);
        return message;
    }
}
