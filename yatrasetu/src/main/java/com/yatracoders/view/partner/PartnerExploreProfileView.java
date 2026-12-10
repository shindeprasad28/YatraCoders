package com.yatracoders.view.partner;

import com.yatracoders.view.HomeStage;
import com.yatracoders.view.Login;
import com.yatracoders.view.common.ExploreProfileView;
import javafx.scene.Scene;

public class PartnerExploreProfileView {

    private Scene scene;

    public Scene getPartnerExploreProfileViewScene(
            String profileId,
            String name,
            String type,
            String category,
            String location,
            String description,
            String profileImageUrl,
            Runnable callback
    ) {

        String safeProfileId = safe(profileId, "");
        String safeName = safe(name, "Profile");
        String safeType = safe(type, "Organizer");
        String safeCategory = safe(category, "Not specified");
        String safeLocation = safe(location, "Not specified");
        String safeDescription = safe(
                description,
                "No description available."
        );

        String safeProfileImageUrl = safe(profileImageUrl, "");

        ExploreProfileView.ProfileData profileData =
                new ExploreProfileView.ProfileData(
                        safeProfileId,
                        safeName,
                        safeType,
                        safeCategory,
                        safeLocation,
                        safeDescription,
                        createServiceText(
                                safeType,
                                safeCategory
                        ),
                        safeProfileImageUrl
                );

        scene = new ExploreProfileView()
                .getExploreProfileViewScene(
                        "Partner",
                        "Explore Services & Brands",
                        profileData,
                        () -> openBack(callback),
                        () -> openChat(
                                safeName,
                                safeType,
                                safeCategory,
                                safeProfileId
                        ),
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

    private void openChat(
            String name,
            String type,
            String category,
            String profileId
    ) {

        PartnerChatView.openChatFromProfile(
                name,
                type,
                category,
                profileId
        );
    }

    private String createServiceText(
            String type,
            String category
    ) {

        String safeType =
                type == null ? "" : type.toUpperCase();

        if (safeType.contains("BRAND")) {
            return category
                    + " products, campaigns and business collaboration.";
        }

        if (safeType.contains("ORGANIZER")) {
            return category
                    + " trips, travel planning and collaboration opportunities.";
        }

        return category
                + " services and collaboration opportunities.";
    }

    private void openExplore() {

        if (HomeStage.homeStage == null) {
            return;
        }

        HomeStage.homeStage.setScene(
                new PartnerExploreServices_Brands()
                        .getExploreViewScene(
                                () -> {
                                    if (scene != null) {
                                        HomeStage.homeStage.setScene(scene);
                                    }
                                }
                        )
        );
    }

    private void navigate(String key) {

        if (HomeStage.homeStage == null) {
            return;
        }

        switch (key) {

            case "Dashboard":
                HomeStage.homeStage.setScene(
                        new PartnerDashboard(key)
                                .getPartnerDashboardScene(
                                        () -> showCurrentScene()
                                )
                );
                break;

            case "Services":
                HomeStage.homeStage.setScene(
                        new PartnerServicesView()
                                .getPartnerServicesViewScene(
                                        () -> showCurrentScene()
                                )
                );
                break;

            case "Explore Services & Brands":
                openExplore();
                break;

            case "Chat":
                HomeStage.homeStage.setScene(
                        new PartnerChatView()
                                .getPartnerChatViewScene(
                                        () -> showCurrentScene()
                                )
                );
                break;

            case "Subscription":
                HomeStage.homeStage.setScene(
                        new PartnerSubscriptionView()
                                .getPartnerSubscriptionViewScene(
                                        () -> showCurrentScene()
                                )
                );
                break;

            case "Profile":
                HomeStage.homeStage.setScene(
                        new PartnerProfileView()
                                .getPartnerProfileViewScene(
                                        () -> showCurrentScene()
                                )
                );
                break;

            case "Notification":
                HomeStage.homeStage.setScene(
                        new PartnerNotificationView()
                                .getPartnerNotificationViewScene(
                                        () -> showCurrentScene()
                                )
                );
                break;

            case "Support":
                HomeStage.homeStage.setScene(
                        new PartnerSupportView()
                                .getSupportViewScene(
                                        () -> showCurrentScene()
                                )
                );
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

    private String safe(
            String value,
            String defaultValue
    ) {

        if (value == null || value.trim().isEmpty()) {
            return defaultValue;
        }

        return value.trim();
    }
}