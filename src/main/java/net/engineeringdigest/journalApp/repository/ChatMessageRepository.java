package net.engineeringdigest.journalApp.repository;

import net.engineeringdigest.journalApp.entity.ChatMessage;
import org.springframework.data.mongodb.repository.MongoRepository;

import java.util.List;

public interface ChatMessageRepository extends MongoRepository<ChatMessage, String> {

    List<ChatMessage> findByUserIdOrderByCreatedAtAsc(String userId);
}
