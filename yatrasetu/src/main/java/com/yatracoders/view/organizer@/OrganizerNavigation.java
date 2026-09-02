package com.yatracoders.view.organizer;

import javafx.scene.Scene;

public class OrganizerNavigation {

    public void showHome(Scene previousScene) {
        OrganizerHomeView view = new OrganizerHomeView();
        Scene nextScene = view.getHomePageScene(
                () -> restore(previousScene)
        );
        Login.homeStage.setScene(nextScene);
    }

    public void showCreateTrek(Scene previousScene) {
        CreateTrekView view = new CreateTrekView();
        Scene nextScene = view.getCreateTrekViewScene(
                () -> restore(previousScene)
        );
        Login.homeStage.setScene(nextScene);
    }

    public void showMyTreks(Scene previousScene) {
        MyTreksView view = new MyTreksView();
        Scene nextScene = view.getMyTreksViewScene(
                () -> restore(previousScene)
        );
        Login.homeStage.setScene(nextScene);
    }

    public void showBookings(Scene previousScene) {
        OrganizerBookingsView view = new OrganizerBookingsView();
        Scene nextScene = view.getOrganizerBookingsViewScene(
                () -> restore(previousScene)
        );
        Login.homeStage.setScene(nextScene);
    }

    public void showCommunity(Scene previousScene) {
        OrganizerCommunityView view = new OrganizerCommunityView();
        Scene nextScene = view.getOrganizerCommunityViewScene(
                () -> restore(previousScene)
        );
        Login.homeStage.setScene(nextScene);
    }

    public void showRequests(Scene previousScene) {
        BrandRequestsView view = new BrandRequestsView();
        Scene nextScene = view.getBrandRequestsViewScene(
                () -> restore(previousScene)
        );
        Login.homeStage.setScene(nextScene);
    }

    public void showCustomNegotiations(Scene previousScene) {
        QuoteManagementView view = new QuoteManagementView();
        Scene nextScene = view.getQuoteManagementViewScene(
                () -> restore(previousScene)
        );
        Login.homeStage.setScene(nextScene);
    }

    public void showCustomRequests(Scene previousScene) {
        CustomTripRequestsView view = new CustomTripRequestsView();
        Scene nextScene = view.getCustomTripRequestsViewScene(
                () -> restore(previousScene)
        );
        Login.homeStage.setScene(nextScene);
    }


    public void showNotifications(Scene previousScene) {
        OrganizerNotificationView view =
                new OrganizerNotificationView();
        Scene nextScene =
                view.getOrganizerNotificationViewScene(
                        () -> restore(previousScene)
                );
        Login.homeStage.setScene(nextScene);
    }

    public void showOrganizerProfile(Scene previousScene) {
        OrganizerProfileView view =
                new OrganizerProfileView();
        Scene nextScene =
                view.getOrganizerProfileViewScene(
                        () -> restore(previousScene)
                );
        Login.homeStage.setScene(nextScene);
    }

    public void showFreelancerProfile(Scene previousScene) {
        FreelancerProfileView view = new FreelancerProfileView();
        Scene nextScene = view.getFreelancerProfileViewScene(
                () -> restore(previousScene)
        );
        Login.homeStage.setScene(nextScene);
    }

    public void showPrivateChats(Scene previousScene) {
        OrganizerChatsView view = new OrganizerChatsView();
        Scene nextScene = view.getOrganizerChatsViewScene(
                () -> restore(previousScene)
        );
        Login.homeStage.setScene(nextScene);
    }

    public void showChats(Scene previousScene) {
        showPrivateChats(previousScene);
    }

    public void showTripGroups(Scene previousScene) {
        TripGroupsView view = new TripGroupsView();
        Scene nextScene = view.getTripGroupsViewScene(
                () -> restore(previousScene)
        );
        Login.homeStage.setScene(nextScene);
    }

    public void showTripOperations(Scene previousScene) {
        TripOperationsView view = new TripOperationsView();
        Scene nextScene = view.getTripOperationsViewScene(
                () -> restore(previousScene)
        );
        Login.homeStage.setScene(nextScene);
    }

