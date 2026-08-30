package com.yatracoders.model;

public class ChatMessage {

    private final String sender;
    private final String message;
    private final boolean mine;

    public ChatMessage(
            String sender,
            String message,
            boolean mine
    ) {
        this.sender = sender;
        this.message = message;
        this.mine = mine;
    }

    public String getSender() {
        return sender;
    }

    public String getMessage() {
        return message;
    }

    public boolean isMine() {
        return mine;
    }
}