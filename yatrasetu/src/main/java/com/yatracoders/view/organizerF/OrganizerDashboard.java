package com.yatracoders.view.organizerF;

import javafx.geometry.Insets;
import javafx.scene.Cursor;
import javafx.scene.Node;
import javafx.scene.control.*;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.layout.*;
import javafx.scene.paint.Color;

import java.io.InputStream;

public final class OrganizerDashboard {

    private OrganizerDashboard() {
        // Utility class. Navigation is handled explicitly by each scene.
    }

    public static final String BG = "#080F0C";
    public static final String SIDEBAR = "#0B1210";
    public static final String CARD = "#0D1914";
    public static final String CARD_2 = "#111C18";
    public static final String BORDER = "#20372A";

    public static final String GREEN = "#A8D52A";
    public static final String GREEN_DARK = "#263D0C";

    public static final String ORANGE = "#FF7818";
    public static final String ORANGE_LIGHT = "#FF9A4D";

    public static final String WHITE = "#F2EAE1";
    public static final String TEXT = "#ffffff";
    public static final String MUTED = "#A69E95";

    // =========================================================
    // LABEL
    // =========================================================

    public static Label label(
            String text,
            double size,
            String color,
            boolean bold
    ) {

        Label label =
                new Label(text);

        label.setStyle(
                "-fx-text-fill:" +
                color +
                ";" +
                "-fx-font-size:" +
                size +
                "px;" +
                (
                        bold
                                ? "-fx-font-weight:bold;"
                                : ""
                )
        );

        label.setWrapText(
                true
        );

        return label;
    }

    // =========================================================
    // PAGE
    // =========================================================

    public static VBox page() {

        VBox root =
                new VBox(18);

        root.setPadding(
                new Insets(
                        24,
                        32,
                        80,
                        36
                )
        );

        return root;
    }

    // =========================================================
    // CARD
    // =========================================================

    public static VBox card() {

        VBox box =
                new VBox(14);

        box.setPadding(
                new Insets(18)
        );

        box.setStyle(
                "-fx-background-color:" +
                CARD +
                ";" +
                "-fx-background-radius:18;" +
                "-fx-border-color:" +
                BORDER +
                ";" +
                "-fx-border-radius:18;"
        );

        return box;
    }

    // =========================================================
    // PRIMARY BUTTON
    // =========================================================

    public static Button primaryButton(
            String text
    ) {

        Button button =
                actionButton(
                        text,
                        ORANGE,
                        Color.WHITE
                );

        addOrangeHover(
                button
        );

        return button;
    }

    // =========================================================
    // OUTLINE BUTTON
    // =========================================================

    public static Button outlineButton(
            String text
    ) {

        Button button =
                new Button(text);

        button.setStyle(
                "-fx-background-color:transparent;" +
                "-fx-text-fill:" + ORANGE + ";" +
                "-fx-border-color:" + ORANGE + ";" +
                "-fx-border-radius:9;" +
                "-fx-background-radius:9;" +
                "-fx-font-weight:bold;" +
                "-fx-cursor:hand;"
        );

        addOrangeHover(
                button
        );

        return button;
    }

    // =========================================================
    // ACTION BUTTON
    // =========================================================

    public static Button actionButton(
            String text,
            String background,
            Color foreground
    ) {

        Button button =
                new Button(text);

        button.setStyle(
                "-fx-background-color:" +
                background +
                ";" +
                "-fx-text-fill:" +
                colorString(foreground) +
                ";" +
                "-fx-background-radius:10;" +
                "-fx-font-weight:bold;" +
                "-fx-cursor:hand;"
        );

        return button;
    }

    // =========================================================
    // ORANGE HOVER
    // =========================================================

    private static void addOrangeHover(
            Button button
    ) {

        String normal =
                "-fx-background-color:transparent;" +
                "-fx-text-fill:" + ORANGE + ";" +
                "-fx-border-color:" + ORANGE + ";" +
                "-fx-border-radius:9;" +
                "-fx-background-radius:9;" +
                "-fx-font-weight:bold;" +
                "-fx-cursor:hand;";

        String hover =
                "-fx-background-color:" + ORANGE + ";" +
                "-fx-text-fill:#FFFFFF;" +
                "-fx-border-color:" + ORANGE_LIGHT + ";" +
                "-fx-border-radius:9;" +
                "-fx-background-radius:9;" +
                "-fx-font-weight:bold;" +
                "-fx-cursor:hand;";

        button.setStyle(
                normal
        );

        button.setOnMouseEntered(
                e -> button.setStyle(
                        hover
                )
        );

        button.setOnMouseExited(
                e -> button.setStyle(
                        normal
                )
        );

        button.setOnMousePressed(
                e -> button.setStyle(
                        hover
                )
        );

        button.setOnMouseReleased(
                e -> {

                    if (button.isHover()) {

                        button.setStyle(
                                hover
                        );

                    } else {

                        button.setStyle(
                                normal
                        );
                    }
                }
        );
    }

