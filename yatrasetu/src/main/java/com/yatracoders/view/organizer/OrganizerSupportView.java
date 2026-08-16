package com.yatracoders.view.organizer;

import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.control.*;
import javafx.scene.layout.*;

public class OrganizerSupportView extends VBox {

    private final OrganizerDashboard dashboard;

    private final TextField subjectField = new TextField();
    private final ComboBox<String> categoryBox = new ComboBox<>();
    private final TextArea messageArea = new TextArea();

    public OrganizerSupportView(OrganizerDashboard dashboard) {

        this.dashboard = dashboard;

        setSpacing(18);
        setPadding(new Insets(5));
        setFillWidth(true);

        buildUI();
    }

    private void buildUI() {

        Label smallTitle = OrganizerDashboard.label(
                "HELP CENTER",
                11,
                OrganizerDashboard.GREEN,
                true
        );

        Label title = OrganizerDashboard.label(
                "Support Center",
                30,
                OrganizerDashboard.WHITE,
                true
        );

        Label description = OrganizerDashboard.label(
                "Get help with your organizer account, treks, brands and travelers.",
                14,
                OrganizerDashboard.MUTED,
                false
        );

        VBox header = new VBox(5);

        header.getChildren().addAll(
                smallTitle,
                title,
                description
        );

        HBox topCards = new HBox(15);

        VBox faqCard = supportCard(
                "Frequently Asked Questions",
                "Find quick answers about your organizer account."
        );

        Button faqButton = OrganizerDashboard.outlineButton(
                "View FAQs"
        );

        faqButton.setOnAction(
                e -> showFAQs()
        );

        faqCard.getChildren().add(faqButton);

        VBox contactCard = supportCard(
                "Contact Support",
                "Need personal assistance? Create a support ticket."
        );

        Button contactButton = OrganizerDashboard.primaryButton(
                "Create Support Ticket"
        );

        contactButton.setOnAction(
                e -> subjectField.requestFocus()
        );

        contactCard.getChildren().add(
                contactButton
        );

        HBox.setHgrow(
                faqCard,
                Priority.ALWAYS
        );

        HBox.setHgrow(
                contactCard,
                Priority.ALWAYS
        );

        topCards.getChildren().addAll(
                faqCard,
                contactCard
        );

        VBox ticketCard = OrganizerDashboard.card();

        ticketCard.getChildren().add(
                OrganizerDashboard.label(
                        "Create Support Ticket",
                        18,
                        OrganizerDashboard.WHITE,
                        true
                )
        );

        categoryBox.getItems().addAll(
                "Account & Profile",
                "Treks",
                "Brand Partnerships",
                "Traveler Requests",
                "Payments",
                "Technical Issue",
                "Other"
        );

        categoryBox.setValue(
                "Technical Issue"
        );

        subjectField.setPromptText(
                "Enter issue subject"
        );

        messageArea.setPromptText(
                "Describe your issue in detail..."
        );

        messageArea.setPrefRowCount(7);
        messageArea.setWrapText(true);

        styleTextField(subjectField);
        styleComboBox(categoryBox);
        styleTextArea(messageArea);

        ticketCard.getChildren().addAll(
                field(
                        "Category",
                        categoryBox
                ),

                field(
                        "Subject",
                        subjectField
                ),

                field(
                        "Message",
                        messageArea
                )
        );

        Button submit = OrganizerDashboard.primaryButton(
                "Submit Support Ticket"
        );

        Button clear = OrganizerDashboard.outlineButton(
                "Clear"
        );

        submit.setOnAction(
                e -> submitTicket()
        );

        clear.setOnAction(
                e -> clearForm()
        );

        HBox ticketActions = new HBox(12);

        ticketActions.setAlignment(
                Pos.CENTER_LEFT
        );

        ticketActions.getChildren().addAll(
                submit,
                clear
        );

        ticketCard.getChildren().add(
                ticketActions
        );

        VBox contactInfo = OrganizerDashboard.card();

        contactInfo.getChildren().addAll(

                OrganizerDashboard.label(
                        "Support Information",
                        18,
                        OrganizerDashboard.WHITE,
                        true
                ),

                OrganizerDashboard.label(
                        "Email",
                        11,
                        OrganizerDashboard.MUTED,
                        true
                ),

                OrganizerDashboard.label(
                        "support@yatracoders.com",
                        13,
                        OrganizerDashboard.WHITE,
                        false
                ),

                OrganizerDashboard.label(
                        "Response Time",
                        11,
                        OrganizerDashboard.MUTED,
                        true
                ),

                OrganizerDashboard.label(
                        "Usually within 24 hours",
                        13,
                        OrganizerDashboard.WHITE,
                        false
                ),

                OrganizerDashboard.label(
                        "Availability",
                        11,
                        OrganizerDashboard.MUTED,
                        true
                ),

                OrganizerDashboard.label(
                        "Monday – Saturday, 9 AM – 7 PM",
                        13,
                        OrganizerDashboard.WHITE,
                        false
                )
        );

        Button back = OrganizerDashboard.outlineButton(
                "← Back to Dashboard"
        );

        back.setOnAction(
                e -> dashboard.showHome()
        );

        getChildren().addAll(
                header,
                topCards,
                ticketCard,
                contactInfo,
                back
        );
    }

