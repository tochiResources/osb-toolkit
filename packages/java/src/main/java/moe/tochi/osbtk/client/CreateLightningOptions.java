package moe.tochi.osbtk.client;

import moe.tochi.osbtk.model.Color4;
import moe.tochi.osbtk.model.Vector2;
import java.util.List;
import java.util.Map;

/**
 * Request to create the `Lightning` Obsolete effect.
 */
public final class CreateLightningOptions {
    /**
     * Amplitude [range 0..1000].
     */
    public final Double amplitude;
    /**
     * Blending Mode (0: Normal, 1: Add, 2: Screen).
     */
    public final Long blendingMode;
    /**
     * Branch Angle.
     */
    public final Double branchAngle;
    /**
     * Branching [range 0..1].
     */
    public final Double branching;
    /**
     * Branch Seg. Length [range 0..2].
     */
    public final Double branchSegLength;
    /**
     * Branch Segments [range 1..32].
     */
    public final Double branchSegments;
    /**
     * Branch Width [range 0..1].
     */
    public final Double branchWidth;
    /**
     * Core Width [range 0..1].
     */
    public final Double coreWidth;
    /**
     * Detail Amplitude [range 0..1].
     */
    public final Double detailAmplitude;
    /**
     * Detail Level [range 0..6].
     */
    public final Double detailLevel;
    /**
     * End Point.
     */
    public final Vector2 endPoint;
    /**
     * Fixed Endpoint.
     */
    public final Boolean fixedEndpoint;
    /**
     * Inside Color.
     */
    public final Color4 insideColor;
    /**
     * Outside Color.
     */
    public final Color4 outsideColor;
    /**
     * Pull Direction.
     */
    public final Double pullDirection;
    /**
     * Pull Force [range -100..100].
     */
    public final Double pullForce;
    /**
     * Random Seed [range 0..10000].
     */
    public final Double randomSeed;
    /**
     * Rebranching [range 0..1].
     */
    public final Double rebranching;
    /**
     * Rerun At Each Frame.
     */
    public final Boolean rerunAtEachFrame;
    /**
     * Segments [range 1..64].
     */
    public final Double segments;
    /**
     * Speed [range -100..100].
     */
    public final Double speed;
    /**
     * Stability [range 0..1].
     */
    public final Double stability;
    /**
     * Start Point.
     */
    public final Vector2 startPoint;
    /**
     * Width [range 0..100].
     */
    public final Double width;
    /**
     * Width Variation [range 0..1].
     */
    public final Double widthVariation;

    private CreateLightningOptions(Builder builder) {
        this.amplitude = builder.amplitude;
        this.blendingMode = builder.blendingMode;
        this.branchAngle = builder.branchAngle;
        this.branching = builder.branching;
        this.branchSegLength = builder.branchSegLength;
        this.branchSegments = builder.branchSegments;
        this.branchWidth = builder.branchWidth;
        this.coreWidth = builder.coreWidth;
        this.detailAmplitude = builder.detailAmplitude;
        this.detailLevel = builder.detailLevel;
        this.endPoint = builder.endPoint;
        this.fixedEndpoint = builder.fixedEndpoint;
        this.insideColor = builder.insideColor;
        this.outsideColor = builder.outsideColor;
        this.pullDirection = builder.pullDirection;
        this.pullForce = builder.pullForce;
        this.randomSeed = builder.randomSeed;
        this.rebranching = builder.rebranching;
        this.rerunAtEachFrame = builder.rerunAtEachFrame;
        this.segments = builder.segments;
        this.speed = builder.speed;
        this.stability = builder.stability;
        this.startPoint = builder.startPoint;
        this.width = builder.width;
        this.widthVariation = builder.widthVariation;
    }

    /**
     * Creates options for `CreateLightningOptions` with positional values.
     */
    public CreateLightningOptions() {
        this.amplitude = null;
        this.blendingMode = null;
        this.branchAngle = null;
        this.branching = null;
        this.branchSegLength = null;
        this.branchSegments = null;
        this.branchWidth = null;
        this.coreWidth = null;
        this.detailAmplitude = null;
        this.detailLevel = null;
        this.endPoint = null;
        this.fixedEndpoint = null;
        this.insideColor = null;
        this.outsideColor = null;
        this.pullDirection = null;
        this.pullForce = null;
        this.randomSeed = null;
        this.rebranching = null;
        this.rerunAtEachFrame = null;
        this.segments = null;
        this.speed = null;
        this.stability = null;
        this.startPoint = null;
        this.width = null;
        this.widthVariation = null;
    }

