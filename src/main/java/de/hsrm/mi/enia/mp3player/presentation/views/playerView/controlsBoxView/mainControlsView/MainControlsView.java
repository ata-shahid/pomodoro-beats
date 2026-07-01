package de.hsrm.mi.enia.mp3player.presentation.views.playerView.controlsBoxView.mainControlsView;

import de.hsrm.mi.enia.mp3player.presentation.views.playerView.controlsBoxView.mainControlsView.songControlsView.SongControlsView;
import de.hsrm.mi.enia.mp3player.presentation.views.playerView.controlsBoxView.mainControlsView.volumeControlsView.VolumeControlsView;
import javafx.geometry.Pos;
import javafx.scene.layout.HBox;

public class MainControlsView extends HBox {
    private SongControlsView songControlsView;
    private VolumeControlsView volumeControlsView;

    public MainControlsView() {

        initializeComponents();
        buildLayout();
    }

    private void initializeComponents() {
        songControlsView = new SongControlsView();
        volumeControlsView = new VolumeControlsView();
    }

    private void buildLayout() {
        this.getStyleClass().add("control-container");

        songControlsView.setAlignment(Pos.CENTER);
        volumeControlsView.setAlignment(Pos.CENTER);

        this.getChildren().addAll(songControlsView, volumeControlsView);

        this.setSpacing(20);
        this.setAlignment(Pos.CENTER);

        this.setMinHeight(80);
        this.setPrefHeight(100);
        this.setMaxHeight(120);

        this.setMaxWidth(1200);

    }

    public SongControlsView getSongControlsView() {
        return songControlsView;
    }

    public VolumeControlsView getVolumeControlsView() {
        return volumeControlsView;
    }
}
