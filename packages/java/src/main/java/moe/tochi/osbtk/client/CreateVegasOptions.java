package moe.tochi.osbtk.client;

import moe.tochi.osbtk.model.Color4;
import java.util.List;
import java.util.Map;

/**
 * Request to create the `Vegas` Generate effect.
 */
public final class CreateVegasOptions {
    /**
     * Rendering: Blend Mode (0: Transparent, 1: Over, 2: Under, 3: Stencil).
     */
    public final Long blendMode;
    /**
     * Image Contours: Channel (0: Intensity, 1: Red, 2: Green, 3: Blue, 4: Alpha).
     */
    public final Long channel;
    /**
     * Rendering: Color.
     */
    public final Color4 color;
    /**
     * Rendering: End Opacity [range 0..1].
     */
    public final Double endOpacity;
    /**
     * Rendering: Hardness [range 0..1].
     */
    public final Double hardness;
    /**
     * Image Contours: If Layer Sizes Differ (0: Center, 1: Stretch to Fit).
     */
    public final Long ifLayerSizesDiffer;
    /**
     * Image Contours: Input Layer.
     */
    public final Integer inputLayer;
    /**
     * Image Contours: Invert Input.
     */
    public final Boolean invertInput;
    /**
     * Segments: Length [range 0..1].
     */
    public final Double length;
    /**
     * Rendering: Mid-point Opacity [range 0..1].
     */
    public final Double midpointOpacity;
    /**
     * Rendering: Mid-point Position [range 0..1].
     */
    public final Double midpointPosition;
    /**
     * Mask/Path: Path.
     */
    public final Double path;
    /**
     * Image Contours: Pre-Blur [range 0..100].
     */
    public final Double preBlur;
    /**
     * Segments: Random Phase.
     */
    public final Boolean randomPhase;
    /**
     * Segments: Random Seed [range 1..10000].
     */
    public final Double randomSeed;
    /**
     * Image Contours: Render (0: All Contours, 1: Selected Contour).
     */
    public final Long renderMode;
    /**
     * Segments: Rotation.
     */
    public final Double rotation;
    /**
     * Segments: Segment Distribution (0: Bunched, 1: Even).
     */
    public final Long segmentDistribution;
    /**
     * Segments: Segments [range 1..1000].
     */
    public final Double segments;
    /**
     * Image Contours: Selected Contour [range 1..1000].
     */
    public final Double selectedContour;
    /**
     * Image Contours: Shorter Contours Have (0: Same Number of Segments, 1: Fewer Segments).
     */
    public final Long shorterContoursHave;
    /**
     * Rendering: Start Opacity [range 0..1].
     */
    public final Double startOpacity;
    /**
     * Stroke (0: Image Contours, 1: Mask/Path).
     */
    public final Long stroke;
    /**
     * Image Contours: Threshold [range 0..100].
     */
    public final Double threshold;
    /**
     * Image Contours: Tolerance [range 0..1].
     */
    public final Double tolerance;
    /**
     * Rendering: Width [range 0..100].
     */
    public final Double width;

    private CreateVegasOptions(Builder builder) {
        this.blendMode = builder.blendMode;
        this.channel = builder.channel;
        this.color = builder.color;
        this.endOpacity = builder.endOpacity;
        this.hardness = builder.hardness;
        this.ifLayerSizesDiffer = builder.ifLayerSizesDiffer;
        this.inputLayer = builder.inputLayer;
        this.invertInput = builder.invertInput;
        this.length = builder.length;
        this.midpointOpacity = builder.midpointOpacity;
        this.midpointPosition = builder.midpointPosition;
        this.path = builder.path;
        this.preBlur = builder.preBlur;
        this.randomPhase = builder.randomPhase;
        this.randomSeed = builder.randomSeed;
        this.renderMode = builder.renderMode;
        this.rotation = builder.rotation;
        this.segmentDistribution = builder.segmentDistribution;
        this.segments = builder.segments;
        this.selectedContour = builder.selectedContour;
        this.shorterContoursHave = builder.shorterContoursHave;
        this.startOpacity = builder.startOpacity;
        this.stroke = builder.stroke;
        this.threshold = builder.threshold;
        this.tolerance = builder.tolerance;
        this.width = builder.width;
    }

    /**
     * Creates options for `CreateVegasOptions` with positional values.
     */
    public CreateVegasOptions() {
        this.blendMode = null;
        this.channel = null;
        this.color = null;
        this.endOpacity = null;
        this.hardness = null;
        this.ifLayerSizesDiffer = null;
        this.inputLayer = null;
        this.invertInput = null;
        this.length = null;
        this.midpointOpacity = null;
        this.midpointPosition = null;
        this.path = null;
        this.preBlur = null;
        this.randomPhase = null;
        this.randomSeed = null;
        this.renderMode = null;
        this.rotation = null;
        this.segmentDistribution = null;
        this.segments = null;
        this.selectedContour = null;
        this.shorterContoursHave = null;
        this.startOpacity = null;
        this.stroke = null;
        this.threshold = null;
        this.tolerance = null;
        this.width = null;
    }

