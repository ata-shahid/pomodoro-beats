package de.hsrm.mi.enia.pomodoro.presentation.views.settingsView;

import de.hsrm.mi.enia.pomodoro.model.Theme;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.control.Button;
import javafx.scene.control.CheckBox;
import javafx.scene.control.Label;
import javafx.scene.control.RadioButton;
import javafx.scene.control.ToggleGroup;
import javafx.scene.layout.HBox;
import javafx.scene.layout.VBox;
import javafx.scene.text.Text;

public class SettingsView extends VBox {

    private final Button backButton;
    private final ToggleGroup themeToggleGroup;
    private final RadioButton navyThemeButton;
    private final RadioButton matchaThemeButton;
    private final RadioButton lavenderThemeButton;

    // Music integration settings
    private final CheckBox autoMusicControlCheckbox;
    private final CheckBox pauseDuringFocusCheckbox;
    private final CheckBox playDuringBreakCheckbox;
    private final CheckBox presentationModeCheckbox;

    public SettingsView() {
        // Initialize components
        backButton = new Button("← Back to Timer");
        backButton.getStyleClass().add("back-button");

        Label titleLabel = new Label("Settings");
        titleLabel.getStyleClass().add("settings-title");

        // Theme section
        Label themeSectionLabel = new Label("Theme");
        themeSectionLabel.getStyleClass().add("settings-section-label");

        themeToggleGroup = new ToggleGroup();

        // Navy theme option
        navyThemeButton = new RadioButton();
        navyThemeButton.setToggleGroup(themeToggleGroup);
        navyThemeButton.setUserData(Theme.NAVY);
        VBox navyBox = createThemeOption(navyThemeButton, "🌊", "Navy", "#5b7c99");

        // Matcha theme option
        matchaThemeButton = new RadioButton();
        matchaThemeButton.setToggleGroup(themeToggleGroup);
        matchaThemeButton.setUserData(Theme.MATCHA);
        VBox matchaBox = createThemeOption(matchaThemeButton, "🍵", "Matcha", "#a3c9a8");

        // Lavender theme option
        lavenderThemeButton = new RadioButton();
        lavenderThemeButton.setToggleGroup(themeToggleGroup);
        lavenderThemeButton.setUserData(Theme.LAVENDER);
        VBox lavenderBox = createThemeOption(lavenderThemeButton, "🌸", "Lavender", "#c8a2d0");

        // Set Navy as default
        navyThemeButton.setSelected(true);

        VBox themeOptionsContainer = new VBox(12, navyBox, matchaBox, lavenderBox);
        themeOptionsContainer.getStyleClass().add("theme-options-container");

        // Music Integration section
        Label musicSectionLabel = new Label("Music Integration");
        musicSectionLabel.getStyleClass().add("settings-section-label");

        // Auto music control checkbox
        autoMusicControlCheckbox = new CheckBox("Enable auto music control");
        autoMusicControlCheckbox.getStyleClass().add("music-setting-checkbox");

        // Pause during focus checkbox
        pauseDuringFocusCheckbox = new CheckBox("Pause music during focus sessions");
        pauseDuringFocusCheckbox.getStyleClass().add("music-setting-checkbox");
        pauseDuringFocusCheckbox.setDisable(true); // Enabled only when auto control is on

        // Play during break checkbox
        playDuringBreakCheckbox = new CheckBox("Play music during breaks");
        playDuringBreakCheckbox.getStyleClass().add("music-setting-checkbox");
        playDuringBreakCheckbox.setDisable(true); // Enabled only when auto control is on

        // Presentation mode checkbox
        presentationModeCheckbox = new CheckBox("Presentation Mode (1 minute = 1 second)");
        presentationModeCheckbox.getStyleClass().add("music-setting-checkbox");

        // Enable/disable sub-options based on auto control checkbox
        autoMusicControlCheckbox.selectedProperty().addListener((obs, oldVal, newVal) -> {
            pauseDuringFocusCheckbox.setDisable(!newVal);
            playDuringBreakCheckbox.setDisable(!newVal);
        });

        VBox musicSettingsBox = new VBox(8,
            autoMusicControlCheckbox,
            pauseDuringFocusCheckbox,
            playDuringBreakCheckbox,
            presentationModeCheckbox
        );
        musicSettingsBox.setPadding(new Insets(0, 0, 0, 8));

        Label musicNote = new Label("(Configure music behavior during Pomodoro sessions)");
        musicNote.getStyleClass().add("library-note");

        // Compose layout
        this.getChildren().addAll(
                backButton,
                titleLabel,
                themeSectionLabel,
                themeOptionsContainer,
                musicSectionLabel,
                musicSettingsBox,
                musicNote
        );

        this.setSpacing(20);
        this.setPadding(new Insets(30, 40, 30, 40));
        this.setAlignment(Pos.TOP_LEFT);
        this.getStyleClass().add("settings-view");
    }

    /**
     * Creates a theme option with emoji, name, and color preview.
     */
    private VBox createThemeOption(RadioButton radioButton, String emoji, String themeName, String colorHex) {
        // Emoji label
        Label emojiLabel = new Label(emoji);
        emojiLabel.getStyleClass().add("theme-emoji");
        emojiLabel.setStyle("-fx-font-size: 28px;");

        // Theme name label
        Label nameLabel = new Label(themeName);
        nameLabel.getStyleClass().add("theme-name");

        // Color preview
        Text colorPreview = new Text("●");
        colorPreview.setStyle("-fx-fill: " + colorHex + "; -fx-font-size: 24px;");
        colorPreview.getStyleClass().add("theme-color-preview");

        // Layout: emoji + name + color preview
        HBox contentBox = new HBox(12, emojiLabel, nameLabel, colorPreview);
        contentBox.setAlignment(Pos.CENTER_LEFT);

        // Container with radio button
        HBox optionBox = new HBox(12, radioButton, contentBox);
        optionBox.setAlignment(Pos.CENTER_LEFT);
        optionBox.getStyleClass().add("theme-option");
        optionBox.setPadding(new Insets(12, 16, 12, 16));

        // Wrap in VBox for styling
        VBox wrapper = new VBox(optionBox);
        wrapper.getStyleClass().add("theme-option-wrapper");

        return wrapper;
    }

    // Getters for controller access

    public Button getBackButton() {
        return backButton;
    }

    public ToggleGroup getThemeToggleGroup() {
        return themeToggleGroup;
    }

    public CheckBox getAutoMusicControlCheckbox() {
        return autoMusicControlCheckbox;
    }

    public CheckBox getPauseDuringFocusCheckbox() {
        return pauseDuringFocusCheckbox;
    }

    public CheckBox getPlayDuringBreakCheckbox() {
        return playDuringBreakCheckbox;
    }

    public CheckBox getPresentationModeCheckbox() {
        return presentationModeCheckbox;
    }

    public void setSelectedTheme(Theme theme) {
        switch (theme) {
            case NAVY -> navyThemeButton.setSelected(true);
            case MATCHA -> matchaThemeButton.setSelected(true);
            case LAVENDER -> lavenderThemeButton.setSelected(true);
        }
    }
}
