package moe.tochi.osbtk.client;

import java.util.List;
import java.util.Map;

/**
 * Request to create the `Inner/Outer Key` Keying effect.
 */
public final class CreateInnerOuterKeyOptions {
    /**
     * Background 1 (0: None, 1: Mask 1, 2: Mask 2, 3: Mask 3, 4: Mask 4, 5: Mask 5, 6: Mask 6, 7: Mask 7, 8: Mask 8, 9: Mask 9, 10: Mask 10).
     */
    public final Long additionalBackgroundBackground1;
    /**
     * Background 10 (0: None, 1: Mask 1, 2: Mask 2, 3: Mask 3, 4: Mask 4, 5: Mask 5, 6: Mask 6, 7: Mask 7, 8: Mask 8, 9: Mask 9, 10: Mask 10).
     */
    public final Long additionalBackgroundBackground10;
    /**
     * Background 2 (0: None, 1: Mask 1, 2: Mask 2, 3: Mask 3, 4: Mask 4, 5: Mask 5, 6: Mask 6, 7: Mask 7, 8: Mask 8, 9: Mask 9, 10: Mask 10).
     */
    public final Long additionalBackgroundBackground2;
    /**
     * Background 3 (0: None, 1: Mask 1, 2: Mask 2, 3: Mask 3, 4: Mask 4, 5: Mask 5, 6: Mask 6, 7: Mask 7, 8: Mask 8, 9: Mask 9, 10: Mask 10).
     */
    public final Long additionalBackgroundBackground3;
    /**
     * Background 4 (0: None, 1: Mask 1, 2: Mask 2, 3: Mask 3, 4: Mask 4, 5: Mask 5, 6: Mask 6, 7: Mask 7, 8: Mask 8, 9: Mask 9, 10: Mask 10).
     */
    public final Long additionalBackgroundBackground4;
    /**
     * Background 5 (0: None, 1: Mask 1, 2: Mask 2, 3: Mask 3, 4: Mask 4, 5: Mask 5, 6: Mask 6, 7: Mask 7, 8: Mask 8, 9: Mask 9, 10: Mask 10).
     */
    public final Long additionalBackgroundBackground5;
    /**
     * Background 6 (0: None, 1: Mask 1, 2: Mask 2, 3: Mask 3, 4: Mask 4, 5: Mask 5, 6: Mask 6, 7: Mask 7, 8: Mask 8, 9: Mask 9, 10: Mask 10).
     */
    public final Long additionalBackgroundBackground6;
    /**
     * Background 7 (0: None, 1: Mask 1, 2: Mask 2, 3: Mask 3, 4: Mask 4, 5: Mask 5, 6: Mask 6, 7: Mask 7, 8: Mask 8, 9: Mask 9, 10: Mask 10).
     */
    public final Long additionalBackgroundBackground7;
    /**
     * Background 8 (0: None, 1: Mask 1, 2: Mask 2, 3: Mask 3, 4: Mask 4, 5: Mask 5, 6: Mask 6, 7: Mask 7, 8: Mask 8, 9: Mask 9, 10: Mask 10).
     */
    public final Long additionalBackgroundBackground8;
    /**
     * Background 9 (0: None, 1: Mask 1, 2: Mask 2, 3: Mask 3, 4: Mask 4, 5: Mask 5, 6: Mask 6, 7: Mask 7, 8: Mask 8, 9: Mask 9, 10: Mask 10).
     */
    public final Long additionalBackgroundBackground9;
    /**
     * Foreground 1 (0: None, 1: Mask 1, 2: Mask 2, 3: Mask 3, 4: Mask 4, 5: Mask 5, 6: Mask 6, 7: Mask 7, 8: Mask 8, 9: Mask 9, 10: Mask 10).
     */
    public final Long additionalForegroundForeground1;
    /**
     * Foreground 10 (0: None, 1: Mask 1, 2: Mask 2, 3: Mask 3, 4: Mask 4, 5: Mask 5, 6: Mask 6, 7: Mask 7, 8: Mask 8, 9: Mask 9, 10: Mask 10).
     */
    public final Long additionalForegroundForeground10;
    /**
     * Foreground 2 (0: None, 1: Mask 1, 2: Mask 2, 3: Mask 3, 4: Mask 4, 5: Mask 5, 6: Mask 6, 7: Mask 7, 8: Mask 8, 9: Mask 9, 10: Mask 10).
     */
    public final Long additionalForegroundForeground2;
    /**
     * Foreground 3 (0: None, 1: Mask 1, 2: Mask 2, 3: Mask 3, 4: Mask 4, 5: Mask 5, 6: Mask 6, 7: Mask 7, 8: Mask 8, 9: Mask 9, 10: Mask 10).
     */
    public final Long additionalForegroundForeground3;
    /**
     * Foreground 4 (0: None, 1: Mask 1, 2: Mask 2, 3: Mask 3, 4: Mask 4, 5: Mask 5, 6: Mask 6, 7: Mask 7, 8: Mask 8, 9: Mask 9, 10: Mask 10).
     */
    public final Long additionalForegroundForeground4;
    /**
     * Foreground 5 (0: None, 1: Mask 1, 2: Mask 2, 3: Mask 3, 4: Mask 4, 5: Mask 5, 6: Mask 6, 7: Mask 7, 8: Mask 8, 9: Mask 9, 10: Mask 10).
     */
    public final Long additionalForegroundForeground5;
    /**
     * Foreground 6 (0: None, 1: Mask 1, 2: Mask 2, 3: Mask 3, 4: Mask 4, 5: Mask 5, 6: Mask 6, 7: Mask 7, 8: Mask 8, 9: Mask 9, 10: Mask 10).
     */
    public final Long additionalForegroundForeground6;
    /**
     * Foreground 7 (0: None, 1: Mask 1, 2: Mask 2, 3: Mask 3, 4: Mask 4, 5: Mask 5, 6: Mask 6, 7: Mask 7, 8: Mask 8, 9: Mask 9, 10: Mask 10).
     */
    public final Long additionalForegroundForeground7;
    /**
     * Foreground 8 (0: None, 1: Mask 1, 2: Mask 2, 3: Mask 3, 4: Mask 4, 5: Mask 5, 6: Mask 6, 7: Mask 7, 8: Mask 8, 9: Mask 9, 10: Mask 10).
     */
    public final Long additionalForegroundForeground8;
    /**
     * Foreground 9 (0: None, 1: Mask 1, 2: Mask 2, 3: Mask 3, 4: Mask 4, 5: Mask 5, 6: Mask 6, 7: Mask 7, 8: Mask 8, 9: Mask 9, 10: Mask 10).
     */
    public final Long additionalForegroundForeground9;
    /**
     * Background (Outside) (0: None, 1: Mask 1, 2: Mask 2, 3: Mask 3, 4: Mask 4, 5: Mask 5, 6: Mask 6, 7: Mask 7, 8: Mask 8, 9: Mask 9, 10: Mask 10).
     */
    public final Long background;
    /**
     * Blend with Original [range 0..100].
     */
    public final Double blendWithOriginal;
    /**
     * Brush Pressure [range 0..100].
     */
    public final Double cleanupBackgroundCleanupBackground10BrushPressure;
    /**
     * Brush Radius [range 0..1000].
     */
    public final Double cleanupBackgroundCleanupBackground10BrushRadius;
    /**
     * Path (0: None, 1: Mask 1, 2: Mask 2, 3: Mask 3, 4: Mask 4, 5: Mask 5, 6: Mask 6, 7: Mask 7, 8: Mask 8, 9: Mask 9, 10: Mask 10).
     */
    public final Long cleanupBackgroundCleanupBackground10Path;
    /**
     * Brush Pressure [range 0..100].
     */
    public final Double cleanupBackgroundCleanupBackground1BrushPressure;
    /**
     * Brush Radius [range 0..1000].
     */
    public final Double cleanupBackgroundCleanupBackground1BrushRadius;
    /**
     * Path (0: None, 1: Mask 1, 2: Mask 2, 3: Mask 3, 4: Mask 4, 5: Mask 5, 6: Mask 6, 7: Mask 7, 8: Mask 8, 9: Mask 9, 10: Mask 10).
     */
    public final Long cleanupBackgroundCleanupBackground1Path;
    /**
     * Brush Pressure [range 0..100].
     */
    public final Double cleanupBackgroundCleanupBackground2BrushPressure;
    /**
     * Brush Radius [range 0..1000].
     */
    public final Double cleanupBackgroundCleanupBackground2BrushRadius;
    /**
     * Path (0: None, 1: Mask 1, 2: Mask 2, 3: Mask 3, 4: Mask 4, 5: Mask 5, 6: Mask 6, 7: Mask 7, 8: Mask 8, 9: Mask 9, 10: Mask 10).
     */
    public final Long cleanupBackgroundCleanupBackground2Path;
    /**
     * Brush Pressure [range 0..100].
     */
    public final Double cleanupBackgroundCleanupBackground3BrushPressure;
    /**
     * Brush Radius [range 0..1000].
     */
    public final Double cleanupBackgroundCleanupBackground3BrushRadius;
    /**
     * Path (0: None, 1: Mask 1, 2: Mask 2, 3: Mask 3, 4: Mask 4, 5: Mask 5, 6: Mask 6, 7: Mask 7, 8: Mask 8, 9: Mask 9, 10: Mask 10).
     */
    public final Long cleanupBackgroundCleanupBackground3Path;
    /**
     * Brush Pressure [range 0..100].
     */
    public final Double cleanupBackgroundCleanupBackground4BrushPressure;
    /**
     * Brush Radius [range 0..1000].
     */
    public final Double cleanupBackgroundCleanupBackground4BrushRadius;
    /**
     * Path (0: None, 1: Mask 1, 2: Mask 2, 3: Mask 3, 4: Mask 4, 5: Mask 5, 6: Mask 6, 7: Mask 7, 8: Mask 8, 9: Mask 9, 10: Mask 10).
     */
    public final Long cleanupBackgroundCleanupBackground4Path;
    /**
     * Brush Pressure [range 0..100].
     */
    public final Double cleanupBackgroundCleanupBackground5BrushPressure;
    /**
     * Brush Radius [range 0..1000].
     */
    public final Double cleanupBackgroundCleanupBackground5BrushRadius;
    /**
     * Path (0: None, 1: Mask 1, 2: Mask 2, 3: Mask 3, 4: Mask 4, 5: Mask 5, 6: Mask 6, 7: Mask 7, 8: Mask 8, 9: Mask 9, 10: Mask 10).
     */
    public final Long cleanupBackgroundCleanupBackground5Path;
    /**
     * Brush Pressure [range 0..100].
     */
    public final Double cleanupBackgroundCleanupBackground6BrushPressure;
    /**
     * Brush Radius [range 0..1000].
     */
    public final Double cleanupBackgroundCleanupBackground6BrushRadius;
    /**
     * Path (0: None, 1: Mask 1, 2: Mask 2, 3: Mask 3, 4: Mask 4, 5: Mask 5, 6: Mask 6, 7: Mask 7, 8: Mask 8, 9: Mask 9, 10: Mask 10).
     */
    public final Long cleanupBackgroundCleanupBackground6Path;
    /**
     * Brush Pressure [range 0..100].
     */
    public final Double cleanupBackgroundCleanupBackground7BrushPressure;
    /**
     * Brush Radius [range 0..1000].
     */
    public final Double cleanupBackgroundCleanupBackground7BrushRadius;
    /**
     * Path (0: None, 1: Mask 1, 2: Mask 2, 3: Mask 3, 4: Mask 4, 5: Mask 5, 6: Mask 6, 7: Mask 7, 8: Mask 8, 9: Mask 9, 10: Mask 10).
     */
    public final Long cleanupBackgroundCleanupBackground7Path;
    /**
     * Brush Pressure [range 0..100].
     */
    public final Double cleanupBackgroundCleanupBackground8BrushPressure;
    /**
     * Brush Radius [range 0..1000].
     */
    public final Double cleanupBackgroundCleanupBackground8BrushRadius;
    /**
     * Path (0: None, 1: Mask 1, 2: Mask 2, 3: Mask 3, 4: Mask 4, 5: Mask 5, 6: Mask 6, 7: Mask 7, 8: Mask 8, 9: Mask 9, 10: Mask 10).
     */
    public final Long cleanupBackgroundCleanupBackground8Path;
    /**
     * Brush Pressure [range 0..100].
     */
    public final Double cleanupBackgroundCleanupBackground9BrushPressure;
    /**
     * Brush Radius [range 0..1000].
     */
    public final Double cleanupBackgroundCleanupBackground9BrushRadius;
    /**
     * Path (0: None, 1: Mask 1, 2: Mask 2, 3: Mask 3, 4: Mask 4, 5: Mask 5, 6: Mask 6, 7: Mask 7, 8: Mask 8, 9: Mask 9, 10: Mask 10).
     */
    public final Long cleanupBackgroundCleanupBackground9Path;
    /**
     * Brush Pressure [range 0..100].
     */
    public final Double cleanupForegroundCleanupForeground10BrushPressure;
    /**
     * Brush Radius [range 0..1000].
     */
    public final Double cleanupForegroundCleanupForeground10BrushRadius;
    /**
     * Path (0: None, 1: Mask 1, 2: Mask 2, 3: Mask 3, 4: Mask 4, 5: Mask 5, 6: Mask 6, 7: Mask 7, 8: Mask 8, 9: Mask 9, 10: Mask 10).
     */
    public final Long cleanupForegroundCleanupForeground10Path;
    /**
     * Brush Pressure [range 0..100].
     */
    public final Double cleanupForegroundCleanupForeground1BrushPressure;
    /**
     * Brush Radius [range 0..1000].
     */
    public final Double cleanupForegroundCleanupForeground1BrushRadius;
    /**
     * Path (0: None, 1: Mask 1, 2: Mask 2, 3: Mask 3, 4: Mask 4, 5: Mask 5, 6: Mask 6, 7: Mask 7, 8: Mask 8, 9: Mask 9, 10: Mask 10).
     */
    public final Long cleanupForegroundCleanupForeground1Path;
    /**
     * Brush Pressure [range 0..100].
     */
    public final Double cleanupForegroundCleanupForeground2BrushPressure;
    /**
     * Brush Radius [range 0..1000].
     */
    public final Double cleanupForegroundCleanupForeground2BrushRadius;
    /**
     * Path (0: None, 1: Mask 1, 2: Mask 2, 3: Mask 3, 4: Mask 4, 5: Mask 5, 6: Mask 6, 7: Mask 7, 8: Mask 8, 9: Mask 9, 10: Mask 10).
     */
    public final Long cleanupForegroundCleanupForeground2Path;
    /**
     * Brush Pressure [range 0..100].
     */
    public final Double cleanupForegroundCleanupForeground3BrushPressure;
    /**
     * Brush Radius [range 0..1000].
     */
    public final Double cleanupForegroundCleanupForeground3BrushRadius;
    /**
     * Path (0: None, 1: Mask 1, 2: Mask 2, 3: Mask 3, 4: Mask 4, 5: Mask 5, 6: Mask 6, 7: Mask 7, 8: Mask 8, 9: Mask 9, 10: Mask 10).
     */
    public final Long cleanupForegroundCleanupForeground3Path;
    /**
     * Brush Pressure [range 0..100].
     */
    public final Double cleanupForegroundCleanupForeground4BrushPressure;
    /**
     * Brush Radius [range 0..1000].
     */
    public final Double cleanupForegroundCleanupForeground4BrushRadius;
    /**
     * Path (0: None, 1: Mask 1, 2: Mask 2, 3: Mask 3, 4: Mask 4, 5: Mask 5, 6: Mask 6, 7: Mask 7, 8: Mask 8, 9: Mask 9, 10: Mask 10).
     */
    public final Long cleanupForegroundCleanupForeground4Path;
    /**
     * Brush Pressure [range 0..100].
     */
    public final Double cleanupForegroundCleanupForeground5BrushPressure;
    /**
     * Brush Radius [range 0..1000].
     */
    public final Double cleanupForegroundCleanupForeground5BrushRadius;
    /**
     * Path (0: None, 1: Mask 1, 2: Mask 2, 3: Mask 3, 4: Mask 4, 5: Mask 5, 6: Mask 6, 7: Mask 7, 8: Mask 8, 9: Mask 9, 10: Mask 10).
     */
    public final Long cleanupForegroundCleanupForeground5Path;
    /**
     * Brush Pressure [range 0..100].
     */
    public final Double cleanupForegroundCleanupForeground6BrushPressure;
    /**
     * Brush Radius [range 0..1000].
     */
    public final Double cleanupForegroundCleanupForeground6BrushRadius;
    /**
     * Path (0: None, 1: Mask 1, 2: Mask 2, 3: Mask 3, 4: Mask 4, 5: Mask 5, 6: Mask 6, 7: Mask 7, 8: Mask 8, 9: Mask 9, 10: Mask 10).
     */
    public final Long cleanupForegroundCleanupForeground6Path;
    /**
     * Brush Pressure [range 0..100].
     */
    public final Double cleanupForegroundCleanupForeground7BrushPressure;
    /**
     * Brush Radius [range 0..1000].
     */
    public final Double cleanupForegroundCleanupForeground7BrushRadius;
    /**
     * Path (0: None, 1: Mask 1, 2: Mask 2, 3: Mask 3, 4: Mask 4, 5: Mask 5, 6: Mask 6, 7: Mask 7, 8: Mask 8, 9: Mask 9, 10: Mask 10).
     */
    public final Long cleanupForegroundCleanupForeground7Path;
    /**
     * Brush Pressure [range 0..100].
     */
    public final Double cleanupForegroundCleanupForeground8BrushPressure;
    /**
     * Brush Radius [range 0..1000].
     */
    public final Double cleanupForegroundCleanupForeground8BrushRadius;
    /**
     * Path (0: None, 1: Mask 1, 2: Mask 2, 3: Mask 3, 4: Mask 4, 5: Mask 5, 6: Mask 6, 7: Mask 7, 8: Mask 8, 9: Mask 9, 10: Mask 10).
     */
    public final Long cleanupForegroundCleanupForeground8Path;
    /**
     * Brush Pressure [range 0..100].
     */
    public final Double cleanupForegroundCleanupForeground9BrushPressure;
    /**
     * Brush Radius [range 0..1000].
     */
    public final Double cleanupForegroundCleanupForeground9BrushRadius;
    /**
     * Path (0: None, 1: Mask 1, 2: Mask 2, 3: Mask 3, 4: Mask 4, 5: Mask 5, 6: Mask 6, 7: Mask 7, 8: Mask 8, 9: Mask 9, 10: Mask 10).
     */
    public final Long cleanupForegroundCleanupForeground9Path;
    /**
     * Edge Feather [range 0..100].
     */
    public final Double edgeFeather;
    /**
     * Edge Thin [range -10..10].
     */
    public final Double edgeThin;
    /**
     * Edge Threshold [range 0..100].
     */
    public final Double edgeThreshold;
    /**
     * Foreground (Inside) (0: None, 1: Mask 1, 2: Mask 2, 3: Mask 3, 4: Mask 4, 5: Mask 5, 6: Mask 6, 7: Mask 7, 8: Mask 8, 9: Mask 9, 10: Mask 10).
     */
    public final Long foreground;
    /**
     * Invert Extraction.
     */
    public final Boolean invertExtraction;
    /**
     * Single Mask Highlight Radius [range 0..100].
     */
    public final Double singleMaskHighlightRadius;

    private CreateInnerOuterKeyOptions(Builder builder) {
        this.additionalBackgroundBackground1 = builder.additionalBackgroundBackground1;
        this.additionalBackgroundBackground10 = builder.additionalBackgroundBackground10;
        this.additionalBackgroundBackground2 = builder.additionalBackgroundBackground2;
        this.additionalBackgroundBackground3 = builder.additionalBackgroundBackground3;
        this.additionalBackgroundBackground4 = builder.additionalBackgroundBackground4;
        this.additionalBackgroundBackground5 = builder.additionalBackgroundBackground5;
        this.additionalBackgroundBackground6 = builder.additionalBackgroundBackground6;
        this.additionalBackgroundBackground7 = builder.additionalBackgroundBackground7;
        this.additionalBackgroundBackground8 = builder.additionalBackgroundBackground8;
        this.additionalBackgroundBackground9 = builder.additionalBackgroundBackground9;
        this.additionalForegroundForeground1 = builder.additionalForegroundForeground1;
        this.additionalForegroundForeground10 = builder.additionalForegroundForeground10;
        this.additionalForegroundForeground2 = builder.additionalForegroundForeground2;
        this.additionalForegroundForeground3 = builder.additionalForegroundForeground3;
        this.additionalForegroundForeground4 = builder.additionalForegroundForeground4;
        this.additionalForegroundForeground5 = builder.additionalForegroundForeground5;
        this.additionalForegroundForeground6 = builder.additionalForegroundForeground6;
        this.additionalForegroundForeground7 = builder.additionalForegroundForeground7;
        this.additionalForegroundForeground8 = builder.additionalForegroundForeground8;
        this.additionalForegroundForeground9 = builder.additionalForegroundForeground9;
        this.background = builder.background;
        this.blendWithOriginal = builder.blendWithOriginal;
        this.cleanupBackgroundCleanupBackground10BrushPressure = builder.cleanupBackgroundCleanupBackground10BrushPressure;
        this.cleanupBackgroundCleanupBackground10BrushRadius = builder.cleanupBackgroundCleanupBackground10BrushRadius;
        this.cleanupBackgroundCleanupBackground10Path = builder.cleanupBackgroundCleanupBackground10Path;
        this.cleanupBackgroundCleanupBackground1BrushPressure = builder.cleanupBackgroundCleanupBackground1BrushPressure;
        this.cleanupBackgroundCleanupBackground1BrushRadius = builder.cleanupBackgroundCleanupBackground1BrushRadius;
        this.cleanupBackgroundCleanupBackground1Path = builder.cleanupBackgroundCleanupBackground1Path;
        this.cleanupBackgroundCleanupBackground2BrushPressure = builder.cleanupBackgroundCleanupBackground2BrushPressure;
        this.cleanupBackgroundCleanupBackground2BrushRadius = builder.cleanupBackgroundCleanupBackground2BrushRadius;
        this.cleanupBackgroundCleanupBackground2Path = builder.cleanupBackgroundCleanupBackground2Path;
        this.cleanupBackgroundCleanupBackground3BrushPressure = builder.cleanupBackgroundCleanupBackground3BrushPressure;
        this.cleanupBackgroundCleanupBackground3BrushRadius = builder.cleanupBackgroundCleanupBackground3BrushRadius;
        this.cleanupBackgroundCleanupBackground3Path = builder.cleanupBackgroundCleanupBackground3Path;
        this.cleanupBackgroundCleanupBackground4BrushPressure = builder.cleanupBackgroundCleanupBackground4BrushPressure;
        this.cleanupBackgroundCleanupBackground4BrushRadius = builder.cleanupBackgroundCleanupBackground4BrushRadius;
        this.cleanupBackgroundCleanupBackground4Path = builder.cleanupBackgroundCleanupBackground4Path;
        this.cleanupBackgroundCleanupBackground5BrushPressure = builder.cleanupBackgroundCleanupBackground5BrushPressure;
        this.cleanupBackgroundCleanupBackground5BrushRadius = builder.cleanupBackgroundCleanupBackground5BrushRadius;
        this.cleanupBackgroundCleanupBackground5Path = builder.cleanupBackgroundCleanupBackground5Path;
        this.cleanupBackgroundCleanupBackground6BrushPressure = builder.cleanupBackgroundCleanupBackground6BrushPressure;
        this.cleanupBackgroundCleanupBackground6BrushRadius = builder.cleanupBackgroundCleanupBackground6BrushRadius;
        this.cleanupBackgroundCleanupBackground6Path = builder.cleanupBackgroundCleanupBackground6Path;
        this.cleanupBackgroundCleanupBackground7BrushPressure = builder.cleanupBackgroundCleanupBackground7BrushPressure;
        this.cleanupBackgroundCleanupBackground7BrushRadius = builder.cleanupBackgroundCleanupBackground7BrushRadius;
        this.cleanupBackgroundCleanupBackground7Path = builder.cleanupBackgroundCleanupBackground7Path;
        this.cleanupBackgroundCleanupBackground8BrushPressure = builder.cleanupBackgroundCleanupBackground8BrushPressure;
        this.cleanupBackgroundCleanupBackground8BrushRadius = builder.cleanupBackgroundCleanupBackground8BrushRadius;
        this.cleanupBackgroundCleanupBackground8Path = builder.cleanupBackgroundCleanupBackground8Path;
        this.cleanupBackgroundCleanupBackground9BrushPressure = builder.cleanupBackgroundCleanupBackground9BrushPressure;
        this.cleanupBackgroundCleanupBackground9BrushRadius = builder.cleanupBackgroundCleanupBackground9BrushRadius;
        this.cleanupBackgroundCleanupBackground9Path = builder.cleanupBackgroundCleanupBackground9Path;
        this.cleanupForegroundCleanupForeground10BrushPressure = builder.cleanupForegroundCleanupForeground10BrushPressure;
        this.cleanupForegroundCleanupForeground10BrushRadius = builder.cleanupForegroundCleanupForeground10BrushRadius;
        this.cleanupForegroundCleanupForeground10Path = builder.cleanupForegroundCleanupForeground10Path;
        this.cleanupForegroundCleanupForeground1BrushPressure = builder.cleanupForegroundCleanupForeground1BrushPressure;
        this.cleanupForegroundCleanupForeground1BrushRadius = builder.cleanupForegroundCleanupForeground1BrushRadius;
        this.cleanupForegroundCleanupForeground1Path = builder.cleanupForegroundCleanupForeground1Path;
        this.cleanupForegroundCleanupForeground2BrushPressure = builder.cleanupForegroundCleanupForeground2BrushPressure;
        this.cleanupForegroundCleanupForeground2BrushRadius = builder.cleanupForegroundCleanupForeground2BrushRadius;
        this.cleanupForegroundCleanupForeground2Path = builder.cleanupForegroundCleanupForeground2Path;
        this.cleanupForegroundCleanupForeground3BrushPressure = builder.cleanupForegroundCleanupForeground3BrushPressure;
        this.cleanupForegroundCleanupForeground3BrushRadius = builder.cleanupForegroundCleanupForeground3BrushRadius;
        this.cleanupForegroundCleanupForeground3Path = builder.cleanupForegroundCleanupForeground3Path;
        this.cleanupForegroundCleanupForeground4BrushPressure = builder.cleanupForegroundCleanupForeground4BrushPressure;
        this.cleanupForegroundCleanupForeground4BrushRadius = builder.cleanupForegroundCleanupForeground4BrushRadius;
        this.cleanupForegroundCleanupForeground4Path = builder.cleanupForegroundCleanupForeground4Path;
        this.cleanupForegroundCleanupForeground5BrushPressure = builder.cleanupForegroundCleanupForeground5BrushPressure;
        this.cleanupForegroundCleanupForeground5BrushRadius = builder.cleanupForegroundCleanupForeground5BrushRadius;
        this.cleanupForegroundCleanupForeground5Path = builder.cleanupForegroundCleanupForeground5Path;
        this.cleanupForegroundCleanupForeground6BrushPressure = builder.cleanupForegroundCleanupForeground6BrushPressure;
        this.cleanupForegroundCleanupForeground6BrushRadius = builder.cleanupForegroundCleanupForeground6BrushRadius;
        this.cleanupForegroundCleanupForeground6Path = builder.cleanupForegroundCleanupForeground6Path;
        this.cleanupForegroundCleanupForeground7BrushPressure = builder.cleanupForegroundCleanupForeground7BrushPressure;
        this.cleanupForegroundCleanupForeground7BrushRadius = builder.cleanupForegroundCleanupForeground7BrushRadius;
        this.cleanupForegroundCleanupForeground7Path = builder.cleanupForegroundCleanupForeground7Path;
        this.cleanupForegroundCleanupForeground8BrushPressure = builder.cleanupForegroundCleanupForeground8BrushPressure;
        this.cleanupForegroundCleanupForeground8BrushRadius = builder.cleanupForegroundCleanupForeground8BrushRadius;
        this.cleanupForegroundCleanupForeground8Path = builder.cleanupForegroundCleanupForeground8Path;
        this.cleanupForegroundCleanupForeground9BrushPressure = builder.cleanupForegroundCleanupForeground9BrushPressure;
        this.cleanupForegroundCleanupForeground9BrushRadius = builder.cleanupForegroundCleanupForeground9BrushRadius;
        this.cleanupForegroundCleanupForeground9Path = builder.cleanupForegroundCleanupForeground9Path;
        this.edgeFeather = builder.edgeFeather;
        this.edgeThin = builder.edgeThin;
        this.edgeThreshold = builder.edgeThreshold;
        this.foreground = builder.foreground;
        this.invertExtraction = builder.invertExtraction;
        this.singleMaskHighlightRadius = builder.singleMaskHighlightRadius;
    }

    /**
     * Creates options for `CreateInnerOuterKeyOptions` with positional values.
     */
    public CreateInnerOuterKeyOptions() {
        this.additionalBackgroundBackground1 = null;
        this.additionalBackgroundBackground10 = null;
        this.additionalBackgroundBackground2 = null;
        this.additionalBackgroundBackground3 = null;
        this.additionalBackgroundBackground4 = null;
        this.additionalBackgroundBackground5 = null;
        this.additionalBackgroundBackground6 = null;
        this.additionalBackgroundBackground7 = null;
        this.additionalBackgroundBackground8 = null;
        this.additionalBackgroundBackground9 = null;
        this.additionalForegroundForeground1 = null;
        this.additionalForegroundForeground10 = null;
        this.additionalForegroundForeground2 = null;
        this.additionalForegroundForeground3 = null;
        this.additionalForegroundForeground4 = null;
        this.additionalForegroundForeground5 = null;
        this.additionalForegroundForeground6 = null;
        this.additionalForegroundForeground7 = null;
        this.additionalForegroundForeground8 = null;
        this.additionalForegroundForeground9 = null;
        this.background = null;
        this.blendWithOriginal = null;
        this.cleanupBackgroundCleanupBackground10BrushPressure = null;
        this.cleanupBackgroundCleanupBackground10BrushRadius = null;
        this.cleanupBackgroundCleanupBackground10Path = null;
        this.cleanupBackgroundCleanupBackground1BrushPressure = null;
        this.cleanupBackgroundCleanupBackground1BrushRadius = null;
        this.cleanupBackgroundCleanupBackground1Path = null;
        this.cleanupBackgroundCleanupBackground2BrushPressure = null;
        this.cleanupBackgroundCleanupBackground2BrushRadius = null;
        this.cleanupBackgroundCleanupBackground2Path = null;
        this.cleanupBackgroundCleanupBackground3BrushPressure = null;
        this.cleanupBackgroundCleanupBackground3BrushRadius = null;
        this.cleanupBackgroundCleanupBackground3Path = null;
        this.cleanupBackgroundCleanupBackground4BrushPressure = null;
        this.cleanupBackgroundCleanupBackground4BrushRadius = null;
        this.cleanupBackgroundCleanupBackground4Path = null;
        this.cleanupBackgroundCleanupBackground5BrushPressure = null;
        this.cleanupBackgroundCleanupBackground5BrushRadius = null;
        this.cleanupBackgroundCleanupBackground5Path = null;
        this.cleanupBackgroundCleanupBackground6BrushPressure = null;
        this.cleanupBackgroundCleanupBackground6BrushRadius = null;
        this.cleanupBackgroundCleanupBackground6Path = null;
        this.cleanupBackgroundCleanupBackground7BrushPressure = null;
        this.cleanupBackgroundCleanupBackground7BrushRadius = null;
        this.cleanupBackgroundCleanupBackground7Path = null;
        this.cleanupBackgroundCleanupBackground8BrushPressure = null;
        this.cleanupBackgroundCleanupBackground8BrushRadius = null;
        this.cleanupBackgroundCleanupBackground8Path = null;
        this.cleanupBackgroundCleanupBackground9BrushPressure = null;
        this.cleanupBackgroundCleanupBackground9BrushRadius = null;
        this.cleanupBackgroundCleanupBackground9Path = null;
        this.cleanupForegroundCleanupForeground10BrushPressure = null;
        this.cleanupForegroundCleanupForeground10BrushRadius = null;
        this.cleanupForegroundCleanupForeground10Path = null;
        this.cleanupForegroundCleanupForeground1BrushPressure = null;
        this.cleanupForegroundCleanupForeground1BrushRadius = null;
        this.cleanupForegroundCleanupForeground1Path = null;
        this.cleanupForegroundCleanupForeground2BrushPressure = null;
        this.cleanupForegroundCleanupForeground2BrushRadius = null;
        this.cleanupForegroundCleanupForeground2Path = null;
        this.cleanupForegroundCleanupForeground3BrushPressure = null;
        this.cleanupForegroundCleanupForeground3BrushRadius = null;
        this.cleanupForegroundCleanupForeground3Path = null;
        this.cleanupForegroundCleanupForeground4BrushPressure = null;
        this.cleanupForegroundCleanupForeground4BrushRadius = null;
        this.cleanupForegroundCleanupForeground4Path = null;
        this.cleanupForegroundCleanupForeground5BrushPressure = null;
        this.cleanupForegroundCleanupForeground5BrushRadius = null;
        this.cleanupForegroundCleanupForeground5Path = null;
        this.cleanupForegroundCleanupForeground6BrushPressure = null;
        this.cleanupForegroundCleanupForeground6BrushRadius = null;
        this.cleanupForegroundCleanupForeground6Path = null;
        this.cleanupForegroundCleanupForeground7BrushPressure = null;
        this.cleanupForegroundCleanupForeground7BrushRadius = null;
        this.cleanupForegroundCleanupForeground7Path = null;
        this.cleanupForegroundCleanupForeground8BrushPressure = null;
        this.cleanupForegroundCleanupForeground8BrushRadius = null;
        this.cleanupForegroundCleanupForeground8Path = null;
        this.cleanupForegroundCleanupForeground9BrushPressure = null;
        this.cleanupForegroundCleanupForeground9BrushRadius = null;
        this.cleanupForegroundCleanupForeground9Path = null;
        this.edgeFeather = null;
        this.edgeThin = null;
        this.edgeThreshold = null;
        this.foreground = null;
        this.invertExtraction = null;
        this.singleMaskHighlightRadius = null;
    }

    /**
     * Creates options for `CreateInnerOuterKeyOptions` with positional values.
     */
    public CreateInnerOuterKeyOptions(Long foreground) {
        this.additionalBackgroundBackground1 = null;
        this.additionalBackgroundBackground10 = null;
        this.additionalBackgroundBackground2 = null;
        this.additionalBackgroundBackground3 = null;
        this.additionalBackgroundBackground4 = null;
        this.additionalBackgroundBackground5 = null;
        this.additionalBackgroundBackground6 = null;
        this.additionalBackgroundBackground7 = null;
        this.additionalBackgroundBackground8 = null;
        this.additionalBackgroundBackground9 = null;
        this.additionalForegroundForeground1 = null;
        this.additionalForegroundForeground10 = null;
        this.additionalForegroundForeground2 = null;
        this.additionalForegroundForeground3 = null;
        this.additionalForegroundForeground4 = null;
        this.additionalForegroundForeground5 = null;
        this.additionalForegroundForeground6 = null;
        this.additionalForegroundForeground7 = null;
        this.additionalForegroundForeground8 = null;
        this.additionalForegroundForeground9 = null;
        this.background = null;
        this.blendWithOriginal = null;
        this.cleanupBackgroundCleanupBackground10BrushPressure = null;
        this.cleanupBackgroundCleanupBackground10BrushRadius = null;
        this.cleanupBackgroundCleanupBackground10Path = null;
        this.cleanupBackgroundCleanupBackground1BrushPressure = null;
        this.cleanupBackgroundCleanupBackground1BrushRadius = null;
        this.cleanupBackgroundCleanupBackground1Path = null;
        this.cleanupBackgroundCleanupBackground2BrushPressure = null;
        this.cleanupBackgroundCleanupBackground2BrushRadius = null;
        this.cleanupBackgroundCleanupBackground2Path = null;
        this.cleanupBackgroundCleanupBackground3BrushPressure = null;
        this.cleanupBackgroundCleanupBackground3BrushRadius = null;
        this.cleanupBackgroundCleanupBackground3Path = null;
        this.cleanupBackgroundCleanupBackground4BrushPressure = null;
        this.cleanupBackgroundCleanupBackground4BrushRadius = null;
        this.cleanupBackgroundCleanupBackground4Path = null;
        this.cleanupBackgroundCleanupBackground5BrushPressure = null;
        this.cleanupBackgroundCleanupBackground5BrushRadius = null;
        this.cleanupBackgroundCleanupBackground5Path = null;
        this.cleanupBackgroundCleanupBackground6BrushPressure = null;
        this.cleanupBackgroundCleanupBackground6BrushRadius = null;
        this.cleanupBackgroundCleanupBackground6Path = null;
        this.cleanupBackgroundCleanupBackground7BrushPressure = null;
        this.cleanupBackgroundCleanupBackground7BrushRadius = null;
        this.cleanupBackgroundCleanupBackground7Path = null;
        this.cleanupBackgroundCleanupBackground8BrushPressure = null;
        this.cleanupBackgroundCleanupBackground8BrushRadius = null;
        this.cleanupBackgroundCleanupBackground8Path = null;
        this.cleanupBackgroundCleanupBackground9BrushPressure = null;
        this.cleanupBackgroundCleanupBackground9BrushRadius = null;
        this.cleanupBackgroundCleanupBackground9Path = null;
        this.cleanupForegroundCleanupForeground10BrushPressure = null;
        this.cleanupForegroundCleanupForeground10BrushRadius = null;
        this.cleanupForegroundCleanupForeground10Path = null;
        this.cleanupForegroundCleanupForeground1BrushPressure = null;
        this.cleanupForegroundCleanupForeground1BrushRadius = null;
        this.cleanupForegroundCleanupForeground1Path = null;
        this.cleanupForegroundCleanupForeground2BrushPressure = null;
        this.cleanupForegroundCleanupForeground2BrushRadius = null;
        this.cleanupForegroundCleanupForeground2Path = null;
        this.cleanupForegroundCleanupForeground3BrushPressure = null;
        this.cleanupForegroundCleanupForeground3BrushRadius = null;
        this.cleanupForegroundCleanupForeground3Path = null;
        this.cleanupForegroundCleanupForeground4BrushPressure = null;
        this.cleanupForegroundCleanupForeground4BrushRadius = null;
        this.cleanupForegroundCleanupForeground4Path = null;
        this.cleanupForegroundCleanupForeground5BrushPressure = null;
        this.cleanupForegroundCleanupForeground5BrushRadius = null;
        this.cleanupForegroundCleanupForeground5Path = null;
        this.cleanupForegroundCleanupForeground6BrushPressure = null;
        this.cleanupForegroundCleanupForeground6BrushRadius = null;
        this.cleanupForegroundCleanupForeground6Path = null;
        this.cleanupForegroundCleanupForeground7BrushPressure = null;
        this.cleanupForegroundCleanupForeground7BrushRadius = null;
        this.cleanupForegroundCleanupForeground7Path = null;
        this.cleanupForegroundCleanupForeground8BrushPressure = null;
        this.cleanupForegroundCleanupForeground8BrushRadius = null;
        this.cleanupForegroundCleanupForeground8Path = null;
        this.cleanupForegroundCleanupForeground9BrushPressure = null;
        this.cleanupForegroundCleanupForeground9BrushRadius = null;
        this.cleanupForegroundCleanupForeground9Path = null;
        this.edgeFeather = null;
        this.edgeThin = null;
        this.edgeThreshold = null;
        this.foreground = foreground;
        this.invertExtraction = null;
        this.singleMaskHighlightRadius = null;
    }

    /**
     * Creates options for `CreateInnerOuterKeyOptions` with positional values.
     */
    public CreateInnerOuterKeyOptions(Long foreground, Long additionalForegroundForeground1) {
        this.additionalBackgroundBackground1 = null;
        this.additionalBackgroundBackground10 = null;
        this.additionalBackgroundBackground2 = null;
        this.additionalBackgroundBackground3 = null;
        this.additionalBackgroundBackground4 = null;
        this.additionalBackgroundBackground5 = null;
        this.additionalBackgroundBackground6 = null;
        this.additionalBackgroundBackground7 = null;
        this.additionalBackgroundBackground8 = null;
        this.additionalBackgroundBackground9 = null;
        this.additionalForegroundForeground1 = additionalForegroundForeground1;
        this.additionalForegroundForeground10 = null;
        this.additionalForegroundForeground2 = null;
        this.additionalForegroundForeground3 = null;
        this.additionalForegroundForeground4 = null;
        this.additionalForegroundForeground5 = null;
        this.additionalForegroundForeground6 = null;
        this.additionalForegroundForeground7 = null;
        this.additionalForegroundForeground8 = null;
        this.additionalForegroundForeground9 = null;
        this.background = null;
        this.blendWithOriginal = null;
        this.cleanupBackgroundCleanupBackground10BrushPressure = null;
        this.cleanupBackgroundCleanupBackground10BrushRadius = null;
        this.cleanupBackgroundCleanupBackground10Path = null;
        this.cleanupBackgroundCleanupBackground1BrushPressure = null;
        this.cleanupBackgroundCleanupBackground1BrushRadius = null;
        this.cleanupBackgroundCleanupBackground1Path = null;
        this.cleanupBackgroundCleanupBackground2BrushPressure = null;
        this.cleanupBackgroundCleanupBackground2BrushRadius = null;
        this.cleanupBackgroundCleanupBackground2Path = null;
        this.cleanupBackgroundCleanupBackground3BrushPressure = null;
        this.cleanupBackgroundCleanupBackground3BrushRadius = null;
        this.cleanupBackgroundCleanupBackground3Path = null;
        this.cleanupBackgroundCleanupBackground4BrushPressure = null;
        this.cleanupBackgroundCleanupBackground4BrushRadius = null;
        this.cleanupBackgroundCleanupBackground4Path = null;
        this.cleanupBackgroundCleanupBackground5BrushPressure = null;
        this.cleanupBackgroundCleanupBackground5BrushRadius = null;
        this.cleanupBackgroundCleanupBackground5Path = null;
        this.cleanupBackgroundCleanupBackground6BrushPressure = null;
        this.cleanupBackgroundCleanupBackground6BrushRadius = null;
        this.cleanupBackgroundCleanupBackground6Path = null;
        this.cleanupBackgroundCleanupBackground7BrushPressure = null;
        this.cleanupBackgroundCleanupBackground7BrushRadius = null;
        this.cleanupBackgroundCleanupBackground7Path = null;
        this.cleanupBackgroundCleanupBackground8BrushPressure = null;
        this.cleanupBackgroundCleanupBackground8BrushRadius = null;
        this.cleanupBackgroundCleanupBackground8Path = null;
        this.cleanupBackgroundCleanupBackground9BrushPressure = null;
        this.cleanupBackgroundCleanupBackground9BrushRadius = null;
        this.cleanupBackgroundCleanupBackground9Path = null;
        this.cleanupForegroundCleanupForeground10BrushPressure = null;
        this.cleanupForegroundCleanupForeground10BrushRadius = null;
        this.cleanupForegroundCleanupForeground10Path = null;
        this.cleanupForegroundCleanupForeground1BrushPressure = null;
        this.cleanupForegroundCleanupForeground1BrushRadius = null;
        this.cleanupForegroundCleanupForeground1Path = null;
        this.cleanupForegroundCleanupForeground2BrushPressure = null;
        this.cleanupForegroundCleanupForeground2BrushRadius = null;
        this.cleanupForegroundCleanupForeground2Path = null;
        this.cleanupForegroundCleanupForeground3BrushPressure = null;
        this.cleanupForegroundCleanupForeground3BrushRadius = null;
        this.cleanupForegroundCleanupForeground3Path = null;
        this.cleanupForegroundCleanupForeground4BrushPressure = null;
        this.cleanupForegroundCleanupForeground4BrushRadius = null;
        this.cleanupForegroundCleanupForeground4Path = null;
        this.cleanupForegroundCleanupForeground5BrushPressure = null;
        this.cleanupForegroundCleanupForeground5BrushRadius = null;
        this.cleanupForegroundCleanupForeground5Path = null;
        this.cleanupForegroundCleanupForeground6BrushPressure = null;
        this.cleanupForegroundCleanupForeground6BrushRadius = null;
        this.cleanupForegroundCleanupForeground6Path = null;
        this.cleanupForegroundCleanupForeground7BrushPressure = null;
        this.cleanupForegroundCleanupForeground7BrushRadius = null;
        this.cleanupForegroundCleanupForeground7Path = null;
        this.cleanupForegroundCleanupForeground8BrushPressure = null;
        this.cleanupForegroundCleanupForeground8BrushRadius = null;
        this.cleanupForegroundCleanupForeground8Path = null;
        this.cleanupForegroundCleanupForeground9BrushPressure = null;
        this.cleanupForegroundCleanupForeground9BrushRadius = null;
        this.cleanupForegroundCleanupForeground9Path = null;
        this.edgeFeather = null;
        this.edgeThin = null;
        this.edgeThreshold = null;
        this.foreground = foreground;
        this.invertExtraction = null;
        this.singleMaskHighlightRadius = null;
    }

    /**
     * Creates options for `CreateInnerOuterKeyOptions` with positional values.
     */
    public CreateInnerOuterKeyOptions(Long foreground, Long additionalForegroundForeground1, Long additionalForegroundForeground2) {
        this.additionalBackgroundBackground1 = null;
        this.additionalBackgroundBackground10 = null;
        this.additionalBackgroundBackground2 = null;
        this.additionalBackgroundBackground3 = null;
        this.additionalBackgroundBackground4 = null;
        this.additionalBackgroundBackground5 = null;
        this.additionalBackgroundBackground6 = null;
        this.additionalBackgroundBackground7 = null;
        this.additionalBackgroundBackground8 = null;
        this.additionalBackgroundBackground9 = null;
        this.additionalForegroundForeground1 = additionalForegroundForeground1;
        this.additionalForegroundForeground10 = null;
        this.additionalForegroundForeground2 = additionalForegroundForeground2;
        this.additionalForegroundForeground3 = null;
        this.additionalForegroundForeground4 = null;
        this.additionalForegroundForeground5 = null;
        this.additionalForegroundForeground6 = null;
        this.additionalForegroundForeground7 = null;
        this.additionalForegroundForeground8 = null;
        this.additionalForegroundForeground9 = null;
        this.background = null;
        this.blendWithOriginal = null;
        this.cleanupBackgroundCleanupBackground10BrushPressure = null;
        this.cleanupBackgroundCleanupBackground10BrushRadius = null;
        this.cleanupBackgroundCleanupBackground10Path = null;
        this.cleanupBackgroundCleanupBackground1BrushPressure = null;
        this.cleanupBackgroundCleanupBackground1BrushRadius = null;
        this.cleanupBackgroundCleanupBackground1Path = null;
        this.cleanupBackgroundCleanupBackground2BrushPressure = null;
        this.cleanupBackgroundCleanupBackground2BrushRadius = null;
        this.cleanupBackgroundCleanupBackground2Path = null;
        this.cleanupBackgroundCleanupBackground3BrushPressure = null;
        this.cleanupBackgroundCleanupBackground3BrushRadius = null;
        this.cleanupBackgroundCleanupBackground3Path = null;
        this.cleanupBackgroundCleanupBackground4BrushPressure = null;
        this.cleanupBackgroundCleanupBackground4BrushRadius = null;
        this.cleanupBackgroundCleanupBackground4Path = null;
        this.cleanupBackgroundCleanupBackground5BrushPressure = null;
        this.cleanupBackgroundCleanupBackground5BrushRadius = null;
        this.cleanupBackgroundCleanupBackground5Path = null;
        this.cleanupBackgroundCleanupBackground6BrushPressure = null;
        this.cleanupBackgroundCleanupBackground6BrushRadius = null;
        this.cleanupBackgroundCleanupBackground6Path = null;
        this.cleanupBackgroundCleanupBackground7BrushPressure = null;
        this.cleanupBackgroundCleanupBackground7BrushRadius = null;
        this.cleanupBackgroundCleanupBackground7Path = null;
        this.cleanupBackgroundCleanupBackground8BrushPressure = null;
        this.cleanupBackgroundCleanupBackground8BrushRadius = null;
        this.cleanupBackgroundCleanupBackground8Path = null;
        this.cleanupBackgroundCleanupBackground9BrushPressure = null;
        this.cleanupBackgroundCleanupBackground9BrushRadius = null;
        this.cleanupBackgroundCleanupBackground9Path = null;
        this.cleanupForegroundCleanupForeground10BrushPressure = null;
        this.cleanupForegroundCleanupForeground10BrushRadius = null;
        this.cleanupForegroundCleanupForeground10Path = null;
        this.cleanupForegroundCleanupForeground1BrushPressure = null;
        this.cleanupForegroundCleanupForeground1BrushRadius = null;
        this.cleanupForegroundCleanupForeground1Path = null;
        this.cleanupForegroundCleanupForeground2BrushPressure = null;
        this.cleanupForegroundCleanupForeground2BrushRadius = null;
        this.cleanupForegroundCleanupForeground2Path = null;
        this.cleanupForegroundCleanupForeground3BrushPressure = null;
        this.cleanupForegroundCleanupForeground3BrushRadius = null;
        this.cleanupForegroundCleanupForeground3Path = null;
        this.cleanupForegroundCleanupForeground4BrushPressure = null;
        this.cleanupForegroundCleanupForeground4BrushRadius = null;
        this.cleanupForegroundCleanupForeground4Path = null;
        this.cleanupForegroundCleanupForeground5BrushPressure = null;
        this.cleanupForegroundCleanupForeground5BrushRadius = null;
        this.cleanupForegroundCleanupForeground5Path = null;
        this.cleanupForegroundCleanupForeground6BrushPressure = null;
        this.cleanupForegroundCleanupForeground6BrushRadius = null;
        this.cleanupForegroundCleanupForeground6Path = null;
        this.cleanupForegroundCleanupForeground7BrushPressure = null;
        this.cleanupForegroundCleanupForeground7BrushRadius = null;
        this.cleanupForegroundCleanupForeground7Path = null;
        this.cleanupForegroundCleanupForeground8BrushPressure = null;
        this.cleanupForegroundCleanupForeground8BrushRadius = null;
        this.cleanupForegroundCleanupForeground8Path = null;
        this.cleanupForegroundCleanupForeground9BrushPressure = null;
        this.cleanupForegroundCleanupForeground9BrushRadius = null;
        this.cleanupForegroundCleanupForeground9Path = null;
        this.edgeFeather = null;
        this.edgeThin = null;
        this.edgeThreshold = null;
        this.foreground = foreground;
        this.invertExtraction = null;
        this.singleMaskHighlightRadius = null;
    }

    /**
     * Creates options for `CreateInnerOuterKeyOptions` with positional values.
     */
    public CreateInnerOuterKeyOptions(Long foreground, Long additionalForegroundForeground1, Long additionalForegroundForeground2, Long additionalForegroundForeground3) {
        this.additionalBackgroundBackground1 = null;
        this.additionalBackgroundBackground10 = null;
        this.additionalBackgroundBackground2 = null;
        this.additionalBackgroundBackground3 = null;
        this.additionalBackgroundBackground4 = null;
        this.additionalBackgroundBackground5 = null;
        this.additionalBackgroundBackground6 = null;
        this.additionalBackgroundBackground7 = null;
        this.additionalBackgroundBackground8 = null;
        this.additionalBackgroundBackground9 = null;
        this.additionalForegroundForeground1 = additionalForegroundForeground1;
        this.additionalForegroundForeground10 = null;
        this.additionalForegroundForeground2 = additionalForegroundForeground2;
        this.additionalForegroundForeground3 = additionalForegroundForeground3;
        this.additionalForegroundForeground4 = null;
        this.additionalForegroundForeground5 = null;
        this.additionalForegroundForeground6 = null;
        this.additionalForegroundForeground7 = null;
        this.additionalForegroundForeground8 = null;
        this.additionalForegroundForeground9 = null;
        this.background = null;
        this.blendWithOriginal = null;
        this.cleanupBackgroundCleanupBackground10BrushPressure = null;
        this.cleanupBackgroundCleanupBackground10BrushRadius = null;
        this.cleanupBackgroundCleanupBackground10Path = null;
        this.cleanupBackgroundCleanupBackground1BrushPressure = null;
        this.cleanupBackgroundCleanupBackground1BrushRadius = null;
        this.cleanupBackgroundCleanupBackground1Path = null;
        this.cleanupBackgroundCleanupBackground2BrushPressure = null;
        this.cleanupBackgroundCleanupBackground2BrushRadius = null;
        this.cleanupBackgroundCleanupBackground2Path = null;
        this.cleanupBackgroundCleanupBackground3BrushPressure = null;
        this.cleanupBackgroundCleanupBackground3BrushRadius = null;
        this.cleanupBackgroundCleanupBackground3Path = null;
        this.cleanupBackgroundCleanupBackground4BrushPressure = null;
        this.cleanupBackgroundCleanupBackground4BrushRadius = null;
        this.cleanupBackgroundCleanupBackground4Path = null;
        this.cleanupBackgroundCleanupBackground5BrushPressure = null;
        this.cleanupBackgroundCleanupBackground5BrushRadius = null;
        this.cleanupBackgroundCleanupBackground5Path = null;
        this.cleanupBackgroundCleanupBackground6BrushPressure = null;
        this.cleanupBackgroundCleanupBackground6BrushRadius = null;
        this.cleanupBackgroundCleanupBackground6Path = null;
        this.cleanupBackgroundCleanupBackground7BrushPressure = null;
        this.cleanupBackgroundCleanupBackground7BrushRadius = null;
        this.cleanupBackgroundCleanupBackground7Path = null;
        this.cleanupBackgroundCleanupBackground8BrushPressure = null;
        this.cleanupBackgroundCleanupBackground8BrushRadius = null;
        this.cleanupBackgroundCleanupBackground8Path = null;
        this.cleanupBackgroundCleanupBackground9BrushPressure = null;
        this.cleanupBackgroundCleanupBackground9BrushRadius = null;
        this.cleanupBackgroundCleanupBackground9Path = null;
        this.cleanupForegroundCleanupForeground10BrushPressure = null;
        this.cleanupForegroundCleanupForeground10BrushRadius = null;
        this.cleanupForegroundCleanupForeground10Path = null;
        this.cleanupForegroundCleanupForeground1BrushPressure = null;
        this.cleanupForegroundCleanupForeground1BrushRadius = null;
        this.cleanupForegroundCleanupForeground1Path = null;
        this.cleanupForegroundCleanupForeground2BrushPressure = null;
        this.cleanupForegroundCleanupForeground2BrushRadius = null;
        this.cleanupForegroundCleanupForeground2Path = null;
        this.cleanupForegroundCleanupForeground3BrushPressure = null;
        this.cleanupForegroundCleanupForeground3BrushRadius = null;
        this.cleanupForegroundCleanupForeground3Path = null;
        this.cleanupForegroundCleanupForeground4BrushPressure = null;
        this.cleanupForegroundCleanupForeground4BrushRadius = null;
        this.cleanupForegroundCleanupForeground4Path = null;
        this.cleanupForegroundCleanupForeground5BrushPressure = null;
        this.cleanupForegroundCleanupForeground5BrushRadius = null;
        this.cleanupForegroundCleanupForeground5Path = null;
        this.cleanupForegroundCleanupForeground6BrushPressure = null;
        this.cleanupForegroundCleanupForeground6BrushRadius = null;
        this.cleanupForegroundCleanupForeground6Path = null;
        this.cleanupForegroundCleanupForeground7BrushPressure = null;
        this.cleanupForegroundCleanupForeground7BrushRadius = null;
        this.cleanupForegroundCleanupForeground7Path = null;
        this.cleanupForegroundCleanupForeground8BrushPressure = null;
        this.cleanupForegroundCleanupForeground8BrushRadius = null;
        this.cleanupForegroundCleanupForeground8Path = null;
        this.cleanupForegroundCleanupForeground9BrushPressure = null;
        this.cleanupForegroundCleanupForeground9BrushRadius = null;
        this.cleanupForegroundCleanupForeground9Path = null;
        this.edgeFeather = null;
        this.edgeThin = null;
        this.edgeThreshold = null;
        this.foreground = foreground;
        this.invertExtraction = null;
        this.singleMaskHighlightRadius = null;
    }

    /**
     * Creates options for `CreateInnerOuterKeyOptions` with positional values.
     */
    public CreateInnerOuterKeyOptions(Long foreground, Long additionalForegroundForeground1, Long additionalForegroundForeground2, Long additionalForegroundForeground3, Long additionalForegroundForeground4) {
        this.additionalBackgroundBackground1 = null;
        this.additionalBackgroundBackground10 = null;
        this.additionalBackgroundBackground2 = null;
        this.additionalBackgroundBackground3 = null;
        this.additionalBackgroundBackground4 = null;
        this.additionalBackgroundBackground5 = null;
        this.additionalBackgroundBackground6 = null;
        this.additionalBackgroundBackground7 = null;
        this.additionalBackgroundBackground8 = null;
        this.additionalBackgroundBackground9 = null;
        this.additionalForegroundForeground1 = additionalForegroundForeground1;
        this.additionalForegroundForeground10 = null;
        this.additionalForegroundForeground2 = additionalForegroundForeground2;
        this.additionalForegroundForeground3 = additionalForegroundForeground3;
        this.additionalForegroundForeground4 = additionalForegroundForeground4;
        this.additionalForegroundForeground5 = null;
        this.additionalForegroundForeground6 = null;
        this.additionalForegroundForeground7 = null;
        this.additionalForegroundForeground8 = null;
        this.additionalForegroundForeground9 = null;
        this.background = null;
        this.blendWithOriginal = null;
        this.cleanupBackgroundCleanupBackground10BrushPressure = null;
        this.cleanupBackgroundCleanupBackground10BrushRadius = null;
        this.cleanupBackgroundCleanupBackground10Path = null;
        this.cleanupBackgroundCleanupBackground1BrushPressure = null;
        this.cleanupBackgroundCleanupBackground1BrushRadius = null;
        this.cleanupBackgroundCleanupBackground1Path = null;
        this.cleanupBackgroundCleanupBackground2BrushPressure = null;
        this.cleanupBackgroundCleanupBackground2BrushRadius = null;
        this.cleanupBackgroundCleanupBackground2Path = null;
        this.cleanupBackgroundCleanupBackground3BrushPressure = null;
        this.cleanupBackgroundCleanupBackground3BrushRadius = null;
        this.cleanupBackgroundCleanupBackground3Path = null;
        this.cleanupBackgroundCleanupBackground4BrushPressure = null;
        this.cleanupBackgroundCleanupBackground4BrushRadius = null;
        this.cleanupBackgroundCleanupBackground4Path = null;
        this.cleanupBackgroundCleanupBackground5BrushPressure = null;
        this.cleanupBackgroundCleanupBackground5BrushRadius = null;
        this.cleanupBackgroundCleanupBackground5Path = null;
        this.cleanupBackgroundCleanupBackground6BrushPressure = null;
        this.cleanupBackgroundCleanupBackground6BrushRadius = null;
        this.cleanupBackgroundCleanupBackground6Path = null;
        this.cleanupBackgroundCleanupBackground7BrushPressure = null;
        this.cleanupBackgroundCleanupBackground7BrushRadius = null;
        this.cleanupBackgroundCleanupBackground7Path = null;
        this.cleanupBackgroundCleanupBackground8BrushPressure = null;
        this.cleanupBackgroundCleanupBackground8BrushRadius = null;
        this.cleanupBackgroundCleanupBackground8Path = null;
        this.cleanupBackgroundCleanupBackground9BrushPressure = null;
        this.cleanupBackgroundCleanupBackground9BrushRadius = null;
        this.cleanupBackgroundCleanupBackground9Path = null;
        this.cleanupForegroundCleanupForeground10BrushPressure = null;
        this.cleanupForegroundCleanupForeground10BrushRadius = null;
        this.cleanupForegroundCleanupForeground10Path = null;
        this.cleanupForegroundCleanupForeground1BrushPressure = null;
        this.cleanupForegroundCleanupForeground1BrushRadius = null;
        this.cleanupForegroundCleanupForeground1Path = null;
        this.cleanupForegroundCleanupForeground2BrushPressure = null;
        this.cleanupForegroundCleanupForeground2BrushRadius = null;
        this.cleanupForegroundCleanupForeground2Path = null;
        this.cleanupForegroundCleanupForeground3BrushPressure = null;
        this.cleanupForegroundCleanupForeground3BrushRadius = null;
        this.cleanupForegroundCleanupForeground3Path = null;
        this.cleanupForegroundCleanupForeground4BrushPressure = null;
        this.cleanupForegroundCleanupForeground4BrushRadius = null;
        this.cleanupForegroundCleanupForeground4Path = null;
        this.cleanupForegroundCleanupForeground5BrushPressure = null;
        this.cleanupForegroundCleanupForeground5BrushRadius = null;
        this.cleanupForegroundCleanupForeground5Path = null;
        this.cleanupForegroundCleanupForeground6BrushPressure = null;
        this.cleanupForegroundCleanupForeground6BrushRadius = null;
        this.cleanupForegroundCleanupForeground6Path = null;
        this.cleanupForegroundCleanupForeground7BrushPressure = null;
        this.cleanupForegroundCleanupForeground7BrushRadius = null;
        this.cleanupForegroundCleanupForeground7Path = null;
        this.cleanupForegroundCleanupForeground8BrushPressure = null;
        this.cleanupForegroundCleanupForeground8BrushRadius = null;
        this.cleanupForegroundCleanupForeground8Path = null;
        this.cleanupForegroundCleanupForeground9BrushPressure = null;
        this.cleanupForegroundCleanupForeground9BrushRadius = null;
        this.cleanupForegroundCleanupForeground9Path = null;
        this.edgeFeather = null;
        this.edgeThin = null;
        this.edgeThreshold = null;
        this.foreground = foreground;
        this.invertExtraction = null;
        this.singleMaskHighlightRadius = null;
    }

    /**
     * Creates options for `CreateInnerOuterKeyOptions` with positional values.
     */
    public CreateInnerOuterKeyOptions(Long foreground, Long additionalForegroundForeground1, Long additionalForegroundForeground2, Long additionalForegroundForeground3, Long additionalForegroundForeground4, Long additionalForegroundForeground5) {
        this.additionalBackgroundBackground1 = null;
        this.additionalBackgroundBackground10 = null;
        this.additionalBackgroundBackground2 = null;
        this.additionalBackgroundBackground3 = null;
        this.additionalBackgroundBackground4 = null;
        this.additionalBackgroundBackground5 = null;
        this.additionalBackgroundBackground6 = null;
        this.additionalBackgroundBackground7 = null;
        this.additionalBackgroundBackground8 = null;
        this.additionalBackgroundBackground9 = null;
        this.additionalForegroundForeground1 = additionalForegroundForeground1;
        this.additionalForegroundForeground10 = null;
        this.additionalForegroundForeground2 = additionalForegroundForeground2;
        this.additionalForegroundForeground3 = additionalForegroundForeground3;
        this.additionalForegroundForeground4 = additionalForegroundForeground4;
        this.additionalForegroundForeground5 = additionalForegroundForeground5;
        this.additionalForegroundForeground6 = null;
        this.additionalForegroundForeground7 = null;
        this.additionalForegroundForeground8 = null;
        this.additionalForegroundForeground9 = null;
        this.background = null;
        this.blendWithOriginal = null;
        this.cleanupBackgroundCleanupBackground10BrushPressure = null;
        this.cleanupBackgroundCleanupBackground10BrushRadius = null;
        this.cleanupBackgroundCleanupBackground10Path = null;
        this.cleanupBackgroundCleanupBackground1BrushPressure = null;
        this.cleanupBackgroundCleanupBackground1BrushRadius = null;
        this.cleanupBackgroundCleanupBackground1Path = null;
        this.cleanupBackgroundCleanupBackground2BrushPressure = null;
        this.cleanupBackgroundCleanupBackground2BrushRadius = null;
        this.cleanupBackgroundCleanupBackground2Path = null;
        this.cleanupBackgroundCleanupBackground3BrushPressure = null;
        this.cleanupBackgroundCleanupBackground3BrushRadius = null;
        this.cleanupBackgroundCleanupBackground3Path = null;
        this.cleanupBackgroundCleanupBackground4BrushPressure = null;
        this.cleanupBackgroundCleanupBackground4BrushRadius = null;
        this.cleanupBackgroundCleanupBackground4Path = null;
        this.cleanupBackgroundCleanupBackground5BrushPressure = null;
        this.cleanupBackgroundCleanupBackground5BrushRadius = null;
        this.cleanupBackgroundCleanupBackground5Path = null;
        this.cleanupBackgroundCleanupBackground6BrushPressure = null;
        this.cleanupBackgroundCleanupBackground6BrushRadius = null;
        this.cleanupBackgroundCleanupBackground6Path = null;
        this.cleanupBackgroundCleanupBackground7BrushPressure = null;
        this.cleanupBackgroundCleanupBackground7BrushRadius = null;
        this.cleanupBackgroundCleanupBackground7Path = null;
        this.cleanupBackgroundCleanupBackground8BrushPressure = null;
        this.cleanupBackgroundCleanupBackground8BrushRadius = null;
        this.cleanupBackgroundCleanupBackground8Path = null;
        this.cleanupBackgroundCleanupBackground9BrushPressure = null;
        this.cleanupBackgroundCleanupBackground9BrushRadius = null;
        this.cleanupBackgroundCleanupBackground9Path = null;
        this.cleanupForegroundCleanupForeground10BrushPressure = null;
        this.cleanupForegroundCleanupForeground10BrushRadius = null;
        this.cleanupForegroundCleanupForeground10Path = null;
        this.cleanupForegroundCleanupForeground1BrushPressure = null;
        this.cleanupForegroundCleanupForeground1BrushRadius = null;
        this.cleanupForegroundCleanupForeground1Path = null;
        this.cleanupForegroundCleanupForeground2BrushPressure = null;
        this.cleanupForegroundCleanupForeground2BrushRadius = null;
        this.cleanupForegroundCleanupForeground2Path = null;
        this.cleanupForegroundCleanupForeground3BrushPressure = null;
        this.cleanupForegroundCleanupForeground3BrushRadius = null;
        this.cleanupForegroundCleanupForeground3Path = null;
        this.cleanupForegroundCleanupForeground4BrushPressure = null;
        this.cleanupForegroundCleanupForeground4BrushRadius = null;
        this.cleanupForegroundCleanupForeground4Path = null;
        this.cleanupForegroundCleanupForeground5BrushPressure = null;
        this.cleanupForegroundCleanupForeground5BrushRadius = null;
        this.cleanupForegroundCleanupForeground5Path = null;
        this.cleanupForegroundCleanupForeground6BrushPressure = null;
        this.cleanupForegroundCleanupForeground6BrushRadius = null;
        this.cleanupForegroundCleanupForeground6Path = null;
        this.cleanupForegroundCleanupForeground7BrushPressure = null;
        this.cleanupForegroundCleanupForeground7BrushRadius = null;
        this.cleanupForegroundCleanupForeground7Path = null;
        this.cleanupForegroundCleanupForeground8BrushPressure = null;
        this.cleanupForegroundCleanupForeground8BrushRadius = null;
        this.cleanupForegroundCleanupForeground8Path = null;
        this.cleanupForegroundCleanupForeground9BrushPressure = null;
        this.cleanupForegroundCleanupForeground9BrushRadius = null;
        this.cleanupForegroundCleanupForeground9Path = null;
        this.edgeFeather = null;
        this.edgeThin = null;
        this.edgeThreshold = null;
        this.foreground = foreground;
        this.invertExtraction = null;
        this.singleMaskHighlightRadius = null;
    }

    /**
     * Creates options for `CreateInnerOuterKeyOptions` with positional values.
     */
    public CreateInnerOuterKeyOptions(Long foreground, Long additionalForegroundForeground1, Long additionalForegroundForeground2, Long additionalForegroundForeground3, Long additionalForegroundForeground4, Long additionalForegroundForeground5, Long additionalForegroundForeground6) {
        this.additionalBackgroundBackground1 = null;
        this.additionalBackgroundBackground10 = null;
        this.additionalBackgroundBackground2 = null;
        this.additionalBackgroundBackground3 = null;
        this.additionalBackgroundBackground4 = null;
        this.additionalBackgroundBackground5 = null;
        this.additionalBackgroundBackground6 = null;
        this.additionalBackgroundBackground7 = null;
        this.additionalBackgroundBackground8 = null;
        this.additionalBackgroundBackground9 = null;
        this.additionalForegroundForeground1 = additionalForegroundForeground1;
        this.additionalForegroundForeground10 = null;
        this.additionalForegroundForeground2 = additionalForegroundForeground2;
        this.additionalForegroundForeground3 = additionalForegroundForeground3;
        this.additionalForegroundForeground4 = additionalForegroundForeground4;
        this.additionalForegroundForeground5 = additionalForegroundForeground5;
        this.additionalForegroundForeground6 = additionalForegroundForeground6;
        this.additionalForegroundForeground7 = null;
        this.additionalForegroundForeground8 = null;
        this.additionalForegroundForeground9 = null;
        this.background = null;
        this.blendWithOriginal = null;
        this.cleanupBackgroundCleanupBackground10BrushPressure = null;
        this.cleanupBackgroundCleanupBackground10BrushRadius = null;
        this.cleanupBackgroundCleanupBackground10Path = null;
        this.cleanupBackgroundCleanupBackground1BrushPressure = null;
        this.cleanupBackgroundCleanupBackground1BrushRadius = null;
        this.cleanupBackgroundCleanupBackground1Path = null;
        this.cleanupBackgroundCleanupBackground2BrushPressure = null;
        this.cleanupBackgroundCleanupBackground2BrushRadius = null;
        this.cleanupBackgroundCleanupBackground2Path = null;
        this.cleanupBackgroundCleanupBackground3BrushPressure = null;
        this.cleanupBackgroundCleanupBackground3BrushRadius = null;
        this.cleanupBackgroundCleanupBackground3Path = null;
        this.cleanupBackgroundCleanupBackground4BrushPressure = null;
        this.cleanupBackgroundCleanupBackground4BrushRadius = null;
        this.cleanupBackgroundCleanupBackground4Path = null;
        this.cleanupBackgroundCleanupBackground5BrushPressure = null;
        this.cleanupBackgroundCleanupBackground5BrushRadius = null;
        this.cleanupBackgroundCleanupBackground5Path = null;
        this.cleanupBackgroundCleanupBackground6BrushPressure = null;
        this.cleanupBackgroundCleanupBackground6BrushRadius = null;
        this.cleanupBackgroundCleanupBackground6Path = null;
        this.cleanupBackgroundCleanupBackground7BrushPressure = null;
        this.cleanupBackgroundCleanupBackground7BrushRadius = null;
        this.cleanupBackgroundCleanupBackground7Path = null;
        this.cleanupBackgroundCleanupBackground8BrushPressure = null;
        this.cleanupBackgroundCleanupBackground8BrushRadius = null;
        this.cleanupBackgroundCleanupBackground8Path = null;
        this.cleanupBackgroundCleanupBackground9BrushPressure = null;
        this.cleanupBackgroundCleanupBackground9BrushRadius = null;
        this.cleanupBackgroundCleanupBackground9Path = null;
        this.cleanupForegroundCleanupForeground10BrushPressure = null;
        this.cleanupForegroundCleanupForeground10BrushRadius = null;
        this.cleanupForegroundCleanupForeground10Path = null;
        this.cleanupForegroundCleanupForeground1BrushPressure = null;
        this.cleanupForegroundCleanupForeground1BrushRadius = null;
        this.cleanupForegroundCleanupForeground1Path = null;
        this.cleanupForegroundCleanupForeground2BrushPressure = null;
        this.cleanupForegroundCleanupForeground2BrushRadius = null;
        this.cleanupForegroundCleanupForeground2Path = null;
        this.cleanupForegroundCleanupForeground3BrushPressure = null;
        this.cleanupForegroundCleanupForeground3BrushRadius = null;
        this.cleanupForegroundCleanupForeground3Path = null;
        this.cleanupForegroundCleanupForeground4BrushPressure = null;
        this.cleanupForegroundCleanupForeground4BrushRadius = null;
        this.cleanupForegroundCleanupForeground4Path = null;
        this.cleanupForegroundCleanupForeground5BrushPressure = null;
        this.cleanupForegroundCleanupForeground5BrushRadius = null;
        this.cleanupForegroundCleanupForeground5Path = null;
        this.cleanupForegroundCleanupForeground6BrushPressure = null;
        this.cleanupForegroundCleanupForeground6BrushRadius = null;
        this.cleanupForegroundCleanupForeground6Path = null;
        this.cleanupForegroundCleanupForeground7BrushPressure = null;
        this.cleanupForegroundCleanupForeground7BrushRadius = null;
        this.cleanupForegroundCleanupForeground7Path = null;
        this.cleanupForegroundCleanupForeground8BrushPressure = null;
        this.cleanupForegroundCleanupForeground8BrushRadius = null;
        this.cleanupForegroundCleanupForeground8Path = null;
        this.cleanupForegroundCleanupForeground9BrushPressure = null;
        this.cleanupForegroundCleanupForeground9BrushRadius = null;
        this.cleanupForegroundCleanupForeground9Path = null;
        this.edgeFeather = null;
        this.edgeThin = null;
        this.edgeThreshold = null;
        this.foreground = foreground;
        this.invertExtraction = null;
        this.singleMaskHighlightRadius = null;
    }

    /**
     * Creates options for `CreateInnerOuterKeyOptions` with positional values.
     */
    public CreateInnerOuterKeyOptions(Long foreground, Long additionalForegroundForeground1, Long additionalForegroundForeground2, Long additionalForegroundForeground3, Long additionalForegroundForeground4, Long additionalForegroundForeground5, Long additionalForegroundForeground6, Long additionalForegroundForeground7) {
        this.additionalBackgroundBackground1 = null;
        this.additionalBackgroundBackground10 = null;
        this.additionalBackgroundBackground2 = null;
        this.additionalBackgroundBackground3 = null;
        this.additionalBackgroundBackground4 = null;
        this.additionalBackgroundBackground5 = null;
        this.additionalBackgroundBackground6 = null;
        this.additionalBackgroundBackground7 = null;
        this.additionalBackgroundBackground8 = null;
        this.additionalBackgroundBackground9 = null;
        this.additionalForegroundForeground1 = additionalForegroundForeground1;
        this.additionalForegroundForeground10 = null;
        this.additionalForegroundForeground2 = additionalForegroundForeground2;
        this.additionalForegroundForeground3 = additionalForegroundForeground3;
        this.additionalForegroundForeground4 = additionalForegroundForeground4;
        this.additionalForegroundForeground5 = additionalForegroundForeground5;
        this.additionalForegroundForeground6 = additionalForegroundForeground6;
        this.additionalForegroundForeground7 = additionalForegroundForeground7;
        this.additionalForegroundForeground8 = null;
        this.additionalForegroundForeground9 = null;
        this.background = null;
        this.blendWithOriginal = null;
        this.cleanupBackgroundCleanupBackground10BrushPressure = null;
        this.cleanupBackgroundCleanupBackground10BrushRadius = null;
        this.cleanupBackgroundCleanupBackground10Path = null;
        this.cleanupBackgroundCleanupBackground1BrushPressure = null;
        this.cleanupBackgroundCleanupBackground1BrushRadius = null;
        this.cleanupBackgroundCleanupBackground1Path = null;
        this.cleanupBackgroundCleanupBackground2BrushPressure = null;
        this.cleanupBackgroundCleanupBackground2BrushRadius = null;
        this.cleanupBackgroundCleanupBackground2Path = null;
        this.cleanupBackgroundCleanupBackground3BrushPressure = null;
        this.cleanupBackgroundCleanupBackground3BrushRadius = null;
        this.cleanupBackgroundCleanupBackground3Path = null;
        this.cleanupBackgroundCleanupBackground4BrushPressure = null;
        this.cleanupBackgroundCleanupBackground4BrushRadius = null;
        this.cleanupBackgroundCleanupBackground4Path = null;
        this.cleanupBackgroundCleanupBackground5BrushPressure = null;
        this.cleanupBackgroundCleanupBackground5BrushRadius = null;
        this.cleanupBackgroundCleanupBackground5Path = null;
        this.cleanupBackgroundCleanupBackground6BrushPressure = null;
        this.cleanupBackgroundCleanupBackground6BrushRadius = null;
        this.cleanupBackgroundCleanupBackground6Path = null;
        this.cleanupBackgroundCleanupBackground7BrushPressure = null;
        this.cleanupBackgroundCleanupBackground7BrushRadius = null;
        this.cleanupBackgroundCleanupBackground7Path = null;
        this.cleanupBackgroundCleanupBackground8BrushPressure = null;
        this.cleanupBackgroundCleanupBackground8BrushRadius = null;
        this.cleanupBackgroundCleanupBackground8Path = null;
        this.cleanupBackgroundCleanupBackground9BrushPressure = null;
        this.cleanupBackgroundCleanupBackground9BrushRadius = null;
        this.cleanupBackgroundCleanupBackground9Path = null;
        this.cleanupForegroundCleanupForeground10BrushPressure = null;
        this.cleanupForegroundCleanupForeground10BrushRadius = null;
        this.cleanupForegroundCleanupForeground10Path = null;
        this.cleanupForegroundCleanupForeground1BrushPressure = null;
        this.cleanupForegroundCleanupForeground1BrushRadius = null;
        this.cleanupForegroundCleanupForeground1Path = null;
        this.cleanupForegroundCleanupForeground2BrushPressure = null;
        this.cleanupForegroundCleanupForeground2BrushRadius = null;
        this.cleanupForegroundCleanupForeground2Path = null;
        this.cleanupForegroundCleanupForeground3BrushPressure = null;
        this.cleanupForegroundCleanupForeground3BrushRadius = null;
        this.cleanupForegroundCleanupForeground3Path = null;
        this.cleanupForegroundCleanupForeground4BrushPressure = null;
        this.cleanupForegroundCleanupForeground4BrushRadius = null;
        this.cleanupForegroundCleanupForeground4Path = null;
        this.cleanupForegroundCleanupForeground5BrushPressure = null;
        this.cleanupForegroundCleanupForeground5BrushRadius = null;
        this.cleanupForegroundCleanupForeground5Path = null;
        this.cleanupForegroundCleanupForeground6BrushPressure = null;
        this.cleanupForegroundCleanupForeground6BrushRadius = null;
        this.cleanupForegroundCleanupForeground6Path = null;
        this.cleanupForegroundCleanupForeground7BrushPressure = null;
        this.cleanupForegroundCleanupForeground7BrushRadius = null;
        this.cleanupForegroundCleanupForeground7Path = null;
        this.cleanupForegroundCleanupForeground8BrushPressure = null;
        this.cleanupForegroundCleanupForeground8BrushRadius = null;
        this.cleanupForegroundCleanupForeground8Path = null;
        this.cleanupForegroundCleanupForeground9BrushPressure = null;
        this.cleanupForegroundCleanupForeground9BrushRadius = null;
        this.cleanupForegroundCleanupForeground9Path = null;
        this.edgeFeather = null;
        this.edgeThin = null;
        this.edgeThreshold = null;
        this.foreground = foreground;
        this.invertExtraction = null;
        this.singleMaskHighlightRadius = null;
    }

    /**
     * Creates options for `CreateInnerOuterKeyOptions` with positional values.
     */
    public CreateInnerOuterKeyOptions(Long foreground, Long additionalForegroundForeground1, Long additionalForegroundForeground2, Long additionalForegroundForeground3, Long additionalForegroundForeground4, Long additionalForegroundForeground5, Long additionalForegroundForeground6, Long additionalForegroundForeground7, Long additionalForegroundForeground8) {
        this.additionalBackgroundBackground1 = null;
        this.additionalBackgroundBackground10 = null;
        this.additionalBackgroundBackground2 = null;
        this.additionalBackgroundBackground3 = null;
        this.additionalBackgroundBackground4 = null;
        this.additionalBackgroundBackground5 = null;
        this.additionalBackgroundBackground6 = null;
        this.additionalBackgroundBackground7 = null;
        this.additionalBackgroundBackground8 = null;
        this.additionalBackgroundBackground9 = null;
        this.additionalForegroundForeground1 = additionalForegroundForeground1;
        this.additionalForegroundForeground10 = null;
        this.additionalForegroundForeground2 = additionalForegroundForeground2;
        this.additionalForegroundForeground3 = additionalForegroundForeground3;
        this.additionalForegroundForeground4 = additionalForegroundForeground4;
        this.additionalForegroundForeground5 = additionalForegroundForeground5;
        this.additionalForegroundForeground6 = additionalForegroundForeground6;
        this.additionalForegroundForeground7 = additionalForegroundForeground7;
        this.additionalForegroundForeground8 = additionalForegroundForeground8;
        this.additionalForegroundForeground9 = null;
        this.background = null;
        this.blendWithOriginal = null;
        this.cleanupBackgroundCleanupBackground10BrushPressure = null;
        this.cleanupBackgroundCleanupBackground10BrushRadius = null;
        this.cleanupBackgroundCleanupBackground10Path = null;
        this.cleanupBackgroundCleanupBackground1BrushPressure = null;
        this.cleanupBackgroundCleanupBackground1BrushRadius = null;
        this.cleanupBackgroundCleanupBackground1Path = null;
        this.cleanupBackgroundCleanupBackground2BrushPressure = null;
        this.cleanupBackgroundCleanupBackground2BrushRadius = null;
        this.cleanupBackgroundCleanupBackground2Path = null;
        this.cleanupBackgroundCleanupBackground3BrushPressure = null;
        this.cleanupBackgroundCleanupBackground3BrushRadius = null;
        this.cleanupBackgroundCleanupBackground3Path = null;
        this.cleanupBackgroundCleanupBackground4BrushPressure = null;
        this.cleanupBackgroundCleanupBackground4BrushRadius = null;
        this.cleanupBackgroundCleanupBackground4Path = null;
        this.cleanupBackgroundCleanupBackground5BrushPressure = null;
        this.cleanupBackgroundCleanupBackground5BrushRadius = null;
        this.cleanupBackgroundCleanupBackground5Path = null;
        this.cleanupBackgroundCleanupBackground6BrushPressure = null;
        this.cleanupBackgroundCleanupBackground6BrushRadius = null;
        this.cleanupBackgroundCleanupBackground6Path = null;
        this.cleanupBackgroundCleanupBackground7BrushPressure = null;
        this.cleanupBackgroundCleanupBackground7BrushRadius = null;
        this.cleanupBackgroundCleanupBackground7Path = null;
        this.cleanupBackgroundCleanupBackground8BrushPressure = null;
        this.cleanupBackgroundCleanupBackground8BrushRadius = null;
        this.cleanupBackgroundCleanupBackground8Path = null;
        this.cleanupBackgroundCleanupBackground9BrushPressure = null;
        this.cleanupBackgroundCleanupBackground9BrushRadius = null;
        this.cleanupBackgroundCleanupBackground9Path = null;
        this.cleanupForegroundCleanupForeground10BrushPressure = null;
        this.cleanupForegroundCleanupForeground10BrushRadius = null;
        this.cleanupForegroundCleanupForeground10Path = null;
        this.cleanupForegroundCleanupForeground1BrushPressure = null;
        this.cleanupForegroundCleanupForeground1BrushRadius = null;
        this.cleanupForegroundCleanupForeground1Path = null;
        this.cleanupForegroundCleanupForeground2BrushPressure = null;
        this.cleanupForegroundCleanupForeground2BrushRadius = null;
        this.cleanupForegroundCleanupForeground2Path = null;
        this.cleanupForegroundCleanupForeground3BrushPressure = null;
        this.cleanupForegroundCleanupForeground3BrushRadius = null;
        this.cleanupForegroundCleanupForeground3Path = null;
        this.cleanupForegroundCleanupForeground4BrushPressure = null;
        this.cleanupForegroundCleanupForeground4BrushRadius = null;
        this.cleanupForegroundCleanupForeground4Path = null;
        this.cleanupForegroundCleanupForeground5BrushPressure = null;
        this.cleanupForegroundCleanupForeground5BrushRadius = null;
        this.cleanupForegroundCleanupForeground5Path = null;
        this.cleanupForegroundCleanupForeground6BrushPressure = null;
        this.cleanupForegroundCleanupForeground6BrushRadius = null;
        this.cleanupForegroundCleanupForeground6Path = null;
        this.cleanupForegroundCleanupForeground7BrushPressure = null;
        this.cleanupForegroundCleanupForeground7BrushRadius = null;
        this.cleanupForegroundCleanupForeground7Path = null;
        this.cleanupForegroundCleanupForeground8BrushPressure = null;
        this.cleanupForegroundCleanupForeground8BrushRadius = null;
        this.cleanupForegroundCleanupForeground8Path = null;
        this.cleanupForegroundCleanupForeground9BrushPressure = null;
        this.cleanupForegroundCleanupForeground9BrushRadius = null;
        this.cleanupForegroundCleanupForeground9Path = null;
        this.edgeFeather = null;
        this.edgeThin = null;
        this.edgeThreshold = null;
        this.foreground = foreground;
        this.invertExtraction = null;
        this.singleMaskHighlightRadius = null;
    }

    /**
     * Creates options for `CreateInnerOuterKeyOptions` with positional values.
     */
    public CreateInnerOuterKeyOptions(Long foreground, Long additionalForegroundForeground1, Long additionalForegroundForeground2, Long additionalForegroundForeground3, Long additionalForegroundForeground4, Long additionalForegroundForeground5, Long additionalForegroundForeground6, Long additionalForegroundForeground7, Long additionalForegroundForeground8, Long additionalForegroundForeground9) {
        this.additionalBackgroundBackground1 = null;
        this.additionalBackgroundBackground10 = null;
        this.additionalBackgroundBackground2 = null;
        this.additionalBackgroundBackground3 = null;
        this.additionalBackgroundBackground4 = null;
        this.additionalBackgroundBackground5 = null;
        this.additionalBackgroundBackground6 = null;
        this.additionalBackgroundBackground7 = null;
        this.additionalBackgroundBackground8 = null;
        this.additionalBackgroundBackground9 = null;
        this.additionalForegroundForeground1 = additionalForegroundForeground1;
        this.additionalForegroundForeground10 = null;
        this.additionalForegroundForeground2 = additionalForegroundForeground2;
        this.additionalForegroundForeground3 = additionalForegroundForeground3;
        this.additionalForegroundForeground4 = additionalForegroundForeground4;
        this.additionalForegroundForeground5 = additionalForegroundForeground5;
        this.additionalForegroundForeground6 = additionalForegroundForeground6;
        this.additionalForegroundForeground7 = additionalForegroundForeground7;
        this.additionalForegroundForeground8 = additionalForegroundForeground8;
        this.additionalForegroundForeground9 = additionalForegroundForeground9;
        this.background = null;
        this.blendWithOriginal = null;
        this.cleanupBackgroundCleanupBackground10BrushPressure = null;
        this.cleanupBackgroundCleanupBackground10BrushRadius = null;
        this.cleanupBackgroundCleanupBackground10Path = null;
        this.cleanupBackgroundCleanupBackground1BrushPressure = null;
        this.cleanupBackgroundCleanupBackground1BrushRadius = null;
        this.cleanupBackgroundCleanupBackground1Path = null;
        this.cleanupBackgroundCleanupBackground2BrushPressure = null;
        this.cleanupBackgroundCleanupBackground2BrushRadius = null;
        this.cleanupBackgroundCleanupBackground2Path = null;
        this.cleanupBackgroundCleanupBackground3BrushPressure = null;
        this.cleanupBackgroundCleanupBackground3BrushRadius = null;
        this.cleanupBackgroundCleanupBackground3Path = null;
        this.cleanupBackgroundCleanupBackground4BrushPressure = null;
        this.cleanupBackgroundCleanupBackground4BrushRadius = null;
        this.cleanupBackgroundCleanupBackground4Path = null;
        this.cleanupBackgroundCleanupBackground5BrushPressure = null;
        this.cleanupBackgroundCleanupBackground5BrushRadius = null;
        this.cleanupBackgroundCleanupBackground5Path = null;
        this.cleanupBackgroundCleanupBackground6BrushPressure = null;
        this.cleanupBackgroundCleanupBackground6BrushRadius = null;
        this.cleanupBackgroundCleanupBackground6Path = null;
        this.cleanupBackgroundCleanupBackground7BrushPressure = null;
        this.cleanupBackgroundCleanupBackground7BrushRadius = null;
        this.cleanupBackgroundCleanupBackground7Path = null;
        this.cleanupBackgroundCleanupBackground8BrushPressure = null;
        this.cleanupBackgroundCleanupBackground8BrushRadius = null;
        this.cleanupBackgroundCleanupBackground8Path = null;
        this.cleanupBackgroundCleanupBackground9BrushPressure = null;
        this.cleanupBackgroundCleanupBackground9BrushRadius = null;
        this.cleanupBackgroundCleanupBackground9Path = null;
        this.cleanupForegroundCleanupForeground10BrushPressure = null;
        this.cleanupForegroundCleanupForeground10BrushRadius = null;
        this.cleanupForegroundCleanupForeground10Path = null;
        this.cleanupForegroundCleanupForeground1BrushPressure = null;
        this.cleanupForegroundCleanupForeground1BrushRadius = null;
        this.cleanupForegroundCleanupForeground1Path = null;
        this.cleanupForegroundCleanupForeground2BrushPressure = null;
        this.cleanupForegroundCleanupForeground2BrushRadius = null;
        this.cleanupForegroundCleanupForeground2Path = null;
        this.cleanupForegroundCleanupForeground3BrushPressure = null;
        this.cleanupForegroundCleanupForeground3BrushRadius = null;
        this.cleanupForegroundCleanupForeground3Path = null;
        this.cleanupForegroundCleanupForeground4BrushPressure = null;
        this.cleanupForegroundCleanupForeground4BrushRadius = null;
        this.cleanupForegroundCleanupForeground4Path = null;
        this.cleanupForegroundCleanupForeground5BrushPressure = null;
        this.cleanupForegroundCleanupForeground5BrushRadius = null;
        this.cleanupForegroundCleanupForeground5Path = null;
        this.cleanupForegroundCleanupForeground6BrushPressure = null;
        this.cleanupForegroundCleanupForeground6BrushRadius = null;
        this.cleanupForegroundCleanupForeground6Path = null;
        this.cleanupForegroundCleanupForeground7BrushPressure = null;
        this.cleanupForegroundCleanupForeground7BrushRadius = null;
        this.cleanupForegroundCleanupForeground7Path = null;
        this.cleanupForegroundCleanupForeground8BrushPressure = null;
        this.cleanupForegroundCleanupForeground8BrushRadius = null;
        this.cleanupForegroundCleanupForeground8Path = null;
        this.cleanupForegroundCleanupForeground9BrushPressure = null;
        this.cleanupForegroundCleanupForeground9BrushRadius = null;
        this.cleanupForegroundCleanupForeground9Path = null;
        this.edgeFeather = null;
        this.edgeThin = null;
        this.edgeThreshold = null;
        this.foreground = foreground;
        this.invertExtraction = null;
        this.singleMaskHighlightRadius = null;
    }

    /**
     * Creates options for `CreateInnerOuterKeyOptions` with positional values.
     */
    public CreateInnerOuterKeyOptions(Long foreground, Long additionalForegroundForeground1, Long additionalForegroundForeground2, Long additionalForegroundForeground3, Long additionalForegroundForeground4, Long additionalForegroundForeground5, Long additionalForegroundForeground6, Long additionalForegroundForeground7, Long additionalForegroundForeground8, Long additionalForegroundForeground9, Long additionalForegroundForeground10) {
        this.additionalBackgroundBackground1 = null;
        this.additionalBackgroundBackground10 = null;
        this.additionalBackgroundBackground2 = null;
        this.additionalBackgroundBackground3 = null;
        this.additionalBackgroundBackground4 = null;
        this.additionalBackgroundBackground5 = null;
        this.additionalBackgroundBackground6 = null;
        this.additionalBackgroundBackground7 = null;
        this.additionalBackgroundBackground8 = null;
        this.additionalBackgroundBackground9 = null;
        this.additionalForegroundForeground1 = additionalForegroundForeground1;
        this.additionalForegroundForeground10 = additionalForegroundForeground10;
        this.additionalForegroundForeground2 = additionalForegroundForeground2;
        this.additionalForegroundForeground3 = additionalForegroundForeground3;
        this.additionalForegroundForeground4 = additionalForegroundForeground4;
        this.additionalForegroundForeground5 = additionalForegroundForeground5;
        this.additionalForegroundForeground6 = additionalForegroundForeground6;
        this.additionalForegroundForeground7 = additionalForegroundForeground7;
        this.additionalForegroundForeground8 = additionalForegroundForeground8;
        this.additionalForegroundForeground9 = additionalForegroundForeground9;
        this.background = null;
        this.blendWithOriginal = null;
        this.cleanupBackgroundCleanupBackground10BrushPressure = null;
        this.cleanupBackgroundCleanupBackground10BrushRadius = null;
        this.cleanupBackgroundCleanupBackground10Path = null;
        this.cleanupBackgroundCleanupBackground1BrushPressure = null;
        this.cleanupBackgroundCleanupBackground1BrushRadius = null;
        this.cleanupBackgroundCleanupBackground1Path = null;
        this.cleanupBackgroundCleanupBackground2BrushPressure = null;
        this.cleanupBackgroundCleanupBackground2BrushRadius = null;
        this.cleanupBackgroundCleanupBackground2Path = null;
        this.cleanupBackgroundCleanupBackground3BrushPressure = null;
        this.cleanupBackgroundCleanupBackground3BrushRadius = null;
        this.cleanupBackgroundCleanupBackground3Path = null;
        this.cleanupBackgroundCleanupBackground4BrushPressure = null;
        this.cleanupBackgroundCleanupBackground4BrushRadius = null;
        this.cleanupBackgroundCleanupBackground4Path = null;
        this.cleanupBackgroundCleanupBackground5BrushPressure = null;
        this.cleanupBackgroundCleanupBackground5BrushRadius = null;
        this.cleanupBackgroundCleanupBackground5Path = null;
        this.cleanupBackgroundCleanupBackground6BrushPressure = null;
        this.cleanupBackgroundCleanupBackground6BrushRadius = null;
        this.cleanupBackgroundCleanupBackground6Path = null;
        this.cleanupBackgroundCleanupBackground7BrushPressure = null;
        this.cleanupBackgroundCleanupBackground7BrushRadius = null;
        this.cleanupBackgroundCleanupBackground7Path = null;
        this.cleanupBackgroundCleanupBackground8BrushPressure = null;
        this.cleanupBackgroundCleanupBackground8BrushRadius = null;
        this.cleanupBackgroundCleanupBackground8Path = null;
        this.cleanupBackgroundCleanupBackground9BrushPressure = null;
        this.cleanupBackgroundCleanupBackground9BrushRadius = null;
        this.cleanupBackgroundCleanupBackground9Path = null;
        this.cleanupForegroundCleanupForeground10BrushPressure = null;
        this.cleanupForegroundCleanupForeground10BrushRadius = null;
        this.cleanupForegroundCleanupForeground10Path = null;
        this.cleanupForegroundCleanupForeground1BrushPressure = null;
        this.cleanupForegroundCleanupForeground1BrushRadius = null;
        this.cleanupForegroundCleanupForeground1Path = null;
        this.cleanupForegroundCleanupForeground2BrushPressure = null;
        this.cleanupForegroundCleanupForeground2BrushRadius = null;
        this.cleanupForegroundCleanupForeground2Path = null;
        this.cleanupForegroundCleanupForeground3BrushPressure = null;
        this.cleanupForegroundCleanupForeground3BrushRadius = null;
        this.cleanupForegroundCleanupForeground3Path = null;
        this.cleanupForegroundCleanupForeground4BrushPressure = null;
        this.cleanupForegroundCleanupForeground4BrushRadius = null;
        this.cleanupForegroundCleanupForeground4Path = null;
        this.cleanupForegroundCleanupForeground5BrushPressure = null;
        this.cleanupForegroundCleanupForeground5BrushRadius = null;
        this.cleanupForegroundCleanupForeground5Path = null;
        this.cleanupForegroundCleanupForeground6BrushPressure = null;
        this.cleanupForegroundCleanupForeground6BrushRadius = null;
        this.cleanupForegroundCleanupForeground6Path = null;
        this.cleanupForegroundCleanupForeground7BrushPressure = null;
        this.cleanupForegroundCleanupForeground7BrushRadius = null;
        this.cleanupForegroundCleanupForeground7Path = null;
        this.cleanupForegroundCleanupForeground8BrushPressure = null;
        this.cleanupForegroundCleanupForeground8BrushRadius = null;
        this.cleanupForegroundCleanupForeground8Path = null;
        this.cleanupForegroundCleanupForeground9BrushPressure = null;
        this.cleanupForegroundCleanupForeground9BrushRadius = null;
        this.cleanupForegroundCleanupForeground9Path = null;
        this.edgeFeather = null;
        this.edgeThin = null;
        this.edgeThreshold = null;
        this.foreground = foreground;
        this.invertExtraction = null;
        this.singleMaskHighlightRadius = null;
    }

    /**
     * Creates options for `CreateInnerOuterKeyOptions` with positional values.
     */
    public CreateInnerOuterKeyOptions(Long foreground, Long additionalForegroundForeground1, Long additionalForegroundForeground2, Long additionalForegroundForeground3, Long additionalForegroundForeground4, Long additionalForegroundForeground5, Long additionalForegroundForeground6, Long additionalForegroundForeground7, Long additionalForegroundForeground8, Long additionalForegroundForeground9, Long additionalForegroundForeground10, Long background) {
        this.additionalBackgroundBackground1 = null;
        this.additionalBackgroundBackground10 = null;
        this.additionalBackgroundBackground2 = null;
        this.additionalBackgroundBackground3 = null;
        this.additionalBackgroundBackground4 = null;
        this.additionalBackgroundBackground5 = null;
        this.additionalBackgroundBackground6 = null;
        this.additionalBackgroundBackground7 = null;
        this.additionalBackgroundBackground8 = null;
        this.additionalBackgroundBackground9 = null;
        this.additionalForegroundForeground1 = additionalForegroundForeground1;
        this.additionalForegroundForeground10 = additionalForegroundForeground10;
        this.additionalForegroundForeground2 = additionalForegroundForeground2;
        this.additionalForegroundForeground3 = additionalForegroundForeground3;
        this.additionalForegroundForeground4 = additionalForegroundForeground4;
        this.additionalForegroundForeground5 = additionalForegroundForeground5;
        this.additionalForegroundForeground6 = additionalForegroundForeground6;
        this.additionalForegroundForeground7 = additionalForegroundForeground7;
        this.additionalForegroundForeground8 = additionalForegroundForeground8;
        this.additionalForegroundForeground9 = additionalForegroundForeground9;
        this.background = background;
        this.blendWithOriginal = null;
        this.cleanupBackgroundCleanupBackground10BrushPressure = null;
        this.cleanupBackgroundCleanupBackground10BrushRadius = null;
        this.cleanupBackgroundCleanupBackground10Path = null;
        this.cleanupBackgroundCleanupBackground1BrushPressure = null;
        this.cleanupBackgroundCleanupBackground1BrushRadius = null;
        this.cleanupBackgroundCleanupBackground1Path = null;
        this.cleanupBackgroundCleanupBackground2BrushPressure = null;
        this.cleanupBackgroundCleanupBackground2BrushRadius = null;
        this.cleanupBackgroundCleanupBackground2Path = null;
        this.cleanupBackgroundCleanupBackground3BrushPressure = null;
        this.cleanupBackgroundCleanupBackground3BrushRadius = null;
        this.cleanupBackgroundCleanupBackground3Path = null;
        this.cleanupBackgroundCleanupBackground4BrushPressure = null;
        this.cleanupBackgroundCleanupBackground4BrushRadius = null;
        this.cleanupBackgroundCleanupBackground4Path = null;
        this.cleanupBackgroundCleanupBackground5BrushPressure = null;
        this.cleanupBackgroundCleanupBackground5BrushRadius = null;
        this.cleanupBackgroundCleanupBackground5Path = null;
        this.cleanupBackgroundCleanupBackground6BrushPressure = null;
        this.cleanupBackgroundCleanupBackground6BrushRadius = null;
        this.cleanupBackgroundCleanupBackground6Path = null;
        this.cleanupBackgroundCleanupBackground7BrushPressure = null;
        this.cleanupBackgroundCleanupBackground7BrushRadius = null;
        this.cleanupBackgroundCleanupBackground7Path = null;
        this.cleanupBackgroundCleanupBackground8BrushPressure = null;
        this.cleanupBackgroundCleanupBackground8BrushRadius = null;
        this.cleanupBackgroundCleanupBackground8Path = null;
        this.cleanupBackgroundCleanupBackground9BrushPressure = null;
        this.cleanupBackgroundCleanupBackground9BrushRadius = null;
        this.cleanupBackgroundCleanupBackground9Path = null;
        this.cleanupForegroundCleanupForeground10BrushPressure = null;
        this.cleanupForegroundCleanupForeground10BrushRadius = null;
        this.cleanupForegroundCleanupForeground10Path = null;
        this.cleanupForegroundCleanupForeground1BrushPressure = null;
        this.cleanupForegroundCleanupForeground1BrushRadius = null;
        this.cleanupForegroundCleanupForeground1Path = null;
        this.cleanupForegroundCleanupForeground2BrushPressure = null;
        this.cleanupForegroundCleanupForeground2BrushRadius = null;
        this.cleanupForegroundCleanupForeground2Path = null;
        this.cleanupForegroundCleanupForeground3BrushPressure = null;
        this.cleanupForegroundCleanupForeground3BrushRadius = null;
        this.cleanupForegroundCleanupForeground3Path = null;
        this.cleanupForegroundCleanupForeground4BrushPressure = null;
        this.cleanupForegroundCleanupForeground4BrushRadius = null;
        this.cleanupForegroundCleanupForeground4Path = null;
        this.cleanupForegroundCleanupForeground5BrushPressure = null;
        this.cleanupForegroundCleanupForeground5BrushRadius = null;
        this.cleanupForegroundCleanupForeground5Path = null;
        this.cleanupForegroundCleanupForeground6BrushPressure = null;
        this.cleanupForegroundCleanupForeground6BrushRadius = null;
        this.cleanupForegroundCleanupForeground6Path = null;
        this.cleanupForegroundCleanupForeground7BrushPressure = null;
        this.cleanupForegroundCleanupForeground7BrushRadius = null;
        this.cleanupForegroundCleanupForeground7Path = null;
        this.cleanupForegroundCleanupForeground8BrushPressure = null;
        this.cleanupForegroundCleanupForeground8BrushRadius = null;
        this.cleanupForegroundCleanupForeground8Path = null;
        this.cleanupForegroundCleanupForeground9BrushPressure = null;
        this.cleanupForegroundCleanupForeground9BrushRadius = null;
        this.cleanupForegroundCleanupForeground9Path = null;
        this.edgeFeather = null;
        this.edgeThin = null;
        this.edgeThreshold = null;
        this.foreground = foreground;
        this.invertExtraction = null;
        this.singleMaskHighlightRadius = null;
    }

    /**
     * Creates options for `CreateInnerOuterKeyOptions` with positional values.
     */
    public CreateInnerOuterKeyOptions(Long foreground, Long additionalForegroundForeground1, Long additionalForegroundForeground2, Long additionalForegroundForeground3, Long additionalForegroundForeground4, Long additionalForegroundForeground5, Long additionalForegroundForeground6, Long additionalForegroundForeground7, Long additionalForegroundForeground8, Long additionalForegroundForeground9, Long additionalForegroundForeground10, Long background, Long additionalBackgroundBackground1) {
        this.additionalBackgroundBackground1 = additionalBackgroundBackground1;
        this.additionalBackgroundBackground10 = null;
        this.additionalBackgroundBackground2 = null;
        this.additionalBackgroundBackground3 = null;
        this.additionalBackgroundBackground4 = null;
        this.additionalBackgroundBackground5 = null;
        this.additionalBackgroundBackground6 = null;
        this.additionalBackgroundBackground7 = null;
        this.additionalBackgroundBackground8 = null;
        this.additionalBackgroundBackground9 = null;
        this.additionalForegroundForeground1 = additionalForegroundForeground1;
        this.additionalForegroundForeground10 = additionalForegroundForeground10;
        this.additionalForegroundForeground2 = additionalForegroundForeground2;
        this.additionalForegroundForeground3 = additionalForegroundForeground3;
        this.additionalForegroundForeground4 = additionalForegroundForeground4;
        this.additionalForegroundForeground5 = additionalForegroundForeground5;
        this.additionalForegroundForeground6 = additionalForegroundForeground6;
        this.additionalForegroundForeground7 = additionalForegroundForeground7;
        this.additionalForegroundForeground8 = additionalForegroundForeground8;
        this.additionalForegroundForeground9 = additionalForegroundForeground9;
        this.background = background;
        this.blendWithOriginal = null;
        this.cleanupBackgroundCleanupBackground10BrushPressure = null;
        this.cleanupBackgroundCleanupBackground10BrushRadius = null;
        this.cleanupBackgroundCleanupBackground10Path = null;
        this.cleanupBackgroundCleanupBackground1BrushPressure = null;
        this.cleanupBackgroundCleanupBackground1BrushRadius = null;
        this.cleanupBackgroundCleanupBackground1Path = null;
        this.cleanupBackgroundCleanupBackground2BrushPressure = null;
        this.cleanupBackgroundCleanupBackground2BrushRadius = null;
        this.cleanupBackgroundCleanupBackground2Path = null;
        this.cleanupBackgroundCleanupBackground3BrushPressure = null;
        this.cleanupBackgroundCleanupBackground3BrushRadius = null;
        this.cleanupBackgroundCleanupBackground3Path = null;
        this.cleanupBackgroundCleanupBackground4BrushPressure = null;
        this.cleanupBackgroundCleanupBackground4BrushRadius = null;
        this.cleanupBackgroundCleanupBackground4Path = null;
        this.cleanupBackgroundCleanupBackground5BrushPressure = null;
        this.cleanupBackgroundCleanupBackground5BrushRadius = null;
        this.cleanupBackgroundCleanupBackground5Path = null;
        this.cleanupBackgroundCleanupBackground6BrushPressure = null;
        this.cleanupBackgroundCleanupBackground6BrushRadius = null;
        this.cleanupBackgroundCleanupBackground6Path = null;
        this.cleanupBackgroundCleanupBackground7BrushPressure = null;
        this.cleanupBackgroundCleanupBackground7BrushRadius = null;
        this.cleanupBackgroundCleanupBackground7Path = null;
        this.cleanupBackgroundCleanupBackground8BrushPressure = null;
        this.cleanupBackgroundCleanupBackground8BrushRadius = null;
        this.cleanupBackgroundCleanupBackground8Path = null;
        this.cleanupBackgroundCleanupBackground9BrushPressure = null;
        this.cleanupBackgroundCleanupBackground9BrushRadius = null;
        this.cleanupBackgroundCleanupBackground9Path = null;
        this.cleanupForegroundCleanupForeground10BrushPressure = null;
        this.cleanupForegroundCleanupForeground10BrushRadius = null;
        this.cleanupForegroundCleanupForeground10Path = null;
        this.cleanupForegroundCleanupForeground1BrushPressure = null;
        this.cleanupForegroundCleanupForeground1BrushRadius = null;
        this.cleanupForegroundCleanupForeground1Path = null;
        this.cleanupForegroundCleanupForeground2BrushPressure = null;
        this.cleanupForegroundCleanupForeground2BrushRadius = null;
        this.cleanupForegroundCleanupForeground2Path = null;
        this.cleanupForegroundCleanupForeground3BrushPressure = null;
        this.cleanupForegroundCleanupForeground3BrushRadius = null;
        this.cleanupForegroundCleanupForeground3Path = null;
        this.cleanupForegroundCleanupForeground4BrushPressure = null;
        this.cleanupForegroundCleanupForeground4BrushRadius = null;
        this.cleanupForegroundCleanupForeground4Path = null;
        this.cleanupForegroundCleanupForeground5BrushPressure = null;
        this.cleanupForegroundCleanupForeground5BrushRadius = null;
        this.cleanupForegroundCleanupForeground5Path = null;
        this.cleanupForegroundCleanupForeground6BrushPressure = null;
        this.cleanupForegroundCleanupForeground6BrushRadius = null;
        this.cleanupForegroundCleanupForeground6Path = null;
        this.cleanupForegroundCleanupForeground7BrushPressure = null;
        this.cleanupForegroundCleanupForeground7BrushRadius = null;
        this.cleanupForegroundCleanupForeground7Path = null;
        this.cleanupForegroundCleanupForeground8BrushPressure = null;
        this.cleanupForegroundCleanupForeground8BrushRadius = null;
        this.cleanupForegroundCleanupForeground8Path = null;
        this.cleanupForegroundCleanupForeground9BrushPressure = null;
        this.cleanupForegroundCleanupForeground9BrushRadius = null;
        this.cleanupForegroundCleanupForeground9Path = null;
        this.edgeFeather = null;
        this.edgeThin = null;
        this.edgeThreshold = null;
        this.foreground = foreground;
        this.invertExtraction = null;
        this.singleMaskHighlightRadius = null;
    }

    /**
     * Creates options for `CreateInnerOuterKeyOptions` with positional values.
     */
    public CreateInnerOuterKeyOptions(Long foreground, Long additionalForegroundForeground1, Long additionalForegroundForeground2, Long additionalForegroundForeground3, Long additionalForegroundForeground4, Long additionalForegroundForeground5, Long additionalForegroundForeground6, Long additionalForegroundForeground7, Long additionalForegroundForeground8, Long additionalForegroundForeground9, Long additionalForegroundForeground10, Long background, Long additionalBackgroundBackground1, Long additionalBackgroundBackground2) {
        this.additionalBackgroundBackground1 = additionalBackgroundBackground1;
        this.additionalBackgroundBackground10 = null;
        this.additionalBackgroundBackground2 = additionalBackgroundBackground2;
        this.additionalBackgroundBackground3 = null;
        this.additionalBackgroundBackground4 = null;
        this.additionalBackgroundBackground5 = null;
        this.additionalBackgroundBackground6 = null;
        this.additionalBackgroundBackground7 = null;
        this.additionalBackgroundBackground8 = null;
        this.additionalBackgroundBackground9 = null;
        this.additionalForegroundForeground1 = additionalForegroundForeground1;
        this.additionalForegroundForeground10 = additionalForegroundForeground10;
        this.additionalForegroundForeground2 = additionalForegroundForeground2;
        this.additionalForegroundForeground3 = additionalForegroundForeground3;
        this.additionalForegroundForeground4 = additionalForegroundForeground4;
        this.additionalForegroundForeground5 = additionalForegroundForeground5;
        this.additionalForegroundForeground6 = additionalForegroundForeground6;
        this.additionalForegroundForeground7 = additionalForegroundForeground7;
        this.additionalForegroundForeground8 = additionalForegroundForeground8;
        this.additionalForegroundForeground9 = additionalForegroundForeground9;
        this.background = background;
        this.blendWithOriginal = null;
        this.cleanupBackgroundCleanupBackground10BrushPressure = null;
        this.cleanupBackgroundCleanupBackground10BrushRadius = null;
        this.cleanupBackgroundCleanupBackground10Path = null;
        this.cleanupBackgroundCleanupBackground1BrushPressure = null;
        this.cleanupBackgroundCleanupBackground1BrushRadius = null;
        this.cleanupBackgroundCleanupBackground1Path = null;
        this.cleanupBackgroundCleanupBackground2BrushPressure = null;
        this.cleanupBackgroundCleanupBackground2BrushRadius = null;
        this.cleanupBackgroundCleanupBackground2Path = null;
        this.cleanupBackgroundCleanupBackground3BrushPressure = null;
        this.cleanupBackgroundCleanupBackground3BrushRadius = null;
        this.cleanupBackgroundCleanupBackground3Path = null;
        this.cleanupBackgroundCleanupBackground4BrushPressure = null;
        this.cleanupBackgroundCleanupBackground4BrushRadius = null;
        this.cleanupBackgroundCleanupBackground4Path = null;
        this.cleanupBackgroundCleanupBackground5BrushPressure = null;
        this.cleanupBackgroundCleanupBackground5BrushRadius = null;
        this.cleanupBackgroundCleanupBackground5Path = null;
        this.cleanupBackgroundCleanupBackground6BrushPressure = null;
        this.cleanupBackgroundCleanupBackground6BrushRadius = null;
        this.cleanupBackgroundCleanupBackground6Path = null;
        this.cleanupBackgroundCleanupBackground7BrushPressure = null;
        this.cleanupBackgroundCleanupBackground7BrushRadius = null;
        this.cleanupBackgroundCleanupBackground7Path = null;
        this.cleanupBackgroundCleanupBackground8BrushPressure = null;
        this.cleanupBackgroundCleanupBackground8BrushRadius = null;
        this.cleanupBackgroundCleanupBackground8Path = null;
        this.cleanupBackgroundCleanupBackground9BrushPressure = null;
        this.cleanupBackgroundCleanupBackground9BrushRadius = null;
        this.cleanupBackgroundCleanupBackground9Path = null;
        this.cleanupForegroundCleanupForeground10BrushPressure = null;
        this.cleanupForegroundCleanupForeground10BrushRadius = null;
        this.cleanupForegroundCleanupForeground10Path = null;
        this.cleanupForegroundCleanupForeground1BrushPressure = null;
        this.cleanupForegroundCleanupForeground1BrushRadius = null;
        this.cleanupForegroundCleanupForeground1Path = null;
        this.cleanupForegroundCleanupForeground2BrushPressure = null;
        this.cleanupForegroundCleanupForeground2BrushRadius = null;
        this.cleanupForegroundCleanupForeground2Path = null;
        this.cleanupForegroundCleanupForeground3BrushPressure = null;
        this.cleanupForegroundCleanupForeground3BrushRadius = null;
        this.cleanupForegroundCleanupForeground3Path = null;
        this.cleanupForegroundCleanupForeground4BrushPressure = null;
        this.cleanupForegroundCleanupForeground4BrushRadius = null;
        this.cleanupForegroundCleanupForeground4Path = null;
        this.cleanupForegroundCleanupForeground5BrushPressure = null;
        this.cleanupForegroundCleanupForeground5BrushRadius = null;
        this.cleanupForegroundCleanupForeground5Path = null;
        this.cleanupForegroundCleanupForeground6BrushPressure = null;
        this.cleanupForegroundCleanupForeground6BrushRadius = null;
        this.cleanupForegroundCleanupForeground6Path = null;
        this.cleanupForegroundCleanupForeground7BrushPressure = null;
        this.cleanupForegroundCleanupForeground7BrushRadius = null;
        this.cleanupForegroundCleanupForeground7Path = null;
        this.cleanupForegroundCleanupForeground8BrushPressure = null;
        this.cleanupForegroundCleanupForeground8BrushRadius = null;
        this.cleanupForegroundCleanupForeground8Path = null;
        this.cleanupForegroundCleanupForeground9BrushPressure = null;
        this.cleanupForegroundCleanupForeground9BrushRadius = null;
        this.cleanupForegroundCleanupForeground9Path = null;
        this.edgeFeather = null;
        this.edgeThin = null;
        this.edgeThreshold = null;
        this.foreground = foreground;
        this.invertExtraction = null;
        this.singleMaskHighlightRadius = null;
    }

    /**
     * Creates options for `CreateInnerOuterKeyOptions` with positional values.
     */
    public CreateInnerOuterKeyOptions(Long foreground, Long additionalForegroundForeground1, Long additionalForegroundForeground2, Long additionalForegroundForeground3, Long additionalForegroundForeground4, Long additionalForegroundForeground5, Long additionalForegroundForeground6, Long additionalForegroundForeground7, Long additionalForegroundForeground8, Long additionalForegroundForeground9, Long additionalForegroundForeground10, Long background, Long additionalBackgroundBackground1, Long additionalBackgroundBackground2, Long additionalBackgroundBackground3) {
        this.additionalBackgroundBackground1 = additionalBackgroundBackground1;
        this.additionalBackgroundBackground10 = null;
        this.additionalBackgroundBackground2 = additionalBackgroundBackground2;
        this.additionalBackgroundBackground3 = additionalBackgroundBackground3;
        this.additionalBackgroundBackground4 = null;
        this.additionalBackgroundBackground5 = null;
        this.additionalBackgroundBackground6 = null;
        this.additionalBackgroundBackground7 = null;
        this.additionalBackgroundBackground8 = null;
        this.additionalBackgroundBackground9 = null;
        this.additionalForegroundForeground1 = additionalForegroundForeground1;
        this.additionalForegroundForeground10 = additionalForegroundForeground10;
        this.additionalForegroundForeground2 = additionalForegroundForeground2;
        this.additionalForegroundForeground3 = additionalForegroundForeground3;
        this.additionalForegroundForeground4 = additionalForegroundForeground4;
        this.additionalForegroundForeground5 = additionalForegroundForeground5;
        this.additionalForegroundForeground6 = additionalForegroundForeground6;
        this.additionalForegroundForeground7 = additionalForegroundForeground7;
        this.additionalForegroundForeground8 = additionalForegroundForeground8;
        this.additionalForegroundForeground9 = additionalForegroundForeground9;
        this.background = background;
        this.blendWithOriginal = null;
        this.cleanupBackgroundCleanupBackground10BrushPressure = null;
        this.cleanupBackgroundCleanupBackground10BrushRadius = null;
        this.cleanupBackgroundCleanupBackground10Path = null;
        this.cleanupBackgroundCleanupBackground1BrushPressure = null;
        this.cleanupBackgroundCleanupBackground1BrushRadius = null;
        this.cleanupBackgroundCleanupBackground1Path = null;
        this.cleanupBackgroundCleanupBackground2BrushPressure = null;
        this.cleanupBackgroundCleanupBackground2BrushRadius = null;
        this.cleanupBackgroundCleanupBackground2Path = null;
        this.cleanupBackgroundCleanupBackground3BrushPressure = null;
        this.cleanupBackgroundCleanupBackground3BrushRadius = null;
        this.cleanupBackgroundCleanupBackground3Path = null;
        this.cleanupBackgroundCleanupBackground4BrushPressure = null;
        this.cleanupBackgroundCleanupBackground4BrushRadius = null;
        this.cleanupBackgroundCleanupBackground4Path = null;
        this.cleanupBackgroundCleanupBackground5BrushPressure = null;
        this.cleanupBackgroundCleanupBackground5BrushRadius = null;
        this.cleanupBackgroundCleanupBackground5Path = null;
        this.cleanupBackgroundCleanupBackground6BrushPressure = null;
        this.cleanupBackgroundCleanupBackground6BrushRadius = null;
        this.cleanupBackgroundCleanupBackground6Path = null;
        this.cleanupBackgroundCleanupBackground7BrushPressure = null;
        this.cleanupBackgroundCleanupBackground7BrushRadius = null;
        this.cleanupBackgroundCleanupBackground7Path = null;
        this.cleanupBackgroundCleanupBackground8BrushPressure = null;
        this.cleanupBackgroundCleanupBackground8BrushRadius = null;
        this.cleanupBackgroundCleanupBackground8Path = null;
        this.cleanupBackgroundCleanupBackground9BrushPressure = null;
        this.cleanupBackgroundCleanupBackground9BrushRadius = null;
        this.cleanupBackgroundCleanupBackground9Path = null;
        this.cleanupForegroundCleanupForeground10BrushPressure = null;
        this.cleanupForegroundCleanupForeground10BrushRadius = null;
        this.cleanupForegroundCleanupForeground10Path = null;
        this.cleanupForegroundCleanupForeground1BrushPressure = null;
        this.cleanupForegroundCleanupForeground1BrushRadius = null;
        this.cleanupForegroundCleanupForeground1Path = null;
        this.cleanupForegroundCleanupForeground2BrushPressure = null;
        this.cleanupForegroundCleanupForeground2BrushRadius = null;
        this.cleanupForegroundCleanupForeground2Path = null;
        this.cleanupForegroundCleanupForeground3BrushPressure = null;
        this.cleanupForegroundCleanupForeground3BrushRadius = null;
        this.cleanupForegroundCleanupForeground3Path = null;
        this.cleanupForegroundCleanupForeground4BrushPressure = null;
        this.cleanupForegroundCleanupForeground4BrushRadius = null;
        this.cleanupForegroundCleanupForeground4Path = null;
        this.cleanupForegroundCleanupForeground5BrushPressure = null;
        this.cleanupForegroundCleanupForeground5BrushRadius = null;
        this.cleanupForegroundCleanupForeground5Path = null;
        this.cleanupForegroundCleanupForeground6BrushPressure = null;
        this.cleanupForegroundCleanupForeground6BrushRadius = null;
        this.cleanupForegroundCleanupForeground6Path = null;
        this.cleanupForegroundCleanupForeground7BrushPressure = null;
        this.cleanupForegroundCleanupForeground7BrushRadius = null;
        this.cleanupForegroundCleanupForeground7Path = null;
        this.cleanupForegroundCleanupForeground8BrushPressure = null;
        this.cleanupForegroundCleanupForeground8BrushRadius = null;
        this.cleanupForegroundCleanupForeground8Path = null;
        this.cleanupForegroundCleanupForeground9BrushPressure = null;
        this.cleanupForegroundCleanupForeground9BrushRadius = null;
        this.cleanupForegroundCleanupForeground9Path = null;
        this.edgeFeather = null;
        this.edgeThin = null;
        this.edgeThreshold = null;
        this.foreground = foreground;
        this.invertExtraction = null;
        this.singleMaskHighlightRadius = null;
    }

    /**
     * Creates options for `CreateInnerOuterKeyOptions` with positional values.
     */
    public CreateInnerOuterKeyOptions(Long foreground, Long additionalForegroundForeground1, Long additionalForegroundForeground2, Long additionalForegroundForeground3, Long additionalForegroundForeground4, Long additionalForegroundForeground5, Long additionalForegroundForeground6, Long additionalForegroundForeground7, Long additionalForegroundForeground8, Long additionalForegroundForeground9, Long additionalForegroundForeground10, Long background, Long additionalBackgroundBackground1, Long additionalBackgroundBackground2, Long additionalBackgroundBackground3, Long additionalBackgroundBackground4) {
        this.additionalBackgroundBackground1 = additionalBackgroundBackground1;
        this.additionalBackgroundBackground10 = null;
        this.additionalBackgroundBackground2 = additionalBackgroundBackground2;
        this.additionalBackgroundBackground3 = additionalBackgroundBackground3;
        this.additionalBackgroundBackground4 = additionalBackgroundBackground4;
        this.additionalBackgroundBackground5 = null;
        this.additionalBackgroundBackground6 = null;
        this.additionalBackgroundBackground7 = null;
        this.additionalBackgroundBackground8 = null;
        this.additionalBackgroundBackground9 = null;
        this.additionalForegroundForeground1 = additionalForegroundForeground1;
        this.additionalForegroundForeground10 = additionalForegroundForeground10;
        this.additionalForegroundForeground2 = additionalForegroundForeground2;
        this.additionalForegroundForeground3 = additionalForegroundForeground3;
        this.additionalForegroundForeground4 = additionalForegroundForeground4;
        this.additionalForegroundForeground5 = additionalForegroundForeground5;
        this.additionalForegroundForeground6 = additionalForegroundForeground6;
        this.additionalForegroundForeground7 = additionalForegroundForeground7;
        this.additionalForegroundForeground8 = additionalForegroundForeground8;
        this.additionalForegroundForeground9 = additionalForegroundForeground9;
        this.background = background;
        this.blendWithOriginal = null;
        this.cleanupBackgroundCleanupBackground10BrushPressure = null;
        this.cleanupBackgroundCleanupBackground10BrushRadius = null;
        this.cleanupBackgroundCleanupBackground10Path = null;
        this.cleanupBackgroundCleanupBackground1BrushPressure = null;
        this.cleanupBackgroundCleanupBackground1BrushRadius = null;
        this.cleanupBackgroundCleanupBackground1Path = null;
        this.cleanupBackgroundCleanupBackground2BrushPressure = null;
        this.cleanupBackgroundCleanupBackground2BrushRadius = null;
        this.cleanupBackgroundCleanupBackground2Path = null;
        this.cleanupBackgroundCleanupBackground3BrushPressure = null;
        this.cleanupBackgroundCleanupBackground3BrushRadius = null;
        this.cleanupBackgroundCleanupBackground3Path = null;
        this.cleanupBackgroundCleanupBackground4BrushPressure = null;
        this.cleanupBackgroundCleanupBackground4BrushRadius = null;
        this.cleanupBackgroundCleanupBackground4Path = null;
        this.cleanupBackgroundCleanupBackground5BrushPressure = null;
        this.cleanupBackgroundCleanupBackground5BrushRadius = null;
        this.cleanupBackgroundCleanupBackground5Path = null;
        this.cleanupBackgroundCleanupBackground6BrushPressure = null;
        this.cleanupBackgroundCleanupBackground6BrushRadius = null;
        this.cleanupBackgroundCleanupBackground6Path = null;
        this.cleanupBackgroundCleanupBackground7BrushPressure = null;
        this.cleanupBackgroundCleanupBackground7BrushRadius = null;
        this.cleanupBackgroundCleanupBackground7Path = null;
        this.cleanupBackgroundCleanupBackground8BrushPressure = null;
        this.cleanupBackgroundCleanupBackground8BrushRadius = null;
        this.cleanupBackgroundCleanupBackground8Path = null;
        this.cleanupBackgroundCleanupBackground9BrushPressure = null;
        this.cleanupBackgroundCleanupBackground9BrushRadius = null;
        this.cleanupBackgroundCleanupBackground9Path = null;
        this.cleanupForegroundCleanupForeground10BrushPressure = null;
        this.cleanupForegroundCleanupForeground10BrushRadius = null;
        this.cleanupForegroundCleanupForeground10Path = null;
        this.cleanupForegroundCleanupForeground1BrushPressure = null;
        this.cleanupForegroundCleanupForeground1BrushRadius = null;
        this.cleanupForegroundCleanupForeground1Path = null;
        this.cleanupForegroundCleanupForeground2BrushPressure = null;
        this.cleanupForegroundCleanupForeground2BrushRadius = null;
        this.cleanupForegroundCleanupForeground2Path = null;
        this.cleanupForegroundCleanupForeground3BrushPressure = null;
        this.cleanupForegroundCleanupForeground3BrushRadius = null;
        this.cleanupForegroundCleanupForeground3Path = null;
        this.cleanupForegroundCleanupForeground4BrushPressure = null;
        this.cleanupForegroundCleanupForeground4BrushRadius = null;
        this.cleanupForegroundCleanupForeground4Path = null;
        this.cleanupForegroundCleanupForeground5BrushPressure = null;
        this.cleanupForegroundCleanupForeground5BrushRadius = null;
        this.cleanupForegroundCleanupForeground5Path = null;
        this.cleanupForegroundCleanupForeground6BrushPressure = null;
        this.cleanupForegroundCleanupForeground6BrushRadius = null;
        this.cleanupForegroundCleanupForeground6Path = null;
        this.cleanupForegroundCleanupForeground7BrushPressure = null;
        this.cleanupForegroundCleanupForeground7BrushRadius = null;
        this.cleanupForegroundCleanupForeground7Path = null;
        this.cleanupForegroundCleanupForeground8BrushPressure = null;
        this.cleanupForegroundCleanupForeground8BrushRadius = null;
        this.cleanupForegroundCleanupForeground8Path = null;
        this.cleanupForegroundCleanupForeground9BrushPressure = null;
        this.cleanupForegroundCleanupForeground9BrushRadius = null;
        this.cleanupForegroundCleanupForeground9Path = null;
        this.edgeFeather = null;
        this.edgeThin = null;
        this.edgeThreshold = null;
        this.foreground = foreground;
        this.invertExtraction = null;
        this.singleMaskHighlightRadius = null;
    }

    /**
     * Creates options for `CreateInnerOuterKeyOptions` with positional values.
     */
    public CreateInnerOuterKeyOptions(Long foreground, Long additionalForegroundForeground1, Long additionalForegroundForeground2, Long additionalForegroundForeground3, Long additionalForegroundForeground4, Long additionalForegroundForeground5, Long additionalForegroundForeground6, Long additionalForegroundForeground7, Long additionalForegroundForeground8, Long additionalForegroundForeground9, Long additionalForegroundForeground10, Long background, Long additionalBackgroundBackground1, Long additionalBackgroundBackground2, Long additionalBackgroundBackground3, Long additionalBackgroundBackground4, Long additionalBackgroundBackground5) {
        this.additionalBackgroundBackground1 = additionalBackgroundBackground1;
        this.additionalBackgroundBackground10 = null;
        this.additionalBackgroundBackground2 = additionalBackgroundBackground2;
        this.additionalBackgroundBackground3 = additionalBackgroundBackground3;
        this.additionalBackgroundBackground4 = additionalBackgroundBackground4;
        this.additionalBackgroundBackground5 = additionalBackgroundBackground5;
        this.additionalBackgroundBackground6 = null;
        this.additionalBackgroundBackground7 = null;
        this.additionalBackgroundBackground8 = null;
        this.additionalBackgroundBackground9 = null;
        this.additionalForegroundForeground1 = additionalForegroundForeground1;
        this.additionalForegroundForeground10 = additionalForegroundForeground10;
        this.additionalForegroundForeground2 = additionalForegroundForeground2;
        this.additionalForegroundForeground3 = additionalForegroundForeground3;
        this.additionalForegroundForeground4 = additionalForegroundForeground4;
        this.additionalForegroundForeground5 = additionalForegroundForeground5;
        this.additionalForegroundForeground6 = additionalForegroundForeground6;
        this.additionalForegroundForeground7 = additionalForegroundForeground7;
        this.additionalForegroundForeground8 = additionalForegroundForeground8;
        this.additionalForegroundForeground9 = additionalForegroundForeground9;
        this.background = background;
        this.blendWithOriginal = null;
        this.cleanupBackgroundCleanupBackground10BrushPressure = null;
        this.cleanupBackgroundCleanupBackground10BrushRadius = null;
        this.cleanupBackgroundCleanupBackground10Path = null;
        this.cleanupBackgroundCleanupBackground1BrushPressure = null;
        this.cleanupBackgroundCleanupBackground1BrushRadius = null;
        this.cleanupBackgroundCleanupBackground1Path = null;
        this.cleanupBackgroundCleanupBackground2BrushPressure = null;
        this.cleanupBackgroundCleanupBackground2BrushRadius = null;
        this.cleanupBackgroundCleanupBackground2Path = null;
        this.cleanupBackgroundCleanupBackground3BrushPressure = null;
        this.cleanupBackgroundCleanupBackground3BrushRadius = null;
        this.cleanupBackgroundCleanupBackground3Path = null;
        this.cleanupBackgroundCleanupBackground4BrushPressure = null;
        this.cleanupBackgroundCleanupBackground4BrushRadius = null;
        this.cleanupBackgroundCleanupBackground4Path = null;
        this.cleanupBackgroundCleanupBackground5BrushPressure = null;
        this.cleanupBackgroundCleanupBackground5BrushRadius = null;
        this.cleanupBackgroundCleanupBackground5Path = null;
        this.cleanupBackgroundCleanupBackground6BrushPressure = null;
        this.cleanupBackgroundCleanupBackground6BrushRadius = null;
        this.cleanupBackgroundCleanupBackground6Path = null;
        this.cleanupBackgroundCleanupBackground7BrushPressure = null;
        this.cleanupBackgroundCleanupBackground7BrushRadius = null;
        this.cleanupBackgroundCleanupBackground7Path = null;
        this.cleanupBackgroundCleanupBackground8BrushPressure = null;
        this.cleanupBackgroundCleanupBackground8BrushRadius = null;
        this.cleanupBackgroundCleanupBackground8Path = null;
        this.cleanupBackgroundCleanupBackground9BrushPressure = null;
        this.cleanupBackgroundCleanupBackground9BrushRadius = null;
        this.cleanupBackgroundCleanupBackground9Path = null;
        this.cleanupForegroundCleanupForeground10BrushPressure = null;
        this.cleanupForegroundCleanupForeground10BrushRadius = null;
        this.cleanupForegroundCleanupForeground10Path = null;
        this.cleanupForegroundCleanupForeground1BrushPressure = null;
        this.cleanupForegroundCleanupForeground1BrushRadius = null;
        this.cleanupForegroundCleanupForeground1Path = null;
        this.cleanupForegroundCleanupForeground2BrushPressure = null;
        this.cleanupForegroundCleanupForeground2BrushRadius = null;
        this.cleanupForegroundCleanupForeground2Path = null;
        this.cleanupForegroundCleanupForeground3BrushPressure = null;
        this.cleanupForegroundCleanupForeground3BrushRadius = null;
        this.cleanupForegroundCleanupForeground3Path = null;
        this.cleanupForegroundCleanupForeground4BrushPressure = null;
        this.cleanupForegroundCleanupForeground4BrushRadius = null;
        this.cleanupForegroundCleanupForeground4Path = null;
        this.cleanupForegroundCleanupForeground5BrushPressure = null;
        this.cleanupForegroundCleanupForeground5BrushRadius = null;
        this.cleanupForegroundCleanupForeground5Path = null;
        this.cleanupForegroundCleanupForeground6BrushPressure = null;
        this.cleanupForegroundCleanupForeground6BrushRadius = null;
        this.cleanupForegroundCleanupForeground6Path = null;
        this.cleanupForegroundCleanupForeground7BrushPressure = null;
        this.cleanupForegroundCleanupForeground7BrushRadius = null;
        this.cleanupForegroundCleanupForeground7Path = null;
        this.cleanupForegroundCleanupForeground8BrushPressure = null;
        this.cleanupForegroundCleanupForeground8BrushRadius = null;
        this.cleanupForegroundCleanupForeground8Path = null;
        this.cleanupForegroundCleanupForeground9BrushPressure = null;
        this.cleanupForegroundCleanupForeground9BrushRadius = null;
        this.cleanupForegroundCleanupForeground9Path = null;
        this.edgeFeather = null;
        this.edgeThin = null;
        this.edgeThreshold = null;
        this.foreground = foreground;
        this.invertExtraction = null;
        this.singleMaskHighlightRadius = null;
    }

    /**
     * Creates options for `CreateInnerOuterKeyOptions` with positional values.
     */
    public CreateInnerOuterKeyOptions(Long foreground, Long additionalForegroundForeground1, Long additionalForegroundForeground2, Long additionalForegroundForeground3, Long additionalForegroundForeground4, Long additionalForegroundForeground5, Long additionalForegroundForeground6, Long additionalForegroundForeground7, Long additionalForegroundForeground8, Long additionalForegroundForeground9, Long additionalForegroundForeground10, Long background, Long additionalBackgroundBackground1, Long additionalBackgroundBackground2, Long additionalBackgroundBackground3, Long additionalBackgroundBackground4, Long additionalBackgroundBackground5, Long additionalBackgroundBackground6) {
        this.additionalBackgroundBackground1 = additionalBackgroundBackground1;
        this.additionalBackgroundBackground10 = null;
        this.additionalBackgroundBackground2 = additionalBackgroundBackground2;
        this.additionalBackgroundBackground3 = additionalBackgroundBackground3;
        this.additionalBackgroundBackground4 = additionalBackgroundBackground4;
        this.additionalBackgroundBackground5 = additionalBackgroundBackground5;
        this.additionalBackgroundBackground6 = additionalBackgroundBackground6;
        this.additionalBackgroundBackground7 = null;
        this.additionalBackgroundBackground8 = null;
        this.additionalBackgroundBackground9 = null;
        this.additionalForegroundForeground1 = additionalForegroundForeground1;
        this.additionalForegroundForeground10 = additionalForegroundForeground10;
        this.additionalForegroundForeground2 = additionalForegroundForeground2;
        this.additionalForegroundForeground3 = additionalForegroundForeground3;
        this.additionalForegroundForeground4 = additionalForegroundForeground4;
        this.additionalForegroundForeground5 = additionalForegroundForeground5;
        this.additionalForegroundForeground6 = additionalForegroundForeground6;
        this.additionalForegroundForeground7 = additionalForegroundForeground7;
        this.additionalForegroundForeground8 = additionalForegroundForeground8;
        this.additionalForegroundForeground9 = additionalForegroundForeground9;
        this.background = background;
        this.blendWithOriginal = null;
        this.cleanupBackgroundCleanupBackground10BrushPressure = null;
        this.cleanupBackgroundCleanupBackground10BrushRadius = null;
        this.cleanupBackgroundCleanupBackground10Path = null;
        this.cleanupBackgroundCleanupBackground1BrushPressure = null;
        this.cleanupBackgroundCleanupBackground1BrushRadius = null;
        this.cleanupBackgroundCleanupBackground1Path = null;
        this.cleanupBackgroundCleanupBackground2BrushPressure = null;
        this.cleanupBackgroundCleanupBackground2BrushRadius = null;
        this.cleanupBackgroundCleanupBackground2Path = null;
        this.cleanupBackgroundCleanupBackground3BrushPressure = null;
        this.cleanupBackgroundCleanupBackground3BrushRadius = null;
        this.cleanupBackgroundCleanupBackground3Path = null;
        this.cleanupBackgroundCleanupBackground4BrushPressure = null;
        this.cleanupBackgroundCleanupBackground4BrushRadius = null;
        this.cleanupBackgroundCleanupBackground4Path = null;
        this.cleanupBackgroundCleanupBackground5BrushPressure = null;
        this.cleanupBackgroundCleanupBackground5BrushRadius = null;
        this.cleanupBackgroundCleanupBackground5Path = null;
        this.cleanupBackgroundCleanupBackground6BrushPressure = null;
        this.cleanupBackgroundCleanupBackground6BrushRadius = null;
        this.cleanupBackgroundCleanupBackground6Path = null;
        this.cleanupBackgroundCleanupBackground7BrushPressure = null;
        this.cleanupBackgroundCleanupBackground7BrushRadius = null;
        this.cleanupBackgroundCleanupBackground7Path = null;
        this.cleanupBackgroundCleanupBackground8BrushPressure = null;
        this.cleanupBackgroundCleanupBackground8BrushRadius = null;
        this.cleanupBackgroundCleanupBackground8Path = null;
        this.cleanupBackgroundCleanupBackground9BrushPressure = null;
        this.cleanupBackgroundCleanupBackground9BrushRadius = null;
        this.cleanupBackgroundCleanupBackground9Path = null;
        this.cleanupForegroundCleanupForeground10BrushPressure = null;
        this.cleanupForegroundCleanupForeground10BrushRadius = null;
        this.cleanupForegroundCleanupForeground10Path = null;
        this.cleanupForegroundCleanupForeground1BrushPressure = null;
        this.cleanupForegroundCleanupForeground1BrushRadius = null;
        this.cleanupForegroundCleanupForeground1Path = null;
        this.cleanupForegroundCleanupForeground2BrushPressure = null;
        this.cleanupForegroundCleanupForeground2BrushRadius = null;
        this.cleanupForegroundCleanupForeground2Path = null;
        this.cleanupForegroundCleanupForeground3BrushPressure = null;
        this.cleanupForegroundCleanupForeground3BrushRadius = null;
        this.cleanupForegroundCleanupForeground3Path = null;
        this.cleanupForegroundCleanupForeground4BrushPressure = null;
        this.cleanupForegroundCleanupForeground4BrushRadius = null;
        this.cleanupForegroundCleanupForeground4Path = null;
        this.cleanupForegroundCleanupForeground5BrushPressure = null;
        this.cleanupForegroundCleanupForeground5BrushRadius = null;
        this.cleanupForegroundCleanupForeground5Path = null;
        this.cleanupForegroundCleanupForeground6BrushPressure = null;
        this.cleanupForegroundCleanupForeground6BrushRadius = null;
        this.cleanupForegroundCleanupForeground6Path = null;
        this.cleanupForegroundCleanupForeground7BrushPressure = null;
        this.cleanupForegroundCleanupForeground7BrushRadius = null;
        this.cleanupForegroundCleanupForeground7Path = null;
        this.cleanupForegroundCleanupForeground8BrushPressure = null;
        this.cleanupForegroundCleanupForeground8BrushRadius = null;
        this.cleanupForegroundCleanupForeground8Path = null;
        this.cleanupForegroundCleanupForeground9BrushPressure = null;
        this.cleanupForegroundCleanupForeground9BrushRadius = null;
        this.cleanupForegroundCleanupForeground9Path = null;
        this.edgeFeather = null;
        this.edgeThin = null;
        this.edgeThreshold = null;
        this.foreground = foreground;
        this.invertExtraction = null;
        this.singleMaskHighlightRadius = null;
    }

    /**
     * Creates options for `CreateInnerOuterKeyOptions` with positional values.
     */
    public CreateInnerOuterKeyOptions(Long foreground, Long additionalForegroundForeground1, Long additionalForegroundForeground2, Long additionalForegroundForeground3, Long additionalForegroundForeground4, Long additionalForegroundForeground5, Long additionalForegroundForeground6, Long additionalForegroundForeground7, Long additionalForegroundForeground8, Long additionalForegroundForeground9, Long additionalForegroundForeground10, Long background, Long additionalBackgroundBackground1, Long additionalBackgroundBackground2, Long additionalBackgroundBackground3, Long additionalBackgroundBackground4, Long additionalBackgroundBackground5, Long additionalBackgroundBackground6, Long additionalBackgroundBackground7) {
        this.additionalBackgroundBackground1 = additionalBackgroundBackground1;
        this.additionalBackgroundBackground10 = null;
        this.additionalBackgroundBackground2 = additionalBackgroundBackground2;
        this.additionalBackgroundBackground3 = additionalBackgroundBackground3;
        this.additionalBackgroundBackground4 = additionalBackgroundBackground4;
        this.additionalBackgroundBackground5 = additionalBackgroundBackground5;
        this.additionalBackgroundBackground6 = additionalBackgroundBackground6;
        this.additionalBackgroundBackground7 = additionalBackgroundBackground7;
        this.additionalBackgroundBackground8 = null;
        this.additionalBackgroundBackground9 = null;
        this.additionalForegroundForeground1 = additionalForegroundForeground1;
        this.additionalForegroundForeground10 = additionalForegroundForeground10;
        this.additionalForegroundForeground2 = additionalForegroundForeground2;
        this.additionalForegroundForeground3 = additionalForegroundForeground3;
        this.additionalForegroundForeground4 = additionalForegroundForeground4;
        this.additionalForegroundForeground5 = additionalForegroundForeground5;
        this.additionalForegroundForeground6 = additionalForegroundForeground6;
        this.additionalForegroundForeground7 = additionalForegroundForeground7;
        this.additionalForegroundForeground8 = additionalForegroundForeground8;
        this.additionalForegroundForeground9 = additionalForegroundForeground9;
        this.background = background;
        this.blendWithOriginal = null;
        this.cleanupBackgroundCleanupBackground10BrushPressure = null;
        this.cleanupBackgroundCleanupBackground10BrushRadius = null;
        this.cleanupBackgroundCleanupBackground10Path = null;
        this.cleanupBackgroundCleanupBackground1BrushPressure = null;
        this.cleanupBackgroundCleanupBackground1BrushRadius = null;
        this.cleanupBackgroundCleanupBackground1Path = null;
        this.cleanupBackgroundCleanupBackground2BrushPressure = null;
        this.cleanupBackgroundCleanupBackground2BrushRadius = null;
        this.cleanupBackgroundCleanupBackground2Path = null;
        this.cleanupBackgroundCleanupBackground3BrushPressure = null;
        this.cleanupBackgroundCleanupBackground3BrushRadius = null;
        this.cleanupBackgroundCleanupBackground3Path = null;
        this.cleanupBackgroundCleanupBackground4BrushPressure = null;
        this.cleanupBackgroundCleanupBackground4BrushRadius = null;
        this.cleanupBackgroundCleanupBackground4Path = null;
        this.cleanupBackgroundCleanupBackground5BrushPressure = null;
        this.cleanupBackgroundCleanupBackground5BrushRadius = null;
        this.cleanupBackgroundCleanupBackground5Path = null;
        this.cleanupBackgroundCleanupBackground6BrushPressure = null;
        this.cleanupBackgroundCleanupBackground6BrushRadius = null;
        this.cleanupBackgroundCleanupBackground6Path = null;
        this.cleanupBackgroundCleanupBackground7BrushPressure = null;
        this.cleanupBackgroundCleanupBackground7BrushRadius = null;
        this.cleanupBackgroundCleanupBackground7Path = null;
        this.cleanupBackgroundCleanupBackground8BrushPressure = null;
        this.cleanupBackgroundCleanupBackground8BrushRadius = null;
        this.cleanupBackgroundCleanupBackground8Path = null;
        this.cleanupBackgroundCleanupBackground9BrushPressure = null;
        this.cleanupBackgroundCleanupBackground9BrushRadius = null;
        this.cleanupBackgroundCleanupBackground9Path = null;
        this.cleanupForegroundCleanupForeground10BrushPressure = null;
        this.cleanupForegroundCleanupForeground10BrushRadius = null;
        this.cleanupForegroundCleanupForeground10Path = null;
        this.cleanupForegroundCleanupForeground1BrushPressure = null;
        this.cleanupForegroundCleanupForeground1BrushRadius = null;
        this.cleanupForegroundCleanupForeground1Path = null;
        this.cleanupForegroundCleanupForeground2BrushPressure = null;
        this.cleanupForegroundCleanupForeground2BrushRadius = null;
        this.cleanupForegroundCleanupForeground2Path = null;
        this.cleanupForegroundCleanupForeground3BrushPressure = null;
        this.cleanupForegroundCleanupForeground3BrushRadius = null;
        this.cleanupForegroundCleanupForeground3Path = null;
        this.cleanupForegroundCleanupForeground4BrushPressure = null;
        this.cleanupForegroundCleanupForeground4BrushRadius = null;
        this.cleanupForegroundCleanupForeground4Path = null;
        this.cleanupForegroundCleanupForeground5BrushPressure = null;
        this.cleanupForegroundCleanupForeground5BrushRadius = null;
        this.cleanupForegroundCleanupForeground5Path = null;
        this.cleanupForegroundCleanupForeground6BrushPressure = null;
        this.cleanupForegroundCleanupForeground6BrushRadius = null;
        this.cleanupForegroundCleanupForeground6Path = null;
        this.cleanupForegroundCleanupForeground7BrushPressure = null;
        this.cleanupForegroundCleanupForeground7BrushRadius = null;
        this.cleanupForegroundCleanupForeground7Path = null;
        this.cleanupForegroundCleanupForeground8BrushPressure = null;
        this.cleanupForegroundCleanupForeground8BrushRadius = null;
        this.cleanupForegroundCleanupForeground8Path = null;
        this.cleanupForegroundCleanupForeground9BrushPressure = null;
        this.cleanupForegroundCleanupForeground9BrushRadius = null;
        this.cleanupForegroundCleanupForeground9Path = null;
        this.edgeFeather = null;
        this.edgeThin = null;
        this.edgeThreshold = null;
        this.foreground = foreground;
        this.invertExtraction = null;
        this.singleMaskHighlightRadius = null;
    }

    /**
     * Creates options for `CreateInnerOuterKeyOptions` with positional values.
     */
    public CreateInnerOuterKeyOptions(Long foreground, Long additionalForegroundForeground1, Long additionalForegroundForeground2, Long additionalForegroundForeground3, Long additionalForegroundForeground4, Long additionalForegroundForeground5, Long additionalForegroundForeground6, Long additionalForegroundForeground7, Long additionalForegroundForeground8, Long additionalForegroundForeground9, Long additionalForegroundForeground10, Long background, Long additionalBackgroundBackground1, Long additionalBackgroundBackground2, Long additionalBackgroundBackground3, Long additionalBackgroundBackground4, Long additionalBackgroundBackground5, Long additionalBackgroundBackground6, Long additionalBackgroundBackground7, Long additionalBackgroundBackground8) {
        this.additionalBackgroundBackground1 = additionalBackgroundBackground1;
        this.additionalBackgroundBackground10 = null;
        this.additionalBackgroundBackground2 = additionalBackgroundBackground2;
        this.additionalBackgroundBackground3 = additionalBackgroundBackground3;
        this.additionalBackgroundBackground4 = additionalBackgroundBackground4;
        this.additionalBackgroundBackground5 = additionalBackgroundBackground5;
        this.additionalBackgroundBackground6 = additionalBackgroundBackground6;
        this.additionalBackgroundBackground7 = additionalBackgroundBackground7;
        this.additionalBackgroundBackground8 = additionalBackgroundBackground8;
        this.additionalBackgroundBackground9 = null;
        this.additionalForegroundForeground1 = additionalForegroundForeground1;
        this.additionalForegroundForeground10 = additionalForegroundForeground10;
        this.additionalForegroundForeground2 = additionalForegroundForeground2;
        this.additionalForegroundForeground3 = additionalForegroundForeground3;
        this.additionalForegroundForeground4 = additionalForegroundForeground4;
        this.additionalForegroundForeground5 = additionalForegroundForeground5;
        this.additionalForegroundForeground6 = additionalForegroundForeground6;
        this.additionalForegroundForeground7 = additionalForegroundForeground7;
        this.additionalForegroundForeground8 = additionalForegroundForeground8;
        this.additionalForegroundForeground9 = additionalForegroundForeground9;
        this.background = background;
        this.blendWithOriginal = null;
        this.cleanupBackgroundCleanupBackground10BrushPressure = null;
        this.cleanupBackgroundCleanupBackground10BrushRadius = null;
        this.cleanupBackgroundCleanupBackground10Path = null;
        this.cleanupBackgroundCleanupBackground1BrushPressure = null;
        this.cleanupBackgroundCleanupBackground1BrushRadius = null;
        this.cleanupBackgroundCleanupBackground1Path = null;
        this.cleanupBackgroundCleanupBackground2BrushPressure = null;
        this.cleanupBackgroundCleanupBackground2BrushRadius = null;
        this.cleanupBackgroundCleanupBackground2Path = null;
        this.cleanupBackgroundCleanupBackground3BrushPressure = null;
        this.cleanupBackgroundCleanupBackground3BrushRadius = null;
        this.cleanupBackgroundCleanupBackground3Path = null;
        this.cleanupBackgroundCleanupBackground4BrushPressure = null;
        this.cleanupBackgroundCleanupBackground4BrushRadius = null;
        this.cleanupBackgroundCleanupBackground4Path = null;
        this.cleanupBackgroundCleanupBackground5BrushPressure = null;
        this.cleanupBackgroundCleanupBackground5BrushRadius = null;
        this.cleanupBackgroundCleanupBackground5Path = null;
        this.cleanupBackgroundCleanupBackground6BrushPressure = null;
        this.cleanupBackgroundCleanupBackground6BrushRadius = null;
        this.cleanupBackgroundCleanupBackground6Path = null;
        this.cleanupBackgroundCleanupBackground7BrushPressure = null;
        this.cleanupBackgroundCleanupBackground7BrushRadius = null;
        this.cleanupBackgroundCleanupBackground7Path = null;
        this.cleanupBackgroundCleanupBackground8BrushPressure = null;
        this.cleanupBackgroundCleanupBackground8BrushRadius = null;
        this.cleanupBackgroundCleanupBackground8Path = null;
        this.cleanupBackgroundCleanupBackground9BrushPressure = null;
        this.cleanupBackgroundCleanupBackground9BrushRadius = null;
        this.cleanupBackgroundCleanupBackground9Path = null;
        this.cleanupForegroundCleanupForeground10BrushPressure = null;
        this.cleanupForegroundCleanupForeground10BrushRadius = null;
        this.cleanupForegroundCleanupForeground10Path = null;
        this.cleanupForegroundCleanupForeground1BrushPressure = null;
        this.cleanupForegroundCleanupForeground1BrushRadius = null;
        this.cleanupForegroundCleanupForeground1Path = null;
        this.cleanupForegroundCleanupForeground2BrushPressure = null;
        this.cleanupForegroundCleanupForeground2BrushRadius = null;
        this.cleanupForegroundCleanupForeground2Path = null;
        this.cleanupForegroundCleanupForeground3BrushPressure = null;
        this.cleanupForegroundCleanupForeground3BrushRadius = null;
        this.cleanupForegroundCleanupForeground3Path = null;
        this.cleanupForegroundCleanupForeground4BrushPressure = null;
        this.cleanupForegroundCleanupForeground4BrushRadius = null;
        this.cleanupForegroundCleanupForeground4Path = null;
        this.cleanupForegroundCleanupForeground5BrushPressure = null;
        this.cleanupForegroundCleanupForeground5BrushRadius = null;
        this.cleanupForegroundCleanupForeground5Path = null;
        this.cleanupForegroundCleanupForeground6BrushPressure = null;
        this.cleanupForegroundCleanupForeground6BrushRadius = null;
        this.cleanupForegroundCleanupForeground6Path = null;
        this.cleanupForegroundCleanupForeground7BrushPressure = null;
        this.cleanupForegroundCleanupForeground7BrushRadius = null;
        this.cleanupForegroundCleanupForeground7Path = null;
        this.cleanupForegroundCleanupForeground8BrushPressure = null;
        this.cleanupForegroundCleanupForeground8BrushRadius = null;
        this.cleanupForegroundCleanupForeground8Path = null;
        this.cleanupForegroundCleanupForeground9BrushPressure = null;
        this.cleanupForegroundCleanupForeground9BrushRadius = null;
        this.cleanupForegroundCleanupForeground9Path = null;
        this.edgeFeather = null;
        this.edgeThin = null;
        this.edgeThreshold = null;
        this.foreground = foreground;
        this.invertExtraction = null;
        this.singleMaskHighlightRadius = null;
    }

    /**
     * Creates options for `CreateInnerOuterKeyOptions` with positional values.
     */
    public CreateInnerOuterKeyOptions(Long foreground, Long additionalForegroundForeground1, Long additionalForegroundForeground2, Long additionalForegroundForeground3, Long additionalForegroundForeground4, Long additionalForegroundForeground5, Long additionalForegroundForeground6, Long additionalForegroundForeground7, Long additionalForegroundForeground8, Long additionalForegroundForeground9, Long additionalForegroundForeground10, Long background, Long additionalBackgroundBackground1, Long additionalBackgroundBackground2, Long additionalBackgroundBackground3, Long additionalBackgroundBackground4, Long additionalBackgroundBackground5, Long additionalBackgroundBackground6, Long additionalBackgroundBackground7, Long additionalBackgroundBackground8, Long additionalBackgroundBackground9) {
        this.additionalBackgroundBackground1 = additionalBackgroundBackground1;
        this.additionalBackgroundBackground10 = null;
        this.additionalBackgroundBackground2 = additionalBackgroundBackground2;
        this.additionalBackgroundBackground3 = additionalBackgroundBackground3;
        this.additionalBackgroundBackground4 = additionalBackgroundBackground4;
        this.additionalBackgroundBackground5 = additionalBackgroundBackground5;
        this.additionalBackgroundBackground6 = additionalBackgroundBackground6;
        this.additionalBackgroundBackground7 = additionalBackgroundBackground7;
        this.additionalBackgroundBackground8 = additionalBackgroundBackground8;
        this.additionalBackgroundBackground9 = additionalBackgroundBackground9;
        this.additionalForegroundForeground1 = additionalForegroundForeground1;
        this.additionalForegroundForeground10 = additionalForegroundForeground10;
        this.additionalForegroundForeground2 = additionalForegroundForeground2;
        this.additionalForegroundForeground3 = additionalForegroundForeground3;
        this.additionalForegroundForeground4 = additionalForegroundForeground4;
        this.additionalForegroundForeground5 = additionalForegroundForeground5;
        this.additionalForegroundForeground6 = additionalForegroundForeground6;
        this.additionalForegroundForeground7 = additionalForegroundForeground7;
        this.additionalForegroundForeground8 = additionalForegroundForeground8;
        this.additionalForegroundForeground9 = additionalForegroundForeground9;
        this.background = background;
        this.blendWithOriginal = null;
        this.cleanupBackgroundCleanupBackground10BrushPressure = null;
        this.cleanupBackgroundCleanupBackground10BrushRadius = null;
        this.cleanupBackgroundCleanupBackground10Path = null;
        this.cleanupBackgroundCleanupBackground1BrushPressure = null;
        this.cleanupBackgroundCleanupBackground1BrushRadius = null;
        this.cleanupBackgroundCleanupBackground1Path = null;
        this.cleanupBackgroundCleanupBackground2BrushPressure = null;
        this.cleanupBackgroundCleanupBackground2BrushRadius = null;
        this.cleanupBackgroundCleanupBackground2Path = null;
        this.cleanupBackgroundCleanupBackground3BrushPressure = null;
        this.cleanupBackgroundCleanupBackground3BrushRadius = null;
        this.cleanupBackgroundCleanupBackground3Path = null;
        this.cleanupBackgroundCleanupBackground4BrushPressure = null;
        this.cleanupBackgroundCleanupBackground4BrushRadius = null;
        this.cleanupBackgroundCleanupBackground4Path = null;
        this.cleanupBackgroundCleanupBackground5BrushPressure = null;
        this.cleanupBackgroundCleanupBackground5BrushRadius = null;
        this.cleanupBackgroundCleanupBackground5Path = null;
        this.cleanupBackgroundCleanupBackground6BrushPressure = null;
        this.cleanupBackgroundCleanupBackground6BrushRadius = null;
        this.cleanupBackgroundCleanupBackground6Path = null;
        this.cleanupBackgroundCleanupBackground7BrushPressure = null;
        this.cleanupBackgroundCleanupBackground7BrushRadius = null;
        this.cleanupBackgroundCleanupBackground7Path = null;
        this.cleanupBackgroundCleanupBackground8BrushPressure = null;
        this.cleanupBackgroundCleanupBackground8BrushRadius = null;
        this.cleanupBackgroundCleanupBackground8Path = null;
        this.cleanupBackgroundCleanupBackground9BrushPressure = null;
        this.cleanupBackgroundCleanupBackground9BrushRadius = null;
        this.cleanupBackgroundCleanupBackground9Path = null;
        this.cleanupForegroundCleanupForeground10BrushPressure = null;
        this.cleanupForegroundCleanupForeground10BrushRadius = null;
        this.cleanupForegroundCleanupForeground10Path = null;
        this.cleanupForegroundCleanupForeground1BrushPressure = null;
        this.cleanupForegroundCleanupForeground1BrushRadius = null;
        this.cleanupForegroundCleanupForeground1Path = null;
        this.cleanupForegroundCleanupForeground2BrushPressure = null;
        this.cleanupForegroundCleanupForeground2BrushRadius = null;
        this.cleanupForegroundCleanupForeground2Path = null;
        this.cleanupForegroundCleanupForeground3BrushPressure = null;
        this.cleanupForegroundCleanupForeground3BrushRadius = null;
        this.cleanupForegroundCleanupForeground3Path = null;
        this.cleanupForegroundCleanupForeground4BrushPressure = null;
        this.cleanupForegroundCleanupForeground4BrushRadius = null;
        this.cleanupForegroundCleanupForeground4Path = null;
        this.cleanupForegroundCleanupForeground5BrushPressure = null;
        this.cleanupForegroundCleanupForeground5BrushRadius = null;
        this.cleanupForegroundCleanupForeground5Path = null;
        this.cleanupForegroundCleanupForeground6BrushPressure = null;
        this.cleanupForegroundCleanupForeground6BrushRadius = null;
        this.cleanupForegroundCleanupForeground6Path = null;
        this.cleanupForegroundCleanupForeground7BrushPressure = null;
        this.cleanupForegroundCleanupForeground7BrushRadius = null;
        this.cleanupForegroundCleanupForeground7Path = null;
        this.cleanupForegroundCleanupForeground8BrushPressure = null;
        this.cleanupForegroundCleanupForeground8BrushRadius = null;
        this.cleanupForegroundCleanupForeground8Path = null;
        this.cleanupForegroundCleanupForeground9BrushPressure = null;
        this.cleanupForegroundCleanupForeground9BrushRadius = null;
        this.cleanupForegroundCleanupForeground9Path = null;
        this.edgeFeather = null;
        this.edgeThin = null;
        this.edgeThreshold = null;
        this.foreground = foreground;
        this.invertExtraction = null;
        this.singleMaskHighlightRadius = null;
    }

    /**
     * Creates options for `CreateInnerOuterKeyOptions` with positional values.
     */
    public CreateInnerOuterKeyOptions(Long foreground, Long additionalForegroundForeground1, Long additionalForegroundForeground2, Long additionalForegroundForeground3, Long additionalForegroundForeground4, Long additionalForegroundForeground5, Long additionalForegroundForeground6, Long additionalForegroundForeground7, Long additionalForegroundForeground8, Long additionalForegroundForeground9, Long additionalForegroundForeground10, Long background, Long additionalBackgroundBackground1, Long additionalBackgroundBackground2, Long additionalBackgroundBackground3, Long additionalBackgroundBackground4, Long additionalBackgroundBackground5, Long additionalBackgroundBackground6, Long additionalBackgroundBackground7, Long additionalBackgroundBackground8, Long additionalBackgroundBackground9, Long additionalBackgroundBackground10) {
        this.additionalBackgroundBackground1 = additionalBackgroundBackground1;
        this.additionalBackgroundBackground10 = additionalBackgroundBackground10;
        this.additionalBackgroundBackground2 = additionalBackgroundBackground2;
        this.additionalBackgroundBackground3 = additionalBackgroundBackground3;
        this.additionalBackgroundBackground4 = additionalBackgroundBackground4;
        this.additionalBackgroundBackground5 = additionalBackgroundBackground5;
        this.additionalBackgroundBackground6 = additionalBackgroundBackground6;
        this.additionalBackgroundBackground7 = additionalBackgroundBackground7;
        this.additionalBackgroundBackground8 = additionalBackgroundBackground8;
        this.additionalBackgroundBackground9 = additionalBackgroundBackground9;
        this.additionalForegroundForeground1 = additionalForegroundForeground1;
        this.additionalForegroundForeground10 = additionalForegroundForeground10;
        this.additionalForegroundForeground2 = additionalForegroundForeground2;
        this.additionalForegroundForeground3 = additionalForegroundForeground3;
        this.additionalForegroundForeground4 = additionalForegroundForeground4;
        this.additionalForegroundForeground5 = additionalForegroundForeground5;
        this.additionalForegroundForeground6 = additionalForegroundForeground6;
        this.additionalForegroundForeground7 = additionalForegroundForeground7;
        this.additionalForegroundForeground8 = additionalForegroundForeground8;
        this.additionalForegroundForeground9 = additionalForegroundForeground9;
        this.background = background;
        this.blendWithOriginal = null;
        this.cleanupBackgroundCleanupBackground10BrushPressure = null;
        this.cleanupBackgroundCleanupBackground10BrushRadius = null;
        this.cleanupBackgroundCleanupBackground10Path = null;
        this.cleanupBackgroundCleanupBackground1BrushPressure = null;
        this.cleanupBackgroundCleanupBackground1BrushRadius = null;
        this.cleanupBackgroundCleanupBackground1Path = null;
        this.cleanupBackgroundCleanupBackground2BrushPressure = null;
        this.cleanupBackgroundCleanupBackground2BrushRadius = null;
        this.cleanupBackgroundCleanupBackground2Path = null;
        this.cleanupBackgroundCleanupBackground3BrushPressure = null;
        this.cleanupBackgroundCleanupBackground3BrushRadius = null;
        this.cleanupBackgroundCleanupBackground3Path = null;
        this.cleanupBackgroundCleanupBackground4BrushPressure = null;
        this.cleanupBackgroundCleanupBackground4BrushRadius = null;
        this.cleanupBackgroundCleanupBackground4Path = null;
        this.cleanupBackgroundCleanupBackground5BrushPressure = null;
        this.cleanupBackgroundCleanupBackground5BrushRadius = null;
        this.cleanupBackgroundCleanupBackground5Path = null;
        this.cleanupBackgroundCleanupBackground6BrushPressure = null;
        this.cleanupBackgroundCleanupBackground6BrushRadius = null;
        this.cleanupBackgroundCleanupBackground6Path = null;
        this.cleanupBackgroundCleanupBackground7BrushPressure = null;
        this.cleanupBackgroundCleanupBackground7BrushRadius = null;
        this.cleanupBackgroundCleanupBackground7Path = null;
        this.cleanupBackgroundCleanupBackground8BrushPressure = null;
        this.cleanupBackgroundCleanupBackground8BrushRadius = null;
        this.cleanupBackgroundCleanupBackground8Path = null;
        this.cleanupBackgroundCleanupBackground9BrushPressure = null;
        this.cleanupBackgroundCleanupBackground9BrushRadius = null;
        this.cleanupBackgroundCleanupBackground9Path = null;
        this.cleanupForegroundCleanupForeground10BrushPressure = null;
        this.cleanupForegroundCleanupForeground10BrushRadius = null;
        this.cleanupForegroundCleanupForeground10Path = null;
        this.cleanupForegroundCleanupForeground1BrushPressure = null;
        this.cleanupForegroundCleanupForeground1BrushRadius = null;
        this.cleanupForegroundCleanupForeground1Path = null;
        this.cleanupForegroundCleanupForeground2BrushPressure = null;
        this.cleanupForegroundCleanupForeground2BrushRadius = null;
        this.cleanupForegroundCleanupForeground2Path = null;
        this.cleanupForegroundCleanupForeground3BrushPressure = null;
        this.cleanupForegroundCleanupForeground3BrushRadius = null;
        this.cleanupForegroundCleanupForeground3Path = null;
        this.cleanupForegroundCleanupForeground4BrushPressure = null;
        this.cleanupForegroundCleanupForeground4BrushRadius = null;
        this.cleanupForegroundCleanupForeground4Path = null;
        this.cleanupForegroundCleanupForeground5BrushPressure = null;
        this.cleanupForegroundCleanupForeground5BrushRadius = null;
        this.cleanupForegroundCleanupForeground5Path = null;
        this.cleanupForegroundCleanupForeground6BrushPressure = null;
        this.cleanupForegroundCleanupForeground6BrushRadius = null;
        this.cleanupForegroundCleanupForeground6Path = null;
        this.cleanupForegroundCleanupForeground7BrushPressure = null;
        this.cleanupForegroundCleanupForeground7BrushRadius = null;
        this.cleanupForegroundCleanupForeground7Path = null;
        this.cleanupForegroundCleanupForeground8BrushPressure = null;
        this.cleanupForegroundCleanupForeground8BrushRadius = null;
        this.cleanupForegroundCleanupForeground8Path = null;
        this.cleanupForegroundCleanupForeground9BrushPressure = null;
        this.cleanupForegroundCleanupForeground9BrushRadius = null;
        this.cleanupForegroundCleanupForeground9Path = null;
        this.edgeFeather = null;
        this.edgeThin = null;
        this.edgeThreshold = null;
        this.foreground = foreground;
        this.invertExtraction = null;
        this.singleMaskHighlightRadius = null;
    }

    /**
     * Creates options for `CreateInnerOuterKeyOptions` with positional values.
     */
    public CreateInnerOuterKeyOptions(Long foreground, Long additionalForegroundForeground1, Long additionalForegroundForeground2, Long additionalForegroundForeground3, Long additionalForegroundForeground4, Long additionalForegroundForeground5, Long additionalForegroundForeground6, Long additionalForegroundForeground7, Long additionalForegroundForeground8, Long additionalForegroundForeground9, Long additionalForegroundForeground10, Long background, Long additionalBackgroundBackground1, Long additionalBackgroundBackground2, Long additionalBackgroundBackground3, Long additionalBackgroundBackground4, Long additionalBackgroundBackground5, Long additionalBackgroundBackground6, Long additionalBackgroundBackground7, Long additionalBackgroundBackground8, Long additionalBackgroundBackground9, Long additionalBackgroundBackground10, Long cleanupForegroundCleanupForeground1Path) {
        this.additionalBackgroundBackground1 = additionalBackgroundBackground1;
        this.additionalBackgroundBackground10 = additionalBackgroundBackground10;
        this.additionalBackgroundBackground2 = additionalBackgroundBackground2;
        this.additionalBackgroundBackground3 = additionalBackgroundBackground3;
        this.additionalBackgroundBackground4 = additionalBackgroundBackground4;
        this.additionalBackgroundBackground5 = additionalBackgroundBackground5;
        this.additionalBackgroundBackground6 = additionalBackgroundBackground6;
        this.additionalBackgroundBackground7 = additionalBackgroundBackground7;
        this.additionalBackgroundBackground8 = additionalBackgroundBackground8;
        this.additionalBackgroundBackground9 = additionalBackgroundBackground9;
        this.additionalForegroundForeground1 = additionalForegroundForeground1;
        this.additionalForegroundForeground10 = additionalForegroundForeground10;
        this.additionalForegroundForeground2 = additionalForegroundForeground2;
        this.additionalForegroundForeground3 = additionalForegroundForeground3;
        this.additionalForegroundForeground4 = additionalForegroundForeground4;
        this.additionalForegroundForeground5 = additionalForegroundForeground5;
        this.additionalForegroundForeground6 = additionalForegroundForeground6;
        this.additionalForegroundForeground7 = additionalForegroundForeground7;
        this.additionalForegroundForeground8 = additionalForegroundForeground8;
        this.additionalForegroundForeground9 = additionalForegroundForeground9;
        this.background = background;
        this.blendWithOriginal = null;
        this.cleanupBackgroundCleanupBackground10BrushPressure = null;
        this.cleanupBackgroundCleanupBackground10BrushRadius = null;
        this.cleanupBackgroundCleanupBackground10Path = null;
        this.cleanupBackgroundCleanupBackground1BrushPressure = null;
        this.cleanupBackgroundCleanupBackground1BrushRadius = null;
        this.cleanupBackgroundCleanupBackground1Path = null;
        this.cleanupBackgroundCleanupBackground2BrushPressure = null;
        this.cleanupBackgroundCleanupBackground2BrushRadius = null;
        this.cleanupBackgroundCleanupBackground2Path = null;
        this.cleanupBackgroundCleanupBackground3BrushPressure = null;
        this.cleanupBackgroundCleanupBackground3BrushRadius = null;
        this.cleanupBackgroundCleanupBackground3Path = null;
        this.cleanupBackgroundCleanupBackground4BrushPressure = null;
        this.cleanupBackgroundCleanupBackground4BrushRadius = null;
        this.cleanupBackgroundCleanupBackground4Path = null;
        this.cleanupBackgroundCleanupBackground5BrushPressure = null;
        this.cleanupBackgroundCleanupBackground5BrushRadius = null;
        this.cleanupBackgroundCleanupBackground5Path = null;
        this.cleanupBackgroundCleanupBackground6BrushPressure = null;
        this.cleanupBackgroundCleanupBackground6BrushRadius = null;
        this.cleanupBackgroundCleanupBackground6Path = null;
        this.cleanupBackgroundCleanupBackground7BrushPressure = null;
        this.cleanupBackgroundCleanupBackground7BrushRadius = null;
        this.cleanupBackgroundCleanupBackground7Path = null;
        this.cleanupBackgroundCleanupBackground8BrushPressure = null;
        this.cleanupBackgroundCleanupBackground8BrushRadius = null;
        this.cleanupBackgroundCleanupBackground8Path = null;
        this.cleanupBackgroundCleanupBackground9BrushPressure = null;
        this.cleanupBackgroundCleanupBackground9BrushRadius = null;
        this.cleanupBackgroundCleanupBackground9Path = null;
        this.cleanupForegroundCleanupForeground10BrushPressure = null;
        this.cleanupForegroundCleanupForeground10BrushRadius = null;
        this.cleanupForegroundCleanupForeground10Path = null;
        this.cleanupForegroundCleanupForeground1BrushPressure = null;
        this.cleanupForegroundCleanupForeground1BrushRadius = null;
        this.cleanupForegroundCleanupForeground1Path = cleanupForegroundCleanupForeground1Path;
        this.cleanupForegroundCleanupForeground2BrushPressure = null;
        this.cleanupForegroundCleanupForeground2BrushRadius = null;
        this.cleanupForegroundCleanupForeground2Path = null;
        this.cleanupForegroundCleanupForeground3BrushPressure = null;
        this.cleanupForegroundCleanupForeground3BrushRadius = null;
        this.cleanupForegroundCleanupForeground3Path = null;
        this.cleanupForegroundCleanupForeground4BrushPressure = null;
        this.cleanupForegroundCleanupForeground4BrushRadius = null;
        this.cleanupForegroundCleanupForeground4Path = null;
        this.cleanupForegroundCleanupForeground5BrushPressure = null;
        this.cleanupForegroundCleanupForeground5BrushRadius = null;
        this.cleanupForegroundCleanupForeground5Path = null;
        this.cleanupForegroundCleanupForeground6BrushPressure = null;
        this.cleanupForegroundCleanupForeground6BrushRadius = null;
        this.cleanupForegroundCleanupForeground6Path = null;
        this.cleanupForegroundCleanupForeground7BrushPressure = null;
        this.cleanupForegroundCleanupForeground7BrushRadius = null;
        this.cleanupForegroundCleanupForeground7Path = null;
        this.cleanupForegroundCleanupForeground8BrushPressure = null;
        this.cleanupForegroundCleanupForeground8BrushRadius = null;
        this.cleanupForegroundCleanupForeground8Path = null;
        this.cleanupForegroundCleanupForeground9BrushPressure = null;
        this.cleanupForegroundCleanupForeground9BrushRadius = null;
        this.cleanupForegroundCleanupForeground9Path = null;
        this.edgeFeather = null;
        this.edgeThin = null;
        this.edgeThreshold = null;
        this.foreground = foreground;
        this.invertExtraction = null;
        this.singleMaskHighlightRadius = null;
    }

    /**
     * Creates options for `CreateInnerOuterKeyOptions` with positional values.
     */
    public CreateInnerOuterKeyOptions(Long foreground, Long additionalForegroundForeground1, Long additionalForegroundForeground2, Long additionalForegroundForeground3, Long additionalForegroundForeground4, Long additionalForegroundForeground5, Long additionalForegroundForeground6, Long additionalForegroundForeground7, Long additionalForegroundForeground8, Long additionalForegroundForeground9, Long additionalForegroundForeground10, Long background, Long additionalBackgroundBackground1, Long additionalBackgroundBackground2, Long additionalBackgroundBackground3, Long additionalBackgroundBackground4, Long additionalBackgroundBackground5, Long additionalBackgroundBackground6, Long additionalBackgroundBackground7, Long additionalBackgroundBackground8, Long additionalBackgroundBackground9, Long additionalBackgroundBackground10, Long cleanupForegroundCleanupForeground1Path, Double cleanupForegroundCleanupForeground1BrushRadius) {
        this.additionalBackgroundBackground1 = additionalBackgroundBackground1;
        this.additionalBackgroundBackground10 = additionalBackgroundBackground10;
        this.additionalBackgroundBackground2 = additionalBackgroundBackground2;
        this.additionalBackgroundBackground3 = additionalBackgroundBackground3;
        this.additionalBackgroundBackground4 = additionalBackgroundBackground4;
        this.additionalBackgroundBackground5 = additionalBackgroundBackground5;
        this.additionalBackgroundBackground6 = additionalBackgroundBackground6;
        this.additionalBackgroundBackground7 = additionalBackgroundBackground7;
        this.additionalBackgroundBackground8 = additionalBackgroundBackground8;
        this.additionalBackgroundBackground9 = additionalBackgroundBackground9;
        this.additionalForegroundForeground1 = additionalForegroundForeground1;
        this.additionalForegroundForeground10 = additionalForegroundForeground10;
        this.additionalForegroundForeground2 = additionalForegroundForeground2;
        this.additionalForegroundForeground3 = additionalForegroundForeground3;
        this.additionalForegroundForeground4 = additionalForegroundForeground4;
        this.additionalForegroundForeground5 = additionalForegroundForeground5;
        this.additionalForegroundForeground6 = additionalForegroundForeground6;
        this.additionalForegroundForeground7 = additionalForegroundForeground7;
        this.additionalForegroundForeground8 = additionalForegroundForeground8;
        this.additionalForegroundForeground9 = additionalForegroundForeground9;
        this.background = background;
        this.blendWithOriginal = null;
        this.cleanupBackgroundCleanupBackground10BrushPressure = null;
        this.cleanupBackgroundCleanupBackground10BrushRadius = null;
        this.cleanupBackgroundCleanupBackground10Path = null;
        this.cleanupBackgroundCleanupBackground1BrushPressure = null;
        this.cleanupBackgroundCleanupBackground1BrushRadius = null;
        this.cleanupBackgroundCleanupBackground1Path = null;
        this.cleanupBackgroundCleanupBackground2BrushPressure = null;
        this.cleanupBackgroundCleanupBackground2BrushRadius = null;
        this.cleanupBackgroundCleanupBackground2Path = null;
        this.cleanupBackgroundCleanupBackground3BrushPressure = null;
        this.cleanupBackgroundCleanupBackground3BrushRadius = null;
        this.cleanupBackgroundCleanupBackground3Path = null;
        this.cleanupBackgroundCleanupBackground4BrushPressure = null;
        this.cleanupBackgroundCleanupBackground4BrushRadius = null;
        this.cleanupBackgroundCleanupBackground4Path = null;
        this.cleanupBackgroundCleanupBackground5BrushPressure = null;
        this.cleanupBackgroundCleanupBackground5BrushRadius = null;
        this.cleanupBackgroundCleanupBackground5Path = null;
        this.cleanupBackgroundCleanupBackground6BrushPressure = null;
        this.cleanupBackgroundCleanupBackground6BrushRadius = null;
        this.cleanupBackgroundCleanupBackground6Path = null;
        this.cleanupBackgroundCleanupBackground7BrushPressure = null;
        this.cleanupBackgroundCleanupBackground7BrushRadius = null;
        this.cleanupBackgroundCleanupBackground7Path = null;
        this.cleanupBackgroundCleanupBackground8BrushPressure = null;
        this.cleanupBackgroundCleanupBackground8BrushRadius = null;
        this.cleanupBackgroundCleanupBackground8Path = null;
        this.cleanupBackgroundCleanupBackground9BrushPressure = null;
        this.cleanupBackgroundCleanupBackground9BrushRadius = null;
        this.cleanupBackgroundCleanupBackground9Path = null;
        this.cleanupForegroundCleanupForeground10BrushPressure = null;
        this.cleanupForegroundCleanupForeground10BrushRadius = null;
        this.cleanupForegroundCleanupForeground10Path = null;
        this.cleanupForegroundCleanupForeground1BrushPressure = null;
        this.cleanupForegroundCleanupForeground1BrushRadius = cleanupForegroundCleanupForeground1BrushRadius;
        this.cleanupForegroundCleanupForeground1Path = cleanupForegroundCleanupForeground1Path;
        this.cleanupForegroundCleanupForeground2BrushPressure = null;
        this.cleanupForegroundCleanupForeground2BrushRadius = null;
        this.cleanupForegroundCleanupForeground2Path = null;
        this.cleanupForegroundCleanupForeground3BrushPressure = null;
        this.cleanupForegroundCleanupForeground3BrushRadius = null;
        this.cleanupForegroundCleanupForeground3Path = null;
        this.cleanupForegroundCleanupForeground4BrushPressure = null;
        this.cleanupForegroundCleanupForeground4BrushRadius = null;
        this.cleanupForegroundCleanupForeground4Path = null;
        this.cleanupForegroundCleanupForeground5BrushPressure = null;
        this.cleanupForegroundCleanupForeground5BrushRadius = null;
        this.cleanupForegroundCleanupForeground5Path = null;
        this.cleanupForegroundCleanupForeground6BrushPressure = null;
        this.cleanupForegroundCleanupForeground6BrushRadius = null;
        this.cleanupForegroundCleanupForeground6Path = null;
        this.cleanupForegroundCleanupForeground7BrushPressure = null;
        this.cleanupForegroundCleanupForeground7BrushRadius = null;
        this.cleanupForegroundCleanupForeground7Path = null;
        this.cleanupForegroundCleanupForeground8BrushPressure = null;
        this.cleanupForegroundCleanupForeground8BrushRadius = null;
        this.cleanupForegroundCleanupForeground8Path = null;
        this.cleanupForegroundCleanupForeground9BrushPressure = null;
        this.cleanupForegroundCleanupForeground9BrushRadius = null;
        this.cleanupForegroundCleanupForeground9Path = null;
        this.edgeFeather = null;
        this.edgeThin = null;
        this.edgeThreshold = null;
        this.foreground = foreground;
        this.invertExtraction = null;
        this.singleMaskHighlightRadius = null;
    }

    /**
     * Creates options for `CreateInnerOuterKeyOptions` with positional values.
     */
    public CreateInnerOuterKeyOptions(Long foreground, Long additionalForegroundForeground1, Long additionalForegroundForeground2, Long additionalForegroundForeground3, Long additionalForegroundForeground4, Long additionalForegroundForeground5, Long additionalForegroundForeground6, Long additionalForegroundForeground7, Long additionalForegroundForeground8, Long additionalForegroundForeground9, Long additionalForegroundForeground10, Long background, Long additionalBackgroundBackground1, Long additionalBackgroundBackground2, Long additionalBackgroundBackground3, Long additionalBackgroundBackground4, Long additionalBackgroundBackground5, Long additionalBackgroundBackground6, Long additionalBackgroundBackground7, Long additionalBackgroundBackground8, Long additionalBackgroundBackground9, Long additionalBackgroundBackground10, Long cleanupForegroundCleanupForeground1Path, Double cleanupForegroundCleanupForeground1BrushRadius, Double cleanupForegroundCleanupForeground1BrushPressure) {
        this.additionalBackgroundBackground1 = additionalBackgroundBackground1;
        this.additionalBackgroundBackground10 = additionalBackgroundBackground10;
        this.additionalBackgroundBackground2 = additionalBackgroundBackground2;
        this.additionalBackgroundBackground3 = additionalBackgroundBackground3;
        this.additionalBackgroundBackground4 = additionalBackgroundBackground4;
        this.additionalBackgroundBackground5 = additionalBackgroundBackground5;
        this.additionalBackgroundBackground6 = additionalBackgroundBackground6;
        this.additionalBackgroundBackground7 = additionalBackgroundBackground7;
        this.additionalBackgroundBackground8 = additionalBackgroundBackground8;
        this.additionalBackgroundBackground9 = additionalBackgroundBackground9;
        this.additionalForegroundForeground1 = additionalForegroundForeground1;
        this.additionalForegroundForeground10 = additionalForegroundForeground10;
        this.additionalForegroundForeground2 = additionalForegroundForeground2;
        this.additionalForegroundForeground3 = additionalForegroundForeground3;
        this.additionalForegroundForeground4 = additionalForegroundForeground4;
        this.additionalForegroundForeground5 = additionalForegroundForeground5;
        this.additionalForegroundForeground6 = additionalForegroundForeground6;
        this.additionalForegroundForeground7 = additionalForegroundForeground7;
        this.additionalForegroundForeground8 = additionalForegroundForeground8;
        this.additionalForegroundForeground9 = additionalForegroundForeground9;
        this.background = background;
        this.blendWithOriginal = null;
        this.cleanupBackgroundCleanupBackground10BrushPressure = null;
        this.cleanupBackgroundCleanupBackground10BrushRadius = null;
        this.cleanupBackgroundCleanupBackground10Path = null;
        this.cleanupBackgroundCleanupBackground1BrushPressure = null;
        this.cleanupBackgroundCleanupBackground1BrushRadius = null;
        this.cleanupBackgroundCleanupBackground1Path = null;
        this.cleanupBackgroundCleanupBackground2BrushPressure = null;
        this.cleanupBackgroundCleanupBackground2BrushRadius = null;
        this.cleanupBackgroundCleanupBackground2Path = null;
        this.cleanupBackgroundCleanupBackground3BrushPressure = null;
        this.cleanupBackgroundCleanupBackground3BrushRadius = null;
        this.cleanupBackgroundCleanupBackground3Path = null;
        this.cleanupBackgroundCleanupBackground4BrushPressure = null;
        this.cleanupBackgroundCleanupBackground4BrushRadius = null;
        this.cleanupBackgroundCleanupBackground4Path = null;
        this.cleanupBackgroundCleanupBackground5BrushPressure = null;
        this.cleanupBackgroundCleanupBackground5BrushRadius = null;
        this.cleanupBackgroundCleanupBackground5Path = null;
        this.cleanupBackgroundCleanupBackground6BrushPressure = null;
        this.cleanupBackgroundCleanupBackground6BrushRadius = null;
        this.cleanupBackgroundCleanupBackground6Path = null;
        this.cleanupBackgroundCleanupBackground7BrushPressure = null;
        this.cleanupBackgroundCleanupBackground7BrushRadius = null;
        this.cleanupBackgroundCleanupBackground7Path = null;
        this.cleanupBackgroundCleanupBackground8BrushPressure = null;
        this.cleanupBackgroundCleanupBackground8BrushRadius = null;
        this.cleanupBackgroundCleanupBackground8Path = null;
        this.cleanupBackgroundCleanupBackground9BrushPressure = null;
        this.cleanupBackgroundCleanupBackground9BrushRadius = null;
        this.cleanupBackgroundCleanupBackground9Path = null;
        this.cleanupForegroundCleanupForeground10BrushPressure = null;
        this.cleanupForegroundCleanupForeground10BrushRadius = null;
        this.cleanupForegroundCleanupForeground10Path = null;
        this.cleanupForegroundCleanupForeground1BrushPressure = cleanupForegroundCleanupForeground1BrushPressure;
        this.cleanupForegroundCleanupForeground1BrushRadius = cleanupForegroundCleanupForeground1BrushRadius;
        this.cleanupForegroundCleanupForeground1Path = cleanupForegroundCleanupForeground1Path;
        this.cleanupForegroundCleanupForeground2BrushPressure = null;
        this.cleanupForegroundCleanupForeground2BrushRadius = null;
        this.cleanupForegroundCleanupForeground2Path = null;
        this.cleanupForegroundCleanupForeground3BrushPressure = null;
        this.cleanupForegroundCleanupForeground3BrushRadius = null;
        this.cleanupForegroundCleanupForeground3Path = null;
        this.cleanupForegroundCleanupForeground4BrushPressure = null;
        this.cleanupForegroundCleanupForeground4BrushRadius = null;
        this.cleanupForegroundCleanupForeground4Path = null;
        this.cleanupForegroundCleanupForeground5BrushPressure = null;
        this.cleanupForegroundCleanupForeground5BrushRadius = null;
        this.cleanupForegroundCleanupForeground5Path = null;
        this.cleanupForegroundCleanupForeground6BrushPressure = null;
        this.cleanupForegroundCleanupForeground6BrushRadius = null;
        this.cleanupForegroundCleanupForeground6Path = null;
        this.cleanupForegroundCleanupForeground7BrushPressure = null;
        this.cleanupForegroundCleanupForeground7BrushRadius = null;
        this.cleanupForegroundCleanupForeground7Path = null;
        this.cleanupForegroundCleanupForeground8BrushPressure = null;
        this.cleanupForegroundCleanupForeground8BrushRadius = null;
        this.cleanupForegroundCleanupForeground8Path = null;
        this.cleanupForegroundCleanupForeground9BrushPressure = null;
        this.cleanupForegroundCleanupForeground9BrushRadius = null;
        this.cleanupForegroundCleanupForeground9Path = null;
        this.edgeFeather = null;
        this.edgeThin = null;
        this.edgeThreshold = null;
        this.foreground = foreground;
        this.invertExtraction = null;
        this.singleMaskHighlightRadius = null;
    }

    /**
     * Creates options for `CreateInnerOuterKeyOptions` with positional values.
     */
    public CreateInnerOuterKeyOptions(Long foreground, Long additionalForegroundForeground1, Long additionalForegroundForeground2, Long additionalForegroundForeground3, Long additionalForegroundForeground4, Long additionalForegroundForeground5, Long additionalForegroundForeground6, Long additionalForegroundForeground7, Long additionalForegroundForeground8, Long additionalForegroundForeground9, Long additionalForegroundForeground10, Long background, Long additionalBackgroundBackground1, Long additionalBackgroundBackground2, Long additionalBackgroundBackground3, Long additionalBackgroundBackground4, Long additionalBackgroundBackground5, Long additionalBackgroundBackground6, Long additionalBackgroundBackground7, Long additionalBackgroundBackground8, Long additionalBackgroundBackground9, Long additionalBackgroundBackground10, Long cleanupForegroundCleanupForeground1Path, Double cleanupForegroundCleanupForeground1BrushRadius, Double cleanupForegroundCleanupForeground1BrushPressure, Long cleanupForegroundCleanupForeground2Path) {
        this.additionalBackgroundBackground1 = additionalBackgroundBackground1;
        this.additionalBackgroundBackground10 = additionalBackgroundBackground10;
        this.additionalBackgroundBackground2 = additionalBackgroundBackground2;
        this.additionalBackgroundBackground3 = additionalBackgroundBackground3;
        this.additionalBackgroundBackground4 = additionalBackgroundBackground4;
        this.additionalBackgroundBackground5 = additionalBackgroundBackground5;
        this.additionalBackgroundBackground6 = additionalBackgroundBackground6;
        this.additionalBackgroundBackground7 = additionalBackgroundBackground7;
        this.additionalBackgroundBackground8 = additionalBackgroundBackground8;
        this.additionalBackgroundBackground9 = additionalBackgroundBackground9;
        this.additionalForegroundForeground1 = additionalForegroundForeground1;
        this.additionalForegroundForeground10 = additionalForegroundForeground10;
        this.additionalForegroundForeground2 = additionalForegroundForeground2;
        this.additionalForegroundForeground3 = additionalForegroundForeground3;
        this.additionalForegroundForeground4 = additionalForegroundForeground4;
        this.additionalForegroundForeground5 = additionalForegroundForeground5;
        this.additionalForegroundForeground6 = additionalForegroundForeground6;
        this.additionalForegroundForeground7 = additionalForegroundForeground7;
        this.additionalForegroundForeground8 = additionalForegroundForeground8;
        this.additionalForegroundForeground9 = additionalForegroundForeground9;
        this.background = background;
        this.blendWithOriginal = null;
        this.cleanupBackgroundCleanupBackground10BrushPressure = null;
        this.cleanupBackgroundCleanupBackground10BrushRadius = null;
        this.cleanupBackgroundCleanupBackground10Path = null;
        this.cleanupBackgroundCleanupBackground1BrushPressure = null;
        this.cleanupBackgroundCleanupBackground1BrushRadius = null;
        this.cleanupBackgroundCleanupBackground1Path = null;
        this.cleanupBackgroundCleanupBackground2BrushPressure = null;
        this.cleanupBackgroundCleanupBackground2BrushRadius = null;
        this.cleanupBackgroundCleanupBackground2Path = null;
        this.cleanupBackgroundCleanupBackground3BrushPressure = null;
        this.cleanupBackgroundCleanupBackground3BrushRadius = null;
        this.cleanupBackgroundCleanupBackground3Path = null;
        this.cleanupBackgroundCleanupBackground4BrushPressure = null;
        this.cleanupBackgroundCleanupBackground4BrushRadius = null;
        this.cleanupBackgroundCleanupBackground4Path = null;
        this.cleanupBackgroundCleanupBackground5BrushPressure = null;
        this.cleanupBackgroundCleanupBackground5BrushRadius = null;
        this.cleanupBackgroundCleanupBackground5Path = null;
        this.cleanupBackgroundCleanupBackground6BrushPressure = null;
        this.cleanupBackgroundCleanupBackground6BrushRadius = null;
        this.cleanupBackgroundCleanupBackground6Path = null;
        this.cleanupBackgroundCleanupBackground7BrushPressure = null;
        this.cleanupBackgroundCleanupBackground7BrushRadius = null;
        this.cleanupBackgroundCleanupBackground7Path = null;
        this.cleanupBackgroundCleanupBackground8BrushPressure = null;
        this.cleanupBackgroundCleanupBackground8BrushRadius = null;
        this.cleanupBackgroundCleanupBackground8Path = null;
        this.cleanupBackgroundCleanupBackground9BrushPressure = null;
        this.cleanupBackgroundCleanupBackground9BrushRadius = null;
        this.cleanupBackgroundCleanupBackground9Path = null;
        this.cleanupForegroundCleanupForeground10BrushPressure = null;
        this.cleanupForegroundCleanupForeground10BrushRadius = null;
        this.cleanupForegroundCleanupForeground10Path = null;
        this.cleanupForegroundCleanupForeground1BrushPressure = cleanupForegroundCleanupForeground1BrushPressure;
        this.cleanupForegroundCleanupForeground1BrushRadius = cleanupForegroundCleanupForeground1BrushRadius;
        this.cleanupForegroundCleanupForeground1Path = cleanupForegroundCleanupForeground1Path;
        this.cleanupForegroundCleanupForeground2BrushPressure = null;
        this.cleanupForegroundCleanupForeground2BrushRadius = null;
        this.cleanupForegroundCleanupForeground2Path = cleanupForegroundCleanupForeground2Path;
        this.cleanupForegroundCleanupForeground3BrushPressure = null;
        this.cleanupForegroundCleanupForeground3BrushRadius = null;
        this.cleanupForegroundCleanupForeground3Path = null;
        this.cleanupForegroundCleanupForeground4BrushPressure = null;
        this.cleanupForegroundCleanupForeground4BrushRadius = null;
        this.cleanupForegroundCleanupForeground4Path = null;
        this.cleanupForegroundCleanupForeground5BrushPressure = null;
        this.cleanupForegroundCleanupForeground5BrushRadius = null;
        this.cleanupForegroundCleanupForeground5Path = null;
        this.cleanupForegroundCleanupForeground6BrushPressure = null;
        this.cleanupForegroundCleanupForeground6BrushRadius = null;
        this.cleanupForegroundCleanupForeground6Path = null;
        this.cleanupForegroundCleanupForeground7BrushPressure = null;
        this.cleanupForegroundCleanupForeground7BrushRadius = null;
        this.cleanupForegroundCleanupForeground7Path = null;
        this.cleanupForegroundCleanupForeground8BrushPressure = null;
        this.cleanupForegroundCleanupForeground8BrushRadius = null;
        this.cleanupForegroundCleanupForeground8Path = null;
        this.cleanupForegroundCleanupForeground9BrushPressure = null;
        this.cleanupForegroundCleanupForeground9BrushRadius = null;
        this.cleanupForegroundCleanupForeground9Path = null;
        this.edgeFeather = null;
        this.edgeThin = null;
        this.edgeThreshold = null;
        this.foreground = foreground;
        this.invertExtraction = null;
        this.singleMaskHighlightRadius = null;
    }

    /**
     * Creates options for `CreateInnerOuterKeyOptions` with positional values.
     */
    public CreateInnerOuterKeyOptions(Long foreground, Long additionalForegroundForeground1, Long additionalForegroundForeground2, Long additionalForegroundForeground3, Long additionalForegroundForeground4, Long additionalForegroundForeground5, Long additionalForegroundForeground6, Long additionalForegroundForeground7, Long additionalForegroundForeground8, Long additionalForegroundForeground9, Long additionalForegroundForeground10, Long background, Long additionalBackgroundBackground1, Long additionalBackgroundBackground2, Long additionalBackgroundBackground3, Long additionalBackgroundBackground4, Long additionalBackgroundBackground5, Long additionalBackgroundBackground6, Long additionalBackgroundBackground7, Long additionalBackgroundBackground8, Long additionalBackgroundBackground9, Long additionalBackgroundBackground10, Long cleanupForegroundCleanupForeground1Path, Double cleanupForegroundCleanupForeground1BrushRadius, Double cleanupForegroundCleanupForeground1BrushPressure, Long cleanupForegroundCleanupForeground2Path, Double cleanupForegroundCleanupForeground2BrushRadius) {
        this.additionalBackgroundBackground1 = additionalBackgroundBackground1;
        this.additionalBackgroundBackground10 = additionalBackgroundBackground10;
        this.additionalBackgroundBackground2 = additionalBackgroundBackground2;
        this.additionalBackgroundBackground3 = additionalBackgroundBackground3;
        this.additionalBackgroundBackground4 = additionalBackgroundBackground4;
        this.additionalBackgroundBackground5 = additionalBackgroundBackground5;
        this.additionalBackgroundBackground6 = additionalBackgroundBackground6;
        this.additionalBackgroundBackground7 = additionalBackgroundBackground7;
        this.additionalBackgroundBackground8 = additionalBackgroundBackground8;
        this.additionalBackgroundBackground9 = additionalBackgroundBackground9;
        this.additionalForegroundForeground1 = additionalForegroundForeground1;
        this.additionalForegroundForeground10 = additionalForegroundForeground10;
        this.additionalForegroundForeground2 = additionalForegroundForeground2;
        this.additionalForegroundForeground3 = additionalForegroundForeground3;
        this.additionalForegroundForeground4 = additionalForegroundForeground4;
        this.additionalForegroundForeground5 = additionalForegroundForeground5;
        this.additionalForegroundForeground6 = additionalForegroundForeground6;
        this.additionalForegroundForeground7 = additionalForegroundForeground7;
        this.additionalForegroundForeground8 = additionalForegroundForeground8;
        this.additionalForegroundForeground9 = additionalForegroundForeground9;
        this.background = background;
        this.blendWithOriginal = null;
        this.cleanupBackgroundCleanupBackground10BrushPressure = null;
        this.cleanupBackgroundCleanupBackground10BrushRadius = null;
        this.cleanupBackgroundCleanupBackground10Path = null;
        this.cleanupBackgroundCleanupBackground1BrushPressure = null;
        this.cleanupBackgroundCleanupBackground1BrushRadius = null;
        this.cleanupBackgroundCleanupBackground1Path = null;
        this.cleanupBackgroundCleanupBackground2BrushPressure = null;
        this.cleanupBackgroundCleanupBackground2BrushRadius = null;
        this.cleanupBackgroundCleanupBackground2Path = null;
        this.cleanupBackgroundCleanupBackground3BrushPressure = null;
        this.cleanupBackgroundCleanupBackground3BrushRadius = null;
        this.cleanupBackgroundCleanupBackground3Path = null;
        this.cleanupBackgroundCleanupBackground4BrushPressure = null;
        this.cleanupBackgroundCleanupBackground4BrushRadius = null;
        this.cleanupBackgroundCleanupBackground4Path = null;
        this.cleanupBackgroundCleanupBackground5BrushPressure = null;
        this.cleanupBackgroundCleanupBackground5BrushRadius = null;
        this.cleanupBackgroundCleanupBackground5Path = null;
        this.cleanupBackgroundCleanupBackground6BrushPressure = null;
        this.cleanupBackgroundCleanupBackground6BrushRadius = null;
        this.cleanupBackgroundCleanupBackground6Path = null;
        this.cleanupBackgroundCleanupBackground7BrushPressure = null;
        this.cleanupBackgroundCleanupBackground7BrushRadius = null;
        this.cleanupBackgroundCleanupBackground7Path = null;
        this.cleanupBackgroundCleanupBackground8BrushPressure = null;
        this.cleanupBackgroundCleanupBackground8BrushRadius = null;
        this.cleanupBackgroundCleanupBackground8Path = null;
        this.cleanupBackgroundCleanupBackground9BrushPressure = null;
        this.cleanupBackgroundCleanupBackground9BrushRadius = null;
        this.cleanupBackgroundCleanupBackground9Path = null;
        this.cleanupForegroundCleanupForeground10BrushPressure = null;
        this.cleanupForegroundCleanupForeground10BrushRadius = null;
        this.cleanupForegroundCleanupForeground10Path = null;
        this.cleanupForegroundCleanupForeground1BrushPressure = cleanupForegroundCleanupForeground1BrushPressure;
        this.cleanupForegroundCleanupForeground1BrushRadius = cleanupForegroundCleanupForeground1BrushRadius;
        this.cleanupForegroundCleanupForeground1Path = cleanupForegroundCleanupForeground1Path;
        this.cleanupForegroundCleanupForeground2BrushPressure = null;
        this.cleanupForegroundCleanupForeground2BrushRadius = cleanupForegroundCleanupForeground2BrushRadius;
        this.cleanupForegroundCleanupForeground2Path = cleanupForegroundCleanupForeground2Path;
        this.cleanupForegroundCleanupForeground3BrushPressure = null;
        this.cleanupForegroundCleanupForeground3BrushRadius = null;
        this.cleanupForegroundCleanupForeground3Path = null;
        this.cleanupForegroundCleanupForeground4BrushPressure = null;
        this.cleanupForegroundCleanupForeground4BrushRadius = null;
        this.cleanupForegroundCleanupForeground4Path = null;
        this.cleanupForegroundCleanupForeground5BrushPressure = null;
        this.cleanupForegroundCleanupForeground5BrushRadius = null;
        this.cleanupForegroundCleanupForeground5Path = null;
        this.cleanupForegroundCleanupForeground6BrushPressure = null;
        this.cleanupForegroundCleanupForeground6BrushRadius = null;
        this.cleanupForegroundCleanupForeground6Path = null;
        this.cleanupForegroundCleanupForeground7BrushPressure = null;
        this.cleanupForegroundCleanupForeground7BrushRadius = null;
        this.cleanupForegroundCleanupForeground7Path = null;
        this.cleanupForegroundCleanupForeground8BrushPressure = null;
        this.cleanupForegroundCleanupForeground8BrushRadius = null;
        this.cleanupForegroundCleanupForeground8Path = null;
        this.cleanupForegroundCleanupForeground9BrushPressure = null;
        this.cleanupForegroundCleanupForeground9BrushRadius = null;
        this.cleanupForegroundCleanupForeground9Path = null;
        this.edgeFeather = null;
        this.edgeThin = null;
        this.edgeThreshold = null;
        this.foreground = foreground;
        this.invertExtraction = null;
        this.singleMaskHighlightRadius = null;
    }

    /**
     * Creates options for `CreateInnerOuterKeyOptions` with positional values.
     */
    public CreateInnerOuterKeyOptions(Long foreground, Long additionalForegroundForeground1, Long additionalForegroundForeground2, Long additionalForegroundForeground3, Long additionalForegroundForeground4, Long additionalForegroundForeground5, Long additionalForegroundForeground6, Long additionalForegroundForeground7, Long additionalForegroundForeground8, Long additionalForegroundForeground9, Long additionalForegroundForeground10, Long background, Long additionalBackgroundBackground1, Long additionalBackgroundBackground2, Long additionalBackgroundBackground3, Long additionalBackgroundBackground4, Long additionalBackgroundBackground5, Long additionalBackgroundBackground6, Long additionalBackgroundBackground7, Long additionalBackgroundBackground8, Long additionalBackgroundBackground9, Long additionalBackgroundBackground10, Long cleanupForegroundCleanupForeground1Path, Double cleanupForegroundCleanupForeground1BrushRadius, Double cleanupForegroundCleanupForeground1BrushPressure, Long cleanupForegroundCleanupForeground2Path, Double cleanupForegroundCleanupForeground2BrushRadius, Double cleanupForegroundCleanupForeground2BrushPressure) {
        this.additionalBackgroundBackground1 = additionalBackgroundBackground1;
        this.additionalBackgroundBackground10 = additionalBackgroundBackground10;
        this.additionalBackgroundBackground2 = additionalBackgroundBackground2;
        this.additionalBackgroundBackground3 = additionalBackgroundBackground3;
        this.additionalBackgroundBackground4 = additionalBackgroundBackground4;
        this.additionalBackgroundBackground5 = additionalBackgroundBackground5;
        this.additionalBackgroundBackground6 = additionalBackgroundBackground6;
        this.additionalBackgroundBackground7 = additionalBackgroundBackground7;
        this.additionalBackgroundBackground8 = additionalBackgroundBackground8;
        this.additionalBackgroundBackground9 = additionalBackgroundBackground9;
        this.additionalForegroundForeground1 = additionalForegroundForeground1;
        this.additionalForegroundForeground10 = additionalForegroundForeground10;
        this.additionalForegroundForeground2 = additionalForegroundForeground2;
        this.additionalForegroundForeground3 = additionalForegroundForeground3;
        this.additionalForegroundForeground4 = additionalForegroundForeground4;
        this.additionalForegroundForeground5 = additionalForegroundForeground5;
        this.additionalForegroundForeground6 = additionalForegroundForeground6;
        this.additionalForegroundForeground7 = additionalForegroundForeground7;
        this.additionalForegroundForeground8 = additionalForegroundForeground8;
        this.additionalForegroundForeground9 = additionalForegroundForeground9;
        this.background = background;
        this.blendWithOriginal = null;
        this.cleanupBackgroundCleanupBackground10BrushPressure = null;
        this.cleanupBackgroundCleanupBackground10BrushRadius = null;
        this.cleanupBackgroundCleanupBackground10Path = null;
        this.cleanupBackgroundCleanupBackground1BrushPressure = null;
        this.cleanupBackgroundCleanupBackground1BrushRadius = null;
        this.cleanupBackgroundCleanupBackground1Path = null;
        this.cleanupBackgroundCleanupBackground2BrushPressure = null;
        this.cleanupBackgroundCleanupBackground2BrushRadius = null;
        this.cleanupBackgroundCleanupBackground2Path = null;
        this.cleanupBackgroundCleanupBackground3BrushPressure = null;
        this.cleanupBackgroundCleanupBackground3BrushRadius = null;
        this.cleanupBackgroundCleanupBackground3Path = null;
        this.cleanupBackgroundCleanupBackground4BrushPressure = null;
        this.cleanupBackgroundCleanupBackground4BrushRadius = null;
        this.cleanupBackgroundCleanupBackground4Path = null;
        this.cleanupBackgroundCleanupBackground5BrushPressure = null;
        this.cleanupBackgroundCleanupBackground5BrushRadius = null;
        this.cleanupBackgroundCleanupBackground5Path = null;
        this.cleanupBackgroundCleanupBackground6BrushPressure = null;
        this.cleanupBackgroundCleanupBackground6BrushRadius = null;
        this.cleanupBackgroundCleanupBackground6Path = null;
        this.cleanupBackgroundCleanupBackground7BrushPressure = null;
        this.cleanupBackgroundCleanupBackground7BrushRadius = null;
        this.cleanupBackgroundCleanupBackground7Path = null;
        this.cleanupBackgroundCleanupBackground8BrushPressure = null;
        this.cleanupBackgroundCleanupBackground8BrushRadius = null;
        this.cleanupBackgroundCleanupBackground8Path = null;
        this.cleanupBackgroundCleanupBackground9BrushPressure = null;
        this.cleanupBackgroundCleanupBackground9BrushRadius = null;
        this.cleanupBackgroundCleanupBackground9Path = null;
        this.cleanupForegroundCleanupForeground10BrushPressure = null;
        this.cleanupForegroundCleanupForeground10BrushRadius = null;
        this.cleanupForegroundCleanupForeground10Path = null;
        this.cleanupForegroundCleanupForeground1BrushPressure = cleanupForegroundCleanupForeground1BrushPressure;
        this.cleanupForegroundCleanupForeground1BrushRadius = cleanupForegroundCleanupForeground1BrushRadius;
        this.cleanupForegroundCleanupForeground1Path = cleanupForegroundCleanupForeground1Path;
        this.cleanupForegroundCleanupForeground2BrushPressure = cleanupForegroundCleanupForeground2BrushPressure;
        this.cleanupForegroundCleanupForeground2BrushRadius = cleanupForegroundCleanupForeground2BrushRadius;
        this.cleanupForegroundCleanupForeground2Path = cleanupForegroundCleanupForeground2Path;
        this.cleanupForegroundCleanupForeground3BrushPressure = null;
        this.cleanupForegroundCleanupForeground3BrushRadius = null;
        this.cleanupForegroundCleanupForeground3Path = null;
        this.cleanupForegroundCleanupForeground4BrushPressure = null;
        this.cleanupForegroundCleanupForeground4BrushRadius = null;
        this.cleanupForegroundCleanupForeground4Path = null;
        this.cleanupForegroundCleanupForeground5BrushPressure = null;
        this.cleanupForegroundCleanupForeground5BrushRadius = null;
        this.cleanupForegroundCleanupForeground5Path = null;
        this.cleanupForegroundCleanupForeground6BrushPressure = null;
        this.cleanupForegroundCleanupForeground6BrushRadius = null;
        this.cleanupForegroundCleanupForeground6Path = null;
        this.cleanupForegroundCleanupForeground7BrushPressure = null;
        this.cleanupForegroundCleanupForeground7BrushRadius = null;
        this.cleanupForegroundCleanupForeground7Path = null;
        this.cleanupForegroundCleanupForeground8BrushPressure = null;
        this.cleanupForegroundCleanupForeground8BrushRadius = null;
        this.cleanupForegroundCleanupForeground8Path = null;
        this.cleanupForegroundCleanupForeground9BrushPressure = null;
        this.cleanupForegroundCleanupForeground9BrushRadius = null;
        this.cleanupForegroundCleanupForeground9Path = null;
        this.edgeFeather = null;
        this.edgeThin = null;
        this.edgeThreshold = null;
        this.foreground = foreground;
        this.invertExtraction = null;
        this.singleMaskHighlightRadius = null;
    }

    /**
     * Creates options for `CreateInnerOuterKeyOptions` with positional values.
     */
    public CreateInnerOuterKeyOptions(Long foreground, Long additionalForegroundForeground1, Long additionalForegroundForeground2, Long additionalForegroundForeground3, Long additionalForegroundForeground4, Long additionalForegroundForeground5, Long additionalForegroundForeground6, Long additionalForegroundForeground7, Long additionalForegroundForeground8, Long additionalForegroundForeground9, Long additionalForegroundForeground10, Long background, Long additionalBackgroundBackground1, Long additionalBackgroundBackground2, Long additionalBackgroundBackground3, Long additionalBackgroundBackground4, Long additionalBackgroundBackground5, Long additionalBackgroundBackground6, Long additionalBackgroundBackground7, Long additionalBackgroundBackground8, Long additionalBackgroundBackground9, Long additionalBackgroundBackground10, Long cleanupForegroundCleanupForeground1Path, Double cleanupForegroundCleanupForeground1BrushRadius, Double cleanupForegroundCleanupForeground1BrushPressure, Long cleanupForegroundCleanupForeground2Path, Double cleanupForegroundCleanupForeground2BrushRadius, Double cleanupForegroundCleanupForeground2BrushPressure, Long cleanupForegroundCleanupForeground3Path) {
        this.additionalBackgroundBackground1 = additionalBackgroundBackground1;
        this.additionalBackgroundBackground10 = additionalBackgroundBackground10;
        this.additionalBackgroundBackground2 = additionalBackgroundBackground2;
        this.additionalBackgroundBackground3 = additionalBackgroundBackground3;
        this.additionalBackgroundBackground4 = additionalBackgroundBackground4;
        this.additionalBackgroundBackground5 = additionalBackgroundBackground5;
        this.additionalBackgroundBackground6 = additionalBackgroundBackground6;
        this.additionalBackgroundBackground7 = additionalBackgroundBackground7;
        this.additionalBackgroundBackground8 = additionalBackgroundBackground8;
        this.additionalBackgroundBackground9 = additionalBackgroundBackground9;
        this.additionalForegroundForeground1 = additionalForegroundForeground1;
        this.additionalForegroundForeground10 = additionalForegroundForeground10;
        this.additionalForegroundForeground2 = additionalForegroundForeground2;
        this.additionalForegroundForeground3 = additionalForegroundForeground3;
        this.additionalForegroundForeground4 = additionalForegroundForeground4;
        this.additionalForegroundForeground5 = additionalForegroundForeground5;
        this.additionalForegroundForeground6 = additionalForegroundForeground6;
        this.additionalForegroundForeground7 = additionalForegroundForeground7;
        this.additionalForegroundForeground8 = additionalForegroundForeground8;
        this.additionalForegroundForeground9 = additionalForegroundForeground9;
        this.background = background;
        this.blendWithOriginal = null;
        this.cleanupBackgroundCleanupBackground10BrushPressure = null;
        this.cleanupBackgroundCleanupBackground10BrushRadius = null;
        this.cleanupBackgroundCleanupBackground10Path = null;
        this.cleanupBackgroundCleanupBackground1BrushPressure = null;
        this.cleanupBackgroundCleanupBackground1BrushRadius = null;
        this.cleanupBackgroundCleanupBackground1Path = null;
        this.cleanupBackgroundCleanupBackground2BrushPressure = null;
        this.cleanupBackgroundCleanupBackground2BrushRadius = null;
        this.cleanupBackgroundCleanupBackground2Path = null;
        this.cleanupBackgroundCleanupBackground3BrushPressure = null;
        this.cleanupBackgroundCleanupBackground3BrushRadius = null;
        this.cleanupBackgroundCleanupBackground3Path = null;
        this.cleanupBackgroundCleanupBackground4BrushPressure = null;
        this.cleanupBackgroundCleanupBackground4BrushRadius = null;
        this.cleanupBackgroundCleanupBackground4Path = null;
        this.cleanupBackgroundCleanupBackground5BrushPressure = null;
        this.cleanupBackgroundCleanupBackground5BrushRadius = null;
        this.cleanupBackgroundCleanupBackground5Path = null;
        this.cleanupBackgroundCleanupBackground6BrushPressure = null;
        this.cleanupBackgroundCleanupBackground6BrushRadius = null;
        this.cleanupBackgroundCleanupBackground6Path = null;
        this.cleanupBackgroundCleanupBackground7BrushPressure = null;
        this.cleanupBackgroundCleanupBackground7BrushRadius = null;
        this.cleanupBackgroundCleanupBackground7Path = null;
        this.cleanupBackgroundCleanupBackground8BrushPressure = null;
        this.cleanupBackgroundCleanupBackground8BrushRadius = null;
        this.cleanupBackgroundCleanupBackground8Path = null;
        this.cleanupBackgroundCleanupBackground9BrushPressure = null;
        this.cleanupBackgroundCleanupBackground9BrushRadius = null;
        this.cleanupBackgroundCleanupBackground9Path = null;
        this.cleanupForegroundCleanupForeground10BrushPressure = null;
        this.cleanupForegroundCleanupForeground10BrushRadius = null;
        this.cleanupForegroundCleanupForeground10Path = null;
        this.cleanupForegroundCleanupForeground1BrushPressure = cleanupForegroundCleanupForeground1BrushPressure;
        this.cleanupForegroundCleanupForeground1BrushRadius = cleanupForegroundCleanupForeground1BrushRadius;
        this.cleanupForegroundCleanupForeground1Path = cleanupForegroundCleanupForeground1Path;
        this.cleanupForegroundCleanupForeground2BrushPressure = cleanupForegroundCleanupForeground2BrushPressure;
        this.cleanupForegroundCleanupForeground2BrushRadius = cleanupForegroundCleanupForeground2BrushRadius;
        this.cleanupForegroundCleanupForeground2Path = cleanupForegroundCleanupForeground2Path;
        this.cleanupForegroundCleanupForeground3BrushPressure = null;
        this.cleanupForegroundCleanupForeground3BrushRadius = null;
        this.cleanupForegroundCleanupForeground3Path = cleanupForegroundCleanupForeground3Path;
        this.cleanupForegroundCleanupForeground4BrushPressure = null;
        this.cleanupForegroundCleanupForeground4BrushRadius = null;
        this.cleanupForegroundCleanupForeground4Path = null;
        this.cleanupForegroundCleanupForeground5BrushPressure = null;
        this.cleanupForegroundCleanupForeground5BrushRadius = null;
        this.cleanupForegroundCleanupForeground5Path = null;
        this.cleanupForegroundCleanupForeground6BrushPressure = null;
        this.cleanupForegroundCleanupForeground6BrushRadius = null;
        this.cleanupForegroundCleanupForeground6Path = null;
        this.cleanupForegroundCleanupForeground7BrushPressure = null;
        this.cleanupForegroundCleanupForeground7BrushRadius = null;
        this.cleanupForegroundCleanupForeground7Path = null;
        this.cleanupForegroundCleanupForeground8BrushPressure = null;
        this.cleanupForegroundCleanupForeground8BrushRadius = null;
        this.cleanupForegroundCleanupForeground8Path = null;
        this.cleanupForegroundCleanupForeground9BrushPressure = null;
        this.cleanupForegroundCleanupForeground9BrushRadius = null;
        this.cleanupForegroundCleanupForeground9Path = null;
        this.edgeFeather = null;
        this.edgeThin = null;
        this.edgeThreshold = null;
        this.foreground = foreground;
        this.invertExtraction = null;
        this.singleMaskHighlightRadius = null;
    }

    /**
     * Creates options for `CreateInnerOuterKeyOptions` with positional values.
     */
    public CreateInnerOuterKeyOptions(Long foreground, Long additionalForegroundForeground1, Long additionalForegroundForeground2, Long additionalForegroundForeground3, Long additionalForegroundForeground4, Long additionalForegroundForeground5, Long additionalForegroundForeground6, Long additionalForegroundForeground7, Long additionalForegroundForeground8, Long additionalForegroundForeground9, Long additionalForegroundForeground10, Long background, Long additionalBackgroundBackground1, Long additionalBackgroundBackground2, Long additionalBackgroundBackground3, Long additionalBackgroundBackground4, Long additionalBackgroundBackground5, Long additionalBackgroundBackground6, Long additionalBackgroundBackground7, Long additionalBackgroundBackground8, Long additionalBackgroundBackground9, Long additionalBackgroundBackground10, Long cleanupForegroundCleanupForeground1Path, Double cleanupForegroundCleanupForeground1BrushRadius, Double cleanupForegroundCleanupForeground1BrushPressure, Long cleanupForegroundCleanupForeground2Path, Double cleanupForegroundCleanupForeground2BrushRadius, Double cleanupForegroundCleanupForeground2BrushPressure, Long cleanupForegroundCleanupForeground3Path, Double cleanupForegroundCleanupForeground3BrushRadius) {
        this.additionalBackgroundBackground1 = additionalBackgroundBackground1;
        this.additionalBackgroundBackground10 = additionalBackgroundBackground10;
        this.additionalBackgroundBackground2 = additionalBackgroundBackground2;
        this.additionalBackgroundBackground3 = additionalBackgroundBackground3;
        this.additionalBackgroundBackground4 = additionalBackgroundBackground4;
        this.additionalBackgroundBackground5 = additionalBackgroundBackground5;
        this.additionalBackgroundBackground6 = additionalBackgroundBackground6;
        this.additionalBackgroundBackground7 = additionalBackgroundBackground7;
        this.additionalBackgroundBackground8 = additionalBackgroundBackground8;
        this.additionalBackgroundBackground9 = additionalBackgroundBackground9;
        this.additionalForegroundForeground1 = additionalForegroundForeground1;
        this.additionalForegroundForeground10 = additionalForegroundForeground10;
        this.additionalForegroundForeground2 = additionalForegroundForeground2;
        this.additionalForegroundForeground3 = additionalForegroundForeground3;
        this.additionalForegroundForeground4 = additionalForegroundForeground4;
        this.additionalForegroundForeground5 = additionalForegroundForeground5;
        this.additionalForegroundForeground6 = additionalForegroundForeground6;
        this.additionalForegroundForeground7 = additionalForegroundForeground7;
        this.additionalForegroundForeground8 = additionalForegroundForeground8;
        this.additionalForegroundForeground9 = additionalForegroundForeground9;
        this.background = background;
        this.blendWithOriginal = null;
        this.cleanupBackgroundCleanupBackground10BrushPressure = null;
        this.cleanupBackgroundCleanupBackground10BrushRadius = null;
        this.cleanupBackgroundCleanupBackground10Path = null;
        this.cleanupBackgroundCleanupBackground1BrushPressure = null;
        this.cleanupBackgroundCleanupBackground1BrushRadius = null;
        this.cleanupBackgroundCleanupBackground1Path = null;
        this.cleanupBackgroundCleanupBackground2BrushPressure = null;
        this.cleanupBackgroundCleanupBackground2BrushRadius = null;
        this.cleanupBackgroundCleanupBackground2Path = null;
        this.cleanupBackgroundCleanupBackground3BrushPressure = null;
        this.cleanupBackgroundCleanupBackground3BrushRadius = null;
        this.cleanupBackgroundCleanupBackground3Path = null;
        this.cleanupBackgroundCleanupBackground4BrushPressure = null;
        this.cleanupBackgroundCleanupBackground4BrushRadius = null;
        this.cleanupBackgroundCleanupBackground4Path = null;
        this.cleanupBackgroundCleanupBackground5BrushPressure = null;
        this.cleanupBackgroundCleanupBackground5BrushRadius = null;
        this.cleanupBackgroundCleanupBackground5Path = null;
        this.cleanupBackgroundCleanupBackground6BrushPressure = null;
        this.cleanupBackgroundCleanupBackground6BrushRadius = null;
        this.cleanupBackgroundCleanupBackground6Path = null;
        this.cleanupBackgroundCleanupBackground7BrushPressure = null;
        this.cleanupBackgroundCleanupBackground7BrushRadius = null;
        this.cleanupBackgroundCleanupBackground7Path = null;
        this.cleanupBackgroundCleanupBackground8BrushPressure = null;
        this.cleanupBackgroundCleanupBackground8BrushRadius = null;
        this.cleanupBackgroundCleanupBackground8Path = null;
        this.cleanupBackgroundCleanupBackground9BrushPressure = null;
        this.cleanupBackgroundCleanupBackground9BrushRadius = null;
        this.cleanupBackgroundCleanupBackground9Path = null;
        this.cleanupForegroundCleanupForeground10BrushPressure = null;
        this.cleanupForegroundCleanupForeground10BrushRadius = null;
        this.cleanupForegroundCleanupForeground10Path = null;
        this.cleanupForegroundCleanupForeground1BrushPressure = cleanupForegroundCleanupForeground1BrushPressure;
        this.cleanupForegroundCleanupForeground1BrushRadius = cleanupForegroundCleanupForeground1BrushRadius;
        this.cleanupForegroundCleanupForeground1Path = cleanupForegroundCleanupForeground1Path;
        this.cleanupForegroundCleanupForeground2BrushPressure = cleanupForegroundCleanupForeground2BrushPressure;
        this.cleanupForegroundCleanupForeground2BrushRadius = cleanupForegroundCleanupForeground2BrushRadius;
        this.cleanupForegroundCleanupForeground2Path = cleanupForegroundCleanupForeground2Path;
        this.cleanupForegroundCleanupForeground3BrushPressure = null;
        this.cleanupForegroundCleanupForeground3BrushRadius = cleanupForegroundCleanupForeground3BrushRadius;
        this.cleanupForegroundCleanupForeground3Path = cleanupForegroundCleanupForeground3Path;
        this.cleanupForegroundCleanupForeground4BrushPressure = null;
        this.cleanupForegroundCleanupForeground4BrushRadius = null;
        this.cleanupForegroundCleanupForeground4Path = null;
        this.cleanupForegroundCleanupForeground5BrushPressure = null;
        this.cleanupForegroundCleanupForeground5BrushRadius = null;
        this.cleanupForegroundCleanupForeground5Path = null;
        this.cleanupForegroundCleanupForeground6BrushPressure = null;
        this.cleanupForegroundCleanupForeground6BrushRadius = null;
        this.cleanupForegroundCleanupForeground6Path = null;
        this.cleanupForegroundCleanupForeground7BrushPressure = null;
        this.cleanupForegroundCleanupForeground7BrushRadius = null;
        this.cleanupForegroundCleanupForeground7Path = null;
        this.cleanupForegroundCleanupForeground8BrushPressure = null;
        this.cleanupForegroundCleanupForeground8BrushRadius = null;
        this.cleanupForegroundCleanupForeground8Path = null;
        this.cleanupForegroundCleanupForeground9BrushPressure = null;
        this.cleanupForegroundCleanupForeground9BrushRadius = null;
        this.cleanupForegroundCleanupForeground9Path = null;
        this.edgeFeather = null;
        this.edgeThin = null;
        this.edgeThreshold = null;
        this.foreground = foreground;
        this.invertExtraction = null;
        this.singleMaskHighlightRadius = null;
    }

    /**
     * Creates options for `CreateInnerOuterKeyOptions` with positional values.
     */
    public CreateInnerOuterKeyOptions(Long foreground, Long additionalForegroundForeground1, Long additionalForegroundForeground2, Long additionalForegroundForeground3, Long additionalForegroundForeground4, Long additionalForegroundForeground5, Long additionalForegroundForeground6, Long additionalForegroundForeground7, Long additionalForegroundForeground8, Long additionalForegroundForeground9, Long additionalForegroundForeground10, Long background, Long additionalBackgroundBackground1, Long additionalBackgroundBackground2, Long additionalBackgroundBackground3, Long additionalBackgroundBackground4, Long additionalBackgroundBackground5, Long additionalBackgroundBackground6, Long additionalBackgroundBackground7, Long additionalBackgroundBackground8, Long additionalBackgroundBackground9, Long additionalBackgroundBackground10, Long cleanupForegroundCleanupForeground1Path, Double cleanupForegroundCleanupForeground1BrushRadius, Double cleanupForegroundCleanupForeground1BrushPressure, Long cleanupForegroundCleanupForeground2Path, Double cleanupForegroundCleanupForeground2BrushRadius, Double cleanupForegroundCleanupForeground2BrushPressure, Long cleanupForegroundCleanupForeground3Path, Double cleanupForegroundCleanupForeground3BrushRadius, Double cleanupForegroundCleanupForeground3BrushPressure) {
        this.additionalBackgroundBackground1 = additionalBackgroundBackground1;
        this.additionalBackgroundBackground10 = additionalBackgroundBackground10;
        this.additionalBackgroundBackground2 = additionalBackgroundBackground2;
        this.additionalBackgroundBackground3 = additionalBackgroundBackground3;
        this.additionalBackgroundBackground4 = additionalBackgroundBackground4;
        this.additionalBackgroundBackground5 = additionalBackgroundBackground5;
        this.additionalBackgroundBackground6 = additionalBackgroundBackground6;
        this.additionalBackgroundBackground7 = additionalBackgroundBackground7;
        this.additionalBackgroundBackground8 = additionalBackgroundBackground8;
        this.additionalBackgroundBackground9 = additionalBackgroundBackground9;
        this.additionalForegroundForeground1 = additionalForegroundForeground1;
        this.additionalForegroundForeground10 = additionalForegroundForeground10;
        this.additionalForegroundForeground2 = additionalForegroundForeground2;
        this.additionalForegroundForeground3 = additionalForegroundForeground3;
        this.additionalForegroundForeground4 = additionalForegroundForeground4;
        this.additionalForegroundForeground5 = additionalForegroundForeground5;
        this.additionalForegroundForeground6 = additionalForegroundForeground6;
        this.additionalForegroundForeground7 = additionalForegroundForeground7;
        this.additionalForegroundForeground8 = additionalForegroundForeground8;
        this.additionalForegroundForeground9 = additionalForegroundForeground9;
        this.background = background;
        this.blendWithOriginal = null;
        this.cleanupBackgroundCleanupBackground10BrushPressure = null;
        this.cleanupBackgroundCleanupBackground10BrushRadius = null;
        this.cleanupBackgroundCleanupBackground10Path = null;
        this.cleanupBackgroundCleanupBackground1BrushPressure = null;
        this.cleanupBackgroundCleanupBackground1BrushRadius = null;
        this.cleanupBackgroundCleanupBackground1Path = null;
        this.cleanupBackgroundCleanupBackground2BrushPressure = null;
        this.cleanupBackgroundCleanupBackground2BrushRadius = null;
        this.cleanupBackgroundCleanupBackground2Path = null;
        this.cleanupBackgroundCleanupBackground3BrushPressure = null;
        this.cleanupBackgroundCleanupBackground3BrushRadius = null;
        this.cleanupBackgroundCleanupBackground3Path = null;
        this.cleanupBackgroundCleanupBackground4BrushPressure = null;
        this.cleanupBackgroundCleanupBackground4BrushRadius = null;
        this.cleanupBackgroundCleanupBackground4Path = null;
        this.cleanupBackgroundCleanupBackground5BrushPressure = null;
        this.cleanupBackgroundCleanupBackground5BrushRadius = null;
        this.cleanupBackgroundCleanupBackground5Path = null;
        this.cleanupBackgroundCleanupBackground6BrushPressure = null;
        this.cleanupBackgroundCleanupBackground6BrushRadius = null;
        this.cleanupBackgroundCleanupBackground6Path = null;
        this.cleanupBackgroundCleanupBackground7BrushPressure = null;
        this.cleanupBackgroundCleanupBackground7BrushRadius = null;
        this.cleanupBackgroundCleanupBackground7Path = null;
        this.cleanupBackgroundCleanupBackground8BrushPressure = null;
        this.cleanupBackgroundCleanupBackground8BrushRadius = null;
        this.cleanupBackgroundCleanupBackground8Path = null;
        this.cleanupBackgroundCleanupBackground9BrushPressure = null;
        this.cleanupBackgroundCleanupBackground9BrushRadius = null;
        this.cleanupBackgroundCleanupBackground9Path = null;
        this.cleanupForegroundCleanupForeground10BrushPressure = null;
        this.cleanupForegroundCleanupForeground10BrushRadius = null;
        this.cleanupForegroundCleanupForeground10Path = null;
        this.cleanupForegroundCleanupForeground1BrushPressure = cleanupForegroundCleanupForeground1BrushPressure;
        this.cleanupForegroundCleanupForeground1BrushRadius = cleanupForegroundCleanupForeground1BrushRadius;
        this.cleanupForegroundCleanupForeground1Path = cleanupForegroundCleanupForeground1Path;
        this.cleanupForegroundCleanupForeground2BrushPressure = cleanupForegroundCleanupForeground2BrushPressure;
        this.cleanupForegroundCleanupForeground2BrushRadius = cleanupForegroundCleanupForeground2BrushRadius;
        this.cleanupForegroundCleanupForeground2Path = cleanupForegroundCleanupForeground2Path;
        this.cleanupForegroundCleanupForeground3BrushPressure = cleanupForegroundCleanupForeground3BrushPressure;
        this.cleanupForegroundCleanupForeground3BrushRadius = cleanupForegroundCleanupForeground3BrushRadius;
        this.cleanupForegroundCleanupForeground3Path = cleanupForegroundCleanupForeground3Path;
        this.cleanupForegroundCleanupForeground4BrushPressure = null;
        this.cleanupForegroundCleanupForeground4BrushRadius = null;
        this.cleanupForegroundCleanupForeground4Path = null;
        this.cleanupForegroundCleanupForeground5BrushPressure = null;
        this.cleanupForegroundCleanupForeground5BrushRadius = null;
        this.cleanupForegroundCleanupForeground5Path = null;
        this.cleanupForegroundCleanupForeground6BrushPressure = null;
        this.cleanupForegroundCleanupForeground6BrushRadius = null;
        this.cleanupForegroundCleanupForeground6Path = null;
        this.cleanupForegroundCleanupForeground7BrushPressure = null;
        this.cleanupForegroundCleanupForeground7BrushRadius = null;
        this.cleanupForegroundCleanupForeground7Path = null;
        this.cleanupForegroundCleanupForeground8BrushPressure = null;
        this.cleanupForegroundCleanupForeground8BrushRadius = null;
        this.cleanupForegroundCleanupForeground8Path = null;
        this.cleanupForegroundCleanupForeground9BrushPressure = null;
        this.cleanupForegroundCleanupForeground9BrushRadius = null;
        this.cleanupForegroundCleanupForeground9Path = null;
        this.edgeFeather = null;
        this.edgeThin = null;
        this.edgeThreshold = null;
        this.foreground = foreground;
        this.invertExtraction = null;
        this.singleMaskHighlightRadius = null;
    }

    /**
     * Creates options for `CreateInnerOuterKeyOptions` with positional values.
     */
    public CreateInnerOuterKeyOptions(Long foreground, Long additionalForegroundForeground1, Long additionalForegroundForeground2, Long additionalForegroundForeground3, Long additionalForegroundForeground4, Long additionalForegroundForeground5, Long additionalForegroundForeground6, Long additionalForegroundForeground7, Long additionalForegroundForeground8, Long additionalForegroundForeground9, Long additionalForegroundForeground10, Long background, Long additionalBackgroundBackground1, Long additionalBackgroundBackground2, Long additionalBackgroundBackground3, Long additionalBackgroundBackground4, Long additionalBackgroundBackground5, Long additionalBackgroundBackground6, Long additionalBackgroundBackground7, Long additionalBackgroundBackground8, Long additionalBackgroundBackground9, Long additionalBackgroundBackground10, Long cleanupForegroundCleanupForeground1Path, Double cleanupForegroundCleanupForeground1BrushRadius, Double cleanupForegroundCleanupForeground1BrushPressure, Long cleanupForegroundCleanupForeground2Path, Double cleanupForegroundCleanupForeground2BrushRadius, Double cleanupForegroundCleanupForeground2BrushPressure, Long cleanupForegroundCleanupForeground3Path, Double cleanupForegroundCleanupForeground3BrushRadius, Double cleanupForegroundCleanupForeground3BrushPressure, Long cleanupForegroundCleanupForeground4Path) {
        this.additionalBackgroundBackground1 = additionalBackgroundBackground1;
        this.additionalBackgroundBackground10 = additionalBackgroundBackground10;
        this.additionalBackgroundBackground2 = additionalBackgroundBackground2;
        this.additionalBackgroundBackground3 = additionalBackgroundBackground3;
        this.additionalBackgroundBackground4 = additionalBackgroundBackground4;
        this.additionalBackgroundBackground5 = additionalBackgroundBackground5;
        this.additionalBackgroundBackground6 = additionalBackgroundBackground6;
        this.additionalBackgroundBackground7 = additionalBackgroundBackground7;
        this.additionalBackgroundBackground8 = additionalBackgroundBackground8;
        this.additionalBackgroundBackground9 = additionalBackgroundBackground9;
        this.additionalForegroundForeground1 = additionalForegroundForeground1;
        this.additionalForegroundForeground10 = additionalForegroundForeground10;
        this.additionalForegroundForeground2 = additionalForegroundForeground2;
        this.additionalForegroundForeground3 = additionalForegroundForeground3;
        this.additionalForegroundForeground4 = additionalForegroundForeground4;
        this.additionalForegroundForeground5 = additionalForegroundForeground5;
        this.additionalForegroundForeground6 = additionalForegroundForeground6;
        this.additionalForegroundForeground7 = additionalForegroundForeground7;
        this.additionalForegroundForeground8 = additionalForegroundForeground8;
        this.additionalForegroundForeground9 = additionalForegroundForeground9;
        this.background = background;
        this.blendWithOriginal = null;
        this.cleanupBackgroundCleanupBackground10BrushPressure = null;
        this.cleanupBackgroundCleanupBackground10BrushRadius = null;
        this.cleanupBackgroundCleanupBackground10Path = null;
        this.cleanupBackgroundCleanupBackground1BrushPressure = null;
        this.cleanupBackgroundCleanupBackground1BrushRadius = null;
        this.cleanupBackgroundCleanupBackground1Path = null;
        this.cleanupBackgroundCleanupBackground2BrushPressure = null;
        this.cleanupBackgroundCleanupBackground2BrushRadius = null;
        this.cleanupBackgroundCleanupBackground2Path = null;
        this.cleanupBackgroundCleanupBackground3BrushPressure = null;
        this.cleanupBackgroundCleanupBackground3BrushRadius = null;
        this.cleanupBackgroundCleanupBackground3Path = null;
        this.cleanupBackgroundCleanupBackground4BrushPressure = null;
        this.cleanupBackgroundCleanupBackground4BrushRadius = null;
        this.cleanupBackgroundCleanupBackground4Path = null;
        this.cleanupBackgroundCleanupBackground5BrushPressure = null;
        this.cleanupBackgroundCleanupBackground5BrushRadius = null;
        this.cleanupBackgroundCleanupBackground5Path = null;
        this.cleanupBackgroundCleanupBackground6BrushPressure = null;
        this.cleanupBackgroundCleanupBackground6BrushRadius = null;
        this.cleanupBackgroundCleanupBackground6Path = null;
        this.cleanupBackgroundCleanupBackground7BrushPressure = null;
        this.cleanupBackgroundCleanupBackground7BrushRadius = null;
        this.cleanupBackgroundCleanupBackground7Path = null;
        this.cleanupBackgroundCleanupBackground8BrushPressure = null;
        this.cleanupBackgroundCleanupBackground8BrushRadius = null;
        this.cleanupBackgroundCleanupBackground8Path = null;
        this.cleanupBackgroundCleanupBackground9BrushPressure = null;
        this.cleanupBackgroundCleanupBackground9BrushRadius = null;
        this.cleanupBackgroundCleanupBackground9Path = null;
        this.cleanupForegroundCleanupForeground10BrushPressure = null;
        this.cleanupForegroundCleanupForeground10BrushRadius = null;
        this.cleanupForegroundCleanupForeground10Path = null;
        this.cleanupForegroundCleanupForeground1BrushPressure = cleanupForegroundCleanupForeground1BrushPressure;
        this.cleanupForegroundCleanupForeground1BrushRadius = cleanupForegroundCleanupForeground1BrushRadius;
        this.cleanupForegroundCleanupForeground1Path = cleanupForegroundCleanupForeground1Path;
        this.cleanupForegroundCleanupForeground2BrushPressure = cleanupForegroundCleanupForeground2BrushPressure;
        this.cleanupForegroundCleanupForeground2BrushRadius = cleanupForegroundCleanupForeground2BrushRadius;
        this.cleanupForegroundCleanupForeground2Path = cleanupForegroundCleanupForeground2Path;
        this.cleanupForegroundCleanupForeground3BrushPressure = cleanupForegroundCleanupForeground3BrushPressure;
        this.cleanupForegroundCleanupForeground3BrushRadius = cleanupForegroundCleanupForeground3BrushRadius;
        this.cleanupForegroundCleanupForeground3Path = cleanupForegroundCleanupForeground3Path;
        this.cleanupForegroundCleanupForeground4BrushPressure = null;
        this.cleanupForegroundCleanupForeground4BrushRadius = null;
        this.cleanupForegroundCleanupForeground4Path = cleanupForegroundCleanupForeground4Path;
        this.cleanupForegroundCleanupForeground5BrushPressure = null;
        this.cleanupForegroundCleanupForeground5BrushRadius = null;
        this.cleanupForegroundCleanupForeground5Path = null;
        this.cleanupForegroundCleanupForeground6BrushPressure = null;
        this.cleanupForegroundCleanupForeground6BrushRadius = null;
        this.cleanupForegroundCleanupForeground6Path = null;
        this.cleanupForegroundCleanupForeground7BrushPressure = null;
        this.cleanupForegroundCleanupForeground7BrushRadius = null;
        this.cleanupForegroundCleanupForeground7Path = null;
        this.cleanupForegroundCleanupForeground8BrushPressure = null;
        this.cleanupForegroundCleanupForeground8BrushRadius = null;
        this.cleanupForegroundCleanupForeground8Path = null;
        this.cleanupForegroundCleanupForeground9BrushPressure = null;
        this.cleanupForegroundCleanupForeground9BrushRadius = null;
        this.cleanupForegroundCleanupForeground9Path = null;
        this.edgeFeather = null;
        this.edgeThin = null;
        this.edgeThreshold = null;
        this.foreground = foreground;
        this.invertExtraction = null;
        this.singleMaskHighlightRadius = null;
    }

    /**
     * Creates options for `CreateInnerOuterKeyOptions` with positional values.
     */
    public CreateInnerOuterKeyOptions(Long foreground, Long additionalForegroundForeground1, Long additionalForegroundForeground2, Long additionalForegroundForeground3, Long additionalForegroundForeground4, Long additionalForegroundForeground5, Long additionalForegroundForeground6, Long additionalForegroundForeground7, Long additionalForegroundForeground8, Long additionalForegroundForeground9, Long additionalForegroundForeground10, Long background, Long additionalBackgroundBackground1, Long additionalBackgroundBackground2, Long additionalBackgroundBackground3, Long additionalBackgroundBackground4, Long additionalBackgroundBackground5, Long additionalBackgroundBackground6, Long additionalBackgroundBackground7, Long additionalBackgroundBackground8, Long additionalBackgroundBackground9, Long additionalBackgroundBackground10, Long cleanupForegroundCleanupForeground1Path, Double cleanupForegroundCleanupForeground1BrushRadius, Double cleanupForegroundCleanupForeground1BrushPressure, Long cleanupForegroundCleanupForeground2Path, Double cleanupForegroundCleanupForeground2BrushRadius, Double cleanupForegroundCleanupForeground2BrushPressure, Long cleanupForegroundCleanupForeground3Path, Double cleanupForegroundCleanupForeground3BrushRadius, Double cleanupForegroundCleanupForeground3BrushPressure, Long cleanupForegroundCleanupForeground4Path, Double cleanupForegroundCleanupForeground4BrushRadius) {
        this.additionalBackgroundBackground1 = additionalBackgroundBackground1;
        this.additionalBackgroundBackground10 = additionalBackgroundBackground10;
        this.additionalBackgroundBackground2 = additionalBackgroundBackground2;
        this.additionalBackgroundBackground3 = additionalBackgroundBackground3;
        this.additionalBackgroundBackground4 = additionalBackgroundBackground4;
        this.additionalBackgroundBackground5 = additionalBackgroundBackground5;
        this.additionalBackgroundBackground6 = additionalBackgroundBackground6;
        this.additionalBackgroundBackground7 = additionalBackgroundBackground7;
        this.additionalBackgroundBackground8 = additionalBackgroundBackground8;
        this.additionalBackgroundBackground9 = additionalBackgroundBackground9;
        this.additionalForegroundForeground1 = additionalForegroundForeground1;
        this.additionalForegroundForeground10 = additionalForegroundForeground10;
        this.additionalForegroundForeground2 = additionalForegroundForeground2;
        this.additionalForegroundForeground3 = additionalForegroundForeground3;
        this.additionalForegroundForeground4 = additionalForegroundForeground4;
        this.additionalForegroundForeground5 = additionalForegroundForeground5;
        this.additionalForegroundForeground6 = additionalForegroundForeground6;
        this.additionalForegroundForeground7 = additionalForegroundForeground7;
        this.additionalForegroundForeground8 = additionalForegroundForeground8;
        this.additionalForegroundForeground9 = additionalForegroundForeground9;
        this.background = background;
        this.blendWithOriginal = null;
        this.cleanupBackgroundCleanupBackground10BrushPressure = null;
        this.cleanupBackgroundCleanupBackground10BrushRadius = null;
        this.cleanupBackgroundCleanupBackground10Path = null;
        this.cleanupBackgroundCleanupBackground1BrushPressure = null;
        this.cleanupBackgroundCleanupBackground1BrushRadius = null;
        this.cleanupBackgroundCleanupBackground1Path = null;
        this.cleanupBackgroundCleanupBackground2BrushPressure = null;
        this.cleanupBackgroundCleanupBackground2BrushRadius = null;
        this.cleanupBackgroundCleanupBackground2Path = null;
        this.cleanupBackgroundCleanupBackground3BrushPressure = null;
        this.cleanupBackgroundCleanupBackground3BrushRadius = null;
        this.cleanupBackgroundCleanupBackground3Path = null;
        this.cleanupBackgroundCleanupBackground4BrushPressure = null;
        this.cleanupBackgroundCleanupBackground4BrushRadius = null;
        this.cleanupBackgroundCleanupBackground4Path = null;
        this.cleanupBackgroundCleanupBackground5BrushPressure = null;
        this.cleanupBackgroundCleanupBackground5BrushRadius = null;
        this.cleanupBackgroundCleanupBackground5Path = null;
        this.cleanupBackgroundCleanupBackground6BrushPressure = null;
        this.cleanupBackgroundCleanupBackground6BrushRadius = null;
        this.cleanupBackgroundCleanupBackground6Path = null;
        this.cleanupBackgroundCleanupBackground7BrushPressure = null;
        this.cleanupBackgroundCleanupBackground7BrushRadius = null;
        this.cleanupBackgroundCleanupBackground7Path = null;
        this.cleanupBackgroundCleanupBackground8BrushPressure = null;
        this.cleanupBackgroundCleanupBackground8BrushRadius = null;
        this.cleanupBackgroundCleanupBackground8Path = null;
        this.cleanupBackgroundCleanupBackground9BrushPressure = null;
        this.cleanupBackgroundCleanupBackground9BrushRadius = null;
        this.cleanupBackgroundCleanupBackground9Path = null;
        this.cleanupForegroundCleanupForeground10BrushPressure = null;
        this.cleanupForegroundCleanupForeground10BrushRadius = null;
        this.cleanupForegroundCleanupForeground10Path = null;
        this.cleanupForegroundCleanupForeground1BrushPressure = cleanupForegroundCleanupForeground1BrushPressure;
        this.cleanupForegroundCleanupForeground1BrushRadius = cleanupForegroundCleanupForeground1BrushRadius;
        this.cleanupForegroundCleanupForeground1Path = cleanupForegroundCleanupForeground1Path;
        this.cleanupForegroundCleanupForeground2BrushPressure = cleanupForegroundCleanupForeground2BrushPressure;
        this.cleanupForegroundCleanupForeground2BrushRadius = cleanupForegroundCleanupForeground2BrushRadius;
        this.cleanupForegroundCleanupForeground2Path = cleanupForegroundCleanupForeground2Path;
        this.cleanupForegroundCleanupForeground3BrushPressure = cleanupForegroundCleanupForeground3BrushPressure;
        this.cleanupForegroundCleanupForeground3BrushRadius = cleanupForegroundCleanupForeground3BrushRadius;
        this.cleanupForegroundCleanupForeground3Path = cleanupForegroundCleanupForeground3Path;
        this.cleanupForegroundCleanupForeground4BrushPressure = null;
        this.cleanupForegroundCleanupForeground4BrushRadius = cleanupForegroundCleanupForeground4BrushRadius;
        this.cleanupForegroundCleanupForeground4Path = cleanupForegroundCleanupForeground4Path;
        this.cleanupForegroundCleanupForeground5BrushPressure = null;
        this.cleanupForegroundCleanupForeground5BrushRadius = null;
        this.cleanupForegroundCleanupForeground5Path = null;
        this.cleanupForegroundCleanupForeground6BrushPressure = null;
        this.cleanupForegroundCleanupForeground6BrushRadius = null;
        this.cleanupForegroundCleanupForeground6Path = null;
        this.cleanupForegroundCleanupForeground7BrushPressure = null;
        this.cleanupForegroundCleanupForeground7BrushRadius = null;
        this.cleanupForegroundCleanupForeground7Path = null;
        this.cleanupForegroundCleanupForeground8BrushPressure = null;
        this.cleanupForegroundCleanupForeground8BrushRadius = null;
        this.cleanupForegroundCleanupForeground8Path = null;
        this.cleanupForegroundCleanupForeground9BrushPressure = null;
        this.cleanupForegroundCleanupForeground9BrushRadius = null;
        this.cleanupForegroundCleanupForeground9Path = null;
        this.edgeFeather = null;
        this.edgeThin = null;
        this.edgeThreshold = null;
        this.foreground = foreground;
        this.invertExtraction = null;
        this.singleMaskHighlightRadius = null;
    }

    /**
     * Creates options for `CreateInnerOuterKeyOptions` with positional values.
     */
    public CreateInnerOuterKeyOptions(Long foreground, Long additionalForegroundForeground1, Long additionalForegroundForeground2, Long additionalForegroundForeground3, Long additionalForegroundForeground4, Long additionalForegroundForeground5, Long additionalForegroundForeground6, Long additionalForegroundForeground7, Long additionalForegroundForeground8, Long additionalForegroundForeground9, Long additionalForegroundForeground10, Long background, Long additionalBackgroundBackground1, Long additionalBackgroundBackground2, Long additionalBackgroundBackground3, Long additionalBackgroundBackground4, Long additionalBackgroundBackground5, Long additionalBackgroundBackground6, Long additionalBackgroundBackground7, Long additionalBackgroundBackground8, Long additionalBackgroundBackground9, Long additionalBackgroundBackground10, Long cleanupForegroundCleanupForeground1Path, Double cleanupForegroundCleanupForeground1BrushRadius, Double cleanupForegroundCleanupForeground1BrushPressure, Long cleanupForegroundCleanupForeground2Path, Double cleanupForegroundCleanupForeground2BrushRadius, Double cleanupForegroundCleanupForeground2BrushPressure, Long cleanupForegroundCleanupForeground3Path, Double cleanupForegroundCleanupForeground3BrushRadius, Double cleanupForegroundCleanupForeground3BrushPressure, Long cleanupForegroundCleanupForeground4Path, Double cleanupForegroundCleanupForeground4BrushRadius, Double cleanupForegroundCleanupForeground4BrushPressure) {
        this.additionalBackgroundBackground1 = additionalBackgroundBackground1;
        this.additionalBackgroundBackground10 = additionalBackgroundBackground10;
        this.additionalBackgroundBackground2 = additionalBackgroundBackground2;
        this.additionalBackgroundBackground3 = additionalBackgroundBackground3;
        this.additionalBackgroundBackground4 = additionalBackgroundBackground4;
        this.additionalBackgroundBackground5 = additionalBackgroundBackground5;
        this.additionalBackgroundBackground6 = additionalBackgroundBackground6;
        this.additionalBackgroundBackground7 = additionalBackgroundBackground7;
        this.additionalBackgroundBackground8 = additionalBackgroundBackground8;
        this.additionalBackgroundBackground9 = additionalBackgroundBackground9;
        this.additionalForegroundForeground1 = additionalForegroundForeground1;
        this.additionalForegroundForeground10 = additionalForegroundForeground10;
        this.additionalForegroundForeground2 = additionalForegroundForeground2;
        this.additionalForegroundForeground3 = additionalForegroundForeground3;
        this.additionalForegroundForeground4 = additionalForegroundForeground4;
        this.additionalForegroundForeground5 = additionalForegroundForeground5;
        this.additionalForegroundForeground6 = additionalForegroundForeground6;
        this.additionalForegroundForeground7 = additionalForegroundForeground7;
        this.additionalForegroundForeground8 = additionalForegroundForeground8;
        this.additionalForegroundForeground9 = additionalForegroundForeground9;
        this.background = background;
        this.blendWithOriginal = null;
        this.cleanupBackgroundCleanupBackground10BrushPressure = null;
        this.cleanupBackgroundCleanupBackground10BrushRadius = null;
        this.cleanupBackgroundCleanupBackground10Path = null;
        this.cleanupBackgroundCleanupBackground1BrushPressure = null;
        this.cleanupBackgroundCleanupBackground1BrushRadius = null;
        this.cleanupBackgroundCleanupBackground1Path = null;
        this.cleanupBackgroundCleanupBackground2BrushPressure = null;
        this.cleanupBackgroundCleanupBackground2BrushRadius = null;
        this.cleanupBackgroundCleanupBackground2Path = null;
        this.cleanupBackgroundCleanupBackground3BrushPressure = null;
        this.cleanupBackgroundCleanupBackground3BrushRadius = null;
        this.cleanupBackgroundCleanupBackground3Path = null;
        this.cleanupBackgroundCleanupBackground4BrushPressure = null;
        this.cleanupBackgroundCleanupBackground4BrushRadius = null;
        this.cleanupBackgroundCleanupBackground4Path = null;
        this.cleanupBackgroundCleanupBackground5BrushPressure = null;
        this.cleanupBackgroundCleanupBackground5BrushRadius = null;
        this.cleanupBackgroundCleanupBackground5Path = null;
        this.cleanupBackgroundCleanupBackground6BrushPressure = null;
        this.cleanupBackgroundCleanupBackground6BrushRadius = null;
        this.cleanupBackgroundCleanupBackground6Path = null;
        this.cleanupBackgroundCleanupBackground7BrushPressure = null;
        this.cleanupBackgroundCleanupBackground7BrushRadius = null;
        this.cleanupBackgroundCleanupBackground7Path = null;
        this.cleanupBackgroundCleanupBackground8BrushPressure = null;
        this.cleanupBackgroundCleanupBackground8BrushRadius = null;
        this.cleanupBackgroundCleanupBackground8Path = null;
        this.cleanupBackgroundCleanupBackground9BrushPressure = null;
        this.cleanupBackgroundCleanupBackground9BrushRadius = null;
        this.cleanupBackgroundCleanupBackground9Path = null;
        this.cleanupForegroundCleanupForeground10BrushPressure = null;
        this.cleanupForegroundCleanupForeground10BrushRadius = null;
        this.cleanupForegroundCleanupForeground10Path = null;
        this.cleanupForegroundCleanupForeground1BrushPressure = cleanupForegroundCleanupForeground1BrushPressure;
        this.cleanupForegroundCleanupForeground1BrushRadius = cleanupForegroundCleanupForeground1BrushRadius;
        this.cleanupForegroundCleanupForeground1Path = cleanupForegroundCleanupForeground1Path;
        this.cleanupForegroundCleanupForeground2BrushPressure = cleanupForegroundCleanupForeground2BrushPressure;
        this.cleanupForegroundCleanupForeground2BrushRadius = cleanupForegroundCleanupForeground2BrushRadius;
        this.cleanupForegroundCleanupForeground2Path = cleanupForegroundCleanupForeground2Path;
        this.cleanupForegroundCleanupForeground3BrushPressure = cleanupForegroundCleanupForeground3BrushPressure;
        this.cleanupForegroundCleanupForeground3BrushRadius = cleanupForegroundCleanupForeground3BrushRadius;
        this.cleanupForegroundCleanupForeground3Path = cleanupForegroundCleanupForeground3Path;
        this.cleanupForegroundCleanupForeground4BrushPressure = cleanupForegroundCleanupForeground4BrushPressure;
        this.cleanupForegroundCleanupForeground4BrushRadius = cleanupForegroundCleanupForeground4BrushRadius;
        this.cleanupForegroundCleanupForeground4Path = cleanupForegroundCleanupForeground4Path;
        this.cleanupForegroundCleanupForeground5BrushPressure = null;
        this.cleanupForegroundCleanupForeground5BrushRadius = null;
        this.cleanupForegroundCleanupForeground5Path = null;
        this.cleanupForegroundCleanupForeground6BrushPressure = null;
        this.cleanupForegroundCleanupForeground6BrushRadius = null;
        this.cleanupForegroundCleanupForeground6Path = null;
        this.cleanupForegroundCleanupForeground7BrushPressure = null;
        this.cleanupForegroundCleanupForeground7BrushRadius = null;
        this.cleanupForegroundCleanupForeground7Path = null;
        this.cleanupForegroundCleanupForeground8BrushPressure = null;
        this.cleanupForegroundCleanupForeground8BrushRadius = null;
        this.cleanupForegroundCleanupForeground8Path = null;
        this.cleanupForegroundCleanupForeground9BrushPressure = null;
        this.cleanupForegroundCleanupForeground9BrushRadius = null;
        this.cleanupForegroundCleanupForeground9Path = null;
        this.edgeFeather = null;
        this.edgeThin = null;
        this.edgeThreshold = null;
        this.foreground = foreground;
        this.invertExtraction = null;
        this.singleMaskHighlightRadius = null;
    }

    /**
     * Creates options for `CreateInnerOuterKeyOptions` with positional values.
     */
    public CreateInnerOuterKeyOptions(Long foreground, Long additionalForegroundForeground1, Long additionalForegroundForeground2, Long additionalForegroundForeground3, Long additionalForegroundForeground4, Long additionalForegroundForeground5, Long additionalForegroundForeground6, Long additionalForegroundForeground7, Long additionalForegroundForeground8, Long additionalForegroundForeground9, Long additionalForegroundForeground10, Long background, Long additionalBackgroundBackground1, Long additionalBackgroundBackground2, Long additionalBackgroundBackground3, Long additionalBackgroundBackground4, Long additionalBackgroundBackground5, Long additionalBackgroundBackground6, Long additionalBackgroundBackground7, Long additionalBackgroundBackground8, Long additionalBackgroundBackground9, Long additionalBackgroundBackground10, Long cleanupForegroundCleanupForeground1Path, Double cleanupForegroundCleanupForeground1BrushRadius, Double cleanupForegroundCleanupForeground1BrushPressure, Long cleanupForegroundCleanupForeground2Path, Double cleanupForegroundCleanupForeground2BrushRadius, Double cleanupForegroundCleanupForeground2BrushPressure, Long cleanupForegroundCleanupForeground3Path, Double cleanupForegroundCleanupForeground3BrushRadius, Double cleanupForegroundCleanupForeground3BrushPressure, Long cleanupForegroundCleanupForeground4Path, Double cleanupForegroundCleanupForeground4BrushRadius, Double cleanupForegroundCleanupForeground4BrushPressure, Long cleanupForegroundCleanupForeground5Path) {
        this.additionalBackgroundBackground1 = additionalBackgroundBackground1;
        this.additionalBackgroundBackground10 = additionalBackgroundBackground10;
        this.additionalBackgroundBackground2 = additionalBackgroundBackground2;
        this.additionalBackgroundBackground3 = additionalBackgroundBackground3;
        this.additionalBackgroundBackground4 = additionalBackgroundBackground4;
        this.additionalBackgroundBackground5 = additionalBackgroundBackground5;
        this.additionalBackgroundBackground6 = additionalBackgroundBackground6;
        this.additionalBackgroundBackground7 = additionalBackgroundBackground7;
        this.additionalBackgroundBackground8 = additionalBackgroundBackground8;
        this.additionalBackgroundBackground9 = additionalBackgroundBackground9;
        this.additionalForegroundForeground1 = additionalForegroundForeground1;
        this.additionalForegroundForeground10 = additionalForegroundForeground10;
        this.additionalForegroundForeground2 = additionalForegroundForeground2;
        this.additionalForegroundForeground3 = additionalForegroundForeground3;
        this.additionalForegroundForeground4 = additionalForegroundForeground4;
        this.additionalForegroundForeground5 = additionalForegroundForeground5;
        this.additionalForegroundForeground6 = additionalForegroundForeground6;
        this.additionalForegroundForeground7 = additionalForegroundForeground7;
        this.additionalForegroundForeground8 = additionalForegroundForeground8;
        this.additionalForegroundForeground9 = additionalForegroundForeground9;
        this.background = background;
        this.blendWithOriginal = null;
        this.cleanupBackgroundCleanupBackground10BrushPressure = null;
        this.cleanupBackgroundCleanupBackground10BrushRadius = null;
        this.cleanupBackgroundCleanupBackground10Path = null;
        this.cleanupBackgroundCleanupBackground1BrushPressure = null;
        this.cleanupBackgroundCleanupBackground1BrushRadius = null;
        this.cleanupBackgroundCleanupBackground1Path = null;
        this.cleanupBackgroundCleanupBackground2BrushPressure = null;
        this.cleanupBackgroundCleanupBackground2BrushRadius = null;
        this.cleanupBackgroundCleanupBackground2Path = null;
        this.cleanupBackgroundCleanupBackground3BrushPressure = null;
        this.cleanupBackgroundCleanupBackground3BrushRadius = null;
        this.cleanupBackgroundCleanupBackground3Path = null;
        this.cleanupBackgroundCleanupBackground4BrushPressure = null;
        this.cleanupBackgroundCleanupBackground4BrushRadius = null;
        this.cleanupBackgroundCleanupBackground4Path = null;
        this.cleanupBackgroundCleanupBackground5BrushPressure = null;
        this.cleanupBackgroundCleanupBackground5BrushRadius = null;
        this.cleanupBackgroundCleanupBackground5Path = null;
        this.cleanupBackgroundCleanupBackground6BrushPressure = null;
        this.cleanupBackgroundCleanupBackground6BrushRadius = null;
        this.cleanupBackgroundCleanupBackground6Path = null;
        this.cleanupBackgroundCleanupBackground7BrushPressure = null;
        this.cleanupBackgroundCleanupBackground7BrushRadius = null;
        this.cleanupBackgroundCleanupBackground7Path = null;
        this.cleanupBackgroundCleanupBackground8BrushPressure = null;
        this.cleanupBackgroundCleanupBackground8BrushRadius = null;
        this.cleanupBackgroundCleanupBackground8Path = null;
        this.cleanupBackgroundCleanupBackground9BrushPressure = null;
        this.cleanupBackgroundCleanupBackground9BrushRadius = null;
        this.cleanupBackgroundCleanupBackground9Path = null;
        this.cleanupForegroundCleanupForeground10BrushPressure = null;
        this.cleanupForegroundCleanupForeground10BrushRadius = null;
        this.cleanupForegroundCleanupForeground10Path = null;
        this.cleanupForegroundCleanupForeground1BrushPressure = cleanupForegroundCleanupForeground1BrushPressure;
        this.cleanupForegroundCleanupForeground1BrushRadius = cleanupForegroundCleanupForeground1BrushRadius;
        this.cleanupForegroundCleanupForeground1Path = cleanupForegroundCleanupForeground1Path;
        this.cleanupForegroundCleanupForeground2BrushPressure = cleanupForegroundCleanupForeground2BrushPressure;
        this.cleanupForegroundCleanupForeground2BrushRadius = cleanupForegroundCleanupForeground2BrushRadius;
        this.cleanupForegroundCleanupForeground2Path = cleanupForegroundCleanupForeground2Path;
        this.cleanupForegroundCleanupForeground3BrushPressure = cleanupForegroundCleanupForeground3BrushPressure;
        this.cleanupForegroundCleanupForeground3BrushRadius = cleanupForegroundCleanupForeground3BrushRadius;
        this.cleanupForegroundCleanupForeground3Path = cleanupForegroundCleanupForeground3Path;
        this.cleanupForegroundCleanupForeground4BrushPressure = cleanupForegroundCleanupForeground4BrushPressure;
        this.cleanupForegroundCleanupForeground4BrushRadius = cleanupForegroundCleanupForeground4BrushRadius;
        this.cleanupForegroundCleanupForeground4Path = cleanupForegroundCleanupForeground4Path;
        this.cleanupForegroundCleanupForeground5BrushPressure = null;
        this.cleanupForegroundCleanupForeground5BrushRadius = null;
        this.cleanupForegroundCleanupForeground5Path = cleanupForegroundCleanupForeground5Path;
        this.cleanupForegroundCleanupForeground6BrushPressure = null;
        this.cleanupForegroundCleanupForeground6BrushRadius = null;
        this.cleanupForegroundCleanupForeground6Path = null;
        this.cleanupForegroundCleanupForeground7BrushPressure = null;
        this.cleanupForegroundCleanupForeground7BrushRadius = null;
        this.cleanupForegroundCleanupForeground7Path = null;
        this.cleanupForegroundCleanupForeground8BrushPressure = null;
        this.cleanupForegroundCleanupForeground8BrushRadius = null;
        this.cleanupForegroundCleanupForeground8Path = null;
        this.cleanupForegroundCleanupForeground9BrushPressure = null;
        this.cleanupForegroundCleanupForeground9BrushRadius = null;
        this.cleanupForegroundCleanupForeground9Path = null;
        this.edgeFeather = null;
        this.edgeThin = null;
        this.edgeThreshold = null;
        this.foreground = foreground;
        this.invertExtraction = null;
        this.singleMaskHighlightRadius = null;
    }

    /**
     * Creates options for `CreateInnerOuterKeyOptions` with positional values.
     */
    public CreateInnerOuterKeyOptions(Long foreground, Long additionalForegroundForeground1, Long additionalForegroundForeground2, Long additionalForegroundForeground3, Long additionalForegroundForeground4, Long additionalForegroundForeground5, Long additionalForegroundForeground6, Long additionalForegroundForeground7, Long additionalForegroundForeground8, Long additionalForegroundForeground9, Long additionalForegroundForeground10, Long background, Long additionalBackgroundBackground1, Long additionalBackgroundBackground2, Long additionalBackgroundBackground3, Long additionalBackgroundBackground4, Long additionalBackgroundBackground5, Long additionalBackgroundBackground6, Long additionalBackgroundBackground7, Long additionalBackgroundBackground8, Long additionalBackgroundBackground9, Long additionalBackgroundBackground10, Long cleanupForegroundCleanupForeground1Path, Double cleanupForegroundCleanupForeground1BrushRadius, Double cleanupForegroundCleanupForeground1BrushPressure, Long cleanupForegroundCleanupForeground2Path, Double cleanupForegroundCleanupForeground2BrushRadius, Double cleanupForegroundCleanupForeground2BrushPressure, Long cleanupForegroundCleanupForeground3Path, Double cleanupForegroundCleanupForeground3BrushRadius, Double cleanupForegroundCleanupForeground3BrushPressure, Long cleanupForegroundCleanupForeground4Path, Double cleanupForegroundCleanupForeground4BrushRadius, Double cleanupForegroundCleanupForeground4BrushPressure, Long cleanupForegroundCleanupForeground5Path, Double cleanupForegroundCleanupForeground5BrushRadius) {
        this.additionalBackgroundBackground1 = additionalBackgroundBackground1;
        this.additionalBackgroundBackground10 = additionalBackgroundBackground10;
        this.additionalBackgroundBackground2 = additionalBackgroundBackground2;
        this.additionalBackgroundBackground3 = additionalBackgroundBackground3;
        this.additionalBackgroundBackground4 = additionalBackgroundBackground4;
        this.additionalBackgroundBackground5 = additionalBackgroundBackground5;
        this.additionalBackgroundBackground6 = additionalBackgroundBackground6;
        this.additionalBackgroundBackground7 = additionalBackgroundBackground7;
        this.additionalBackgroundBackground8 = additionalBackgroundBackground8;
        this.additionalBackgroundBackground9 = additionalBackgroundBackground9;
        this.additionalForegroundForeground1 = additionalForegroundForeground1;
        this.additionalForegroundForeground10 = additionalForegroundForeground10;
        this.additionalForegroundForeground2 = additionalForegroundForeground2;
        this.additionalForegroundForeground3 = additionalForegroundForeground3;
        this.additionalForegroundForeground4 = additionalForegroundForeground4;
        this.additionalForegroundForeground5 = additionalForegroundForeground5;
        this.additionalForegroundForeground6 = additionalForegroundForeground6;
        this.additionalForegroundForeground7 = additionalForegroundForeground7;
        this.additionalForegroundForeground8 = additionalForegroundForeground8;
        this.additionalForegroundForeground9 = additionalForegroundForeground9;
        this.background = background;
        this.blendWithOriginal = null;
        this.cleanupBackgroundCleanupBackground10BrushPressure = null;
        this.cleanupBackgroundCleanupBackground10BrushRadius = null;
        this.cleanupBackgroundCleanupBackground10Path = null;
        this.cleanupBackgroundCleanupBackground1BrushPressure = null;
        this.cleanupBackgroundCleanupBackground1BrushRadius = null;
        this.cleanupBackgroundCleanupBackground1Path = null;
        this.cleanupBackgroundCleanupBackground2BrushPressure = null;
        this.cleanupBackgroundCleanupBackground2BrushRadius = null;
        this.cleanupBackgroundCleanupBackground2Path = null;
        this.cleanupBackgroundCleanupBackground3BrushPressure = null;
        this.cleanupBackgroundCleanupBackground3BrushRadius = null;
        this.cleanupBackgroundCleanupBackground3Path = null;
        this.cleanupBackgroundCleanupBackground4BrushPressure = null;
        this.cleanupBackgroundCleanupBackground4BrushRadius = null;
        this.cleanupBackgroundCleanupBackground4Path = null;
        this.cleanupBackgroundCleanupBackground5BrushPressure = null;
        this.cleanupBackgroundCleanupBackground5BrushRadius = null;
        this.cleanupBackgroundCleanupBackground5Path = null;
        this.cleanupBackgroundCleanupBackground6BrushPressure = null;
        this.cleanupBackgroundCleanupBackground6BrushRadius = null;
        this.cleanupBackgroundCleanupBackground6Path = null;
        this.cleanupBackgroundCleanupBackground7BrushPressure = null;
        this.cleanupBackgroundCleanupBackground7BrushRadius = null;
        this.cleanupBackgroundCleanupBackground7Path = null;
        this.cleanupBackgroundCleanupBackground8BrushPressure = null;
        this.cleanupBackgroundCleanupBackground8BrushRadius = null;
        this.cleanupBackgroundCleanupBackground8Path = null;
        this.cleanupBackgroundCleanupBackground9BrushPressure = null;
        this.cleanupBackgroundCleanupBackground9BrushRadius = null;
        this.cleanupBackgroundCleanupBackground9Path = null;
        this.cleanupForegroundCleanupForeground10BrushPressure = null;
        this.cleanupForegroundCleanupForeground10BrushRadius = null;
        this.cleanupForegroundCleanupForeground10Path = null;
        this.cleanupForegroundCleanupForeground1BrushPressure = cleanupForegroundCleanupForeground1BrushPressure;
        this.cleanupForegroundCleanupForeground1BrushRadius = cleanupForegroundCleanupForeground1BrushRadius;
        this.cleanupForegroundCleanupForeground1Path = cleanupForegroundCleanupForeground1Path;
        this.cleanupForegroundCleanupForeground2BrushPressure = cleanupForegroundCleanupForeground2BrushPressure;
        this.cleanupForegroundCleanupForeground2BrushRadius = cleanupForegroundCleanupForeground2BrushRadius;
        this.cleanupForegroundCleanupForeground2Path = cleanupForegroundCleanupForeground2Path;
        this.cleanupForegroundCleanupForeground3BrushPressure = cleanupForegroundCleanupForeground3BrushPressure;
        this.cleanupForegroundCleanupForeground3BrushRadius = cleanupForegroundCleanupForeground3BrushRadius;
        this.cleanupForegroundCleanupForeground3Path = cleanupForegroundCleanupForeground3Path;
        this.cleanupForegroundCleanupForeground4BrushPressure = cleanupForegroundCleanupForeground4BrushPressure;
        this.cleanupForegroundCleanupForeground4BrushRadius = cleanupForegroundCleanupForeground4BrushRadius;
        this.cleanupForegroundCleanupForeground4Path = cleanupForegroundCleanupForeground4Path;
        this.cleanupForegroundCleanupForeground5BrushPressure = null;
        this.cleanupForegroundCleanupForeground5BrushRadius = cleanupForegroundCleanupForeground5BrushRadius;
        this.cleanupForegroundCleanupForeground5Path = cleanupForegroundCleanupForeground5Path;
        this.cleanupForegroundCleanupForeground6BrushPressure = null;
        this.cleanupForegroundCleanupForeground6BrushRadius = null;
        this.cleanupForegroundCleanupForeground6Path = null;
        this.cleanupForegroundCleanupForeground7BrushPressure = null;
        this.cleanupForegroundCleanupForeground7BrushRadius = null;
        this.cleanupForegroundCleanupForeground7Path = null;
        this.cleanupForegroundCleanupForeground8BrushPressure = null;
        this.cleanupForegroundCleanupForeground8BrushRadius = null;
        this.cleanupForegroundCleanupForeground8Path = null;
        this.cleanupForegroundCleanupForeground9BrushPressure = null;
        this.cleanupForegroundCleanupForeground9BrushRadius = null;
        this.cleanupForegroundCleanupForeground9Path = null;
        this.edgeFeather = null;
        this.edgeThin = null;
        this.edgeThreshold = null;
        this.foreground = foreground;
        this.invertExtraction = null;
        this.singleMaskHighlightRadius = null;
    }

    /**
     * Creates options for `CreateInnerOuterKeyOptions` with positional values.
     */
    public CreateInnerOuterKeyOptions(Long foreground, Long additionalForegroundForeground1, Long additionalForegroundForeground2, Long additionalForegroundForeground3, Long additionalForegroundForeground4, Long additionalForegroundForeground5, Long additionalForegroundForeground6, Long additionalForegroundForeground7, Long additionalForegroundForeground8, Long additionalForegroundForeground9, Long additionalForegroundForeground10, Long background, Long additionalBackgroundBackground1, Long additionalBackgroundBackground2, Long additionalBackgroundBackground3, Long additionalBackgroundBackground4, Long additionalBackgroundBackground5, Long additionalBackgroundBackground6, Long additionalBackgroundBackground7, Long additionalBackgroundBackground8, Long additionalBackgroundBackground9, Long additionalBackgroundBackground10, Long cleanupForegroundCleanupForeground1Path, Double cleanupForegroundCleanupForeground1BrushRadius, Double cleanupForegroundCleanupForeground1BrushPressure, Long cleanupForegroundCleanupForeground2Path, Double cleanupForegroundCleanupForeground2BrushRadius, Double cleanupForegroundCleanupForeground2BrushPressure, Long cleanupForegroundCleanupForeground3Path, Double cleanupForegroundCleanupForeground3BrushRadius, Double cleanupForegroundCleanupForeground3BrushPressure, Long cleanupForegroundCleanupForeground4Path, Double cleanupForegroundCleanupForeground4BrushRadius, Double cleanupForegroundCleanupForeground4BrushPressure, Long cleanupForegroundCleanupForeground5Path, Double cleanupForegroundCleanupForeground5BrushRadius, Double cleanupForegroundCleanupForeground5BrushPressure) {
        this.additionalBackgroundBackground1 = additionalBackgroundBackground1;
        this.additionalBackgroundBackground10 = additionalBackgroundBackground10;
        this.additionalBackgroundBackground2 = additionalBackgroundBackground2;
        this.additionalBackgroundBackground3 = additionalBackgroundBackground3;
        this.additionalBackgroundBackground4 = additionalBackgroundBackground4;
        this.additionalBackgroundBackground5 = additionalBackgroundBackground5;
        this.additionalBackgroundBackground6 = additionalBackgroundBackground6;
        this.additionalBackgroundBackground7 = additionalBackgroundBackground7;
        this.additionalBackgroundBackground8 = additionalBackgroundBackground8;
        this.additionalBackgroundBackground9 = additionalBackgroundBackground9;
        this.additionalForegroundForeground1 = additionalForegroundForeground1;
        this.additionalForegroundForeground10 = additionalForegroundForeground10;
        this.additionalForegroundForeground2 = additionalForegroundForeground2;
        this.additionalForegroundForeground3 = additionalForegroundForeground3;
        this.additionalForegroundForeground4 = additionalForegroundForeground4;
        this.additionalForegroundForeground5 = additionalForegroundForeground5;
        this.additionalForegroundForeground6 = additionalForegroundForeground6;
        this.additionalForegroundForeground7 = additionalForegroundForeground7;
        this.additionalForegroundForeground8 = additionalForegroundForeground8;
        this.additionalForegroundForeground9 = additionalForegroundForeground9;
        this.background = background;
        this.blendWithOriginal = null;
        this.cleanupBackgroundCleanupBackground10BrushPressure = null;
        this.cleanupBackgroundCleanupBackground10BrushRadius = null;
        this.cleanupBackgroundCleanupBackground10Path = null;
        this.cleanupBackgroundCleanupBackground1BrushPressure = null;
        this.cleanupBackgroundCleanupBackground1BrushRadius = null;
        this.cleanupBackgroundCleanupBackground1Path = null;
        this.cleanupBackgroundCleanupBackground2BrushPressure = null;
        this.cleanupBackgroundCleanupBackground2BrushRadius = null;
        this.cleanupBackgroundCleanupBackground2Path = null;
        this.cleanupBackgroundCleanupBackground3BrushPressure = null;
        this.cleanupBackgroundCleanupBackground3BrushRadius = null;
        this.cleanupBackgroundCleanupBackground3Path = null;
        this.cleanupBackgroundCleanupBackground4BrushPressure = null;
        this.cleanupBackgroundCleanupBackground4BrushRadius = null;
        this.cleanupBackgroundCleanupBackground4Path = null;
        this.cleanupBackgroundCleanupBackground5BrushPressure = null;
        this.cleanupBackgroundCleanupBackground5BrushRadius = null;
        this.cleanupBackgroundCleanupBackground5Path = null;
        this.cleanupBackgroundCleanupBackground6BrushPressure = null;
        this.cleanupBackgroundCleanupBackground6BrushRadius = null;
        this.cleanupBackgroundCleanupBackground6Path = null;
        this.cleanupBackgroundCleanupBackground7BrushPressure = null;
        this.cleanupBackgroundCleanupBackground7BrushRadius = null;
        this.cleanupBackgroundCleanupBackground7Path = null;
        this.cleanupBackgroundCleanupBackground8BrushPressure = null;
        this.cleanupBackgroundCleanupBackground8BrushRadius = null;
        this.cleanupBackgroundCleanupBackground8Path = null;
        this.cleanupBackgroundCleanupBackground9BrushPressure = null;
        this.cleanupBackgroundCleanupBackground9BrushRadius = null;
        this.cleanupBackgroundCleanupBackground9Path = null;
        this.cleanupForegroundCleanupForeground10BrushPressure = null;
        this.cleanupForegroundCleanupForeground10BrushRadius = null;
        this.cleanupForegroundCleanupForeground10Path = null;
        this.cleanupForegroundCleanupForeground1BrushPressure = cleanupForegroundCleanupForeground1BrushPressure;
        this.cleanupForegroundCleanupForeground1BrushRadius = cleanupForegroundCleanupForeground1BrushRadius;
        this.cleanupForegroundCleanupForeground1Path = cleanupForegroundCleanupForeground1Path;
        this.cleanupForegroundCleanupForeground2BrushPressure = cleanupForegroundCleanupForeground2BrushPressure;
        this.cleanupForegroundCleanupForeground2BrushRadius = cleanupForegroundCleanupForeground2BrushRadius;
        this.cleanupForegroundCleanupForeground2Path = cleanupForegroundCleanupForeground2Path;
        this.cleanupForegroundCleanupForeground3BrushPressure = cleanupForegroundCleanupForeground3BrushPressure;
        this.cleanupForegroundCleanupForeground3BrushRadius = cleanupForegroundCleanupForeground3BrushRadius;
        this.cleanupForegroundCleanupForeground3Path = cleanupForegroundCleanupForeground3Path;
        this.cleanupForegroundCleanupForeground4BrushPressure = cleanupForegroundCleanupForeground4BrushPressure;
        this.cleanupForegroundCleanupForeground4BrushRadius = cleanupForegroundCleanupForeground4BrushRadius;
        this.cleanupForegroundCleanupForeground4Path = cleanupForegroundCleanupForeground4Path;
        this.cleanupForegroundCleanupForeground5BrushPressure = cleanupForegroundCleanupForeground5BrushPressure;
        this.cleanupForegroundCleanupForeground5BrushRadius = cleanupForegroundCleanupForeground5BrushRadius;
        this.cleanupForegroundCleanupForeground5Path = cleanupForegroundCleanupForeground5Path;
        this.cleanupForegroundCleanupForeground6BrushPressure = null;
        this.cleanupForegroundCleanupForeground6BrushRadius = null;
        this.cleanupForegroundCleanupForeground6Path = null;
        this.cleanupForegroundCleanupForeground7BrushPressure = null;
        this.cleanupForegroundCleanupForeground7BrushRadius = null;
        this.cleanupForegroundCleanupForeground7Path = null;
        this.cleanupForegroundCleanupForeground8BrushPressure = null;
        this.cleanupForegroundCleanupForeground8BrushRadius = null;
        this.cleanupForegroundCleanupForeground8Path = null;
        this.cleanupForegroundCleanupForeground9BrushPressure = null;
        this.cleanupForegroundCleanupForeground9BrushRadius = null;
        this.cleanupForegroundCleanupForeground9Path = null;
        this.edgeFeather = null;
        this.edgeThin = null;
        this.edgeThreshold = null;
        this.foreground = foreground;
        this.invertExtraction = null;
        this.singleMaskHighlightRadius = null;
    }

    /**
     * Creates options for `CreateInnerOuterKeyOptions` with positional values.
     */
    public CreateInnerOuterKeyOptions(Long foreground, Long additionalForegroundForeground1, Long additionalForegroundForeground2, Long additionalForegroundForeground3, Long additionalForegroundForeground4, Long additionalForegroundForeground5, Long additionalForegroundForeground6, Long additionalForegroundForeground7, Long additionalForegroundForeground8, Long additionalForegroundForeground9, Long additionalForegroundForeground10, Long background, Long additionalBackgroundBackground1, Long additionalBackgroundBackground2, Long additionalBackgroundBackground3, Long additionalBackgroundBackground4, Long additionalBackgroundBackground5, Long additionalBackgroundBackground6, Long additionalBackgroundBackground7, Long additionalBackgroundBackground8, Long additionalBackgroundBackground9, Long additionalBackgroundBackground10, Long cleanupForegroundCleanupForeground1Path, Double cleanupForegroundCleanupForeground1BrushRadius, Double cleanupForegroundCleanupForeground1BrushPressure, Long cleanupForegroundCleanupForeground2Path, Double cleanupForegroundCleanupForeground2BrushRadius, Double cleanupForegroundCleanupForeground2BrushPressure, Long cleanupForegroundCleanupForeground3Path, Double cleanupForegroundCleanupForeground3BrushRadius, Double cleanupForegroundCleanupForeground3BrushPressure, Long cleanupForegroundCleanupForeground4Path, Double cleanupForegroundCleanupForeground4BrushRadius, Double cleanupForegroundCleanupForeground4BrushPressure, Long cleanupForegroundCleanupForeground5Path, Double cleanupForegroundCleanupForeground5BrushRadius, Double cleanupForegroundCleanupForeground5BrushPressure, Long cleanupForegroundCleanupForeground6Path) {
        this.additionalBackgroundBackground1 = additionalBackgroundBackground1;
        this.additionalBackgroundBackground10 = additionalBackgroundBackground10;
        this.additionalBackgroundBackground2 = additionalBackgroundBackground2;
        this.additionalBackgroundBackground3 = additionalBackgroundBackground3;
        this.additionalBackgroundBackground4 = additionalBackgroundBackground4;
        this.additionalBackgroundBackground5 = additionalBackgroundBackground5;
        this.additionalBackgroundBackground6 = additionalBackgroundBackground6;
        this.additionalBackgroundBackground7 = additionalBackgroundBackground7;
        this.additionalBackgroundBackground8 = additionalBackgroundBackground8;
        this.additionalBackgroundBackground9 = additionalBackgroundBackground9;
        this.additionalForegroundForeground1 = additionalForegroundForeground1;
        this.additionalForegroundForeground10 = additionalForegroundForeground10;
        this.additionalForegroundForeground2 = additionalForegroundForeground2;
        this.additionalForegroundForeground3 = additionalForegroundForeground3;
        this.additionalForegroundForeground4 = additionalForegroundForeground4;
        this.additionalForegroundForeground5 = additionalForegroundForeground5;
        this.additionalForegroundForeground6 = additionalForegroundForeground6;
        this.additionalForegroundForeground7 = additionalForegroundForeground7;
        this.additionalForegroundForeground8 = additionalForegroundForeground8;
        this.additionalForegroundForeground9 = additionalForegroundForeground9;
        this.background = background;
        this.blendWithOriginal = null;
        this.cleanupBackgroundCleanupBackground10BrushPressure = null;
        this.cleanupBackgroundCleanupBackground10BrushRadius = null;
        this.cleanupBackgroundCleanupBackground10Path = null;
        this.cleanupBackgroundCleanupBackground1BrushPressure = null;
        this.cleanupBackgroundCleanupBackground1BrushRadius = null;
        this.cleanupBackgroundCleanupBackground1Path = null;
        this.cleanupBackgroundCleanupBackground2BrushPressure = null;
        this.cleanupBackgroundCleanupBackground2BrushRadius = null;
        this.cleanupBackgroundCleanupBackground2Path = null;
        this.cleanupBackgroundCleanupBackground3BrushPressure = null;
        this.cleanupBackgroundCleanupBackground3BrushRadius = null;
        this.cleanupBackgroundCleanupBackground3Path = null;
        this.cleanupBackgroundCleanupBackground4BrushPressure = null;
        this.cleanupBackgroundCleanupBackground4BrushRadius = null;
        this.cleanupBackgroundCleanupBackground4Path = null;
        this.cleanupBackgroundCleanupBackground5BrushPressure = null;
        this.cleanupBackgroundCleanupBackground5BrushRadius = null;
        this.cleanupBackgroundCleanupBackground5Path = null;
        this.cleanupBackgroundCleanupBackground6BrushPressure = null;
        this.cleanupBackgroundCleanupBackground6BrushRadius = null;
        this.cleanupBackgroundCleanupBackground6Path = null;
        this.cleanupBackgroundCleanupBackground7BrushPressure = null;
        this.cleanupBackgroundCleanupBackground7BrushRadius = null;
        this.cleanupBackgroundCleanupBackground7Path = null;
        this.cleanupBackgroundCleanupBackground8BrushPressure = null;
        this.cleanupBackgroundCleanupBackground8BrushRadius = null;
        this.cleanupBackgroundCleanupBackground8Path = null;
        this.cleanupBackgroundCleanupBackground9BrushPressure = null;
        this.cleanupBackgroundCleanupBackground9BrushRadius = null;
        this.cleanupBackgroundCleanupBackground9Path = null;
        this.cleanupForegroundCleanupForeground10BrushPressure = null;
        this.cleanupForegroundCleanupForeground10BrushRadius = null;
        this.cleanupForegroundCleanupForeground10Path = null;
        this.cleanupForegroundCleanupForeground1BrushPressure = cleanupForegroundCleanupForeground1BrushPressure;
        this.cleanupForegroundCleanupForeground1BrushRadius = cleanupForegroundCleanupForeground1BrushRadius;
        this.cleanupForegroundCleanupForeground1Path = cleanupForegroundCleanupForeground1Path;
        this.cleanupForegroundCleanupForeground2BrushPressure = cleanupForegroundCleanupForeground2BrushPressure;
        this.cleanupForegroundCleanupForeground2BrushRadius = cleanupForegroundCleanupForeground2BrushRadius;
        this.cleanupForegroundCleanupForeground2Path = cleanupForegroundCleanupForeground2Path;
        this.cleanupForegroundCleanupForeground3BrushPressure = cleanupForegroundCleanupForeground3BrushPressure;
        this.cleanupForegroundCleanupForeground3BrushRadius = cleanupForegroundCleanupForeground3BrushRadius;
        this.cleanupForegroundCleanupForeground3Path = cleanupForegroundCleanupForeground3Path;
        this.cleanupForegroundCleanupForeground4BrushPressure = cleanupForegroundCleanupForeground4BrushPressure;
        this.cleanupForegroundCleanupForeground4BrushRadius = cleanupForegroundCleanupForeground4BrushRadius;
        this.cleanupForegroundCleanupForeground4Path = cleanupForegroundCleanupForeground4Path;
        this.cleanupForegroundCleanupForeground5BrushPressure = cleanupForegroundCleanupForeground5BrushPressure;
        this.cleanupForegroundCleanupForeground5BrushRadius = cleanupForegroundCleanupForeground5BrushRadius;
        this.cleanupForegroundCleanupForeground5Path = cleanupForegroundCleanupForeground5Path;
        this.cleanupForegroundCleanupForeground6BrushPressure = null;
        this.cleanupForegroundCleanupForeground6BrushRadius = null;
        this.cleanupForegroundCleanupForeground6Path = cleanupForegroundCleanupForeground6Path;
        this.cleanupForegroundCleanupForeground7BrushPressure = null;
        this.cleanupForegroundCleanupForeground7BrushRadius = null;
        this.cleanupForegroundCleanupForeground7Path = null;
        this.cleanupForegroundCleanupForeground8BrushPressure = null;
        this.cleanupForegroundCleanupForeground8BrushRadius = null;
        this.cleanupForegroundCleanupForeground8Path = null;
        this.cleanupForegroundCleanupForeground9BrushPressure = null;
        this.cleanupForegroundCleanupForeground9BrushRadius = null;
        this.cleanupForegroundCleanupForeground9Path = null;
        this.edgeFeather = null;
        this.edgeThin = null;
        this.edgeThreshold = null;
        this.foreground = foreground;
        this.invertExtraction = null;
        this.singleMaskHighlightRadius = null;
    }

    /**
     * Creates options for `CreateInnerOuterKeyOptions` with positional values.
     */
    public CreateInnerOuterKeyOptions(Long foreground, Long additionalForegroundForeground1, Long additionalForegroundForeground2, Long additionalForegroundForeground3, Long additionalForegroundForeground4, Long additionalForegroundForeground5, Long additionalForegroundForeground6, Long additionalForegroundForeground7, Long additionalForegroundForeground8, Long additionalForegroundForeground9, Long additionalForegroundForeground10, Long background, Long additionalBackgroundBackground1, Long additionalBackgroundBackground2, Long additionalBackgroundBackground3, Long additionalBackgroundBackground4, Long additionalBackgroundBackground5, Long additionalBackgroundBackground6, Long additionalBackgroundBackground7, Long additionalBackgroundBackground8, Long additionalBackgroundBackground9, Long additionalBackgroundBackground10, Long cleanupForegroundCleanupForeground1Path, Double cleanupForegroundCleanupForeground1BrushRadius, Double cleanupForegroundCleanupForeground1BrushPressure, Long cleanupForegroundCleanupForeground2Path, Double cleanupForegroundCleanupForeground2BrushRadius, Double cleanupForegroundCleanupForeground2BrushPressure, Long cleanupForegroundCleanupForeground3Path, Double cleanupForegroundCleanupForeground3BrushRadius, Double cleanupForegroundCleanupForeground3BrushPressure, Long cleanupForegroundCleanupForeground4Path, Double cleanupForegroundCleanupForeground4BrushRadius, Double cleanupForegroundCleanupForeground4BrushPressure, Long cleanupForegroundCleanupForeground5Path, Double cleanupForegroundCleanupForeground5BrushRadius, Double cleanupForegroundCleanupForeground5BrushPressure, Long cleanupForegroundCleanupForeground6Path, Double cleanupForegroundCleanupForeground6BrushRadius) {
        this.additionalBackgroundBackground1 = additionalBackgroundBackground1;
        this.additionalBackgroundBackground10 = additionalBackgroundBackground10;
        this.additionalBackgroundBackground2 = additionalBackgroundBackground2;
        this.additionalBackgroundBackground3 = additionalBackgroundBackground3;
        this.additionalBackgroundBackground4 = additionalBackgroundBackground4;
        this.additionalBackgroundBackground5 = additionalBackgroundBackground5;
        this.additionalBackgroundBackground6 = additionalBackgroundBackground6;
        this.additionalBackgroundBackground7 = additionalBackgroundBackground7;
        this.additionalBackgroundBackground8 = additionalBackgroundBackground8;
        this.additionalBackgroundBackground9 = additionalBackgroundBackground9;
        this.additionalForegroundForeground1 = additionalForegroundForeground1;
        this.additionalForegroundForeground10 = additionalForegroundForeground10;
        this.additionalForegroundForeground2 = additionalForegroundForeground2;
        this.additionalForegroundForeground3 = additionalForegroundForeground3;
        this.additionalForegroundForeground4 = additionalForegroundForeground4;
        this.additionalForegroundForeground5 = additionalForegroundForeground5;
        this.additionalForegroundForeground6 = additionalForegroundForeground6;
        this.additionalForegroundForeground7 = additionalForegroundForeground7;
        this.additionalForegroundForeground8 = additionalForegroundForeground8;
        this.additionalForegroundForeground9 = additionalForegroundForeground9;
        this.background = background;
        this.blendWithOriginal = null;
        this.cleanupBackgroundCleanupBackground10BrushPressure = null;
        this.cleanupBackgroundCleanupBackground10BrushRadius = null;
        this.cleanupBackgroundCleanupBackground10Path = null;
        this.cleanupBackgroundCleanupBackground1BrushPressure = null;
        this.cleanupBackgroundCleanupBackground1BrushRadius = null;
        this.cleanupBackgroundCleanupBackground1Path = null;
        this.cleanupBackgroundCleanupBackground2BrushPressure = null;
        this.cleanupBackgroundCleanupBackground2BrushRadius = null;
        this.cleanupBackgroundCleanupBackground2Path = null;
        this.cleanupBackgroundCleanupBackground3BrushPressure = null;
        this.cleanupBackgroundCleanupBackground3BrushRadius = null;
        this.cleanupBackgroundCleanupBackground3Path = null;
        this.cleanupBackgroundCleanupBackground4BrushPressure = null;
        this.cleanupBackgroundCleanupBackground4BrushRadius = null;
        this.cleanupBackgroundCleanupBackground4Path = null;
        this.cleanupBackgroundCleanupBackground5BrushPressure = null;
        this.cleanupBackgroundCleanupBackground5BrushRadius = null;
        this.cleanupBackgroundCleanupBackground5Path = null;
        this.cleanupBackgroundCleanupBackground6BrushPressure = null;
        this.cleanupBackgroundCleanupBackground6BrushRadius = null;
        this.cleanupBackgroundCleanupBackground6Path = null;
        this.cleanupBackgroundCleanupBackground7BrushPressure = null;
        this.cleanupBackgroundCleanupBackground7BrushRadius = null;
        this.cleanupBackgroundCleanupBackground7Path = null;
        this.cleanupBackgroundCleanupBackground8BrushPressure = null;
        this.cleanupBackgroundCleanupBackground8BrushRadius = null;
        this.cleanupBackgroundCleanupBackground8Path = null;
        this.cleanupBackgroundCleanupBackground9BrushPressure = null;
        this.cleanupBackgroundCleanupBackground9BrushRadius = null;
        this.cleanupBackgroundCleanupBackground9Path = null;
        this.cleanupForegroundCleanupForeground10BrushPressure = null;
        this.cleanupForegroundCleanupForeground10BrushRadius = null;
        this.cleanupForegroundCleanupForeground10Path = null;
        this.cleanupForegroundCleanupForeground1BrushPressure = cleanupForegroundCleanupForeground1BrushPressure;
        this.cleanupForegroundCleanupForeground1BrushRadius = cleanupForegroundCleanupForeground1BrushRadius;
        this.cleanupForegroundCleanupForeground1Path = cleanupForegroundCleanupForeground1Path;
        this.cleanupForegroundCleanupForeground2BrushPressure = cleanupForegroundCleanupForeground2BrushPressure;
        this.cleanupForegroundCleanupForeground2BrushRadius = cleanupForegroundCleanupForeground2BrushRadius;
        this.cleanupForegroundCleanupForeground2Path = cleanupForegroundCleanupForeground2Path;
        this.cleanupForegroundCleanupForeground3BrushPressure = cleanupForegroundCleanupForeground3BrushPressure;
        this.cleanupForegroundCleanupForeground3BrushRadius = cleanupForegroundCleanupForeground3BrushRadius;
        this.cleanupForegroundCleanupForeground3Path = cleanupForegroundCleanupForeground3Path;
        this.cleanupForegroundCleanupForeground4BrushPressure = cleanupForegroundCleanupForeground4BrushPressure;
        this.cleanupForegroundCleanupForeground4BrushRadius = cleanupForegroundCleanupForeground4BrushRadius;
        this.cleanupForegroundCleanupForeground4Path = cleanupForegroundCleanupForeground4Path;
        this.cleanupForegroundCleanupForeground5BrushPressure = cleanupForegroundCleanupForeground5BrushPressure;
        this.cleanupForegroundCleanupForeground5BrushRadius = cleanupForegroundCleanupForeground5BrushRadius;
        this.cleanupForegroundCleanupForeground5Path = cleanupForegroundCleanupForeground5Path;
        this.cleanupForegroundCleanupForeground6BrushPressure = null;
        this.cleanupForegroundCleanupForeground6BrushRadius = cleanupForegroundCleanupForeground6BrushRadius;
        this.cleanupForegroundCleanupForeground6Path = cleanupForegroundCleanupForeground6Path;
        this.cleanupForegroundCleanupForeground7BrushPressure = null;
        this.cleanupForegroundCleanupForeground7BrushRadius = null;
        this.cleanupForegroundCleanupForeground7Path = null;
        this.cleanupForegroundCleanupForeground8BrushPressure = null;
        this.cleanupForegroundCleanupForeground8BrushRadius = null;
        this.cleanupForegroundCleanupForeground8Path = null;
        this.cleanupForegroundCleanupForeground9BrushPressure = null;
        this.cleanupForegroundCleanupForeground9BrushRadius = null;
        this.cleanupForegroundCleanupForeground9Path = null;
        this.edgeFeather = null;
        this.edgeThin = null;
        this.edgeThreshold = null;
        this.foreground = foreground;
        this.invertExtraction = null;
        this.singleMaskHighlightRadius = null;
    }

    /**
     * Creates options for `CreateInnerOuterKeyOptions` with positional values.
     */
    public CreateInnerOuterKeyOptions(Long foreground, Long additionalForegroundForeground1, Long additionalForegroundForeground2, Long additionalForegroundForeground3, Long additionalForegroundForeground4, Long additionalForegroundForeground5, Long additionalForegroundForeground6, Long additionalForegroundForeground7, Long additionalForegroundForeground8, Long additionalForegroundForeground9, Long additionalForegroundForeground10, Long background, Long additionalBackgroundBackground1, Long additionalBackgroundBackground2, Long additionalBackgroundBackground3, Long additionalBackgroundBackground4, Long additionalBackgroundBackground5, Long additionalBackgroundBackground6, Long additionalBackgroundBackground7, Long additionalBackgroundBackground8, Long additionalBackgroundBackground9, Long additionalBackgroundBackground10, Long cleanupForegroundCleanupForeground1Path, Double cleanupForegroundCleanupForeground1BrushRadius, Double cleanupForegroundCleanupForeground1BrushPressure, Long cleanupForegroundCleanupForeground2Path, Double cleanupForegroundCleanupForeground2BrushRadius, Double cleanupForegroundCleanupForeground2BrushPressure, Long cleanupForegroundCleanupForeground3Path, Double cleanupForegroundCleanupForeground3BrushRadius, Double cleanupForegroundCleanupForeground3BrushPressure, Long cleanupForegroundCleanupForeground4Path, Double cleanupForegroundCleanupForeground4BrushRadius, Double cleanupForegroundCleanupForeground4BrushPressure, Long cleanupForegroundCleanupForeground5Path, Double cleanupForegroundCleanupForeground5BrushRadius, Double cleanupForegroundCleanupForeground5BrushPressure, Long cleanupForegroundCleanupForeground6Path, Double cleanupForegroundCleanupForeground6BrushRadius, Double cleanupForegroundCleanupForeground6BrushPressure) {
        this.additionalBackgroundBackground1 = additionalBackgroundBackground1;
        this.additionalBackgroundBackground10 = additionalBackgroundBackground10;
        this.additionalBackgroundBackground2 = additionalBackgroundBackground2;
        this.additionalBackgroundBackground3 = additionalBackgroundBackground3;
        this.additionalBackgroundBackground4 = additionalBackgroundBackground4;
        this.additionalBackgroundBackground5 = additionalBackgroundBackground5;
        this.additionalBackgroundBackground6 = additionalBackgroundBackground6;
        this.additionalBackgroundBackground7 = additionalBackgroundBackground7;
        this.additionalBackgroundBackground8 = additionalBackgroundBackground8;
        this.additionalBackgroundBackground9 = additionalBackgroundBackground9;
        this.additionalForegroundForeground1 = additionalForegroundForeground1;
        this.additionalForegroundForeground10 = additionalForegroundForeground10;
        this.additionalForegroundForeground2 = additionalForegroundForeground2;
        this.additionalForegroundForeground3 = additionalForegroundForeground3;
        this.additionalForegroundForeground4 = additionalForegroundForeground4;
        this.additionalForegroundForeground5 = additionalForegroundForeground5;
        this.additionalForegroundForeground6 = additionalForegroundForeground6;
        this.additionalForegroundForeground7 = additionalForegroundForeground7;
        this.additionalForegroundForeground8 = additionalForegroundForeground8;
        this.additionalForegroundForeground9 = additionalForegroundForeground9;
        this.background = background;
        this.blendWithOriginal = null;
        this.cleanupBackgroundCleanupBackground10BrushPressure = null;
        this.cleanupBackgroundCleanupBackground10BrushRadius = null;
        this.cleanupBackgroundCleanupBackground10Path = null;
        this.cleanupBackgroundCleanupBackground1BrushPressure = null;
        this.cleanupBackgroundCleanupBackground1BrushRadius = null;
        this.cleanupBackgroundCleanupBackground1Path = null;
        this.cleanupBackgroundCleanupBackground2BrushPressure = null;
        this.cleanupBackgroundCleanupBackground2BrushRadius = null;
        this.cleanupBackgroundCleanupBackground2Path = null;
        this.cleanupBackgroundCleanupBackground3BrushPressure = null;
        this.cleanupBackgroundCleanupBackground3BrushRadius = null;
        this.cleanupBackgroundCleanupBackground3Path = null;
        this.cleanupBackgroundCleanupBackground4BrushPressure = null;
        this.cleanupBackgroundCleanupBackground4BrushRadius = null;
        this.cleanupBackgroundCleanupBackground4Path = null;
        this.cleanupBackgroundCleanupBackground5BrushPressure = null;
        this.cleanupBackgroundCleanupBackground5BrushRadius = null;
        this.cleanupBackgroundCleanupBackground5Path = null;
        this.cleanupBackgroundCleanupBackground6BrushPressure = null;
        this.cleanupBackgroundCleanupBackground6BrushRadius = null;
        this.cleanupBackgroundCleanupBackground6Path = null;
        this.cleanupBackgroundCleanupBackground7BrushPressure = null;
        this.cleanupBackgroundCleanupBackground7BrushRadius = null;
        this.cleanupBackgroundCleanupBackground7Path = null;
        this.cleanupBackgroundCleanupBackground8BrushPressure = null;
        this.cleanupBackgroundCleanupBackground8BrushRadius = null;
        this.cleanupBackgroundCleanupBackground8Path = null;
        this.cleanupBackgroundCleanupBackground9BrushPressure = null;
        this.cleanupBackgroundCleanupBackground9BrushRadius = null;
        this.cleanupBackgroundCleanupBackground9Path = null;
        this.cleanupForegroundCleanupForeground10BrushPressure = null;
        this.cleanupForegroundCleanupForeground10BrushRadius = null;
        this.cleanupForegroundCleanupForeground10Path = null;
        this.cleanupForegroundCleanupForeground1BrushPressure = cleanupForegroundCleanupForeground1BrushPressure;
        this.cleanupForegroundCleanupForeground1BrushRadius = cleanupForegroundCleanupForeground1BrushRadius;
        this.cleanupForegroundCleanupForeground1Path = cleanupForegroundCleanupForeground1Path;
        this.cleanupForegroundCleanupForeground2BrushPressure = cleanupForegroundCleanupForeground2BrushPressure;
        this.cleanupForegroundCleanupForeground2BrushRadius = cleanupForegroundCleanupForeground2BrushRadius;
        this.cleanupForegroundCleanupForeground2Path = cleanupForegroundCleanupForeground2Path;
        this.cleanupForegroundCleanupForeground3BrushPressure = cleanupForegroundCleanupForeground3BrushPressure;
        this.cleanupForegroundCleanupForeground3BrushRadius = cleanupForegroundCleanupForeground3BrushRadius;
        this.cleanupForegroundCleanupForeground3Path = cleanupForegroundCleanupForeground3Path;
        this.cleanupForegroundCleanupForeground4BrushPressure = cleanupForegroundCleanupForeground4BrushPressure;
        this.cleanupForegroundCleanupForeground4BrushRadius = cleanupForegroundCleanupForeground4BrushRadius;
        this.cleanupForegroundCleanupForeground4Path = cleanupForegroundCleanupForeground4Path;
        this.cleanupForegroundCleanupForeground5BrushPressure = cleanupForegroundCleanupForeground5BrushPressure;
        this.cleanupForegroundCleanupForeground5BrushRadius = cleanupForegroundCleanupForeground5BrushRadius;
        this.cleanupForegroundCleanupForeground5Path = cleanupForegroundCleanupForeground5Path;
        this.cleanupForegroundCleanupForeground6BrushPressure = cleanupForegroundCleanupForeground6BrushPressure;
        this.cleanupForegroundCleanupForeground6BrushRadius = cleanupForegroundCleanupForeground6BrushRadius;
        this.cleanupForegroundCleanupForeground6Path = cleanupForegroundCleanupForeground6Path;
        this.cleanupForegroundCleanupForeground7BrushPressure = null;
        this.cleanupForegroundCleanupForeground7BrushRadius = null;
        this.cleanupForegroundCleanupForeground7Path = null;
        this.cleanupForegroundCleanupForeground8BrushPressure = null;
        this.cleanupForegroundCleanupForeground8BrushRadius = null;
        this.cleanupForegroundCleanupForeground8Path = null;
        this.cleanupForegroundCleanupForeground9BrushPressure = null;
        this.cleanupForegroundCleanupForeground9BrushRadius = null;
        this.cleanupForegroundCleanupForeground9Path = null;
        this.edgeFeather = null;
        this.edgeThin = null;
        this.edgeThreshold = null;
        this.foreground = foreground;
        this.invertExtraction = null;
        this.singleMaskHighlightRadius = null;
    }

    /**
     * Creates options for `CreateInnerOuterKeyOptions` with positional values.
     */
    public CreateInnerOuterKeyOptions(Long foreground, Long additionalForegroundForeground1, Long additionalForegroundForeground2, Long additionalForegroundForeground3, Long additionalForegroundForeground4, Long additionalForegroundForeground5, Long additionalForegroundForeground6, Long additionalForegroundForeground7, Long additionalForegroundForeground8, Long additionalForegroundForeground9, Long additionalForegroundForeground10, Long background, Long additionalBackgroundBackground1, Long additionalBackgroundBackground2, Long additionalBackgroundBackground3, Long additionalBackgroundBackground4, Long additionalBackgroundBackground5, Long additionalBackgroundBackground6, Long additionalBackgroundBackground7, Long additionalBackgroundBackground8, Long additionalBackgroundBackground9, Long additionalBackgroundBackground10, Long cleanupForegroundCleanupForeground1Path, Double cleanupForegroundCleanupForeground1BrushRadius, Double cleanupForegroundCleanupForeground1BrushPressure, Long cleanupForegroundCleanupForeground2Path, Double cleanupForegroundCleanupForeground2BrushRadius, Double cleanupForegroundCleanupForeground2BrushPressure, Long cleanupForegroundCleanupForeground3Path, Double cleanupForegroundCleanupForeground3BrushRadius, Double cleanupForegroundCleanupForeground3BrushPressure, Long cleanupForegroundCleanupForeground4Path, Double cleanupForegroundCleanupForeground4BrushRadius, Double cleanupForegroundCleanupForeground4BrushPressure, Long cleanupForegroundCleanupForeground5Path, Double cleanupForegroundCleanupForeground5BrushRadius, Double cleanupForegroundCleanupForeground5BrushPressure, Long cleanupForegroundCleanupForeground6Path, Double cleanupForegroundCleanupForeground6BrushRadius, Double cleanupForegroundCleanupForeground6BrushPressure, Long cleanupForegroundCleanupForeground7Path) {
        this.additionalBackgroundBackground1 = additionalBackgroundBackground1;
        this.additionalBackgroundBackground10 = additionalBackgroundBackground10;
        this.additionalBackgroundBackground2 = additionalBackgroundBackground2;
        this.additionalBackgroundBackground3 = additionalBackgroundBackground3;
        this.additionalBackgroundBackground4 = additionalBackgroundBackground4;
        this.additionalBackgroundBackground5 = additionalBackgroundBackground5;
        this.additionalBackgroundBackground6 = additionalBackgroundBackground6;
        this.additionalBackgroundBackground7 = additionalBackgroundBackground7;
        this.additionalBackgroundBackground8 = additionalBackgroundBackground8;
        this.additionalBackgroundBackground9 = additionalBackgroundBackground9;
        this.additionalForegroundForeground1 = additionalForegroundForeground1;
        this.additionalForegroundForeground10 = additionalForegroundForeground10;
        this.additionalForegroundForeground2 = additionalForegroundForeground2;
        this.additionalForegroundForeground3 = additionalForegroundForeground3;
        this.additionalForegroundForeground4 = additionalForegroundForeground4;
        this.additionalForegroundForeground5 = additionalForegroundForeground5;
        this.additionalForegroundForeground6 = additionalForegroundForeground6;
        this.additionalForegroundForeground7 = additionalForegroundForeground7;
        this.additionalForegroundForeground8 = additionalForegroundForeground8;
        this.additionalForegroundForeground9 = additionalForegroundForeground9;
        this.background = background;
        this.blendWithOriginal = null;
        this.cleanupBackgroundCleanupBackground10BrushPressure = null;
        this.cleanupBackgroundCleanupBackground10BrushRadius = null;
        this.cleanupBackgroundCleanupBackground10Path = null;
        this.cleanupBackgroundCleanupBackground1BrushPressure = null;
        this.cleanupBackgroundCleanupBackground1BrushRadius = null;
        this.cleanupBackgroundCleanupBackground1Path = null;
        this.cleanupBackgroundCleanupBackground2BrushPressure = null;
        this.cleanupBackgroundCleanupBackground2BrushRadius = null;
        this.cleanupBackgroundCleanupBackground2Path = null;
        this.cleanupBackgroundCleanupBackground3BrushPressure = null;
        this.cleanupBackgroundCleanupBackground3BrushRadius = null;
        this.cleanupBackgroundCleanupBackground3Path = null;
        this.cleanupBackgroundCleanupBackground4BrushPressure = null;
        this.cleanupBackgroundCleanupBackground4BrushRadius = null;
        this.cleanupBackgroundCleanupBackground4Path = null;
        this.cleanupBackgroundCleanupBackground5BrushPressure = null;
        this.cleanupBackgroundCleanupBackground5BrushRadius = null;
        this.cleanupBackgroundCleanupBackground5Path = null;
        this.cleanupBackgroundCleanupBackground6BrushPressure = null;
        this.cleanupBackgroundCleanupBackground6BrushRadius = null;
        this.cleanupBackgroundCleanupBackground6Path = null;
        this.cleanupBackgroundCleanupBackground7BrushPressure = null;
        this.cleanupBackgroundCleanupBackground7BrushRadius = null;
        this.cleanupBackgroundCleanupBackground7Path = null;
        this.cleanupBackgroundCleanupBackground8BrushPressure = null;
        this.cleanupBackgroundCleanupBackground8BrushRadius = null;
        this.cleanupBackgroundCleanupBackground8Path = null;
        this.cleanupBackgroundCleanupBackground9BrushPressure = null;
        this.cleanupBackgroundCleanupBackground9BrushRadius = null;
        this.cleanupBackgroundCleanupBackground9Path = null;
        this.cleanupForegroundCleanupForeground10BrushPressure = null;
        this.cleanupForegroundCleanupForeground10BrushRadius = null;
        this.cleanupForegroundCleanupForeground10Path = null;
        this.cleanupForegroundCleanupForeground1BrushPressure = cleanupForegroundCleanupForeground1BrushPressure;
        this.cleanupForegroundCleanupForeground1BrushRadius = cleanupForegroundCleanupForeground1BrushRadius;
        this.cleanupForegroundCleanupForeground1Path = cleanupForegroundCleanupForeground1Path;
        this.cleanupForegroundCleanupForeground2BrushPressure = cleanupForegroundCleanupForeground2BrushPressure;
        this.cleanupForegroundCleanupForeground2BrushRadius = cleanupForegroundCleanupForeground2BrushRadius;
        this.cleanupForegroundCleanupForeground2Path = cleanupForegroundCleanupForeground2Path;
        this.cleanupForegroundCleanupForeground3BrushPressure = cleanupForegroundCleanupForeground3BrushPressure;
        this.cleanupForegroundCleanupForeground3BrushRadius = cleanupForegroundCleanupForeground3BrushRadius;
        this.cleanupForegroundCleanupForeground3Path = cleanupForegroundCleanupForeground3Path;
        this.cleanupForegroundCleanupForeground4BrushPressure = cleanupForegroundCleanupForeground4BrushPressure;
        this.cleanupForegroundCleanupForeground4BrushRadius = cleanupForegroundCleanupForeground4BrushRadius;
        this.cleanupForegroundCleanupForeground4Path = cleanupForegroundCleanupForeground4Path;
        this.cleanupForegroundCleanupForeground5BrushPressure = cleanupForegroundCleanupForeground5BrushPressure;
        this.cleanupForegroundCleanupForeground5BrushRadius = cleanupForegroundCleanupForeground5BrushRadius;
        this.cleanupForegroundCleanupForeground5Path = cleanupForegroundCleanupForeground5Path;
        this.cleanupForegroundCleanupForeground6BrushPressure = cleanupForegroundCleanupForeground6BrushPressure;
        this.cleanupForegroundCleanupForeground6BrushRadius = cleanupForegroundCleanupForeground6BrushRadius;
        this.cleanupForegroundCleanupForeground6Path = cleanupForegroundCleanupForeground6Path;
        this.cleanupForegroundCleanupForeground7BrushPressure = null;
        this.cleanupForegroundCleanupForeground7BrushRadius = null;
        this.cleanupForegroundCleanupForeground7Path = cleanupForegroundCleanupForeground7Path;
        this.cleanupForegroundCleanupForeground8BrushPressure = null;
        this.cleanupForegroundCleanupForeground8BrushRadius = null;
        this.cleanupForegroundCleanupForeground8Path = null;
        this.cleanupForegroundCleanupForeground9BrushPressure = null;
        this.cleanupForegroundCleanupForeground9BrushRadius = null;
        this.cleanupForegroundCleanupForeground9Path = null;
        this.edgeFeather = null;
        this.edgeThin = null;
        this.edgeThreshold = null;
        this.foreground = foreground;
        this.invertExtraction = null;
        this.singleMaskHighlightRadius = null;
    }

    /**
     * Creates options for `CreateInnerOuterKeyOptions` with positional values.
     */
    public CreateInnerOuterKeyOptions(Long foreground, Long additionalForegroundForeground1, Long additionalForegroundForeground2, Long additionalForegroundForeground3, Long additionalForegroundForeground4, Long additionalForegroundForeground5, Long additionalForegroundForeground6, Long additionalForegroundForeground7, Long additionalForegroundForeground8, Long additionalForegroundForeground9, Long additionalForegroundForeground10, Long background, Long additionalBackgroundBackground1, Long additionalBackgroundBackground2, Long additionalBackgroundBackground3, Long additionalBackgroundBackground4, Long additionalBackgroundBackground5, Long additionalBackgroundBackground6, Long additionalBackgroundBackground7, Long additionalBackgroundBackground8, Long additionalBackgroundBackground9, Long additionalBackgroundBackground10, Long cleanupForegroundCleanupForeground1Path, Double cleanupForegroundCleanupForeground1BrushRadius, Double cleanupForegroundCleanupForeground1BrushPressure, Long cleanupForegroundCleanupForeground2Path, Double cleanupForegroundCleanupForeground2BrushRadius, Double cleanupForegroundCleanupForeground2BrushPressure, Long cleanupForegroundCleanupForeground3Path, Double cleanupForegroundCleanupForeground3BrushRadius, Double cleanupForegroundCleanupForeground3BrushPressure, Long cleanupForegroundCleanupForeground4Path, Double cleanupForegroundCleanupForeground4BrushRadius, Double cleanupForegroundCleanupForeground4BrushPressure, Long cleanupForegroundCleanupForeground5Path, Double cleanupForegroundCleanupForeground5BrushRadius, Double cleanupForegroundCleanupForeground5BrushPressure, Long cleanupForegroundCleanupForeground6Path, Double cleanupForegroundCleanupForeground6BrushRadius, Double cleanupForegroundCleanupForeground6BrushPressure, Long cleanupForegroundCleanupForeground7Path, Double cleanupForegroundCleanupForeground7BrushRadius) {
        this.additionalBackgroundBackground1 = additionalBackgroundBackground1;
        this.additionalBackgroundBackground10 = additionalBackgroundBackground10;
        this.additionalBackgroundBackground2 = additionalBackgroundBackground2;
        this.additionalBackgroundBackground3 = additionalBackgroundBackground3;
        this.additionalBackgroundBackground4 = additionalBackgroundBackground4;
        this.additionalBackgroundBackground5 = additionalBackgroundBackground5;
        this.additionalBackgroundBackground6 = additionalBackgroundBackground6;
        this.additionalBackgroundBackground7 = additionalBackgroundBackground7;
        this.additionalBackgroundBackground8 = additionalBackgroundBackground8;
        this.additionalBackgroundBackground9 = additionalBackgroundBackground9;
        this.additionalForegroundForeground1 = additionalForegroundForeground1;
        this.additionalForegroundForeground10 = additionalForegroundForeground10;
        this.additionalForegroundForeground2 = additionalForegroundForeground2;
        this.additionalForegroundForeground3 = additionalForegroundForeground3;
        this.additionalForegroundForeground4 = additionalForegroundForeground4;
        this.additionalForegroundForeground5 = additionalForegroundForeground5;
        this.additionalForegroundForeground6 = additionalForegroundForeground6;
        this.additionalForegroundForeground7 = additionalForegroundForeground7;
        this.additionalForegroundForeground8 = additionalForegroundForeground8;
        this.additionalForegroundForeground9 = additionalForegroundForeground9;
        this.background = background;
        this.blendWithOriginal = null;
        this.cleanupBackgroundCleanupBackground10BrushPressure = null;
        this.cleanupBackgroundCleanupBackground10BrushRadius = null;
        this.cleanupBackgroundCleanupBackground10Path = null;
        this.cleanupBackgroundCleanupBackground1BrushPressure = null;
        this.cleanupBackgroundCleanupBackground1BrushRadius = null;
        this.cleanupBackgroundCleanupBackground1Path = null;
        this.cleanupBackgroundCleanupBackground2BrushPressure = null;
        this.cleanupBackgroundCleanupBackground2BrushRadius = null;
        this.cleanupBackgroundCleanupBackground2Path = null;
        this.cleanupBackgroundCleanupBackground3BrushPressure = null;
        this.cleanupBackgroundCleanupBackground3BrushRadius = null;
        this.cleanupBackgroundCleanupBackground3Path = null;
        this.cleanupBackgroundCleanupBackground4BrushPressure = null;
        this.cleanupBackgroundCleanupBackground4BrushRadius = null;
        this.cleanupBackgroundCleanupBackground4Path = null;
        this.cleanupBackgroundCleanupBackground5BrushPressure = null;
        this.cleanupBackgroundCleanupBackground5BrushRadius = null;
        this.cleanupBackgroundCleanupBackground5Path = null;
        this.cleanupBackgroundCleanupBackground6BrushPressure = null;
        this.cleanupBackgroundCleanupBackground6BrushRadius = null;
        this.cleanupBackgroundCleanupBackground6Path = null;
        this.cleanupBackgroundCleanupBackground7BrushPressure = null;
        this.cleanupBackgroundCleanupBackground7BrushRadius = null;
        this.cleanupBackgroundCleanupBackground7Path = null;
        this.cleanupBackgroundCleanupBackground8BrushPressure = null;
        this.cleanupBackgroundCleanupBackground8BrushRadius = null;
        this.cleanupBackgroundCleanupBackground8Path = null;
        this.cleanupBackgroundCleanupBackground9BrushPressure = null;
        this.cleanupBackgroundCleanupBackground9BrushRadius = null;
        this.cleanupBackgroundCleanupBackground9Path = null;
        this.cleanupForegroundCleanupForeground10BrushPressure = null;
        this.cleanupForegroundCleanupForeground10BrushRadius = null;
        this.cleanupForegroundCleanupForeground10Path = null;
        this.cleanupForegroundCleanupForeground1BrushPressure = cleanupForegroundCleanupForeground1BrushPressure;
        this.cleanupForegroundCleanupForeground1BrushRadius = cleanupForegroundCleanupForeground1BrushRadius;
        this.cleanupForegroundCleanupForeground1Path = cleanupForegroundCleanupForeground1Path;
        this.cleanupForegroundCleanupForeground2BrushPressure = cleanupForegroundCleanupForeground2BrushPressure;
        this.cleanupForegroundCleanupForeground2BrushRadius = cleanupForegroundCleanupForeground2BrushRadius;
        this.cleanupForegroundCleanupForeground2Path = cleanupForegroundCleanupForeground2Path;
        this.cleanupForegroundCleanupForeground3BrushPressure = cleanupForegroundCleanupForeground3BrushPressure;
        this.cleanupForegroundCleanupForeground3BrushRadius = cleanupForegroundCleanupForeground3BrushRadius;
        this.cleanupForegroundCleanupForeground3Path = cleanupForegroundCleanupForeground3Path;
        this.cleanupForegroundCleanupForeground4BrushPressure = cleanupForegroundCleanupForeground4BrushPressure;
        this.cleanupForegroundCleanupForeground4BrushRadius = cleanupForegroundCleanupForeground4BrushRadius;
        this.cleanupForegroundCleanupForeground4Path = cleanupForegroundCleanupForeground4Path;
        this.cleanupForegroundCleanupForeground5BrushPressure = cleanupForegroundCleanupForeground5BrushPressure;
        this.cleanupForegroundCleanupForeground5BrushRadius = cleanupForegroundCleanupForeground5BrushRadius;
        this.cleanupForegroundCleanupForeground5Path = cleanupForegroundCleanupForeground5Path;
        this.cleanupForegroundCleanupForeground6BrushPressure = cleanupForegroundCleanupForeground6BrushPressure;
        this.cleanupForegroundCleanupForeground6BrushRadius = cleanupForegroundCleanupForeground6BrushRadius;
        this.cleanupForegroundCleanupForeground6Path = cleanupForegroundCleanupForeground6Path;
        this.cleanupForegroundCleanupForeground7BrushPressure = null;
        this.cleanupForegroundCleanupForeground7BrushRadius = cleanupForegroundCleanupForeground7BrushRadius;
        this.cleanupForegroundCleanupForeground7Path = cleanupForegroundCleanupForeground7Path;
        this.cleanupForegroundCleanupForeground8BrushPressure = null;
        this.cleanupForegroundCleanupForeground8BrushRadius = null;
        this.cleanupForegroundCleanupForeground8Path = null;
        this.cleanupForegroundCleanupForeground9BrushPressure = null;
        this.cleanupForegroundCleanupForeground9BrushRadius = null;
        this.cleanupForegroundCleanupForeground9Path = null;
        this.edgeFeather = null;
        this.edgeThin = null;
        this.edgeThreshold = null;
        this.foreground = foreground;
        this.invertExtraction = null;
        this.singleMaskHighlightRadius = null;
    }

    /**
     * Creates options for `CreateInnerOuterKeyOptions` with positional values.
     */
    public CreateInnerOuterKeyOptions(Long foreground, Long additionalForegroundForeground1, Long additionalForegroundForeground2, Long additionalForegroundForeground3, Long additionalForegroundForeground4, Long additionalForegroundForeground5, Long additionalForegroundForeground6, Long additionalForegroundForeground7, Long additionalForegroundForeground8, Long additionalForegroundForeground9, Long additionalForegroundForeground10, Long background, Long additionalBackgroundBackground1, Long additionalBackgroundBackground2, Long additionalBackgroundBackground3, Long additionalBackgroundBackground4, Long additionalBackgroundBackground5, Long additionalBackgroundBackground6, Long additionalBackgroundBackground7, Long additionalBackgroundBackground8, Long additionalBackgroundBackground9, Long additionalBackgroundBackground10, Long cleanupForegroundCleanupForeground1Path, Double cleanupForegroundCleanupForeground1BrushRadius, Double cleanupForegroundCleanupForeground1BrushPressure, Long cleanupForegroundCleanupForeground2Path, Double cleanupForegroundCleanupForeground2BrushRadius, Double cleanupForegroundCleanupForeground2BrushPressure, Long cleanupForegroundCleanupForeground3Path, Double cleanupForegroundCleanupForeground3BrushRadius, Double cleanupForegroundCleanupForeground3BrushPressure, Long cleanupForegroundCleanupForeground4Path, Double cleanupForegroundCleanupForeground4BrushRadius, Double cleanupForegroundCleanupForeground4BrushPressure, Long cleanupForegroundCleanupForeground5Path, Double cleanupForegroundCleanupForeground5BrushRadius, Double cleanupForegroundCleanupForeground5BrushPressure, Long cleanupForegroundCleanupForeground6Path, Double cleanupForegroundCleanupForeground6BrushRadius, Double cleanupForegroundCleanupForeground6BrushPressure, Long cleanupForegroundCleanupForeground7Path, Double cleanupForegroundCleanupForeground7BrushRadius, Double cleanupForegroundCleanupForeground7BrushPressure) {
        this.additionalBackgroundBackground1 = additionalBackgroundBackground1;
        this.additionalBackgroundBackground10 = additionalBackgroundBackground10;
        this.additionalBackgroundBackground2 = additionalBackgroundBackground2;
        this.additionalBackgroundBackground3 = additionalBackgroundBackground3;
        this.additionalBackgroundBackground4 = additionalBackgroundBackground4;
        this.additionalBackgroundBackground5 = additionalBackgroundBackground5;
        this.additionalBackgroundBackground6 = additionalBackgroundBackground6;
        this.additionalBackgroundBackground7 = additionalBackgroundBackground7;
        this.additionalBackgroundBackground8 = additionalBackgroundBackground8;
        this.additionalBackgroundBackground9 = additionalBackgroundBackground9;
        this.additionalForegroundForeground1 = additionalForegroundForeground1;
        this.additionalForegroundForeground10 = additionalForegroundForeground10;
        this.additionalForegroundForeground2 = additionalForegroundForeground2;
        this.additionalForegroundForeground3 = additionalForegroundForeground3;
        this.additionalForegroundForeground4 = additionalForegroundForeground4;
        this.additionalForegroundForeground5 = additionalForegroundForeground5;
        this.additionalForegroundForeground6 = additionalForegroundForeground6;
        this.additionalForegroundForeground7 = additionalForegroundForeground7;
        this.additionalForegroundForeground8 = additionalForegroundForeground8;
        this.additionalForegroundForeground9 = additionalForegroundForeground9;
        this.background = background;
        this.blendWithOriginal = null;
        this.cleanupBackgroundCleanupBackground10BrushPressure = null;
        this.cleanupBackgroundCleanupBackground10BrushRadius = null;
        this.cleanupBackgroundCleanupBackground10Path = null;
        this.cleanupBackgroundCleanupBackground1BrushPressure = null;
        this.cleanupBackgroundCleanupBackground1BrushRadius = null;
        this.cleanupBackgroundCleanupBackground1Path = null;
        this.cleanupBackgroundCleanupBackground2BrushPressure = null;
        this.cleanupBackgroundCleanupBackground2BrushRadius = null;
        this.cleanupBackgroundCleanupBackground2Path = null;
        this.cleanupBackgroundCleanupBackground3BrushPressure = null;
        this.cleanupBackgroundCleanupBackground3BrushRadius = null;
        this.cleanupBackgroundCleanupBackground3Path = null;
        this.cleanupBackgroundCleanupBackground4BrushPressure = null;
        this.cleanupBackgroundCleanupBackground4BrushRadius = null;
        this.cleanupBackgroundCleanupBackground4Path = null;
        this.cleanupBackgroundCleanupBackground5BrushPressure = null;
        this.cleanupBackgroundCleanupBackground5BrushRadius = null;
        this.cleanupBackgroundCleanupBackground5Path = null;
        this.cleanupBackgroundCleanupBackground6BrushPressure = null;
        this.cleanupBackgroundCleanupBackground6BrushRadius = null;
        this.cleanupBackgroundCleanupBackground6Path = null;
        this.cleanupBackgroundCleanupBackground7BrushPressure = null;
        this.cleanupBackgroundCleanupBackground7BrushRadius = null;
        this.cleanupBackgroundCleanupBackground7Path = null;
        this.cleanupBackgroundCleanupBackground8BrushPressure = null;
        this.cleanupBackgroundCleanupBackground8BrushRadius = null;
        this.cleanupBackgroundCleanupBackground8Path = null;
        this.cleanupBackgroundCleanupBackground9BrushPressure = null;
        this.cleanupBackgroundCleanupBackground9BrushRadius = null;
        this.cleanupBackgroundCleanupBackground9Path = null;
        this.cleanupForegroundCleanupForeground10BrushPressure = null;
        this.cleanupForegroundCleanupForeground10BrushRadius = null;
        this.cleanupForegroundCleanupForeground10Path = null;
        this.cleanupForegroundCleanupForeground1BrushPressure = cleanupForegroundCleanupForeground1BrushPressure;
        this.cleanupForegroundCleanupForeground1BrushRadius = cleanupForegroundCleanupForeground1BrushRadius;
        this.cleanupForegroundCleanupForeground1Path = cleanupForegroundCleanupForeground1Path;
        this.cleanupForegroundCleanupForeground2BrushPressure = cleanupForegroundCleanupForeground2BrushPressure;
        this.cleanupForegroundCleanupForeground2BrushRadius = cleanupForegroundCleanupForeground2BrushRadius;
        this.cleanupForegroundCleanupForeground2Path = cleanupForegroundCleanupForeground2Path;
        this.cleanupForegroundCleanupForeground3BrushPressure = cleanupForegroundCleanupForeground3BrushPressure;
        this.cleanupForegroundCleanupForeground3BrushRadius = cleanupForegroundCleanupForeground3BrushRadius;
        this.cleanupForegroundCleanupForeground3Path = cleanupForegroundCleanupForeground3Path;
        this.cleanupForegroundCleanupForeground4BrushPressure = cleanupForegroundCleanupForeground4BrushPressure;
        this.cleanupForegroundCleanupForeground4BrushRadius = cleanupForegroundCleanupForeground4BrushRadius;
        this.cleanupForegroundCleanupForeground4Path = cleanupForegroundCleanupForeground4Path;
        this.cleanupForegroundCleanupForeground5BrushPressure = cleanupForegroundCleanupForeground5BrushPressure;
        this.cleanupForegroundCleanupForeground5BrushRadius = cleanupForegroundCleanupForeground5BrushRadius;
        this.cleanupForegroundCleanupForeground5Path = cleanupForegroundCleanupForeground5Path;
        this.cleanupForegroundCleanupForeground6BrushPressure = cleanupForegroundCleanupForeground6BrushPressure;
        this.cleanupForegroundCleanupForeground6BrushRadius = cleanupForegroundCleanupForeground6BrushRadius;
        this.cleanupForegroundCleanupForeground6Path = cleanupForegroundCleanupForeground6Path;
        this.cleanupForegroundCleanupForeground7BrushPressure = cleanupForegroundCleanupForeground7BrushPressure;
        this.cleanupForegroundCleanupForeground7BrushRadius = cleanupForegroundCleanupForeground7BrushRadius;
        this.cleanupForegroundCleanupForeground7Path = cleanupForegroundCleanupForeground7Path;
        this.cleanupForegroundCleanupForeground8BrushPressure = null;
        this.cleanupForegroundCleanupForeground8BrushRadius = null;
        this.cleanupForegroundCleanupForeground8Path = null;
        this.cleanupForegroundCleanupForeground9BrushPressure = null;
        this.cleanupForegroundCleanupForeground9BrushRadius = null;
        this.cleanupForegroundCleanupForeground9Path = null;
        this.edgeFeather = null;
        this.edgeThin = null;
        this.edgeThreshold = null;
        this.foreground = foreground;
        this.invertExtraction = null;
        this.singleMaskHighlightRadius = null;
    }

    /**
     * Creates options for `CreateInnerOuterKeyOptions` with positional values.
     */
    public CreateInnerOuterKeyOptions(Long foreground, Long additionalForegroundForeground1, Long additionalForegroundForeground2, Long additionalForegroundForeground3, Long additionalForegroundForeground4, Long additionalForegroundForeground5, Long additionalForegroundForeground6, Long additionalForegroundForeground7, Long additionalForegroundForeground8, Long additionalForegroundForeground9, Long additionalForegroundForeground10, Long background, Long additionalBackgroundBackground1, Long additionalBackgroundBackground2, Long additionalBackgroundBackground3, Long additionalBackgroundBackground4, Long additionalBackgroundBackground5, Long additionalBackgroundBackground6, Long additionalBackgroundBackground7, Long additionalBackgroundBackground8, Long additionalBackgroundBackground9, Long additionalBackgroundBackground10, Long cleanupForegroundCleanupForeground1Path, Double cleanupForegroundCleanupForeground1BrushRadius, Double cleanupForegroundCleanupForeground1BrushPressure, Long cleanupForegroundCleanupForeground2Path, Double cleanupForegroundCleanupForeground2BrushRadius, Double cleanupForegroundCleanupForeground2BrushPressure, Long cleanupForegroundCleanupForeground3Path, Double cleanupForegroundCleanupForeground3BrushRadius, Double cleanupForegroundCleanupForeground3BrushPressure, Long cleanupForegroundCleanupForeground4Path, Double cleanupForegroundCleanupForeground4BrushRadius, Double cleanupForegroundCleanupForeground4BrushPressure, Long cleanupForegroundCleanupForeground5Path, Double cleanupForegroundCleanupForeground5BrushRadius, Double cleanupForegroundCleanupForeground5BrushPressure, Long cleanupForegroundCleanupForeground6Path, Double cleanupForegroundCleanupForeground6BrushRadius, Double cleanupForegroundCleanupForeground6BrushPressure, Long cleanupForegroundCleanupForeground7Path, Double cleanupForegroundCleanupForeground7BrushRadius, Double cleanupForegroundCleanupForeground7BrushPressure, Long cleanupForegroundCleanupForeground8Path) {
        this.additionalBackgroundBackground1 = additionalBackgroundBackground1;
        this.additionalBackgroundBackground10 = additionalBackgroundBackground10;
        this.additionalBackgroundBackground2 = additionalBackgroundBackground2;
        this.additionalBackgroundBackground3 = additionalBackgroundBackground3;
        this.additionalBackgroundBackground4 = additionalBackgroundBackground4;
        this.additionalBackgroundBackground5 = additionalBackgroundBackground5;
        this.additionalBackgroundBackground6 = additionalBackgroundBackground6;
        this.additionalBackgroundBackground7 = additionalBackgroundBackground7;
        this.additionalBackgroundBackground8 = additionalBackgroundBackground8;
        this.additionalBackgroundBackground9 = additionalBackgroundBackground9;
        this.additionalForegroundForeground1 = additionalForegroundForeground1;
        this.additionalForegroundForeground10 = additionalForegroundForeground10;
        this.additionalForegroundForeground2 = additionalForegroundForeground2;
        this.additionalForegroundForeground3 = additionalForegroundForeground3;
        this.additionalForegroundForeground4 = additionalForegroundForeground4;
        this.additionalForegroundForeground5 = additionalForegroundForeground5;
        this.additionalForegroundForeground6 = additionalForegroundForeground6;
        this.additionalForegroundForeground7 = additionalForegroundForeground7;
        this.additionalForegroundForeground8 = additionalForegroundForeground8;
        this.additionalForegroundForeground9 = additionalForegroundForeground9;
        this.background = background;
        this.blendWithOriginal = null;
        this.cleanupBackgroundCleanupBackground10BrushPressure = null;
        this.cleanupBackgroundCleanupBackground10BrushRadius = null;
        this.cleanupBackgroundCleanupBackground10Path = null;
        this.cleanupBackgroundCleanupBackground1BrushPressure = null;
        this.cleanupBackgroundCleanupBackground1BrushRadius = null;
        this.cleanupBackgroundCleanupBackground1Path = null;
        this.cleanupBackgroundCleanupBackground2BrushPressure = null;
        this.cleanupBackgroundCleanupBackground2BrushRadius = null;
        this.cleanupBackgroundCleanupBackground2Path = null;
        this.cleanupBackgroundCleanupBackground3BrushPressure = null;
        this.cleanupBackgroundCleanupBackground3BrushRadius = null;
        this.cleanupBackgroundCleanupBackground3Path = null;
        this.cleanupBackgroundCleanupBackground4BrushPressure = null;
        this.cleanupBackgroundCleanupBackground4BrushRadius = null;
        this.cleanupBackgroundCleanupBackground4Path = null;
        this.cleanupBackgroundCleanupBackground5BrushPressure = null;
        this.cleanupBackgroundCleanupBackground5BrushRadius = null;
        this.cleanupBackgroundCleanupBackground5Path = null;
        this.cleanupBackgroundCleanupBackground6BrushPressure = null;
        this.cleanupBackgroundCleanupBackground6BrushRadius = null;
        this.cleanupBackgroundCleanupBackground6Path = null;
        this.cleanupBackgroundCleanupBackground7BrushPressure = null;
        this.cleanupBackgroundCleanupBackground7BrushRadius = null;
        this.cleanupBackgroundCleanupBackground7Path = null;
        this.cleanupBackgroundCleanupBackground8BrushPressure = null;
        this.cleanupBackgroundCleanupBackground8BrushRadius = null;
        this.cleanupBackgroundCleanupBackground8Path = null;
        this.cleanupBackgroundCleanupBackground9BrushPressure = null;
        this.cleanupBackgroundCleanupBackground9BrushRadius = null;
        this.cleanupBackgroundCleanupBackground9Path = null;
        this.cleanupForegroundCleanupForeground10BrushPressure = null;
        this.cleanupForegroundCleanupForeground10BrushRadius = null;
        this.cleanupForegroundCleanupForeground10Path = null;
        this.cleanupForegroundCleanupForeground1BrushPressure = cleanupForegroundCleanupForeground1BrushPressure;
        this.cleanupForegroundCleanupForeground1BrushRadius = cleanupForegroundCleanupForeground1BrushRadius;
        this.cleanupForegroundCleanupForeground1Path = cleanupForegroundCleanupForeground1Path;
        this.cleanupForegroundCleanupForeground2BrushPressure = cleanupForegroundCleanupForeground2BrushPressure;
        this.cleanupForegroundCleanupForeground2BrushRadius = cleanupForegroundCleanupForeground2BrushRadius;
        this.cleanupForegroundCleanupForeground2Path = cleanupForegroundCleanupForeground2Path;
        this.cleanupForegroundCleanupForeground3BrushPressure = cleanupForegroundCleanupForeground3BrushPressure;
        this.cleanupForegroundCleanupForeground3BrushRadius = cleanupForegroundCleanupForeground3BrushRadius;
        this.cleanupForegroundCleanupForeground3Path = cleanupForegroundCleanupForeground3Path;
        this.cleanupForegroundCleanupForeground4BrushPressure = cleanupForegroundCleanupForeground4BrushPressure;
        this.cleanupForegroundCleanupForeground4BrushRadius = cleanupForegroundCleanupForeground4BrushRadius;
        this.cleanupForegroundCleanupForeground4Path = cleanupForegroundCleanupForeground4Path;
        this.cleanupForegroundCleanupForeground5BrushPressure = cleanupForegroundCleanupForeground5BrushPressure;
        this.cleanupForegroundCleanupForeground5BrushRadius = cleanupForegroundCleanupForeground5BrushRadius;
        this.cleanupForegroundCleanupForeground5Path = cleanupForegroundCleanupForeground5Path;
        this.cleanupForegroundCleanupForeground6BrushPressure = cleanupForegroundCleanupForeground6BrushPressure;
        this.cleanupForegroundCleanupForeground6BrushRadius = cleanupForegroundCleanupForeground6BrushRadius;
        this.cleanupForegroundCleanupForeground6Path = cleanupForegroundCleanupForeground6Path;
        this.cleanupForegroundCleanupForeground7BrushPressure = cleanupForegroundCleanupForeground7BrushPressure;
        this.cleanupForegroundCleanupForeground7BrushRadius = cleanupForegroundCleanupForeground7BrushRadius;
        this.cleanupForegroundCleanupForeground7Path = cleanupForegroundCleanupForeground7Path;
        this.cleanupForegroundCleanupForeground8BrushPressure = null;
        this.cleanupForegroundCleanupForeground8BrushRadius = null;
        this.cleanupForegroundCleanupForeground8Path = cleanupForegroundCleanupForeground8Path;
        this.cleanupForegroundCleanupForeground9BrushPressure = null;
        this.cleanupForegroundCleanupForeground9BrushRadius = null;
        this.cleanupForegroundCleanupForeground9Path = null;
        this.edgeFeather = null;
        this.edgeThin = null;
        this.edgeThreshold = null;
        this.foreground = foreground;
        this.invertExtraction = null;
        this.singleMaskHighlightRadius = null;
    }

    /**
     * Creates options for `CreateInnerOuterKeyOptions` with positional values.
     */
    public CreateInnerOuterKeyOptions(Long foreground, Long additionalForegroundForeground1, Long additionalForegroundForeground2, Long additionalForegroundForeground3, Long additionalForegroundForeground4, Long additionalForegroundForeground5, Long additionalForegroundForeground6, Long additionalForegroundForeground7, Long additionalForegroundForeground8, Long additionalForegroundForeground9, Long additionalForegroundForeground10, Long background, Long additionalBackgroundBackground1, Long additionalBackgroundBackground2, Long additionalBackgroundBackground3, Long additionalBackgroundBackground4, Long additionalBackgroundBackground5, Long additionalBackgroundBackground6, Long additionalBackgroundBackground7, Long additionalBackgroundBackground8, Long additionalBackgroundBackground9, Long additionalBackgroundBackground10, Long cleanupForegroundCleanupForeground1Path, Double cleanupForegroundCleanupForeground1BrushRadius, Double cleanupForegroundCleanupForeground1BrushPressure, Long cleanupForegroundCleanupForeground2Path, Double cleanupForegroundCleanupForeground2BrushRadius, Double cleanupForegroundCleanupForeground2BrushPressure, Long cleanupForegroundCleanupForeground3Path, Double cleanupForegroundCleanupForeground3BrushRadius, Double cleanupForegroundCleanupForeground3BrushPressure, Long cleanupForegroundCleanupForeground4Path, Double cleanupForegroundCleanupForeground4BrushRadius, Double cleanupForegroundCleanupForeground4BrushPressure, Long cleanupForegroundCleanupForeground5Path, Double cleanupForegroundCleanupForeground5BrushRadius, Double cleanupForegroundCleanupForeground5BrushPressure, Long cleanupForegroundCleanupForeground6Path, Double cleanupForegroundCleanupForeground6BrushRadius, Double cleanupForegroundCleanupForeground6BrushPressure, Long cleanupForegroundCleanupForeground7Path, Double cleanupForegroundCleanupForeground7BrushRadius, Double cleanupForegroundCleanupForeground7BrushPressure, Long cleanupForegroundCleanupForeground8Path, Double cleanupForegroundCleanupForeground8BrushRadius) {
        this.additionalBackgroundBackground1 = additionalBackgroundBackground1;
        this.additionalBackgroundBackground10 = additionalBackgroundBackground10;
        this.additionalBackgroundBackground2 = additionalBackgroundBackground2;
        this.additionalBackgroundBackground3 = additionalBackgroundBackground3;
        this.additionalBackgroundBackground4 = additionalBackgroundBackground4;
        this.additionalBackgroundBackground5 = additionalBackgroundBackground5;
        this.additionalBackgroundBackground6 = additionalBackgroundBackground6;
        this.additionalBackgroundBackground7 = additionalBackgroundBackground7;
        this.additionalBackgroundBackground8 = additionalBackgroundBackground8;
        this.additionalBackgroundBackground9 = additionalBackgroundBackground9;
        this.additionalForegroundForeground1 = additionalForegroundForeground1;
        this.additionalForegroundForeground10 = additionalForegroundForeground10;
        this.additionalForegroundForeground2 = additionalForegroundForeground2;
        this.additionalForegroundForeground3 = additionalForegroundForeground3;
        this.additionalForegroundForeground4 = additionalForegroundForeground4;
        this.additionalForegroundForeground5 = additionalForegroundForeground5;
        this.additionalForegroundForeground6 = additionalForegroundForeground6;
        this.additionalForegroundForeground7 = additionalForegroundForeground7;
        this.additionalForegroundForeground8 = additionalForegroundForeground8;
        this.additionalForegroundForeground9 = additionalForegroundForeground9;
        this.background = background;
        this.blendWithOriginal = null;
        this.cleanupBackgroundCleanupBackground10BrushPressure = null;
        this.cleanupBackgroundCleanupBackground10BrushRadius = null;
        this.cleanupBackgroundCleanupBackground10Path = null;
        this.cleanupBackgroundCleanupBackground1BrushPressure = null;
        this.cleanupBackgroundCleanupBackground1BrushRadius = null;
        this.cleanupBackgroundCleanupBackground1Path = null;
        this.cleanupBackgroundCleanupBackground2BrushPressure = null;
        this.cleanupBackgroundCleanupBackground2BrushRadius = null;
        this.cleanupBackgroundCleanupBackground2Path = null;
        this.cleanupBackgroundCleanupBackground3BrushPressure = null;
        this.cleanupBackgroundCleanupBackground3BrushRadius = null;
        this.cleanupBackgroundCleanupBackground3Path = null;
        this.cleanupBackgroundCleanupBackground4BrushPressure = null;
        this.cleanupBackgroundCleanupBackground4BrushRadius = null;
        this.cleanupBackgroundCleanupBackground4Path = null;
        this.cleanupBackgroundCleanupBackground5BrushPressure = null;
        this.cleanupBackgroundCleanupBackground5BrushRadius = null;
        this.cleanupBackgroundCleanupBackground5Path = null;
        this.cleanupBackgroundCleanupBackground6BrushPressure = null;
        this.cleanupBackgroundCleanupBackground6BrushRadius = null;
        this.cleanupBackgroundCleanupBackground6Path = null;
        this.cleanupBackgroundCleanupBackground7BrushPressure = null;
        this.cleanupBackgroundCleanupBackground7BrushRadius = null;
        this.cleanupBackgroundCleanupBackground7Path = null;
        this.cleanupBackgroundCleanupBackground8BrushPressure = null;
        this.cleanupBackgroundCleanupBackground8BrushRadius = null;
        this.cleanupBackgroundCleanupBackground8Path = null;
        this.cleanupBackgroundCleanupBackground9BrushPressure = null;
        this.cleanupBackgroundCleanupBackground9BrushRadius = null;
        this.cleanupBackgroundCleanupBackground9Path = null;
        this.cleanupForegroundCleanupForeground10BrushPressure = null;
        this.cleanupForegroundCleanupForeground10BrushRadius = null;
        this.cleanupForegroundCleanupForeground10Path = null;
        this.cleanupForegroundCleanupForeground1BrushPressure = cleanupForegroundCleanupForeground1BrushPressure;
        this.cleanupForegroundCleanupForeground1BrushRadius = cleanupForegroundCleanupForeground1BrushRadius;
        this.cleanupForegroundCleanupForeground1Path = cleanupForegroundCleanupForeground1Path;
        this.cleanupForegroundCleanupForeground2BrushPressure = cleanupForegroundCleanupForeground2BrushPressure;
        this.cleanupForegroundCleanupForeground2BrushRadius = cleanupForegroundCleanupForeground2BrushRadius;
        this.cleanupForegroundCleanupForeground2Path = cleanupForegroundCleanupForeground2Path;
        this.cleanupForegroundCleanupForeground3BrushPressure = cleanupForegroundCleanupForeground3BrushPressure;
        this.cleanupForegroundCleanupForeground3BrushRadius = cleanupForegroundCleanupForeground3BrushRadius;
        this.cleanupForegroundCleanupForeground3Path = cleanupForegroundCleanupForeground3Path;
        this.cleanupForegroundCleanupForeground4BrushPressure = cleanupForegroundCleanupForeground4BrushPressure;
        this.cleanupForegroundCleanupForeground4BrushRadius = cleanupForegroundCleanupForeground4BrushRadius;
        this.cleanupForegroundCleanupForeground4Path = cleanupForegroundCleanupForeground4Path;
        this.cleanupForegroundCleanupForeground5BrushPressure = cleanupForegroundCleanupForeground5BrushPressure;
        this.cleanupForegroundCleanupForeground5BrushRadius = cleanupForegroundCleanupForeground5BrushRadius;
        this.cleanupForegroundCleanupForeground5Path = cleanupForegroundCleanupForeground5Path;
        this.cleanupForegroundCleanupForeground6BrushPressure = cleanupForegroundCleanupForeground6BrushPressure;
        this.cleanupForegroundCleanupForeground6BrushRadius = cleanupForegroundCleanupForeground6BrushRadius;
        this.cleanupForegroundCleanupForeground6Path = cleanupForegroundCleanupForeground6Path;
        this.cleanupForegroundCleanupForeground7BrushPressure = cleanupForegroundCleanupForeground7BrushPressure;
        this.cleanupForegroundCleanupForeground7BrushRadius = cleanupForegroundCleanupForeground7BrushRadius;
        this.cleanupForegroundCleanupForeground7Path = cleanupForegroundCleanupForeground7Path;
        this.cleanupForegroundCleanupForeground8BrushPressure = null;
        this.cleanupForegroundCleanupForeground8BrushRadius = cleanupForegroundCleanupForeground8BrushRadius;
        this.cleanupForegroundCleanupForeground8Path = cleanupForegroundCleanupForeground8Path;
        this.cleanupForegroundCleanupForeground9BrushPressure = null;
        this.cleanupForegroundCleanupForeground9BrushRadius = null;
        this.cleanupForegroundCleanupForeground9Path = null;
        this.edgeFeather = null;
        this.edgeThin = null;
        this.edgeThreshold = null;
        this.foreground = foreground;
        this.invertExtraction = null;
        this.singleMaskHighlightRadius = null;
    }

    /**
     * Creates options for `CreateInnerOuterKeyOptions` with positional values.
     */
    public CreateInnerOuterKeyOptions(Long foreground, Long additionalForegroundForeground1, Long additionalForegroundForeground2, Long additionalForegroundForeground3, Long additionalForegroundForeground4, Long additionalForegroundForeground5, Long additionalForegroundForeground6, Long additionalForegroundForeground7, Long additionalForegroundForeground8, Long additionalForegroundForeground9, Long additionalForegroundForeground10, Long background, Long additionalBackgroundBackground1, Long additionalBackgroundBackground2, Long additionalBackgroundBackground3, Long additionalBackgroundBackground4, Long additionalBackgroundBackground5, Long additionalBackgroundBackground6, Long additionalBackgroundBackground7, Long additionalBackgroundBackground8, Long additionalBackgroundBackground9, Long additionalBackgroundBackground10, Long cleanupForegroundCleanupForeground1Path, Double cleanupForegroundCleanupForeground1BrushRadius, Double cleanupForegroundCleanupForeground1BrushPressure, Long cleanupForegroundCleanupForeground2Path, Double cleanupForegroundCleanupForeground2BrushRadius, Double cleanupForegroundCleanupForeground2BrushPressure, Long cleanupForegroundCleanupForeground3Path, Double cleanupForegroundCleanupForeground3BrushRadius, Double cleanupForegroundCleanupForeground3BrushPressure, Long cleanupForegroundCleanupForeground4Path, Double cleanupForegroundCleanupForeground4BrushRadius, Double cleanupForegroundCleanupForeground4BrushPressure, Long cleanupForegroundCleanupForeground5Path, Double cleanupForegroundCleanupForeground5BrushRadius, Double cleanupForegroundCleanupForeground5BrushPressure, Long cleanupForegroundCleanupForeground6Path, Double cleanupForegroundCleanupForeground6BrushRadius, Double cleanupForegroundCleanupForeground6BrushPressure, Long cleanupForegroundCleanupForeground7Path, Double cleanupForegroundCleanupForeground7BrushRadius, Double cleanupForegroundCleanupForeground7BrushPressure, Long cleanupForegroundCleanupForeground8Path, Double cleanupForegroundCleanupForeground8BrushRadius, Double cleanupForegroundCleanupForeground8BrushPressure) {
        this.additionalBackgroundBackground1 = additionalBackgroundBackground1;
        this.additionalBackgroundBackground10 = additionalBackgroundBackground10;
        this.additionalBackgroundBackground2 = additionalBackgroundBackground2;
        this.additionalBackgroundBackground3 = additionalBackgroundBackground3;
        this.additionalBackgroundBackground4 = additionalBackgroundBackground4;
        this.additionalBackgroundBackground5 = additionalBackgroundBackground5;
        this.additionalBackgroundBackground6 = additionalBackgroundBackground6;
        this.additionalBackgroundBackground7 = additionalBackgroundBackground7;
        this.additionalBackgroundBackground8 = additionalBackgroundBackground8;
        this.additionalBackgroundBackground9 = additionalBackgroundBackground9;
        this.additionalForegroundForeground1 = additionalForegroundForeground1;
        this.additionalForegroundForeground10 = additionalForegroundForeground10;
        this.additionalForegroundForeground2 = additionalForegroundForeground2;
        this.additionalForegroundForeground3 = additionalForegroundForeground3;
        this.additionalForegroundForeground4 = additionalForegroundForeground4;
        this.additionalForegroundForeground5 = additionalForegroundForeground5;
        this.additionalForegroundForeground6 = additionalForegroundForeground6;
        this.additionalForegroundForeground7 = additionalForegroundForeground7;
        this.additionalForegroundForeground8 = additionalForegroundForeground8;
        this.additionalForegroundForeground9 = additionalForegroundForeground9;
        this.background = background;
        this.blendWithOriginal = null;
        this.cleanupBackgroundCleanupBackground10BrushPressure = null;
        this.cleanupBackgroundCleanupBackground10BrushRadius = null;
        this.cleanupBackgroundCleanupBackground10Path = null;
        this.cleanupBackgroundCleanupBackground1BrushPressure = null;
        this.cleanupBackgroundCleanupBackground1BrushRadius = null;
        this.cleanupBackgroundCleanupBackground1Path = null;
        this.cleanupBackgroundCleanupBackground2BrushPressure = null;
        this.cleanupBackgroundCleanupBackground2BrushRadius = null;
        this.cleanupBackgroundCleanupBackground2Path = null;
        this.cleanupBackgroundCleanupBackground3BrushPressure = null;
        this.cleanupBackgroundCleanupBackground3BrushRadius = null;
        this.cleanupBackgroundCleanupBackground3Path = null;
        this.cleanupBackgroundCleanupBackground4BrushPressure = null;
        this.cleanupBackgroundCleanupBackground4BrushRadius = null;
        this.cleanupBackgroundCleanupBackground4Path = null;
        this.cleanupBackgroundCleanupBackground5BrushPressure = null;
        this.cleanupBackgroundCleanupBackground5BrushRadius = null;
        this.cleanupBackgroundCleanupBackground5Path = null;
        this.cleanupBackgroundCleanupBackground6BrushPressure = null;
        this.cleanupBackgroundCleanupBackground6BrushRadius = null;
        this.cleanupBackgroundCleanupBackground6Path = null;
        this.cleanupBackgroundCleanupBackground7BrushPressure = null;
        this.cleanupBackgroundCleanupBackground7BrushRadius = null;
        this.cleanupBackgroundCleanupBackground7Path = null;
        this.cleanupBackgroundCleanupBackground8BrushPressure = null;
        this.cleanupBackgroundCleanupBackground8BrushRadius = null;
        this.cleanupBackgroundCleanupBackground8Path = null;
        this.cleanupBackgroundCleanupBackground9BrushPressure = null;
        this.cleanupBackgroundCleanupBackground9BrushRadius = null;
        this.cleanupBackgroundCleanupBackground9Path = null;
        this.cleanupForegroundCleanupForeground10BrushPressure = null;
        this.cleanupForegroundCleanupForeground10BrushRadius = null;
        this.cleanupForegroundCleanupForeground10Path = null;
        this.cleanupForegroundCleanupForeground1BrushPressure = cleanupForegroundCleanupForeground1BrushPressure;
        this.cleanupForegroundCleanupForeground1BrushRadius = cleanupForegroundCleanupForeground1BrushRadius;
        this.cleanupForegroundCleanupForeground1Path = cleanupForegroundCleanupForeground1Path;
        this.cleanupForegroundCleanupForeground2BrushPressure = cleanupForegroundCleanupForeground2BrushPressure;
        this.cleanupForegroundCleanupForeground2BrushRadius = cleanupForegroundCleanupForeground2BrushRadius;
        this.cleanupForegroundCleanupForeground2Path = cleanupForegroundCleanupForeground2Path;
        this.cleanupForegroundCleanupForeground3BrushPressure = cleanupForegroundCleanupForeground3BrushPressure;
        this.cleanupForegroundCleanupForeground3BrushRadius = cleanupForegroundCleanupForeground3BrushRadius;
        this.cleanupForegroundCleanupForeground3Path = cleanupForegroundCleanupForeground3Path;
        this.cleanupForegroundCleanupForeground4BrushPressure = cleanupForegroundCleanupForeground4BrushPressure;
        this.cleanupForegroundCleanupForeground4BrushRadius = cleanupForegroundCleanupForeground4BrushRadius;
        this.cleanupForegroundCleanupForeground4Path = cleanupForegroundCleanupForeground4Path;
        this.cleanupForegroundCleanupForeground5BrushPressure = cleanupForegroundCleanupForeground5BrushPressure;
        this.cleanupForegroundCleanupForeground5BrushRadius = cleanupForegroundCleanupForeground5BrushRadius;
        this.cleanupForegroundCleanupForeground5Path = cleanupForegroundCleanupForeground5Path;
        this.cleanupForegroundCleanupForeground6BrushPressure = cleanupForegroundCleanupForeground6BrushPressure;
        this.cleanupForegroundCleanupForeground6BrushRadius = cleanupForegroundCleanupForeground6BrushRadius;
        this.cleanupForegroundCleanupForeground6Path = cleanupForegroundCleanupForeground6Path;
        this.cleanupForegroundCleanupForeground7BrushPressure = cleanupForegroundCleanupForeground7BrushPressure;
        this.cleanupForegroundCleanupForeground7BrushRadius = cleanupForegroundCleanupForeground7BrushRadius;
        this.cleanupForegroundCleanupForeground7Path = cleanupForegroundCleanupForeground7Path;
        this.cleanupForegroundCleanupForeground8BrushPressure = cleanupForegroundCleanupForeground8BrushPressure;
        this.cleanupForegroundCleanupForeground8BrushRadius = cleanupForegroundCleanupForeground8BrushRadius;
        this.cleanupForegroundCleanupForeground8Path = cleanupForegroundCleanupForeground8Path;
        this.cleanupForegroundCleanupForeground9BrushPressure = null;
        this.cleanupForegroundCleanupForeground9BrushRadius = null;
        this.cleanupForegroundCleanupForeground9Path = null;
        this.edgeFeather = null;
        this.edgeThin = null;
        this.edgeThreshold = null;
        this.foreground = foreground;
        this.invertExtraction = null;
        this.singleMaskHighlightRadius = null;
    }

    /**
     * Creates options for `CreateInnerOuterKeyOptions` with positional values.
     */
    public CreateInnerOuterKeyOptions(Long foreground, Long additionalForegroundForeground1, Long additionalForegroundForeground2, Long additionalForegroundForeground3, Long additionalForegroundForeground4, Long additionalForegroundForeground5, Long additionalForegroundForeground6, Long additionalForegroundForeground7, Long additionalForegroundForeground8, Long additionalForegroundForeground9, Long additionalForegroundForeground10, Long background, Long additionalBackgroundBackground1, Long additionalBackgroundBackground2, Long additionalBackgroundBackground3, Long additionalBackgroundBackground4, Long additionalBackgroundBackground5, Long additionalBackgroundBackground6, Long additionalBackgroundBackground7, Long additionalBackgroundBackground8, Long additionalBackgroundBackground9, Long additionalBackgroundBackground10, Long cleanupForegroundCleanupForeground1Path, Double cleanupForegroundCleanupForeground1BrushRadius, Double cleanupForegroundCleanupForeground1BrushPressure, Long cleanupForegroundCleanupForeground2Path, Double cleanupForegroundCleanupForeground2BrushRadius, Double cleanupForegroundCleanupForeground2BrushPressure, Long cleanupForegroundCleanupForeground3Path, Double cleanupForegroundCleanupForeground3BrushRadius, Double cleanupForegroundCleanupForeground3BrushPressure, Long cleanupForegroundCleanupForeground4Path, Double cleanupForegroundCleanupForeground4BrushRadius, Double cleanupForegroundCleanupForeground4BrushPressure, Long cleanupForegroundCleanupForeground5Path, Double cleanupForegroundCleanupForeground5BrushRadius, Double cleanupForegroundCleanupForeground5BrushPressure, Long cleanupForegroundCleanupForeground6Path, Double cleanupForegroundCleanupForeground6BrushRadius, Double cleanupForegroundCleanupForeground6BrushPressure, Long cleanupForegroundCleanupForeground7Path, Double cleanupForegroundCleanupForeground7BrushRadius, Double cleanupForegroundCleanupForeground7BrushPressure, Long cleanupForegroundCleanupForeground8Path, Double cleanupForegroundCleanupForeground8BrushRadius, Double cleanupForegroundCleanupForeground8BrushPressure, Long cleanupForegroundCleanupForeground9Path) {
        this.additionalBackgroundBackground1 = additionalBackgroundBackground1;
        this.additionalBackgroundBackground10 = additionalBackgroundBackground10;
        this.additionalBackgroundBackground2 = additionalBackgroundBackground2;
        this.additionalBackgroundBackground3 = additionalBackgroundBackground3;
        this.additionalBackgroundBackground4 = additionalBackgroundBackground4;
        this.additionalBackgroundBackground5 = additionalBackgroundBackground5;
        this.additionalBackgroundBackground6 = additionalBackgroundBackground6;
        this.additionalBackgroundBackground7 = additionalBackgroundBackground7;
        this.additionalBackgroundBackground8 = additionalBackgroundBackground8;
        this.additionalBackgroundBackground9 = additionalBackgroundBackground9;
        this.additionalForegroundForeground1 = additionalForegroundForeground1;
        this.additionalForegroundForeground10 = additionalForegroundForeground10;
        this.additionalForegroundForeground2 = additionalForegroundForeground2;
        this.additionalForegroundForeground3 = additionalForegroundForeground3;
        this.additionalForegroundForeground4 = additionalForegroundForeground4;
        this.additionalForegroundForeground5 = additionalForegroundForeground5;
        this.additionalForegroundForeground6 = additionalForegroundForeground6;
        this.additionalForegroundForeground7 = additionalForegroundForeground7;
        this.additionalForegroundForeground8 = additionalForegroundForeground8;
        this.additionalForegroundForeground9 = additionalForegroundForeground9;
        this.background = background;
        this.blendWithOriginal = null;
        this.cleanupBackgroundCleanupBackground10BrushPressure = null;
        this.cleanupBackgroundCleanupBackground10BrushRadius = null;
        this.cleanupBackgroundCleanupBackground10Path = null;
        this.cleanupBackgroundCleanupBackground1BrushPressure = null;
        this.cleanupBackgroundCleanupBackground1BrushRadius = null;
        this.cleanupBackgroundCleanupBackground1Path = null;
        this.cleanupBackgroundCleanupBackground2BrushPressure = null;
        this.cleanupBackgroundCleanupBackground2BrushRadius = null;
        this.cleanupBackgroundCleanupBackground2Path = null;
        this.cleanupBackgroundCleanupBackground3BrushPressure = null;
        this.cleanupBackgroundCleanupBackground3BrushRadius = null;
        this.cleanupBackgroundCleanupBackground3Path = null;
        this.cleanupBackgroundCleanupBackground4BrushPressure = null;
        this.cleanupBackgroundCleanupBackground4BrushRadius = null;
        this.cleanupBackgroundCleanupBackground4Path = null;
        this.cleanupBackgroundCleanupBackground5BrushPressure = null;
        this.cleanupBackgroundCleanupBackground5BrushRadius = null;
        this.cleanupBackgroundCleanupBackground5Path = null;
        this.cleanupBackgroundCleanupBackground6BrushPressure = null;
        this.cleanupBackgroundCleanupBackground6BrushRadius = null;
        this.cleanupBackgroundCleanupBackground6Path = null;
        this.cleanupBackgroundCleanupBackground7BrushPressure = null;
        this.cleanupBackgroundCleanupBackground7BrushRadius = null;
        this.cleanupBackgroundCleanupBackground7Path = null;
        this.cleanupBackgroundCleanupBackground8BrushPressure = null;
        this.cleanupBackgroundCleanupBackground8BrushRadius = null;
        this.cleanupBackgroundCleanupBackground8Path = null;
        this.cleanupBackgroundCleanupBackground9BrushPressure = null;
        this.cleanupBackgroundCleanupBackground9BrushRadius = null;
        this.cleanupBackgroundCleanupBackground9Path = null;
        this.cleanupForegroundCleanupForeground10BrushPressure = null;
        this.cleanupForegroundCleanupForeground10BrushRadius = null;
        this.cleanupForegroundCleanupForeground10Path = null;
        this.cleanupForegroundCleanupForeground1BrushPressure = cleanupForegroundCleanupForeground1BrushPressure;
        this.cleanupForegroundCleanupForeground1BrushRadius = cleanupForegroundCleanupForeground1BrushRadius;
        this.cleanupForegroundCleanupForeground1Path = cleanupForegroundCleanupForeground1Path;
        this.cleanupForegroundCleanupForeground2BrushPressure = cleanupForegroundCleanupForeground2BrushPressure;
        this.cleanupForegroundCleanupForeground2BrushRadius = cleanupForegroundCleanupForeground2BrushRadius;
        this.cleanupForegroundCleanupForeground2Path = cleanupForegroundCleanupForeground2Path;
        this.cleanupForegroundCleanupForeground3BrushPressure = cleanupForegroundCleanupForeground3BrushPressure;
        this.cleanupForegroundCleanupForeground3BrushRadius = cleanupForegroundCleanupForeground3BrushRadius;
        this.cleanupForegroundCleanupForeground3Path = cleanupForegroundCleanupForeground3Path;
        this.cleanupForegroundCleanupForeground4BrushPressure = cleanupForegroundCleanupForeground4BrushPressure;
        this.cleanupForegroundCleanupForeground4BrushRadius = cleanupForegroundCleanupForeground4BrushRadius;
        this.cleanupForegroundCleanupForeground4Path = cleanupForegroundCleanupForeground4Path;
        this.cleanupForegroundCleanupForeground5BrushPressure = cleanupForegroundCleanupForeground5BrushPressure;
        this.cleanupForegroundCleanupForeground5BrushRadius = cleanupForegroundCleanupForeground5BrushRadius;
        this.cleanupForegroundCleanupForeground5Path = cleanupForegroundCleanupForeground5Path;
        this.cleanupForegroundCleanupForeground6BrushPressure = cleanupForegroundCleanupForeground6BrushPressure;
        this.cleanupForegroundCleanupForeground6BrushRadius = cleanupForegroundCleanupForeground6BrushRadius;
        this.cleanupForegroundCleanupForeground6Path = cleanupForegroundCleanupForeground6Path;
        this.cleanupForegroundCleanupForeground7BrushPressure = cleanupForegroundCleanupForeground7BrushPressure;
        this.cleanupForegroundCleanupForeground7BrushRadius = cleanupForegroundCleanupForeground7BrushRadius;
        this.cleanupForegroundCleanupForeground7Path = cleanupForegroundCleanupForeground7Path;
        this.cleanupForegroundCleanupForeground8BrushPressure = cleanupForegroundCleanupForeground8BrushPressure;
        this.cleanupForegroundCleanupForeground8BrushRadius = cleanupForegroundCleanupForeground8BrushRadius;
        this.cleanupForegroundCleanupForeground8Path = cleanupForegroundCleanupForeground8Path;
        this.cleanupForegroundCleanupForeground9BrushPressure = null;
        this.cleanupForegroundCleanupForeground9BrushRadius = null;
        this.cleanupForegroundCleanupForeground9Path = cleanupForegroundCleanupForeground9Path;
        this.edgeFeather = null;
        this.edgeThin = null;
        this.edgeThreshold = null;
        this.foreground = foreground;
        this.invertExtraction = null;
        this.singleMaskHighlightRadius = null;
    }

    /**
     * Creates options for `CreateInnerOuterKeyOptions` with positional values.
     */
    public CreateInnerOuterKeyOptions(Long foreground, Long additionalForegroundForeground1, Long additionalForegroundForeground2, Long additionalForegroundForeground3, Long additionalForegroundForeground4, Long additionalForegroundForeground5, Long additionalForegroundForeground6, Long additionalForegroundForeground7, Long additionalForegroundForeground8, Long additionalForegroundForeground9, Long additionalForegroundForeground10, Long background, Long additionalBackgroundBackground1, Long additionalBackgroundBackground2, Long additionalBackgroundBackground3, Long additionalBackgroundBackground4, Long additionalBackgroundBackground5, Long additionalBackgroundBackground6, Long additionalBackgroundBackground7, Long additionalBackgroundBackground8, Long additionalBackgroundBackground9, Long additionalBackgroundBackground10, Long cleanupForegroundCleanupForeground1Path, Double cleanupForegroundCleanupForeground1BrushRadius, Double cleanupForegroundCleanupForeground1BrushPressure, Long cleanupForegroundCleanupForeground2Path, Double cleanupForegroundCleanupForeground2BrushRadius, Double cleanupForegroundCleanupForeground2BrushPressure, Long cleanupForegroundCleanupForeground3Path, Double cleanupForegroundCleanupForeground3BrushRadius, Double cleanupForegroundCleanupForeground3BrushPressure, Long cleanupForegroundCleanupForeground4Path, Double cleanupForegroundCleanupForeground4BrushRadius, Double cleanupForegroundCleanupForeground4BrushPressure, Long cleanupForegroundCleanupForeground5Path, Double cleanupForegroundCleanupForeground5BrushRadius, Double cleanupForegroundCleanupForeground5BrushPressure, Long cleanupForegroundCleanupForeground6Path, Double cleanupForegroundCleanupForeground6BrushRadius, Double cleanupForegroundCleanupForeground6BrushPressure, Long cleanupForegroundCleanupForeground7Path, Double cleanupForegroundCleanupForeground7BrushRadius, Double cleanupForegroundCleanupForeground7BrushPressure, Long cleanupForegroundCleanupForeground8Path, Double cleanupForegroundCleanupForeground8BrushRadius, Double cleanupForegroundCleanupForeground8BrushPressure, Long cleanupForegroundCleanupForeground9Path, Double cleanupForegroundCleanupForeground9BrushRadius) {
        this.additionalBackgroundBackground1 = additionalBackgroundBackground1;
        this.additionalBackgroundBackground10 = additionalBackgroundBackground10;
        this.additionalBackgroundBackground2 = additionalBackgroundBackground2;
        this.additionalBackgroundBackground3 = additionalBackgroundBackground3;
        this.additionalBackgroundBackground4 = additionalBackgroundBackground4;
        this.additionalBackgroundBackground5 = additionalBackgroundBackground5;
        this.additionalBackgroundBackground6 = additionalBackgroundBackground6;
        this.additionalBackgroundBackground7 = additionalBackgroundBackground7;
        this.additionalBackgroundBackground8 = additionalBackgroundBackground8;
        this.additionalBackgroundBackground9 = additionalBackgroundBackground9;
        this.additionalForegroundForeground1 = additionalForegroundForeground1;
        this.additionalForegroundForeground10 = additionalForegroundForeground10;
        this.additionalForegroundForeground2 = additionalForegroundForeground2;
        this.additionalForegroundForeground3 = additionalForegroundForeground3;
        this.additionalForegroundForeground4 = additionalForegroundForeground4;
        this.additionalForegroundForeground5 = additionalForegroundForeground5;
        this.additionalForegroundForeground6 = additionalForegroundForeground6;
        this.additionalForegroundForeground7 = additionalForegroundForeground7;
        this.additionalForegroundForeground8 = additionalForegroundForeground8;
        this.additionalForegroundForeground9 = additionalForegroundForeground9;
        this.background = background;
        this.blendWithOriginal = null;
        this.cleanupBackgroundCleanupBackground10BrushPressure = null;
        this.cleanupBackgroundCleanupBackground10BrushRadius = null;
        this.cleanupBackgroundCleanupBackground10Path = null;
        this.cleanupBackgroundCleanupBackground1BrushPressure = null;
        this.cleanupBackgroundCleanupBackground1BrushRadius = null;
        this.cleanupBackgroundCleanupBackground1Path = null;
        this.cleanupBackgroundCleanupBackground2BrushPressure = null;
        this.cleanupBackgroundCleanupBackground2BrushRadius = null;
        this.cleanupBackgroundCleanupBackground2Path = null;
        this.cleanupBackgroundCleanupBackground3BrushPressure = null;
        this.cleanupBackgroundCleanupBackground3BrushRadius = null;
        this.cleanupBackgroundCleanupBackground3Path = null;
        this.cleanupBackgroundCleanupBackground4BrushPressure = null;
        this.cleanupBackgroundCleanupBackground4BrushRadius = null;
        this.cleanupBackgroundCleanupBackground4Path = null;
        this.cleanupBackgroundCleanupBackground5BrushPressure = null;
        this.cleanupBackgroundCleanupBackground5BrushRadius = null;
        this.cleanupBackgroundCleanupBackground5Path = null;
        this.cleanupBackgroundCleanupBackground6BrushPressure = null;
        this.cleanupBackgroundCleanupBackground6BrushRadius = null;
        this.cleanupBackgroundCleanupBackground6Path = null;
        this.cleanupBackgroundCleanupBackground7BrushPressure = null;
        this.cleanupBackgroundCleanupBackground7BrushRadius = null;
        this.cleanupBackgroundCleanupBackground7Path = null;
        this.cleanupBackgroundCleanupBackground8BrushPressure = null;
        this.cleanupBackgroundCleanupBackground8BrushRadius = null;
        this.cleanupBackgroundCleanupBackground8Path = null;
        this.cleanupBackgroundCleanupBackground9BrushPressure = null;
        this.cleanupBackgroundCleanupBackground9BrushRadius = null;
        this.cleanupBackgroundCleanupBackground9Path = null;
        this.cleanupForegroundCleanupForeground10BrushPressure = null;
        this.cleanupForegroundCleanupForeground10BrushRadius = null;
        this.cleanupForegroundCleanupForeground10Path = null;
        this.cleanupForegroundCleanupForeground1BrushPressure = cleanupForegroundCleanupForeground1BrushPressure;
        this.cleanupForegroundCleanupForeground1BrushRadius = cleanupForegroundCleanupForeground1BrushRadius;
        this.cleanupForegroundCleanupForeground1Path = cleanupForegroundCleanupForeground1Path;
        this.cleanupForegroundCleanupForeground2BrushPressure = cleanupForegroundCleanupForeground2BrushPressure;
        this.cleanupForegroundCleanupForeground2BrushRadius = cleanupForegroundCleanupForeground2BrushRadius;
        this.cleanupForegroundCleanupForeground2Path = cleanupForegroundCleanupForeground2Path;
        this.cleanupForegroundCleanupForeground3BrushPressure = cleanupForegroundCleanupForeground3BrushPressure;
        this.cleanupForegroundCleanupForeground3BrushRadius = cleanupForegroundCleanupForeground3BrushRadius;
        this.cleanupForegroundCleanupForeground3Path = cleanupForegroundCleanupForeground3Path;
        this.cleanupForegroundCleanupForeground4BrushPressure = cleanupForegroundCleanupForeground4BrushPressure;
        this.cleanupForegroundCleanupForeground4BrushRadius = cleanupForegroundCleanupForeground4BrushRadius;
        this.cleanupForegroundCleanupForeground4Path = cleanupForegroundCleanupForeground4Path;
        this.cleanupForegroundCleanupForeground5BrushPressure = cleanupForegroundCleanupForeground5BrushPressure;
        this.cleanupForegroundCleanupForeground5BrushRadius = cleanupForegroundCleanupForeground5BrushRadius;
        this.cleanupForegroundCleanupForeground5Path = cleanupForegroundCleanupForeground5Path;
        this.cleanupForegroundCleanupForeground6BrushPressure = cleanupForegroundCleanupForeground6BrushPressure;
        this.cleanupForegroundCleanupForeground6BrushRadius = cleanupForegroundCleanupForeground6BrushRadius;
        this.cleanupForegroundCleanupForeground6Path = cleanupForegroundCleanupForeground6Path;
        this.cleanupForegroundCleanupForeground7BrushPressure = cleanupForegroundCleanupForeground7BrushPressure;
        this.cleanupForegroundCleanupForeground7BrushRadius = cleanupForegroundCleanupForeground7BrushRadius;
        this.cleanupForegroundCleanupForeground7Path = cleanupForegroundCleanupForeground7Path;
        this.cleanupForegroundCleanupForeground8BrushPressure = cleanupForegroundCleanupForeground8BrushPressure;
        this.cleanupForegroundCleanupForeground8BrushRadius = cleanupForegroundCleanupForeground8BrushRadius;
        this.cleanupForegroundCleanupForeground8Path = cleanupForegroundCleanupForeground8Path;
        this.cleanupForegroundCleanupForeground9BrushPressure = null;
        this.cleanupForegroundCleanupForeground9BrushRadius = cleanupForegroundCleanupForeground9BrushRadius;
        this.cleanupForegroundCleanupForeground9Path = cleanupForegroundCleanupForeground9Path;
        this.edgeFeather = null;
        this.edgeThin = null;
        this.edgeThreshold = null;
        this.foreground = foreground;
        this.invertExtraction = null;
        this.singleMaskHighlightRadius = null;
    }

    /**
     * Creates options for `CreateInnerOuterKeyOptions` with positional values.
     */
    public CreateInnerOuterKeyOptions(Long foreground, Long additionalForegroundForeground1, Long additionalForegroundForeground2, Long additionalForegroundForeground3, Long additionalForegroundForeground4, Long additionalForegroundForeground5, Long additionalForegroundForeground6, Long additionalForegroundForeground7, Long additionalForegroundForeground8, Long additionalForegroundForeground9, Long additionalForegroundForeground10, Long background, Long additionalBackgroundBackground1, Long additionalBackgroundBackground2, Long additionalBackgroundBackground3, Long additionalBackgroundBackground4, Long additionalBackgroundBackground5, Long additionalBackgroundBackground6, Long additionalBackgroundBackground7, Long additionalBackgroundBackground8, Long additionalBackgroundBackground9, Long additionalBackgroundBackground10, Long cleanupForegroundCleanupForeground1Path, Double cleanupForegroundCleanupForeground1BrushRadius, Double cleanupForegroundCleanupForeground1BrushPressure, Long cleanupForegroundCleanupForeground2Path, Double cleanupForegroundCleanupForeground2BrushRadius, Double cleanupForegroundCleanupForeground2BrushPressure, Long cleanupForegroundCleanupForeground3Path, Double cleanupForegroundCleanupForeground3BrushRadius, Double cleanupForegroundCleanupForeground3BrushPressure, Long cleanupForegroundCleanupForeground4Path, Double cleanupForegroundCleanupForeground4BrushRadius, Double cleanupForegroundCleanupForeground4BrushPressure, Long cleanupForegroundCleanupForeground5Path, Double cleanupForegroundCleanupForeground5BrushRadius, Double cleanupForegroundCleanupForeground5BrushPressure, Long cleanupForegroundCleanupForeground6Path, Double cleanupForegroundCleanupForeground6BrushRadius, Double cleanupForegroundCleanupForeground6BrushPressure, Long cleanupForegroundCleanupForeground7Path, Double cleanupForegroundCleanupForeground7BrushRadius, Double cleanupForegroundCleanupForeground7BrushPressure, Long cleanupForegroundCleanupForeground8Path, Double cleanupForegroundCleanupForeground8BrushRadius, Double cleanupForegroundCleanupForeground8BrushPressure, Long cleanupForegroundCleanupForeground9Path, Double cleanupForegroundCleanupForeground9BrushRadius, Double cleanupForegroundCleanupForeground9BrushPressure) {
        this.additionalBackgroundBackground1 = additionalBackgroundBackground1;
        this.additionalBackgroundBackground10 = additionalBackgroundBackground10;
        this.additionalBackgroundBackground2 = additionalBackgroundBackground2;
        this.additionalBackgroundBackground3 = additionalBackgroundBackground3;
        this.additionalBackgroundBackground4 = additionalBackgroundBackground4;
        this.additionalBackgroundBackground5 = additionalBackgroundBackground5;
        this.additionalBackgroundBackground6 = additionalBackgroundBackground6;
        this.additionalBackgroundBackground7 = additionalBackgroundBackground7;
        this.additionalBackgroundBackground8 = additionalBackgroundBackground8;
        this.additionalBackgroundBackground9 = additionalBackgroundBackground9;
        this.additionalForegroundForeground1 = additionalForegroundForeground1;
        this.additionalForegroundForeground10 = additionalForegroundForeground10;
        this.additionalForegroundForeground2 = additionalForegroundForeground2;
        this.additionalForegroundForeground3 = additionalForegroundForeground3;
        this.additionalForegroundForeground4 = additionalForegroundForeground4;
        this.additionalForegroundForeground5 = additionalForegroundForeground5;
        this.additionalForegroundForeground6 = additionalForegroundForeground6;
        this.additionalForegroundForeground7 = additionalForegroundForeground7;
        this.additionalForegroundForeground8 = additionalForegroundForeground8;
        this.additionalForegroundForeground9 = additionalForegroundForeground9;
        this.background = background;
        this.blendWithOriginal = null;
        this.cleanupBackgroundCleanupBackground10BrushPressure = null;
        this.cleanupBackgroundCleanupBackground10BrushRadius = null;
        this.cleanupBackgroundCleanupBackground10Path = null;
        this.cleanupBackgroundCleanupBackground1BrushPressure = null;
        this.cleanupBackgroundCleanupBackground1BrushRadius = null;
        this.cleanupBackgroundCleanupBackground1Path = null;
        this.cleanupBackgroundCleanupBackground2BrushPressure = null;
        this.cleanupBackgroundCleanupBackground2BrushRadius = null;
        this.cleanupBackgroundCleanupBackground2Path = null;
        this.cleanupBackgroundCleanupBackground3BrushPressure = null;
        this.cleanupBackgroundCleanupBackground3BrushRadius = null;
        this.cleanupBackgroundCleanupBackground3Path = null;
        this.cleanupBackgroundCleanupBackground4BrushPressure = null;
        this.cleanupBackgroundCleanupBackground4BrushRadius = null;
        this.cleanupBackgroundCleanupBackground4Path = null;
        this.cleanupBackgroundCleanupBackground5BrushPressure = null;
        this.cleanupBackgroundCleanupBackground5BrushRadius = null;
        this.cleanupBackgroundCleanupBackground5Path = null;
        this.cleanupBackgroundCleanupBackground6BrushPressure = null;
        this.cleanupBackgroundCleanupBackground6BrushRadius = null;
        this.cleanupBackgroundCleanupBackground6Path = null;
        this.cleanupBackgroundCleanupBackground7BrushPressure = null;
        this.cleanupBackgroundCleanupBackground7BrushRadius = null;
        this.cleanupBackgroundCleanupBackground7Path = null;
        this.cleanupBackgroundCleanupBackground8BrushPressure = null;
        this.cleanupBackgroundCleanupBackground8BrushRadius = null;
        this.cleanupBackgroundCleanupBackground8Path = null;
        this.cleanupBackgroundCleanupBackground9BrushPressure = null;
        this.cleanupBackgroundCleanupBackground9BrushRadius = null;
        this.cleanupBackgroundCleanupBackground9Path = null;
        this.cleanupForegroundCleanupForeground10BrushPressure = null;
        this.cleanupForegroundCleanupForeground10BrushRadius = null;
        this.cleanupForegroundCleanupForeground10Path = null;
        this.cleanupForegroundCleanupForeground1BrushPressure = cleanupForegroundCleanupForeground1BrushPressure;
        this.cleanupForegroundCleanupForeground1BrushRadius = cleanupForegroundCleanupForeground1BrushRadius;
        this.cleanupForegroundCleanupForeground1Path = cleanupForegroundCleanupForeground1Path;
        this.cleanupForegroundCleanupForeground2BrushPressure = cleanupForegroundCleanupForeground2BrushPressure;
        this.cleanupForegroundCleanupForeground2BrushRadius = cleanupForegroundCleanupForeground2BrushRadius;
        this.cleanupForegroundCleanupForeground2Path = cleanupForegroundCleanupForeground2Path;
        this.cleanupForegroundCleanupForeground3BrushPressure = cleanupForegroundCleanupForeground3BrushPressure;
        this.cleanupForegroundCleanupForeground3BrushRadius = cleanupForegroundCleanupForeground3BrushRadius;
        this.cleanupForegroundCleanupForeground3Path = cleanupForegroundCleanupForeground3Path;
        this.cleanupForegroundCleanupForeground4BrushPressure = cleanupForegroundCleanupForeground4BrushPressure;
        this.cleanupForegroundCleanupForeground4BrushRadius = cleanupForegroundCleanupForeground4BrushRadius;
        this.cleanupForegroundCleanupForeground4Path = cleanupForegroundCleanupForeground4Path;
        this.cleanupForegroundCleanupForeground5BrushPressure = cleanupForegroundCleanupForeground5BrushPressure;
        this.cleanupForegroundCleanupForeground5BrushRadius = cleanupForegroundCleanupForeground5BrushRadius;
        this.cleanupForegroundCleanupForeground5Path = cleanupForegroundCleanupForeground5Path;
        this.cleanupForegroundCleanupForeground6BrushPressure = cleanupForegroundCleanupForeground6BrushPressure;
        this.cleanupForegroundCleanupForeground6BrushRadius = cleanupForegroundCleanupForeground6BrushRadius;
        this.cleanupForegroundCleanupForeground6Path = cleanupForegroundCleanupForeground6Path;
        this.cleanupForegroundCleanupForeground7BrushPressure = cleanupForegroundCleanupForeground7BrushPressure;
        this.cleanupForegroundCleanupForeground7BrushRadius = cleanupForegroundCleanupForeground7BrushRadius;
        this.cleanupForegroundCleanupForeground7Path = cleanupForegroundCleanupForeground7Path;
        this.cleanupForegroundCleanupForeground8BrushPressure = cleanupForegroundCleanupForeground8BrushPressure;
        this.cleanupForegroundCleanupForeground8BrushRadius = cleanupForegroundCleanupForeground8BrushRadius;
        this.cleanupForegroundCleanupForeground8Path = cleanupForegroundCleanupForeground8Path;
        this.cleanupForegroundCleanupForeground9BrushPressure = cleanupForegroundCleanupForeground9BrushPressure;
        this.cleanupForegroundCleanupForeground9BrushRadius = cleanupForegroundCleanupForeground9BrushRadius;
        this.cleanupForegroundCleanupForeground9Path = cleanupForegroundCleanupForeground9Path;
        this.edgeFeather = null;
        this.edgeThin = null;
        this.edgeThreshold = null;
        this.foreground = foreground;
        this.invertExtraction = null;
        this.singleMaskHighlightRadius = null;
    }

    /**
     * Creates options for `CreateInnerOuterKeyOptions` with positional values.
     */
    public CreateInnerOuterKeyOptions(Long foreground, Long additionalForegroundForeground1, Long additionalForegroundForeground2, Long additionalForegroundForeground3, Long additionalForegroundForeground4, Long additionalForegroundForeground5, Long additionalForegroundForeground6, Long additionalForegroundForeground7, Long additionalForegroundForeground8, Long additionalForegroundForeground9, Long additionalForegroundForeground10, Long background, Long additionalBackgroundBackground1, Long additionalBackgroundBackground2, Long additionalBackgroundBackground3, Long additionalBackgroundBackground4, Long additionalBackgroundBackground5, Long additionalBackgroundBackground6, Long additionalBackgroundBackground7, Long additionalBackgroundBackground8, Long additionalBackgroundBackground9, Long additionalBackgroundBackground10, Long cleanupForegroundCleanupForeground1Path, Double cleanupForegroundCleanupForeground1BrushRadius, Double cleanupForegroundCleanupForeground1BrushPressure, Long cleanupForegroundCleanupForeground2Path, Double cleanupForegroundCleanupForeground2BrushRadius, Double cleanupForegroundCleanupForeground2BrushPressure, Long cleanupForegroundCleanupForeground3Path, Double cleanupForegroundCleanupForeground3BrushRadius, Double cleanupForegroundCleanupForeground3BrushPressure, Long cleanupForegroundCleanupForeground4Path, Double cleanupForegroundCleanupForeground4BrushRadius, Double cleanupForegroundCleanupForeground4BrushPressure, Long cleanupForegroundCleanupForeground5Path, Double cleanupForegroundCleanupForeground5BrushRadius, Double cleanupForegroundCleanupForeground5BrushPressure, Long cleanupForegroundCleanupForeground6Path, Double cleanupForegroundCleanupForeground6BrushRadius, Double cleanupForegroundCleanupForeground6BrushPressure, Long cleanupForegroundCleanupForeground7Path, Double cleanupForegroundCleanupForeground7BrushRadius, Double cleanupForegroundCleanupForeground7BrushPressure, Long cleanupForegroundCleanupForeground8Path, Double cleanupForegroundCleanupForeground8BrushRadius, Double cleanupForegroundCleanupForeground8BrushPressure, Long cleanupForegroundCleanupForeground9Path, Double cleanupForegroundCleanupForeground9BrushRadius, Double cleanupForegroundCleanupForeground9BrushPressure, Long cleanupForegroundCleanupForeground10Path) {
        this.additionalBackgroundBackground1 = additionalBackgroundBackground1;
        this.additionalBackgroundBackground10 = additionalBackgroundBackground10;
        this.additionalBackgroundBackground2 = additionalBackgroundBackground2;
        this.additionalBackgroundBackground3 = additionalBackgroundBackground3;
        this.additionalBackgroundBackground4 = additionalBackgroundBackground4;
        this.additionalBackgroundBackground5 = additionalBackgroundBackground5;
        this.additionalBackgroundBackground6 = additionalBackgroundBackground6;
        this.additionalBackgroundBackground7 = additionalBackgroundBackground7;
        this.additionalBackgroundBackground8 = additionalBackgroundBackground8;
        this.additionalBackgroundBackground9 = additionalBackgroundBackground9;
        this.additionalForegroundForeground1 = additionalForegroundForeground1;
        this.additionalForegroundForeground10 = additionalForegroundForeground10;
        this.additionalForegroundForeground2 = additionalForegroundForeground2;
        this.additionalForegroundForeground3 = additionalForegroundForeground3;
        this.additionalForegroundForeground4 = additionalForegroundForeground4;
        this.additionalForegroundForeground5 = additionalForegroundForeground5;
        this.additionalForegroundForeground6 = additionalForegroundForeground6;
        this.additionalForegroundForeground7 = additionalForegroundForeground7;
        this.additionalForegroundForeground8 = additionalForegroundForeground8;
        this.additionalForegroundForeground9 = additionalForegroundForeground9;
        this.background = background;
        this.blendWithOriginal = null;
        this.cleanupBackgroundCleanupBackground10BrushPressure = null;
        this.cleanupBackgroundCleanupBackground10BrushRadius = null;
        this.cleanupBackgroundCleanupBackground10Path = null;
        this.cleanupBackgroundCleanupBackground1BrushPressure = null;
        this.cleanupBackgroundCleanupBackground1BrushRadius = null;
        this.cleanupBackgroundCleanupBackground1Path = null;
        this.cleanupBackgroundCleanupBackground2BrushPressure = null;
        this.cleanupBackgroundCleanupBackground2BrushRadius = null;
        this.cleanupBackgroundCleanupBackground2Path = null;
        this.cleanupBackgroundCleanupBackground3BrushPressure = null;
        this.cleanupBackgroundCleanupBackground3BrushRadius = null;
        this.cleanupBackgroundCleanupBackground3Path = null;
        this.cleanupBackgroundCleanupBackground4BrushPressure = null;
        this.cleanupBackgroundCleanupBackground4BrushRadius = null;
        this.cleanupBackgroundCleanupBackground4Path = null;
        this.cleanupBackgroundCleanupBackground5BrushPressure = null;
        this.cleanupBackgroundCleanupBackground5BrushRadius = null;
        this.cleanupBackgroundCleanupBackground5Path = null;
        this.cleanupBackgroundCleanupBackground6BrushPressure = null;
        this.cleanupBackgroundCleanupBackground6BrushRadius = null;
        this.cleanupBackgroundCleanupBackground6Path = null;
        this.cleanupBackgroundCleanupBackground7BrushPressure = null;
        this.cleanupBackgroundCleanupBackground7BrushRadius = null;
        this.cleanupBackgroundCleanupBackground7Path = null;
        this.cleanupBackgroundCleanupBackground8BrushPressure = null;
        this.cleanupBackgroundCleanupBackground8BrushRadius = null;
        this.cleanupBackgroundCleanupBackground8Path = null;
        this.cleanupBackgroundCleanupBackground9BrushPressure = null;
        this.cleanupBackgroundCleanupBackground9BrushRadius = null;
        this.cleanupBackgroundCleanupBackground9Path = null;
        this.cleanupForegroundCleanupForeground10BrushPressure = null;
        this.cleanupForegroundCleanupForeground10BrushRadius = null;
        this.cleanupForegroundCleanupForeground10Path = cleanupForegroundCleanupForeground10Path;
        this.cleanupForegroundCleanupForeground1BrushPressure = cleanupForegroundCleanupForeground1BrushPressure;
        this.cleanupForegroundCleanupForeground1BrushRadius = cleanupForegroundCleanupForeground1BrushRadius;
        this.cleanupForegroundCleanupForeground1Path = cleanupForegroundCleanupForeground1Path;
        this.cleanupForegroundCleanupForeground2BrushPressure = cleanupForegroundCleanupForeground2BrushPressure;
        this.cleanupForegroundCleanupForeground2BrushRadius = cleanupForegroundCleanupForeground2BrushRadius;
        this.cleanupForegroundCleanupForeground2Path = cleanupForegroundCleanupForeground2Path;
        this.cleanupForegroundCleanupForeground3BrushPressure = cleanupForegroundCleanupForeground3BrushPressure;
        this.cleanupForegroundCleanupForeground3BrushRadius = cleanupForegroundCleanupForeground3BrushRadius;
        this.cleanupForegroundCleanupForeground3Path = cleanupForegroundCleanupForeground3Path;
        this.cleanupForegroundCleanupForeground4BrushPressure = cleanupForegroundCleanupForeground4BrushPressure;
        this.cleanupForegroundCleanupForeground4BrushRadius = cleanupForegroundCleanupForeground4BrushRadius;
        this.cleanupForegroundCleanupForeground4Path = cleanupForegroundCleanupForeground4Path;
        this.cleanupForegroundCleanupForeground5BrushPressure = cleanupForegroundCleanupForeground5BrushPressure;
        this.cleanupForegroundCleanupForeground5BrushRadius = cleanupForegroundCleanupForeground5BrushRadius;
        this.cleanupForegroundCleanupForeground5Path = cleanupForegroundCleanupForeground5Path;
        this.cleanupForegroundCleanupForeground6BrushPressure = cleanupForegroundCleanupForeground6BrushPressure;
        this.cleanupForegroundCleanupForeground6BrushRadius = cleanupForegroundCleanupForeground6BrushRadius;
        this.cleanupForegroundCleanupForeground6Path = cleanupForegroundCleanupForeground6Path;
        this.cleanupForegroundCleanupForeground7BrushPressure = cleanupForegroundCleanupForeground7BrushPressure;
        this.cleanupForegroundCleanupForeground7BrushRadius = cleanupForegroundCleanupForeground7BrushRadius;
        this.cleanupForegroundCleanupForeground7Path = cleanupForegroundCleanupForeground7Path;
        this.cleanupForegroundCleanupForeground8BrushPressure = cleanupForegroundCleanupForeground8BrushPressure;
        this.cleanupForegroundCleanupForeground8BrushRadius = cleanupForegroundCleanupForeground8BrushRadius;
        this.cleanupForegroundCleanupForeground8Path = cleanupForegroundCleanupForeground8Path;
        this.cleanupForegroundCleanupForeground9BrushPressure = cleanupForegroundCleanupForeground9BrushPressure;
        this.cleanupForegroundCleanupForeground9BrushRadius = cleanupForegroundCleanupForeground9BrushRadius;
        this.cleanupForegroundCleanupForeground9Path = cleanupForegroundCleanupForeground9Path;
        this.edgeFeather = null;
        this.edgeThin = null;
        this.edgeThreshold = null;
        this.foreground = foreground;
        this.invertExtraction = null;
        this.singleMaskHighlightRadius = null;
    }

    /**
     * Creates options for `CreateInnerOuterKeyOptions` with positional values.
     */
    public CreateInnerOuterKeyOptions(Long foreground, Long additionalForegroundForeground1, Long additionalForegroundForeground2, Long additionalForegroundForeground3, Long additionalForegroundForeground4, Long additionalForegroundForeground5, Long additionalForegroundForeground6, Long additionalForegroundForeground7, Long additionalForegroundForeground8, Long additionalForegroundForeground9, Long additionalForegroundForeground10, Long background, Long additionalBackgroundBackground1, Long additionalBackgroundBackground2, Long additionalBackgroundBackground3, Long additionalBackgroundBackground4, Long additionalBackgroundBackground5, Long additionalBackgroundBackground6, Long additionalBackgroundBackground7, Long additionalBackgroundBackground8, Long additionalBackgroundBackground9, Long additionalBackgroundBackground10, Long cleanupForegroundCleanupForeground1Path, Double cleanupForegroundCleanupForeground1BrushRadius, Double cleanupForegroundCleanupForeground1BrushPressure, Long cleanupForegroundCleanupForeground2Path, Double cleanupForegroundCleanupForeground2BrushRadius, Double cleanupForegroundCleanupForeground2BrushPressure, Long cleanupForegroundCleanupForeground3Path, Double cleanupForegroundCleanupForeground3BrushRadius, Double cleanupForegroundCleanupForeground3BrushPressure, Long cleanupForegroundCleanupForeground4Path, Double cleanupForegroundCleanupForeground4BrushRadius, Double cleanupForegroundCleanupForeground4BrushPressure, Long cleanupForegroundCleanupForeground5Path, Double cleanupForegroundCleanupForeground5BrushRadius, Double cleanupForegroundCleanupForeground5BrushPressure, Long cleanupForegroundCleanupForeground6Path, Double cleanupForegroundCleanupForeground6BrushRadius, Double cleanupForegroundCleanupForeground6BrushPressure, Long cleanupForegroundCleanupForeground7Path, Double cleanupForegroundCleanupForeground7BrushRadius, Double cleanupForegroundCleanupForeground7BrushPressure, Long cleanupForegroundCleanupForeground8Path, Double cleanupForegroundCleanupForeground8BrushRadius, Double cleanupForegroundCleanupForeground8BrushPressure, Long cleanupForegroundCleanupForeground9Path, Double cleanupForegroundCleanupForeground9BrushRadius, Double cleanupForegroundCleanupForeground9BrushPressure, Long cleanupForegroundCleanupForeground10Path, Double cleanupForegroundCleanupForeground10BrushRadius) {
        this.additionalBackgroundBackground1 = additionalBackgroundBackground1;
        this.additionalBackgroundBackground10 = additionalBackgroundBackground10;
        this.additionalBackgroundBackground2 = additionalBackgroundBackground2;
        this.additionalBackgroundBackground3 = additionalBackgroundBackground3;
        this.additionalBackgroundBackground4 = additionalBackgroundBackground4;
        this.additionalBackgroundBackground5 = additionalBackgroundBackground5;
        this.additionalBackgroundBackground6 = additionalBackgroundBackground6;
        this.additionalBackgroundBackground7 = additionalBackgroundBackground7;
        this.additionalBackgroundBackground8 = additionalBackgroundBackground8;
        this.additionalBackgroundBackground9 = additionalBackgroundBackground9;
        this.additionalForegroundForeground1 = additionalForegroundForeground1;
        this.additionalForegroundForeground10 = additionalForegroundForeground10;
        this.additionalForegroundForeground2 = additionalForegroundForeground2;
        this.additionalForegroundForeground3 = additionalForegroundForeground3;
        this.additionalForegroundForeground4 = additionalForegroundForeground4;
        this.additionalForegroundForeground5 = additionalForegroundForeground5;
        this.additionalForegroundForeground6 = additionalForegroundForeground6;
        this.additionalForegroundForeground7 = additionalForegroundForeground7;
        this.additionalForegroundForeground8 = additionalForegroundForeground8;
        this.additionalForegroundForeground9 = additionalForegroundForeground9;
        this.background = background;
        this.blendWithOriginal = null;
        this.cleanupBackgroundCleanupBackground10BrushPressure = null;
        this.cleanupBackgroundCleanupBackground10BrushRadius = null;
        this.cleanupBackgroundCleanupBackground10Path = null;
        this.cleanupBackgroundCleanupBackground1BrushPressure = null;
        this.cleanupBackgroundCleanupBackground1BrushRadius = null;
        this.cleanupBackgroundCleanupBackground1Path = null;
        this.cleanupBackgroundCleanupBackground2BrushPressure = null;
        this.cleanupBackgroundCleanupBackground2BrushRadius = null;
        this.cleanupBackgroundCleanupBackground2Path = null;
        this.cleanupBackgroundCleanupBackground3BrushPressure = null;
        this.cleanupBackgroundCleanupBackground3BrushRadius = null;
        this.cleanupBackgroundCleanupBackground3Path = null;
        this.cleanupBackgroundCleanupBackground4BrushPressure = null;
        this.cleanupBackgroundCleanupBackground4BrushRadius = null;
        this.cleanupBackgroundCleanupBackground4Path = null;
        this.cleanupBackgroundCleanupBackground5BrushPressure = null;
        this.cleanupBackgroundCleanupBackground5BrushRadius = null;
        this.cleanupBackgroundCleanupBackground5Path = null;
        this.cleanupBackgroundCleanupBackground6BrushPressure = null;
        this.cleanupBackgroundCleanupBackground6BrushRadius = null;
        this.cleanupBackgroundCleanupBackground6Path = null;
        this.cleanupBackgroundCleanupBackground7BrushPressure = null;
        this.cleanupBackgroundCleanupBackground7BrushRadius = null;
        this.cleanupBackgroundCleanupBackground7Path = null;
        this.cleanupBackgroundCleanupBackground8BrushPressure = null;
        this.cleanupBackgroundCleanupBackground8BrushRadius = null;
        this.cleanupBackgroundCleanupBackground8Path = null;
        this.cleanupBackgroundCleanupBackground9BrushPressure = null;
        this.cleanupBackgroundCleanupBackground9BrushRadius = null;
        this.cleanupBackgroundCleanupBackground9Path = null;
        this.cleanupForegroundCleanupForeground10BrushPressure = null;
        this.cleanupForegroundCleanupForeground10BrushRadius = cleanupForegroundCleanupForeground10BrushRadius;
        this.cleanupForegroundCleanupForeground10Path = cleanupForegroundCleanupForeground10Path;
        this.cleanupForegroundCleanupForeground1BrushPressure = cleanupForegroundCleanupForeground1BrushPressure;
        this.cleanupForegroundCleanupForeground1BrushRadius = cleanupForegroundCleanupForeground1BrushRadius;
        this.cleanupForegroundCleanupForeground1Path = cleanupForegroundCleanupForeground1Path;
        this.cleanupForegroundCleanupForeground2BrushPressure = cleanupForegroundCleanupForeground2BrushPressure;
        this.cleanupForegroundCleanupForeground2BrushRadius = cleanupForegroundCleanupForeground2BrushRadius;
        this.cleanupForegroundCleanupForeground2Path = cleanupForegroundCleanupForeground2Path;
        this.cleanupForegroundCleanupForeground3BrushPressure = cleanupForegroundCleanupForeground3BrushPressure;
        this.cleanupForegroundCleanupForeground3BrushRadius = cleanupForegroundCleanupForeground3BrushRadius;
        this.cleanupForegroundCleanupForeground3Path = cleanupForegroundCleanupForeground3Path;
        this.cleanupForegroundCleanupForeground4BrushPressure = cleanupForegroundCleanupForeground4BrushPressure;
        this.cleanupForegroundCleanupForeground4BrushRadius = cleanupForegroundCleanupForeground4BrushRadius;
        this.cleanupForegroundCleanupForeground4Path = cleanupForegroundCleanupForeground4Path;
        this.cleanupForegroundCleanupForeground5BrushPressure = cleanupForegroundCleanupForeground5BrushPressure;
        this.cleanupForegroundCleanupForeground5BrushRadius = cleanupForegroundCleanupForeground5BrushRadius;
        this.cleanupForegroundCleanupForeground5Path = cleanupForegroundCleanupForeground5Path;
        this.cleanupForegroundCleanupForeground6BrushPressure = cleanupForegroundCleanupForeground6BrushPressure;
        this.cleanupForegroundCleanupForeground6BrushRadius = cleanupForegroundCleanupForeground6BrushRadius;
        this.cleanupForegroundCleanupForeground6Path = cleanupForegroundCleanupForeground6Path;
        this.cleanupForegroundCleanupForeground7BrushPressure = cleanupForegroundCleanupForeground7BrushPressure;
        this.cleanupForegroundCleanupForeground7BrushRadius = cleanupForegroundCleanupForeground7BrushRadius;
        this.cleanupForegroundCleanupForeground7Path = cleanupForegroundCleanupForeground7Path;
        this.cleanupForegroundCleanupForeground8BrushPressure = cleanupForegroundCleanupForeground8BrushPressure;
        this.cleanupForegroundCleanupForeground8BrushRadius = cleanupForegroundCleanupForeground8BrushRadius;
        this.cleanupForegroundCleanupForeground8Path = cleanupForegroundCleanupForeground8Path;
        this.cleanupForegroundCleanupForeground9BrushPressure = cleanupForegroundCleanupForeground9BrushPressure;
        this.cleanupForegroundCleanupForeground9BrushRadius = cleanupForegroundCleanupForeground9BrushRadius;
        this.cleanupForegroundCleanupForeground9Path = cleanupForegroundCleanupForeground9Path;
        this.edgeFeather = null;
        this.edgeThin = null;
        this.edgeThreshold = null;
        this.foreground = foreground;
        this.invertExtraction = null;
        this.singleMaskHighlightRadius = null;
    }

    /**
     * Creates options for `CreateInnerOuterKeyOptions` with positional values.
     */
    public CreateInnerOuterKeyOptions(Long foreground, Long additionalForegroundForeground1, Long additionalForegroundForeground2, Long additionalForegroundForeground3, Long additionalForegroundForeground4, Long additionalForegroundForeground5, Long additionalForegroundForeground6, Long additionalForegroundForeground7, Long additionalForegroundForeground8, Long additionalForegroundForeground9, Long additionalForegroundForeground10, Long background, Long additionalBackgroundBackground1, Long additionalBackgroundBackground2, Long additionalBackgroundBackground3, Long additionalBackgroundBackground4, Long additionalBackgroundBackground5, Long additionalBackgroundBackground6, Long additionalBackgroundBackground7, Long additionalBackgroundBackground8, Long additionalBackgroundBackground9, Long additionalBackgroundBackground10, Long cleanupForegroundCleanupForeground1Path, Double cleanupForegroundCleanupForeground1BrushRadius, Double cleanupForegroundCleanupForeground1BrushPressure, Long cleanupForegroundCleanupForeground2Path, Double cleanupForegroundCleanupForeground2BrushRadius, Double cleanupForegroundCleanupForeground2BrushPressure, Long cleanupForegroundCleanupForeground3Path, Double cleanupForegroundCleanupForeground3BrushRadius, Double cleanupForegroundCleanupForeground3BrushPressure, Long cleanupForegroundCleanupForeground4Path, Double cleanupForegroundCleanupForeground4BrushRadius, Double cleanupForegroundCleanupForeground4BrushPressure, Long cleanupForegroundCleanupForeground5Path, Double cleanupForegroundCleanupForeground5BrushRadius, Double cleanupForegroundCleanupForeground5BrushPressure, Long cleanupForegroundCleanupForeground6Path, Double cleanupForegroundCleanupForeground6BrushRadius, Double cleanupForegroundCleanupForeground6BrushPressure, Long cleanupForegroundCleanupForeground7Path, Double cleanupForegroundCleanupForeground7BrushRadius, Double cleanupForegroundCleanupForeground7BrushPressure, Long cleanupForegroundCleanupForeground8Path, Double cleanupForegroundCleanupForeground8BrushRadius, Double cleanupForegroundCleanupForeground8BrushPressure, Long cleanupForegroundCleanupForeground9Path, Double cleanupForegroundCleanupForeground9BrushRadius, Double cleanupForegroundCleanupForeground9BrushPressure, Long cleanupForegroundCleanupForeground10Path, Double cleanupForegroundCleanupForeground10BrushRadius, Double cleanupForegroundCleanupForeground10BrushPressure) {
        this.additionalBackgroundBackground1 = additionalBackgroundBackground1;
        this.additionalBackgroundBackground10 = additionalBackgroundBackground10;
        this.additionalBackgroundBackground2 = additionalBackgroundBackground2;
        this.additionalBackgroundBackground3 = additionalBackgroundBackground3;
        this.additionalBackgroundBackground4 = additionalBackgroundBackground4;
        this.additionalBackgroundBackground5 = additionalBackgroundBackground5;
        this.additionalBackgroundBackground6 = additionalBackgroundBackground6;
        this.additionalBackgroundBackground7 = additionalBackgroundBackground7;
        this.additionalBackgroundBackground8 = additionalBackgroundBackground8;
        this.additionalBackgroundBackground9 = additionalBackgroundBackground9;
        this.additionalForegroundForeground1 = additionalForegroundForeground1;
        this.additionalForegroundForeground10 = additionalForegroundForeground10;
        this.additionalForegroundForeground2 = additionalForegroundForeground2;
        this.additionalForegroundForeground3 = additionalForegroundForeground3;
        this.additionalForegroundForeground4 = additionalForegroundForeground4;
        this.additionalForegroundForeground5 = additionalForegroundForeground5;
        this.additionalForegroundForeground6 = additionalForegroundForeground6;
        this.additionalForegroundForeground7 = additionalForegroundForeground7;
        this.additionalForegroundForeground8 = additionalForegroundForeground8;
        this.additionalForegroundForeground9 = additionalForegroundForeground9;
        this.background = background;
        this.blendWithOriginal = null;
        this.cleanupBackgroundCleanupBackground10BrushPressure = null;
        this.cleanupBackgroundCleanupBackground10BrushRadius = null;
        this.cleanupBackgroundCleanupBackground10Path = null;
        this.cleanupBackgroundCleanupBackground1BrushPressure = null;
        this.cleanupBackgroundCleanupBackground1BrushRadius = null;
        this.cleanupBackgroundCleanupBackground1Path = null;
        this.cleanupBackgroundCleanupBackground2BrushPressure = null;
        this.cleanupBackgroundCleanupBackground2BrushRadius = null;
        this.cleanupBackgroundCleanupBackground2Path = null;
        this.cleanupBackgroundCleanupBackground3BrushPressure = null;
        this.cleanupBackgroundCleanupBackground3BrushRadius = null;
        this.cleanupBackgroundCleanupBackground3Path = null;
        this.cleanupBackgroundCleanupBackground4BrushPressure = null;
        this.cleanupBackgroundCleanupBackground4BrushRadius = null;
        this.cleanupBackgroundCleanupBackground4Path = null;
        this.cleanupBackgroundCleanupBackground5BrushPressure = null;
        this.cleanupBackgroundCleanupBackground5BrushRadius = null;
        this.cleanupBackgroundCleanupBackground5Path = null;
        this.cleanupBackgroundCleanupBackground6BrushPressure = null;
        this.cleanupBackgroundCleanupBackground6BrushRadius = null;
        this.cleanupBackgroundCleanupBackground6Path = null;
        this.cleanupBackgroundCleanupBackground7BrushPressure = null;
        this.cleanupBackgroundCleanupBackground7BrushRadius = null;
        this.cleanupBackgroundCleanupBackground7Path = null;
        this.cleanupBackgroundCleanupBackground8BrushPressure = null;
        this.cleanupBackgroundCleanupBackground8BrushRadius = null;
        this.cleanupBackgroundCleanupBackground8Path = null;
        this.cleanupBackgroundCleanupBackground9BrushPressure = null;
        this.cleanupBackgroundCleanupBackground9BrushRadius = null;
        this.cleanupBackgroundCleanupBackground9Path = null;
        this.cleanupForegroundCleanupForeground10BrushPressure = cleanupForegroundCleanupForeground10BrushPressure;
        this.cleanupForegroundCleanupForeground10BrushRadius = cleanupForegroundCleanupForeground10BrushRadius;
        this.cleanupForegroundCleanupForeground10Path = cleanupForegroundCleanupForeground10Path;
        this.cleanupForegroundCleanupForeground1BrushPressure = cleanupForegroundCleanupForeground1BrushPressure;
        this.cleanupForegroundCleanupForeground1BrushRadius = cleanupForegroundCleanupForeground1BrushRadius;
        this.cleanupForegroundCleanupForeground1Path = cleanupForegroundCleanupForeground1Path;
        this.cleanupForegroundCleanupForeground2BrushPressure = cleanupForegroundCleanupForeground2BrushPressure;
        this.cleanupForegroundCleanupForeground2BrushRadius = cleanupForegroundCleanupForeground2BrushRadius;
        this.cleanupForegroundCleanupForeground2Path = cleanupForegroundCleanupForeground2Path;
        this.cleanupForegroundCleanupForeground3BrushPressure = cleanupForegroundCleanupForeground3BrushPressure;
        this.cleanupForegroundCleanupForeground3BrushRadius = cleanupForegroundCleanupForeground3BrushRadius;
        this.cleanupForegroundCleanupForeground3Path = cleanupForegroundCleanupForeground3Path;
        this.cleanupForegroundCleanupForeground4BrushPressure = cleanupForegroundCleanupForeground4BrushPressure;
        this.cleanupForegroundCleanupForeground4BrushRadius = cleanupForegroundCleanupForeground4BrushRadius;
        this.cleanupForegroundCleanupForeground4Path = cleanupForegroundCleanupForeground4Path;
        this.cleanupForegroundCleanupForeground5BrushPressure = cleanupForegroundCleanupForeground5BrushPressure;
        this.cleanupForegroundCleanupForeground5BrushRadius = cleanupForegroundCleanupForeground5BrushRadius;
        this.cleanupForegroundCleanupForeground5Path = cleanupForegroundCleanupForeground5Path;
        this.cleanupForegroundCleanupForeground6BrushPressure = cleanupForegroundCleanupForeground6BrushPressure;
        this.cleanupForegroundCleanupForeground6BrushRadius = cleanupForegroundCleanupForeground6BrushRadius;
        this.cleanupForegroundCleanupForeground6Path = cleanupForegroundCleanupForeground6Path;
        this.cleanupForegroundCleanupForeground7BrushPressure = cleanupForegroundCleanupForeground7BrushPressure;
        this.cleanupForegroundCleanupForeground7BrushRadius = cleanupForegroundCleanupForeground7BrushRadius;
        this.cleanupForegroundCleanupForeground7Path = cleanupForegroundCleanupForeground7Path;
        this.cleanupForegroundCleanupForeground8BrushPressure = cleanupForegroundCleanupForeground8BrushPressure;
        this.cleanupForegroundCleanupForeground8BrushRadius = cleanupForegroundCleanupForeground8BrushRadius;
        this.cleanupForegroundCleanupForeground8Path = cleanupForegroundCleanupForeground8Path;
        this.cleanupForegroundCleanupForeground9BrushPressure = cleanupForegroundCleanupForeground9BrushPressure;
        this.cleanupForegroundCleanupForeground9BrushRadius = cleanupForegroundCleanupForeground9BrushRadius;
        this.cleanupForegroundCleanupForeground9Path = cleanupForegroundCleanupForeground9Path;
        this.edgeFeather = null;
        this.edgeThin = null;
        this.edgeThreshold = null;
        this.foreground = foreground;
        this.invertExtraction = null;
        this.singleMaskHighlightRadius = null;
    }

    /**
     * Creates options for `CreateInnerOuterKeyOptions` with positional values.
     */
    public CreateInnerOuterKeyOptions(Long foreground, Long additionalForegroundForeground1, Long additionalForegroundForeground2, Long additionalForegroundForeground3, Long additionalForegroundForeground4, Long additionalForegroundForeground5, Long additionalForegroundForeground6, Long additionalForegroundForeground7, Long additionalForegroundForeground8, Long additionalForegroundForeground9, Long additionalForegroundForeground10, Long background, Long additionalBackgroundBackground1, Long additionalBackgroundBackground2, Long additionalBackgroundBackground3, Long additionalBackgroundBackground4, Long additionalBackgroundBackground5, Long additionalBackgroundBackground6, Long additionalBackgroundBackground7, Long additionalBackgroundBackground8, Long additionalBackgroundBackground9, Long additionalBackgroundBackground10, Long cleanupForegroundCleanupForeground1Path, Double cleanupForegroundCleanupForeground1BrushRadius, Double cleanupForegroundCleanupForeground1BrushPressure, Long cleanupForegroundCleanupForeground2Path, Double cleanupForegroundCleanupForeground2BrushRadius, Double cleanupForegroundCleanupForeground2BrushPressure, Long cleanupForegroundCleanupForeground3Path, Double cleanupForegroundCleanupForeground3BrushRadius, Double cleanupForegroundCleanupForeground3BrushPressure, Long cleanupForegroundCleanupForeground4Path, Double cleanupForegroundCleanupForeground4BrushRadius, Double cleanupForegroundCleanupForeground4BrushPressure, Long cleanupForegroundCleanupForeground5Path, Double cleanupForegroundCleanupForeground5BrushRadius, Double cleanupForegroundCleanupForeground5BrushPressure, Long cleanupForegroundCleanupForeground6Path, Double cleanupForegroundCleanupForeground6BrushRadius, Double cleanupForegroundCleanupForeground6BrushPressure, Long cleanupForegroundCleanupForeground7Path, Double cleanupForegroundCleanupForeground7BrushRadius, Double cleanupForegroundCleanupForeground7BrushPressure, Long cleanupForegroundCleanupForeground8Path, Double cleanupForegroundCleanupForeground8BrushRadius, Double cleanupForegroundCleanupForeground8BrushPressure, Long cleanupForegroundCleanupForeground9Path, Double cleanupForegroundCleanupForeground9BrushRadius, Double cleanupForegroundCleanupForeground9BrushPressure, Long cleanupForegroundCleanupForeground10Path, Double cleanupForegroundCleanupForeground10BrushRadius, Double cleanupForegroundCleanupForeground10BrushPressure, Long cleanupBackgroundCleanupBackground1Path) {
        this.additionalBackgroundBackground1 = additionalBackgroundBackground1;
        this.additionalBackgroundBackground10 = additionalBackgroundBackground10;
        this.additionalBackgroundBackground2 = additionalBackgroundBackground2;
        this.additionalBackgroundBackground3 = additionalBackgroundBackground3;
        this.additionalBackgroundBackground4 = additionalBackgroundBackground4;
        this.additionalBackgroundBackground5 = additionalBackgroundBackground5;
        this.additionalBackgroundBackground6 = additionalBackgroundBackground6;
        this.additionalBackgroundBackground7 = additionalBackgroundBackground7;
        this.additionalBackgroundBackground8 = additionalBackgroundBackground8;
        this.additionalBackgroundBackground9 = additionalBackgroundBackground9;
        this.additionalForegroundForeground1 = additionalForegroundForeground1;
        this.additionalForegroundForeground10 = additionalForegroundForeground10;
        this.additionalForegroundForeground2 = additionalForegroundForeground2;
        this.additionalForegroundForeground3 = additionalForegroundForeground3;
        this.additionalForegroundForeground4 = additionalForegroundForeground4;
        this.additionalForegroundForeground5 = additionalForegroundForeground5;
        this.additionalForegroundForeground6 = additionalForegroundForeground6;
        this.additionalForegroundForeground7 = additionalForegroundForeground7;
        this.additionalForegroundForeground8 = additionalForegroundForeground8;
        this.additionalForegroundForeground9 = additionalForegroundForeground9;
        this.background = background;
        this.blendWithOriginal = null;
        this.cleanupBackgroundCleanupBackground10BrushPressure = null;
        this.cleanupBackgroundCleanupBackground10BrushRadius = null;
        this.cleanupBackgroundCleanupBackground10Path = null;
        this.cleanupBackgroundCleanupBackground1BrushPressure = null;
        this.cleanupBackgroundCleanupBackground1BrushRadius = null;
        this.cleanupBackgroundCleanupBackground1Path = cleanupBackgroundCleanupBackground1Path;
        this.cleanupBackgroundCleanupBackground2BrushPressure = null;
        this.cleanupBackgroundCleanupBackground2BrushRadius = null;
        this.cleanupBackgroundCleanupBackground2Path = null;
        this.cleanupBackgroundCleanupBackground3BrushPressure = null;
        this.cleanupBackgroundCleanupBackground3BrushRadius = null;
        this.cleanupBackgroundCleanupBackground3Path = null;
        this.cleanupBackgroundCleanupBackground4BrushPressure = null;
        this.cleanupBackgroundCleanupBackground4BrushRadius = null;
        this.cleanupBackgroundCleanupBackground4Path = null;
        this.cleanupBackgroundCleanupBackground5BrushPressure = null;
        this.cleanupBackgroundCleanupBackground5BrushRadius = null;
        this.cleanupBackgroundCleanupBackground5Path = null;
        this.cleanupBackgroundCleanupBackground6BrushPressure = null;
        this.cleanupBackgroundCleanupBackground6BrushRadius = null;
        this.cleanupBackgroundCleanupBackground6Path = null;
        this.cleanupBackgroundCleanupBackground7BrushPressure = null;
        this.cleanupBackgroundCleanupBackground7BrushRadius = null;
        this.cleanupBackgroundCleanupBackground7Path = null;
        this.cleanupBackgroundCleanupBackground8BrushPressure = null;
        this.cleanupBackgroundCleanupBackground8BrushRadius = null;
        this.cleanupBackgroundCleanupBackground8Path = null;
        this.cleanupBackgroundCleanupBackground9BrushPressure = null;
        this.cleanupBackgroundCleanupBackground9BrushRadius = null;
        this.cleanupBackgroundCleanupBackground9Path = null;
        this.cleanupForegroundCleanupForeground10BrushPressure = cleanupForegroundCleanupForeground10BrushPressure;
        this.cleanupForegroundCleanupForeground10BrushRadius = cleanupForegroundCleanupForeground10BrushRadius;
        this.cleanupForegroundCleanupForeground10Path = cleanupForegroundCleanupForeground10Path;
        this.cleanupForegroundCleanupForeground1BrushPressure = cleanupForegroundCleanupForeground1BrushPressure;
        this.cleanupForegroundCleanupForeground1BrushRadius = cleanupForegroundCleanupForeground1BrushRadius;
        this.cleanupForegroundCleanupForeground1Path = cleanupForegroundCleanupForeground1Path;
        this.cleanupForegroundCleanupForeground2BrushPressure = cleanupForegroundCleanupForeground2BrushPressure;
        this.cleanupForegroundCleanupForeground2BrushRadius = cleanupForegroundCleanupForeground2BrushRadius;
        this.cleanupForegroundCleanupForeground2Path = cleanupForegroundCleanupForeground2Path;
        this.cleanupForegroundCleanupForeground3BrushPressure = cleanupForegroundCleanupForeground3BrushPressure;
        this.cleanupForegroundCleanupForeground3BrushRadius = cleanupForegroundCleanupForeground3BrushRadius;
        this.cleanupForegroundCleanupForeground3Path = cleanupForegroundCleanupForeground3Path;
        this.cleanupForegroundCleanupForeground4BrushPressure = cleanupForegroundCleanupForeground4BrushPressure;
        this.cleanupForegroundCleanupForeground4BrushRadius = cleanupForegroundCleanupForeground4BrushRadius;
        this.cleanupForegroundCleanupForeground4Path = cleanupForegroundCleanupForeground4Path;
        this.cleanupForegroundCleanupForeground5BrushPressure = cleanupForegroundCleanupForeground5BrushPressure;
        this.cleanupForegroundCleanupForeground5BrushRadius = cleanupForegroundCleanupForeground5BrushRadius;
        this.cleanupForegroundCleanupForeground5Path = cleanupForegroundCleanupForeground5Path;
        this.cleanupForegroundCleanupForeground6BrushPressure = cleanupForegroundCleanupForeground6BrushPressure;
        this.cleanupForegroundCleanupForeground6BrushRadius = cleanupForegroundCleanupForeground6BrushRadius;
        this.cleanupForegroundCleanupForeground6Path = cleanupForegroundCleanupForeground6Path;
        this.cleanupForegroundCleanupForeground7BrushPressure = cleanupForegroundCleanupForeground7BrushPressure;
        this.cleanupForegroundCleanupForeground7BrushRadius = cleanupForegroundCleanupForeground7BrushRadius;
        this.cleanupForegroundCleanupForeground7Path = cleanupForegroundCleanupForeground7Path;
        this.cleanupForegroundCleanupForeground8BrushPressure = cleanupForegroundCleanupForeground8BrushPressure;
        this.cleanupForegroundCleanupForeground8BrushRadius = cleanupForegroundCleanupForeground8BrushRadius;
        this.cleanupForegroundCleanupForeground8Path = cleanupForegroundCleanupForeground8Path;
        this.cleanupForegroundCleanupForeground9BrushPressure = cleanupForegroundCleanupForeground9BrushPressure;
        this.cleanupForegroundCleanupForeground9BrushRadius = cleanupForegroundCleanupForeground9BrushRadius;
        this.cleanupForegroundCleanupForeground9Path = cleanupForegroundCleanupForeground9Path;
        this.edgeFeather = null;
        this.edgeThin = null;
        this.edgeThreshold = null;
        this.foreground = foreground;
        this.invertExtraction = null;
        this.singleMaskHighlightRadius = null;
    }

    /**
     * Creates options for `CreateInnerOuterKeyOptions` with positional values.
     */
    public CreateInnerOuterKeyOptions(Long foreground, Long additionalForegroundForeground1, Long additionalForegroundForeground2, Long additionalForegroundForeground3, Long additionalForegroundForeground4, Long additionalForegroundForeground5, Long additionalForegroundForeground6, Long additionalForegroundForeground7, Long additionalForegroundForeground8, Long additionalForegroundForeground9, Long additionalForegroundForeground10, Long background, Long additionalBackgroundBackground1, Long additionalBackgroundBackground2, Long additionalBackgroundBackground3, Long additionalBackgroundBackground4, Long additionalBackgroundBackground5, Long additionalBackgroundBackground6, Long additionalBackgroundBackground7, Long additionalBackgroundBackground8, Long additionalBackgroundBackground9, Long additionalBackgroundBackground10, Long cleanupForegroundCleanupForeground1Path, Double cleanupForegroundCleanupForeground1BrushRadius, Double cleanupForegroundCleanupForeground1BrushPressure, Long cleanupForegroundCleanupForeground2Path, Double cleanupForegroundCleanupForeground2BrushRadius, Double cleanupForegroundCleanupForeground2BrushPressure, Long cleanupForegroundCleanupForeground3Path, Double cleanupForegroundCleanupForeground3BrushRadius, Double cleanupForegroundCleanupForeground3BrushPressure, Long cleanupForegroundCleanupForeground4Path, Double cleanupForegroundCleanupForeground4BrushRadius, Double cleanupForegroundCleanupForeground4BrushPressure, Long cleanupForegroundCleanupForeground5Path, Double cleanupForegroundCleanupForeground5BrushRadius, Double cleanupForegroundCleanupForeground5BrushPressure, Long cleanupForegroundCleanupForeground6Path, Double cleanupForegroundCleanupForeground6BrushRadius, Double cleanupForegroundCleanupForeground6BrushPressure, Long cleanupForegroundCleanupForeground7Path, Double cleanupForegroundCleanupForeground7BrushRadius, Double cleanupForegroundCleanupForeground7BrushPressure, Long cleanupForegroundCleanupForeground8Path, Double cleanupForegroundCleanupForeground8BrushRadius, Double cleanupForegroundCleanupForeground8BrushPressure, Long cleanupForegroundCleanupForeground9Path, Double cleanupForegroundCleanupForeground9BrushRadius, Double cleanupForegroundCleanupForeground9BrushPressure, Long cleanupForegroundCleanupForeground10Path, Double cleanupForegroundCleanupForeground10BrushRadius, Double cleanupForegroundCleanupForeground10BrushPressure, Long cleanupBackgroundCleanupBackground1Path, Double cleanupBackgroundCleanupBackground1BrushRadius) {
        this.additionalBackgroundBackground1 = additionalBackgroundBackground1;
        this.additionalBackgroundBackground10 = additionalBackgroundBackground10;
        this.additionalBackgroundBackground2 = additionalBackgroundBackground2;
        this.additionalBackgroundBackground3 = additionalBackgroundBackground3;
        this.additionalBackgroundBackground4 = additionalBackgroundBackground4;
        this.additionalBackgroundBackground5 = additionalBackgroundBackground5;
        this.additionalBackgroundBackground6 = additionalBackgroundBackground6;
        this.additionalBackgroundBackground7 = additionalBackgroundBackground7;
        this.additionalBackgroundBackground8 = additionalBackgroundBackground8;
        this.additionalBackgroundBackground9 = additionalBackgroundBackground9;
        this.additionalForegroundForeground1 = additionalForegroundForeground1;
        this.additionalForegroundForeground10 = additionalForegroundForeground10;
        this.additionalForegroundForeground2 = additionalForegroundForeground2;
        this.additionalForegroundForeground3 = additionalForegroundForeground3;
        this.additionalForegroundForeground4 = additionalForegroundForeground4;
        this.additionalForegroundForeground5 = additionalForegroundForeground5;
        this.additionalForegroundForeground6 = additionalForegroundForeground6;
        this.additionalForegroundForeground7 = additionalForegroundForeground7;
        this.additionalForegroundForeground8 = additionalForegroundForeground8;
        this.additionalForegroundForeground9 = additionalForegroundForeground9;
        this.background = background;
        this.blendWithOriginal = null;
        this.cleanupBackgroundCleanupBackground10BrushPressure = null;
        this.cleanupBackgroundCleanupBackground10BrushRadius = null;
        this.cleanupBackgroundCleanupBackground10Path = null;
        this.cleanupBackgroundCleanupBackground1BrushPressure = null;
        this.cleanupBackgroundCleanupBackground1BrushRadius = cleanupBackgroundCleanupBackground1BrushRadius;
        this.cleanupBackgroundCleanupBackground1Path = cleanupBackgroundCleanupBackground1Path;
        this.cleanupBackgroundCleanupBackground2BrushPressure = null;
        this.cleanupBackgroundCleanupBackground2BrushRadius = null;
        this.cleanupBackgroundCleanupBackground2Path = null;
        this.cleanupBackgroundCleanupBackground3BrushPressure = null;
        this.cleanupBackgroundCleanupBackground3BrushRadius = null;
        this.cleanupBackgroundCleanupBackground3Path = null;
        this.cleanupBackgroundCleanupBackground4BrushPressure = null;
        this.cleanupBackgroundCleanupBackground4BrushRadius = null;
        this.cleanupBackgroundCleanupBackground4Path = null;
        this.cleanupBackgroundCleanupBackground5BrushPressure = null;
        this.cleanupBackgroundCleanupBackground5BrushRadius = null;
        this.cleanupBackgroundCleanupBackground5Path = null;
        this.cleanupBackgroundCleanupBackground6BrushPressure = null;
        this.cleanupBackgroundCleanupBackground6BrushRadius = null;
        this.cleanupBackgroundCleanupBackground6Path = null;
        this.cleanupBackgroundCleanupBackground7BrushPressure = null;
        this.cleanupBackgroundCleanupBackground7BrushRadius = null;
        this.cleanupBackgroundCleanupBackground7Path = null;
        this.cleanupBackgroundCleanupBackground8BrushPressure = null;
        this.cleanupBackgroundCleanupBackground8BrushRadius = null;
        this.cleanupBackgroundCleanupBackground8Path = null;
        this.cleanupBackgroundCleanupBackground9BrushPressure = null;
        this.cleanupBackgroundCleanupBackground9BrushRadius = null;
        this.cleanupBackgroundCleanupBackground9Path = null;
        this.cleanupForegroundCleanupForeground10BrushPressure = cleanupForegroundCleanupForeground10BrushPressure;
        this.cleanupForegroundCleanupForeground10BrushRadius = cleanupForegroundCleanupForeground10BrushRadius;
        this.cleanupForegroundCleanupForeground10Path = cleanupForegroundCleanupForeground10Path;
        this.cleanupForegroundCleanupForeground1BrushPressure = cleanupForegroundCleanupForeground1BrushPressure;
        this.cleanupForegroundCleanupForeground1BrushRadius = cleanupForegroundCleanupForeground1BrushRadius;
        this.cleanupForegroundCleanupForeground1Path = cleanupForegroundCleanupForeground1Path;
        this.cleanupForegroundCleanupForeground2BrushPressure = cleanupForegroundCleanupForeground2BrushPressure;
        this.cleanupForegroundCleanupForeground2BrushRadius = cleanupForegroundCleanupForeground2BrushRadius;
        this.cleanupForegroundCleanupForeground2Path = cleanupForegroundCleanupForeground2Path;
        this.cleanupForegroundCleanupForeground3BrushPressure = cleanupForegroundCleanupForeground3BrushPressure;
        this.cleanupForegroundCleanupForeground3BrushRadius = cleanupForegroundCleanupForeground3BrushRadius;
        this.cleanupForegroundCleanupForeground3Path = cleanupForegroundCleanupForeground3Path;
        this.cleanupForegroundCleanupForeground4BrushPressure = cleanupForegroundCleanupForeground4BrushPressure;
        this.cleanupForegroundCleanupForeground4BrushRadius = cleanupForegroundCleanupForeground4BrushRadius;
        this.cleanupForegroundCleanupForeground4Path = cleanupForegroundCleanupForeground4Path;
        this.cleanupForegroundCleanupForeground5BrushPressure = cleanupForegroundCleanupForeground5BrushPressure;
        this.cleanupForegroundCleanupForeground5BrushRadius = cleanupForegroundCleanupForeground5BrushRadius;
        this.cleanupForegroundCleanupForeground5Path = cleanupForegroundCleanupForeground5Path;
        this.cleanupForegroundCleanupForeground6BrushPressure = cleanupForegroundCleanupForeground6BrushPressure;
        this.cleanupForegroundCleanupForeground6BrushRadius = cleanupForegroundCleanupForeground6BrushRadius;
        this.cleanupForegroundCleanupForeground6Path = cleanupForegroundCleanupForeground6Path;
        this.cleanupForegroundCleanupForeground7BrushPressure = cleanupForegroundCleanupForeground7BrushPressure;
        this.cleanupForegroundCleanupForeground7BrushRadius = cleanupForegroundCleanupForeground7BrushRadius;
        this.cleanupForegroundCleanupForeground7Path = cleanupForegroundCleanupForeground7Path;
        this.cleanupForegroundCleanupForeground8BrushPressure = cleanupForegroundCleanupForeground8BrushPressure;
        this.cleanupForegroundCleanupForeground8BrushRadius = cleanupForegroundCleanupForeground8BrushRadius;
        this.cleanupForegroundCleanupForeground8Path = cleanupForegroundCleanupForeground8Path;
        this.cleanupForegroundCleanupForeground9BrushPressure = cleanupForegroundCleanupForeground9BrushPressure;
        this.cleanupForegroundCleanupForeground9BrushRadius = cleanupForegroundCleanupForeground9BrushRadius;
        this.cleanupForegroundCleanupForeground9Path = cleanupForegroundCleanupForeground9Path;
        this.edgeFeather = null;
        this.edgeThin = null;
        this.edgeThreshold = null;
        this.foreground = foreground;
        this.invertExtraction = null;
        this.singleMaskHighlightRadius = null;
    }

    /**
     * Creates options for `CreateInnerOuterKeyOptions` with positional values.
     */
    public CreateInnerOuterKeyOptions(Long foreground, Long additionalForegroundForeground1, Long additionalForegroundForeground2, Long additionalForegroundForeground3, Long additionalForegroundForeground4, Long additionalForegroundForeground5, Long additionalForegroundForeground6, Long additionalForegroundForeground7, Long additionalForegroundForeground8, Long additionalForegroundForeground9, Long additionalForegroundForeground10, Long background, Long additionalBackgroundBackground1, Long additionalBackgroundBackground2, Long additionalBackgroundBackground3, Long additionalBackgroundBackground4, Long additionalBackgroundBackground5, Long additionalBackgroundBackground6, Long additionalBackgroundBackground7, Long additionalBackgroundBackground8, Long additionalBackgroundBackground9, Long additionalBackgroundBackground10, Long cleanupForegroundCleanupForeground1Path, Double cleanupForegroundCleanupForeground1BrushRadius, Double cleanupForegroundCleanupForeground1BrushPressure, Long cleanupForegroundCleanupForeground2Path, Double cleanupForegroundCleanupForeground2BrushRadius, Double cleanupForegroundCleanupForeground2BrushPressure, Long cleanupForegroundCleanupForeground3Path, Double cleanupForegroundCleanupForeground3BrushRadius, Double cleanupForegroundCleanupForeground3BrushPressure, Long cleanupForegroundCleanupForeground4Path, Double cleanupForegroundCleanupForeground4BrushRadius, Double cleanupForegroundCleanupForeground4BrushPressure, Long cleanupForegroundCleanupForeground5Path, Double cleanupForegroundCleanupForeground5BrushRadius, Double cleanupForegroundCleanupForeground5BrushPressure, Long cleanupForegroundCleanupForeground6Path, Double cleanupForegroundCleanupForeground6BrushRadius, Double cleanupForegroundCleanupForeground6BrushPressure, Long cleanupForegroundCleanupForeground7Path, Double cleanupForegroundCleanupForeground7BrushRadius, Double cleanupForegroundCleanupForeground7BrushPressure, Long cleanupForegroundCleanupForeground8Path, Double cleanupForegroundCleanupForeground8BrushRadius, Double cleanupForegroundCleanupForeground8BrushPressure, Long cleanupForegroundCleanupForeground9Path, Double cleanupForegroundCleanupForeground9BrushRadius, Double cleanupForegroundCleanupForeground9BrushPressure, Long cleanupForegroundCleanupForeground10Path, Double cleanupForegroundCleanupForeground10BrushRadius, Double cleanupForegroundCleanupForeground10BrushPressure, Long cleanupBackgroundCleanupBackground1Path, Double cleanupBackgroundCleanupBackground1BrushRadius, Double cleanupBackgroundCleanupBackground1BrushPressure) {
        this.additionalBackgroundBackground1 = additionalBackgroundBackground1;
        this.additionalBackgroundBackground10 = additionalBackgroundBackground10;
        this.additionalBackgroundBackground2 = additionalBackgroundBackground2;
        this.additionalBackgroundBackground3 = additionalBackgroundBackground3;
        this.additionalBackgroundBackground4 = additionalBackgroundBackground4;
        this.additionalBackgroundBackground5 = additionalBackgroundBackground5;
        this.additionalBackgroundBackground6 = additionalBackgroundBackground6;
        this.additionalBackgroundBackground7 = additionalBackgroundBackground7;
        this.additionalBackgroundBackground8 = additionalBackgroundBackground8;
        this.additionalBackgroundBackground9 = additionalBackgroundBackground9;
        this.additionalForegroundForeground1 = additionalForegroundForeground1;
        this.additionalForegroundForeground10 = additionalForegroundForeground10;
        this.additionalForegroundForeground2 = additionalForegroundForeground2;
        this.additionalForegroundForeground3 = additionalForegroundForeground3;
        this.additionalForegroundForeground4 = additionalForegroundForeground4;
        this.additionalForegroundForeground5 = additionalForegroundForeground5;
        this.additionalForegroundForeground6 = additionalForegroundForeground6;
        this.additionalForegroundForeground7 = additionalForegroundForeground7;
        this.additionalForegroundForeground8 = additionalForegroundForeground8;
        this.additionalForegroundForeground9 = additionalForegroundForeground9;
        this.background = background;
        this.blendWithOriginal = null;
        this.cleanupBackgroundCleanupBackground10BrushPressure = null;
        this.cleanupBackgroundCleanupBackground10BrushRadius = null;
        this.cleanupBackgroundCleanupBackground10Path = null;
        this.cleanupBackgroundCleanupBackground1BrushPressure = cleanupBackgroundCleanupBackground1BrushPressure;
        this.cleanupBackgroundCleanupBackground1BrushRadius = cleanupBackgroundCleanupBackground1BrushRadius;
        this.cleanupBackgroundCleanupBackground1Path = cleanupBackgroundCleanupBackground1Path;
        this.cleanupBackgroundCleanupBackground2BrushPressure = null;
        this.cleanupBackgroundCleanupBackground2BrushRadius = null;
        this.cleanupBackgroundCleanupBackground2Path = null;
        this.cleanupBackgroundCleanupBackground3BrushPressure = null;
        this.cleanupBackgroundCleanupBackground3BrushRadius = null;
        this.cleanupBackgroundCleanupBackground3Path = null;
        this.cleanupBackgroundCleanupBackground4BrushPressure = null;
        this.cleanupBackgroundCleanupBackground4BrushRadius = null;
        this.cleanupBackgroundCleanupBackground4Path = null;
        this.cleanupBackgroundCleanupBackground5BrushPressure = null;
        this.cleanupBackgroundCleanupBackground5BrushRadius = null;
        this.cleanupBackgroundCleanupBackground5Path = null;
        this.cleanupBackgroundCleanupBackground6BrushPressure = null;
        this.cleanupBackgroundCleanupBackground6BrushRadius = null;
        this.cleanupBackgroundCleanupBackground6Path = null;
        this.cleanupBackgroundCleanupBackground7BrushPressure = null;
        this.cleanupBackgroundCleanupBackground7BrushRadius = null;
        this.cleanupBackgroundCleanupBackground7Path = null;
        this.cleanupBackgroundCleanupBackground8BrushPressure = null;
        this.cleanupBackgroundCleanupBackground8BrushRadius = null;
        this.cleanupBackgroundCleanupBackground8Path = null;
        this.cleanupBackgroundCleanupBackground9BrushPressure = null;
        this.cleanupBackgroundCleanupBackground9BrushRadius = null;
        this.cleanupBackgroundCleanupBackground9Path = null;
        this.cleanupForegroundCleanupForeground10BrushPressure = cleanupForegroundCleanupForeground10BrushPressure;
        this.cleanupForegroundCleanupForeground10BrushRadius = cleanupForegroundCleanupForeground10BrushRadius;
        this.cleanupForegroundCleanupForeground10Path = cleanupForegroundCleanupForeground10Path;
        this.cleanupForegroundCleanupForeground1BrushPressure = cleanupForegroundCleanupForeground1BrushPressure;
        this.cleanupForegroundCleanupForeground1BrushRadius = cleanupForegroundCleanupForeground1BrushRadius;
        this.cleanupForegroundCleanupForeground1Path = cleanupForegroundCleanupForeground1Path;
        this.cleanupForegroundCleanupForeground2BrushPressure = cleanupForegroundCleanupForeground2BrushPressure;
        this.cleanupForegroundCleanupForeground2BrushRadius = cleanupForegroundCleanupForeground2BrushRadius;
        this.cleanupForegroundCleanupForeground2Path = cleanupForegroundCleanupForeground2Path;
        this.cleanupForegroundCleanupForeground3BrushPressure = cleanupForegroundCleanupForeground3BrushPressure;
        this.cleanupForegroundCleanupForeground3BrushRadius = cleanupForegroundCleanupForeground3BrushRadius;
        this.cleanupForegroundCleanupForeground3Path = cleanupForegroundCleanupForeground3Path;
        this.cleanupForegroundCleanupForeground4BrushPressure = cleanupForegroundCleanupForeground4BrushPressure;
        this.cleanupForegroundCleanupForeground4BrushRadius = cleanupForegroundCleanupForeground4BrushRadius;
        this.cleanupForegroundCleanupForeground4Path = cleanupForegroundCleanupForeground4Path;
        this.cleanupForegroundCleanupForeground5BrushPressure = cleanupForegroundCleanupForeground5BrushPressure;
        this.cleanupForegroundCleanupForeground5BrushRadius = cleanupForegroundCleanupForeground5BrushRadius;
        this.cleanupForegroundCleanupForeground5Path = cleanupForegroundCleanupForeground5Path;
        this.cleanupForegroundCleanupForeground6BrushPressure = cleanupForegroundCleanupForeground6BrushPressure;
        this.cleanupForegroundCleanupForeground6BrushRadius = cleanupForegroundCleanupForeground6BrushRadius;
        this.cleanupForegroundCleanupForeground6Path = cleanupForegroundCleanupForeground6Path;
        this.cleanupForegroundCleanupForeground7BrushPressure = cleanupForegroundCleanupForeground7BrushPressure;
        this.cleanupForegroundCleanupForeground7BrushRadius = cleanupForegroundCleanupForeground7BrushRadius;
        this.cleanupForegroundCleanupForeground7Path = cleanupForegroundCleanupForeground7Path;
        this.cleanupForegroundCleanupForeground8BrushPressure = cleanupForegroundCleanupForeground8BrushPressure;
        this.cleanupForegroundCleanupForeground8BrushRadius = cleanupForegroundCleanupForeground8BrushRadius;
        this.cleanupForegroundCleanupForeground8Path = cleanupForegroundCleanupForeground8Path;
        this.cleanupForegroundCleanupForeground9BrushPressure = cleanupForegroundCleanupForeground9BrushPressure;
        this.cleanupForegroundCleanupForeground9BrushRadius = cleanupForegroundCleanupForeground9BrushRadius;
        this.cleanupForegroundCleanupForeground9Path = cleanupForegroundCleanupForeground9Path;
        this.edgeFeather = null;
        this.edgeThin = null;
        this.edgeThreshold = null;
        this.foreground = foreground;
        this.invertExtraction = null;
        this.singleMaskHighlightRadius = null;
    }

    /**
     * Creates options for `CreateInnerOuterKeyOptions` with positional values.
     */
    public CreateInnerOuterKeyOptions(Long foreground, Long additionalForegroundForeground1, Long additionalForegroundForeground2, Long additionalForegroundForeground3, Long additionalForegroundForeground4, Long additionalForegroundForeground5, Long additionalForegroundForeground6, Long additionalForegroundForeground7, Long additionalForegroundForeground8, Long additionalForegroundForeground9, Long additionalForegroundForeground10, Long background, Long additionalBackgroundBackground1, Long additionalBackgroundBackground2, Long additionalBackgroundBackground3, Long additionalBackgroundBackground4, Long additionalBackgroundBackground5, Long additionalBackgroundBackground6, Long additionalBackgroundBackground7, Long additionalBackgroundBackground8, Long additionalBackgroundBackground9, Long additionalBackgroundBackground10, Long cleanupForegroundCleanupForeground1Path, Double cleanupForegroundCleanupForeground1BrushRadius, Double cleanupForegroundCleanupForeground1BrushPressure, Long cleanupForegroundCleanupForeground2Path, Double cleanupForegroundCleanupForeground2BrushRadius, Double cleanupForegroundCleanupForeground2BrushPressure, Long cleanupForegroundCleanupForeground3Path, Double cleanupForegroundCleanupForeground3BrushRadius, Double cleanupForegroundCleanupForeground3BrushPressure, Long cleanupForegroundCleanupForeground4Path, Double cleanupForegroundCleanupForeground4BrushRadius, Double cleanupForegroundCleanupForeground4BrushPressure, Long cleanupForegroundCleanupForeground5Path, Double cleanupForegroundCleanupForeground5BrushRadius, Double cleanupForegroundCleanupForeground5BrushPressure, Long cleanupForegroundCleanupForeground6Path, Double cleanupForegroundCleanupForeground6BrushRadius, Double cleanupForegroundCleanupForeground6BrushPressure, Long cleanupForegroundCleanupForeground7Path, Double cleanupForegroundCleanupForeground7BrushRadius, Double cleanupForegroundCleanupForeground7BrushPressure, Long cleanupForegroundCleanupForeground8Path, Double cleanupForegroundCleanupForeground8BrushRadius, Double cleanupForegroundCleanupForeground8BrushPressure, Long cleanupForegroundCleanupForeground9Path, Double cleanupForegroundCleanupForeground9BrushRadius, Double cleanupForegroundCleanupForeground9BrushPressure, Long cleanupForegroundCleanupForeground10Path, Double cleanupForegroundCleanupForeground10BrushRadius, Double cleanupForegroundCleanupForeground10BrushPressure, Long cleanupBackgroundCleanupBackground1Path, Double cleanupBackgroundCleanupBackground1BrushRadius, Double cleanupBackgroundCleanupBackground1BrushPressure, Long cleanupBackgroundCleanupBackground2Path) {
        this.additionalBackgroundBackground1 = additionalBackgroundBackground1;
        this.additionalBackgroundBackground10 = additionalBackgroundBackground10;
        this.additionalBackgroundBackground2 = additionalBackgroundBackground2;
        this.additionalBackgroundBackground3 = additionalBackgroundBackground3;
        this.additionalBackgroundBackground4 = additionalBackgroundBackground4;
        this.additionalBackgroundBackground5 = additionalBackgroundBackground5;
        this.additionalBackgroundBackground6 = additionalBackgroundBackground6;
        this.additionalBackgroundBackground7 = additionalBackgroundBackground7;
        this.additionalBackgroundBackground8 = additionalBackgroundBackground8;
        this.additionalBackgroundBackground9 = additionalBackgroundBackground9;
        this.additionalForegroundForeground1 = additionalForegroundForeground1;
        this.additionalForegroundForeground10 = additionalForegroundForeground10;
        this.additionalForegroundForeground2 = additionalForegroundForeground2;
        this.additionalForegroundForeground3 = additionalForegroundForeground3;
        this.additionalForegroundForeground4 = additionalForegroundForeground4;
        this.additionalForegroundForeground5 = additionalForegroundForeground5;
        this.additionalForegroundForeground6 = additionalForegroundForeground6;
        this.additionalForegroundForeground7 = additionalForegroundForeground7;
        this.additionalForegroundForeground8 = additionalForegroundForeground8;
        this.additionalForegroundForeground9 = additionalForegroundForeground9;
        this.background = background;
        this.blendWithOriginal = null;
        this.cleanupBackgroundCleanupBackground10BrushPressure = null;
        this.cleanupBackgroundCleanupBackground10BrushRadius = null;
        this.cleanupBackgroundCleanupBackground10Path = null;
        this.cleanupBackgroundCleanupBackground1BrushPressure = cleanupBackgroundCleanupBackground1BrushPressure;
        this.cleanupBackgroundCleanupBackground1BrushRadius = cleanupBackgroundCleanupBackground1BrushRadius;
        this.cleanupBackgroundCleanupBackground1Path = cleanupBackgroundCleanupBackground1Path;
        this.cleanupBackgroundCleanupBackground2BrushPressure = null;
        this.cleanupBackgroundCleanupBackground2BrushRadius = null;
        this.cleanupBackgroundCleanupBackground2Path = cleanupBackgroundCleanupBackground2Path;
        this.cleanupBackgroundCleanupBackground3BrushPressure = null;
        this.cleanupBackgroundCleanupBackground3BrushRadius = null;
        this.cleanupBackgroundCleanupBackground3Path = null;
        this.cleanupBackgroundCleanupBackground4BrushPressure = null;
        this.cleanupBackgroundCleanupBackground4BrushRadius = null;
        this.cleanupBackgroundCleanupBackground4Path = null;
        this.cleanupBackgroundCleanupBackground5BrushPressure = null;
        this.cleanupBackgroundCleanupBackground5BrushRadius = null;
        this.cleanupBackgroundCleanupBackground5Path = null;
        this.cleanupBackgroundCleanupBackground6BrushPressure = null;
        this.cleanupBackgroundCleanupBackground6BrushRadius = null;
        this.cleanupBackgroundCleanupBackground6Path = null;
        this.cleanupBackgroundCleanupBackground7BrushPressure = null;
        this.cleanupBackgroundCleanupBackground7BrushRadius = null;
        this.cleanupBackgroundCleanupBackground7Path = null;
        this.cleanupBackgroundCleanupBackground8BrushPressure = null;
        this.cleanupBackgroundCleanupBackground8BrushRadius = null;
        this.cleanupBackgroundCleanupBackground8Path = null;
        this.cleanupBackgroundCleanupBackground9BrushPressure = null;
        this.cleanupBackgroundCleanupBackground9BrushRadius = null;
        this.cleanupBackgroundCleanupBackground9Path = null;
        this.cleanupForegroundCleanupForeground10BrushPressure = cleanupForegroundCleanupForeground10BrushPressure;
        this.cleanupForegroundCleanupForeground10BrushRadius = cleanupForegroundCleanupForeground10BrushRadius;
        this.cleanupForegroundCleanupForeground10Path = cleanupForegroundCleanupForeground10Path;
        this.cleanupForegroundCleanupForeground1BrushPressure = cleanupForegroundCleanupForeground1BrushPressure;
        this.cleanupForegroundCleanupForeground1BrushRadius = cleanupForegroundCleanupForeground1BrushRadius;
        this.cleanupForegroundCleanupForeground1Path = cleanupForegroundCleanupForeground1Path;
        this.cleanupForegroundCleanupForeground2BrushPressure = cleanupForegroundCleanupForeground2BrushPressure;
        this.cleanupForegroundCleanupForeground2BrushRadius = cleanupForegroundCleanupForeground2BrushRadius;
        this.cleanupForegroundCleanupForeground2Path = cleanupForegroundCleanupForeground2Path;
        this.cleanupForegroundCleanupForeground3BrushPressure = cleanupForegroundCleanupForeground3BrushPressure;
        this.cleanupForegroundCleanupForeground3BrushRadius = cleanupForegroundCleanupForeground3BrushRadius;
        this.cleanupForegroundCleanupForeground3Path = cleanupForegroundCleanupForeground3Path;
        this.cleanupForegroundCleanupForeground4BrushPressure = cleanupForegroundCleanupForeground4BrushPressure;
        this.cleanupForegroundCleanupForeground4BrushRadius = cleanupForegroundCleanupForeground4BrushRadius;
        this.cleanupForegroundCleanupForeground4Path = cleanupForegroundCleanupForeground4Path;
        this.cleanupForegroundCleanupForeground5BrushPressure = cleanupForegroundCleanupForeground5BrushPressure;
        this.cleanupForegroundCleanupForeground5BrushRadius = cleanupForegroundCleanupForeground5BrushRadius;
        this.cleanupForegroundCleanupForeground5Path = cleanupForegroundCleanupForeground5Path;
        this.cleanupForegroundCleanupForeground6BrushPressure = cleanupForegroundCleanupForeground6BrushPressure;
        this.cleanupForegroundCleanupForeground6BrushRadius = cleanupForegroundCleanupForeground6BrushRadius;
        this.cleanupForegroundCleanupForeground6Path = cleanupForegroundCleanupForeground6Path;
        this.cleanupForegroundCleanupForeground7BrushPressure = cleanupForegroundCleanupForeground7BrushPressure;
        this.cleanupForegroundCleanupForeground7BrushRadius = cleanupForegroundCleanupForeground7BrushRadius;
        this.cleanupForegroundCleanupForeground7Path = cleanupForegroundCleanupForeground7Path;
        this.cleanupForegroundCleanupForeground8BrushPressure = cleanupForegroundCleanupForeground8BrushPressure;
        this.cleanupForegroundCleanupForeground8BrushRadius = cleanupForegroundCleanupForeground8BrushRadius;
        this.cleanupForegroundCleanupForeground8Path = cleanupForegroundCleanupForeground8Path;
        this.cleanupForegroundCleanupForeground9BrushPressure = cleanupForegroundCleanupForeground9BrushPressure;
        this.cleanupForegroundCleanupForeground9BrushRadius = cleanupForegroundCleanupForeground9BrushRadius;
        this.cleanupForegroundCleanupForeground9Path = cleanupForegroundCleanupForeground9Path;
        this.edgeFeather = null;
        this.edgeThin = null;
        this.edgeThreshold = null;
        this.foreground = foreground;
        this.invertExtraction = null;
        this.singleMaskHighlightRadius = null;
    }

    /**
     * Creates options for `CreateInnerOuterKeyOptions` with positional values.
     */
    public CreateInnerOuterKeyOptions(Long foreground, Long additionalForegroundForeground1, Long additionalForegroundForeground2, Long additionalForegroundForeground3, Long additionalForegroundForeground4, Long additionalForegroundForeground5, Long additionalForegroundForeground6, Long additionalForegroundForeground7, Long additionalForegroundForeground8, Long additionalForegroundForeground9, Long additionalForegroundForeground10, Long background, Long additionalBackgroundBackground1, Long additionalBackgroundBackground2, Long additionalBackgroundBackground3, Long additionalBackgroundBackground4, Long additionalBackgroundBackground5, Long additionalBackgroundBackground6, Long additionalBackgroundBackground7, Long additionalBackgroundBackground8, Long additionalBackgroundBackground9, Long additionalBackgroundBackground10, Long cleanupForegroundCleanupForeground1Path, Double cleanupForegroundCleanupForeground1BrushRadius, Double cleanupForegroundCleanupForeground1BrushPressure, Long cleanupForegroundCleanupForeground2Path, Double cleanupForegroundCleanupForeground2BrushRadius, Double cleanupForegroundCleanupForeground2BrushPressure, Long cleanupForegroundCleanupForeground3Path, Double cleanupForegroundCleanupForeground3BrushRadius, Double cleanupForegroundCleanupForeground3BrushPressure, Long cleanupForegroundCleanupForeground4Path, Double cleanupForegroundCleanupForeground4BrushRadius, Double cleanupForegroundCleanupForeground4BrushPressure, Long cleanupForegroundCleanupForeground5Path, Double cleanupForegroundCleanupForeground5BrushRadius, Double cleanupForegroundCleanupForeground5BrushPressure, Long cleanupForegroundCleanupForeground6Path, Double cleanupForegroundCleanupForeground6BrushRadius, Double cleanupForegroundCleanupForeground6BrushPressure, Long cleanupForegroundCleanupForeground7Path, Double cleanupForegroundCleanupForeground7BrushRadius, Double cleanupForegroundCleanupForeground7BrushPressure, Long cleanupForegroundCleanupForeground8Path, Double cleanupForegroundCleanupForeground8BrushRadius, Double cleanupForegroundCleanupForeground8BrushPressure, Long cleanupForegroundCleanupForeground9Path, Double cleanupForegroundCleanupForeground9BrushRadius, Double cleanupForegroundCleanupForeground9BrushPressure, Long cleanupForegroundCleanupForeground10Path, Double cleanupForegroundCleanupForeground10BrushRadius, Double cleanupForegroundCleanupForeground10BrushPressure, Long cleanupBackgroundCleanupBackground1Path, Double cleanupBackgroundCleanupBackground1BrushRadius, Double cleanupBackgroundCleanupBackground1BrushPressure, Long cleanupBackgroundCleanupBackground2Path, Double cleanupBackgroundCleanupBackground2BrushRadius) {
        this.additionalBackgroundBackground1 = additionalBackgroundBackground1;
        this.additionalBackgroundBackground10 = additionalBackgroundBackground10;
        this.additionalBackgroundBackground2 = additionalBackgroundBackground2;
        this.additionalBackgroundBackground3 = additionalBackgroundBackground3;
        this.additionalBackgroundBackground4 = additionalBackgroundBackground4;
        this.additionalBackgroundBackground5 = additionalBackgroundBackground5;
        this.additionalBackgroundBackground6 = additionalBackgroundBackground6;
        this.additionalBackgroundBackground7 = additionalBackgroundBackground7;
        this.additionalBackgroundBackground8 = additionalBackgroundBackground8;
        this.additionalBackgroundBackground9 = additionalBackgroundBackground9;
        this.additionalForegroundForeground1 = additionalForegroundForeground1;
        this.additionalForegroundForeground10 = additionalForegroundForeground10;
        this.additionalForegroundForeground2 = additionalForegroundForeground2;
        this.additionalForegroundForeground3 = additionalForegroundForeground3;
        this.additionalForegroundForeground4 = additionalForegroundForeground4;
        this.additionalForegroundForeground5 = additionalForegroundForeground5;
        this.additionalForegroundForeground6 = additionalForegroundForeground6;
        this.additionalForegroundForeground7 = additionalForegroundForeground7;
        this.additionalForegroundForeground8 = additionalForegroundForeground8;
        this.additionalForegroundForeground9 = additionalForegroundForeground9;
        this.background = background;
        this.blendWithOriginal = null;
        this.cleanupBackgroundCleanupBackground10BrushPressure = null;
        this.cleanupBackgroundCleanupBackground10BrushRadius = null;
        this.cleanupBackgroundCleanupBackground10Path = null;
        this.cleanupBackgroundCleanupBackground1BrushPressure = cleanupBackgroundCleanupBackground1BrushPressure;
        this.cleanupBackgroundCleanupBackground1BrushRadius = cleanupBackgroundCleanupBackground1BrushRadius;
        this.cleanupBackgroundCleanupBackground1Path = cleanupBackgroundCleanupBackground1Path;
        this.cleanupBackgroundCleanupBackground2BrushPressure = null;
        this.cleanupBackgroundCleanupBackground2BrushRadius = cleanupBackgroundCleanupBackground2BrushRadius;
        this.cleanupBackgroundCleanupBackground2Path = cleanupBackgroundCleanupBackground2Path;
        this.cleanupBackgroundCleanupBackground3BrushPressure = null;
        this.cleanupBackgroundCleanupBackground3BrushRadius = null;
        this.cleanupBackgroundCleanupBackground3Path = null;
        this.cleanupBackgroundCleanupBackground4BrushPressure = null;
        this.cleanupBackgroundCleanupBackground4BrushRadius = null;
        this.cleanupBackgroundCleanupBackground4Path = null;
        this.cleanupBackgroundCleanupBackground5BrushPressure = null;
        this.cleanupBackgroundCleanupBackground5BrushRadius = null;
        this.cleanupBackgroundCleanupBackground5Path = null;
        this.cleanupBackgroundCleanupBackground6BrushPressure = null;
        this.cleanupBackgroundCleanupBackground6BrushRadius = null;
        this.cleanupBackgroundCleanupBackground6Path = null;
        this.cleanupBackgroundCleanupBackground7BrushPressure = null;
        this.cleanupBackgroundCleanupBackground7BrushRadius = null;
        this.cleanupBackgroundCleanupBackground7Path = null;
        this.cleanupBackgroundCleanupBackground8BrushPressure = null;
        this.cleanupBackgroundCleanupBackground8BrushRadius = null;
        this.cleanupBackgroundCleanupBackground8Path = null;
        this.cleanupBackgroundCleanupBackground9BrushPressure = null;
        this.cleanupBackgroundCleanupBackground9BrushRadius = null;
        this.cleanupBackgroundCleanupBackground9Path = null;
        this.cleanupForegroundCleanupForeground10BrushPressure = cleanupForegroundCleanupForeground10BrushPressure;
        this.cleanupForegroundCleanupForeground10BrushRadius = cleanupForegroundCleanupForeground10BrushRadius;
        this.cleanupForegroundCleanupForeground10Path = cleanupForegroundCleanupForeground10Path;
        this.cleanupForegroundCleanupForeground1BrushPressure = cleanupForegroundCleanupForeground1BrushPressure;
        this.cleanupForegroundCleanupForeground1BrushRadius = cleanupForegroundCleanupForeground1BrushRadius;
        this.cleanupForegroundCleanupForeground1Path = cleanupForegroundCleanupForeground1Path;
        this.cleanupForegroundCleanupForeground2BrushPressure = cleanupForegroundCleanupForeground2BrushPressure;
        this.cleanupForegroundCleanupForeground2BrushRadius = cleanupForegroundCleanupForeground2BrushRadius;
        this.cleanupForegroundCleanupForeground2Path = cleanupForegroundCleanupForeground2Path;
        this.cleanupForegroundCleanupForeground3BrushPressure = cleanupForegroundCleanupForeground3BrushPressure;
        this.cleanupForegroundCleanupForeground3BrushRadius = cleanupForegroundCleanupForeground3BrushRadius;
        this.cleanupForegroundCleanupForeground3Path = cleanupForegroundCleanupForeground3Path;
        this.cleanupForegroundCleanupForeground4BrushPressure = cleanupForegroundCleanupForeground4BrushPressure;
        this.cleanupForegroundCleanupForeground4BrushRadius = cleanupForegroundCleanupForeground4BrushRadius;
        this.cleanupForegroundCleanupForeground4Path = cleanupForegroundCleanupForeground4Path;
        this.cleanupForegroundCleanupForeground5BrushPressure = cleanupForegroundCleanupForeground5BrushPressure;
        this.cleanupForegroundCleanupForeground5BrushRadius = cleanupForegroundCleanupForeground5BrushRadius;
        this.cleanupForegroundCleanupForeground5Path = cleanupForegroundCleanupForeground5Path;
        this.cleanupForegroundCleanupForeground6BrushPressure = cleanupForegroundCleanupForeground6BrushPressure;
        this.cleanupForegroundCleanupForeground6BrushRadius = cleanupForegroundCleanupForeground6BrushRadius;
        this.cleanupForegroundCleanupForeground6Path = cleanupForegroundCleanupForeground6Path;
        this.cleanupForegroundCleanupForeground7BrushPressure = cleanupForegroundCleanupForeground7BrushPressure;
        this.cleanupForegroundCleanupForeground7BrushRadius = cleanupForegroundCleanupForeground7BrushRadius;
        this.cleanupForegroundCleanupForeground7Path = cleanupForegroundCleanupForeground7Path;
        this.cleanupForegroundCleanupForeground8BrushPressure = cleanupForegroundCleanupForeground8BrushPressure;
        this.cleanupForegroundCleanupForeground8BrushRadius = cleanupForegroundCleanupForeground8BrushRadius;
        this.cleanupForegroundCleanupForeground8Path = cleanupForegroundCleanupForeground8Path;
        this.cleanupForegroundCleanupForeground9BrushPressure = cleanupForegroundCleanupForeground9BrushPressure;
        this.cleanupForegroundCleanupForeground9BrushRadius = cleanupForegroundCleanupForeground9BrushRadius;
        this.cleanupForegroundCleanupForeground9Path = cleanupForegroundCleanupForeground9Path;
        this.edgeFeather = null;
        this.edgeThin = null;
        this.edgeThreshold = null;
        this.foreground = foreground;
        this.invertExtraction = null;
        this.singleMaskHighlightRadius = null;
    }

    /**
     * Creates options for `CreateInnerOuterKeyOptions` with positional values.
     */
    public CreateInnerOuterKeyOptions(Long foreground, Long additionalForegroundForeground1, Long additionalForegroundForeground2, Long additionalForegroundForeground3, Long additionalForegroundForeground4, Long additionalForegroundForeground5, Long additionalForegroundForeground6, Long additionalForegroundForeground7, Long additionalForegroundForeground8, Long additionalForegroundForeground9, Long additionalForegroundForeground10, Long background, Long additionalBackgroundBackground1, Long additionalBackgroundBackground2, Long additionalBackgroundBackground3, Long additionalBackgroundBackground4, Long additionalBackgroundBackground5, Long additionalBackgroundBackground6, Long additionalBackgroundBackground7, Long additionalBackgroundBackground8, Long additionalBackgroundBackground9, Long additionalBackgroundBackground10, Long cleanupForegroundCleanupForeground1Path, Double cleanupForegroundCleanupForeground1BrushRadius, Double cleanupForegroundCleanupForeground1BrushPressure, Long cleanupForegroundCleanupForeground2Path, Double cleanupForegroundCleanupForeground2BrushRadius, Double cleanupForegroundCleanupForeground2BrushPressure, Long cleanupForegroundCleanupForeground3Path, Double cleanupForegroundCleanupForeground3BrushRadius, Double cleanupForegroundCleanupForeground3BrushPressure, Long cleanupForegroundCleanupForeground4Path, Double cleanupForegroundCleanupForeground4BrushRadius, Double cleanupForegroundCleanupForeground4BrushPressure, Long cleanupForegroundCleanupForeground5Path, Double cleanupForegroundCleanupForeground5BrushRadius, Double cleanupForegroundCleanupForeground5BrushPressure, Long cleanupForegroundCleanupForeground6Path, Double cleanupForegroundCleanupForeground6BrushRadius, Double cleanupForegroundCleanupForeground6BrushPressure, Long cleanupForegroundCleanupForeground7Path, Double cleanupForegroundCleanupForeground7BrushRadius, Double cleanupForegroundCleanupForeground7BrushPressure, Long cleanupForegroundCleanupForeground8Path, Double cleanupForegroundCleanupForeground8BrushRadius, Double cleanupForegroundCleanupForeground8BrushPressure, Long cleanupForegroundCleanupForeground9Path, Double cleanupForegroundCleanupForeground9BrushRadius, Double cleanupForegroundCleanupForeground9BrushPressure, Long cleanupForegroundCleanupForeground10Path, Double cleanupForegroundCleanupForeground10BrushRadius, Double cleanupForegroundCleanupForeground10BrushPressure, Long cleanupBackgroundCleanupBackground1Path, Double cleanupBackgroundCleanupBackground1BrushRadius, Double cleanupBackgroundCleanupBackground1BrushPressure, Long cleanupBackgroundCleanupBackground2Path, Double cleanupBackgroundCleanupBackground2BrushRadius, Double cleanupBackgroundCleanupBackground2BrushPressure) {
        this.additionalBackgroundBackground1 = additionalBackgroundBackground1;
        this.additionalBackgroundBackground10 = additionalBackgroundBackground10;
        this.additionalBackgroundBackground2 = additionalBackgroundBackground2;
        this.additionalBackgroundBackground3 = additionalBackgroundBackground3;
        this.additionalBackgroundBackground4 = additionalBackgroundBackground4;
        this.additionalBackgroundBackground5 = additionalBackgroundBackground5;
        this.additionalBackgroundBackground6 = additionalBackgroundBackground6;
        this.additionalBackgroundBackground7 = additionalBackgroundBackground7;
        this.additionalBackgroundBackground8 = additionalBackgroundBackground8;
        this.additionalBackgroundBackground9 = additionalBackgroundBackground9;
        this.additionalForegroundForeground1 = additionalForegroundForeground1;
        this.additionalForegroundForeground10 = additionalForegroundForeground10;
        this.additionalForegroundForeground2 = additionalForegroundForeground2;
        this.additionalForegroundForeground3 = additionalForegroundForeground3;
        this.additionalForegroundForeground4 = additionalForegroundForeground4;
        this.additionalForegroundForeground5 = additionalForegroundForeground5;
        this.additionalForegroundForeground6 = additionalForegroundForeground6;
        this.additionalForegroundForeground7 = additionalForegroundForeground7;
        this.additionalForegroundForeground8 = additionalForegroundForeground8;
        this.additionalForegroundForeground9 = additionalForegroundForeground9;
        this.background = background;
        this.blendWithOriginal = null;
        this.cleanupBackgroundCleanupBackground10BrushPressure = null;
        this.cleanupBackgroundCleanupBackground10BrushRadius = null;
        this.cleanupBackgroundCleanupBackground10Path = null;
        this.cleanupBackgroundCleanupBackground1BrushPressure = cleanupBackgroundCleanupBackground1BrushPressure;
        this.cleanupBackgroundCleanupBackground1BrushRadius = cleanupBackgroundCleanupBackground1BrushRadius;
        this.cleanupBackgroundCleanupBackground1Path = cleanupBackgroundCleanupBackground1Path;
        this.cleanupBackgroundCleanupBackground2BrushPressure = cleanupBackgroundCleanupBackground2BrushPressure;
        this.cleanupBackgroundCleanupBackground2BrushRadius = cleanupBackgroundCleanupBackground2BrushRadius;
        this.cleanupBackgroundCleanupBackground2Path = cleanupBackgroundCleanupBackground2Path;
        this.cleanupBackgroundCleanupBackground3BrushPressure = null;
        this.cleanupBackgroundCleanupBackground3BrushRadius = null;
        this.cleanupBackgroundCleanupBackground3Path = null;
        this.cleanupBackgroundCleanupBackground4BrushPressure = null;
        this.cleanupBackgroundCleanupBackground4BrushRadius = null;
        this.cleanupBackgroundCleanupBackground4Path = null;
        this.cleanupBackgroundCleanupBackground5BrushPressure = null;
        this.cleanupBackgroundCleanupBackground5BrushRadius = null;
        this.cleanupBackgroundCleanupBackground5Path = null;
        this.cleanupBackgroundCleanupBackground6BrushPressure = null;
        this.cleanupBackgroundCleanupBackground6BrushRadius = null;
        this.cleanupBackgroundCleanupBackground6Path = null;
        this.cleanupBackgroundCleanupBackground7BrushPressure = null;
        this.cleanupBackgroundCleanupBackground7BrushRadius = null;
        this.cleanupBackgroundCleanupBackground7Path = null;
        this.cleanupBackgroundCleanupBackground8BrushPressure = null;
        this.cleanupBackgroundCleanupBackground8BrushRadius = null;
        this.cleanupBackgroundCleanupBackground8Path = null;
        this.cleanupBackgroundCleanupBackground9BrushPressure = null;
        this.cleanupBackgroundCleanupBackground9BrushRadius = null;
        this.cleanupBackgroundCleanupBackground9Path = null;
        this.cleanupForegroundCleanupForeground10BrushPressure = cleanupForegroundCleanupForeground10BrushPressure;
        this.cleanupForegroundCleanupForeground10BrushRadius = cleanupForegroundCleanupForeground10BrushRadius;
        this.cleanupForegroundCleanupForeground10Path = cleanupForegroundCleanupForeground10Path;
        this.cleanupForegroundCleanupForeground1BrushPressure = cleanupForegroundCleanupForeground1BrushPressure;
        this.cleanupForegroundCleanupForeground1BrushRadius = cleanupForegroundCleanupForeground1BrushRadius;
        this.cleanupForegroundCleanupForeground1Path = cleanupForegroundCleanupForeground1Path;
        this.cleanupForegroundCleanupForeground2BrushPressure = cleanupForegroundCleanupForeground2BrushPressure;
        this.cleanupForegroundCleanupForeground2BrushRadius = cleanupForegroundCleanupForeground2BrushRadius;
        this.cleanupForegroundCleanupForeground2Path = cleanupForegroundCleanupForeground2Path;
        this.cleanupForegroundCleanupForeground3BrushPressure = cleanupForegroundCleanupForeground3BrushPressure;
        this.cleanupForegroundCleanupForeground3BrushRadius = cleanupForegroundCleanupForeground3BrushRadius;
        this.cleanupForegroundCleanupForeground3Path = cleanupForegroundCleanupForeground3Path;
        this.cleanupForegroundCleanupForeground4BrushPressure = cleanupForegroundCleanupForeground4BrushPressure;
        this.cleanupForegroundCleanupForeground4BrushRadius = cleanupForegroundCleanupForeground4BrushRadius;
        this.cleanupForegroundCleanupForeground4Path = cleanupForegroundCleanupForeground4Path;
        this.cleanupForegroundCleanupForeground5BrushPressure = cleanupForegroundCleanupForeground5BrushPressure;
        this.cleanupForegroundCleanupForeground5BrushRadius = cleanupForegroundCleanupForeground5BrushRadius;
        this.cleanupForegroundCleanupForeground5Path = cleanupForegroundCleanupForeground5Path;
        this.cleanupForegroundCleanupForeground6BrushPressure = cleanupForegroundCleanupForeground6BrushPressure;
        this.cleanupForegroundCleanupForeground6BrushRadius = cleanupForegroundCleanupForeground6BrushRadius;
        this.cleanupForegroundCleanupForeground6Path = cleanupForegroundCleanupForeground6Path;
        this.cleanupForegroundCleanupForeground7BrushPressure = cleanupForegroundCleanupForeground7BrushPressure;
        this.cleanupForegroundCleanupForeground7BrushRadius = cleanupForegroundCleanupForeground7BrushRadius;
        this.cleanupForegroundCleanupForeground7Path = cleanupForegroundCleanupForeground7Path;
        this.cleanupForegroundCleanupForeground8BrushPressure = cleanupForegroundCleanupForeground8BrushPressure;
        this.cleanupForegroundCleanupForeground8BrushRadius = cleanupForegroundCleanupForeground8BrushRadius;
        this.cleanupForegroundCleanupForeground8Path = cleanupForegroundCleanupForeground8Path;
        this.cleanupForegroundCleanupForeground9BrushPressure = cleanupForegroundCleanupForeground9BrushPressure;
        this.cleanupForegroundCleanupForeground9BrushRadius = cleanupForegroundCleanupForeground9BrushRadius;
        this.cleanupForegroundCleanupForeground9Path = cleanupForegroundCleanupForeground9Path;
        this.edgeFeather = null;
        this.edgeThin = null;
        this.edgeThreshold = null;
        this.foreground = foreground;
        this.invertExtraction = null;
        this.singleMaskHighlightRadius = null;
    }

    /**
     * Creates options for `CreateInnerOuterKeyOptions` with positional values.
     */
    public CreateInnerOuterKeyOptions(Long foreground, Long additionalForegroundForeground1, Long additionalForegroundForeground2, Long additionalForegroundForeground3, Long additionalForegroundForeground4, Long additionalForegroundForeground5, Long additionalForegroundForeground6, Long additionalForegroundForeground7, Long additionalForegroundForeground8, Long additionalForegroundForeground9, Long additionalForegroundForeground10, Long background, Long additionalBackgroundBackground1, Long additionalBackgroundBackground2, Long additionalBackgroundBackground3, Long additionalBackgroundBackground4, Long additionalBackgroundBackground5, Long additionalBackgroundBackground6, Long additionalBackgroundBackground7, Long additionalBackgroundBackground8, Long additionalBackgroundBackground9, Long additionalBackgroundBackground10, Long cleanupForegroundCleanupForeground1Path, Double cleanupForegroundCleanupForeground1BrushRadius, Double cleanupForegroundCleanupForeground1BrushPressure, Long cleanupForegroundCleanupForeground2Path, Double cleanupForegroundCleanupForeground2BrushRadius, Double cleanupForegroundCleanupForeground2BrushPressure, Long cleanupForegroundCleanupForeground3Path, Double cleanupForegroundCleanupForeground3BrushRadius, Double cleanupForegroundCleanupForeground3BrushPressure, Long cleanupForegroundCleanupForeground4Path, Double cleanupForegroundCleanupForeground4BrushRadius, Double cleanupForegroundCleanupForeground4BrushPressure, Long cleanupForegroundCleanupForeground5Path, Double cleanupForegroundCleanupForeground5BrushRadius, Double cleanupForegroundCleanupForeground5BrushPressure, Long cleanupForegroundCleanupForeground6Path, Double cleanupForegroundCleanupForeground6BrushRadius, Double cleanupForegroundCleanupForeground6BrushPressure, Long cleanupForegroundCleanupForeground7Path, Double cleanupForegroundCleanupForeground7BrushRadius, Double cleanupForegroundCleanupForeground7BrushPressure, Long cleanupForegroundCleanupForeground8Path, Double cleanupForegroundCleanupForeground8BrushRadius, Double cleanupForegroundCleanupForeground8BrushPressure, Long cleanupForegroundCleanupForeground9Path, Double cleanupForegroundCleanupForeground9BrushRadius, Double cleanupForegroundCleanupForeground9BrushPressure, Long cleanupForegroundCleanupForeground10Path, Double cleanupForegroundCleanupForeground10BrushRadius, Double cleanupForegroundCleanupForeground10BrushPressure, Long cleanupBackgroundCleanupBackground1Path, Double cleanupBackgroundCleanupBackground1BrushRadius, Double cleanupBackgroundCleanupBackground1BrushPressure, Long cleanupBackgroundCleanupBackground2Path, Double cleanupBackgroundCleanupBackground2BrushRadius, Double cleanupBackgroundCleanupBackground2BrushPressure, Long cleanupBackgroundCleanupBackground3Path) {
        this.additionalBackgroundBackground1 = additionalBackgroundBackground1;
        this.additionalBackgroundBackground10 = additionalBackgroundBackground10;
        this.additionalBackgroundBackground2 = additionalBackgroundBackground2;
        this.additionalBackgroundBackground3 = additionalBackgroundBackground3;
        this.additionalBackgroundBackground4 = additionalBackgroundBackground4;
        this.additionalBackgroundBackground5 = additionalBackgroundBackground5;
        this.additionalBackgroundBackground6 = additionalBackgroundBackground6;
        this.additionalBackgroundBackground7 = additionalBackgroundBackground7;
        this.additionalBackgroundBackground8 = additionalBackgroundBackground8;
        this.additionalBackgroundBackground9 = additionalBackgroundBackground9;
        this.additionalForegroundForeground1 = additionalForegroundForeground1;
        this.additionalForegroundForeground10 = additionalForegroundForeground10;
        this.additionalForegroundForeground2 = additionalForegroundForeground2;
        this.additionalForegroundForeground3 = additionalForegroundForeground3;
        this.additionalForegroundForeground4 = additionalForegroundForeground4;
        this.additionalForegroundForeground5 = additionalForegroundForeground5;
        this.additionalForegroundForeground6 = additionalForegroundForeground6;
        this.additionalForegroundForeground7 = additionalForegroundForeground7;
        this.additionalForegroundForeground8 = additionalForegroundForeground8;
        this.additionalForegroundForeground9 = additionalForegroundForeground9;
        this.background = background;
        this.blendWithOriginal = null;
        this.cleanupBackgroundCleanupBackground10BrushPressure = null;
        this.cleanupBackgroundCleanupBackground10BrushRadius = null;
        this.cleanupBackgroundCleanupBackground10Path = null;
        this.cleanupBackgroundCleanupBackground1BrushPressure = cleanupBackgroundCleanupBackground1BrushPressure;
        this.cleanupBackgroundCleanupBackground1BrushRadius = cleanupBackgroundCleanupBackground1BrushRadius;
        this.cleanupBackgroundCleanupBackground1Path = cleanupBackgroundCleanupBackground1Path;
        this.cleanupBackgroundCleanupBackground2BrushPressure = cleanupBackgroundCleanupBackground2BrushPressure;
        this.cleanupBackgroundCleanupBackground2BrushRadius = cleanupBackgroundCleanupBackground2BrushRadius;
        this.cleanupBackgroundCleanupBackground2Path = cleanupBackgroundCleanupBackground2Path;
        this.cleanupBackgroundCleanupBackground3BrushPressure = null;
        this.cleanupBackgroundCleanupBackground3BrushRadius = null;
        this.cleanupBackgroundCleanupBackground3Path = cleanupBackgroundCleanupBackground3Path;
        this.cleanupBackgroundCleanupBackground4BrushPressure = null;
        this.cleanupBackgroundCleanupBackground4BrushRadius = null;
        this.cleanupBackgroundCleanupBackground4Path = null;
        this.cleanupBackgroundCleanupBackground5BrushPressure = null;
        this.cleanupBackgroundCleanupBackground5BrushRadius = null;
        this.cleanupBackgroundCleanupBackground5Path = null;
        this.cleanupBackgroundCleanupBackground6BrushPressure = null;
        this.cleanupBackgroundCleanupBackground6BrushRadius = null;
        this.cleanupBackgroundCleanupBackground6Path = null;
        this.cleanupBackgroundCleanupBackground7BrushPressure = null;
        this.cleanupBackgroundCleanupBackground7BrushRadius = null;
        this.cleanupBackgroundCleanupBackground7Path = null;
        this.cleanupBackgroundCleanupBackground8BrushPressure = null;
        this.cleanupBackgroundCleanupBackground8BrushRadius = null;
        this.cleanupBackgroundCleanupBackground8Path = null;
        this.cleanupBackgroundCleanupBackground9BrushPressure = null;
        this.cleanupBackgroundCleanupBackground9BrushRadius = null;
        this.cleanupBackgroundCleanupBackground9Path = null;
        this.cleanupForegroundCleanupForeground10BrushPressure = cleanupForegroundCleanupForeground10BrushPressure;
        this.cleanupForegroundCleanupForeground10BrushRadius = cleanupForegroundCleanupForeground10BrushRadius;
        this.cleanupForegroundCleanupForeground10Path = cleanupForegroundCleanupForeground10Path;
        this.cleanupForegroundCleanupForeground1BrushPressure = cleanupForegroundCleanupForeground1BrushPressure;
        this.cleanupForegroundCleanupForeground1BrushRadius = cleanupForegroundCleanupForeground1BrushRadius;
        this.cleanupForegroundCleanupForeground1Path = cleanupForegroundCleanupForeground1Path;
        this.cleanupForegroundCleanupForeground2BrushPressure = cleanupForegroundCleanupForeground2BrushPressure;
        this.cleanupForegroundCleanupForeground2BrushRadius = cleanupForegroundCleanupForeground2BrushRadius;
        this.cleanupForegroundCleanupForeground2Path = cleanupForegroundCleanupForeground2Path;
        this.cleanupForegroundCleanupForeground3BrushPressure = cleanupForegroundCleanupForeground3BrushPressure;
        this.cleanupForegroundCleanupForeground3BrushRadius = cleanupForegroundCleanupForeground3BrushRadius;
        this.cleanupForegroundCleanupForeground3Path = cleanupForegroundCleanupForeground3Path;
        this.cleanupForegroundCleanupForeground4BrushPressure = cleanupForegroundCleanupForeground4BrushPressure;
        this.cleanupForegroundCleanupForeground4BrushRadius = cleanupForegroundCleanupForeground4BrushRadius;
        this.cleanupForegroundCleanupForeground4Path = cleanupForegroundCleanupForeground4Path;
        this.cleanupForegroundCleanupForeground5BrushPressure = cleanupForegroundCleanupForeground5BrushPressure;
        this.cleanupForegroundCleanupForeground5BrushRadius = cleanupForegroundCleanupForeground5BrushRadius;
        this.cleanupForegroundCleanupForeground5Path = cleanupForegroundCleanupForeground5Path;
        this.cleanupForegroundCleanupForeground6BrushPressure = cleanupForegroundCleanupForeground6BrushPressure;
        this.cleanupForegroundCleanupForeground6BrushRadius = cleanupForegroundCleanupForeground6BrushRadius;
        this.cleanupForegroundCleanupForeground6Path = cleanupForegroundCleanupForeground6Path;
        this.cleanupForegroundCleanupForeground7BrushPressure = cleanupForegroundCleanupForeground7BrushPressure;
        this.cleanupForegroundCleanupForeground7BrushRadius = cleanupForegroundCleanupForeground7BrushRadius;
        this.cleanupForegroundCleanupForeground7Path = cleanupForegroundCleanupForeground7Path;
        this.cleanupForegroundCleanupForeground8BrushPressure = cleanupForegroundCleanupForeground8BrushPressure;
        this.cleanupForegroundCleanupForeground8BrushRadius = cleanupForegroundCleanupForeground8BrushRadius;
        this.cleanupForegroundCleanupForeground8Path = cleanupForegroundCleanupForeground8Path;
        this.cleanupForegroundCleanupForeground9BrushPressure = cleanupForegroundCleanupForeground9BrushPressure;
        this.cleanupForegroundCleanupForeground9BrushRadius = cleanupForegroundCleanupForeground9BrushRadius;
        this.cleanupForegroundCleanupForeground9Path = cleanupForegroundCleanupForeground9Path;
        this.edgeFeather = null;
        this.edgeThin = null;
        this.edgeThreshold = null;
        this.foreground = foreground;
        this.invertExtraction = null;
        this.singleMaskHighlightRadius = null;
    }

    /**
     * Creates options for `CreateInnerOuterKeyOptions` with positional values.
     */
    public CreateInnerOuterKeyOptions(Long foreground, Long additionalForegroundForeground1, Long additionalForegroundForeground2, Long additionalForegroundForeground3, Long additionalForegroundForeground4, Long additionalForegroundForeground5, Long additionalForegroundForeground6, Long additionalForegroundForeground7, Long additionalForegroundForeground8, Long additionalForegroundForeground9, Long additionalForegroundForeground10, Long background, Long additionalBackgroundBackground1, Long additionalBackgroundBackground2, Long additionalBackgroundBackground3, Long additionalBackgroundBackground4, Long additionalBackgroundBackground5, Long additionalBackgroundBackground6, Long additionalBackgroundBackground7, Long additionalBackgroundBackground8, Long additionalBackgroundBackground9, Long additionalBackgroundBackground10, Long cleanupForegroundCleanupForeground1Path, Double cleanupForegroundCleanupForeground1BrushRadius, Double cleanupForegroundCleanupForeground1BrushPressure, Long cleanupForegroundCleanupForeground2Path, Double cleanupForegroundCleanupForeground2BrushRadius, Double cleanupForegroundCleanupForeground2BrushPressure, Long cleanupForegroundCleanupForeground3Path, Double cleanupForegroundCleanupForeground3BrushRadius, Double cleanupForegroundCleanupForeground3BrushPressure, Long cleanupForegroundCleanupForeground4Path, Double cleanupForegroundCleanupForeground4BrushRadius, Double cleanupForegroundCleanupForeground4BrushPressure, Long cleanupForegroundCleanupForeground5Path, Double cleanupForegroundCleanupForeground5BrushRadius, Double cleanupForegroundCleanupForeground5BrushPressure, Long cleanupForegroundCleanupForeground6Path, Double cleanupForegroundCleanupForeground6BrushRadius, Double cleanupForegroundCleanupForeground6BrushPressure, Long cleanupForegroundCleanupForeground7Path, Double cleanupForegroundCleanupForeground7BrushRadius, Double cleanupForegroundCleanupForeground7BrushPressure, Long cleanupForegroundCleanupForeground8Path, Double cleanupForegroundCleanupForeground8BrushRadius, Double cleanupForegroundCleanupForeground8BrushPressure, Long cleanupForegroundCleanupForeground9Path, Double cleanupForegroundCleanupForeground9BrushRadius, Double cleanupForegroundCleanupForeground9BrushPressure, Long cleanupForegroundCleanupForeground10Path, Double cleanupForegroundCleanupForeground10BrushRadius, Double cleanupForegroundCleanupForeground10BrushPressure, Long cleanupBackgroundCleanupBackground1Path, Double cleanupBackgroundCleanupBackground1BrushRadius, Double cleanupBackgroundCleanupBackground1BrushPressure, Long cleanupBackgroundCleanupBackground2Path, Double cleanupBackgroundCleanupBackground2BrushRadius, Double cleanupBackgroundCleanupBackground2BrushPressure, Long cleanupBackgroundCleanupBackground3Path, Double cleanupBackgroundCleanupBackground3BrushRadius) {
        this.additionalBackgroundBackground1 = additionalBackgroundBackground1;
        this.additionalBackgroundBackground10 = additionalBackgroundBackground10;
        this.additionalBackgroundBackground2 = additionalBackgroundBackground2;
        this.additionalBackgroundBackground3 = additionalBackgroundBackground3;
        this.additionalBackgroundBackground4 = additionalBackgroundBackground4;
        this.additionalBackgroundBackground5 = additionalBackgroundBackground5;
        this.additionalBackgroundBackground6 = additionalBackgroundBackground6;
        this.additionalBackgroundBackground7 = additionalBackgroundBackground7;
        this.additionalBackgroundBackground8 = additionalBackgroundBackground8;
        this.additionalBackgroundBackground9 = additionalBackgroundBackground9;
        this.additionalForegroundForeground1 = additionalForegroundForeground1;
        this.additionalForegroundForeground10 = additionalForegroundForeground10;
        this.additionalForegroundForeground2 = additionalForegroundForeground2;
        this.additionalForegroundForeground3 = additionalForegroundForeground3;
        this.additionalForegroundForeground4 = additionalForegroundForeground4;
        this.additionalForegroundForeground5 = additionalForegroundForeground5;
        this.additionalForegroundForeground6 = additionalForegroundForeground6;
        this.additionalForegroundForeground7 = additionalForegroundForeground7;
        this.additionalForegroundForeground8 = additionalForegroundForeground8;
        this.additionalForegroundForeground9 = additionalForegroundForeground9;
        this.background = background;
        this.blendWithOriginal = null;
        this.cleanupBackgroundCleanupBackground10BrushPressure = null;
        this.cleanupBackgroundCleanupBackground10BrushRadius = null;
        this.cleanupBackgroundCleanupBackground10Path = null;
        this.cleanupBackgroundCleanupBackground1BrushPressure = cleanupBackgroundCleanupBackground1BrushPressure;
        this.cleanupBackgroundCleanupBackground1BrushRadius = cleanupBackgroundCleanupBackground1BrushRadius;
        this.cleanupBackgroundCleanupBackground1Path = cleanupBackgroundCleanupBackground1Path;
        this.cleanupBackgroundCleanupBackground2BrushPressure = cleanupBackgroundCleanupBackground2BrushPressure;
        this.cleanupBackgroundCleanupBackground2BrushRadius = cleanupBackgroundCleanupBackground2BrushRadius;
        this.cleanupBackgroundCleanupBackground2Path = cleanupBackgroundCleanupBackground2Path;
        this.cleanupBackgroundCleanupBackground3BrushPressure = null;
        this.cleanupBackgroundCleanupBackground3BrushRadius = cleanupBackgroundCleanupBackground3BrushRadius;
        this.cleanupBackgroundCleanupBackground3Path = cleanupBackgroundCleanupBackground3Path;
        this.cleanupBackgroundCleanupBackground4BrushPressure = null;
        this.cleanupBackgroundCleanupBackground4BrushRadius = null;
        this.cleanupBackgroundCleanupBackground4Path = null;
        this.cleanupBackgroundCleanupBackground5BrushPressure = null;
        this.cleanupBackgroundCleanupBackground5BrushRadius = null;
        this.cleanupBackgroundCleanupBackground5Path = null;
        this.cleanupBackgroundCleanupBackground6BrushPressure = null;
        this.cleanupBackgroundCleanupBackground6BrushRadius = null;
        this.cleanupBackgroundCleanupBackground6Path = null;
        this.cleanupBackgroundCleanupBackground7BrushPressure = null;
        this.cleanupBackgroundCleanupBackground7BrushRadius = null;
        this.cleanupBackgroundCleanupBackground7Path = null;
        this.cleanupBackgroundCleanupBackground8BrushPressure = null;
        this.cleanupBackgroundCleanupBackground8BrushRadius = null;
        this.cleanupBackgroundCleanupBackground8Path = null;
        this.cleanupBackgroundCleanupBackground9BrushPressure = null;
        this.cleanupBackgroundCleanupBackground9BrushRadius = null;
        this.cleanupBackgroundCleanupBackground9Path = null;
        this.cleanupForegroundCleanupForeground10BrushPressure = cleanupForegroundCleanupForeground10BrushPressure;
        this.cleanupForegroundCleanupForeground10BrushRadius = cleanupForegroundCleanupForeground10BrushRadius;
        this.cleanupForegroundCleanupForeground10Path = cleanupForegroundCleanupForeground10Path;
        this.cleanupForegroundCleanupForeground1BrushPressure = cleanupForegroundCleanupForeground1BrushPressure;
        this.cleanupForegroundCleanupForeground1BrushRadius = cleanupForegroundCleanupForeground1BrushRadius;
        this.cleanupForegroundCleanupForeground1Path = cleanupForegroundCleanupForeground1Path;
        this.cleanupForegroundCleanupForeground2BrushPressure = cleanupForegroundCleanupForeground2BrushPressure;
        this.cleanupForegroundCleanupForeground2BrushRadius = cleanupForegroundCleanupForeground2BrushRadius;
        this.cleanupForegroundCleanupForeground2Path = cleanupForegroundCleanupForeground2Path;
        this.cleanupForegroundCleanupForeground3BrushPressure = cleanupForegroundCleanupForeground3BrushPressure;
        this.cleanupForegroundCleanupForeground3BrushRadius = cleanupForegroundCleanupForeground3BrushRadius;
        this.cleanupForegroundCleanupForeground3Path = cleanupForegroundCleanupForeground3Path;
        this.cleanupForegroundCleanupForeground4BrushPressure = cleanupForegroundCleanupForeground4BrushPressure;
        this.cleanupForegroundCleanupForeground4BrushRadius = cleanupForegroundCleanupForeground4BrushRadius;
        this.cleanupForegroundCleanupForeground4Path = cleanupForegroundCleanupForeground4Path;
        this.cleanupForegroundCleanupForeground5BrushPressure = cleanupForegroundCleanupForeground5BrushPressure;
        this.cleanupForegroundCleanupForeground5BrushRadius = cleanupForegroundCleanupForeground5BrushRadius;
        this.cleanupForegroundCleanupForeground5Path = cleanupForegroundCleanupForeground5Path;
        this.cleanupForegroundCleanupForeground6BrushPressure = cleanupForegroundCleanupForeground6BrushPressure;
        this.cleanupForegroundCleanupForeground6BrushRadius = cleanupForegroundCleanupForeground6BrushRadius;
        this.cleanupForegroundCleanupForeground6Path = cleanupForegroundCleanupForeground6Path;
        this.cleanupForegroundCleanupForeground7BrushPressure = cleanupForegroundCleanupForeground7BrushPressure;
        this.cleanupForegroundCleanupForeground7BrushRadius = cleanupForegroundCleanupForeground7BrushRadius;
        this.cleanupForegroundCleanupForeground7Path = cleanupForegroundCleanupForeground7Path;
        this.cleanupForegroundCleanupForeground8BrushPressure = cleanupForegroundCleanupForeground8BrushPressure;
        this.cleanupForegroundCleanupForeground8BrushRadius = cleanupForegroundCleanupForeground8BrushRadius;
        this.cleanupForegroundCleanupForeground8Path = cleanupForegroundCleanupForeground8Path;
        this.cleanupForegroundCleanupForeground9BrushPressure = cleanupForegroundCleanupForeground9BrushPressure;
        this.cleanupForegroundCleanupForeground9BrushRadius = cleanupForegroundCleanupForeground9BrushRadius;
        this.cleanupForegroundCleanupForeground9Path = cleanupForegroundCleanupForeground9Path;
        this.edgeFeather = null;
        this.edgeThin = null;
        this.edgeThreshold = null;
        this.foreground = foreground;
        this.invertExtraction = null;
        this.singleMaskHighlightRadius = null;
    }

    /**
     * Creates options for `CreateInnerOuterKeyOptions` with positional values.
     */
    public CreateInnerOuterKeyOptions(Long foreground, Long additionalForegroundForeground1, Long additionalForegroundForeground2, Long additionalForegroundForeground3, Long additionalForegroundForeground4, Long additionalForegroundForeground5, Long additionalForegroundForeground6, Long additionalForegroundForeground7, Long additionalForegroundForeground8, Long additionalForegroundForeground9, Long additionalForegroundForeground10, Long background, Long additionalBackgroundBackground1, Long additionalBackgroundBackground2, Long additionalBackgroundBackground3, Long additionalBackgroundBackground4, Long additionalBackgroundBackground5, Long additionalBackgroundBackground6, Long additionalBackgroundBackground7, Long additionalBackgroundBackground8, Long additionalBackgroundBackground9, Long additionalBackgroundBackground10, Long cleanupForegroundCleanupForeground1Path, Double cleanupForegroundCleanupForeground1BrushRadius, Double cleanupForegroundCleanupForeground1BrushPressure, Long cleanupForegroundCleanupForeground2Path, Double cleanupForegroundCleanupForeground2BrushRadius, Double cleanupForegroundCleanupForeground2BrushPressure, Long cleanupForegroundCleanupForeground3Path, Double cleanupForegroundCleanupForeground3BrushRadius, Double cleanupForegroundCleanupForeground3BrushPressure, Long cleanupForegroundCleanupForeground4Path, Double cleanupForegroundCleanupForeground4BrushRadius, Double cleanupForegroundCleanupForeground4BrushPressure, Long cleanupForegroundCleanupForeground5Path, Double cleanupForegroundCleanupForeground5BrushRadius, Double cleanupForegroundCleanupForeground5BrushPressure, Long cleanupForegroundCleanupForeground6Path, Double cleanupForegroundCleanupForeground6BrushRadius, Double cleanupForegroundCleanupForeground6BrushPressure, Long cleanupForegroundCleanupForeground7Path, Double cleanupForegroundCleanupForeground7BrushRadius, Double cleanupForegroundCleanupForeground7BrushPressure, Long cleanupForegroundCleanupForeground8Path, Double cleanupForegroundCleanupForeground8BrushRadius, Double cleanupForegroundCleanupForeground8BrushPressure, Long cleanupForegroundCleanupForeground9Path, Double cleanupForegroundCleanupForeground9BrushRadius, Double cleanupForegroundCleanupForeground9BrushPressure, Long cleanupForegroundCleanupForeground10Path, Double cleanupForegroundCleanupForeground10BrushRadius, Double cleanupForegroundCleanupForeground10BrushPressure, Long cleanupBackgroundCleanupBackground1Path, Double cleanupBackgroundCleanupBackground1BrushRadius, Double cleanupBackgroundCleanupBackground1BrushPressure, Long cleanupBackgroundCleanupBackground2Path, Double cleanupBackgroundCleanupBackground2BrushRadius, Double cleanupBackgroundCleanupBackground2BrushPressure, Long cleanupBackgroundCleanupBackground3Path, Double cleanupBackgroundCleanupBackground3BrushRadius, Double cleanupBackgroundCleanupBackground3BrushPressure) {
        this.additionalBackgroundBackground1 = additionalBackgroundBackground1;
        this.additionalBackgroundBackground10 = additionalBackgroundBackground10;
        this.additionalBackgroundBackground2 = additionalBackgroundBackground2;
        this.additionalBackgroundBackground3 = additionalBackgroundBackground3;
        this.additionalBackgroundBackground4 = additionalBackgroundBackground4;
        this.additionalBackgroundBackground5 = additionalBackgroundBackground5;
        this.additionalBackgroundBackground6 = additionalBackgroundBackground6;
        this.additionalBackgroundBackground7 = additionalBackgroundBackground7;
        this.additionalBackgroundBackground8 = additionalBackgroundBackground8;
        this.additionalBackgroundBackground9 = additionalBackgroundBackground9;
        this.additionalForegroundForeground1 = additionalForegroundForeground1;
        this.additionalForegroundForeground10 = additionalForegroundForeground10;
        this.additionalForegroundForeground2 = additionalForegroundForeground2;
        this.additionalForegroundForeground3 = additionalForegroundForeground3;
        this.additionalForegroundForeground4 = additionalForegroundForeground4;
        this.additionalForegroundForeground5 = additionalForegroundForeground5;
        this.additionalForegroundForeground6 = additionalForegroundForeground6;
        this.additionalForegroundForeground7 = additionalForegroundForeground7;
        this.additionalForegroundForeground8 = additionalForegroundForeground8;
        this.additionalForegroundForeground9 = additionalForegroundForeground9;
        this.background = background;
        this.blendWithOriginal = null;
        this.cleanupBackgroundCleanupBackground10BrushPressure = null;
        this.cleanupBackgroundCleanupBackground10BrushRadius = null;
        this.cleanupBackgroundCleanupBackground10Path = null;
        this.cleanupBackgroundCleanupBackground1BrushPressure = cleanupBackgroundCleanupBackground1BrushPressure;
        this.cleanupBackgroundCleanupBackground1BrushRadius = cleanupBackgroundCleanupBackground1BrushRadius;
        this.cleanupBackgroundCleanupBackground1Path = cleanupBackgroundCleanupBackground1Path;
        this.cleanupBackgroundCleanupBackground2BrushPressure = cleanupBackgroundCleanupBackground2BrushPressure;
        this.cleanupBackgroundCleanupBackground2BrushRadius = cleanupBackgroundCleanupBackground2BrushRadius;
        this.cleanupBackgroundCleanupBackground2Path = cleanupBackgroundCleanupBackground2Path;
        this.cleanupBackgroundCleanupBackground3BrushPressure = cleanupBackgroundCleanupBackground3BrushPressure;
        this.cleanupBackgroundCleanupBackground3BrushRadius = cleanupBackgroundCleanupBackground3BrushRadius;
        this.cleanupBackgroundCleanupBackground3Path = cleanupBackgroundCleanupBackground3Path;
        this.cleanupBackgroundCleanupBackground4BrushPressure = null;
        this.cleanupBackgroundCleanupBackground4BrushRadius = null;
        this.cleanupBackgroundCleanupBackground4Path = null;
        this.cleanupBackgroundCleanupBackground5BrushPressure = null;
        this.cleanupBackgroundCleanupBackground5BrushRadius = null;
        this.cleanupBackgroundCleanupBackground5Path = null;
        this.cleanupBackgroundCleanupBackground6BrushPressure = null;
        this.cleanupBackgroundCleanupBackground6BrushRadius = null;
        this.cleanupBackgroundCleanupBackground6Path = null;
        this.cleanupBackgroundCleanupBackground7BrushPressure = null;
        this.cleanupBackgroundCleanupBackground7BrushRadius = null;
        this.cleanupBackgroundCleanupBackground7Path = null;
        this.cleanupBackgroundCleanupBackground8BrushPressure = null;
        this.cleanupBackgroundCleanupBackground8BrushRadius = null;
        this.cleanupBackgroundCleanupBackground8Path = null;
        this.cleanupBackgroundCleanupBackground9BrushPressure = null;
        this.cleanupBackgroundCleanupBackground9BrushRadius = null;
        this.cleanupBackgroundCleanupBackground9Path = null;
        this.cleanupForegroundCleanupForeground10BrushPressure = cleanupForegroundCleanupForeground10BrushPressure;
        this.cleanupForegroundCleanupForeground10BrushRadius = cleanupForegroundCleanupForeground10BrushRadius;
        this.cleanupForegroundCleanupForeground10Path = cleanupForegroundCleanupForeground10Path;
        this.cleanupForegroundCleanupForeground1BrushPressure = cleanupForegroundCleanupForeground1BrushPressure;
        this.cleanupForegroundCleanupForeground1BrushRadius = cleanupForegroundCleanupForeground1BrushRadius;
        this.cleanupForegroundCleanupForeground1Path = cleanupForegroundCleanupForeground1Path;
        this.cleanupForegroundCleanupForeground2BrushPressure = cleanupForegroundCleanupForeground2BrushPressure;
        this.cleanupForegroundCleanupForeground2BrushRadius = cleanupForegroundCleanupForeground2BrushRadius;
        this.cleanupForegroundCleanupForeground2Path = cleanupForegroundCleanupForeground2Path;
        this.cleanupForegroundCleanupForeground3BrushPressure = cleanupForegroundCleanupForeground3BrushPressure;
        this.cleanupForegroundCleanupForeground3BrushRadius = cleanupForegroundCleanupForeground3BrushRadius;
        this.cleanupForegroundCleanupForeground3Path = cleanupForegroundCleanupForeground3Path;
        this.cleanupForegroundCleanupForeground4BrushPressure = cleanupForegroundCleanupForeground4BrushPressure;
        this.cleanupForegroundCleanupForeground4BrushRadius = cleanupForegroundCleanupForeground4BrushRadius;
        this.cleanupForegroundCleanupForeground4Path = cleanupForegroundCleanupForeground4Path;
        this.cleanupForegroundCleanupForeground5BrushPressure = cleanupForegroundCleanupForeground5BrushPressure;
        this.cleanupForegroundCleanupForeground5BrushRadius = cleanupForegroundCleanupForeground5BrushRadius;
        this.cleanupForegroundCleanupForeground5Path = cleanupForegroundCleanupForeground5Path;
        this.cleanupForegroundCleanupForeground6BrushPressure = cleanupForegroundCleanupForeground6BrushPressure;
        this.cleanupForegroundCleanupForeground6BrushRadius = cleanupForegroundCleanupForeground6BrushRadius;
        this.cleanupForegroundCleanupForeground6Path = cleanupForegroundCleanupForeground6Path;
        this.cleanupForegroundCleanupForeground7BrushPressure = cleanupForegroundCleanupForeground7BrushPressure;
        this.cleanupForegroundCleanupForeground7BrushRadius = cleanupForegroundCleanupForeground7BrushRadius;
        this.cleanupForegroundCleanupForeground7Path = cleanupForegroundCleanupForeground7Path;
        this.cleanupForegroundCleanupForeground8BrushPressure = cleanupForegroundCleanupForeground8BrushPressure;
        this.cleanupForegroundCleanupForeground8BrushRadius = cleanupForegroundCleanupForeground8BrushRadius;
        this.cleanupForegroundCleanupForeground8Path = cleanupForegroundCleanupForeground8Path;
        this.cleanupForegroundCleanupForeground9BrushPressure = cleanupForegroundCleanupForeground9BrushPressure;
        this.cleanupForegroundCleanupForeground9BrushRadius = cleanupForegroundCleanupForeground9BrushRadius;
        this.cleanupForegroundCleanupForeground9Path = cleanupForegroundCleanupForeground9Path;
        this.edgeFeather = null;
        this.edgeThin = null;
        this.edgeThreshold = null;
        this.foreground = foreground;
        this.invertExtraction = null;
        this.singleMaskHighlightRadius = null;
    }

    /**
     * Creates options for `CreateInnerOuterKeyOptions` with positional values.
     */
    public CreateInnerOuterKeyOptions(Long foreground, Long additionalForegroundForeground1, Long additionalForegroundForeground2, Long additionalForegroundForeground3, Long additionalForegroundForeground4, Long additionalForegroundForeground5, Long additionalForegroundForeground6, Long additionalForegroundForeground7, Long additionalForegroundForeground8, Long additionalForegroundForeground9, Long additionalForegroundForeground10, Long background, Long additionalBackgroundBackground1, Long additionalBackgroundBackground2, Long additionalBackgroundBackground3, Long additionalBackgroundBackground4, Long additionalBackgroundBackground5, Long additionalBackgroundBackground6, Long additionalBackgroundBackground7, Long additionalBackgroundBackground8, Long additionalBackgroundBackground9, Long additionalBackgroundBackground10, Long cleanupForegroundCleanupForeground1Path, Double cleanupForegroundCleanupForeground1BrushRadius, Double cleanupForegroundCleanupForeground1BrushPressure, Long cleanupForegroundCleanupForeground2Path, Double cleanupForegroundCleanupForeground2BrushRadius, Double cleanupForegroundCleanupForeground2BrushPressure, Long cleanupForegroundCleanupForeground3Path, Double cleanupForegroundCleanupForeground3BrushRadius, Double cleanupForegroundCleanupForeground3BrushPressure, Long cleanupForegroundCleanupForeground4Path, Double cleanupForegroundCleanupForeground4BrushRadius, Double cleanupForegroundCleanupForeground4BrushPressure, Long cleanupForegroundCleanupForeground5Path, Double cleanupForegroundCleanupForeground5BrushRadius, Double cleanupForegroundCleanupForeground5BrushPressure, Long cleanupForegroundCleanupForeground6Path, Double cleanupForegroundCleanupForeground6BrushRadius, Double cleanupForegroundCleanupForeground6BrushPressure, Long cleanupForegroundCleanupForeground7Path, Double cleanupForegroundCleanupForeground7BrushRadius, Double cleanupForegroundCleanupForeground7BrushPressure, Long cleanupForegroundCleanupForeground8Path, Double cleanupForegroundCleanupForeground8BrushRadius, Double cleanupForegroundCleanupForeground8BrushPressure, Long cleanupForegroundCleanupForeground9Path, Double cleanupForegroundCleanupForeground9BrushRadius, Double cleanupForegroundCleanupForeground9BrushPressure, Long cleanupForegroundCleanupForeground10Path, Double cleanupForegroundCleanupForeground10BrushRadius, Double cleanupForegroundCleanupForeground10BrushPressure, Long cleanupBackgroundCleanupBackground1Path, Double cleanupBackgroundCleanupBackground1BrushRadius, Double cleanupBackgroundCleanupBackground1BrushPressure, Long cleanupBackgroundCleanupBackground2Path, Double cleanupBackgroundCleanupBackground2BrushRadius, Double cleanupBackgroundCleanupBackground2BrushPressure, Long cleanupBackgroundCleanupBackground3Path, Double cleanupBackgroundCleanupBackground3BrushRadius, Double cleanupBackgroundCleanupBackground3BrushPressure, Long cleanupBackgroundCleanupBackground4Path) {
        this.additionalBackgroundBackground1 = additionalBackgroundBackground1;
        this.additionalBackgroundBackground10 = additionalBackgroundBackground10;
        this.additionalBackgroundBackground2 = additionalBackgroundBackground2;
        this.additionalBackgroundBackground3 = additionalBackgroundBackground3;
        this.additionalBackgroundBackground4 = additionalBackgroundBackground4;
        this.additionalBackgroundBackground5 = additionalBackgroundBackground5;
        this.additionalBackgroundBackground6 = additionalBackgroundBackground6;
        this.additionalBackgroundBackground7 = additionalBackgroundBackground7;
        this.additionalBackgroundBackground8 = additionalBackgroundBackground8;
        this.additionalBackgroundBackground9 = additionalBackgroundBackground9;
        this.additionalForegroundForeground1 = additionalForegroundForeground1;
        this.additionalForegroundForeground10 = additionalForegroundForeground10;
        this.additionalForegroundForeground2 = additionalForegroundForeground2;
        this.additionalForegroundForeground3 = additionalForegroundForeground3;
        this.additionalForegroundForeground4 = additionalForegroundForeground4;
        this.additionalForegroundForeground5 = additionalForegroundForeground5;
        this.additionalForegroundForeground6 = additionalForegroundForeground6;
        this.additionalForegroundForeground7 = additionalForegroundForeground7;
        this.additionalForegroundForeground8 = additionalForegroundForeground8;
        this.additionalForegroundForeground9 = additionalForegroundForeground9;
        this.background = background;
        this.blendWithOriginal = null;
        this.cleanupBackgroundCleanupBackground10BrushPressure = null;
        this.cleanupBackgroundCleanupBackground10BrushRadius = null;
        this.cleanupBackgroundCleanupBackground10Path = null;
        this.cleanupBackgroundCleanupBackground1BrushPressure = cleanupBackgroundCleanupBackground1BrushPressure;
        this.cleanupBackgroundCleanupBackground1BrushRadius = cleanupBackgroundCleanupBackground1BrushRadius;
        this.cleanupBackgroundCleanupBackground1Path = cleanupBackgroundCleanupBackground1Path;
        this.cleanupBackgroundCleanupBackground2BrushPressure = cleanupBackgroundCleanupBackground2BrushPressure;
        this.cleanupBackgroundCleanupBackground2BrushRadius = cleanupBackgroundCleanupBackground2BrushRadius;
        this.cleanupBackgroundCleanupBackground2Path = cleanupBackgroundCleanupBackground2Path;
        this.cleanupBackgroundCleanupBackground3BrushPressure = cleanupBackgroundCleanupBackground3BrushPressure;
        this.cleanupBackgroundCleanupBackground3BrushRadius = cleanupBackgroundCleanupBackground3BrushRadius;
        this.cleanupBackgroundCleanupBackground3Path = cleanupBackgroundCleanupBackground3Path;
        this.cleanupBackgroundCleanupBackground4BrushPressure = null;
        this.cleanupBackgroundCleanupBackground4BrushRadius = null;
        this.cleanupBackgroundCleanupBackground4Path = cleanupBackgroundCleanupBackground4Path;
        this.cleanupBackgroundCleanupBackground5BrushPressure = null;
        this.cleanupBackgroundCleanupBackground5BrushRadius = null;
        this.cleanupBackgroundCleanupBackground5Path = null;
        this.cleanupBackgroundCleanupBackground6BrushPressure = null;
        this.cleanupBackgroundCleanupBackground6BrushRadius = null;
        this.cleanupBackgroundCleanupBackground6Path = null;
        this.cleanupBackgroundCleanupBackground7BrushPressure = null;
        this.cleanupBackgroundCleanupBackground7BrushRadius = null;
        this.cleanupBackgroundCleanupBackground7Path = null;
        this.cleanupBackgroundCleanupBackground8BrushPressure = null;
        this.cleanupBackgroundCleanupBackground8BrushRadius = null;
        this.cleanupBackgroundCleanupBackground8Path = null;
        this.cleanupBackgroundCleanupBackground9BrushPressure = null;
        this.cleanupBackgroundCleanupBackground9BrushRadius = null;
        this.cleanupBackgroundCleanupBackground9Path = null;
        this.cleanupForegroundCleanupForeground10BrushPressure = cleanupForegroundCleanupForeground10BrushPressure;
        this.cleanupForegroundCleanupForeground10BrushRadius = cleanupForegroundCleanupForeground10BrushRadius;
        this.cleanupForegroundCleanupForeground10Path = cleanupForegroundCleanupForeground10Path;
        this.cleanupForegroundCleanupForeground1BrushPressure = cleanupForegroundCleanupForeground1BrushPressure;
        this.cleanupForegroundCleanupForeground1BrushRadius = cleanupForegroundCleanupForeground1BrushRadius;
        this.cleanupForegroundCleanupForeground1Path = cleanupForegroundCleanupForeground1Path;
        this.cleanupForegroundCleanupForeground2BrushPressure = cleanupForegroundCleanupForeground2BrushPressure;
        this.cleanupForegroundCleanupForeground2BrushRadius = cleanupForegroundCleanupForeground2BrushRadius;
        this.cleanupForegroundCleanupForeground2Path = cleanupForegroundCleanupForeground2Path;
        this.cleanupForegroundCleanupForeground3BrushPressure = cleanupForegroundCleanupForeground3BrushPressure;
        this.cleanupForegroundCleanupForeground3BrushRadius = cleanupForegroundCleanupForeground3BrushRadius;
        this.cleanupForegroundCleanupForeground3Path = cleanupForegroundCleanupForeground3Path;
        this.cleanupForegroundCleanupForeground4BrushPressure = cleanupForegroundCleanupForeground4BrushPressure;
        this.cleanupForegroundCleanupForeground4BrushRadius = cleanupForegroundCleanupForeground4BrushRadius;
        this.cleanupForegroundCleanupForeground4Path = cleanupForegroundCleanupForeground4Path;
        this.cleanupForegroundCleanupForeground5BrushPressure = cleanupForegroundCleanupForeground5BrushPressure;
        this.cleanupForegroundCleanupForeground5BrushRadius = cleanupForegroundCleanupForeground5BrushRadius;
        this.cleanupForegroundCleanupForeground5Path = cleanupForegroundCleanupForeground5Path;
        this.cleanupForegroundCleanupForeground6BrushPressure = cleanupForegroundCleanupForeground6BrushPressure;
        this.cleanupForegroundCleanupForeground6BrushRadius = cleanupForegroundCleanupForeground6BrushRadius;
        this.cleanupForegroundCleanupForeground6Path = cleanupForegroundCleanupForeground6Path;
        this.cleanupForegroundCleanupForeground7BrushPressure = cleanupForegroundCleanupForeground7BrushPressure;
        this.cleanupForegroundCleanupForeground7BrushRadius = cleanupForegroundCleanupForeground7BrushRadius;
        this.cleanupForegroundCleanupForeground7Path = cleanupForegroundCleanupForeground7Path;
        this.cleanupForegroundCleanupForeground8BrushPressure = cleanupForegroundCleanupForeground8BrushPressure;
        this.cleanupForegroundCleanupForeground8BrushRadius = cleanupForegroundCleanupForeground8BrushRadius;
        this.cleanupForegroundCleanupForeground8Path = cleanupForegroundCleanupForeground8Path;
        this.cleanupForegroundCleanupForeground9BrushPressure = cleanupForegroundCleanupForeground9BrushPressure;
        this.cleanupForegroundCleanupForeground9BrushRadius = cleanupForegroundCleanupForeground9BrushRadius;
        this.cleanupForegroundCleanupForeground9Path = cleanupForegroundCleanupForeground9Path;
        this.edgeFeather = null;
        this.edgeThin = null;
        this.edgeThreshold = null;
        this.foreground = foreground;
        this.invertExtraction = null;
        this.singleMaskHighlightRadius = null;
    }

    /**
     * Creates options for `CreateInnerOuterKeyOptions` with positional values.
     */
    public CreateInnerOuterKeyOptions(Long foreground, Long additionalForegroundForeground1, Long additionalForegroundForeground2, Long additionalForegroundForeground3, Long additionalForegroundForeground4, Long additionalForegroundForeground5, Long additionalForegroundForeground6, Long additionalForegroundForeground7, Long additionalForegroundForeground8, Long additionalForegroundForeground9, Long additionalForegroundForeground10, Long background, Long additionalBackgroundBackground1, Long additionalBackgroundBackground2, Long additionalBackgroundBackground3, Long additionalBackgroundBackground4, Long additionalBackgroundBackground5, Long additionalBackgroundBackground6, Long additionalBackgroundBackground7, Long additionalBackgroundBackground8, Long additionalBackgroundBackground9, Long additionalBackgroundBackground10, Long cleanupForegroundCleanupForeground1Path, Double cleanupForegroundCleanupForeground1BrushRadius, Double cleanupForegroundCleanupForeground1BrushPressure, Long cleanupForegroundCleanupForeground2Path, Double cleanupForegroundCleanupForeground2BrushRadius, Double cleanupForegroundCleanupForeground2BrushPressure, Long cleanupForegroundCleanupForeground3Path, Double cleanupForegroundCleanupForeground3BrushRadius, Double cleanupForegroundCleanupForeground3BrushPressure, Long cleanupForegroundCleanupForeground4Path, Double cleanupForegroundCleanupForeground4BrushRadius, Double cleanupForegroundCleanupForeground4BrushPressure, Long cleanupForegroundCleanupForeground5Path, Double cleanupForegroundCleanupForeground5BrushRadius, Double cleanupForegroundCleanupForeground5BrushPressure, Long cleanupForegroundCleanupForeground6Path, Double cleanupForegroundCleanupForeground6BrushRadius, Double cleanupForegroundCleanupForeground6BrushPressure, Long cleanupForegroundCleanupForeground7Path, Double cleanupForegroundCleanupForeground7BrushRadius, Double cleanupForegroundCleanupForeground7BrushPressure, Long cleanupForegroundCleanupForeground8Path, Double cleanupForegroundCleanupForeground8BrushRadius, Double cleanupForegroundCleanupForeground8BrushPressure, Long cleanupForegroundCleanupForeground9Path, Double cleanupForegroundCleanupForeground9BrushRadius, Double cleanupForegroundCleanupForeground9BrushPressure, Long cleanupForegroundCleanupForeground10Path, Double cleanupForegroundCleanupForeground10BrushRadius, Double cleanupForegroundCleanupForeground10BrushPressure, Long cleanupBackgroundCleanupBackground1Path, Double cleanupBackgroundCleanupBackground1BrushRadius, Double cleanupBackgroundCleanupBackground1BrushPressure, Long cleanupBackgroundCleanupBackground2Path, Double cleanupBackgroundCleanupBackground2BrushRadius, Double cleanupBackgroundCleanupBackground2BrushPressure, Long cleanupBackgroundCleanupBackground3Path, Double cleanupBackgroundCleanupBackground3BrushRadius, Double cleanupBackgroundCleanupBackground3BrushPressure, Long cleanupBackgroundCleanupBackground4Path, Double cleanupBackgroundCleanupBackground4BrushRadius) {
        this.additionalBackgroundBackground1 = additionalBackgroundBackground1;
        this.additionalBackgroundBackground10 = additionalBackgroundBackground10;
        this.additionalBackgroundBackground2 = additionalBackgroundBackground2;
        this.additionalBackgroundBackground3 = additionalBackgroundBackground3;
        this.additionalBackgroundBackground4 = additionalBackgroundBackground4;
        this.additionalBackgroundBackground5 = additionalBackgroundBackground5;
        this.additionalBackgroundBackground6 = additionalBackgroundBackground6;
        this.additionalBackgroundBackground7 = additionalBackgroundBackground7;
        this.additionalBackgroundBackground8 = additionalBackgroundBackground8;
        this.additionalBackgroundBackground9 = additionalBackgroundBackground9;
        this.additionalForegroundForeground1 = additionalForegroundForeground1;
        this.additionalForegroundForeground10 = additionalForegroundForeground10;
        this.additionalForegroundForeground2 = additionalForegroundForeground2;
        this.additionalForegroundForeground3 = additionalForegroundForeground3;
        this.additionalForegroundForeground4 = additionalForegroundForeground4;
        this.additionalForegroundForeground5 = additionalForegroundForeground5;
        this.additionalForegroundForeground6 = additionalForegroundForeground6;
        this.additionalForegroundForeground7 = additionalForegroundForeground7;
        this.additionalForegroundForeground8 = additionalForegroundForeground8;
        this.additionalForegroundForeground9 = additionalForegroundForeground9;
        this.background = background;
        this.blendWithOriginal = null;
        this.cleanupBackgroundCleanupBackground10BrushPressure = null;
        this.cleanupBackgroundCleanupBackground10BrushRadius = null;
        this.cleanupBackgroundCleanupBackground10Path = null;
        this.cleanupBackgroundCleanupBackground1BrushPressure = cleanupBackgroundCleanupBackground1BrushPressure;
        this.cleanupBackgroundCleanupBackground1BrushRadius = cleanupBackgroundCleanupBackground1BrushRadius;
        this.cleanupBackgroundCleanupBackground1Path = cleanupBackgroundCleanupBackground1Path;
        this.cleanupBackgroundCleanupBackground2BrushPressure = cleanupBackgroundCleanupBackground2BrushPressure;
        this.cleanupBackgroundCleanupBackground2BrushRadius = cleanupBackgroundCleanupBackground2BrushRadius;
        this.cleanupBackgroundCleanupBackground2Path = cleanupBackgroundCleanupBackground2Path;
        this.cleanupBackgroundCleanupBackground3BrushPressure = cleanupBackgroundCleanupBackground3BrushPressure;
        this.cleanupBackgroundCleanupBackground3BrushRadius = cleanupBackgroundCleanupBackground3BrushRadius;
        this.cleanupBackgroundCleanupBackground3Path = cleanupBackgroundCleanupBackground3Path;
        this.cleanupBackgroundCleanupBackground4BrushPressure = null;
        this.cleanupBackgroundCleanupBackground4BrushRadius = cleanupBackgroundCleanupBackground4BrushRadius;
        this.cleanupBackgroundCleanupBackground4Path = cleanupBackgroundCleanupBackground4Path;
        this.cleanupBackgroundCleanupBackground5BrushPressure = null;
        this.cleanupBackgroundCleanupBackground5BrushRadius = null;
        this.cleanupBackgroundCleanupBackground5Path = null;
        this.cleanupBackgroundCleanupBackground6BrushPressure = null;
        this.cleanupBackgroundCleanupBackground6BrushRadius = null;
        this.cleanupBackgroundCleanupBackground6Path = null;
        this.cleanupBackgroundCleanupBackground7BrushPressure = null;
        this.cleanupBackgroundCleanupBackground7BrushRadius = null;
        this.cleanupBackgroundCleanupBackground7Path = null;
        this.cleanupBackgroundCleanupBackground8BrushPressure = null;
        this.cleanupBackgroundCleanupBackground8BrushRadius = null;
        this.cleanupBackgroundCleanupBackground8Path = null;
        this.cleanupBackgroundCleanupBackground9BrushPressure = null;
        this.cleanupBackgroundCleanupBackground9BrushRadius = null;
        this.cleanupBackgroundCleanupBackground9Path = null;
        this.cleanupForegroundCleanupForeground10BrushPressure = cleanupForegroundCleanupForeground10BrushPressure;
        this.cleanupForegroundCleanupForeground10BrushRadius = cleanupForegroundCleanupForeground10BrushRadius;
        this.cleanupForegroundCleanupForeground10Path = cleanupForegroundCleanupForeground10Path;
        this.cleanupForegroundCleanupForeground1BrushPressure = cleanupForegroundCleanupForeground1BrushPressure;
        this.cleanupForegroundCleanupForeground1BrushRadius = cleanupForegroundCleanupForeground1BrushRadius;
        this.cleanupForegroundCleanupForeground1Path = cleanupForegroundCleanupForeground1Path;
        this.cleanupForegroundCleanupForeground2BrushPressure = cleanupForegroundCleanupForeground2BrushPressure;
        this.cleanupForegroundCleanupForeground2BrushRadius = cleanupForegroundCleanupForeground2BrushRadius;
        this.cleanupForegroundCleanupForeground2Path = cleanupForegroundCleanupForeground2Path;
        this.cleanupForegroundCleanupForeground3BrushPressure = cleanupForegroundCleanupForeground3BrushPressure;
        this.cleanupForegroundCleanupForeground3BrushRadius = cleanupForegroundCleanupForeground3BrushRadius;
        this.cleanupForegroundCleanupForeground3Path = cleanupForegroundCleanupForeground3Path;
        this.cleanupForegroundCleanupForeground4BrushPressure = cleanupForegroundCleanupForeground4BrushPressure;
        this.cleanupForegroundCleanupForeground4BrushRadius = cleanupForegroundCleanupForeground4BrushRadius;
        this.cleanupForegroundCleanupForeground4Path = cleanupForegroundCleanupForeground4Path;
        this.cleanupForegroundCleanupForeground5BrushPressure = cleanupForegroundCleanupForeground5BrushPressure;
        this.cleanupForegroundCleanupForeground5BrushRadius = cleanupForegroundCleanupForeground5BrushRadius;
        this.cleanupForegroundCleanupForeground5Path = cleanupForegroundCleanupForeground5Path;
        this.cleanupForegroundCleanupForeground6BrushPressure = cleanupForegroundCleanupForeground6BrushPressure;
        this.cleanupForegroundCleanupForeground6BrushRadius = cleanupForegroundCleanupForeground6BrushRadius;
        this.cleanupForegroundCleanupForeground6Path = cleanupForegroundCleanupForeground6Path;
        this.cleanupForegroundCleanupForeground7BrushPressure = cleanupForegroundCleanupForeground7BrushPressure;
        this.cleanupForegroundCleanupForeground7BrushRadius = cleanupForegroundCleanupForeground7BrushRadius;
        this.cleanupForegroundCleanupForeground7Path = cleanupForegroundCleanupForeground7Path;
        this.cleanupForegroundCleanupForeground8BrushPressure = cleanupForegroundCleanupForeground8BrushPressure;
        this.cleanupForegroundCleanupForeground8BrushRadius = cleanupForegroundCleanupForeground8BrushRadius;
        this.cleanupForegroundCleanupForeground8Path = cleanupForegroundCleanupForeground8Path;
        this.cleanupForegroundCleanupForeground9BrushPressure = cleanupForegroundCleanupForeground9BrushPressure;
        this.cleanupForegroundCleanupForeground9BrushRadius = cleanupForegroundCleanupForeground9BrushRadius;
        this.cleanupForegroundCleanupForeground9Path = cleanupForegroundCleanupForeground9Path;
        this.edgeFeather = null;
        this.edgeThin = null;
        this.edgeThreshold = null;
        this.foreground = foreground;
        this.invertExtraction = null;
        this.singleMaskHighlightRadius = null;
    }

    /**
     * Creates options for `CreateInnerOuterKeyOptions` with positional values.
     */
    public CreateInnerOuterKeyOptions(Long foreground, Long additionalForegroundForeground1, Long additionalForegroundForeground2, Long additionalForegroundForeground3, Long additionalForegroundForeground4, Long additionalForegroundForeground5, Long additionalForegroundForeground6, Long additionalForegroundForeground7, Long additionalForegroundForeground8, Long additionalForegroundForeground9, Long additionalForegroundForeground10, Long background, Long additionalBackgroundBackground1, Long additionalBackgroundBackground2, Long additionalBackgroundBackground3, Long additionalBackgroundBackground4, Long additionalBackgroundBackground5, Long additionalBackgroundBackground6, Long additionalBackgroundBackground7, Long additionalBackgroundBackground8, Long additionalBackgroundBackground9, Long additionalBackgroundBackground10, Long cleanupForegroundCleanupForeground1Path, Double cleanupForegroundCleanupForeground1BrushRadius, Double cleanupForegroundCleanupForeground1BrushPressure, Long cleanupForegroundCleanupForeground2Path, Double cleanupForegroundCleanupForeground2BrushRadius, Double cleanupForegroundCleanupForeground2BrushPressure, Long cleanupForegroundCleanupForeground3Path, Double cleanupForegroundCleanupForeground3BrushRadius, Double cleanupForegroundCleanupForeground3BrushPressure, Long cleanupForegroundCleanupForeground4Path, Double cleanupForegroundCleanupForeground4BrushRadius, Double cleanupForegroundCleanupForeground4BrushPressure, Long cleanupForegroundCleanupForeground5Path, Double cleanupForegroundCleanupForeground5BrushRadius, Double cleanupForegroundCleanupForeground5BrushPressure, Long cleanupForegroundCleanupForeground6Path, Double cleanupForegroundCleanupForeground6BrushRadius, Double cleanupForegroundCleanupForeground6BrushPressure, Long cleanupForegroundCleanupForeground7Path, Double cleanupForegroundCleanupForeground7BrushRadius, Double cleanupForegroundCleanupForeground7BrushPressure, Long cleanupForegroundCleanupForeground8Path, Double cleanupForegroundCleanupForeground8BrushRadius, Double cleanupForegroundCleanupForeground8BrushPressure, Long cleanupForegroundCleanupForeground9Path, Double cleanupForegroundCleanupForeground9BrushRadius, Double cleanupForegroundCleanupForeground9BrushPressure, Long cleanupForegroundCleanupForeground10Path, Double cleanupForegroundCleanupForeground10BrushRadius, Double cleanupForegroundCleanupForeground10BrushPressure, Long cleanupBackgroundCleanupBackground1Path, Double cleanupBackgroundCleanupBackground1BrushRadius, Double cleanupBackgroundCleanupBackground1BrushPressure, Long cleanupBackgroundCleanupBackground2Path, Double cleanupBackgroundCleanupBackground2BrushRadius, Double cleanupBackgroundCleanupBackground2BrushPressure, Long cleanupBackgroundCleanupBackground3Path, Double cleanupBackgroundCleanupBackground3BrushRadius, Double cleanupBackgroundCleanupBackground3BrushPressure, Long cleanupBackgroundCleanupBackground4Path, Double cleanupBackgroundCleanupBackground4BrushRadius, Double cleanupBackgroundCleanupBackground4BrushPressure) {
        this.additionalBackgroundBackground1 = additionalBackgroundBackground1;
        this.additionalBackgroundBackground10 = additionalBackgroundBackground10;
        this.additionalBackgroundBackground2 = additionalBackgroundBackground2;
        this.additionalBackgroundBackground3 = additionalBackgroundBackground3;
        this.additionalBackgroundBackground4 = additionalBackgroundBackground4;
        this.additionalBackgroundBackground5 = additionalBackgroundBackground5;
        this.additionalBackgroundBackground6 = additionalBackgroundBackground6;
        this.additionalBackgroundBackground7 = additionalBackgroundBackground7;
        this.additionalBackgroundBackground8 = additionalBackgroundBackground8;
        this.additionalBackgroundBackground9 = additionalBackgroundBackground9;
        this.additionalForegroundForeground1 = additionalForegroundForeground1;
        this.additionalForegroundForeground10 = additionalForegroundForeground10;
        this.additionalForegroundForeground2 = additionalForegroundForeground2;
        this.additionalForegroundForeground3 = additionalForegroundForeground3;
        this.additionalForegroundForeground4 = additionalForegroundForeground4;
        this.additionalForegroundForeground5 = additionalForegroundForeground5;
        this.additionalForegroundForeground6 = additionalForegroundForeground6;
        this.additionalForegroundForeground7 = additionalForegroundForeground7;
        this.additionalForegroundForeground8 = additionalForegroundForeground8;
        this.additionalForegroundForeground9 = additionalForegroundForeground9;
        this.background = background;
        this.blendWithOriginal = null;
        this.cleanupBackgroundCleanupBackground10BrushPressure = null;
        this.cleanupBackgroundCleanupBackground10BrushRadius = null;
        this.cleanupBackgroundCleanupBackground10Path = null;
        this.cleanupBackgroundCleanupBackground1BrushPressure = cleanupBackgroundCleanupBackground1BrushPressure;
        this.cleanupBackgroundCleanupBackground1BrushRadius = cleanupBackgroundCleanupBackground1BrushRadius;
        this.cleanupBackgroundCleanupBackground1Path = cleanupBackgroundCleanupBackground1Path;
        this.cleanupBackgroundCleanupBackground2BrushPressure = cleanupBackgroundCleanupBackground2BrushPressure;
        this.cleanupBackgroundCleanupBackground2BrushRadius = cleanupBackgroundCleanupBackground2BrushRadius;
        this.cleanupBackgroundCleanupBackground2Path = cleanupBackgroundCleanupBackground2Path;
        this.cleanupBackgroundCleanupBackground3BrushPressure = cleanupBackgroundCleanupBackground3BrushPressure;
        this.cleanupBackgroundCleanupBackground3BrushRadius = cleanupBackgroundCleanupBackground3BrushRadius;
        this.cleanupBackgroundCleanupBackground3Path = cleanupBackgroundCleanupBackground3Path;
        this.cleanupBackgroundCleanupBackground4BrushPressure = cleanupBackgroundCleanupBackground4BrushPressure;
        this.cleanupBackgroundCleanupBackground4BrushRadius = cleanupBackgroundCleanupBackground4BrushRadius;
        this.cleanupBackgroundCleanupBackground4Path = cleanupBackgroundCleanupBackground4Path;
        this.cleanupBackgroundCleanupBackground5BrushPressure = null;
        this.cleanupBackgroundCleanupBackground5BrushRadius = null;
        this.cleanupBackgroundCleanupBackground5Path = null;
        this.cleanupBackgroundCleanupBackground6BrushPressure = null;
        this.cleanupBackgroundCleanupBackground6BrushRadius = null;
        this.cleanupBackgroundCleanupBackground6Path = null;
        this.cleanupBackgroundCleanupBackground7BrushPressure = null;
        this.cleanupBackgroundCleanupBackground7BrushRadius = null;
        this.cleanupBackgroundCleanupBackground7Path = null;
        this.cleanupBackgroundCleanupBackground8BrushPressure = null;
        this.cleanupBackgroundCleanupBackground8BrushRadius = null;
        this.cleanupBackgroundCleanupBackground8Path = null;
        this.cleanupBackgroundCleanupBackground9BrushPressure = null;
        this.cleanupBackgroundCleanupBackground9BrushRadius = null;
        this.cleanupBackgroundCleanupBackground9Path = null;
        this.cleanupForegroundCleanupForeground10BrushPressure = cleanupForegroundCleanupForeground10BrushPressure;
        this.cleanupForegroundCleanupForeground10BrushRadius = cleanupForegroundCleanupForeground10BrushRadius;
        this.cleanupForegroundCleanupForeground10Path = cleanupForegroundCleanupForeground10Path;
        this.cleanupForegroundCleanupForeground1BrushPressure = cleanupForegroundCleanupForeground1BrushPressure;
        this.cleanupForegroundCleanupForeground1BrushRadius = cleanupForegroundCleanupForeground1BrushRadius;
        this.cleanupForegroundCleanupForeground1Path = cleanupForegroundCleanupForeground1Path;
        this.cleanupForegroundCleanupForeground2BrushPressure = cleanupForegroundCleanupForeground2BrushPressure;
        this.cleanupForegroundCleanupForeground2BrushRadius = cleanupForegroundCleanupForeground2BrushRadius;
        this.cleanupForegroundCleanupForeground2Path = cleanupForegroundCleanupForeground2Path;
        this.cleanupForegroundCleanupForeground3BrushPressure = cleanupForegroundCleanupForeground3BrushPressure;
        this.cleanupForegroundCleanupForeground3BrushRadius = cleanupForegroundCleanupForeground3BrushRadius;
        this.cleanupForegroundCleanupForeground3Path = cleanupForegroundCleanupForeground3Path;
        this.cleanupForegroundCleanupForeground4BrushPressure = cleanupForegroundCleanupForeground4BrushPressure;
        this.cleanupForegroundCleanupForeground4BrushRadius = cleanupForegroundCleanupForeground4BrushRadius;
        this.cleanupForegroundCleanupForeground4Path = cleanupForegroundCleanupForeground4Path;
        this.cleanupForegroundCleanupForeground5BrushPressure = cleanupForegroundCleanupForeground5BrushPressure;
        this.cleanupForegroundCleanupForeground5BrushRadius = cleanupForegroundCleanupForeground5BrushRadius;
        this.cleanupForegroundCleanupForeground5Path = cleanupForegroundCleanupForeground5Path;
        this.cleanupForegroundCleanupForeground6BrushPressure = cleanupForegroundCleanupForeground6BrushPressure;
        this.cleanupForegroundCleanupForeground6BrushRadius = cleanupForegroundCleanupForeground6BrushRadius;
        this.cleanupForegroundCleanupForeground6Path = cleanupForegroundCleanupForeground6Path;
        this.cleanupForegroundCleanupForeground7BrushPressure = cleanupForegroundCleanupForeground7BrushPressure;
        this.cleanupForegroundCleanupForeground7BrushRadius = cleanupForegroundCleanupForeground7BrushRadius;
        this.cleanupForegroundCleanupForeground7Path = cleanupForegroundCleanupForeground7Path;
        this.cleanupForegroundCleanupForeground8BrushPressure = cleanupForegroundCleanupForeground8BrushPressure;
        this.cleanupForegroundCleanupForeground8BrushRadius = cleanupForegroundCleanupForeground8BrushRadius;
        this.cleanupForegroundCleanupForeground8Path = cleanupForegroundCleanupForeground8Path;
        this.cleanupForegroundCleanupForeground9BrushPressure = cleanupForegroundCleanupForeground9BrushPressure;
        this.cleanupForegroundCleanupForeground9BrushRadius = cleanupForegroundCleanupForeground9BrushRadius;
        this.cleanupForegroundCleanupForeground9Path = cleanupForegroundCleanupForeground9Path;
        this.edgeFeather = null;
        this.edgeThin = null;
        this.edgeThreshold = null;
        this.foreground = foreground;
        this.invertExtraction = null;
        this.singleMaskHighlightRadius = null;
    }

    /**
     * Creates options for `CreateInnerOuterKeyOptions` with positional values.
     */
    public CreateInnerOuterKeyOptions(Long foreground, Long additionalForegroundForeground1, Long additionalForegroundForeground2, Long additionalForegroundForeground3, Long additionalForegroundForeground4, Long additionalForegroundForeground5, Long additionalForegroundForeground6, Long additionalForegroundForeground7, Long additionalForegroundForeground8, Long additionalForegroundForeground9, Long additionalForegroundForeground10, Long background, Long additionalBackgroundBackground1, Long additionalBackgroundBackground2, Long additionalBackgroundBackground3, Long additionalBackgroundBackground4, Long additionalBackgroundBackground5, Long additionalBackgroundBackground6, Long additionalBackgroundBackground7, Long additionalBackgroundBackground8, Long additionalBackgroundBackground9, Long additionalBackgroundBackground10, Long cleanupForegroundCleanupForeground1Path, Double cleanupForegroundCleanupForeground1BrushRadius, Double cleanupForegroundCleanupForeground1BrushPressure, Long cleanupForegroundCleanupForeground2Path, Double cleanupForegroundCleanupForeground2BrushRadius, Double cleanupForegroundCleanupForeground2BrushPressure, Long cleanupForegroundCleanupForeground3Path, Double cleanupForegroundCleanupForeground3BrushRadius, Double cleanupForegroundCleanupForeground3BrushPressure, Long cleanupForegroundCleanupForeground4Path, Double cleanupForegroundCleanupForeground4BrushRadius, Double cleanupForegroundCleanupForeground4BrushPressure, Long cleanupForegroundCleanupForeground5Path, Double cleanupForegroundCleanupForeground5BrushRadius, Double cleanupForegroundCleanupForeground5BrushPressure, Long cleanupForegroundCleanupForeground6Path, Double cleanupForegroundCleanupForeground6BrushRadius, Double cleanupForegroundCleanupForeground6BrushPressure, Long cleanupForegroundCleanupForeground7Path, Double cleanupForegroundCleanupForeground7BrushRadius, Double cleanupForegroundCleanupForeground7BrushPressure, Long cleanupForegroundCleanupForeground8Path, Double cleanupForegroundCleanupForeground8BrushRadius, Double cleanupForegroundCleanupForeground8BrushPressure, Long cleanupForegroundCleanupForeground9Path, Double cleanupForegroundCleanupForeground9BrushRadius, Double cleanupForegroundCleanupForeground9BrushPressure, Long cleanupForegroundCleanupForeground10Path, Double cleanupForegroundCleanupForeground10BrushRadius, Double cleanupForegroundCleanupForeground10BrushPressure, Long cleanupBackgroundCleanupBackground1Path, Double cleanupBackgroundCleanupBackground1BrushRadius, Double cleanupBackgroundCleanupBackground1BrushPressure, Long cleanupBackgroundCleanupBackground2Path, Double cleanupBackgroundCleanupBackground2BrushRadius, Double cleanupBackgroundCleanupBackground2BrushPressure, Long cleanupBackgroundCleanupBackground3Path, Double cleanupBackgroundCleanupBackground3BrushRadius, Double cleanupBackgroundCleanupBackground3BrushPressure, Long cleanupBackgroundCleanupBackground4Path, Double cleanupBackgroundCleanupBackground4BrushRadius, Double cleanupBackgroundCleanupBackground4BrushPressure, Long cleanupBackgroundCleanupBackground5Path) {
        this.additionalBackgroundBackground1 = additionalBackgroundBackground1;
        this.additionalBackgroundBackground10 = additionalBackgroundBackground10;
        this.additionalBackgroundBackground2 = additionalBackgroundBackground2;
        this.additionalBackgroundBackground3 = additionalBackgroundBackground3;
        this.additionalBackgroundBackground4 = additionalBackgroundBackground4;
        this.additionalBackgroundBackground5 = additionalBackgroundBackground5;
        this.additionalBackgroundBackground6 = additionalBackgroundBackground6;
        this.additionalBackgroundBackground7 = additionalBackgroundBackground7;
        this.additionalBackgroundBackground8 = additionalBackgroundBackground8;
        this.additionalBackgroundBackground9 = additionalBackgroundBackground9;
        this.additionalForegroundForeground1 = additionalForegroundForeground1;
        this.additionalForegroundForeground10 = additionalForegroundForeground10;
        this.additionalForegroundForeground2 = additionalForegroundForeground2;
        this.additionalForegroundForeground3 = additionalForegroundForeground3;
        this.additionalForegroundForeground4 = additionalForegroundForeground4;
        this.additionalForegroundForeground5 = additionalForegroundForeground5;
        this.additionalForegroundForeground6 = additionalForegroundForeground6;
        this.additionalForegroundForeground7 = additionalForegroundForeground7;
        this.additionalForegroundForeground8 = additionalForegroundForeground8;
        this.additionalForegroundForeground9 = additionalForegroundForeground9;
        this.background = background;
        this.blendWithOriginal = null;
        this.cleanupBackgroundCleanupBackground10BrushPressure = null;
        this.cleanupBackgroundCleanupBackground10BrushRadius = null;
        this.cleanupBackgroundCleanupBackground10Path = null;
        this.cleanupBackgroundCleanupBackground1BrushPressure = cleanupBackgroundCleanupBackground1BrushPressure;
        this.cleanupBackgroundCleanupBackground1BrushRadius = cleanupBackgroundCleanupBackground1BrushRadius;
        this.cleanupBackgroundCleanupBackground1Path = cleanupBackgroundCleanupBackground1Path;
        this.cleanupBackgroundCleanupBackground2BrushPressure = cleanupBackgroundCleanupBackground2BrushPressure;
        this.cleanupBackgroundCleanupBackground2BrushRadius = cleanupBackgroundCleanupBackground2BrushRadius;
        this.cleanupBackgroundCleanupBackground2Path = cleanupBackgroundCleanupBackground2Path;
        this.cleanupBackgroundCleanupBackground3BrushPressure = cleanupBackgroundCleanupBackground3BrushPressure;
        this.cleanupBackgroundCleanupBackground3BrushRadius = cleanupBackgroundCleanupBackground3BrushRadius;
        this.cleanupBackgroundCleanupBackground3Path = cleanupBackgroundCleanupBackground3Path;
        this.cleanupBackgroundCleanupBackground4BrushPressure = cleanupBackgroundCleanupBackground4BrushPressure;
        this.cleanupBackgroundCleanupBackground4BrushRadius = cleanupBackgroundCleanupBackground4BrushRadius;
        this.cleanupBackgroundCleanupBackground4Path = cleanupBackgroundCleanupBackground4Path;
        this.cleanupBackgroundCleanupBackground5BrushPressure = null;
        this.cleanupBackgroundCleanupBackground5BrushRadius = null;
        this.cleanupBackgroundCleanupBackground5Path = cleanupBackgroundCleanupBackground5Path;
        this.cleanupBackgroundCleanupBackground6BrushPressure = null;
        this.cleanupBackgroundCleanupBackground6BrushRadius = null;
        this.cleanupBackgroundCleanupBackground6Path = null;
        this.cleanupBackgroundCleanupBackground7BrushPressure = null;
        this.cleanupBackgroundCleanupBackground7BrushRadius = null;
        this.cleanupBackgroundCleanupBackground7Path = null;
        this.cleanupBackgroundCleanupBackground8BrushPressure = null;
        this.cleanupBackgroundCleanupBackground8BrushRadius = null;
        this.cleanupBackgroundCleanupBackground8Path = null;
        this.cleanupBackgroundCleanupBackground9BrushPressure = null;
        this.cleanupBackgroundCleanupBackground9BrushRadius = null;
        this.cleanupBackgroundCleanupBackground9Path = null;
        this.cleanupForegroundCleanupForeground10BrushPressure = cleanupForegroundCleanupForeground10BrushPressure;
        this.cleanupForegroundCleanupForeground10BrushRadius = cleanupForegroundCleanupForeground10BrushRadius;
        this.cleanupForegroundCleanupForeground10Path = cleanupForegroundCleanupForeground10Path;
        this.cleanupForegroundCleanupForeground1BrushPressure = cleanupForegroundCleanupForeground1BrushPressure;
        this.cleanupForegroundCleanupForeground1BrushRadius = cleanupForegroundCleanupForeground1BrushRadius;
        this.cleanupForegroundCleanupForeground1Path = cleanupForegroundCleanupForeground1Path;
        this.cleanupForegroundCleanupForeground2BrushPressure = cleanupForegroundCleanupForeground2BrushPressure;
        this.cleanupForegroundCleanupForeground2BrushRadius = cleanupForegroundCleanupForeground2BrushRadius;
        this.cleanupForegroundCleanupForeground2Path = cleanupForegroundCleanupForeground2Path;
        this.cleanupForegroundCleanupForeground3BrushPressure = cleanupForegroundCleanupForeground3BrushPressure;
        this.cleanupForegroundCleanupForeground3BrushRadius = cleanupForegroundCleanupForeground3BrushRadius;
        this.cleanupForegroundCleanupForeground3Path = cleanupForegroundCleanupForeground3Path;
        this.cleanupForegroundCleanupForeground4BrushPressure = cleanupForegroundCleanupForeground4BrushPressure;
        this.cleanupForegroundCleanupForeground4BrushRadius = cleanupForegroundCleanupForeground4BrushRadius;
        this.cleanupForegroundCleanupForeground4Path = cleanupForegroundCleanupForeground4Path;
        this.cleanupForegroundCleanupForeground5BrushPressure = cleanupForegroundCleanupForeground5BrushPressure;
        this.cleanupForegroundCleanupForeground5BrushRadius = cleanupForegroundCleanupForeground5BrushRadius;
        this.cleanupForegroundCleanupForeground5Path = cleanupForegroundCleanupForeground5Path;
        this.cleanupForegroundCleanupForeground6BrushPressure = cleanupForegroundCleanupForeground6BrushPressure;
        this.cleanupForegroundCleanupForeground6BrushRadius = cleanupForegroundCleanupForeground6BrushRadius;
        this.cleanupForegroundCleanupForeground6Path = cleanupForegroundCleanupForeground6Path;
        this.cleanupForegroundCleanupForeground7BrushPressure = cleanupForegroundCleanupForeground7BrushPressure;
        this.cleanupForegroundCleanupForeground7BrushRadius = cleanupForegroundCleanupForeground7BrushRadius;
        this.cleanupForegroundCleanupForeground7Path = cleanupForegroundCleanupForeground7Path;
        this.cleanupForegroundCleanupForeground8BrushPressure = cleanupForegroundCleanupForeground8BrushPressure;
        this.cleanupForegroundCleanupForeground8BrushRadius = cleanupForegroundCleanupForeground8BrushRadius;
        this.cleanupForegroundCleanupForeground8Path = cleanupForegroundCleanupForeground8Path;
        this.cleanupForegroundCleanupForeground9BrushPressure = cleanupForegroundCleanupForeground9BrushPressure;
        this.cleanupForegroundCleanupForeground9BrushRadius = cleanupForegroundCleanupForeground9BrushRadius;
        this.cleanupForegroundCleanupForeground9Path = cleanupForegroundCleanupForeground9Path;
        this.edgeFeather = null;
        this.edgeThin = null;
        this.edgeThreshold = null;
        this.foreground = foreground;
        this.invertExtraction = null;
        this.singleMaskHighlightRadius = null;
    }

    /**
     * Creates options for `CreateInnerOuterKeyOptions` with positional values.
     */
    public CreateInnerOuterKeyOptions(Long foreground, Long additionalForegroundForeground1, Long additionalForegroundForeground2, Long additionalForegroundForeground3, Long additionalForegroundForeground4, Long additionalForegroundForeground5, Long additionalForegroundForeground6, Long additionalForegroundForeground7, Long additionalForegroundForeground8, Long additionalForegroundForeground9, Long additionalForegroundForeground10, Long background, Long additionalBackgroundBackground1, Long additionalBackgroundBackground2, Long additionalBackgroundBackground3, Long additionalBackgroundBackground4, Long additionalBackgroundBackground5, Long additionalBackgroundBackground6, Long additionalBackgroundBackground7, Long additionalBackgroundBackground8, Long additionalBackgroundBackground9, Long additionalBackgroundBackground10, Long cleanupForegroundCleanupForeground1Path, Double cleanupForegroundCleanupForeground1BrushRadius, Double cleanupForegroundCleanupForeground1BrushPressure, Long cleanupForegroundCleanupForeground2Path, Double cleanupForegroundCleanupForeground2BrushRadius, Double cleanupForegroundCleanupForeground2BrushPressure, Long cleanupForegroundCleanupForeground3Path, Double cleanupForegroundCleanupForeground3BrushRadius, Double cleanupForegroundCleanupForeground3BrushPressure, Long cleanupForegroundCleanupForeground4Path, Double cleanupForegroundCleanupForeground4BrushRadius, Double cleanupForegroundCleanupForeground4BrushPressure, Long cleanupForegroundCleanupForeground5Path, Double cleanupForegroundCleanupForeground5BrushRadius, Double cleanupForegroundCleanupForeground5BrushPressure, Long cleanupForegroundCleanupForeground6Path, Double cleanupForegroundCleanupForeground6BrushRadius, Double cleanupForegroundCleanupForeground6BrushPressure, Long cleanupForegroundCleanupForeground7Path, Double cleanupForegroundCleanupForeground7BrushRadius, Double cleanupForegroundCleanupForeground7BrushPressure, Long cleanupForegroundCleanupForeground8Path, Double cleanupForegroundCleanupForeground8BrushRadius, Double cleanupForegroundCleanupForeground8BrushPressure, Long cleanupForegroundCleanupForeground9Path, Double cleanupForegroundCleanupForeground9BrushRadius, Double cleanupForegroundCleanupForeground9BrushPressure, Long cleanupForegroundCleanupForeground10Path, Double cleanupForegroundCleanupForeground10BrushRadius, Double cleanupForegroundCleanupForeground10BrushPressure, Long cleanupBackgroundCleanupBackground1Path, Double cleanupBackgroundCleanupBackground1BrushRadius, Double cleanupBackgroundCleanupBackground1BrushPressure, Long cleanupBackgroundCleanupBackground2Path, Double cleanupBackgroundCleanupBackground2BrushRadius, Double cleanupBackgroundCleanupBackground2BrushPressure, Long cleanupBackgroundCleanupBackground3Path, Double cleanupBackgroundCleanupBackground3BrushRadius, Double cleanupBackgroundCleanupBackground3BrushPressure, Long cleanupBackgroundCleanupBackground4Path, Double cleanupBackgroundCleanupBackground4BrushRadius, Double cleanupBackgroundCleanupBackground4BrushPressure, Long cleanupBackgroundCleanupBackground5Path, Double cleanupBackgroundCleanupBackground5BrushRadius) {
        this.additionalBackgroundBackground1 = additionalBackgroundBackground1;
        this.additionalBackgroundBackground10 = additionalBackgroundBackground10;
        this.additionalBackgroundBackground2 = additionalBackgroundBackground2;
        this.additionalBackgroundBackground3 = additionalBackgroundBackground3;
        this.additionalBackgroundBackground4 = additionalBackgroundBackground4;
        this.additionalBackgroundBackground5 = additionalBackgroundBackground5;
        this.additionalBackgroundBackground6 = additionalBackgroundBackground6;
        this.additionalBackgroundBackground7 = additionalBackgroundBackground7;
        this.additionalBackgroundBackground8 = additionalBackgroundBackground8;
        this.additionalBackgroundBackground9 = additionalBackgroundBackground9;
        this.additionalForegroundForeground1 = additionalForegroundForeground1;
        this.additionalForegroundForeground10 = additionalForegroundForeground10;
        this.additionalForegroundForeground2 = additionalForegroundForeground2;
        this.additionalForegroundForeground3 = additionalForegroundForeground3;
        this.additionalForegroundForeground4 = additionalForegroundForeground4;
        this.additionalForegroundForeground5 = additionalForegroundForeground5;
        this.additionalForegroundForeground6 = additionalForegroundForeground6;
        this.additionalForegroundForeground7 = additionalForegroundForeground7;
        this.additionalForegroundForeground8 = additionalForegroundForeground8;
        this.additionalForegroundForeground9 = additionalForegroundForeground9;
        this.background = background;
        this.blendWithOriginal = null;
        this.cleanupBackgroundCleanupBackground10BrushPressure = null;
        this.cleanupBackgroundCleanupBackground10BrushRadius = null;
        this.cleanupBackgroundCleanupBackground10Path = null;
        this.cleanupBackgroundCleanupBackground1BrushPressure = cleanupBackgroundCleanupBackground1BrushPressure;
        this.cleanupBackgroundCleanupBackground1BrushRadius = cleanupBackgroundCleanupBackground1BrushRadius;
        this.cleanupBackgroundCleanupBackground1Path = cleanupBackgroundCleanupBackground1Path;
        this.cleanupBackgroundCleanupBackground2BrushPressure = cleanupBackgroundCleanupBackground2BrushPressure;
        this.cleanupBackgroundCleanupBackground2BrushRadius = cleanupBackgroundCleanupBackground2BrushRadius;
        this.cleanupBackgroundCleanupBackground2Path = cleanupBackgroundCleanupBackground2Path;
        this.cleanupBackgroundCleanupBackground3BrushPressure = cleanupBackgroundCleanupBackground3BrushPressure;
        this.cleanupBackgroundCleanupBackground3BrushRadius = cleanupBackgroundCleanupBackground3BrushRadius;
        this.cleanupBackgroundCleanupBackground3Path = cleanupBackgroundCleanupBackground3Path;
        this.cleanupBackgroundCleanupBackground4BrushPressure = cleanupBackgroundCleanupBackground4BrushPressure;
        this.cleanupBackgroundCleanupBackground4BrushRadius = cleanupBackgroundCleanupBackground4BrushRadius;
        this.cleanupBackgroundCleanupBackground4Path = cleanupBackgroundCleanupBackground4Path;
        this.cleanupBackgroundCleanupBackground5BrushPressure = null;
        this.cleanupBackgroundCleanupBackground5BrushRadius = cleanupBackgroundCleanupBackground5BrushRadius;
        this.cleanupBackgroundCleanupBackground5Path = cleanupBackgroundCleanupBackground5Path;
        this.cleanupBackgroundCleanupBackground6BrushPressure = null;
        this.cleanupBackgroundCleanupBackground6BrushRadius = null;
        this.cleanupBackgroundCleanupBackground6Path = null;
        this.cleanupBackgroundCleanupBackground7BrushPressure = null;
        this.cleanupBackgroundCleanupBackground7BrushRadius = null;
        this.cleanupBackgroundCleanupBackground7Path = null;
        this.cleanupBackgroundCleanupBackground8BrushPressure = null;
        this.cleanupBackgroundCleanupBackground8BrushRadius = null;
        this.cleanupBackgroundCleanupBackground8Path = null;
        this.cleanupBackgroundCleanupBackground9BrushPressure = null;
        this.cleanupBackgroundCleanupBackground9BrushRadius = null;
        this.cleanupBackgroundCleanupBackground9Path = null;
        this.cleanupForegroundCleanupForeground10BrushPressure = cleanupForegroundCleanupForeground10BrushPressure;
        this.cleanupForegroundCleanupForeground10BrushRadius = cleanupForegroundCleanupForeground10BrushRadius;
        this.cleanupForegroundCleanupForeground10Path = cleanupForegroundCleanupForeground10Path;
        this.cleanupForegroundCleanupForeground1BrushPressure = cleanupForegroundCleanupForeground1BrushPressure;
        this.cleanupForegroundCleanupForeground1BrushRadius = cleanupForegroundCleanupForeground1BrushRadius;
        this.cleanupForegroundCleanupForeground1Path = cleanupForegroundCleanupForeground1Path;
        this.cleanupForegroundCleanupForeground2BrushPressure = cleanupForegroundCleanupForeground2BrushPressure;
        this.cleanupForegroundCleanupForeground2BrushRadius = cleanupForegroundCleanupForeground2BrushRadius;
        this.cleanupForegroundCleanupForeground2Path = cleanupForegroundCleanupForeground2Path;
        this.cleanupForegroundCleanupForeground3BrushPressure = cleanupForegroundCleanupForeground3BrushPressure;
        this.cleanupForegroundCleanupForeground3BrushRadius = cleanupForegroundCleanupForeground3BrushRadius;
        this.cleanupForegroundCleanupForeground3Path = cleanupForegroundCleanupForeground3Path;
        this.cleanupForegroundCleanupForeground4BrushPressure = cleanupForegroundCleanupForeground4BrushPressure;
        this.cleanupForegroundCleanupForeground4BrushRadius = cleanupForegroundCleanupForeground4BrushRadius;
        this.cleanupForegroundCleanupForeground4Path = cleanupForegroundCleanupForeground4Path;
        this.cleanupForegroundCleanupForeground5BrushPressure = cleanupForegroundCleanupForeground5BrushPressure;
        this.cleanupForegroundCleanupForeground5BrushRadius = cleanupForegroundCleanupForeground5BrushRadius;
        this.cleanupForegroundCleanupForeground5Path = cleanupForegroundCleanupForeground5Path;
        this.cleanupForegroundCleanupForeground6BrushPressure = cleanupForegroundCleanupForeground6BrushPressure;
        this.cleanupForegroundCleanupForeground6BrushRadius = cleanupForegroundCleanupForeground6BrushRadius;
        this.cleanupForegroundCleanupForeground6Path = cleanupForegroundCleanupForeground6Path;
        this.cleanupForegroundCleanupForeground7BrushPressure = cleanupForegroundCleanupForeground7BrushPressure;
        this.cleanupForegroundCleanupForeground7BrushRadius = cleanupForegroundCleanupForeground7BrushRadius;
        this.cleanupForegroundCleanupForeground7Path = cleanupForegroundCleanupForeground7Path;
        this.cleanupForegroundCleanupForeground8BrushPressure = cleanupForegroundCleanupForeground8BrushPressure;
        this.cleanupForegroundCleanupForeground8BrushRadius = cleanupForegroundCleanupForeground8BrushRadius;
        this.cleanupForegroundCleanupForeground8Path = cleanupForegroundCleanupForeground8Path;
        this.cleanupForegroundCleanupForeground9BrushPressure = cleanupForegroundCleanupForeground9BrushPressure;
        this.cleanupForegroundCleanupForeground9BrushRadius = cleanupForegroundCleanupForeground9BrushRadius;
        this.cleanupForegroundCleanupForeground9Path = cleanupForegroundCleanupForeground9Path;
        this.edgeFeather = null;
        this.edgeThin = null;
        this.edgeThreshold = null;
        this.foreground = foreground;
        this.invertExtraction = null;
        this.singleMaskHighlightRadius = null;
    }

    /**
     * Creates options for `CreateInnerOuterKeyOptions` with positional values.
     */
    public CreateInnerOuterKeyOptions(Long foreground, Long additionalForegroundForeground1, Long additionalForegroundForeground2, Long additionalForegroundForeground3, Long additionalForegroundForeground4, Long additionalForegroundForeground5, Long additionalForegroundForeground6, Long additionalForegroundForeground7, Long additionalForegroundForeground8, Long additionalForegroundForeground9, Long additionalForegroundForeground10, Long background, Long additionalBackgroundBackground1, Long additionalBackgroundBackground2, Long additionalBackgroundBackground3, Long additionalBackgroundBackground4, Long additionalBackgroundBackground5, Long additionalBackgroundBackground6, Long additionalBackgroundBackground7, Long additionalBackgroundBackground8, Long additionalBackgroundBackground9, Long additionalBackgroundBackground10, Long cleanupForegroundCleanupForeground1Path, Double cleanupForegroundCleanupForeground1BrushRadius, Double cleanupForegroundCleanupForeground1BrushPressure, Long cleanupForegroundCleanupForeground2Path, Double cleanupForegroundCleanupForeground2BrushRadius, Double cleanupForegroundCleanupForeground2BrushPressure, Long cleanupForegroundCleanupForeground3Path, Double cleanupForegroundCleanupForeground3BrushRadius, Double cleanupForegroundCleanupForeground3BrushPressure, Long cleanupForegroundCleanupForeground4Path, Double cleanupForegroundCleanupForeground4BrushRadius, Double cleanupForegroundCleanupForeground4BrushPressure, Long cleanupForegroundCleanupForeground5Path, Double cleanupForegroundCleanupForeground5BrushRadius, Double cleanupForegroundCleanupForeground5BrushPressure, Long cleanupForegroundCleanupForeground6Path, Double cleanupForegroundCleanupForeground6BrushRadius, Double cleanupForegroundCleanupForeground6BrushPressure, Long cleanupForegroundCleanupForeground7Path, Double cleanupForegroundCleanupForeground7BrushRadius, Double cleanupForegroundCleanupForeground7BrushPressure, Long cleanupForegroundCleanupForeground8Path, Double cleanupForegroundCleanupForeground8BrushRadius, Double cleanupForegroundCleanupForeground8BrushPressure, Long cleanupForegroundCleanupForeground9Path, Double cleanupForegroundCleanupForeground9BrushRadius, Double cleanupForegroundCleanupForeground9BrushPressure, Long cleanupForegroundCleanupForeground10Path, Double cleanupForegroundCleanupForeground10BrushRadius, Double cleanupForegroundCleanupForeground10BrushPressure, Long cleanupBackgroundCleanupBackground1Path, Double cleanupBackgroundCleanupBackground1BrushRadius, Double cleanupBackgroundCleanupBackground1BrushPressure, Long cleanupBackgroundCleanupBackground2Path, Double cleanupBackgroundCleanupBackground2BrushRadius, Double cleanupBackgroundCleanupBackground2BrushPressure, Long cleanupBackgroundCleanupBackground3Path, Double cleanupBackgroundCleanupBackground3BrushRadius, Double cleanupBackgroundCleanupBackground3BrushPressure, Long cleanupBackgroundCleanupBackground4Path, Double cleanupBackgroundCleanupBackground4BrushRadius, Double cleanupBackgroundCleanupBackground4BrushPressure, Long cleanupBackgroundCleanupBackground5Path, Double cleanupBackgroundCleanupBackground5BrushRadius, Double cleanupBackgroundCleanupBackground5BrushPressure) {
        this.additionalBackgroundBackground1 = additionalBackgroundBackground1;
        this.additionalBackgroundBackground10 = additionalBackgroundBackground10;
        this.additionalBackgroundBackground2 = additionalBackgroundBackground2;
        this.additionalBackgroundBackground3 = additionalBackgroundBackground3;
        this.additionalBackgroundBackground4 = additionalBackgroundBackground4;
        this.additionalBackgroundBackground5 = additionalBackgroundBackground5;
        this.additionalBackgroundBackground6 = additionalBackgroundBackground6;
        this.additionalBackgroundBackground7 = additionalBackgroundBackground7;
        this.additionalBackgroundBackground8 = additionalBackgroundBackground8;
        this.additionalBackgroundBackground9 = additionalBackgroundBackground9;
        this.additionalForegroundForeground1 = additionalForegroundForeground1;
        this.additionalForegroundForeground10 = additionalForegroundForeground10;
        this.additionalForegroundForeground2 = additionalForegroundForeground2;
        this.additionalForegroundForeground3 = additionalForegroundForeground3;
        this.additionalForegroundForeground4 = additionalForegroundForeground4;
        this.additionalForegroundForeground5 = additionalForegroundForeground5;
        this.additionalForegroundForeground6 = additionalForegroundForeground6;
        this.additionalForegroundForeground7 = additionalForegroundForeground7;
        this.additionalForegroundForeground8 = additionalForegroundForeground8;
        this.additionalForegroundForeground9 = additionalForegroundForeground9;
        this.background = background;
        this.blendWithOriginal = null;
        this.cleanupBackgroundCleanupBackground10BrushPressure = null;
        this.cleanupBackgroundCleanupBackground10BrushRadius = null;
        this.cleanupBackgroundCleanupBackground10Path = null;
        this.cleanupBackgroundCleanupBackground1BrushPressure = cleanupBackgroundCleanupBackground1BrushPressure;
        this.cleanupBackgroundCleanupBackground1BrushRadius = cleanupBackgroundCleanupBackground1BrushRadius;
        this.cleanupBackgroundCleanupBackground1Path = cleanupBackgroundCleanupBackground1Path;
        this.cleanupBackgroundCleanupBackground2BrushPressure = cleanupBackgroundCleanupBackground2BrushPressure;
        this.cleanupBackgroundCleanupBackground2BrushRadius = cleanupBackgroundCleanupBackground2BrushRadius;
        this.cleanupBackgroundCleanupBackground2Path = cleanupBackgroundCleanupBackground2Path;
        this.cleanupBackgroundCleanupBackground3BrushPressure = cleanupBackgroundCleanupBackground3BrushPressure;
        this.cleanupBackgroundCleanupBackground3BrushRadius = cleanupBackgroundCleanupBackground3BrushRadius;
        this.cleanupBackgroundCleanupBackground3Path = cleanupBackgroundCleanupBackground3Path;
        this.cleanupBackgroundCleanupBackground4BrushPressure = cleanupBackgroundCleanupBackground4BrushPressure;
        this.cleanupBackgroundCleanupBackground4BrushRadius = cleanupBackgroundCleanupBackground4BrushRadius;
        this.cleanupBackgroundCleanupBackground4Path = cleanupBackgroundCleanupBackground4Path;
        this.cleanupBackgroundCleanupBackground5BrushPressure = cleanupBackgroundCleanupBackground5BrushPressure;
        this.cleanupBackgroundCleanupBackground5BrushRadius = cleanupBackgroundCleanupBackground5BrushRadius;
        this.cleanupBackgroundCleanupBackground5Path = cleanupBackgroundCleanupBackground5Path;
        this.cleanupBackgroundCleanupBackground6BrushPressure = null;
        this.cleanupBackgroundCleanupBackground6BrushRadius = null;
        this.cleanupBackgroundCleanupBackground6Path = null;
        this.cleanupBackgroundCleanupBackground7BrushPressure = null;
        this.cleanupBackgroundCleanupBackground7BrushRadius = null;
        this.cleanupBackgroundCleanupBackground7Path = null;
        this.cleanupBackgroundCleanupBackground8BrushPressure = null;
        this.cleanupBackgroundCleanupBackground8BrushRadius = null;
        this.cleanupBackgroundCleanupBackground8Path = null;
        this.cleanupBackgroundCleanupBackground9BrushPressure = null;
        this.cleanupBackgroundCleanupBackground9BrushRadius = null;
        this.cleanupBackgroundCleanupBackground9Path = null;
        this.cleanupForegroundCleanupForeground10BrushPressure = cleanupForegroundCleanupForeground10BrushPressure;
        this.cleanupForegroundCleanupForeground10BrushRadius = cleanupForegroundCleanupForeground10BrushRadius;
        this.cleanupForegroundCleanupForeground10Path = cleanupForegroundCleanupForeground10Path;
        this.cleanupForegroundCleanupForeground1BrushPressure = cleanupForegroundCleanupForeground1BrushPressure;
        this.cleanupForegroundCleanupForeground1BrushRadius = cleanupForegroundCleanupForeground1BrushRadius;
        this.cleanupForegroundCleanupForeground1Path = cleanupForegroundCleanupForeground1Path;
        this.cleanupForegroundCleanupForeground2BrushPressure = cleanupForegroundCleanupForeground2BrushPressure;
        this.cleanupForegroundCleanupForeground2BrushRadius = cleanupForegroundCleanupForeground2BrushRadius;
        this.cleanupForegroundCleanupForeground2Path = cleanupForegroundCleanupForeground2Path;
        this.cleanupForegroundCleanupForeground3BrushPressure = cleanupForegroundCleanupForeground3BrushPressure;
        this.cleanupForegroundCleanupForeground3BrushRadius = cleanupForegroundCleanupForeground3BrushRadius;
        this.cleanupForegroundCleanupForeground3Path = cleanupForegroundCleanupForeground3Path;
        this.cleanupForegroundCleanupForeground4BrushPressure = cleanupForegroundCleanupForeground4BrushPressure;
        this.cleanupForegroundCleanupForeground4BrushRadius = cleanupForegroundCleanupForeground4BrushRadius;
        this.cleanupForegroundCleanupForeground4Path = cleanupForegroundCleanupForeground4Path;
        this.cleanupForegroundCleanupForeground5BrushPressure = cleanupForegroundCleanupForeground5BrushPressure;
        this.cleanupForegroundCleanupForeground5BrushRadius = cleanupForegroundCleanupForeground5BrushRadius;
        this.cleanupForegroundCleanupForeground5Path = cleanupForegroundCleanupForeground5Path;
        this.cleanupForegroundCleanupForeground6BrushPressure = cleanupForegroundCleanupForeground6BrushPressure;
        this.cleanupForegroundCleanupForeground6BrushRadius = cleanupForegroundCleanupForeground6BrushRadius;
        this.cleanupForegroundCleanupForeground6Path = cleanupForegroundCleanupForeground6Path;
        this.cleanupForegroundCleanupForeground7BrushPressure = cleanupForegroundCleanupForeground7BrushPressure;
        this.cleanupForegroundCleanupForeground7BrushRadius = cleanupForegroundCleanupForeground7BrushRadius;
        this.cleanupForegroundCleanupForeground7Path = cleanupForegroundCleanupForeground7Path;
        this.cleanupForegroundCleanupForeground8BrushPressure = cleanupForegroundCleanupForeground8BrushPressure;
        this.cleanupForegroundCleanupForeground8BrushRadius = cleanupForegroundCleanupForeground8BrushRadius;
        this.cleanupForegroundCleanupForeground8Path = cleanupForegroundCleanupForeground8Path;
        this.cleanupForegroundCleanupForeground9BrushPressure = cleanupForegroundCleanupForeground9BrushPressure;
        this.cleanupForegroundCleanupForeground9BrushRadius = cleanupForegroundCleanupForeground9BrushRadius;
        this.cleanupForegroundCleanupForeground9Path = cleanupForegroundCleanupForeground9Path;
        this.edgeFeather = null;
        this.edgeThin = null;
        this.edgeThreshold = null;
        this.foreground = foreground;
        this.invertExtraction = null;
        this.singleMaskHighlightRadius = null;
    }

    /**
     * Creates options for `CreateInnerOuterKeyOptions` with positional values.
     */
    public CreateInnerOuterKeyOptions(Long foreground, Long additionalForegroundForeground1, Long additionalForegroundForeground2, Long additionalForegroundForeground3, Long additionalForegroundForeground4, Long additionalForegroundForeground5, Long additionalForegroundForeground6, Long additionalForegroundForeground7, Long additionalForegroundForeground8, Long additionalForegroundForeground9, Long additionalForegroundForeground10, Long background, Long additionalBackgroundBackground1, Long additionalBackgroundBackground2, Long additionalBackgroundBackground3, Long additionalBackgroundBackground4, Long additionalBackgroundBackground5, Long additionalBackgroundBackground6, Long additionalBackgroundBackground7, Long additionalBackgroundBackground8, Long additionalBackgroundBackground9, Long additionalBackgroundBackground10, Long cleanupForegroundCleanupForeground1Path, Double cleanupForegroundCleanupForeground1BrushRadius, Double cleanupForegroundCleanupForeground1BrushPressure, Long cleanupForegroundCleanupForeground2Path, Double cleanupForegroundCleanupForeground2BrushRadius, Double cleanupForegroundCleanupForeground2BrushPressure, Long cleanupForegroundCleanupForeground3Path, Double cleanupForegroundCleanupForeground3BrushRadius, Double cleanupForegroundCleanupForeground3BrushPressure, Long cleanupForegroundCleanupForeground4Path, Double cleanupForegroundCleanupForeground4BrushRadius, Double cleanupForegroundCleanupForeground4BrushPressure, Long cleanupForegroundCleanupForeground5Path, Double cleanupForegroundCleanupForeground5BrushRadius, Double cleanupForegroundCleanupForeground5BrushPressure, Long cleanupForegroundCleanupForeground6Path, Double cleanupForegroundCleanupForeground6BrushRadius, Double cleanupForegroundCleanupForeground6BrushPressure, Long cleanupForegroundCleanupForeground7Path, Double cleanupForegroundCleanupForeground7BrushRadius, Double cleanupForegroundCleanupForeground7BrushPressure, Long cleanupForegroundCleanupForeground8Path, Double cleanupForegroundCleanupForeground8BrushRadius, Double cleanupForegroundCleanupForeground8BrushPressure, Long cleanupForegroundCleanupForeground9Path, Double cleanupForegroundCleanupForeground9BrushRadius, Double cleanupForegroundCleanupForeground9BrushPressure, Long cleanupForegroundCleanupForeground10Path, Double cleanupForegroundCleanupForeground10BrushRadius, Double cleanupForegroundCleanupForeground10BrushPressure, Long cleanupBackgroundCleanupBackground1Path, Double cleanupBackgroundCleanupBackground1BrushRadius, Double cleanupBackgroundCleanupBackground1BrushPressure, Long cleanupBackgroundCleanupBackground2Path, Double cleanupBackgroundCleanupBackground2BrushRadius, Double cleanupBackgroundCleanupBackground2BrushPressure, Long cleanupBackgroundCleanupBackground3Path, Double cleanupBackgroundCleanupBackground3BrushRadius, Double cleanupBackgroundCleanupBackground3BrushPressure, Long cleanupBackgroundCleanupBackground4Path, Double cleanupBackgroundCleanupBackground4BrushRadius, Double cleanupBackgroundCleanupBackground4BrushPressure, Long cleanupBackgroundCleanupBackground5Path, Double cleanupBackgroundCleanupBackground5BrushRadius, Double cleanupBackgroundCleanupBackground5BrushPressure, Long cleanupBackgroundCleanupBackground6Path) {
        this.additionalBackgroundBackground1 = additionalBackgroundBackground1;
        this.additionalBackgroundBackground10 = additionalBackgroundBackground10;
        this.additionalBackgroundBackground2 = additionalBackgroundBackground2;
        this.additionalBackgroundBackground3 = additionalBackgroundBackground3;
        this.additionalBackgroundBackground4 = additionalBackgroundBackground4;
        this.additionalBackgroundBackground5 = additionalBackgroundBackground5;
        this.additionalBackgroundBackground6 = additionalBackgroundBackground6;
        this.additionalBackgroundBackground7 = additionalBackgroundBackground7;
        this.additionalBackgroundBackground8 = additionalBackgroundBackground8;
        this.additionalBackgroundBackground9 = additionalBackgroundBackground9;
        this.additionalForegroundForeground1 = additionalForegroundForeground1;
        this.additionalForegroundForeground10 = additionalForegroundForeground10;
        this.additionalForegroundForeground2 = additionalForegroundForeground2;
        this.additionalForegroundForeground3 = additionalForegroundForeground3;
        this.additionalForegroundForeground4 = additionalForegroundForeground4;
        this.additionalForegroundForeground5 = additionalForegroundForeground5;
        this.additionalForegroundForeground6 = additionalForegroundForeground6;
        this.additionalForegroundForeground7 = additionalForegroundForeground7;
        this.additionalForegroundForeground8 = additionalForegroundForeground8;
        this.additionalForegroundForeground9 = additionalForegroundForeground9;
        this.background = background;
        this.blendWithOriginal = null;
        this.cleanupBackgroundCleanupBackground10BrushPressure = null;
        this.cleanupBackgroundCleanupBackground10BrushRadius = null;
        this.cleanupBackgroundCleanupBackground10Path = null;
        this.cleanupBackgroundCleanupBackground1BrushPressure = cleanupBackgroundCleanupBackground1BrushPressure;
        this.cleanupBackgroundCleanupBackground1BrushRadius = cleanupBackgroundCleanupBackground1BrushRadius;
        this.cleanupBackgroundCleanupBackground1Path = cleanupBackgroundCleanupBackground1Path;
        this.cleanupBackgroundCleanupBackground2BrushPressure = cleanupBackgroundCleanupBackground2BrushPressure;
        this.cleanupBackgroundCleanupBackground2BrushRadius = cleanupBackgroundCleanupBackground2BrushRadius;
        this.cleanupBackgroundCleanupBackground2Path = cleanupBackgroundCleanupBackground2Path;
        this.cleanupBackgroundCleanupBackground3BrushPressure = cleanupBackgroundCleanupBackground3BrushPressure;
        this.cleanupBackgroundCleanupBackground3BrushRadius = cleanupBackgroundCleanupBackground3BrushRadius;
        this.cleanupBackgroundCleanupBackground3Path = cleanupBackgroundCleanupBackground3Path;
        this.cleanupBackgroundCleanupBackground4BrushPressure = cleanupBackgroundCleanupBackground4BrushPressure;
        this.cleanupBackgroundCleanupBackground4BrushRadius = cleanupBackgroundCleanupBackground4BrushRadius;
        this.cleanupBackgroundCleanupBackground4Path = cleanupBackgroundCleanupBackground4Path;
        this.cleanupBackgroundCleanupBackground5BrushPressure = cleanupBackgroundCleanupBackground5BrushPressure;
        this.cleanupBackgroundCleanupBackground5BrushRadius = cleanupBackgroundCleanupBackground5BrushRadius;
        this.cleanupBackgroundCleanupBackground5Path = cleanupBackgroundCleanupBackground5Path;
        this.cleanupBackgroundCleanupBackground6BrushPressure = null;
        this.cleanupBackgroundCleanupBackground6BrushRadius = null;
        this.cleanupBackgroundCleanupBackground6Path = cleanupBackgroundCleanupBackground6Path;
        this.cleanupBackgroundCleanupBackground7BrushPressure = null;
        this.cleanupBackgroundCleanupBackground7BrushRadius = null;
        this.cleanupBackgroundCleanupBackground7Path = null;
        this.cleanupBackgroundCleanupBackground8BrushPressure = null;
        this.cleanupBackgroundCleanupBackground8BrushRadius = null;
        this.cleanupBackgroundCleanupBackground8Path = null;
        this.cleanupBackgroundCleanupBackground9BrushPressure = null;
        this.cleanupBackgroundCleanupBackground9BrushRadius = null;
        this.cleanupBackgroundCleanupBackground9Path = null;
        this.cleanupForegroundCleanupForeground10BrushPressure = cleanupForegroundCleanupForeground10BrushPressure;
        this.cleanupForegroundCleanupForeground10BrushRadius = cleanupForegroundCleanupForeground10BrushRadius;
        this.cleanupForegroundCleanupForeground10Path = cleanupForegroundCleanupForeground10Path;
        this.cleanupForegroundCleanupForeground1BrushPressure = cleanupForegroundCleanupForeground1BrushPressure;
        this.cleanupForegroundCleanupForeground1BrushRadius = cleanupForegroundCleanupForeground1BrushRadius;
        this.cleanupForegroundCleanupForeground1Path = cleanupForegroundCleanupForeground1Path;
        this.cleanupForegroundCleanupForeground2BrushPressure = cleanupForegroundCleanupForeground2BrushPressure;
        this.cleanupForegroundCleanupForeground2BrushRadius = cleanupForegroundCleanupForeground2BrushRadius;
        this.cleanupForegroundCleanupForeground2Path = cleanupForegroundCleanupForeground2Path;
        this.cleanupForegroundCleanupForeground3BrushPressure = cleanupForegroundCleanupForeground3BrushPressure;
        this.cleanupForegroundCleanupForeground3BrushRadius = cleanupForegroundCleanupForeground3BrushRadius;
        this.cleanupForegroundCleanupForeground3Path = cleanupForegroundCleanupForeground3Path;
        this.cleanupForegroundCleanupForeground4BrushPressure = cleanupForegroundCleanupForeground4BrushPressure;
        this.cleanupForegroundCleanupForeground4BrushRadius = cleanupForegroundCleanupForeground4BrushRadius;
        this.cleanupForegroundCleanupForeground4Path = cleanupForegroundCleanupForeground4Path;
        this.cleanupForegroundCleanupForeground5BrushPressure = cleanupForegroundCleanupForeground5BrushPressure;
        this.cleanupForegroundCleanupForeground5BrushRadius = cleanupForegroundCleanupForeground5BrushRadius;
        this.cleanupForegroundCleanupForeground5Path = cleanupForegroundCleanupForeground5Path;
        this.cleanupForegroundCleanupForeground6BrushPressure = cleanupForegroundCleanupForeground6BrushPressure;
        this.cleanupForegroundCleanupForeground6BrushRadius = cleanupForegroundCleanupForeground6BrushRadius;
        this.cleanupForegroundCleanupForeground6Path = cleanupForegroundCleanupForeground6Path;
        this.cleanupForegroundCleanupForeground7BrushPressure = cleanupForegroundCleanupForeground7BrushPressure;
        this.cleanupForegroundCleanupForeground7BrushRadius = cleanupForegroundCleanupForeground7BrushRadius;
        this.cleanupForegroundCleanupForeground7Path = cleanupForegroundCleanupForeground7Path;
        this.cleanupForegroundCleanupForeground8BrushPressure = cleanupForegroundCleanupForeground8BrushPressure;
        this.cleanupForegroundCleanupForeground8BrushRadius = cleanupForegroundCleanupForeground8BrushRadius;
        this.cleanupForegroundCleanupForeground8Path = cleanupForegroundCleanupForeground8Path;
        this.cleanupForegroundCleanupForeground9BrushPressure = cleanupForegroundCleanupForeground9BrushPressure;
        this.cleanupForegroundCleanupForeground9BrushRadius = cleanupForegroundCleanupForeground9BrushRadius;
        this.cleanupForegroundCleanupForeground9Path = cleanupForegroundCleanupForeground9Path;
        this.edgeFeather = null;
        this.edgeThin = null;
        this.edgeThreshold = null;
        this.foreground = foreground;
        this.invertExtraction = null;
        this.singleMaskHighlightRadius = null;
    }

    /**
     * Creates options for `CreateInnerOuterKeyOptions` with positional values.
     */
    public CreateInnerOuterKeyOptions(Long foreground, Long additionalForegroundForeground1, Long additionalForegroundForeground2, Long additionalForegroundForeground3, Long additionalForegroundForeground4, Long additionalForegroundForeground5, Long additionalForegroundForeground6, Long additionalForegroundForeground7, Long additionalForegroundForeground8, Long additionalForegroundForeground9, Long additionalForegroundForeground10, Long background, Long additionalBackgroundBackground1, Long additionalBackgroundBackground2, Long additionalBackgroundBackground3, Long additionalBackgroundBackground4, Long additionalBackgroundBackground5, Long additionalBackgroundBackground6, Long additionalBackgroundBackground7, Long additionalBackgroundBackground8, Long additionalBackgroundBackground9, Long additionalBackgroundBackground10, Long cleanupForegroundCleanupForeground1Path, Double cleanupForegroundCleanupForeground1BrushRadius, Double cleanupForegroundCleanupForeground1BrushPressure, Long cleanupForegroundCleanupForeground2Path, Double cleanupForegroundCleanupForeground2BrushRadius, Double cleanupForegroundCleanupForeground2BrushPressure, Long cleanupForegroundCleanupForeground3Path, Double cleanupForegroundCleanupForeground3BrushRadius, Double cleanupForegroundCleanupForeground3BrushPressure, Long cleanupForegroundCleanupForeground4Path, Double cleanupForegroundCleanupForeground4BrushRadius, Double cleanupForegroundCleanupForeground4BrushPressure, Long cleanupForegroundCleanupForeground5Path, Double cleanupForegroundCleanupForeground5BrushRadius, Double cleanupForegroundCleanupForeground5BrushPressure, Long cleanupForegroundCleanupForeground6Path, Double cleanupForegroundCleanupForeground6BrushRadius, Double cleanupForegroundCleanupForeground6BrushPressure, Long cleanupForegroundCleanupForeground7Path, Double cleanupForegroundCleanupForeground7BrushRadius, Double cleanupForegroundCleanupForeground7BrushPressure, Long cleanupForegroundCleanupForeground8Path, Double cleanupForegroundCleanupForeground8BrushRadius, Double cleanupForegroundCleanupForeground8BrushPressure, Long cleanupForegroundCleanupForeground9Path, Double cleanupForegroundCleanupForeground9BrushRadius, Double cleanupForegroundCleanupForeground9BrushPressure, Long cleanupForegroundCleanupForeground10Path, Double cleanupForegroundCleanupForeground10BrushRadius, Double cleanupForegroundCleanupForeground10BrushPressure, Long cleanupBackgroundCleanupBackground1Path, Double cleanupBackgroundCleanupBackground1BrushRadius, Double cleanupBackgroundCleanupBackground1BrushPressure, Long cleanupBackgroundCleanupBackground2Path, Double cleanupBackgroundCleanupBackground2BrushRadius, Double cleanupBackgroundCleanupBackground2BrushPressure, Long cleanupBackgroundCleanupBackground3Path, Double cleanupBackgroundCleanupBackground3BrushRadius, Double cleanupBackgroundCleanupBackground3BrushPressure, Long cleanupBackgroundCleanupBackground4Path, Double cleanupBackgroundCleanupBackground4BrushRadius, Double cleanupBackgroundCleanupBackground4BrushPressure, Long cleanupBackgroundCleanupBackground5Path, Double cleanupBackgroundCleanupBackground5BrushRadius, Double cleanupBackgroundCleanupBackground5BrushPressure, Long cleanupBackgroundCleanupBackground6Path, Double cleanupBackgroundCleanupBackground6BrushRadius) {
        this.additionalBackgroundBackground1 = additionalBackgroundBackground1;
        this.additionalBackgroundBackground10 = additionalBackgroundBackground10;
        this.additionalBackgroundBackground2 = additionalBackgroundBackground2;
        this.additionalBackgroundBackground3 = additionalBackgroundBackground3;
        this.additionalBackgroundBackground4 = additionalBackgroundBackground4;
        this.additionalBackgroundBackground5 = additionalBackgroundBackground5;
        this.additionalBackgroundBackground6 = additionalBackgroundBackground6;
        this.additionalBackgroundBackground7 = additionalBackgroundBackground7;
        this.additionalBackgroundBackground8 = additionalBackgroundBackground8;
        this.additionalBackgroundBackground9 = additionalBackgroundBackground9;
        this.additionalForegroundForeground1 = additionalForegroundForeground1;
        this.additionalForegroundForeground10 = additionalForegroundForeground10;
        this.additionalForegroundForeground2 = additionalForegroundForeground2;
        this.additionalForegroundForeground3 = additionalForegroundForeground3;
        this.additionalForegroundForeground4 = additionalForegroundForeground4;
        this.additionalForegroundForeground5 = additionalForegroundForeground5;
        this.additionalForegroundForeground6 = additionalForegroundForeground6;
        this.additionalForegroundForeground7 = additionalForegroundForeground7;
        this.additionalForegroundForeground8 = additionalForegroundForeground8;
        this.additionalForegroundForeground9 = additionalForegroundForeground9;
        this.background = background;
        this.blendWithOriginal = null;
        this.cleanupBackgroundCleanupBackground10BrushPressure = null;
        this.cleanupBackgroundCleanupBackground10BrushRadius = null;
        this.cleanupBackgroundCleanupBackground10Path = null;
        this.cleanupBackgroundCleanupBackground1BrushPressure = cleanupBackgroundCleanupBackground1BrushPressure;
        this.cleanupBackgroundCleanupBackground1BrushRadius = cleanupBackgroundCleanupBackground1BrushRadius;
        this.cleanupBackgroundCleanupBackground1Path = cleanupBackgroundCleanupBackground1Path;
        this.cleanupBackgroundCleanupBackground2BrushPressure = cleanupBackgroundCleanupBackground2BrushPressure;
        this.cleanupBackgroundCleanupBackground2BrushRadius = cleanupBackgroundCleanupBackground2BrushRadius;
        this.cleanupBackgroundCleanupBackground2Path = cleanupBackgroundCleanupBackground2Path;
        this.cleanupBackgroundCleanupBackground3BrushPressure = cleanupBackgroundCleanupBackground3BrushPressure;
        this.cleanupBackgroundCleanupBackground3BrushRadius = cleanupBackgroundCleanupBackground3BrushRadius;
        this.cleanupBackgroundCleanupBackground3Path = cleanupBackgroundCleanupBackground3Path;
        this.cleanupBackgroundCleanupBackground4BrushPressure = cleanupBackgroundCleanupBackground4BrushPressure;
        this.cleanupBackgroundCleanupBackground4BrushRadius = cleanupBackgroundCleanupBackground4BrushRadius;
        this.cleanupBackgroundCleanupBackground4Path = cleanupBackgroundCleanupBackground4Path;
        this.cleanupBackgroundCleanupBackground5BrushPressure = cleanupBackgroundCleanupBackground5BrushPressure;
        this.cleanupBackgroundCleanupBackground5BrushRadius = cleanupBackgroundCleanupBackground5BrushRadius;
        this.cleanupBackgroundCleanupBackground5Path = cleanupBackgroundCleanupBackground5Path;
        this.cleanupBackgroundCleanupBackground6BrushPressure = null;
        this.cleanupBackgroundCleanupBackground6BrushRadius = cleanupBackgroundCleanupBackground6BrushRadius;
        this.cleanupBackgroundCleanupBackground6Path = cleanupBackgroundCleanupBackground6Path;
        this.cleanupBackgroundCleanupBackground7BrushPressure = null;
        this.cleanupBackgroundCleanupBackground7BrushRadius = null;
        this.cleanupBackgroundCleanupBackground7Path = null;
        this.cleanupBackgroundCleanupBackground8BrushPressure = null;
        this.cleanupBackgroundCleanupBackground8BrushRadius = null;
        this.cleanupBackgroundCleanupBackground8Path = null;
        this.cleanupBackgroundCleanupBackground9BrushPressure = null;
        this.cleanupBackgroundCleanupBackground9BrushRadius = null;
        this.cleanupBackgroundCleanupBackground9Path = null;
        this.cleanupForegroundCleanupForeground10BrushPressure = cleanupForegroundCleanupForeground10BrushPressure;
        this.cleanupForegroundCleanupForeground10BrushRadius = cleanupForegroundCleanupForeground10BrushRadius;
        this.cleanupForegroundCleanupForeground10Path = cleanupForegroundCleanupForeground10Path;
        this.cleanupForegroundCleanupForeground1BrushPressure = cleanupForegroundCleanupForeground1BrushPressure;
        this.cleanupForegroundCleanupForeground1BrushRadius = cleanupForegroundCleanupForeground1BrushRadius;
        this.cleanupForegroundCleanupForeground1Path = cleanupForegroundCleanupForeground1Path;
        this.cleanupForegroundCleanupForeground2BrushPressure = cleanupForegroundCleanupForeground2BrushPressure;
        this.cleanupForegroundCleanupForeground2BrushRadius = cleanupForegroundCleanupForeground2BrushRadius;
        this.cleanupForegroundCleanupForeground2Path = cleanupForegroundCleanupForeground2Path;
        this.cleanupForegroundCleanupForeground3BrushPressure = cleanupForegroundCleanupForeground3BrushPressure;
        this.cleanupForegroundCleanupForeground3BrushRadius = cleanupForegroundCleanupForeground3BrushRadius;
        this.cleanupForegroundCleanupForeground3Path = cleanupForegroundCleanupForeground3Path;
        this.cleanupForegroundCleanupForeground4BrushPressure = cleanupForegroundCleanupForeground4BrushPressure;
        this.cleanupForegroundCleanupForeground4BrushRadius = cleanupForegroundCleanupForeground4BrushRadius;
        this.cleanupForegroundCleanupForeground4Path = cleanupForegroundCleanupForeground4Path;
        this.cleanupForegroundCleanupForeground5BrushPressure = cleanupForegroundCleanupForeground5BrushPressure;
        this.cleanupForegroundCleanupForeground5BrushRadius = cleanupForegroundCleanupForeground5BrushRadius;
        this.cleanupForegroundCleanupForeground5Path = cleanupForegroundCleanupForeground5Path;
        this.cleanupForegroundCleanupForeground6BrushPressure = cleanupForegroundCleanupForeground6BrushPressure;
        this.cleanupForegroundCleanupForeground6BrushRadius = cleanupForegroundCleanupForeground6BrushRadius;
        this.cleanupForegroundCleanupForeground6Path = cleanupForegroundCleanupForeground6Path;
        this.cleanupForegroundCleanupForeground7BrushPressure = cleanupForegroundCleanupForeground7BrushPressure;
        this.cleanupForegroundCleanupForeground7BrushRadius = cleanupForegroundCleanupForeground7BrushRadius;
        this.cleanupForegroundCleanupForeground7Path = cleanupForegroundCleanupForeground7Path;
        this.cleanupForegroundCleanupForeground8BrushPressure = cleanupForegroundCleanupForeground8BrushPressure;
        this.cleanupForegroundCleanupForeground8BrushRadius = cleanupForegroundCleanupForeground8BrushRadius;
        this.cleanupForegroundCleanupForeground8Path = cleanupForegroundCleanupForeground8Path;
        this.cleanupForegroundCleanupForeground9BrushPressure = cleanupForegroundCleanupForeground9BrushPressure;
        this.cleanupForegroundCleanupForeground9BrushRadius = cleanupForegroundCleanupForeground9BrushRadius;
        this.cleanupForegroundCleanupForeground9Path = cleanupForegroundCleanupForeground9Path;
        this.edgeFeather = null;
        this.edgeThin = null;
        this.edgeThreshold = null;
        this.foreground = foreground;
        this.invertExtraction = null;
        this.singleMaskHighlightRadius = null;
    }

    /**
     * Creates options for `CreateInnerOuterKeyOptions` with positional values.
     */
    public CreateInnerOuterKeyOptions(Long foreground, Long additionalForegroundForeground1, Long additionalForegroundForeground2, Long additionalForegroundForeground3, Long additionalForegroundForeground4, Long additionalForegroundForeground5, Long additionalForegroundForeground6, Long additionalForegroundForeground7, Long additionalForegroundForeground8, Long additionalForegroundForeground9, Long additionalForegroundForeground10, Long background, Long additionalBackgroundBackground1, Long additionalBackgroundBackground2, Long additionalBackgroundBackground3, Long additionalBackgroundBackground4, Long additionalBackgroundBackground5, Long additionalBackgroundBackground6, Long additionalBackgroundBackground7, Long additionalBackgroundBackground8, Long additionalBackgroundBackground9, Long additionalBackgroundBackground10, Long cleanupForegroundCleanupForeground1Path, Double cleanupForegroundCleanupForeground1BrushRadius, Double cleanupForegroundCleanupForeground1BrushPressure, Long cleanupForegroundCleanupForeground2Path, Double cleanupForegroundCleanupForeground2BrushRadius, Double cleanupForegroundCleanupForeground2BrushPressure, Long cleanupForegroundCleanupForeground3Path, Double cleanupForegroundCleanupForeground3BrushRadius, Double cleanupForegroundCleanupForeground3BrushPressure, Long cleanupForegroundCleanupForeground4Path, Double cleanupForegroundCleanupForeground4BrushRadius, Double cleanupForegroundCleanupForeground4BrushPressure, Long cleanupForegroundCleanupForeground5Path, Double cleanupForegroundCleanupForeground5BrushRadius, Double cleanupForegroundCleanupForeground5BrushPressure, Long cleanupForegroundCleanupForeground6Path, Double cleanupForegroundCleanupForeground6BrushRadius, Double cleanupForegroundCleanupForeground6BrushPressure, Long cleanupForegroundCleanupForeground7Path, Double cleanupForegroundCleanupForeground7BrushRadius, Double cleanupForegroundCleanupForeground7BrushPressure, Long cleanupForegroundCleanupForeground8Path, Double cleanupForegroundCleanupForeground8BrushRadius, Double cleanupForegroundCleanupForeground8BrushPressure, Long cleanupForegroundCleanupForeground9Path, Double cleanupForegroundCleanupForeground9BrushRadius, Double cleanupForegroundCleanupForeground9BrushPressure, Long cleanupForegroundCleanupForeground10Path, Double cleanupForegroundCleanupForeground10BrushRadius, Double cleanupForegroundCleanupForeground10BrushPressure, Long cleanupBackgroundCleanupBackground1Path, Double cleanupBackgroundCleanupBackground1BrushRadius, Double cleanupBackgroundCleanupBackground1BrushPressure, Long cleanupBackgroundCleanupBackground2Path, Double cleanupBackgroundCleanupBackground2BrushRadius, Double cleanupBackgroundCleanupBackground2BrushPressure, Long cleanupBackgroundCleanupBackground3Path, Double cleanupBackgroundCleanupBackground3BrushRadius, Double cleanupBackgroundCleanupBackground3BrushPressure, Long cleanupBackgroundCleanupBackground4Path, Double cleanupBackgroundCleanupBackground4BrushRadius, Double cleanupBackgroundCleanupBackground4BrushPressure, Long cleanupBackgroundCleanupBackground5Path, Double cleanupBackgroundCleanupBackground5BrushRadius, Double cleanupBackgroundCleanupBackground5BrushPressure, Long cleanupBackgroundCleanupBackground6Path, Double cleanupBackgroundCleanupBackground6BrushRadius, Double cleanupBackgroundCleanupBackground6BrushPressure) {
        this.additionalBackgroundBackground1 = additionalBackgroundBackground1;
        this.additionalBackgroundBackground10 = additionalBackgroundBackground10;
        this.additionalBackgroundBackground2 = additionalBackgroundBackground2;
        this.additionalBackgroundBackground3 = additionalBackgroundBackground3;
        this.additionalBackgroundBackground4 = additionalBackgroundBackground4;
        this.additionalBackgroundBackground5 = additionalBackgroundBackground5;
        this.additionalBackgroundBackground6 = additionalBackgroundBackground6;
        this.additionalBackgroundBackground7 = additionalBackgroundBackground7;
        this.additionalBackgroundBackground8 = additionalBackgroundBackground8;
        this.additionalBackgroundBackground9 = additionalBackgroundBackground9;
        this.additionalForegroundForeground1 = additionalForegroundForeground1;
        this.additionalForegroundForeground10 = additionalForegroundForeground10;
        this.additionalForegroundForeground2 = additionalForegroundForeground2;
        this.additionalForegroundForeground3 = additionalForegroundForeground3;
        this.additionalForegroundForeground4 = additionalForegroundForeground4;
        this.additionalForegroundForeground5 = additionalForegroundForeground5;
        this.additionalForegroundForeground6 = additionalForegroundForeground6;
        this.additionalForegroundForeground7 = additionalForegroundForeground7;
        this.additionalForegroundForeground8 = additionalForegroundForeground8;
        this.additionalForegroundForeground9 = additionalForegroundForeground9;
        this.background = background;
        this.blendWithOriginal = null;
        this.cleanupBackgroundCleanupBackground10BrushPressure = null;
        this.cleanupBackgroundCleanupBackground10BrushRadius = null;
        this.cleanupBackgroundCleanupBackground10Path = null;
        this.cleanupBackgroundCleanupBackground1BrushPressure = cleanupBackgroundCleanupBackground1BrushPressure;
        this.cleanupBackgroundCleanupBackground1BrushRadius = cleanupBackgroundCleanupBackground1BrushRadius;
        this.cleanupBackgroundCleanupBackground1Path = cleanupBackgroundCleanupBackground1Path;
        this.cleanupBackgroundCleanupBackground2BrushPressure = cleanupBackgroundCleanupBackground2BrushPressure;
        this.cleanupBackgroundCleanupBackground2BrushRadius = cleanupBackgroundCleanupBackground2BrushRadius;
        this.cleanupBackgroundCleanupBackground2Path = cleanupBackgroundCleanupBackground2Path;
        this.cleanupBackgroundCleanupBackground3BrushPressure = cleanupBackgroundCleanupBackground3BrushPressure;
        this.cleanupBackgroundCleanupBackground3BrushRadius = cleanupBackgroundCleanupBackground3BrushRadius;
        this.cleanupBackgroundCleanupBackground3Path = cleanupBackgroundCleanupBackground3Path;
        this.cleanupBackgroundCleanupBackground4BrushPressure = cleanupBackgroundCleanupBackground4BrushPressure;
        this.cleanupBackgroundCleanupBackground4BrushRadius = cleanupBackgroundCleanupBackground4BrushRadius;
        this.cleanupBackgroundCleanupBackground4Path = cleanupBackgroundCleanupBackground4Path;
        this.cleanupBackgroundCleanupBackground5BrushPressure = cleanupBackgroundCleanupBackground5BrushPressure;
        this.cleanupBackgroundCleanupBackground5BrushRadius = cleanupBackgroundCleanupBackground5BrushRadius;
        this.cleanupBackgroundCleanupBackground5Path = cleanupBackgroundCleanupBackground5Path;
        this.cleanupBackgroundCleanupBackground6BrushPressure = cleanupBackgroundCleanupBackground6BrushPressure;
        this.cleanupBackgroundCleanupBackground6BrushRadius = cleanupBackgroundCleanupBackground6BrushRadius;
        this.cleanupBackgroundCleanupBackground6Path = cleanupBackgroundCleanupBackground6Path;
        this.cleanupBackgroundCleanupBackground7BrushPressure = null;
        this.cleanupBackgroundCleanupBackground7BrushRadius = null;
        this.cleanupBackgroundCleanupBackground7Path = null;
        this.cleanupBackgroundCleanupBackground8BrushPressure = null;
        this.cleanupBackgroundCleanupBackground8BrushRadius = null;
        this.cleanupBackgroundCleanupBackground8Path = null;
        this.cleanupBackgroundCleanupBackground9BrushPressure = null;
        this.cleanupBackgroundCleanupBackground9BrushRadius = null;
        this.cleanupBackgroundCleanupBackground9Path = null;
        this.cleanupForegroundCleanupForeground10BrushPressure = cleanupForegroundCleanupForeground10BrushPressure;
        this.cleanupForegroundCleanupForeground10BrushRadius = cleanupForegroundCleanupForeground10BrushRadius;
        this.cleanupForegroundCleanupForeground10Path = cleanupForegroundCleanupForeground10Path;
        this.cleanupForegroundCleanupForeground1BrushPressure = cleanupForegroundCleanupForeground1BrushPressure;
        this.cleanupForegroundCleanupForeground1BrushRadius = cleanupForegroundCleanupForeground1BrushRadius;
        this.cleanupForegroundCleanupForeground1Path = cleanupForegroundCleanupForeground1Path;
        this.cleanupForegroundCleanupForeground2BrushPressure = cleanupForegroundCleanupForeground2BrushPressure;
        this.cleanupForegroundCleanupForeground2BrushRadius = cleanupForegroundCleanupForeground2BrushRadius;
        this.cleanupForegroundCleanupForeground2Path = cleanupForegroundCleanupForeground2Path;
        this.cleanupForegroundCleanupForeground3BrushPressure = cleanupForegroundCleanupForeground3BrushPressure;
        this.cleanupForegroundCleanupForeground3BrushRadius = cleanupForegroundCleanupForeground3BrushRadius;
        this.cleanupForegroundCleanupForeground3Path = cleanupForegroundCleanupForeground3Path;
        this.cleanupForegroundCleanupForeground4BrushPressure = cleanupForegroundCleanupForeground4BrushPressure;
        this.cleanupForegroundCleanupForeground4BrushRadius = cleanupForegroundCleanupForeground4BrushRadius;
        this.cleanupForegroundCleanupForeground4Path = cleanupForegroundCleanupForeground4Path;
        this.cleanupForegroundCleanupForeground5BrushPressure = cleanupForegroundCleanupForeground5BrushPressure;
        this.cleanupForegroundCleanupForeground5BrushRadius = cleanupForegroundCleanupForeground5BrushRadius;
        this.cleanupForegroundCleanupForeground5Path = cleanupForegroundCleanupForeground5Path;
        this.cleanupForegroundCleanupForeground6BrushPressure = cleanupForegroundCleanupForeground6BrushPressure;
        this.cleanupForegroundCleanupForeground6BrushRadius = cleanupForegroundCleanupForeground6BrushRadius;
        this.cleanupForegroundCleanupForeground6Path = cleanupForegroundCleanupForeground6Path;
        this.cleanupForegroundCleanupForeground7BrushPressure = cleanupForegroundCleanupForeground7BrushPressure;
        this.cleanupForegroundCleanupForeground7BrushRadius = cleanupForegroundCleanupForeground7BrushRadius;
        this.cleanupForegroundCleanupForeground7Path = cleanupForegroundCleanupForeground7Path;
        this.cleanupForegroundCleanupForeground8BrushPressure = cleanupForegroundCleanupForeground8BrushPressure;
        this.cleanupForegroundCleanupForeground8BrushRadius = cleanupForegroundCleanupForeground8BrushRadius;
        this.cleanupForegroundCleanupForeground8Path = cleanupForegroundCleanupForeground8Path;
        this.cleanupForegroundCleanupForeground9BrushPressure = cleanupForegroundCleanupForeground9BrushPressure;
        this.cleanupForegroundCleanupForeground9BrushRadius = cleanupForegroundCleanupForeground9BrushRadius;
        this.cleanupForegroundCleanupForeground9Path = cleanupForegroundCleanupForeground9Path;
        this.edgeFeather = null;
        this.edgeThin = null;
        this.edgeThreshold = null;
        this.foreground = foreground;
        this.invertExtraction = null;
        this.singleMaskHighlightRadius = null;
    }

    /**
     * Creates options for `CreateInnerOuterKeyOptions` with positional values.
     */
    public CreateInnerOuterKeyOptions(Long foreground, Long additionalForegroundForeground1, Long additionalForegroundForeground2, Long additionalForegroundForeground3, Long additionalForegroundForeground4, Long additionalForegroundForeground5, Long additionalForegroundForeground6, Long additionalForegroundForeground7, Long additionalForegroundForeground8, Long additionalForegroundForeground9, Long additionalForegroundForeground10, Long background, Long additionalBackgroundBackground1, Long additionalBackgroundBackground2, Long additionalBackgroundBackground3, Long additionalBackgroundBackground4, Long additionalBackgroundBackground5, Long additionalBackgroundBackground6, Long additionalBackgroundBackground7, Long additionalBackgroundBackground8, Long additionalBackgroundBackground9, Long additionalBackgroundBackground10, Long cleanupForegroundCleanupForeground1Path, Double cleanupForegroundCleanupForeground1BrushRadius, Double cleanupForegroundCleanupForeground1BrushPressure, Long cleanupForegroundCleanupForeground2Path, Double cleanupForegroundCleanupForeground2BrushRadius, Double cleanupForegroundCleanupForeground2BrushPressure, Long cleanupForegroundCleanupForeground3Path, Double cleanupForegroundCleanupForeground3BrushRadius, Double cleanupForegroundCleanupForeground3BrushPressure, Long cleanupForegroundCleanupForeground4Path, Double cleanupForegroundCleanupForeground4BrushRadius, Double cleanupForegroundCleanupForeground4BrushPressure, Long cleanupForegroundCleanupForeground5Path, Double cleanupForegroundCleanupForeground5BrushRadius, Double cleanupForegroundCleanupForeground5BrushPressure, Long cleanupForegroundCleanupForeground6Path, Double cleanupForegroundCleanupForeground6BrushRadius, Double cleanupForegroundCleanupForeground6BrushPressure, Long cleanupForegroundCleanupForeground7Path, Double cleanupForegroundCleanupForeground7BrushRadius, Double cleanupForegroundCleanupForeground7BrushPressure, Long cleanupForegroundCleanupForeground8Path, Double cleanupForegroundCleanupForeground8BrushRadius, Double cleanupForegroundCleanupForeground8BrushPressure, Long cleanupForegroundCleanupForeground9Path, Double cleanupForegroundCleanupForeground9BrushRadius, Double cleanupForegroundCleanupForeground9BrushPressure, Long cleanupForegroundCleanupForeground10Path, Double cleanupForegroundCleanupForeground10BrushRadius, Double cleanupForegroundCleanupForeground10BrushPressure, Long cleanupBackgroundCleanupBackground1Path, Double cleanupBackgroundCleanupBackground1BrushRadius, Double cleanupBackgroundCleanupBackground1BrushPressure, Long cleanupBackgroundCleanupBackground2Path, Double cleanupBackgroundCleanupBackground2BrushRadius, Double cleanupBackgroundCleanupBackground2BrushPressure, Long cleanupBackgroundCleanupBackground3Path, Double cleanupBackgroundCleanupBackground3BrushRadius, Double cleanupBackgroundCleanupBackground3BrushPressure, Long cleanupBackgroundCleanupBackground4Path, Double cleanupBackgroundCleanupBackground4BrushRadius, Double cleanupBackgroundCleanupBackground4BrushPressure, Long cleanupBackgroundCleanupBackground5Path, Double cleanupBackgroundCleanupBackground5BrushRadius, Double cleanupBackgroundCleanupBackground5BrushPressure, Long cleanupBackgroundCleanupBackground6Path, Double cleanupBackgroundCleanupBackground6BrushRadius, Double cleanupBackgroundCleanupBackground6BrushPressure, Long cleanupBackgroundCleanupBackground7Path) {
        this.additionalBackgroundBackground1 = additionalBackgroundBackground1;
        this.additionalBackgroundBackground10 = additionalBackgroundBackground10;
        this.additionalBackgroundBackground2 = additionalBackgroundBackground2;
        this.additionalBackgroundBackground3 = additionalBackgroundBackground3;
        this.additionalBackgroundBackground4 = additionalBackgroundBackground4;
        this.additionalBackgroundBackground5 = additionalBackgroundBackground5;
        this.additionalBackgroundBackground6 = additionalBackgroundBackground6;
        this.additionalBackgroundBackground7 = additionalBackgroundBackground7;
        this.additionalBackgroundBackground8 = additionalBackgroundBackground8;
        this.additionalBackgroundBackground9 = additionalBackgroundBackground9;
        this.additionalForegroundForeground1 = additionalForegroundForeground1;
        this.additionalForegroundForeground10 = additionalForegroundForeground10;
        this.additionalForegroundForeground2 = additionalForegroundForeground2;
        this.additionalForegroundForeground3 = additionalForegroundForeground3;
        this.additionalForegroundForeground4 = additionalForegroundForeground4;
        this.additionalForegroundForeground5 = additionalForegroundForeground5;
        this.additionalForegroundForeground6 = additionalForegroundForeground6;
        this.additionalForegroundForeground7 = additionalForegroundForeground7;
        this.additionalForegroundForeground8 = additionalForegroundForeground8;
        this.additionalForegroundForeground9 = additionalForegroundForeground9;
        this.background = background;
        this.blendWithOriginal = null;
        this.cleanupBackgroundCleanupBackground10BrushPressure = null;
        this.cleanupBackgroundCleanupBackground10BrushRadius = null;
        this.cleanupBackgroundCleanupBackground10Path = null;
        this.cleanupBackgroundCleanupBackground1BrushPressure = cleanupBackgroundCleanupBackground1BrushPressure;
        this.cleanupBackgroundCleanupBackground1BrushRadius = cleanupBackgroundCleanupBackground1BrushRadius;
        this.cleanupBackgroundCleanupBackground1Path = cleanupBackgroundCleanupBackground1Path;
        this.cleanupBackgroundCleanupBackground2BrushPressure = cleanupBackgroundCleanupBackground2BrushPressure;
        this.cleanupBackgroundCleanupBackground2BrushRadius = cleanupBackgroundCleanupBackground2BrushRadius;
        this.cleanupBackgroundCleanupBackground2Path = cleanupBackgroundCleanupBackground2Path;
        this.cleanupBackgroundCleanupBackground3BrushPressure = cleanupBackgroundCleanupBackground3BrushPressure;
        this.cleanupBackgroundCleanupBackground3BrushRadius = cleanupBackgroundCleanupBackground3BrushRadius;
        this.cleanupBackgroundCleanupBackground3Path = cleanupBackgroundCleanupBackground3Path;
        this.cleanupBackgroundCleanupBackground4BrushPressure = cleanupBackgroundCleanupBackground4BrushPressure;
        this.cleanupBackgroundCleanupBackground4BrushRadius = cleanupBackgroundCleanupBackground4BrushRadius;
        this.cleanupBackgroundCleanupBackground4Path = cleanupBackgroundCleanupBackground4Path;
        this.cleanupBackgroundCleanupBackground5BrushPressure = cleanupBackgroundCleanupBackground5BrushPressure;
        this.cleanupBackgroundCleanupBackground5BrushRadius = cleanupBackgroundCleanupBackground5BrushRadius;
        this.cleanupBackgroundCleanupBackground5Path = cleanupBackgroundCleanupBackground5Path;
        this.cleanupBackgroundCleanupBackground6BrushPressure = cleanupBackgroundCleanupBackground6BrushPressure;
        this.cleanupBackgroundCleanupBackground6BrushRadius = cleanupBackgroundCleanupBackground6BrushRadius;
        this.cleanupBackgroundCleanupBackground6Path = cleanupBackgroundCleanupBackground6Path;
        this.cleanupBackgroundCleanupBackground7BrushPressure = null;
        this.cleanupBackgroundCleanupBackground7BrushRadius = null;
        this.cleanupBackgroundCleanupBackground7Path = cleanupBackgroundCleanupBackground7Path;
        this.cleanupBackgroundCleanupBackground8BrushPressure = null;
        this.cleanupBackgroundCleanupBackground8BrushRadius = null;
        this.cleanupBackgroundCleanupBackground8Path = null;
        this.cleanupBackgroundCleanupBackground9BrushPressure = null;
        this.cleanupBackgroundCleanupBackground9BrushRadius = null;
        this.cleanupBackgroundCleanupBackground9Path = null;
        this.cleanupForegroundCleanupForeground10BrushPressure = cleanupForegroundCleanupForeground10BrushPressure;
        this.cleanupForegroundCleanupForeground10BrushRadius = cleanupForegroundCleanupForeground10BrushRadius;
        this.cleanupForegroundCleanupForeground10Path = cleanupForegroundCleanupForeground10Path;
        this.cleanupForegroundCleanupForeground1BrushPressure = cleanupForegroundCleanupForeground1BrushPressure;
        this.cleanupForegroundCleanupForeground1BrushRadius = cleanupForegroundCleanupForeground1BrushRadius;
        this.cleanupForegroundCleanupForeground1Path = cleanupForegroundCleanupForeground1Path;
        this.cleanupForegroundCleanupForeground2BrushPressure = cleanupForegroundCleanupForeground2BrushPressure;
        this.cleanupForegroundCleanupForeground2BrushRadius = cleanupForegroundCleanupForeground2BrushRadius;
        this.cleanupForegroundCleanupForeground2Path = cleanupForegroundCleanupForeground2Path;
        this.cleanupForegroundCleanupForeground3BrushPressure = cleanupForegroundCleanupForeground3BrushPressure;
        this.cleanupForegroundCleanupForeground3BrushRadius = cleanupForegroundCleanupForeground3BrushRadius;
        this.cleanupForegroundCleanupForeground3Path = cleanupForegroundCleanupForeground3Path;
        this.cleanupForegroundCleanupForeground4BrushPressure = cleanupForegroundCleanupForeground4BrushPressure;
        this.cleanupForegroundCleanupForeground4BrushRadius = cleanupForegroundCleanupForeground4BrushRadius;
        this.cleanupForegroundCleanupForeground4Path = cleanupForegroundCleanupForeground4Path;
        this.cleanupForegroundCleanupForeground5BrushPressure = cleanupForegroundCleanupForeground5BrushPressure;
        this.cleanupForegroundCleanupForeground5BrushRadius = cleanupForegroundCleanupForeground5BrushRadius;
        this.cleanupForegroundCleanupForeground5Path = cleanupForegroundCleanupForeground5Path;
        this.cleanupForegroundCleanupForeground6BrushPressure = cleanupForegroundCleanupForeground6BrushPressure;
        this.cleanupForegroundCleanupForeground6BrushRadius = cleanupForegroundCleanupForeground6BrushRadius;
        this.cleanupForegroundCleanupForeground6Path = cleanupForegroundCleanupForeground6Path;
        this.cleanupForegroundCleanupForeground7BrushPressure = cleanupForegroundCleanupForeground7BrushPressure;
        this.cleanupForegroundCleanupForeground7BrushRadius = cleanupForegroundCleanupForeground7BrushRadius;
        this.cleanupForegroundCleanupForeground7Path = cleanupForegroundCleanupForeground7Path;
        this.cleanupForegroundCleanupForeground8BrushPressure = cleanupForegroundCleanupForeground8BrushPressure;
        this.cleanupForegroundCleanupForeground8BrushRadius = cleanupForegroundCleanupForeground8BrushRadius;
        this.cleanupForegroundCleanupForeground8Path = cleanupForegroundCleanupForeground8Path;
        this.cleanupForegroundCleanupForeground9BrushPressure = cleanupForegroundCleanupForeground9BrushPressure;
        this.cleanupForegroundCleanupForeground9BrushRadius = cleanupForegroundCleanupForeground9BrushRadius;
        this.cleanupForegroundCleanupForeground9Path = cleanupForegroundCleanupForeground9Path;
        this.edgeFeather = null;
        this.edgeThin = null;
        this.edgeThreshold = null;
        this.foreground = foreground;
        this.invertExtraction = null;
        this.singleMaskHighlightRadius = null;
    }

    /**
     * Creates options for `CreateInnerOuterKeyOptions` with positional values.
     */
    public CreateInnerOuterKeyOptions(Long foreground, Long additionalForegroundForeground1, Long additionalForegroundForeground2, Long additionalForegroundForeground3, Long additionalForegroundForeground4, Long additionalForegroundForeground5, Long additionalForegroundForeground6, Long additionalForegroundForeground7, Long additionalForegroundForeground8, Long additionalForegroundForeground9, Long additionalForegroundForeground10, Long background, Long additionalBackgroundBackground1, Long additionalBackgroundBackground2, Long additionalBackgroundBackground3, Long additionalBackgroundBackground4, Long additionalBackgroundBackground5, Long additionalBackgroundBackground6, Long additionalBackgroundBackground7, Long additionalBackgroundBackground8, Long additionalBackgroundBackground9, Long additionalBackgroundBackground10, Long cleanupForegroundCleanupForeground1Path, Double cleanupForegroundCleanupForeground1BrushRadius, Double cleanupForegroundCleanupForeground1BrushPressure, Long cleanupForegroundCleanupForeground2Path, Double cleanupForegroundCleanupForeground2BrushRadius, Double cleanupForegroundCleanupForeground2BrushPressure, Long cleanupForegroundCleanupForeground3Path, Double cleanupForegroundCleanupForeground3BrushRadius, Double cleanupForegroundCleanupForeground3BrushPressure, Long cleanupForegroundCleanupForeground4Path, Double cleanupForegroundCleanupForeground4BrushRadius, Double cleanupForegroundCleanupForeground4BrushPressure, Long cleanupForegroundCleanupForeground5Path, Double cleanupForegroundCleanupForeground5BrushRadius, Double cleanupForegroundCleanupForeground5BrushPressure, Long cleanupForegroundCleanupForeground6Path, Double cleanupForegroundCleanupForeground6BrushRadius, Double cleanupForegroundCleanupForeground6BrushPressure, Long cleanupForegroundCleanupForeground7Path, Double cleanupForegroundCleanupForeground7BrushRadius, Double cleanupForegroundCleanupForeground7BrushPressure, Long cleanupForegroundCleanupForeground8Path, Double cleanupForegroundCleanupForeground8BrushRadius, Double cleanupForegroundCleanupForeground8BrushPressure, Long cleanupForegroundCleanupForeground9Path, Double cleanupForegroundCleanupForeground9BrushRadius, Double cleanupForegroundCleanupForeground9BrushPressure, Long cleanupForegroundCleanupForeground10Path, Double cleanupForegroundCleanupForeground10BrushRadius, Double cleanupForegroundCleanupForeground10BrushPressure, Long cleanupBackgroundCleanupBackground1Path, Double cleanupBackgroundCleanupBackground1BrushRadius, Double cleanupBackgroundCleanupBackground1BrushPressure, Long cleanupBackgroundCleanupBackground2Path, Double cleanupBackgroundCleanupBackground2BrushRadius, Double cleanupBackgroundCleanupBackground2BrushPressure, Long cleanupBackgroundCleanupBackground3Path, Double cleanupBackgroundCleanupBackground3BrushRadius, Double cleanupBackgroundCleanupBackground3BrushPressure, Long cleanupBackgroundCleanupBackground4Path, Double cleanupBackgroundCleanupBackground4BrushRadius, Double cleanupBackgroundCleanupBackground4BrushPressure, Long cleanupBackgroundCleanupBackground5Path, Double cleanupBackgroundCleanupBackground5BrushRadius, Double cleanupBackgroundCleanupBackground5BrushPressure, Long cleanupBackgroundCleanupBackground6Path, Double cleanupBackgroundCleanupBackground6BrushRadius, Double cleanupBackgroundCleanupBackground6BrushPressure, Long cleanupBackgroundCleanupBackground7Path, Double cleanupBackgroundCleanupBackground7BrushRadius) {
        this.additionalBackgroundBackground1 = additionalBackgroundBackground1;
        this.additionalBackgroundBackground10 = additionalBackgroundBackground10;
        this.additionalBackgroundBackground2 = additionalBackgroundBackground2;
        this.additionalBackgroundBackground3 = additionalBackgroundBackground3;
        this.additionalBackgroundBackground4 = additionalBackgroundBackground4;
        this.additionalBackgroundBackground5 = additionalBackgroundBackground5;
        this.additionalBackgroundBackground6 = additionalBackgroundBackground6;
        this.additionalBackgroundBackground7 = additionalBackgroundBackground7;
        this.additionalBackgroundBackground8 = additionalBackgroundBackground8;
        this.additionalBackgroundBackground9 = additionalBackgroundBackground9;
        this.additionalForegroundForeground1 = additionalForegroundForeground1;
        this.additionalForegroundForeground10 = additionalForegroundForeground10;
        this.additionalForegroundForeground2 = additionalForegroundForeground2;
        this.additionalForegroundForeground3 = additionalForegroundForeground3;
        this.additionalForegroundForeground4 = additionalForegroundForeground4;
        this.additionalForegroundForeground5 = additionalForegroundForeground5;
        this.additionalForegroundForeground6 = additionalForegroundForeground6;
        this.additionalForegroundForeground7 = additionalForegroundForeground7;
        this.additionalForegroundForeground8 = additionalForegroundForeground8;
        this.additionalForegroundForeground9 = additionalForegroundForeground9;
        this.background = background;
        this.blendWithOriginal = null;
        this.cleanupBackgroundCleanupBackground10BrushPressure = null;
        this.cleanupBackgroundCleanupBackground10BrushRadius = null;
        this.cleanupBackgroundCleanupBackground10Path = null;
        this.cleanupBackgroundCleanupBackground1BrushPressure = cleanupBackgroundCleanupBackground1BrushPressure;
        this.cleanupBackgroundCleanupBackground1BrushRadius = cleanupBackgroundCleanupBackground1BrushRadius;
        this.cleanupBackgroundCleanupBackground1Path = cleanupBackgroundCleanupBackground1Path;
        this.cleanupBackgroundCleanupBackground2BrushPressure = cleanupBackgroundCleanupBackground2BrushPressure;
        this.cleanupBackgroundCleanupBackground2BrushRadius = cleanupBackgroundCleanupBackground2BrushRadius;
        this.cleanupBackgroundCleanupBackground2Path = cleanupBackgroundCleanupBackground2Path;
        this.cleanupBackgroundCleanupBackground3BrushPressure = cleanupBackgroundCleanupBackground3BrushPressure;
        this.cleanupBackgroundCleanupBackground3BrushRadius = cleanupBackgroundCleanupBackground3BrushRadius;
        this.cleanupBackgroundCleanupBackground3Path = cleanupBackgroundCleanupBackground3Path;
        this.cleanupBackgroundCleanupBackground4BrushPressure = cleanupBackgroundCleanupBackground4BrushPressure;
        this.cleanupBackgroundCleanupBackground4BrushRadius = cleanupBackgroundCleanupBackground4BrushRadius;
        this.cleanupBackgroundCleanupBackground4Path = cleanupBackgroundCleanupBackground4Path;
        this.cleanupBackgroundCleanupBackground5BrushPressure = cleanupBackgroundCleanupBackground5BrushPressure;
        this.cleanupBackgroundCleanupBackground5BrushRadius = cleanupBackgroundCleanupBackground5BrushRadius;
        this.cleanupBackgroundCleanupBackground5Path = cleanupBackgroundCleanupBackground5Path;
        this.cleanupBackgroundCleanupBackground6BrushPressure = cleanupBackgroundCleanupBackground6BrushPressure;
        this.cleanupBackgroundCleanupBackground6BrushRadius = cleanupBackgroundCleanupBackground6BrushRadius;
        this.cleanupBackgroundCleanupBackground6Path = cleanupBackgroundCleanupBackground6Path;
        this.cleanupBackgroundCleanupBackground7BrushPressure = null;
        this.cleanupBackgroundCleanupBackground7BrushRadius = cleanupBackgroundCleanupBackground7BrushRadius;
        this.cleanupBackgroundCleanupBackground7Path = cleanupBackgroundCleanupBackground7Path;
        this.cleanupBackgroundCleanupBackground8BrushPressure = null;
        this.cleanupBackgroundCleanupBackground8BrushRadius = null;
        this.cleanupBackgroundCleanupBackground8Path = null;
        this.cleanupBackgroundCleanupBackground9BrushPressure = null;
        this.cleanupBackgroundCleanupBackground9BrushRadius = null;
        this.cleanupBackgroundCleanupBackground9Path = null;
        this.cleanupForegroundCleanupForeground10BrushPressure = cleanupForegroundCleanupForeground10BrushPressure;
        this.cleanupForegroundCleanupForeground10BrushRadius = cleanupForegroundCleanupForeground10BrushRadius;
        this.cleanupForegroundCleanupForeground10Path = cleanupForegroundCleanupForeground10Path;
        this.cleanupForegroundCleanupForeground1BrushPressure = cleanupForegroundCleanupForeground1BrushPressure;
        this.cleanupForegroundCleanupForeground1BrushRadius = cleanupForegroundCleanupForeground1BrushRadius;
        this.cleanupForegroundCleanupForeground1Path = cleanupForegroundCleanupForeground1Path;
        this.cleanupForegroundCleanupForeground2BrushPressure = cleanupForegroundCleanupForeground2BrushPressure;
        this.cleanupForegroundCleanupForeground2BrushRadius = cleanupForegroundCleanupForeground2BrushRadius;
        this.cleanupForegroundCleanupForeground2Path = cleanupForegroundCleanupForeground2Path;
        this.cleanupForegroundCleanupForeground3BrushPressure = cleanupForegroundCleanupForeground3BrushPressure;
        this.cleanupForegroundCleanupForeground3BrushRadius = cleanupForegroundCleanupForeground3BrushRadius;
        this.cleanupForegroundCleanupForeground3Path = cleanupForegroundCleanupForeground3Path;
        this.cleanupForegroundCleanupForeground4BrushPressure = cleanupForegroundCleanupForeground4BrushPressure;
        this.cleanupForegroundCleanupForeground4BrushRadius = cleanupForegroundCleanupForeground4BrushRadius;
        this.cleanupForegroundCleanupForeground4Path = cleanupForegroundCleanupForeground4Path;
        this.cleanupForegroundCleanupForeground5BrushPressure = cleanupForegroundCleanupForeground5BrushPressure;
        this.cleanupForegroundCleanupForeground5BrushRadius = cleanupForegroundCleanupForeground5BrushRadius;
        this.cleanupForegroundCleanupForeground5Path = cleanupForegroundCleanupForeground5Path;
        this.cleanupForegroundCleanupForeground6BrushPressure = cleanupForegroundCleanupForeground6BrushPressure;
        this.cleanupForegroundCleanupForeground6BrushRadius = cleanupForegroundCleanupForeground6BrushRadius;
        this.cleanupForegroundCleanupForeground6Path = cleanupForegroundCleanupForeground6Path;
        this.cleanupForegroundCleanupForeground7BrushPressure = cleanupForegroundCleanupForeground7BrushPressure;
        this.cleanupForegroundCleanupForeground7BrushRadius = cleanupForegroundCleanupForeground7BrushRadius;
        this.cleanupForegroundCleanupForeground7Path = cleanupForegroundCleanupForeground7Path;
        this.cleanupForegroundCleanupForeground8BrushPressure = cleanupForegroundCleanupForeground8BrushPressure;
        this.cleanupForegroundCleanupForeground8BrushRadius = cleanupForegroundCleanupForeground8BrushRadius;
        this.cleanupForegroundCleanupForeground8Path = cleanupForegroundCleanupForeground8Path;
        this.cleanupForegroundCleanupForeground9BrushPressure = cleanupForegroundCleanupForeground9BrushPressure;
        this.cleanupForegroundCleanupForeground9BrushRadius = cleanupForegroundCleanupForeground9BrushRadius;
        this.cleanupForegroundCleanupForeground9Path = cleanupForegroundCleanupForeground9Path;
        this.edgeFeather = null;
        this.edgeThin = null;
        this.edgeThreshold = null;
        this.foreground = foreground;
        this.invertExtraction = null;
        this.singleMaskHighlightRadius = null;
    }

    /**
     * Creates options for `CreateInnerOuterKeyOptions` with positional values.
     */
    public CreateInnerOuterKeyOptions(Long foreground, Long additionalForegroundForeground1, Long additionalForegroundForeground2, Long additionalForegroundForeground3, Long additionalForegroundForeground4, Long additionalForegroundForeground5, Long additionalForegroundForeground6, Long additionalForegroundForeground7, Long additionalForegroundForeground8, Long additionalForegroundForeground9, Long additionalForegroundForeground10, Long background, Long additionalBackgroundBackground1, Long additionalBackgroundBackground2, Long additionalBackgroundBackground3, Long additionalBackgroundBackground4, Long additionalBackgroundBackground5, Long additionalBackgroundBackground6, Long additionalBackgroundBackground7, Long additionalBackgroundBackground8, Long additionalBackgroundBackground9, Long additionalBackgroundBackground10, Long cleanupForegroundCleanupForeground1Path, Double cleanupForegroundCleanupForeground1BrushRadius, Double cleanupForegroundCleanupForeground1BrushPressure, Long cleanupForegroundCleanupForeground2Path, Double cleanupForegroundCleanupForeground2BrushRadius, Double cleanupForegroundCleanupForeground2BrushPressure, Long cleanupForegroundCleanupForeground3Path, Double cleanupForegroundCleanupForeground3BrushRadius, Double cleanupForegroundCleanupForeground3BrushPressure, Long cleanupForegroundCleanupForeground4Path, Double cleanupForegroundCleanupForeground4BrushRadius, Double cleanupForegroundCleanupForeground4BrushPressure, Long cleanupForegroundCleanupForeground5Path, Double cleanupForegroundCleanupForeground5BrushRadius, Double cleanupForegroundCleanupForeground5BrushPressure, Long cleanupForegroundCleanupForeground6Path, Double cleanupForegroundCleanupForeground6BrushRadius, Double cleanupForegroundCleanupForeground6BrushPressure, Long cleanupForegroundCleanupForeground7Path, Double cleanupForegroundCleanupForeground7BrushRadius, Double cleanupForegroundCleanupForeground7BrushPressure, Long cleanupForegroundCleanupForeground8Path, Double cleanupForegroundCleanupForeground8BrushRadius, Double cleanupForegroundCleanupForeground8BrushPressure, Long cleanupForegroundCleanupForeground9Path, Double cleanupForegroundCleanupForeground9BrushRadius, Double cleanupForegroundCleanupForeground9BrushPressure, Long cleanupForegroundCleanupForeground10Path, Double cleanupForegroundCleanupForeground10BrushRadius, Double cleanupForegroundCleanupForeground10BrushPressure, Long cleanupBackgroundCleanupBackground1Path, Double cleanupBackgroundCleanupBackground1BrushRadius, Double cleanupBackgroundCleanupBackground1BrushPressure, Long cleanupBackgroundCleanupBackground2Path, Double cleanupBackgroundCleanupBackground2BrushRadius, Double cleanupBackgroundCleanupBackground2BrushPressure, Long cleanupBackgroundCleanupBackground3Path, Double cleanupBackgroundCleanupBackground3BrushRadius, Double cleanupBackgroundCleanupBackground3BrushPressure, Long cleanupBackgroundCleanupBackground4Path, Double cleanupBackgroundCleanupBackground4BrushRadius, Double cleanupBackgroundCleanupBackground4BrushPressure, Long cleanupBackgroundCleanupBackground5Path, Double cleanupBackgroundCleanupBackground5BrushRadius, Double cleanupBackgroundCleanupBackground5BrushPressure, Long cleanupBackgroundCleanupBackground6Path, Double cleanupBackgroundCleanupBackground6BrushRadius, Double cleanupBackgroundCleanupBackground6BrushPressure, Long cleanupBackgroundCleanupBackground7Path, Double cleanupBackgroundCleanupBackground7BrushRadius, Double cleanupBackgroundCleanupBackground7BrushPressure) {
        this.additionalBackgroundBackground1 = additionalBackgroundBackground1;
        this.additionalBackgroundBackground10 = additionalBackgroundBackground10;
        this.additionalBackgroundBackground2 = additionalBackgroundBackground2;
        this.additionalBackgroundBackground3 = additionalBackgroundBackground3;
        this.additionalBackgroundBackground4 = additionalBackgroundBackground4;
        this.additionalBackgroundBackground5 = additionalBackgroundBackground5;
        this.additionalBackgroundBackground6 = additionalBackgroundBackground6;
        this.additionalBackgroundBackground7 = additionalBackgroundBackground7;
        this.additionalBackgroundBackground8 = additionalBackgroundBackground8;
        this.additionalBackgroundBackground9 = additionalBackgroundBackground9;
        this.additionalForegroundForeground1 = additionalForegroundForeground1;
        this.additionalForegroundForeground10 = additionalForegroundForeground10;
        this.additionalForegroundForeground2 = additionalForegroundForeground2;
        this.additionalForegroundForeground3 = additionalForegroundForeground3;
        this.additionalForegroundForeground4 = additionalForegroundForeground4;
        this.additionalForegroundForeground5 = additionalForegroundForeground5;
        this.additionalForegroundForeground6 = additionalForegroundForeground6;
        this.additionalForegroundForeground7 = additionalForegroundForeground7;
        this.additionalForegroundForeground8 = additionalForegroundForeground8;
        this.additionalForegroundForeground9 = additionalForegroundForeground9;
        this.background = background;
        this.blendWithOriginal = null;
        this.cleanupBackgroundCleanupBackground10BrushPressure = null;
        this.cleanupBackgroundCleanupBackground10BrushRadius = null;
        this.cleanupBackgroundCleanupBackground10Path = null;
        this.cleanupBackgroundCleanupBackground1BrushPressure = cleanupBackgroundCleanupBackground1BrushPressure;
        this.cleanupBackgroundCleanupBackground1BrushRadius = cleanupBackgroundCleanupBackground1BrushRadius;
        this.cleanupBackgroundCleanupBackground1Path = cleanupBackgroundCleanupBackground1Path;
        this.cleanupBackgroundCleanupBackground2BrushPressure = cleanupBackgroundCleanupBackground2BrushPressure;
        this.cleanupBackgroundCleanupBackground2BrushRadius = cleanupBackgroundCleanupBackground2BrushRadius;
        this.cleanupBackgroundCleanupBackground2Path = cleanupBackgroundCleanupBackground2Path;
        this.cleanupBackgroundCleanupBackground3BrushPressure = cleanupBackgroundCleanupBackground3BrushPressure;
        this.cleanupBackgroundCleanupBackground3BrushRadius = cleanupBackgroundCleanupBackground3BrushRadius;
        this.cleanupBackgroundCleanupBackground3Path = cleanupBackgroundCleanupBackground3Path;
        this.cleanupBackgroundCleanupBackground4BrushPressure = cleanupBackgroundCleanupBackground4BrushPressure;
        this.cleanupBackgroundCleanupBackground4BrushRadius = cleanupBackgroundCleanupBackground4BrushRadius;
        this.cleanupBackgroundCleanupBackground4Path = cleanupBackgroundCleanupBackground4Path;
        this.cleanupBackgroundCleanupBackground5BrushPressure = cleanupBackgroundCleanupBackground5BrushPressure;
        this.cleanupBackgroundCleanupBackground5BrushRadius = cleanupBackgroundCleanupBackground5BrushRadius;
        this.cleanupBackgroundCleanupBackground5Path = cleanupBackgroundCleanupBackground5Path;
        this.cleanupBackgroundCleanupBackground6BrushPressure = cleanupBackgroundCleanupBackground6BrushPressure;
        this.cleanupBackgroundCleanupBackground6BrushRadius = cleanupBackgroundCleanupBackground6BrushRadius;
        this.cleanupBackgroundCleanupBackground6Path = cleanupBackgroundCleanupBackground6Path;
        this.cleanupBackgroundCleanupBackground7BrushPressure = cleanupBackgroundCleanupBackground7BrushPressure;
        this.cleanupBackgroundCleanupBackground7BrushRadius = cleanupBackgroundCleanupBackground7BrushRadius;
        this.cleanupBackgroundCleanupBackground7Path = cleanupBackgroundCleanupBackground7Path;
        this.cleanupBackgroundCleanupBackground8BrushPressure = null;
        this.cleanupBackgroundCleanupBackground8BrushRadius = null;
        this.cleanupBackgroundCleanupBackground8Path = null;
        this.cleanupBackgroundCleanupBackground9BrushPressure = null;
        this.cleanupBackgroundCleanupBackground9BrushRadius = null;
        this.cleanupBackgroundCleanupBackground9Path = null;
        this.cleanupForegroundCleanupForeground10BrushPressure = cleanupForegroundCleanupForeground10BrushPressure;
        this.cleanupForegroundCleanupForeground10BrushRadius = cleanupForegroundCleanupForeground10BrushRadius;
        this.cleanupForegroundCleanupForeground10Path = cleanupForegroundCleanupForeground10Path;
        this.cleanupForegroundCleanupForeground1BrushPressure = cleanupForegroundCleanupForeground1BrushPressure;
        this.cleanupForegroundCleanupForeground1BrushRadius = cleanupForegroundCleanupForeground1BrushRadius;
        this.cleanupForegroundCleanupForeground1Path = cleanupForegroundCleanupForeground1Path;
        this.cleanupForegroundCleanupForeground2BrushPressure = cleanupForegroundCleanupForeground2BrushPressure;
        this.cleanupForegroundCleanupForeground2BrushRadius = cleanupForegroundCleanupForeground2BrushRadius;
        this.cleanupForegroundCleanupForeground2Path = cleanupForegroundCleanupForeground2Path;
        this.cleanupForegroundCleanupForeground3BrushPressure = cleanupForegroundCleanupForeground3BrushPressure;
        this.cleanupForegroundCleanupForeground3BrushRadius = cleanupForegroundCleanupForeground3BrushRadius;
        this.cleanupForegroundCleanupForeground3Path = cleanupForegroundCleanupForeground3Path;
        this.cleanupForegroundCleanupForeground4BrushPressure = cleanupForegroundCleanupForeground4BrushPressure;
        this.cleanupForegroundCleanupForeground4BrushRadius = cleanupForegroundCleanupForeground4BrushRadius;
        this.cleanupForegroundCleanupForeground4Path = cleanupForegroundCleanupForeground4Path;
        this.cleanupForegroundCleanupForeground5BrushPressure = cleanupForegroundCleanupForeground5BrushPressure;
        this.cleanupForegroundCleanupForeground5BrushRadius = cleanupForegroundCleanupForeground5BrushRadius;
        this.cleanupForegroundCleanupForeground5Path = cleanupForegroundCleanupForeground5Path;
        this.cleanupForegroundCleanupForeground6BrushPressure = cleanupForegroundCleanupForeground6BrushPressure;
        this.cleanupForegroundCleanupForeground6BrushRadius = cleanupForegroundCleanupForeground6BrushRadius;
        this.cleanupForegroundCleanupForeground6Path = cleanupForegroundCleanupForeground6Path;
        this.cleanupForegroundCleanupForeground7BrushPressure = cleanupForegroundCleanupForeground7BrushPressure;
        this.cleanupForegroundCleanupForeground7BrushRadius = cleanupForegroundCleanupForeground7BrushRadius;
        this.cleanupForegroundCleanupForeground7Path = cleanupForegroundCleanupForeground7Path;
        this.cleanupForegroundCleanupForeground8BrushPressure = cleanupForegroundCleanupForeground8BrushPressure;
        this.cleanupForegroundCleanupForeground8BrushRadius = cleanupForegroundCleanupForeground8BrushRadius;
        this.cleanupForegroundCleanupForeground8Path = cleanupForegroundCleanupForeground8Path;
        this.cleanupForegroundCleanupForeground9BrushPressure = cleanupForegroundCleanupForeground9BrushPressure;
        this.cleanupForegroundCleanupForeground9BrushRadius = cleanupForegroundCleanupForeground9BrushRadius;
        this.cleanupForegroundCleanupForeground9Path = cleanupForegroundCleanupForeground9Path;
        this.edgeFeather = null;
        this.edgeThin = null;
        this.edgeThreshold = null;
        this.foreground = foreground;
        this.invertExtraction = null;
        this.singleMaskHighlightRadius = null;
    }

    /**
     * Creates options for `CreateInnerOuterKeyOptions` with positional values.
     */
    public CreateInnerOuterKeyOptions(Long foreground, Long additionalForegroundForeground1, Long additionalForegroundForeground2, Long additionalForegroundForeground3, Long additionalForegroundForeground4, Long additionalForegroundForeground5, Long additionalForegroundForeground6, Long additionalForegroundForeground7, Long additionalForegroundForeground8, Long additionalForegroundForeground9, Long additionalForegroundForeground10, Long background, Long additionalBackgroundBackground1, Long additionalBackgroundBackground2, Long additionalBackgroundBackground3, Long additionalBackgroundBackground4, Long additionalBackgroundBackground5, Long additionalBackgroundBackground6, Long additionalBackgroundBackground7, Long additionalBackgroundBackground8, Long additionalBackgroundBackground9, Long additionalBackgroundBackground10, Long cleanupForegroundCleanupForeground1Path, Double cleanupForegroundCleanupForeground1BrushRadius, Double cleanupForegroundCleanupForeground1BrushPressure, Long cleanupForegroundCleanupForeground2Path, Double cleanupForegroundCleanupForeground2BrushRadius, Double cleanupForegroundCleanupForeground2BrushPressure, Long cleanupForegroundCleanupForeground3Path, Double cleanupForegroundCleanupForeground3BrushRadius, Double cleanupForegroundCleanupForeground3BrushPressure, Long cleanupForegroundCleanupForeground4Path, Double cleanupForegroundCleanupForeground4BrushRadius, Double cleanupForegroundCleanupForeground4BrushPressure, Long cleanupForegroundCleanupForeground5Path, Double cleanupForegroundCleanupForeground5BrushRadius, Double cleanupForegroundCleanupForeground5BrushPressure, Long cleanupForegroundCleanupForeground6Path, Double cleanupForegroundCleanupForeground6BrushRadius, Double cleanupForegroundCleanupForeground6BrushPressure, Long cleanupForegroundCleanupForeground7Path, Double cleanupForegroundCleanupForeground7BrushRadius, Double cleanupForegroundCleanupForeground7BrushPressure, Long cleanupForegroundCleanupForeground8Path, Double cleanupForegroundCleanupForeground8BrushRadius, Double cleanupForegroundCleanupForeground8BrushPressure, Long cleanupForegroundCleanupForeground9Path, Double cleanupForegroundCleanupForeground9BrushRadius, Double cleanupForegroundCleanupForeground9BrushPressure, Long cleanupForegroundCleanupForeground10Path, Double cleanupForegroundCleanupForeground10BrushRadius, Double cleanupForegroundCleanupForeground10BrushPressure, Long cleanupBackgroundCleanupBackground1Path, Double cleanupBackgroundCleanupBackground1BrushRadius, Double cleanupBackgroundCleanupBackground1BrushPressure, Long cleanupBackgroundCleanupBackground2Path, Double cleanupBackgroundCleanupBackground2BrushRadius, Double cleanupBackgroundCleanupBackground2BrushPressure, Long cleanupBackgroundCleanupBackground3Path, Double cleanupBackgroundCleanupBackground3BrushRadius, Double cleanupBackgroundCleanupBackground3BrushPressure, Long cleanupBackgroundCleanupBackground4Path, Double cleanupBackgroundCleanupBackground4BrushRadius, Double cleanupBackgroundCleanupBackground4BrushPressure, Long cleanupBackgroundCleanupBackground5Path, Double cleanupBackgroundCleanupBackground5BrushRadius, Double cleanupBackgroundCleanupBackground5BrushPressure, Long cleanupBackgroundCleanupBackground6Path, Double cleanupBackgroundCleanupBackground6BrushRadius, Double cleanupBackgroundCleanupBackground6BrushPressure, Long cleanupBackgroundCleanupBackground7Path, Double cleanupBackgroundCleanupBackground7BrushRadius, Double cleanupBackgroundCleanupBackground7BrushPressure, Long cleanupBackgroundCleanupBackground8Path) {
        this.additionalBackgroundBackground1 = additionalBackgroundBackground1;
        this.additionalBackgroundBackground10 = additionalBackgroundBackground10;
        this.additionalBackgroundBackground2 = additionalBackgroundBackground2;
        this.additionalBackgroundBackground3 = additionalBackgroundBackground3;
        this.additionalBackgroundBackground4 = additionalBackgroundBackground4;
        this.additionalBackgroundBackground5 = additionalBackgroundBackground5;
        this.additionalBackgroundBackground6 = additionalBackgroundBackground6;
        this.additionalBackgroundBackground7 = additionalBackgroundBackground7;
        this.additionalBackgroundBackground8 = additionalBackgroundBackground8;
        this.additionalBackgroundBackground9 = additionalBackgroundBackground9;
        this.additionalForegroundForeground1 = additionalForegroundForeground1;
        this.additionalForegroundForeground10 = additionalForegroundForeground10;
        this.additionalForegroundForeground2 = additionalForegroundForeground2;
        this.additionalForegroundForeground3 = additionalForegroundForeground3;
        this.additionalForegroundForeground4 = additionalForegroundForeground4;
        this.additionalForegroundForeground5 = additionalForegroundForeground5;
        this.additionalForegroundForeground6 = additionalForegroundForeground6;
        this.additionalForegroundForeground7 = additionalForegroundForeground7;
        this.additionalForegroundForeground8 = additionalForegroundForeground8;
        this.additionalForegroundForeground9 = additionalForegroundForeground9;
        this.background = background;
        this.blendWithOriginal = null;
        this.cleanupBackgroundCleanupBackground10BrushPressure = null;
        this.cleanupBackgroundCleanupBackground10BrushRadius = null;
        this.cleanupBackgroundCleanupBackground10Path = null;
        this.cleanupBackgroundCleanupBackground1BrushPressure = cleanupBackgroundCleanupBackground1BrushPressure;
        this.cleanupBackgroundCleanupBackground1BrushRadius = cleanupBackgroundCleanupBackground1BrushRadius;
        this.cleanupBackgroundCleanupBackground1Path = cleanupBackgroundCleanupBackground1Path;
        this.cleanupBackgroundCleanupBackground2BrushPressure = cleanupBackgroundCleanupBackground2BrushPressure;
        this.cleanupBackgroundCleanupBackground2BrushRadius = cleanupBackgroundCleanupBackground2BrushRadius;
        this.cleanupBackgroundCleanupBackground2Path = cleanupBackgroundCleanupBackground2Path;
        this.cleanupBackgroundCleanupBackground3BrushPressure = cleanupBackgroundCleanupBackground3BrushPressure;
        this.cleanupBackgroundCleanupBackground3BrushRadius = cleanupBackgroundCleanupBackground3BrushRadius;
        this.cleanupBackgroundCleanupBackground3Path = cleanupBackgroundCleanupBackground3Path;
        this.cleanupBackgroundCleanupBackground4BrushPressure = cleanupBackgroundCleanupBackground4BrushPressure;
        this.cleanupBackgroundCleanupBackground4BrushRadius = cleanupBackgroundCleanupBackground4BrushRadius;
        this.cleanupBackgroundCleanupBackground4Path = cleanupBackgroundCleanupBackground4Path;
        this.cleanupBackgroundCleanupBackground5BrushPressure = cleanupBackgroundCleanupBackground5BrushPressure;
        this.cleanupBackgroundCleanupBackground5BrushRadius = cleanupBackgroundCleanupBackground5BrushRadius;
        this.cleanupBackgroundCleanupBackground5Path = cleanupBackgroundCleanupBackground5Path;
        this.cleanupBackgroundCleanupBackground6BrushPressure = cleanupBackgroundCleanupBackground6BrushPressure;
        this.cleanupBackgroundCleanupBackground6BrushRadius = cleanupBackgroundCleanupBackground6BrushRadius;
        this.cleanupBackgroundCleanupBackground6Path = cleanupBackgroundCleanupBackground6Path;
        this.cleanupBackgroundCleanupBackground7BrushPressure = cleanupBackgroundCleanupBackground7BrushPressure;
        this.cleanupBackgroundCleanupBackground7BrushRadius = cleanupBackgroundCleanupBackground7BrushRadius;
        this.cleanupBackgroundCleanupBackground7Path = cleanupBackgroundCleanupBackground7Path;
        this.cleanupBackgroundCleanupBackground8BrushPressure = null;
        this.cleanupBackgroundCleanupBackground8BrushRadius = null;
        this.cleanupBackgroundCleanupBackground8Path = cleanupBackgroundCleanupBackground8Path;
        this.cleanupBackgroundCleanupBackground9BrushPressure = null;
        this.cleanupBackgroundCleanupBackground9BrushRadius = null;
        this.cleanupBackgroundCleanupBackground9Path = null;
        this.cleanupForegroundCleanupForeground10BrushPressure = cleanupForegroundCleanupForeground10BrushPressure;
        this.cleanupForegroundCleanupForeground10BrushRadius = cleanupForegroundCleanupForeground10BrushRadius;
        this.cleanupForegroundCleanupForeground10Path = cleanupForegroundCleanupForeground10Path;
        this.cleanupForegroundCleanupForeground1BrushPressure = cleanupForegroundCleanupForeground1BrushPressure;
        this.cleanupForegroundCleanupForeground1BrushRadius = cleanupForegroundCleanupForeground1BrushRadius;
        this.cleanupForegroundCleanupForeground1Path = cleanupForegroundCleanupForeground1Path;
        this.cleanupForegroundCleanupForeground2BrushPressure = cleanupForegroundCleanupForeground2BrushPressure;
        this.cleanupForegroundCleanupForeground2BrushRadius = cleanupForegroundCleanupForeground2BrushRadius;
        this.cleanupForegroundCleanupForeground2Path = cleanupForegroundCleanupForeground2Path;
        this.cleanupForegroundCleanupForeground3BrushPressure = cleanupForegroundCleanupForeground3BrushPressure;
        this.cleanupForegroundCleanupForeground3BrushRadius = cleanupForegroundCleanupForeground3BrushRadius;
        this.cleanupForegroundCleanupForeground3Path = cleanupForegroundCleanupForeground3Path;
        this.cleanupForegroundCleanupForeground4BrushPressure = cleanupForegroundCleanupForeground4BrushPressure;
        this.cleanupForegroundCleanupForeground4BrushRadius = cleanupForegroundCleanupForeground4BrushRadius;
        this.cleanupForegroundCleanupForeground4Path = cleanupForegroundCleanupForeground4Path;
        this.cleanupForegroundCleanupForeground5BrushPressure = cleanupForegroundCleanupForeground5BrushPressure;
        this.cleanupForegroundCleanupForeground5BrushRadius = cleanupForegroundCleanupForeground5BrushRadius;
        this.cleanupForegroundCleanupForeground5Path = cleanupForegroundCleanupForeground5Path;
        this.cleanupForegroundCleanupForeground6BrushPressure = cleanupForegroundCleanupForeground6BrushPressure;
        this.cleanupForegroundCleanupForeground6BrushRadius = cleanupForegroundCleanupForeground6BrushRadius;
        this.cleanupForegroundCleanupForeground6Path = cleanupForegroundCleanupForeground6Path;
        this.cleanupForegroundCleanupForeground7BrushPressure = cleanupForegroundCleanupForeground7BrushPressure;
        this.cleanupForegroundCleanupForeground7BrushRadius = cleanupForegroundCleanupForeground7BrushRadius;
        this.cleanupForegroundCleanupForeground7Path = cleanupForegroundCleanupForeground7Path;
        this.cleanupForegroundCleanupForeground8BrushPressure = cleanupForegroundCleanupForeground8BrushPressure;
        this.cleanupForegroundCleanupForeground8BrushRadius = cleanupForegroundCleanupForeground8BrushRadius;
        this.cleanupForegroundCleanupForeground8Path = cleanupForegroundCleanupForeground8Path;
        this.cleanupForegroundCleanupForeground9BrushPressure = cleanupForegroundCleanupForeground9BrushPressure;
        this.cleanupForegroundCleanupForeground9BrushRadius = cleanupForegroundCleanupForeground9BrushRadius;
        this.cleanupForegroundCleanupForeground9Path = cleanupForegroundCleanupForeground9Path;
        this.edgeFeather = null;
        this.edgeThin = null;
        this.edgeThreshold = null;
        this.foreground = foreground;
        this.invertExtraction = null;
        this.singleMaskHighlightRadius = null;
    }

    /**
     * Creates options for `CreateInnerOuterKeyOptions` with positional values.
     */
    public CreateInnerOuterKeyOptions(Long foreground, Long additionalForegroundForeground1, Long additionalForegroundForeground2, Long additionalForegroundForeground3, Long additionalForegroundForeground4, Long additionalForegroundForeground5, Long additionalForegroundForeground6, Long additionalForegroundForeground7, Long additionalForegroundForeground8, Long additionalForegroundForeground9, Long additionalForegroundForeground10, Long background, Long additionalBackgroundBackground1, Long additionalBackgroundBackground2, Long additionalBackgroundBackground3, Long additionalBackgroundBackground4, Long additionalBackgroundBackground5, Long additionalBackgroundBackground6, Long additionalBackgroundBackground7, Long additionalBackgroundBackground8, Long additionalBackgroundBackground9, Long additionalBackgroundBackground10, Long cleanupForegroundCleanupForeground1Path, Double cleanupForegroundCleanupForeground1BrushRadius, Double cleanupForegroundCleanupForeground1BrushPressure, Long cleanupForegroundCleanupForeground2Path, Double cleanupForegroundCleanupForeground2BrushRadius, Double cleanupForegroundCleanupForeground2BrushPressure, Long cleanupForegroundCleanupForeground3Path, Double cleanupForegroundCleanupForeground3BrushRadius, Double cleanupForegroundCleanupForeground3BrushPressure, Long cleanupForegroundCleanupForeground4Path, Double cleanupForegroundCleanupForeground4BrushRadius, Double cleanupForegroundCleanupForeground4BrushPressure, Long cleanupForegroundCleanupForeground5Path, Double cleanupForegroundCleanupForeground5BrushRadius, Double cleanupForegroundCleanupForeground5BrushPressure, Long cleanupForegroundCleanupForeground6Path, Double cleanupForegroundCleanupForeground6BrushRadius, Double cleanupForegroundCleanupForeground6BrushPressure, Long cleanupForegroundCleanupForeground7Path, Double cleanupForegroundCleanupForeground7BrushRadius, Double cleanupForegroundCleanupForeground7BrushPressure, Long cleanupForegroundCleanupForeground8Path, Double cleanupForegroundCleanupForeground8BrushRadius, Double cleanupForegroundCleanupForeground8BrushPressure, Long cleanupForegroundCleanupForeground9Path, Double cleanupForegroundCleanupForeground9BrushRadius, Double cleanupForegroundCleanupForeground9BrushPressure, Long cleanupForegroundCleanupForeground10Path, Double cleanupForegroundCleanupForeground10BrushRadius, Double cleanupForegroundCleanupForeground10BrushPressure, Long cleanupBackgroundCleanupBackground1Path, Double cleanupBackgroundCleanupBackground1BrushRadius, Double cleanupBackgroundCleanupBackground1BrushPressure, Long cleanupBackgroundCleanupBackground2Path, Double cleanupBackgroundCleanupBackground2BrushRadius, Double cleanupBackgroundCleanupBackground2BrushPressure, Long cleanupBackgroundCleanupBackground3Path, Double cleanupBackgroundCleanupBackground3BrushRadius, Double cleanupBackgroundCleanupBackground3BrushPressure, Long cleanupBackgroundCleanupBackground4Path, Double cleanupBackgroundCleanupBackground4BrushRadius, Double cleanupBackgroundCleanupBackground4BrushPressure, Long cleanupBackgroundCleanupBackground5Path, Double cleanupBackgroundCleanupBackground5BrushRadius, Double cleanupBackgroundCleanupBackground5BrushPressure, Long cleanupBackgroundCleanupBackground6Path, Double cleanupBackgroundCleanupBackground6BrushRadius, Double cleanupBackgroundCleanupBackground6BrushPressure, Long cleanupBackgroundCleanupBackground7Path, Double cleanupBackgroundCleanupBackground7BrushRadius, Double cleanupBackgroundCleanupBackground7BrushPressure, Long cleanupBackgroundCleanupBackground8Path, Double cleanupBackgroundCleanupBackground8BrushRadius) {
        this.additionalBackgroundBackground1 = additionalBackgroundBackground1;
        this.additionalBackgroundBackground10 = additionalBackgroundBackground10;
        this.additionalBackgroundBackground2 = additionalBackgroundBackground2;
        this.additionalBackgroundBackground3 = additionalBackgroundBackground3;
        this.additionalBackgroundBackground4 = additionalBackgroundBackground4;
        this.additionalBackgroundBackground5 = additionalBackgroundBackground5;
        this.additionalBackgroundBackground6 = additionalBackgroundBackground6;
        this.additionalBackgroundBackground7 = additionalBackgroundBackground7;
        this.additionalBackgroundBackground8 = additionalBackgroundBackground8;
        this.additionalBackgroundBackground9 = additionalBackgroundBackground9;
        this.additionalForegroundForeground1 = additionalForegroundForeground1;
        this.additionalForegroundForeground10 = additionalForegroundForeground10;
        this.additionalForegroundForeground2 = additionalForegroundForeground2;
        this.additionalForegroundForeground3 = additionalForegroundForeground3;
        this.additionalForegroundForeground4 = additionalForegroundForeground4;
        this.additionalForegroundForeground5 = additionalForegroundForeground5;
        this.additionalForegroundForeground6 = additionalForegroundForeground6;
        this.additionalForegroundForeground7 = additionalForegroundForeground7;
        this.additionalForegroundForeground8 = additionalForegroundForeground8;
        this.additionalForegroundForeground9 = additionalForegroundForeground9;
        this.background = background;
        this.blendWithOriginal = null;
        this.cleanupBackgroundCleanupBackground10BrushPressure = null;
        this.cleanupBackgroundCleanupBackground10BrushRadius = null;
        this.cleanupBackgroundCleanupBackground10Path = null;
        this.cleanupBackgroundCleanupBackground1BrushPressure = cleanupBackgroundCleanupBackground1BrushPressure;
        this.cleanupBackgroundCleanupBackground1BrushRadius = cleanupBackgroundCleanupBackground1BrushRadius;
        this.cleanupBackgroundCleanupBackground1Path = cleanupBackgroundCleanupBackground1Path;
        this.cleanupBackgroundCleanupBackground2BrushPressure = cleanupBackgroundCleanupBackground2BrushPressure;
        this.cleanupBackgroundCleanupBackground2BrushRadius = cleanupBackgroundCleanupBackground2BrushRadius;
        this.cleanupBackgroundCleanupBackground2Path = cleanupBackgroundCleanupBackground2Path;
        this.cleanupBackgroundCleanupBackground3BrushPressure = cleanupBackgroundCleanupBackground3BrushPressure;
        this.cleanupBackgroundCleanupBackground3BrushRadius = cleanupBackgroundCleanupBackground3BrushRadius;
        this.cleanupBackgroundCleanupBackground3Path = cleanupBackgroundCleanupBackground3Path;
        this.cleanupBackgroundCleanupBackground4BrushPressure = cleanupBackgroundCleanupBackground4BrushPressure;
        this.cleanupBackgroundCleanupBackground4BrushRadius = cleanupBackgroundCleanupBackground4BrushRadius;
        this.cleanupBackgroundCleanupBackground4Path = cleanupBackgroundCleanupBackground4Path;
        this.cleanupBackgroundCleanupBackground5BrushPressure = cleanupBackgroundCleanupBackground5BrushPressure;
        this.cleanupBackgroundCleanupBackground5BrushRadius = cleanupBackgroundCleanupBackground5BrushRadius;
        this.cleanupBackgroundCleanupBackground5Path = cleanupBackgroundCleanupBackground5Path;
        this.cleanupBackgroundCleanupBackground6BrushPressure = cleanupBackgroundCleanupBackground6BrushPressure;
        this.cleanupBackgroundCleanupBackground6BrushRadius = cleanupBackgroundCleanupBackground6BrushRadius;
        this.cleanupBackgroundCleanupBackground6Path = cleanupBackgroundCleanupBackground6Path;
        this.cleanupBackgroundCleanupBackground7BrushPressure = cleanupBackgroundCleanupBackground7BrushPressure;
        this.cleanupBackgroundCleanupBackground7BrushRadius = cleanupBackgroundCleanupBackground7BrushRadius;
        this.cleanupBackgroundCleanupBackground7Path = cleanupBackgroundCleanupBackground7Path;
        this.cleanupBackgroundCleanupBackground8BrushPressure = null;
        this.cleanupBackgroundCleanupBackground8BrushRadius = cleanupBackgroundCleanupBackground8BrushRadius;
        this.cleanupBackgroundCleanupBackground8Path = cleanupBackgroundCleanupBackground8Path;
        this.cleanupBackgroundCleanupBackground9BrushPressure = null;
        this.cleanupBackgroundCleanupBackground9BrushRadius = null;
        this.cleanupBackgroundCleanupBackground9Path = null;
        this.cleanupForegroundCleanupForeground10BrushPressure = cleanupForegroundCleanupForeground10BrushPressure;
        this.cleanupForegroundCleanupForeground10BrushRadius = cleanupForegroundCleanupForeground10BrushRadius;
        this.cleanupForegroundCleanupForeground10Path = cleanupForegroundCleanupForeground10Path;
        this.cleanupForegroundCleanupForeground1BrushPressure = cleanupForegroundCleanupForeground1BrushPressure;
        this.cleanupForegroundCleanupForeground1BrushRadius = cleanupForegroundCleanupForeground1BrushRadius;
        this.cleanupForegroundCleanupForeground1Path = cleanupForegroundCleanupForeground1Path;
        this.cleanupForegroundCleanupForeground2BrushPressure = cleanupForegroundCleanupForeground2BrushPressure;
        this.cleanupForegroundCleanupForeground2BrushRadius = cleanupForegroundCleanupForeground2BrushRadius;
        this.cleanupForegroundCleanupForeground2Path = cleanupForegroundCleanupForeground2Path;
        this.cleanupForegroundCleanupForeground3BrushPressure = cleanupForegroundCleanupForeground3BrushPressure;
        this.cleanupForegroundCleanupForeground3BrushRadius = cleanupForegroundCleanupForeground3BrushRadius;
        this.cleanupForegroundCleanupForeground3Path = cleanupForegroundCleanupForeground3Path;
        this.cleanupForegroundCleanupForeground4BrushPressure = cleanupForegroundCleanupForeground4BrushPressure;
        this.cleanupForegroundCleanupForeground4BrushRadius = cleanupForegroundCleanupForeground4BrushRadius;
        this.cleanupForegroundCleanupForeground4Path = cleanupForegroundCleanupForeground4Path;
        this.cleanupForegroundCleanupForeground5BrushPressure = cleanupForegroundCleanupForeground5BrushPressure;
        this.cleanupForegroundCleanupForeground5BrushRadius = cleanupForegroundCleanupForeground5BrushRadius;
        this.cleanupForegroundCleanupForeground5Path = cleanupForegroundCleanupForeground5Path;
        this.cleanupForegroundCleanupForeground6BrushPressure = cleanupForegroundCleanupForeground6BrushPressure;
        this.cleanupForegroundCleanupForeground6BrushRadius = cleanupForegroundCleanupForeground6BrushRadius;
        this.cleanupForegroundCleanupForeground6Path = cleanupForegroundCleanupForeground6Path;
        this.cleanupForegroundCleanupForeground7BrushPressure = cleanupForegroundCleanupForeground7BrushPressure;
        this.cleanupForegroundCleanupForeground7BrushRadius = cleanupForegroundCleanupForeground7BrushRadius;
        this.cleanupForegroundCleanupForeground7Path = cleanupForegroundCleanupForeground7Path;
        this.cleanupForegroundCleanupForeground8BrushPressure = cleanupForegroundCleanupForeground8BrushPressure;
        this.cleanupForegroundCleanupForeground8BrushRadius = cleanupForegroundCleanupForeground8BrushRadius;
        this.cleanupForegroundCleanupForeground8Path = cleanupForegroundCleanupForeground8Path;
        this.cleanupForegroundCleanupForeground9BrushPressure = cleanupForegroundCleanupForeground9BrushPressure;
        this.cleanupForegroundCleanupForeground9BrushRadius = cleanupForegroundCleanupForeground9BrushRadius;
        this.cleanupForegroundCleanupForeground9Path = cleanupForegroundCleanupForeground9Path;
        this.edgeFeather = null;
        this.edgeThin = null;
        this.edgeThreshold = null;
        this.foreground = foreground;
        this.invertExtraction = null;
        this.singleMaskHighlightRadius = null;
    }

    /**
     * Creates options for `CreateInnerOuterKeyOptions` with positional values.
     */
    public CreateInnerOuterKeyOptions(Long foreground, Long additionalForegroundForeground1, Long additionalForegroundForeground2, Long additionalForegroundForeground3, Long additionalForegroundForeground4, Long additionalForegroundForeground5, Long additionalForegroundForeground6, Long additionalForegroundForeground7, Long additionalForegroundForeground8, Long additionalForegroundForeground9, Long additionalForegroundForeground10, Long background, Long additionalBackgroundBackground1, Long additionalBackgroundBackground2, Long additionalBackgroundBackground3, Long additionalBackgroundBackground4, Long additionalBackgroundBackground5, Long additionalBackgroundBackground6, Long additionalBackgroundBackground7, Long additionalBackgroundBackground8, Long additionalBackgroundBackground9, Long additionalBackgroundBackground10, Long cleanupForegroundCleanupForeground1Path, Double cleanupForegroundCleanupForeground1BrushRadius, Double cleanupForegroundCleanupForeground1BrushPressure, Long cleanupForegroundCleanupForeground2Path, Double cleanupForegroundCleanupForeground2BrushRadius, Double cleanupForegroundCleanupForeground2BrushPressure, Long cleanupForegroundCleanupForeground3Path, Double cleanupForegroundCleanupForeground3BrushRadius, Double cleanupForegroundCleanupForeground3BrushPressure, Long cleanupForegroundCleanupForeground4Path, Double cleanupForegroundCleanupForeground4BrushRadius, Double cleanupForegroundCleanupForeground4BrushPressure, Long cleanupForegroundCleanupForeground5Path, Double cleanupForegroundCleanupForeground5BrushRadius, Double cleanupForegroundCleanupForeground5BrushPressure, Long cleanupForegroundCleanupForeground6Path, Double cleanupForegroundCleanupForeground6BrushRadius, Double cleanupForegroundCleanupForeground6BrushPressure, Long cleanupForegroundCleanupForeground7Path, Double cleanupForegroundCleanupForeground7BrushRadius, Double cleanupForegroundCleanupForeground7BrushPressure, Long cleanupForegroundCleanupForeground8Path, Double cleanupForegroundCleanupForeground8BrushRadius, Double cleanupForegroundCleanupForeground8BrushPressure, Long cleanupForegroundCleanupForeground9Path, Double cleanupForegroundCleanupForeground9BrushRadius, Double cleanupForegroundCleanupForeground9BrushPressure, Long cleanupForegroundCleanupForeground10Path, Double cleanupForegroundCleanupForeground10BrushRadius, Double cleanupForegroundCleanupForeground10BrushPressure, Long cleanupBackgroundCleanupBackground1Path, Double cleanupBackgroundCleanupBackground1BrushRadius, Double cleanupBackgroundCleanupBackground1BrushPressure, Long cleanupBackgroundCleanupBackground2Path, Double cleanupBackgroundCleanupBackground2BrushRadius, Double cleanupBackgroundCleanupBackground2BrushPressure, Long cleanupBackgroundCleanupBackground3Path, Double cleanupBackgroundCleanupBackground3BrushRadius, Double cleanupBackgroundCleanupBackground3BrushPressure, Long cleanupBackgroundCleanupBackground4Path, Double cleanupBackgroundCleanupBackground4BrushRadius, Double cleanupBackgroundCleanupBackground4BrushPressure, Long cleanupBackgroundCleanupBackground5Path, Double cleanupBackgroundCleanupBackground5BrushRadius, Double cleanupBackgroundCleanupBackground5BrushPressure, Long cleanupBackgroundCleanupBackground6Path, Double cleanupBackgroundCleanupBackground6BrushRadius, Double cleanupBackgroundCleanupBackground6BrushPressure, Long cleanupBackgroundCleanupBackground7Path, Double cleanupBackgroundCleanupBackground7BrushRadius, Double cleanupBackgroundCleanupBackground7BrushPressure, Long cleanupBackgroundCleanupBackground8Path, Double cleanupBackgroundCleanupBackground8BrushRadius, Double cleanupBackgroundCleanupBackground8BrushPressure) {
        this.additionalBackgroundBackground1 = additionalBackgroundBackground1;
        this.additionalBackgroundBackground10 = additionalBackgroundBackground10;
        this.additionalBackgroundBackground2 = additionalBackgroundBackground2;
        this.additionalBackgroundBackground3 = additionalBackgroundBackground3;
        this.additionalBackgroundBackground4 = additionalBackgroundBackground4;
        this.additionalBackgroundBackground5 = additionalBackgroundBackground5;
        this.additionalBackgroundBackground6 = additionalBackgroundBackground6;
        this.additionalBackgroundBackground7 = additionalBackgroundBackground7;
        this.additionalBackgroundBackground8 = additionalBackgroundBackground8;
        this.additionalBackgroundBackground9 = additionalBackgroundBackground9;
        this.additionalForegroundForeground1 = additionalForegroundForeground1;
        this.additionalForegroundForeground10 = additionalForegroundForeground10;
        this.additionalForegroundForeground2 = additionalForegroundForeground2;
        this.additionalForegroundForeground3 = additionalForegroundForeground3;
        this.additionalForegroundForeground4 = additionalForegroundForeground4;
        this.additionalForegroundForeground5 = additionalForegroundForeground5;
        this.additionalForegroundForeground6 = additionalForegroundForeground6;
        this.additionalForegroundForeground7 = additionalForegroundForeground7;
        this.additionalForegroundForeground8 = additionalForegroundForeground8;
        this.additionalForegroundForeground9 = additionalForegroundForeground9;
        this.background = background;
        this.blendWithOriginal = null;
        this.cleanupBackgroundCleanupBackground10BrushPressure = null;
        this.cleanupBackgroundCleanupBackground10BrushRadius = null;
        this.cleanupBackgroundCleanupBackground10Path = null;
        this.cleanupBackgroundCleanupBackground1BrushPressure = cleanupBackgroundCleanupBackground1BrushPressure;
        this.cleanupBackgroundCleanupBackground1BrushRadius = cleanupBackgroundCleanupBackground1BrushRadius;
        this.cleanupBackgroundCleanupBackground1Path = cleanupBackgroundCleanupBackground1Path;
        this.cleanupBackgroundCleanupBackground2BrushPressure = cleanupBackgroundCleanupBackground2BrushPressure;
        this.cleanupBackgroundCleanupBackground2BrushRadius = cleanupBackgroundCleanupBackground2BrushRadius;
        this.cleanupBackgroundCleanupBackground2Path = cleanupBackgroundCleanupBackground2Path;
        this.cleanupBackgroundCleanupBackground3BrushPressure = cleanupBackgroundCleanupBackground3BrushPressure;
        this.cleanupBackgroundCleanupBackground3BrushRadius = cleanupBackgroundCleanupBackground3BrushRadius;
        this.cleanupBackgroundCleanupBackground3Path = cleanupBackgroundCleanupBackground3Path;
        this.cleanupBackgroundCleanupBackground4BrushPressure = cleanupBackgroundCleanupBackground4BrushPressure;
        this.cleanupBackgroundCleanupBackground4BrushRadius = cleanupBackgroundCleanupBackground4BrushRadius;
        this.cleanupBackgroundCleanupBackground4Path = cleanupBackgroundCleanupBackground4Path;
        this.cleanupBackgroundCleanupBackground5BrushPressure = cleanupBackgroundCleanupBackground5BrushPressure;
        this.cleanupBackgroundCleanupBackground5BrushRadius = cleanupBackgroundCleanupBackground5BrushRadius;
        this.cleanupBackgroundCleanupBackground5Path = cleanupBackgroundCleanupBackground5Path;
        this.cleanupBackgroundCleanupBackground6BrushPressure = cleanupBackgroundCleanupBackground6BrushPressure;
        this.cleanupBackgroundCleanupBackground6BrushRadius = cleanupBackgroundCleanupBackground6BrushRadius;
        this.cleanupBackgroundCleanupBackground6Path = cleanupBackgroundCleanupBackground6Path;
        this.cleanupBackgroundCleanupBackground7BrushPressure = cleanupBackgroundCleanupBackground7BrushPressure;
        this.cleanupBackgroundCleanupBackground7BrushRadius = cleanupBackgroundCleanupBackground7BrushRadius;
        this.cleanupBackgroundCleanupBackground7Path = cleanupBackgroundCleanupBackground7Path;
        this.cleanupBackgroundCleanupBackground8BrushPressure = cleanupBackgroundCleanupBackground8BrushPressure;
        this.cleanupBackgroundCleanupBackground8BrushRadius = cleanupBackgroundCleanupBackground8BrushRadius;
        this.cleanupBackgroundCleanupBackground8Path = cleanupBackgroundCleanupBackground8Path;
        this.cleanupBackgroundCleanupBackground9BrushPressure = null;
        this.cleanupBackgroundCleanupBackground9BrushRadius = null;
        this.cleanupBackgroundCleanupBackground9Path = null;
        this.cleanupForegroundCleanupForeground10BrushPressure = cleanupForegroundCleanupForeground10BrushPressure;
        this.cleanupForegroundCleanupForeground10BrushRadius = cleanupForegroundCleanupForeground10BrushRadius;
        this.cleanupForegroundCleanupForeground10Path = cleanupForegroundCleanupForeground10Path;
        this.cleanupForegroundCleanupForeground1BrushPressure = cleanupForegroundCleanupForeground1BrushPressure;
        this.cleanupForegroundCleanupForeground1BrushRadius = cleanupForegroundCleanupForeground1BrushRadius;
        this.cleanupForegroundCleanupForeground1Path = cleanupForegroundCleanupForeground1Path;
        this.cleanupForegroundCleanupForeground2BrushPressure = cleanupForegroundCleanupForeground2BrushPressure;
        this.cleanupForegroundCleanupForeground2BrushRadius = cleanupForegroundCleanupForeground2BrushRadius;
        this.cleanupForegroundCleanupForeground2Path = cleanupForegroundCleanupForeground2Path;
        this.cleanupForegroundCleanupForeground3BrushPressure = cleanupForegroundCleanupForeground3BrushPressure;
        this.cleanupForegroundCleanupForeground3BrushRadius = cleanupForegroundCleanupForeground3BrushRadius;
        this.cleanupForegroundCleanupForeground3Path = cleanupForegroundCleanupForeground3Path;
        this.cleanupForegroundCleanupForeground4BrushPressure = cleanupForegroundCleanupForeground4BrushPressure;
        this.cleanupForegroundCleanupForeground4BrushRadius = cleanupForegroundCleanupForeground4BrushRadius;
        this.cleanupForegroundCleanupForeground4Path = cleanupForegroundCleanupForeground4Path;
        this.cleanupForegroundCleanupForeground5BrushPressure = cleanupForegroundCleanupForeground5BrushPressure;
        this.cleanupForegroundCleanupForeground5BrushRadius = cleanupForegroundCleanupForeground5BrushRadius;
        this.cleanupForegroundCleanupForeground5Path = cleanupForegroundCleanupForeground5Path;
        this.cleanupForegroundCleanupForeground6BrushPressure = cleanupForegroundCleanupForeground6BrushPressure;
        this.cleanupForegroundCleanupForeground6BrushRadius = cleanupForegroundCleanupForeground6BrushRadius;
        this.cleanupForegroundCleanupForeground6Path = cleanupForegroundCleanupForeground6Path;
        this.cleanupForegroundCleanupForeground7BrushPressure = cleanupForegroundCleanupForeground7BrushPressure;
        this.cleanupForegroundCleanupForeground7BrushRadius = cleanupForegroundCleanupForeground7BrushRadius;
        this.cleanupForegroundCleanupForeground7Path = cleanupForegroundCleanupForeground7Path;
        this.cleanupForegroundCleanupForeground8BrushPressure = cleanupForegroundCleanupForeground8BrushPressure;
        this.cleanupForegroundCleanupForeground8BrushRadius = cleanupForegroundCleanupForeground8BrushRadius;
        this.cleanupForegroundCleanupForeground8Path = cleanupForegroundCleanupForeground8Path;
        this.cleanupForegroundCleanupForeground9BrushPressure = cleanupForegroundCleanupForeground9BrushPressure;
        this.cleanupForegroundCleanupForeground9BrushRadius = cleanupForegroundCleanupForeground9BrushRadius;
        this.cleanupForegroundCleanupForeground9Path = cleanupForegroundCleanupForeground9Path;
        this.edgeFeather = null;
        this.edgeThin = null;
        this.edgeThreshold = null;
        this.foreground = foreground;
        this.invertExtraction = null;
        this.singleMaskHighlightRadius = null;
    }

    /**
     * Creates options for `CreateInnerOuterKeyOptions` with positional values.
     */
    public CreateInnerOuterKeyOptions(Long foreground, Long additionalForegroundForeground1, Long additionalForegroundForeground2, Long additionalForegroundForeground3, Long additionalForegroundForeground4, Long additionalForegroundForeground5, Long additionalForegroundForeground6, Long additionalForegroundForeground7, Long additionalForegroundForeground8, Long additionalForegroundForeground9, Long additionalForegroundForeground10, Long background, Long additionalBackgroundBackground1, Long additionalBackgroundBackground2, Long additionalBackgroundBackground3, Long additionalBackgroundBackground4, Long additionalBackgroundBackground5, Long additionalBackgroundBackground6, Long additionalBackgroundBackground7, Long additionalBackgroundBackground8, Long additionalBackgroundBackground9, Long additionalBackgroundBackground10, Long cleanupForegroundCleanupForeground1Path, Double cleanupForegroundCleanupForeground1BrushRadius, Double cleanupForegroundCleanupForeground1BrushPressure, Long cleanupForegroundCleanupForeground2Path, Double cleanupForegroundCleanupForeground2BrushRadius, Double cleanupForegroundCleanupForeground2BrushPressure, Long cleanupForegroundCleanupForeground3Path, Double cleanupForegroundCleanupForeground3BrushRadius, Double cleanupForegroundCleanupForeground3BrushPressure, Long cleanupForegroundCleanupForeground4Path, Double cleanupForegroundCleanupForeground4BrushRadius, Double cleanupForegroundCleanupForeground4BrushPressure, Long cleanupForegroundCleanupForeground5Path, Double cleanupForegroundCleanupForeground5BrushRadius, Double cleanupForegroundCleanupForeground5BrushPressure, Long cleanupForegroundCleanupForeground6Path, Double cleanupForegroundCleanupForeground6BrushRadius, Double cleanupForegroundCleanupForeground6BrushPressure, Long cleanupForegroundCleanupForeground7Path, Double cleanupForegroundCleanupForeground7BrushRadius, Double cleanupForegroundCleanupForeground7BrushPressure, Long cleanupForegroundCleanupForeground8Path, Double cleanupForegroundCleanupForeground8BrushRadius, Double cleanupForegroundCleanupForeground8BrushPressure, Long cleanupForegroundCleanupForeground9Path, Double cleanupForegroundCleanupForeground9BrushRadius, Double cleanupForegroundCleanupForeground9BrushPressure, Long cleanupForegroundCleanupForeground10Path, Double cleanupForegroundCleanupForeground10BrushRadius, Double cleanupForegroundCleanupForeground10BrushPressure, Long cleanupBackgroundCleanupBackground1Path, Double cleanupBackgroundCleanupBackground1BrushRadius, Double cleanupBackgroundCleanupBackground1BrushPressure, Long cleanupBackgroundCleanupBackground2Path, Double cleanupBackgroundCleanupBackground2BrushRadius, Double cleanupBackgroundCleanupBackground2BrushPressure, Long cleanupBackgroundCleanupBackground3Path, Double cleanupBackgroundCleanupBackground3BrushRadius, Double cleanupBackgroundCleanupBackground3BrushPressure, Long cleanupBackgroundCleanupBackground4Path, Double cleanupBackgroundCleanupBackground4BrushRadius, Double cleanupBackgroundCleanupBackground4BrushPressure, Long cleanupBackgroundCleanupBackground5Path, Double cleanupBackgroundCleanupBackground5BrushRadius, Double cleanupBackgroundCleanupBackground5BrushPressure, Long cleanupBackgroundCleanupBackground6Path, Double cleanupBackgroundCleanupBackground6BrushRadius, Double cleanupBackgroundCleanupBackground6BrushPressure, Long cleanupBackgroundCleanupBackground7Path, Double cleanupBackgroundCleanupBackground7BrushRadius, Double cleanupBackgroundCleanupBackground7BrushPressure, Long cleanupBackgroundCleanupBackground8Path, Double cleanupBackgroundCleanupBackground8BrushRadius, Double cleanupBackgroundCleanupBackground8BrushPressure, Long cleanupBackgroundCleanupBackground9Path) {
        this.additionalBackgroundBackground1 = additionalBackgroundBackground1;
        this.additionalBackgroundBackground10 = additionalBackgroundBackground10;
        this.additionalBackgroundBackground2 = additionalBackgroundBackground2;
        this.additionalBackgroundBackground3 = additionalBackgroundBackground3;
        this.additionalBackgroundBackground4 = additionalBackgroundBackground4;
        this.additionalBackgroundBackground5 = additionalBackgroundBackground5;
        this.additionalBackgroundBackground6 = additionalBackgroundBackground6;
        this.additionalBackgroundBackground7 = additionalBackgroundBackground7;
        this.additionalBackgroundBackground8 = additionalBackgroundBackground8;
        this.additionalBackgroundBackground9 = additionalBackgroundBackground9;
        this.additionalForegroundForeground1 = additionalForegroundForeground1;
        this.additionalForegroundForeground10 = additionalForegroundForeground10;
        this.additionalForegroundForeground2 = additionalForegroundForeground2;
        this.additionalForegroundForeground3 = additionalForegroundForeground3;
        this.additionalForegroundForeground4 = additionalForegroundForeground4;
        this.additionalForegroundForeground5 = additionalForegroundForeground5;
        this.additionalForegroundForeground6 = additionalForegroundForeground6;
        this.additionalForegroundForeground7 = additionalForegroundForeground7;
        this.additionalForegroundForeground8 = additionalForegroundForeground8;
        this.additionalForegroundForeground9 = additionalForegroundForeground9;
        this.background = background;
        this.blendWithOriginal = null;
        this.cleanupBackgroundCleanupBackground10BrushPressure = null;
        this.cleanupBackgroundCleanupBackground10BrushRadius = null;
        this.cleanupBackgroundCleanupBackground10Path = null;
        this.cleanupBackgroundCleanupBackground1BrushPressure = cleanupBackgroundCleanupBackground1BrushPressure;
        this.cleanupBackgroundCleanupBackground1BrushRadius = cleanupBackgroundCleanupBackground1BrushRadius;
        this.cleanupBackgroundCleanupBackground1Path = cleanupBackgroundCleanupBackground1Path;
        this.cleanupBackgroundCleanupBackground2BrushPressure = cleanupBackgroundCleanupBackground2BrushPressure;
        this.cleanupBackgroundCleanupBackground2BrushRadius = cleanupBackgroundCleanupBackground2BrushRadius;
        this.cleanupBackgroundCleanupBackground2Path = cleanupBackgroundCleanupBackground2Path;
        this.cleanupBackgroundCleanupBackground3BrushPressure = cleanupBackgroundCleanupBackground3BrushPressure;
        this.cleanupBackgroundCleanupBackground3BrushRadius = cleanupBackgroundCleanupBackground3BrushRadius;
        this.cleanupBackgroundCleanupBackground3Path = cleanupBackgroundCleanupBackground3Path;
        this.cleanupBackgroundCleanupBackground4BrushPressure = cleanupBackgroundCleanupBackground4BrushPressure;
        this.cleanupBackgroundCleanupBackground4BrushRadius = cleanupBackgroundCleanupBackground4BrushRadius;
        this.cleanupBackgroundCleanupBackground4Path = cleanupBackgroundCleanupBackground4Path;
        this.cleanupBackgroundCleanupBackground5BrushPressure = cleanupBackgroundCleanupBackground5BrushPressure;
        this.cleanupBackgroundCleanupBackground5BrushRadius = cleanupBackgroundCleanupBackground5BrushRadius;
        this.cleanupBackgroundCleanupBackground5Path = cleanupBackgroundCleanupBackground5Path;
        this.cleanupBackgroundCleanupBackground6BrushPressure = cleanupBackgroundCleanupBackground6BrushPressure;
        this.cleanupBackgroundCleanupBackground6BrushRadius = cleanupBackgroundCleanupBackground6BrushRadius;
        this.cleanupBackgroundCleanupBackground6Path = cleanupBackgroundCleanupBackground6Path;
        this.cleanupBackgroundCleanupBackground7BrushPressure = cleanupBackgroundCleanupBackground7BrushPressure;
        this.cleanupBackgroundCleanupBackground7BrushRadius = cleanupBackgroundCleanupBackground7BrushRadius;
        this.cleanupBackgroundCleanupBackground7Path = cleanupBackgroundCleanupBackground7Path;
        this.cleanupBackgroundCleanupBackground8BrushPressure = cleanupBackgroundCleanupBackground8BrushPressure;
        this.cleanupBackgroundCleanupBackground8BrushRadius = cleanupBackgroundCleanupBackground8BrushRadius;
        this.cleanupBackgroundCleanupBackground8Path = cleanupBackgroundCleanupBackground8Path;
        this.cleanupBackgroundCleanupBackground9BrushPressure = null;
        this.cleanupBackgroundCleanupBackground9BrushRadius = null;
        this.cleanupBackgroundCleanupBackground9Path = cleanupBackgroundCleanupBackground9Path;
        this.cleanupForegroundCleanupForeground10BrushPressure = cleanupForegroundCleanupForeground10BrushPressure;
        this.cleanupForegroundCleanupForeground10BrushRadius = cleanupForegroundCleanupForeground10BrushRadius;
        this.cleanupForegroundCleanupForeground10Path = cleanupForegroundCleanupForeground10Path;
        this.cleanupForegroundCleanupForeground1BrushPressure = cleanupForegroundCleanupForeground1BrushPressure;
        this.cleanupForegroundCleanupForeground1BrushRadius = cleanupForegroundCleanupForeground1BrushRadius;
        this.cleanupForegroundCleanupForeground1Path = cleanupForegroundCleanupForeground1Path;
        this.cleanupForegroundCleanupForeground2BrushPressure = cleanupForegroundCleanupForeground2BrushPressure;
        this.cleanupForegroundCleanupForeground2BrushRadius = cleanupForegroundCleanupForeground2BrushRadius;
        this.cleanupForegroundCleanupForeground2Path = cleanupForegroundCleanupForeground2Path;
        this.cleanupForegroundCleanupForeground3BrushPressure = cleanupForegroundCleanupForeground3BrushPressure;
        this.cleanupForegroundCleanupForeground3BrushRadius = cleanupForegroundCleanupForeground3BrushRadius;
        this.cleanupForegroundCleanupForeground3Path = cleanupForegroundCleanupForeground3Path;
        this.cleanupForegroundCleanupForeground4BrushPressure = cleanupForegroundCleanupForeground4BrushPressure;
        this.cleanupForegroundCleanupForeground4BrushRadius = cleanupForegroundCleanupForeground4BrushRadius;
        this.cleanupForegroundCleanupForeground4Path = cleanupForegroundCleanupForeground4Path;
        this.cleanupForegroundCleanupForeground5BrushPressure = cleanupForegroundCleanupForeground5BrushPressure;
        this.cleanupForegroundCleanupForeground5BrushRadius = cleanupForegroundCleanupForeground5BrushRadius;
        this.cleanupForegroundCleanupForeground5Path = cleanupForegroundCleanupForeground5Path;
        this.cleanupForegroundCleanupForeground6BrushPressure = cleanupForegroundCleanupForeground6BrushPressure;
        this.cleanupForegroundCleanupForeground6BrushRadius = cleanupForegroundCleanupForeground6BrushRadius;
        this.cleanupForegroundCleanupForeground6Path = cleanupForegroundCleanupForeground6Path;
        this.cleanupForegroundCleanupForeground7BrushPressure = cleanupForegroundCleanupForeground7BrushPressure;
        this.cleanupForegroundCleanupForeground7BrushRadius = cleanupForegroundCleanupForeground7BrushRadius;
        this.cleanupForegroundCleanupForeground7Path = cleanupForegroundCleanupForeground7Path;
        this.cleanupForegroundCleanupForeground8BrushPressure = cleanupForegroundCleanupForeground8BrushPressure;
        this.cleanupForegroundCleanupForeground8BrushRadius = cleanupForegroundCleanupForeground8BrushRadius;
        this.cleanupForegroundCleanupForeground8Path = cleanupForegroundCleanupForeground8Path;
        this.cleanupForegroundCleanupForeground9BrushPressure = cleanupForegroundCleanupForeground9BrushPressure;
        this.cleanupForegroundCleanupForeground9BrushRadius = cleanupForegroundCleanupForeground9BrushRadius;
        this.cleanupForegroundCleanupForeground9Path = cleanupForegroundCleanupForeground9Path;
        this.edgeFeather = null;
        this.edgeThin = null;
        this.edgeThreshold = null;
        this.foreground = foreground;
        this.invertExtraction = null;
        this.singleMaskHighlightRadius = null;
    }

    /**
     * Creates options for `CreateInnerOuterKeyOptions` with positional values.
     */
    public CreateInnerOuterKeyOptions(Long foreground, Long additionalForegroundForeground1, Long additionalForegroundForeground2, Long additionalForegroundForeground3, Long additionalForegroundForeground4, Long additionalForegroundForeground5, Long additionalForegroundForeground6, Long additionalForegroundForeground7, Long additionalForegroundForeground8, Long additionalForegroundForeground9, Long additionalForegroundForeground10, Long background, Long additionalBackgroundBackground1, Long additionalBackgroundBackground2, Long additionalBackgroundBackground3, Long additionalBackgroundBackground4, Long additionalBackgroundBackground5, Long additionalBackgroundBackground6, Long additionalBackgroundBackground7, Long additionalBackgroundBackground8, Long additionalBackgroundBackground9, Long additionalBackgroundBackground10, Long cleanupForegroundCleanupForeground1Path, Double cleanupForegroundCleanupForeground1BrushRadius, Double cleanupForegroundCleanupForeground1BrushPressure, Long cleanupForegroundCleanupForeground2Path, Double cleanupForegroundCleanupForeground2BrushRadius, Double cleanupForegroundCleanupForeground2BrushPressure, Long cleanupForegroundCleanupForeground3Path, Double cleanupForegroundCleanupForeground3BrushRadius, Double cleanupForegroundCleanupForeground3BrushPressure, Long cleanupForegroundCleanupForeground4Path, Double cleanupForegroundCleanupForeground4BrushRadius, Double cleanupForegroundCleanupForeground4BrushPressure, Long cleanupForegroundCleanupForeground5Path, Double cleanupForegroundCleanupForeground5BrushRadius, Double cleanupForegroundCleanupForeground5BrushPressure, Long cleanupForegroundCleanupForeground6Path, Double cleanupForegroundCleanupForeground6BrushRadius, Double cleanupForegroundCleanupForeground6BrushPressure, Long cleanupForegroundCleanupForeground7Path, Double cleanupForegroundCleanupForeground7BrushRadius, Double cleanupForegroundCleanupForeground7BrushPressure, Long cleanupForegroundCleanupForeground8Path, Double cleanupForegroundCleanupForeground8BrushRadius, Double cleanupForegroundCleanupForeground8BrushPressure, Long cleanupForegroundCleanupForeground9Path, Double cleanupForegroundCleanupForeground9BrushRadius, Double cleanupForegroundCleanupForeground9BrushPressure, Long cleanupForegroundCleanupForeground10Path, Double cleanupForegroundCleanupForeground10BrushRadius, Double cleanupForegroundCleanupForeground10BrushPressure, Long cleanupBackgroundCleanupBackground1Path, Double cleanupBackgroundCleanupBackground1BrushRadius, Double cleanupBackgroundCleanupBackground1BrushPressure, Long cleanupBackgroundCleanupBackground2Path, Double cleanupBackgroundCleanupBackground2BrushRadius, Double cleanupBackgroundCleanupBackground2BrushPressure, Long cleanupBackgroundCleanupBackground3Path, Double cleanupBackgroundCleanupBackground3BrushRadius, Double cleanupBackgroundCleanupBackground3BrushPressure, Long cleanupBackgroundCleanupBackground4Path, Double cleanupBackgroundCleanupBackground4BrushRadius, Double cleanupBackgroundCleanupBackground4BrushPressure, Long cleanupBackgroundCleanupBackground5Path, Double cleanupBackgroundCleanupBackground5BrushRadius, Double cleanupBackgroundCleanupBackground5BrushPressure, Long cleanupBackgroundCleanupBackground6Path, Double cleanupBackgroundCleanupBackground6BrushRadius, Double cleanupBackgroundCleanupBackground6BrushPressure, Long cleanupBackgroundCleanupBackground7Path, Double cleanupBackgroundCleanupBackground7BrushRadius, Double cleanupBackgroundCleanupBackground7BrushPressure, Long cleanupBackgroundCleanupBackground8Path, Double cleanupBackgroundCleanupBackground8BrushRadius, Double cleanupBackgroundCleanupBackground8BrushPressure, Long cleanupBackgroundCleanupBackground9Path, Double cleanupBackgroundCleanupBackground9BrushRadius) {
        this.additionalBackgroundBackground1 = additionalBackgroundBackground1;
        this.additionalBackgroundBackground10 = additionalBackgroundBackground10;
        this.additionalBackgroundBackground2 = additionalBackgroundBackground2;
        this.additionalBackgroundBackground3 = additionalBackgroundBackground3;
        this.additionalBackgroundBackground4 = additionalBackgroundBackground4;
        this.additionalBackgroundBackground5 = additionalBackgroundBackground5;
        this.additionalBackgroundBackground6 = additionalBackgroundBackground6;
        this.additionalBackgroundBackground7 = additionalBackgroundBackground7;
        this.additionalBackgroundBackground8 = additionalBackgroundBackground8;
        this.additionalBackgroundBackground9 = additionalBackgroundBackground9;
        this.additionalForegroundForeground1 = additionalForegroundForeground1;
        this.additionalForegroundForeground10 = additionalForegroundForeground10;
        this.additionalForegroundForeground2 = additionalForegroundForeground2;
        this.additionalForegroundForeground3 = additionalForegroundForeground3;
        this.additionalForegroundForeground4 = additionalForegroundForeground4;
        this.additionalForegroundForeground5 = additionalForegroundForeground5;
        this.additionalForegroundForeground6 = additionalForegroundForeground6;
        this.additionalForegroundForeground7 = additionalForegroundForeground7;
        this.additionalForegroundForeground8 = additionalForegroundForeground8;
        this.additionalForegroundForeground9 = additionalForegroundForeground9;
        this.background = background;
        this.blendWithOriginal = null;
        this.cleanupBackgroundCleanupBackground10BrushPressure = null;
        this.cleanupBackgroundCleanupBackground10BrushRadius = null;
        this.cleanupBackgroundCleanupBackground10Path = null;
        this.cleanupBackgroundCleanupBackground1BrushPressure = cleanupBackgroundCleanupBackground1BrushPressure;
        this.cleanupBackgroundCleanupBackground1BrushRadius = cleanupBackgroundCleanupBackground1BrushRadius;
        this.cleanupBackgroundCleanupBackground1Path = cleanupBackgroundCleanupBackground1Path;
        this.cleanupBackgroundCleanupBackground2BrushPressure = cleanupBackgroundCleanupBackground2BrushPressure;
        this.cleanupBackgroundCleanupBackground2BrushRadius = cleanupBackgroundCleanupBackground2BrushRadius;
        this.cleanupBackgroundCleanupBackground2Path = cleanupBackgroundCleanupBackground2Path;
        this.cleanupBackgroundCleanupBackground3BrushPressure = cleanupBackgroundCleanupBackground3BrushPressure;
        this.cleanupBackgroundCleanupBackground3BrushRadius = cleanupBackgroundCleanupBackground3BrushRadius;
        this.cleanupBackgroundCleanupBackground3Path = cleanupBackgroundCleanupBackground3Path;
        this.cleanupBackgroundCleanupBackground4BrushPressure = cleanupBackgroundCleanupBackground4BrushPressure;
        this.cleanupBackgroundCleanupBackground4BrushRadius = cleanupBackgroundCleanupBackground4BrushRadius;
        this.cleanupBackgroundCleanupBackground4Path = cleanupBackgroundCleanupBackground4Path;
        this.cleanupBackgroundCleanupBackground5BrushPressure = cleanupBackgroundCleanupBackground5BrushPressure;
        this.cleanupBackgroundCleanupBackground5BrushRadius = cleanupBackgroundCleanupBackground5BrushRadius;
        this.cleanupBackgroundCleanupBackground5Path = cleanupBackgroundCleanupBackground5Path;
        this.cleanupBackgroundCleanupBackground6BrushPressure = cleanupBackgroundCleanupBackground6BrushPressure;
        this.cleanupBackgroundCleanupBackground6BrushRadius = cleanupBackgroundCleanupBackground6BrushRadius;
        this.cleanupBackgroundCleanupBackground6Path = cleanupBackgroundCleanupBackground6Path;
        this.cleanupBackgroundCleanupBackground7BrushPressure = cleanupBackgroundCleanupBackground7BrushPressure;
        this.cleanupBackgroundCleanupBackground7BrushRadius = cleanupBackgroundCleanupBackground7BrushRadius;
        this.cleanupBackgroundCleanupBackground7Path = cleanupBackgroundCleanupBackground7Path;
        this.cleanupBackgroundCleanupBackground8BrushPressure = cleanupBackgroundCleanupBackground8BrushPressure;
        this.cleanupBackgroundCleanupBackground8BrushRadius = cleanupBackgroundCleanupBackground8BrushRadius;
        this.cleanupBackgroundCleanupBackground8Path = cleanupBackgroundCleanupBackground8Path;
        this.cleanupBackgroundCleanupBackground9BrushPressure = null;
        this.cleanupBackgroundCleanupBackground9BrushRadius = cleanupBackgroundCleanupBackground9BrushRadius;
        this.cleanupBackgroundCleanupBackground9Path = cleanupBackgroundCleanupBackground9Path;
        this.cleanupForegroundCleanupForeground10BrushPressure = cleanupForegroundCleanupForeground10BrushPressure;
        this.cleanupForegroundCleanupForeground10BrushRadius = cleanupForegroundCleanupForeground10BrushRadius;
        this.cleanupForegroundCleanupForeground10Path = cleanupForegroundCleanupForeground10Path;
        this.cleanupForegroundCleanupForeground1BrushPressure = cleanupForegroundCleanupForeground1BrushPressure;
        this.cleanupForegroundCleanupForeground1BrushRadius = cleanupForegroundCleanupForeground1BrushRadius;
        this.cleanupForegroundCleanupForeground1Path = cleanupForegroundCleanupForeground1Path;
        this.cleanupForegroundCleanupForeground2BrushPressure = cleanupForegroundCleanupForeground2BrushPressure;
        this.cleanupForegroundCleanupForeground2BrushRadius = cleanupForegroundCleanupForeground2BrushRadius;
        this.cleanupForegroundCleanupForeground2Path = cleanupForegroundCleanupForeground2Path;
        this.cleanupForegroundCleanupForeground3BrushPressure = cleanupForegroundCleanupForeground3BrushPressure;
        this.cleanupForegroundCleanupForeground3BrushRadius = cleanupForegroundCleanupForeground3BrushRadius;
        this.cleanupForegroundCleanupForeground3Path = cleanupForegroundCleanupForeground3Path;
        this.cleanupForegroundCleanupForeground4BrushPressure = cleanupForegroundCleanupForeground4BrushPressure;
        this.cleanupForegroundCleanupForeground4BrushRadius = cleanupForegroundCleanupForeground4BrushRadius;
        this.cleanupForegroundCleanupForeground4Path = cleanupForegroundCleanupForeground4Path;
        this.cleanupForegroundCleanupForeground5BrushPressure = cleanupForegroundCleanupForeground5BrushPressure;
        this.cleanupForegroundCleanupForeground5BrushRadius = cleanupForegroundCleanupForeground5BrushRadius;
        this.cleanupForegroundCleanupForeground5Path = cleanupForegroundCleanupForeground5Path;
        this.cleanupForegroundCleanupForeground6BrushPressure = cleanupForegroundCleanupForeground6BrushPressure;
        this.cleanupForegroundCleanupForeground6BrushRadius = cleanupForegroundCleanupForeground6BrushRadius;
        this.cleanupForegroundCleanupForeground6Path = cleanupForegroundCleanupForeground6Path;
        this.cleanupForegroundCleanupForeground7BrushPressure = cleanupForegroundCleanupForeground7BrushPressure;
        this.cleanupForegroundCleanupForeground7BrushRadius = cleanupForegroundCleanupForeground7BrushRadius;
        this.cleanupForegroundCleanupForeground7Path = cleanupForegroundCleanupForeground7Path;
        this.cleanupForegroundCleanupForeground8BrushPressure = cleanupForegroundCleanupForeground8BrushPressure;
        this.cleanupForegroundCleanupForeground8BrushRadius = cleanupForegroundCleanupForeground8BrushRadius;
        this.cleanupForegroundCleanupForeground8Path = cleanupForegroundCleanupForeground8Path;
        this.cleanupForegroundCleanupForeground9BrushPressure = cleanupForegroundCleanupForeground9BrushPressure;
        this.cleanupForegroundCleanupForeground9BrushRadius = cleanupForegroundCleanupForeground9BrushRadius;
        this.cleanupForegroundCleanupForeground9Path = cleanupForegroundCleanupForeground9Path;
        this.edgeFeather = null;
        this.edgeThin = null;
        this.edgeThreshold = null;
        this.foreground = foreground;
        this.invertExtraction = null;
        this.singleMaskHighlightRadius = null;
    }

    /**
     * Creates options for `CreateInnerOuterKeyOptions` with positional values.
     */
    public CreateInnerOuterKeyOptions(Long foreground, Long additionalForegroundForeground1, Long additionalForegroundForeground2, Long additionalForegroundForeground3, Long additionalForegroundForeground4, Long additionalForegroundForeground5, Long additionalForegroundForeground6, Long additionalForegroundForeground7, Long additionalForegroundForeground8, Long additionalForegroundForeground9, Long additionalForegroundForeground10, Long background, Long additionalBackgroundBackground1, Long additionalBackgroundBackground2, Long additionalBackgroundBackground3, Long additionalBackgroundBackground4, Long additionalBackgroundBackground5, Long additionalBackgroundBackground6, Long additionalBackgroundBackground7, Long additionalBackgroundBackground8, Long additionalBackgroundBackground9, Long additionalBackgroundBackground10, Long cleanupForegroundCleanupForeground1Path, Double cleanupForegroundCleanupForeground1BrushRadius, Double cleanupForegroundCleanupForeground1BrushPressure, Long cleanupForegroundCleanupForeground2Path, Double cleanupForegroundCleanupForeground2BrushRadius, Double cleanupForegroundCleanupForeground2BrushPressure, Long cleanupForegroundCleanupForeground3Path, Double cleanupForegroundCleanupForeground3BrushRadius, Double cleanupForegroundCleanupForeground3BrushPressure, Long cleanupForegroundCleanupForeground4Path, Double cleanupForegroundCleanupForeground4BrushRadius, Double cleanupForegroundCleanupForeground4BrushPressure, Long cleanupForegroundCleanupForeground5Path, Double cleanupForegroundCleanupForeground5BrushRadius, Double cleanupForegroundCleanupForeground5BrushPressure, Long cleanupForegroundCleanupForeground6Path, Double cleanupForegroundCleanupForeground6BrushRadius, Double cleanupForegroundCleanupForeground6BrushPressure, Long cleanupForegroundCleanupForeground7Path, Double cleanupForegroundCleanupForeground7BrushRadius, Double cleanupForegroundCleanupForeground7BrushPressure, Long cleanupForegroundCleanupForeground8Path, Double cleanupForegroundCleanupForeground8BrushRadius, Double cleanupForegroundCleanupForeground8BrushPressure, Long cleanupForegroundCleanupForeground9Path, Double cleanupForegroundCleanupForeground9BrushRadius, Double cleanupForegroundCleanupForeground9BrushPressure, Long cleanupForegroundCleanupForeground10Path, Double cleanupForegroundCleanupForeground10BrushRadius, Double cleanupForegroundCleanupForeground10BrushPressure, Long cleanupBackgroundCleanupBackground1Path, Double cleanupBackgroundCleanupBackground1BrushRadius, Double cleanupBackgroundCleanupBackground1BrushPressure, Long cleanupBackgroundCleanupBackground2Path, Double cleanupBackgroundCleanupBackground2BrushRadius, Double cleanupBackgroundCleanupBackground2BrushPressure, Long cleanupBackgroundCleanupBackground3Path, Double cleanupBackgroundCleanupBackground3BrushRadius, Double cleanupBackgroundCleanupBackground3BrushPressure, Long cleanupBackgroundCleanupBackground4Path, Double cleanupBackgroundCleanupBackground4BrushRadius, Double cleanupBackgroundCleanupBackground4BrushPressure, Long cleanupBackgroundCleanupBackground5Path, Double cleanupBackgroundCleanupBackground5BrushRadius, Double cleanupBackgroundCleanupBackground5BrushPressure, Long cleanupBackgroundCleanupBackground6Path, Double cleanupBackgroundCleanupBackground6BrushRadius, Double cleanupBackgroundCleanupBackground6BrushPressure, Long cleanupBackgroundCleanupBackground7Path, Double cleanupBackgroundCleanupBackground7BrushRadius, Double cleanupBackgroundCleanupBackground7BrushPressure, Long cleanupBackgroundCleanupBackground8Path, Double cleanupBackgroundCleanupBackground8BrushRadius, Double cleanupBackgroundCleanupBackground8BrushPressure, Long cleanupBackgroundCleanupBackground9Path, Double cleanupBackgroundCleanupBackground9BrushRadius, Double cleanupBackgroundCleanupBackground9BrushPressure) {
        this.additionalBackgroundBackground1 = additionalBackgroundBackground1;
        this.additionalBackgroundBackground10 = additionalBackgroundBackground10;
        this.additionalBackgroundBackground2 = additionalBackgroundBackground2;
        this.additionalBackgroundBackground3 = additionalBackgroundBackground3;
        this.additionalBackgroundBackground4 = additionalBackgroundBackground4;
        this.additionalBackgroundBackground5 = additionalBackgroundBackground5;
        this.additionalBackgroundBackground6 = additionalBackgroundBackground6;
        this.additionalBackgroundBackground7 = additionalBackgroundBackground7;
        this.additionalBackgroundBackground8 = additionalBackgroundBackground8;
        this.additionalBackgroundBackground9 = additionalBackgroundBackground9;
        this.additionalForegroundForeground1 = additionalForegroundForeground1;
        this.additionalForegroundForeground10 = additionalForegroundForeground10;
        this.additionalForegroundForeground2 = additionalForegroundForeground2;
        this.additionalForegroundForeground3 = additionalForegroundForeground3;
        this.additionalForegroundForeground4 = additionalForegroundForeground4;
        this.additionalForegroundForeground5 = additionalForegroundForeground5;
        this.additionalForegroundForeground6 = additionalForegroundForeground6;
        this.additionalForegroundForeground7 = additionalForegroundForeground7;
        this.additionalForegroundForeground8 = additionalForegroundForeground8;
        this.additionalForegroundForeground9 = additionalForegroundForeground9;
        this.background = background;
        this.blendWithOriginal = null;
        this.cleanupBackgroundCleanupBackground10BrushPressure = null;
        this.cleanupBackgroundCleanupBackground10BrushRadius = null;
        this.cleanupBackgroundCleanupBackground10Path = null;
        this.cleanupBackgroundCleanupBackground1BrushPressure = cleanupBackgroundCleanupBackground1BrushPressure;
        this.cleanupBackgroundCleanupBackground1BrushRadius = cleanupBackgroundCleanupBackground1BrushRadius;
        this.cleanupBackgroundCleanupBackground1Path = cleanupBackgroundCleanupBackground1Path;
        this.cleanupBackgroundCleanupBackground2BrushPressure = cleanupBackgroundCleanupBackground2BrushPressure;
        this.cleanupBackgroundCleanupBackground2BrushRadius = cleanupBackgroundCleanupBackground2BrushRadius;
        this.cleanupBackgroundCleanupBackground2Path = cleanupBackgroundCleanupBackground2Path;
        this.cleanupBackgroundCleanupBackground3BrushPressure = cleanupBackgroundCleanupBackground3BrushPressure;
        this.cleanupBackgroundCleanupBackground3BrushRadius = cleanupBackgroundCleanupBackground3BrushRadius;
        this.cleanupBackgroundCleanupBackground3Path = cleanupBackgroundCleanupBackground3Path;
        this.cleanupBackgroundCleanupBackground4BrushPressure = cleanupBackgroundCleanupBackground4BrushPressure;
        this.cleanupBackgroundCleanupBackground4BrushRadius = cleanupBackgroundCleanupBackground4BrushRadius;
        this.cleanupBackgroundCleanupBackground4Path = cleanupBackgroundCleanupBackground4Path;
        this.cleanupBackgroundCleanupBackground5BrushPressure = cleanupBackgroundCleanupBackground5BrushPressure;
        this.cleanupBackgroundCleanupBackground5BrushRadius = cleanupBackgroundCleanupBackground5BrushRadius;
        this.cleanupBackgroundCleanupBackground5Path = cleanupBackgroundCleanupBackground5Path;
        this.cleanupBackgroundCleanupBackground6BrushPressure = cleanupBackgroundCleanupBackground6BrushPressure;
        this.cleanupBackgroundCleanupBackground6BrushRadius = cleanupBackgroundCleanupBackground6BrushRadius;
        this.cleanupBackgroundCleanupBackground6Path = cleanupBackgroundCleanupBackground6Path;
        this.cleanupBackgroundCleanupBackground7BrushPressure = cleanupBackgroundCleanupBackground7BrushPressure;
        this.cleanupBackgroundCleanupBackground7BrushRadius = cleanupBackgroundCleanupBackground7BrushRadius;
        this.cleanupBackgroundCleanupBackground7Path = cleanupBackgroundCleanupBackground7Path;
        this.cleanupBackgroundCleanupBackground8BrushPressure = cleanupBackgroundCleanupBackground8BrushPressure;
        this.cleanupBackgroundCleanupBackground8BrushRadius = cleanupBackgroundCleanupBackground8BrushRadius;
        this.cleanupBackgroundCleanupBackground8Path = cleanupBackgroundCleanupBackground8Path;
        this.cleanupBackgroundCleanupBackground9BrushPressure = cleanupBackgroundCleanupBackground9BrushPressure;
        this.cleanupBackgroundCleanupBackground9BrushRadius = cleanupBackgroundCleanupBackground9BrushRadius;
        this.cleanupBackgroundCleanupBackground9Path = cleanupBackgroundCleanupBackground9Path;
        this.cleanupForegroundCleanupForeground10BrushPressure = cleanupForegroundCleanupForeground10BrushPressure;
        this.cleanupForegroundCleanupForeground10BrushRadius = cleanupForegroundCleanupForeground10BrushRadius;
        this.cleanupForegroundCleanupForeground10Path = cleanupForegroundCleanupForeground10Path;
        this.cleanupForegroundCleanupForeground1BrushPressure = cleanupForegroundCleanupForeground1BrushPressure;
        this.cleanupForegroundCleanupForeground1BrushRadius = cleanupForegroundCleanupForeground1BrushRadius;
        this.cleanupForegroundCleanupForeground1Path = cleanupForegroundCleanupForeground1Path;
        this.cleanupForegroundCleanupForeground2BrushPressure = cleanupForegroundCleanupForeground2BrushPressure;
        this.cleanupForegroundCleanupForeground2BrushRadius = cleanupForegroundCleanupForeground2BrushRadius;
        this.cleanupForegroundCleanupForeground2Path = cleanupForegroundCleanupForeground2Path;
        this.cleanupForegroundCleanupForeground3BrushPressure = cleanupForegroundCleanupForeground3BrushPressure;
        this.cleanupForegroundCleanupForeground3BrushRadius = cleanupForegroundCleanupForeground3BrushRadius;
        this.cleanupForegroundCleanupForeground3Path = cleanupForegroundCleanupForeground3Path;
        this.cleanupForegroundCleanupForeground4BrushPressure = cleanupForegroundCleanupForeground4BrushPressure;
        this.cleanupForegroundCleanupForeground4BrushRadius = cleanupForegroundCleanupForeground4BrushRadius;
        this.cleanupForegroundCleanupForeground4Path = cleanupForegroundCleanupForeground4Path;
        this.cleanupForegroundCleanupForeground5BrushPressure = cleanupForegroundCleanupForeground5BrushPressure;
        this.cleanupForegroundCleanupForeground5BrushRadius = cleanupForegroundCleanupForeground5BrushRadius;
        this.cleanupForegroundCleanupForeground5Path = cleanupForegroundCleanupForeground5Path;
        this.cleanupForegroundCleanupForeground6BrushPressure = cleanupForegroundCleanupForeground6BrushPressure;
        this.cleanupForegroundCleanupForeground6BrushRadius = cleanupForegroundCleanupForeground6BrushRadius;
        this.cleanupForegroundCleanupForeground6Path = cleanupForegroundCleanupForeground6Path;
        this.cleanupForegroundCleanupForeground7BrushPressure = cleanupForegroundCleanupForeground7BrushPressure;
        this.cleanupForegroundCleanupForeground7BrushRadius = cleanupForegroundCleanupForeground7BrushRadius;
        this.cleanupForegroundCleanupForeground7Path = cleanupForegroundCleanupForeground7Path;
        this.cleanupForegroundCleanupForeground8BrushPressure = cleanupForegroundCleanupForeground8BrushPressure;
        this.cleanupForegroundCleanupForeground8BrushRadius = cleanupForegroundCleanupForeground8BrushRadius;
        this.cleanupForegroundCleanupForeground8Path = cleanupForegroundCleanupForeground8Path;
        this.cleanupForegroundCleanupForeground9BrushPressure = cleanupForegroundCleanupForeground9BrushPressure;
        this.cleanupForegroundCleanupForeground9BrushRadius = cleanupForegroundCleanupForeground9BrushRadius;
        this.cleanupForegroundCleanupForeground9Path = cleanupForegroundCleanupForeground9Path;
        this.edgeFeather = null;
        this.edgeThin = null;
        this.edgeThreshold = null;
        this.foreground = foreground;
        this.invertExtraction = null;
        this.singleMaskHighlightRadius = null;
    }

    /**
     * Creates options for `CreateInnerOuterKeyOptions` with positional values.
     */
    public CreateInnerOuterKeyOptions(Long foreground, Long additionalForegroundForeground1, Long additionalForegroundForeground2, Long additionalForegroundForeground3, Long additionalForegroundForeground4, Long additionalForegroundForeground5, Long additionalForegroundForeground6, Long additionalForegroundForeground7, Long additionalForegroundForeground8, Long additionalForegroundForeground9, Long additionalForegroundForeground10, Long background, Long additionalBackgroundBackground1, Long additionalBackgroundBackground2, Long additionalBackgroundBackground3, Long additionalBackgroundBackground4, Long additionalBackgroundBackground5, Long additionalBackgroundBackground6, Long additionalBackgroundBackground7, Long additionalBackgroundBackground8, Long additionalBackgroundBackground9, Long additionalBackgroundBackground10, Long cleanupForegroundCleanupForeground1Path, Double cleanupForegroundCleanupForeground1BrushRadius, Double cleanupForegroundCleanupForeground1BrushPressure, Long cleanupForegroundCleanupForeground2Path, Double cleanupForegroundCleanupForeground2BrushRadius, Double cleanupForegroundCleanupForeground2BrushPressure, Long cleanupForegroundCleanupForeground3Path, Double cleanupForegroundCleanupForeground3BrushRadius, Double cleanupForegroundCleanupForeground3BrushPressure, Long cleanupForegroundCleanupForeground4Path, Double cleanupForegroundCleanupForeground4BrushRadius, Double cleanupForegroundCleanupForeground4BrushPressure, Long cleanupForegroundCleanupForeground5Path, Double cleanupForegroundCleanupForeground5BrushRadius, Double cleanupForegroundCleanupForeground5BrushPressure, Long cleanupForegroundCleanupForeground6Path, Double cleanupForegroundCleanupForeground6BrushRadius, Double cleanupForegroundCleanupForeground6BrushPressure, Long cleanupForegroundCleanupForeground7Path, Double cleanupForegroundCleanupForeground7BrushRadius, Double cleanupForegroundCleanupForeground7BrushPressure, Long cleanupForegroundCleanupForeground8Path, Double cleanupForegroundCleanupForeground8BrushRadius, Double cleanupForegroundCleanupForeground8BrushPressure, Long cleanupForegroundCleanupForeground9Path, Double cleanupForegroundCleanupForeground9BrushRadius, Double cleanupForegroundCleanupForeground9BrushPressure, Long cleanupForegroundCleanupForeground10Path, Double cleanupForegroundCleanupForeground10BrushRadius, Double cleanupForegroundCleanupForeground10BrushPressure, Long cleanupBackgroundCleanupBackground1Path, Double cleanupBackgroundCleanupBackground1BrushRadius, Double cleanupBackgroundCleanupBackground1BrushPressure, Long cleanupBackgroundCleanupBackground2Path, Double cleanupBackgroundCleanupBackground2BrushRadius, Double cleanupBackgroundCleanupBackground2BrushPressure, Long cleanupBackgroundCleanupBackground3Path, Double cleanupBackgroundCleanupBackground3BrushRadius, Double cleanupBackgroundCleanupBackground3BrushPressure, Long cleanupBackgroundCleanupBackground4Path, Double cleanupBackgroundCleanupBackground4BrushRadius, Double cleanupBackgroundCleanupBackground4BrushPressure, Long cleanupBackgroundCleanupBackground5Path, Double cleanupBackgroundCleanupBackground5BrushRadius, Double cleanupBackgroundCleanupBackground5BrushPressure, Long cleanupBackgroundCleanupBackground6Path, Double cleanupBackgroundCleanupBackground6BrushRadius, Double cleanupBackgroundCleanupBackground6BrushPressure, Long cleanupBackgroundCleanupBackground7Path, Double cleanupBackgroundCleanupBackground7BrushRadius, Double cleanupBackgroundCleanupBackground7BrushPressure, Long cleanupBackgroundCleanupBackground8Path, Double cleanupBackgroundCleanupBackground8BrushRadius, Double cleanupBackgroundCleanupBackground8BrushPressure, Long cleanupBackgroundCleanupBackground9Path, Double cleanupBackgroundCleanupBackground9BrushRadius, Double cleanupBackgroundCleanupBackground9BrushPressure, Long cleanupBackgroundCleanupBackground10Path) {
        this.additionalBackgroundBackground1 = additionalBackgroundBackground1;
        this.additionalBackgroundBackground10 = additionalBackgroundBackground10;
        this.additionalBackgroundBackground2 = additionalBackgroundBackground2;
        this.additionalBackgroundBackground3 = additionalBackgroundBackground3;
        this.additionalBackgroundBackground4 = additionalBackgroundBackground4;
        this.additionalBackgroundBackground5 = additionalBackgroundBackground5;
        this.additionalBackgroundBackground6 = additionalBackgroundBackground6;
        this.additionalBackgroundBackground7 = additionalBackgroundBackground7;
        this.additionalBackgroundBackground8 = additionalBackgroundBackground8;
        this.additionalBackgroundBackground9 = additionalBackgroundBackground9;
        this.additionalForegroundForeground1 = additionalForegroundForeground1;
        this.additionalForegroundForeground10 = additionalForegroundForeground10;
        this.additionalForegroundForeground2 = additionalForegroundForeground2;
        this.additionalForegroundForeground3 = additionalForegroundForeground3;
        this.additionalForegroundForeground4 = additionalForegroundForeground4;
        this.additionalForegroundForeground5 = additionalForegroundForeground5;
        this.additionalForegroundForeground6 = additionalForegroundForeground6;
        this.additionalForegroundForeground7 = additionalForegroundForeground7;
        this.additionalForegroundForeground8 = additionalForegroundForeground8;
        this.additionalForegroundForeground9 = additionalForegroundForeground9;
        this.background = background;
        this.blendWithOriginal = null;
        this.cleanupBackgroundCleanupBackground10BrushPressure = null;
        this.cleanupBackgroundCleanupBackground10BrushRadius = null;
        this.cleanupBackgroundCleanupBackground10Path = cleanupBackgroundCleanupBackground10Path;
        this.cleanupBackgroundCleanupBackground1BrushPressure = cleanupBackgroundCleanupBackground1BrushPressure;
        this.cleanupBackgroundCleanupBackground1BrushRadius = cleanupBackgroundCleanupBackground1BrushRadius;
        this.cleanupBackgroundCleanupBackground1Path = cleanupBackgroundCleanupBackground1Path;
        this.cleanupBackgroundCleanupBackground2BrushPressure = cleanupBackgroundCleanupBackground2BrushPressure;
        this.cleanupBackgroundCleanupBackground2BrushRadius = cleanupBackgroundCleanupBackground2BrushRadius;
        this.cleanupBackgroundCleanupBackground2Path = cleanupBackgroundCleanupBackground2Path;
        this.cleanupBackgroundCleanupBackground3BrushPressure = cleanupBackgroundCleanupBackground3BrushPressure;
        this.cleanupBackgroundCleanupBackground3BrushRadius = cleanupBackgroundCleanupBackground3BrushRadius;
        this.cleanupBackgroundCleanupBackground3Path = cleanupBackgroundCleanupBackground3Path;
        this.cleanupBackgroundCleanupBackground4BrushPressure = cleanupBackgroundCleanupBackground4BrushPressure;
        this.cleanupBackgroundCleanupBackground4BrushRadius = cleanupBackgroundCleanupBackground4BrushRadius;
        this.cleanupBackgroundCleanupBackground4Path = cleanupBackgroundCleanupBackground4Path;
        this.cleanupBackgroundCleanupBackground5BrushPressure = cleanupBackgroundCleanupBackground5BrushPressure;
        this.cleanupBackgroundCleanupBackground5BrushRadius = cleanupBackgroundCleanupBackground5BrushRadius;
        this.cleanupBackgroundCleanupBackground5Path = cleanupBackgroundCleanupBackground5Path;
        this.cleanupBackgroundCleanupBackground6BrushPressure = cleanupBackgroundCleanupBackground6BrushPressure;
        this.cleanupBackgroundCleanupBackground6BrushRadius = cleanupBackgroundCleanupBackground6BrushRadius;
        this.cleanupBackgroundCleanupBackground6Path = cleanupBackgroundCleanupBackground6Path;
        this.cleanupBackgroundCleanupBackground7BrushPressure = cleanupBackgroundCleanupBackground7BrushPressure;
        this.cleanupBackgroundCleanupBackground7BrushRadius = cleanupBackgroundCleanupBackground7BrushRadius;
        this.cleanupBackgroundCleanupBackground7Path = cleanupBackgroundCleanupBackground7Path;
        this.cleanupBackgroundCleanupBackground8BrushPressure = cleanupBackgroundCleanupBackground8BrushPressure;
        this.cleanupBackgroundCleanupBackground8BrushRadius = cleanupBackgroundCleanupBackground8BrushRadius;
        this.cleanupBackgroundCleanupBackground8Path = cleanupBackgroundCleanupBackground8Path;
        this.cleanupBackgroundCleanupBackground9BrushPressure = cleanupBackgroundCleanupBackground9BrushPressure;
        this.cleanupBackgroundCleanupBackground9BrushRadius = cleanupBackgroundCleanupBackground9BrushRadius;
        this.cleanupBackgroundCleanupBackground9Path = cleanupBackgroundCleanupBackground9Path;
        this.cleanupForegroundCleanupForeground10BrushPressure = cleanupForegroundCleanupForeground10BrushPressure;
        this.cleanupForegroundCleanupForeground10BrushRadius = cleanupForegroundCleanupForeground10BrushRadius;
        this.cleanupForegroundCleanupForeground10Path = cleanupForegroundCleanupForeground10Path;
        this.cleanupForegroundCleanupForeground1BrushPressure = cleanupForegroundCleanupForeground1BrushPressure;
        this.cleanupForegroundCleanupForeground1BrushRadius = cleanupForegroundCleanupForeground1BrushRadius;
        this.cleanupForegroundCleanupForeground1Path = cleanupForegroundCleanupForeground1Path;
        this.cleanupForegroundCleanupForeground2BrushPressure = cleanupForegroundCleanupForeground2BrushPressure;
        this.cleanupForegroundCleanupForeground2BrushRadius = cleanupForegroundCleanupForeground2BrushRadius;
        this.cleanupForegroundCleanupForeground2Path = cleanupForegroundCleanupForeground2Path;
        this.cleanupForegroundCleanupForeground3BrushPressure = cleanupForegroundCleanupForeground3BrushPressure;
        this.cleanupForegroundCleanupForeground3BrushRadius = cleanupForegroundCleanupForeground3BrushRadius;
        this.cleanupForegroundCleanupForeground3Path = cleanupForegroundCleanupForeground3Path;
        this.cleanupForegroundCleanupForeground4BrushPressure = cleanupForegroundCleanupForeground4BrushPressure;
        this.cleanupForegroundCleanupForeground4BrushRadius = cleanupForegroundCleanupForeground4BrushRadius;
        this.cleanupForegroundCleanupForeground4Path = cleanupForegroundCleanupForeground4Path;
        this.cleanupForegroundCleanupForeground5BrushPressure = cleanupForegroundCleanupForeground5BrushPressure;
        this.cleanupForegroundCleanupForeground5BrushRadius = cleanupForegroundCleanupForeground5BrushRadius;
        this.cleanupForegroundCleanupForeground5Path = cleanupForegroundCleanupForeground5Path;
        this.cleanupForegroundCleanupForeground6BrushPressure = cleanupForegroundCleanupForeground6BrushPressure;
        this.cleanupForegroundCleanupForeground6BrushRadius = cleanupForegroundCleanupForeground6BrushRadius;
        this.cleanupForegroundCleanupForeground6Path = cleanupForegroundCleanupForeground6Path;
        this.cleanupForegroundCleanupForeground7BrushPressure = cleanupForegroundCleanupForeground7BrushPressure;
        this.cleanupForegroundCleanupForeground7BrushRadius = cleanupForegroundCleanupForeground7BrushRadius;
        this.cleanupForegroundCleanupForeground7Path = cleanupForegroundCleanupForeground7Path;
        this.cleanupForegroundCleanupForeground8BrushPressure = cleanupForegroundCleanupForeground8BrushPressure;
        this.cleanupForegroundCleanupForeground8BrushRadius = cleanupForegroundCleanupForeground8BrushRadius;
        this.cleanupForegroundCleanupForeground8Path = cleanupForegroundCleanupForeground8Path;
        this.cleanupForegroundCleanupForeground9BrushPressure = cleanupForegroundCleanupForeground9BrushPressure;
        this.cleanupForegroundCleanupForeground9BrushRadius = cleanupForegroundCleanupForeground9BrushRadius;
        this.cleanupForegroundCleanupForeground9Path = cleanupForegroundCleanupForeground9Path;
        this.edgeFeather = null;
        this.edgeThin = null;
        this.edgeThreshold = null;
        this.foreground = foreground;
        this.invertExtraction = null;
        this.singleMaskHighlightRadius = null;
    }

    /**
     * Creates options for `CreateInnerOuterKeyOptions` with positional values.
     */
    public CreateInnerOuterKeyOptions(Long foreground, Long additionalForegroundForeground1, Long additionalForegroundForeground2, Long additionalForegroundForeground3, Long additionalForegroundForeground4, Long additionalForegroundForeground5, Long additionalForegroundForeground6, Long additionalForegroundForeground7, Long additionalForegroundForeground8, Long additionalForegroundForeground9, Long additionalForegroundForeground10, Long background, Long additionalBackgroundBackground1, Long additionalBackgroundBackground2, Long additionalBackgroundBackground3, Long additionalBackgroundBackground4, Long additionalBackgroundBackground5, Long additionalBackgroundBackground6, Long additionalBackgroundBackground7, Long additionalBackgroundBackground8, Long additionalBackgroundBackground9, Long additionalBackgroundBackground10, Long cleanupForegroundCleanupForeground1Path, Double cleanupForegroundCleanupForeground1BrushRadius, Double cleanupForegroundCleanupForeground1BrushPressure, Long cleanupForegroundCleanupForeground2Path, Double cleanupForegroundCleanupForeground2BrushRadius, Double cleanupForegroundCleanupForeground2BrushPressure, Long cleanupForegroundCleanupForeground3Path, Double cleanupForegroundCleanupForeground3BrushRadius, Double cleanupForegroundCleanupForeground3BrushPressure, Long cleanupForegroundCleanupForeground4Path, Double cleanupForegroundCleanupForeground4BrushRadius, Double cleanupForegroundCleanupForeground4BrushPressure, Long cleanupForegroundCleanupForeground5Path, Double cleanupForegroundCleanupForeground5BrushRadius, Double cleanupForegroundCleanupForeground5BrushPressure, Long cleanupForegroundCleanupForeground6Path, Double cleanupForegroundCleanupForeground6BrushRadius, Double cleanupForegroundCleanupForeground6BrushPressure, Long cleanupForegroundCleanupForeground7Path, Double cleanupForegroundCleanupForeground7BrushRadius, Double cleanupForegroundCleanupForeground7BrushPressure, Long cleanupForegroundCleanupForeground8Path, Double cleanupForegroundCleanupForeground8BrushRadius, Double cleanupForegroundCleanupForeground8BrushPressure, Long cleanupForegroundCleanupForeground9Path, Double cleanupForegroundCleanupForeground9BrushRadius, Double cleanupForegroundCleanupForeground9BrushPressure, Long cleanupForegroundCleanupForeground10Path, Double cleanupForegroundCleanupForeground10BrushRadius, Double cleanupForegroundCleanupForeground10BrushPressure, Long cleanupBackgroundCleanupBackground1Path, Double cleanupBackgroundCleanupBackground1BrushRadius, Double cleanupBackgroundCleanupBackground1BrushPressure, Long cleanupBackgroundCleanupBackground2Path, Double cleanupBackgroundCleanupBackground2BrushRadius, Double cleanupBackgroundCleanupBackground2BrushPressure, Long cleanupBackgroundCleanupBackground3Path, Double cleanupBackgroundCleanupBackground3BrushRadius, Double cleanupBackgroundCleanupBackground3BrushPressure, Long cleanupBackgroundCleanupBackground4Path, Double cleanupBackgroundCleanupBackground4BrushRadius, Double cleanupBackgroundCleanupBackground4BrushPressure, Long cleanupBackgroundCleanupBackground5Path, Double cleanupBackgroundCleanupBackground5BrushRadius, Double cleanupBackgroundCleanupBackground5BrushPressure, Long cleanupBackgroundCleanupBackground6Path, Double cleanupBackgroundCleanupBackground6BrushRadius, Double cleanupBackgroundCleanupBackground6BrushPressure, Long cleanupBackgroundCleanupBackground7Path, Double cleanupBackgroundCleanupBackground7BrushRadius, Double cleanupBackgroundCleanupBackground7BrushPressure, Long cleanupBackgroundCleanupBackground8Path, Double cleanupBackgroundCleanupBackground8BrushRadius, Double cleanupBackgroundCleanupBackground8BrushPressure, Long cleanupBackgroundCleanupBackground9Path, Double cleanupBackgroundCleanupBackground9BrushRadius, Double cleanupBackgroundCleanupBackground9BrushPressure, Long cleanupBackgroundCleanupBackground10Path, Double cleanupBackgroundCleanupBackground10BrushRadius) {
        this.additionalBackgroundBackground1 = additionalBackgroundBackground1;
        this.additionalBackgroundBackground10 = additionalBackgroundBackground10;
        this.additionalBackgroundBackground2 = additionalBackgroundBackground2;
        this.additionalBackgroundBackground3 = additionalBackgroundBackground3;
        this.additionalBackgroundBackground4 = additionalBackgroundBackground4;
        this.additionalBackgroundBackground5 = additionalBackgroundBackground5;
        this.additionalBackgroundBackground6 = additionalBackgroundBackground6;
        this.additionalBackgroundBackground7 = additionalBackgroundBackground7;
        this.additionalBackgroundBackground8 = additionalBackgroundBackground8;
        this.additionalBackgroundBackground9 = additionalBackgroundBackground9;
        this.additionalForegroundForeground1 = additionalForegroundForeground1;
        this.additionalForegroundForeground10 = additionalForegroundForeground10;
        this.additionalForegroundForeground2 = additionalForegroundForeground2;
        this.additionalForegroundForeground3 = additionalForegroundForeground3;
        this.additionalForegroundForeground4 = additionalForegroundForeground4;
        this.additionalForegroundForeground5 = additionalForegroundForeground5;
        this.additionalForegroundForeground6 = additionalForegroundForeground6;
        this.additionalForegroundForeground7 = additionalForegroundForeground7;
        this.additionalForegroundForeground8 = additionalForegroundForeground8;
        this.additionalForegroundForeground9 = additionalForegroundForeground9;
        this.background = background;
        this.blendWithOriginal = null;
        this.cleanupBackgroundCleanupBackground10BrushPressure = null;
        this.cleanupBackgroundCleanupBackground10BrushRadius = cleanupBackgroundCleanupBackground10BrushRadius;
        this.cleanupBackgroundCleanupBackground10Path = cleanupBackgroundCleanupBackground10Path;
        this.cleanupBackgroundCleanupBackground1BrushPressure = cleanupBackgroundCleanupBackground1BrushPressure;
        this.cleanupBackgroundCleanupBackground1BrushRadius = cleanupBackgroundCleanupBackground1BrushRadius;
        this.cleanupBackgroundCleanupBackground1Path = cleanupBackgroundCleanupBackground1Path;
        this.cleanupBackgroundCleanupBackground2BrushPressure = cleanupBackgroundCleanupBackground2BrushPressure;
        this.cleanupBackgroundCleanupBackground2BrushRadius = cleanupBackgroundCleanupBackground2BrushRadius;
        this.cleanupBackgroundCleanupBackground2Path = cleanupBackgroundCleanupBackground2Path;
        this.cleanupBackgroundCleanupBackground3BrushPressure = cleanupBackgroundCleanupBackground3BrushPressure;
        this.cleanupBackgroundCleanupBackground3BrushRadius = cleanupBackgroundCleanupBackground3BrushRadius;
        this.cleanupBackgroundCleanupBackground3Path = cleanupBackgroundCleanupBackground3Path;
        this.cleanupBackgroundCleanupBackground4BrushPressure = cleanupBackgroundCleanupBackground4BrushPressure;
        this.cleanupBackgroundCleanupBackground4BrushRadius = cleanupBackgroundCleanupBackground4BrushRadius;
        this.cleanupBackgroundCleanupBackground4Path = cleanupBackgroundCleanupBackground4Path;
        this.cleanupBackgroundCleanupBackground5BrushPressure = cleanupBackgroundCleanupBackground5BrushPressure;
        this.cleanupBackgroundCleanupBackground5BrushRadius = cleanupBackgroundCleanupBackground5BrushRadius;
        this.cleanupBackgroundCleanupBackground5Path = cleanupBackgroundCleanupBackground5Path;
        this.cleanupBackgroundCleanupBackground6BrushPressure = cleanupBackgroundCleanupBackground6BrushPressure;
        this.cleanupBackgroundCleanupBackground6BrushRadius = cleanupBackgroundCleanupBackground6BrushRadius;
        this.cleanupBackgroundCleanupBackground6Path = cleanupBackgroundCleanupBackground6Path;
        this.cleanupBackgroundCleanupBackground7BrushPressure = cleanupBackgroundCleanupBackground7BrushPressure;
        this.cleanupBackgroundCleanupBackground7BrushRadius = cleanupBackgroundCleanupBackground7BrushRadius;
        this.cleanupBackgroundCleanupBackground7Path = cleanupBackgroundCleanupBackground7Path;
        this.cleanupBackgroundCleanupBackground8BrushPressure = cleanupBackgroundCleanupBackground8BrushPressure;
        this.cleanupBackgroundCleanupBackground8BrushRadius = cleanupBackgroundCleanupBackground8BrushRadius;
        this.cleanupBackgroundCleanupBackground8Path = cleanupBackgroundCleanupBackground8Path;
        this.cleanupBackgroundCleanupBackground9BrushPressure = cleanupBackgroundCleanupBackground9BrushPressure;
        this.cleanupBackgroundCleanupBackground9BrushRadius = cleanupBackgroundCleanupBackground9BrushRadius;
        this.cleanupBackgroundCleanupBackground9Path = cleanupBackgroundCleanupBackground9Path;
        this.cleanupForegroundCleanupForeground10BrushPressure = cleanupForegroundCleanupForeground10BrushPressure;
        this.cleanupForegroundCleanupForeground10BrushRadius = cleanupForegroundCleanupForeground10BrushRadius;
        this.cleanupForegroundCleanupForeground10Path = cleanupForegroundCleanupForeground10Path;
        this.cleanupForegroundCleanupForeground1BrushPressure = cleanupForegroundCleanupForeground1BrushPressure;
        this.cleanupForegroundCleanupForeground1BrushRadius = cleanupForegroundCleanupForeground1BrushRadius;
        this.cleanupForegroundCleanupForeground1Path = cleanupForegroundCleanupForeground1Path;
        this.cleanupForegroundCleanupForeground2BrushPressure = cleanupForegroundCleanupForeground2BrushPressure;
        this.cleanupForegroundCleanupForeground2BrushRadius = cleanupForegroundCleanupForeground2BrushRadius;
        this.cleanupForegroundCleanupForeground2Path = cleanupForegroundCleanupForeground2Path;
        this.cleanupForegroundCleanupForeground3BrushPressure = cleanupForegroundCleanupForeground3BrushPressure;
        this.cleanupForegroundCleanupForeground3BrushRadius = cleanupForegroundCleanupForeground3BrushRadius;
        this.cleanupForegroundCleanupForeground3Path = cleanupForegroundCleanupForeground3Path;
        this.cleanupForegroundCleanupForeground4BrushPressure = cleanupForegroundCleanupForeground4BrushPressure;
        this.cleanupForegroundCleanupForeground4BrushRadius = cleanupForegroundCleanupForeground4BrushRadius;
        this.cleanupForegroundCleanupForeground4Path = cleanupForegroundCleanupForeground4Path;
        this.cleanupForegroundCleanupForeground5BrushPressure = cleanupForegroundCleanupForeground5BrushPressure;
        this.cleanupForegroundCleanupForeground5BrushRadius = cleanupForegroundCleanupForeground5BrushRadius;
        this.cleanupForegroundCleanupForeground5Path = cleanupForegroundCleanupForeground5Path;
        this.cleanupForegroundCleanupForeground6BrushPressure = cleanupForegroundCleanupForeground6BrushPressure;
        this.cleanupForegroundCleanupForeground6BrushRadius = cleanupForegroundCleanupForeground6BrushRadius;
        this.cleanupForegroundCleanupForeground6Path = cleanupForegroundCleanupForeground6Path;
        this.cleanupForegroundCleanupForeground7BrushPressure = cleanupForegroundCleanupForeground7BrushPressure;
        this.cleanupForegroundCleanupForeground7BrushRadius = cleanupForegroundCleanupForeground7BrushRadius;
        this.cleanupForegroundCleanupForeground7Path = cleanupForegroundCleanupForeground7Path;
        this.cleanupForegroundCleanupForeground8BrushPressure = cleanupForegroundCleanupForeground8BrushPressure;
        this.cleanupForegroundCleanupForeground8BrushRadius = cleanupForegroundCleanupForeground8BrushRadius;
        this.cleanupForegroundCleanupForeground8Path = cleanupForegroundCleanupForeground8Path;
        this.cleanupForegroundCleanupForeground9BrushPressure = cleanupForegroundCleanupForeground9BrushPressure;
        this.cleanupForegroundCleanupForeground9BrushRadius = cleanupForegroundCleanupForeground9BrushRadius;
        this.cleanupForegroundCleanupForeground9Path = cleanupForegroundCleanupForeground9Path;
        this.edgeFeather = null;
        this.edgeThin = null;
        this.edgeThreshold = null;
        this.foreground = foreground;
        this.invertExtraction = null;
        this.singleMaskHighlightRadius = null;
    }

    /**
     * Creates options for `CreateInnerOuterKeyOptions` with positional values.
     */
    public CreateInnerOuterKeyOptions(Long foreground, Long additionalForegroundForeground1, Long additionalForegroundForeground2, Long additionalForegroundForeground3, Long additionalForegroundForeground4, Long additionalForegroundForeground5, Long additionalForegroundForeground6, Long additionalForegroundForeground7, Long additionalForegroundForeground8, Long additionalForegroundForeground9, Long additionalForegroundForeground10, Long background, Long additionalBackgroundBackground1, Long additionalBackgroundBackground2, Long additionalBackgroundBackground3, Long additionalBackgroundBackground4, Long additionalBackgroundBackground5, Long additionalBackgroundBackground6, Long additionalBackgroundBackground7, Long additionalBackgroundBackground8, Long additionalBackgroundBackground9, Long additionalBackgroundBackground10, Long cleanupForegroundCleanupForeground1Path, Double cleanupForegroundCleanupForeground1BrushRadius, Double cleanupForegroundCleanupForeground1BrushPressure, Long cleanupForegroundCleanupForeground2Path, Double cleanupForegroundCleanupForeground2BrushRadius, Double cleanupForegroundCleanupForeground2BrushPressure, Long cleanupForegroundCleanupForeground3Path, Double cleanupForegroundCleanupForeground3BrushRadius, Double cleanupForegroundCleanupForeground3BrushPressure, Long cleanupForegroundCleanupForeground4Path, Double cleanupForegroundCleanupForeground4BrushRadius, Double cleanupForegroundCleanupForeground4BrushPressure, Long cleanupForegroundCleanupForeground5Path, Double cleanupForegroundCleanupForeground5BrushRadius, Double cleanupForegroundCleanupForeground5BrushPressure, Long cleanupForegroundCleanupForeground6Path, Double cleanupForegroundCleanupForeground6BrushRadius, Double cleanupForegroundCleanupForeground6BrushPressure, Long cleanupForegroundCleanupForeground7Path, Double cleanupForegroundCleanupForeground7BrushRadius, Double cleanupForegroundCleanupForeground7BrushPressure, Long cleanupForegroundCleanupForeground8Path, Double cleanupForegroundCleanupForeground8BrushRadius, Double cleanupForegroundCleanupForeground8BrushPressure, Long cleanupForegroundCleanupForeground9Path, Double cleanupForegroundCleanupForeground9BrushRadius, Double cleanupForegroundCleanupForeground9BrushPressure, Long cleanupForegroundCleanupForeground10Path, Double cleanupForegroundCleanupForeground10BrushRadius, Double cleanupForegroundCleanupForeground10BrushPressure, Long cleanupBackgroundCleanupBackground1Path, Double cleanupBackgroundCleanupBackground1BrushRadius, Double cleanupBackgroundCleanupBackground1BrushPressure, Long cleanupBackgroundCleanupBackground2Path, Double cleanupBackgroundCleanupBackground2BrushRadius, Double cleanupBackgroundCleanupBackground2BrushPressure, Long cleanupBackgroundCleanupBackground3Path, Double cleanupBackgroundCleanupBackground3BrushRadius, Double cleanupBackgroundCleanupBackground3BrushPressure, Long cleanupBackgroundCleanupBackground4Path, Double cleanupBackgroundCleanupBackground4BrushRadius, Double cleanupBackgroundCleanupBackground4BrushPressure, Long cleanupBackgroundCleanupBackground5Path, Double cleanupBackgroundCleanupBackground5BrushRadius, Double cleanupBackgroundCleanupBackground5BrushPressure, Long cleanupBackgroundCleanupBackground6Path, Double cleanupBackgroundCleanupBackground6BrushRadius, Double cleanupBackgroundCleanupBackground6BrushPressure, Long cleanupBackgroundCleanupBackground7Path, Double cleanupBackgroundCleanupBackground7BrushRadius, Double cleanupBackgroundCleanupBackground7BrushPressure, Long cleanupBackgroundCleanupBackground8Path, Double cleanupBackgroundCleanupBackground8BrushRadius, Double cleanupBackgroundCleanupBackground8BrushPressure, Long cleanupBackgroundCleanupBackground9Path, Double cleanupBackgroundCleanupBackground9BrushRadius, Double cleanupBackgroundCleanupBackground9BrushPressure, Long cleanupBackgroundCleanupBackground10Path, Double cleanupBackgroundCleanupBackground10BrushRadius, Double cleanupBackgroundCleanupBackground10BrushPressure) {
        this.additionalBackgroundBackground1 = additionalBackgroundBackground1;
        this.additionalBackgroundBackground10 = additionalBackgroundBackground10;
        this.additionalBackgroundBackground2 = additionalBackgroundBackground2;
        this.additionalBackgroundBackground3 = additionalBackgroundBackground3;
        this.additionalBackgroundBackground4 = additionalBackgroundBackground4;
        this.additionalBackgroundBackground5 = additionalBackgroundBackground5;
        this.additionalBackgroundBackground6 = additionalBackgroundBackground6;
        this.additionalBackgroundBackground7 = additionalBackgroundBackground7;
        this.additionalBackgroundBackground8 = additionalBackgroundBackground8;
        this.additionalBackgroundBackground9 = additionalBackgroundBackground9;
        this.additionalForegroundForeground1 = additionalForegroundForeground1;
        this.additionalForegroundForeground10 = additionalForegroundForeground10;
        this.additionalForegroundForeground2 = additionalForegroundForeground2;
        this.additionalForegroundForeground3 = additionalForegroundForeground3;
        this.additionalForegroundForeground4 = additionalForegroundForeground4;
        this.additionalForegroundForeground5 = additionalForegroundForeground5;
        this.additionalForegroundForeground6 = additionalForegroundForeground6;
        this.additionalForegroundForeground7 = additionalForegroundForeground7;
        this.additionalForegroundForeground8 = additionalForegroundForeground8;
        this.additionalForegroundForeground9 = additionalForegroundForeground9;
        this.background = background;
        this.blendWithOriginal = null;
        this.cleanupBackgroundCleanupBackground10BrushPressure = cleanupBackgroundCleanupBackground10BrushPressure;
        this.cleanupBackgroundCleanupBackground10BrushRadius = cleanupBackgroundCleanupBackground10BrushRadius;
        this.cleanupBackgroundCleanupBackground10Path = cleanupBackgroundCleanupBackground10Path;
        this.cleanupBackgroundCleanupBackground1BrushPressure = cleanupBackgroundCleanupBackground1BrushPressure;
        this.cleanupBackgroundCleanupBackground1BrushRadius = cleanupBackgroundCleanupBackground1BrushRadius;
        this.cleanupBackgroundCleanupBackground1Path = cleanupBackgroundCleanupBackground1Path;
        this.cleanupBackgroundCleanupBackground2BrushPressure = cleanupBackgroundCleanupBackground2BrushPressure;
        this.cleanupBackgroundCleanupBackground2BrushRadius = cleanupBackgroundCleanupBackground2BrushRadius;
        this.cleanupBackgroundCleanupBackground2Path = cleanupBackgroundCleanupBackground2Path;
        this.cleanupBackgroundCleanupBackground3BrushPressure = cleanupBackgroundCleanupBackground3BrushPressure;
        this.cleanupBackgroundCleanupBackground3BrushRadius = cleanupBackgroundCleanupBackground3BrushRadius;
        this.cleanupBackgroundCleanupBackground3Path = cleanupBackgroundCleanupBackground3Path;
        this.cleanupBackgroundCleanupBackground4BrushPressure = cleanupBackgroundCleanupBackground4BrushPressure;
        this.cleanupBackgroundCleanupBackground4BrushRadius = cleanupBackgroundCleanupBackground4BrushRadius;
        this.cleanupBackgroundCleanupBackground4Path = cleanupBackgroundCleanupBackground4Path;
        this.cleanupBackgroundCleanupBackground5BrushPressure = cleanupBackgroundCleanupBackground5BrushPressure;
        this.cleanupBackgroundCleanupBackground5BrushRadius = cleanupBackgroundCleanupBackground5BrushRadius;
        this.cleanupBackgroundCleanupBackground5Path = cleanupBackgroundCleanupBackground5Path;
        this.cleanupBackgroundCleanupBackground6BrushPressure = cleanupBackgroundCleanupBackground6BrushPressure;
        this.cleanupBackgroundCleanupBackground6BrushRadius = cleanupBackgroundCleanupBackground6BrushRadius;
        this.cleanupBackgroundCleanupBackground6Path = cleanupBackgroundCleanupBackground6Path;
        this.cleanupBackgroundCleanupBackground7BrushPressure = cleanupBackgroundCleanupBackground7BrushPressure;
        this.cleanupBackgroundCleanupBackground7BrushRadius = cleanupBackgroundCleanupBackground7BrushRadius;
        this.cleanupBackgroundCleanupBackground7Path = cleanupBackgroundCleanupBackground7Path;
        this.cleanupBackgroundCleanupBackground8BrushPressure = cleanupBackgroundCleanupBackground8BrushPressure;
        this.cleanupBackgroundCleanupBackground8BrushRadius = cleanupBackgroundCleanupBackground8BrushRadius;
        this.cleanupBackgroundCleanupBackground8Path = cleanupBackgroundCleanupBackground8Path;
        this.cleanupBackgroundCleanupBackground9BrushPressure = cleanupBackgroundCleanupBackground9BrushPressure;
        this.cleanupBackgroundCleanupBackground9BrushRadius = cleanupBackgroundCleanupBackground9BrushRadius;
        this.cleanupBackgroundCleanupBackground9Path = cleanupBackgroundCleanupBackground9Path;
        this.cleanupForegroundCleanupForeground10BrushPressure = cleanupForegroundCleanupForeground10BrushPressure;
        this.cleanupForegroundCleanupForeground10BrushRadius = cleanupForegroundCleanupForeground10BrushRadius;
        this.cleanupForegroundCleanupForeground10Path = cleanupForegroundCleanupForeground10Path;
        this.cleanupForegroundCleanupForeground1BrushPressure = cleanupForegroundCleanupForeground1BrushPressure;
        this.cleanupForegroundCleanupForeground1BrushRadius = cleanupForegroundCleanupForeground1BrushRadius;
        this.cleanupForegroundCleanupForeground1Path = cleanupForegroundCleanupForeground1Path;
        this.cleanupForegroundCleanupForeground2BrushPressure = cleanupForegroundCleanupForeground2BrushPressure;
        this.cleanupForegroundCleanupForeground2BrushRadius = cleanupForegroundCleanupForeground2BrushRadius;
        this.cleanupForegroundCleanupForeground2Path = cleanupForegroundCleanupForeground2Path;
        this.cleanupForegroundCleanupForeground3BrushPressure = cleanupForegroundCleanupForeground3BrushPressure;
        this.cleanupForegroundCleanupForeground3BrushRadius = cleanupForegroundCleanupForeground3BrushRadius;
        this.cleanupForegroundCleanupForeground3Path = cleanupForegroundCleanupForeground3Path;
        this.cleanupForegroundCleanupForeground4BrushPressure = cleanupForegroundCleanupForeground4BrushPressure;
        this.cleanupForegroundCleanupForeground4BrushRadius = cleanupForegroundCleanupForeground4BrushRadius;
        this.cleanupForegroundCleanupForeground4Path = cleanupForegroundCleanupForeground4Path;
        this.cleanupForegroundCleanupForeground5BrushPressure = cleanupForegroundCleanupForeground5BrushPressure;
        this.cleanupForegroundCleanupForeground5BrushRadius = cleanupForegroundCleanupForeground5BrushRadius;
        this.cleanupForegroundCleanupForeground5Path = cleanupForegroundCleanupForeground5Path;
        this.cleanupForegroundCleanupForeground6BrushPressure = cleanupForegroundCleanupForeground6BrushPressure;
        this.cleanupForegroundCleanupForeground6BrushRadius = cleanupForegroundCleanupForeground6BrushRadius;
        this.cleanupForegroundCleanupForeground6Path = cleanupForegroundCleanupForeground6Path;
        this.cleanupForegroundCleanupForeground7BrushPressure = cleanupForegroundCleanupForeground7BrushPressure;
        this.cleanupForegroundCleanupForeground7BrushRadius = cleanupForegroundCleanupForeground7BrushRadius;
        this.cleanupForegroundCleanupForeground7Path = cleanupForegroundCleanupForeground7Path;
        this.cleanupForegroundCleanupForeground8BrushPressure = cleanupForegroundCleanupForeground8BrushPressure;
        this.cleanupForegroundCleanupForeground8BrushRadius = cleanupForegroundCleanupForeground8BrushRadius;
        this.cleanupForegroundCleanupForeground8Path = cleanupForegroundCleanupForeground8Path;
        this.cleanupForegroundCleanupForeground9BrushPressure = cleanupForegroundCleanupForeground9BrushPressure;
        this.cleanupForegroundCleanupForeground9BrushRadius = cleanupForegroundCleanupForeground9BrushRadius;
        this.cleanupForegroundCleanupForeground9Path = cleanupForegroundCleanupForeground9Path;
        this.edgeFeather = null;
        this.edgeThin = null;
        this.edgeThreshold = null;
        this.foreground = foreground;
        this.invertExtraction = null;
        this.singleMaskHighlightRadius = null;
    }

    /**
     * Creates options for `CreateInnerOuterKeyOptions` with positional values.
     */
    public CreateInnerOuterKeyOptions(Long foreground, Long additionalForegroundForeground1, Long additionalForegroundForeground2, Long additionalForegroundForeground3, Long additionalForegroundForeground4, Long additionalForegroundForeground5, Long additionalForegroundForeground6, Long additionalForegroundForeground7, Long additionalForegroundForeground8, Long additionalForegroundForeground9, Long additionalForegroundForeground10, Long background, Long additionalBackgroundBackground1, Long additionalBackgroundBackground2, Long additionalBackgroundBackground3, Long additionalBackgroundBackground4, Long additionalBackgroundBackground5, Long additionalBackgroundBackground6, Long additionalBackgroundBackground7, Long additionalBackgroundBackground8, Long additionalBackgroundBackground9, Long additionalBackgroundBackground10, Long cleanupForegroundCleanupForeground1Path, Double cleanupForegroundCleanupForeground1BrushRadius, Double cleanupForegroundCleanupForeground1BrushPressure, Long cleanupForegroundCleanupForeground2Path, Double cleanupForegroundCleanupForeground2BrushRadius, Double cleanupForegroundCleanupForeground2BrushPressure, Long cleanupForegroundCleanupForeground3Path, Double cleanupForegroundCleanupForeground3BrushRadius, Double cleanupForegroundCleanupForeground3BrushPressure, Long cleanupForegroundCleanupForeground4Path, Double cleanupForegroundCleanupForeground4BrushRadius, Double cleanupForegroundCleanupForeground4BrushPressure, Long cleanupForegroundCleanupForeground5Path, Double cleanupForegroundCleanupForeground5BrushRadius, Double cleanupForegroundCleanupForeground5BrushPressure, Long cleanupForegroundCleanupForeground6Path, Double cleanupForegroundCleanupForeground6BrushRadius, Double cleanupForegroundCleanupForeground6BrushPressure, Long cleanupForegroundCleanupForeground7Path, Double cleanupForegroundCleanupForeground7BrushRadius, Double cleanupForegroundCleanupForeground7BrushPressure, Long cleanupForegroundCleanupForeground8Path, Double cleanupForegroundCleanupForeground8BrushRadius, Double cleanupForegroundCleanupForeground8BrushPressure, Long cleanupForegroundCleanupForeground9Path, Double cleanupForegroundCleanupForeground9BrushRadius, Double cleanupForegroundCleanupForeground9BrushPressure, Long cleanupForegroundCleanupForeground10Path, Double cleanupForegroundCleanupForeground10BrushRadius, Double cleanupForegroundCleanupForeground10BrushPressure, Long cleanupBackgroundCleanupBackground1Path, Double cleanupBackgroundCleanupBackground1BrushRadius, Double cleanupBackgroundCleanupBackground1BrushPressure, Long cleanupBackgroundCleanupBackground2Path, Double cleanupBackgroundCleanupBackground2BrushRadius, Double cleanupBackgroundCleanupBackground2BrushPressure, Long cleanupBackgroundCleanupBackground3Path, Double cleanupBackgroundCleanupBackground3BrushRadius, Double cleanupBackgroundCleanupBackground3BrushPressure, Long cleanupBackgroundCleanupBackground4Path, Double cleanupBackgroundCleanupBackground4BrushRadius, Double cleanupBackgroundCleanupBackground4BrushPressure, Long cleanupBackgroundCleanupBackground5Path, Double cleanupBackgroundCleanupBackground5BrushRadius, Double cleanupBackgroundCleanupBackground5BrushPressure, Long cleanupBackgroundCleanupBackground6Path, Double cleanupBackgroundCleanupBackground6BrushRadius, Double cleanupBackgroundCleanupBackground6BrushPressure, Long cleanupBackgroundCleanupBackground7Path, Double cleanupBackgroundCleanupBackground7BrushRadius, Double cleanupBackgroundCleanupBackground7BrushPressure, Long cleanupBackgroundCleanupBackground8Path, Double cleanupBackgroundCleanupBackground8BrushRadius, Double cleanupBackgroundCleanupBackground8BrushPressure, Long cleanupBackgroundCleanupBackground9Path, Double cleanupBackgroundCleanupBackground9BrushRadius, Double cleanupBackgroundCleanupBackground9BrushPressure, Long cleanupBackgroundCleanupBackground10Path, Double cleanupBackgroundCleanupBackground10BrushRadius, Double cleanupBackgroundCleanupBackground10BrushPressure, Double singleMaskHighlightRadius) {
        this.additionalBackgroundBackground1 = additionalBackgroundBackground1;
        this.additionalBackgroundBackground10 = additionalBackgroundBackground10;
        this.additionalBackgroundBackground2 = additionalBackgroundBackground2;
        this.additionalBackgroundBackground3 = additionalBackgroundBackground3;
        this.additionalBackgroundBackground4 = additionalBackgroundBackground4;
        this.additionalBackgroundBackground5 = additionalBackgroundBackground5;
        this.additionalBackgroundBackground6 = additionalBackgroundBackground6;
        this.additionalBackgroundBackground7 = additionalBackgroundBackground7;
        this.additionalBackgroundBackground8 = additionalBackgroundBackground8;
        this.additionalBackgroundBackground9 = additionalBackgroundBackground9;
        this.additionalForegroundForeground1 = additionalForegroundForeground1;
        this.additionalForegroundForeground10 = additionalForegroundForeground10;
        this.additionalForegroundForeground2 = additionalForegroundForeground2;
        this.additionalForegroundForeground3 = additionalForegroundForeground3;
        this.additionalForegroundForeground4 = additionalForegroundForeground4;
        this.additionalForegroundForeground5 = additionalForegroundForeground5;
        this.additionalForegroundForeground6 = additionalForegroundForeground6;
        this.additionalForegroundForeground7 = additionalForegroundForeground7;
        this.additionalForegroundForeground8 = additionalForegroundForeground8;
        this.additionalForegroundForeground9 = additionalForegroundForeground9;
        this.background = background;
        this.blendWithOriginal = null;
        this.cleanupBackgroundCleanupBackground10BrushPressure = cleanupBackgroundCleanupBackground10BrushPressure;
        this.cleanupBackgroundCleanupBackground10BrushRadius = cleanupBackgroundCleanupBackground10BrushRadius;
        this.cleanupBackgroundCleanupBackground10Path = cleanupBackgroundCleanupBackground10Path;
        this.cleanupBackgroundCleanupBackground1BrushPressure = cleanupBackgroundCleanupBackground1BrushPressure;
        this.cleanupBackgroundCleanupBackground1BrushRadius = cleanupBackgroundCleanupBackground1BrushRadius;
        this.cleanupBackgroundCleanupBackground1Path = cleanupBackgroundCleanupBackground1Path;
        this.cleanupBackgroundCleanupBackground2BrushPressure = cleanupBackgroundCleanupBackground2BrushPressure;
        this.cleanupBackgroundCleanupBackground2BrushRadius = cleanupBackgroundCleanupBackground2BrushRadius;
        this.cleanupBackgroundCleanupBackground2Path = cleanupBackgroundCleanupBackground2Path;
        this.cleanupBackgroundCleanupBackground3BrushPressure = cleanupBackgroundCleanupBackground3BrushPressure;
        this.cleanupBackgroundCleanupBackground3BrushRadius = cleanupBackgroundCleanupBackground3BrushRadius;
        this.cleanupBackgroundCleanupBackground3Path = cleanupBackgroundCleanupBackground3Path;
        this.cleanupBackgroundCleanupBackground4BrushPressure = cleanupBackgroundCleanupBackground4BrushPressure;
        this.cleanupBackgroundCleanupBackground4BrushRadius = cleanupBackgroundCleanupBackground4BrushRadius;
        this.cleanupBackgroundCleanupBackground4Path = cleanupBackgroundCleanupBackground4Path;
        this.cleanupBackgroundCleanupBackground5BrushPressure = cleanupBackgroundCleanupBackground5BrushPressure;
        this.cleanupBackgroundCleanupBackground5BrushRadius = cleanupBackgroundCleanupBackground5BrushRadius;
        this.cleanupBackgroundCleanupBackground5Path = cleanupBackgroundCleanupBackground5Path;
        this.cleanupBackgroundCleanupBackground6BrushPressure = cleanupBackgroundCleanupBackground6BrushPressure;
        this.cleanupBackgroundCleanupBackground6BrushRadius = cleanupBackgroundCleanupBackground6BrushRadius;
        this.cleanupBackgroundCleanupBackground6Path = cleanupBackgroundCleanupBackground6Path;
        this.cleanupBackgroundCleanupBackground7BrushPressure = cleanupBackgroundCleanupBackground7BrushPressure;
        this.cleanupBackgroundCleanupBackground7BrushRadius = cleanupBackgroundCleanupBackground7BrushRadius;
        this.cleanupBackgroundCleanupBackground7Path = cleanupBackgroundCleanupBackground7Path;
        this.cleanupBackgroundCleanupBackground8BrushPressure = cleanupBackgroundCleanupBackground8BrushPressure;
        this.cleanupBackgroundCleanupBackground8BrushRadius = cleanupBackgroundCleanupBackground8BrushRadius;
        this.cleanupBackgroundCleanupBackground8Path = cleanupBackgroundCleanupBackground8Path;
        this.cleanupBackgroundCleanupBackground9BrushPressure = cleanupBackgroundCleanupBackground9BrushPressure;
        this.cleanupBackgroundCleanupBackground9BrushRadius = cleanupBackgroundCleanupBackground9BrushRadius;
        this.cleanupBackgroundCleanupBackground9Path = cleanupBackgroundCleanupBackground9Path;
        this.cleanupForegroundCleanupForeground10BrushPressure = cleanupForegroundCleanupForeground10BrushPressure;
        this.cleanupForegroundCleanupForeground10BrushRadius = cleanupForegroundCleanupForeground10BrushRadius;
        this.cleanupForegroundCleanupForeground10Path = cleanupForegroundCleanupForeground10Path;
        this.cleanupForegroundCleanupForeground1BrushPressure = cleanupForegroundCleanupForeground1BrushPressure;
        this.cleanupForegroundCleanupForeground1BrushRadius = cleanupForegroundCleanupForeground1BrushRadius;
        this.cleanupForegroundCleanupForeground1Path = cleanupForegroundCleanupForeground1Path;
        this.cleanupForegroundCleanupForeground2BrushPressure = cleanupForegroundCleanupForeground2BrushPressure;
        this.cleanupForegroundCleanupForeground2BrushRadius = cleanupForegroundCleanupForeground2BrushRadius;
        this.cleanupForegroundCleanupForeground2Path = cleanupForegroundCleanupForeground2Path;
        this.cleanupForegroundCleanupForeground3BrushPressure = cleanupForegroundCleanupForeground3BrushPressure;
        this.cleanupForegroundCleanupForeground3BrushRadius = cleanupForegroundCleanupForeground3BrushRadius;
        this.cleanupForegroundCleanupForeground3Path = cleanupForegroundCleanupForeground3Path;
        this.cleanupForegroundCleanupForeground4BrushPressure = cleanupForegroundCleanupForeground4BrushPressure;
        this.cleanupForegroundCleanupForeground4BrushRadius = cleanupForegroundCleanupForeground4BrushRadius;
        this.cleanupForegroundCleanupForeground4Path = cleanupForegroundCleanupForeground4Path;
        this.cleanupForegroundCleanupForeground5BrushPressure = cleanupForegroundCleanupForeground5BrushPressure;
        this.cleanupForegroundCleanupForeground5BrushRadius = cleanupForegroundCleanupForeground5BrushRadius;
        this.cleanupForegroundCleanupForeground5Path = cleanupForegroundCleanupForeground5Path;
        this.cleanupForegroundCleanupForeground6BrushPressure = cleanupForegroundCleanupForeground6BrushPressure;
        this.cleanupForegroundCleanupForeground6BrushRadius = cleanupForegroundCleanupForeground6BrushRadius;
        this.cleanupForegroundCleanupForeground6Path = cleanupForegroundCleanupForeground6Path;
        this.cleanupForegroundCleanupForeground7BrushPressure = cleanupForegroundCleanupForeground7BrushPressure;
        this.cleanupForegroundCleanupForeground7BrushRadius = cleanupForegroundCleanupForeground7BrushRadius;
        this.cleanupForegroundCleanupForeground7Path = cleanupForegroundCleanupForeground7Path;
        this.cleanupForegroundCleanupForeground8BrushPressure = cleanupForegroundCleanupForeground8BrushPressure;
        this.cleanupForegroundCleanupForeground8BrushRadius = cleanupForegroundCleanupForeground8BrushRadius;
        this.cleanupForegroundCleanupForeground8Path = cleanupForegroundCleanupForeground8Path;
        this.cleanupForegroundCleanupForeground9BrushPressure = cleanupForegroundCleanupForeground9BrushPressure;
        this.cleanupForegroundCleanupForeground9BrushRadius = cleanupForegroundCleanupForeground9BrushRadius;
        this.cleanupForegroundCleanupForeground9Path = cleanupForegroundCleanupForeground9Path;
        this.edgeFeather = null;
        this.edgeThin = null;
        this.edgeThreshold = null;
        this.foreground = foreground;
        this.invertExtraction = null;
        this.singleMaskHighlightRadius = singleMaskHighlightRadius;
    }

    /**
     * Creates options for `CreateInnerOuterKeyOptions` with positional values.
     */
    public CreateInnerOuterKeyOptions(Long foreground, Long additionalForegroundForeground1, Long additionalForegroundForeground2, Long additionalForegroundForeground3, Long additionalForegroundForeground4, Long additionalForegroundForeground5, Long additionalForegroundForeground6, Long additionalForegroundForeground7, Long additionalForegroundForeground8, Long additionalForegroundForeground9, Long additionalForegroundForeground10, Long background, Long additionalBackgroundBackground1, Long additionalBackgroundBackground2, Long additionalBackgroundBackground3, Long additionalBackgroundBackground4, Long additionalBackgroundBackground5, Long additionalBackgroundBackground6, Long additionalBackgroundBackground7, Long additionalBackgroundBackground8, Long additionalBackgroundBackground9, Long additionalBackgroundBackground10, Long cleanupForegroundCleanupForeground1Path, Double cleanupForegroundCleanupForeground1BrushRadius, Double cleanupForegroundCleanupForeground1BrushPressure, Long cleanupForegroundCleanupForeground2Path, Double cleanupForegroundCleanupForeground2BrushRadius, Double cleanupForegroundCleanupForeground2BrushPressure, Long cleanupForegroundCleanupForeground3Path, Double cleanupForegroundCleanupForeground3BrushRadius, Double cleanupForegroundCleanupForeground3BrushPressure, Long cleanupForegroundCleanupForeground4Path, Double cleanupForegroundCleanupForeground4BrushRadius, Double cleanupForegroundCleanupForeground4BrushPressure, Long cleanupForegroundCleanupForeground5Path, Double cleanupForegroundCleanupForeground5BrushRadius, Double cleanupForegroundCleanupForeground5BrushPressure, Long cleanupForegroundCleanupForeground6Path, Double cleanupForegroundCleanupForeground6BrushRadius, Double cleanupForegroundCleanupForeground6BrushPressure, Long cleanupForegroundCleanupForeground7Path, Double cleanupForegroundCleanupForeground7BrushRadius, Double cleanupForegroundCleanupForeground7BrushPressure, Long cleanupForegroundCleanupForeground8Path, Double cleanupForegroundCleanupForeground8BrushRadius, Double cleanupForegroundCleanupForeground8BrushPressure, Long cleanupForegroundCleanupForeground9Path, Double cleanupForegroundCleanupForeground9BrushRadius, Double cleanupForegroundCleanupForeground9BrushPressure, Long cleanupForegroundCleanupForeground10Path, Double cleanupForegroundCleanupForeground10BrushRadius, Double cleanupForegroundCleanupForeground10BrushPressure, Long cleanupBackgroundCleanupBackground1Path, Double cleanupBackgroundCleanupBackground1BrushRadius, Double cleanupBackgroundCleanupBackground1BrushPressure, Long cleanupBackgroundCleanupBackground2Path, Double cleanupBackgroundCleanupBackground2BrushRadius, Double cleanupBackgroundCleanupBackground2BrushPressure, Long cleanupBackgroundCleanupBackground3Path, Double cleanupBackgroundCleanupBackground3BrushRadius, Double cleanupBackgroundCleanupBackground3BrushPressure, Long cleanupBackgroundCleanupBackground4Path, Double cleanupBackgroundCleanupBackground4BrushRadius, Double cleanupBackgroundCleanupBackground4BrushPressure, Long cleanupBackgroundCleanupBackground5Path, Double cleanupBackgroundCleanupBackground5BrushRadius, Double cleanupBackgroundCleanupBackground5BrushPressure, Long cleanupBackgroundCleanupBackground6Path, Double cleanupBackgroundCleanupBackground6BrushRadius, Double cleanupBackgroundCleanupBackground6BrushPressure, Long cleanupBackgroundCleanupBackground7Path, Double cleanupBackgroundCleanupBackground7BrushRadius, Double cleanupBackgroundCleanupBackground7BrushPressure, Long cleanupBackgroundCleanupBackground8Path, Double cleanupBackgroundCleanupBackground8BrushRadius, Double cleanupBackgroundCleanupBackground8BrushPressure, Long cleanupBackgroundCleanupBackground9Path, Double cleanupBackgroundCleanupBackground9BrushRadius, Double cleanupBackgroundCleanupBackground9BrushPressure, Long cleanupBackgroundCleanupBackground10Path, Double cleanupBackgroundCleanupBackground10BrushRadius, Double cleanupBackgroundCleanupBackground10BrushPressure, Double singleMaskHighlightRadius, Double edgeThin) {
        this.additionalBackgroundBackground1 = additionalBackgroundBackground1;
        this.additionalBackgroundBackground10 = additionalBackgroundBackground10;
        this.additionalBackgroundBackground2 = additionalBackgroundBackground2;
        this.additionalBackgroundBackground3 = additionalBackgroundBackground3;
        this.additionalBackgroundBackground4 = additionalBackgroundBackground4;
        this.additionalBackgroundBackground5 = additionalBackgroundBackground5;
        this.additionalBackgroundBackground6 = additionalBackgroundBackground6;
        this.additionalBackgroundBackground7 = additionalBackgroundBackground7;
        this.additionalBackgroundBackground8 = additionalBackgroundBackground8;
        this.additionalBackgroundBackground9 = additionalBackgroundBackground9;
        this.additionalForegroundForeground1 = additionalForegroundForeground1;
        this.additionalForegroundForeground10 = additionalForegroundForeground10;
        this.additionalForegroundForeground2 = additionalForegroundForeground2;
        this.additionalForegroundForeground3 = additionalForegroundForeground3;
        this.additionalForegroundForeground4 = additionalForegroundForeground4;
        this.additionalForegroundForeground5 = additionalForegroundForeground5;
        this.additionalForegroundForeground6 = additionalForegroundForeground6;
        this.additionalForegroundForeground7 = additionalForegroundForeground7;
        this.additionalForegroundForeground8 = additionalForegroundForeground8;
        this.additionalForegroundForeground9 = additionalForegroundForeground9;
        this.background = background;
        this.blendWithOriginal = null;
        this.cleanupBackgroundCleanupBackground10BrushPressure = cleanupBackgroundCleanupBackground10BrushPressure;
        this.cleanupBackgroundCleanupBackground10BrushRadius = cleanupBackgroundCleanupBackground10BrushRadius;
        this.cleanupBackgroundCleanupBackground10Path = cleanupBackgroundCleanupBackground10Path;
        this.cleanupBackgroundCleanupBackground1BrushPressure = cleanupBackgroundCleanupBackground1BrushPressure;
        this.cleanupBackgroundCleanupBackground1BrushRadius = cleanupBackgroundCleanupBackground1BrushRadius;
        this.cleanupBackgroundCleanupBackground1Path = cleanupBackgroundCleanupBackground1Path;
        this.cleanupBackgroundCleanupBackground2BrushPressure = cleanupBackgroundCleanupBackground2BrushPressure;
        this.cleanupBackgroundCleanupBackground2BrushRadius = cleanupBackgroundCleanupBackground2BrushRadius;
        this.cleanupBackgroundCleanupBackground2Path = cleanupBackgroundCleanupBackground2Path;
        this.cleanupBackgroundCleanupBackground3BrushPressure = cleanupBackgroundCleanupBackground3BrushPressure;
        this.cleanupBackgroundCleanupBackground3BrushRadius = cleanupBackgroundCleanupBackground3BrushRadius;
        this.cleanupBackgroundCleanupBackground3Path = cleanupBackgroundCleanupBackground3Path;
        this.cleanupBackgroundCleanupBackground4BrushPressure = cleanupBackgroundCleanupBackground4BrushPressure;
        this.cleanupBackgroundCleanupBackground4BrushRadius = cleanupBackgroundCleanupBackground4BrushRadius;
        this.cleanupBackgroundCleanupBackground4Path = cleanupBackgroundCleanupBackground4Path;
        this.cleanupBackgroundCleanupBackground5BrushPressure = cleanupBackgroundCleanupBackground5BrushPressure;
        this.cleanupBackgroundCleanupBackground5BrushRadius = cleanupBackgroundCleanupBackground5BrushRadius;
        this.cleanupBackgroundCleanupBackground5Path = cleanupBackgroundCleanupBackground5Path;
        this.cleanupBackgroundCleanupBackground6BrushPressure = cleanupBackgroundCleanupBackground6BrushPressure;
        this.cleanupBackgroundCleanupBackground6BrushRadius = cleanupBackgroundCleanupBackground6BrushRadius;
        this.cleanupBackgroundCleanupBackground6Path = cleanupBackgroundCleanupBackground6Path;
        this.cleanupBackgroundCleanupBackground7BrushPressure = cleanupBackgroundCleanupBackground7BrushPressure;
        this.cleanupBackgroundCleanupBackground7BrushRadius = cleanupBackgroundCleanupBackground7BrushRadius;
        this.cleanupBackgroundCleanupBackground7Path = cleanupBackgroundCleanupBackground7Path;
        this.cleanupBackgroundCleanupBackground8BrushPressure = cleanupBackgroundCleanupBackground8BrushPressure;
        this.cleanupBackgroundCleanupBackground8BrushRadius = cleanupBackgroundCleanupBackground8BrushRadius;
        this.cleanupBackgroundCleanupBackground8Path = cleanupBackgroundCleanupBackground8Path;
        this.cleanupBackgroundCleanupBackground9BrushPressure = cleanupBackgroundCleanupBackground9BrushPressure;
        this.cleanupBackgroundCleanupBackground9BrushRadius = cleanupBackgroundCleanupBackground9BrushRadius;
        this.cleanupBackgroundCleanupBackground9Path = cleanupBackgroundCleanupBackground9Path;
        this.cleanupForegroundCleanupForeground10BrushPressure = cleanupForegroundCleanupForeground10BrushPressure;
        this.cleanupForegroundCleanupForeground10BrushRadius = cleanupForegroundCleanupForeground10BrushRadius;
        this.cleanupForegroundCleanupForeground10Path = cleanupForegroundCleanupForeground10Path;
        this.cleanupForegroundCleanupForeground1BrushPressure = cleanupForegroundCleanupForeground1BrushPressure;
        this.cleanupForegroundCleanupForeground1BrushRadius = cleanupForegroundCleanupForeground1BrushRadius;
        this.cleanupForegroundCleanupForeground1Path = cleanupForegroundCleanupForeground1Path;
        this.cleanupForegroundCleanupForeground2BrushPressure = cleanupForegroundCleanupForeground2BrushPressure;
        this.cleanupForegroundCleanupForeground2BrushRadius = cleanupForegroundCleanupForeground2BrushRadius;
        this.cleanupForegroundCleanupForeground2Path = cleanupForegroundCleanupForeground2Path;
        this.cleanupForegroundCleanupForeground3BrushPressure = cleanupForegroundCleanupForeground3BrushPressure;
        this.cleanupForegroundCleanupForeground3BrushRadius = cleanupForegroundCleanupForeground3BrushRadius;
        this.cleanupForegroundCleanupForeground3Path = cleanupForegroundCleanupForeground3Path;
        this.cleanupForegroundCleanupForeground4BrushPressure = cleanupForegroundCleanupForeground4BrushPressure;
        this.cleanupForegroundCleanupForeground4BrushRadius = cleanupForegroundCleanupForeground4BrushRadius;
        this.cleanupForegroundCleanupForeground4Path = cleanupForegroundCleanupForeground4Path;
        this.cleanupForegroundCleanupForeground5BrushPressure = cleanupForegroundCleanupForeground5BrushPressure;
        this.cleanupForegroundCleanupForeground5BrushRadius = cleanupForegroundCleanupForeground5BrushRadius;
        this.cleanupForegroundCleanupForeground5Path = cleanupForegroundCleanupForeground5Path;
        this.cleanupForegroundCleanupForeground6BrushPressure = cleanupForegroundCleanupForeground6BrushPressure;
        this.cleanupForegroundCleanupForeground6BrushRadius = cleanupForegroundCleanupForeground6BrushRadius;
        this.cleanupForegroundCleanupForeground6Path = cleanupForegroundCleanupForeground6Path;
        this.cleanupForegroundCleanupForeground7BrushPressure = cleanupForegroundCleanupForeground7BrushPressure;
        this.cleanupForegroundCleanupForeground7BrushRadius = cleanupForegroundCleanupForeground7BrushRadius;
        this.cleanupForegroundCleanupForeground7Path = cleanupForegroundCleanupForeground7Path;
        this.cleanupForegroundCleanupForeground8BrushPressure = cleanupForegroundCleanupForeground8BrushPressure;
        this.cleanupForegroundCleanupForeground8BrushRadius = cleanupForegroundCleanupForeground8BrushRadius;
        this.cleanupForegroundCleanupForeground8Path = cleanupForegroundCleanupForeground8Path;
        this.cleanupForegroundCleanupForeground9BrushPressure = cleanupForegroundCleanupForeground9BrushPressure;
        this.cleanupForegroundCleanupForeground9BrushRadius = cleanupForegroundCleanupForeground9BrushRadius;
        this.cleanupForegroundCleanupForeground9Path = cleanupForegroundCleanupForeground9Path;
        this.edgeFeather = null;
        this.edgeThin = edgeThin;
        this.edgeThreshold = null;
        this.foreground = foreground;
        this.invertExtraction = null;
        this.singleMaskHighlightRadius = singleMaskHighlightRadius;
    }

    /**
     * Creates options for `CreateInnerOuterKeyOptions` with positional values.
     */
    public CreateInnerOuterKeyOptions(Long foreground, Long additionalForegroundForeground1, Long additionalForegroundForeground2, Long additionalForegroundForeground3, Long additionalForegroundForeground4, Long additionalForegroundForeground5, Long additionalForegroundForeground6, Long additionalForegroundForeground7, Long additionalForegroundForeground8, Long additionalForegroundForeground9, Long additionalForegroundForeground10, Long background, Long additionalBackgroundBackground1, Long additionalBackgroundBackground2, Long additionalBackgroundBackground3, Long additionalBackgroundBackground4, Long additionalBackgroundBackground5, Long additionalBackgroundBackground6, Long additionalBackgroundBackground7, Long additionalBackgroundBackground8, Long additionalBackgroundBackground9, Long additionalBackgroundBackground10, Long cleanupForegroundCleanupForeground1Path, Double cleanupForegroundCleanupForeground1BrushRadius, Double cleanupForegroundCleanupForeground1BrushPressure, Long cleanupForegroundCleanupForeground2Path, Double cleanupForegroundCleanupForeground2BrushRadius, Double cleanupForegroundCleanupForeground2BrushPressure, Long cleanupForegroundCleanupForeground3Path, Double cleanupForegroundCleanupForeground3BrushRadius, Double cleanupForegroundCleanupForeground3BrushPressure, Long cleanupForegroundCleanupForeground4Path, Double cleanupForegroundCleanupForeground4BrushRadius, Double cleanupForegroundCleanupForeground4BrushPressure, Long cleanupForegroundCleanupForeground5Path, Double cleanupForegroundCleanupForeground5BrushRadius, Double cleanupForegroundCleanupForeground5BrushPressure, Long cleanupForegroundCleanupForeground6Path, Double cleanupForegroundCleanupForeground6BrushRadius, Double cleanupForegroundCleanupForeground6BrushPressure, Long cleanupForegroundCleanupForeground7Path, Double cleanupForegroundCleanupForeground7BrushRadius, Double cleanupForegroundCleanupForeground7BrushPressure, Long cleanupForegroundCleanupForeground8Path, Double cleanupForegroundCleanupForeground8BrushRadius, Double cleanupForegroundCleanupForeground8BrushPressure, Long cleanupForegroundCleanupForeground9Path, Double cleanupForegroundCleanupForeground9BrushRadius, Double cleanupForegroundCleanupForeground9BrushPressure, Long cleanupForegroundCleanupForeground10Path, Double cleanupForegroundCleanupForeground10BrushRadius, Double cleanupForegroundCleanupForeground10BrushPressure, Long cleanupBackgroundCleanupBackground1Path, Double cleanupBackgroundCleanupBackground1BrushRadius, Double cleanupBackgroundCleanupBackground1BrushPressure, Long cleanupBackgroundCleanupBackground2Path, Double cleanupBackgroundCleanupBackground2BrushRadius, Double cleanupBackgroundCleanupBackground2BrushPressure, Long cleanupBackgroundCleanupBackground3Path, Double cleanupBackgroundCleanupBackground3BrushRadius, Double cleanupBackgroundCleanupBackground3BrushPressure, Long cleanupBackgroundCleanupBackground4Path, Double cleanupBackgroundCleanupBackground4BrushRadius, Double cleanupBackgroundCleanupBackground4BrushPressure, Long cleanupBackgroundCleanupBackground5Path, Double cleanupBackgroundCleanupBackground5BrushRadius, Double cleanupBackgroundCleanupBackground5BrushPressure, Long cleanupBackgroundCleanupBackground6Path, Double cleanupBackgroundCleanupBackground6BrushRadius, Double cleanupBackgroundCleanupBackground6BrushPressure, Long cleanupBackgroundCleanupBackground7Path, Double cleanupBackgroundCleanupBackground7BrushRadius, Double cleanupBackgroundCleanupBackground7BrushPressure, Long cleanupBackgroundCleanupBackground8Path, Double cleanupBackgroundCleanupBackground8BrushRadius, Double cleanupBackgroundCleanupBackground8BrushPressure, Long cleanupBackgroundCleanupBackground9Path, Double cleanupBackgroundCleanupBackground9BrushRadius, Double cleanupBackgroundCleanupBackground9BrushPressure, Long cleanupBackgroundCleanupBackground10Path, Double cleanupBackgroundCleanupBackground10BrushRadius, Double cleanupBackgroundCleanupBackground10BrushPressure, Double singleMaskHighlightRadius, Double edgeThin, Double edgeFeather) {
        this.additionalBackgroundBackground1 = additionalBackgroundBackground1;
        this.additionalBackgroundBackground10 = additionalBackgroundBackground10;
        this.additionalBackgroundBackground2 = additionalBackgroundBackground2;
        this.additionalBackgroundBackground3 = additionalBackgroundBackground3;
        this.additionalBackgroundBackground4 = additionalBackgroundBackground4;
        this.additionalBackgroundBackground5 = additionalBackgroundBackground5;
        this.additionalBackgroundBackground6 = additionalBackgroundBackground6;
        this.additionalBackgroundBackground7 = additionalBackgroundBackground7;
        this.additionalBackgroundBackground8 = additionalBackgroundBackground8;
        this.additionalBackgroundBackground9 = additionalBackgroundBackground9;
        this.additionalForegroundForeground1 = additionalForegroundForeground1;
        this.additionalForegroundForeground10 = additionalForegroundForeground10;
        this.additionalForegroundForeground2 = additionalForegroundForeground2;
        this.additionalForegroundForeground3 = additionalForegroundForeground3;
        this.additionalForegroundForeground4 = additionalForegroundForeground4;
        this.additionalForegroundForeground5 = additionalForegroundForeground5;
        this.additionalForegroundForeground6 = additionalForegroundForeground6;
        this.additionalForegroundForeground7 = additionalForegroundForeground7;
        this.additionalForegroundForeground8 = additionalForegroundForeground8;
        this.additionalForegroundForeground9 = additionalForegroundForeground9;
        this.background = background;
        this.blendWithOriginal = null;
        this.cleanupBackgroundCleanupBackground10BrushPressure = cleanupBackgroundCleanupBackground10BrushPressure;
        this.cleanupBackgroundCleanupBackground10BrushRadius = cleanupBackgroundCleanupBackground10BrushRadius;
        this.cleanupBackgroundCleanupBackground10Path = cleanupBackgroundCleanupBackground10Path;
        this.cleanupBackgroundCleanupBackground1BrushPressure = cleanupBackgroundCleanupBackground1BrushPressure;
        this.cleanupBackgroundCleanupBackground1BrushRadius = cleanupBackgroundCleanupBackground1BrushRadius;
        this.cleanupBackgroundCleanupBackground1Path = cleanupBackgroundCleanupBackground1Path;
        this.cleanupBackgroundCleanupBackground2BrushPressure = cleanupBackgroundCleanupBackground2BrushPressure;
        this.cleanupBackgroundCleanupBackground2BrushRadius = cleanupBackgroundCleanupBackground2BrushRadius;
        this.cleanupBackgroundCleanupBackground2Path = cleanupBackgroundCleanupBackground2Path;
        this.cleanupBackgroundCleanupBackground3BrushPressure = cleanupBackgroundCleanupBackground3BrushPressure;
        this.cleanupBackgroundCleanupBackground3BrushRadius = cleanupBackgroundCleanupBackground3BrushRadius;
        this.cleanupBackgroundCleanupBackground3Path = cleanupBackgroundCleanupBackground3Path;
        this.cleanupBackgroundCleanupBackground4BrushPressure = cleanupBackgroundCleanupBackground4BrushPressure;
        this.cleanupBackgroundCleanupBackground4BrushRadius = cleanupBackgroundCleanupBackground4BrushRadius;
        this.cleanupBackgroundCleanupBackground4Path = cleanupBackgroundCleanupBackground4Path;
        this.cleanupBackgroundCleanupBackground5BrushPressure = cleanupBackgroundCleanupBackground5BrushPressure;
        this.cleanupBackgroundCleanupBackground5BrushRadius = cleanupBackgroundCleanupBackground5BrushRadius;
        this.cleanupBackgroundCleanupBackground5Path = cleanupBackgroundCleanupBackground5Path;
        this.cleanupBackgroundCleanupBackground6BrushPressure = cleanupBackgroundCleanupBackground6BrushPressure;
        this.cleanupBackgroundCleanupBackground6BrushRadius = cleanupBackgroundCleanupBackground6BrushRadius;
        this.cleanupBackgroundCleanupBackground6Path = cleanupBackgroundCleanupBackground6Path;
        this.cleanupBackgroundCleanupBackground7BrushPressure = cleanupBackgroundCleanupBackground7BrushPressure;
        this.cleanupBackgroundCleanupBackground7BrushRadius = cleanupBackgroundCleanupBackground7BrushRadius;
        this.cleanupBackgroundCleanupBackground7Path = cleanupBackgroundCleanupBackground7Path;
        this.cleanupBackgroundCleanupBackground8BrushPressure = cleanupBackgroundCleanupBackground8BrushPressure;
        this.cleanupBackgroundCleanupBackground8BrushRadius = cleanupBackgroundCleanupBackground8BrushRadius;
        this.cleanupBackgroundCleanupBackground8Path = cleanupBackgroundCleanupBackground8Path;
        this.cleanupBackgroundCleanupBackground9BrushPressure = cleanupBackgroundCleanupBackground9BrushPressure;
        this.cleanupBackgroundCleanupBackground9BrushRadius = cleanupBackgroundCleanupBackground9BrushRadius;
        this.cleanupBackgroundCleanupBackground9Path = cleanupBackgroundCleanupBackground9Path;
        this.cleanupForegroundCleanupForeground10BrushPressure = cleanupForegroundCleanupForeground10BrushPressure;
        this.cleanupForegroundCleanupForeground10BrushRadius = cleanupForegroundCleanupForeground10BrushRadius;
        this.cleanupForegroundCleanupForeground10Path = cleanupForegroundCleanupForeground10Path;
        this.cleanupForegroundCleanupForeground1BrushPressure = cleanupForegroundCleanupForeground1BrushPressure;
        this.cleanupForegroundCleanupForeground1BrushRadius = cleanupForegroundCleanupForeground1BrushRadius;
        this.cleanupForegroundCleanupForeground1Path = cleanupForegroundCleanupForeground1Path;
        this.cleanupForegroundCleanupForeground2BrushPressure = cleanupForegroundCleanupForeground2BrushPressure;
        this.cleanupForegroundCleanupForeground2BrushRadius = cleanupForegroundCleanupForeground2BrushRadius;
        this.cleanupForegroundCleanupForeground2Path = cleanupForegroundCleanupForeground2Path;
        this.cleanupForegroundCleanupForeground3BrushPressure = cleanupForegroundCleanupForeground3BrushPressure;
        this.cleanupForegroundCleanupForeground3BrushRadius = cleanupForegroundCleanupForeground3BrushRadius;
        this.cleanupForegroundCleanupForeground3Path = cleanupForegroundCleanupForeground3Path;
        this.cleanupForegroundCleanupForeground4BrushPressure = cleanupForegroundCleanupForeground4BrushPressure;
        this.cleanupForegroundCleanupForeground4BrushRadius = cleanupForegroundCleanupForeground4BrushRadius;
        this.cleanupForegroundCleanupForeground4Path = cleanupForegroundCleanupForeground4Path;
        this.cleanupForegroundCleanupForeground5BrushPressure = cleanupForegroundCleanupForeground5BrushPressure;
        this.cleanupForegroundCleanupForeground5BrushRadius = cleanupForegroundCleanupForeground5BrushRadius;
        this.cleanupForegroundCleanupForeground5Path = cleanupForegroundCleanupForeground5Path;
        this.cleanupForegroundCleanupForeground6BrushPressure = cleanupForegroundCleanupForeground6BrushPressure;
        this.cleanupForegroundCleanupForeground6BrushRadius = cleanupForegroundCleanupForeground6BrushRadius;
        this.cleanupForegroundCleanupForeground6Path = cleanupForegroundCleanupForeground6Path;
        this.cleanupForegroundCleanupForeground7BrushPressure = cleanupForegroundCleanupForeground7BrushPressure;
        this.cleanupForegroundCleanupForeground7BrushRadius = cleanupForegroundCleanupForeground7BrushRadius;
        this.cleanupForegroundCleanupForeground7Path = cleanupForegroundCleanupForeground7Path;
        this.cleanupForegroundCleanupForeground8BrushPressure = cleanupForegroundCleanupForeground8BrushPressure;
        this.cleanupForegroundCleanupForeground8BrushRadius = cleanupForegroundCleanupForeground8BrushRadius;
        this.cleanupForegroundCleanupForeground8Path = cleanupForegroundCleanupForeground8Path;
        this.cleanupForegroundCleanupForeground9BrushPressure = cleanupForegroundCleanupForeground9BrushPressure;
        this.cleanupForegroundCleanupForeground9BrushRadius = cleanupForegroundCleanupForeground9BrushRadius;
        this.cleanupForegroundCleanupForeground9Path = cleanupForegroundCleanupForeground9Path;
        this.edgeFeather = edgeFeather;
        this.edgeThin = edgeThin;
        this.edgeThreshold = null;
        this.foreground = foreground;
        this.invertExtraction = null;
        this.singleMaskHighlightRadius = singleMaskHighlightRadius;
    }

    /**
     * Creates options for `CreateInnerOuterKeyOptions` with positional values.
     */
    public CreateInnerOuterKeyOptions(Long foreground, Long additionalForegroundForeground1, Long additionalForegroundForeground2, Long additionalForegroundForeground3, Long additionalForegroundForeground4, Long additionalForegroundForeground5, Long additionalForegroundForeground6, Long additionalForegroundForeground7, Long additionalForegroundForeground8, Long additionalForegroundForeground9, Long additionalForegroundForeground10, Long background, Long additionalBackgroundBackground1, Long additionalBackgroundBackground2, Long additionalBackgroundBackground3, Long additionalBackgroundBackground4, Long additionalBackgroundBackground5, Long additionalBackgroundBackground6, Long additionalBackgroundBackground7, Long additionalBackgroundBackground8, Long additionalBackgroundBackground9, Long additionalBackgroundBackground10, Long cleanupForegroundCleanupForeground1Path, Double cleanupForegroundCleanupForeground1BrushRadius, Double cleanupForegroundCleanupForeground1BrushPressure, Long cleanupForegroundCleanupForeground2Path, Double cleanupForegroundCleanupForeground2BrushRadius, Double cleanupForegroundCleanupForeground2BrushPressure, Long cleanupForegroundCleanupForeground3Path, Double cleanupForegroundCleanupForeground3BrushRadius, Double cleanupForegroundCleanupForeground3BrushPressure, Long cleanupForegroundCleanupForeground4Path, Double cleanupForegroundCleanupForeground4BrushRadius, Double cleanupForegroundCleanupForeground4BrushPressure, Long cleanupForegroundCleanupForeground5Path, Double cleanupForegroundCleanupForeground5BrushRadius, Double cleanupForegroundCleanupForeground5BrushPressure, Long cleanupForegroundCleanupForeground6Path, Double cleanupForegroundCleanupForeground6BrushRadius, Double cleanupForegroundCleanupForeground6BrushPressure, Long cleanupForegroundCleanupForeground7Path, Double cleanupForegroundCleanupForeground7BrushRadius, Double cleanupForegroundCleanupForeground7BrushPressure, Long cleanupForegroundCleanupForeground8Path, Double cleanupForegroundCleanupForeground8BrushRadius, Double cleanupForegroundCleanupForeground8BrushPressure, Long cleanupForegroundCleanupForeground9Path, Double cleanupForegroundCleanupForeground9BrushRadius, Double cleanupForegroundCleanupForeground9BrushPressure, Long cleanupForegroundCleanupForeground10Path, Double cleanupForegroundCleanupForeground10BrushRadius, Double cleanupForegroundCleanupForeground10BrushPressure, Long cleanupBackgroundCleanupBackground1Path, Double cleanupBackgroundCleanupBackground1BrushRadius, Double cleanupBackgroundCleanupBackground1BrushPressure, Long cleanupBackgroundCleanupBackground2Path, Double cleanupBackgroundCleanupBackground2BrushRadius, Double cleanupBackgroundCleanupBackground2BrushPressure, Long cleanupBackgroundCleanupBackground3Path, Double cleanupBackgroundCleanupBackground3BrushRadius, Double cleanupBackgroundCleanupBackground3BrushPressure, Long cleanupBackgroundCleanupBackground4Path, Double cleanupBackgroundCleanupBackground4BrushRadius, Double cleanupBackgroundCleanupBackground4BrushPressure, Long cleanupBackgroundCleanupBackground5Path, Double cleanupBackgroundCleanupBackground5BrushRadius, Double cleanupBackgroundCleanupBackground5BrushPressure, Long cleanupBackgroundCleanupBackground6Path, Double cleanupBackgroundCleanupBackground6BrushRadius, Double cleanupBackgroundCleanupBackground6BrushPressure, Long cleanupBackgroundCleanupBackground7Path, Double cleanupBackgroundCleanupBackground7BrushRadius, Double cleanupBackgroundCleanupBackground7BrushPressure, Long cleanupBackgroundCleanupBackground8Path, Double cleanupBackgroundCleanupBackground8BrushRadius, Double cleanupBackgroundCleanupBackground8BrushPressure, Long cleanupBackgroundCleanupBackground9Path, Double cleanupBackgroundCleanupBackground9BrushRadius, Double cleanupBackgroundCleanupBackground9BrushPressure, Long cleanupBackgroundCleanupBackground10Path, Double cleanupBackgroundCleanupBackground10BrushRadius, Double cleanupBackgroundCleanupBackground10BrushPressure, Double singleMaskHighlightRadius, Double edgeThin, Double edgeFeather, Double edgeThreshold) {
        this.additionalBackgroundBackground1 = additionalBackgroundBackground1;
        this.additionalBackgroundBackground10 = additionalBackgroundBackground10;
        this.additionalBackgroundBackground2 = additionalBackgroundBackground2;
        this.additionalBackgroundBackground3 = additionalBackgroundBackground3;
        this.additionalBackgroundBackground4 = additionalBackgroundBackground4;
        this.additionalBackgroundBackground5 = additionalBackgroundBackground5;
        this.additionalBackgroundBackground6 = additionalBackgroundBackground6;
        this.additionalBackgroundBackground7 = additionalBackgroundBackground7;
        this.additionalBackgroundBackground8 = additionalBackgroundBackground8;
        this.additionalBackgroundBackground9 = additionalBackgroundBackground9;
        this.additionalForegroundForeground1 = additionalForegroundForeground1;
        this.additionalForegroundForeground10 = additionalForegroundForeground10;
        this.additionalForegroundForeground2 = additionalForegroundForeground2;
        this.additionalForegroundForeground3 = additionalForegroundForeground3;
        this.additionalForegroundForeground4 = additionalForegroundForeground4;
        this.additionalForegroundForeground5 = additionalForegroundForeground5;
        this.additionalForegroundForeground6 = additionalForegroundForeground6;
        this.additionalForegroundForeground7 = additionalForegroundForeground7;
        this.additionalForegroundForeground8 = additionalForegroundForeground8;
        this.additionalForegroundForeground9 = additionalForegroundForeground9;
        this.background = background;
        this.blendWithOriginal = null;
        this.cleanupBackgroundCleanupBackground10BrushPressure = cleanupBackgroundCleanupBackground10BrushPressure;
        this.cleanupBackgroundCleanupBackground10BrushRadius = cleanupBackgroundCleanupBackground10BrushRadius;
        this.cleanupBackgroundCleanupBackground10Path = cleanupBackgroundCleanupBackground10Path;
        this.cleanupBackgroundCleanupBackground1BrushPressure = cleanupBackgroundCleanupBackground1BrushPressure;
        this.cleanupBackgroundCleanupBackground1BrushRadius = cleanupBackgroundCleanupBackground1BrushRadius;
        this.cleanupBackgroundCleanupBackground1Path = cleanupBackgroundCleanupBackground1Path;
        this.cleanupBackgroundCleanupBackground2BrushPressure = cleanupBackgroundCleanupBackground2BrushPressure;
        this.cleanupBackgroundCleanupBackground2BrushRadius = cleanupBackgroundCleanupBackground2BrushRadius;
        this.cleanupBackgroundCleanupBackground2Path = cleanupBackgroundCleanupBackground2Path;
        this.cleanupBackgroundCleanupBackground3BrushPressure = cleanupBackgroundCleanupBackground3BrushPressure;
        this.cleanupBackgroundCleanupBackground3BrushRadius = cleanupBackgroundCleanupBackground3BrushRadius;
        this.cleanupBackgroundCleanupBackground3Path = cleanupBackgroundCleanupBackground3Path;
        this.cleanupBackgroundCleanupBackground4BrushPressure = cleanupBackgroundCleanupBackground4BrushPressure;
        this.cleanupBackgroundCleanupBackground4BrushRadius = cleanupBackgroundCleanupBackground4BrushRadius;
        this.cleanupBackgroundCleanupBackground4Path = cleanupBackgroundCleanupBackground4Path;
        this.cleanupBackgroundCleanupBackground5BrushPressure = cleanupBackgroundCleanupBackground5BrushPressure;
        this.cleanupBackgroundCleanupBackground5BrushRadius = cleanupBackgroundCleanupBackground5BrushRadius;
        this.cleanupBackgroundCleanupBackground5Path = cleanupBackgroundCleanupBackground5Path;
        this.cleanupBackgroundCleanupBackground6BrushPressure = cleanupBackgroundCleanupBackground6BrushPressure;
        this.cleanupBackgroundCleanupBackground6BrushRadius = cleanupBackgroundCleanupBackground6BrushRadius;
        this.cleanupBackgroundCleanupBackground6Path = cleanupBackgroundCleanupBackground6Path;
        this.cleanupBackgroundCleanupBackground7BrushPressure = cleanupBackgroundCleanupBackground7BrushPressure;
        this.cleanupBackgroundCleanupBackground7BrushRadius = cleanupBackgroundCleanupBackground7BrushRadius;
        this.cleanupBackgroundCleanupBackground7Path = cleanupBackgroundCleanupBackground7Path;
        this.cleanupBackgroundCleanupBackground8BrushPressure = cleanupBackgroundCleanupBackground8BrushPressure;
        this.cleanupBackgroundCleanupBackground8BrushRadius = cleanupBackgroundCleanupBackground8BrushRadius;
        this.cleanupBackgroundCleanupBackground8Path = cleanupBackgroundCleanupBackground8Path;
        this.cleanupBackgroundCleanupBackground9BrushPressure = cleanupBackgroundCleanupBackground9BrushPressure;
        this.cleanupBackgroundCleanupBackground9BrushRadius = cleanupBackgroundCleanupBackground9BrushRadius;
        this.cleanupBackgroundCleanupBackground9Path = cleanupBackgroundCleanupBackground9Path;
        this.cleanupForegroundCleanupForeground10BrushPressure = cleanupForegroundCleanupForeground10BrushPressure;
        this.cleanupForegroundCleanupForeground10BrushRadius = cleanupForegroundCleanupForeground10BrushRadius;
        this.cleanupForegroundCleanupForeground10Path = cleanupForegroundCleanupForeground10Path;
        this.cleanupForegroundCleanupForeground1BrushPressure = cleanupForegroundCleanupForeground1BrushPressure;
        this.cleanupForegroundCleanupForeground1BrushRadius = cleanupForegroundCleanupForeground1BrushRadius;
        this.cleanupForegroundCleanupForeground1Path = cleanupForegroundCleanupForeground1Path;
        this.cleanupForegroundCleanupForeground2BrushPressure = cleanupForegroundCleanupForeground2BrushPressure;
        this.cleanupForegroundCleanupForeground2BrushRadius = cleanupForegroundCleanupForeground2BrushRadius;
        this.cleanupForegroundCleanupForeground2Path = cleanupForegroundCleanupForeground2Path;
        this.cleanupForegroundCleanupForeground3BrushPressure = cleanupForegroundCleanupForeground3BrushPressure;
        this.cleanupForegroundCleanupForeground3BrushRadius = cleanupForegroundCleanupForeground3BrushRadius;
        this.cleanupForegroundCleanupForeground3Path = cleanupForegroundCleanupForeground3Path;
        this.cleanupForegroundCleanupForeground4BrushPressure = cleanupForegroundCleanupForeground4BrushPressure;
        this.cleanupForegroundCleanupForeground4BrushRadius = cleanupForegroundCleanupForeground4BrushRadius;
        this.cleanupForegroundCleanupForeground4Path = cleanupForegroundCleanupForeground4Path;
        this.cleanupForegroundCleanupForeground5BrushPressure = cleanupForegroundCleanupForeground5BrushPressure;
        this.cleanupForegroundCleanupForeground5BrushRadius = cleanupForegroundCleanupForeground5BrushRadius;
        this.cleanupForegroundCleanupForeground5Path = cleanupForegroundCleanupForeground5Path;
        this.cleanupForegroundCleanupForeground6BrushPressure = cleanupForegroundCleanupForeground6BrushPressure;
        this.cleanupForegroundCleanupForeground6BrushRadius = cleanupForegroundCleanupForeground6BrushRadius;
        this.cleanupForegroundCleanupForeground6Path = cleanupForegroundCleanupForeground6Path;
        this.cleanupForegroundCleanupForeground7BrushPressure = cleanupForegroundCleanupForeground7BrushPressure;
        this.cleanupForegroundCleanupForeground7BrushRadius = cleanupForegroundCleanupForeground7BrushRadius;
        this.cleanupForegroundCleanupForeground7Path = cleanupForegroundCleanupForeground7Path;
        this.cleanupForegroundCleanupForeground8BrushPressure = cleanupForegroundCleanupForeground8BrushPressure;
        this.cleanupForegroundCleanupForeground8BrushRadius = cleanupForegroundCleanupForeground8BrushRadius;
        this.cleanupForegroundCleanupForeground8Path = cleanupForegroundCleanupForeground8Path;
        this.cleanupForegroundCleanupForeground9BrushPressure = cleanupForegroundCleanupForeground9BrushPressure;
        this.cleanupForegroundCleanupForeground9BrushRadius = cleanupForegroundCleanupForeground9BrushRadius;
        this.cleanupForegroundCleanupForeground9Path = cleanupForegroundCleanupForeground9Path;
        this.edgeFeather = edgeFeather;
        this.edgeThin = edgeThin;
        this.edgeThreshold = edgeThreshold;
        this.foreground = foreground;
        this.invertExtraction = null;
        this.singleMaskHighlightRadius = singleMaskHighlightRadius;
    }

    /**
     * Creates options for `CreateInnerOuterKeyOptions` with positional values.
     */
    public CreateInnerOuterKeyOptions(Long foreground, Long additionalForegroundForeground1, Long additionalForegroundForeground2, Long additionalForegroundForeground3, Long additionalForegroundForeground4, Long additionalForegroundForeground5, Long additionalForegroundForeground6, Long additionalForegroundForeground7, Long additionalForegroundForeground8, Long additionalForegroundForeground9, Long additionalForegroundForeground10, Long background, Long additionalBackgroundBackground1, Long additionalBackgroundBackground2, Long additionalBackgroundBackground3, Long additionalBackgroundBackground4, Long additionalBackgroundBackground5, Long additionalBackgroundBackground6, Long additionalBackgroundBackground7, Long additionalBackgroundBackground8, Long additionalBackgroundBackground9, Long additionalBackgroundBackground10, Long cleanupForegroundCleanupForeground1Path, Double cleanupForegroundCleanupForeground1BrushRadius, Double cleanupForegroundCleanupForeground1BrushPressure, Long cleanupForegroundCleanupForeground2Path, Double cleanupForegroundCleanupForeground2BrushRadius, Double cleanupForegroundCleanupForeground2BrushPressure, Long cleanupForegroundCleanupForeground3Path, Double cleanupForegroundCleanupForeground3BrushRadius, Double cleanupForegroundCleanupForeground3BrushPressure, Long cleanupForegroundCleanupForeground4Path, Double cleanupForegroundCleanupForeground4BrushRadius, Double cleanupForegroundCleanupForeground4BrushPressure, Long cleanupForegroundCleanupForeground5Path, Double cleanupForegroundCleanupForeground5BrushRadius, Double cleanupForegroundCleanupForeground5BrushPressure, Long cleanupForegroundCleanupForeground6Path, Double cleanupForegroundCleanupForeground6BrushRadius, Double cleanupForegroundCleanupForeground6BrushPressure, Long cleanupForegroundCleanupForeground7Path, Double cleanupForegroundCleanupForeground7BrushRadius, Double cleanupForegroundCleanupForeground7BrushPressure, Long cleanupForegroundCleanupForeground8Path, Double cleanupForegroundCleanupForeground8BrushRadius, Double cleanupForegroundCleanupForeground8BrushPressure, Long cleanupForegroundCleanupForeground9Path, Double cleanupForegroundCleanupForeground9BrushRadius, Double cleanupForegroundCleanupForeground9BrushPressure, Long cleanupForegroundCleanupForeground10Path, Double cleanupForegroundCleanupForeground10BrushRadius, Double cleanupForegroundCleanupForeground10BrushPressure, Long cleanupBackgroundCleanupBackground1Path, Double cleanupBackgroundCleanupBackground1BrushRadius, Double cleanupBackgroundCleanupBackground1BrushPressure, Long cleanupBackgroundCleanupBackground2Path, Double cleanupBackgroundCleanupBackground2BrushRadius, Double cleanupBackgroundCleanupBackground2BrushPressure, Long cleanupBackgroundCleanupBackground3Path, Double cleanupBackgroundCleanupBackground3BrushRadius, Double cleanupBackgroundCleanupBackground3BrushPressure, Long cleanupBackgroundCleanupBackground4Path, Double cleanupBackgroundCleanupBackground4BrushRadius, Double cleanupBackgroundCleanupBackground4BrushPressure, Long cleanupBackgroundCleanupBackground5Path, Double cleanupBackgroundCleanupBackground5BrushRadius, Double cleanupBackgroundCleanupBackground5BrushPressure, Long cleanupBackgroundCleanupBackground6Path, Double cleanupBackgroundCleanupBackground6BrushRadius, Double cleanupBackgroundCleanupBackground6BrushPressure, Long cleanupBackgroundCleanupBackground7Path, Double cleanupBackgroundCleanupBackground7BrushRadius, Double cleanupBackgroundCleanupBackground7BrushPressure, Long cleanupBackgroundCleanupBackground8Path, Double cleanupBackgroundCleanupBackground8BrushRadius, Double cleanupBackgroundCleanupBackground8BrushPressure, Long cleanupBackgroundCleanupBackground9Path, Double cleanupBackgroundCleanupBackground9BrushRadius, Double cleanupBackgroundCleanupBackground9BrushPressure, Long cleanupBackgroundCleanupBackground10Path, Double cleanupBackgroundCleanupBackground10BrushRadius, Double cleanupBackgroundCleanupBackground10BrushPressure, Double singleMaskHighlightRadius, Double edgeThin, Double edgeFeather, Double edgeThreshold, Boolean invertExtraction) {
        this.additionalBackgroundBackground1 = additionalBackgroundBackground1;
        this.additionalBackgroundBackground10 = additionalBackgroundBackground10;
        this.additionalBackgroundBackground2 = additionalBackgroundBackground2;
        this.additionalBackgroundBackground3 = additionalBackgroundBackground3;
        this.additionalBackgroundBackground4 = additionalBackgroundBackground4;
        this.additionalBackgroundBackground5 = additionalBackgroundBackground5;
        this.additionalBackgroundBackground6 = additionalBackgroundBackground6;
        this.additionalBackgroundBackground7 = additionalBackgroundBackground7;
        this.additionalBackgroundBackground8 = additionalBackgroundBackground8;
        this.additionalBackgroundBackground9 = additionalBackgroundBackground9;
        this.additionalForegroundForeground1 = additionalForegroundForeground1;
        this.additionalForegroundForeground10 = additionalForegroundForeground10;
        this.additionalForegroundForeground2 = additionalForegroundForeground2;
        this.additionalForegroundForeground3 = additionalForegroundForeground3;
        this.additionalForegroundForeground4 = additionalForegroundForeground4;
        this.additionalForegroundForeground5 = additionalForegroundForeground5;
        this.additionalForegroundForeground6 = additionalForegroundForeground6;
        this.additionalForegroundForeground7 = additionalForegroundForeground7;
        this.additionalForegroundForeground8 = additionalForegroundForeground8;
        this.additionalForegroundForeground9 = additionalForegroundForeground9;
        this.background = background;
        this.blendWithOriginal = null;
        this.cleanupBackgroundCleanupBackground10BrushPressure = cleanupBackgroundCleanupBackground10BrushPressure;
        this.cleanupBackgroundCleanupBackground10BrushRadius = cleanupBackgroundCleanupBackground10BrushRadius;
        this.cleanupBackgroundCleanupBackground10Path = cleanupBackgroundCleanupBackground10Path;
        this.cleanupBackgroundCleanupBackground1BrushPressure = cleanupBackgroundCleanupBackground1BrushPressure;
        this.cleanupBackgroundCleanupBackground1BrushRadius = cleanupBackgroundCleanupBackground1BrushRadius;
        this.cleanupBackgroundCleanupBackground1Path = cleanupBackgroundCleanupBackground1Path;
        this.cleanupBackgroundCleanupBackground2BrushPressure = cleanupBackgroundCleanupBackground2BrushPressure;
        this.cleanupBackgroundCleanupBackground2BrushRadius = cleanupBackgroundCleanupBackground2BrushRadius;
        this.cleanupBackgroundCleanupBackground2Path = cleanupBackgroundCleanupBackground2Path;
        this.cleanupBackgroundCleanupBackground3BrushPressure = cleanupBackgroundCleanupBackground3BrushPressure;
        this.cleanupBackgroundCleanupBackground3BrushRadius = cleanupBackgroundCleanupBackground3BrushRadius;
        this.cleanupBackgroundCleanupBackground3Path = cleanupBackgroundCleanupBackground3Path;
        this.cleanupBackgroundCleanupBackground4BrushPressure = cleanupBackgroundCleanupBackground4BrushPressure;
        this.cleanupBackgroundCleanupBackground4BrushRadius = cleanupBackgroundCleanupBackground4BrushRadius;
        this.cleanupBackgroundCleanupBackground4Path = cleanupBackgroundCleanupBackground4Path;
        this.cleanupBackgroundCleanupBackground5BrushPressure = cleanupBackgroundCleanupBackground5BrushPressure;
        this.cleanupBackgroundCleanupBackground5BrushRadius = cleanupBackgroundCleanupBackground5BrushRadius;
        this.cleanupBackgroundCleanupBackground5Path = cleanupBackgroundCleanupBackground5Path;
        this.cleanupBackgroundCleanupBackground6BrushPressure = cleanupBackgroundCleanupBackground6BrushPressure;
        this.cleanupBackgroundCleanupBackground6BrushRadius = cleanupBackgroundCleanupBackground6BrushRadius;
        this.cleanupBackgroundCleanupBackground6Path = cleanupBackgroundCleanupBackground6Path;
        this.cleanupBackgroundCleanupBackground7BrushPressure = cleanupBackgroundCleanupBackground7BrushPressure;
        this.cleanupBackgroundCleanupBackground7BrushRadius = cleanupBackgroundCleanupBackground7BrushRadius;
        this.cleanupBackgroundCleanupBackground7Path = cleanupBackgroundCleanupBackground7Path;
        this.cleanupBackgroundCleanupBackground8BrushPressure = cleanupBackgroundCleanupBackground8BrushPressure;
        this.cleanupBackgroundCleanupBackground8BrushRadius = cleanupBackgroundCleanupBackground8BrushRadius;
        this.cleanupBackgroundCleanupBackground8Path = cleanupBackgroundCleanupBackground8Path;
        this.cleanupBackgroundCleanupBackground9BrushPressure = cleanupBackgroundCleanupBackground9BrushPressure;
        this.cleanupBackgroundCleanupBackground9BrushRadius = cleanupBackgroundCleanupBackground9BrushRadius;
        this.cleanupBackgroundCleanupBackground9Path = cleanupBackgroundCleanupBackground9Path;
        this.cleanupForegroundCleanupForeground10BrushPressure = cleanupForegroundCleanupForeground10BrushPressure;
        this.cleanupForegroundCleanupForeground10BrushRadius = cleanupForegroundCleanupForeground10BrushRadius;
        this.cleanupForegroundCleanupForeground10Path = cleanupForegroundCleanupForeground10Path;
        this.cleanupForegroundCleanupForeground1BrushPressure = cleanupForegroundCleanupForeground1BrushPressure;
        this.cleanupForegroundCleanupForeground1BrushRadius = cleanupForegroundCleanupForeground1BrushRadius;
        this.cleanupForegroundCleanupForeground1Path = cleanupForegroundCleanupForeground1Path;
        this.cleanupForegroundCleanupForeground2BrushPressure = cleanupForegroundCleanupForeground2BrushPressure;
        this.cleanupForegroundCleanupForeground2BrushRadius = cleanupForegroundCleanupForeground2BrushRadius;
        this.cleanupForegroundCleanupForeground2Path = cleanupForegroundCleanupForeground2Path;
        this.cleanupForegroundCleanupForeground3BrushPressure = cleanupForegroundCleanupForeground3BrushPressure;
        this.cleanupForegroundCleanupForeground3BrushRadius = cleanupForegroundCleanupForeground3BrushRadius;
        this.cleanupForegroundCleanupForeground3Path = cleanupForegroundCleanupForeground3Path;
        this.cleanupForegroundCleanupForeground4BrushPressure = cleanupForegroundCleanupForeground4BrushPressure;
        this.cleanupForegroundCleanupForeground4BrushRadius = cleanupForegroundCleanupForeground4BrushRadius;
        this.cleanupForegroundCleanupForeground4Path = cleanupForegroundCleanupForeground4Path;
        this.cleanupForegroundCleanupForeground5BrushPressure = cleanupForegroundCleanupForeground5BrushPressure;
        this.cleanupForegroundCleanupForeground5BrushRadius = cleanupForegroundCleanupForeground5BrushRadius;
        this.cleanupForegroundCleanupForeground5Path = cleanupForegroundCleanupForeground5Path;
        this.cleanupForegroundCleanupForeground6BrushPressure = cleanupForegroundCleanupForeground6BrushPressure;
        this.cleanupForegroundCleanupForeground6BrushRadius = cleanupForegroundCleanupForeground6BrushRadius;
        this.cleanupForegroundCleanupForeground6Path = cleanupForegroundCleanupForeground6Path;
        this.cleanupForegroundCleanupForeground7BrushPressure = cleanupForegroundCleanupForeground7BrushPressure;
        this.cleanupForegroundCleanupForeground7BrushRadius = cleanupForegroundCleanupForeground7BrushRadius;
        this.cleanupForegroundCleanupForeground7Path = cleanupForegroundCleanupForeground7Path;
        this.cleanupForegroundCleanupForeground8BrushPressure = cleanupForegroundCleanupForeground8BrushPressure;
        this.cleanupForegroundCleanupForeground8BrushRadius = cleanupForegroundCleanupForeground8BrushRadius;
        this.cleanupForegroundCleanupForeground8Path = cleanupForegroundCleanupForeground8Path;
        this.cleanupForegroundCleanupForeground9BrushPressure = cleanupForegroundCleanupForeground9BrushPressure;
        this.cleanupForegroundCleanupForeground9BrushRadius = cleanupForegroundCleanupForeground9BrushRadius;
        this.cleanupForegroundCleanupForeground9Path = cleanupForegroundCleanupForeground9Path;
        this.edgeFeather = edgeFeather;
        this.edgeThin = edgeThin;
        this.edgeThreshold = edgeThreshold;
        this.foreground = foreground;
        this.invertExtraction = invertExtraction;
        this.singleMaskHighlightRadius = singleMaskHighlightRadius;
    }

    /**
     * Creates options for `CreateInnerOuterKeyOptions` with positional values.
     */
    public CreateInnerOuterKeyOptions(Long foreground, Long additionalForegroundForeground1, Long additionalForegroundForeground2, Long additionalForegroundForeground3, Long additionalForegroundForeground4, Long additionalForegroundForeground5, Long additionalForegroundForeground6, Long additionalForegroundForeground7, Long additionalForegroundForeground8, Long additionalForegroundForeground9, Long additionalForegroundForeground10, Long background, Long additionalBackgroundBackground1, Long additionalBackgroundBackground2, Long additionalBackgroundBackground3, Long additionalBackgroundBackground4, Long additionalBackgroundBackground5, Long additionalBackgroundBackground6, Long additionalBackgroundBackground7, Long additionalBackgroundBackground8, Long additionalBackgroundBackground9, Long additionalBackgroundBackground10, Long cleanupForegroundCleanupForeground1Path, Double cleanupForegroundCleanupForeground1BrushRadius, Double cleanupForegroundCleanupForeground1BrushPressure, Long cleanupForegroundCleanupForeground2Path, Double cleanupForegroundCleanupForeground2BrushRadius, Double cleanupForegroundCleanupForeground2BrushPressure, Long cleanupForegroundCleanupForeground3Path, Double cleanupForegroundCleanupForeground3BrushRadius, Double cleanupForegroundCleanupForeground3BrushPressure, Long cleanupForegroundCleanupForeground4Path, Double cleanupForegroundCleanupForeground4BrushRadius, Double cleanupForegroundCleanupForeground4BrushPressure, Long cleanupForegroundCleanupForeground5Path, Double cleanupForegroundCleanupForeground5BrushRadius, Double cleanupForegroundCleanupForeground5BrushPressure, Long cleanupForegroundCleanupForeground6Path, Double cleanupForegroundCleanupForeground6BrushRadius, Double cleanupForegroundCleanupForeground6BrushPressure, Long cleanupForegroundCleanupForeground7Path, Double cleanupForegroundCleanupForeground7BrushRadius, Double cleanupForegroundCleanupForeground7BrushPressure, Long cleanupForegroundCleanupForeground8Path, Double cleanupForegroundCleanupForeground8BrushRadius, Double cleanupForegroundCleanupForeground8BrushPressure, Long cleanupForegroundCleanupForeground9Path, Double cleanupForegroundCleanupForeground9BrushRadius, Double cleanupForegroundCleanupForeground9BrushPressure, Long cleanupForegroundCleanupForeground10Path, Double cleanupForegroundCleanupForeground10BrushRadius, Double cleanupForegroundCleanupForeground10BrushPressure, Long cleanupBackgroundCleanupBackground1Path, Double cleanupBackgroundCleanupBackground1BrushRadius, Double cleanupBackgroundCleanupBackground1BrushPressure, Long cleanupBackgroundCleanupBackground2Path, Double cleanupBackgroundCleanupBackground2BrushRadius, Double cleanupBackgroundCleanupBackground2BrushPressure, Long cleanupBackgroundCleanupBackground3Path, Double cleanupBackgroundCleanupBackground3BrushRadius, Double cleanupBackgroundCleanupBackground3BrushPressure, Long cleanupBackgroundCleanupBackground4Path, Double cleanupBackgroundCleanupBackground4BrushRadius, Double cleanupBackgroundCleanupBackground4BrushPressure, Long cleanupBackgroundCleanupBackground5Path, Double cleanupBackgroundCleanupBackground5BrushRadius, Double cleanupBackgroundCleanupBackground5BrushPressure, Long cleanupBackgroundCleanupBackground6Path, Double cleanupBackgroundCleanupBackground6BrushRadius, Double cleanupBackgroundCleanupBackground6BrushPressure, Long cleanupBackgroundCleanupBackground7Path, Double cleanupBackgroundCleanupBackground7BrushRadius, Double cleanupBackgroundCleanupBackground7BrushPressure, Long cleanupBackgroundCleanupBackground8Path, Double cleanupBackgroundCleanupBackground8BrushRadius, Double cleanupBackgroundCleanupBackground8BrushPressure, Long cleanupBackgroundCleanupBackground9Path, Double cleanupBackgroundCleanupBackground9BrushRadius, Double cleanupBackgroundCleanupBackground9BrushPressure, Long cleanupBackgroundCleanupBackground10Path, Double cleanupBackgroundCleanupBackground10BrushRadius, Double cleanupBackgroundCleanupBackground10BrushPressure, Double singleMaskHighlightRadius, Double edgeThin, Double edgeFeather, Double edgeThreshold, Boolean invertExtraction, Double blendWithOriginal) {
        this.additionalBackgroundBackground1 = additionalBackgroundBackground1;
        this.additionalBackgroundBackground10 = additionalBackgroundBackground10;
        this.additionalBackgroundBackground2 = additionalBackgroundBackground2;
        this.additionalBackgroundBackground3 = additionalBackgroundBackground3;
        this.additionalBackgroundBackground4 = additionalBackgroundBackground4;
        this.additionalBackgroundBackground5 = additionalBackgroundBackground5;
        this.additionalBackgroundBackground6 = additionalBackgroundBackground6;
        this.additionalBackgroundBackground7 = additionalBackgroundBackground7;
        this.additionalBackgroundBackground8 = additionalBackgroundBackground8;
        this.additionalBackgroundBackground9 = additionalBackgroundBackground9;
        this.additionalForegroundForeground1 = additionalForegroundForeground1;
        this.additionalForegroundForeground10 = additionalForegroundForeground10;
        this.additionalForegroundForeground2 = additionalForegroundForeground2;
        this.additionalForegroundForeground3 = additionalForegroundForeground3;
        this.additionalForegroundForeground4 = additionalForegroundForeground4;
        this.additionalForegroundForeground5 = additionalForegroundForeground5;
        this.additionalForegroundForeground6 = additionalForegroundForeground6;
        this.additionalForegroundForeground7 = additionalForegroundForeground7;
        this.additionalForegroundForeground8 = additionalForegroundForeground8;
        this.additionalForegroundForeground9 = additionalForegroundForeground9;
        this.background = background;
        this.blendWithOriginal = blendWithOriginal;
        this.cleanupBackgroundCleanupBackground10BrushPressure = cleanupBackgroundCleanupBackground10BrushPressure;
        this.cleanupBackgroundCleanupBackground10BrushRadius = cleanupBackgroundCleanupBackground10BrushRadius;
        this.cleanupBackgroundCleanupBackground10Path = cleanupBackgroundCleanupBackground10Path;
        this.cleanupBackgroundCleanupBackground1BrushPressure = cleanupBackgroundCleanupBackground1BrushPressure;
        this.cleanupBackgroundCleanupBackground1BrushRadius = cleanupBackgroundCleanupBackground1BrushRadius;
        this.cleanupBackgroundCleanupBackground1Path = cleanupBackgroundCleanupBackground1Path;
        this.cleanupBackgroundCleanupBackground2BrushPressure = cleanupBackgroundCleanupBackground2BrushPressure;
        this.cleanupBackgroundCleanupBackground2BrushRadius = cleanupBackgroundCleanupBackground2BrushRadius;
        this.cleanupBackgroundCleanupBackground2Path = cleanupBackgroundCleanupBackground2Path;
        this.cleanupBackgroundCleanupBackground3BrushPressure = cleanupBackgroundCleanupBackground3BrushPressure;
        this.cleanupBackgroundCleanupBackground3BrushRadius = cleanupBackgroundCleanupBackground3BrushRadius;
        this.cleanupBackgroundCleanupBackground3Path = cleanupBackgroundCleanupBackground3Path;
        this.cleanupBackgroundCleanupBackground4BrushPressure = cleanupBackgroundCleanupBackground4BrushPressure;
        this.cleanupBackgroundCleanupBackground4BrushRadius = cleanupBackgroundCleanupBackground4BrushRadius;
        this.cleanupBackgroundCleanupBackground4Path = cleanupBackgroundCleanupBackground4Path;
        this.cleanupBackgroundCleanupBackground5BrushPressure = cleanupBackgroundCleanupBackground5BrushPressure;
        this.cleanupBackgroundCleanupBackground5BrushRadius = cleanupBackgroundCleanupBackground5BrushRadius;
        this.cleanupBackgroundCleanupBackground5Path = cleanupBackgroundCleanupBackground5Path;
        this.cleanupBackgroundCleanupBackground6BrushPressure = cleanupBackgroundCleanupBackground6BrushPressure;
        this.cleanupBackgroundCleanupBackground6BrushRadius = cleanupBackgroundCleanupBackground6BrushRadius;
        this.cleanupBackgroundCleanupBackground6Path = cleanupBackgroundCleanupBackground6Path;
        this.cleanupBackgroundCleanupBackground7BrushPressure = cleanupBackgroundCleanupBackground7BrushPressure;
        this.cleanupBackgroundCleanupBackground7BrushRadius = cleanupBackgroundCleanupBackground7BrushRadius;
        this.cleanupBackgroundCleanupBackground7Path = cleanupBackgroundCleanupBackground7Path;
        this.cleanupBackgroundCleanupBackground8BrushPressure = cleanupBackgroundCleanupBackground8BrushPressure;
        this.cleanupBackgroundCleanupBackground8BrushRadius = cleanupBackgroundCleanupBackground8BrushRadius;
        this.cleanupBackgroundCleanupBackground8Path = cleanupBackgroundCleanupBackground8Path;
        this.cleanupBackgroundCleanupBackground9BrushPressure = cleanupBackgroundCleanupBackground9BrushPressure;
        this.cleanupBackgroundCleanupBackground9BrushRadius = cleanupBackgroundCleanupBackground9BrushRadius;
        this.cleanupBackgroundCleanupBackground9Path = cleanupBackgroundCleanupBackground9Path;
        this.cleanupForegroundCleanupForeground10BrushPressure = cleanupForegroundCleanupForeground10BrushPressure;
        this.cleanupForegroundCleanupForeground10BrushRadius = cleanupForegroundCleanupForeground10BrushRadius;
        this.cleanupForegroundCleanupForeground10Path = cleanupForegroundCleanupForeground10Path;
        this.cleanupForegroundCleanupForeground1BrushPressure = cleanupForegroundCleanupForeground1BrushPressure;
        this.cleanupForegroundCleanupForeground1BrushRadius = cleanupForegroundCleanupForeground1BrushRadius;
        this.cleanupForegroundCleanupForeground1Path = cleanupForegroundCleanupForeground1Path;
        this.cleanupForegroundCleanupForeground2BrushPressure = cleanupForegroundCleanupForeground2BrushPressure;
        this.cleanupForegroundCleanupForeground2BrushRadius = cleanupForegroundCleanupForeground2BrushRadius;
        this.cleanupForegroundCleanupForeground2Path = cleanupForegroundCleanupForeground2Path;
        this.cleanupForegroundCleanupForeground3BrushPressure = cleanupForegroundCleanupForeground3BrushPressure;
        this.cleanupForegroundCleanupForeground3BrushRadius = cleanupForegroundCleanupForeground3BrushRadius;
        this.cleanupForegroundCleanupForeground3Path = cleanupForegroundCleanupForeground3Path;
        this.cleanupForegroundCleanupForeground4BrushPressure = cleanupForegroundCleanupForeground4BrushPressure;
        this.cleanupForegroundCleanupForeground4BrushRadius = cleanupForegroundCleanupForeground4BrushRadius;
        this.cleanupForegroundCleanupForeground4Path = cleanupForegroundCleanupForeground4Path;
        this.cleanupForegroundCleanupForeground5BrushPressure = cleanupForegroundCleanupForeground5BrushPressure;
        this.cleanupForegroundCleanupForeground5BrushRadius = cleanupForegroundCleanupForeground5BrushRadius;
        this.cleanupForegroundCleanupForeground5Path = cleanupForegroundCleanupForeground5Path;
        this.cleanupForegroundCleanupForeground6BrushPressure = cleanupForegroundCleanupForeground6BrushPressure;
        this.cleanupForegroundCleanupForeground6BrushRadius = cleanupForegroundCleanupForeground6BrushRadius;
        this.cleanupForegroundCleanupForeground6Path = cleanupForegroundCleanupForeground6Path;
        this.cleanupForegroundCleanupForeground7BrushPressure = cleanupForegroundCleanupForeground7BrushPressure;
        this.cleanupForegroundCleanupForeground7BrushRadius = cleanupForegroundCleanupForeground7BrushRadius;
        this.cleanupForegroundCleanupForeground7Path = cleanupForegroundCleanupForeground7Path;
        this.cleanupForegroundCleanupForeground8BrushPressure = cleanupForegroundCleanupForeground8BrushPressure;
        this.cleanupForegroundCleanupForeground8BrushRadius = cleanupForegroundCleanupForeground8BrushRadius;
        this.cleanupForegroundCleanupForeground8Path = cleanupForegroundCleanupForeground8Path;
        this.cleanupForegroundCleanupForeground9BrushPressure = cleanupForegroundCleanupForeground9BrushPressure;
        this.cleanupForegroundCleanupForeground9BrushRadius = cleanupForegroundCleanupForeground9BrushRadius;
        this.cleanupForegroundCleanupForeground9Path = cleanupForegroundCleanupForeground9Path;
        this.edgeFeather = edgeFeather;
        this.edgeThin = edgeThin;
        this.edgeThreshold = edgeThreshold;
        this.foreground = foreground;
        this.invertExtraction = invertExtraction;
        this.singleMaskHighlightRadius = singleMaskHighlightRadius;
    }

    /**
     * Creates a new builder for these options.
     *
     * @return a new builder
     */
    public static Builder builder() {
        return new Builder();
    }

    /**
     * Builder for {@link CreateInnerOuterKeyOptions}.
     */
    public static final class Builder {
        private Long additionalBackgroundBackground1;
        private Long additionalBackgroundBackground10;
        private Long additionalBackgroundBackground2;
        private Long additionalBackgroundBackground3;
        private Long additionalBackgroundBackground4;
        private Long additionalBackgroundBackground5;
        private Long additionalBackgroundBackground6;
        private Long additionalBackgroundBackground7;
        private Long additionalBackgroundBackground8;
        private Long additionalBackgroundBackground9;
        private Long additionalForegroundForeground1;
        private Long additionalForegroundForeground10;
        private Long additionalForegroundForeground2;
        private Long additionalForegroundForeground3;
        private Long additionalForegroundForeground4;
        private Long additionalForegroundForeground5;
        private Long additionalForegroundForeground6;
        private Long additionalForegroundForeground7;
        private Long additionalForegroundForeground8;
        private Long additionalForegroundForeground9;
        private Long background;
        private Double blendWithOriginal;
        private Double cleanupBackgroundCleanupBackground10BrushPressure;
        private Double cleanupBackgroundCleanupBackground10BrushRadius;
        private Long cleanupBackgroundCleanupBackground10Path;
        private Double cleanupBackgroundCleanupBackground1BrushPressure;
        private Double cleanupBackgroundCleanupBackground1BrushRadius;
        private Long cleanupBackgroundCleanupBackground1Path;
        private Double cleanupBackgroundCleanupBackground2BrushPressure;
        private Double cleanupBackgroundCleanupBackground2BrushRadius;
        private Long cleanupBackgroundCleanupBackground2Path;
        private Double cleanupBackgroundCleanupBackground3BrushPressure;
        private Double cleanupBackgroundCleanupBackground3BrushRadius;
        private Long cleanupBackgroundCleanupBackground3Path;
        private Double cleanupBackgroundCleanupBackground4BrushPressure;
        private Double cleanupBackgroundCleanupBackground4BrushRadius;
        private Long cleanupBackgroundCleanupBackground4Path;
        private Double cleanupBackgroundCleanupBackground5BrushPressure;
        private Double cleanupBackgroundCleanupBackground5BrushRadius;
        private Long cleanupBackgroundCleanupBackground5Path;
        private Double cleanupBackgroundCleanupBackground6BrushPressure;
        private Double cleanupBackgroundCleanupBackground6BrushRadius;
        private Long cleanupBackgroundCleanupBackground6Path;
        private Double cleanupBackgroundCleanupBackground7BrushPressure;
        private Double cleanupBackgroundCleanupBackground7BrushRadius;
        private Long cleanupBackgroundCleanupBackground7Path;
        private Double cleanupBackgroundCleanupBackground8BrushPressure;
        private Double cleanupBackgroundCleanupBackground8BrushRadius;
        private Long cleanupBackgroundCleanupBackground8Path;
        private Double cleanupBackgroundCleanupBackground9BrushPressure;
        private Double cleanupBackgroundCleanupBackground9BrushRadius;
        private Long cleanupBackgroundCleanupBackground9Path;
        private Double cleanupForegroundCleanupForeground10BrushPressure;
        private Double cleanupForegroundCleanupForeground10BrushRadius;
        private Long cleanupForegroundCleanupForeground10Path;
        private Double cleanupForegroundCleanupForeground1BrushPressure;
        private Double cleanupForegroundCleanupForeground1BrushRadius;
        private Long cleanupForegroundCleanupForeground1Path;
        private Double cleanupForegroundCleanupForeground2BrushPressure;
        private Double cleanupForegroundCleanupForeground2BrushRadius;
        private Long cleanupForegroundCleanupForeground2Path;
        private Double cleanupForegroundCleanupForeground3BrushPressure;
        private Double cleanupForegroundCleanupForeground3BrushRadius;
        private Long cleanupForegroundCleanupForeground3Path;
        private Double cleanupForegroundCleanupForeground4BrushPressure;
        private Double cleanupForegroundCleanupForeground4BrushRadius;
        private Long cleanupForegroundCleanupForeground4Path;
        private Double cleanupForegroundCleanupForeground5BrushPressure;
        private Double cleanupForegroundCleanupForeground5BrushRadius;
        private Long cleanupForegroundCleanupForeground5Path;
        private Double cleanupForegroundCleanupForeground6BrushPressure;
        private Double cleanupForegroundCleanupForeground6BrushRadius;
        private Long cleanupForegroundCleanupForeground6Path;
        private Double cleanupForegroundCleanupForeground7BrushPressure;
        private Double cleanupForegroundCleanupForeground7BrushRadius;
        private Long cleanupForegroundCleanupForeground7Path;
        private Double cleanupForegroundCleanupForeground8BrushPressure;
        private Double cleanupForegroundCleanupForeground8BrushRadius;
        private Long cleanupForegroundCleanupForeground8Path;
        private Double cleanupForegroundCleanupForeground9BrushPressure;
        private Double cleanupForegroundCleanupForeground9BrushRadius;
        private Long cleanupForegroundCleanupForeground9Path;
        private Double edgeFeather;
        private Double edgeThin;
        private Double edgeThreshold;
        private Long foreground;
        private Boolean invertExtraction;
        private Double singleMaskHighlightRadius;

        /**
         * Background 1 (0: None, 1: Mask 1, 2: Mask 2, 3: Mask 3, 4: Mask 4, 5: Mask 5, 6: Mask 6, 7: Mask 7, 8: Mask 8, 9: Mask 9, 10: Mask 10).
         */
        public Builder additionalBackgroundBackground1(Long value) {
            this.additionalBackgroundBackground1 = value;
            return this;
        }

        /**
         * Background 10 (0: None, 1: Mask 1, 2: Mask 2, 3: Mask 3, 4: Mask 4, 5: Mask 5, 6: Mask 6, 7: Mask 7, 8: Mask 8, 9: Mask 9, 10: Mask 10).
         */
        public Builder additionalBackgroundBackground10(Long value) {
            this.additionalBackgroundBackground10 = value;
            return this;
        }

        /**
         * Background 2 (0: None, 1: Mask 1, 2: Mask 2, 3: Mask 3, 4: Mask 4, 5: Mask 5, 6: Mask 6, 7: Mask 7, 8: Mask 8, 9: Mask 9, 10: Mask 10).
         */
        public Builder additionalBackgroundBackground2(Long value) {
            this.additionalBackgroundBackground2 = value;
            return this;
        }

        /**
         * Background 3 (0: None, 1: Mask 1, 2: Mask 2, 3: Mask 3, 4: Mask 4, 5: Mask 5, 6: Mask 6, 7: Mask 7, 8: Mask 8, 9: Mask 9, 10: Mask 10).
         */
        public Builder additionalBackgroundBackground3(Long value) {
            this.additionalBackgroundBackground3 = value;
            return this;
        }

        /**
         * Background 4 (0: None, 1: Mask 1, 2: Mask 2, 3: Mask 3, 4: Mask 4, 5: Mask 5, 6: Mask 6, 7: Mask 7, 8: Mask 8, 9: Mask 9, 10: Mask 10).
         */
        public Builder additionalBackgroundBackground4(Long value) {
            this.additionalBackgroundBackground4 = value;
            return this;
        }

        /**
         * Background 5 (0: None, 1: Mask 1, 2: Mask 2, 3: Mask 3, 4: Mask 4, 5: Mask 5, 6: Mask 6, 7: Mask 7, 8: Mask 8, 9: Mask 9, 10: Mask 10).
         */
        public Builder additionalBackgroundBackground5(Long value) {
            this.additionalBackgroundBackground5 = value;
            return this;
        }

        /**
         * Background 6 (0: None, 1: Mask 1, 2: Mask 2, 3: Mask 3, 4: Mask 4, 5: Mask 5, 6: Mask 6, 7: Mask 7, 8: Mask 8, 9: Mask 9, 10: Mask 10).
         */
        public Builder additionalBackgroundBackground6(Long value) {
            this.additionalBackgroundBackground6 = value;
            return this;
        }

        /**
         * Background 7 (0: None, 1: Mask 1, 2: Mask 2, 3: Mask 3, 4: Mask 4, 5: Mask 5, 6: Mask 6, 7: Mask 7, 8: Mask 8, 9: Mask 9, 10: Mask 10).
         */
        public Builder additionalBackgroundBackground7(Long value) {
            this.additionalBackgroundBackground7 = value;
            return this;
        }

        /**
         * Background 8 (0: None, 1: Mask 1, 2: Mask 2, 3: Mask 3, 4: Mask 4, 5: Mask 5, 6: Mask 6, 7: Mask 7, 8: Mask 8, 9: Mask 9, 10: Mask 10).
         */
        public Builder additionalBackgroundBackground8(Long value) {
            this.additionalBackgroundBackground8 = value;
            return this;
        }

        /**
         * Background 9 (0: None, 1: Mask 1, 2: Mask 2, 3: Mask 3, 4: Mask 4, 5: Mask 5, 6: Mask 6, 7: Mask 7, 8: Mask 8, 9: Mask 9, 10: Mask 10).
         */
        public Builder additionalBackgroundBackground9(Long value) {
            this.additionalBackgroundBackground9 = value;
            return this;
        }

        /**
         * Foreground 1 (0: None, 1: Mask 1, 2: Mask 2, 3: Mask 3, 4: Mask 4, 5: Mask 5, 6: Mask 6, 7: Mask 7, 8: Mask 8, 9: Mask 9, 10: Mask 10).
         */
        public Builder additionalForegroundForeground1(Long value) {
            this.additionalForegroundForeground1 = value;
            return this;
        }

        /**
         * Foreground 10 (0: None, 1: Mask 1, 2: Mask 2, 3: Mask 3, 4: Mask 4, 5: Mask 5, 6: Mask 6, 7: Mask 7, 8: Mask 8, 9: Mask 9, 10: Mask 10).
         */
        public Builder additionalForegroundForeground10(Long value) {
            this.additionalForegroundForeground10 = value;
            return this;
        }

        /**
         * Foreground 2 (0: None, 1: Mask 1, 2: Mask 2, 3: Mask 3, 4: Mask 4, 5: Mask 5, 6: Mask 6, 7: Mask 7, 8: Mask 8, 9: Mask 9, 10: Mask 10).
         */
        public Builder additionalForegroundForeground2(Long value) {
            this.additionalForegroundForeground2 = value;
            return this;
        }

        /**
         * Foreground 3 (0: None, 1: Mask 1, 2: Mask 2, 3: Mask 3, 4: Mask 4, 5: Mask 5, 6: Mask 6, 7: Mask 7, 8: Mask 8, 9: Mask 9, 10: Mask 10).
         */
        public Builder additionalForegroundForeground3(Long value) {
            this.additionalForegroundForeground3 = value;
            return this;
        }

        /**
         * Foreground 4 (0: None, 1: Mask 1, 2: Mask 2, 3: Mask 3, 4: Mask 4, 5: Mask 5, 6: Mask 6, 7: Mask 7, 8: Mask 8, 9: Mask 9, 10: Mask 10).
         */
        public Builder additionalForegroundForeground4(Long value) {
            this.additionalForegroundForeground4 = value;
            return this;
        }

        /**
         * Foreground 5 (0: None, 1: Mask 1, 2: Mask 2, 3: Mask 3, 4: Mask 4, 5: Mask 5, 6: Mask 6, 7: Mask 7, 8: Mask 8, 9: Mask 9, 10: Mask 10).
         */
        public Builder additionalForegroundForeground5(Long value) {
            this.additionalForegroundForeground5 = value;
            return this;
        }

        /**
         * Foreground 6 (0: None, 1: Mask 1, 2: Mask 2, 3: Mask 3, 4: Mask 4, 5: Mask 5, 6: Mask 6, 7: Mask 7, 8: Mask 8, 9: Mask 9, 10: Mask 10).
         */
        public Builder additionalForegroundForeground6(Long value) {
            this.additionalForegroundForeground6 = value;
            return this;
        }

        /**
         * Foreground 7 (0: None, 1: Mask 1, 2: Mask 2, 3: Mask 3, 4: Mask 4, 5: Mask 5, 6: Mask 6, 7: Mask 7, 8: Mask 8, 9: Mask 9, 10: Mask 10).
         */
        public Builder additionalForegroundForeground7(Long value) {
            this.additionalForegroundForeground7 = value;
            return this;
        }

        /**
         * Foreground 8 (0: None, 1: Mask 1, 2: Mask 2, 3: Mask 3, 4: Mask 4, 5: Mask 5, 6: Mask 6, 7: Mask 7, 8: Mask 8, 9: Mask 9, 10: Mask 10).
         */
        public Builder additionalForegroundForeground8(Long value) {
            this.additionalForegroundForeground8 = value;
            return this;
        }

        /**
         * Foreground 9 (0: None, 1: Mask 1, 2: Mask 2, 3: Mask 3, 4: Mask 4, 5: Mask 5, 6: Mask 6, 7: Mask 7, 8: Mask 8, 9: Mask 9, 10: Mask 10).
         */
        public Builder additionalForegroundForeground9(Long value) {
            this.additionalForegroundForeground9 = value;
            return this;
        }

        /**
         * Background (Outside) (0: None, 1: Mask 1, 2: Mask 2, 3: Mask 3, 4: Mask 4, 5: Mask 5, 6: Mask 6, 7: Mask 7, 8: Mask 8, 9: Mask 9, 10: Mask 10).
         */
        public Builder background(Long value) {
            this.background = value;
            return this;
        }

        /**
         * Blend with Original [range 0..100].
         */
        public Builder blendWithOriginal(Double value) {
            this.blendWithOriginal = value;
            return this;
        }

        /**
         * Brush Pressure [range 0..100].
         */
        public Builder cleanupBackgroundCleanupBackground10BrushPressure(Double value) {
            this.cleanupBackgroundCleanupBackground10BrushPressure = value;
            return this;
        }

        /**
         * Brush Radius [range 0..1000].
         */
        public Builder cleanupBackgroundCleanupBackground10BrushRadius(Double value) {
            this.cleanupBackgroundCleanupBackground10BrushRadius = value;
            return this;
        }

        /**
         * Path (0: None, 1: Mask 1, 2: Mask 2, 3: Mask 3, 4: Mask 4, 5: Mask 5, 6: Mask 6, 7: Mask 7, 8: Mask 8, 9: Mask 9, 10: Mask 10).
         */
        public Builder cleanupBackgroundCleanupBackground10Path(Long value) {
            this.cleanupBackgroundCleanupBackground10Path = value;
            return this;
        }

        /**
         * Brush Pressure [range 0..100].
         */
        public Builder cleanupBackgroundCleanupBackground1BrushPressure(Double value) {
            this.cleanupBackgroundCleanupBackground1BrushPressure = value;
            return this;
        }

        /**
         * Brush Radius [range 0..1000].
         */
        public Builder cleanupBackgroundCleanupBackground1BrushRadius(Double value) {
            this.cleanupBackgroundCleanupBackground1BrushRadius = value;
            return this;
        }

        /**
         * Path (0: None, 1: Mask 1, 2: Mask 2, 3: Mask 3, 4: Mask 4, 5: Mask 5, 6: Mask 6, 7: Mask 7, 8: Mask 8, 9: Mask 9, 10: Mask 10).
         */
        public Builder cleanupBackgroundCleanupBackground1Path(Long value) {
            this.cleanupBackgroundCleanupBackground1Path = value;
            return this;
        }

        /**
         * Brush Pressure [range 0..100].
         */
        public Builder cleanupBackgroundCleanupBackground2BrushPressure(Double value) {
            this.cleanupBackgroundCleanupBackground2BrushPressure = value;
            return this;
        }

        /**
         * Brush Radius [range 0..1000].
         */
        public Builder cleanupBackgroundCleanupBackground2BrushRadius(Double value) {
            this.cleanupBackgroundCleanupBackground2BrushRadius = value;
            return this;
        }

        /**
         * Path (0: None, 1: Mask 1, 2: Mask 2, 3: Mask 3, 4: Mask 4, 5: Mask 5, 6: Mask 6, 7: Mask 7, 8: Mask 8, 9: Mask 9, 10: Mask 10).
         */
        public Builder cleanupBackgroundCleanupBackground2Path(Long value) {
            this.cleanupBackgroundCleanupBackground2Path = value;
            return this;
        }

        /**
         * Brush Pressure [range 0..100].
         */
        public Builder cleanupBackgroundCleanupBackground3BrushPressure(Double value) {
            this.cleanupBackgroundCleanupBackground3BrushPressure = value;
            return this;
        }

        /**
         * Brush Radius [range 0..1000].
         */
        public Builder cleanupBackgroundCleanupBackground3BrushRadius(Double value) {
            this.cleanupBackgroundCleanupBackground3BrushRadius = value;
            return this;
        }

        /**
         * Path (0: None, 1: Mask 1, 2: Mask 2, 3: Mask 3, 4: Mask 4, 5: Mask 5, 6: Mask 6, 7: Mask 7, 8: Mask 8, 9: Mask 9, 10: Mask 10).
         */
        public Builder cleanupBackgroundCleanupBackground3Path(Long value) {
            this.cleanupBackgroundCleanupBackground3Path = value;
            return this;
        }

        /**
         * Brush Pressure [range 0..100].
         */
        public Builder cleanupBackgroundCleanupBackground4BrushPressure(Double value) {
            this.cleanupBackgroundCleanupBackground4BrushPressure = value;
            return this;
        }

        /**
         * Brush Radius [range 0..1000].
         */
        public Builder cleanupBackgroundCleanupBackground4BrushRadius(Double value) {
            this.cleanupBackgroundCleanupBackground4BrushRadius = value;
            return this;
        }

        /**
         * Path (0: None, 1: Mask 1, 2: Mask 2, 3: Mask 3, 4: Mask 4, 5: Mask 5, 6: Mask 6, 7: Mask 7, 8: Mask 8, 9: Mask 9, 10: Mask 10).
         */
        public Builder cleanupBackgroundCleanupBackground4Path(Long value) {
            this.cleanupBackgroundCleanupBackground4Path = value;
            return this;
        }

        /**
         * Brush Pressure [range 0..100].
         */
        public Builder cleanupBackgroundCleanupBackground5BrushPressure(Double value) {
            this.cleanupBackgroundCleanupBackground5BrushPressure = value;
            return this;
        }

        /**
         * Brush Radius [range 0..1000].
         */
        public Builder cleanupBackgroundCleanupBackground5BrushRadius(Double value) {
            this.cleanupBackgroundCleanupBackground5BrushRadius = value;
            return this;
        }

        /**
         * Path (0: None, 1: Mask 1, 2: Mask 2, 3: Mask 3, 4: Mask 4, 5: Mask 5, 6: Mask 6, 7: Mask 7, 8: Mask 8, 9: Mask 9, 10: Mask 10).
         */
        public Builder cleanupBackgroundCleanupBackground5Path(Long value) {
            this.cleanupBackgroundCleanupBackground5Path = value;
            return this;
        }

        /**
         * Brush Pressure [range 0..100].
         */
        public Builder cleanupBackgroundCleanupBackground6BrushPressure(Double value) {
            this.cleanupBackgroundCleanupBackground6BrushPressure = value;
            return this;
        }

        /**
         * Brush Radius [range 0..1000].
         */
        public Builder cleanupBackgroundCleanupBackground6BrushRadius(Double value) {
            this.cleanupBackgroundCleanupBackground6BrushRadius = value;
            return this;
        }

        /**
         * Path (0: None, 1: Mask 1, 2: Mask 2, 3: Mask 3, 4: Mask 4, 5: Mask 5, 6: Mask 6, 7: Mask 7, 8: Mask 8, 9: Mask 9, 10: Mask 10).
         */
        public Builder cleanupBackgroundCleanupBackground6Path(Long value) {
            this.cleanupBackgroundCleanupBackground6Path = value;
            return this;
        }

        /**
         * Brush Pressure [range 0..100].
         */
        public Builder cleanupBackgroundCleanupBackground7BrushPressure(Double value) {
            this.cleanupBackgroundCleanupBackground7BrushPressure = value;
            return this;
        }

        /**
         * Brush Radius [range 0..1000].
         */
        public Builder cleanupBackgroundCleanupBackground7BrushRadius(Double value) {
            this.cleanupBackgroundCleanupBackground7BrushRadius = value;
            return this;
        }

        /**
         * Path (0: None, 1: Mask 1, 2: Mask 2, 3: Mask 3, 4: Mask 4, 5: Mask 5, 6: Mask 6, 7: Mask 7, 8: Mask 8, 9: Mask 9, 10: Mask 10).
         */
        public Builder cleanupBackgroundCleanupBackground7Path(Long value) {
            this.cleanupBackgroundCleanupBackground7Path = value;
            return this;
        }

        /**
         * Brush Pressure [range 0..100].
         */
        public Builder cleanupBackgroundCleanupBackground8BrushPressure(Double value) {
            this.cleanupBackgroundCleanupBackground8BrushPressure = value;
            return this;
        }

        /**
         * Brush Radius [range 0..1000].
         */
        public Builder cleanupBackgroundCleanupBackground8BrushRadius(Double value) {
            this.cleanupBackgroundCleanupBackground8BrushRadius = value;
            return this;
        }

        /**
         * Path (0: None, 1: Mask 1, 2: Mask 2, 3: Mask 3, 4: Mask 4, 5: Mask 5, 6: Mask 6, 7: Mask 7, 8: Mask 8, 9: Mask 9, 10: Mask 10).
         */
        public Builder cleanupBackgroundCleanupBackground8Path(Long value) {
            this.cleanupBackgroundCleanupBackground8Path = value;
            return this;
        }

        /**
         * Brush Pressure [range 0..100].
         */
        public Builder cleanupBackgroundCleanupBackground9BrushPressure(Double value) {
            this.cleanupBackgroundCleanupBackground9BrushPressure = value;
            return this;
        }

        /**
         * Brush Radius [range 0..1000].
         */
        public Builder cleanupBackgroundCleanupBackground9BrushRadius(Double value) {
            this.cleanupBackgroundCleanupBackground9BrushRadius = value;
            return this;
        }

        /**
         * Path (0: None, 1: Mask 1, 2: Mask 2, 3: Mask 3, 4: Mask 4, 5: Mask 5, 6: Mask 6, 7: Mask 7, 8: Mask 8, 9: Mask 9, 10: Mask 10).
         */
        public Builder cleanupBackgroundCleanupBackground9Path(Long value) {
            this.cleanupBackgroundCleanupBackground9Path = value;
            return this;
        }

        /**
         * Brush Pressure [range 0..100].
         */
        public Builder cleanupForegroundCleanupForeground10BrushPressure(Double value) {
            this.cleanupForegroundCleanupForeground10BrushPressure = value;
            return this;
        }

        /**
         * Brush Radius [range 0..1000].
         */
        public Builder cleanupForegroundCleanupForeground10BrushRadius(Double value) {
            this.cleanupForegroundCleanupForeground10BrushRadius = value;
            return this;
        }

        /**
         * Path (0: None, 1: Mask 1, 2: Mask 2, 3: Mask 3, 4: Mask 4, 5: Mask 5, 6: Mask 6, 7: Mask 7, 8: Mask 8, 9: Mask 9, 10: Mask 10).
         */
        public Builder cleanupForegroundCleanupForeground10Path(Long value) {
            this.cleanupForegroundCleanupForeground10Path = value;
            return this;
        }

        /**
         * Brush Pressure [range 0..100].
         */
        public Builder cleanupForegroundCleanupForeground1BrushPressure(Double value) {
            this.cleanupForegroundCleanupForeground1BrushPressure = value;
            return this;
        }

        /**
         * Brush Radius [range 0..1000].
         */
        public Builder cleanupForegroundCleanupForeground1BrushRadius(Double value) {
            this.cleanupForegroundCleanupForeground1BrushRadius = value;
            return this;
        }

        /**
         * Path (0: None, 1: Mask 1, 2: Mask 2, 3: Mask 3, 4: Mask 4, 5: Mask 5, 6: Mask 6, 7: Mask 7, 8: Mask 8, 9: Mask 9, 10: Mask 10).
         */
        public Builder cleanupForegroundCleanupForeground1Path(Long value) {
            this.cleanupForegroundCleanupForeground1Path = value;
            return this;
        }

        /**
         * Brush Pressure [range 0..100].
         */
        public Builder cleanupForegroundCleanupForeground2BrushPressure(Double value) {
            this.cleanupForegroundCleanupForeground2BrushPressure = value;
            return this;
        }

        /**
         * Brush Radius [range 0..1000].
         */
        public Builder cleanupForegroundCleanupForeground2BrushRadius(Double value) {
            this.cleanupForegroundCleanupForeground2BrushRadius = value;
            return this;
        }

        /**
         * Path (0: None, 1: Mask 1, 2: Mask 2, 3: Mask 3, 4: Mask 4, 5: Mask 5, 6: Mask 6, 7: Mask 7, 8: Mask 8, 9: Mask 9, 10: Mask 10).
         */
        public Builder cleanupForegroundCleanupForeground2Path(Long value) {
            this.cleanupForegroundCleanupForeground2Path = value;
            return this;
        }

        /**
         * Brush Pressure [range 0..100].
         */
        public Builder cleanupForegroundCleanupForeground3BrushPressure(Double value) {
            this.cleanupForegroundCleanupForeground3BrushPressure = value;
            return this;
        }

        /**
         * Brush Radius [range 0..1000].
         */
        public Builder cleanupForegroundCleanupForeground3BrushRadius(Double value) {
            this.cleanupForegroundCleanupForeground3BrushRadius = value;
            return this;
        }

        /**
         * Path (0: None, 1: Mask 1, 2: Mask 2, 3: Mask 3, 4: Mask 4, 5: Mask 5, 6: Mask 6, 7: Mask 7, 8: Mask 8, 9: Mask 9, 10: Mask 10).
         */
        public Builder cleanupForegroundCleanupForeground3Path(Long value) {
            this.cleanupForegroundCleanupForeground3Path = value;
            return this;
        }

        /**
         * Brush Pressure [range 0..100].
         */
        public Builder cleanupForegroundCleanupForeground4BrushPressure(Double value) {
            this.cleanupForegroundCleanupForeground4BrushPressure = value;
            return this;
        }

        /**
         * Brush Radius [range 0..1000].
         */
        public Builder cleanupForegroundCleanupForeground4BrushRadius(Double value) {
            this.cleanupForegroundCleanupForeground4BrushRadius = value;
            return this;
        }

        /**
         * Path (0: None, 1: Mask 1, 2: Mask 2, 3: Mask 3, 4: Mask 4, 5: Mask 5, 6: Mask 6, 7: Mask 7, 8: Mask 8, 9: Mask 9, 10: Mask 10).
         */
        public Builder cleanupForegroundCleanupForeground4Path(Long value) {
            this.cleanupForegroundCleanupForeground4Path = value;
            return this;
        }

        /**
         * Brush Pressure [range 0..100].
         */
        public Builder cleanupForegroundCleanupForeground5BrushPressure(Double value) {
            this.cleanupForegroundCleanupForeground5BrushPressure = value;
            return this;
        }

        /**
         * Brush Radius [range 0..1000].
         */
        public Builder cleanupForegroundCleanupForeground5BrushRadius(Double value) {
            this.cleanupForegroundCleanupForeground5BrushRadius = value;
            return this;
        }

        /**
         * Path (0: None, 1: Mask 1, 2: Mask 2, 3: Mask 3, 4: Mask 4, 5: Mask 5, 6: Mask 6, 7: Mask 7, 8: Mask 8, 9: Mask 9, 10: Mask 10).
         */
        public Builder cleanupForegroundCleanupForeground5Path(Long value) {
            this.cleanupForegroundCleanupForeground5Path = value;
            return this;
        }

        /**
         * Brush Pressure [range 0..100].
         */
        public Builder cleanupForegroundCleanupForeground6BrushPressure(Double value) {
            this.cleanupForegroundCleanupForeground6BrushPressure = value;
            return this;
        }

        /**
         * Brush Radius [range 0..1000].
         */
        public Builder cleanupForegroundCleanupForeground6BrushRadius(Double value) {
            this.cleanupForegroundCleanupForeground6BrushRadius = value;
            return this;
        }

        /**
         * Path (0: None, 1: Mask 1, 2: Mask 2, 3: Mask 3, 4: Mask 4, 5: Mask 5, 6: Mask 6, 7: Mask 7, 8: Mask 8, 9: Mask 9, 10: Mask 10).
         */
        public Builder cleanupForegroundCleanupForeground6Path(Long value) {
            this.cleanupForegroundCleanupForeground6Path = value;
            return this;
        }

        /**
         * Brush Pressure [range 0..100].
         */
        public Builder cleanupForegroundCleanupForeground7BrushPressure(Double value) {
            this.cleanupForegroundCleanupForeground7BrushPressure = value;
            return this;
        }

        /**
         * Brush Radius [range 0..1000].
         */
        public Builder cleanupForegroundCleanupForeground7BrushRadius(Double value) {
            this.cleanupForegroundCleanupForeground7BrushRadius = value;
            return this;
        }

        /**
         * Path (0: None, 1: Mask 1, 2: Mask 2, 3: Mask 3, 4: Mask 4, 5: Mask 5, 6: Mask 6, 7: Mask 7, 8: Mask 8, 9: Mask 9, 10: Mask 10).
         */
        public Builder cleanupForegroundCleanupForeground7Path(Long value) {
            this.cleanupForegroundCleanupForeground7Path = value;
            return this;
        }

        /**
         * Brush Pressure [range 0..100].
         */
        public Builder cleanupForegroundCleanupForeground8BrushPressure(Double value) {
            this.cleanupForegroundCleanupForeground8BrushPressure = value;
            return this;
        }

        /**
         * Brush Radius [range 0..1000].
         */
        public Builder cleanupForegroundCleanupForeground8BrushRadius(Double value) {
            this.cleanupForegroundCleanupForeground8BrushRadius = value;
            return this;
        }

        /**
         * Path (0: None, 1: Mask 1, 2: Mask 2, 3: Mask 3, 4: Mask 4, 5: Mask 5, 6: Mask 6, 7: Mask 7, 8: Mask 8, 9: Mask 9, 10: Mask 10).
         */
        public Builder cleanupForegroundCleanupForeground8Path(Long value) {
            this.cleanupForegroundCleanupForeground8Path = value;
            return this;
        }

        /**
         * Brush Pressure [range 0..100].
         */
        public Builder cleanupForegroundCleanupForeground9BrushPressure(Double value) {
            this.cleanupForegroundCleanupForeground9BrushPressure = value;
            return this;
        }

        /**
         * Brush Radius [range 0..1000].
         */
        public Builder cleanupForegroundCleanupForeground9BrushRadius(Double value) {
            this.cleanupForegroundCleanupForeground9BrushRadius = value;
            return this;
        }

        /**
         * Path (0: None, 1: Mask 1, 2: Mask 2, 3: Mask 3, 4: Mask 4, 5: Mask 5, 6: Mask 6, 7: Mask 7, 8: Mask 8, 9: Mask 9, 10: Mask 10).
         */
        public Builder cleanupForegroundCleanupForeground9Path(Long value) {
            this.cleanupForegroundCleanupForeground9Path = value;
            return this;
        }

        /**
         * Edge Feather [range 0..100].
         */
        public Builder edgeFeather(Double value) {
            this.edgeFeather = value;
            return this;
        }

        /**
         * Edge Thin [range -10..10].
         */
        public Builder edgeThin(Double value) {
            this.edgeThin = value;
            return this;
        }

        /**
         * Edge Threshold [range 0..100].
         */
        public Builder edgeThreshold(Double value) {
            this.edgeThreshold = value;
            return this;
        }

        /**
         * Foreground (Inside) (0: None, 1: Mask 1, 2: Mask 2, 3: Mask 3, 4: Mask 4, 5: Mask 5, 6: Mask 6, 7: Mask 7, 8: Mask 8, 9: Mask 9, 10: Mask 10).
         */
        public Builder foreground(Long value) {
            this.foreground = value;
            return this;
        }

        /**
         * Invert Extraction.
         */
        public Builder invertExtraction(Boolean value) {
            this.invertExtraction = value;
            return this;
        }

        /**
         * Single Mask Highlight Radius [range 0..100].
         */
        public Builder singleMaskHighlightRadius(Double value) {
            this.singleMaskHighlightRadius = value;
            return this;
        }

        /**
         * Builds the options.
         *
         * @return the built options
         */
        public CreateInnerOuterKeyOptions build() {
            return new CreateInnerOuterKeyOptions(this);
        }
    }
}
