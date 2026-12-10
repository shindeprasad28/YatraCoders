package com.yatracoders.dao;

import com.google.api.core.ApiFuture;
import com.google.cloud.firestore.DocumentReference;
import com.google.cloud.firestore.DocumentSnapshot;
import com.google.cloud.firestore.EventListener;
import com.google.cloud.firestore.Firestore;
import com.google.cloud.firestore.ListenerRegistration;
import com.google.cloud.firestore.QuerySnapshot;
import com.yatracoders.config.FirebaseConfig;
import com.yatracoders.model.ChatConversation;
import com.yatracoders.model.ChatMessage;
import com.yatracoders.model.Trip;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Comparator;
import java.util.HashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;

public class RealtimeChatDao {
    private static final String COLLECTION = "chatConversations";
    private final Firestore db;

    public RealtimeChatDao() { db = FirebaseConfig.getFirebaseStore(); }

    public ChatConversation getOrCreateTravelerOrganizerChat(String travelerUid, String travelerName,
                                                              String organizerUid, String organizerName) {
        if (blank(travelerUid) || blank(organizerUid)) return null;
        String id = buildConversationId(travelerUid, organizerUid);
        DocumentReference ref = db.collection(COLLECTION).document(id);
        try {
            DocumentSnapshot existing = ref.get().get();
            if (existing.exists()) return toConversation(existing);
            long now = System.currentTimeMillis();
            Map<String,Object> data = new HashMap<>();
            data.put("conversationId", id);
            data.put("travelerUid", travelerUid.trim());
            data.put("travelerName", safe(travelerName, "Traveler"));
            data.put("organizerUid", organizerUid.trim());
            data.put("organizerName", safe(organizerName, "Organizer"));
            data.put("participantIds", Arrays.asList(travelerUid.trim(), organizerUid.trim()));
            data.put("type", ChatConversation.PRIVATE);
            data.put("privateGroup", false);
            data.put("lastMessage", "");
            data.put("lastMessageAt", 0L);
            data.put("createdAt", now);
            ref.set(data).get();
            return toConversation(ref.get().get());
        } catch (Exception e) { e.printStackTrace(); return null; }
    }

    public static String buildConversationId(String travelerUid, String organizerUid) {
        return "DIRECT_" + travelerUid.trim() + "_" + organizerUid.trim();
    }

    // =========================================================
    // PARTNER PRIVATE CHAT WITH ORGANIZER / BRAND
    // =========================================================

    /**
     * Creates or opens one deterministic private conversation between a Partner
     * and an Organizer or Brand. The same two UIDs always resolve to the same
     * Firestore document, so duplicate conversations are not created.
     *
     * targetType must be "Organizer" or "Brand".
     */
    public ChatConversation getOrCreatePartnerPrivateChat(
            String partnerUid,
            String partnerName,
            String targetUid,
            String targetName,
            String targetType) {

        if (blank(partnerUid) || blank(targetUid)) return null;

        String partner = partnerUid.trim();
        String target = targetUid.trim();
        String type = safe(targetType, "Profile");

        // Sort the UIDs so the conversation ID is identical from either side.
        String first = partner.compareTo(target) <= 0 ? partner : target;
        String second = partner.compareTo(target) <= 0 ? target : partner;
        String id = "PRIVATE_" + first + "_" + second;

        DocumentReference ref = db.collection(COLLECTION).document(id);

        try {
            DocumentSnapshot existing = ref.get().get();
            if (existing.exists()) {
                // Repair metadata for conversations created by an older version.
                Map<String, Object> repair = new HashMap<>();
                repair.put("partnerUid", partner);
                repair.put("partnerName", safe(partnerName, "Partner"));
                repair.put("targetUid", target);
                repair.put("targetName", safe(targetName, type));
                repair.put("targetType", type);

                // Always repair the visible conversation profile metadata.
                // Older documents could incorrectly show the Partner name as
                // the chat title. The target profile is the chat title.
                repair.put("name", safe(targetName, type));
                repair.put("subtitle", type + " • Private conversation");
                repair.put("participantIds", Arrays.asList(partner, target));
                ref.update(repair).get();
                return toConversation(ref.get().get());
            }

            long now = System.currentTimeMillis();
            Map<String, Object> data = new HashMap<>();
            data.put("conversationId", id);
            data.put("name", safe(targetName, type));
            data.put("subtitle", type + " • Private conversation");
            data.put("type", ChatConversation.PRIVATE);
            data.put("privateGroup", false);
            data.put("partnerUid", partner);
            data.put("partnerName", safe(partnerName, "Partner"));
            data.put("targetUid", target);
            data.put("targetName", safe(targetName, type));
            data.put("targetType", type);

            // Existing Organizer chat code expects non-organizer counterpart
            // information in travelerUid/travelerName. For Partner↔Organizer,
            // retain that compatibility while participantIds remains authoritative.
            if ("Organizer".equalsIgnoreCase(type)) {
                data.put("organizerUid", target);
                data.put("organizerName", safe(targetName, "Organizer"));
                data.put("travelerUid", partner);
                data.put("travelerName", safe(partnerName, "Partner"));
            }

            data.put("participantIds", Arrays.asList(partner, target));
            data.put("lastMessage", "");
            data.put("lastMessageAt", 0L);
            data.put("lastMessageSenderUid", "");
            data.put("createdAt", now);

            ref.set(data).get();
            return toConversation(ref.get().get());

        } catch (Exception e) {
            e.printStackTrace();
            return null;
        }
    }