    /**
     * Creates options for `CreateVegasOptions` with positional values.
     */
    public CreateVegasOptions(Long stroke) {
        this.blendMode = null;
        this.channel = null;
        this.color = null;
        this.endOpacity = null;
        this.hardness = null;
        this.ifLayerSizesDiffer = null;
        this.inputLayer = null;
        this.invertInput = null;
        this.length = null;
        this.midpointOpacity = null;
        this.midpointPosition = null;
        this.path = null;
        this.preBlur = null;
        this.randomPhase = null;
        this.randomSeed = null;
        this.renderMode = null;
        this.rotation = null;
        this.segmentDistribution = null;
        this.segments = null;
        this.selectedContour = null;
        this.shorterContoursHave = null;
        this.startOpacity = null;
        this.stroke = stroke;
        this.threshold = null;
        this.tolerance = null;
        this.width = null;
    }

    /**
     * Creates options for `CreateVegasOptions` with positional values.
     */
    public CreateVegasOptions(Long stroke, Integer inputLayer) {
        this.blendMode = null;
        this.channel = null;
        this.color = null;
        this.endOpacity = null;
        this.hardness = null;
        this.ifLayerSizesDiffer = null;
        this.inputLayer = inputLayer;
        this.invertInput = null;
        this.length = null;
        this.midpointOpacity = null;
        this.midpointPosition = null;
        this.path = null;
        this.preBlur = null;
        this.randomPhase = null;
        this.randomSeed = null;
        this.renderMode = null;
        this.rotation = null;
        this.segmentDistribution = null;
        this.segments = null;
        this.selectedContour = null;
        this.shorterContoursHave = null;
        this.startOpacity = null;
        this.stroke = stroke;
        this.threshold = null;
        this.tolerance = null;
        this.width = null;
    }

    /**
     * Creates options for `CreateVegasOptions` with positional values.
     */
    public CreateVegasOptions(Long stroke, Integer inputLayer, Boolean invertInput) {
        this.blendMode = null;
        this.channel = null;
        this.color = null;
        this.endOpacity = null;
        this.hardness = null;
        this.ifLayerSizesDiffer = null;
        this.inputLayer = inputLayer;
        this.invertInput = invertInput;
        this.length = null;
        this.midpointOpacity = null;
        this.midpointPosition = null;
        this.path = null;
        this.preBlur = null;
        this.randomPhase = null;
        this.randomSeed = null;
        this.renderMode = null;
        this.rotation = null;
        this.segmentDistribution = null;
        this.segments = null;
        this.selectedContour = null;
        this.shorterContoursHave = null;
        this.startOpacity = null;
        this.stroke = stroke;
        this.threshold = null;
        this.tolerance = null;
        this.width = null;
    }

    /**
     * Creates options for `CreateVegasOptions` with positional values.
     */
    public CreateVegasOptions(Long stroke, Integer inputLayer, Boolean invertInput, Long ifLayerSizesDiffer) {
        this.blendMode = null;
        this.channel = null;
        this.color = null;
        this.endOpacity = null;
        this.hardness = null;
        this.ifLayerSizesDiffer = ifLayerSizesDiffer;
        this.inputLayer = inputLayer;
        this.invertInput = invertInput;
        this.length = null;
        this.midpointOpacity = null;
        this.midpointPosition = null;
        this.path = null;
        this.preBlur = null;
        this.randomPhase = null;
        this.randomSeed = null;
        this.renderMode = null;
        this.rotation = null;
        this.segmentDistribution = null;
        this.segments = null;
        this.selectedContour = null;
        this.shorterContoursHave = null;
        this.startOpacity = null;
        this.stroke = stroke;
        this.threshold = null;
        this.tolerance = null;
        this.width = null;
    }

    /**
     * Creates options for `CreateVegasOptions` with positional values.
     */
    public CreateVegasOptions(Long stroke, Integer inputLayer, Boolean invertInput, Long ifLayerSizesDiffer, Long channel) {
        this.blendMode = null;
        this.channel = channel;
        this.color = null;
        this.endOpacity = null;
        this.hardness = null;
        this.ifLayerSizesDiffer = ifLayerSizesDiffer;
        this.inputLayer = inputLayer;
        this.invertInput = invertInput;
        this.length = null;
        this.midpointOpacity = null;
        this.midpointPosition = null;
        this.path = null;
        this.preBlur = null;
        this.randomPhase = null;
        this.randomSeed = null;
        this.renderMode = null;
        this.rotation = null;
        this.segmentDistribution = null;
        this.segments = null;
        this.selectedContour = null;
        this.shorterContoursHave = null;
        this.startOpacity = null;
        this.stroke = stroke;
        this.threshold = null;
        this.tolerance = null;
        this.width = null;
    }

    /**
     * Creates options for `CreateVegasOptions` with positional values.
     */
    public CreateVegasOptions(Long stroke, Integer inputLayer, Boolean invertInput, Long ifLayerSizesDiffer, Long channel, Double threshold) {
        this.blendMode = null;
        this.channel = channel;
        this.color = null;
        this.endOpacity = null;
        this.hardness = null;
        this.ifLayerSizesDiffer = ifLayerSizesDiffer;
        this.inputLayer = inputLayer;
        this.invertInput = invertInput;
        this.length = null;
        this.midpointOpacity = null;
        this.midpointPosition = null;
        this.path = null;
        this.preBlur = null;
        this.randomPhase = null;
        this.randomSeed = null;
        this.renderMode = null;
        this.rotation = null;
        this.segmentDistribution = null;
        this.segments = null;
        this.selectedContour = null;
        this.shorterContoursHave = null;
        this.startOpacity = null;
        this.stroke = stroke;
        this.threshold = threshold;
        this.tolerance = null;
        this.width = null;
    }

