package net.engineeringdigest.journalApp.utilis;
import net.engineeringdigest.journalApp.entity.Poll;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.stereotype.Service;

import java.util.HashMap;
import java.util.Map;

@Service
public class PollEventProducer {

    private final KafkaTemplate<String, Object> kafkaTemplate;

    public PollEventProducer(KafkaTemplate<String, Object> kafkaTemplate) {
        this.kafkaTemplate = kafkaTemplate;
    }

    public void sendPollCreated(Poll poll) {
        Map<String, Object> message = new HashMap<>();
        message.put("type", "POLL_CREATED");
        message.put("id", poll.getId());
        message.put("title", poll.getQuestion());
        message.put("description", poll.getOptions());

        kafkaTemplate.send("poll-created", message);
    }
}

