package moe.tochi.osbtk.client;

import moe.tochi.osbtk.model.Color4;
import moe.tochi.osbtk.model.Vector2;
import java.util.List;
import java.util.Map;

/**
 * Request to create the `Radio Waves` Generate effect.
 */
public final class CreateRadioWavesOptions {
    /**
     * Contour [range 0..100].
     */
    public final Double imageContourContour;
    /**
     * Invert Input.
     */
    public final Boolean imageContourInvertInput;
    /**
     * Pre-Blur [range 0..100].
     */
    public final Double imageContourPreBlur;
    /**
     * Source Center.
     */
    public final Vector2 imageContourSourceCenter;
    /**
     * Source Layer.
     */
    public final Integer imageContourSourceLayer;
    /**
     * Tolerance [range 0..100].
     */
    public final Double imageContourTolerance;
    /**
     * Value Channel (0: Red, 1: Green, 2: Blue, 3: Alpha, 4: Luminance, 5: Hue, 6: Lightness, 7: Saturation).
     */
    public final Long imageContourValueChannel;
    /**
     * Value Threshold [range 0..255].
     */
    public final Double imageContourValueThreshold;
    /**
     * Parameters Are Set At (0: Birth, 1: Each Frame).
     */
    public final Long parametersAreSetAt;
    /**
     * Curve Size [range 0..100].
     */
    public final Double polygonCurveSize;
    /**
     * Curvyness [range -100..100].
     */
    public final Double polygonCurvyness;
    /**
     * Sides [range 3..64].
     */
    public final Double polygonSides;
    /**
     * Star.
     */
    public final Boolean polygonStar;
    /**
     * Star Depth [range -1..1].
     */
    public final Double polygonStarDepth;
    /**
     * Producer Point.
     */
    public final Vector2 producerPoint;
    /**
     * Render Quality [range 1..10].
     */
    public final Double renderQuality;
    /**
     * Mask.
     */
    public final Double waveMaskMask;
    /**
     * Direction.
     */
    public final Double waveMotionDirection;
    /**
     * Expansion [range 0..10000].
     */
    public final Double waveMotionExpansion;
    /**
     * Frequency [range 0.01..100].
     */
    public final Double waveMotionFrequency;
    /**
     * Lifespan (sec) [range 0.01..100].
     */
    public final Double waveMotionLifespan;
    /**
     * Orientation.
     */
    public final Double waveMotionOrientation;
    /**
     * Reflection.
     */
    public final Boolean waveMotionReflection;
    /**
     * Spin [range -3600..3600].
     */
    public final Double waveMotionSpin;
    /**
     * Velocity [range 0..10000].
     */
    public final Double waveMotionVelocity;
    /**
     * Color.
     */
    public final Color4 waveStrokeColor;
    /**
     * End Width [range 0..1000].
     */
    public final Double waveStrokeEndWidth;
    /**
     * Fade-in Time [range 0..100].
     */
    public final Double waveStrokeFadeInTime;
    /**
     * Fade-out Time [range 0..100].
     */
    public final Double waveStrokeFadeOutTime;
    /**
     * Opacity [range 0..100].
     */
    public final Double waveStrokeOpacity;
    /**
     * Profile (0: Square, 1: Taper Front, 2: Taper Back, 3: Taper Both, 4: Sine, 5: Sawtooth Out, 6: Sawtooth In).
     */
    public final Long waveStrokeProfile;
    /**
     * Start Width [range 0..1000].
     */
    public final Double waveStrokeStartWidth;
    /**
     * Wave Type (0: Polygon, 1: Image Contours, 2: Mask).
     */
    public final Long waveType;

    private CreateRadioWavesOptions(Builder builder) {
        this.imageContourContour = builder.imageContourContour;
        this.imageContourInvertInput = builder.imageContourInvertInput;
        this.imageContourPreBlur = builder.imageContourPreBlur;
        this.imageContourSourceCenter = builder.imageContourSourceCenter;
        this.imageContourSourceLayer = builder.imageContourSourceLayer;
        this.imageContourTolerance = builder.imageContourTolerance;
        this.imageContourValueChannel = builder.imageContourValueChannel;
        this.imageContourValueThreshold = builder.imageContourValueThreshold;
        this.parametersAreSetAt = builder.parametersAreSetAt;
        this.polygonCurveSize = builder.polygonCurveSize;
        this.polygonCurvyness = builder.polygonCurvyness;
        this.polygonSides = builder.polygonSides;
        this.polygonStar = builder.polygonStar;
        this.polygonStarDepth = builder.polygonStarDepth;
        this.producerPoint = builder.producerPoint;
        this.renderQuality = builder.renderQuality;
        this.waveMaskMask = builder.waveMaskMask;
        this.waveMotionDirection = builder.waveMotionDirection;
        this.waveMotionExpansion = builder.waveMotionExpansion;
        this.waveMotionFrequency = builder.waveMotionFrequency;
        this.waveMotionLifespan = builder.waveMotionLifespan;
        this.waveMotionOrientation = builder.waveMotionOrientation;
        this.waveMotionReflection = builder.waveMotionReflection;
        this.waveMotionSpin = builder.waveMotionSpin;
        this.waveMotionVelocity = builder.waveMotionVelocity;
        this.waveStrokeColor = builder.waveStrokeColor;
        this.waveStrokeEndWidth = builder.waveStrokeEndWidth;
        this.waveStrokeFadeInTime = builder.waveStrokeFadeInTime;
        this.waveStrokeFadeOutTime = builder.waveStrokeFadeOutTime;
        this.waveStrokeOpacity = builder.waveStrokeOpacity;
        this.waveStrokeProfile = builder.waveStrokeProfile;
        this.waveStrokeStartWidth = builder.waveStrokeStartWidth;
        this.waveType = builder.waveType;
    }

    /**
     * Creates options for `CreateRadioWavesOptions` with positional values.
     */
    public CreateRadioWavesOptions() {
        this.imageContourContour = null;
        this.imageContourInvertInput = null;
        this.imageContourPreBlur = null;
        this.imageContourSourceCenter = null;
        this.imageContourSourceLayer = null;
        this.imageContourTolerance = null;
        this.imageContourValueChannel = null;
        this.imageContourValueThreshold = null;
        this.parametersAreSetAt = null;
        this.polygonCurveSize = null;
        this.polygonCurvyness = null;
        this.polygonSides = null;
        this.polygonStar = null;
        this.polygonStarDepth = null;
        this.producerPoint = null;
        this.renderQuality = null;
        this.waveMaskMask = null;
        this.waveMotionDirection = null;
        this.waveMotionExpansion = null;
        this.waveMotionFrequency = null;
        this.waveMotionLifespan = null;
        this.waveMotionOrientation = null;
        this.waveMotionReflection = null;
        this.waveMotionSpin = null;
        this.waveMotionVelocity = null;
        this.waveStrokeColor = null;
        this.waveStrokeEndWidth = null;
        this.waveStrokeFadeInTime = null;
        this.waveStrokeFadeOutTime = null;
        this.waveStrokeOpacity = null;
        this.waveStrokeProfile = null;
        this.waveStrokeStartWidth = null;
        this.waveType = null;
    }

    /**
     * Creates options for `CreateRadioWavesOptions` with positional values.
     */
    public CreateRadioWavesOptions(Vector2 producerPoint) {
        this.imageContourContour = null;
        this.imageContourInvertInput = null;
        this.imageContourPreBlur = null;
        this.imageContourSourceCenter = null;
        this.imageContourSourceLayer = null;
        this.imageContourTolerance = null;
        this.imageContourValueChannel = null;
        this.imageContourValueThreshold = null;
        this.parametersAreSetAt = null;
        this.polygonCurveSize = null;
        this.polygonCurvyness = null;
        this.polygonSides = null;
        this.polygonStar = null;
        this.polygonStarDepth = null;
        this.producerPoint = producerPoint;
        this.renderQuality = null;
        this.waveMaskMask = null;
        this.waveMotionDirection = null;
        this.waveMotionExpansion = null;
        this.waveMotionFrequency = null;
        this.waveMotionLifespan = null;
        this.waveMotionOrientation = null;
        this.waveMotionReflection = null;
        this.waveMotionSpin = null;
        this.waveMotionVelocity = null;
        this.waveStrokeColor = null;
        this.waveStrokeEndWidth = null;
        this.waveStrokeFadeInTime = null;
        this.waveStrokeFadeOutTime = null;
        this.waveStrokeOpacity = null;
        this.waveStrokeProfile = null;
        this.waveStrokeStartWidth = null;
        this.waveType = null;
    }

    /**
     * Creates options for `CreateRadioWavesOptions` with positional values.
     */
    public CreateRadioWavesOptions(Vector2 producerPoint, Long parametersAreSetAt) {
        this.imageContourContour = null;
        this.imageContourInvertInput = null;
        this.imageContourPreBlur = null;
        this.imageContourSourceCenter = null;
        this.imageContourSourceLayer = null;
        this.imageContourTolerance = null;
        this.imageContourValueChannel = null;
        this.imageContourValueThreshold = null;
        this.parametersAreSetAt = parametersAreSetAt;
        this.polygonCurveSize = null;
        this.polygonCurvyness = null;
        this.polygonSides = null;
        this.polygonStar = null;
        this.polygonStarDepth = null;
        this.producerPoint = producerPoint;
        this.renderQuality = null;
        this.waveMaskMask = null;
        this.waveMotionDirection = null;
        this.waveMotionExpansion = null;
        this.waveMotionFrequency = null;
        this.waveMotionLifespan = null;
        this.waveMotionOrientation = null;
        this.waveMotionReflection = null;
        this.waveMotionSpin = null;
        this.waveMotionVelocity = null;
        this.waveStrokeColor = null;
        this.waveStrokeEndWidth = null;
        this.waveStrokeFadeInTime = null;
        this.waveStrokeFadeOutTime = null;
        this.waveStrokeOpacity = null;
        this.waveStrokeProfile = null;
        this.waveStrokeStartWidth = null;
        this.waveType = null;
    }

