package de.hsrm.mi.enia.pomodoro.presentation.views.timerView;

import javafx.geometry.Pos;
import javafx.scene.control.Button;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.layout.HBox;

/**
 * TimerControlsView provides Play/Pause and Reset buttons with PNG icons.
 * This is a pure presentation component with no business logic.
 * Controllers attach event handlers to these buttons.
 */
public class TimerControlsView extends HBox {

    private final Button playPauseButton;
    private final Button resetButton;
    private ImageView playIconView;
    private ImageView pauseIconView;
    private ImageView resetIconView;

    /**
     * Constructs the TimerControlsView with control buttons and icons.
     */
    public TimerControlsView() {
        // Load PNG icons (using black icons for light themes)
        loadIcons();

        // Initialize play/pause button with play icon initially
        playPauseButton = new Button("Start", playIconView);
        playPauseButton.getStyleClass().add("timer-button");
        playPauseButton.setGraphicTextGap(8);

        // Initialize reset button with icon
        resetButton = new Button("Reset", resetIconView);
        resetButton.getStyleClass().add("reset-button");
        resetButton.setGraphicTextGap(8);

        // Configure layout
        setAlignment(Pos.CENTER);
        setSpacing(16);
        getStyleClass().add("timer-controls");

        // Add children
        getChildren().addAll(playPauseButton, resetButton);
    }

    /**
     * Loads PNG icons from resources.
     * Uses black icons since all themes have light backgrounds.
     */
    private void loadIcons() {
        playIconView = createImageView("/assets/icons/pomodoro/play_black.png", 24);
        pauseIconView = createImageView("/assets/icons/pomodoro/pause_black.png", 24);
        resetIconView = createImageView("/assets/icons/pomodoro/reset_black.png", 24);
    }

    /**
     * Creates an ImageView for an icon with specified size.
     */
    private ImageView createImageView(String path, double size) {
        Image image = new Image(getClass().getResourceAsStream(path));
        ImageView imageView = new ImageView(image);
        imageView.setFitWidth(size);
        imageView.setFitHeight(size);
        imageView.setPreserveRatio(true);
        return imageView;
    }

    /**
     * Updates the play/pause button to show play icon.
     */
    public void showPlayIcon() {
        playPauseButton.setGraphic(playIconView);
        playPauseButton.setText("Start");
    }

    /**
     * Updates the play/pause button to show pause icon.
     */
    public void showPauseIcon() {
        playPauseButton.setGraphic(pauseIconView);
        playPauseButton.setText("Pause");
    }

    /**
     * Gets the play/pause button for event handler attachment.
     * @return The play/pause button
     */
    public Button getPlayPauseButton() {
        return playPauseButton;
    }

    /**
     * Gets the reset button for event handler attachment.
     * @return The reset button
     */
    public Button getResetButton() {
        return resetButton;
    }
}
