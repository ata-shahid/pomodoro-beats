package de.hsrm.mi.enia.mp3player.presentation.views.playerView.controlsBoxView.mainControlsView.volumeControlsView;

import javafx.scene.control.Button;
import javafx.scene.control.Slider;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.layout.HBox;

public class VolumeControlsView extends HBox {
    private Slider volumeSlider;
    private Button muteButton;

    public VolumeControlsView() {
        initializeComponents();
        buildLayout();
    }

    private void initializeComponents() {
        muteButton = new Button();
        muteButton.getStyleClass().add("control-button");

        volumeSlider = new Slider(0, 1, 0.5);
        volumeSlider.getStyleClass().add("volume-slider");

        setButtonIcon(muteButton, "/assets/icons/player/volume_normal.png");

        double buttonSize = 40;
        muteButton.setMinWidth(buttonSize);
        muteButton.setPrefWidth(buttonSize);
        muteButton.setMaxWidth(buttonSize);
        muteButton.setMinHeight(buttonSize);
        muteButton.setPrefHeight(buttonSize);
        muteButton.setMaxHeight(buttonSize);

        volumeSlider.setMinWidth(80);
        volumeSlider.setPrefWidth(120);
        volumeSlider.setMaxWidth(180);
    }

    private void buildLayout() {
        this.getChildren().addAll(muteButton, volumeSlider);
        this.setSpacing(4);

        this.setMinWidth(140);
        this.setMaxWidth(250);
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

    public Slider getVolumeSlider() {
        return volumeSlider;
    }

    public Button getMuteButton() {
        return muteButton;
    }
}
