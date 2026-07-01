package de.hsrm.mi.enia.pomodoro.presentation.views.timerView;

import de.hsrm.mi.enia.pomodoro.presentation.views.sessionInfoView.SessionInfoView;
import javafx.geometry.Pos;
import javafx.scene.layout.VBox;

public class TimerView extends VBox {

    private final TimerDisplayView timerDisplayView;
    private final ProgressBarView progressBarView;
    private final TimerControlsView timerControlsView;
    private final SessionInfoView sessionInfoView;

    public TimerView() {
        timerDisplayView = new TimerDisplayView();
        progressBarView = new ProgressBarView();
        timerControlsView = new TimerControlsView();
        sessionInfoView = new SessionInfoView();

        setAlignment(Pos.CENTER);
        setSpacing(24);
        getStyleClass().add("timer-card");

        getChildren().addAll(
            timerDisplayView,
            progressBarView,
            timerControlsView,
            sessionInfoView
        );
    }

    public TimerDisplayView getTimerDisplayView() {
        return timerDisplayView;
    }

    public ProgressBarView getProgressBarView() {
        return progressBarView;
    }

    public TimerControlsView getTimerControlsView() {
        return timerControlsView;
    }

    public SessionInfoView getSessionInfoView() {
        return sessionInfoView;
    }
}
