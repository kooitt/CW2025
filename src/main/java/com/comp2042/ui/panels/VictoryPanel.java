package com.comp2042.ui.panels;

import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.control.Button;
import javafx.scene.layout.BorderPane;
import javafx.scene.layout.VBox;
import javafx.scene.paint.Color;
import javafx.scene.text.Text;

public class VictoryPanel extends BorderPane {

    private Text victoryText;
    private Button newGameButton;
    private Button homeButton;

    public VictoryPanel() {
        // Add translucent background overlay for full screen
        this.getStyleClass().add("pauseOverlay");
        this.setPrefSize(800, 600);

        // Create container with brownish styling (not full screen)
        VBox container = new VBox(30);
        container.setAlignment(Pos.CENTER);
        container.getStyleClass().add("sidebarPanel");
        container.setMaxWidth(350);
        container.setMaxHeight(400);
        container.setPadding(new Insets(30));

        victoryText = new Text("PLAYER 1 WINS!");
        victoryText.getStyleClass().add("victoryStyle");
        victoryText.setFill(Color.GOLD);

        newGameButton = new Button("NEW GAME");
        newGameButton.getStyleClass().add("ipad-dark-grey");
        newGameButton.setPrefWidth(200);

        homeButton = new Button("HOME");
        homeButton.getStyleClass().add("ipad-dark-grey");
        homeButton.setPrefWidth(200);

        container.getChildren().addAll(victoryText, newGameButton, homeButton);
        setCenter(container);
    }

    public void setWinner(int playerNumber) {
        victoryText.setText("PLAYER " + playerNumber + " WINS!");
    }

    public Button getNewGameButton() {
        return newGameButton;
    }

    public Button getHomeButton() {
        return homeButton;
    }
}
