package com.yatracoders.view.brand;

import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.control.Alert;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;

public class BrandLogoutView extends VBox {

    private final BrandDashboard dashboard;

    public BrandLogoutView(BrandDashboard dashboard) {

        this.dashboard = dashboard;

        setSpacing(18);
        setPadding(new Insets(30));
        setAlignment(Pos.CENTER);

        setStyle(
                "-fx-background-color:" +
                BrandDashboard.BG + ";"
        );

        // =====================================================
        // TITLE
        // =====================================================

        Label title = BrandDashboard.label(
                "Logout",
                28,
                BrandDashboard.WHITE,
                true
        );

        // =====================================================
        // MESSAGE
        // =====================================================

        Label message = BrandDashboard.label(
                "Are you sure you want to logout from your brand account?",
                14,
                BrandDashboard.MUTED,
                false
        );

        message.setMaxWidth(500);
        message.setAlignment(Pos.CENTER);

        // =====================================================
        // LOGOUT BUTTON
        // =====================================================

        Button logoutButton =
                BrandDashboard.primaryButton(
                        "Logout"
                );

        // =====================================================
        // CANCEL BUTTON
        // =====================================================

        Button cancelButton =
                BrandDashboard.outlineButton(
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
                "You have been logged out from the Brand account."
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