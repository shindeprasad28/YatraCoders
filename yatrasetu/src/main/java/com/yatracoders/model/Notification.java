package com.yatracoders.model;

public class Notification {
    private String notificationId;
    private String recipientUid;
    private String recipientRole;
    private String title;
    private String message;
    private String type;
    private String referenceId;
    private boolean read;
    private long createdAt;

    public Notification() {}

    public String getNotificationId(){ return notificationId; }
    public void setNotificationId(String v){ notificationId=v; }
    public String getRecipientUid(){ return recipientUid; }
    public void setRecipientUid(String v){ recipientUid=v; }
    public String getRecipientRole(){ return recipientRole; }
    public void setRecipientRole(String v){ recipientRole=v; }
    public String getTitle(){ return title; }
    public void setTitle(String v){ title=v; }
    public String getMessage(){ return message; }
    public void setMessage(String v){ message=v; }
    public String getType(){ return type; }
    public void setType(String v){ type=v; }
    public String getReferenceId(){ return referenceId; }
    public void setReferenceId(String v){ referenceId=v; }
    public boolean isRead(){ return read; }
    public void setRead(boolean v){ read=v; }
    public long getCreatedAt(){ return createdAt; }
    public void setCreatedAt(long v){ createdAt=v; }
}
