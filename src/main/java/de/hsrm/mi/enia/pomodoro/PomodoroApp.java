package de.hsrm.mi.enia.pomodoro;

import de.hsrm.mi.enia.integration.MusicIntegrationController;
import de.hsrm.mi.enia.integration.MusicIntegrationFactory;
import de.hsrm.mi.enia.integration.MusicSettingsController;
import de.hsrm.mi.enia.integration.UserPreferences;
import de.hsrm.mi.enia.mp3player.business.MP3Player;
import de.hsrm.mi.enia.mp3player.business.PlaylistManager;
import de.hsrm.mi.enia.mp3player.model.Playlist;
import de.hsrm.mi.enia.pomodoro.business.PomodoroTimerService;
import de.hsrm.mi.enia.pomodoro.business.ThemeManager;
import de.hsrm.mi.enia.pomodoro.controller.DurationController;
import de.hsrm.mi.enia.pomodoro.controller.ModeTabsController;
import de.hsrm.mi.enia.pomodoro.controller.NavigationController;
import de.hsrm.mi.enia.pomodoro.controller.SessionInfoController;
import de.hsrm.mi.enia.pomodoro.controller.ThemeController;
import de.hsrm.mi.enia.pomodoro.controller.TimerController;
import de.hsrm.mi.enia.pomodoro.model.PomodoroSession;
import de.hsrm.mi.enia.pomodoro.presentation.views.PomodoroMainView;
import de.hsrm.mi.enia.pomodoro.presentation.views.settingsView.SettingsView;
import de.hsrm.mi.enia.shared.MusicWidgetView;
import javafx.application.Application;
import javafx.concurrent.Task;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.ScrollPane;
import javafx.scene.layout.StackPane;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;

/**
 * Pomodoro Beats application with MP3 player integration.
 */
public class PomodoroApp extends Application {

    private static final int MAX_CONTENT_WIDTH = 800;
    private static final int SCENE_WIDTH = 600;
    private static final int SCENE_HEIGHT = 900;
    private static final int MIN_WINDOW_WIDTH = 600;
    private static final int MIN_WINDOW_HEIGHT = 600;

    private PomodoroTimerService timerService;
    private MP3Player mp3Player;

    @Override
    public void start(Stage primaryStage) {
        // Initialize model and preferences
        PomodoroSession model = new PomodoroSession();
        UserPreferences userPreferences = new UserPreferences();

        // Initialize services
        timerService = new PomodoroTimerService(model, userPreferences);
        ThemeManager themeManager = new ThemeManager();
        mp3Player = new MP3Player();

        // Load playlist asynchronously
        PlaylistManager playlistManager = new PlaylistManager();
        Task<Playlist> playlistLoadTask = new Task<>() {
            @Override
            protected Playlist call() {
                return playlistManager.getAllTracks();
            }
        };

        playlistLoadTask.setOnSucceeded(event -> {
            Playlist playlist = playlistLoadTask.getValue();
            mp3Player.setPlaylist(playlist);
            System.out.println("Playlist loaded asynchronously: " + playlist.numberOfTracks() + " tracks");
        });

        playlistLoadTask.setOnFailed(event -> {
            System.err.println("Failed to load playlist: " + playlistLoadTask.getException().getMessage());
        });

        // Start playlist loading in background thread
        Thread playlistThread = new Thread(playlistLoadTask);
        playlistThread.setDaemon(true);
        playlistThread.start();

        // Create views
        MusicIntegrationFactory musicFactory = new MusicIntegrationFactory(mp3Player);
        MusicWidgetView musicView = musicFactory.createMusicView();

        // Create the main view (UI structure) with music view
        PomodoroMainView mainView = new PomodoroMainView(musicView);

        // Create settings view
        SettingsView settingsView = new SettingsView();

        // Wrap views in a centered content container with a max width
        VBox mainContent = new VBox(mainView);
        mainContent.setAlignment(Pos.TOP_CENTER);
        mainContent.setMaxWidth(MAX_CONTENT_WIDTH);

        VBox settingsContent = new VBox(settingsView);
        settingsContent.setAlignment(Pos.TOP_CENTER);
        settingsContent.setMaxWidth(MAX_CONTENT_WIDTH);

        StackPane mainScrollContainer = new StackPane(mainContent);
        mainScrollContainer.setAlignment(Pos.TOP_CENTER);

        StackPane settingsScrollContainer = new StackPane(settingsContent);
        settingsScrollContainer.setAlignment(Pos.TOP_CENTER);

        // Wrap views for responsive scrolling
        ScrollPane mainScrollPane = new ScrollPane(mainScrollContainer);
        mainScrollPane.setFitToWidth(true);
        mainScrollPane.setFitToHeight(true);
        mainScrollPane.getStyleClass().add("pomodoro-scroll-pane");

        ScrollPane settingsScrollPane = new ScrollPane(settingsScrollContainer);
        settingsScrollPane.setFitToWidth(true);
        settingsScrollPane.setFitToHeight(true);
        settingsScrollPane.getStyleClass().add("pomodoro-scroll-pane");

        // Create root container for navigation
        StackPane rootContainer = new StackPane();
        rootContainer.setAlignment(Pos.TOP_CENTER);

        // Initialize controllers
        new TimerController(model, timerService, mainView.getTimerView());

        // DurationController: Handles custom duration editing
        new DurationController(model, timerService, mainView.getCustomTimerView());

        // SessionInfoController: Updates session count and next session display
        // Note: SessionInfoView is now inside TimerView
        new SessionInfoController(model, mainView.getTimerView().getSessionInfoView());

        // ModeTabsController: Updates active mode tab indicator
        new ModeTabsController(model, mainView.getModeTabsView());

        // Setup music integration
        new MusicIntegrationController(model, mp3Player, userPreferences);

        // MusicSettingsController: Wires settings UI to UserPreferences
        new MusicSettingsController(userPreferences, settingsView);

        // Setup scene
        Scene scene = new Scene(rootContainer, SCENE_WIDTH, SCENE_HEIGHT);

        // Load CSS stylesheet
        String cssPath = getClass().getResource("/assets/css/pomodoro.css").toExternalForm();
        scene.getStylesheets().add(cssPath);

        // Add styling to root container
        rootContainer.getStyleClass().add("pomodoro-root-container");

        // NavigationController: Manages page routing (must be created after Scene)
        new NavigationController(rootContainer, mainView, settingsView, mainScrollPane, settingsScrollPane);

        // ThemeController: Handles theme selection and application
        new ThemeController(model, settingsView, scene, themeManager);

        // Configure the stage
        primaryStage.setTitle("Pomodoro Beats");
        primaryStage.setScene(scene);
        primaryStage.setMinWidth(MIN_WINDOW_WIDTH);
        primaryStage.setMinHeight(MIN_WINDOW_HEIGHT);

        // Cleanup on close
        primaryStage.setOnCloseRequest(event -> {
            timerService.shutdown();
            if (mp3Player != null) {
                mp3Player.close();
                System.out.println("MP3 Player closed");
            }
        });

        primaryStage.show();
    }

    public static void main(String[] args) {
        launch(args);
    }
}