    /**
     * Creates options for `CreateRadioWavesOptions` with positional values.
     */
    public CreateRadioWavesOptions(Vector2 producerPoint, Long parametersAreSetAt, Double renderQuality) {
        this.imageContourContour = null;
        this.imageContourInvertInput = null;
        this.imageContourPreBlur = null;
        this.imageContourSourceCenter = null;
        this.imageContourSourceLayer = null;
        this.imageContourTolerance = null;
        this.imageContourValueChannel = null;
        this.imageContourValueThreshold = null;
        this.parametersAreSetAt = parametersAreSetAt;
        this.polygonCurveSize = null;
        this.polygonCurvyness = null;
        this.polygonSides = null;
        this.polygonStar = null;
        this.polygonStarDepth = null;
        this.producerPoint = producerPoint;
        this.renderQuality = renderQuality;
        this.waveMaskMask = null;
        this.waveMotionDirection = null;
        this.waveMotionExpansion = null;
        this.waveMotionFrequency = null;
        this.waveMotionLifespan = null;
        this.waveMotionOrientation = null;
        this.waveMotionReflection = null;
        this.waveMotionSpin = null;
        this.waveMotionVelocity = null;
        this.waveStrokeColor = null;
        this.waveStrokeEndWidth = null;
        this.waveStrokeFadeInTime = null;
        this.waveStrokeFadeOutTime = null;
        this.waveStrokeOpacity = null;
        this.waveStrokeProfile = null;
        this.waveStrokeStartWidth = null;
        this.waveType = null;
    }

    /**
     * Creates options for `CreateRadioWavesOptions` with positional values.
     */
    public CreateRadioWavesOptions(Vector2 producerPoint, Long parametersAreSetAt, Double renderQuality, Long waveType) {
        this.imageContourContour = null;
        this.imageContourInvertInput = null;
        this.imageContourPreBlur = null;
        this.imageContourSourceCenter = null;
        this.imageContourSourceLayer = null;
        this.imageContourTolerance = null;
        this.imageContourValueChannel = null;
        this.imageContourValueThreshold = null;
        this.parametersAreSetAt = parametersAreSetAt;
        this.polygonCurveSize = null;
        this.polygonCurvyness = null;
        this.polygonSides = null;
        this.polygonStar = null;
        this.polygonStarDepth = null;
        this.producerPoint = producerPoint;
        this.renderQuality = renderQuality;
        this.waveMaskMask = null;
        this.waveMotionDirection = null;
        this.waveMotionExpansion = null;
        this.waveMotionFrequency = null;
        this.waveMotionLifespan = null;
        this.waveMotionOrientation = null;
        this.waveMotionReflection = null;
        this.waveMotionSpin = null;
        this.waveMotionVelocity = null;
        this.waveStrokeColor = null;
        this.waveStrokeEndWidth = null;
        this.waveStrokeFadeInTime = null;
        this.waveStrokeFadeOutTime = null;
        this.waveStrokeOpacity = null;
        this.waveStrokeProfile = null;
        this.waveStrokeStartWidth = null;
        this.waveType = waveType;
    }

    /**
     * Creates options for `CreateRadioWavesOptions` with positional values.
     */
    public CreateRadioWavesOptions(Vector2 producerPoint, Long parametersAreSetAt, Double renderQuality, Long waveType, Double polygonSides) {
        this.imageContourContour = null;
        this.imageContourInvertInput = null;
        this.imageContourPreBlur = null;
        this.imageContourSourceCenter = null;
        this.imageContourSourceLayer = null;
        this.imageContourTolerance = null;
        this.imageContourValueChannel = null;
        this.imageContourValueThreshold = null;
        this.parametersAreSetAt = parametersAreSetAt;
        this.polygonCurveSize = null;
        this.polygonCurvyness = null;
        this.polygonSides = polygonSides;
        this.polygonStar = null;
        this.polygonStarDepth = null;
        this.producerPoint = producerPoint;
        this.renderQuality = renderQuality;
        this.waveMaskMask = null;
        this.waveMotionDirection = null;
        this.waveMotionExpansion = null;
        this.waveMotionFrequency = null;
        this.waveMotionLifespan = null;
        this.waveMotionOrientation = null;
        this.waveMotionReflection = null;
        this.waveMotionSpin = null;
        this.waveMotionVelocity = null;
        this.waveStrokeColor = null;
        this.waveStrokeEndWidth = null;
        this.waveStrokeFadeInTime = null;
        this.waveStrokeFadeOutTime = null;
        this.waveStrokeOpacity = null;
        this.waveStrokeProfile = null;
        this.waveStrokeStartWidth = null;
        this.waveType = waveType;
    }

    /**
     * Creates options for `CreateRadioWavesOptions` with positional values.
     */
    public CreateRadioWavesOptions(Vector2 producerPoint, Long parametersAreSetAt, Double renderQuality, Long waveType, Double polygonSides, Double polygonCurveSize) {
        this.imageContourContour = null;
        this.imageContourInvertInput = null;
        this.imageContourPreBlur = null;
        this.imageContourSourceCenter = null;
        this.imageContourSourceLayer = null;
        this.imageContourTolerance = null;
        this.imageContourValueChannel = null;
        this.imageContourValueThreshold = null;
        this.parametersAreSetAt = parametersAreSetAt;
        this.polygonCurveSize = polygonCurveSize;
        this.polygonCurvyness = null;
        this.polygonSides = polygonSides;
        this.polygonStar = null;
        this.polygonStarDepth = null;
        this.producerPoint = producerPoint;
        this.renderQuality = renderQuality;
        this.waveMaskMask = null;
        this.waveMotionDirection = null;
        this.waveMotionExpansion = null;
        this.waveMotionFrequency = null;
        this.waveMotionLifespan = null;
        this.waveMotionOrientation = null;
        this.waveMotionReflection = null;
        this.waveMotionSpin = null;
        this.waveMotionVelocity = null;
        this.waveStrokeColor = null;
        this.waveStrokeEndWidth = null;
        this.waveStrokeFadeInTime = null;
        this.waveStrokeFadeOutTime = null;
        this.waveStrokeOpacity = null;
        this.waveStrokeProfile = null;
        this.waveStrokeStartWidth = null;
        this.waveType = waveType;
    }

    /**
     * Creates options for `CreateRadioWavesOptions` with positional values.
     */
    public CreateRadioWavesOptions(Vector2 producerPoint, Long parametersAreSetAt, Double renderQuality, Long waveType, Double polygonSides, Double polygonCurveSize, Double polygonCurvyness) {
        this.imageContourContour = null;
        this.imageContourInvertInput = null;
        this.imageContourPreBlur = null;
        this.imageContourSourceCenter = null;
        this.imageContourSourceLayer = null;
        this.imageContourTolerance = null;
        this.imageContourValueChannel = null;
        this.imageContourValueThreshold = null;
        this.parametersAreSetAt = parametersAreSetAt;
        this.polygonCurveSize = polygonCurveSize;
        this.polygonCurvyness = polygonCurvyness;
        this.polygonSides = polygonSides;
        this.polygonStar = null;
        this.polygonStarDepth = null;
        this.producerPoint = producerPoint;
        this.renderQuality = renderQuality;
        this.waveMaskMask = null;
        this.waveMotionDirection = null;
        this.waveMotionExpansion = null;
        this.waveMotionFrequency = null;
        this.waveMotionLifespan = null;
        this.waveMotionOrientation = null;
        this.waveMotionReflection = null;
        this.waveMotionSpin = null;
        this.waveMotionVelocity = null;
        this.waveStrokeColor = null;
        this.waveStrokeEndWidth = null;
        this.waveStrokeFadeInTime = null;
        this.waveStrokeFadeOutTime = null;
        this.waveStrokeOpacity = null;
        this.waveStrokeProfile = null;
        this.waveStrokeStartWidth = null;
        this.waveType = waveType;
    }

    /**
     * Creates options for `CreateRadioWavesOptions` with positional values.
     */
    public CreateRadioWavesOptions(Vector2 producerPoint, Long parametersAreSetAt, Double renderQuality, Long waveType, Double polygonSides, Double polygonCurveSize, Double polygonCurvyness, Boolean polygonStar) {
        this.imageContourContour = null;
        this.imageContourInvertInput = null;
        this.imageContourPreBlur = null;
        this.imageContourSourceCenter = null;
        this.imageContourSourceLayer = null;
        this.imageContourTolerance = null;
        this.imageContourValueChannel = null;
        this.imageContourValueThreshold = null;
        this.parametersAreSetAt = parametersAreSetAt;
        this.polygonCurveSize = polygonCurveSize;
        this.polygonCurvyness = polygonCurvyness;
        this.polygonSides = polygonSides;
        this.polygonStar = polygonStar;
        this.polygonStarDepth = null;
        this.producerPoint = producerPoint;
        this.renderQuality = renderQuality;
        this.waveMaskMask = null;
        this.waveMotionDirection = null;
        this.waveMotionExpansion = null;
        this.waveMotionFrequency = null;
        this.waveMotionLifespan = null;
        this.waveMotionOrientation = null;
        this.waveMotionReflection = null;
        this.waveMotionSpin = null;
        this.waveMotionVelocity = null;
        this.waveStrokeColor = null;
        this.waveStrokeEndWidth = null;
        this.waveStrokeFadeInTime = null;
        this.waveStrokeFadeOutTime = null;
        this.waveStrokeOpacity = null;
        this.waveStrokeProfile = null;
        this.waveStrokeStartWidth = null;
        this.waveType = waveType;
    }

    /**
     * Creates options for `CreateRadioWavesOptions` with positional values.
     */
    public CreateRadioWavesOptions(Vector2 producerPoint, Long parametersAreSetAt, Double renderQuality, Long waveType, Double polygonSides, Double polygonCurveSize, Double polygonCurvyness, Boolean polygonStar, Double polygonStarDepth) {
        this.imageContourContour = null;
        this.imageContourInvertInput = null;
        this.imageContourPreBlur = null;
        this.imageContourSourceCenter = null;
        this.imageContourSourceLayer = null;
        this.imageContourTolerance = null;
        this.imageContourValueChannel = null;
        this.imageContourValueThreshold = null;
        this.parametersAreSetAt = parametersAreSetAt;
        this.polygonCurveSize = polygonCurveSize;
        this.polygonCurvyness = polygonCurvyness;
        this.polygonSides = polygonSides;
        this.polygonStar = polygonStar;
        this.polygonStarDepth = polygonStarDepth;
        this.producerPoint = producerPoint;
        this.renderQuality = renderQuality;
        this.waveMaskMask = null;
        this.waveMotionDirection = null;
        this.waveMotionExpansion = null;
        this.waveMotionFrequency = null;
        this.waveMotionLifespan = null;
        this.waveMotionOrientation = null;
        this.waveMotionReflection = null;
        this.waveMotionSpin = null;
        this.waveMotionVelocity = null;
        this.waveStrokeColor = null;
        this.waveStrokeEndWidth = null;
        this.waveStrokeFadeInTime = null;
        this.waveStrokeFadeOutTime = null;
        this.waveStrokeOpacity = null;
        this.waveStrokeProfile = null;
        this.waveStrokeStartWidth = null;
        this.waveType = waveType;
    }