    /**
     * Generic private chat used by Brand, Partner and other business roles.
     * Uses the same chatConversations collection and deterministic PRIVATE_<uid>_<uid>
     * document ID already used by the existing application.
     */
    public ChatConversation getOrCreatePrivateChat(
            String selfUid, String selfName, String selfType,
            String otherUid, String otherName, String otherType) {

        if (blank(selfUid) || blank(otherUid)) return null;

        String first = selfUid.trim().compareTo(otherUid.trim()) <= 0
                ? selfUid.trim() : otherUid.trim();
        String second = selfUid.trim().compareTo(otherUid.trim()) <= 0
                ? otherUid.trim() : selfUid.trim();
        String id = "PRIVATE_" + first + "_" + second;

        DocumentReference ref = db.collection(COLLECTION).document(id);

        try {
            DocumentSnapshot existing = ref.get().get();
            long now = System.currentTimeMillis();

            Map<String, Object> data = new HashMap<>();
            data.put("conversationId", id);
            data.put("name", safe(otherName, safe(otherType, "Conversation")));
            data.put("subtitle", safe(otherType, "Profile") + " • Private conversation");
            data.put("type", ChatConversation.PRIVATE);
            data.put("privateGroup", false);
            data.put("selfUid", selfUid.trim());
            data.put("selfName", safe(selfName, "User"));
            data.put("selfType", safe(selfType, "User"));
            data.put("otherUid", otherUid.trim());
            data.put("otherName", safe(otherName, "User"));
            data.put("otherType", safe(otherType, "User"));
            data.put("participantIds", Arrays.asList(selfUid.trim(), otherUid.trim()));
            addRoleMetadata(data, selfUid, selfName, selfType, otherUid, otherName, otherType);

            if (!existing.exists()) {
                data.put("lastMessage", "");
                data.put("lastMessageAt", 0L);
                data.put("lastMessageSenderUid", "");
                data.put("createdAt", now);
                ref.set(data).get();
            } else {
                // Repair only profile metadata; never overwrite messages/timestamps.
                Map<String, Object> repair = new HashMap<>();
                repair.put("name", safe(otherName, safe(otherType, "Conversation")));
                repair.put("subtitle", safe(otherType, "Profile") + " • Private conversation");
                repair.put("type", ChatConversation.PRIVATE);
                repair.put("privateGroup", false);
                repair.put("selfUid", selfUid.trim());
                repair.put("selfName", safe(selfName, "User"));
                repair.put("selfType", safe(selfType, "User"));
                repair.put("otherUid", otherUid.trim());
                repair.put("otherName", safe(otherName, "User"));
                repair.put("otherType", safe(otherType, "User"));
                repair.put("participantIds", Arrays.asList(selfUid.trim(), otherUid.trim()));
                addRoleMetadata(repair, selfUid, selfName, selfType, otherUid, otherName, otherType);
                ref.update(repair).get();
            }

            return toConversation(ref.get().get());
        } catch (Exception e) {
            e.printStackTrace();
            return null;
        }
    }

