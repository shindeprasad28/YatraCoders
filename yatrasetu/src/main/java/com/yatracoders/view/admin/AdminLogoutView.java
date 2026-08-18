package com.yatracoders.view.admin;

import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.control.*;
import javafx.scene.layout.*;

public class AdminLogoutView extends VBox {

    private final AdminDashboard dashboard;

    public AdminLogoutView(AdminDashboard dashboard) {
        this.dashboard = dashboard;
        setSpacing(18);
        setPadding(new Insets(24, 32, 80, 36));
        buildUI();
    }

    private void buildUI() {

VBox card = AdminDashboard.card();
card.getChildren().addAll(
        AdminDashboard.label("Sign out from Admin Workspace", 18, AdminDashboard.WHITE, true),
        AdminDashboard.label(
                "You can safely sign out from the YatraSetu administration workspace.",
                12,
                AdminDashboard.MUTED,
                false
        )
);

HBox actions = new HBox(10);
Button logout = AdminDashboard.primaryButton("Logout");
Button cancel = AdminDashboard.outlineButton("Stay Logged In");

logout.setOnAction(e -> {
    Alert alert = new Alert(
            Alert.AlertType.INFORMATION,
            "Logout action is ready to connect to your authentication/session controller."
    );
    alert.setTitle("Logout");
    alert.setHeaderText(null);
    alert.showAndWait();
});

cancel.setOnAction(e -> dashboard.showHome());
actions.getChildren().addAll(logout, cancel);

getChildren().addAll(AdminDashboard.sectionTitle(
        "Logout",
        "Sign out from the administration workspace."
), card, actions);

    }

    private HBox row(String primary, String secondary, String status) {
        VBox info = new VBox(4,
                AdminDashboard.label(primary, 14, AdminDashboard.WHITE, true),
                AdminDashboard.label(secondary, 11, AdminDashboard.MUTED, false)
        );

        Region spacer = new Region();
        HBox.setHgrow(spacer, Priority.ALWAYS);

        Label statusLabel = AdminDashboard.label(
                "● " + status, 10,
                status.equalsIgnoreCase("Active") || status.equalsIgnoreCase("Approved") ||
                status.equalsIgnoreCase("Completed") ? AdminDashboard.GREEN :
                status.equalsIgnoreCase("Rejected") || status.equalsIgnoreCase("Suspended") ?
                AdminDashboard.RED : AdminDashboard.ORANGE,
                true
        );

        HBox box = new HBox(12, info, spacer, statusLabel);
        box.setAlignment(Pos.CENTER_LEFT);
        box.setPadding(new Insets(12));
        box.setStyle(
                "-fx-background-color:" + AdminDashboard.CARD_2 + ";" +
                "-fx-background-radius:10;" +
                "-fx-border-color:" + AdminDashboard.BORDER + ";" +
                "-fx-border-radius:10;"
        );
        return box;
    }

    private void info(String title, String message) {
        Alert alert = new Alert(Alert.AlertType.INFORMATION);
        alert.setTitle(title);
        alert.setHeaderText(null);
        alert.setContentText(message);
        alert.showAndWait();
    }
}
