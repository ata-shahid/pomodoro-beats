package de.hsrm.mi.enia.pomodoro.controller;

import de.hsrm.mi.enia.pomodoro.business.ThemeManager;
import de.hsrm.mi.enia.pomodoro.model.PomodoroSession;
import de.hsrm.mi.enia.pomodoro.model.Theme;
import de.hsrm.mi.enia.pomodoro.presentation.views.settingsView.SettingsView;
import javafx.scene.Scene;

public class ThemeController {

    private final PomodoroSession model;
    private final SettingsView settingsView;
    private final Scene scene;
    private final ThemeManager themeManager;

    public ThemeController(PomodoroSession model, SettingsView settingsView, Scene scene, ThemeManager themeManager) {
        this.model = model;
        this.settingsView = settingsView;
        this.scene = scene;
        this.themeManager = themeManager;

        setupListeners();
        initializeTheme();
    }

    private void setupListeners() {
        settingsView.getThemeToggleGroup().selectedToggleProperty().addListener((observable, oldToggle, newToggle) -> {
            if (newToggle != null) {
                Theme selectedTheme = (Theme) newToggle.getUserData();
                onThemeSelected(selectedTheme);
            }
        });
    }

    private void initializeTheme() {
        Theme currentTheme = model.getCurrentTheme();
        settingsView.setSelectedTheme(currentTheme);
        themeManager.applyTheme(scene, currentTheme);
        System.out.println("Theme initialized: " + currentTheme);
    }

    private void onThemeSelected(Theme theme) {
        System.out.println("Theme selected: " + theme);

        model.setCurrentTheme(theme);
        themeManager.applyTheme(scene, theme);

        System.out.println("Theme applied successfully");
    }
}
