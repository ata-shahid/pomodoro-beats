package de.hsrm.mi.enia.mp3player.presentation.views.playerView.controlsBoxView;

import de.hsrm.mi.enia.mp3player.presentation.views.playerView.controlsBoxView.mainControlsView.MainControlsView;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.layout.VBox;

public class ControlsBoxView extends VBox {
    private MainControlsView mainControlsView;

    public ControlsBoxView() {
        mainControlsView = new MainControlsView();

        this.setPadding(new Insets(20, 30, 20, 30));
        this.getChildren().add(mainControlsView);
        this.setAlignment(Pos.CENTER);

        this.setPrefHeight(150);
        this.setMaxHeight(200);
        this.setMinHeight(120);
    }

    public MainControlsView getMainControlsView() {
        return mainControlsView;
    }
}
