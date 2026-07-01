package de.hsrm.mi.enia.pomodoro.presentation.views.customTimerView;

import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;
import javafx.scene.layout.GridPane;
import javafx.scene.layout.HBox;
import javafx.scene.layout.VBox;

/**
 * CustomTimerView provides an interface for editing timer durations.
 * This is a pure presentation component with no business logic.
 */
public class CustomTimerView extends VBox {

    private final Label titleLabel;
    private final TextField focusField;
    private final TextField shortBreakField;
    private final TextField longBreakField;
    private final Button setTimerButton;
    private final Button resetDefaultsButton;

    /**
     * Constructs the CustomTimerView with duration input fields and action buttons.
     */
    public CustomTimerView() {
        // Initialize title
        titleLabel = new Label("Custom Timer");
        titleLabel.getStyleClass().add("custom-timer-title");

        // Initialize text fields with default values (in minutes)
        focusField = new TextField("25");
        focusField.getStyleClass().add("duration-field");
        focusField.setPromptText("Minutes");
        focusField.setPrefColumnCount(4);

        shortBreakField = new TextField("5");
        shortBreakField.getStyleClass().add("duration-field");
        shortBreakField.setPromptText("Minutes");
        shortBreakField.setPrefColumnCount(4);

        longBreakField = new TextField("15");
        longBreakField.getStyleClass().add("duration-field");
        longBreakField.setPromptText("Minutes");
        longBreakField.setPrefColumnCount(4);

        // Create grid for labels and fields
        GridPane gridPane = new GridPane();
        gridPane.setHgap(16);
        gridPane.setVgap(12);
        gridPane.setAlignment(Pos.CENTER);

        // Add labels and fields to grid
        Label focusLabel = new Label("Focus:");
        focusLabel.getStyleClass().add("duration-label");
        gridPane.add(focusLabel, 0, 0);
        gridPane.add(focusField, 1, 0);

        Label shortLabel = new Label("Short Break:");
        shortLabel.getStyleClass().add("duration-label");
        gridPane.add(shortLabel, 0, 1);
        gridPane.add(shortBreakField, 1, 1);

        Label longLabel = new Label("Long Break:");
        longLabel.getStyleClass().add("duration-label");
        gridPane.add(longLabel, 0, 2);
        gridPane.add(longBreakField, 1, 2);

        // Initialize action buttons
        setTimerButton = new Button("Set Timer");
        setTimerButton.getStyleClass().addAll("custom-timer-button", "set-timer-button");

        resetDefaultsButton = new Button("Reset to Defaults");
        resetDefaultsButton.getStyleClass().addAll("custom-timer-button", "reset-defaults-button");

        // Create button container
        HBox buttonBox = new HBox(12);
        buttonBox.setAlignment(Pos.CENTER);
        buttonBox.getChildren().addAll(setTimerButton, resetDefaultsButton);

        // Configure main layout
        setAlignment(Pos.CENTER);
        setSpacing(20);
        setPadding(new Insets(24));
        getStyleClass().add("custom-timer-card");

        // Add all children
        getChildren().addAll(titleLabel, gridPane, buttonBox);
    }

    /**
     * Gets the focus duration text field.
     * @return The focus duration text field
     */
    public TextField getFocusField() {
        return focusField;
    }

    /**
     * Gets the short break duration text field.
     * @return The short break duration text field
     */
    public TextField getShortBreakField() {
        return shortBreakField;
    }

    /**
     * Gets the long break duration text field.
     * @return The long break duration text field
     */
    public TextField getLongBreakField() {
        return longBreakField;
    }

    /**
     * Gets the set timer button for event handler attachment.
     * @return The set timer button
     */
    public Button getSetTimerButton() {
        return setTimerButton;
    }

    /**
     * Gets the reset defaults button for event handler attachment.
     * @return The reset defaults button
     */
    public Button getResetDefaultsButton() {
        return resetDefaultsButton;
    }
}
