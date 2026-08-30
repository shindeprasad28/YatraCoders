package com.yatracoders.view.traveler;

import com.yatracoders.view.Login;
import com.yatracoders.view.common.ExploreProfileView;
import javafx.scene.Scene;

public class OrganizerProfileView {


private Scene scene;

private final String profileId;
private final String name;
private final String type;
private final String category;
private final String location;
private final String description;
private final String services;

private final Runnable callBackScene;

// =========================================================
// CONSTRUCTOR
// =========================================================

public OrganizerProfileView(
        String profileId,
        String name,
        String type,
        String category,
        String location,
        String description,
        String services,
        Runnable callBackScene
) {

    this.profileId = safe(profileId, "");
    this.name = safe(name, "Profile");
    this.type = safe(type, "Organizer");
    this.category = safe(category, "Not specified");
    this.location = safe(location, "Not specified");
    this.description = safe(
            description,
            "No description available."
    );
    this.services = safe(
            services,
            "No services available."
    );

    this.callBackScene = callBackScene;
}

// =========================================================
// CREATE PROFILE SCENE
// =========================================================

public Scene getOrganizerProfileViewScene() {

    ExploreProfileView.ProfileData profileData =
            new ExploreProfileView.ProfileData(
                    profileId,
                    name,
                    type,
                    category,
                    location,
                    description,
                    services
            );

    scene = new ExploreProfileView()
            .getExploreProfileViewScene(
                    "Traveler",
                    "Explore",
                    profileData,
                    this::openBack,
                    this::openChat,
                    this::navigate
            );

    return scene;
}

// =========================================================
// BACK
// =========================================================

private void openBack() {

    if (callBackScene != null) {
        callBackScene.run();
        return;
    }

    if (Login.homeStage != null) {

        Login.homeStage.setScene(
                new ExploreView()
                        .getExploreViewScene(
                                this::showCurrentScene
                        )
        );
    }
}

// =========================================================
// CHAT WITH SELECTED PROFILE
// =========================================================

private void openChat() {

    if (Login.homeStage == null) {
        return;
    }

    Login.homeStage.setScene(
            new ChatView()
                    .getChatViewScene(
                            () -> showCurrentScene()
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
                    new TravelerDashboard()
                            .getTravelerDashboardScene(
                                    this::showCurrentScene
                            )
            );
            break;

        case "Explore":

            Login.homeStage.setScene(
                    new ExploreView()
                            .getExploreViewScene(
                                    this::showCurrentScene
                            )
            );
            break;

        case "My Bookings":

            Login.homeStage.setScene(
                    new MyBookingsView()
                            .getMyBookingsViewScene(
                                    this::showCurrentScene
                            )
            );
            break;

        case "Marketplace":

            Login.homeStage.setScene(
                    new MarketplaceView()
                            .getMarketplaceViewScene(
                                    this::showCurrentScene
                            )
            );
            break;

        case "Chat":

            Login.homeStage.setScene(
                    new ChatView()
                            .getChatViewScene(
                                    this::showCurrentScene
                            )
            );
            break;

        case "Map":

            Login.homeStage.setScene(
                    new MapView()
                            .getMapViewScene(
                                    this::showCurrentScene
                            )
            );
            break;

        case "AI Assistant":

            Login.homeStage.setScene(
                    new AIAssistantView()
                            .getAIAssistantViewScene(
                                    this::showCurrentScene
                            )
            );
            break;

        case "Support":

            Login.homeStage.setScene(
                    new SupportView()
                            .getSupportViewScene(
                                    this::showCurrentScene
                            )
            );
            break;

        case "Profile":

            Login.homeStage.setScene(
                    new TravelerProfileView()
                            .getTravelerProfileViewScene(
                                    this::showCurrentScene
                            )
            );
            break;

        case "Notification":

            Login.homeStage.setScene(
                    new TravelerNotificationView()
                            .getTravelerNotificationViewScene(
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
// RETURN TO CURRENT PROFILE
// =========================================================

private void showCurrentScene() {

    if (
            Login.homeStage != null
                    && scene != null
    ) {

        Login.homeStage.setScene(scene);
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
                    || value.trim().isEmpty()
    ) {

        return defaultValue;
    }

    return value.trim();
}

}
