package com.comp2042.ui.panels;

import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.layout.BorderPane;
import javafx.scene.layout.VBox;

/**
 * Visual panel displayed when the game is paused.
 */
public class PausePanel extends BorderPane {

    private final Button resumeButton;
    private final Button newGameButton;
    private final Button homeButton;

    public PausePanel() {
        // Add translucent background overlay for full screen
        this.getStyleClass().add("pauseOverlay");
        this.setPrefSize(800, 600); // Match window size

        // Create container with brownish styling (not full screen)
        VBox container = new VBox(20);
        container.setAlignment(Pos.CENTER);
        container.getStyleClass().add("sidebarPanel");
        container.setMaxWidth(300);
        container.setMaxHeight(400);
        container.setPadding(new Insets(30));

        final Label pauseLabel = new Label("PAUSED");
        pauseLabel.getStyleClass().add("pauseStyle");

        resumeButton = new Button("RESUME");
        resumeButton.getStyleClass().add("ipad-dark-grey");
        resumeButton.setPrefWidth(200);

        newGameButton = new Button("NEW GAME");
        newGameButton.getStyleClass().add("ipad-dark-grey");
        newGameButton.setPrefWidth(200);

        homeButton = new Button("HOME");
        homeButton.getStyleClass().add("ipad-dark-grey");
        homeButton.setPrefWidth(200);

        container.getChildren().addAll(pauseLabel, resumeButton, newGameButton, homeButton);
        setCenter(container);
    }

    public Button getResumeButton() {
        return resumeButton;
    }

    public Button getNewGameButton() {
        return newGameButton;
    }

    public Button getHomeButton() {
        return homeButton;
    }
}
