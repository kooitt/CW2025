package com.comp2042.ui.panels;

import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.layout.BorderPane;
import javafx.scene.layout.VBox;
import javafx.scene.text.Text;


public class GameOverPanel extends BorderPane {

    private final Button newGameButton;
    private final Button homeButton;
    private final Text highScoreText;

    public GameOverPanel() {
        // Add translucent background overlay for full screen
        this.getStyleClass().add("pauseOverlay");
        this.setPrefSize(800, 600);

        // Create container with brownish styling (not full screen)
        VBox container = new VBox(20);
        container.setAlignment(Pos.CENTER);
        container.getStyleClass().add("sidebarPanel");
        container.setMaxWidth(350);
        container.setMaxHeight(450);
        container.setPadding(new Insets(30));

        final Label gameOverLabel = new Label("GAME OVER");
        gameOverLabel.getStyleClass().add("gameOverStyle");

        highScoreText = new Text("NEW HIGHSCORE");
        highScoreText.getStyleClass().add("newHighScoreStyle");
        highScoreText.setVisible(false);
        highScoreText.setManaged(false);

        newGameButton = new Button("NEW GAME");
        newGameButton.getStyleClass().add("ipad-dark-grey");
        newGameButton.setPrefWidth(200);

        homeButton = new Button("HOME");
        homeButton.getStyleClass().add("ipad-dark-grey");
        homeButton.setPrefWidth(200);

        container.getChildren().addAll(gameOverLabel, highScoreText, newGameButton, homeButton);
        setCenter(container);
    }

    public Button getNewGameButton() {
        return newGameButton;
    }

    public Button getHomeButton() {
        return homeButton;
    }

    public void setNewHighScore(boolean isNewHighScore) {
        System.out.println("GameOverPanel.setNewHighScore called with: " + isNewHighScore);
        System.out.println("highScoreText is null: " + (highScoreText == null));
        highScoreText.setVisible(isNewHighScore);
        highScoreText.setManaged(isNewHighScore);
        System.out.println("After setting - visible: " + highScoreText.isVisible() + ", managed: " + highScoreText.isManaged());
    }
}