    /**
     * Creates options for `CreateLightningOptions` with positional values.
     */
    public CreateLightningOptions(Vector2 startPoint) {
        this.amplitude = null;
        this.blendingMode = null;
        this.branchAngle = null;
        this.branching = null;
        this.branchSegLength = null;
        this.branchSegments = null;
        this.branchWidth = null;
        this.coreWidth = null;
        this.detailAmplitude = null;
        this.detailLevel = null;
        this.endPoint = null;
        this.fixedEndpoint = null;
        this.insideColor = null;
        this.outsideColor = null;
        this.pullDirection = null;
        this.pullForce = null;
        this.randomSeed = null;
        this.rebranching = null;
        this.rerunAtEachFrame = null;
        this.segments = null;
        this.speed = null;
        this.stability = null;
        this.startPoint = startPoint;
        this.width = null;
        this.widthVariation = null;
    }

    /**
     * Creates options for `CreateLightningOptions` with positional values.
     */
    public CreateLightningOptions(Vector2 startPoint, Vector2 endPoint) {
        this.amplitude = null;
        this.blendingMode = null;
        this.branchAngle = null;
        this.branching = null;
        this.branchSegLength = null;
        this.branchSegments = null;
        this.branchWidth = null;
        this.coreWidth = null;
        this.detailAmplitude = null;
        this.detailLevel = null;
        this.endPoint = endPoint;
        this.fixedEndpoint = null;
        this.insideColor = null;
        this.outsideColor = null;
        this.pullDirection = null;
        this.pullForce = null;
        this.randomSeed = null;
        this.rebranching = null;
        this.rerunAtEachFrame = null;
        this.segments = null;
        this.speed = null;
        this.stability = null;
        this.startPoint = startPoint;
        this.width = null;
        this.widthVariation = null;
    }

    /**
     * Creates options for `CreateLightningOptions` with positional values.
     */
    public CreateLightningOptions(Vector2 startPoint, Vector2 endPoint, Double segments) {
        this.amplitude = null;
        this.blendingMode = null;
        this.branchAngle = null;
        this.branching = null;
        this.branchSegLength = null;
        this.branchSegments = null;
        this.branchWidth = null;
        this.coreWidth = null;
        this.detailAmplitude = null;
        this.detailLevel = null;
        this.endPoint = endPoint;
        this.fixedEndpoint = null;
        this.insideColor = null;
        this.outsideColor = null;
        this.pullDirection = null;
        this.pullForce = null;
        this.randomSeed = null;
        this.rebranching = null;
        this.rerunAtEachFrame = null;
        this.segments = segments;
        this.speed = null;
        this.stability = null;
        this.startPoint = startPoint;
        this.width = null;
        this.widthVariation = null;
    }

    /**
     * Creates options for `CreateLightningOptions` with positional values.
     */
    public CreateLightningOptions(Vector2 startPoint, Vector2 endPoint, Double segments, Double amplitude) {
        this.amplitude = amplitude;
        this.blendingMode = null;
        this.branchAngle = null;
        this.branching = null;
        this.branchSegLength = null;
        this.branchSegments = null;
        this.branchWidth = null;
        this.coreWidth = null;
        this.detailAmplitude = null;
        this.detailLevel = null;
        this.endPoint = endPoint;
        this.fixedEndpoint = null;
        this.insideColor = null;
        this.outsideColor = null;
        this.pullDirection = null;
        this.pullForce = null;
        this.randomSeed = null;
        this.rebranching = null;
        this.rerunAtEachFrame = null;
        this.segments = segments;
        this.speed = null;
        this.stability = null;
        this.startPoint = startPoint;
        this.width = null;
        this.widthVariation = null;
    }

    /**
     * Creates options for `CreateLightningOptions` with positional values.
     */
    public CreateLightningOptions(Vector2 startPoint, Vector2 endPoint, Double segments, Double amplitude, Double detailLevel) {
        this.amplitude = amplitude;
        this.blendingMode = null;
        this.branchAngle = null;
        this.branching = null;
        this.branchSegLength = null;
        this.branchSegments = null;
        this.branchWidth = null;
        this.coreWidth = null;
        this.detailAmplitude = null;
        this.detailLevel = detailLevel;
        this.endPoint = endPoint;
        this.fixedEndpoint = null;
        this.insideColor = null;
        this.outsideColor = null;
        this.pullDirection = null;
        this.pullForce = null;
        this.randomSeed = null;
        this.rebranching = null;
        this.rerunAtEachFrame = null;
        this.segments = segments;
        this.speed = null;
        this.stability = null;
        this.startPoint = startPoint;
        this.width = null;
        this.widthVariation = null;
    }

    /**
     * Creates options for `CreateLightningOptions` with positional values.
     */
    public CreateLightningOptions(Vector2 startPoint, Vector2 endPoint, Double segments, Double amplitude, Double detailLevel, Double detailAmplitude) {
        this.amplitude = amplitude;
        this.blendingMode = null;
        this.branchAngle = null;
        this.branching = null;
        this.branchSegLength = null;
        this.branchSegments = null;
        this.branchWidth = null;
        this.coreWidth = null;
        this.detailAmplitude = detailAmplitude;
        this.detailLevel = detailLevel;
        this.endPoint = endPoint;
        this.fixedEndpoint = null;
        this.insideColor = null;
        this.outsideColor = null;
        this.pullDirection = null;
        this.pullForce = null;
        this.randomSeed = null;
        this.rebranching = null;
        this.rerunAtEachFrame = null;
        this.segments = segments;
        this.speed = null;
        this.stability = null;
        this.startPoint = startPoint;
        this.width = null;
        this.widthVariation = null;
    }

