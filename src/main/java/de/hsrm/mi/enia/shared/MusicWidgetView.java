package de.hsrm.mi.enia.shared;

import javafx.scene.layout.VBox;

/**
 * MusicWidgetView is a neutral interface for music control widgets.
 *
 * This interface allows the Pomodoro module to include music controls
 * without depending on the integration or mp3player modules.
 * The interface simply extends VBox to be a JavaFX node that can be
 * added to the UI hierarchy.
 *
 * Concrete implementations are provided by the integration layer.
 */
public abstract class MusicWidgetView extends VBox {
    // This is an abstract base class that acts as a contract.
    // Concrete implementations will provide the actual UI and functionality.
}
