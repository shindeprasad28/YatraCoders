package com.yatracoders.model.organizer;

/**
 * Represents an AI or automation tool available
 * inside the Organizer Marketing & Brands workspace.
 */
public class MarketingTool {

    private String name;
    private String description;
    private String action;
    private boolean proFeature;

    public MarketingTool(
            String name,
            String description,
            String action,
            boolean proFeature
    ) {
        this.name = name;
        this.description = description;
        this.action = action;
        this.proFeature = proFeature;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public String getAction() {
        return action;
    }

    public void setAction(String action) {
        this.action = action;
    }

    public boolean isProFeature() {
        return proFeature;
    }

    public void setProFeature(boolean proFeature) {
        this.proFeature = proFeature;
    }
}