    /**
     * Creates options for `CreateVegasOptions` with positional values.
     */
    public CreateVegasOptions(Long stroke, Integer inputLayer, Boolean invertInput, Long ifLayerSizesDiffer, Long channel, Double threshold, Double preBlur) {
        this.blendMode = null;
        this.channel = channel;
        this.color = null;
        this.endOpacity = null;
        this.hardness = null;
        this.ifLayerSizesDiffer = ifLayerSizesDiffer;
        this.inputLayer = inputLayer;
        this.invertInput = invertInput;
        this.length = null;
        this.midpointOpacity = null;
        this.midpointPosition = null;
        this.path = null;
        this.preBlur = preBlur;
        this.randomPhase = null;
        this.randomSeed = null;
        this.renderMode = null;
        this.rotation = null;
        this.segmentDistribution = null;
        this.segments = null;
        this.selectedContour = null;
        this.shorterContoursHave = null;
        this.startOpacity = null;
        this.stroke = stroke;
        this.threshold = threshold;
        this.tolerance = null;
        this.width = null;
    }

    /**
     * Creates options for `CreateVegasOptions` with positional values.
     */
    public CreateVegasOptions(Long stroke, Integer inputLayer, Boolean invertInput, Long ifLayerSizesDiffer, Long channel, Double threshold, Double preBlur, Double tolerance) {
        this.blendMode = null;
        this.channel = channel;
        this.color = null;
        this.endOpacity = null;
        this.hardness = null;
        this.ifLayerSizesDiffer = ifLayerSizesDiffer;
        this.inputLayer = inputLayer;
        this.invertInput = invertInput;
        this.length = null;
        this.midpointOpacity = null;
        this.midpointPosition = null;
        this.path = null;
        this.preBlur = preBlur;
        this.randomPhase = null;
        this.randomSeed = null;
        this.renderMode = null;
        this.rotation = null;
        this.segmentDistribution = null;
        this.segments = null;
        this.selectedContour = null;
        this.shorterContoursHave = null;
        this.startOpacity = null;
        this.stroke = stroke;
        this.threshold = threshold;
        this.tolerance = tolerance;
        this.width = null;
    }

    /**
     * Creates options for `CreateVegasOptions` with positional values.
     */
    public CreateVegasOptions(Long stroke, Integer inputLayer, Boolean invertInput, Long ifLayerSizesDiffer, Long channel, Double threshold, Double preBlur, Double tolerance, Long renderMode) {
        this.blendMode = null;
        this.channel = channel;
        this.color = null;
        this.endOpacity = null;
        this.hardness = null;
        this.ifLayerSizesDiffer = ifLayerSizesDiffer;
        this.inputLayer = inputLayer;
        this.invertInput = invertInput;
        this.length = null;
        this.midpointOpacity = null;
        this.midpointPosition = null;
        this.path = null;
        this.preBlur = preBlur;
        this.randomPhase = null;
        this.randomSeed = null;
        this.renderMode = renderMode;
        this.rotation = null;
        this.segmentDistribution = null;
        this.segments = null;
        this.selectedContour = null;
        this.shorterContoursHave = null;
        this.startOpacity = null;
        this.stroke = stroke;
        this.threshold = threshold;
        this.tolerance = tolerance;
        this.width = null;
    }

    /**
     * Creates options for `CreateVegasOptions` with positional values.
     */
    public CreateVegasOptions(Long stroke, Integer inputLayer, Boolean invertInput, Long ifLayerSizesDiffer, Long channel, Double threshold, Double preBlur, Double tolerance, Long renderMode, Double selectedContour) {
        this.blendMode = null;
        this.channel = channel;
        this.color = null;
        this.endOpacity = null;
        this.hardness = null;
        this.ifLayerSizesDiffer = ifLayerSizesDiffer;
        this.inputLayer = inputLayer;
        this.invertInput = invertInput;
        this.length = null;
        this.midpointOpacity = null;
        this.midpointPosition = null;
        this.path = null;
        this.preBlur = preBlur;
        this.randomPhase = null;
        this.randomSeed = null;
        this.renderMode = renderMode;
        this.rotation = null;
        this.segmentDistribution = null;
        this.segments = null;
        this.selectedContour = selectedContour;
        this.shorterContoursHave = null;
        this.startOpacity = null;
        this.stroke = stroke;
        this.threshold = threshold;
        this.tolerance = tolerance;
        this.width = null;
    }