    /**
     * Creates options for `CreateRadioWavesOptions` with positional values.
     */
    public CreateRadioWavesOptions(Vector2 producerPoint, Long parametersAreSetAt, Double renderQuality, Long waveType, Double polygonSides, Double polygonCurveSize, Double polygonCurvyness, Boolean polygonStar, Double polygonStarDepth, Integer imageContourSourceLayer) {
        this.imageContourContour = null;
        this.imageContourInvertInput = null;
        this.imageContourPreBlur = null;
        this.imageContourSourceCenter = null;
        this.imageContourSourceLayer = imageContourSourceLayer;
        this.imageContourTolerance = null;
        this.imageContourValueChannel = null;
        this.imageContourValueThreshold = null;
        this.parametersAreSetAt = parametersAreSetAt;
        this.polygonCurveSize = polygonCurveSize;
        this.polygonCurvyness = polygonCurvyness;
        this.polygonSides = polygonSides;
        this.polygonStar = polygonStar;
        this.polygonStarDepth = polygonStarDepth;
        this.producerPoint = producerPoint;
        this.renderQuality = renderQuality;
        this.waveMaskMask = null;
        this.waveMotionDirection = null;
        this.waveMotionExpansion = null;
        this.waveMotionFrequency = null;
        this.waveMotionLifespan = null;
        this.waveMotionOrientation = null;
        this.waveMotionReflection = null;
        this.waveMotionSpin = null;
        this.waveMotionVelocity = null;
        this.waveStrokeColor = null;
        this.waveStrokeEndWidth = null;
        this.waveStrokeFadeInTime = null;
        this.waveStrokeFadeOutTime = null;
        this.waveStrokeOpacity = null;
        this.waveStrokeProfile = null;
        this.waveStrokeStartWidth = null;
        this.waveType = waveType;
    }

    /**
     * Creates options for `CreateRadioWavesOptions` with positional values.
     */
    public CreateRadioWavesOptions(Vector2 producerPoint, Long parametersAreSetAt, Double renderQuality, Long waveType, Double polygonSides, Double polygonCurveSize, Double polygonCurvyness, Boolean polygonStar, Double polygonStarDepth, Integer imageContourSourceLayer, Vector2 imageContourSourceCenter) {
        this.imageContourContour = null;
        this.imageContourInvertInput = null;
        this.imageContourPreBlur = null;
        this.imageContourSourceCenter = imageContourSourceCenter;
        this.imageContourSourceLayer = imageContourSourceLayer;
        this.imageContourTolerance = null;
        this.imageContourValueChannel = null;
        this.imageContourValueThreshold = null;
        this.parametersAreSetAt = parametersAreSetAt;
        this.polygonCurveSize = polygonCurveSize;
        this.polygonCurvyness = polygonCurvyness;
        this.polygonSides = polygonSides;
        this.polygonStar = polygonStar;
        this.polygonStarDepth = polygonStarDepth;
        this.producerPoint = producerPoint;
        this.renderQuality = renderQuality;
        this.waveMaskMask = null;
        this.waveMotionDirection = null;
        this.waveMotionExpansion = null;
        this.waveMotionFrequency = null;
        this.waveMotionLifespan = null;
        this.waveMotionOrientation = null;
        this.waveMotionReflection = null;
        this.waveMotionSpin = null;
        this.waveMotionVelocity = null;
        this.waveStrokeColor = null;
        this.waveStrokeEndWidth = null;
        this.waveStrokeFadeInTime = null;
        this.waveStrokeFadeOutTime = null;
        this.waveStrokeOpacity = null;
        this.waveStrokeProfile = null;
        this.waveStrokeStartWidth = null;
        this.waveType = waveType;
    }

    /**
     * Creates options for `CreateRadioWavesOptions` with positional values.
     */
    public CreateRadioWavesOptions(Vector2 producerPoint, Long parametersAreSetAt, Double renderQuality, Long waveType, Double polygonSides, Double polygonCurveSize, Double polygonCurvyness, Boolean polygonStar, Double polygonStarDepth, Integer imageContourSourceLayer, Vector2 imageContourSourceCenter, Long imageContourValueChannel) {
        this.imageContourContour = null;
        this.imageContourInvertInput = null;
        this.imageContourPreBlur = null;
        this.imageContourSourceCenter = imageContourSourceCenter;
        this.imageContourSourceLayer = imageContourSourceLayer;
        this.imageContourTolerance = null;
        this.imageContourValueChannel = imageContourValueChannel;
        this.imageContourValueThreshold = null;
        this.parametersAreSetAt = parametersAreSetAt;
        this.polygonCurveSize = polygonCurveSize;
        this.polygonCurvyness = polygonCurvyness;
        this.polygonSides = polygonSides;
        this.polygonStar = polygonStar;
        this.polygonStarDepth = polygonStarDepth;
        this.producerPoint = producerPoint;
        this.renderQuality = renderQuality;
        this.waveMaskMask = null;
        this.waveMotionDirection = null;
        this.waveMotionExpansion = null;
        this.waveMotionFrequency = null;
        this.waveMotionLifespan = null;
        this.waveMotionOrientation = null;
        this.waveMotionReflection = null;
        this.waveMotionSpin = null;
        this.waveMotionVelocity = null;
        this.waveStrokeColor = null;
        this.waveStrokeEndWidth = null;
        this.waveStrokeFadeInTime = null;
        this.waveStrokeFadeOutTime = null;
        this.waveStrokeOpacity = null;
        this.waveStrokeProfile = null;
        this.waveStrokeStartWidth = null;
        this.waveType = waveType;
    }

    /**
     * Creates options for `CreateRadioWavesOptions` with positional values.
     */
    public CreateRadioWavesOptions(Vector2 producerPoint, Long parametersAreSetAt, Double renderQuality, Long waveType, Double polygonSides, Double polygonCurveSize, Double polygonCurvyness, Boolean polygonStar, Double polygonStarDepth, Integer imageContourSourceLayer, Vector2 imageContourSourceCenter, Long imageContourValueChannel, Boolean imageContourInvertInput) {
        this.imageContourContour = null;
        this.imageContourInvertInput = imageContourInvertInput;
        this.imageContourPreBlur = null;
        this.imageContourSourceCenter = imageContourSourceCenter;
        this.imageContourSourceLayer = imageContourSourceLayer;
        this.imageContourTolerance = null;
        this.imageContourValueChannel = imageContourValueChannel;
        this.imageContourValueThreshold = null;
        this.parametersAreSetAt = parametersAreSetAt;
        this.polygonCurveSize = polygonCurveSize;
        this.polygonCurvyness = polygonCurvyness;
        this.polygonSides = polygonSides;
        this.polygonStar = polygonStar;
        this.polygonStarDepth = polygonStarDepth;
        this.producerPoint = producerPoint;
        this.renderQuality = renderQuality;
        this.waveMaskMask = null;
        this.waveMotionDirection = null;
        this.waveMotionExpansion = null;
        this.waveMotionFrequency = null;
        this.waveMotionLifespan = null;
        this.waveMotionOrientation = null;
        this.waveMotionReflection = null;
        this.waveMotionSpin = null;
        this.waveMotionVelocity = null;
        this.waveStrokeColor = null;
        this.waveStrokeEndWidth = null;
        this.waveStrokeFadeInTime = null;
        this.waveStrokeFadeOutTime = null;
        this.waveStrokeOpacity = null;
        this.waveStrokeProfile = null;
        this.waveStrokeStartWidth = null;
        this.waveType = waveType;
    }

    /**
     * Creates options for `CreateRadioWavesOptions` with positional values.
     */
    public CreateRadioWavesOptions(Vector2 producerPoint, Long parametersAreSetAt, Double renderQuality, Long waveType, Double polygonSides, Double polygonCurveSize, Double polygonCurvyness, Boolean polygonStar, Double polygonStarDepth, Integer imageContourSourceLayer, Vector2 imageContourSourceCenter, Long imageContourValueChannel, Boolean imageContourInvertInput, Double imageContourValueThreshold) {
        this.imageContourContour = null;
        this.imageContourInvertInput = imageContourInvertInput;
        this.imageContourPreBlur = null;
        this.imageContourSourceCenter = imageContourSourceCenter;
        this.imageContourSourceLayer = imageContourSourceLayer;
        this.imageContourTolerance = null;
        this.imageContourValueChannel = imageContourValueChannel;
        this.imageContourValueThreshold = imageContourValueThreshold;
        this.parametersAreSetAt = parametersAreSetAt;
        this.polygonCurveSize = polygonCurveSize;
        this.polygonCurvyness = polygonCurvyness;
        this.polygonSides = polygonSides;
        this.polygonStar = polygonStar;
        this.polygonStarDepth = polygonStarDepth;
        this.producerPoint = producerPoint;
        this.renderQuality = renderQuality;
        this.waveMaskMask = null;
        this.waveMotionDirection = null;
        this.waveMotionExpansion = null;
        this.waveMotionFrequency = null;
        this.waveMotionLifespan = null;
        this.waveMotionOrientation = null;
        this.waveMotionReflection = null;
        this.waveMotionSpin = null;
        this.waveMotionVelocity = null;
        this.waveStrokeColor = null;
        this.waveStrokeEndWidth = null;
        this.waveStrokeFadeInTime = null;
        this.waveStrokeFadeOutTime = null;
        this.waveStrokeOpacity = null;
        this.waveStrokeProfile = null;
        this.waveStrokeStartWidth = null;
        this.waveType = waveType;
    }

    /**
     * Creates options for `CreateRadioWavesOptions` with positional values.
     */
    public CreateRadioWavesOptions(Vector2 producerPoint, Long parametersAreSetAt, Double renderQuality, Long waveType, Double polygonSides, Double polygonCurveSize, Double polygonCurvyness, Boolean polygonStar, Double polygonStarDepth, Integer imageContourSourceLayer, Vector2 imageContourSourceCenter, Long imageContourValueChannel, Boolean imageContourInvertInput, Double imageContourValueThreshold, Double imageContourPreBlur) {
        this.imageContourContour = null;
        this.imageContourInvertInput = imageContourInvertInput;
        this.imageContourPreBlur = imageContourPreBlur;
        this.imageContourSourceCenter = imageContourSourceCenter;
        this.imageContourSourceLayer = imageContourSourceLayer;
        this.imageContourTolerance = null;
        this.imageContourValueChannel = imageContourValueChannel;
        this.imageContourValueThreshold = imageContourValueThreshold;
        this.parametersAreSetAt = parametersAreSetAt;
        this.polygonCurveSize = polygonCurveSize;
        this.polygonCurvyness = polygonCurvyness;
        this.polygonSides = polygonSides;
        this.polygonStar = polygonStar;
        this.polygonStarDepth = polygonStarDepth;
        this.producerPoint = producerPoint;
        this.renderQuality = renderQuality;
        this.waveMaskMask = null;
        this.waveMotionDirection = null;
        this.waveMotionExpansion = null;
        this.waveMotionFrequency = null;
        this.waveMotionLifespan = null;
        this.waveMotionOrientation = null;
        this.waveMotionReflection = null;
        this.waveMotionSpin = null;
        this.waveMotionVelocity = null;
        this.waveStrokeColor = null;
        this.waveStrokeEndWidth = null;
        this.waveStrokeFadeInTime = null;
        this.waveStrokeFadeOutTime = null;
        this.waveStrokeOpacity = null;
        this.waveStrokeProfile = null;
        this.waveStrokeStartWidth = null;
        this.waveType = waveType;
    }

