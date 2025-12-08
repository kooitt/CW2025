package com.comp2042;

import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.stage.Stage;

public class Main extends Application {

    @Override
    public void start(Stage primaryStage) throws Exception {
        // Load the main menu FXML
        FXMLLoader loader = new FXMLLoader(getClass().getResource("/mainMenu.fxml"));
        Parent root = loader.load();

        primaryStage.setTitle("Tetris - CW 2025");
        Scene scene = new Scene(root, 800, 600);

        // --- THIS FIXES THE MISSING NEON ---
        // We must explicitly add the CSS file to the scene
        scene.getStylesheets().add(getClass().getResource("/window_style.css").toExternalForm());

        primaryStage.setScene(scene);
        primaryStage.setResizable(false);
        primaryStage.show();
    }

    public static void main(String[] args) {
        launch(args);
    }
}