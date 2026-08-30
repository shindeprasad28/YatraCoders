package com.yatracoders.view.organizer;

import java.util.ArrayList;
import java.util.List;
import java.util.UUID;

/**
 * Temporary in-memory chat store.
 *
 * Firebase जोडण्यापूर्वी conversations runtime memory मध्ये
 * ठेवण्यासाठी वापरला जातो.
 *
 * IMPORTANT:
 * कोणतीही conversation application start होताना create होत नाही.
 * Profile मधून Chat केल्यावरच conversation तयार होते.
 */
public final class OrganizerChatStore {

    private OrganizerChatStore() {
    }

    // =========================================================
    // CONVERSATIONS
    // =========================================================

    private static final List<Conversation> conversations =
            new ArrayList<>();

    // =========================================================
    // GET ALL CONVERSATIONS
    // =========================================================

    public static List<Conversation> getConversations() {

        return new ArrayList<>(conversations);
    }

    // =========================================================
    // FIND EXISTING CONVERSATION
    // =========================================================

    public static Conversation findConversation(
            String otherUserName,
            String type
    ) {

        if (otherUserName == null || type == null) {
            return null;
        }

        for (Conversation conversation : conversations) {

            if (
                    conversation
                            .getOtherUserName()
                            .equalsIgnoreCase(otherUserName)
                    &&
                    conversation
                            .getType()
                            .equalsIgnoreCase(type)
            ) {

                return conversation;
            }
        }

        return null;
    }

    // =========================================================
    // GET OR CREATE
    // =========================================================

    public static Conversation getOrCreateConversation(
            String otherUserName,
            String type,
            String subtitle
    ) {

        Conversation existing =
                findConversation(
                        otherUserName,
                        type
                );

        if (existing != null) {

            return existing;
        }

        Conversation conversation =
                new Conversation(
                        UUID.randomUUID().toString(),
                        otherUserName,
                        type,
                        subtitle
                );

        conversations.add(conversation);

        return conversation;
    }

    // =========================================================
    // ADD MESSAGE
    // =========================================================

    public static void addMessage(
            String conversationId,
            String sender,
            String text,
            boolean mine
    ) {

        if (
                conversationId == null ||
                text == null ||
                text.trim().isEmpty()
        ) {

            return;
        }

        Conversation conversation =
                findById(conversationId);

        if (conversation == null) {
            return;
        }

        conversation.getMessages().add(
                new Message(
                        sender,
                        text.trim(),
                        mine
                )
        );

        if (!mine) {

            conversation.unreadCount++;
        }
    }

    // =========================================================
    // FIND BY ID
    // =========================================================

    private static Conversation findById(
            String id
    ) {

        for (Conversation conversation : conversations) {

            if (
                    conversation
                            .getId()
                            .equals(id)
            ) {

                return conversation;
            }
        }

        return null;
    }

    // =========================================================
    // MARK READ
    // =========================================================

    public static void markRead(
            String conversationId
    ) {

        Conversation conversation =
                findById(conversationId);

        if (conversation != null) {

            conversation.unreadCount = 0;
        }
    }

    // =========================================================
    // CONVERSATION
    // =========================================================

    public static class Conversation {

        private final String id;

        private final String otherUserName;

        private final String type;

        private final String subtitle;

        private final List<Message> messages =
                new ArrayList<>();

        private int unreadCount = 0;

        public Conversation(
                String id,
                String otherUserName,
                String type,
                String subtitle
        ) {

            this.id = id;

            this.otherUserName =
                    otherUserName == null
                            ? "User"
                            : otherUserName;

            this.type =
                    type == null
                            ? "USER"
                            : type;

            this.subtitle =
                    subtitle == null
                            ? ""
                            : subtitle;
        }

        public String getId() {
            return id;
        }

        public String getOtherUserName() {
            return otherUserName;
        }

        public String getType() {
            return type;
        }

        public String getSubtitle() {
            return subtitle;
        }

        public List<Message> getMessages() {
            return messages;
        }

        public int getUnreadCount() {
            return unreadCount;
        }
    }

    // =========================================================
    // MESSAGE
    // =========================================================

    public static class Message {

        private final String sender;

        private final String text;

        private final boolean mine;

        public Message(
                String sender,
                String text,
                boolean mine
        ) {

            this.sender = sender;
            this.text = text;
            this.mine = mine;
        }

        public String getSender() {
            return sender;
        }

        public String getText() {
            return text;
        }

        public boolean isMine() {
            return mine;
        }
    }
}