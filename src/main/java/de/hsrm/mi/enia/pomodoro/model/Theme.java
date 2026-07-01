package de.hsrm.mi.enia.pomodoro.model;

public enum Theme {
    NAVY("Navy", "🌊"),
    MATCHA("Matcha", "🍵"),
    LAVENDER("Lavender", "💜");

    private final String displayName;
    private final String emoji;

    Theme(String displayName, String emoji) {
        this.displayName = displayName;
        this.emoji = emoji;
    }

    public String getDisplayName() {
        return displayName;
    }

    public String getEmoji() {
        return emoji;
    }
}
