package com.comp2042;

import java.io.*;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class HighScoreManager {
    private static final String FILE_NAME = "highscores.dat";
    private List<Integer> scores;

    public HighScoreManager() {
        scores = new ArrayList<>();
        loadScores();
    }

    public void addScore(int score) {
        scores.add(score);
        scores.sort(Collections.reverseOrder());
        if (scores.size() > 10) {
            scores = new ArrayList<>(scores.subList(0, 10));
        }
        saveScores();
    }

    public List<Integer> getScores() {
        return scores;
    }

    private void saveScores() {
        try (ObjectOutputStream oos = new ObjectOutputStream(new FileOutputStream(FILE_NAME))) {
            oos.writeObject(scores);
        } catch (IOException e) {
            System.err.println("Error saving scores: " + e.getMessage());
        }
    }

    @SuppressWarnings("unchecked")
    private void loadScores() {
        File file = new File(FILE_NAME);
        if (!file.exists()) return;

        try (ObjectInputStream ois = new ObjectInputStream(new FileInputStream(file))) {
            scores = (List<Integer>) ois.readObject();
        } catch (IOException | ClassNotFoundException e) {
            scores = new ArrayList<>();
        }
    }
}