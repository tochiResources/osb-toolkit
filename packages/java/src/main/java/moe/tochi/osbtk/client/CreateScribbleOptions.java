package moe.tochi.osbtk.client;

import moe.tochi.osbtk.model.Color4;
import java.util.List;
import java.util.Map;

/**
 * Request to create the `Scribble` Generate effect.
 */
public final class CreateScribbleOptions {
    /**
     * Angle.
     */
    public final Double angle;
    /**
     * Color.
     */
    public final Color4 color;
    /**
     * Composite (0: On Original Image, 1: On Transparent, 2: Reveal Original Image).
     */
    public final Long composite;
    /**
     * Edge Width [range 0..1000].
     */
    public final Double edgeOptionsEdgeWidth;
    /**
     * End Cap (0: Round, 1: Butt, 2: Projecting).
     */
    public final Long edgeOptionsEndCap;
    /**
     * Join (0: Round, 1: Miter, 2: Bevel).
     */
    public final Long edgeOptionsJoin;
    /**
     * Miter Limit [range 1..100].
     */
    public final Double edgeOptionsMiterLimit;
    /**
     * End [range 0..100].
     */
    public final Double end;
    /**
     * Fill Paths Sequentially.
     */
    public final Boolean fillPathsSequentially;
    /**
     * Fill Type (0: Inside, 1: Centered Edge, 2: Inside Edge, 3: Outside Edge, 4: Left Edge, 5: Right Edge).
     */
    public final Long fillType;
    /**
     * Mask.
     */
    public final Double mask;
    /**
     * Opacity [range 0..100].
     */
    public final Double opacity;
    /**
     * Random Seed [range 0..10000].
     */
    public final Double randomSeed;
    /**
     * Scribble (0: Single Mask, 1: All Masks, 2: All Masks Using Modes).
     */
    public final Long scribble;
    /**
     * Start [range 0..100].
     */
    public final Double start;
    /**
     * Start/End Apply To (0: All Strokes, 1: Each Stroke).
     */
    public final Long startEndApplyTo;
    /**
     * Curviness [range 0..100].
     */
    public final Double strokeOptionsCurviness;
    /**
     * Curviness Variation [range 0..100].
     */
    public final Double strokeOptionsCurvinessVariation;
    /**
     * Path Overlap [range -100..100].
     */
    public final Double strokeOptionsPathOverlap;
    /**
     * Path Overlap Variation [range 0..100].
     */
    public final Double strokeOptionsPathOverlapVariation;
    /**
     * Spacing [range 0.1..100].
     */
    public final Double strokeOptionsSpacing;
    /**
     * Spacing Variation [range 0..100].
     */
    public final Double strokeOptionsSpacingVariation;
    /**
     * Stroke Width [range 0.1..50].
     */
    public final Double strokeWidth;
    /**
     * Wiggles/Second [range 0..100].
     */
    public final Double wigglesPerSecond;
    /**
     * Wiggle Type (0: Static, 1: Jumpy, 2: Smooth).
     */
    public final Long wiggleType;

    private CreateScribbleOptions(Builder builder) {
        this.angle = builder.angle;
        this.color = builder.color;
        this.composite = builder.composite;
        this.edgeOptionsEdgeWidth = builder.edgeOptionsEdgeWidth;
        this.edgeOptionsEndCap = builder.edgeOptionsEndCap;
        this.edgeOptionsJoin = builder.edgeOptionsJoin;
        this.edgeOptionsMiterLimit = builder.edgeOptionsMiterLimit;
        this.end = builder.end;
        this.fillPathsSequentially = builder.fillPathsSequentially;
        this.fillType = builder.fillType;
        this.mask = builder.mask;
        this.opacity = builder.opacity;
        this.randomSeed = builder.randomSeed;
        this.scribble = builder.scribble;
        this.start = builder.start;
        this.startEndApplyTo = builder.startEndApplyTo;
        this.strokeOptionsCurviness = builder.strokeOptionsCurviness;
        this.strokeOptionsCurvinessVariation = builder.strokeOptionsCurvinessVariation;
        this.strokeOptionsPathOverlap = builder.strokeOptionsPathOverlap;
        this.strokeOptionsPathOverlapVariation = builder.strokeOptionsPathOverlapVariation;
        this.strokeOptionsSpacing = builder.strokeOptionsSpacing;
        this.strokeOptionsSpacingVariation = builder.strokeOptionsSpacingVariation;
        this.strokeWidth = builder.strokeWidth;
        this.wigglesPerSecond = builder.wigglesPerSecond;
        this.wiggleType = builder.wiggleType;
    }

    /**
     * Creates options for `CreateScribbleOptions` with positional values.
     */
    public CreateScribbleOptions() {
        this.angle = null;
        this.color = null;
        this.composite = null;
        this.edgeOptionsEdgeWidth = null;
        this.edgeOptionsEndCap = null;
        this.edgeOptionsJoin = null;
        this.edgeOptionsMiterLimit = null;
        this.end = null;
        this.fillPathsSequentially = null;
        this.fillType = null;
        this.mask = null;
        this.opacity = null;
        this.randomSeed = null;
        this.scribble = null;
        this.start = null;
        this.startEndApplyTo = null;
        this.strokeOptionsCurviness = null;
        this.strokeOptionsCurvinessVariation = null;
        this.strokeOptionsPathOverlap = null;
        this.strokeOptionsPathOverlapVariation = null;
        this.strokeOptionsSpacing = null;
        this.strokeOptionsSpacingVariation = null;
        this.strokeWidth = null;
        this.wigglesPerSecond = null;
        this.wiggleType = null;
    }

    /**
     * Creates options for `CreateScribbleOptions` with positional values.
     */
    public CreateScribbleOptions(Long scribble) {
        this.angle = null;
        this.color = null;
        this.composite = null;
        this.edgeOptionsEdgeWidth = null;
        this.edgeOptionsEndCap = null;
        this.edgeOptionsJoin = null;
        this.edgeOptionsMiterLimit = null;
        this.end = null;
        this.fillPathsSequentially = null;
        this.fillType = null;
        this.mask = null;
        this.opacity = null;
        this.randomSeed = null;
        this.scribble = scribble;
        this.start = null;
        this.startEndApplyTo = null;
        this.strokeOptionsCurviness = null;
        this.strokeOptionsCurvinessVariation = null;
        this.strokeOptionsPathOverlap = null;
        this.strokeOptionsPathOverlapVariation = null;
        this.strokeOptionsSpacing = null;
        this.strokeOptionsSpacingVariation = null;
        this.strokeWidth = null;
        this.wigglesPerSecond = null;
        this.wiggleType = null;
    }

