package net.engineeringdigest.journalApp.model;

public class ChatRequest {

    private String userId;
    private String message;

    public ChatRequest() {
    }

    public String getUserId() {
        return userId;
    }

    public void setUserId(String userId) {
        this.userId = userId;
    }

    public String getMessage() {
        return message;
    }

    public void setMessage(String message) {
        this.message = message;
    }
}