    /**
     * Creates options for `CreateLightningOptions` with positional values.
     */
    public CreateLightningOptions(Vector2 startPoint, Vector2 endPoint, Double segments, Double amplitude, Double detailLevel, Double detailAmplitude, Double branching) {
        this.amplitude = amplitude;
        this.blendingMode = null;
        this.branchAngle = null;
        this.branching = branching;
        this.branchSegLength = null;
        this.branchSegments = null;
        this.branchWidth = null;
        this.coreWidth = null;
        this.detailAmplitude = detailAmplitude;
        this.detailLevel = detailLevel;
        this.endPoint = endPoint;
        this.fixedEndpoint = null;
        this.insideColor = null;
        this.outsideColor = null;
        this.pullDirection = null;
        this.pullForce = null;
        this.randomSeed = null;
        this.rebranching = null;
        this.rerunAtEachFrame = null;
        this.segments = segments;
        this.speed = null;
        this.stability = null;
        this.startPoint = startPoint;
        this.width = null;
        this.widthVariation = null;
    }

    /**
     * Creates options for `CreateLightningOptions` with positional values.
     */
    public CreateLightningOptions(Vector2 startPoint, Vector2 endPoint, Double segments, Double amplitude, Double detailLevel, Double detailAmplitude, Double branching, Double rebranching) {
        this.amplitude = amplitude;
        this.blendingMode = null;
        this.branchAngle = null;
        this.branching = branching;
        this.branchSegLength = null;
        this.branchSegments = null;
        this.branchWidth = null;
        this.coreWidth = null;
        this.detailAmplitude = detailAmplitude;
        this.detailLevel = detailLevel;
        this.endPoint = endPoint;
        this.fixedEndpoint = null;
        this.insideColor = null;
        this.outsideColor = null;
        this.pullDirection = null;
        this.pullForce = null;
        this.randomSeed = null;
        this.rebranching = rebranching;
        this.rerunAtEachFrame = null;
        this.segments = segments;
        this.speed = null;
        this.stability = null;
        this.startPoint = startPoint;
        this.width = null;
        this.widthVariation = null;
    }

    /**
     * Creates options for `CreateLightningOptions` with positional values.
     */
    public CreateLightningOptions(Vector2 startPoint, Vector2 endPoint, Double segments, Double amplitude, Double detailLevel, Double detailAmplitude, Double branching, Double rebranching, Double branchAngle) {
        this.amplitude = amplitude;
        this.blendingMode = null;
        this.branchAngle = branchAngle;
        this.branching = branching;
        this.branchSegLength = null;
        this.branchSegments = null;
        this.branchWidth = null;
        this.coreWidth = null;
        this.detailAmplitude = detailAmplitude;
        this.detailLevel = detailLevel;
        this.endPoint = endPoint;
        this.fixedEndpoint = null;
        this.insideColor = null;
        this.outsideColor = null;
        this.pullDirection = null;
        this.pullForce = null;
        this.randomSeed = null;
        this.rebranching = rebranching;
        this.rerunAtEachFrame = null;
        this.segments = segments;
        this.speed = null;
        this.stability = null;
        this.startPoint = startPoint;
        this.width = null;
        this.widthVariation = null;
    }

    /**
     * Creates options for `CreateLightningOptions` with positional values.
     */
    public CreateLightningOptions(Vector2 startPoint, Vector2 endPoint, Double segments, Double amplitude, Double detailLevel, Double detailAmplitude, Double branching, Double rebranching, Double branchAngle, Double branchSegLength) {
        this.amplitude = amplitude;
        this.blendingMode = null;
        this.branchAngle = branchAngle;
        this.branching = branching;
        this.branchSegLength = branchSegLength;
        this.branchSegments = null;
        this.branchWidth = null;
        this.coreWidth = null;
        this.detailAmplitude = detailAmplitude;
        this.detailLevel = detailLevel;
        this.endPoint = endPoint;
        this.fixedEndpoint = null;
        this.insideColor = null;
        this.outsideColor = null;
        this.pullDirection = null;
        this.pullForce = null;
        this.randomSeed = null;
        this.rebranching = rebranching;
        this.rerunAtEachFrame = null;
        this.segments = segments;
        this.speed = null;
        this.stability = null;
        this.startPoint = startPoint;
        this.width = null;
        this.widthVariation = null;
    }

