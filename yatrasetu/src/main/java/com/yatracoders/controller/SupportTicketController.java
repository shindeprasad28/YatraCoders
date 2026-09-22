package com.yatracoders.controller;

import com.yatracoders.dao.NotificationDao;
import com.yatracoders.dao.SupportTicketDao;
import com.yatracoders.model.Notification;
import com.yatracoders.model.SupportTicket;

import java.util.List;

public class SupportTicketController {
    private final SupportTicketDao ticketDao = new SupportTicketDao();
    private final NotificationDao notificationDao = new NotificationDao();

    public boolean createTicket(SupportTicket ticket) {
        if (ticket == null) return false;
        boolean saved = ticketDao.create(ticket);
        if (!saved) return false;

        Notification admin = new Notification();
        admin.setRecipientUid("");
        admin.setRecipientRole("ADMIN");
        admin.setTitle("New Support Ticket");
        admin.setMessage(
                safe(ticket.getRequesterName(), "User") +
                " (" + safe(ticket.getRequesterRole(), "USER") +
                ") raised: " + safe(ticket.getSubject(), "Support request")
        );
        admin.setType("SUPPORT_TICKET");
        admin.setReferenceId(ticket.getTicketId());
        admin.setRead(false);
        notificationDao.create(admin);
        return true;
    }

    public List<SupportTicket> getAllTickets() { return ticketDao.getAll(); }

    public List<SupportTicket> getTicketsByUser(String uid) {
        return ticketDao.getByRequesterUid(uid);
    }

    public SupportTicket getTicketById(String id) { return ticketDao.getById(id); }

    public boolean updateTicket(SupportTicket ticket) {
        return ticketDao.update(ticket);
    }

    public boolean replyToTicket(
            SupportTicket ticket,
            String adminUid,
            String adminName,
            String reply,
            String newStatus
    ) {
        if (ticket == null || blank(reply)) return false;

        SupportTicket.Message message = new SupportTicket.Message();
        message.setSenderUid(adminUid);
        message.setSenderName(adminName);
        message.setSenderRole("ADMIN");
        message.setText(reply.trim());
        message.setCreatedAt(System.currentTimeMillis());
        ticket.getMessages().add(message);

        ticket.setAdminReply(reply.trim());
        ticket.setStatus(blank(newStatus) ? "IN_PROGRESS" : newStatus);
        ticket.setAssignedAdminUid(adminUid);

        boolean updated = ticketDao.update(ticket);
        if (!updated) return false;

        Notification user = new Notification();
        user.setRecipientUid(ticket.getRequesterUid());
        user.setRecipientRole(ticket.getRequesterRole());
        user.setTitle("Support Ticket Updated");
        user.setMessage(
                "Admin replied to your support ticket " +
                safe(ticket.getTicketId(), "") + ". Status: " +
                safe(ticket.getStatus(), "IN_PROGRESS")
        );
        user.setType("SUPPORT_TICKET_UPDATE");
        user.setReferenceId(ticket.getTicketId());
        user.setRead(false);
        notificationDao.create(user);
        return true;
    }

    public boolean updateStatus(SupportTicket ticket, String adminUid, String status) {
        if (ticket == null || blank(status)) return false;
        ticket.setStatus(status.trim());
        ticket.setAssignedAdminUid(adminUid);
        boolean updated = ticketDao.update(ticket);
        if (!updated) return false;

        Notification user = new Notification();
        user.setRecipientUid(ticket.getRequesterUid());
        user.setRecipientRole(ticket.getRequesterRole());
        user.setTitle("Support Ticket Status Updated");
        user.setMessage(
                "Your support ticket " +
                safe(ticket.getTicketId(), "") +
                " is now " + status.trim() + "."
        );
        user.setType("SUPPORT_TICKET_STATUS");
        user.setReferenceId(ticket.getTicketId());
        user.setRead(false);
        notificationDao.create(user);
        return true;
    }

    private static String safe(String s, String f) { return blank(s) ? f : s.trim(); }
    private static boolean blank(String s) { return s == null || s.trim().isEmpty(); }
}
