package de.hsrm.mi.enia.pomodoro.controller;

import de.hsrm.mi.enia.pomodoro.model.PomodoroSession;
import de.hsrm.mi.enia.pomodoro.presentation.views.modeTabsView.ModeTabsView;

public class ModeTabsController {

    private final PomodoroSession model;
    private final ModeTabsView view;

    public ModeTabsController(PomodoroSession model, ModeTabsView view) {
        this.model = model;
        this.view = view;

        setupListeners();
        view.updateActiveMode(model.getCurrentMode());
    }

    private void setupListeners() {
        model.currentModeProperty().addListener((obs, oldMode, newMode) -> {
            view.updateActiveMode(newMode);
        });
    }
}