    /**
     * Creates options for `CreateRadioWavesOptions` with positional values.
     */
    public CreateRadioWavesOptions(Vector2 producerPoint, Long parametersAreSetAt, Double renderQuality, Long waveType, Double polygonSides, Double polygonCurveSize, Double polygonCurvyness, Boolean polygonStar, Double polygonStarDepth, Integer imageContourSourceLayer, Vector2 imageContourSourceCenter, Long imageContourValueChannel, Boolean imageContourInvertInput, Double imageContourValueThreshold, Double imageContourPreBlur, Double imageContourTolerance) {
        this.imageContourContour = null;
        this.imageContourInvertInput = imageContourInvertInput;
        this.imageContourPreBlur = imageContourPreBlur;
        this.imageContourSourceCenter = imageContourSourceCenter;
        this.imageContourSourceLayer = imageContourSourceLayer;
        this.imageContourTolerance = imageContourTolerance;
        this.imageContourValueChannel = imageContourValueChannel;
        this.imageContourValueThreshold = imageContourValueThreshold;
        this.parametersAreSetAt = parametersAreSetAt;
        this.polygonCurveSize = polygonCurveSize;
        this.polygonCurvyness = polygonCurvyness;
        this.polygonSides = polygonSides;
        this.polygonStar = polygonStar;
        this.polygonStarDepth = polygonStarDepth;
        this.producerPoint = producerPoint;
        this.renderQuality = renderQuality;
        this.waveMaskMask = null;
        this.waveMotionDirection = null;
        this.waveMotionExpansion = null;
        this.waveMotionFrequency = null;
        this.waveMotionLifespan = null;
        this.waveMotionOrientation = null;
        this.waveMotionReflection = null;
        this.waveMotionSpin = null;
        this.waveMotionVelocity = null;
        this.waveStrokeColor = null;
        this.waveStrokeEndWidth = null;
        this.waveStrokeFadeInTime = null;
        this.waveStrokeFadeOutTime = null;
        this.waveStrokeOpacity = null;
        this.waveStrokeProfile = null;
        this.waveStrokeStartWidth = null;
        this.waveType = waveType;
    }

    /**
     * Creates options for `CreateRadioWavesOptions` with positional values.
     */
    public CreateRadioWavesOptions(Vector2 producerPoint, Long parametersAreSetAt, Double renderQuality, Long waveType, Double polygonSides, Double polygonCurveSize, Double polygonCurvyness, Boolean polygonStar, Double polygonStarDepth, Integer imageContourSourceLayer, Vector2 imageContourSourceCenter, Long imageContourValueChannel, Boolean imageContourInvertInput, Double imageContourValueThreshold, Double imageContourPreBlur, Double imageContourTolerance, Double imageContourContour) {
        this.imageContourContour = imageContourContour;
        this.imageContourInvertInput = imageContourInvertInput;
        this.imageContourPreBlur = imageContourPreBlur;
        this.imageContourSourceCenter = imageContourSourceCenter;
        this.imageContourSourceLayer = imageContourSourceLayer;
        this.imageContourTolerance = imageContourTolerance;
        this.imageContourValueChannel = imageContourValueChannel;
        this.imageContourValueThreshold = imageContourValueThreshold;
        this.parametersAreSetAt = parametersAreSetAt;
        this.polygonCurveSize = polygonCurveSize;
        this.polygonCurvyness = polygonCurvyness;
        this.polygonSides = polygonSides;
        this.polygonStar = polygonStar;
        this.polygonStarDepth = polygonStarDepth;
        this.producerPoint = producerPoint;
        this.renderQuality = renderQuality;
        this.waveMaskMask = null;
        this.waveMotionDirection = null;
        this.waveMotionExpansion = null;
        this.waveMotionFrequency = null;
        this.waveMotionLifespan = null;
        this.waveMotionOrientation = null;
        this.waveMotionReflection = null;
        this.waveMotionSpin = null;
        this.waveMotionVelocity = null;
        this.waveStrokeColor = null;
        this.waveStrokeEndWidth = null;
        this.waveStrokeFadeInTime = null;
        this.waveStrokeFadeOutTime = null;
        this.waveStrokeOpacity = null;
        this.waveStrokeProfile = null;
        this.waveStrokeStartWidth = null;
        this.waveType = waveType;
    }

    /**
     * Creates options for `CreateRadioWavesOptions` with positional values.
     */
    public CreateRadioWavesOptions(Vector2 producerPoint, Long parametersAreSetAt, Double renderQuality, Long waveType, Double polygonSides, Double polygonCurveSize, Double polygonCurvyness, Boolean polygonStar, Double polygonStarDepth, Integer imageContourSourceLayer, Vector2 imageContourSourceCenter, Long imageContourValueChannel, Boolean imageContourInvertInput, Double imageContourValueThreshold, Double imageContourPreBlur, Double imageContourTolerance, Double imageContourContour, Double waveMaskMask) {
        this.imageContourContour = imageContourContour;
        this.imageContourInvertInput = imageContourInvertInput;
        this.imageContourPreBlur = imageContourPreBlur;
        this.imageContourSourceCenter = imageContourSourceCenter;
        this.imageContourSourceLayer = imageContourSourceLayer;
        this.imageContourTolerance = imageContourTolerance;
        this.imageContourValueChannel = imageContourValueChannel;
        this.imageContourValueThreshold = imageContourValueThreshold;
        this.parametersAreSetAt = parametersAreSetAt;
        this.polygonCurveSize = polygonCurveSize;
        this.polygonCurvyness = polygonCurvyness;
        this.polygonSides = polygonSides;
        this.polygonStar = polygonStar;
        this.polygonStarDepth = polygonStarDepth;
        this.producerPoint = producerPoint;
        this.renderQuality = renderQuality;
        this.waveMaskMask = waveMaskMask;
        this.waveMotionDirection = null;
        this.waveMotionExpansion = null;
        this.waveMotionFrequency = null;
        this.waveMotionLifespan = null;
        this.waveMotionOrientation = null;
        this.waveMotionReflection = null;
        this.waveMotionSpin = null;
        this.waveMotionVelocity = null;
        this.waveStrokeColor = null;
        this.waveStrokeEndWidth = null;
        this.waveStrokeFadeInTime = null;
        this.waveStrokeFadeOutTime = null;
        this.waveStrokeOpacity = null;
        this.waveStrokeProfile = null;
        this.waveStrokeStartWidth = null;
        this.waveType = waveType;
    }

    /**
     * Creates options for `CreateRadioWavesOptions` with positional values.
     */
    public CreateRadioWavesOptions(Vector2 producerPoint, Long parametersAreSetAt, Double renderQuality, Long waveType, Double polygonSides, Double polygonCurveSize, Double polygonCurvyness, Boolean polygonStar, Double polygonStarDepth, Integer imageContourSourceLayer, Vector2 imageContourSourceCenter, Long imageContourValueChannel, Boolean imageContourInvertInput, Double imageContourValueThreshold, Double imageContourPreBlur, Double imageContourTolerance, Double imageContourContour, Double waveMaskMask, Double waveMotionFrequency) {
        this.imageContourContour = imageContourContour;
        this.imageContourInvertInput = imageContourInvertInput;
        this.imageContourPreBlur = imageContourPreBlur;
        this.imageContourSourceCenter = imageContourSourceCenter;
        this.imageContourSourceLayer = imageContourSourceLayer;
        this.imageContourTolerance = imageContourTolerance;
        this.imageContourValueChannel = imageContourValueChannel;
        this.imageContourValueThreshold = imageContourValueThreshold;
        this.parametersAreSetAt = parametersAreSetAt;
        this.polygonCurveSize = polygonCurveSize;
        this.polygonCurvyness = polygonCurvyness;
        this.polygonSides = polygonSides;
        this.polygonStar = polygonStar;
        this.polygonStarDepth = polygonStarDepth;
        this.producerPoint = producerPoint;
        this.renderQuality = renderQuality;
        this.waveMaskMask = waveMaskMask;
        this.waveMotionDirection = null;
        this.waveMotionExpansion = null;
        this.waveMotionFrequency = waveMotionFrequency;
        this.waveMotionLifespan = null;
        this.waveMotionOrientation = null;
        this.waveMotionReflection = null;
        this.waveMotionSpin = null;
        this.waveMotionVelocity = null;
        this.waveStrokeColor = null;
        this.waveStrokeEndWidth = null;
        this.waveStrokeFadeInTime = null;
        this.waveStrokeFadeOutTime = null;
        this.waveStrokeOpacity = null;
        this.waveStrokeProfile = null;
        this.waveStrokeStartWidth = null;
        this.waveType = waveType;
    }

