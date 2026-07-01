package de.hsrm.mi.enia.mp3player.presentation.views.playlistView.playlistTableView;

import de.hsrm.mi.enia.mp3player.model.Track;
import javafx.beans.property.ReadOnlyStringWrapper;
import javafx.geometry.Pos;
import javafx.scene.control.Label;
import javafx.scene.control.TableCell;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.Tooltip;
import javafx.scene.control.cell.PropertyValueFactory;

public class PlaylistTableView extends TableView<Track> {

    private TableColumn<Track, Void> sNoCol;
    private TableColumn<Track, String> titleCol;
    private TableColumn<Track, String> artistCol;
    private TableColumn<Track, String> albumCol;
    private TableColumn<Track, String> lengthCol;

    public PlaylistTableView() {
        initializeComponents();
        buildLayout();
    }

    private void initializeComponents() {
        sNoCol = new TableColumn<>();
        sNoCol.setGraphic(createHeaderLabel("S.No.", "Row number"));
        sNoCol.setText(null);
        configureColumn(sNoCol);
        sNoCol.setMinWidth(60);
        sNoCol.setPrefWidth(60);

        sNoCol.setCellFactory(col -> new TableCell<Track, Void>() {
            @Override
            public void updateIndex(int i) {
                super.updateIndex(i);
                if (isEmpty() || i < 0) {
                    setText(null);
                } else {
                    setText(Integer.toString(i + 1));
                }
                setAlignment(Pos.CENTER);
            }
        });

        titleCol = new TableColumn<>();
        titleCol.setCellValueFactory(new PropertyValueFactory<>("title"));
        titleCol.setGraphic(createHeaderLabel("Title", "Track title"));
        titleCol.setText(null);
        configureColumn(titleCol);
        titleCol.setMinWidth(150);
        titleCol.setPrefWidth(250);
        centerStringCells(titleCol);

        artistCol = new TableColumn<>();
        artistCol.setCellValueFactory(new PropertyValueFactory<>("artist"));
        artistCol.setGraphic(createHeaderLabel("Artist", "Artist name"));
        artistCol.setText(null);
        configureColumn(artistCol);
        artistCol.setMinWidth(120);
        artistCol.setPrefWidth(200);
        centerStringCells(artistCol);

        albumCol = new TableColumn<>();
        albumCol.setCellValueFactory(new PropertyValueFactory<>("albumTitle"));
        albumCol.setGraphic(createHeaderLabel("Album", "Album title"));
        albumCol.setText(null);
        configureColumn(albumCol);
        albumCol.setMinWidth(120);
        albumCol.setPrefWidth(200);
        centerStringCells(albumCol);

        lengthCol = new TableColumn<>();
        lengthCol.setCellValueFactory(cd -> {
            Track track = cd.getValue();
            int seconds = (track != null) ? track.getDuration() : 0;
            return new ReadOnlyStringWrapper(formatLength(seconds));
        });
        lengthCol.setGraphic(createHeaderLabel("Length", "Duration (mm:ss)"));
        lengthCol.setText(null);
        configureColumn(lengthCol);
        lengthCol.setMinWidth(80);
        lengthCol.setPrefWidth(100);
        centerStringCells(lengthCol);
    }

    private void buildLayout() {
        this.getColumns().add(sNoCol);
        this.getColumns().add(titleCol);
        this.getColumns().add(artistCol);
        this.getColumns().add(albumCol);
        this.getColumns().add(lengthCol);

        this.setColumnResizePolicy(CONSTRAINED_RESIZE_POLICY_SUBSEQUENT_COLUMNS);
        this.setPlaceholder(new Label("No tracks in playlist"));
        this.setEditable(false);

        this.setSortPolicy(tv -> false);
    }

    private void configureColumn(TableColumn<?, ?> col) {
        col.setSortable(false);
        col.setReorderable(false);
        col.setStyle("-fx-alignment: CENTER;");
    }

    private void centerStringCells(TableColumn<Track, String> col) {
        col.setCellFactory(c -> new TableCell<Track, String>() {
            @Override
            protected void updateItem(String item, boolean empty) {
                super.updateItem(item, empty);
                setText(empty ? null : item);
                setGraphic(null);
                setAlignment(Pos.CENTER);
            }
        });
    }

    private String formatLength(int seconds) {
        int m = seconds / 60;
        int s = seconds % 60;
        return String.format("%d:%02d", m, s);
    }

    private Label createHeaderLabel(String text, String tooltipText) {
        Label label = new Label(text);
        label.setTooltip(new Tooltip(tooltipText));
        label.setMaxWidth(Double.MAX_VALUE);
        label.setAlignment(Pos.CENTER);
        return label;
    }
}
