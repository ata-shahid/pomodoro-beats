package de.hsrm.mi.enia.pomodoro.presentation.util;

/**
 * Formats seconds as MM:SS (e.g., 90 → "01:30").
 */
public class TimeFormatter {

    public static String formatTime(int seconds) {
        if (seconds < 0) {
            seconds = 0;
        }

        int minutes = seconds / 60;
        int remainingSeconds = seconds % 60;

        // Format with zero-padding: MM:SS
        return String.format("%02d:%02d", minutes, remainingSeconds);
    }
}
