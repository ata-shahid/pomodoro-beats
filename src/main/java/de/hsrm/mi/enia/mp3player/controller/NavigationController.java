package de.hsrm.mi.enia.mp3player.controller;

import de.hsrm.mi.enia.mp3player.presentation.views.navbarView.NavbarView;
import de.hsrm.mi.enia.mp3player.presentation.views.playerView.PlayerView;

/**
 * Manages view switching between Player, Playlist, and Settings.
 */
public class NavigationController {

    private NavbarView navbarView;
    private PlayerView playerView;

    public NavigationController(NavbarView navbarView, PlayerView playerView) {
        this.navbarView = navbarView;
        this.playerView = playerView;

        setupEventHandlers();
        showPlayerView();
    }

    private void setupEventHandlers() {
        navbarView.getPlayerTab().setOnAction(e -> showPlayerView());
        navbarView.getPlaylistTab().setOnAction(e -> showPlaylistView());
        navbarView.getSettingsTab().setOnAction(e -> showSettingsView());
    }

    private void showPlayerView() {
        updateNavbarState(navbarView.getPlayerTab());
        playerView.showPlayerLayout();
    }

    private void showPlaylistView() {
        updateNavbarState(navbarView.getPlaylistTab());
        playerView.showPlaylistLayout();
    }

    private void showSettingsView() {
        updateNavbarState(navbarView.getSettingsTab());
        playerView.showSettingsLayout();
    }

    private void updateNavbarState(javafx.scene.control.Button activeButton) {
        navbarView.getPlayerTab().getStyleClass().remove("current");
        navbarView.getPlaylistTab().getStyleClass().remove("current");
        navbarView.getSettingsTab().getStyleClass().remove("current");
        activeButton.getStyleClass().add("current");
    }
}
