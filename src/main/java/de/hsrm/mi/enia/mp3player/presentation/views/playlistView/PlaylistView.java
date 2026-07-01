package de.hsrm.mi.enia.mp3player.presentation.views.playlistView;

import de.hsrm.mi.enia.mp3player.presentation.views.playlistView.playlistTableView.PlaylistTableView;
import javafx.geometry.Insets;
import javafx.scene.layout.Priority;
import javafx.scene.layout.VBox;

public class PlaylistView extends VBox {

    private PlaylistTableView playlistTable;

    public PlaylistView() {
        initializeComponents();
        buildLayout();
    }

    private void initializeComponents() {
        playlistTable = new PlaylistTableView();
    }

    private void buildLayout() {
        this.getChildren().add(playlistTable);
        VBox.setVgrow(playlistTable, Priority.ALWAYS);

        this.setSpacing(15);
        this.setPadding(new Insets(20));
        this.setPrefWidth(800);
        this.setMinWidth(400);
    }

    public PlaylistTableView getPlaylistTable() {
        return playlistTable;
    }
}