    public static String buildPartnerPrivateConversationId(String partnerUid, String targetUid) {
        if (partnerUid == null || targetUid == null) return null;
        String first = partnerUid.trim().compareTo(targetUid.trim()) <= 0
                ? partnerUid.trim() : targetUid.trim();
        String second = partnerUid.trim().compareTo(targetUid.trim()) <= 0
                ? targetUid.trim() : partnerUid.trim();
        return "PRIVATE_" + first + "_" + second;
    }

    // =========================================================
    // AUTOMATIC PRIVATE TRIP GROUP
    // =========================================================
    public ChatConversation createTripGroup(Trip trip) {
        if (trip == null || blank(trip.getTripId()) || blank(trip.getOrganizerUid())) return null;
        String id = buildTripGroupId(trip.getTripId());
        DocumentReference ref = db.collection(COLLECTION).document(id);
        try {
            DocumentSnapshot existing = ref.get().get();
            Map<String,Object> data = new HashMap<>();
            data.put("conversationId", id);
            data.put("name", safe(trip.getTripName(), "Trip Group"));
            data.put("subtitle", "Private trip group • " + safe(trip.getLocation(), "Trip"));
            data.put("groupDescription", "Private group for " + safe(trip.getTripName(), "this trip"));
            data.put("type", ChatConversation.GROUP);
            data.put("privateGroup", true);
            data.put("tripId", trip.getTripId());
            data.put("organizerUid", trip.getOrganizerUid());
            data.put("organizerName", safe(trip.getOrganizerName(), "Organizer"));
            data.put("lastMessage", "");
            data.put("lastMessageAt", 0L);
            if (!existing.exists()) {
                data.put("participantIds", Arrays.asList(trip.getOrganizerUid()));
                data.put("createdAt", System.currentTimeMillis());
                ref.set(data).get();
            } else {
                ref.update(data).get();
                addParticipant(id, trip.getOrganizerUid());
            }
            return toConversation(ref.get().get());
        } catch (Exception e) { e.printStackTrace(); return null; }
    }

    public ChatConversation getTripGroup(String tripId) {
        if (blank(tripId)) return null;
        try {
            DocumentSnapshot doc = db.collection(COLLECTION).document(buildTripGroupId(tripId)).get().get();
            return doc.exists() ? toConversation(doc) : null;
        } catch (Exception e) { e.printStackTrace(); return null; }
    }

    public static String buildTripGroupId(String tripId) { return "TRIP_" + tripId.trim(); }

    public boolean addTravelerToTripGroup(String tripId, String travelerUid) {
        if (blank(tripId) || blank(travelerUid)) return false;
        return addParticipant(buildTripGroupId(tripId), travelerUid.trim());
    }

    public boolean addTravelerToCustomTripGroups(String tripId, String travelerUid) {
        if (blank(tripId) || blank(travelerUid)) return false;
        try {
            QuerySnapshot snapshot = db.collection(COLLECTION).whereEqualTo("tripId", tripId.trim()).get().get();
            boolean success = true;
            for (DocumentSnapshot doc : snapshot.getDocuments()) {
                if (ChatConversation.GROUP.equalsIgnoreCase(doc.getString("type"))) {
                    success = addParticipant(doc.getId(), travelerUid.trim()) && success;
                }
            }
            return success;
        } catch (Exception e) { e.printStackTrace(); return false; }
    }

    public boolean addParticipant(String groupId, String participantUid) {
        if (blank(groupId) || blank(participantUid)) return false;
        try {
            DocumentReference ref = db.collection(COLLECTION).document(groupId);
            ApiFuture<?> future = db.runTransaction(transaction -> {
                DocumentSnapshot snapshot = transaction.get(ref).get();
                if (!snapshot.exists()) throw new IllegalStateException("Chat group not found.");
                List<String> participants = snapshot.get("participantIds") instanceof List
                        ? new ArrayList<>((List<String>) snapshot.get("participantIds")) : new ArrayList<>();
                String uid = participantUid.trim();
                if (!participants.contains(uid)) {
                    participants.add(uid);
                    transaction.update(ref, "participantIds", participants,
                            "subtitle", "Private group • " + participants.size() + " members");
                }
                return null;
            });
            future.get();
            return true;
        } catch (Exception e) { e.printStackTrace(); return false; }
    }

