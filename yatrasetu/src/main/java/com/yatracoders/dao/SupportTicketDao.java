package com.yatracoders.dao;

import com.google.cloud.firestore.DocumentReference;
import com.google.cloud.firestore.DocumentSnapshot;
import com.google.cloud.firestore.Firestore;
import com.google.cloud.firestore.QueryDocumentSnapshot;
import com.google.cloud.firestore.QuerySnapshot;
import com.yatracoders.config.FirebaseConfig;
import com.yatracoders.model.SupportTicket;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.UUID;

public class SupportTicketDao {
    private static final String COLLECTION = "support_tickets";
    private final Firestore db = FirebaseConfig.getFirebaseStore();

    public boolean create(SupportTicket ticket) {
        try {
            if (ticket == null) return false;
            if (blank(ticket.getTicketId())) ticket.setTicketId("YS-SUP-" + UUID.randomUUID());
            long now = System.currentTimeMillis();
            ticket.setCreatedAt(ticket.getCreatedAt() > 0 ? ticket.getCreatedAt() : now);
            ticket.setUpdatedAt(now);
            if (blank(ticket.getStatus())) ticket.setStatus("OPEN");
            if (blank(ticket.getPriority())) ticket.setPriority("NORMAL");
            if (ticket.getMessages() == null) ticket.setMessages(new ArrayList<>());
            db.collection(COLLECTION).document(ticket.getTicketId()).set(toMap(ticket)).get();
            DocumentSnapshot verify = db.collection(COLLECTION).document(ticket.getTicketId()).get().get();
            return verify.exists();
        } catch (Exception e) {
            e.printStackTrace();
            return false;
        }
    }

    public List<SupportTicket> getAll() {
        List<SupportTicket> result = new ArrayList<>();
        try {
            QuerySnapshot snapshot = db.collection(COLLECTION).get().get();
            for (QueryDocumentSnapshot doc : snapshot.getDocuments()) {
                SupportTicket t = fromDocument(doc);
                if (t != null) result.add(t);
            }
            result.sort(Comparator.comparingLong(SupportTicket::getCreatedAt).reversed());
        } catch (Exception e) {
            e.printStackTrace();
        }
        return result;
    }

    public List<SupportTicket> getByRequesterUid(String uid) {
        List<SupportTicket> result = new ArrayList<>();
        if (blank(uid)) return result;
        try {
            QuerySnapshot snapshot = db.collection(COLLECTION)
                    .whereEqualTo("requesterUid", uid.trim()).get().get();
            for (QueryDocumentSnapshot doc : snapshot.getDocuments()) {
                SupportTicket t = fromDocument(doc);
                if (t != null) result.add(t);
            }
            result.sort(Comparator.comparingLong(SupportTicket::getCreatedAt).reversed());
        } catch (Exception e) {
            e.printStackTrace();
        }
        return result;
    }

    public SupportTicket getById(String ticketId) {
        if (blank(ticketId)) return null;
        try {
            DocumentSnapshot doc = db.collection(COLLECTION).document(ticketId.trim()).get().get();
            return doc.exists() ? fromDocument(doc) : null;
        } catch (Exception e) {
            e.printStackTrace();
            return null;
        }
    }

    public boolean update(SupportTicket ticket) {
        try {
            if (ticket == null || blank(ticket.getTicketId())) return false;
            ticket.setUpdatedAt(System.currentTimeMillis());
            db.collection(COLLECTION).document(ticket.getTicketId()).set(toMap(ticket)).get();
            return true;
        } catch (Exception e) {
            e.printStackTrace();
            return false;
        }
    }

    private Map<String,Object> toMap(SupportTicket t) {
        Map<String,Object> m = new HashMap<>();
        m.put("ticketId", t.getTicketId());
        m.put("requesterUid", t.getRequesterUid());
        m.put("requesterName", t.getRequesterName());
        m.put("requesterEmail", t.getRequesterEmail());
        m.put("requesterRole", t.getRequesterRole());
        m.put("subject", t.getSubject());
        m.put("category", t.getCategory());
        m.put("priority", t.getPriority());
        m.put("description", t.getDescription());
        m.put("status", t.getStatus());
        m.put("createdAt", t.getCreatedAt());
        m.put("updatedAt", t.getUpdatedAt());
        m.put("adminReply", t.getAdminReply());
        m.put("assignedAdminUid", t.getAssignedAdminUid());

        List<Map<String,Object>> messages = new ArrayList<>();
        for (SupportTicket.Message msg : t.getMessages()) {
            if (msg == null) continue;
            Map<String,Object> x = new HashMap<>();
            x.put("senderUid", msg.getSenderUid());
            x.put("senderName", msg.getSenderName());
            x.put("senderRole", msg.getSenderRole());
            x.put("text", msg.getText());
            x.put("createdAt", msg.getCreatedAt());
            messages.add(x);
        }
        m.put("messages", messages);
        return m;
    }

    @SuppressWarnings("unchecked")
    private SupportTicket fromDocument(DocumentSnapshot doc) {
        try {
            SupportTicket t = new SupportTicket();
            t.setTicketId(string(doc.get("ticketId"), doc.getId()));
            t.setRequesterUid(string(doc.get("requesterUid"), ""));
            t.setRequesterName(string(doc.get("requesterName"), ""));
            t.setRequesterEmail(string(doc.get("requesterEmail"), ""));
            t.setRequesterRole(string(doc.get("requesterRole"), ""));
            t.setSubject(string(doc.get("subject"), ""));
            t.setCategory(string(doc.get("category"), ""));
            t.setPriority(string(doc.get("priority"), "NORMAL"));
            t.setDescription(string(doc.get("description"), ""));
            t.setStatus(string(doc.get("status"), "OPEN"));
            t.setCreatedAt(number(doc.get("createdAt")));
            t.setUpdatedAt(number(doc.get("updatedAt")));
            t.setAdminReply(string(doc.get("adminReply"), ""));
            t.setAssignedAdminUid(string(doc.get("assignedAdminUid"), ""));
            List<SupportTicket.Message> msgs = new ArrayList<>();
            Object raw = doc.get("messages");
            if (raw instanceof List<?>) {
                for (Object item : (List<?>) raw) {
                    if (!(item instanceof Map<?,?>)) continue;
                    Map<String,Object> x = (Map<String,Object>) item;
                    SupportTicket.Message msg = new SupportTicket.Message();
                    msg.setSenderUid(string(x.get("senderUid"), ""));
                    msg.setSenderName(string(x.get("senderName"), ""));
                    msg.setSenderRole(string(x.get("senderRole"), ""));
                    msg.setText(string(x.get("text"), ""));
                    msg.setCreatedAt(number(x.get("createdAt")));
                    msgs.add(msg);
                }
            }
            t.setMessages(msgs);
            return t;
        } catch (Exception e) {
            e.printStackTrace();
            return null;
        }
    }

    private static String string(Object value, String fallback) {
        return value == null ? fallback : String.valueOf(value);
    }

    private static long number(Object value) {
        if (value instanceof Number) return ((Number)value).longValue();
        try { return value == null ? 0L : Long.parseLong(String.valueOf(value)); }
        catch (Exception e) { return 0L; }
    }

    private static boolean blank(String s) { return s == null || s.trim().isEmpty(); }
}