    private VBox supportCard(
            String title,
            String description
    ) {

        VBox card = OrganizerDashboard.card();

        card.setSpacing(10);

        card.getChildren().addAll(

                OrganizerDashboard.label(
                        title,
                        17,
                        OrganizerDashboard.WHITE,
                        true
                ),

                OrganizerDashboard.label(
                        description,
                        12,
                        OrganizerDashboard.MUTED,
                        false
                )
        );

        return card;
    }

    private VBox field(
            String labelText,
            Control control
    ) {

        VBox box = new VBox(6);

        box.getChildren().addAll(

                OrganizerDashboard.label(
                        labelText,
                        11,
                        OrganizerDashboard.MUTED,
                        true
                ),

                control
        );

        return box;
    }

    private void styleTextField(
            TextField field
    ) {

        field.setPrefHeight(42);
        field.setMaxWidth(Double.MAX_VALUE);

        field.setStyle(
                "-fx-background-color:" + OrganizerDashboard.CARD_2 + ";"
                        + "-fx-text-fill:" + OrganizerDashboard.WHITE + ";"
                        + "-fx-prompt-text-fill:" + OrganizerDashboard.MUTED + ";"
                        + "-fx-border-color:#3A414A;"
                        + "-fx-border-radius:8;"
                        + "-fx-background-radius:8;"
                        + "-fx-padding:10;"
        );
    }

    private void styleComboBox(
            ComboBox<String> box
    ) {

        box.setPrefHeight(42);
        box.setMaxWidth(Double.MAX_VALUE);

        box.setStyle(
                "-fx-background-color:" + OrganizerDashboard.CARD_2 + ";"
                        + "-fx-border-color:#3A414A;"
                        + "-fx-border-radius:8;"
                        + "-fx-background-radius:8;"
        );
    }

    private void styleTextArea(
            TextArea area
    ) {

        area.setMaxWidth(Double.MAX_VALUE);

        area.setStyle(
                "-fx-control-inner-background:" + OrganizerDashboard.CARD_2 + ";"
                        + "-fx-text-fill:" + OrganizerDashboard.WHITE + ";"
                        + "-fx-prompt-text-fill:" + OrganizerDashboard.MUTED + ";"
                        + "-fx-border-color:#3A414A;"
                        + "-fx-border-radius:8;"
                        + "-fx-background-radius:8;"
                        + "-fx-padding:10;"
        );
    }

    private void submitTicket() {

        String subject = subjectField.getText().trim();
        String message = messageArea.getText().trim();

        if (subject.isEmpty()) {

            showAlert(
                    "Please enter a subject."
            );

            subjectField.requestFocus();

            return;
        }

        if (message.isEmpty()) {

            showAlert(
                    "Please describe your issue."
            );

            messageArea.requestFocus();

            return;
        }

        Alert alert = new Alert(
                Alert.AlertType.INFORMATION
        );

        alert.setTitle(
                "Support Ticket"
        );

        alert.setHeaderText(
                "Ticket Submitted Successfully"
        );

        alert.setContentText(
                "Your support request has been submitted.\n\n"
                        + "Category: " + categoryBox.getValue()
                        + "\nSubject: " + subject
                        + "\n\nOur support team will contact you soon."
        );

        alert.showAndWait();

        clearForm();
    }

    private void clearForm() {

        subjectField.clear();
        messageArea.clear();

        categoryBox.setValue(
                "Technical Issue"
        );
    }

    private void showFAQs() {

        Alert alert = new Alert(
                Alert.AlertType.INFORMATION
        );

        alert.setTitle(
                "Frequently Asked Questions"
        );

        alert.setHeaderText(
                "Organizer FAQs"
        );

        alert.setContentText(
                "1. How can I create a trek?\n"
                        + "Use Create New Trek from the dashboard.\n\n"

                        + "2. How do I manage brand requests?\n"
                        + "Open Brand Requests from the dashboard.\n\n"

                        + "3. How can I contact travelers?\n"
                        + "Use Custom Trip Negotiation / Private Chats.\n\n"

                        + "4. How can I manage my subscription?\n"
                        + "Open Subscription from the dashboard.\n\n"

                        + "5. What if something is not working?\n"
                        + "Create a support ticket from this page."
        );

        alert.showAndWait();
    }

    private void showAlert(
            String message
    ) {

        Alert alert = new Alert(
                Alert.AlertType.WARNING
        );

        alert.setTitle(
                "Support"
        );

        alert.setHeaderText(
                "Required Information"
        );

        alert.setContentText(
                message
        );

        alert.showAndWait();
    }
}