    /**
     * Creates options for `CreateLightningOptions` with positional values.
     */
    public CreateLightningOptions(Vector2 startPoint, Vector2 endPoint, Double segments, Double amplitude, Double detailLevel, Double detailAmplitude, Double branching, Double rebranching, Double branchAngle, Double branchSegLength, Double branchSegments) {
        this.amplitude = amplitude;
        this.blendingMode = null;
        this.branchAngle = branchAngle;
        this.branching = branching;
        this.branchSegLength = branchSegLength;
        this.branchSegments = branchSegments;
        this.branchWidth = null;
        this.coreWidth = null;
        this.detailAmplitude = detailAmplitude;
        this.detailLevel = detailLevel;
        this.endPoint = endPoint;
        this.fixedEndpoint = null;
        this.insideColor = null;
        this.outsideColor = null;
        this.pullDirection = null;
        this.pullForce = null;
        this.randomSeed = null;
        this.rebranching = rebranching;
        this.rerunAtEachFrame = null;
        this.segments = segments;
        this.speed = null;
        this.stability = null;
        this.startPoint = startPoint;
        this.width = null;
        this.widthVariation = null;
    }

    /**
     * Creates options for `CreateLightningOptions` with positional values.
     */
    public CreateLightningOptions(Vector2 startPoint, Vector2 endPoint, Double segments, Double amplitude, Double detailLevel, Double detailAmplitude, Double branching, Double rebranching, Double branchAngle, Double branchSegLength, Double branchSegments, Double branchWidth) {
        this.amplitude = amplitude;
        this.blendingMode = null;
        this.branchAngle = branchAngle;
        this.branching = branching;
        this.branchSegLength = branchSegLength;
        this.branchSegments = branchSegments;
        this.branchWidth = branchWidth;
        this.coreWidth = null;
        this.detailAmplitude = detailAmplitude;
        this.detailLevel = detailLevel;
        this.endPoint = endPoint;
        this.fixedEndpoint = null;
        this.insideColor = null;
        this.outsideColor = null;
        this.pullDirection = null;
        this.pullForce = null;
        this.randomSeed = null;
        this.rebranching = rebranching;
        this.rerunAtEachFrame = null;
        this.segments = segments;
        this.speed = null;
        this.stability = null;
        this.startPoint = startPoint;
        this.width = null;
        this.widthVariation = null;
    }

    /**
     * Creates options for `CreateLightningOptions` with positional values.
     */
    public CreateLightningOptions(Vector2 startPoint, Vector2 endPoint, Double segments, Double amplitude, Double detailLevel, Double detailAmplitude, Double branching, Double rebranching, Double branchAngle, Double branchSegLength, Double branchSegments, Double branchWidth, Double speed) {
        this.amplitude = amplitude;
        this.blendingMode = null;
        this.branchAngle = branchAngle;
        this.branching = branching;
        this.branchSegLength = branchSegLength;
        this.branchSegments = branchSegments;
        this.branchWidth = branchWidth;
        this.coreWidth = null;
        this.detailAmplitude = detailAmplitude;
        this.detailLevel = detailLevel;
        this.endPoint = endPoint;
        this.fixedEndpoint = null;
        this.insideColor = null;
        this.outsideColor = null;
        this.pullDirection = null;
        this.pullForce = null;
        this.randomSeed = null;
        this.rebranching = rebranching;
        this.rerunAtEachFrame = null;
        this.segments = segments;
        this.speed = speed;
        this.stability = null;
        this.startPoint = startPoint;
        this.width = null;
        this.widthVariation = null;
    }

    /**
     * Creates options for `CreateLightningOptions` with positional values.
     */
    public CreateLightningOptions(Vector2 startPoint, Vector2 endPoint, Double segments, Double amplitude, Double detailLevel, Double detailAmplitude, Double branching, Double rebranching, Double branchAngle, Double branchSegLength, Double branchSegments, Double branchWidth, Double speed, Double stability) {
        this.amplitude = amplitude;
        this.blendingMode = null;
        this.branchAngle = branchAngle;
        this.branching = branching;
        this.branchSegLength = branchSegLength;
        this.branchSegments = branchSegments;
        this.branchWidth = branchWidth;
        this.coreWidth = null;
        this.detailAmplitude = detailAmplitude;
        this.detailLevel = detailLevel;
        this.endPoint = endPoint;
        this.fixedEndpoint = null;
        this.insideColor = null;
        this.outsideColor = null;
        this.pullDirection = null;
        this.pullForce = null;
        this.randomSeed = null;
        this.rebranching = rebranching;
        this.rerunAtEachFrame = null;
        this.segments = segments;
        this.speed = speed;
        this.stability = stability;
        this.startPoint = startPoint;
        this.width = null;
        this.widthVariation = null;
    }

