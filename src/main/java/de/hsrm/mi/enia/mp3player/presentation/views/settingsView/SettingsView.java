package de.hsrm.mi.enia.mp3player.presentation.views.settingsView;

import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.control.Button;
import javafx.scene.control.ComboBox;
import javafx.scene.control.Label;
import javafx.scene.layout.HBox;
import javafx.scene.layout.Region;
import javafx.scene.layout.StackPane;
import javafx.scene.layout.VBox;

public class SettingsView extends StackPane {

    private Label themeLabel;
    private ComboBox<String> themeComboBox;
    private Label libraryLabel;
    private Button changeLibraryButton;
    private VBox settingsBox;

    public SettingsView() {
        initializeComponents();
        buildLayout();
    }

    private void initializeComponents() {
        themeLabel = new Label("Theme:");
        themeComboBox = new ComboBox<>();
        themeComboBox.getItems().addAll("Light", "Dark");
        themeComboBox.setValue("Light");

        libraryLabel = new Label("Library:");
        changeLibraryButton = new Button("Change...");

        themeLabel.setPrefWidth(80);
        libraryLabel.setPrefWidth(80);
        themeComboBox.setPrefWidth(160);
        changeLibraryButton.setPrefWidth(120);
    }

    private void buildLayout() {
        HBox themeRow = new HBox(15, themeLabel, themeComboBox);
        themeRow.setAlignment(Pos.CENTER_LEFT);
        themeRow.setMaxWidth(Region.USE_PREF_SIZE);

        HBox libraryRow = new HBox(15, libraryLabel, changeLibraryButton);
        libraryRow.setAlignment(Pos.CENTER_LEFT);
        libraryRow.setMaxWidth(Region.USE_PREF_SIZE);

        settingsBox = new VBox(30, themeRow, libraryRow);
        settingsBox.setAlignment(Pos.CENTER_LEFT);
        settingsBox.setPadding(new Insets(20));
        settingsBox.setFillWidth(false);
        settingsBox.setMaxWidth(Region.USE_PREF_SIZE);
        settingsBox.setMaxHeight(Region.USE_PREF_SIZE);

        this.getChildren().add(settingsBox);
        StackPane.setAlignment(settingsBox, Pos.CENTER);

        this.setMinWidth(400);
        this.setMinHeight(300);
    }

    public ComboBox<String> getThemeComboBox() {
        return themeComboBox;
    }

    public Button getChangeLibraryButton() {
        return changeLibraryButton;
    }
}
