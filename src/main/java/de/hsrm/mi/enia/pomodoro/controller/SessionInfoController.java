package de.hsrm.mi.enia.pomodoro.controller;

import de.hsrm.mi.enia.pomodoro.business.SessionManager;
import de.hsrm.mi.enia.pomodoro.model.PomodoroSession;
import de.hsrm.mi.enia.pomodoro.presentation.views.sessionInfoView.SessionInfoView;
import javafx.beans.binding.Bindings;
import javafx.beans.binding.StringBinding;

public class SessionInfoController {

    private final PomodoroSession model;
    private final SessionInfoView view;

    public SessionInfoController(PomodoroSession model, SessionInfoView view) {
        this.model = model;
        this.view = view;

        setupBindings();
    }

    private void setupBindings() {
        StringBinding completedCountText = Bindings.createStringBinding(
            () -> String.valueOf(model.getCompletedSessions()),
            model.completedSessionsProperty()
        );
        view.getCompletedCountLabel().textProperty().bind(completedCountText);

        // Add emoji prefix based on next session type
        StringBinding nextSessionText = Bindings.createStringBinding(
            () -> {
                // When showing "next" session during focus, we need to simulate what will happen
                // after THIS focus session completes (completedSessions + 1)
                int sessionsAfterCompletion = model.getCurrentMode().isFocus()
                    ? model.getCompletedSessions() + 1
                    : model.getCompletedSessions();

                String nextMode = SessionManager.getNextSessionLabel(
                    model.getCurrentMode(),
                    sessionsAfterCompletion
                );
                // Add emoji prefix based on session type
                if (nextMode.contains("Short") || nextMode.contains("Break")) {
                    return "☕ " + nextMode;
                } else if (nextMode.contains("Long")) {
                    return "🌙 " + nextMode;
                } else {
                    return "🎯 " + nextMode;
                }
            },
            model.currentModeProperty(),
            model.completedSessionsProperty()
        );
        view.getNextSessionTypeLabel().textProperty().bind(nextSessionText);
    }
}