    /**
     * Creates options for `CreateScribbleOptions` with positional values.
     */
    public CreateScribbleOptions(Long scribble, Double mask) {
        this.angle = null;
        this.color = null;
        this.composite = null;
        this.edgeOptionsEdgeWidth = null;
        this.edgeOptionsEndCap = null;
        this.edgeOptionsJoin = null;
        this.edgeOptionsMiterLimit = null;
        this.end = null;
        this.fillPathsSequentially = null;
        this.fillType = null;
        this.mask = mask;
        this.opacity = null;
        this.randomSeed = null;
        this.scribble = scribble;
        this.start = null;
        this.startEndApplyTo = null;
        this.strokeOptionsCurviness = null;
        this.strokeOptionsCurvinessVariation = null;
        this.strokeOptionsPathOverlap = null;
        this.strokeOptionsPathOverlapVariation = null;
        this.strokeOptionsSpacing = null;
        this.strokeOptionsSpacingVariation = null;
        this.strokeWidth = null;
        this.wigglesPerSecond = null;
        this.wiggleType = null;
    }

    /**
     * Creates options for `CreateScribbleOptions` with positional values.
     */
    public CreateScribbleOptions(Long scribble, Double mask, Long fillType) {
        this.angle = null;
        this.color = null;
        this.composite = null;
        this.edgeOptionsEdgeWidth = null;
        this.edgeOptionsEndCap = null;
        this.edgeOptionsJoin = null;
        this.edgeOptionsMiterLimit = null;
        this.end = null;
        this.fillPathsSequentially = null;
        this.fillType = fillType;
        this.mask = mask;
        this.opacity = null;
        this.randomSeed = null;
        this.scribble = scribble;
        this.start = null;
        this.startEndApplyTo = null;
        this.strokeOptionsCurviness = null;
        this.strokeOptionsCurvinessVariation = null;
        this.strokeOptionsPathOverlap = null;
        this.strokeOptionsPathOverlapVariation = null;
        this.strokeOptionsSpacing = null;
        this.strokeOptionsSpacingVariation = null;
        this.strokeWidth = null;
        this.wigglesPerSecond = null;
        this.wiggleType = null;
    }

    /**
     * Creates options for `CreateScribbleOptions` with positional values.
     */
    public CreateScribbleOptions(Long scribble, Double mask, Long fillType, Double edgeOptionsEdgeWidth) {
        this.angle = null;
        this.color = null;
        this.composite = null;
        this.edgeOptionsEdgeWidth = edgeOptionsEdgeWidth;
        this.edgeOptionsEndCap = null;
        this.edgeOptionsJoin = null;
        this.edgeOptionsMiterLimit = null;
        this.end = null;
        this.fillPathsSequentially = null;
        this.fillType = fillType;
        this.mask = mask;
        this.opacity = null;
        this.randomSeed = null;
        this.scribble = scribble;
        this.start = null;
        this.startEndApplyTo = null;
        this.strokeOptionsCurviness = null;
        this.strokeOptionsCurvinessVariation = null;
        this.strokeOptionsPathOverlap = null;
        this.strokeOptionsPathOverlapVariation = null;
        this.strokeOptionsSpacing = null;
        this.strokeOptionsSpacingVariation = null;
        this.strokeWidth = null;
        this.wigglesPerSecond = null;
        this.wiggleType = null;
    }

    /**
     * Creates options for `CreateScribbleOptions` with positional values.
     */
    public CreateScribbleOptions(Long scribble, Double mask, Long fillType, Double edgeOptionsEdgeWidth, Long edgeOptionsEndCap) {
        this.angle = null;
        this.color = null;
        this.composite = null;
        this.edgeOptionsEdgeWidth = edgeOptionsEdgeWidth;
        this.edgeOptionsEndCap = edgeOptionsEndCap;
        this.edgeOptionsJoin = null;
        this.edgeOptionsMiterLimit = null;
        this.end = null;
        this.fillPathsSequentially = null;
        this.fillType = fillType;
        this.mask = mask;
        this.opacity = null;
        this.randomSeed = null;
        this.scribble = scribble;
        this.start = null;
        this.startEndApplyTo = null;
        this.strokeOptionsCurviness = null;
        this.strokeOptionsCurvinessVariation = null;
        this.strokeOptionsPathOverlap = null;
        this.strokeOptionsPathOverlapVariation = null;
        this.strokeOptionsSpacing = null;
        this.strokeOptionsSpacingVariation = null;
        this.strokeWidth = null;
        this.wigglesPerSecond = null;
        this.wiggleType = null;
    }

    /**
     * Creates options for `CreateScribbleOptions` with positional values.
     */
    public CreateScribbleOptions(Long scribble, Double mask, Long fillType, Double edgeOptionsEdgeWidth, Long edgeOptionsEndCap, Long edgeOptionsJoin) {
        this.angle = null;
        this.color = null;
        this.composite = null;
        this.edgeOptionsEdgeWidth = edgeOptionsEdgeWidth;
        this.edgeOptionsEndCap = edgeOptionsEndCap;
        this.edgeOptionsJoin = edgeOptionsJoin;
        this.edgeOptionsMiterLimit = null;
        this.end = null;
        this.fillPathsSequentially = null;
        this.fillType = fillType;
        this.mask = mask;
        this.opacity = null;
        this.randomSeed = null;
        this.scribble = scribble;
        this.start = null;
        this.startEndApplyTo = null;
        this.strokeOptionsCurviness = null;
        this.strokeOptionsCurvinessVariation = null;
        this.strokeOptionsPathOverlap = null;
        this.strokeOptionsPathOverlapVariation = null;
        this.strokeOptionsSpacing = null;
        this.strokeOptionsSpacingVariation = null;
        this.strokeWidth = null;
        this.wigglesPerSecond = null;
        this.wiggleType = null;
    }

