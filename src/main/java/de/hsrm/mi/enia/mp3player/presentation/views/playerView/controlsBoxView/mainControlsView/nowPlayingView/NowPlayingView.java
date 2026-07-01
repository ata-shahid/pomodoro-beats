package de.hsrm.mi.enia.mp3player.presentation.views.playerView.controlsBoxView.mainControlsView.nowPlayingView;

import javafx.geometry.Pos;
import javafx.scene.control.Label;
import javafx.scene.control.ProgressBar;
import javafx.scene.layout.HBox;
import javafx.scene.layout.Priority;
import javafx.scene.layout.Region;
import javafx.scene.layout.VBox;

public class NowPlayingView extends VBox {
    private Label songTitleLabel;
    private ProgressBar progressBar;
    private HBox timeLabelsBox;
    private Label currentTimeLabel;
    private Label totalTimeLabel;

    public NowPlayingView() {
        initializeComponents();
        buildLayout();
    }

    private void initializeComponents() {
        songTitleLabel = new Label("No Song Playing");
        songTitleLabel.setMaxWidth(Double.MAX_VALUE);
        songTitleLabel.getStyleClass().add("song-title");

        progressBar = new ProgressBar(0.0);
        progressBar.setMinWidth(200);
        progressBar.setPrefWidth(300);
        progressBar.setMaxWidth(600);

        currentTimeLabel = new Label("0:00");
        currentTimeLabel.getStyleClass().add("duration-label");

        totalTimeLabel = new Label("0:00");
        totalTimeLabel.getStyleClass().add("duration-label");

        timeLabelsBox = new HBox();
        Region spacer = new Region();
        HBox.setHgrow(spacer, Priority.ALWAYS);
        timeLabelsBox.getChildren().addAll(currentTimeLabel, spacer, totalTimeLabel);
        timeLabelsBox.setMaxWidth(600);
    }

    private void buildLayout() {
        this.getChildren().addAll(songTitleLabel, progressBar, timeLabelsBox);

        this.setSpacing(5);
        this.setAlignment(Pos.CENTER);
    }

    public void setSongTitleText(String text) {
        songTitleLabel.setText(text);
    }

    public void setCurrentTimeText(String text) {
        currentTimeLabel.setText(text);
    }

    public void setTotalTimeText(String text) {
        totalTimeLabel.setText(text);
    }

    public void setProgress(double progress) {
        progressBar.setProgress(progress);
    }
}
