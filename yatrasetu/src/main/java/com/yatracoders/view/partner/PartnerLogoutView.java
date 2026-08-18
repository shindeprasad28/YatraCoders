package com.yatracoders.view.partner;

import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.control.Alert;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;

public class PartnerLogoutView extends VBox {

    private final PartnerDashboard dashboard;

    public PartnerLogoutView(PartnerDashboard dashboard) {

        this.dashboard = dashboard;

        setSpacing(18);
        setPadding(new Insets(30));
        setAlignment(Pos.CENTER);

        setStyle(
                "-fx-background-color:" +
                PartnerDashboard.BG + ";"
        );

        // =====================================================
        // TITLE
        // =====================================================

        Label title = PartnerDashboard.label(
                "Logout",
                28,
                PartnerDashboard.WHITE,
                true
        );

        // =====================================================
        // MESSAGE
        // =====================================================

        Label message = PartnerDashboard.label(
                "Are you sure you want to logout from your partner account?",
                14,
                PartnerDashboard.MUTED,
                false
        );

        message.setMaxWidth(500);
        message.setAlignment(Pos.CENTER);

        // =====================================================
        // LOGOUT BUTTON
        // =====================================================

        Button logoutButton =
                PartnerDashboard.primaryButton(
                        "Logout"
                );

        // =====================================================
        // CANCEL BUTTON
        // =====================================================

        Button cancelButton =
                PartnerDashboard.outlineButton(
                        "Cancel"
                );

        logoutButton.setPrefWidth(150);
        cancelButton.setPrefWidth(150);

        // =====================================================
        // ACTIONS
        // =====================================================

        logoutButton.setOnAction(
                e -> performLogout()
        );

        cancelButton.setOnAction(
                e -> dashboard.showHome()
        );

        // =====================================================
        // ADD UI
        // =====================================================

        getChildren().addAll(
                title,
                message,
                logoutButton,
                cancelButton
        );
    }

    // =========================================================
    // PERFORM LOGOUT
    // =========================================================

    private void performLogout() {

        Alert alert = new Alert(
                Alert.AlertType.INFORMATION
        );

        alert.setTitle(
                "YatraSetu"
        );

        alert.setHeaderText(
                "Logout Successful"
        );

        alert.setContentText(
                "You have been logged out from the Partner account."
        );

        alert.showAndWait();

        // =====================================================
        // CLOSE PARTNER WINDOW
        // =====================================================

        Stage stage =
                (Stage) getScene().getWindow();

        if (stage != null) {
            stage.close();
        }
    }
}