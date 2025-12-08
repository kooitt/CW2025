package com.comp2042;

import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.Label;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;
import java.io.IOException;
import java.util.List;

public class HighScoresController {

    @FXML private VBox scoreContainer;
    private Scene returnScene;

    public void initialize() {
        HighScoreManager manager = new HighScoreManager();
        List<Integer> scores = manager.getScores();

        scoreContainer.getChildren().clear();

        if (scores.isEmpty()) {
            Label placeholder = new Label("No high scores yet!");
            placeholder.setStyle("-fx-text-fill: white; -fx-font-size: 20px;");
            scoreContainer.getChildren().add(placeholder);
        } else {
            for (int i = 0; i < scores.size(); i++) {
                String text = (i + 1) + ". " + scores.get(i);
                Label label = new Label(text);
                // Use bright color for visibility
                label.setStyle("-fx-text-fill: #00ff9d; -fx-font-size: 24px; -fx-font-family: 'Segoe UI'; -fx-font-weight: bold;");
                scoreContainer.getChildren().add(label);
            }
        }
    }

    public void setReturnScene(Scene scene) {
        this.returnScene = scene;
    }

    @FXML
    private void backToMenu() {
        if (returnScene != null) {
            Stage stage = (Stage) scoreContainer.getScene().getWindow();
            stage.setScene(returnScene);
            stage.show();
        } else {
            try {
                FXMLLoader loader = new FXMLLoader(getClass().getResource("/mainMenu.fxml"));
                Parent root = loader.load();
                Stage stage = (Stage) scoreContainer.getScene().getWindow();
                Scene scene = new Scene(root, 800, 600);
                // Ensure CSS is loaded
                scene.getStylesheets().add(getClass().getResource("/window_style.css").toExternalForm());
                stage.setScene(scene);
                stage.show();
            } catch (IOException ignored) {}
        }
    }
}