    /**
     * Creates options for `CreateLightningOptions` with positional values.
     */
    public CreateLightningOptions(Vector2 startPoint, Vector2 endPoint, Double segments, Double amplitude, Double detailLevel, Double detailAmplitude, Double branching, Double rebranching, Double branchAngle, Double branchSegLength, Double branchSegments, Double branchWidth, Double speed, Double stability, Boolean fixedEndpoint) {
        this.amplitude = amplitude;
        this.blendingMode = null;
        this.branchAngle = branchAngle;
        this.branching = branching;
        this.branchSegLength = branchSegLength;
        this.branchSegments = branchSegments;
        this.branchWidth = branchWidth;
        this.coreWidth = null;
        this.detailAmplitude = detailAmplitude;
        this.detailLevel = detailLevel;
        this.endPoint = endPoint;
        this.fixedEndpoint = fixedEndpoint;
        this.insideColor = null;
        this.outsideColor = null;
        this.pullDirection = null;
        this.pullForce = null;
        this.randomSeed = null;
        this.rebranching = rebranching;
        this.rerunAtEachFrame = null;
        this.segments = segments;
        this.speed = speed;
        this.stability = stability;
        this.startPoint = startPoint;
        this.width = null;
        this.widthVariation = null;
    }

    /**
     * Creates options for `CreateLightningOptions` with positional values.
     */
    public CreateLightningOptions(Vector2 startPoint, Vector2 endPoint, Double segments, Double amplitude, Double detailLevel, Double detailAmplitude, Double branching, Double rebranching, Double branchAngle, Double branchSegLength, Double branchSegments, Double branchWidth, Double speed, Double stability, Boolean fixedEndpoint, Double width) {
        this.amplitude = amplitude;
        this.blendingMode = null;
        this.branchAngle = branchAngle;
        this.branching = branching;
        this.branchSegLength = branchSegLength;
        this.branchSegments = branchSegments;
        this.branchWidth = branchWidth;
        this.coreWidth = null;
        this.detailAmplitude = detailAmplitude;
        this.detailLevel = detailLevel;
        this.endPoint = endPoint;
        this.fixedEndpoint = fixedEndpoint;
        this.insideColor = null;
        this.outsideColor = null;
        this.pullDirection = null;
        this.pullForce = null;
        this.randomSeed = null;
        this.rebranching = rebranching;
        this.rerunAtEachFrame = null;
        this.segments = segments;
        this.speed = speed;
        this.stability = stability;
        this.startPoint = startPoint;
        this.width = width;
        this.widthVariation = null;
    }

    /**
     * Creates options for `CreateLightningOptions` with positional values.
     */
    public CreateLightningOptions(Vector2 startPoint, Vector2 endPoint, Double segments, Double amplitude, Double detailLevel, Double detailAmplitude, Double branching, Double rebranching, Double branchAngle, Double branchSegLength, Double branchSegments, Double branchWidth, Double speed, Double stability, Boolean fixedEndpoint, Double width, Double widthVariation) {
        this.amplitude = amplitude;
        this.blendingMode = null;
        this.branchAngle = branchAngle;
        this.branching = branching;
        this.branchSegLength = branchSegLength;
        this.branchSegments = branchSegments;
        this.branchWidth = branchWidth;
        this.coreWidth = null;
        this.detailAmplitude = detailAmplitude;
        this.detailLevel = detailLevel;
        this.endPoint = endPoint;
        this.fixedEndpoint = fixedEndpoint;
        this.insideColor = null;
        this.outsideColor = null;
        this.pullDirection = null;
        this.pullForce = null;
        this.randomSeed = null;
        this.rebranching = rebranching;
        this.rerunAtEachFrame = null;
        this.segments = segments;
        this.speed = speed;
        this.stability = stability;
        this.startPoint = startPoint;
        this.width = width;
        this.widthVariation = widthVariation;
    }

    /**
     * Creates options for `CreateLightningOptions` with positional values.
     */
    public CreateLightningOptions(Vector2 startPoint, Vector2 endPoint, Double segments, Double amplitude, Double detailLevel, Double detailAmplitude, Double branching, Double rebranching, Double branchAngle, Double branchSegLength, Double branchSegments, Double branchWidth, Double speed, Double stability, Boolean fixedEndpoint, Double width, Double widthVariation, Double coreWidth) {
        this.amplitude = amplitude;
        this.blendingMode = null;
        this.branchAngle = branchAngle;
        this.branching = branching;
        this.branchSegLength = branchSegLength;
        this.branchSegments = branchSegments;
        this.branchWidth = branchWidth;
        this.coreWidth = coreWidth;
        this.detailAmplitude = detailAmplitude;
        this.detailLevel = detailLevel;
        this.endPoint = endPoint;
        this.fixedEndpoint = fixedEndpoint;
        this.insideColor = null;
        this.outsideColor = null;
        this.pullDirection = null;
        this.pullForce = null;
        this.randomSeed = null;
        this.rebranching = rebranching;
        this.rerunAtEachFrame = null;
        this.segments = segments;
        this.speed = speed;
        this.stability = stability;
        this.startPoint = startPoint;
        this.width = width;
        this.widthVariation = widthVariation;
    }