    /**
     * Creates options for `CreateScribbleOptions` with positional values.
     */
    public CreateScribbleOptions(Long scribble, Double mask, Long fillType, Double edgeOptionsEdgeWidth, Long edgeOptionsEndCap, Long edgeOptionsJoin, Double edgeOptionsMiterLimit) {
        this.angle = null;
        this.color = null;
        this.composite = null;
        this.edgeOptionsEdgeWidth = edgeOptionsEdgeWidth;
        this.edgeOptionsEndCap = edgeOptionsEndCap;
        this.edgeOptionsJoin = edgeOptionsJoin;
        this.edgeOptionsMiterLimit = edgeOptionsMiterLimit;
        this.end = null;
        this.fillPathsSequentially = null;
        this.fillType = fillType;
        this.mask = mask;
        this.opacity = null;
        this.randomSeed = null;
        this.scribble = scribble;
        this.start = null;
        this.startEndApplyTo = null;
        this.strokeOptionsCurviness = null;
        this.strokeOptionsCurvinessVariation = null;
        this.strokeOptionsPathOverlap = null;
        this.strokeOptionsPathOverlapVariation = null;
        this.strokeOptionsSpacing = null;
        this.strokeOptionsSpacingVariation = null;
        this.strokeWidth = null;
        this.wigglesPerSecond = null;
        this.wiggleType = null;
    }

    /**
     * Creates options for `CreateScribbleOptions` with positional values.
     */
    public CreateScribbleOptions(Long scribble, Double mask, Long fillType, Double edgeOptionsEdgeWidth, Long edgeOptionsEndCap, Long edgeOptionsJoin, Double edgeOptionsMiterLimit, Color4 color) {
        this.angle = null;
        this.color = color;
        this.composite = null;
        this.edgeOptionsEdgeWidth = edgeOptionsEdgeWidth;
        this.edgeOptionsEndCap = edgeOptionsEndCap;
        this.edgeOptionsJoin = edgeOptionsJoin;
        this.edgeOptionsMiterLimit = edgeOptionsMiterLimit;
        this.end = null;
        this.fillPathsSequentially = null;
        this.fillType = fillType;
        this.mask = mask;
        this.opacity = null;
        this.randomSeed = null;
        this.scribble = scribble;
        this.start = null;
        this.startEndApplyTo = null;
        this.strokeOptionsCurviness = null;
        this.strokeOptionsCurvinessVariation = null;
        this.strokeOptionsPathOverlap = null;
        this.strokeOptionsPathOverlapVariation = null;
        this.strokeOptionsSpacing = null;
        this.strokeOptionsSpacingVariation = null;
        this.strokeWidth = null;
        this.wigglesPerSecond = null;
        this.wiggleType = null;
    }

    /**
     * Creates options for `CreateScribbleOptions` with positional values.
     */
    public CreateScribbleOptions(Long scribble, Double mask, Long fillType, Double edgeOptionsEdgeWidth, Long edgeOptionsEndCap, Long edgeOptionsJoin, Double edgeOptionsMiterLimit, Color4 color, Double opacity) {
        this.angle = null;
        this.color = color;
        this.composite = null;
        this.edgeOptionsEdgeWidth = edgeOptionsEdgeWidth;
        this.edgeOptionsEndCap = edgeOptionsEndCap;
        this.edgeOptionsJoin = edgeOptionsJoin;
        this.edgeOptionsMiterLimit = edgeOptionsMiterLimit;
        this.end = null;
        this.fillPathsSequentially = null;
        this.fillType = fillType;
        this.mask = mask;
        this.opacity = opacity;
        this.randomSeed = null;
        this.scribble = scribble;
        this.start = null;
        this.startEndApplyTo = null;
        this.strokeOptionsCurviness = null;
        this.strokeOptionsCurvinessVariation = null;
        this.strokeOptionsPathOverlap = null;
        this.strokeOptionsPathOverlapVariation = null;
        this.strokeOptionsSpacing = null;
        this.strokeOptionsSpacingVariation = null;
        this.strokeWidth = null;
        this.wigglesPerSecond = null;
        this.wiggleType = null;
    }

    /**
     * Creates options for `CreateScribbleOptions` with positional values.
     */
    public CreateScribbleOptions(Long scribble, Double mask, Long fillType, Double edgeOptionsEdgeWidth, Long edgeOptionsEndCap, Long edgeOptionsJoin, Double edgeOptionsMiterLimit, Color4 color, Double opacity, Double angle) {
        this.angle = angle;
        this.color = color;
        this.composite = null;
        this.edgeOptionsEdgeWidth = edgeOptionsEdgeWidth;
        this.edgeOptionsEndCap = edgeOptionsEndCap;
        this.edgeOptionsJoin = edgeOptionsJoin;
        this.edgeOptionsMiterLimit = edgeOptionsMiterLimit;
        this.end = null;
        this.fillPathsSequentially = null;
        this.fillType = fillType;
        this.mask = mask;
        this.opacity = opacity;
        this.randomSeed = null;
        this.scribble = scribble;
        this.start = null;
        this.startEndApplyTo = null;
        this.strokeOptionsCurviness = null;
        this.strokeOptionsCurvinessVariation = null;
        this.strokeOptionsPathOverlap = null;
        this.strokeOptionsPathOverlapVariation = null;
        this.strokeOptionsSpacing = null;
        this.strokeOptionsSpacingVariation = null;
        this.strokeWidth = null;
        this.wigglesPerSecond = null;
        this.wiggleType = null;
    }

    /**
     * Creates options for `CreateScribbleOptions` with positional values.
     */
    public CreateScribbleOptions(Long scribble, Double mask, Long fillType, Double edgeOptionsEdgeWidth, Long edgeOptionsEndCap, Long edgeOptionsJoin, Double edgeOptionsMiterLimit, Color4 color, Double opacity, Double angle, Double strokeWidth) {
        this.angle = angle;
        this.color = color;
        this.composite = null;
        this.edgeOptionsEdgeWidth = edgeOptionsEdgeWidth;
        this.edgeOptionsEndCap = edgeOptionsEndCap;
        this.edgeOptionsJoin = edgeOptionsJoin;
        this.edgeOptionsMiterLimit = edgeOptionsMiterLimit;
        this.end = null;
        this.fillPathsSequentially = null;
        this.fillType = fillType;
        this.mask = mask;
        this.opacity = opacity;
        this.randomSeed = null;
        this.scribble = scribble;
        this.start = null;
        this.startEndApplyTo = null;
        this.strokeOptionsCurviness = null;
        this.strokeOptionsCurvinessVariation = null;
        this.strokeOptionsPathOverlap = null;
        this.strokeOptionsPathOverlapVariation = null;
        this.strokeOptionsSpacing = null;
        this.strokeOptionsSpacingVariation = null;
        this.strokeWidth = strokeWidth;
        this.wigglesPerSecond = null;
        this.wiggleType = null;
    }

