package com.comp2042;

import javafx.animation.KeyFrame;
import javafx.animation.Timeline;
import javafx.beans.property.BooleanProperty;
import javafx.beans.property.IntegerProperty;
import javafx.beans.property.SimpleBooleanProperty;
import javafx.event.ActionEvent;
import javafx.event.EventHandler;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.fxml.Initializable;
import javafx.scene.Group;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.Label;
import javafx.scene.effect.Reflection;
import javafx.scene.input.KeyCode;
import javafx.scene.input.KeyEvent;
import javafx.scene.layout.ColumnConstraints;
import javafx.scene.layout.GridPane;
import javafx.scene.layout.Pane;
import javafx.scene.layout.RowConstraints;
import javafx.scene.paint.Color;
import javafx.scene.paint.Paint;
import javafx.scene.shape.Rectangle;
import javafx.scene.text.Font;
import javafx.stage.Stage;
import javafx.util.Duration;
import java.net.URL;
import java.util.ResourceBundle;

public class GuiController implements Initializable {

    private static final int BRICK_SIZE = 20;

    @FXML private GridPane gamePanel;
    @FXML private Pane brickPanel;
    @FXML private Group groupNotification;
    @FXML private GameOverPanel gameOverPanel;
    @FXML private Label scoreLabel;
    @FXML private GridPane nextShapePanel;

    private Rectangle[][] displayMatrix;
    private InputEventListener eventListener;
    private Timeline timeLine;
    private final BooleanProperty isPause = new SimpleBooleanProperty();
    private final BooleanProperty isGameOver = new SimpleBooleanProperty();

    @Override
    public void initialize(URL location, ResourceBundle resources) {
        try {
            Font.loadFont(getClass().getClassLoader().getResource("digital.ttf").toExternalForm(), 38);
        } catch (Exception ignored) {}

        SoundManager.playTheme();
        gamePanel.setFocusTraversable(true);
        gamePanel.requestFocus();

        // --- NEW: Handle Game Over Buttons ---
        gameOverPanel.setOnPlayAgain(() -> newGame(null));
        gameOverPanel.setOnQuit(() -> quitToMenu());
        // -------------------------------------

        gamePanel.setOnKeyPressed(event -> {
            if (event.getCode() == KeyCode.ESCAPE || event.getCode() == KeyCode.P) {
                togglePause();
                event.consume();
                return;
            }
            if (isPause.get() || isGameOver.get()) return;

            if (event.getCode() == KeyCode.LEFT || event.getCode() == KeyCode.A) {
                refreshBrick(eventListener.onLeftEvent(new MoveEvent(EventType.LEFT, EventSource.USER)));
            } else if (event.getCode() == KeyCode.RIGHT || event.getCode() == KeyCode.D) {
                refreshBrick(eventListener.onRightEvent(new MoveEvent(EventType.RIGHT, EventSource.USER)));
            } else if (event.getCode() == KeyCode.UP || event.getCode() == KeyCode.W) {
                refreshBrick(eventListener.onRotateEvent(new MoveEvent(EventType.ROTATE, EventSource.USER)));
            } else if (event.getCode() == KeyCode.DOWN || event.getCode() == KeyCode.S) {
                moveDown(new MoveEvent(EventType.DOWN, EventSource.USER));
            } else if (event.getCode() == KeyCode.N) {
                newGame(null);
            }
            event.consume();
        });

        gameOverPanel.setVisible(false);
    }