    // =========================================================
    // STAT CARD
    // =========================================================

    public static VBox statCard(
            String title,
            String value,
            String sub
    ) {

        VBox c =
                card();

        c.setPrefWidth(
                210
        );

        c.getChildren().addAll(

                label(
                        title,
                        10,
                        MUTED,
                        true
                ),

                label(
                        value,
                        28,
                        TEXT,
                        true
                ),

                label(
                        sub,
                        11,
                        MUTED,
                        false
                )
        );

        return c;
    }

    // =========================================================
    // SECTION TITLE
    // =========================================================

    public static VBox sectionTitle(
            String title,
            String sub
    ) {

        return new VBox(
                4,

                label(
                        title,
                        21,
                        TEXT,
                        true
                ),

                label(
                        sub,
                        12,
                        MUTED,
                        false
                )
        );
    }

    // =========================================================
    // IMAGE
    // =========================================================

    public static ImageView image(
            String path,
            double width,
            double height
    ) {

        InputStream input =
                OrganizerDashboard.class
                        .getResourceAsStream(path);

        if (input == null) {

            return new ImageView();
        }

        Image image =
                new Image(input);

        ImageView view =
                new ImageView(image);

        view.setFitWidth(
                width
        );

        view.setFitHeight(
                height
        );

        view.setPreserveRatio(
                true
        );

        view.setSmooth(
                true
        );

        return view;
    }

    // =========================================================
    // TRIP IMAGE
    // =========================================================

    public static StackPane tripImage(
            String path,
            double width,
            double height
    ) {

        StackPane wrapper =
                new StackPane();

        wrapper.setPrefSize(
                width,
                height
        );

        InputStream input =
                OrganizerDashboard.class
                        .getResourceAsStream(path);

        if (input == null) {

            wrapper.getChildren().add(
                    label(
                            "IMAGE NOT FOUND",
                            11,
                            MUTED,
                            true
                    )
            );

            wrapper.setStyle(
                    "-fx-background-color:#172B21;" +
                    "-fx-background-radius:14;"
            );

            return wrapper;
        }

        ImageView view =
                new ImageView(
                        new Image(input)
                );

        view.setFitWidth(
                width
        );

        view.setFitHeight(
                height
        );

        view.setPreserveRatio(
                false
        );

        wrapper.getChildren().add(
                view
        );

        return wrapper;
    }

    // =========================================================
    // INPUT STYLE
    // =========================================================

    public static String inputStyle() {

        return
                "-fx-background-color:" +
                CARD_2 +
                ";" +
                "-fx-text-fill:" +
                TEXT +
                ";" +
                "-fx-prompt-text-fill:" +
                MUTED +
                ";" +
                "-fx-border-color:" +
                BORDER +
                ";" +
                "-fx-border-radius:12;" +
                "-fx-background-radius:12;" +
                "-fx-padding:10 13;";
    }

    // =========================================================
    // STYLE INPUT
    // =========================================================

    private static void styleInput(
            TextInputControl input
    ) {

        input.setStyle(
                inputStyle()
        );
    }

    // =========================================================
    // COLOR STRING
    // =========================================================

    private static String colorString(
            Color color
    ) {

        return color
                .toString()
                .replace(
                        "0x",
                        "#"
                );
    }

    // =========================================================
    // PADDING
    // =========================================================

    private static VBox padded(
            Node node,
            double top,
            double right,
            double bottom,
            double left
    ) {

        VBox box =
                new VBox(node);

        box.setPadding(
                new Insets(
                        top,
                        right,
                        bottom,
                        left
                )
        );

        return box;
    }

    // =========================================================
    // SIMPLE ALERT
    // =========================================================

    private static void showSimpleAlert(
            String title,
            String message
    ) {

        Alert alert =
                new Alert(
                        Alert.AlertType.INFORMATION
                );

        alert.setTitle(
                title
        );

        alert.setHeaderText(
                null
        );

        alert.setContentText(
                message
        );

        alert.showAndWait();
    }
}
