package com.comp2042.utils;

import java.io.*;
import java.net.URISyntaxException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;

/**
 * Manages saving and loading high scores from a file in the resources directory
 */
public class HighScoreManager {

    private int highScore;
    private final String highScoreFilePath;

    public HighScoreManager() {
        // Get the path to the highscore file in resources
        highScoreFilePath = getResourceFilePath();
        loadHighScore();
    }

    /**
     * Gets the absolute file path for the highscore file in resources
     * @return The file path
     */
    private String getResourceFilePath() {
        try {
            // Try to get the resource as a file path
            var resource = getClass().getResource(GameConstants.HIGH_SCORE_FILE);
            if (resource != null) {
                return Paths.get(resource.toURI()).toString();
            }
        } catch (URISyntaxException e) {
            System.err.println("Error getting highscore file path: " + e.getMessage());
        }

        // Fallback: create file in user directory if resource not found
        String userHome = System.getProperty("user.home");
        return Paths.get(userHome, ".tetris", "highscore.txt").toString();
    }

    /**
     * Loads the high score from file
     */
    private void loadHighScore() {
        try (BufferedReader reader = new BufferedReader(new FileReader(highScoreFilePath))) {
            String line = reader.readLine();
            if (line != null && !line.trim().isEmpty()) {
                highScore = Integer.parseInt(line.trim());
            } else {
                highScore = 0;
            }
        } catch (FileNotFoundException e) {
            // File doesn't exist yet, start with 0
            highScore = 0;
            // Create the file
            ensureFileExists();
        } catch (IOException | NumberFormatException e) {
            System.err.println("Error loading high score: " + e.getMessage());
            highScore = 0;
        }
    }

    /**
     * Ensures the highscore file and its parent directories exist
     */
    private void ensureFileExists() {
        try {
            Path filePath = Paths.get(highScoreFilePath);
            Path parentDir = filePath.getParent();

            // Create parent directories if they don't exist
            if (parentDir != null && !Files.exists(parentDir)) {
                Files.createDirectories(parentDir);
            }

            // Create the file if it doesn't exist
            if (!Files.exists(filePath)) {
                Files.createFile(filePath);
            }
        } catch (IOException e) {
            System.err.println("Error creating highscore file: " + e.getMessage());
        }
    }

    /**
     * Saves the high score to file
     */
    public void saveHighScore() {
        try {
            ensureFileExists();
            try (BufferedWriter writer = new BufferedWriter(new FileWriter(highScoreFilePath))) {
                writer.write(String.valueOf(highScore));
            }
        } catch (IOException e) {
            System.err.println("Error saving high score: " + e.getMessage());
        }
    }

    /**
     * Gets the current high score
     * @return The high score
     */
    public int getHighScore() {
        return highScore;
    }

    /**
     * Checks if the given score beats the high score and updates if so
     * @param score The score to check
     * @return true if a new high score was set, false otherwise
     */
    public boolean checkAndUpdateHighScore(int score) {
        if (score > highScore) {
            highScore = score;
            saveHighScore();
            return true;
        }
        return false;
    }

    /**
     * Resets the high score to 0
     */
    public void resetHighScore() {
        highScore = 0;
        saveHighScore();
    }
}
