package com.yatracoders.view.partner;

import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.layout.FlowPane;
import javafx.scene.layout.HBox;
import javafx.scene.layout.Priority;
import javafx.scene.layout.VBox;

public class PartnerPortfolioView extends VBox {

    private final PartnerDashboard dashboard;

    public PartnerPortfolioView(PartnerDashboard dashboard) {

        this.dashboard = dashboard;

        setSpacing(20);
        setPadding(new Insets(24, 32, 80, 36));

        buildUI();
    }

    private void buildUI() {

        // =====================================================
        // HEADER
        // =====================================================

        VBox header = new VBox(5);

        Label title = PartnerDashboard.label(
                "My Portfolio",
                24,
                PartnerDashboard.WHITE,
                true
        );

        Label subtitle = PartnerDashboard.label(
                "Showcase your work, experience and completed projects.",
                13,
                PartnerDashboard.MUTED,
                false
        );

        header.getChildren().addAll(
                title,
                subtitle
        );

        // =====================================================
        // PROFILE SUMMARY
        // =====================================================

        VBox profileCard = PartnerDashboard.card();

        HBox profileRow = new HBox(16);

        profileRow.setAlignment(
                Pos.CENTER_LEFT
        );

        // Avatar
        Label avatarText = PartnerDashboard.label(
                "A",
                24,
                PartnerDashboard.WHITE,
                true
        );

        javafx.scene.layout.StackPane avatar =
                new javafx.scene.layout.StackPane();

        avatar.setPrefSize(
                72,
                72
        );

        avatar.setStyle(
                "-fx-background-color:" +
                PartnerDashboard.ORANGE +
                ";" +
                "-fx-background-radius:50%;"
        );

        avatar.getChildren().add(
                avatarText
        );

        VBox profileInfo = new VBox(5);

        profileInfo.getChildren().addAll(

                PartnerDashboard.label(
                        "Aniket Birajdar",
                        19,
                        PartnerDashboard.WHITE,
                        true
                ),

                PartnerDashboard.label(
                        "Travel Photographer • Trek Guide • Videographer",
                        12,
                        PartnerDashboard.MUTED,
                        false
                ),

                PartnerDashboard.label(
                        "Pune, Maharashtra • 4+ years experience",
                        11,
                        PartnerDashboard.MUTED,
                        false
                )
        );

        javafx.scene.layout.Region spacer =
                new javafx.scene.layout.Region();

        HBox.setHgrow(
                spacer,
                Priority.ALWAYS
        );

        Button editProfile =
                PartnerDashboard.outlineButton(
                        "Edit Profile"
                );

        editProfile.setOnAction(
                e -> dashboard.showProfile()
        );

        profileRow.getChildren().addAll(
                avatar,
                profileInfo,
                spacer,
                editProfile
        );

        profileCard.getChildren().add(
                profileRow
        );

        // =====================================================
        // PORTFOLIO STATS
        // =====================================================

        HBox stats = new HBox(14);

        stats.getChildren().addAll(

                PartnerDashboard.statCard(
                        "PROJECTS",
                        "32",
                        "Completed projects"
                ),

                PartnerDashboard.statCard(
                        "ORGANIZERS",
                        "14",
                        "Organizer collaborations"
                ),

                PartnerDashboard.statCard(
                        "BRANDS",
                        "07",
                        "Brand collaborations"
                ),

                PartnerDashboard.statCard(
                        "RATING",
                        "4.9",
                        "Average client rating"
                )
        );

        // =====================================================
        // PORTFOLIO ACTIONS
        // =====================================================

        HBox actionRow = new HBox(10);

        Button addProject =
                PartnerDashboard.primaryButton(
                        "+ Add Portfolio Project"
                );

        Button manageServices =
                PartnerDashboard.outlineButton(
                        "Manage Services"
                );

        addProject.setOnAction(
                e -> showAddProjectMessage()
        );

        manageServices.setOnAction(
                e -> dashboard.showServices()
        );

        actionRow.getChildren().addAll(
                addProject,
                manageServices
        );

        // =====================================================
        // PROJECTS HEADER
        // =====================================================

        HBox projectsHeader = new HBox();

        VBox projectTitle = new VBox(4);

        projectTitle.getChildren().addAll(

                PartnerDashboard.label(
                        "Featured Work",
                        19,
                        PartnerDashboard.WHITE,
                        true
                ),

                PartnerDashboard.label(
                        "Your best work visible to organizers and brands.",
                        11,
                        PartnerDashboard.MUTED,
                        false
                )
        );

        javafx.scene.layout.Region projectSpacer =
                new javafx.scene.layout.Region();

        HBox.setHgrow(
                projectSpacer,
                Priority.ALWAYS
        );

        Label count =
                PartnerDashboard.label(
                        "6 Projects",
                        11,
                        PartnerDashboard.MUTED,
                        true
                );

        projectsHeader.getChildren().addAll(
                projectTitle,
                projectSpacer,
                count
        );

        // =====================================================
        // PROJECT GRID
        // =====================================================

        FlowPane projectGrid = new FlowPane();

        projectGrid.setHgap(14);
        projectGrid.setVgap(14);

        projectGrid.getChildren().addAll(

                projectCard(
                        "Himalayan Trek",
                        "Travel Photography",
                        "Manali • Himachal Pradesh",
                        "Organizer Project"
                ),

                projectCard(
                        "MountainPro Campaign",
                        "Brand Photography",
                        "Ladakh • India",
                        "Brand Collaboration"
                ),

                projectCard(
                        "Spiti Valley Adventure",
                        "Travel Video",
                        "Spiti • Himachal Pradesh",
                        "Organizer Project"
                ),

                projectCard(
                        "Western Ghats Trails",
                        "Trek Guide",
                        "Maharashtra • India",
                        "Organizer Project"
                ),

                projectCard(
                        "Adventure Gear Campaign",
                        "Product Photography",
                        "Mumbai • Maharashtra",
                        "Brand Collaboration"
                ),

                projectCard(
                        "Travel Reels Collection",
                        "Short-form Video",
                        "Goa • India",
                        "Brand Collaboration"
                )
        );

        // =====================================================
        // SKILLS
        // =====================================================

        VBox skillsCard = PartnerDashboard.card();

        skillsCard.getChildren().add(
                PartnerDashboard.label(
                        "Skills & Expertise",
                        18,
                        PartnerDashboard.WHITE,
                        true
                )
        );

        FlowPane skills = new FlowPane();

        skills.setHgap(8);
        skills.setVgap(8);

        skills.getChildren().addAll(

                skill("Travel Photography"),
                skill("Drone Photography"),
                skill("Videography"),
                skill("Travel Reels"),
                skill("Trek Guiding"),
                skill("Adventure Photography"),
                skill("Photo Editing"),
                skill("Video Editing"),
                skill("Content Creation"),
                skill("Brand Campaigns")
        );

        skillsCard.getChildren().add(
                skills
        );

        // =====================================================
        // EXPERIENCE
        // =====================================================

        VBox experienceCard = PartnerDashboard.card();

        experienceCard.getChildren().add(

                PartnerDashboard.label(
                        "Experience",
                        18,
                        PartnerDashboard.WHITE,
                        true
                )
        );

        experienceCard.getChildren().addAll(

                experienceRow(
                        "Travel Photographer",
                        "Independent",
                        "2022 - Present",
                        "Travel photography, destination shoots and adventure campaigns."
                ),

                experienceRow(
                        "Trek Guide",
                        "Himalayan Adventures",
                        "2021 - Present",
                        "Leading small and medium trekking groups across Himalayan routes."
                ),

                experienceRow(
                        "Brand Content Creator",
                        "Freelance",
                        "2023 - Present",
                        "Creating visual campaigns, reels and product content for travel brands."
                )
        );

        // =====================================================
        // ADD TO PAGE
        // =====================================================

        getChildren().addAll(
                header,
                profileCard,
                stats,
                actionRow,
                projectsHeader,
                projectGrid,
                skillsCard,
                experienceCard
        );
    }