    // =========================================================
    // CUSTOM GROUP CREATED BY ORGANIZER
    // =========================================================
    public ChatConversation createCustomGroup(String organizerUid, String organizerName, String groupName,
                                               String description, String tripId, List<String> memberIds) {
        if (blank(organizerUid) || blank(groupName)) return null;
        String id = "CUSTOM_" + System.currentTimeMillis() + "_" + Math.abs((long) groupName.hashCode());
        Set<String> members = new LinkedHashSet<>();
        members.add(organizerUid.trim());
        if (memberIds != null) for (String uid : memberIds) if (!blank(uid)) members.add(uid.trim());
        long now = System.currentTimeMillis();
        Map<String,Object> data = new HashMap<>();
        data.put("conversationId", id);
        data.put("name", groupName.trim());
        data.put("subtitle", "Private custom group • " + members.size() + " members");
        data.put("groupDescription", safe(description, "Private custom travel group"));
        data.put("type", ChatConversation.GROUP);
        data.put("privateGroup", true);
        data.put("tripId", blank(tripId) ? "" : tripId.trim());
        data.put("organizerUid", organizerUid.trim());
        data.put("organizerName", safe(organizerName, "Organizer"));
        data.put("participantIds", new ArrayList<>(members));
        data.put("lastMessage", "");
        data.put("lastMessageAt", 0L);
        data.put("createdAt", now);
        try {
            DocumentReference ref = db.collection(COLLECTION).document(id);
            ref.set(data).get();
            return toConversation(ref.get().get());
        } catch (Exception e) { e.printStackTrace(); return null; }
    }

    // =========================================================
    // LISTENERS
    // =========================================================
    public List<ChatConversation> getConversationsForUser(String userUid) {
        List<ChatConversation> result = new ArrayList<>();
        if (blank(userUid)) return result;
        try {
            QuerySnapshot snapshot = db.collection(COLLECTION)
                    .whereArrayContains("participantIds", userUid.trim()).get().get();
            for (DocumentSnapshot doc : snapshot.getDocuments()) {
                ChatConversation c = toConversation(doc);
                if (c != null) result.add(c);
            }
        } catch (Exception e) { e.printStackTrace(); }
        result.sort(Comparator.comparingLong(ChatConversation::getLastMessageAt).reversed());
        return result;
    }

    public ListenerRegistration listenConversations(String userUid, EventListener<QuerySnapshot> listener) {
        if (blank(userUid) || listener == null) return null;
        return db.collection(COLLECTION).whereArrayContains("participantIds", userUid.trim()).addSnapshotListener(listener);
    }

    public ListenerRegistration listenMessages(String conversationId, EventListener<QuerySnapshot> listener) {
        if (blank(conversationId) || listener == null) return null;
        return db.collection(COLLECTION).document(conversationId).collection("messages")
                .orderBy("sentAt").addSnapshotListener(listener);
    }

    public List<ChatMessage> getMessages(String conversationId) {
        List<ChatMessage> result = new ArrayList<>();
        if (blank(conversationId)) return result;
        try {
            QuerySnapshot snapshot = db.collection(COLLECTION).document(conversationId)
                    .collection("messages").orderBy("sentAt").get().get();
            for (DocumentSnapshot doc : snapshot.getDocuments()) {
                ChatMessage m = toMessage(doc);
                if (m != null) result.add(m);
            }
        } catch (Exception e) { e.printStackTrace(); }
        return result;
    }

    /**
     * Persist role-specific participant metadata so every business chat can
     * display the correct counterpart even when the same Firestore document
     * is opened from either side.
     */
    private void addRoleMetadata(Map<String, Object> data,
                                 String uidA, String nameA, String typeA,
                                 String uidB, String nameB, String typeB) {
        String a = safe(typeA, "User");
        String b = safe(typeB, "User");
        if ("Brand".equalsIgnoreCase(a)) {
            data.put("brandUid", safe(uidA, ""));
            data.put("brandName", safe(nameA, "Brand"));
        } else if ("Brand".equalsIgnoreCase(b)) {
            data.put("brandUid", safe(uidB, ""));
            data.put("brandName", safe(nameB, "Brand"));
        }
        if ("Organizer".equalsIgnoreCase(a)) {
            data.put("organizerUid", safe(uidA, ""));
            data.put("organizerName", safe(nameA, "Organizer"));
        } else if ("Organizer".equalsIgnoreCase(b)) {
            data.put("organizerUid", safe(uidB, ""));
            data.put("organizerName", safe(nameB, "Organizer"));
        }
        if ("Partner".equalsIgnoreCase(a)) {
            data.put("partnerUid", safe(uidA, ""));
            data.put("partnerName", safe(nameA, "Partner"));
        } else if ("Partner".equalsIgnoreCase(b)) {
            data.put("partnerUid", safe(uidB, ""));
            data.put("partnerName", safe(nameB, "Partner"));
        }
    }

