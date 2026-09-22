package com.yatracoders.model;

public class ChatMessage {
    public static final String TEXT = "TEXT";
    public static final String IMAGE = "IMAGE";

    private String messageId;
    private String senderUid;
    private String senderName;
    private String receiverUid;
    private String message;
    private String messageType;
    private String mediaUrl;
    private long sentAt;

    public ChatMessage() { messageType = TEXT; }

    public ChatMessage(String sender, String message, boolean mine) {
        this.senderName = sender;
        this.message = message;
        this.messageType = TEXT;
        this.sentAt = System.currentTimeMillis();
    }

    public ChatMessage(String senderUid, String senderName, String receiverUid, String message, long sentAt) {
        this.senderUid = senderUid;
        this.senderName = senderName;
        this.receiverUid = receiverUid;
        this.message = message;
        this.messageType = TEXT;
        this.sentAt = sentAt;
    }

    public String getMessageId() { return messageId; }
    public void setMessageId(String messageId) { this.messageId = messageId; }
    public String getSenderUid() { return senderUid; }
    public void setSenderUid(String senderUid) { this.senderUid = senderUid; }
    public String getSenderName() { return senderName; }
    public void setSenderName(String senderName) { this.senderName = senderName; }
    public String getReceiverUid() { return receiverUid; }
    public void setReceiverUid(String receiverUid) { this.receiverUid = receiverUid; }
    public String getMessage() { return message; }
    public void setMessage(String message) { this.message = message; }
    public String getMessageType() { return messageType; }
    public void setMessageType(String messageType) { this.messageType = messageType; }
    public String getMediaUrl() { return mediaUrl; }
    public void setMediaUrl(String mediaUrl) { this.mediaUrl = mediaUrl; }
    public long getSentAt() { return sentAt; }
    public void setSentAt(long sentAt) { this.sentAt = sentAt; }
    public String getSender() { return senderName; }
    public boolean isMine() { return false; }
    public boolean isImage() { return IMAGE.equalsIgnoreCase(messageType); }
}
