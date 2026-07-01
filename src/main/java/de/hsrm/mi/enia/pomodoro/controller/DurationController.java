package de.hsrm.mi.enia.pomodoro.controller;

import de.hsrm.mi.enia.pomodoro.business.PomodoroTimerService;
import de.hsrm.mi.enia.pomodoro.model.PomodoroSession;
import de.hsrm.mi.enia.pomodoro.model.TimerDurations;
import de.hsrm.mi.enia.pomodoro.presentation.views.customTimerView.CustomTimerView;
import javafx.scene.control.Alert;
import javafx.scene.control.Alert.AlertType;

/**
 * Handles custom duration editing with validation.
 */
public class DurationController {

    private final PomodoroSession model;
    private final PomodoroTimerService timerService;
    private final CustomTimerView view;

    public DurationController(PomodoroSession model, PomodoroTimerService timerService, CustomTimerView view) {
        this.model = model;
        this.timerService = timerService;
        this.view = view;

        initializeFields();
        setupEventHandlers();
    }

    private void initializeFields() {
        TimerDurations durations = model.getDurations();
        view.getFocusField().setText(String.valueOf(durations.getFocusDuration() / 60));
        view.getShortBreakField().setText(String.valueOf(durations.getShortBreakDuration() / 60));
        view.getLongBreakField().setText(String.valueOf(durations.getLongBreakDuration() / 60));
    }

    private void setupEventHandlers() {
        view.getSetTimerButton().setOnAction(event -> onSetTimer());
        view.getResetDefaultsButton().setOnAction(event -> onResetDefaults());
    }

    private void onSetTimer() {
        try {
            // Convert minutes to seconds
            int focusDuration = parseMinutes(view.getFocusField().getText());
            int shortBreakDuration = parseMinutes(view.getShortBreakField().getText());
            int longBreakDuration = parseMinutes(view.getLongBreakField().getText());
            if (focusDuration <= 0 || shortBreakDuration <= 0 || longBreakDuration <= 0) {
                showError("Invalid Input", "All durations must be greater than 0.");
                return;
            }

            // Create new durations and validate
            TimerDurations newDurations = new TimerDurations(
                focusDuration * 60,
                shortBreakDuration * 60,
                longBreakDuration * 60
            );

            // Update model and reset timer
            model.setDurations(newDurations);
            timerService.reset();

            System.out.println("Durations updated: Focus=" + focusDuration + "m, Short=" +
                             shortBreakDuration + "m, Long=" + longBreakDuration + "m");

        } catch (NumberFormatException e) {
            showError("Invalid Input", "Please enter valid numbers for all durations.");
        }
    }

    /**
     * Handles the "Reset to Defaults" button click.
     * Restores default durations and resets the timer.
     */
    private void onResetDefaults() {
        model.setDurations(TimerDurations.DEFAULT_DURATIONS);
        timerService.reset();
        initializeFields(); // Update text fields to show defaults
        System.out.println("Durations reset to defaults: 25m, 5m, 15m");
    }

    /**
     * Parses a string as minutes and returns seconds.
     *
     * @param text The text to parse
     * @return The value in seconds
     * @throws NumberFormatException if text is not a valid number
     */
    private int parseMinutes(String text) throws NumberFormatException {
        return Integer.parseInt(text.trim());
    }

    /**
     * Shows an error alert dialog.
     *
     * @param title The alert title
     * @param message The error message
     */
    private void showError(String title, String message) {
        Alert alert = new Alert(AlertType.ERROR);
        alert.setTitle(title);
        alert.setHeaderText(null);
        alert.setContentText(message);
        alert.showAndWait();
    }
}