    /**
     * Creates options for `CreateVegasOptions` with positional values.
     */
    public CreateVegasOptions(Long stroke, Integer inputLayer, Boolean invertInput, Long ifLayerSizesDiffer, Long channel, Double threshold, Double preBlur, Double tolerance, Long renderMode, Double selectedContour, Long shorterContoursHave) {
        this.blendMode = null;
        this.channel = channel;
        this.color = null;
        this.endOpacity = null;
        this.hardness = null;
        this.ifLayerSizesDiffer = ifLayerSizesDiffer;
        this.inputLayer = inputLayer;
        this.invertInput = invertInput;
        this.length = null;
        this.midpointOpacity = null;
        this.midpointPosition = null;
        this.path = null;
        this.preBlur = preBlur;
        this.randomPhase = null;
        this.randomSeed = null;
        this.renderMode = renderMode;
        this.rotation = null;
        this.segmentDistribution = null;
        this.segments = null;
        this.selectedContour = selectedContour;
        this.shorterContoursHave = shorterContoursHave;
        this.startOpacity = null;
        this.stroke = stroke;
        this.threshold = threshold;
        this.tolerance = tolerance;
        this.width = null;
    }

    /**
     * Creates options for `CreateVegasOptions` with positional values.
     */
    public CreateVegasOptions(Long stroke, Integer inputLayer, Boolean invertInput, Long ifLayerSizesDiffer, Long channel, Double threshold, Double preBlur, Double tolerance, Long renderMode, Double selectedContour, Long shorterContoursHave, Double path) {
        this.blendMode = null;
        this.channel = channel;
        this.color = null;
        this.endOpacity = null;
        this.hardness = null;
        this.ifLayerSizesDiffer = ifLayerSizesDiffer;
        this.inputLayer = inputLayer;
        this.invertInput = invertInput;
        this.length = null;
        this.midpointOpacity = null;
        this.midpointPosition = null;
        this.path = path;
        this.preBlur = preBlur;
        this.randomPhase = null;
        this.randomSeed = null;
        this.renderMode = renderMode;
        this.rotation = null;
        this.segmentDistribution = null;
        this.segments = null;
        this.selectedContour = selectedContour;
        this.shorterContoursHave = shorterContoursHave;
        this.startOpacity = null;
        this.stroke = stroke;
        this.threshold = threshold;
        this.tolerance = tolerance;
        this.width = null;
    }

    /**
     * Creates options for `CreateVegasOptions` with positional values.
     */
    public CreateVegasOptions(Long stroke, Integer inputLayer, Boolean invertInput, Long ifLayerSizesDiffer, Long channel, Double threshold, Double preBlur, Double tolerance, Long renderMode, Double selectedContour, Long shorterContoursHave, Double path, Double segments) {
        this.blendMode = null;
        this.channel = channel;
        this.color = null;
        this.endOpacity = null;
        this.hardness = null;
        this.ifLayerSizesDiffer = ifLayerSizesDiffer;
        this.inputLayer = inputLayer;
        this.invertInput = invertInput;
        this.length = null;
        this.midpointOpacity = null;
        this.midpointPosition = null;
        this.path = path;
        this.preBlur = preBlur;
        this.randomPhase = null;
        this.randomSeed = null;
        this.renderMode = renderMode;
        this.rotation = null;
        this.segmentDistribution = null;
        this.segments = segments;
        this.selectedContour = selectedContour;
        this.shorterContoursHave = shorterContoursHave;
        this.startOpacity = null;
        this.stroke = stroke;
        this.threshold = threshold;
        this.tolerance = tolerance;
        this.width = null;
    }

    /**
     * Creates options for `CreateVegasOptions` with positional values.
     */
    public CreateVegasOptions(Long stroke, Integer inputLayer, Boolean invertInput, Long ifLayerSizesDiffer, Long channel, Double threshold, Double preBlur, Double tolerance, Long renderMode, Double selectedContour, Long shorterContoursHave, Double path, Double segments, Double length) {
        this.blendMode = null;
        this.channel = channel;
        this.color = null;
        this.endOpacity = null;
        this.hardness = null;
        this.ifLayerSizesDiffer = ifLayerSizesDiffer;
        this.inputLayer = inputLayer;
        this.invertInput = invertInput;
        this.length = length;
        this.midpointOpacity = null;
        this.midpointPosition = null;
        this.path = path;
        this.preBlur = preBlur;
        this.randomPhase = null;
        this.randomSeed = null;
        this.renderMode = renderMode;
        this.rotation = null;
        this.segmentDistribution = null;
        this.segments = segments;
        this.selectedContour = selectedContour;
        this.shorterContoursHave = shorterContoursHave;
        this.startOpacity = null;
        this.stroke = stroke;
        this.threshold = threshold;
        this.tolerance = tolerance;
        this.width = null;
    }

    /**
     * Creates options for `CreateVegasOptions` with positional values.
     */
    public CreateVegasOptions(Long stroke, Integer inputLayer, Boolean invertInput, Long ifLayerSizesDiffer, Long channel, Double threshold, Double preBlur, Double tolerance, Long renderMode, Double selectedContour, Long shorterContoursHave, Double path, Double segments, Double length, Long segmentDistribution) {
        this.blendMode = null;
        this.channel = channel;
        this.color = null;
        this.endOpacity = null;
        this.hardness = null;
        this.ifLayerSizesDiffer = ifLayerSizesDiffer;
        this.inputLayer = inputLayer;
        this.invertInput = invertInput;
        this.length = length;
        this.midpointOpacity = null;
        this.midpointPosition = null;
        this.path = path;
        this.preBlur = preBlur;
        this.randomPhase = null;
        this.randomSeed = null;
        this.renderMode = renderMode;
        this.rotation = null;
        this.segmentDistribution = segmentDistribution;
        this.segments = segments;
        this.selectedContour = selectedContour;
        this.shorterContoursHave = shorterContoursHave;
        this.startOpacity = null;
        this.stroke = stroke;
        this.threshold = threshold;
        this.tolerance = tolerance;
        this.width = null;
    }

