package de.hsrm.mi.enia.mp3player.presentation.views.playerView.controlsBoxView.mainControlsView.songControlsView;

import javafx.scene.control.Button;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.layout.HBox;

public class SongControlsView extends HBox {

    private Button prevButton;
    private Button playButton;
    private Button stopButton;
    private Button nextButton;
    private Button repeatButton;
    private Button shuffleButton;

    public SongControlsView() {
        initializeComponents();
        buildLayout();

    }

    private void initializeComponents() {
        prevButton = new Button();
        prevButton.getStyleClass().add("control-button");

        playButton = new Button();
        playButton.getStyleClass().addAll("control-button", "play-button");

        stopButton = new Button();
        stopButton.getStyleClass().add("control-button");

        nextButton = new Button();
        nextButton.getStyleClass().add("control-button");

        repeatButton = new Button();
        repeatButton.getStyleClass().add("control-button");

        shuffleButton = new Button();
        shuffleButton.getStyleClass().add("control-button");

        setButtonIcon(prevButton, "/assets/icons/player/previous.png");
        setButtonIcon(playButton, "/assets/icons/player/play.png");
        setButtonIcon(stopButton, "/assets/icons/player/stop.png");
        setButtonIcon(nextButton, "/assets/icons/player/next.png");
        setButtonIcon(repeatButton, "/assets/icons/player/repeat.png");
        setButtonIcon(shuffleButton, "/assets/icons/player/shuffle.png");

        setButtonSize(prevButton);
        setButtonSize(playButton);
        setButtonSize(stopButton);
        setButtonSize(nextButton);
        setButtonSize(repeatButton);
        setButtonSize(shuffleButton);
    }

    private void buildLayout() {
        this.getChildren().addAll(repeatButton, prevButton, playButton, stopButton, nextButton, shuffleButton);
        this.setSpacing(10);

        this.setMinWidth(250);
        this.setMaxWidth(350);
    }

    private void setButtonSize(Button button) {
        double size = 40;
        button.setMinWidth(size);
        button.setPrefWidth(size);
        button.setMaxWidth(size);
        button.setMinHeight(size);
        button.setPrefHeight(size);
        button.setMaxHeight(size);
    }

    private void setButtonIcon(Button button, String iconPath) {
        try {
            Image icon = new Image(getClass().getResourceAsStream(iconPath));
            ImageView iconView = new ImageView(icon);
            iconView.setFitWidth(20);
            iconView.setFitHeight(20);
            iconView.setPreserveRatio(true);
            button.setGraphic(iconView);
        } catch (Exception e) {
            System.err.println("Failed to load icon: " + iconPath);
        }
    }

    public Button getPrevButton() {
        return prevButton;
    }

    public Button getPlayButton() {
        return playButton;
    }

    public Button getStopButton() {
        return stopButton;
    }

    public Button getNextButton() {
        return nextButton;
    }

    public Button getRepeatButton() {
        return repeatButton;
    }

    public Button getShuffleButton() {
        return shuffleButton;
    }
}
