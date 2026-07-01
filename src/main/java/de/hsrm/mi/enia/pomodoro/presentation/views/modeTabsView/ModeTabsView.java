package de.hsrm.mi.enia.pomodoro.presentation.views.modeTabsView;

import de.hsrm.mi.enia.pomodoro.model.TimerMode;
import javafx.geometry.Pos;
import javafx.scene.control.Label;
import javafx.scene.layout.HBox;

/**
 * ModeTabsView displays visual indicators for timer modes (Focus, Short Break, Long Break).
 * This is a visual-only component - tabs are NOT clickable, only show current state.
 * Matches the React design with rounded container and smooth transitions.
 * This is a pure presentation component with no business logic.
 */
public class ModeTabsView extends HBox {

    private final Label focusTab;
    private final Label shortBreakTab;
    private final Label longBreakTab;

    /**
     * Constructs the ModeTabsView with three mode indicator tabs.
     */
    public ModeTabsView() {
        // Initialize tab labels (visual indicators only)
        focusTab = new Label("Focus");
        focusTab.getStyleClass().add("mode-tab");
        focusTab.setMouseTransparent(true); // Not clickable

        shortBreakTab = new Label("Short Break");
        shortBreakTab.getStyleClass().add("mode-tab");
        shortBreakTab.setMouseTransparent(true); // Not clickable

        longBreakTab = new Label("Long Break");
        longBreakTab.getStyleClass().add("mode-tab");
        longBreakTab.setMouseTransparent(true); // Not clickable

        // Configure layout - container with spacing between tabs
        setAlignment(Pos.CENTER);
        setSpacing(4);
        getStyleClass().add("mode-tabs-container");

        // Add children
        getChildren().addAll(focusTab, shortBreakTab, longBreakTab);

        // Set initial active mode (Focus)
        updateActiveMode(TimerMode.FOCUS);
    }

    /**
     * Updates the visual indicator to show which mode is currently active.
     * This method is called by the controller when the timer mode changes.
     * Only one tab will be highlighted at a time.
     * @param activeMode The currently active timer mode
     */
    public void updateActiveMode(TimerMode activeMode) {
        // Remove active class from all tabs
        focusTab.getStyleClass().remove("mode-tab-active");
        shortBreakTab.getStyleClass().remove("mode-tab-active");
        longBreakTab.getStyleClass().remove("mode-tab-active");

        // Add active class to the appropriate tab
        switch (activeMode) {
            case FOCUS:
                focusTab.getStyleClass().add("mode-tab-active");
                break;
            case SHORT_BREAK:
                shortBreakTab.getStyleClass().add("mode-tab-active");
                break;
            case LONG_BREAK:
                longBreakTab.getStyleClass().add("mode-tab-active");
                break;
        }
    }
}
