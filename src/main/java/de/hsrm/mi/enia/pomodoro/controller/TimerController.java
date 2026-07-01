package de.hsrm.mi.enia.pomodoro.controller;

import de.hsrm.mi.enia.pomodoro.business.PomodoroTimerService;
import de.hsrm.mi.enia.pomodoro.model.PomodoroSession;
import de.hsrm.mi.enia.pomodoro.presentation.util.TimeFormatter;
import de.hsrm.mi.enia.pomodoro.presentation.views.timerView.TimerView;
import javafx.beans.binding.Bindings;
import javafx.beans.binding.DoubleBinding;
import javafx.beans.binding.StringBinding;

/**
 * Wires timer view to business logic via property bindings.
 */
public class TimerController {

    private final PomodoroSession model;
    private final PomodoroTimerService timerService;
    private final TimerView view;

    public TimerController(PomodoroSession model, PomodoroTimerService timerService, TimerView view) {
        this.model = model;
        this.timerService = timerService;
        this.view = view;

        setupBindings();
        setupEventHandlers();
        setupListeners();
    }

    private void setupBindings() {
        StringBinding formattedTime = Bindings.createStringBinding(
            () -> TimeFormatter.formatTime(model.getTimeRemaining()),
            model.timeRemainingProperty()
        );
        view.getTimerDisplayView().getTimeLabel().textProperty().bind(formattedTime);

        // Bind progress bar to calculated progress percentage
        DoubleBinding progress = Bindings.createDoubleBinding(
            () -> {
                int total = model.getTotalDuration();
                int remaining = model.getTimeRemaining();
                if (total <= 0) return 0.0;
                return (total - remaining) / (double) total;
            },
            model.timeRemainingProperty(),
            model.totalDurationProperty()
        );
        view.getProgressBarView().progressProperty().bind(progress);

        model.isRunningProperty().addListener((obs, wasRunning, isRunning) -> {
            if (isRunning) {
                view.getTimerControlsView().showPauseIcon();
            } else {
                view.getTimerControlsView().showPlayIcon();
            }
        });

        if (model.isRunning()) {
            view.getTimerControlsView().showPauseIcon();
        } else {
            view.getTimerControlsView().showPlayIcon();
        }
    }

    private void setupEventHandlers() {
        view.getTimerControlsView().getPlayPauseButton().setOnAction(event -> {
            if (model.isRunning()) {
                timerService.pause();
            } else {
                timerService.start();
            }
        });

        view.getTimerControlsView().getResetButton().setOnAction(event -> {
            timerService.reset();
        });
    }

    /**
     * Sets up listeners to react to model state changes.
     * This is used for logic that needs to execute on state changes
     * (as opposed to bindings which are for display updates).
     */
    private void setupListeners() {
        // Listen for timer mode changes to update UI
        model.currentModeProperty().addListener((obs, oldMode, newMode) -> {
            System.out.println("Timer mode changed: " + oldMode + " → " + newMode);
        });
    }
}