    /**
     * Creates options for `CreateLightningOptions` with positional values.
     */
    public CreateLightningOptions(Vector2 startPoint, Vector2 endPoint, Double segments, Double amplitude, Double detailLevel, Double detailAmplitude, Double branching, Double rebranching, Double branchAngle, Double branchSegLength, Double branchSegments, Double branchWidth, Double speed, Double stability, Boolean fixedEndpoint, Double width, Double widthVariation, Double coreWidth, Color4 outsideColor) {
        this.amplitude = amplitude;
        this.blendingMode = null;
        this.branchAngle = branchAngle;
        this.branching = branching;
        this.branchSegLength = branchSegLength;
        this.branchSegments = branchSegments;
        this.branchWidth = branchWidth;
        this.coreWidth = coreWidth;
        this.detailAmplitude = detailAmplitude;
        this.detailLevel = detailLevel;
        this.endPoint = endPoint;
        this.fixedEndpoint = fixedEndpoint;
        this.insideColor = null;
        this.outsideColor = outsideColor;
        this.pullDirection = null;
        this.pullForce = null;
        this.randomSeed = null;
        this.rebranching = rebranching;
        this.rerunAtEachFrame = null;
        this.segments = segments;
        this.speed = speed;
        this.stability = stability;
        this.startPoint = startPoint;
        this.width = width;
        this.widthVariation = widthVariation;
    }

    /**
     * Creates options for `CreateLightningOptions` with positional values.
     */
    public CreateLightningOptions(Vector2 startPoint, Vector2 endPoint, Double segments, Double amplitude, Double detailLevel, Double detailAmplitude, Double branching, Double rebranching, Double branchAngle, Double branchSegLength, Double branchSegments, Double branchWidth, Double speed, Double stability, Boolean fixedEndpoint, Double width, Double widthVariation, Double coreWidth, Color4 outsideColor, Color4 insideColor) {
        this.amplitude = amplitude;
        this.blendingMode = null;
        this.branchAngle = branchAngle;
        this.branching = branching;
        this.branchSegLength = branchSegLength;
        this.branchSegments = branchSegments;
        this.branchWidth = branchWidth;
        this.coreWidth = coreWidth;
        this.detailAmplitude = detailAmplitude;
        this.detailLevel = detailLevel;
        this.endPoint = endPoint;
        this.fixedEndpoint = fixedEndpoint;
        this.insideColor = insideColor;
        this.outsideColor = outsideColor;
        this.pullDirection = null;
        this.pullForce = null;
        this.randomSeed = null;
        this.rebranching = rebranching;
        this.rerunAtEachFrame = null;
        this.segments = segments;
        this.speed = speed;
        this.stability = stability;
        this.startPoint = startPoint;
        this.width = width;
        this.widthVariation = widthVariation;
    }

    /**
     * Creates options for `CreateLightningOptions` with positional values.
     */
    public CreateLightningOptions(Vector2 startPoint, Vector2 endPoint, Double segments, Double amplitude, Double detailLevel, Double detailAmplitude, Double branching, Double rebranching, Double branchAngle, Double branchSegLength, Double branchSegments, Double branchWidth, Double speed, Double stability, Boolean fixedEndpoint, Double width, Double widthVariation, Double coreWidth, Color4 outsideColor, Color4 insideColor, Double pullForce) {
        this.amplitude = amplitude;
        this.blendingMode = null;
        this.branchAngle = branchAngle;
        this.branching = branching;
        this.branchSegLength = branchSegLength;
        this.branchSegments = branchSegments;
        this.branchWidth = branchWidth;
        this.coreWidth = coreWidth;
        this.detailAmplitude = detailAmplitude;
        this.detailLevel = detailLevel;
        this.endPoint = endPoint;
        this.fixedEndpoint = fixedEndpoint;
        this.insideColor = insideColor;
        this.outsideColor = outsideColor;
        this.pullDirection = null;
        this.pullForce = pullForce;
        this.randomSeed = null;
        this.rebranching = rebranching;
        this.rerunAtEachFrame = null;
        this.segments = segments;
        this.speed = speed;
        this.stability = stability;
        this.startPoint = startPoint;
        this.width = width;
        this.widthVariation = widthVariation;
    }

