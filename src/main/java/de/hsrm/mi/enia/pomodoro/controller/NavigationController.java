package de.hsrm.mi.enia.pomodoro.controller;

import de.hsrm.mi.enia.pomodoro.presentation.views.PomodoroMainView;
import de.hsrm.mi.enia.pomodoro.presentation.views.settingsView.SettingsView;
import javafx.scene.Node;
import javafx.scene.layout.StackPane;

/**
 * Page routing between main timer and settings.
 * Swaps visible view in StackPane container.
 */
public class NavigationController {

    private final StackPane rootContainer;
    private final PomodoroMainView mainView;
    private final SettingsView settingsView;
    private final Node mainContent;
    private final Node settingsContent;

    /**
     * Constructs NavigationController with view dependencies.
     *
     * @param rootContainer StackPane that holds both views
     * @param mainView      Main timer page view
     * @param settingsView  Settings page view
     */
    public NavigationController(StackPane rootContainer, PomodoroMainView mainView, SettingsView settingsView,
            Node mainContent, Node settingsContent) {
        this.rootContainer = rootContainer;
        this.mainView = mainView;
        this.settingsView = settingsView;
        this.mainContent = mainContent;
        this.settingsContent = settingsContent;

        setupEventHandlers();
        showMainPage(); // Start on main page
    }

    /**
     * Setup event handlers for navigation buttons.
     */
    private void setupEventHandlers() {
        // Settings button on main page
        mainView.getSettingsButton().setOnAction(e -> showSettingsPage());

        // Back button on settings page
        settingsView.getBackButton().setOnAction(e -> showMainPage());
    }

    /**
     * Navigate to main timer page.
     */
    public void showMainPage() {
        rootContainer.getChildren().clear();
        rootContainer.getChildren().add(mainContent);
        System.out.println("Navigation: Showing main page");
    }

    /**
     * Navigate to settings page.
     */
    public void showSettingsPage() {
        rootContainer.getChildren().clear();
        rootContainer.getChildren().add(settingsContent);
        System.out.println("Navigation: Showing settings page");
    }
}
