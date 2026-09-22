package com.yatracoders.model;

import java.io.File;
import java.util.ArrayList;
import java.util.List;

public class PartnerService {
    private String serviceId;
    private String partnerUid;
    private String partnerName;
    private String name;
    private String category;
    private String location;
    private String availability;
    private String duration;
    private int price;
    private String pricingUnit = "booking";
    private int capacity;
    private int currentBookings;
    private String status;
    private String serviceArea;
    private String provider;
    private String serviceType;
    private String description;
    private String inclusions = "Not specified";
    private List<String> imageUrls = new ArrayList<>();
    private long createdAt;
    private long updatedAt;

    private transient List<File> imageFiles = new ArrayList<>();

    public PartnerService() { }

    public String getServiceId() { return serviceId; }
    public void setServiceId(String serviceId) { this.serviceId = serviceId; }
    public String getPartnerUid() { return partnerUid; }
    public void setPartnerUid(String partnerUid) { this.partnerUid = partnerUid; }
    public String getPartnerName() { return partnerName; }
    public void setPartnerName(String partnerName) { this.partnerName = partnerName; }
    public String getName() { return name; }
    public void setName(String name) { this.name = name; }
    public String getCategory() { return category; }
    public void setCategory(String category) { this.category = category; }
    public String getLocation() { return location; }
    public void setLocation(String location) { this.location = location; }
    public String getAvailability() { return availability; }
    public void setAvailability(String availability) { this.availability = availability; }
    public String getDuration() { return duration; }
    public void setDuration(String duration) { this.duration = duration; }
    public int getPrice() { return price; }
    public void setPrice(int price) { this.price = price; }
    public String getPricingUnit() { return pricingUnit; }
    public void setPricingUnit(String pricingUnit) { this.pricingUnit = pricingUnit; }
    public int getCapacity() { return capacity; }
    public void setCapacity(int capacity) { this.capacity = capacity; }
    public int getCurrentBookings() { return currentBookings; }
    public void setCurrentBookings(int currentBookings) { this.currentBookings = currentBookings; }
    public String getStatus() { return status; }
    public void setStatus(String status) { this.status = status; }
    public String getServiceArea() { return serviceArea; }
    public void setServiceArea(String serviceArea) { this.serviceArea = serviceArea; }
    public String getProvider() { return provider; }
    public void setProvider(String provider) { this.provider = provider; }
    public String getServiceType() { return serviceType; }
    public void setServiceType(String serviceType) { this.serviceType = serviceType; }
    public String getDescription() { return description; }
    public void setDescription(String description) { this.description = description; }
    public String getInclusions() { return inclusions; }
    public void setInclusions(String inclusions) { this.inclusions = inclusions; }
    public List<String> getImageUrls() { return imageUrls; }
    public void setImageUrls(List<String> imageUrls) { this.imageUrls = imageUrls == null ? new ArrayList<>() : new ArrayList<>(imageUrls); }
    public long getCreatedAt() { return createdAt; }
    public void setCreatedAt(long createdAt) { this.createdAt = createdAt; }
    public long getUpdatedAt() { return updatedAt; }
    public void setUpdatedAt(long updatedAt) { this.updatedAt = updatedAt; }
    public List<File> getImageFiles() { return imageFiles; }
    public void setImageFiles(List<File> imageFiles) { this.imageFiles = imageFiles == null ? new ArrayList<>() : imageFiles; }
}