    /**
     * Creates options for `CreateLightningOptions` with positional values.
     */
    public CreateLightningOptions(Vector2 startPoint, Vector2 endPoint, Double segments, Double amplitude, Double detailLevel, Double detailAmplitude, Double branching, Double rebranching, Double branchAngle, Double branchSegLength, Double branchSegments, Double branchWidth, Double speed, Double stability, Boolean fixedEndpoint, Double width, Double widthVariation, Double coreWidth, Color4 outsideColor, Color4 insideColor, Double pullForce, Double pullDirection) {
        this.amplitude = amplitude;
        this.blendingMode = null;
        this.branchAngle = branchAngle;
        this.branching = branching;
        this.branchSegLength = branchSegLength;
        this.branchSegments = branchSegments;
        this.branchWidth = branchWidth;
        this.coreWidth = coreWidth;
        this.detailAmplitude = detailAmplitude;
        this.detailLevel = detailLevel;
        this.endPoint = endPoint;
        this.fixedEndpoint = fixedEndpoint;
        this.insideColor = insideColor;
        this.outsideColor = outsideColor;
        this.pullDirection = pullDirection;
        this.pullForce = pullForce;
        this.randomSeed = null;
        this.rebranching = rebranching;
        this.rerunAtEachFrame = null;
        this.segments = segments;
        this.speed = speed;
        this.stability = stability;
        this.startPoint = startPoint;
        this.width = width;
        this.widthVariation = widthVariation;
    }

    /**
     * Creates options for `CreateLightningOptions` with positional values.
     */
    public CreateLightningOptions(Vector2 startPoint, Vector2 endPoint, Double segments, Double amplitude, Double detailLevel, Double detailAmplitude, Double branching, Double rebranching, Double branchAngle, Double branchSegLength, Double branchSegments, Double branchWidth, Double speed, Double stability, Boolean fixedEndpoint, Double width, Double widthVariation, Double coreWidth, Color4 outsideColor, Color4 insideColor, Double pullForce, Double pullDirection, Double randomSeed) {
        this.amplitude = amplitude;
        this.blendingMode = null;
        this.branchAngle = branchAngle;
        this.branching = branching;
        this.branchSegLength = branchSegLength;
        this.branchSegments = branchSegments;
        this.branchWidth = branchWidth;
        this.coreWidth = coreWidth;
        this.detailAmplitude = detailAmplitude;
        this.detailLevel = detailLevel;
        this.endPoint = endPoint;
        this.fixedEndpoint = fixedEndpoint;
        this.insideColor = insideColor;
        this.outsideColor = outsideColor;
        this.pullDirection = pullDirection;
        this.pullForce = pullForce;
        this.randomSeed = randomSeed;
        this.rebranching = rebranching;
        this.rerunAtEachFrame = null;
        this.segments = segments;
        this.speed = speed;
        this.stability = stability;
        this.startPoint = startPoint;
        this.width = width;
        this.widthVariation = widthVariation;
    }

    /**
     * Creates options for `CreateLightningOptions` with positional values.
     */
    public CreateLightningOptions(Vector2 startPoint, Vector2 endPoint, Double segments, Double amplitude, Double detailLevel, Double detailAmplitude, Double branching, Double rebranching, Double branchAngle, Double branchSegLength, Double branchSegments, Double branchWidth, Double speed, Double stability, Boolean fixedEndpoint, Double width, Double widthVariation, Double coreWidth, Color4 outsideColor, Color4 insideColor, Double pullForce, Double pullDirection, Double randomSeed, Long blendingMode) {
        this.amplitude = amplitude;
        this.blendingMode = blendingMode;
        this.branchAngle = branchAngle;
        this.branching = branching;
        this.branchSegLength = branchSegLength;
        this.branchSegments = branchSegments;
        this.branchWidth = branchWidth;
        this.coreWidth = coreWidth;
        this.detailAmplitude = detailAmplitude;
        this.detailLevel = detailLevel;
        this.endPoint = endPoint;
        this.fixedEndpoint = fixedEndpoint;
        this.insideColor = insideColor;
        this.outsideColor = outsideColor;
        this.pullDirection = pullDirection;
        this.pullForce = pullForce;
        this.randomSeed = randomSeed;
        this.rebranching = rebranching;
        this.rerunAtEachFrame = null;
        this.segments = segments;
        this.speed = speed;
        this.stability = stability;
        this.startPoint = startPoint;
        this.width = width;
        this.widthVariation = widthVariation;
    }

