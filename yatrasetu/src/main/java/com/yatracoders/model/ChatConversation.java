package com.yatracoders.model;

import java.util.ArrayList;
import java.util.List;

public class ChatConversation {

    public static final String PUBLIC = "PUBLIC";
    public static final String PRIVATE = "PRIVATE";

    private final String id;
    private final String name;
    private final String subtitle;
    private final String type;

    private final List<ChatMessage> messages =
            new ArrayList<>();

    public ChatConversation(
            String id,
            String name,
            String subtitle,
            String type
    ) {
        this.id = id;
        this.name = name;
        this.subtitle = subtitle;
        this.type = type;
    }

    public String getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public String getSubtitle() {
        return subtitle;
    }

    public String getType() {
        return type;
    }

    public List<ChatMessage> getMessages() {
        return messages;
    }

    public void addMessage(ChatMessage message) {

        if (message != null) {
            messages.add(message);
        }
    }
}