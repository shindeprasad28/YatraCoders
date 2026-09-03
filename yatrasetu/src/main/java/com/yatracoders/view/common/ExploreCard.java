package com.yatracoders.view.common;

import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.layout.StackPane;
import javafx.animation.KeyFrame;
import javafx.animation.Timeline;
import javafx.util.Duration;
import java.util.ArrayList;
import java.util.List;
import javafx.scene.layout.HBox;
import javafx.scene.layout.Priority;
import javafx.scene.layout.Region;
import javafx.scene.layout.VBox;

/**

* ============================================================
* YatraSetu Common Explore Card
* ============================================================
*
* Shared card UI for:
* * Traveler Explore
* * Organizer Explore Services & Brands
* * Partner Explore Services & Brands
*
* Only card data and button actions change.
* Card design remains common across all roles.
  */
  public class ExploreCard {

  private ExploreCard() {
  }

  // =========================================================
  // CREATE CARD
  // =========================================================

  /**
   * Creates a card using all supplied images. Trip cards automatically
   * rotate through the images every 2 seconds. Existing callers that
   * provide a single image continue to use the String overload below.
   */
  public static VBox createCard(
  List<String> imagePaths,
  String badgeText,
  String title,
  String location,
  String primaryInfo,
  String secondaryInfo,
  String firstButtonText,
  Runnable firstAction,
  String secondButtonText,
  Runnable secondAction
  ) {

      String first = (imagePaths != null && !imagePaths.isEmpty())
              ? imagePaths.get(0) : null;

      // Build through the String overload, then replace its image box with
      // the complete slideshow so the existing card UI remains unchanged.
      VBox card = createCard(first, badgeText, title, location, primaryInfo,
              secondaryInfo, firstButtonText, firstAction, secondButtonText, secondAction);

      if (imagePaths != null && imagePaths.size() > 1) {
          for (javafx.scene.Node node : card.getChildren()) {
              if (node instanceof StackPane) {
                  StackPane replacement = createImageSlideshow(imagePaths, 280, 160);
                  int index = card.getChildren().indexOf(node);
                  card.getChildren().set(index, replacement);
                  break;
              }
          }
      }
      return card;
  }

  public static VBox createCard(
  String imagePath,
  String badgeText,
  String title,
  String location,
  String primaryInfo,
  String secondaryInfo,
  String firstButtonText,
  Runnable firstAction,
  String secondButtonText,
  Runnable secondAction
  ) {

  
   VBox card =
           new VBox();

   card.setPrefWidth(280);

   card.setMinWidth(280);

   card.setMaxWidth(280);

   card.setStyle(
           "-fx-background-color:" +
                   Sidebar.CARD +
                   ";" +
                   "-fx-border-color:" +
                   Sidebar.BORDER +
                   ";" +
                   "-fx-border-radius:16;" +
                   "-fx-background-radius:16;"
   );

   // =====================================================
   // IMAGE
   // =====================================================

   List<String> cardImages = new ArrayList<>();
   if (imagePath != null && !imagePath.isBlank()) {
       cardImages.add(imagePath.trim());
   }

   StackPane imageBox = createImageSlideshow(cardImages, 280, 160);

   // =====================================================
   // DETAILS
   // =====================================================

   VBox details =
           new VBox(7);

   details.setPadding(
           new Insets(15)
   );

   // =====================================================
   // BADGE
   // =====================================================

   Label badge =
           createBadge(
                   badgeText
           );

   // =====================================================
   // TITLE
   // =====================================================

   Label titleLabel =
           label(
                   title,
                   16,
                   Sidebar.WHITE,
                   true
           );

   titleLabel.setMaxWidth(
           Double.MAX_VALUE
   );

   // =====================================================
   // LOCATION
   // =====================================================

   Label locationLabel =
           label(
                   location == null
                           || location.isBlank()
                           ? ""
                           : "⌖ " + location,
                   12,
                   Sidebar.MUTED,
                   false
           );

   // =====================================================
   // PRIMARY INFO
   // =====================================================

   Label primaryInfoLabel =
           label(
                   primaryInfo,
                   13,
                   Sidebar.GREEN,
                   true
           );

   // =====================================================
   // SECONDARY INFO
   // =====================================================

   Label secondaryInfoLabel =
           label(
                   secondaryInfo,
                   12,
                   Sidebar.ORANGE_LIGHT,
                   true
           );

   // =====================================================
   // DIVIDER
   // =====================================================

   Region divider =
           new Region();

   divider.setPrefHeight(1);

   divider.setMaxWidth(
           Double.MAX_VALUE
   );

   divider.setStyle(
           "-fx-background-color:" +
                   Sidebar.BORDER +
                   ";"
   );

   // =====================================================
   // BUTTONS
   // =====================================================

   HBox actions =
           new HBox(8);

   actions.setAlignment(
           Pos.CENTER_LEFT
   );

   Button firstButton =
           createOutlineButton(
                   firstButtonText
           );

   firstButton.setPrefHeight(40);

   firstButton.setMaxWidth(
           Double.MAX_VALUE
   );

   HBox.setHgrow(
           firstButton,
           Priority.ALWAYS
   );

   if (firstAction != null) {

       firstButton.setOnAction(
               e -> firstAction.run()
       );
   }

   Button secondButton =
           createPrimaryButton(
                   secondButtonText
           );

   secondButton.setPrefHeight(40);

   secondButton.setMaxWidth(
           Double.MAX_VALUE
   );

   HBox.setHgrow(
           secondButton,
           Priority.ALWAYS
   );

   if (secondAction != null) {

       secondButton.setOnAction(
               e -> secondAction.run()
       );
   }

   actions.getChildren().addAll(
           firstButton,
           secondButton
   );

   // =====================================================
   // ADD DETAILS
   // =====================================================

   details.getChildren().addAll(
           badge,
           titleLabel,
           locationLabel,
           primaryInfoLabel,
           secondaryInfoLabel,
           divider,
           actions
   );

   card.getChildren().addAll(
           imageBox,
           details
   );

   return card;
  

  }

  // =========================================================
  // BADGE
  // =========================================================

  public static Label createBadge(
  String text
  ) {

  
   Label badge =
           new Label(
                   text == null
                           ? ""
                           : text.toUpperCase()
           );

   badge.setStyle(
           "-fx-background-color:" +
                   Sidebar.BG +
                   ";" +
                   "-fx-text-fill:" +
                   Sidebar.ORANGE +
                   ";" +
                   "-fx-border-color:" +
                   Sidebar.BORDER +
                   ";" +
                   "-fx-border-radius:20;" +
                   "-fx-background-radius:20;" +
                   "-fx-padding:4 9;" +
                   "-fx-font-size:9px;" +
                   "-fx-font-weight:bold;"
   );

   return badge;
 

  }

  // =========================================================
  // PRIMARY BUTTON
  // =========================================================

  public static Button createPrimaryButton(
  String text
  ) {

   Button button =
           new Button(
                   text == null
                           ? ""
                           : text
           );

   button.setStyle(
           "-fx-background-color:" +
                   Sidebar.ORANGE +
                   ";" +
                   "-fx-text-fill:white;" +
                   "-fx-font-weight:bold;" +
                   "-fx-background-radius:10;" +
                   "-fx-padding:9 12;" +
                   "-fx-cursor:hand;" +
                   "-fx-font-size:11px;"
   );

   return button;
 

  }

  // =========================================================
  // OUTLINE BUTTON
  // =========================================================

  public static Button createOutlineButton(
  String text
  ) {

  
   Button button =
           new Button(
                   text == null
                           ? ""
                           : text
           );

   button.setStyle(
           "-fx-background-color:transparent;" +
                   "-fx-text-fill:" +
                   Sidebar.WHITE +
                   ";" +
                   "-fx-border-color:" +
                   Sidebar.BORDER +
                   ";" +
                   "-fx-border-radius:10;" +
                   "-fx-background-radius:10;" +
                   "-fx-font-weight:bold;" +
                   "-fx-padding:9 12;" +
                   "-fx-cursor:hand;" +
                   "-fx-font-size:11px;"
   );

   return button;
  

  }

  // =========================================================
  // IMAGE SLIDESHOW
  // =========================================================

  public static StackPane createImageSlideshow(
          List<String> imagePaths, double width, double height) {

      StackPane box = new StackPane();
      box.setPrefSize(width, height);
      box.setMinSize(width, height);
      box.setMaxSize(width, height);
      box.setStyle("-fx-background-color:" + Sidebar.BG + ";-fx-background-radius:16 16 0 0;");

      List<String> valid = new ArrayList<>();
      if (imagePaths != null) {
          for (String path : imagePaths) {
              if (path != null && !path.isBlank()) valid.add(path.trim());
          }
      }

      if (valid.isEmpty()) {
          Label placeholder = label("No image", 12, Sidebar.MUTED, false);
          box.getChildren().add(placeholder);
          return box;
      }

      ImageView imageView = new ImageView();
      imageView.setFitWidth(width);
      imageView.setFitHeight(height);
      imageView.setPreserveRatio(true);
      imageView.setSmooth(true);
      imageView.setCache(true);
      StackPane.setAlignment(imageView, Pos.CENTER);
      box.getChildren().add(imageView);

      final int[] index = {0};

      System.out.println(valid.get(index[0]));
      Runnable show = () -> {
          try {
              Image image = new Image(valid.get(index[0]), width, height, true, true, true);
              imageView.setImage(image);
          } catch (Exception ignored) {
              imageView.setImage(null);
          }
      };
      show.run();

      if (valid.size() > 1) {
          Timeline timeline = new Timeline(new KeyFrame(Duration.seconds(2), e -> {
              index[0] = (index[0] + 1) % valid.size();
              show.run();
          }));
          timeline.setCycleCount(Timeline.INDEFINITE);
          timeline.play();

          // Stop the animation when this card leaves the scene to avoid
          // keeping unused card animations alive.
          box.sceneProperty().addListener((obs, oldScene, newScene) -> {
              if (newScene == null) timeline.stop();
              else if (timeline.getStatus() != Timeline.Status.RUNNING) timeline.play();
          });
      }

      return box;
  }

  // =========================================================
  // LOAD IMAGE
  // =========================================================

  public static ImageView loadImage(
  String path,
  double width,
  double height
  ) {

   ImageView image;

   try {

       String source = path;

       if (source == null || source.trim().isEmpty()) {
           throw new IllegalArgumentException("Empty image path");
       }

       source = source.trim();

       if (!(source.startsWith("http://")
               || source.startsWith("https://"))) {

           var resource = ExploreCard.class.getResource(source);

           if (resource == null) {
               throw new IllegalArgumentException(
                       "Image resource not found: " + source);
           }

           source = resource.toExternalForm();
       }

       image = new ImageView(
               new javafx.scene.image.Image(
                       source,
                       width,
                       height,
                       false,
                       true,
                       true
               )
       );

   } catch (Exception e) {

       image = new ImageView();
   }

   image.setFitWidth(width);
   image.setFitHeight(height);
   image.setPreserveRatio(false);

   return image;


  }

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
           new Label(
                   text == null
                           ? ""
                           : text
           );

   label.setWrapText(true);

   label.setStyle(
           "-fx-text-fill:" +
                   color +
                   ";" +
                   "-fx-font-size:" +
                   size +
                   "px;" +
                   "-fx-font-weight:" +
                   (
                           bold
                                   ? "bold"
                                   : "normal"
                   ) +
                   ";"
   );

   return label;
  

  }
  }
