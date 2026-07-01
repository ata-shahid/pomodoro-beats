package de.hsrm.mi.enia.mp3player.controller;

import de.hsrm.mi.enia.mp3player.business.MP3Player;
import de.hsrm.mi.enia.mp3player.model.Track;
import de.hsrm.mi.enia.mp3player.presentation.util.IconUpdater;
import de.hsrm.mi.enia.mp3player.presentation.views.playerView.controlsBoxView.mainControlsView.nowPlayingView.NowPlayingView;
import de.hsrm.mi.enia.mp3player.presentation.views.playerView.controlsBoxView.mainControlsView.songControlsView.SongControlsView;
import de.hsrm.mi.enia.mp3player.presentation.views.playerView.infoBoxView.songInfoView.SongInfoView;
import javafx.event.ActionEvent;
import javafx.event.EventHandler;
import javafx.application.Platform;
import javafx.concurrent.ScheduledService;
import javafx.concurrent.Task;
import javafx.util.Duration;

/**
 * Wires MP3 player controls to business logic.
 */
public class PlayerController {

    private MP3Player mp3Player;
    private SongControlsView songControlsView;
    private SongInfoView songInfoView;
    private NowPlayingView nowPlayingView;
    private ScheduledService<TimeSnapshot> playbackTimeService;

    public PlayerController(MP3Player mp3Player, SongControlsView songControlsView, SongInfoView songInfoView,
            NowPlayingView nowPlayingView) {
        this.mp3Player = mp3Player;
        this.songControlsView = songControlsView;
        this.songInfoView = songInfoView;
        this.nowPlayingView = nowPlayingView;

        setupEventHandlers();
        setupTrackListener();
        setupStateListener();
        setupTimeService();
    }

    private void setupEventHandlers() {
        songControlsView.getPlayButton().setOnAction(new EventHandler<ActionEvent>() {
            @Override
            public void handle(ActionEvent event) {
                togglePlayPause();
            }
        });

        songControlsView.getStopButton().setOnAction(e -> stop());
        songControlsView.getNextButton().setOnAction(e -> skip());
        songControlsView.getPrevButton().setOnAction(e -> skipBack());
        songControlsView.getRepeatButton().setOnAction(e -> toggleRepeat());
        songControlsView.getShuffleButton().setOnAction(e -> toggleShuffle());
    }

    private void togglePlayPause() {
        if (mp3Player.isPlaying()) {
            mp3Player.pause();
            updatePlayButtonIcon(false);
            return;
        }

        if (mp3Player.hasLoadedTrack()) {
            mp3Player.resume();
        } else {
            mp3Player.play();
        }
        updatePlayButtonIcon(true);
    }

    private void updatePlayButtonIcon(boolean isPlaying) {
        String iconPath = isPlaying ? "/assets/icons/player/pause.png" : "/assets/icons/player/play.png";
        IconUpdater.updateButtonIcon(songControlsView.getPlayButton(), iconPath, 20);
    }

    private void stop() {
        mp3Player.stop();
        updatePlayButtonIcon(false);
    }

    private void skip() {
        mp3Player.skip();
        if (mp3Player.isPlaying()) {
            updatePlayButtonIcon(true);
        }
    }

    private void skipBack() {
        mp3Player.skipBack();
        if (mp3Player.isPlaying()) {
            updatePlayButtonIcon(true);
        }
    }

    private void toggleRepeat() {
        mp3Player.repeat();
    }

    private void toggleShuffle() {
        mp3Player.shuffle();
    }

    private void setupTrackListener() {
        mp3Player.currentTrackProperty().addListener((obs, oldTrack, newTrack) -> updateTrackInfo(newTrack));
    }

    private void setupStateListener() {
        mp3Player.playerStateProperty().addListener((obs, oldState, newState) -> updateState(newState));
    }

