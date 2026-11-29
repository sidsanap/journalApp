package net.engineeringdigest.journalApp.service;

import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;
import net.engineeringdigest.journalApp.entity.ChatMessage;
import net.engineeringdigest.journalApp.repository.ChatMessageRepository;
import org.junit.jupiter.api.Test;
import org.mockito.ArgumentCaptor;
import org.springframework.http.HttpEntity;
import org.springframework.web.client.RestTemplate;

import java.net.URI;
import java.util.Arrays;
import java.util.List;
import java.util.Map;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.ArgumentMatchers.eq;
import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.times;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

class GeminiServiceTests {

    @Test
    @SuppressWarnings("unchecked")
    void storesBothMessagesAndSendsConversationToGemini() throws Exception {
        ChatMessageRepository repository = mock(ChatMessageRepository.class);
        RestTemplate restTemplate = mock(RestTemplate.class);
        ChatMessage previousMessage = new ChatMessage("user-1", "user", "Earlier question");
        ChatMessage currentMessage = new ChatMessage("user-1", "user", "Follow-up question");
        when(repository.findByUserIdOrderByCreatedAtAsc("user-1"))
                .thenReturn(Arrays.asList(previousMessage, currentMessage));
        JsonNode geminiResponse = new ObjectMapper().readTree(
                "{\"candidates\":[{\"content\":{\"parts\":[{\"text\":\"Helpful answer\"}]}}]}"
        );
        when(restTemplate.postForObject(any(URI.class), any(HttpEntity.class), eq(JsonNode.class)))
                .thenReturn(geminiResponse);

        GeminiService service = new GeminiService(repository, restTemplate, "test-key");
        String reply = service.chat("user-1", "Follow-up question");

        assertEquals("Helpful answer", reply);

        ArgumentCaptor<ChatMessage> savedMessages = ArgumentCaptor.forClass(ChatMessage.class);
        verify(repository, times(2)).save(savedMessages.capture());
        List<ChatMessage> saved = savedMessages.getAllValues();
        assertEquals("user", saved.get(0).getRole());
        assertEquals("Follow-up question", saved.get(0).getMessage());
        assertEquals("model", saved.get(1).getRole());
        assertEquals("Helpful answer", saved.get(1).getMessage());

        ArgumentCaptor<HttpEntity> request = ArgumentCaptor.forClass(HttpEntity.class);
        verify(restTemplate).postForObject(any(URI.class), request.capture(), eq(JsonNode.class));
        Map<String, Object> payload = (Map<String, Object>) request.getValue().getBody();
        List<Map<String, Object>> contents = (List<Map<String, Object>>) payload.get("contents");
        assertEquals(2, contents.size());
        assertEquals("user", contents.get(0).get("role"));
        assertEquals("Follow-up question", ((Map<String, String>)
                ((List<?>) contents.get(1).get("parts")).get(0)).get("text"));
        assertTrue(payload.containsKey("systemInstruction"));
    }
}
