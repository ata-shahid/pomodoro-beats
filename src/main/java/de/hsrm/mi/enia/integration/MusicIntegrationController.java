package de.hsrm.mi.enia.integration;

import de.hsrm.mi.enia.mp3player.business.MP3Player;
import de.hsrm.mi.enia.pomodoro.model.PomodoroSession;
import de.hsrm.mi.enia.pomodoro.model.TimerMode;

/**
 * Coordinates Pomodoro Beats with MP3 Player.
 * Auto-pauses music during focus, resumes during breaks based on preferences.
 */
public class MusicIntegrationController {

    private final PomodoroSession pomodoroSession;
    private final MP3Player mp3Player;
    private final UserPreferences preferences;

    private boolean isMusicAutoControlled = false;
    private boolean justStartedMusic = false;

    public MusicIntegrationController(
            PomodoroSession session,
            MP3Player player,
            UserPreferences prefs
    ) {
        this.pomodoroSession = session;
        this.mp3Player = player;
        this.preferences = prefs;

        setupListeners();

        System.out.println("MusicIntegrationController initialized");
    }

    private void setupListeners() {
        pomodoroSession.currentModeProperty().addListener((obs, oldMode, newMode) -> {
            if (newMode != null) {
                onModeChange(newMode);
            }
        });

        pomodoroSession.timeRemainingProperty().addListener((obs, oldTime, newTime) -> {
            if (newTime.intValue() == 0 && oldTime.intValue() > 0) {
                onTimerComplete();
            }
            // Detect reset: time changes to full duration with sessions at 0
            if (newTime.intValue() == pomodoroSession.getTotalDuration() &&
                pomodoroSession.getCompletedSessions() == 0 &&
                oldTime.intValue() != 0 &&
                oldTime.intValue() != newTime.intValue()) {
                onTimerReset();
            }
        });

        // Listen to timer running state (play/pause/stop)
        pomodoroSession.isRunningProperty().addListener((obs, wasRunning, isRunning) -> {
            onTimerRunningStateChange(isRunning);
        });
    }

    /**
     * Handles timer mode changes.
     *
     * Called when Pomodoro Beats switches between Focus, Short Break, and Long Break modes.
     * Behavior depends on user preferences and current mode.
     *
     * @param newMode the new timer mode
     */
    private void onModeChange(TimerMode newMode) {
        if (!preferences.isAutoMusicControlEnabled()) {
            return;
        }

        if (newMode.isFocus()) {
            handleFocusMode();
        } else {
            handleBreakMode();
        }
    }

    /**
     * Handles timer running state changes (play/pause/stop).
     *
     * When timer is paused or stopped, pause music if it was auto-controlled.
     * When timer starts/resumes, start or resume music appropriately.
     *
     * @param isRunning true if timer is running, false if paused/stopped
     */
    private void onTimerRunningStateChange(boolean isRunning) {
        if (!preferences.isAutoMusicControlEnabled()) {
            return;
        }

        if (!isRunning) {
            // Timer paused or stopped - pause music if we're controlling it
            if (isMusicAutoControlled && mp3Player.isPlaying()) {
                mp3Player.pause();
                System.out.println("Timer paused/stopped - pausing auto-controlled music");
            }
        } else {
            // Timer started/resumed - skip if mode change handler just started music
            if (justStartedMusic) {
                justStartedMusic = false;
                System.out.println("Timer started - music already handled by mode change");
                return;
            }

            // Initial timer start (no auto-control yet) - start music
            if (!isMusicAutoControlled) {
                if (!mp3Player.isPlaying()) {
                    mp3Player.play();
                    isMusicAutoControlled = true;
                    System.out.println("Timer started - auto-starting music");
                }
                return;
            }

            // Timer resumed after pause - check mode and preferences
            TimerMode currentMode = pomodoroSession.getCurrentMode();
            if (currentMode != null && currentMode.isFocus()) {
                // Focus mode: pause if preference enabled, otherwise resume
                if (preferences.isPauseDuringFocus()) {
                    if (mp3Player.isPlaying()) {
                        mp3Player.pause();
                        System.out.println("Timer resumed in focus mode - keeping music paused");
                    }
                } else {
                    if (!mp3Player.isPlaying()) {
                        mp3Player.resume();
                        System.out.println("Timer resumed in focus mode - resuming music");
                    }
                }
            } else {
                // Break mode: resume only if preference enabled
                if (preferences.isPlayDuringBreak()) {
                    if (!mp3Player.isPlaying()) {
                        mp3Player.resume();
                        System.out.println("Timer resumed in break mode - resuming music");
                    }
                } else {
                    System.out.println("Timer resumed in break mode - keeping music paused (playDuringBreak disabled)");
                }
            }
        }
    }

    /**
     * Handles transition to Focus mode.
     *
     * Actions:
     * - Pause music if preference enabled
     * - Switch to focus playlist if configured
     */
    private void handleFocusMode() {
        // Pause music if preference enabled
        if (preferences.isPauseDuringFocus() && mp3Player.isPlaying()) {
            mp3Player.pause();
            isMusicAutoControlled = true;
            System.out.println("Entering Focus mode - pausing music");
        }
    }

    /**
     * Handles transition to Break mode (Short or Long).
     *
     * Actions:
     * - Resume music if preference enabled and was paused
     * - Switch to break playlist if configured
     */
    private void handleBreakMode() {
        // Resume music if preference enabled and not already playing
        if (preferences.isPlayDuringBreak() && !mp3Player.isPlaying()) {
            mp3Player.resume();
            isMusicAutoControlled = true;
            justStartedMusic = true;
            System.out.println("Entering Break mode - resuming music");
        }
    }

    /**
     * Handles timer reset.
     *
     * Stops music, resets to first track, and clears auto-control flag.
     */
    private void onTimerReset() {
        if (!preferences.isAutoMusicControlEnabled() || !isMusicAutoControlled) {
            return;
        }

        mp3Player.resetToFirstTrack();
        isMusicAutoControlled = false;
        justStartedMusic = false;
        System.out.println("Timer reset - music reset to first track, auto-control cleared");
    }

    /**
     * Handles timer completion.
     *
     * Called when a Pomodoro session completes (time reaches 0).
     */
    private void onTimerComplete() {
        // Timer completion logic (no notification sound feature)
    }

    /**
     * Gets the Pomodoro session being monitored.
     *
     * @return the pomodoro session
     */
    public PomodoroSession getPomodoroSession() {
        return pomodoroSession;
    }

    /**
     * Gets the MP3 player being controlled.
     *
     * @return the mp3 player
     */
    public MP3Player getMp3Player() {
        return mp3Player;
    }

    /**
     * Gets the user preferences.
     *
     * @return the user preferences
     */
    public UserPreferences getPreferences() {
        return preferences;
    }
}