    /**
     * Creates options for `CreateRadioWavesOptions` with positional values.
     */
    public CreateRadioWavesOptions(Vector2 producerPoint, Long parametersAreSetAt, Double renderQuality, Long waveType, Double polygonSides, Double polygonCurveSize, Double polygonCurvyness, Boolean polygonStar, Double polygonStarDepth, Integer imageContourSourceLayer, Vector2 imageContourSourceCenter, Long imageContourValueChannel, Boolean imageContourInvertInput, Double imageContourValueThreshold, Double imageContourPreBlur, Double imageContourTolerance, Double imageContourContour, Double waveMaskMask, Double waveMotionFrequency, Double waveMotionExpansion) {
        this.imageContourContour = imageContourContour;
        this.imageContourInvertInput = imageContourInvertInput;
        this.imageContourPreBlur = imageContourPreBlur;
        this.imageContourSourceCenter = imageContourSourceCenter;
        this.imageContourSourceLayer = imageContourSourceLayer;
        this.imageContourTolerance = imageContourTolerance;
        this.imageContourValueChannel = imageContourValueChannel;
        this.imageContourValueThreshold = imageContourValueThreshold;
        this.parametersAreSetAt = parametersAreSetAt;
        this.polygonCurveSize = polygonCurveSize;
        this.polygonCurvyness = polygonCurvyness;
        this.polygonSides = polygonSides;
        this.polygonStar = polygonStar;
        this.polygonStarDepth = polygonStarDepth;
        this.producerPoint = producerPoint;
        this.renderQuality = renderQuality;
        this.waveMaskMask = waveMaskMask;
        this.waveMotionDirection = null;
        this.waveMotionExpansion = waveMotionExpansion;
        this.waveMotionFrequency = waveMotionFrequency;
        this.waveMotionLifespan = null;
        this.waveMotionOrientation = null;
        this.waveMotionReflection = null;
        this.waveMotionSpin = null;
        this.waveMotionVelocity = null;
        this.waveStrokeColor = null;
        this.waveStrokeEndWidth = null;
        this.waveStrokeFadeInTime = null;
        this.waveStrokeFadeOutTime = null;
        this.waveStrokeOpacity = null;
        this.waveStrokeProfile = null;
        this.waveStrokeStartWidth = null;
        this.waveType = waveType;
    }

    /**
     * Creates options for `CreateRadioWavesOptions` with positional values.
     */
    public CreateRadioWavesOptions(Vector2 producerPoint, Long parametersAreSetAt, Double renderQuality, Long waveType, Double polygonSides, Double polygonCurveSize, Double polygonCurvyness, Boolean polygonStar, Double polygonStarDepth, Integer imageContourSourceLayer, Vector2 imageContourSourceCenter, Long imageContourValueChannel, Boolean imageContourInvertInput, Double imageContourValueThreshold, Double imageContourPreBlur, Double imageContourTolerance, Double imageContourContour, Double waveMaskMask, Double waveMotionFrequency, Double waveMotionExpansion, Double waveMotionOrientation) {
        this.imageContourContour = imageContourContour;
        this.imageContourInvertInput = imageContourInvertInput;
        this.imageContourPreBlur = imageContourPreBlur;
        this.imageContourSourceCenter = imageContourSourceCenter;
        this.imageContourSourceLayer = imageContourSourceLayer;
        this.imageContourTolerance = imageContourTolerance;
        this.imageContourValueChannel = imageContourValueChannel;
        this.imageContourValueThreshold = imageContourValueThreshold;
        this.parametersAreSetAt = parametersAreSetAt;
        this.polygonCurveSize = polygonCurveSize;
        this.polygonCurvyness = polygonCurvyness;
        this.polygonSides = polygonSides;
        this.polygonStar = polygonStar;
        this.polygonStarDepth = polygonStarDepth;
        this.producerPoint = producerPoint;
        this.renderQuality = renderQuality;
        this.waveMaskMask = waveMaskMask;
        this.waveMotionDirection = null;
        this.waveMotionExpansion = waveMotionExpansion;
        this.waveMotionFrequency = waveMotionFrequency;
        this.waveMotionLifespan = null;
        this.waveMotionOrientation = waveMotionOrientation;
        this.waveMotionReflection = null;
        this.waveMotionSpin = null;
        this.waveMotionVelocity = null;
        this.waveStrokeColor = null;
        this.waveStrokeEndWidth = null;
        this.waveStrokeFadeInTime = null;
        this.waveStrokeFadeOutTime = null;
        this.waveStrokeOpacity = null;
        this.waveStrokeProfile = null;
        this.waveStrokeStartWidth = null;
        this.waveType = waveType;
    }

    /**
     * Creates options for `CreateRadioWavesOptions` with positional values.
     */
    public CreateRadioWavesOptions(Vector2 producerPoint, Long parametersAreSetAt, Double renderQuality, Long waveType, Double polygonSides, Double polygonCurveSize, Double polygonCurvyness, Boolean polygonStar, Double polygonStarDepth, Integer imageContourSourceLayer, Vector2 imageContourSourceCenter, Long imageContourValueChannel, Boolean imageContourInvertInput, Double imageContourValueThreshold, Double imageContourPreBlur, Double imageContourTolerance, Double imageContourContour, Double waveMaskMask, Double waveMotionFrequency, Double waveMotionExpansion, Double waveMotionOrientation, Double waveMotionDirection) {
        this.imageContourContour = imageContourContour;
        this.imageContourInvertInput = imageContourInvertInput;
        this.imageContourPreBlur = imageContourPreBlur;
        this.imageContourSourceCenter = imageContourSourceCenter;
        this.imageContourSourceLayer = imageContourSourceLayer;
        this.imageContourTolerance = imageContourTolerance;
        this.imageContourValueChannel = imageContourValueChannel;
        this.imageContourValueThreshold = imageContourValueThreshold;
        this.parametersAreSetAt = parametersAreSetAt;
        this.polygonCurveSize = polygonCurveSize;
        this.polygonCurvyness = polygonCurvyness;
        this.polygonSides = polygonSides;
        this.polygonStar = polygonStar;
        this.polygonStarDepth = polygonStarDepth;
        this.producerPoint = producerPoint;
        this.renderQuality = renderQuality;
        this.waveMaskMask = waveMaskMask;
        this.waveMotionDirection = waveMotionDirection;
        this.waveMotionExpansion = waveMotionExpansion;
        this.waveMotionFrequency = waveMotionFrequency;
        this.waveMotionLifespan = null;
        this.waveMotionOrientation = waveMotionOrientation;
        this.waveMotionReflection = null;
        this.waveMotionSpin = null;
        this.waveMotionVelocity = null;
        this.waveStrokeColor = null;
        this.waveStrokeEndWidth = null;
        this.waveStrokeFadeInTime = null;
        this.waveStrokeFadeOutTime = null;
        this.waveStrokeOpacity = null;
        this.waveStrokeProfile = null;
        this.waveStrokeStartWidth = null;
        this.waveType = waveType;
    }

    /**
     * Creates options for `CreateRadioWavesOptions` with positional values.
     */
    public CreateRadioWavesOptions(Vector2 producerPoint, Long parametersAreSetAt, Double renderQuality, Long waveType, Double polygonSides, Double polygonCurveSize, Double polygonCurvyness, Boolean polygonStar, Double polygonStarDepth, Integer imageContourSourceLayer, Vector2 imageContourSourceCenter, Long imageContourValueChannel, Boolean imageContourInvertInput, Double imageContourValueThreshold, Double imageContourPreBlur, Double imageContourTolerance, Double imageContourContour, Double waveMaskMask, Double waveMotionFrequency, Double waveMotionExpansion, Double waveMotionOrientation, Double waveMotionDirection, Double waveMotionVelocity) {
        this.imageContourContour = imageContourContour;
        this.imageContourInvertInput = imageContourInvertInput;
        this.imageContourPreBlur = imageContourPreBlur;
        this.imageContourSourceCenter = imageContourSourceCenter;
        this.imageContourSourceLayer = imageContourSourceLayer;
        this.imageContourTolerance = imageContourTolerance;
        this.imageContourValueChannel = imageContourValueChannel;
        this.imageContourValueThreshold = imageContourValueThreshold;
        this.parametersAreSetAt = parametersAreSetAt;
        this.polygonCurveSize = polygonCurveSize;
        this.polygonCurvyness = polygonCurvyness;
        this.polygonSides = polygonSides;
        this.polygonStar = polygonStar;
        this.polygonStarDepth = polygonStarDepth;
        this.producerPoint = producerPoint;
        this.renderQuality = renderQuality;
        this.waveMaskMask = waveMaskMask;
        this.waveMotionDirection = waveMotionDirection;
        this.waveMotionExpansion = waveMotionExpansion;
        this.waveMotionFrequency = waveMotionFrequency;
        this.waveMotionLifespan = null;
        this.waveMotionOrientation = waveMotionOrientation;
        this.waveMotionReflection = null;
        this.waveMotionSpin = null;
        this.waveMotionVelocity = waveMotionVelocity;
        this.waveStrokeColor = null;
        this.waveStrokeEndWidth = null;
        this.waveStrokeFadeInTime = null;
        this.waveStrokeFadeOutTime = null;
        this.waveStrokeOpacity = null;
        this.waveStrokeProfile = null;
        this.waveStrokeStartWidth = null;
        this.waveType = waveType;
    }

    /**
     * Creates options for `CreateRadioWavesOptions` with positional values.
     */
    public CreateRadioWavesOptions(Vector2 producerPoint, Long parametersAreSetAt, Double renderQuality, Long waveType, Double polygonSides, Double polygonCurveSize, Double polygonCurvyness, Boolean polygonStar, Double polygonStarDepth, Integer imageContourSourceLayer, Vector2 imageContourSourceCenter, Long imageContourValueChannel, Boolean imageContourInvertInput, Double imageContourValueThreshold, Double imageContourPreBlur, Double imageContourTolerance, Double imageContourContour, Double waveMaskMask, Double waveMotionFrequency, Double waveMotionExpansion, Double waveMotionOrientation, Double waveMotionDirection, Double waveMotionVelocity, Double waveMotionSpin) {
        this.imageContourContour = imageContourContour;
        this.imageContourInvertInput = imageContourInvertInput;
        this.imageContourPreBlur = imageContourPreBlur;
        this.imageContourSourceCenter = imageContourSourceCenter;
        this.imageContourSourceLayer = imageContourSourceLayer;
        this.imageContourTolerance = imageContourTolerance;
        this.imageContourValueChannel = imageContourValueChannel;
        this.imageContourValueThreshold = imageContourValueThreshold;
        this.parametersAreSetAt = parametersAreSetAt;
        this.polygonCurveSize = polygonCurveSize;
        this.polygonCurvyness = polygonCurvyness;
        this.polygonSides = polygonSides;
        this.polygonStar = polygonStar;
        this.polygonStarDepth = polygonStarDepth;
        this.producerPoint = producerPoint;
        this.renderQuality = renderQuality;
        this.waveMaskMask = waveMaskMask;
        this.waveMotionDirection = waveMotionDirection;
        this.waveMotionExpansion = waveMotionExpansion;
        this.waveMotionFrequency = waveMotionFrequency;
        this.waveMotionLifespan = null;
        this.waveMotionOrientation = waveMotionOrientation;
        this.waveMotionReflection = null;
        this.waveMotionSpin = waveMotionSpin;
        this.waveMotionVelocity = waveMotionVelocity;
        this.waveStrokeColor = null;
        this.waveStrokeEndWidth = null;
        this.waveStrokeFadeInTime = null;
        this.waveStrokeFadeOutTime = null;
        this.waveStrokeOpacity = null;
        this.waveStrokeProfile = null;
        this.waveStrokeStartWidth = null;
        this.waveType = waveType;
    }

