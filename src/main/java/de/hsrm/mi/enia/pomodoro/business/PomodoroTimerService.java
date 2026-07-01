package de.hsrm.mi.enia.pomodoro.business;

import de.hsrm.mi.enia.integration.UserPreferences;
import de.hsrm.mi.enia.pomodoro.model.PomodoroSession;
import de.hsrm.mi.enia.pomodoro.model.TimerMode;
import javafx.animation.KeyFrame;
import javafx.animation.Timeline;
import javafx.util.Duration;

/**
 * Timer countdown engine using JavaFX Timeline.
 */
public class PomodoroTimerService {

    private final PomodoroSession session;
    private final UserPreferences userPreferences;
    private Timeline countdownTimeline;

    public PomodoroTimerService(PomodoroSession session, UserPreferences userPreferences) {
        this.session = session;
        this.userPreferences = userPreferences;
        initializeTimeline();

        // Reinitialize timeline when presentation mode changes speed
        userPreferences.presentationModeProperty().addListener((obs, oldVal, newVal) -> {
            boolean wasRunning = session.isRunning();
            if (wasRunning) {
                pause();
            }
            initializeTimeline();
            if (wasRunning) {
                start();
            }
        });
    }

    /**
     * Presentation mode runs 60x faster (1 real second = 1 timer minute).
     */
    private void initializeTimeline() {
        double intervalMs = userPreferences.isPresentationMode() ? (1000.0 / 60.0) : 1000.0;
        countdownTimeline = new Timeline(
            new KeyFrame(Duration.millis(intervalMs), event -> tick())
        );
        countdownTimeline.setCycleCount(Timeline.INDEFINITE);
    }

    public void start() {
        if (!session.isRunning()) {
            session.setRunning(true);
            countdownTimeline.play();
            System.out.println("Timer started - Mode: " + session.getCurrentMode().getDisplayName() +
                             ", Time: " + session.getTimeRemaining() + "s");
        }
    }

    public void pause() {
        if (session.isRunning()) {
            session.setRunning(false);
            countdownTimeline.pause();
            System.out.println("Timer paused - Time remaining: " + session.getTimeRemaining() + "s");
        }
    }

    public void stop() {
        if (session.isRunning()) {
            session.setRunning(false);
            countdownTimeline.stop();
        }
    }

    public void reset() {
        stop();

        // Reset to FOCUS mode with appropriate duration
        TimerMode focusMode = TimerMode.FOCUS;
        int focusDuration = session.getDurations().getDuration(focusMode);

        session.setCurrentMode(focusMode);
        session.setTimeRemaining(focusDuration);
        session.setTotalDuration(focusDuration);
        session.setCompletedSessions(0);

        System.out.println("Timer reset to Focus mode - Duration: " + focusDuration + "s");
    }

    public void switchMode(TimerMode newMode) {
        stop();

        int newDuration = session.getDurations().getDuration(newMode);
        session.setCurrentMode(newMode);
        session.setTimeRemaining(newDuration);
        session.setTotalDuration(newDuration);

        System.out.println("Switched to " + newMode.getDisplayName() +
                         " mode - Duration: " + newDuration + "s");
    }

    private void tick() {
        int currentTime = session.getTimeRemaining();

        if (currentTime > 0) {
            session.setTimeRemaining(currentTime - 1);
        } else {
            onTimerComplete();
        }
    }

    /**
     * Increments session count (if focus),
     * switches to next mode, and auto-starts if appropriate.
     */
    private void onTimerComplete() {
        stop();

        TimerMode completedMode = session.getCurrentMode();
        int completedSessions = session.getCompletedSessions();

        System.out.println("Timer completed - Mode: " + completedMode.getDisplayName() +
                         ", Sessions: " + completedSessions);

        // Increment session counter if focus session was completed
        if (completedMode.isFocus()) {
            session.incrementCompletedSessions();
            completedSessions = session.getCompletedSessions();
            System.out.println("Focus session completed! Total sessions: " + completedSessions);
        }

        // Determine next mode based on business rules
        TimerMode nextMode = SessionManager.getNextMode(completedMode, completedSessions);

        switchMode(nextMode);

        // Auto-start if appropriate
        if (SessionManager.shouldAutoStart(completedMode)) {
            System.out.println("Auto-starting " + nextMode.getDisplayName() + " mode");
            start();
        } else {
            System.out.println(nextMode.getDisplayName() + " mode ready - manual start required");
        }
    }

    /**
     * Cleans up resources when the service is no longer needed.
     *
     * Stops the timeline and releases resources. Should be called
     * when the application is closing.
     */
    public void shutdown() {
        stop();
        if (countdownTimeline != null) {
            countdownTimeline.stop();
        }
        System.out.println("PomodoroTimerService shutdown");
    }
}
