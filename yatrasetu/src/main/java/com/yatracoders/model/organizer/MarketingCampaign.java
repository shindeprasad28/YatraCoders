package com.yatracoders.model.organizer;

/**
 * Represents an organizer marketing campaign.
 */
public class MarketingCampaign {

    private String name;
    private String platform;
    private String status;
    private String reach;
    private String roi;
    private String goal;

    public MarketingCampaign(
            String name,
            String platform,
            String status,
            String reach,
            String roi,
            String goal
    ) {
        this.name = name;
        this.platform = platform;
        this.status = status;
        this.reach = reach;
        this.roi = roi;
        this.goal = goal;
    }

    public String getName() {
        return name;
    }

    public String getPlatform() {
        return platform;
    }

    public String getStatus() {
        return status;
    }

    public String getReach() {
        return reach;
    }

    public String getRoi() {
        return roi;
    }

    public String getGoal() {
        return goal;
    }

    public void setName(String name) {
        this.name = name;
    }

    public void setPlatform(String platform) {
        this.platform = platform;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    public void setReach(String reach) {
        this.reach = reach;
    }

    public void setRoi(String roi) {
        this.roi = roi;
    }

    public void setGoal(String goal) {
        this.goal = goal;
    }
}
