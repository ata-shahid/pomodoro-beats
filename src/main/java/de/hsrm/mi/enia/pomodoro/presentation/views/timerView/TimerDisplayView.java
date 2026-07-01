package de.hsrm.mi.enia.pomodoro.presentation.views.timerView;

import javafx.geometry.Pos;
import javafx.scene.control.Label;
import javafx.scene.layout.StackPane;

/**
 * TimerDisplayView shows the countdown timer in MM:SS format.
 * This is a pure presentation component with no business logic.
 */
public class TimerDisplayView extends StackPane {

    private final Label timeLabel;

    /**
     * Constructs the TimerDisplayView with a default time display.
     */
    public TimerDisplayView() {
        // Initialize time label
        timeLabel = new Label("25:00");
        timeLabel.getStyleClass().add("timer-display");

        // Configure layout
        setAlignment(Pos.CENTER);
        getStyleClass().add("timer-display-view");

        // Add children
        getChildren().add(timeLabel);
    }

    /**
     * Gets the time label for binding to model properties.
     * @return The time label
     */
    public Label getTimeLabel() {
        return timeLabel;
    }
}
