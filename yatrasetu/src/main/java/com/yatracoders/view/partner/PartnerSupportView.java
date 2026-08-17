package com.yatracoders.view.partner;

import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.control.*;
import javafx.scene.layout.*;

public class PartnerSupportView extends VBox {

    private final PartnerDashboard dashboard;

    public PartnerSupportView(PartnerDashboard dashboard) {

        this.dashboard = dashboard;

        setSpacing(18);
        setPadding(new Insets(24, 32, 80, 36));

        buildUI();
    }

    private void buildUI() {

        // =====================================================
        // HEADER
        // =====================================================

        VBox header = new VBox(5);

        Label title = PartnerDashboard.label(
                "Partner Support",
                24,
                PartnerDashboard.WHITE,
                true
        );

        Label subtitle = PartnerDashboard.label(
                "Get help with your services, requests, projects and account.",
                12,
                PartnerDashboard.MUTED,
                false
        );

        header.getChildren().addAll(
                title,
                subtitle
        );

        // =====================================================
        // SUPPORT OPTIONS
        // =====================================================

        HBox options = new HBox(14);

        VBox serviceHelp = supportCard(
                "Service Help",
                "Need help creating, editing or managing your services?",
                "Manage Services",
                e -> dashboard.showServices()
        );

        VBox requestHelp = supportCard(
                "Requests & Collaborations",
                "Get help with organizer and brand requests.",
                "View Requests",
                e -> dashboard.showRequests()
        );

        VBox accountHelp = supportCard(
                "Account & Profile",
                "Manage your partner information and account details.",
                "Open Profile",
                e -> dashboard.showProfile()
        );

        HBox.setHgrow(
                serviceHelp,
                Priority.ALWAYS
        );

        HBox.setHgrow(
                requestHelp,
                Priority.ALWAYS
        );

        HBox.setHgrow(
                accountHelp,
                Priority.ALWAYS
        );

        options.getChildren().addAll(
                serviceHelp,
                requestHelp,
                accountHelp
        );

        // =====================================================
        // FAQ
        // =====================================================

        VBox faqCard = PartnerDashboard.card();

        faqCard.getChildren().add(
                PartnerDashboard.label(
                        "Frequently Asked Questions",
                        18,
                        PartnerDashboard.WHITE,
                        true
                )
        );

        faqCard.getChildren().addAll(

                faq(
                        "How can I approach an organizer?",
                        "Open the organizer discovery section, select an organizer and send your service proposal."
                ),

                faq(
                        "Can I provide services to brands?",
                        "Yes. Partners can offer eligible services such as photography, videography, guiding and creative services to brands."
                ),

                faq(
                        "Can organizers approach me?",
                        "Yes. Organizers can send service or collaboration requests to your partner account."
                ),

                faq(
                        "How do I manage my services?",
                        "Use the Services section to add, edit, activate or deactivate the services you offer."
                ),

                faq(
                        "Where can I see collaboration requests?",
                        "Open the Requests section to review organizer and brand collaboration requests."
                )
        );

        // =====================================================
        // CONTACT SUPPORT
        // =====================================================

        VBox contactCard = PartnerDashboard.card();

        Label contactTitle = PartnerDashboard.label(
                "Still need help?",
                18,
                PartnerDashboard.WHITE,
                true
        );

        Label contactText = PartnerDashboard.label(
                "If you cannot find the answer you are looking for, contact YatraSetu support.",
                12,
                PartnerDashboard.MUTED,
                false
        );

        contactText.setWrapText(true);

        TextField subjectField = new TextField();

        subjectField.setPromptText(
                "Enter support subject"
        );

        subjectField.setStyle(
                PartnerDashboard.inputStyle()
        );

        TextArea messageArea = new TextArea();

        messageArea.setPromptText(
                "Describe your issue or question..."
        );

        messageArea.setPrefRowCount(5);
        messageArea.setWrapText(true);

        messageArea.setStyle(
                PartnerDashboard.inputStyle()
        );

        Button sendButton =
                PartnerDashboard.primaryButton(
                        "Send Support Request"
                );

        sendButton.setOnAction(
                e -> sendSupportRequest(
                        subjectField,
                        messageArea
                )
        );

        contactCard.getChildren().addAll(
                contactTitle,
                contactText,
                fieldLabel(
                        "Subject"
                ),
                subjectField,
                fieldLabel(
                        "Message"
                ),
                messageArea,
                sendButton
        );

        // =====================================================
        // CLOSE
        // =====================================================

        HBox bottom = new HBox();

        bottom.setAlignment(
                Pos.CENTER_RIGHT
        );

        Button close =
                PartnerDashboard.outlineButton(
                        "Close"
                );

        close.setOnAction(
                e -> dashboard.showHome()
        );

        bottom.getChildren().add(
                close
        );

        // =====================================================
        // ADD
        // =====================================================

        getChildren().addAll(
                header,
                options,
                faqCard,
                contactCard,
                bottom
        );
    }

    // =========================================================
    // SUPPORT CARD
    // =========================================================

    private VBox supportCard(
            String title,
            String description,
            String buttonText,
            javafx.event.EventHandler<javafx.event.ActionEvent> action
    ) {

        VBox card = PartnerDashboard.card();

        Label titleLabel = PartnerDashboard.label(
                title,
                15,
                PartnerDashboard.WHITE,
                true
        );

        Label descriptionLabel = PartnerDashboard.label(
                description,
                11,
                PartnerDashboard.MUTED,
                false
        );

        descriptionLabel.setWrapText(true);

        Button button =
                PartnerDashboard.outlineButton(
                        buttonText
                );

        button.setOnAction(action);

        card.getChildren().addAll(
                titleLabel,
                descriptionLabel,
                button
        );

        return card;
    }

    // =========================================================
    // FAQ
    // =========================================================

    private VBox faq(
            String question,
            String answer
    ) {

        VBox box = new VBox(5);

        box.setPadding(
                new Insets(10, 0, 10, 0)
        );

        Label q = PartnerDashboard.label(
                question,
                13,
                PartnerDashboard.WHITE,
                true
        );

        Label a = PartnerDashboard.label(
                answer,
                11,
                PartnerDashboard.MUTED,
                false
        );

        a.setWrapText(true);

        box.getChildren().addAll(
                q,
                a
        );

        return box;
    }

    // =========================================================
    // FIELD LABEL
    // =========================================================

    private Label fieldLabel(
            String text
    ) {

        return PartnerDashboard.label(
                text,
                11,
                PartnerDashboard.MUTED,
                true
        );
    }

    // =========================================================
    // SEND SUPPORT REQUEST
    // =========================================================

    private void sendSupportRequest(
            TextField subjectField,
            TextArea messageArea
    ) {

        String subject =
                subjectField.getText().trim();

        String message =
                messageArea.getText().trim();

        if (subject.isEmpty()) {

            showAlert(
                    "Support",
                    "Please enter a support subject."
            );

            return;
        }

        if (message.isEmpty()) {

            showAlert(
                    "Support",
                    "Please describe your issue."
            );

            return;
        }

        showAlert(
                "Support Request Sent",
                "Your support request has been submitted successfully."
        );

        subjectField.clear();
        messageArea.clear();
    }

    // =========================================================
    // ALERT
    // =========================================================

    private void showAlert(
            String title,
            String message
    ) {

        Alert alert = new Alert(
                Alert.AlertType.INFORMATION
        );

        alert.setTitle(title);
        alert.setHeaderText(null);
        alert.setContentText(message);

        alert.showAndWait();
    }
}