package de.hsrm.mi.enia.pomodoro.presentation.views.headerView;

import javafx.geometry.Pos;
import javafx.scene.control.Label;
import javafx.scene.layout.VBox;

public class HeaderView extends VBox {

    private final Label titleLabel;
    private final Label subtitleLabel;

    public HeaderView() {
        titleLabel = new Label("Pomodoro Beats");
        titleLabel.getStyleClass().add("header-title");

        subtitleLabel = new Label("Stay focused, take breaks");
        subtitleLabel.getStyleClass().add("header-subtitle");

        setAlignment(Pos.CENTER);
        setSpacing(8);
        getStyleClass().add("header-view");

        getChildren().addAll(titleLabel, subtitleLabel);
    }
}
