package com.yatracoders.view.brand;

import com.yatracoders.view.Login;
import com.yatracoders.view.common.ExploreProfileView;

import javafx.scene.Scene;

public class BrandExploreProfileView {

    private Scene scene;

    // =========================================================
    // SCENE
    // =========================================================

    public Scene getBrandExploreProfileViewScene(
            String profileId,
            String name,
            String type,
            String category,
            String location,
            String description,
            Runnable callback
    ) {

        String safeProfileId =
                safe(
                        profileId,
                        ""
                );

        String safeName =
                safe(
                        name,
                        "Profile"
                );

        String safeType =
                safe(
                        type,
                        "Organizer"
                );

        String safeCategory =
                safe(
                        category,
                        "Not specified"
                );

        String safeLocation =
                safe(
                        location,
                        "Not specified"
                );

        String safeDescription =
                safe(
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

        scene =
                new ExploreProfileView()
                        .getExploreProfileViewScene(
                                "Brand",
                                "Explore Organizer & Partner",
                                profileData,
                                () -> openBack(
                                        callback
                                ),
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

    // =========================================================
    // BACK
    // =========================================================

    private void openBack(
            Runnable callback
    ) {

        if (callback != null) {

            callback.run();

            return;
        }

        openExplore();
    }

    // =========================================================
    // OPEN CHAT
    // =========================================================

    private void openChat(
            String name,
            String type,
            String category,
            String profileId
    ) {

        BrandChatView.openChatFromProfile(
                name,
                type,
                category,
                profileId
        );
    }

    // =========================================================
    // SERVICE TEXT
    // =========================================================

    private String createServiceText(
            String type,
            String category
    ) {

        String safeType =
                type == null
                        ? ""
                        : type.toUpperCase();

        if (
                safeType.contains(
                        "ORGANIZER"
                )
        ) {

            return category +
                    " trips, travel campaigns and collaboration opportunities.";
        }

        if (
                safeType.contains(
                        "PARTNER"
                )
        ) {

            return category +
                    " services, business support and partnership opportunities.";
        }

        return category +
                " services and collaboration opportunities.";
    }

    // =========================================================
    // OPEN EXPLORE
    // =========================================================

    private void openExplore() {

        if (Login.homeStage == null) {
            return;
        }

        Login.homeStage.setScene(
                new BrandExploreOrganizersPartners()
                        .getBrandExploreScene(
                                () -> {
                                    if (scene != null) {

                                        Login.homeStage.setScene(
                                                scene
                                        );
                                    }
                                }
                        )
        );
    }

    // =========================================================
    // NAVIGATION
    // =========================================================

    private void navigate(
            String key
    ) {

        if (Login.homeStage == null) {
            return;
        }

        switch (key) {

            case "Dashboard":

                Login.homeStage.setScene(
                        new BrandDashboard()
                                .getBrandDashboardScene(
                                        this::showCurrentScene
                                )
                );

                break;

            case "Products / Campaigns":

                Login.homeStage.setScene(
                        new BrandProductsCampaignsView()
                                .getBrandProductsCampaignsViewScene(
                                        this::showCurrentScene
                                )
                );

                break;

            case "Explore Organizer & Partner":

                openExplore();

                break;

            case "Chat":

                Login.homeStage.setScene(
                        new BrandChatView()
                                .getBrandChatViewScene(
                                        this::showCurrentScene
                                )
                );

                break;

            case "Subscription":

                Login.homeStage.setScene(
                        new BrandSubscriptionView()
                                .getBrandSubscriptionViewScene(
                                        this::showCurrentScene
                                )
                );

                break;

            case "Profile":

                Login.homeStage.setScene(
                        new BrandProfileView()
                                .getBrandProfileViewScene(
                                        this::showCurrentScene
                                )
                );

                break;

            case "Notification":

                Login.homeStage.setScene(
                        new BrandNotificationView()
                                .getBrandNotificationViewScene(
                                        this::showCurrentScene
                                )
                );

                break;

            case "Support":

                Login.homeStage.setScene(
                        new BrandSupportView()
                                .getSupportViewScene(
                                        this::showCurrentScene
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

    // =========================================================
    // SHOW CURRENT SCENE
    // =========================================================

    private void showCurrentScene() {

        if (
                Login.homeStage != null
                        &&
                        scene != null
        ) {

            Login.homeStage.setScene(
                    scene
            );
        }
    }

    // =========================================================
    // SAFE VALUE
    // =========================================================

    private String safe(
            String value,
            String defaultValue
    ) {

        if (
                value == null
                        ||
                        value.trim().isEmpty()
        ) {

            return defaultValue;
        }

        return value.trim();
    }
}