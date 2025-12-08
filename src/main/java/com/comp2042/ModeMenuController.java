package com.comp2042;

import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;
import java.io.IOException;

public class ModeMenuController {

    @FXML
    private VBox menuRoot;

    // Navigate to Standard Game (Difficulty Selection)
    @FXML
    private void startBasic() {
        try {
            FXMLLoader loader = new FXMLLoader(getClass().getResource("/difficultyMenu.fxml"));
            Parent root = loader.load();

            // Allow returning to this menu
            DifficultyController controller = loader.getController();
            controller.setReturnScene(menuRoot.getScene());

            switchScene(root);
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    // Navigate to Mission Selection Screen
    @FXML
    private void startMissions() {
        try {
            FXMLLoader loader = new FXMLLoader(getClass().getResource("/missionSelection.fxml"));
            Parent root = loader.load();

            // Allow returning to this menu
            MissionSelectionController controller = loader.getController();
            controller.setReturnScene(menuRoot.getScene());

            switchScene(root);
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    @FXML
    private void backToMain() {
        try {
            FXMLLoader loader = new FXMLLoader(getClass().getResource("/mainMenu.fxml"));
            Parent root = loader.load();
            switchScene(root);
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    // Helper to keep CSS/Window properties
    private void switchScene(Parent root) {
        Scene scene = menuRoot.getScene();
        scene.setRoot(root);
    }
}