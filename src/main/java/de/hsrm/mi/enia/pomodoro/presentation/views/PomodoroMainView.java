package de.hsrm.mi.enia.pomodoro.presentation.views;

import de.hsrm.mi.enia.shared.MusicWidgetView;
import de.hsrm.mi.enia.pomodoro.presentation.views.customTimerView.CustomTimerView;
import de.hsrm.mi.enia.pomodoro.presentation.views.headerView.HeaderView;
import de.hsrm.mi.enia.pomodoro.presentation.views.modeTabsView.ModeTabsView;
import de.hsrm.mi.enia.pomodoro.presentation.views.timerView.TimerView;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.control.Button;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.layout.VBox;

/**
 * PomodoroMainView is the root composite view for the main Pomodoro Beats page.
 * It arranges all child views in the correct order and manages overall layout.
 * This is a pure presentation component with no business logic.
 */
public class PomodoroMainView extends VBox {

    private final HeaderView headerView;
    private final ModeTabsView modeTabsView;
    private final TimerView timerView;
    private final CustomTimerView customTimerView;
    private final MusicWidgetView musicWidgetView;
    private final Button settingsButton;

    /**
     * Constructs the PomodoroMainView by composing all child views.
     *
     * @param musicView the music widget view component (provided by integration layer)
     */
    public PomodoroMainView(MusicWidgetView musicView) {
        // Initialize all child views
        headerView = new HeaderView();
        modeTabsView = new ModeTabsView();
        timerView = new TimerView();
        customTimerView = new CustomTimerView();
        musicWidgetView = musicView;

        // Initialize settings button with PNG icon
        Image settingsIcon = new Image(getClass().getResourceAsStream("/assets/icons/pomodoro/settings_white.png"));
        ImageView settingsIconView = new ImageView(settingsIcon);
        settingsIconView.setFitWidth(20);
        settingsIconView.setFitHeight(20);
        settingsIconView.setPreserveRatio(true);

        settingsButton = new Button("Settings", settingsIconView);
        settingsButton.getStyleClass().add("settings-button");
        settingsButton.setGraphicTextGap(8);

        // Configure main layout
        setAlignment(Pos.TOP_CENTER);
        setSpacing(32);
        setPadding(new Insets(40, 20, 40, 20));
        getStyleClass().add("pomodoro-main-view");

        // Add all children in order
        getChildren().addAll(
            headerView,
            modeTabsView,
            timerView,
            customTimerView,
            musicWidgetView,
            settingsButton
        );
    }

    public ModeTabsView getModeTabsView() {
        return modeTabsView;
    }

    /**
     * Gets the timer view.
     * @return The timer view
     */
    public TimerView getTimerView() {
        return timerView;
    }

    /**
     * Gets the custom timer view.
     * @return The custom timer view
     */
    public CustomTimerView getCustomTimerView() {
        return customTimerView;
    }

    /**
     * Gets the music widget view for controller wiring.
     * @return The music widget view
     */
    public MusicWidgetView getMusicWidgetView() {
        return musicWidgetView;
    }

    public Button getSettingsButton() {
        return settingsButton;
    }
}