    /**
     * Creates options for `CreateScribbleOptions` with positional values.
     */
    public CreateScribbleOptions(Long scribble, Double mask, Long fillType, Double edgeOptionsEdgeWidth, Long edgeOptionsEndCap, Long edgeOptionsJoin, Double edgeOptionsMiterLimit, Color4 color, Double opacity, Double angle, Double strokeWidth, Double strokeOptionsCurviness) {
        this.angle = angle;
        this.color = color;
        this.composite = null;
        this.edgeOptionsEdgeWidth = edgeOptionsEdgeWidth;
        this.edgeOptionsEndCap = edgeOptionsEndCap;
        this.edgeOptionsJoin = edgeOptionsJoin;
        this.edgeOptionsMiterLimit = edgeOptionsMiterLimit;
        this.end = null;
        this.fillPathsSequentially = null;
        this.fillType = fillType;
        this.mask = mask;
        this.opacity = opacity;
        this.randomSeed = null;
        this.scribble = scribble;
        this.start = null;
        this.startEndApplyTo = null;
        this.strokeOptionsCurviness = strokeOptionsCurviness;
        this.strokeOptionsCurvinessVariation = null;
        this.strokeOptionsPathOverlap = null;
        this.strokeOptionsPathOverlapVariation = null;
        this.strokeOptionsSpacing = null;
        this.strokeOptionsSpacingVariation = null;
        this.strokeWidth = strokeWidth;
        this.wigglesPerSecond = null;
        this.wiggleType = null;
    }

    /**
     * Creates options for `CreateScribbleOptions` with positional values.
     */
    public CreateScribbleOptions(Long scribble, Double mask, Long fillType, Double edgeOptionsEdgeWidth, Long edgeOptionsEndCap, Long edgeOptionsJoin, Double edgeOptionsMiterLimit, Color4 color, Double opacity, Double angle, Double strokeWidth, Double strokeOptionsCurviness, Double strokeOptionsCurvinessVariation) {
        this.angle = angle;
        this.color = color;
        this.composite = null;
        this.edgeOptionsEdgeWidth = edgeOptionsEdgeWidth;
        this.edgeOptionsEndCap = edgeOptionsEndCap;
        this.edgeOptionsJoin = edgeOptionsJoin;
        this.edgeOptionsMiterLimit = edgeOptionsMiterLimit;
        this.end = null;
        this.fillPathsSequentially = null;
        this.fillType = fillType;
        this.mask = mask;
        this.opacity = opacity;
        this.randomSeed = null;
        this.scribble = scribble;
        this.start = null;
        this.startEndApplyTo = null;
        this.strokeOptionsCurviness = strokeOptionsCurviness;
        this.strokeOptionsCurvinessVariation = strokeOptionsCurvinessVariation;
        this.strokeOptionsPathOverlap = null;
        this.strokeOptionsPathOverlapVariation = null;
        this.strokeOptionsSpacing = null;
        this.strokeOptionsSpacingVariation = null;
        this.strokeWidth = strokeWidth;
        this.wigglesPerSecond = null;
        this.wiggleType = null;
    }

    /**
     * Creates options for `CreateScribbleOptions` with positional values.
     */
    public CreateScribbleOptions(Long scribble, Double mask, Long fillType, Double edgeOptionsEdgeWidth, Long edgeOptionsEndCap, Long edgeOptionsJoin, Double edgeOptionsMiterLimit, Color4 color, Double opacity, Double angle, Double strokeWidth, Double strokeOptionsCurviness, Double strokeOptionsCurvinessVariation, Double strokeOptionsSpacing) {
        this.angle = angle;
        this.color = color;
        this.composite = null;
        this.edgeOptionsEdgeWidth = edgeOptionsEdgeWidth;
        this.edgeOptionsEndCap = edgeOptionsEndCap;
        this.edgeOptionsJoin = edgeOptionsJoin;
        this.edgeOptionsMiterLimit = edgeOptionsMiterLimit;
        this.end = null;
        this.fillPathsSequentially = null;
        this.fillType = fillType;
        this.mask = mask;
        this.opacity = opacity;
        this.randomSeed = null;
        this.scribble = scribble;
        this.start = null;
        this.startEndApplyTo = null;
        this.strokeOptionsCurviness = strokeOptionsCurviness;
        this.strokeOptionsCurvinessVariation = strokeOptionsCurvinessVariation;
        this.strokeOptionsPathOverlap = null;
        this.strokeOptionsPathOverlapVariation = null;
        this.strokeOptionsSpacing = strokeOptionsSpacing;
        this.strokeOptionsSpacingVariation = null;
        this.strokeWidth = strokeWidth;
        this.wigglesPerSecond = null;
        this.wiggleType = null;
    }

    /**
     * Creates options for `CreateScribbleOptions` with positional values.
     */
    public CreateScribbleOptions(Long scribble, Double mask, Long fillType, Double edgeOptionsEdgeWidth, Long edgeOptionsEndCap, Long edgeOptionsJoin, Double edgeOptionsMiterLimit, Color4 color, Double opacity, Double angle, Double strokeWidth, Double strokeOptionsCurviness, Double strokeOptionsCurvinessVariation, Double strokeOptionsSpacing, Double strokeOptionsSpacingVariation) {
        this.angle = angle;
        this.color = color;
        this.composite = null;
        this.edgeOptionsEdgeWidth = edgeOptionsEdgeWidth;
        this.edgeOptionsEndCap = edgeOptionsEndCap;
        this.edgeOptionsJoin = edgeOptionsJoin;
        this.edgeOptionsMiterLimit = edgeOptionsMiterLimit;
        this.end = null;
        this.fillPathsSequentially = null;
        this.fillType = fillType;
        this.mask = mask;
        this.opacity = opacity;
        this.randomSeed = null;
        this.scribble = scribble;
        this.start = null;
        this.startEndApplyTo = null;
        this.strokeOptionsCurviness = strokeOptionsCurviness;
        this.strokeOptionsCurvinessVariation = strokeOptionsCurvinessVariation;
        this.strokeOptionsPathOverlap = null;
        this.strokeOptionsPathOverlapVariation = null;
        this.strokeOptionsSpacing = strokeOptionsSpacing;
        this.strokeOptionsSpacingVariation = strokeOptionsSpacingVariation;
        this.strokeWidth = strokeWidth;
        this.wigglesPerSecond = null;
        this.wiggleType = null;
    }

