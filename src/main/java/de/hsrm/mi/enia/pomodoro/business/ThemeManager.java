package de.hsrm.mi.enia.pomodoro.business;

import de.hsrm.mi.enia.pomodoro.model.Theme;
import de.hsrm.mi.enia.pomodoro.model.ThemeColors;
import javafx.scene.Scene;

/**
 * Applies themes by injecting CSS variables for instant switching.
 */
public class ThemeManager {

    public void applyTheme(Scene scene, Theme theme) {
        if (scene == null || theme == null) {
            System.err.println("Cannot apply theme: scene or theme is null");
            return;
        }

        ThemeColors colors = ThemeColors.getColors(theme);
        if (colors == null) {
            System.err.println("Theme colors not found for: " + theme);
            return;
        }

        String css = generateThemeCSS(colors);
        scene.getRoot().setStyle(css);

        System.out.println("Applied theme: " + theme.getDisplayName() + " " + theme.getEmoji());
    }

    /**
     * Generates CSS variable definitions like: "-pomodoro-background: #dbe9f2; ..."
     */
    public String generateThemeCSS(ThemeColors colors) {
        StringBuilder css = new StringBuilder();

        css.append("-pomodoro-background: ").append(colors.getBackground()).append("; ");
        css.append("-pomodoro-primary: ").append(colors.getPrimary()).append("; ");
        css.append("-pomodoro-primary-hover: ").append(colors.getPrimaryHover()).append("; ");
        css.append("-pomodoro-secondary: ").append(colors.getSecondary()).append("; ");
        css.append("-pomodoro-accent: ").append(colors.getAccent()).append("; ");
        css.append("-pomodoro-text: ").append(colors.getText()).append("; ");
        css.append("-pomodoro-text-muted: ").append(colors.getTextMuted()).append(";");

        return css.toString();
    }
}
