package de.hsrm.mi.enia.mp3player.controller;

import de.hsrm.mi.enia.mp3player.business.MP3Player;
import de.hsrm.mi.enia.mp3player.presentation.util.IconUpdater;
import de.hsrm.mi.enia.mp3player.presentation.views.playerView.controlsBoxView.mainControlsView.volumeControlsView.VolumeControlsView;
import javafx.beans.value.ChangeListener;
import javafx.beans.value.ObservableValue;
import javafx.event.ActionEvent;
import javafx.event.EventHandler;

/**
 * Manages volume slider and mute button controls.
 */
public class VolumeController {

    private static final double VOLUME_MAX = 1.0;
    private static final double VOLUME_MIN = 0.0;
    private static final double VOLUME_THRESHOLD_LOUD = 0.8;

    private static final String ICON_LOUD = "/assets/icons/player/loud.png";
    private static final String ICON_NORMAL = "/assets/icons/player/volume_normal.png";
    private static final String ICON_MUTE = "/assets/icons/player/mute.png";

    private MP3Player mp3Player;
    private VolumeControlsView volumeControlsView;

    private boolean isMuted = false;

    public VolumeController(MP3Player mp3Player, VolumeControlsView volumeControlsView) {
        this.mp3Player = mp3Player;
        this.volumeControlsView = volumeControlsView;

        setupEventHandlers();
        initializeVolume();
    }

    private void setupEventHandlers() {
        volumeControlsView.getVolumeSlider().valueProperty().addListener(new ChangeListener<Number>() {
            @Override
            public void changed(ObservableValue<? extends Number> observable, Number oldValue, Number newValue) {
                handleVolumeChange(newValue.doubleValue());
            }
        });

        volumeControlsView.getMuteButton().setOnAction(new EventHandler<ActionEvent>() {
            @Override
            public void handle(ActionEvent event) {
                toggleMute();
            }
        });
    }

    private void initializeVolume() {
        double initialVolume = volumeControlsView.getVolumeSlider().getValue();
        updateVolumeIcon(initialVolume);
    }

    private void handleVolumeChange(double volume) {
        if (isMuted) {
            isMuted = false;
        }

        mp3Player.volume((float) volume);
        updateVolumeIcon(volume);
    }

    private void toggleMute() {
        if (isMuted) {
            isMuted = false;
            volumeControlsView.getVolumeSlider().setValue(VOLUME_MAX);
            mp3Player.volume((float) VOLUME_MAX);
            updateVolumeIcon(VOLUME_MAX);
        } else {
            // Mute: set to minimum volume
            isMuted = true;
            volumeControlsView.getVolumeSlider().setValue(VOLUME_MIN);
            mp3Player.volume((float) VOLUME_MIN);
            updateVolumeIcon(VOLUME_MIN);
        }
    }

    private void updateVolumeIcon(double volume) {
        String iconPath;

        if (volume <= VOLUME_MIN) {
            iconPath = ICON_MUTE;
            isMuted = true;
        } else if (volume >= VOLUME_THRESHOLD_LOUD) {
            iconPath = ICON_LOUD;
            isMuted = false;
        } else {
            iconPath = ICON_NORMAL;
            isMuted = false;
        }

        IconUpdater.updateButtonIcon(volumeControlsView.getMuteButton(), iconPath, 20);
    }
}