    /**
     * Creates options for `CreateVegasOptions` with positional values.
     */
    public CreateVegasOptions(Long stroke, Integer inputLayer, Boolean invertInput, Long ifLayerSizesDiffer, Long channel, Double threshold, Double preBlur, Double tolerance, Long renderMode, Double selectedContour, Long shorterContoursHave, Double path, Double segments, Double length, Long segmentDistribution, Double rotation) {
        this.blendMode = null;
        this.channel = channel;
        this.color = null;
        this.endOpacity = null;
        this.hardness = null;
        this.ifLayerSizesDiffer = ifLayerSizesDiffer;
        this.inputLayer = inputLayer;
        this.invertInput = invertInput;
        this.length = length;
        this.midpointOpacity = null;
        this.midpointPosition = null;
        this.path = path;
        this.preBlur = preBlur;
        this.randomPhase = null;
        this.randomSeed = null;
        this.renderMode = renderMode;
        this.rotation = rotation;
        this.segmentDistribution = segmentDistribution;
        this.segments = segments;
        this.selectedContour = selectedContour;
        this.shorterContoursHave = shorterContoursHave;
        this.startOpacity = null;
        this.stroke = stroke;
        this.threshold = threshold;
        this.tolerance = tolerance;
        this.width = null;
    }

    /**
     * Creates options for `CreateVegasOptions` with positional values.
     */
    public CreateVegasOptions(Long stroke, Integer inputLayer, Boolean invertInput, Long ifLayerSizesDiffer, Long channel, Double threshold, Double preBlur, Double tolerance, Long renderMode, Double selectedContour, Long shorterContoursHave, Double path, Double segments, Double length, Long segmentDistribution, Double rotation, Boolean randomPhase) {
        this.blendMode = null;
        this.channel = channel;
        this.color = null;
        this.endOpacity = null;
        this.hardness = null;
        this.ifLayerSizesDiffer = ifLayerSizesDiffer;
        this.inputLayer = inputLayer;
        this.invertInput = invertInput;
        this.length = length;
        this.midpointOpacity = null;
        this.midpointPosition = null;
        this.path = path;
        this.preBlur = preBlur;
        this.randomPhase = randomPhase;
        this.randomSeed = null;
        this.renderMode = renderMode;
        this.rotation = rotation;
        this.segmentDistribution = segmentDistribution;
        this.segments = segments;
        this.selectedContour = selectedContour;
        this.shorterContoursHave = shorterContoursHave;
        this.startOpacity = null;
        this.stroke = stroke;
        this.threshold = threshold;
        this.tolerance = tolerance;
        this.width = null;
    }

    /**
     * Creates options for `CreateVegasOptions` with positional values.
     */
    public CreateVegasOptions(Long stroke, Integer inputLayer, Boolean invertInput, Long ifLayerSizesDiffer, Long channel, Double threshold, Double preBlur, Double tolerance, Long renderMode, Double selectedContour, Long shorterContoursHave, Double path, Double segments, Double length, Long segmentDistribution, Double rotation, Boolean randomPhase, Double randomSeed) {
        this.blendMode = null;
        this.channel = channel;
        this.color = null;
        this.endOpacity = null;
        this.hardness = null;
        this.ifLayerSizesDiffer = ifLayerSizesDiffer;
        this.inputLayer = inputLayer;
        this.invertInput = invertInput;
        this.length = length;
        this.midpointOpacity = null;
        this.midpointPosition = null;
        this.path = path;
        this.preBlur = preBlur;
        this.randomPhase = randomPhase;
        this.randomSeed = randomSeed;
        this.renderMode = renderMode;
        this.rotation = rotation;
        this.segmentDistribution = segmentDistribution;
        this.segments = segments;
        this.selectedContour = selectedContour;
        this.shorterContoursHave = shorterContoursHave;
        this.startOpacity = null;
        this.stroke = stroke;
        this.threshold = threshold;
        this.tolerance = tolerance;
        this.width = null;
    }

    /**
     * Creates options for `CreateVegasOptions` with positional values.
     */
    public CreateVegasOptions(Long stroke, Integer inputLayer, Boolean invertInput, Long ifLayerSizesDiffer, Long channel, Double threshold, Double preBlur, Double tolerance, Long renderMode, Double selectedContour, Long shorterContoursHave, Double path, Double segments, Double length, Long segmentDistribution, Double rotation, Boolean randomPhase, Double randomSeed, Long blendMode) {
        this.blendMode = blendMode;
        this.channel = channel;
        this.color = null;
        this.endOpacity = null;
        this.hardness = null;
        this.ifLayerSizesDiffer = ifLayerSizesDiffer;
        this.inputLayer = inputLayer;
        this.invertInput = invertInput;
        this.length = length;
        this.midpointOpacity = null;
        this.midpointPosition = null;
        this.path = path;
        this.preBlur = preBlur;
        this.randomPhase = randomPhase;
        this.randomSeed = randomSeed;
        this.renderMode = renderMode;
        this.rotation = rotation;
        this.segmentDistribution = segmentDistribution;
        this.segments = segments;
        this.selectedContour = selectedContour;
        this.shorterContoursHave = shorterContoursHave;
        this.startOpacity = null;
        this.stroke = stroke;
        this.threshold = threshold;
        this.tolerance = tolerance;
        this.width = null;
    }

