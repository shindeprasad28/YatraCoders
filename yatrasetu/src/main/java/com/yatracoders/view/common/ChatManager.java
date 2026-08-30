package com.yatracoders.view.common;

import com.yatracoders.model.ChatConversation;
import com.yatracoders.model.ChatMessage;

import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

public class ChatManager {

    private static final ChatManager INSTANCE =
            new ChatManager();

    private final Map<String, ChatConversation>
            conversations =
            new LinkedHashMap<>();

    /*
     * कोणत्या traveler ला Public Chat access आहे.
     *
     * आता demo साठी travelerId म्हणून
     * "current_traveler" वापरले आहे.
     *
     * पुढे Login झालेल्या actual user ID ने replace कर.
     */
    private final List<String> publicChatMembers =
            new ArrayList<>();

    private ChatManager() {
    }

    public static ChatManager getInstance() {
        return INSTANCE;
    }

    // =========================================================
    // PRIVATE CHAT CREATE / FIND
    // =========================================================

    public synchronized ChatConversation
    getOrCreatePrivateChat(
            String profileId,
            String name,
            String type,
            String category
    ) {

        String safeProfileId =
                safe(profileId, "unknown");

        String conversationId =
                "PRIVATE_" + safeProfileId;

        if (conversations.containsKey(
                conversationId
        )) {

            return conversations.get(
                    conversationId
            );
        }

        String subtitle =
                safe(type, "Profile")
                        + " • "
                        + safe(category, "Private conversation");

        ChatConversation conversation =
                new ChatConversation(
                        conversationId,
                        safe(name, "Profile"),
                        subtitle,
                        ChatConversation.PRIVATE
                );

        conversation.addMessage(
                new ChatMessage(
                        safe(name, "Profile"),
                        "Hello! How can I help you?",
                        false
                )
        );

        conversations.put(
                conversationId,
                conversation
        );

        return conversation;
    }

    // =========================================================
    // GET TRAVELER PRIVATE CONVERSATIONS
    // =========================================================

    public List<ChatConversation>
    getPrivateConversations() {

        List<ChatConversation> result =
                new ArrayList<>();

        for (ChatConversation conversation
                : conversations.values()) {

            if (ChatConversation.PRIVATE.equals(
                    conversation.getType()
            )) {

                result.add(conversation);
            }
        }

        return result;
    }

    // =========================================================
    // GET CONVERSATION
    // =========================================================

    public ChatConversation getConversation(
            String conversationId
    ) {

        return conversations.get(
                conversationId
        );
    }

    // =========================================================
    // SEND MESSAGE
    // =========================================================

    public void sendMessage(
            String conversationId,
            String sender,
            String message,
            boolean mine
    ) {

        ChatConversation conversation =
                conversations.get(
                        conversationId
                );

        if (conversation == null) {
            return;
        }

        conversation.addMessage(
                new ChatMessage(
                        safe(sender, "You"),
                        safe(message, ""),
                        mine
                )
        );
    }

    // =========================================================
    // ADMIN → ADD TRAVELER TO PUBLIC CHAT
    // =========================================================

    public synchronized void addTravelerToPublicChat(
            String travelerId
    ) {

        String safeTravelerId =
                safe(travelerId, "");

        if (safeTravelerId.isEmpty()) {
            return;
        }

        if (!publicChatMembers.contains(
                safeTravelerId
        )) {

            publicChatMembers.add(
                    safeTravelerId
            );
        }

        createPublicConversationIfNeeded();
    }

    // =========================================================
    // ADMIN → REMOVE TRAVELER
    // =========================================================

    public synchronized void removeTravelerFromPublicChat(
            String travelerId
    ) {

        publicChatMembers.remove(
                travelerId
        );
    }

    // =========================================================
    // CHECK ACCESS
    // =========================================================

    public boolean canAccessPublicChat(
            String travelerId
    ) {

        return publicChatMembers.contains(
                travelerId
        );
    }

    // =========================================================
    // PUBLIC CHAT
    // =========================================================

    public ChatConversation getPublicConversation() {

        return conversations.get(
                "PUBLIC_TRAVELERS"
        );
    }

    private void createPublicConversationIfNeeded() {

        if (conversations.containsKey(
                "PUBLIC_TRAVELERS"
        )) {

            return;
        }

        ChatConversation conversation =
                new ChatConversation(
                        "PUBLIC_TRAVELERS",
                        "🌐 Public Travelers",
                        "Traveler community discussion",
                        ChatConversation.PUBLIC
                );

        conversation.addMessage(
                new ChatMessage(
                        "YatraSetu",
                        "Welcome to the Public Travelers community!",
                        false
                )
        );

        conversations.put(
                "PUBLIC_TRAVELERS",
                conversation
        );
    }

    // =========================================================
    // SAFE
    // =========================================================

    private String safe(
            String value,
            String defaultValue
    ) {

        if (value == null
                || value.trim().isEmpty()) {

            return defaultValue;
        }

        return value.trim();
    }
}