    /**
     * Creates options for `CreateScribbleOptions` with positional values.
     */
    public CreateScribbleOptions(Long scribble, Double mask, Long fillType, Double edgeOptionsEdgeWidth, Long edgeOptionsEndCap, Long edgeOptionsJoin, Double edgeOptionsMiterLimit, Color4 color, Double opacity, Double angle, Double strokeWidth, Double strokeOptionsCurviness, Double strokeOptionsCurvinessVariation, Double strokeOptionsSpacing, Double strokeOptionsSpacingVariation, Double strokeOptionsPathOverlap) {
        this.angle = angle;
        this.color = color;
        this.composite = null;
        this.edgeOptionsEdgeWidth = edgeOptionsEdgeWidth;
        this.edgeOptionsEndCap = edgeOptionsEndCap;
        this.edgeOptionsJoin = edgeOptionsJoin;
        this.edgeOptionsMiterLimit = edgeOptionsMiterLimit;
        this.end = null;
        this.fillPathsSequentially = null;
        this.fillType = fillType;
        this.mask = mask;
        this.opacity = opacity;
        this.randomSeed = null;
        this.scribble = scribble;
        this.start = null;
        this.startEndApplyTo = null;
        this.strokeOptionsCurviness = strokeOptionsCurviness;
        this.strokeOptionsCurvinessVariation = strokeOptionsCurvinessVariation;
        this.strokeOptionsPathOverlap = strokeOptionsPathOverlap;
        this.strokeOptionsPathOverlapVariation = null;
        this.strokeOptionsSpacing = strokeOptionsSpacing;
        this.strokeOptionsSpacingVariation = strokeOptionsSpacingVariation;
        this.strokeWidth = strokeWidth;
        this.wigglesPerSecond = null;
        this.wiggleType = null;
    }

    /**
     * Creates options for `CreateScribbleOptions` with positional values.
     */
    public CreateScribbleOptions(Long scribble, Double mask, Long fillType, Double edgeOptionsEdgeWidth, Long edgeOptionsEndCap, Long edgeOptionsJoin, Double edgeOptionsMiterLimit, Color4 color, Double opacity, Double angle, Double strokeWidth, Double strokeOptionsCurviness, Double strokeOptionsCurvinessVariation, Double strokeOptionsSpacing, Double strokeOptionsSpacingVariation, Double strokeOptionsPathOverlap, Double strokeOptionsPathOverlapVariation) {
        this.angle = angle;
        this.color = color;
        this.composite = null;
        this.edgeOptionsEdgeWidth = edgeOptionsEdgeWidth;
        this.edgeOptionsEndCap = edgeOptionsEndCap;
        this.edgeOptionsJoin = edgeOptionsJoin;
        this.edgeOptionsMiterLimit = edgeOptionsMiterLimit;
        this.end = null;
        this.fillPathsSequentially = null;
        this.fillType = fillType;
        this.mask = mask;
        this.opacity = opacity;
        this.randomSeed = null;
        this.scribble = scribble;
        this.start = null;
        this.startEndApplyTo = null;
        this.strokeOptionsCurviness = strokeOptionsCurviness;
        this.strokeOptionsCurvinessVariation = strokeOptionsCurvinessVariation;
        this.strokeOptionsPathOverlap = strokeOptionsPathOverlap;
        this.strokeOptionsPathOverlapVariation = strokeOptionsPathOverlapVariation;
        this.strokeOptionsSpacing = strokeOptionsSpacing;
        this.strokeOptionsSpacingVariation = strokeOptionsSpacingVariation;
        this.strokeWidth = strokeWidth;
        this.wigglesPerSecond = null;
        this.wiggleType = null;
    }

    /**
     * Creates options for `CreateScribbleOptions` with positional values.
     */
    public CreateScribbleOptions(Long scribble, Double mask, Long fillType, Double edgeOptionsEdgeWidth, Long edgeOptionsEndCap, Long edgeOptionsJoin, Double edgeOptionsMiterLimit, Color4 color, Double opacity, Double angle, Double strokeWidth, Double strokeOptionsCurviness, Double strokeOptionsCurvinessVariation, Double strokeOptionsSpacing, Double strokeOptionsSpacingVariation, Double strokeOptionsPathOverlap, Double strokeOptionsPathOverlapVariation, Double start) {
        this.angle = angle;
        this.color = color;
        this.composite = null;
        this.edgeOptionsEdgeWidth = edgeOptionsEdgeWidth;
        this.edgeOptionsEndCap = edgeOptionsEndCap;
        this.edgeOptionsJoin = edgeOptionsJoin;
        this.edgeOptionsMiterLimit = edgeOptionsMiterLimit;
        this.end = null;
        this.fillPathsSequentially = null;
        this.fillType = fillType;
        this.mask = mask;
        this.opacity = opacity;
        this.randomSeed = null;
        this.scribble = scribble;
        this.start = start;
        this.startEndApplyTo = null;
        this.strokeOptionsCurviness = strokeOptionsCurviness;
        this.strokeOptionsCurvinessVariation = strokeOptionsCurvinessVariation;
        this.strokeOptionsPathOverlap = strokeOptionsPathOverlap;
        this.strokeOptionsPathOverlapVariation = strokeOptionsPathOverlapVariation;
        this.strokeOptionsSpacing = strokeOptionsSpacing;
        this.strokeOptionsSpacingVariation = strokeOptionsSpacingVariation;
        this.strokeWidth = strokeWidth;
        this.wigglesPerSecond = null;
        this.wiggleType = null;
    }