    /**
     * Creates options for `CreateVegasOptions` with positional values.
     */
    public CreateVegasOptions(Long stroke, Integer inputLayer, Boolean invertInput, Long ifLayerSizesDiffer, Long channel, Double threshold, Double preBlur, Double tolerance, Long renderMode, Double selectedContour, Long shorterContoursHave, Double path, Double segments, Double length, Long segmentDistribution, Double rotation, Boolean randomPhase, Double randomSeed, Long blendMode, Color4 color) {
        this.blendMode = blendMode;
        this.channel = channel;
        this.color = color;
        this.endOpacity = null;
        this.hardness = null;
        this.ifLayerSizesDiffer = ifLayerSizesDiffer;
        this.inputLayer = inputLayer;
        this.invertInput = invertInput;
        this.length = length;
        this.midpointOpacity = null;
        this.midpointPosition = null;
        this.path = path;
        this.preBlur = preBlur;
        this.randomPhase = randomPhase;
        this.randomSeed = randomSeed;
        this.renderMode = renderMode;
        this.rotation = rotation;
        this.segmentDistribution = segmentDistribution;
        this.segments = segments;
        this.selectedContour = selectedContour;
        this.shorterContoursHave = shorterContoursHave;
        this.startOpacity = null;
        this.stroke = stroke;
        this.threshold = threshold;
        this.tolerance = tolerance;
        this.width = null;
    }

    /**
     * Creates options for `CreateVegasOptions` with positional values.
     */
    public CreateVegasOptions(Long stroke, Integer inputLayer, Boolean invertInput, Long ifLayerSizesDiffer, Long channel, Double threshold, Double preBlur, Double tolerance, Long renderMode, Double selectedContour, Long shorterContoursHave, Double path, Double segments, Double length, Long segmentDistribution, Double rotation, Boolean randomPhase, Double randomSeed, Long blendMode, Color4 color, Double width) {
        this.blendMode = blendMode;
        this.channel = channel;
        this.color = color;
        this.endOpacity = null;
        this.hardness = null;
        this.ifLayerSizesDiffer = ifLayerSizesDiffer;
        this.inputLayer = inputLayer;
        this.invertInput = invertInput;
        this.length = length;
        this.midpointOpacity = null;
        this.midpointPosition = null;
        this.path = path;
        this.preBlur = preBlur;
        this.randomPhase = randomPhase;
        this.randomSeed = randomSeed;
        this.renderMode = renderMode;
        this.rotation = rotation;
        this.segmentDistribution = segmentDistribution;
        this.segments = segments;
        this.selectedContour = selectedContour;
        this.shorterContoursHave = shorterContoursHave;
        this.startOpacity = null;
        this.stroke = stroke;
        this.threshold = threshold;
        this.tolerance = tolerance;
        this.width = width;
    }

    /**
     * Creates options for `CreateVegasOptions` with positional values.
     */
    public CreateVegasOptions(Long stroke, Integer inputLayer, Boolean invertInput, Long ifLayerSizesDiffer, Long channel, Double threshold, Double preBlur, Double tolerance, Long renderMode, Double selectedContour, Long shorterContoursHave, Double path, Double segments, Double length, Long segmentDistribution, Double rotation, Boolean randomPhase, Double randomSeed, Long blendMode, Color4 color, Double width, Double hardness) {
        this.blendMode = blendMode;
        this.channel = channel;
        this.color = color;
        this.endOpacity = null;
        this.hardness = hardness;
        this.ifLayerSizesDiffer = ifLayerSizesDiffer;
        this.inputLayer = inputLayer;
        this.invertInput = invertInput;
        this.length = length;
        this.midpointOpacity = null;
        this.midpointPosition = null;
        this.path = path;
        this.preBlur = preBlur;
        this.randomPhase = randomPhase;
        this.randomSeed = randomSeed;
        this.renderMode = renderMode;
        this.rotation = rotation;
        this.segmentDistribution = segmentDistribution;
        this.segments = segments;
        this.selectedContour = selectedContour;
        this.shorterContoursHave = shorterContoursHave;
        this.startOpacity = null;
        this.stroke = stroke;
        this.threshold = threshold;
        this.tolerance = tolerance;
        this.width = width;
    }

