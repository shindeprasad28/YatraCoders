package com.yatracoders.model;

import java.util.ArrayList;
import java.util.List;

public class ChatConversation {
    public static final String PUBLIC = "PUBLIC";
    public static final String PRIVATE = "PRIVATE";
    public static final String GROUP = "GROUP";

    private String id;
    private String name;
    private String subtitle;
    private String type;
    private String travelerUid;
    private String travelerName;
    private String selfUid;
    private String selfName;
    private String selfType;
    private String otherUid;
    private String otherName;
    private String otherType;
    private String organizerUid;
    private String organizerName;
    private String brandUid;
    private String brandName;
    private String partnerUid;
    private String partnerName;
    private String tripId;
    private String groupDescription;
    private boolean privateGroup;
    private List<String> participantIds = new ArrayList<>();
    private String lastMessage;
    private long lastMessageAt;
    private String lastMessageSenderUid;
    private long createdAt;
    private final List<ChatMessage> messages = new ArrayList<>();

    public ChatConversation() { }

    public ChatConversation(String id, String name, String subtitle, String type) {
        this.id = id;
        this.name = name;
        this.subtitle = subtitle;
        this.type = type;
        this.createdAt = System.currentTimeMillis();
    }

    public String getId() { return id; }
    public void setId(String id) { this.id = id; }
    public String getName() { return name; }
    public void setName(String name) { this.name = name; }
    public String getSubtitle() { return subtitle; }
    public void setSubtitle(String subtitle) { this.subtitle = subtitle; }
    public String getType() { return type; }
    public void setType(String type) { this.type = type; }
    public String getTravelerUid() { return travelerUid; }
    public void setTravelerUid(String travelerUid) { this.travelerUid = travelerUid; }
    public String getTravelerName() { return travelerName; }
    public void setTravelerName(String travelerName) { this.travelerName = travelerName; }
    public String getSelfUid() { return selfUid; }
    public void setSelfUid(String selfUid) { this.selfUid = selfUid; }
    public String getSelfName() { return selfName; }
    public void setSelfName(String selfName) { this.selfName = selfName; }
    public String getSelfType() { return selfType; }
    public void setSelfType(String selfType) { this.selfType = selfType; }
    public String getOtherUid() { return otherUid; }
    public void setOtherUid(String otherUid) { this.otherUid = otherUid; }
    public String getOtherName() { return otherName; }
    public void setOtherName(String otherName) { this.otherName = otherName; }
    public String getOtherType() { return otherType; }
    public void setOtherType(String otherType) { this.otherType = otherType; }
    public String getOrganizerUid() { return organizerUid; }
    public void setOrganizerUid(String organizerUid) { this.organizerUid = organizerUid; }
    public String getOrganizerName() { return organizerName; }
    public void setOrganizerName(String organizerName) { this.organizerName = organizerName; }
    public String getBrandUid() { return brandUid; }
    public void setBrandUid(String brandUid) { this.brandUid = brandUid; }
    public String getBrandName() { return brandName; }
    public void setBrandName(String brandName) { this.brandName = brandName; }
    public String getPartnerUid() { return partnerUid; }
    public void setPartnerUid(String partnerUid) { this.partnerUid = partnerUid; }
    public String getPartnerName() { return partnerName; }
    public void setPartnerName(String partnerName) { this.partnerName = partnerName; }
    public String getTripId() { return tripId; }
    public void setTripId(String tripId) { this.tripId = tripId; }
    public String getGroupDescription() { return groupDescription; }
    public void setGroupDescription(String groupDescription) { this.groupDescription = groupDescription; }
    public boolean isPrivateGroup() { return privateGroup; }
    public void setPrivateGroup(boolean privateGroup) { this.privateGroup = privateGroup; }
    public List<String> getParticipantIds() { return participantIds; }
    public void setParticipantIds(List<String> participantIds) {
        this.participantIds = participantIds == null ? new ArrayList<>() : new ArrayList<>(participantIds);
    }
    public String getLastMessage() { return lastMessage; }
    public void setLastMessage(String lastMessage) { this.lastMessage = lastMessage; }
    public long getLastMessageAt() { return lastMessageAt; }
    public void setLastMessageAt(long lastMessageAt) { this.lastMessageAt = lastMessageAt; }
    public String getLastMessageSenderUid() { return lastMessageSenderUid; }
    public void setLastMessageSenderUid(String lastMessageSenderUid) { this.lastMessageSenderUid = lastMessageSenderUid; }
    public long getCreatedAt() { return createdAt; }
    public void setCreatedAt(long createdAt) { this.createdAt = createdAt; }
    public List<ChatMessage> getMessages() { return messages; }
    public void setMessages(List<ChatMessage> values) { messages.clear(); if (values != null) messages.addAll(values); }
    public void addMessage(ChatMessage message) { if (message != null) messages.add(message); }
    public boolean isGroup() { return GROUP.equalsIgnoreCase(type); }
}