    /**
     * Creates options for `CreateRadioWavesOptions` with positional values.
     */
    public CreateRadioWavesOptions(Vector2 producerPoint, Long parametersAreSetAt, Double renderQuality, Long waveType, Double polygonSides, Double polygonCurveSize, Double polygonCurvyness, Boolean polygonStar, Double polygonStarDepth, Integer imageContourSourceLayer, Vector2 imageContourSourceCenter, Long imageContourValueChannel, Boolean imageContourInvertInput, Double imageContourValueThreshold, Double imageContourPreBlur, Double imageContourTolerance, Double imageContourContour, Double waveMaskMask, Double waveMotionFrequency, Double waveMotionExpansion, Double waveMotionOrientation, Double waveMotionDirection, Double waveMotionVelocity, Double waveMotionSpin, Double waveMotionLifespan) {
        this.imageContourContour = imageContourContour;
        this.imageContourInvertInput = imageContourInvertInput;
        this.imageContourPreBlur = imageContourPreBlur;
        this.imageContourSourceCenter = imageContourSourceCenter;
        this.imageContourSourceLayer = imageContourSourceLayer;
        this.imageContourTolerance = imageContourTolerance;
        this.imageContourValueChannel = imageContourValueChannel;
        this.imageContourValueThreshold = imageContourValueThreshold;
        this.parametersAreSetAt = parametersAreSetAt;
        this.polygonCurveSize = polygonCurveSize;
        this.polygonCurvyness = polygonCurvyness;
        this.polygonSides = polygonSides;
        this.polygonStar = polygonStar;
        this.polygonStarDepth = polygonStarDepth;
        this.producerPoint = producerPoint;
        this.renderQuality = renderQuality;
        this.waveMaskMask = waveMaskMask;
        this.waveMotionDirection = waveMotionDirection;
        this.waveMotionExpansion = waveMotionExpansion;
        this.waveMotionFrequency = waveMotionFrequency;
        this.waveMotionLifespan = waveMotionLifespan;
        this.waveMotionOrientation = waveMotionOrientation;
        this.waveMotionReflection = null;
        this.waveMotionSpin = waveMotionSpin;
        this.waveMotionVelocity = waveMotionVelocity;
        this.waveStrokeColor = null;
        this.waveStrokeEndWidth = null;
        this.waveStrokeFadeInTime = null;
        this.waveStrokeFadeOutTime = null;
        this.waveStrokeOpacity = null;
        this.waveStrokeProfile = null;
        this.waveStrokeStartWidth = null;
        this.waveType = waveType;
    }

    /**
     * Creates options for `CreateRadioWavesOptions` with positional values.
     */
    public CreateRadioWavesOptions(Vector2 producerPoint, Long parametersAreSetAt, Double renderQuality, Long waveType, Double polygonSides, Double polygonCurveSize, Double polygonCurvyness, Boolean polygonStar, Double polygonStarDepth, Integer imageContourSourceLayer, Vector2 imageContourSourceCenter, Long imageContourValueChannel, Boolean imageContourInvertInput, Double imageContourValueThreshold, Double imageContourPreBlur, Double imageContourTolerance, Double imageContourContour, Double waveMaskMask, Double waveMotionFrequency, Double waveMotionExpansion, Double waveMotionOrientation, Double waveMotionDirection, Double waveMotionVelocity, Double waveMotionSpin, Double waveMotionLifespan, Boolean waveMotionReflection) {
        this.imageContourContour = imageContourContour;
        this.imageContourInvertInput = imageContourInvertInput;
        this.imageContourPreBlur = imageContourPreBlur;
        this.imageContourSourceCenter = imageContourSourceCenter;
        this.imageContourSourceLayer = imageContourSourceLayer;
        this.imageContourTolerance = imageContourTolerance;
        this.imageContourValueChannel = imageContourValueChannel;
        this.imageContourValueThreshold = imageContourValueThreshold;
        this.parametersAreSetAt = parametersAreSetAt;
        this.polygonCurveSize = polygonCurveSize;
        this.polygonCurvyness = polygonCurvyness;
        this.polygonSides = polygonSides;
        this.polygonStar = polygonStar;
        this.polygonStarDepth = polygonStarDepth;
        this.producerPoint = producerPoint;
        this.renderQuality = renderQuality;
        this.waveMaskMask = waveMaskMask;
        this.waveMotionDirection = waveMotionDirection;
        this.waveMotionExpansion = waveMotionExpansion;
        this.waveMotionFrequency = waveMotionFrequency;
        this.waveMotionLifespan = waveMotionLifespan;
        this.waveMotionOrientation = waveMotionOrientation;
        this.waveMotionReflection = waveMotionReflection;
        this.waveMotionSpin = waveMotionSpin;
        this.waveMotionVelocity = waveMotionVelocity;
        this.waveStrokeColor = null;
        this.waveStrokeEndWidth = null;
        this.waveStrokeFadeInTime = null;
        this.waveStrokeFadeOutTime = null;
        this.waveStrokeOpacity = null;
        this.waveStrokeProfile = null;
        this.waveStrokeStartWidth = null;
        this.waveType = waveType;
    }

    /**
     * Creates options for `CreateRadioWavesOptions` with positional values.
     */
    public CreateRadioWavesOptions(Vector2 producerPoint, Long parametersAreSetAt, Double renderQuality, Long waveType, Double polygonSides, Double polygonCurveSize, Double polygonCurvyness, Boolean polygonStar, Double polygonStarDepth, Integer imageContourSourceLayer, Vector2 imageContourSourceCenter, Long imageContourValueChannel, Boolean imageContourInvertInput, Double imageContourValueThreshold, Double imageContourPreBlur, Double imageContourTolerance, Double imageContourContour, Double waveMaskMask, Double waveMotionFrequency, Double waveMotionExpansion, Double waveMotionOrientation, Double waveMotionDirection, Double waveMotionVelocity, Double waveMotionSpin, Double waveMotionLifespan, Boolean waveMotionReflection, Long waveStrokeProfile) {
        this.imageContourContour = imageContourContour;
        this.imageContourInvertInput = imageContourInvertInput;
        this.imageContourPreBlur = imageContourPreBlur;
        this.imageContourSourceCenter = imageContourSourceCenter;
        this.imageContourSourceLayer = imageContourSourceLayer;
        this.imageContourTolerance = imageContourTolerance;
        this.imageContourValueChannel = imageContourValueChannel;
        this.imageContourValueThreshold = imageContourValueThreshold;
        this.parametersAreSetAt = parametersAreSetAt;
        this.polygonCurveSize = polygonCurveSize;
        this.polygonCurvyness = polygonCurvyness;
        this.polygonSides = polygonSides;
        this.polygonStar = polygonStar;
        this.polygonStarDepth = polygonStarDepth;
        this.producerPoint = producerPoint;
        this.renderQuality = renderQuality;
        this.waveMaskMask = waveMaskMask;
        this.waveMotionDirection = waveMotionDirection;
        this.waveMotionExpansion = waveMotionExpansion;
        this.waveMotionFrequency = waveMotionFrequency;
        this.waveMotionLifespan = waveMotionLifespan;
        this.waveMotionOrientation = waveMotionOrientation;
        this.waveMotionReflection = waveMotionReflection;
        this.waveMotionSpin = waveMotionSpin;
        this.waveMotionVelocity = waveMotionVelocity;
        this.waveStrokeColor = null;
        this.waveStrokeEndWidth = null;
        this.waveStrokeFadeInTime = null;
        this.waveStrokeFadeOutTime = null;
        this.waveStrokeOpacity = null;
        this.waveStrokeProfile = waveStrokeProfile;
        this.waveStrokeStartWidth = null;
        this.waveType = waveType;
    }

    /**
     * Creates options for `CreateRadioWavesOptions` with positional values.
     */
    public CreateRadioWavesOptions(Vector2 producerPoint, Long parametersAreSetAt, Double renderQuality, Long waveType, Double polygonSides, Double polygonCurveSize, Double polygonCurvyness, Boolean polygonStar, Double polygonStarDepth, Integer imageContourSourceLayer, Vector2 imageContourSourceCenter, Long imageContourValueChannel, Boolean imageContourInvertInput, Double imageContourValueThreshold, Double imageContourPreBlur, Double imageContourTolerance, Double imageContourContour, Double waveMaskMask, Double waveMotionFrequency, Double waveMotionExpansion, Double waveMotionOrientation, Double waveMotionDirection, Double waveMotionVelocity, Double waveMotionSpin, Double waveMotionLifespan, Boolean waveMotionReflection, Long waveStrokeProfile, Color4 waveStrokeColor) {
        this.imageContourContour = imageContourContour;
        this.imageContourInvertInput = imageContourInvertInput;
        this.imageContourPreBlur = imageContourPreBlur;
        this.imageContourSourceCenter = imageContourSourceCenter;
        this.imageContourSourceLayer = imageContourSourceLayer;
        this.imageContourTolerance = imageContourTolerance;
        this.imageContourValueChannel = imageContourValueChannel;
        this.imageContourValueThreshold = imageContourValueThreshold;
        this.parametersAreSetAt = parametersAreSetAt;
        this.polygonCurveSize = polygonCurveSize;
        this.polygonCurvyness = polygonCurvyness;
        this.polygonSides = polygonSides;
        this.polygonStar = polygonStar;
        this.polygonStarDepth = polygonStarDepth;
        this.producerPoint = producerPoint;
        this.renderQuality = renderQuality;
        this.waveMaskMask = waveMaskMask;
        this.waveMotionDirection = waveMotionDirection;
        this.waveMotionExpansion = waveMotionExpansion;
        this.waveMotionFrequency = waveMotionFrequency;
        this.waveMotionLifespan = waveMotionLifespan;
        this.waveMotionOrientation = waveMotionOrientation;
        this.waveMotionReflection = waveMotionReflection;
        this.waveMotionSpin = waveMotionSpin;
        this.waveMotionVelocity = waveMotionVelocity;
        this.waveStrokeColor = waveStrokeColor;
        this.waveStrokeEndWidth = null;
        this.waveStrokeFadeInTime = null;
        this.waveStrokeFadeOutTime = null;
        this.waveStrokeOpacity = null;
        this.waveStrokeProfile = waveStrokeProfile;
        this.waveStrokeStartWidth = null;
        this.waveType = waveType;
    }

