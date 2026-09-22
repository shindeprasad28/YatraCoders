package com.yatracoders.model;

import java.util.ArrayList;
import java.util.List;

public class SupportTicket {
    private String ticketId;
    private String requesterUid;
    private String requesterName;
    private String requesterEmail;
    private String requesterRole;
    private String subject;
    private String category;
    private String priority;
    private String description;
    private String status;
    private long createdAt;
    private long updatedAt;
    private String adminReply;
    private String assignedAdminUid;
    private List<Message> messages = new ArrayList<>();

    public SupportTicket() {}

    public String getTicketId(){ return ticketId; }
    public void setTicketId(String v){ ticketId=v; }
    public String getRequesterUid(){ return requesterUid; }
    public void setRequesterUid(String v){ requesterUid=v; }
    public String getRequesterName(){ return requesterName; }
    public void setRequesterName(String v){ requesterName=v; }
    public String getRequesterEmail(){ return requesterEmail; }
    public void setRequesterEmail(String v){ requesterEmail=v; }
    public String getRequesterRole(){ return requesterRole; }
    public void setRequesterRole(String v){ requesterRole=v; }
    public String getSubject(){ return subject; }
    public void setSubject(String v){ subject=v; }
    public String getCategory(){ return category; }
    public void setCategory(String v){ category=v; }
    public String getPriority(){ return priority; }
    public void setPriority(String v){ priority=v; }
    public String getDescription(){ return description; }
    public void setDescription(String v){ description=v; }
    public String getStatus(){ return status; }
    public void setStatus(String v){ status=v; }
    public long getCreatedAt(){ return createdAt; }
    public void setCreatedAt(long v){ createdAt=v; }
    public long getUpdatedAt(){ return updatedAt; }
    public void setUpdatedAt(long v){ updatedAt=v; }
    public String getAdminReply(){ return adminReply; }
    public void setAdminReply(String v){ adminReply=v; }
    public String getAssignedAdminUid(){ return assignedAdminUid; }
    public void setAssignedAdminUid(String v){ assignedAdminUid=v; }
    public List<Message> getMessages(){ if(messages==null) messages=new ArrayList<>(); return messages; }
    public void setMessages(List<Message> v){ messages=v==null?new ArrayList<>():v; }

    public static class Message {
        private String senderUid;
        private String senderName;
        private String senderRole;
        private String text;
        private long createdAt;

        public Message() {}
        public String getSenderUid(){ return senderUid; }
        public void setSenderUid(String v){ senderUid=v; }
        public String getSenderName(){ return senderName; }
        public void setSenderName(String v){ senderName=v; }
        public String getSenderRole(){ return senderRole; }
        public void setSenderRole(String v){ senderRole=v; }
        public String getText(){ return text; }
        public void setText(String v){ text=v; }
        public long getCreatedAt(){ return createdAt; }
        public void setCreatedAt(long v){ createdAt=v; }
    }
}
