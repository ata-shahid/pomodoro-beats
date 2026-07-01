package de.hsrm.mi.enia.integration;

import de.hsrm.mi.enia.shared.MusicWidgetView;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.Slider;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.layout.HBox;

/**
 * MusicIntegrationView displays music playback controls and current track info.
 *
 * This is a passive view component with no business logic or MP3Player dependency.
 * All control wiring is handled by MusicIntegrationViewController.
 *
 * Extends MusicWidgetView to decouple from Pomodoro module.
 */
public class MusicIntegrationView extends MusicWidgetView {

    private final Label titleLabel;
    private final Label trackInfoLabel;
    private final HBox playControlsBox;
    private final HBox volumeControlBox;

    // Control buttons
    private final Button shuffleButton;
    private final Button previousButton;
    private final Button playPauseButton;
    private final Button nextButton;
    private final Button repeatButton;

    // Volume controls
    private final Slider volumeSlider;
    private final Label volumeLabel;

    /**
     * Constructs the MusicIntegrationView with UI components only.
     * Controller will wire the functionality.
     */
    public MusicIntegrationView() {
        setAlignment(Pos.CENTER);
        setSpacing(16);
        setPadding(new Insets(24, 24, 24, 24));
        getStyleClass().add("music-placeholder-card");

        // Title label
        titleLabel = new Label("Now Playing");
        titleLabel.getStyleClass().add("music-title");

        // Track info label
        trackInfoLabel = new Label("No track playing");
        trackInfoLabel.getStyleClass().add("music-track-info");
        trackInfoLabel.setWrapText(true);
        trackInfoLabel.setMaxWidth(300);
        trackInfoLabel.setAlignment(Pos.CENTER);

        // Create play controls container
        playControlsBox = createPlayControlsBox();

        // Create volume controls container
        volumeControlBox = createVolumeControlBox();

        // Initialize button references
        shuffleButton = (Button) playControlsBox.getChildren().get(0);
        previousButton = (Button) playControlsBox.getChildren().get(1);
        playPauseButton = (Button) playControlsBox.getChildren().get(2);
        nextButton = (Button) playControlsBox.getChildren().get(3);
        repeatButton = (Button) playControlsBox.getChildren().get(4);

        volumeSlider = (Slider) volumeControlBox.getChildren().get(0);
        volumeLabel = (Label) volumeControlBox.getChildren().get(1);

        // Container for controls (side by side)
        HBox controlsContainer = new HBox(16);
        controlsContainer.setAlignment(Pos.CENTER);
        controlsContainer.getChildren().addAll(playControlsBox, volumeControlBox);

        // Add all children
        getChildren().addAll(
            titleLabel,
            trackInfoLabel,
            controlsContainer
        );
    }

    /**
     * Creates the play controls box with buttons (no actions yet).
     *
     * @return HBox containing play control buttons
     */
    private HBox createPlayControlsBox() {
        HBox box = new HBox(12);
        box.setAlignment(Pos.CENTER);
        box.getStyleClass().add("play-controls-box");

        // Shuffle button
        Button shuffle = createIconButtonPNG("/assets/icons/player/shuffle.png", "shuffle-button");

        // Previous button
        Button previous = createIconButtonPNG("/assets/icons/player/previous.png", "previous-button");

        // Play/Pause button (primary)
        Button playPause = createIconButtonPNG("/assets/icons/player/play.png", "play-pause-button-music");

        // Next button
        Button next = createIconButtonPNG("/assets/icons/player/next.png", "next-button");

        // Repeat button
        Button repeat = createIconButtonPNG("/assets/icons/player/repeat.png", "repeat-button");

        box.getChildren().addAll(shuffle, previous, playPause, next, repeat);
        return box;
    }

    /**
     * Creates the volume control box with slider and label.
     *
     * @return HBox containing volume controls
     */
    private HBox createVolumeControlBox() {
        HBox box = new HBox(8);
        box.setAlignment(Pos.CENTER_LEFT);
        box.getStyleClass().add("volume-controls-box");

        // Volume slider
        Slider slider = new Slider(0, 100, 50);
        slider.setOrientation(javafx.geometry.Orientation.HORIZONTAL);
        slider.setPrefWidth(64);
        slider.setMaxWidth(64);
        slider.getStyleClass().add("volume-slider");

        // Volume percentage label
        Label volumePercent = new Label("50%");
        volumePercent.getStyleClass().add("volume-label");
        volumePercent.setMinWidth(28);
        volumePercent.setPrefWidth(28);

        box.getChildren().addAll(slider, volumePercent);
        return box;
    }

    /**
     * Helper method to create a button with a PNG icon.
     *
     * @param iconPath Path to PNG icon resource
     * @param styleClass CSS class for the button
     * @return Button with icon
     */
    private Button createIconButtonPNG(String iconPath, String styleClass) {
        Button button = new Button();
        try {
            Image image = new Image(getClass().getResourceAsStream(iconPath));
            ImageView imageView = new ImageView(image);
            imageView.setFitWidth(16);
            imageView.setFitHeight(16);
            imageView.setPreserveRatio(true);
            imageView.setSmooth(true);
            button.setGraphic(imageView);
        } catch (Exception e) {
            System.err.println("Failed to load icon: " + iconPath);
        }
        button.getStyleClass().add(styleClass);
        return button;
    }

    // Methods for controller integration

    /**
     * Updates the play/pause button icon.
     *
     * @param iconPath path to the icon resource
     */
    public void updatePlayPauseIcon(String iconPath) {
        try {
            Image image = new Image(getClass().getResourceAsStream(iconPath));
            ImageView imageView = new ImageView(image);
            imageView.setFitWidth(16);
            imageView.setFitHeight(16);
            imageView.setPreserveRatio(true);
            imageView.setSmooth(true);
            playPauseButton.setGraphic(imageView);
        } catch (Exception e) {
            System.err.println("Failed to load play/pause icon: " + iconPath);
        }
    }

    /**
     * Sets the track info text.
     *
     * @param info the track info string
     */
    public void setTrackInfo(String info) {
        trackInfoLabel.setText(info);
    }

    // Getters for controller access

    public Button getShuffleButton() {
        return shuffleButton;
    }

    public Button getPreviousButton() {
        return previousButton;
    }

    public Button getPlayPauseButton() {
        return playPauseButton;
    }

    public Button getNextButton() {
        return nextButton;
    }

    public Button getRepeatButton() {
        return repeatButton;
    }

    public Slider getVolumeSlider() {
        return volumeSlider;
    }

    public Label getVolumeLabel() {
        return volumeLabel;
    }
}
