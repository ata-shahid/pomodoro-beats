package de.hsrm.mi.enia.pomodoro.presentation.views.timerView;

import javafx.beans.property.DoubleProperty;
import javafx.beans.property.SimpleDoubleProperty;
import javafx.geometry.Pos;
import javafx.scene.layout.StackPane;
import javafx.scene.shape.Rectangle;

/**
 * ProgressBarView displays visual progress using two rectangles.
 * This is a pure presentation component with no business logic.
 */
public class ProgressBarView extends StackPane {

    /** Progress bar dimensions */
    private static final int PROGRESS_BAR_BASE_WIDTH = 400;
    private static final int PROGRESS_BAR_HEIGHT = 8;
    private static final int PROGRESS_BAR_MAX_WIDTH = 600;
    private static final int PROGRESS_BAR_RADIUS = 8;

    private final Rectangle backgroundBar;
    private final Rectangle foregroundBar;
    private final DoubleProperty progress;

    /**
     * Constructs the ProgressBarView with background and foreground bars.
     */
    public ProgressBarView() {
        // Initialize progress property (0.0 to 1.0)
        progress = new SimpleDoubleProperty(0.0);

        // Create background bar (full width)
        backgroundBar = new Rectangle(PROGRESS_BAR_BASE_WIDTH, PROGRESS_BAR_HEIGHT);
        backgroundBar.getStyleClass().add("progress-bar-background");
        backgroundBar.setArcWidth(PROGRESS_BAR_RADIUS);
        backgroundBar.setArcHeight(PROGRESS_BAR_RADIUS);

        // Create foreground bar (variable width based on progress)
        foregroundBar = new Rectangle(0, PROGRESS_BAR_HEIGHT);
        foregroundBar.getStyleClass().add("progress-bar-foreground");
        foregroundBar.setArcWidth(PROGRESS_BAR_RADIUS);
        foregroundBar.setArcHeight(PROGRESS_BAR_RADIUS);

        // Bind foreground width to progress
        foregroundBar.widthProperty().bind(
            backgroundBar.widthProperty().multiply(progress)
        );

        // Configure layout - align to left so progress grows from left to right
        setAlignment(Pos.CENTER_LEFT);
        setPrefWidth(PROGRESS_BAR_MAX_WIDTH);
        setMaxWidth(PROGRESS_BAR_MAX_WIDTH);
        getStyleClass().add("progress-bar-view");

        // Add children (background first, then foreground on top)
        getChildren().addAll(backgroundBar, foregroundBar);
    }

    /**
     * Gets the progress property for binding to model.
     * @return The progress property (0.0 to 1.0)
     */
    public DoubleProperty progressProperty() {
        return progress;
    }

    /**
     * Gets the current progress value.
     * @return The progress value (0.0 to 1.0)
     */
    public double getProgress() {
        return progress.get();
    }

    /**
     * Sets the progress value.
     * @param value The progress value (0.0 to 1.0)
     */
    public void setProgress(double value) {
        progress.set(value);
    }
}
