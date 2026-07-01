package de.hsrm.mi.enia.pomodoro.business;

import de.hsrm.mi.enia.pomodoro.model.TimerMode;

/**
 * Handles Pomodoro session transitions and auto-start logic.
 */
public class SessionManager {

    private static final int LONG_BREAK_INTERVAL = 4;

    /**
     * Every 4th focus session triggers long break, otherwise short break.
     * Breaks always return to focus.
     */
    public static TimerMode getNextMode(TimerMode currentMode, int completedSessions) {
        if (currentMode.isFocus()) {
            // completedSessions is already incremented, so sessions 4,8,12... get long break
            return (completedSessions % LONG_BREAK_INTERVAL == 0) ? TimerMode.LONG_BREAK : TimerMode.SHORT_BREAK;
        } else {
            return TimerMode.FOCUS;
        }
    }

    /**
     * Don't auto-start focus after long break - requires manual start.
     */
    public static boolean shouldAutoStart(TimerMode completedMode) {
        return completedMode == TimerMode.FOCUS || completedMode == TimerMode.SHORT_BREAK;
    }

    public static String getNextSessionLabel(TimerMode currentMode, int completedSessions) {
        TimerMode nextMode = getNextMode(currentMode, completedSessions);
        return nextMode.getDisplayName();
    }
}
