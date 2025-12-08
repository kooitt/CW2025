package com.comp2042;

import javafx.geometry.Pos;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.layout.BorderPane;
import javafx.scene.layout.VBox;

public class GameOverPanel extends BorderPane {

    private final Label gameOverLabel;
    private final Button playAgainBtn;
    private final Button quitBtn;

    public GameOverPanel() {
        // 1. Create the Game Over Text
        gameOverLabel = new Label("GAME OVER");
        gameOverLabel.getStyleClass().add("gameOverStyle");

        // 2. Create Buttons
        playAgainBtn = new Button("PLAY AGAIN");
        playAgainBtn.getStyleClass().addAll("neon-button", "green-neon");
        playAgainBtn.setPrefWidth(200);

        quitBtn = new Button("QUIT TO MENU");
        quitBtn.getStyleClass().addAll("neon-button", "red-neon");
        quitBtn.setPrefWidth(200);

        // 3. Layout (Vertical Box)
        VBox layout = new VBox(20); // 20px spacing
        layout.setAlignment(Pos.CENTER);
        layout.getChildren().addAll(gameOverLabel, playAgainBtn, quitBtn);

        setCenter(layout);
    }

    // Methods to hook up actions from the Controller
    public void setOnPlayAgain(Runnable action) {
        playAgainBtn.setOnAction(e -> action.run());
    }

    public void setOnQuit(Runnable action) {
        quitBtn.setOnAction(e -> action.run());
    }
}