    /**
     * Creates options for `CreateScribbleOptions` with positional values.
     */
    public CreateScribbleOptions(Long scribble, Double mask, Long fillType, Double edgeOptionsEdgeWidth, Long edgeOptionsEndCap, Long edgeOptionsJoin, Double edgeOptionsMiterLimit, Color4 color, Double opacity, Double angle, Double strokeWidth, Double strokeOptionsCurviness, Double strokeOptionsCurvinessVariation, Double strokeOptionsSpacing, Double strokeOptionsSpacingVariation, Double strokeOptionsPathOverlap, Double strokeOptionsPathOverlapVariation, Double start, Double end) {
        this.angle = angle;
        this.color = color;
        this.composite = null;
        this.edgeOptionsEdgeWidth = edgeOptionsEdgeWidth;
        this.edgeOptionsEndCap = edgeOptionsEndCap;
        this.edgeOptionsJoin = edgeOptionsJoin;
        this.edgeOptionsMiterLimit = edgeOptionsMiterLimit;
        this.end = end;
        this.fillPathsSequentially = null;
        this.fillType = fillType;
        this.mask = mask;
        this.opacity = opacity;
        this.randomSeed = null;
        this.scribble = scribble;
        this.start = start;
        this.startEndApplyTo = null;
        this.strokeOptionsCurviness = strokeOptionsCurviness;
        this.strokeOptionsCurvinessVariation = strokeOptionsCurvinessVariation;
        this.strokeOptionsPathOverlap = strokeOptionsPathOverlap;
        this.strokeOptionsPathOverlapVariation = strokeOptionsPathOverlapVariation;
        this.strokeOptionsSpacing = strokeOptionsSpacing;
        this.strokeOptionsSpacingVariation = strokeOptionsSpacingVariation;
        this.strokeWidth = strokeWidth;
        this.wigglesPerSecond = null;
        this.wiggleType = null;
    }

    /**
     * Creates options for `CreateScribbleOptions` with positional values.
     */
    public CreateScribbleOptions(Long scribble, Double mask, Long fillType, Double edgeOptionsEdgeWidth, Long edgeOptionsEndCap, Long edgeOptionsJoin, Double edgeOptionsMiterLimit, Color4 color, Double opacity, Double angle, Double strokeWidth, Double strokeOptionsCurviness, Double strokeOptionsCurvinessVariation, Double strokeOptionsSpacing, Double strokeOptionsSpacingVariation, Double strokeOptionsPathOverlap, Double strokeOptionsPathOverlapVariation, Double start, Double end, Long startEndApplyTo) {
        this.angle = angle;
        this.color = color;
        this.composite = null;
        this.edgeOptionsEdgeWidth = edgeOptionsEdgeWidth;
        this.edgeOptionsEndCap = edgeOptionsEndCap;
        this.edgeOptionsJoin = edgeOptionsJoin;
        this.edgeOptionsMiterLimit = edgeOptionsMiterLimit;
        this.end = end;
        this.fillPathsSequentially = null;
        this.fillType = fillType;
        this.mask = mask;
        this.opacity = opacity;
        this.randomSeed = null;
        this.scribble = scribble;
        this.start = start;
        this.startEndApplyTo = startEndApplyTo;
        this.strokeOptionsCurviness = strokeOptionsCurviness;
        this.strokeOptionsCurvinessVariation = strokeOptionsCurvinessVariation;
        this.strokeOptionsPathOverlap = strokeOptionsPathOverlap;
        this.strokeOptionsPathOverlapVariation = strokeOptionsPathOverlapVariation;
        this.strokeOptionsSpacing = strokeOptionsSpacing;
        this.strokeOptionsSpacingVariation = strokeOptionsSpacingVariation;
        this.strokeWidth = strokeWidth;
        this.wigglesPerSecond = null;
        this.wiggleType = null;
    }

    /**
     * Creates options for `CreateScribbleOptions` with positional values.
     */
    public CreateScribbleOptions(Long scribble, Double mask, Long fillType, Double edgeOptionsEdgeWidth, Long edgeOptionsEndCap, Long edgeOptionsJoin, Double edgeOptionsMiterLimit, Color4 color, Double opacity, Double angle, Double strokeWidth, Double strokeOptionsCurviness, Double strokeOptionsCurvinessVariation, Double strokeOptionsSpacing, Double strokeOptionsSpacingVariation, Double strokeOptionsPathOverlap, Double strokeOptionsPathOverlapVariation, Double start, Double end, Long startEndApplyTo, Boolean fillPathsSequentially) {
        this.angle = angle;
        this.color = color;
        this.composite = null;
        this.edgeOptionsEdgeWidth = edgeOptionsEdgeWidth;
        this.edgeOptionsEndCap = edgeOptionsEndCap;
        this.edgeOptionsJoin = edgeOptionsJoin;
        this.edgeOptionsMiterLimit = edgeOptionsMiterLimit;
        this.end = end;
        this.fillPathsSequentially = fillPathsSequentially;
        this.fillType = fillType;
        this.mask = mask;
        this.opacity = opacity;
        this.randomSeed = null;
        this.scribble = scribble;
        this.start = start;
        this.startEndApplyTo = startEndApplyTo;
        this.strokeOptionsCurviness = strokeOptionsCurviness;
        this.strokeOptionsCurvinessVariation = strokeOptionsCurvinessVariation;
        this.strokeOptionsPathOverlap = strokeOptionsPathOverlap;
        this.strokeOptionsPathOverlapVariation = strokeOptionsPathOverlapVariation;
        this.strokeOptionsSpacing = strokeOptionsSpacing;
        this.strokeOptionsSpacingVariation = strokeOptionsSpacingVariation;
        this.strokeWidth = strokeWidth;
        this.wigglesPerSecond = null;
        this.wiggleType = null;
    }

    /**
     * Creates options for `CreateScribbleOptions` with positional values.
     */
    public CreateScribbleOptions(Long scribble, Double mask, Long fillType, Double edgeOptionsEdgeWidth, Long edgeOptionsEndCap, Long edgeOptionsJoin, Double edgeOptionsMiterLimit, Color4 color, Double opacity, Double angle, Double strokeWidth, Double strokeOptionsCurviness, Double strokeOptionsCurvinessVariation, Double strokeOptionsSpacing, Double strokeOptionsSpacingVariation, Double strokeOptionsPathOverlap, Double strokeOptionsPathOverlapVariation, Double start, Double end, Long startEndApplyTo, Boolean fillPathsSequentially, Long wiggleType) {
        this.angle = angle;
        this.color = color;
        this.composite = null;
        this.edgeOptionsEdgeWidth = edgeOptionsEdgeWidth;
        this.edgeOptionsEndCap = edgeOptionsEndCap;
        this.edgeOptionsJoin = edgeOptionsJoin;
        this.edgeOptionsMiterLimit = edgeOptionsMiterLimit;
        this.end = end;
        this.fillPathsSequentially = fillPathsSequentially;
        this.fillType = fillType;
        this.mask = mask;
        this.opacity = opacity;
        this.randomSeed = null;
        this.scribble = scribble;
        this.start = start;
        this.startEndApplyTo = startEndApplyTo;
        this.strokeOptionsCurviness = strokeOptionsCurviness;
        this.strokeOptionsCurvinessVariation = strokeOptionsCurvinessVariation;
        this.strokeOptionsPathOverlap = strokeOptionsPathOverlap;
        this.strokeOptionsPathOverlapVariation = strokeOptionsPathOverlapVariation;
        this.strokeOptionsSpacing = strokeOptionsSpacing;
        this.strokeOptionsSpacingVariation = strokeOptionsSpacingVariation;
        this.strokeWidth = strokeWidth;
        this.wigglesPerSecond = null;
        this.wiggleType = wiggleType;
    }

