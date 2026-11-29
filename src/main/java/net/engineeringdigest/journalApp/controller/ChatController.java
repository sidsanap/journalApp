package net.engineeringdigest.journalApp.controller;

import net.engineeringdigest.journalApp.entity.ChatMessage;
import net.engineeringdigest.journalApp.entity.User;
import net.engineeringdigest.journalApp.model.ChatRequest;
import net.engineeringdigest.journalApp.repository.ChatMessageRepository;
import net.engineeringdigest.journalApp.repository.UserRepository;
import net.engineeringdigest.journalApp.service.GeminiService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.util.StringUtils;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.Collections;
import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/chat")
@CrossOrigin(origins = {"https://vercel.app", "http://localhost:5173"})
public class ChatController {

    private final GeminiService geminiService;
    private final ChatMessageRepository chatMessageRepository;
    private final UserRepository userRepository;

    public ChatController(GeminiService geminiService,
                          ChatMessageRepository chatMessageRepository,
                          UserRepository userRepository) {
        this.geminiService = geminiService;
        this.chatMessageRepository = chatMessageRepository;
        this.userRepository = userRepository;
    }

    @PostMapping
    public ResponseEntity<?> chat(@RequestBody ChatRequest request, Authentication authentication) {
        if (request == null || !StringUtils.hasText(request.getUserId()) || !StringUtils.hasText(request.getMessage())) {
            return ResponseEntity.badRequest().body(Collections.singletonMap(
                    "error", "Both userId and message are required"
            ));
        }
        User user = userRepository.findByUserName(authentication.getName());
        if (!isRequestedUser(request.getUserId(), user)) {
            return ResponseEntity.status(HttpStatus.FORBIDDEN).body(Collections.singletonMap("error", "Access denied"));
        }
        String reply = geminiService.chat(user.getId().toHexString(), request.getMessage());
        Map<String, String> response = Collections.singletonMap("response", reply);
        return ResponseEntity.ok(response);
    }

    @GetMapping("/{userId}")
    public ResponseEntity<?> getChatHistory(@PathVariable String userId, Authentication authentication) {
        if (!StringUtils.hasText(userId)) {
            return ResponseEntity.badRequest().build();
        }
        User user = userRepository.findByUserName(authentication.getName());
        if (!isRequestedUser(userId, user)) {
            return ResponseEntity.status(HttpStatus.FORBIDDEN).body(Collections.singletonMap("error", "Access denied"));
        }
        List<ChatMessage> history = chatMessageRepository.findByUserIdOrderByCreatedAtAsc(user.getId().toHexString());
        return ResponseEntity.ok(history);
    }

    private boolean isRequestedUser(String requestedUserId, User user) {
        return user != null
                && user.getId() != null
                && (requestedUserId.equals(user.getId().toHexString())
                || requestedUserId.equals(user.getUserName()));
    }
}