    // =========================================================
    // PROJECT CARD
    // =========================================================

    private VBox projectCard(
            String projectName,
            String category,
            String location,
            String type
    ) {

        VBox card = new VBox(8);

        card.setPrefWidth(300);
        card.setMinHeight(190);

        card.setPadding(
                new Insets(14)
        );

        card.setStyle(
                "-fx-background-color:" +
                PartnerDashboard.CARD +
                ";" +
                "-fx-background-radius:16;" +
                "-fx-border-color:" +
                PartnerDashboard.BORDER +
                ";" +
                "-fx-border-radius:16;"
        );

        javafx.scene.layout.StackPane imageBox =
                new javafx.scene.layout.StackPane();

        imageBox.setPrefHeight(105);

        imageBox.setStyle(
                "-fx-background-color:#172B21;" +
                "-fx-background-radius:12;"
        );

        Label imageText =
                PartnerDashboard.label(
                        "PROJECT IMAGE",
                        11,
                        PartnerDashboard.MUTED,
                        true
                );

        imageBox.getChildren().add(
                imageText
        );

        Label name =
                PartnerDashboard.label(
                        projectName,
                        14,
                        PartnerDashboard.WHITE,
                        true
                );

        Label categoryLabel =
                PartnerDashboard.label(
                        category,
                        11,
                        PartnerDashboard.ORANGE,
                        true
                );

        Label locationLabel =
                PartnerDashboard.label(
                        location,
                        10,
                        PartnerDashboard.MUTED,
                        false
                );

        Label typeLabel =
                PartnerDashboard.label(
                        type,
                        10,
                        PartnerDashboard.MUTED,
                        false
                );

        card.getChildren().addAll(
                imageBox,
                name,
                categoryLabel,
                locationLabel,
                typeLabel
        );

        return card;
    }