    public boolean hasUnreadMessages(ChatConversation conversation, String userUid) {
        if (conversation == null || blank(conversation.getId()) || blank(userUid)) return false;
        if (blank(conversation.getLastMessageSenderUid())
                || userUid.trim().equals(conversation.getLastMessageSenderUid())) return false;
        try {
            DocumentSnapshot doc = db.collection(COLLECTION).document(conversation.getId()).get().get();
            Map<String, Object> readAt = doc.get("readAt") instanceof Map
                    ? (Map<String, Object>) doc.get("readAt") : new HashMap<>();
            return conversation.getLastMessageAt() > longValue(readAt.get(userUid.trim()));
        } catch (Exception e) {
            return false;
        }
    }

    public void markConversationRead(String conversationId, String userUid) {
        if (blank(conversationId) || blank(userUid)) return;
        try {
            DocumentReference ref = db.collection(COLLECTION).document(conversationId.trim());
            DocumentSnapshot doc = ref.get().get();
            if (!doc.exists()) return;
            Map<String, Object> readAt = doc.get("readAt") instanceof Map
                    ? new HashMap<>((Map<String, Object>) doc.get("readAt")) : new HashMap<>();
            readAt.put(userUid.trim(), System.currentTimeMillis());
            ref.update("readAt", readAt).get();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    // =========================================================
    // TEXT + IMAGE MESSAGES
    // =========================================================
    public boolean sendMessage(String conversationId, String senderUid, String senderName,
                               String receiverUid, String text) {
        return sendMediaMessage(conversationId, senderUid, senderName, receiverUid,
                ChatMessage.TEXT, null, text);
    }

    public boolean sendGroupMessage(String groupId, String senderUid, String senderName, String text) {
        return sendMediaMessage(groupId, senderUid, senderName, null,
                ChatMessage.TEXT, null, text);
    }

    public boolean sendImageMessage(String conversationId, String senderUid, String senderName,
                                    String receiverUid, String imageUrl) {
        return sendMediaMessage(conversationId, senderUid, senderName, receiverUid,
                ChatMessage.IMAGE, imageUrl, "Image");
    }

    public boolean sendGroupImageMessage(String groupId, String senderUid, String senderName, String imageUrl) {
        return sendMediaMessage(groupId, senderUid, senderName, null,
                ChatMessage.IMAGE, imageUrl, "Image");
    }

    private boolean sendMediaMessage(String conversationId, String senderUid, String senderName,
                                     String receiverUid, String messageType, String mediaUrl, String text) {
        if (blank(conversationId) || blank(senderUid)) return false;
        if (ChatMessage.IMAGE.equalsIgnoreCase(messageType) && blank(mediaUrl)) return false;
        if (ChatMessage.TEXT.equalsIgnoreCase(messageType) && blank(text)) return false;
        try {
            long now = System.currentTimeMillis();
            DocumentReference conversationRef = db.collection(COLLECTION).document(conversationId);
            DocumentReference messageRef = conversationRef.collection("messages").document();
            Map<String,Object> message = new HashMap<>();
            message.put("messageId", messageRef.getId());
            message.put("senderUid", senderUid.trim());
            message.put("senderName", safe(senderName, "User"));
            message.put("receiverUid", receiverUid == null ? "" : receiverUid.trim());
            message.put("message", safe(text, ""));
            message.put("messageType", safe(messageType, ChatMessage.TEXT));
            message.put("mediaUrl", safe(mediaUrl, ""));
            message.put("sentAt", now);
            Map<String,Object> update = new HashMap<>();
            update.put("lastMessage", ChatMessage.IMAGE.equalsIgnoreCase(messageType) ? "📷 Image" : safe(text, ""));
            update.put("lastMessageAt", now);
            update.put("lastMessageSenderUid", senderUid.trim());
            ApiFuture<?> write = db.runTransaction(transaction -> {
                DocumentSnapshot conversation = transaction.get(conversationRef).get();
                if (!conversation.exists()) throw new IllegalStateException("Chat conversation not found.");
                transaction.create(messageRef, message);
                transaction.update(conversationRef, update);
                return null;
            });
            write.get();
            return true;
        } catch (Exception e) { e.printStackTrace(); return false; }
    }

    /**
     * Permanently deletes a conversation and all of its messages.
     * Used by both Traveler and Organizer chat screens.
     */
    public boolean deleteConversation(String conversationId) {
        if (blank(conversationId)) return false;
        try {
            DocumentReference conversationRef = db.collection(COLLECTION).document(conversationId.trim());
            QuerySnapshot messages = conversationRef.collection("messages").get().get();
            for (DocumentSnapshot message : messages.getDocuments()) {
                message.getReference().delete().get();
            }
            conversationRef.delete().get();
            return true;
        } catch (Exception e) {
            e.printStackTrace();
            return false;
        }
    }

    private ChatConversation toConversation(DocumentSnapshot doc) {
        if (doc == null || !doc.exists()) return null;
        ChatConversation c = new ChatConversation();
        c.setId(doc.getId());
        c.setName(doc.getString("name"));
        c.setSubtitle(doc.getString("subtitle"));
        c.setType(safe(doc.getString("type"), ChatConversation.PRIVATE));
        c.setTravelerUid(doc.getString("travelerUid"));
        c.setTravelerName(doc.getString("travelerName"));
        c.setSelfUid(doc.getString("selfUid"));
        c.setSelfName(doc.getString("selfName"));
        c.setSelfType(doc.getString("selfType"));
        c.setOtherUid(doc.getString("otherUid"));
        c.setOtherName(doc.getString("otherName"));
        c.setOtherType(doc.getString("otherType"));
        c.setOrganizerUid(doc.getString("organizerUid"));
        c.setOrganizerName(doc.getString("organizerName"));
        c.setBrandUid(doc.getString("brandUid"));
        c.setBrandName(doc.getString("brandName"));
        c.setPartnerUid(doc.getString("partnerUid"));
        c.setPartnerName(doc.getString("partnerName"));
        c.setTripId(doc.getString("tripId"));
        c.setGroupDescription(doc.getString("groupDescription"));
        c.setPrivateGroup(Boolean.TRUE.equals(doc.getBoolean("privateGroup")));
        List<String> ids = doc.get("participantIds") instanceof List
                ? (List<String>) doc.get("participantIds") : new ArrayList<>();
        c.setParticipantIds(ids);
        c.setLastMessage(safe(doc.getString("lastMessage"), ""));
        c.setLastMessageAt(longValue(doc.get("lastMessageAt")));
        c.setLastMessageSenderUid(safe(doc.getString("lastMessageSenderUid"), ""));
        c.setCreatedAt(longValue(doc.get("createdAt")));
        if (blank(c.getName())) c.setName(c.isGroup() ? "Trip Group" : safe(c.getOrganizerName(), safe(c.getTravelerName(), "Conversation")));
        if (blank(c.getSubtitle())) c.setSubtitle(c.isGroup()
                ? "Private group • " + c.getParticipantIds().size() + " members" : "Traveler • Organizer");
        return c;
    }

    private ChatMessage toMessage(DocumentSnapshot doc) {
        if (doc == null || !doc.exists()) return null;
        ChatMessage m = new ChatMessage();
        m.setMessageId(doc.getId());
        m.setSenderUid(doc.getString("senderUid"));
        m.setSenderName(doc.getString("senderName"));
        m.setReceiverUid(doc.getString("receiverUid"));
        m.setMessage(doc.getString("message"));
        m.setMessageType(safe(doc.getString("messageType"), ChatMessage.TEXT));
        m.setMediaUrl(doc.getString("mediaUrl"));
        m.setSentAt(longValue(doc.get("sentAt")));
        return m;
    }

    private long longValue(Object value) { return value instanceof Number ? ((Number) value).longValue() : 0L; }
    private boolean blank(String value) { return value == null || value.trim().isEmpty(); }
    private String safe(String value, String fallback) { return blank(value) ? fallback : value.trim(); }
}
