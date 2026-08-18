package com.yatracoders.view.admin;

import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.control.*;
import javafx.scene.layout.*;

public class AdminSettingsView extends VBox {

    private final AdminDashboard dashboard;

    public AdminSettingsView(AdminDashboard dashboard) {
        this.dashboard = dashboard;
        setSpacing(18);
        setPadding(new Insets(24, 32, 80, 36));
        buildUI();
    }

    private void buildUI() {

VBox header = AdminDashboard.sectionTitle(
        "Admin Settings",
        "Manage administrator profile, security and platform preferences."
);

VBox profile = AdminDashboard.card();
profile.getChildren().addAll(
        AdminDashboard.label("Administrator Profile", 17, AdminDashboard.WHITE, true)
);

TextField name = new TextField("Administrator");
TextField email = new TextField("admin@yatrasetu.com");
PasswordField password = new PasswordField();
password.setPromptText("New password");
AdminDashboard.styleInput(name);
AdminDashboard.styleInput(email);
AdminDashboard.styleInput(password);

profile.getChildren().addAll(
        AdminDashboard.label("Name", 10, AdminDashboard.MUTED, true),
        name,
        AdminDashboard.label("Email", 10, AdminDashboard.MUTED, true),
        email,
        AdminDashboard.label("Password", 10, AdminDashboard.MUTED, true),
        password
);

HBox actions = new HBox(10);
Button save = AdminDashboard.primaryButton("Save Settings");
Button security = AdminDashboard.outlineButton("Security Settings");
save.setOnAction(e -> info("Settings Saved", "Administrator settings have been saved."));
security.setOnAction(e -> info("Security", "Two-factor authentication, sessions and access controls can be connected here."));
actions.getChildren().addAll(save, security);

getChildren().addAll(header, profile, actions);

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
