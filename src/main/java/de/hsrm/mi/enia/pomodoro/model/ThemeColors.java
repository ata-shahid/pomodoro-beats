package de.hsrm.mi.enia.pomodoro.model;

import java.util.HashMap;
import java.util.Map;

/**
 * Color palette for a theme (background, primary, accent, text colors).
 * Immutable value object with hex color strings.
 */
public class ThemeColors {

    /**
     * Registry containing all theme color palettes.
     * Maps Theme enum values to their corresponding color palettes.
     */
    public static final Map<Theme, ThemeColors> THEME_PALETTE = createThemePalette();

    private final String background;
    private final String primary;
    private final String primaryHover;
    private final String secondary;
    private final String accent;
    private final String text;
    private final String textMuted;

    /**
     * Creates a new ThemeColors instance with the specified color values.
     *
     * @param background main background color
     * @param primary primary UI element color
     * @param primaryHover primary color on hover state
     * @param secondary secondary UI element color
     * @param accent accent/highlight color
     * @param text main text color
     * @param textMuted muted/secondary text color
     */
    public ThemeColors(String background, String primary, String primaryHover,
                       String secondary, String accent, String text, String textMuted) {
        this.background = background;
        this.primary = primary;
        this.primaryHover = primaryHover;
        this.secondary = secondary;
        this.accent = accent;
        this.text = text;
        this.textMuted = textMuted;
    }

    public String getBackground() {
        return background;
    }

    public String getPrimary() {
        return primary;
    }

    public String getPrimaryHover() {
        return primaryHover;
    }

    public String getSecondary() {
        return secondary;
    }

    public String getAccent() {
        return accent;
    }

    public String getText() {
        return text;
    }

    public String getTextMuted() {
        return textMuted;
    }

    /**
     * Creates and populates the theme palette registry with all available themes.
     *
     * @return a map of Theme to ThemeColors
     */
    private static Map<Theme, ThemeColors> createThemePalette() {
        Map<Theme, ThemeColors> palette = new HashMap<>();

        // Navy theme - calm and professional
        palette.put(Theme.NAVY, new ThemeColors(
            "#dbe9f2",  // background
            "#5b7c99",  // primary
            "#4a6b88",  // primaryHover
            "#7ba5c9",  // secondary
            "#c8a2d0",  // accent
            "#5a4a5e",  // text
            "#9b8a9f"   // textMuted
        ));

        // Matcha theme - natural and refreshing
        palette.put(Theme.MATCHA, new ThemeColors(
            "#e8f3e8",  // background
            "#7fa882",  // primary
            "#6e9771",  // primaryHover
            "#a8c9aa",  // secondary
            "#d4b896",  // accent
            "#4a5a4a",  // text
            "#8a9a8a"   // textMuted
        ));

        // Lavender theme - soft and calming
        palette.put(Theme.LAVENDER, new ThemeColors(
            "#f0e8f3",  // background
            "#9b7bb5",  // primary
            "#8a6aa4",  // primaryHover
            "#b99acc",  // secondary
            "#e6b8a2",  // accent
            "#5a4a5e",  // text
            "#a89aaf"   // textMuted
        ));

        return palette;
    }

    /**
     * Retrieves the color palette for the specified theme.
     *
     * @param theme the theme to get colors for
     * @return the ThemeColors for the specified theme
     */
    public static ThemeColors getColors(Theme theme) {
        return THEME_PALETTE.get(theme);
    }
}
