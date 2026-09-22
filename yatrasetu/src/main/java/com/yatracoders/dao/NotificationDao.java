package com.yatracoders.dao;

import com.google.cloud.firestore.DocumentSnapshot;
import com.google.cloud.firestore.Firestore;
import com.google.cloud.firestore.QueryDocumentSnapshot;
import com.google.cloud.firestore.QuerySnapshot;
import com.yatracoders.config.FirebaseConfig;
import com.yatracoders.model.Notification;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.UUID;

public class NotificationDao {
    private static final String COLLECTION = "notifications";
    private final Firestore db = FirebaseConfig.getFirebaseStore();

    public boolean create(Notification notification) {
        try {
            if (notification == null) return false;
            if (blank(notification.getNotificationId())) {
                notification.setNotificationId("YS-NOT-" + UUID.randomUUID());
            }
            if (notification.getCreatedAt() <= 0) notification.setCreatedAt(System.currentTimeMillis());
            db.collection(COLLECTION).document(notification.getNotificationId())
                    .set(toMap(notification)).get();
            return db.collection(COLLECTION).document(notification.getNotificationId()).get().get().exists();
        } catch (Exception e) {
            e.printStackTrace();
            return false;
        }
    }

    public List<Notification> getForUser(String uid) {
        List<Notification> result = new ArrayList<>();
        if (blank(uid)) return result;
        try {
            QuerySnapshot snapshot = db.collection(COLLECTION)
                    .whereEqualTo("recipientUid", uid.trim()).get().get();
            for (QueryDocumentSnapshot doc : snapshot.getDocuments()) {
                Notification n = fromDocument(doc);
                if (n != null) result.add(n);
            }
            sort(result);
        } catch (Exception e) {
            e.printStackTrace();
        }
        return result;
    }

    public List<Notification> getForRole(String role) {
        List<Notification> result = new ArrayList<>();
        if (blank(role)) return result;
        try {
            QuerySnapshot snapshot = db.collection(COLLECTION)
                    .whereEqualTo("recipientRole", role.trim().toUpperCase()).get().get();
            for (QueryDocumentSnapshot doc : snapshot.getDocuments()) {
                Notification n = fromDocument(doc);
                if (n != null) result.add(n);
            }
            sort(result);
        } catch (Exception e) {
            e.printStackTrace();
        }
        return result;
    }

    public boolean markRead(String id) {
        try {
            if (blank(id)) return false;
            db.collection(COLLECTION).document(id.trim()).update("read", true).get();
            return true;
        } catch (Exception e) {
            e.printStackTrace();
            return false;
        }
    }

    private void sort(List<Notification> list) {
        list.sort(Comparator.comparingLong(Notification::getCreatedAt).reversed());
    }

    private Map<String,Object> toMap(Notification n) {
        Map<String,Object> m = new HashMap<>();
        m.put("notificationId", n.getNotificationId());
        m.put("recipientUid", n.getRecipientUid());
        m.put("recipientRole", n.getRecipientRole());
        m.put("title", n.getTitle());
        m.put("message", n.getMessage());
        m.put("type", n.getType());
        m.put("referenceId", n.getReferenceId());
        m.put("read", n.isRead());
        m.put("createdAt", n.getCreatedAt());
        return m;
    }

    private Notification fromDocument(DocumentSnapshot doc) {
        try {
            Notification n = new Notification();
            n.setNotificationId(string(doc.get("notificationId"), doc.getId()));
            n.setRecipientUid(string(doc.get("recipientUid"), ""));
            n.setRecipientRole(string(doc.get("recipientRole"), ""));
            n.setTitle(string(doc.get("title"), ""));
            n.setMessage(string(doc.get("message"), ""));
            n.setType(string(doc.get("type"), ""));
            n.setReferenceId(string(doc.get("referenceId"), ""));
            Object read = doc.get("read");
            n.setRead(read instanceof Boolean && (Boolean)read);
            n.setCreatedAt(number(doc.get("createdAt")));
            return n;
        } catch (Exception e) {
            e.printStackTrace();
            return null;
        }
    }

    private static String string(Object v, String f) { return v == null ? f : String.valueOf(v); }
    private static long number(Object v) {
        if (v instanceof Number) return ((Number)v).longValue();
        try { return v == null ? 0L : Long.parseLong(String.valueOf(v)); } catch (Exception e) { return 0L; }
    }
    private static boolean blank(String s) { return s == null || s.trim().isEmpty(); }
}
