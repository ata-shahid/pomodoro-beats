package de.hsrm.mi.enia.integration;

import de.hsrm.mi.enia.mp3player.business.MP3Player;
import de.hsrm.mi.enia.mp3player.model.Track;
import javafx.application.Platform;

/**
 * Controller for MusicIntegrationView.
 *
 * Wires the view's controls to the MP3Player, keeping the view passive.
 * Handles all user interactions and updates the view based on player state.
 */
public class MusicIntegrationViewController {

    private final MP3Player mp3Player;
    private final MusicIntegrationView view;

    /**
     * Constructs the controller and wires view to MP3Player.
     *
     * @param mp3Player the MP3 player
     * @param view the music integration view
     */
    public MusicIntegrationViewController(MP3Player mp3Player, MusicIntegrationView view) {
        this.mp3Player = mp3Player;
        this.view = view;

        setupEventHandlers();
        setupListeners();
    }

    /**
     * Sets up event handlers for view controls.
     */
    private void setupEventHandlers() {
        // Play controls
        view.getShuffleButton().setOnAction(e -> mp3Player.shuffle());
        view.getPreviousButton().setOnAction(e -> mp3Player.skipBack());
        view.getPlayPauseButton().setOnAction(e -> togglePlayPause());
        view.getNextButton().setOnAction(e -> mp3Player.skip());
        view.getRepeatButton().setOnAction(e -> mp3Player.repeat());

        // Volume control
        view.getVolumeSlider().valueProperty().addListener((obs, oldVal, newVal) -> {
            view.getVolumeLabel().setText(String.format("%d%%", newVal.intValue()));
            mp3Player.volume(newVal.floatValue() / 100.0f);
        });
    }

    /**
     * Sets up listeners for MP3Player state changes.
     */
    private void setupListeners() {
        // Listen to current track changes
        mp3Player.currentTrackProperty().addListener((obs, oldTrack, newTrack) -> {
            Platform.runLater(() -> updateTrackInfo(newTrack));
        });

        // Listen to player state changes
        mp3Player.playerStateProperty().addListener((obs, oldState, newState) -> {
            Platform.runLater(() -> updatePlayPauseIcon(newState == MP3Player.PlayerState.PLAYING));
        });

        // Initialize with current state
        updateTrackInfo(mp3Player.getCurrentTrack());
        updatePlayPauseIcon(mp3Player.isPlaying());
    }

    /**
     * Toggles play/pause state of MP3Player.
     */
    private void togglePlayPause() {
        if (mp3Player.isPlaying()) {
            mp3Player.pause();
        } else {
            if (mp3Player.hasLoadedTrack()) {
                mp3Player.resume();
            } else {
                mp3Player.play();
            }
        }
    }

    /**
     * Updates the play/pause button icon based on player state.
     *
     * @param isPlaying true if music is playing
     */
    private void updatePlayPauseIcon(boolean isPlaying) {
        String iconPath = isPlaying ? "/assets/icons/player/pause.png" : "/assets/icons/player/play.png";
        view.updatePlayPauseIcon(iconPath);
    }

    /**
     * Updates the track info label with current track details.
     *
     * @param track the current track, or null if none
     */
    private void updateTrackInfo(Track track) {
        if (track == null) {
            view.setTrackInfo("No track playing");
        } else {
            view.setTrackInfo(track.getTitle() + " • " + track.getArtist());
        }
    }
}
