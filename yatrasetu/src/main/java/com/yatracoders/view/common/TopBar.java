package com.yatracoders.view.common;

import com.google.cloud.firestore.DocumentSnapshot;
import com.yatracoders.config.FirebaseConfig;
import com.yatracoders.model.LoggedInUser;
import com.yatracoders.model.UserRole;
import com.yatracoders.view.Login;

import javafx.application.Platform;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.Tooltip;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.layout.HBox;
import javafx.scene.layout.Priority;
import javafx.scene.layout.Region;
import javafx.scene.shape.Circle;

import java.io.File;
import java.util.Map;
import java.util.concurrent.CompletableFuture;
import java.util.concurrent.ConcurrentHashMap;

/** Compact shared top bar. */
public class TopBar {

    private static Image profileImage;
    private static String profileUid;
    private static final Map<String, Image> PROFILE_CACHE = new ConcurrentHashMap<>();

    public static void setProfileImage(Image image) {
        profileImage = image;
        LoggedInUser user = Login.getCurrentUser();
        profileUid = user == null ? null : user.getUid();
        if (profileUid != null && image != null) PROFILE_CACHE.put(profileUid, image);
    }

    public static Image getProfileImage() {
        return profileImage;
    }

    public HBox createTopBar(Sidebar.SceneHolder sceneHolder, String title, String subtitle) {
        HBox top = new HBox(12);
        top.setAlignment(Pos.CENTER_LEFT);
        top.setPadding(new Insets(18, 28, 14, 28));
        top.setStyle("-fx-background-color:" + Sidebar.BG + ";");

        Label heading = new Label(title);
        heading.setStyle("-fx-text-fill:" + Sidebar.WHITE + ";-fx-font-size:23px;-fx-font-weight:bold;");

        Label sub = new Label(subtitle);
        sub.setStyle("-fx-text-fill:" + Sidebar.MUTED + ";-fx-font-size:12px;");

        HBox left = new HBox(12, heading, sub);
        left.setAlignment(Pos.CENTER_LEFT);
        Region spacer = new Region();
        HBox.setHgrow(spacer, Priority.ALWAYS);

        Button notification = new Button("🔔");
        notification.setTooltip(new Tooltip("Notification"));
        notification.setStyle(buttonStyle());
        notification.setOnAction(e -> sceneHolder.navigate("Notification"));

        Button profile = createProfileButton();
        profile.setTooltip(new Tooltip("Profile"));
        profile.setOnAction(e -> Login.openCurrentUserProfile());

        top.getChildren().addAll(left, spacer, notification, profile);
        loadProfileImageForCurrentUser(profile);
        return top;
    }

    /** Fetch profileImageUrl from the Firestore document belonging to the logged-in UID. */
    private void loadProfileImageForCurrentUser(Button profileButton) {
        LoggedInUser user = Login.getCurrentUser();
        if (user == null || isBlank(user.getUid())) return;

        String uid = user.getUid().trim();
        profileUid = uid;
        Image cached = PROFILE_CACHE.get(uid);
        if (cached != null) {
            profileImage = cached;
            profileButton.setGraphic(profileGraphic(cached));
            return;
        }

        CompletableFuture.runAsync(() -> {
            try {
                String collection = collectionForRole(user.getRole());
                DocumentSnapshot doc = FirebaseConfig.getFirebaseStore()
                        .collection(collection)
                        .whereEqualTo("uid", uid)
                        .limit(1)
                        .get().get().getDocuments().stream().findFirst().orElse(null);

                if (doc == null && !isBlank(user.getEmail())) {
                    doc = FirebaseConfig.getFirebaseStore().collection(collection)
                            .document(user.getEmail().trim().toLowerCase()).get().get();
                }

                if (doc == null || !doc.exists()) return;
                Object value = doc.get("profileImageUrl");
                if (value == null || isBlank(value.toString())) return;

                String url = value.toString().trim();
                Image image = loadImage(url);
                if (image == null || image.isError()) return;

                PROFILE_CACHE.put(uid, image);
                Platform.runLater(() -> {
                    if (uid.equals(profileUid)) {
                        profileImage = image;
                        profileButton.setGraphic(profileGraphic(image));
                    }
                });
            } catch (Exception ex) {
                ex.printStackTrace();
            }
        });
    }

    private String collectionForRole(UserRole role) {
        if (role == null) return "travelers";
        switch (role) {
            case ORGANIZER: return "organizers";
            case PARTNER: return "partners";
            case BRAND: return "brands";
            case ADMIN: return "admins";
            default: return "travelers";
        }
    }

    private Image loadImage(String url) {
        try {
            if (url.startsWith("file:")) return new Image(url, 34, 34, false, true, true);
            File file = new File(url);
            if (file.exists()) return new Image(file.toURI().toString(), 34, 34, false, true, true);
            return new Image(url, 34, 34, false, true, true);
        } catch (Exception e) {
            return null;
        }
    }

    private Button createProfileButton() {
        Button button = new Button();
        if (profileImage != null) button.setGraphic(profileGraphic(profileImage));
        else {
            Label empty = new Label("○");
            empty.setStyle("-fx-text-fill:" + Sidebar.WHITE + ";-fx-font-size:22px;");
            button.setGraphic(empty);
        }
        button.setStyle(buttonStyle() + "-fx-padding:2;");
        button.setMinSize(38, 38);
        button.setPrefSize(38, 38);
        return button;
    }

    private ImageView profileGraphic(Image image) {
        ImageView view = new ImageView(image);
        view.setFitWidth(34);
        view.setFitHeight(34);
        view.setPreserveRatio(false);
        view.setClip(new Circle(17, 17, 17));
        return view;
    }

    private boolean isBlank(String value) {
        return value == null || value.trim().isEmpty();
    }

    private String buttonStyle() {
        return "-fx-background-color:" + Sidebar.CARD + ";-fx-text-fill:" + Sidebar.WHITE
                + ";-fx-background-radius:50;-fx-border-color:" + Sidebar.BORDER
                + ";-fx-border-radius:50;-fx-min-width:38;-fx-min-height:34;";
    }
}
