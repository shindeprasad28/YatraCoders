package com.yatracoders.dao;

import com.google.cloud.firestore.DocumentReference;
import com.google.cloud.firestore.DocumentSnapshot;
import com.google.cloud.firestore.QuerySnapshot;
import com.yatracoders.config.FirebaseConfig;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class AIAssistantDao {

    private static final String COLLECTION = "aiAssistantSessions";

    public static class ChatEntry {
        private final String sender;
        private final String text;
        private final long timestamp;

        public ChatEntry(String sender, String text, long timestamp) {
            this.sender = sender;
            this.text = text;
            this.timestamp = timestamp;
        }

        public String getSender() { return sender; }
        public String getText() { return text; }
        public long getTimestamp() { return timestamp; }
    }

    public String getInteractionId(String travelerUid) {
        if (blank(travelerUid)) return "";
        try {
            DocumentSnapshot snapshot = FirebaseConfig.getFirebaseStore()
                    .collection(COLLECTION)
                    .document(travelerUid.trim())
                    .get()
                    .get();
            return snapshot.exists()
                    ? snapshot.getString("interactionId") == null
                        ? "" : snapshot.getString("interactionId")
                    : "";
        } catch (Exception e) {
            e.printStackTrace();
            return "";
        }
    }

    public void saveInteractionId(String travelerUid, String interactionId) {
        if (blank(travelerUid)) return;
        try {
            Map<String, Object> data = new HashMap<>();
            data.put("travelerUid", travelerUid.trim());
            data.put("interactionId", interactionId == null ? "" : interactionId);
            data.put("updatedAt", System.currentTimeMillis());

            FirebaseConfig.getFirebaseStore()
                    .collection(COLLECTION)
                    .document(travelerUid.trim())
                    .set(data)
                    .get();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public void saveMessage(String travelerUid, String sender, String text) {
        if (blank(travelerUid) || blank(text)) return;
        try {
            DocumentReference session = FirebaseConfig.getFirebaseStore()
                    .collection(COLLECTION)
                    .document(travelerUid.trim());

            Map<String, Object> data = new HashMap<>();
            data.put("sender", sender == null ? "assistant" : sender);
            data.put("text", text.trim());
            data.put("timestamp", System.currentTimeMillis());

            session.collection("messages").add(data).get();
            session.set(Map.of(
                    "travelerUid", travelerUid.trim(),
                    "updatedAt", System.currentTimeMillis()
            ), com.google.cloud.firestore.SetOptions.merge()).get();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public List<ChatEntry> loadMessages(String travelerUid, int limit) {
        List<ChatEntry> result = new ArrayList<>();
        if (blank(travelerUid)) return result;

        try {
            QuerySnapshot snapshot = FirebaseConfig.getFirebaseStore()
                    .collection(COLLECTION)
                    .document(travelerUid.trim())
                    .collection("messages")
                    .orderBy("timestamp")
                    .get()
                    .get();

            List<ChatEntry> all = new ArrayList<>();
            snapshot.getDocuments().forEach(doc -> {
                String sender = doc.getString("sender");
                String text = doc.getString("text");
                Long timestamp = doc.getLong("timestamp");
                if (!blank(text)) {
                    all.add(new ChatEntry(
                            sender == null ? "assistant" : sender,
                            text,
                            timestamp == null ? 0L : timestamp
                    ));
                }
            });

            int from = Math.max(0, all.size() - Math.max(1, limit));
            result.addAll(all.subList(from, all.size()));
        } catch (Exception e) {
            e.printStackTrace();
        }

        return result;
    }

    public void clearSession(String travelerUid) {
        if (blank(travelerUid)) return;
        try {
            DocumentReference session = FirebaseConfig.getFirebaseStore()
                    .collection(COLLECTION)
                    .document(travelerUid.trim());

            QuerySnapshot messages = session.collection("messages").get().get();
            for (DocumentSnapshot doc : messages.getDocuments()) {
                doc.getReference().delete().get();
            }
            session.delete().get();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    private boolean blank(String value) {
        return value == null || value.trim().isEmpty();
    }
}
