package de.hsrm.mi.enia.mp3player.presentation.views.playerView.infoBoxView.albumImageview;

import javafx.scene.image.ImageView;
import javafx.scene.layout.StackPane;
import mp3player.scene.layout.ImageViewPane;

public class AlbumImageView extends StackPane {
    private ImageView imageView;
    private ImageViewPane imageViewPane;

    public AlbumImageView() {
        this.imageView = new ImageView();
        this.imageViewPane = new ImageViewPane(imageView);

        this.getStyleClass().add("album-image");

        this.getChildren().add(imageViewPane);

        this.setPrefSize(200, 200);
        this.setMaxSize(200, 200);
        this.setMinSize(200, 200);
    }

}