    public void showTripOperationsView(Scene previousScene) {
        showTripOperations(previousScene);
    }

    public void showMarketingView(Scene previousScene) {
        MarketingView view = new MarketingView();
        Scene nextScene = view.getMarketingViewScene(
                () -> restore(previousScene)
        );
        Login.homeStage.setScene(nextScene);
    }

    public void showBrandsPartners(Scene previousScene) {
        BrandsPartnersView view = new BrandsPartnersView();
        Scene nextScene = view.getBrandsPartnersViewScene(
                () -> restore(previousScene)
        );
        Login.homeStage.setScene(nextScene);
    }

    public void showMarketingBrands(Scene previousScene) {
        showMarketingView(previousScene);
    }

    public void showBrandProfile(Scene previousScene, String brandName) {
        BrandProfileView view = new BrandProfileView();

        view.setBrandName(
                brandName
        );

        Scene nextScene = view.getBrandProfileViewScene(
                () -> restore(previousScene)
        );

        Login.homeStage.setScene(nextScene);
    }

    public void showUserManagement(Scene previousScene) {
        UserManagementView view = new UserManagementView();
        Scene nextScene = view.getUserManagementViewScene(
                () -> restore(previousScene)
        );
        Login.homeStage.setScene(nextScene);
    }

    public void showCustomTripChat(
            Scene previousScene,
            String traveler,
            String destination,
            String group,
            String budget,
            String status
    ) {
        OrganizerChatsView view = new OrganizerChatsView();

        view.setSelectedTraveler(traveler);
        view.setSelectedDestination(destination);
        view.setSelectedGroup(group);
        view.setSelectedBudget(budget);
        view.setSelectedStatus(status);

        Scene nextScene = view.getOrganizerChatsViewScene(
                () -> restore(previousScene)
        );

        Login.homeStage.setScene(nextScene);
    }

    public void showBrands(Scene previousScene) {
        BrandDiscoveryView view = new BrandDiscoveryView();
        Scene nextScene = view.getBrandDiscoveryViewScene(
                () -> restore(previousScene)
        );
        Login.homeStage.setScene(nextScene);
    }

    public void showPartners(Scene previousScene) {
        FreelancerPartnersView view = new FreelancerPartnersView();
        Scene nextScene = view.getFreelancerPartnersViewScene(
                () -> restore(previousScene)
        );
        Login.homeStage.setScene(nextScene);
    }

    public void showSubscription(Scene previousScene) {
        SubscriptionView view = new SubscriptionView();
        Scene nextScene = view.getSubscriptionViewScene(
                () -> restore(previousScene)
        );
        Login.homeStage.setScene(nextScene);
    }

    public void showAnalytics(Scene previousScene) {
        OrganizerAnalyticsView view = new OrganizerAnalyticsView();
        Scene nextScene = view.getOrganizerAnalyticsViewScene(
                () -> restore(previousScene)
        );
        Login.homeStage.setScene(nextScene);
    }

    public void showSettings(Scene previousScene) {
        OrganizerSettingsView view = new OrganizerSettingsView();
        Scene nextScene = view.getOrganizerSettingsViewScene(
                () -> restore(previousScene)
        );
        Login.homeStage.setScene(nextScene);
    }

    public void showSupport(Scene previousScene) {
        OrganizerSupportView view = new OrganizerSupportView();
        Scene nextScene = view.getOrganizerSupportViewScene(
                () -> restore(previousScene)
        );
        Login.homeStage.setScene(nextScene);
    }

    public void showLogout(Scene previousScene) {
        OrganizerLogoutView view = new OrganizerLogoutView();
        Scene nextScene = view.getOrganizerLogoutViewScene(
                () -> restore(previousScene)
        );
        Login.homeStage.setScene(nextScene);
    }

    private void restore(Scene previousScene) {
        if (previousScene != null) {
            Login.homeStage.setScene(
                    previousScene
            );
        }
    }
}