    /**
     * Creates options for `CreateScribbleOptions` with positional values.
     */
    public CreateScribbleOptions(Long scribble, Double mask, Long fillType, Double edgeOptionsEdgeWidth, Long edgeOptionsEndCap, Long edgeOptionsJoin, Double edgeOptionsMiterLimit, Color4 color, Double opacity, Double angle, Double strokeWidth, Double strokeOptionsCurviness, Double strokeOptionsCurvinessVariation, Double strokeOptionsSpacing, Double strokeOptionsSpacingVariation, Double strokeOptionsPathOverlap, Double strokeOptionsPathOverlapVariation, Double start, Double end, Long startEndApplyTo, Boolean fillPathsSequentially, Long wiggleType, Double wigglesPerSecond) {
        this.angle = angle;
        this.color = color;
        this.composite = null;
        this.edgeOptionsEdgeWidth = edgeOptionsEdgeWidth;
        this.edgeOptionsEndCap = edgeOptionsEndCap;
        this.edgeOptionsJoin = edgeOptionsJoin;
        this.edgeOptionsMiterLimit = edgeOptionsMiterLimit;
        this.end = end;
        this.fillPathsSequentially = fillPathsSequentially;
        this.fillType = fillType;
        this.mask = mask;
        this.opacity = opacity;
        this.randomSeed = null;
        this.scribble = scribble;
        this.start = start;
        this.startEndApplyTo = startEndApplyTo;
        this.strokeOptionsCurviness = strokeOptionsCurviness;
        this.strokeOptionsCurvinessVariation = strokeOptionsCurvinessVariation;
        this.strokeOptionsPathOverlap = strokeOptionsPathOverlap;
        this.strokeOptionsPathOverlapVariation = strokeOptionsPathOverlapVariation;
        this.strokeOptionsSpacing = strokeOptionsSpacing;
        this.strokeOptionsSpacingVariation = strokeOptionsSpacingVariation;
        this.strokeWidth = strokeWidth;
        this.wigglesPerSecond = wigglesPerSecond;
        this.wiggleType = wiggleType;
    }

    /**
     * Creates options for `CreateScribbleOptions` with positional values.
     */
    public CreateScribbleOptions(Long scribble, Double mask, Long fillType, Double edgeOptionsEdgeWidth, Long edgeOptionsEndCap, Long edgeOptionsJoin, Double edgeOptionsMiterLimit, Color4 color, Double opacity, Double angle, Double strokeWidth, Double strokeOptionsCurviness, Double strokeOptionsCurvinessVariation, Double strokeOptionsSpacing, Double strokeOptionsSpacingVariation, Double strokeOptionsPathOverlap, Double strokeOptionsPathOverlapVariation, Double start, Double end, Long startEndApplyTo, Boolean fillPathsSequentially, Long wiggleType, Double wigglesPerSecond, Double randomSeed) {
        this.angle = angle;
        this.color = color;
        this.composite = null;
        this.edgeOptionsEdgeWidth = edgeOptionsEdgeWidth;
        this.edgeOptionsEndCap = edgeOptionsEndCap;
        this.edgeOptionsJoin = edgeOptionsJoin;
        this.edgeOptionsMiterLimit = edgeOptionsMiterLimit;
        this.end = end;
        this.fillPathsSequentially = fillPathsSequentially;
        this.fillType = fillType;
        this.mask = mask;
        this.opacity = opacity;
        this.randomSeed = randomSeed;
        this.scribble = scribble;
        this.start = start;
        this.startEndApplyTo = startEndApplyTo;
        this.strokeOptionsCurviness = strokeOptionsCurviness;
        this.strokeOptionsCurvinessVariation = strokeOptionsCurvinessVariation;
        this.strokeOptionsPathOverlap = strokeOptionsPathOverlap;
        this.strokeOptionsPathOverlapVariation = strokeOptionsPathOverlapVariation;
        this.strokeOptionsSpacing = strokeOptionsSpacing;
        this.strokeOptionsSpacingVariation = strokeOptionsSpacingVariation;
        this.strokeWidth = strokeWidth;
        this.wigglesPerSecond = wigglesPerSecond;
        this.wiggleType = wiggleType;
    }