    /**
     * Creates options for `CreateVegasOptions` with positional values.
     */
    public CreateVegasOptions(Long stroke, Integer inputLayer, Boolean invertInput, Long ifLayerSizesDiffer, Long channel, Double threshold, Double preBlur, Double tolerance, Long renderMode, Double selectedContour, Long shorterContoursHave, Double path, Double segments, Double length, Long segmentDistribution, Double rotation, Boolean randomPhase, Double randomSeed, Long blendMode, Color4 color, Double width, Double hardness, Double startOpacity) {
        this.blendMode = blendMode;
        this.channel = channel;
        this.color = color;
        this.endOpacity = null;
        this.hardness = hardness;
        this.ifLayerSizesDiffer = ifLayerSizesDiffer;
        this.inputLayer = inputLayer;
        this.invertInput = invertInput;
        this.length = length;
        this.midpointOpacity = null;
        this.midpointPosition = null;
        this.path = path;
        this.preBlur = preBlur;
        this.randomPhase = randomPhase;
        this.randomSeed = randomSeed;
        this.renderMode = renderMode;
        this.rotation = rotation;
        this.segmentDistribution = segmentDistribution;
        this.segments = segments;
        this.selectedContour = selectedContour;
        this.shorterContoursHave = shorterContoursHave;
        this.startOpacity = startOpacity;
        this.stroke = stroke;
        this.threshold = threshold;
        this.tolerance = tolerance;
        this.width = width;
    }

    /**
     * Creates options for `CreateVegasOptions` with positional values.
     */
    public CreateVegasOptions(Long stroke, Integer inputLayer, Boolean invertInput, Long ifLayerSizesDiffer, Long channel, Double threshold, Double preBlur, Double tolerance, Long renderMode, Double selectedContour, Long shorterContoursHave, Double path, Double segments, Double length, Long segmentDistribution, Double rotation, Boolean randomPhase, Double randomSeed, Long blendMode, Color4 color, Double width, Double hardness, Double startOpacity, Double midpointOpacity) {
        this.blendMode = blendMode;
        this.channel = channel;
        this.color = color;
        this.endOpacity = null;
        this.hardness = hardness;
        this.ifLayerSizesDiffer = ifLayerSizesDiffer;
        this.inputLayer = inputLayer;
        this.invertInput = invertInput;
        this.length = length;
        this.midpointOpacity = midpointOpacity;
        this.midpointPosition = null;
        this.path = path;
        this.preBlur = preBlur;
        this.randomPhase = randomPhase;
        this.randomSeed = randomSeed;
        this.renderMode = renderMode;
        this.rotation = rotation;
        this.segmentDistribution = segmentDistribution;
        this.segments = segments;
        this.selectedContour = selectedContour;
        this.shorterContoursHave = shorterContoursHave;
        this.startOpacity = startOpacity;
        this.stroke = stroke;
        this.threshold = threshold;
        this.tolerance = tolerance;
        this.width = width;
    }

    /**
     * Creates options for `CreateVegasOptions` with positional values.
     */
    public CreateVegasOptions(Long stroke, Integer inputLayer, Boolean invertInput, Long ifLayerSizesDiffer, Long channel, Double threshold, Double preBlur, Double tolerance, Long renderMode, Double selectedContour, Long shorterContoursHave, Double path, Double segments, Double length, Long segmentDistribution, Double rotation, Boolean randomPhase, Double randomSeed, Long blendMode, Color4 color, Double width, Double hardness, Double startOpacity, Double midpointOpacity, Double midpointPosition) {
        this.blendMode = blendMode;
        this.channel = channel;
        this.color = color;
        this.endOpacity = null;
        this.hardness = hardness;
        this.ifLayerSizesDiffer = ifLayerSizesDiffer;
        this.inputLayer = inputLayer;
        this.invertInput = invertInput;
        this.length = length;
        this.midpointOpacity = midpointOpacity;
        this.midpointPosition = midpointPosition;
        this.path = path;
        this.preBlur = preBlur;
        this.randomPhase = randomPhase;
        this.randomSeed = randomSeed;
        this.renderMode = renderMode;
        this.rotation = rotation;
        this.segmentDistribution = segmentDistribution;
        this.segments = segments;
        this.selectedContour = selectedContour;
        this.shorterContoursHave = shorterContoursHave;
        this.startOpacity = startOpacity;
        this.stroke = stroke;
        this.threshold = threshold;
        this.tolerance = tolerance;
        this.width = width;
    }

