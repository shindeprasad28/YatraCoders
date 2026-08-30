package com.yatracoders.view.common;

import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.image.ImageView;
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

   ImageView image =
           loadImage(
                   imagePath,
                   280,
                   160
           );

   image.setFitWidth(280);

   image.setFitHeight(160);

   image.setPreserveRatio(false);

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
           image,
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
  // LOAD IMAGE
  // =========================================================

  public static ImageView loadImage(
  String path,
  double width,
  double height
  ) {


   ImageView image;

   try {

       image =
               new ImageView(
                       new javafx.scene.image.Image(
                               ExploreCard.class
                                       .getResource(
                                               path
                                       )
                                       .toExternalForm()
                       )
               );

   } catch (Exception e) {

       image =
               new ImageView();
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
