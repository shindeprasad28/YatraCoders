package com.yatracoders.view.traveler;

import com.yatracoders.view.HomeStage;

import com.yatracoders.view.Login;
import com.yatracoders.dao.OrganizerDao;
import com.yatracoders.model.Organizer;
import com.yatracoders.view.common.ExploreProfileView;
import javafx.scene.Scene;

public class OrganizerProfileView {


private Scene scene;

private final String profileId;
private String name;
private String type;
private String category;
private String location;
private String description;
private String services;
private final OrganizerDao organizerDao = new OrganizerDao();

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
// LOAD ORGANIZER FROM FIRESTORE
// =========================================================

private void loadOrganizerProfile() {

    if (profileId == null || profileId.trim().isEmpty()) {
        return;
    }

    Organizer organizer = organizerDao.getByUid(profileId);

    if (organizer == null) {
        return;
    }

    name = safe(
            organizer.getOrganizationName(),
            safe(organizer.getOwnerName(), name)
    );

    type = "Organizer";

    category = safe(
            organizer.getSpecialization(),
            safe(organizer.getOrganizationType(), category)
    );

    location = safe(
            organizer.getLocation(),
            location
    );

    description = safe(
            organizer.getBio(),
            description
    );

    StringBuilder serviceText = new StringBuilder();

    if (organizer.getOrganizationType() != null
            && !organizer.getOrganizationType().trim().isEmpty()) {
        serviceText.append(organizer.getOrganizationType().trim());
    }

    if (organizer.getExperience() != null
            && !organizer.getExperience().trim().isEmpty()) {
        if (serviceText.length() > 0) {
            serviceText.append(" • ");
        }
        serviceText.append(organizer.getExperience().trim());
    }

    if (serviceText.length() > 0) {
        services = serviceText.toString();
    }
}

// =========================================================
// CREATE PROFILE SCENE
// =========================================================

public Scene getOrganizerProfileViewScene() {

    loadOrganizerProfile();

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

    if (HomeStage.homeStage != null) {

        HomeStage.homeStage.setScene(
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

    if (HomeStage.homeStage == null) {
        return;
    }

    HomeStage.homeStage.setScene(
            new ChatView()
                    .getChatViewScene(
                            () -> showCurrentScene(),
                            profileId,
                            name
                    )
    );
}

// =========================================================
// NAVIGATION
// =========================================================

private void navigate(
        String key
) {

    if (HomeStage.homeStage == null) {
        return;
    }

    switch (key) {

        case "Dashboard":

            HomeStage.homeStage.setScene(
                    new TravelerDashboard()
                            .getTravelerDashboardScene(
                                    this::showCurrentScene
                            )
            );
            break;

        case "Explore":

            HomeStage.homeStage.setScene(
                    new ExploreView()
                            .getExploreViewScene(
                                    this::showCurrentScene
                            )
            );
            break;

        case "My Bookings":

            HomeStage.homeStage.setScene(
                    new MyBookingsView()
                            .getMyBookingsViewScene(
                                    this::showCurrentScene
                            )
            );
            break;

        case "Marketplace":

            HomeStage.homeStage.setScene(
                    new MarketplaceView()
                            .getMarketplaceViewScene(
                                    this::showCurrentScene
                            )
            );
            break;

        case "Chat":

            HomeStage.homeStage.setScene(
                    new ChatView()
                            .getChatViewScene(
                                    this::showCurrentScene
                            )
            );
            break;

        case "Map":

            HomeStage.homeStage.setScene(
                    new MapView()
                            .getMapViewScene(
                                    this::showCurrentScene
                            )
            );
            break;

        case "AI Assistant":

            HomeStage.homeStage.setScene(
                    new AIAssistantView()
                            .getAIAssistantViewScene(
                                    this::showCurrentScene
                            )
            );
            break;

        case "Support":

            HomeStage.homeStage.setScene(
                    new SupportView()
                            .getSupportViewScene(
                                    this::showCurrentScene
                            )
            );
            break;

        case "Profile":

            HomeStage.homeStage.setScene(
                    new TravelerProfileView()
                            .getTravelerProfileViewScene(
                                    this::showCurrentScene
                            )
            );
            break;

        case "Notification":

            HomeStage.homeStage.setScene(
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
            HomeStage.homeStage != null
                    && scene != null
    ) {

        HomeStage.homeStage.setScene(scene);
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
