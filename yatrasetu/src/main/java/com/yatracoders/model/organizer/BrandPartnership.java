package com.yatracoders.model.organizer;

/**
 * Represents an organizer's partnership with a brand.
 */
public class BrandPartnership {

    private String brandName;
    private String campaign;
    private String status;
    private String value;

    public BrandPartnership(
            String brandName,
            String campaign,
            String status,
            String value
    ) {
        this.brandName = brandName;
        this.campaign = campaign;
        this.status = status;
        this.value = value;
    }

    public String getBrandName() {
        return brandName;
    }

    public String getCampaign() {
        return campaign;
    }

    public String getStatus() {
        return status;
    }

    public String getValue() {
        return value;
    }

    public void setBrandName(String brandName) {
        this.brandName = brandName;
    }

    public void setCampaign(String campaign) {
        this.campaign = campaign;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    public void setValue(String value) {
        this.value = value;
    }
}