    /**
     * Creates options for `CreateVegasOptions` with positional values.
     */
    public CreateVegasOptions(Long stroke, Integer inputLayer, Boolean invertInput, Long ifLayerSizesDiffer, Long channel, Double threshold, Double preBlur, Double tolerance, Long renderMode, Double selectedContour, Long shorterContoursHave, Double path, Double segments, Double length, Long segmentDistribution, Double rotation, Boolean randomPhase, Double randomSeed, Long blendMode, Color4 color, Double width, Double hardness, Double startOpacity, Double midpointOpacity, Double midpointPosition, Double endOpacity) {
        this.blendMode = blendMode;
        this.channel = channel;
        this.color = color;
        this.endOpacity = endOpacity;
        this.hardness = hardness;
        this.ifLayerSizesDiffer = ifLayerSizesDiffer;
        this.inputLayer = inputLayer;
        this.invertInput = invertInput;
        this.length = length;
        this.midpointOpacity = midpointOpacity;
        this.midpointPosition = midpointPosition;
        this.path = path;
        this.preBlur = preBlur;
        this.randomPhase = randomPhase;
        this.randomSeed = randomSeed;
        this.renderMode = renderMode;
        this.rotation = rotation;
        this.segmentDistribution = segmentDistribution;
        this.segments = segments;
        this.selectedContour = selectedContour;
        this.shorterContoursHave = shorterContoursHave;
        this.startOpacity = startOpacity;
        this.stroke = stroke;
        this.threshold = threshold;
        this.tolerance = tolerance;
        this.width = width;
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
     * Builder for {@link CreateVegasOptions}.
     */
    public static final class Builder {
        private Long blendMode;
        private Long channel;
        private Color4 color;
        private Double endOpacity;
        private Double hardness;
        private Long ifLayerSizesDiffer;
        private Integer inputLayer;
        private Boolean invertInput;
        private Double length;
        private Double midpointOpacity;
        private Double midpointPosition;
        private Double path;
        private Double preBlur;
        private Boolean randomPhase;
        private Double randomSeed;
        private Long renderMode;
        private Double rotation;
        private Long segmentDistribution;
        private Double segments;
        private Double selectedContour;
        private Long shorterContoursHave;
        private Double startOpacity;
        private Long stroke;
        private Double threshold;
        private Double tolerance;
        private Double width;

        /**
         * Rendering: Blend Mode (0: Transparent, 1: Over, 2: Under, 3: Stencil).
         */
        public Builder blendMode(Long value) {
            this.blendMode = value;
            return this;
        }

        /**
         * Image Contours: Channel (0: Intensity, 1: Red, 2: Green, 3: Blue, 4: Alpha).
         */
        public Builder channel(Long value) {
            this.channel = value;
            return this;
        }

        /**
         * Rendering: Color.
         */
        public Builder color(Color4 value) {
            this.color = value;
            return this;
        }

        /**
         * Rendering: End Opacity [range 0..1].
         */
        public Builder endOpacity(Double value) {
            this.endOpacity = value;
            return this;
        }

        /**
         * Rendering: Hardness [range 0..1].
         */
        public Builder hardness(Double value) {
            this.hardness = value;
            return this;
        }

        /**
         * Image Contours: If Layer Sizes Differ (0: Center, 1: Stretch to Fit).
         */
        public Builder ifLayerSizesDiffer(Long value) {
            this.ifLayerSizesDiffer = value;
            return this;
        }

        /**
         * Image Contours: Input Layer.
         */
        public Builder inputLayer(Integer value) {
            this.inputLayer = value;
            return this;
        }

        /**
         * Image Contours: Invert Input.
         */
        public Builder invertInput(Boolean value) {
            this.invertInput = value;
            return this;
        }

        /**
         * Segments: Length [range 0..1].
         */
        public Builder length(Double value) {
            this.length = value;
            return this;
        }

        /**
         * Rendering: Mid-point Opacity [range 0..1].
         */
        public Builder midpointOpacity(Double value) {
            this.midpointOpacity = value;
            return this;
        }

        /**
         * Rendering: Mid-point Position [range 0..1].
         */
        public Builder midpointPosition(Double value) {
            this.midpointPosition = value;
            return this;
        }

        /**
         * Mask/Path: Path.
         */
        public Builder path(Double value) {
            this.path = value;
            return this;
        }

        /**
         * Image Contours: Pre-Blur [range 0..100].
         */
        public Builder preBlur(Double value) {
            this.preBlur = value;
            return this;
        }

        /**
         * Segments: Random Phase.
         */
        public Builder randomPhase(Boolean value) {
            this.randomPhase = value;
            return this;
        }

        /**
         * Segments: Random Seed [range 1..10000].
         */
        public Builder randomSeed(Double value) {
            this.randomSeed = value;
            return this;
        }

        /**
         * Image Contours: Render (0: All Contours, 1: Selected Contour).
         */
        public Builder renderMode(Long value) {
            this.renderMode = value;
            return this;
        }

        /**
         * Segments: Rotation.
         */
        public Builder rotation(Double value) {
            this.rotation = value;
            return this;
        }

        /**
         * Segments: Segment Distribution (0: Bunched, 1: Even).
         */
        public Builder segmentDistribution(Long value) {
            this.segmentDistribution = value;
            return this;
        }

        /**
         * Segments: Segments [range 1..1000].
         */
        public Builder segments(Double value) {
            this.segments = value;
            return this;
        }

        /**
         * Image Contours: Selected Contour [range 1..1000].
         */
        public Builder selectedContour(Double value) {
            this.selectedContour = value;
            return this;
        }

        /**
         * Image Contours: Shorter Contours Have (0: Same Number of Segments, 1: Fewer Segments).
         */
        public Builder shorterContoursHave(Long value) {
            this.shorterContoursHave = value;
            return this;
        }

        /**
         * Rendering: Start Opacity [range 0..1].
         */
        public Builder startOpacity(Double value) {
            this.startOpacity = value;
            return this;
        }

        /**
         * Stroke (0: Image Contours, 1: Mask/Path).
         */
        public Builder stroke(Long value) {
            this.stroke = value;
            return this;
        }

        /**
         * Image Contours: Threshold [range 0..100].
         */
        public Builder threshold(Double value) {
            this.threshold = value;
            return this;
        }

        /**
         * Image Contours: Tolerance [range 0..1].
         */
        public Builder tolerance(Double value) {
            this.tolerance = value;
            return this;
        }

        /**
         * Rendering: Width [range 0..100].
         */
        public Builder width(Double value) {
            this.width = value;
            return this;
        }

        /**
         * Builds the options.
         *
         * @return the built options
         */
        public CreateVegasOptions build() {
            return new CreateVegasOptions(this);
        }
    }
}