    /**
     * Creates options for `CreateRadioWavesOptions` with positional values.
     */
    public CreateRadioWavesOptions(Vector2 producerPoint, Long parametersAreSetAt, Double renderQuality, Long waveType, Double polygonSides, Double polygonCurveSize, Double polygonCurvyness, Boolean polygonStar, Double polygonStarDepth, Integer imageContourSourceLayer, Vector2 imageContourSourceCenter, Long imageContourValueChannel, Boolean imageContourInvertInput, Double imageContourValueThreshold, Double imageContourPreBlur, Double imageContourTolerance, Double imageContourContour, Double waveMaskMask, Double waveMotionFrequency, Double waveMotionExpansion, Double waveMotionOrientation, Double waveMotionDirection, Double waveMotionVelocity, Double waveMotionSpin, Double waveMotionLifespan, Boolean waveMotionReflection, Long waveStrokeProfile, Color4 waveStrokeColor, Double waveStrokeOpacity) {
        this.imageContourContour = imageContourContour;
        this.imageContourInvertInput = imageContourInvertInput;
        this.imageContourPreBlur = imageContourPreBlur;
        this.imageContourSourceCenter = imageContourSourceCenter;
        this.imageContourSourceLayer = imageContourSourceLayer;
        this.imageContourTolerance = imageContourTolerance;
        this.imageContourValueChannel = imageContourValueChannel;
        this.imageContourValueThreshold = imageContourValueThreshold;
        this.parametersAreSetAt = parametersAreSetAt;
        this.polygonCurveSize = polygonCurveSize;
        this.polygonCurvyness = polygonCurvyness;
        this.polygonSides = polygonSides;
        this.polygonStar = polygonStar;
        this.polygonStarDepth = polygonStarDepth;
        this.producerPoint = producerPoint;
        this.renderQuality = renderQuality;
        this.waveMaskMask = waveMaskMask;
        this.waveMotionDirection = waveMotionDirection;
        this.waveMotionExpansion = waveMotionExpansion;
        this.waveMotionFrequency = waveMotionFrequency;
        this.waveMotionLifespan = waveMotionLifespan;
        this.waveMotionOrientation = waveMotionOrientation;
        this.waveMotionReflection = waveMotionReflection;
        this.waveMotionSpin = waveMotionSpin;
        this.waveMotionVelocity = waveMotionVelocity;
        this.waveStrokeColor = waveStrokeColor;
        this.waveStrokeEndWidth = null;
        this.waveStrokeFadeInTime = null;
        this.waveStrokeFadeOutTime = null;
        this.waveStrokeOpacity = waveStrokeOpacity;
        this.waveStrokeProfile = waveStrokeProfile;
        this.waveStrokeStartWidth = null;
        this.waveType = waveType;
    }

    /**
     * Creates options for `CreateRadioWavesOptions` with positional values.
     */
    public CreateRadioWavesOptions(Vector2 producerPoint, Long parametersAreSetAt, Double renderQuality, Long waveType, Double polygonSides, Double polygonCurveSize, Double polygonCurvyness, Boolean polygonStar, Double polygonStarDepth, Integer imageContourSourceLayer, Vector2 imageContourSourceCenter, Long imageContourValueChannel, Boolean imageContourInvertInput, Double imageContourValueThreshold, Double imageContourPreBlur, Double imageContourTolerance, Double imageContourContour, Double waveMaskMask, Double waveMotionFrequency, Double waveMotionExpansion, Double waveMotionOrientation, Double waveMotionDirection, Double waveMotionVelocity, Double waveMotionSpin, Double waveMotionLifespan, Boolean waveMotionReflection, Long waveStrokeProfile, Color4 waveStrokeColor, Double waveStrokeOpacity, Double waveStrokeFadeInTime) {
        this.imageContourContour = imageContourContour;
        this.imageContourInvertInput = imageContourInvertInput;
        this.imageContourPreBlur = imageContourPreBlur;
        this.imageContourSourceCenter = imageContourSourceCenter;
        this.imageContourSourceLayer = imageContourSourceLayer;
        this.imageContourTolerance = imageContourTolerance;
        this.imageContourValueChannel = imageContourValueChannel;
        this.imageContourValueThreshold = imageContourValueThreshold;
        this.parametersAreSetAt = parametersAreSetAt;
        this.polygonCurveSize = polygonCurveSize;
        this.polygonCurvyness = polygonCurvyness;
        this.polygonSides = polygonSides;
        this.polygonStar = polygonStar;
        this.polygonStarDepth = polygonStarDepth;
        this.producerPoint = producerPoint;
        this.renderQuality = renderQuality;
        this.waveMaskMask = waveMaskMask;
        this.waveMotionDirection = waveMotionDirection;
        this.waveMotionExpansion = waveMotionExpansion;
        this.waveMotionFrequency = waveMotionFrequency;
        this.waveMotionLifespan = waveMotionLifespan;
        this.waveMotionOrientation = waveMotionOrientation;
        this.waveMotionReflection = waveMotionReflection;
        this.waveMotionSpin = waveMotionSpin;
        this.waveMotionVelocity = waveMotionVelocity;
        this.waveStrokeColor = waveStrokeColor;
        this.waveStrokeEndWidth = null;
        this.waveStrokeFadeInTime = waveStrokeFadeInTime;
        this.waveStrokeFadeOutTime = null;
        this.waveStrokeOpacity = waveStrokeOpacity;
        this.waveStrokeProfile = waveStrokeProfile;
        this.waveStrokeStartWidth = null;
        this.waveType = waveType;
    }

    /**
     * Creates options for `CreateRadioWavesOptions` with positional values.
     */
    public CreateRadioWavesOptions(Vector2 producerPoint, Long parametersAreSetAt, Double renderQuality, Long waveType, Double polygonSides, Double polygonCurveSize, Double polygonCurvyness, Boolean polygonStar, Double polygonStarDepth, Integer imageContourSourceLayer, Vector2 imageContourSourceCenter, Long imageContourValueChannel, Boolean imageContourInvertInput, Double imageContourValueThreshold, Double imageContourPreBlur, Double imageContourTolerance, Double imageContourContour, Double waveMaskMask, Double waveMotionFrequency, Double waveMotionExpansion, Double waveMotionOrientation, Double waveMotionDirection, Double waveMotionVelocity, Double waveMotionSpin, Double waveMotionLifespan, Boolean waveMotionReflection, Long waveStrokeProfile, Color4 waveStrokeColor, Double waveStrokeOpacity, Double waveStrokeFadeInTime, Double waveStrokeFadeOutTime) {
        this.imageContourContour = imageContourContour;
        this.imageContourInvertInput = imageContourInvertInput;
        this.imageContourPreBlur = imageContourPreBlur;
        this.imageContourSourceCenter = imageContourSourceCenter;
        this.imageContourSourceLayer = imageContourSourceLayer;
        this.imageContourTolerance = imageContourTolerance;
        this.imageContourValueChannel = imageContourValueChannel;
        this.imageContourValueThreshold = imageContourValueThreshold;
        this.parametersAreSetAt = parametersAreSetAt;
        this.polygonCurveSize = polygonCurveSize;
        this.polygonCurvyness = polygonCurvyness;
        this.polygonSides = polygonSides;
        this.polygonStar = polygonStar;
        this.polygonStarDepth = polygonStarDepth;
        this.producerPoint = producerPoint;
        this.renderQuality = renderQuality;
        this.waveMaskMask = waveMaskMask;
        this.waveMotionDirection = waveMotionDirection;
        this.waveMotionExpansion = waveMotionExpansion;
        this.waveMotionFrequency = waveMotionFrequency;
        this.waveMotionLifespan = waveMotionLifespan;
        this.waveMotionOrientation = waveMotionOrientation;
        this.waveMotionReflection = waveMotionReflection;
        this.waveMotionSpin = waveMotionSpin;
        this.waveMotionVelocity = waveMotionVelocity;
        this.waveStrokeColor = waveStrokeColor;
        this.waveStrokeEndWidth = null;
        this.waveStrokeFadeInTime = waveStrokeFadeInTime;
        this.waveStrokeFadeOutTime = waveStrokeFadeOutTime;
        this.waveStrokeOpacity = waveStrokeOpacity;
        this.waveStrokeProfile = waveStrokeProfile;
        this.waveStrokeStartWidth = null;
        this.waveType = waveType;
    }

    /**
     * Creates options for `CreateRadioWavesOptions` with positional values.
     */
    public CreateRadioWavesOptions(Vector2 producerPoint, Long parametersAreSetAt, Double renderQuality, Long waveType, Double polygonSides, Double polygonCurveSize, Double polygonCurvyness, Boolean polygonStar, Double polygonStarDepth, Integer imageContourSourceLayer, Vector2 imageContourSourceCenter, Long imageContourValueChannel, Boolean imageContourInvertInput, Double imageContourValueThreshold, Double imageContourPreBlur, Double imageContourTolerance, Double imageContourContour, Double waveMaskMask, Double waveMotionFrequency, Double waveMotionExpansion, Double waveMotionOrientation, Double waveMotionDirection, Double waveMotionVelocity, Double waveMotionSpin, Double waveMotionLifespan, Boolean waveMotionReflection, Long waveStrokeProfile, Color4 waveStrokeColor, Double waveStrokeOpacity, Double waveStrokeFadeInTime, Double waveStrokeFadeOutTime, Double waveStrokeStartWidth) {
        this.imageContourContour = imageContourContour;
        this.imageContourInvertInput = imageContourInvertInput;
        this.imageContourPreBlur = imageContourPreBlur;
        this.imageContourSourceCenter = imageContourSourceCenter;
        this.imageContourSourceLayer = imageContourSourceLayer;
        this.imageContourTolerance = imageContourTolerance;
        this.imageContourValueChannel = imageContourValueChannel;
        this.imageContourValueThreshold = imageContourValueThreshold;
        this.parametersAreSetAt = parametersAreSetAt;
        this.polygonCurveSize = polygonCurveSize;
        this.polygonCurvyness = polygonCurvyness;
        this.polygonSides = polygonSides;
        this.polygonStar = polygonStar;
        this.polygonStarDepth = polygonStarDepth;
        this.producerPoint = producerPoint;
        this.renderQuality = renderQuality;
        this.waveMaskMask = waveMaskMask;
        this.waveMotionDirection = waveMotionDirection;
        this.waveMotionExpansion = waveMotionExpansion;
        this.waveMotionFrequency = waveMotionFrequency;
        this.waveMotionLifespan = waveMotionLifespan;
        this.waveMotionOrientation = waveMotionOrientation;
        this.waveMotionReflection = waveMotionReflection;
        this.waveMotionSpin = waveMotionSpin;
        this.waveMotionVelocity = waveMotionVelocity;
        this.waveStrokeColor = waveStrokeColor;
        this.waveStrokeEndWidth = null;
        this.waveStrokeFadeInTime = waveStrokeFadeInTime;
        this.waveStrokeFadeOutTime = waveStrokeFadeOutTime;
        this.waveStrokeOpacity = waveStrokeOpacity;
        this.waveStrokeProfile = waveStrokeProfile;
        this.waveStrokeStartWidth = waveStrokeStartWidth;
        this.waveType = waveType;
    }

