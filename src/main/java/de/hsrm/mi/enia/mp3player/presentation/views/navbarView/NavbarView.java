package de.hsrm.mi.enia.mp3player.presentation.views.navbarView;

import javafx.geometry.Insets;
import javafx.scene.control.Button;
import javafx.scene.layout.HBox;
import javafx.scene.layout.Priority;
import javafx.scene.layout.Region;

public class NavbarView extends HBox {

    // Navigation tabs
    private Button playerTab;
    private Button playlistTab;
    private Button settingsTab;
    private Region leftSpacer;
    private Region rightSpacer;

    public NavbarView() {
        initializeComponents();
        buildLayout();
    }

    private void initializeComponents() {
        playerTab = new Button("Player");

        playlistTab = new Button("Playlist");
        settingsTab = new Button("Settings");

        playerTab.getStyleClass().add("nav-tab");
        playlistTab.getStyleClass().add("nav-tab");
        settingsTab.getStyleClass().add("nav-tab");

        playerTab.setFocusTraversable(false);
        playlistTab.setFocusTraversable(false);
        settingsTab.setFocusTraversable(false);

        leftSpacer = new Region();
        rightSpacer = new Region();

        HBox.setHgrow(leftSpacer, Priority.ALWAYS);
        HBox.setHgrow(rightSpacer, Priority.ALWAYS);

        setTabSize(playerTab);
        setTabSize(playlistTab);
        setTabSize(settingsTab);
    }

    private void buildLayout() {
        this.getChildren().addAll(
                leftSpacer,
                playerTab,
                playlistTab,
                settingsTab,
                rightSpacer);

        this.getStyleClass().add("navbar");

        this.setPrefHeight(60);
        this.setMaxHeight(80);
        this.setMinHeight(50);
        this.setPadding(new Insets(5));
        this.setSpacing(10);
    }

    private void setTabSize(Button tab) {
        tab.setPrefWidth(140);
        tab.setPrefHeight(40);
        tab.setMinWidth(100);
        tab.setMaxWidth(180);
        tab.setMinHeight(35);
        tab.setMaxHeight(50);
    }

    public Button getPlayerTab() {
        return playerTab;
    }

    public Button getPlaylistTab() {
        return playlistTab;
    }

    public Button getSettingsTab() {
        return settingsTab;
    }

}
