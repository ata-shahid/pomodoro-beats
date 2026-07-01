package de.hsrm.mi.enia.integration;

import de.hsrm.mi.enia.mp3player.business.MP3Player;
import de.hsrm.mi.enia.shared.MusicWidgetView;

/**
 * Factory for creating music integration components.
 *
 * Isolates the MP3Player dependency from the Pomodoro module,
 * maintaining loose coupling between modules.
 *
 * Returns the base class type (MusicWidgetView) to avoid creating
 * a dependency from Pomodoro to the integration package.
 */
public class MusicIntegrationFactory {

    private final MP3Player mp3Player;

    /**
     * Constructs the factory with an MP3Player instance.
     *
     * @param mp3Player the MP3 player to integrate
     */
    public MusicIntegrationFactory(MP3Player mp3Player) {
        this.mp3Player = mp3Player;
    }

    /**
     * Creates a MusicIntegrationView with its controller already wired.
     * Returns as MusicWidgetView to maintain module independence.
     *
     * @return the fully configured music widget view
     */
    public MusicWidgetView createMusicView() {
        MusicIntegrationView view = new MusicIntegrationView();
        new MusicIntegrationViewController(mp3Player, view);
        return view;
    }

    /**
     * Gets the MP3 player instance.
     *
     * @return the mp3 player
     */
    public MP3Player getMp3Player() {
        return mp3Player;
    }
}