    /**
     * Creates options for `CreateRadioWavesOptions` with positional values.
     */
    public CreateRadioWavesOptions(Vector2 producerPoint, Long parametersAreSetAt, Double renderQuality, Long waveType, Double polygonSides, Double polygonCurveSize, Double polygonCurvyness, Boolean polygonStar, Double polygonStarDepth, Integer imageContourSourceLayer, Vector2 imageContourSourceCenter, Long imageContourValueChannel, Boolean imageContourInvertInput, Double imageContourValueThreshold, Double imageContourPreBlur, Double imageContourTolerance, Double imageContourContour, Double waveMaskMask, Double waveMotionFrequency, Double waveMotionExpansion, Double waveMotionOrientation, Double waveMotionDirection, Double waveMotionVelocity, Double waveMotionSpin, Double waveMotionLifespan, Boolean waveMotionReflection, Long waveStrokeProfile, Color4 waveStrokeColor, Double waveStrokeOpacity, Double waveStrokeFadeInTime, Double waveStrokeFadeOutTime, Double waveStrokeStartWidth, Double waveStrokeEndWidth) {
        this.imageContourContour = imageContourContour;
        this.imageContourInvertInput = imageContourInvertInput;
        this.imageContourPreBlur = imageContourPreBlur;
        this.imageContourSourceCenter = imageContourSourceCenter;
        this.imageContourSourceLayer = imageContourSourceLayer;
        this.imageContourTolerance = imageContourTolerance;
        this.imageContourValueChannel = imageContourValueChannel;
        this.imageContourValueThreshold = imageContourValueThreshold;
        this.parametersAreSetAt = parametersAreSetAt;
        this.polygonCurveSize = polygonCurveSize;
        this.polygonCurvyness = polygonCurvyness;
        this.polygonSides = polygonSides;
        this.polygonStar = polygonStar;
        this.polygonStarDepth = polygonStarDepth;
        this.producerPoint = producerPoint;
        this.renderQuality = renderQuality;
        this.waveMaskMask = waveMaskMask;
        this.waveMotionDirection = waveMotionDirection;
        this.waveMotionExpansion = waveMotionExpansion;
        this.waveMotionFrequency = waveMotionFrequency;
        this.waveMotionLifespan = waveMotionLifespan;
        this.waveMotionOrientation = waveMotionOrientation;
        this.waveMotionReflection = waveMotionReflection;
        this.waveMotionSpin = waveMotionSpin;
        this.waveMotionVelocity = waveMotionVelocity;
        this.waveStrokeColor = waveStrokeColor;
        this.waveStrokeEndWidth = waveStrokeEndWidth;
        this.waveStrokeFadeInTime = waveStrokeFadeInTime;
        this.waveStrokeFadeOutTime = waveStrokeFadeOutTime;
        this.waveStrokeOpacity = waveStrokeOpacity;
        this.waveStrokeProfile = waveStrokeProfile;
        this.waveStrokeStartWidth = waveStrokeStartWidth;
        this.waveType = waveType;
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
     * Builder for {@link CreateRadioWavesOptions}.
     */
    public static final class Builder {
        private Double imageContourContour;
        private Boolean imageContourInvertInput;
        private Double imageContourPreBlur;
        private Vector2 imageContourSourceCenter;
        private Integer imageContourSourceLayer;
        private Double imageContourTolerance;
        private Long imageContourValueChannel;
        private Double imageContourValueThreshold;
        private Long parametersAreSetAt;
        private Double polygonCurveSize;
        private Double polygonCurvyness;
        private Double polygonSides;
        private Boolean polygonStar;
        private Double polygonStarDepth;
        private Vector2 producerPoint;
        private Double renderQuality;
        private Double waveMaskMask;
        private Double waveMotionDirection;
        private Double waveMotionExpansion;
        private Double waveMotionFrequency;
        private Double waveMotionLifespan;
        private Double waveMotionOrientation;
        private Boolean waveMotionReflection;
        private Double waveMotionSpin;
        private Double waveMotionVelocity;
        private Color4 waveStrokeColor;
        private Double waveStrokeEndWidth;
        private Double waveStrokeFadeInTime;
        private Double waveStrokeFadeOutTime;
        private Double waveStrokeOpacity;
        private Long waveStrokeProfile;
        private Double waveStrokeStartWidth;
        private Long waveType;

        /**
         * Contour [range 0..100].
         */
        public Builder imageContourContour(Double value) {
            this.imageContourContour = value;
            return this;
        }

        /**
         * Invert Input.
         */
        public Builder imageContourInvertInput(Boolean value) {
            this.imageContourInvertInput = value;
            return this;
        }

        /**
         * Pre-Blur [range 0..100].
         */
        public Builder imageContourPreBlur(Double value) {
            this.imageContourPreBlur = value;
            return this;
        }

        /**
         * Source Center.
         */
        public Builder imageContourSourceCenter(Vector2 value) {
            this.imageContourSourceCenter = value;
            return this;
        }

        /**
         * Source Layer.
         */
        public Builder imageContourSourceLayer(Integer value) {
            this.imageContourSourceLayer = value;
            return this;
        }

        /**
         * Tolerance [range 0..100].
         */
        public Builder imageContourTolerance(Double value) {
            this.imageContourTolerance = value;
            return this;
        }

        /**
         * Value Channel (0: Red, 1: Green, 2: Blue, 3: Alpha, 4: Luminance, 5: Hue, 6: Lightness, 7: Saturation).
         */
        public Builder imageContourValueChannel(Long value) {
            this.imageContourValueChannel = value;
            return this;
        }

        /**
         * Value Threshold [range 0..255].
         */
        public Builder imageContourValueThreshold(Double value) {
            this.imageContourValueThreshold = value;
            return this;
        }

        /**
         * Parameters Are Set At (0: Birth, 1: Each Frame).
         */
        public Builder parametersAreSetAt(Long value) {
            this.parametersAreSetAt = value;
            return this;
        }

        /**
         * Curve Size [range 0..100].
         */
        public Builder polygonCurveSize(Double value) {
            this.polygonCurveSize = value;
            return this;
        }

        /**
         * Curvyness [range -100..100].
         */
        public Builder polygonCurvyness(Double value) {
            this.polygonCurvyness = value;
            return this;
        }

        /**
         * Sides [range 3..64].
         */
        public Builder polygonSides(Double value) {
            this.polygonSides = value;
            return this;
        }

        /**
         * Star.
         */
        public Builder polygonStar(Boolean value) {
            this.polygonStar = value;
            return this;
        }

        /**
         * Star Depth [range -1..1].
         */
        public Builder polygonStarDepth(Double value) {
            this.polygonStarDepth = value;
            return this;
        }

        /**
         * Producer Point.
         */
        public Builder producerPoint(Vector2 value) {
            this.producerPoint = value;
            return this;
        }

        /**
         * Render Quality [range 1..10].
         */
        public Builder renderQuality(Double value) {
            this.renderQuality = value;
            return this;
        }

        /**
         * Mask.
         */
        public Builder waveMaskMask(Double value) {
            this.waveMaskMask = value;
            return this;
        }

        /**
         * Direction.
         */
        public Builder waveMotionDirection(Double value) {
            this.waveMotionDirection = value;
            return this;
        }

        /**
         * Expansion [range 0..10000].
         */
        public Builder waveMotionExpansion(Double value) {
            this.waveMotionExpansion = value;
            return this;
        }

        /**
         * Frequency [range 0.01..100].
         */
        public Builder waveMotionFrequency(Double value) {
            this.waveMotionFrequency = value;
            return this;
        }

        /**
         * Lifespan (sec) [range 0.01..100].
         */
        public Builder waveMotionLifespan(Double value) {
            this.waveMotionLifespan = value;
            return this;
        }

        /**
         * Orientation.
         */
        public Builder waveMotionOrientation(Double value) {
            this.waveMotionOrientation = value;
            return this;
        }

        /**
         * Reflection.
         */
        public Builder waveMotionReflection(Boolean value) {
            this.waveMotionReflection = value;
            return this;
        }

        /**
         * Spin [range -3600..3600].
         */
        public Builder waveMotionSpin(Double value) {
            this.waveMotionSpin = value;
            return this;
        }

        /**
         * Velocity [range 0..10000].
         */
        public Builder waveMotionVelocity(Double value) {
            this.waveMotionVelocity = value;
            return this;
        }

        /**
         * Color.
         */
        public Builder waveStrokeColor(Color4 value) {
            this.waveStrokeColor = value;
            return this;
        }

        /**
         * End Width [range 0..1000].
         */
        public Builder waveStrokeEndWidth(Double value) {
            this.waveStrokeEndWidth = value;
            return this;
        }

        /**
         * Fade-in Time [range 0..100].
         */
        public Builder waveStrokeFadeInTime(Double value) {
            this.waveStrokeFadeInTime = value;
            return this;
        }

        /**
         * Fade-out Time [range 0..100].
         */
        public Builder waveStrokeFadeOutTime(Double value) {
            this.waveStrokeFadeOutTime = value;
            return this;
        }

        /**
         * Opacity [range 0..100].
         */
        public Builder waveStrokeOpacity(Double value) {
            this.waveStrokeOpacity = value;
            return this;
        }

        /**
         * Profile (0: Square, 1: Taper Front, 2: Taper Back, 3: Taper Both, 4: Sine, 5: Sawtooth Out, 6: Sawtooth In).
         */
        public Builder waveStrokeProfile(Long value) {
            this.waveStrokeProfile = value;
            return this;
        }

        /**
         * Start Width [range 0..1000].
         */
        public Builder waveStrokeStartWidth(Double value) {
            this.waveStrokeStartWidth = value;
            return this;
        }

        /**
         * Wave Type (0: Polygon, 1: Image Contours, 2: Mask).
         */
        public Builder waveType(Long value) {
            this.waveType = value;
            return this;
        }

        /**
         * Builds the options.
         *
         * @return the built options
         */
        public CreateRadioWavesOptions build() {
            return new CreateRadioWavesOptions(this);
        }
    }
}
