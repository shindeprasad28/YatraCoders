package com.yatracoders.view.brand;

import com.yatracoders.view.HomeStage;

import com.yatracoders.view.Login;
import com.yatracoders.view.common.ExploreProfileView;
import javafx.scene.Scene;

public class BrandExploreProfileView {

    private Scene scene;

    public Scene getBrandExploreProfileViewScene(
            String profileId, String name, String type, String category,
            String location, String description, Runnable callback) {
        return buildScene(null, profileId, name, type, category, location, description, callback);
    }

    // Overloaded method: accepts profile image path from Explore cards.
    public Scene getBrandExploreProfileViewScene(
            String profileImageUrl,
            String profileId, String name, String type, String category,
            String location, String description, Runnable callback) {
        return buildScene(profileImageUrl, profileId, name, type, category, location, description, callback);
    }

    private Scene buildScene(
        String profileImageUrl,
            String profileId, String name, String type, String category,
            String location, String description, Runnable callback) {

        String safeProfileId = safe(profileId, "");
        String safeName = safe(name, "Profile");
        String safeType = safe(type, "Organizer");
        String safeCategory = safe(category, "Not specified");
        String safeLocation = safe(location, "Not specified");
        String safeDescription = safe(description, "No description available.");

       ExploreProfileView.ProfileData profileData =
        new ExploreProfileView.ProfileData(
                safeProfileId,
                safeName,
                safeType,
                safeCategory,
                safeLocation,
                safeDescription,
                createServiceText(safeType, safeCategory),
                profileImageUrl
        );

        scene = new ExploreProfileView().getExploreProfileViewScene(
                "Brand",
                "Explore Organizer & Partner",
                profileData,
                () -> openBack(callback),
                () -> openChat(safeName, safeType, safeCategory, safeProfileId),
                this::navigate
        );

        return scene;
    }

    private void openBack(Runnable callback) {
        if (callback != null) {
            callback.run();
            return;
        }
        openExplore();
    }

    private void openChat(String name, String type, String category, String profileId) {
        BrandChatView.openChatFromProfile(name, type, category, profileId);
    }

    private String createServiceText(String type, String category) {
        String safeType = type == null ? "" : type.toUpperCase();

        if (safeType.contains("ORGANIZER")) {
            return category + " trips, travel campaigns and collaboration opportunities.";
        }
        if (safeType.contains("PARTNER")) {
            return category + " services, business support and partnership opportunities.";
        }
        return category + " services and collaboration opportunities.";
    }

    private void openExplore() {
        if (HomeStage.homeStage == null) return;

        HomeStage.homeStage.setScene(
                new BrandExploreOrganizersPartners().getBrandExploreScene(
                        () -> {
                            if (scene != null) HomeStage.homeStage.setScene(scene);
                        }
                )
        );
    }

    private void navigate(String key) {
        if (HomeStage.homeStage == null) return;

        switch (key) {
            case "Dashboard":
                HomeStage.homeStage.setScene(new BrandDashboard()
                        .getBrandDashboardScene(this::showCurrentScene));
                break;
            case "Explore Organizer & Partner":
                openExplore();
                break;
            case "Chat":
                HomeStage.homeStage.setScene(new BrandChatView()
                        .getBrandChatViewScene(this::showCurrentScene));
                break;
            case "Subscription":
                HomeStage.homeStage.setScene(new BrandSubscriptionView()
                        .getBrandSubscriptionViewScene(this::showCurrentScene));
                break;
            case "Profile":
                HomeStage.homeStage.setScene(new BrandProfileView()
                        .getBrandProfileViewScene(this::showCurrentScene));
                break;
            case "Notification":
                HomeStage.homeStage.setScene(new BrandNotificationView()
                        .getBrandNotificationViewScene(this::showCurrentScene));
                break;
            case "Support":
                HomeStage.homeStage.setScene(new BrandSupportView()
                        .getSupportViewScene(this::showCurrentScene));
                break;
            case "Logout":
                Login.logout();
                break;
            default:
                break;
        }
    }

    private void showCurrentScene() {
        if (HomeStage.homeStage != null && scene != null) {
            HomeStage.homeStage.setScene(scene);
        }
    }

    private String safe(String value, String defaultValue) {
        if (value == null || value.trim().isEmpty()) return defaultValue;
        return value.trim();
    }
}