    // Helper to return to menu (Used by Game Over screen)
    private void quitToMenu() {
        try {
            FXMLLoader loader = new FXMLLoader(getClass().getResource("/mainMenu.fxml"));
            Parent root = loader.load();
            Stage stage = (Stage) gamePanel.getScene().getWindow();
            Scene scene = new Scene(root, 800, 600);
            scene.getStylesheets().add(getClass().getResource("/window_style.css").toExternalForm());
            stage.setScene(scene);
            stage.show();
            SoundManager.stopTheme(); // Stop game music
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public void initGameView(int[][] boardMatrix, ViewData brick, GameDifficulty difficulty) {
        // 1. Setup Background Grid (This is still a GridPane)
        displayMatrix = new Rectangle[boardMatrix.length][boardMatrix[0].length];
        for (int i = 2; i < boardMatrix.length; i++) {
            for (int j = 0; j < boardMatrix[i].length; j++) {
                Rectangle rectangle = new Rectangle(BRICK_SIZE, BRICK_SIZE);
                rectangle.setFill(Color.TRANSPARENT);
                displayMatrix[i][j] = rectangle;
                gamePanel.add(rectangle, j, i - 2);
            }
        }

        // 2. Draw initial brick
        refreshBrick(brick);

        // 3. Start Timer
        timeLine = new Timeline(new KeyFrame(
                Duration.millis(difficulty.getDropDelayMillis()),
                ae -> moveDown(new MoveEvent(EventType.DOWN, EventSource.THREAD))
        ));
        timeLine.setCycleCount(Timeline.INDEFINITE);
        timeLine.play();

        showNextShape(brick.getNextBrickData());
    }

    // --- ABSOLUTE POSITIONING METHOD ---
    private void refreshBrick(ViewData brick) {
        if (!isPause.get()) {
            brickPanel.getChildren().clear();

            int[][] shape = brick.getBrickData();
            for (int i = 0; i < shape.length; i++) {
                for (int j = 0; j < shape[i].length; j++) {
                    if (shape[i][j] != 0) {
                        // Calculate grid coordinates
                        int targetCol = brick.getxPosition() + j;
                        int targetRow = brick.getyPosition() + i - 2; // -2 for hidden rows

                        if (targetRow >= 0) {
                            Rectangle rect = new Rectangle(BRICK_SIZE, BRICK_SIZE);
                            rect.setFill(getFillColor(shape[i][j]));

                            // MANUAL MATH: Convert Grid Coord to Pixels
                            // (BRICK_SIZE + 1) matches the 1px gap in the background grid
                            rect.setX(targetCol * (BRICK_SIZE + 1));
                            rect.setY(targetRow * (BRICK_SIZE + 1));

                            brickPanel.getChildren().add(rect);
                        }
                    }
                }
            }
        }
    }

    public void refreshGameBackground(int[][] board) {
        for (int i = 2; i < board.length; i++) {
            for (int j = 0; j < board[i].length; j++) {
                setRectangleData(board[i][j], displayMatrix[i][j]);
            }
        }
    }

    private void setRectangleData(int color, Rectangle rectangle) {
        rectangle.setFill(getFillColor(color));
        rectangle.setArcHeight(9);
        rectangle.setArcWidth(9);
    }

    private Paint getFillColor(int i) {
        switch (i) {
            case 0: return Color.TRANSPARENT;
            case 1: return Color.AQUA;
            case 2: return Color.BLUEVIOLET;
            case 3: return Color.DARKGREEN;
            case 4: return Color.YELLOW;
            case 5: return Color.RED;
            case 6: return Color.BEIGE;
            case 7: return Color.BURLYWOOD;
            default: return Color.WHITE;
        }
    }

    private void moveDown(MoveEvent event) {
        if (!isPause.get()) {
            DownData downData = eventListener.onDownEvent(event);
            if (downData.getClearRow() != null && downData.getClearRow().getLinesRemoved() > 0) {
                NotificationPanel notificationPanel = new NotificationPanel("+" + downData.getClearRow().getScoreBonus());
                groupNotification.getChildren().add(notificationPanel);
                notificationPanel.showScore(groupNotification.getChildren());
            }
            refreshBrick(downData.getViewData());
            showNextShape(downData.getViewData().getNextBrickData());
        }
        gamePanel.requestFocus();
    }

    public void togglePause() {
        if (isGameOver.get()) return;
        boolean newState = !isPause.get();
        isPause.set(newState);

        if (newState) {
            timeLine.pause();
            SoundManager.stopTheme();
            showPauseMenu();
        } else {
            timeLine.play();
            SoundManager.playTheme();
        }
    }

    private void showPauseMenu() {
        try {
            FXMLLoader loader = new FXMLLoader(getClass().getResource("/pauseMenu.fxml"));
            Parent pauseRoot = loader.load();
            PauseMenuController controller = loader.getController();
            controller.setGuiController(this);
            groupNotification.getChildren().add(pauseRoot);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public void resumeGame() {
        groupNotification.getChildren().removeIf(node -> node.getId() != null && node.getId().equals("rootPane"));
        togglePause();
    }

    public void showNextShape(int[][] nextShape) {
        nextShapePanel.getChildren().clear();
        for (int i = 0; i < nextShape.length; i++) {
            for (int j = 0; j < nextShape[i].length; j++) {
                if (nextShape[i][j] != 0) {
                    Rectangle rect = new Rectangle(15, 15);
                    rect.setFill(getFillColor(nextShape[i][j]));
                    nextShapePanel.add(rect, j, i);
                }
            }
        }
    }

    public void bindScore(IntegerProperty scoreProperty) {
        if (scoreLabel != null) scoreLabel.textProperty().bind(scoreProperty.asString());
    }

    public void setEventListener(InputEventListener eventListener) {
        this.eventListener = eventListener;
    }

    public void gameOver() {
        timeLine.stop();
        gameOverPanel.setVisible(true);
        isGameOver.setValue(Boolean.TRUE);
        SoundManager.stopTheme();
        SoundManager.playGameOverSound();

        // --- SAVE SCORE (Uncommented) ---
        try {
            int score = Integer.parseInt(scoreLabel.getText());
            if (score > 0) {
                new HighScoreManager().addScore(score);
                System.out.println("Score saved: " + score);
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public void newGame(ActionEvent actionEvent) {
        timeLine.stop();
        gameOverPanel.setVisible(false);
        eventListener.createNewGame();
        gamePanel.requestFocus();
        SoundManager.playTheme();
        timeLine.play();
        isPause.setValue(Boolean.FALSE);
        isGameOver.setValue(Boolean.FALSE);
    }
}