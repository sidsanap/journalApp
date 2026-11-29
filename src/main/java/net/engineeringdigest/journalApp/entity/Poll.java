package net.engineeringdigest.journalApp.entity;

import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;

import java.time.LocalDateTime;
import java.util.List;

@Document(collection = "polls")
public class Poll {

    @Id
    private String id;
    private String question;
    private List<Option> options;

    private LocalDateTime createdAt;
    private LocalDateTime updatedAt;

    // Constructors, getters, setters...

    public Poll() {}

    public Poll(String question, List<Option> options) {
        this.question = question;
        this.options = options;
    }

    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public String getQuestion() {
        return question;
    }

    public void setQuestion(String question) {
        this.question = question;
    }

    public List<Option> getOptions() {
        return options;
    }

    public void setOptions(List<Option> options) {
        this.options = options;
    }
}
