package com.yatracoders.view.organizer;

import com.yatracoders.view.HomeStage;

import com.yatracoders.view.Login;
import com.yatracoders.view.common.ExploreProfileView;
import javafx.scene.Scene;

public class OrganizerExploreProfileView {

    private Scene scene;

    public Scene getOrganizerExploreProfileViewScene(
            String profileId,
            String name,
            String type,
            String category,
            String location,
            String description,
            Runnable callback
    ) {

        String safeProfileId = safe(profileId, "");
        String safeName = safe(name, "Profile");
        String safeType = safe(type, "Partner");
        String safeCategory = safe(category, "Not specified");
        String safeLocation = safe(location, "Not specified");
        String safeDescription = safe(
                description,
                "No description available."
        );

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
                        )
                );

        scene = new ExploreProfileView()
                .getExploreProfileViewScene(
                        "Organizer",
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

        OrganizerChatView.openChatFromProfile(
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

        if (safeType.contains("PARTNER")
                || safeType.contains("SERVICE")) {

            return category
                    + " services, availability, pricing and collaboration.";
        }

        return category
                + " services and collaboration opportunities.";
    }

    private void openExplore() {

        if (HomeStage.homeStage == null) {
            return;
        }

        HomeStage.homeStage.setScene(
                new OrganizerExploreServices_Brands()
                        .getExploreViewScene(
                                () -> showCurrentScene()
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
                        new OrganizerDashboard(key)
                                .getOrganizerDashboardScene(
                                        () -> showCurrentScene()
                                )
                );
                break;

            case "Trips":
                HomeStage.homeStage.setScene(
                        new OrganizerTripsView()
                                .getOrganizerTripsViewScene(
                                        () -> showCurrentScene()
                                )
                );
                break;

            case "Explore Services & Brands":
                openExplore();
                break;

            case "Chat":
                HomeStage.homeStage.setScene(
                        new OrganizerChatView()
                                .getOrganizerChatViewScene(
                                        () -> showCurrentScene()
                                )
                );
                break;

            case "Subscription":
                HomeStage.homeStage.setScene(
                        new OrganizerSubscriptionView()
                                .getOrganizerSubscriptionViewScene(
                                        () -> showCurrentScene()
                                )
                );
                break;

            case "Profile":
                HomeStage.homeStage.setScene(
                        new OrganizerProfileView()
                                .getOrganizerProfileViewScene(
                                        () -> showCurrentScene()
                                )
                );
                break;

            case "Notification":
                HomeStage.homeStage.setScene(
                        new OrganizerNotificationView()
                                .getOrganizerNotificationViewScene(
                                        () -> showCurrentScene()
                                )
                );
                break;

            case "Support":
                HomeStage.homeStage.setScene(
                        new OrganizerSupportView()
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
