package de.hsrm.mi.enia.mp3player.presentation.views.playerView.infoBoxView.songInfoView;

import javafx.geometry.Pos;
import javafx.scene.control.Label;
import javafx.scene.layout.VBox;

public class SongInfoView extends VBox {

    private Label titleLabel;
    private Label artistLabel;
    private Label albumLabel;

    public SongInfoView() {

        initializeComponents();
        buildLayout();

    }

    private void initializeComponents() {
        titleLabel = new Label("Title");
        titleLabel.getStyleClass().add("song-title");

        artistLabel = new Label("Artist");
        artistLabel.getStyleClass().add("artist-name");

        albumLabel = new Label("Album");
        albumLabel.getStyleClass().add("artist-name");
    }

    private void buildLayout() {
        this.getChildren().addAll(titleLabel, artistLabel, albumLabel);
        this.setSpacing(5);
        this.setAlignment(Pos.CENTER_LEFT);

        this.setPrefWidth(250);
        this.setMaxWidth(250);
    }

    public void setTitleText(String text) {
        titleLabel.setText(text);
    }

    public void setArtistText(String text) {
        artistLabel.setText(text);
    }

    public void setAlbumText(String text) {
        albumLabel.setText(text);
    }

}