    /**
     * Creates options for `CreateLightningOptions` with positional values.
     */
    public CreateLightningOptions(Vector2 startPoint, Vector2 endPoint, Double segments, Double amplitude, Double detailLevel, Double detailAmplitude, Double branching, Double rebranching, Double branchAngle, Double branchSegLength, Double branchSegments, Double branchWidth, Double speed, Double stability, Boolean fixedEndpoint, Double width, Double widthVariation, Double coreWidth, Color4 outsideColor, Color4 insideColor, Double pullForce, Double pullDirection, Double randomSeed, Long blendingMode, Boolean rerunAtEachFrame) {
        this.amplitude = amplitude;
        this.blendingMode = blendingMode;
        this.branchAngle = branchAngle;
        this.branching = branching;
        this.branchSegLength = branchSegLength;
        this.branchSegments = branchSegments;
        this.branchWidth = branchWidth;
        this.coreWidth = coreWidth;
        this.detailAmplitude = detailAmplitude;
        this.detailLevel = detailLevel;
        this.endPoint = endPoint;
        this.fixedEndpoint = fixedEndpoint;
        this.insideColor = insideColor;
        this.outsideColor = outsideColor;
        this.pullDirection = pullDirection;
        this.pullForce = pullForce;
        this.randomSeed = randomSeed;
        this.rebranching = rebranching;
        this.rerunAtEachFrame = rerunAtEachFrame;
        this.segments = segments;
        this.speed = speed;
        this.stability = stability;
        this.startPoint = startPoint;
        this.width = width;
        this.widthVariation = widthVariation;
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
     * Builder for {@link CreateLightningOptions}.
     */
    public static final class Builder {
        private Double amplitude;
        private Long blendingMode;
        private Double branchAngle;
        private Double branching;
        private Double branchSegLength;
        private Double branchSegments;
        private Double branchWidth;
        private Double coreWidth;
        private Double detailAmplitude;
        private Double detailLevel;
        private Vector2 endPoint;
        private Boolean fixedEndpoint;
        private Color4 insideColor;
        private Color4 outsideColor;
        private Double pullDirection;
        private Double pullForce;
        private Double randomSeed;
        private Double rebranching;
        private Boolean rerunAtEachFrame;
        private Double segments;
        private Double speed;
        private Double stability;
        private Vector2 startPoint;
        private Double width;
        private Double widthVariation;

        /**
         * Amplitude [range 0..1000].
         */
        public Builder amplitude(Double value) {
            this.amplitude = value;
            return this;
        }

        /**
         * Blending Mode (0: Normal, 1: Add, 2: Screen).
         */
        public Builder blendingMode(Long value) {
            this.blendingMode = value;
            return this;
        }

        /**
         * Branch Angle.
         */
        public Builder branchAngle(Double value) {
            this.branchAngle = value;
            return this;
        }

        /**
         * Branching [range 0..1].
         */
        public Builder branching(Double value) {
            this.branching = value;
            return this;
        }

        /**
         * Branch Seg. Length [range 0..2].
         */
        public Builder branchSegLength(Double value) {
            this.branchSegLength = value;
            return this;
        }

        /**
         * Branch Segments [range 1..32].
         */
        public Builder branchSegments(Double value) {
            this.branchSegments = value;
            return this;
        }

        /**
         * Branch Width [range 0..1].
         */
        public Builder branchWidth(Double value) {
            this.branchWidth = value;
            return this;
        }

        /**
         * Core Width [range 0..1].
         */
        public Builder coreWidth(Double value) {
            this.coreWidth = value;
            return this;
        }

        /**
         * Detail Amplitude [range 0..1].
         */
        public Builder detailAmplitude(Double value) {
            this.detailAmplitude = value;
            return this;
        }

        /**
         * Detail Level [range 0..6].
         */
        public Builder detailLevel(Double value) {
            this.detailLevel = value;
            return this;
        }

        /**
         * End Point.
         */
        public Builder endPoint(Vector2 value) {
            this.endPoint = value;
            return this;
        }

        /**
         * Fixed Endpoint.
         */
        public Builder fixedEndpoint(Boolean value) {
            this.fixedEndpoint = value;
            return this;
        }

        /**
         * Inside Color.
         */
        public Builder insideColor(Color4 value) {
            this.insideColor = value;
            return this;
        }

        /**
         * Outside Color.
         */
        public Builder outsideColor(Color4 value) {
            this.outsideColor = value;
            return this;
        }

        /**
         * Pull Direction.
         */
        public Builder pullDirection(Double value) {
            this.pullDirection = value;
            return this;
        }

        /**
         * Pull Force [range -100..100].
         */
        public Builder pullForce(Double value) {
            this.pullForce = value;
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
         * Rebranching [range 0..1].
         */
        public Builder rebranching(Double value) {
            this.rebranching = value;
            return this;
        }

        /**
         * Rerun At Each Frame.
         */
        public Builder rerunAtEachFrame(Boolean value) {
            this.rerunAtEachFrame = value;
            return this;
        }

        /**
         * Segments [range 1..64].
         */
        public Builder segments(Double value) {
            this.segments = value;
            return this;
        }

        /**
         * Speed [range -100..100].
         */
        public Builder speed(Double value) {
            this.speed = value;
            return this;
        }

        /**
         * Stability [range 0..1].
         */
        public Builder stability(Double value) {
            this.stability = value;
            return this;
        }

        /**
         * Start Point.
         */
        public Builder startPoint(Vector2 value) {
            this.startPoint = value;
            return this;
        }

        /**
         * Width [range 0..100].
         */
        public Builder width(Double value) {
            this.width = value;
            return this;
        }

        /**
         * Width Variation [range 0..1].
         */
        public Builder widthVariation(Double value) {
            this.widthVariation = value;
            return this;
        }

        /**
         * Builds the options.
         *
         * @return the built options
         */
        public CreateLightningOptions build() {
            return new CreateLightningOptions(this);
        }
    }
}
