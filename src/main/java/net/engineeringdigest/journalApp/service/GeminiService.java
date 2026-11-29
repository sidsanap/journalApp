package net.engineeringdigest.journalApp.service;

import com.fasterxml.jackson.databind.JsonNode;
import net.engineeringdigest.journalApp.entity.ChatMessage;
import net.engineeringdigest.journalApp.repository.ChatMessageRepository;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.HttpEntity;
import org.springframework.http.HttpHeaders;
import org.springframework.http.MediaType;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;
import org.springframework.web.util.UriComponentsBuilder;

import java.net.URI;
import java.util.ArrayList;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

@Service
public class GeminiService {

    private static final String GEMINI_ENDPOINT =
            "https://generativelanguage.googleapis.com/v1beta/models/gemini-2.5-flash:generateContent";
    private static final String SYSTEM_INSTRUCTION =
            "You are a helpful online study tutor. Explain concepts clearly, encourage learning, and guide students step by step.";

    private final ChatMessageRepository chatMessageRepository;
    private final RestTemplate restTemplate;
    private final String apiKey;

    public GeminiService(ChatMessageRepository chatMessageRepository,
                         RestTemplate restTemplate,
                         @Value("${gemini.api.key}") String apiKey) {
        this.chatMessageRepository = chatMessageRepository;
        this.restTemplate = restTemplate;
        this.apiKey = apiKey;
    }

    public String chat(String userId, String message) {
        chatMessageRepository.save(new ChatMessage(userId, "user", message));

        List<Map<String, Object>> contents = new ArrayList<>();
        for (ChatMessage previousMessage : chatMessageRepository.findByUserIdOrderByCreatedAtAsc(userId)) {
            Map<String, Object> part = Collections.<String, Object>singletonMap("text", previousMessage.getMessage());
            Map<String, Object> content = new LinkedHashMap<>();
            content.put("role", previousMessage.getRole());
            content.put("parts", Collections.singletonList(part));
            contents.add(content);
        }

        Map<String, Object> payload = new LinkedHashMap<>();
        payload.put("systemInstruction", Collections.singletonMap(
                "parts",
                Collections.singletonList(Collections.<String, Object>singletonMap("text", SYSTEM_INSTRUCTION))
        ));
        payload.put("contents", contents);

        HttpHeaders headers = new HttpHeaders();
        headers.setContentType(MediaType.APPLICATION_JSON);
        URI endpoint = UriComponentsBuilder.fromHttpUrl(GEMINI_ENDPOINT)
                .queryParam("key", apiKey)
                .build()
                .encode()
                .toUri();

        JsonNode response = restTemplate.postForObject(
                endpoint,
                new HttpEntity<>(payload, headers),
                JsonNode.class
        );
        String reply = extractReply(response);
        chatMessageRepository.save(new ChatMessage(userId, "model", reply));
        return reply;
    }

    private String extractReply(JsonNode response) {
        JsonNode parts = response == null
                ? null
                : response.path("candidates").path(0).path("content").path("parts");
        if (parts == null || !parts.isArray()) {
            throw new IllegalStateException("Gemini API returned no response text");
        }

        StringBuilder reply = new StringBuilder();
        for (JsonNode part : parts) {
            JsonNode text = part.get("text");
            if (text != null && text.isTextual()) {
                reply.append(text.asText());
            }
        }
        if (reply.length() == 0) {
            throw new IllegalStateException("Gemini API returned no response text");
        }
        return reply.toString();
    }
}
