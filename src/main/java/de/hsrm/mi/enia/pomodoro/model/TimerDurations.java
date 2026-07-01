package de.hsrm.mi.enia.pomodoro.model;

/**
 * Configurable durations for Pomodoro sessions (default: 25-5-15 minutes).
 */
public class TimerDurations {

    public static final TimerDurations DEFAULT_DURATIONS = new TimerDurations(
        25 * 60,
        5 * 60,
        15 * 60
    );

    private final int focusDuration;
    private final int shortBreakDuration;
    private final int longBreakDuration;

    public TimerDurations(int focusDuration, int shortBreakDuration, int longBreakDuration) {
        if (focusDuration <= 0 || shortBreakDuration <= 0 || longBreakDuration <= 0) {
            throw new IllegalArgumentException("All durations must be greater than 0");
        }
        this.focusDuration = focusDuration;
        this.shortBreakDuration = shortBreakDuration;
        this.longBreakDuration = longBreakDuration;
    }

    public int getDuration(TimerMode mode) {
        switch (mode) {
            case FOCUS:
                return focusDuration;
            case SHORT_BREAK:
                return shortBreakDuration;
            case LONG_BREAK:
                return longBreakDuration;
            default:
                throw new IllegalArgumentException("Unknown timer mode: " + mode);
        }
    }

    public int getFocusDuration() {
        return focusDuration;
    }

    public int getShortBreakDuration() {
        return shortBreakDuration;
    }

    public int getLongBreakDuration() {
        return longBreakDuration;
    }

    public TimerDurations validate() {
        if (focusDuration <= 0 || shortBreakDuration <= 0 || longBreakDuration <= 0) {
            throw new IllegalArgumentException("All durations must be greater than 0");
        }
        return this;
    }
}
