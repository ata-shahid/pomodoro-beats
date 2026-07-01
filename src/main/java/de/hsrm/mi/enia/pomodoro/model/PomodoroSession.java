package de.hsrm.mi.enia.pomodoro.model;

import javafx.beans.property.BooleanProperty;
import javafx.beans.property.IntegerProperty;
import javafx.beans.property.ObjectProperty;
import javafx.beans.property.SimpleBooleanProperty;
import javafx.beans.property.SimpleIntegerProperty;
import javafx.beans.property.SimpleObjectProperty;

/**
 * Central state container for Pomodoro Beats.
 */
public class PomodoroSession {

    private final ObjectProperty<TimerDurations> durations;
    private final ObjectProperty<TimerMode> currentMode;
    private final IntegerProperty timeRemaining;
    private final IntegerProperty totalDuration;
    private final BooleanProperty isRunning;
    private final IntegerProperty completedSessions;
    private final ObjectProperty<Theme> currentTheme;

    public PomodoroSession() {
        this.durations = new SimpleObjectProperty<>(TimerDurations.DEFAULT_DURATIONS);
        this.currentMode = new SimpleObjectProperty<>(TimerMode.FOCUS);
        this.timeRemaining = new SimpleIntegerProperty(TimerDurations.DEFAULT_DURATIONS.getFocusDuration());
        this.totalDuration = new SimpleIntegerProperty(TimerDurations.DEFAULT_DURATIONS.getFocusDuration());
        this.isRunning = new SimpleBooleanProperty(false);
        this.completedSessions = new SimpleIntegerProperty(0);
        this.currentTheme = new SimpleObjectProperty<>(Theme.NAVY);
    }

    // Property accessors

    public ObjectProperty<TimerDurations> durationsProperty() {
        return durations;
    }

    public TimerDurations getDurations() {
        return durations.get();
    }

    public void setDurations(TimerDurations durations) {
        this.durations.set(durations);
    }

    public ObjectProperty<TimerMode> currentModeProperty() {
        return currentMode;
    }

    public TimerMode getCurrentMode() {
        return currentMode.get();
    }

    public void setCurrentMode(TimerMode mode) {
        this.currentMode.set(mode);
    }

    public IntegerProperty timeRemainingProperty() {
        return timeRemaining;
    }

    public int getTimeRemaining() {
        return timeRemaining.get();
    }

    public void setTimeRemaining(int seconds) {
        this.timeRemaining.set(seconds);
    }

    public IntegerProperty totalDurationProperty() {
        return totalDuration;
    }

    public int getTotalDuration() {
        return totalDuration.get();
    }

    public void setTotalDuration(int seconds) {
        this.totalDuration.set(seconds);
    }

    public BooleanProperty isRunningProperty() {
        return isRunning;
    }

    public boolean isRunning() {
        return isRunning.get();
    }

    public void setRunning(boolean running) {
        this.isRunning.set(running);
    }

    public IntegerProperty completedSessionsProperty() {
        return completedSessions;
    }

    public int getCompletedSessions() {
        return completedSessions.get();
    }

    public void setCompletedSessions(int count) {
        this.completedSessions.set(count);
    }

    public void incrementCompletedSessions() {
        this.completedSessions.set(completedSessions.get() + 1);
    }
    public ObjectProperty<Theme> currentThemeProperty() {
        return currentTheme;
    }

    public Theme getCurrentTheme() {
        return currentTheme.get();
    }

    public void setCurrentTheme(Theme theme) {
        this.currentTheme.set(theme);
    }
}