    private void updateTrackInfo(Track track) {
        Runnable update = () -> {
            if (track == null) {
                songInfoView.setTitleText("Title");
                songInfoView.setArtistText("Artist");
                songInfoView.setAlbumText("Album");
                nowPlayingView.setSongTitleText("No Song Playing");
                nowPlayingView.setCurrentTimeText("0:00");
                nowPlayingView.setTotalTimeText("0:00");
                nowPlayingView.setProgress(0.0);
                return;
            }

            songInfoView.setTitleText(track.getTitle());
            songInfoView.setArtistText(track.getArtist());
            songInfoView.setAlbumText(track.getAlbumTitle());
            nowPlayingView.setSongTitleText(track.getTitle());
            nowPlayingView.setCurrentTimeText("0:00");
            nowPlayingView.setTotalTimeText(formatDuration(track.getDuration()));
            nowPlayingView.setProgress(0.0);
        };

        if (Platform.isFxApplicationThread()) {
            update.run();
        } else {
            Platform.runLater(update);
        }
    }

    private void updateState(MP3Player.PlayerState state) {
        Runnable update = () -> {
            switch (state) {
                case PLAYING:
                    updatePlayButtonIcon(true);
                    break;
                case PAUSED:
                    updatePlayButtonIcon(false);
                    break;
                case STOPPED:
                    updatePlayButtonIcon(false);
                    nowPlayingView.setCurrentTimeText("0:00");
                    nowPlayingView.setProgress(0.0);
                    break;
            }
        };

        if (Platform.isFxApplicationThread()) {
            update.run();
        } else {
            Platform.runLater(update);
        }
    }

    private String formatDuration(int seconds) {
        int m = seconds / 60;
        int s = seconds % 60;
        return String.format("%d:%02d", m, s);
    }

    private void setupTimeService() {
        playbackTimeService = new ScheduledService<>() {
            @Override
            protected Task<TimeSnapshot> createTask() {
                return new Task<>() {
                    @Override
                    protected TimeSnapshot call() {
                        return buildTimeSnapshot();
                    }
                };
            }
        };

        playbackTimeService.setPeriod(Duration.millis(500));
        playbackTimeService.setOnSucceeded(e -> updatePlaybackTime(playbackTimeService.getValue()));
        playbackTimeService.start();
    }

    private TimeSnapshot buildTimeSnapshot() {
        Track track = mp3Player.getCurrentTrack();
        if (track == null) {
            return new TimeSnapshot(0, 0, 0.0);
        }

        int totalSeconds = track.getDuration();
        if (mp3Player.playerStateProperty().get() == MP3Player.PlayerState.STOPPED) {
            return new TimeSnapshot(0, totalSeconds, 0.0);
        }
        int positionMillis = mp3Player.getCurrentPositionMillis();
        int currentSeconds = Math.min(positionMillis / 1000, totalSeconds);
        double progress = totalSeconds > 0 ? (double) currentSeconds / totalSeconds : 0.0;
        return new TimeSnapshot(currentSeconds, totalSeconds, progress);
    }

    private void updatePlaybackTime(TimeSnapshot snapshot) {
        nowPlayingView.setCurrentTimeText(formatDuration(snapshot.currentSeconds()));
        nowPlayingView.setTotalTimeText(formatDuration(snapshot.totalSeconds()));
        nowPlayingView.setProgress(snapshot.progress());
    }

    private static final class TimeSnapshot {
        private final int currentSeconds;
        private final int totalSeconds;
        private final double progress;

        private TimeSnapshot(int currentSeconds, int totalSeconds, double progress) {
            this.currentSeconds = currentSeconds;
            this.totalSeconds = totalSeconds;
            this.progress = progress;
        }

        private int currentSeconds() {
            return currentSeconds;
        }

        private int totalSeconds() {
            return totalSeconds;
        }

        private double progress() {
            return progress;
        }
    }

    public void cleanup() {
        if (playbackTimeService != null) {
            playbackTimeService.cancel();
        }
        mp3Player.close();
    }
}
