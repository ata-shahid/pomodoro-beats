package de.hsrm.mi.enia.mp3player.presentation.views.playerView.infoBoxView;

import de.hsrm.mi.enia.mp3player.presentation.views.playerView.infoBoxView.albumImageview.AlbumImageView;
import de.hsrm.mi.enia.mp3player.presentation.views.playerView.infoBoxView.songInfoView.SongInfoView;
import javafx.geometry.Pos;
import javafx.scene.layout.HBox;

public class InfoBoxView extends HBox {

    private AlbumImageView albumImageView;
    private SongInfoView songInfoView;

    public InfoBoxView() {
        albumImageView = new AlbumImageView();
        songInfoView = new SongInfoView();

        this.getStyleClass().add("cover-view");

        this.getChildren().addAll(albumImageView, songInfoView);
        this.setSpacing(20);
        this.setAlignment(Pos.CENTER);
    }

    public SongInfoView getSongInfoView() {
        return songInfoView;
    }

}
