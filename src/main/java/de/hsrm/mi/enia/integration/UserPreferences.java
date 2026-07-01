package de.hsrm.mi.enia.integration;

import javafx.beans.property.BooleanProperty;
import javafx.beans.property.SimpleBooleanProperty;
import javafx.beans.property.SimpleStringProperty;
import javafx.beans.property.StringProperty;

/**
 * User settings for music integration with Pomodoro Beats.
 */
public class UserPreferences {

    private final BooleanProperty autoMusicControlEnabled;
    private final BooleanProperty pauseDuringFocus;
    private final BooleanProperty playDuringBreak;
    private final StringProperty focusPlaylist;
    private final StringProperty breakPlaylist;
    private final BooleanProperty presentationMode;

    public UserPreferences() {
        this.autoMusicControlEnabled = new SimpleBooleanProperty(false);
        this.pauseDuringFocus = new SimpleBooleanProperty(false);
        this.playDuringBreak = new SimpleBooleanProperty(false);
        this.focusPlaylist = new SimpleStringProperty(null);
        this.breakPlaylist = new SimpleStringProperty(null);
        this.presentationMode = new SimpleBooleanProperty(false);
    }

    public boolean isAutoMusicControlEnabled() {
        return autoMusicControlEnabled.get();
    }

    /**
     * Sets whether automatic music control is enabled.
     *
     * @param enabled true to enable auto control
     */
    public void setAutoMusicControlEnabled(boolean enabled) {
        this.autoMusicControlEnabled.set(enabled);
    }

    /**
     * Property for binding to UI controls.
     *
     * @return the autoMusicControlEnabled property
     */
    public BooleanProperty autoMusicControlEnabledProperty() {
        return autoMusicControlEnabled;
    }

    // Pause during focus preferences

    /**
     * Returns whether music should pause during focus sessions.
     *
     * @return true if music should pause during focus
     */
    public boolean isPauseDuringFocus() {
        return pauseDuringFocus.get();
    }

    /**
     * Sets whether music should pause during focus sessions.
     *
     * @param pause true to pause music during focus
     */
    public void setPauseDuringFocus(boolean pause) {
        this.pauseDuringFocus.set(pause);
    }

    /**
     * Property for binding to UI controls.
     *
     * @return the pauseDuringFocus property
     */
    public BooleanProperty pauseDuringFocusProperty() {
        return pauseDuringFocus;
    }

    // Play during break preferences

    /**
     * Returns whether music should play during break sessions.
     *
     * @return true if music should play during breaks
     */
    public boolean isPlayDuringBreak() {
        return playDuringBreak.get();
    }

    /**
     * Sets whether music should play during break sessions.
     *
     * @param play true to play music during breaks
     */
    public void setPlayDuringBreak(boolean play) {
        this.playDuringBreak.set(play);
    }

    /**
     * Property for binding to UI controls.
     *
     * @return the playDuringBreak property
     */
    public BooleanProperty playDuringBreakProperty() {
        return playDuringBreak;
    }

    // Focus playlist preferences

    /**
     * Returns the name of the playlist for focus sessions.
     *
     * @return the focus playlist name, or null if none selected
     */
    public String getFocusPlaylist() {
        return focusPlaylist.get();
    }

    /**
     * Sets the playlist for focus sessions.
     *
     * @param playlistName the name of the focus playlist
     */
    public void setFocusPlaylist(String playlistName) {
        this.focusPlaylist.set(playlistName);
    }

    /**
     * Property for binding to UI controls.
     *
     * @return the focusPlaylist property
     */
    public StringProperty focusPlaylistProperty() {
        return focusPlaylist;
    }

    // Break playlist preferences

    /**
     * Returns the name of the playlist for break sessions.
     *
     * @return the break playlist name, or null if none selected
     */
    public String getBreakPlaylist() {
        return breakPlaylist.get();
    }

    /**
     * Sets the playlist for break sessions.
     *
     * @param playlistName the name of the break playlist
     */
    public void setBreakPlaylist(String playlistName) {
        this.breakPlaylist.set(playlistName);
    }

    /**
     * Property for binding to UI controls.
     *
     * @return the breakPlaylist property
     */
    public StringProperty breakPlaylistProperty() {
        return breakPlaylist;
    }

    // Presentation mode preferences

    /**
     * Returns whether presentation mode is enabled.
     * When enabled, time runs 60x faster (1 minute = 1 second) for demo purposes.
     *
     * @return true if presentation mode is enabled
     */
    public boolean isPresentationMode() {
        return presentationMode.get();
    }

    /**
     * Sets whether presentation mode is enabled.
     *
     * @param enabled true to enable presentation mode
     */
    public void setPresentationMode(boolean enabled) {
        this.presentationMode.set(enabled);
    }

    /**
     * Property for binding to UI controls.
     *
     * @return the presentationMode property
     */
    public BooleanProperty presentationModeProperty() {
        return presentationMode;
    }
}
