package de.hsrm.mi.enia.pomodoro.model;

public enum TimerMode {
    FOCUS("Focus"),
    SHORT_BREAK("Short Break"),
    LONG_BREAK("Long Break");

    private final String displayName;

    TimerMode(String displayName) {
        this.displayName = displayName;
    }

    public String getDisplayName() {
        return displayName;
    }

    public boolean isFocus() {
        return this == FOCUS;
    }

    public boolean isBreak() {
        return this == SHORT_BREAK || this == LONG_BREAK;
    }
}