    // =========================================================
    // SKILL
    // =========================================================

    private Label skill(
            String text
    ) {

        Label label =
                PartnerDashboard.label(
                        text,
                        11,
                        PartnerDashboard.WHITE,
                        true
                );

        label.setPadding(
                new Insets(8, 12, 8, 12)
        );

        label.setStyle(
                "-fx-background-color:" +
                PartnerDashboard.CARD_2 +
                ";" +
                "-fx-text-fill:" +
                PartnerDashboard.WHITE +
                ";" +
                "-fx-background-radius:20;" +
                "-fx-border-color:" +
                PartnerDashboard.BORDER +
                ";" +
                "-fx-border-radius:20;"
        );

        return label;
    }

    // =========================================================
    // EXPERIENCE ROW
    // =========================================================

    private VBox experienceRow(
            String role,
            String company,
            String duration,
            String description
    ) {

        VBox row = new VBox(4);

        Label roleLabel =
                PartnerDashboard.label(
                        role,
                        13,
                        PartnerDashboard.WHITE,
                        true
                );

        Label companyLabel =
                PartnerDashboard.label(
                        company +
                        " • " +
                        duration,
                        11,
                        PartnerDashboard.ORANGE,
                        true
                );

        Label descriptionLabel =
                PartnerDashboard.label(
                        description,
                        11,
                        PartnerDashboard.MUTED,
                        false
                );

        row.getChildren().addAll(
                roleLabel,
                companyLabel,
                descriptionLabel
        );

        return row;
    }

    // =========================================================
    // ADD PROJECT MESSAGE
    // =========================================================

    private void showAddProjectMessage() {

        javafx.scene.control.Alert alert =
                new javafx.scene.control.Alert(
                        javafx.scene.control.Alert.AlertType.INFORMATION
                );

        alert.setTitle(
                "Portfolio"
        );

        alert.setHeaderText(
                "Add Portfolio Project"
        );

        alert.setContentText(
                "Portfolio project form will be added here."
        );

        alert.showAndWait();
    }
}