package de.hsrm.mi.enia.integration;

import de.hsrm.mi.enia.pomodoro.presentation.views.settingsView.SettingsView;

/**
 * Controller for music integration settings in the SettingsView.
 *
 * Wires checkboxes to UserPreferences properties using bidirectional bindings.
 * This ensures the UI and preferences model stay in sync automatically.
 */
public class MusicSettingsController {

    private final UserPreferences preferences;
    private final SettingsView view;

    /**
     * Constructs the MusicSettingsController and sets up bidirectional bindings.
     *
     * @param preferences the user preferences model
     * @param view the settings view
     */
    public MusicSettingsController(UserPreferences preferences, SettingsView view) {
        this.preferences = preferences;
        this.view = view;

        setupBindings();
        initializeView();
    }

    /**
     * Sets up bidirectional bindings between view controls and preferences.
     */
    private void setupBindings() {
        // Bind checkboxes to preference properties
        view.getAutoMusicControlCheckbox().selectedProperty()
            .bindBidirectional(preferences.autoMusicControlEnabledProperty());

        view.getPauseDuringFocusCheckbox().selectedProperty()
            .bindBidirectional(preferences.pauseDuringFocusProperty());

        view.getPlayDuringBreakCheckbox().selectedProperty()
            .bindBidirectional(preferences.playDuringBreakProperty());

        view.getPresentationModeCheckbox().selectedProperty()
            .bindBidirectional(preferences.presentationModeProperty());
    }

    /**
     * Initializes the view with current preference values.
     */
    private void initializeView() {
        // Bindings will automatically sync values
        System.out.println("MusicSettingsController initialized - preferences bound to UI");
    }

    /**
     * Gets the user preferences.
     *
     * @return the user preferences
     */
    public UserPreferences getPreferences() {
        return preferences;
    }
}
