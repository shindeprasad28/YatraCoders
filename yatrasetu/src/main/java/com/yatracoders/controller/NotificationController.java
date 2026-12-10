package com.yatracoders.controller;

import com.yatracoders.dao.NotificationDao;
import com.yatracoders.model.Notification;

import java.util.List;

public class NotificationController {
    private final NotificationDao dao = new NotificationDao();

    public boolean create(Notification notification) { return dao.create(notification); }

    public List<Notification> getForUser(String uid) { return dao.getForUser(uid); }

    public List<Notification> getForRole(String role) { return dao.getForRole(role); }

    public boolean markRead(String id) { return dao.markRead(id); }

    public boolean createSupportNotification(
            String recipientUid,
            String recipientRole,
            String title,
            String message,
            String type,
            String ticketId
    ) {
        Notification n = new Notification();
        n.setRecipientUid(recipientUid);
        n.setRecipientRole(recipientRole);
        n.setTitle(title);
        n.setMessage(message);
        n.setType(type);
        n.setReferenceId(ticketId);
        n.setRead(false);
        return create(n);
    }
}