    /**
     * Creates options for `CreateScribbleOptions` with positional values.
     */
    public CreateScribbleOptions(Long scribble, Double mask, Long fillType, Double edgeOptionsEdgeWidth, Long edgeOptionsEndCap, Long edgeOptionsJoin, Double edgeOptionsMiterLimit, Color4 color, Double opacity, Double angle, Double strokeWidth, Double strokeOptionsCurviness, Double strokeOptionsCurvinessVariation, Double strokeOptionsSpacing, Double strokeOptionsSpacingVariation, Double strokeOptionsPathOverlap, Double strokeOptionsPathOverlapVariation, Double start, Double end, Long startEndApplyTo, Boolean fillPathsSequentially, Long wiggleType, Double wigglesPerSecond, Double randomSeed, Long composite) {
        this.angle = angle;
        this.color = color;
        this.composite = composite;
        this.edgeOptionsEdgeWidth = edgeOptionsEdgeWidth;
        this.edgeOptionsEndCap = edgeOptionsEndCap;
        this.edgeOptionsJoin = edgeOptionsJoin;
        this.edgeOptionsMiterLimit = edgeOptionsMiterLimit;
        this.end = end;
        this.fillPathsSequentially = fillPathsSequentially;
        this.fillType = fillType;
        this.mask = mask;
        this.opacity = opacity;
        this.randomSeed = randomSeed;
        this.scribble = scribble;
        this.start = start;
        this.startEndApplyTo = startEndApplyTo;
        this.strokeOptionsCurviness = strokeOptionsCurviness;
        this.strokeOptionsCurvinessVariation = strokeOptionsCurvinessVariation;
        this.strokeOptionsPathOverlap = strokeOptionsPathOverlap;
        this.strokeOptionsPathOverlapVariation = strokeOptionsPathOverlapVariation;
        this.strokeOptionsSpacing = strokeOptionsSpacing;
        this.strokeOptionsSpacingVariation = strokeOptionsSpacingVariation;
        this.strokeWidth = strokeWidth;
        this.wigglesPerSecond = wigglesPerSecond;
        this.wiggleType = wiggleType;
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
     * Builder for {@link CreateScribbleOptions}.
     */
    public static final class Builder {
        private Double angle;
        private Color4 color;
        private Long composite;
        private Double edgeOptionsEdgeWidth;
        private Long edgeOptionsEndCap;
        private Long edgeOptionsJoin;
        private Double edgeOptionsMiterLimit;
        private Double end;
        private Boolean fillPathsSequentially;
        private Long fillType;
        private Double mask;
        private Double opacity;
        private Double randomSeed;
        private Long scribble;
        private Double start;
        private Long startEndApplyTo;
        private Double strokeOptionsCurviness;
        private Double strokeOptionsCurvinessVariation;
        private Double strokeOptionsPathOverlap;
        private Double strokeOptionsPathOverlapVariation;
        private Double strokeOptionsSpacing;
        private Double strokeOptionsSpacingVariation;
        private Double strokeWidth;
        private Double wigglesPerSecond;
        private Long wiggleType;

        /**
         * Angle.
         */
        public Builder angle(Double value) {
            this.angle = value;
            return this;
        }

        /**
         * Color.
         */
        public Builder color(Color4 value) {
            this.color = value;
            return this;
        }

        /**
         * Composite (0: On Original Image, 1: On Transparent, 2: Reveal Original Image).
         */
        public Builder composite(Long value) {
            this.composite = value;
            return this;
        }

        /**
         * Edge Width [range 0..1000].
         */
        public Builder edgeOptionsEdgeWidth(Double value) {
            this.edgeOptionsEdgeWidth = value;
            return this;
        }

        /**
         * End Cap (0: Round, 1: Butt, 2: Projecting).
         */
        public Builder edgeOptionsEndCap(Long value) {
            this.edgeOptionsEndCap = value;
            return this;
        }

        /**
         * Join (0: Round, 1: Miter, 2: Bevel).
         */
        public Builder edgeOptionsJoin(Long value) {
            this.edgeOptionsJoin = value;
            return this;
        }

        /**
         * Miter Limit [range 1..100].
         */
        public Builder edgeOptionsMiterLimit(Double value) {
            this.edgeOptionsMiterLimit = value;
            return this;
        }

        /**
         * End [range 0..100].
         */
        public Builder end(Double value) {
            this.end = value;
            return this;
        }

        /**
         * Fill Paths Sequentially.
         */
        public Builder fillPathsSequentially(Boolean value) {
            this.fillPathsSequentially = value;
            return this;
        }

        /**
         * Fill Type (0: Inside, 1: Centered Edge, 2: Inside Edge, 3: Outside Edge, 4: Left Edge, 5: Right Edge).
         */
        public Builder fillType(Long value) {
            this.fillType = value;
            return this;
        }

        /**
         * Mask.
         */
        public Builder mask(Double value) {
            this.mask = value;
            return this;
        }

        /**
         * Opacity [range 0..100].
         */
        public Builder opacity(Double value) {
            this.opacity = value;
            return this;
        }

        /**
         * Random Seed [range 0..10000].
         */
        public Builder randomSeed(Double value) {
            this.randomSeed = value;
            return this;
        }

        /**
         * Scribble (0: Single Mask, 1: All Masks, 2: All Masks Using Modes).
         */
        public Builder scribble(Long value) {
            this.scribble = value;
            return this;
        }

        /**
         * Start [range 0..100].
         */
        public Builder start(Double value) {
            this.start = value;
            return this;
        }

        /**
         * Start/End Apply To (0: All Strokes, 1: Each Stroke).
         */
        public Builder startEndApplyTo(Long value) {
            this.startEndApplyTo = value;
            return this;
        }

        /**
         * Curviness [range 0..100].
         */
        public Builder strokeOptionsCurviness(Double value) {
            this.strokeOptionsCurviness = value;
            return this;
        }

        /**
         * Curviness Variation [range 0..100].
         */
        public Builder strokeOptionsCurvinessVariation(Double value) {
            this.strokeOptionsCurvinessVariation = value;
            return this;
        }

        /**
         * Path Overlap [range -100..100].
         */
        public Builder strokeOptionsPathOverlap(Double value) {
            this.strokeOptionsPathOverlap = value;
            return this;
        }

        /**
         * Path Overlap Variation [range 0..100].
         */
        public Builder strokeOptionsPathOverlapVariation(Double value) {
            this.strokeOptionsPathOverlapVariation = value;
            return this;
        }

        /**
         * Spacing [range 0.1..100].
         */
        public Builder strokeOptionsSpacing(Double value) {
            this.strokeOptionsSpacing = value;
            return this;
        }

        /**
         * Spacing Variation [range 0..100].
         */
        public Builder strokeOptionsSpacingVariation(Double value) {
            this.strokeOptionsSpacingVariation = value;
            return this;
        }

        /**
         * Stroke Width [range 0.1..50].
         */
        public Builder strokeWidth(Double value) {
            this.strokeWidth = value;
            return this;
        }

        /**
         * Wiggles/Second [range 0..100].
         */
        public Builder wigglesPerSecond(Double value) {
            this.wigglesPerSecond = value;
            return this;
        }

        /**
         * Wiggle Type (0: Static, 1: Jumpy, 2: Smooth).
         */
        public Builder wiggleType(Long value) {
            this.wiggleType = value;
            return this;
        }

        /**
         * Builds the options.
         *
         * @return the built options
         */
        public CreateScribbleOptions build() {
            return new CreateScribbleOptions(this);
        }
    }
}
