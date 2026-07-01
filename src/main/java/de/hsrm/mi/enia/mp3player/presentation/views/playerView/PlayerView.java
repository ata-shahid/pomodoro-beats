package de.hsrm.mi.enia.mp3player.presentation.views.playerView;

import de.hsrm.mi.enia.mp3player.presentation.views.navbarView.NavbarView;
import de.hsrm.mi.enia.mp3player.presentation.views.playerView.controlsBoxView.ControlsBoxView;
import de.hsrm.mi.enia.mp3player.presentation.views.playerView.infoBoxView.InfoBoxView;
import de.hsrm.mi.enia.mp3player.presentation.views.playlistView.PlaylistView;
import de.hsrm.mi.enia.mp3player.presentation.views.settingsView.SettingsView;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.layout.BorderPane;
import javafx.scene.layout.StackPane;

public class PlayerView extends BorderPane {
    private NavbarView navbarView;
    private InfoBoxView infoBoxView;
    private ControlsBoxView controlsBoxView;
    private PlaylistView playlistView;
    private SettingsView settingsView;
    private StackPane centerContainer;

    public PlayerView() {
        initializeComponents();
        buildLayout();
    }

    private void initializeComponents() {
        navbarView = new NavbarView();
        infoBoxView = new InfoBoxView();
        controlsBoxView = new ControlsBoxView();
        playlistView = new PlaylistView();
        settingsView = new SettingsView();

        centerContainer = new StackPane(infoBoxView);
        centerContainer.setMaxWidth(800);
        centerContainer.setMaxHeight(400);
        centerContainer.setAlignment(Pos.CENTER);
    }

    private void buildLayout() {
        this.setTop(navbarView);
        this.setCenter(centerContainer);
        this.setBottom(controlsBoxView);

        navbarView.setAlignment(Pos.CENTER);

        this.setPadding(new Insets(10));
        BorderPane.setMargin(centerContainer, new Insets(10, 0, 10, 0));
    }

    public NavbarView getNavbarView() {
        return navbarView;
    }

    public InfoBoxView getInfoBoxView() {
        return infoBoxView;
    }

    public ControlsBoxView getControlsBoxView() {
        return controlsBoxView;
    }

    public PlaylistView getPlaylistView() {
        return playlistView;
    }

    public SettingsView getSettingsView() {
        return settingsView;
    }

    public void showPlayerLayout() {
        centerContainer.getChildren().clear();
        centerContainer.getChildren().add(infoBoxView);
        centerContainer.setMaxWidth(800);
        centerContainer.setMaxHeight(400);
        centerContainer.setAlignment(Pos.CENTER);
        this.setBottom(controlsBoxView);
    }

    public void showPlaylistLayout() {
        centerContainer.getChildren().clear();
        centerContainer.getChildren().add(playlistView);
        centerContainer.setMaxWidth(Double.MAX_VALUE);
        centerContainer.setMaxHeight(Double.MAX_VALUE);
        centerContainer.setAlignment(Pos.CENTER);
        this.setBottom(null);
    }

    public void showSettingsLayout() {
        centerContainer.getChildren().clear();
        centerContainer.getChildren().add(settingsView);
        centerContainer.setMaxWidth(Double.MAX_VALUE);
        centerContainer.setMaxHeight(Double.MAX_VALUE);
        centerContainer.setAlignment(Pos.CENTER);
        this.setBottom(null);
    }
}
