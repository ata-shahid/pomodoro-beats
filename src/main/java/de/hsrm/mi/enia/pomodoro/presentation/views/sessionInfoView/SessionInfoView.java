package de.hsrm.mi.enia.pomodoro.presentation.views.sessionInfoView;

import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.control.Label;
import javafx.scene.layout.GridPane;
import javafx.scene.layout.VBox;

public class SessionInfoView extends GridPane {

    private final Label completedCountLabel;
    private final Label completedTextLabel;
    private final Label nextSessionTypeLabel;
    private final Label nextSessionTextLabel;
    private final VBox completedContainer;
    private final VBox nextSessionContainer;

    public SessionInfoView() {
        completedCountLabel = new Label("0");
        completedCountLabel.getStyleClass().add("session-count-number");

        completedTextLabel = new Label("Completed Today");
        completedTextLabel.getStyleClass().add("session-count-text");

        completedContainer = new VBox(4, completedCountLabel, completedTextLabel);
        completedContainer.setAlignment(Pos.CENTER);
        completedContainer.getStyleClass().add("session-pill");
        completedContainer.setPadding(new Insets(12, 16, 12, 16));

        nextSessionTextLabel = new Label("Next Session");
        nextSessionTextLabel.getStyleClass().add("next-session-label-text");

        nextSessionTypeLabel = new Label("🎯 Focus");
        nextSessionTypeLabel.getStyleClass().add("next-session-type");

        nextSessionContainer = new VBox(4, nextSessionTextLabel, nextSessionTypeLabel);
        nextSessionContainer.setAlignment(Pos.CENTER);
        nextSessionContainer.getStyleClass().add("session-pill");
        nextSessionContainer.setPadding(new Insets(12, 16, 12, 16));

        // Configure grid layout
        setHgap(16);
        setVgap(0);
        setAlignment(Pos.CENTER);
        getStyleClass().add("session-info-container");

        // Add containers to grid (2 columns)
        add(completedContainer, 0, 0);
        add(nextSessionContainer, 1, 0);
    }

    /**
     * Gets the label showing the number of completed sessions.
     * Controllers bind this to the model's completedSessions property.
     * @return The completed count label
     */
    public Label getCompletedCountLabel() {
        return completedCountLabel;
    }

    /**
     * Gets the label showing the next session type.
     * Controllers update this based on the upcoming mode.
     * @return The next session type label
     */
    public Label getNextSessionTypeLabel() {
        return nextSessionTypeLabel;
    }
}
