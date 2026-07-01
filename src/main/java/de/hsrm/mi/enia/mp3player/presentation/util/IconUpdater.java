package de.hsrm.mi.enia.mp3player.presentation.util;

import javafx.scene.control.Button;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;

/**
 * Utility class for updating button icons.
 * Centralizes UI logic for loading and setting icons on buttons.
 */
public class IconUpdater {

    /**
     * Updates a button's icon with the specified image.
     * 
     * @param button   the button to update
     * @param iconPath the path to the icon resource (e.g.,
     *                 "/assets/icons/player/play.png")
     * @param size     the width and height of the icon in pixels
     */
    public static void updateButtonIcon(Button button, String iconPath, int size) {
        try {
            Image icon = new Image(IconUpdater.class.getResourceAsStream(iconPath));
            ImageView iconView = new ImageView(icon);
            iconView.setFitWidth(size);
            iconView.setFitHeight(size);
            iconView.setPreserveRatio(true);
            button.setGraphic(iconView);
        } catch (Exception e) {
            System.err.println("Failed to load icon: " + iconPath);
            e.printStackTrace();
        }
    }
}
