package moe.tochi.osbtk.client;

import moe.tochi.osbtk.model.Color4;
import moe.tochi.osbtk.model.Vector2;
import java.util.List;
import java.util.Map;

/**
 * Request to create the `Path Text` Obsolete effect.
 */
public final class CreatePathTextOptions {
    /**
     * Fade Time [range 0..100].
     */
    public final Double advancedFadeTime;
    /**
     * Baseline Jitter Max [range 0..1000].
     */
    public final Double advancedJitterSettingsBaselineJitterMax;
    /**
     * Kerning Jitter Max [range 0..1000].
     */
    public final Double advancedJitterSettingsKerningJitterMax;
    /**
     * Rotation Jitter Max [range 0..360].
     */
    public final Double advancedJitterSettingsRotationJitterMax;
    /**
     * Scale Jitter Max [range 0..1000].
     */
    public final Double advancedJitterSettingsScaleJitterMax;
    /**
     * Visible Characters [range 0..1024].
     */
    public final Double advancedVisibleCharacters;
    /**
     * Horizontal Scale [range 1..1000].
     */
    public final Double characterHorizontalScale;
    /**
     * Horizontal Shear [range -70..70].
     */
    public final Double characterHorizontalShear;
    /**
     * Kerning.
     */
    public final String characterKerning;
    /**
     * Character Rotation.
     */
    public final Double characterOrientationCharacterRotation;
    /**
     * Character Shear [range -70..70].
     */
    public final Double characterOrientationCharacterShear;
    /**
     * Size [range 0..512].
     */
    public final Double characterSize;
    /**
     * Tracking [range -100..100].
     */
    public final Double characterTracking;
    /**
     * Vertical Scale [range 1..1000].
     */
    public final Double characterVerticalScale;
    /**
     * Composite On Original.
     */
    public final Boolean compositeOnOriginal;
    /**
     * Options (0: Fill Only, 1: Stroke Only, 2: Fill Over Stroke, 3: Stroke Over Fill).
     */
    public final Long fillAndStrokeDisplayOptions;
    /**
     * Fill Color.
     */
    public final Color4 fillAndStrokeFillColor;
    /**
     * Stroke Color.
     */
    public final Color4 fillAndStrokeStrokeColor;
    /**
     * Stroke Width [range 0..50].
     */
    public final Double fillAndStrokeStrokeWidth;
    /**
     * Alignment (0: Left, 1: Right, 2: Center, 3: Force).
     */
    public final Long paragraphAlignment;
    /**
     * Baseline Shift [range -1000..1000].
     */
    public final Double paragraphBaselineShift;
    /**
     * Left Margin [range -10000..10000].
     */
    public final Double paragraphLeftMargin;
    /**
     * Line Spacing [range -1000..1000].
     */
    public final Double paragraphLineSpacing;
    /**
     * Right Margin [range -10000..10000].
     */
    public final Double paragraphRightMargin;
    /**
     * Tangent 1/Circle Point.
     */
    public final Vector2 pathOptionsControlPointsTangent1;
    /**
     * Tangent 2.
     */
    public final Vector2 pathOptionsControlPointsTangent2;
    /**
     * Vertex 1/Circle Center.
     */
    public final Vector2 pathOptionsControlPointsVertex1;
    /**
     * Vertex 2/Line Right.
     */
    public final Vector2 pathOptionsControlPointsVertex2;
    /**
     * Custom Path [range 0..32].
     */
    public final Double pathOptionsCustomPath;
    /**
     * Reverse Path.
     */
    public final Boolean pathOptionsReversePath;
    /**
     * Shape Type (0: Bezier, 1: Circle, 2: Loop, 3: Line).
     */
    public final Long pathOptionsShapeType;
    /**
     * Text.
     */
    public final String text;

    private CreatePathTextOptions(Builder builder) {
        this.advancedFadeTime = builder.advancedFadeTime;
        this.advancedJitterSettingsBaselineJitterMax = builder.advancedJitterSettingsBaselineJitterMax;
        this.advancedJitterSettingsKerningJitterMax = builder.advancedJitterSettingsKerningJitterMax;
        this.advancedJitterSettingsRotationJitterMax = builder.advancedJitterSettingsRotationJitterMax;
        this.advancedJitterSettingsScaleJitterMax = builder.advancedJitterSettingsScaleJitterMax;
        this.advancedVisibleCharacters = builder.advancedVisibleCharacters;
        this.characterHorizontalScale = builder.characterHorizontalScale;
        this.characterHorizontalShear = builder.characterHorizontalShear;
        this.characterKerning = builder.characterKerning;
        this.characterOrientationCharacterRotation = builder.characterOrientationCharacterRotation;
        this.characterOrientationCharacterShear = builder.characterOrientationCharacterShear;
        this.characterSize = builder.characterSize;
        this.characterTracking = builder.characterTracking;
        this.characterVerticalScale = builder.characterVerticalScale;
        this.compositeOnOriginal = builder.compositeOnOriginal;
        this.fillAndStrokeDisplayOptions = builder.fillAndStrokeDisplayOptions;
        this.fillAndStrokeFillColor = builder.fillAndStrokeFillColor;
        this.fillAndStrokeStrokeColor = builder.fillAndStrokeStrokeColor;
        this.fillAndStrokeStrokeWidth = builder.fillAndStrokeStrokeWidth;
        this.paragraphAlignment = builder.paragraphAlignment;
        this.paragraphBaselineShift = builder.paragraphBaselineShift;
        this.paragraphLeftMargin = builder.paragraphLeftMargin;
        this.paragraphLineSpacing = builder.paragraphLineSpacing;
        this.paragraphRightMargin = builder.paragraphRightMargin;
        this.pathOptionsControlPointsTangent1 = builder.pathOptionsControlPointsTangent1;
        this.pathOptionsControlPointsTangent2 = builder.pathOptionsControlPointsTangent2;
        this.pathOptionsControlPointsVertex1 = builder.pathOptionsControlPointsVertex1;
        this.pathOptionsControlPointsVertex2 = builder.pathOptionsControlPointsVertex2;
        this.pathOptionsCustomPath = builder.pathOptionsCustomPath;
        this.pathOptionsReversePath = builder.pathOptionsReversePath;
        this.pathOptionsShapeType = builder.pathOptionsShapeType;
        this.text = builder.text;
    }

    /**
     * Creates options for `CreatePathTextOptions` with positional values.
     */
    public CreatePathTextOptions() {
        this.advancedFadeTime = null;
        this.advancedJitterSettingsBaselineJitterMax = null;
        this.advancedJitterSettingsKerningJitterMax = null;
        this.advancedJitterSettingsRotationJitterMax = null;
        this.advancedJitterSettingsScaleJitterMax = null;
        this.advancedVisibleCharacters = null;
        this.characterHorizontalScale = null;
        this.characterHorizontalShear = null;
        this.characterKerning = null;
        this.characterOrientationCharacterRotation = null;
        this.characterOrientationCharacterShear = null;
        this.characterSize = null;
        this.characterTracking = null;
        this.characterVerticalScale = null;
        this.compositeOnOriginal = null;
        this.fillAndStrokeDisplayOptions = null;
        this.fillAndStrokeFillColor = null;
        this.fillAndStrokeStrokeColor = null;
        this.fillAndStrokeStrokeWidth = null;
        this.paragraphAlignment = null;
        this.paragraphBaselineShift = null;
        this.paragraphLeftMargin = null;
        this.paragraphLineSpacing = null;
        this.paragraphRightMargin = null;
        this.pathOptionsControlPointsTangent1 = null;
        this.pathOptionsControlPointsTangent2 = null;
        this.pathOptionsControlPointsVertex1 = null;
        this.pathOptionsControlPointsVertex2 = null;
        this.pathOptionsCustomPath = null;
        this.pathOptionsReversePath = null;
        this.pathOptionsShapeType = null;
        this.text = null;
    }

    /**
     * Creates options for `CreatePathTextOptions` with positional values.
     */
    public CreatePathTextOptions(String text) {
        this.advancedFadeTime = null;
        this.advancedJitterSettingsBaselineJitterMax = null;
        this.advancedJitterSettingsKerningJitterMax = null;
        this.advancedJitterSettingsRotationJitterMax = null;
        this.advancedJitterSettingsScaleJitterMax = null;
        this.advancedVisibleCharacters = null;
        this.characterHorizontalScale = null;
        this.characterHorizontalShear = null;
        this.characterKerning = null;
        this.characterOrientationCharacterRotation = null;
        this.characterOrientationCharacterShear = null;
        this.characterSize = null;
        this.characterTracking = null;
        this.characterVerticalScale = null;
        this.compositeOnOriginal = null;
        this.fillAndStrokeDisplayOptions = null;
        this.fillAndStrokeFillColor = null;
        this.fillAndStrokeStrokeColor = null;
        this.fillAndStrokeStrokeWidth = null;
        this.paragraphAlignment = null;
        this.paragraphBaselineShift = null;
        this.paragraphLeftMargin = null;
        this.paragraphLineSpacing = null;
        this.paragraphRightMargin = null;
        this.pathOptionsControlPointsTangent1 = null;
        this.pathOptionsControlPointsTangent2 = null;
        this.pathOptionsControlPointsVertex1 = null;
        this.pathOptionsControlPointsVertex2 = null;
        this.pathOptionsCustomPath = null;
        this.pathOptionsReversePath = null;
        this.pathOptionsShapeType = null;
        this.text = text;
    }

    /**
     * Creates options for `CreatePathTextOptions` with positional values.
     */
    public CreatePathTextOptions(String text, Long pathOptionsShapeType) {
        this.advancedFadeTime = null;
        this.advancedJitterSettingsBaselineJitterMax = null;
        this.advancedJitterSettingsKerningJitterMax = null;
        this.advancedJitterSettingsRotationJitterMax = null;
        this.advancedJitterSettingsScaleJitterMax = null;
        this.advancedVisibleCharacters = null;
        this.characterHorizontalScale = null;
        this.characterHorizontalShear = null;
        this.characterKerning = null;
        this.characterOrientationCharacterRotation = null;
        this.characterOrientationCharacterShear = null;
        this.characterSize = null;
        this.characterTracking = null;
        this.characterVerticalScale = null;
        this.compositeOnOriginal = null;
        this.fillAndStrokeDisplayOptions = null;
        this.fillAndStrokeFillColor = null;
        this.fillAndStrokeStrokeColor = null;
        this.fillAndStrokeStrokeWidth = null;
        this.paragraphAlignment = null;
        this.paragraphBaselineShift = null;
        this.paragraphLeftMargin = null;
        this.paragraphLineSpacing = null;
        this.paragraphRightMargin = null;
        this.pathOptionsControlPointsTangent1 = null;
        this.pathOptionsControlPointsTangent2 = null;
        this.pathOptionsControlPointsVertex1 = null;
        this.pathOptionsControlPointsVertex2 = null;
        this.pathOptionsCustomPath = null;
        this.pathOptionsReversePath = null;
        this.pathOptionsShapeType = pathOptionsShapeType;
        this.text = text;
    }

    /**
     * Creates options for `CreatePathTextOptions` with positional values.
     */
    public CreatePathTextOptions(String text, Long pathOptionsShapeType, Vector2 pathOptionsControlPointsTangent1) {
        this.advancedFadeTime = null;
        this.advancedJitterSettingsBaselineJitterMax = null;
        this.advancedJitterSettingsKerningJitterMax = null;
        this.advancedJitterSettingsRotationJitterMax = null;
        this.advancedJitterSettingsScaleJitterMax = null;
        this.advancedVisibleCharacters = null;
        this.characterHorizontalScale = null;
        this.characterHorizontalShear = null;
        this.characterKerning = null;
        this.characterOrientationCharacterRotation = null;
        this.characterOrientationCharacterShear = null;
        this.characterSize = null;
        this.characterTracking = null;
        this.characterVerticalScale = null;
        this.compositeOnOriginal = null;
        this.fillAndStrokeDisplayOptions = null;
        this.fillAndStrokeFillColor = null;
        this.fillAndStrokeStrokeColor = null;
        this.fillAndStrokeStrokeWidth = null;
        this.paragraphAlignment = null;
        this.paragraphBaselineShift = null;
        this.paragraphLeftMargin = null;
        this.paragraphLineSpacing = null;
        this.paragraphRightMargin = null;
        this.pathOptionsControlPointsTangent1 = pathOptionsControlPointsTangent1;
        this.pathOptionsControlPointsTangent2 = null;
        this.pathOptionsControlPointsVertex1 = null;
        this.pathOptionsControlPointsVertex2 = null;
        this.pathOptionsCustomPath = null;
        this.pathOptionsReversePath = null;
        this.pathOptionsShapeType = pathOptionsShapeType;
        this.text = text;
    }

    /**
     * Creates options for `CreatePathTextOptions` with positional values.
     */
    public CreatePathTextOptions(String text, Long pathOptionsShapeType, Vector2 pathOptionsControlPointsTangent1, Vector2 pathOptionsControlPointsVertex1) {
        this.advancedFadeTime = null;
        this.advancedJitterSettingsBaselineJitterMax = null;
        this.advancedJitterSettingsKerningJitterMax = null;
        this.advancedJitterSettingsRotationJitterMax = null;
        this.advancedJitterSettingsScaleJitterMax = null;
        this.advancedVisibleCharacters = null;
        this.characterHorizontalScale = null;
        this.characterHorizontalShear = null;
        this.characterKerning = null;
        this.characterOrientationCharacterRotation = null;
        this.characterOrientationCharacterShear = null;
        this.characterSize = null;
        this.characterTracking = null;
        this.characterVerticalScale = null;
        this.compositeOnOriginal = null;
        this.fillAndStrokeDisplayOptions = null;
        this.fillAndStrokeFillColor = null;
        this.fillAndStrokeStrokeColor = null;
        this.fillAndStrokeStrokeWidth = null;
        this.paragraphAlignment = null;
        this.paragraphBaselineShift = null;
        this.paragraphLeftMargin = null;
        this.paragraphLineSpacing = null;
        this.paragraphRightMargin = null;
        this.pathOptionsControlPointsTangent1 = pathOptionsControlPointsTangent1;
        this.pathOptionsControlPointsTangent2 = null;
        this.pathOptionsControlPointsVertex1 = pathOptionsControlPointsVertex1;
        this.pathOptionsControlPointsVertex2 = null;
        this.pathOptionsCustomPath = null;
        this.pathOptionsReversePath = null;
        this.pathOptionsShapeType = pathOptionsShapeType;
        this.text = text;
    }

    /**
     * Creates options for `CreatePathTextOptions` with positional values.
     */
    public CreatePathTextOptions(String text, Long pathOptionsShapeType, Vector2 pathOptionsControlPointsTangent1, Vector2 pathOptionsControlPointsVertex1, Vector2 pathOptionsControlPointsTangent2) {
        this.advancedFadeTime = null;
        this.advancedJitterSettingsBaselineJitterMax = null;
        this.advancedJitterSettingsKerningJitterMax = null;
        this.advancedJitterSettingsRotationJitterMax = null;
        this.advancedJitterSettingsScaleJitterMax = null;
        this.advancedVisibleCharacters = null;
        this.characterHorizontalScale = null;
        this.characterHorizontalShear = null;
        this.characterKerning = null;
        this.characterOrientationCharacterRotation = null;
        this.characterOrientationCharacterShear = null;
        this.characterSize = null;
        this.characterTracking = null;
        this.characterVerticalScale = null;
        this.compositeOnOriginal = null;
        this.fillAndStrokeDisplayOptions = null;
        this.fillAndStrokeFillColor = null;
        this.fillAndStrokeStrokeColor = null;
        this.fillAndStrokeStrokeWidth = null;
        this.paragraphAlignment = null;
        this.paragraphBaselineShift = null;
        this.paragraphLeftMargin = null;
        this.paragraphLineSpacing = null;
        this.paragraphRightMargin = null;
        this.pathOptionsControlPointsTangent1 = pathOptionsControlPointsTangent1;
        this.pathOptionsControlPointsTangent2 = pathOptionsControlPointsTangent2;
        this.pathOptionsControlPointsVertex1 = pathOptionsControlPointsVertex1;
        this.pathOptionsControlPointsVertex2 = null;
        this.pathOptionsCustomPath = null;
        this.pathOptionsReversePath = null;
        this.pathOptionsShapeType = pathOptionsShapeType;
        this.text = text;
    }

    /**
     * Creates options for `CreatePathTextOptions` with positional values.
     */
    public CreatePathTextOptions(String text, Long pathOptionsShapeType, Vector2 pathOptionsControlPointsTangent1, Vector2 pathOptionsControlPointsVertex1, Vector2 pathOptionsControlPointsTangent2, Vector2 pathOptionsControlPointsVertex2) {
        this.advancedFadeTime = null;
        this.advancedJitterSettingsBaselineJitterMax = null;
        this.advancedJitterSettingsKerningJitterMax = null;
        this.advancedJitterSettingsRotationJitterMax = null;
        this.advancedJitterSettingsScaleJitterMax = null;
        this.advancedVisibleCharacters = null;
        this.characterHorizontalScale = null;
        this.characterHorizontalShear = null;
        this.characterKerning = null;
        this.characterOrientationCharacterRotation = null;
        this.characterOrientationCharacterShear = null;
        this.characterSize = null;
        this.characterTracking = null;
        this.characterVerticalScale = null;
        this.compositeOnOriginal = null;
        this.fillAndStrokeDisplayOptions = null;
        this.fillAndStrokeFillColor = null;
        this.fillAndStrokeStrokeColor = null;
        this.fillAndStrokeStrokeWidth = null;
        this.paragraphAlignment = null;
        this.paragraphBaselineShift = null;
        this.paragraphLeftMargin = null;
        this.paragraphLineSpacing = null;
        this.paragraphRightMargin = null;
        this.pathOptionsControlPointsTangent1 = pathOptionsControlPointsTangent1;
        this.pathOptionsControlPointsTangent2 = pathOptionsControlPointsTangent2;
        this.pathOptionsControlPointsVertex1 = pathOptionsControlPointsVertex1;
        this.pathOptionsControlPointsVertex2 = pathOptionsControlPointsVertex2;
        this.pathOptionsCustomPath = null;
        this.pathOptionsReversePath = null;
        this.pathOptionsShapeType = pathOptionsShapeType;
        this.text = text;
    }

    /**
     * Creates options for `CreatePathTextOptions` with positional values.
     */
    public CreatePathTextOptions(String text, Long pathOptionsShapeType, Vector2 pathOptionsControlPointsTangent1, Vector2 pathOptionsControlPointsVertex1, Vector2 pathOptionsControlPointsTangent2, Vector2 pathOptionsControlPointsVertex2, Double pathOptionsCustomPath) {
        this.advancedFadeTime = null;
        this.advancedJitterSettingsBaselineJitterMax = null;
        this.advancedJitterSettingsKerningJitterMax = null;
        this.advancedJitterSettingsRotationJitterMax = null;
        this.advancedJitterSettingsScaleJitterMax = null;
        this.advancedVisibleCharacters = null;
        this.characterHorizontalScale = null;
        this.characterHorizontalShear = null;
        this.characterKerning = null;
        this.characterOrientationCharacterRotation = null;
        this.characterOrientationCharacterShear = null;
        this.characterSize = null;
        this.characterTracking = null;
        this.characterVerticalScale = null;
        this.compositeOnOriginal = null;
        this.fillAndStrokeDisplayOptions = null;
        this.fillAndStrokeFillColor = null;
        this.fillAndStrokeStrokeColor = null;
        this.fillAndStrokeStrokeWidth = null;
        this.paragraphAlignment = null;
        this.paragraphBaselineShift = null;
        this.paragraphLeftMargin = null;
        this.paragraphLineSpacing = null;
        this.paragraphRightMargin = null;
        this.pathOptionsControlPointsTangent1 = pathOptionsControlPointsTangent1;
        this.pathOptionsControlPointsTangent2 = pathOptionsControlPointsTangent2;
        this.pathOptionsControlPointsVertex1 = pathOptionsControlPointsVertex1;
        this.pathOptionsControlPointsVertex2 = pathOptionsControlPointsVertex2;
        this.pathOptionsCustomPath = pathOptionsCustomPath;
        this.pathOptionsReversePath = null;
        this.pathOptionsShapeType = pathOptionsShapeType;
        this.text = text;
    }

    /**
     * Creates options for `CreatePathTextOptions` with positional values.
     */
    public CreatePathTextOptions(String text, Long pathOptionsShapeType, Vector2 pathOptionsControlPointsTangent1, Vector2 pathOptionsControlPointsVertex1, Vector2 pathOptionsControlPointsTangent2, Vector2 pathOptionsControlPointsVertex2, Double pathOptionsCustomPath, Boolean pathOptionsReversePath) {
        this.advancedFadeTime = null;
        this.advancedJitterSettingsBaselineJitterMax = null;
        this.advancedJitterSettingsKerningJitterMax = null;
        this.advancedJitterSettingsRotationJitterMax = null;
        this.advancedJitterSettingsScaleJitterMax = null;
        this.advancedVisibleCharacters = null;
        this.characterHorizontalScale = null;
        this.characterHorizontalShear = null;
        this.characterKerning = null;
        this.characterOrientationCharacterRotation = null;
        this.characterOrientationCharacterShear = null;
        this.characterSize = null;
        this.characterTracking = null;
        this.characterVerticalScale = null;
        this.compositeOnOriginal = null;
        this.fillAndStrokeDisplayOptions = null;
        this.fillAndStrokeFillColor = null;
        this.fillAndStrokeStrokeColor = null;
        this.fillAndStrokeStrokeWidth = null;
        this.paragraphAlignment = null;
        this.paragraphBaselineShift = null;
        this.paragraphLeftMargin = null;
        this.paragraphLineSpacing = null;
        this.paragraphRightMargin = null;
        this.pathOptionsControlPointsTangent1 = pathOptionsControlPointsTangent1;
        this.pathOptionsControlPointsTangent2 = pathOptionsControlPointsTangent2;
        this.pathOptionsControlPointsVertex1 = pathOptionsControlPointsVertex1;
        this.pathOptionsControlPointsVertex2 = pathOptionsControlPointsVertex2;
        this.pathOptionsCustomPath = pathOptionsCustomPath;
        this.pathOptionsReversePath = pathOptionsReversePath;
        this.pathOptionsShapeType = pathOptionsShapeType;
        this.text = text;
    }

    /**
     * Creates options for `CreatePathTextOptions` with positional values.
     */
    public CreatePathTextOptions(String text, Long pathOptionsShapeType, Vector2 pathOptionsControlPointsTangent1, Vector2 pathOptionsControlPointsVertex1, Vector2 pathOptionsControlPointsTangent2, Vector2 pathOptionsControlPointsVertex2, Double pathOptionsCustomPath, Boolean pathOptionsReversePath, Long fillAndStrokeDisplayOptions) {
        this.advancedFadeTime = null;
        this.advancedJitterSettingsBaselineJitterMax = null;
        this.advancedJitterSettingsKerningJitterMax = null;
        this.advancedJitterSettingsRotationJitterMax = null;
        this.advancedJitterSettingsScaleJitterMax = null;
        this.advancedVisibleCharacters = null;
        this.characterHorizontalScale = null;
        this.characterHorizontalShear = null;
        this.characterKerning = null;
        this.characterOrientationCharacterRotation = null;
        this.characterOrientationCharacterShear = null;
        this.characterSize = null;
        this.characterTracking = null;
        this.characterVerticalScale = null;
        this.compositeOnOriginal = null;
        this.fillAndStrokeDisplayOptions = fillAndStrokeDisplayOptions;
        this.fillAndStrokeFillColor = null;
        this.fillAndStrokeStrokeColor = null;
        this.fillAndStrokeStrokeWidth = null;
        this.paragraphAlignment = null;
        this.paragraphBaselineShift = null;
        this.paragraphLeftMargin = null;
        this.paragraphLineSpacing = null;
        this.paragraphRightMargin = null;
        this.pathOptionsControlPointsTangent1 = pathOptionsControlPointsTangent1;
        this.pathOptionsControlPointsTangent2 = pathOptionsControlPointsTangent2;
        this.pathOptionsControlPointsVertex1 = pathOptionsControlPointsVertex1;
        this.pathOptionsControlPointsVertex2 = pathOptionsControlPointsVertex2;
        this.pathOptionsCustomPath = pathOptionsCustomPath;
        this.pathOptionsReversePath = pathOptionsReversePath;
        this.pathOptionsShapeType = pathOptionsShapeType;
        this.text = text;
    }

    /**
     * Creates options for `CreatePathTextOptions` with positional values.
     */
    public CreatePathTextOptions(String text, Long pathOptionsShapeType, Vector2 pathOptionsControlPointsTangent1, Vector2 pathOptionsControlPointsVertex1, Vector2 pathOptionsControlPointsTangent2, Vector2 pathOptionsControlPointsVertex2, Double pathOptionsCustomPath, Boolean pathOptionsReversePath, Long fillAndStrokeDisplayOptions, Color4 fillAndStrokeFillColor) {
        this.advancedFadeTime = null;
        this.advancedJitterSettingsBaselineJitterMax = null;
        this.advancedJitterSettingsKerningJitterMax = null;
        this.advancedJitterSettingsRotationJitterMax = null;
        this.advancedJitterSettingsScaleJitterMax = null;
        this.advancedVisibleCharacters = null;
        this.characterHorizontalScale = null;
        this.characterHorizontalShear = null;
        this.characterKerning = null;
        this.characterOrientationCharacterRotation = null;
        this.characterOrientationCharacterShear = null;
        this.characterSize = null;
        this.characterTracking = null;
        this.characterVerticalScale = null;
        this.compositeOnOriginal = null;
        this.fillAndStrokeDisplayOptions = fillAndStrokeDisplayOptions;
        this.fillAndStrokeFillColor = fillAndStrokeFillColor;
        this.fillAndStrokeStrokeColor = null;
        this.fillAndStrokeStrokeWidth = null;
        this.paragraphAlignment = null;
        this.paragraphBaselineShift = null;
        this.paragraphLeftMargin = null;
        this.paragraphLineSpacing = null;
        this.paragraphRightMargin = null;
        this.pathOptionsControlPointsTangent1 = pathOptionsControlPointsTangent1;
        this.pathOptionsControlPointsTangent2 = pathOptionsControlPointsTangent2;
        this.pathOptionsControlPointsVertex1 = pathOptionsControlPointsVertex1;
        this.pathOptionsControlPointsVertex2 = pathOptionsControlPointsVertex2;
        this.pathOptionsCustomPath = pathOptionsCustomPath;
        this.pathOptionsReversePath = pathOptionsReversePath;
        this.pathOptionsShapeType = pathOptionsShapeType;
        this.text = text;
    }

    /**
     * Creates options for `CreatePathTextOptions` with positional values.
     */
    public CreatePathTextOptions(String text, Long pathOptionsShapeType, Vector2 pathOptionsControlPointsTangent1, Vector2 pathOptionsControlPointsVertex1, Vector2 pathOptionsControlPointsTangent2, Vector2 pathOptionsControlPointsVertex2, Double pathOptionsCustomPath, Boolean pathOptionsReversePath, Long fillAndStrokeDisplayOptions, Color4 fillAndStrokeFillColor, Color4 fillAndStrokeStrokeColor) {
        this.advancedFadeTime = null;
        this.advancedJitterSettingsBaselineJitterMax = null;
        this.advancedJitterSettingsKerningJitterMax = null;
        this.advancedJitterSettingsRotationJitterMax = null;
        this.advancedJitterSettingsScaleJitterMax = null;
        this.advancedVisibleCharacters = null;
        this.characterHorizontalScale = null;
        this.characterHorizontalShear = null;
        this.characterKerning = null;
        this.characterOrientationCharacterRotation = null;
        this.characterOrientationCharacterShear = null;
        this.characterSize = null;
        this.characterTracking = null;
        this.characterVerticalScale = null;
        this.compositeOnOriginal = null;
        this.fillAndStrokeDisplayOptions = fillAndStrokeDisplayOptions;
        this.fillAndStrokeFillColor = fillAndStrokeFillColor;
        this.fillAndStrokeStrokeColor = fillAndStrokeStrokeColor;
        this.fillAndStrokeStrokeWidth = null;
        this.paragraphAlignment = null;
        this.paragraphBaselineShift = null;
        this.paragraphLeftMargin = null;
        this.paragraphLineSpacing = null;
        this.paragraphRightMargin = null;
        this.pathOptionsControlPointsTangent1 = pathOptionsControlPointsTangent1;
        this.pathOptionsControlPointsTangent2 = pathOptionsControlPointsTangent2;
        this.pathOptionsControlPointsVertex1 = pathOptionsControlPointsVertex1;
        this.pathOptionsControlPointsVertex2 = pathOptionsControlPointsVertex2;
        this.pathOptionsCustomPath = pathOptionsCustomPath;
        this.pathOptionsReversePath = pathOptionsReversePath;
        this.pathOptionsShapeType = pathOptionsShapeType;
        this.text = text;
    }

    /**
     * Creates options for `CreatePathTextOptions` with positional values.
     */
    public CreatePathTextOptions(String text, Long pathOptionsShapeType, Vector2 pathOptionsControlPointsTangent1, Vector2 pathOptionsControlPointsVertex1, Vector2 pathOptionsControlPointsTangent2, Vector2 pathOptionsControlPointsVertex2, Double pathOptionsCustomPath, Boolean pathOptionsReversePath, Long fillAndStrokeDisplayOptions, Color4 fillAndStrokeFillColor, Color4 fillAndStrokeStrokeColor, Double fillAndStrokeStrokeWidth) {
        this.advancedFadeTime = null;
        this.advancedJitterSettingsBaselineJitterMax = null;
        this.advancedJitterSettingsKerningJitterMax = null;
        this.advancedJitterSettingsRotationJitterMax = null;
        this.advancedJitterSettingsScaleJitterMax = null;
        this.advancedVisibleCharacters = null;
        this.characterHorizontalScale = null;
        this.characterHorizontalShear = null;
        this.characterKerning = null;
        this.characterOrientationCharacterRotation = null;
        this.characterOrientationCharacterShear = null;
        this.characterSize = null;
        this.characterTracking = null;
        this.characterVerticalScale = null;
        this.compositeOnOriginal = null;
        this.fillAndStrokeDisplayOptions = fillAndStrokeDisplayOptions;
        this.fillAndStrokeFillColor = fillAndStrokeFillColor;
        this.fillAndStrokeStrokeColor = fillAndStrokeStrokeColor;
        this.fillAndStrokeStrokeWidth = fillAndStrokeStrokeWidth;
        this.paragraphAlignment = null;
        this.paragraphBaselineShift = null;
        this.paragraphLeftMargin = null;
        this.paragraphLineSpacing = null;
        this.paragraphRightMargin = null;
        this.pathOptionsControlPointsTangent1 = pathOptionsControlPointsTangent1;
        this.pathOptionsControlPointsTangent2 = pathOptionsControlPointsTangent2;
        this.pathOptionsControlPointsVertex1 = pathOptionsControlPointsVertex1;
        this.pathOptionsControlPointsVertex2 = pathOptionsControlPointsVertex2;
        this.pathOptionsCustomPath = pathOptionsCustomPath;
        this.pathOptionsReversePath = pathOptionsReversePath;
        this.pathOptionsShapeType = pathOptionsShapeType;
        this.text = text;
    }

    /**
     * Creates options for `CreatePathTextOptions` with positional values.
     */
    public CreatePathTextOptions(String text, Long pathOptionsShapeType, Vector2 pathOptionsControlPointsTangent1, Vector2 pathOptionsControlPointsVertex1, Vector2 pathOptionsControlPointsTangent2, Vector2 pathOptionsControlPointsVertex2, Double pathOptionsCustomPath, Boolean pathOptionsReversePath, Long fillAndStrokeDisplayOptions, Color4 fillAndStrokeFillColor, Color4 fillAndStrokeStrokeColor, Double fillAndStrokeStrokeWidth, Double characterSize) {
        this.advancedFadeTime = null;
        this.advancedJitterSettingsBaselineJitterMax = null;
        this.advancedJitterSettingsKerningJitterMax = null;
        this.advancedJitterSettingsRotationJitterMax = null;
        this.advancedJitterSettingsScaleJitterMax = null;
        this.advancedVisibleCharacters = null;
        this.characterHorizontalScale = null;
        this.characterHorizontalShear = null;
        this.characterKerning = null;
        this.characterOrientationCharacterRotation = null;
        this.characterOrientationCharacterShear = null;
        this.characterSize = characterSize;
        this.characterTracking = null;
        this.characterVerticalScale = null;
        this.compositeOnOriginal = null;
        this.fillAndStrokeDisplayOptions = fillAndStrokeDisplayOptions;
        this.fillAndStrokeFillColor = fillAndStrokeFillColor;
        this.fillAndStrokeStrokeColor = fillAndStrokeStrokeColor;
        this.fillAndStrokeStrokeWidth = fillAndStrokeStrokeWidth;
        this.paragraphAlignment = null;
        this.paragraphBaselineShift = null;
        this.paragraphLeftMargin = null;
        this.paragraphLineSpacing = null;
        this.paragraphRightMargin = null;
        this.pathOptionsControlPointsTangent1 = pathOptionsControlPointsTangent1;
        this.pathOptionsControlPointsTangent2 = pathOptionsControlPointsTangent2;
        this.pathOptionsControlPointsVertex1 = pathOptionsControlPointsVertex1;
        this.pathOptionsControlPointsVertex2 = pathOptionsControlPointsVertex2;
        this.pathOptionsCustomPath = pathOptionsCustomPath;
        this.pathOptionsReversePath = pathOptionsReversePath;
        this.pathOptionsShapeType = pathOptionsShapeType;
        this.text = text;
    }

    /**
     * Creates options for `CreatePathTextOptions` with positional values.
     */
    public CreatePathTextOptions(String text, Long pathOptionsShapeType, Vector2 pathOptionsControlPointsTangent1, Vector2 pathOptionsControlPointsVertex1, Vector2 pathOptionsControlPointsTangent2, Vector2 pathOptionsControlPointsVertex2, Double pathOptionsCustomPath, Boolean pathOptionsReversePath, Long fillAndStrokeDisplayOptions, Color4 fillAndStrokeFillColor, Color4 fillAndStrokeStrokeColor, Double fillAndStrokeStrokeWidth, Double characterSize, Double characterTracking) {
        this.advancedFadeTime = null;
        this.advancedJitterSettingsBaselineJitterMax = null;
        this.advancedJitterSettingsKerningJitterMax = null;
        this.advancedJitterSettingsRotationJitterMax = null;
        this.advancedJitterSettingsScaleJitterMax = null;
        this.advancedVisibleCharacters = null;
        this.characterHorizontalScale = null;
        this.characterHorizontalShear = null;
        this.characterKerning = null;
        this.characterOrientationCharacterRotation = null;
        this.characterOrientationCharacterShear = null;
        this.characterSize = characterSize;
        this.characterTracking = characterTracking;
        this.characterVerticalScale = null;
        this.compositeOnOriginal = null;
        this.fillAndStrokeDisplayOptions = fillAndStrokeDisplayOptions;
        this.fillAndStrokeFillColor = fillAndStrokeFillColor;
        this.fillAndStrokeStrokeColor = fillAndStrokeStrokeColor;
        this.fillAndStrokeStrokeWidth = fillAndStrokeStrokeWidth;
        this.paragraphAlignment = null;
        this.paragraphBaselineShift = null;
        this.paragraphLeftMargin = null;
        this.paragraphLineSpacing = null;
        this.paragraphRightMargin = null;
        this.pathOptionsControlPointsTangent1 = pathOptionsControlPointsTangent1;
        this.pathOptionsControlPointsTangent2 = pathOptionsControlPointsTangent2;
        this.pathOptionsControlPointsVertex1 = pathOptionsControlPointsVertex1;
        this.pathOptionsControlPointsVertex2 = pathOptionsControlPointsVertex2;
        this.pathOptionsCustomPath = pathOptionsCustomPath;
        this.pathOptionsReversePath = pathOptionsReversePath;
        this.pathOptionsShapeType = pathOptionsShapeType;
        this.text = text;
    }

    /**
     * Creates options for `CreatePathTextOptions` with positional values.
     */
    public CreatePathTextOptions(String text, Long pathOptionsShapeType, Vector2 pathOptionsControlPointsTangent1, Vector2 pathOptionsControlPointsVertex1, Vector2 pathOptionsControlPointsTangent2, Vector2 pathOptionsControlPointsVertex2, Double pathOptionsCustomPath, Boolean pathOptionsReversePath, Long fillAndStrokeDisplayOptions, Color4 fillAndStrokeFillColor, Color4 fillAndStrokeStrokeColor, Double fillAndStrokeStrokeWidth, Double characterSize, Double characterTracking, String characterKerning) {
        this.advancedFadeTime = null;
        this.advancedJitterSettingsBaselineJitterMax = null;
        this.advancedJitterSettingsKerningJitterMax = null;
        this.advancedJitterSettingsRotationJitterMax = null;
        this.advancedJitterSettingsScaleJitterMax = null;
        this.advancedVisibleCharacters = null;
        this.characterHorizontalScale = null;
        this.characterHorizontalShear = null;
        this.characterKerning = characterKerning;
        this.characterOrientationCharacterRotation = null;
        this.characterOrientationCharacterShear = null;
        this.characterSize = characterSize;
        this.characterTracking = characterTracking;
        this.characterVerticalScale = null;
        this.compositeOnOriginal = null;
        this.fillAndStrokeDisplayOptions = fillAndStrokeDisplayOptions;
        this.fillAndStrokeFillColor = fillAndStrokeFillColor;
        this.fillAndStrokeStrokeColor = fillAndStrokeStrokeColor;
        this.fillAndStrokeStrokeWidth = fillAndStrokeStrokeWidth;
        this.paragraphAlignment = null;
        this.paragraphBaselineShift = null;
        this.paragraphLeftMargin = null;
        this.paragraphLineSpacing = null;
        this.paragraphRightMargin = null;
        this.pathOptionsControlPointsTangent1 = pathOptionsControlPointsTangent1;
        this.pathOptionsControlPointsTangent2 = pathOptionsControlPointsTangent2;
        this.pathOptionsControlPointsVertex1 = pathOptionsControlPointsVertex1;
        this.pathOptionsControlPointsVertex2 = pathOptionsControlPointsVertex2;
        this.pathOptionsCustomPath = pathOptionsCustomPath;
        this.pathOptionsReversePath = pathOptionsReversePath;
        this.pathOptionsShapeType = pathOptionsShapeType;
        this.text = text;
    }

    /**
     * Creates options for `CreatePathTextOptions` with positional values.
     */
    public CreatePathTextOptions(String text, Long pathOptionsShapeType, Vector2 pathOptionsControlPointsTangent1, Vector2 pathOptionsControlPointsVertex1, Vector2 pathOptionsControlPointsTangent2, Vector2 pathOptionsControlPointsVertex2, Double pathOptionsCustomPath, Boolean pathOptionsReversePath, Long fillAndStrokeDisplayOptions, Color4 fillAndStrokeFillColor, Color4 fillAndStrokeStrokeColor, Double fillAndStrokeStrokeWidth, Double characterSize, Double characterTracking, String characterKerning, Double characterOrientationCharacterRotation) {
        this.advancedFadeTime = null;
        this.advancedJitterSettingsBaselineJitterMax = null;
        this.advancedJitterSettingsKerningJitterMax = null;
        this.advancedJitterSettingsRotationJitterMax = null;
        this.advancedJitterSettingsScaleJitterMax = null;
        this.advancedVisibleCharacters = null;
        this.characterHorizontalScale = null;
        this.characterHorizontalShear = null;
        this.characterKerning = characterKerning;
        this.characterOrientationCharacterRotation = characterOrientationCharacterRotation;
        this.characterOrientationCharacterShear = null;
        this.characterSize = characterSize;
        this.characterTracking = characterTracking;
        this.characterVerticalScale = null;
        this.compositeOnOriginal = null;
        this.fillAndStrokeDisplayOptions = fillAndStrokeDisplayOptions;
        this.fillAndStrokeFillColor = fillAndStrokeFillColor;
        this.fillAndStrokeStrokeColor = fillAndStrokeStrokeColor;
        this.fillAndStrokeStrokeWidth = fillAndStrokeStrokeWidth;
        this.paragraphAlignment = null;
        this.paragraphBaselineShift = null;
        this.paragraphLeftMargin = null;
        this.paragraphLineSpacing = null;
        this.paragraphRightMargin = null;
        this.pathOptionsControlPointsTangent1 = pathOptionsControlPointsTangent1;
        this.pathOptionsControlPointsTangent2 = pathOptionsControlPointsTangent2;
        this.pathOptionsControlPointsVertex1 = pathOptionsControlPointsVertex1;
        this.pathOptionsControlPointsVertex2 = pathOptionsControlPointsVertex2;
        this.pathOptionsCustomPath = pathOptionsCustomPath;
        this.pathOptionsReversePath = pathOptionsReversePath;
        this.pathOptionsShapeType = pathOptionsShapeType;
        this.text = text;
    }

    /**
     * Creates options for `CreatePathTextOptions` with positional values.
     */
    public CreatePathTextOptions(String text, Long pathOptionsShapeType, Vector2 pathOptionsControlPointsTangent1, Vector2 pathOptionsControlPointsVertex1, Vector2 pathOptionsControlPointsTangent2, Vector2 pathOptionsControlPointsVertex2, Double pathOptionsCustomPath, Boolean pathOptionsReversePath, Long fillAndStrokeDisplayOptions, Color4 fillAndStrokeFillColor, Color4 fillAndStrokeStrokeColor, Double fillAndStrokeStrokeWidth, Double characterSize, Double characterTracking, String characterKerning, Double characterOrientationCharacterRotation, Double characterOrientationCharacterShear) {
        this.advancedFadeTime = null;
        this.advancedJitterSettingsBaselineJitterMax = null;
        this.advancedJitterSettingsKerningJitterMax = null;
        this.advancedJitterSettingsRotationJitterMax = null;
        this.advancedJitterSettingsScaleJitterMax = null;
        this.advancedVisibleCharacters = null;
        this.characterHorizontalScale = null;
        this.characterHorizontalShear = null;
        this.characterKerning = characterKerning;
        this.characterOrientationCharacterRotation = characterOrientationCharacterRotation;
        this.characterOrientationCharacterShear = characterOrientationCharacterShear;
        this.characterSize = characterSize;
        this.characterTracking = characterTracking;
        this.characterVerticalScale = null;
        this.compositeOnOriginal = null;
        this.fillAndStrokeDisplayOptions = fillAndStrokeDisplayOptions;
        this.fillAndStrokeFillColor = fillAndStrokeFillColor;
        this.fillAndStrokeStrokeColor = fillAndStrokeStrokeColor;
        this.fillAndStrokeStrokeWidth = fillAndStrokeStrokeWidth;
        this.paragraphAlignment = null;
        this.paragraphBaselineShift = null;
        this.paragraphLeftMargin = null;
        this.paragraphLineSpacing = null;
        this.paragraphRightMargin = null;
        this.pathOptionsControlPointsTangent1 = pathOptionsControlPointsTangent1;
        this.pathOptionsControlPointsTangent2 = pathOptionsControlPointsTangent2;
        this.pathOptionsControlPointsVertex1 = pathOptionsControlPointsVertex1;
        this.pathOptionsControlPointsVertex2 = pathOptionsControlPointsVertex2;
        this.pathOptionsCustomPath = pathOptionsCustomPath;
        this.pathOptionsReversePath = pathOptionsReversePath;
        this.pathOptionsShapeType = pathOptionsShapeType;
        this.text = text;
    }

    /**
     * Creates options for `CreatePathTextOptions` with positional values.
     */
    public CreatePathTextOptions(String text, Long pathOptionsShapeType, Vector2 pathOptionsControlPointsTangent1, Vector2 pathOptionsControlPointsVertex1, Vector2 pathOptionsControlPointsTangent2, Vector2 pathOptionsControlPointsVertex2, Double pathOptionsCustomPath, Boolean pathOptionsReversePath, Long fillAndStrokeDisplayOptions, Color4 fillAndStrokeFillColor, Color4 fillAndStrokeStrokeColor, Double fillAndStrokeStrokeWidth, Double characterSize, Double characterTracking, String characterKerning, Double characterOrientationCharacterRotation, Double characterOrientationCharacterShear, Double characterHorizontalShear) {
        this.advancedFadeTime = null;
        this.advancedJitterSettingsBaselineJitterMax = null;
        this.advancedJitterSettingsKerningJitterMax = null;
        this.advancedJitterSettingsRotationJitterMax = null;
        this.advancedJitterSettingsScaleJitterMax = null;
        this.advancedVisibleCharacters = null;
        this.characterHorizontalScale = null;
        this.characterHorizontalShear = characterHorizontalShear;
        this.characterKerning = characterKerning;
        this.characterOrientationCharacterRotation = characterOrientationCharacterRotation;
        this.characterOrientationCharacterShear = characterOrientationCharacterShear;
        this.characterSize = characterSize;
        this.characterTracking = characterTracking;
        this.characterVerticalScale = null;
        this.compositeOnOriginal = null;
        this.fillAndStrokeDisplayOptions = fillAndStrokeDisplayOptions;
        this.fillAndStrokeFillColor = fillAndStrokeFillColor;
        this.fillAndStrokeStrokeColor = fillAndStrokeStrokeColor;
        this.fillAndStrokeStrokeWidth = fillAndStrokeStrokeWidth;
        this.paragraphAlignment = null;
        this.paragraphBaselineShift = null;
        this.paragraphLeftMargin = null;
        this.paragraphLineSpacing = null;
        this.paragraphRightMargin = null;
        this.pathOptionsControlPointsTangent1 = pathOptionsControlPointsTangent1;
        this.pathOptionsControlPointsTangent2 = pathOptionsControlPointsTangent2;
        this.pathOptionsControlPointsVertex1 = pathOptionsControlPointsVertex1;
        this.pathOptionsControlPointsVertex2 = pathOptionsControlPointsVertex2;
        this.pathOptionsCustomPath = pathOptionsCustomPath;
        this.pathOptionsReversePath = pathOptionsReversePath;
        this.pathOptionsShapeType = pathOptionsShapeType;
        this.text = text;
    }

    /**
     * Creates options for `CreatePathTextOptions` with positional values.
     */
    public CreatePathTextOptions(String text, Long pathOptionsShapeType, Vector2 pathOptionsControlPointsTangent1, Vector2 pathOptionsControlPointsVertex1, Vector2 pathOptionsControlPointsTangent2, Vector2 pathOptionsControlPointsVertex2, Double pathOptionsCustomPath, Boolean pathOptionsReversePath, Long fillAndStrokeDisplayOptions, Color4 fillAndStrokeFillColor, Color4 fillAndStrokeStrokeColor, Double fillAndStrokeStrokeWidth, Double characterSize, Double characterTracking, String characterKerning, Double characterOrientationCharacterRotation, Double characterOrientationCharacterShear, Double characterHorizontalShear, Double characterHorizontalScale) {
        this.advancedFadeTime = null;
        this.advancedJitterSettingsBaselineJitterMax = null;
        this.advancedJitterSettingsKerningJitterMax = null;
        this.advancedJitterSettingsRotationJitterMax = null;
        this.advancedJitterSettingsScaleJitterMax = null;
        this.advancedVisibleCharacters = null;
        this.characterHorizontalScale = characterHorizontalScale;
        this.characterHorizontalShear = characterHorizontalShear;
        this.characterKerning = characterKerning;
        this.characterOrientationCharacterRotation = characterOrientationCharacterRotation;
        this.characterOrientationCharacterShear = characterOrientationCharacterShear;
        this.characterSize = characterSize;
        this.characterTracking = characterTracking;
        this.characterVerticalScale = null;
        this.compositeOnOriginal = null;
        this.fillAndStrokeDisplayOptions = fillAndStrokeDisplayOptions;
        this.fillAndStrokeFillColor = fillAndStrokeFillColor;
        this.fillAndStrokeStrokeColor = fillAndStrokeStrokeColor;
        this.fillAndStrokeStrokeWidth = fillAndStrokeStrokeWidth;
        this.paragraphAlignment = null;
        this.paragraphBaselineShift = null;
        this.paragraphLeftMargin = null;
        this.paragraphLineSpacing = null;
        this.paragraphRightMargin = null;
        this.pathOptionsControlPointsTangent1 = pathOptionsControlPointsTangent1;
        this.pathOptionsControlPointsTangent2 = pathOptionsControlPointsTangent2;
        this.pathOptionsControlPointsVertex1 = pathOptionsControlPointsVertex1;
        this.pathOptionsControlPointsVertex2 = pathOptionsControlPointsVertex2;
        this.pathOptionsCustomPath = pathOptionsCustomPath;
        this.pathOptionsReversePath = pathOptionsReversePath;
        this.pathOptionsShapeType = pathOptionsShapeType;
        this.text = text;
    }

    /**
     * Creates options for `CreatePathTextOptions` with positional values.
     */
    public CreatePathTextOptions(String text, Long pathOptionsShapeType, Vector2 pathOptionsControlPointsTangent1, Vector2 pathOptionsControlPointsVertex1, Vector2 pathOptionsControlPointsTangent2, Vector2 pathOptionsControlPointsVertex2, Double pathOptionsCustomPath, Boolean pathOptionsReversePath, Long fillAndStrokeDisplayOptions, Color4 fillAndStrokeFillColor, Color4 fillAndStrokeStrokeColor, Double fillAndStrokeStrokeWidth, Double characterSize, Double characterTracking, String characterKerning, Double characterOrientationCharacterRotation, Double characterOrientationCharacterShear, Double characterHorizontalShear, Double characterHorizontalScale, Double characterVerticalScale) {
        this.advancedFadeTime = null;
        this.advancedJitterSettingsBaselineJitterMax = null;
        this.advancedJitterSettingsKerningJitterMax = null;
        this.advancedJitterSettingsRotationJitterMax = null;
        this.advancedJitterSettingsScaleJitterMax = null;
        this.advancedVisibleCharacters = null;
        this.characterHorizontalScale = characterHorizontalScale;
        this.characterHorizontalShear = characterHorizontalShear;
        this.characterKerning = characterKerning;
        this.characterOrientationCharacterRotation = characterOrientationCharacterRotation;
        this.characterOrientationCharacterShear = characterOrientationCharacterShear;
        this.characterSize = characterSize;
        this.characterTracking = characterTracking;
        this.characterVerticalScale = characterVerticalScale;
        this.compositeOnOriginal = null;
        this.fillAndStrokeDisplayOptions = fillAndStrokeDisplayOptions;
        this.fillAndStrokeFillColor = fillAndStrokeFillColor;
        this.fillAndStrokeStrokeColor = fillAndStrokeStrokeColor;
        this.fillAndStrokeStrokeWidth = fillAndStrokeStrokeWidth;
        this.paragraphAlignment = null;
        this.paragraphBaselineShift = null;
        this.paragraphLeftMargin = null;
        this.paragraphLineSpacing = null;
        this.paragraphRightMargin = null;
        this.pathOptionsControlPointsTangent1 = pathOptionsControlPointsTangent1;
        this.pathOptionsControlPointsTangent2 = pathOptionsControlPointsTangent2;
        this.pathOptionsControlPointsVertex1 = pathOptionsControlPointsVertex1;
        this.pathOptionsControlPointsVertex2 = pathOptionsControlPointsVertex2;
        this.pathOptionsCustomPath = pathOptionsCustomPath;
        this.pathOptionsReversePath = pathOptionsReversePath;
        this.pathOptionsShapeType = pathOptionsShapeType;
        this.text = text;
    }

    /**
     * Creates options for `CreatePathTextOptions` with positional values.
     */
    public CreatePathTextOptions(String text, Long pathOptionsShapeType, Vector2 pathOptionsControlPointsTangent1, Vector2 pathOptionsControlPointsVertex1, Vector2 pathOptionsControlPointsTangent2, Vector2 pathOptionsControlPointsVertex2, Double pathOptionsCustomPath, Boolean pathOptionsReversePath, Long fillAndStrokeDisplayOptions, Color4 fillAndStrokeFillColor, Color4 fillAndStrokeStrokeColor, Double fillAndStrokeStrokeWidth, Double characterSize, Double characterTracking, String characterKerning, Double characterOrientationCharacterRotation, Double characterOrientationCharacterShear, Double characterHorizontalShear, Double characterHorizontalScale, Double characterVerticalScale, Long paragraphAlignment) {
        this.advancedFadeTime = null;
        this.advancedJitterSettingsBaselineJitterMax = null;
        this.advancedJitterSettingsKerningJitterMax = null;
        this.advancedJitterSettingsRotationJitterMax = null;
        this.advancedJitterSettingsScaleJitterMax = null;
        this.advancedVisibleCharacters = null;
        this.characterHorizontalScale = characterHorizontalScale;
        this.characterHorizontalShear = characterHorizontalShear;
        this.characterKerning = characterKerning;
        this.characterOrientationCharacterRotation = characterOrientationCharacterRotation;
        this.characterOrientationCharacterShear = characterOrientationCharacterShear;
        this.characterSize = characterSize;
        this.characterTracking = characterTracking;
        this.characterVerticalScale = characterVerticalScale;
        this.compositeOnOriginal = null;
        this.fillAndStrokeDisplayOptions = fillAndStrokeDisplayOptions;
        this.fillAndStrokeFillColor = fillAndStrokeFillColor;
        this.fillAndStrokeStrokeColor = fillAndStrokeStrokeColor;
        this.fillAndStrokeStrokeWidth = fillAndStrokeStrokeWidth;
        this.paragraphAlignment = paragraphAlignment;
        this.paragraphBaselineShift = null;
        this.paragraphLeftMargin = null;
        this.paragraphLineSpacing = null;
        this.paragraphRightMargin = null;
        this.pathOptionsControlPointsTangent1 = pathOptionsControlPointsTangent1;
        this.pathOptionsControlPointsTangent2 = pathOptionsControlPointsTangent2;
        this.pathOptionsControlPointsVertex1 = pathOptionsControlPointsVertex1;
        this.pathOptionsControlPointsVertex2 = pathOptionsControlPointsVertex2;
        this.pathOptionsCustomPath = pathOptionsCustomPath;
        this.pathOptionsReversePath = pathOptionsReversePath;
        this.pathOptionsShapeType = pathOptionsShapeType;
        this.text = text;
    }

    /**
     * Creates options for `CreatePathTextOptions` with positional values.
     */
    public CreatePathTextOptions(String text, Long pathOptionsShapeType, Vector2 pathOptionsControlPointsTangent1, Vector2 pathOptionsControlPointsVertex1, Vector2 pathOptionsControlPointsTangent2, Vector2 pathOptionsControlPointsVertex2, Double pathOptionsCustomPath, Boolean pathOptionsReversePath, Long fillAndStrokeDisplayOptions, Color4 fillAndStrokeFillColor, Color4 fillAndStrokeStrokeColor, Double fillAndStrokeStrokeWidth, Double characterSize, Double characterTracking, String characterKerning, Double characterOrientationCharacterRotation, Double characterOrientationCharacterShear, Double characterHorizontalShear, Double characterHorizontalScale, Double characterVerticalScale, Long paragraphAlignment, Double paragraphLeftMargin) {
        this.advancedFadeTime = null;
        this.advancedJitterSettingsBaselineJitterMax = null;
        this.advancedJitterSettingsKerningJitterMax = null;
        this.advancedJitterSettingsRotationJitterMax = null;
        this.advancedJitterSettingsScaleJitterMax = null;
        this.advancedVisibleCharacters = null;
        this.characterHorizontalScale = characterHorizontalScale;
        this.characterHorizontalShear = characterHorizontalShear;
        this.characterKerning = characterKerning;
        this.characterOrientationCharacterRotation = characterOrientationCharacterRotation;
        this.characterOrientationCharacterShear = characterOrientationCharacterShear;
        this.characterSize = characterSize;
        this.characterTracking = characterTracking;
        this.characterVerticalScale = characterVerticalScale;
        this.compositeOnOriginal = null;
        this.fillAndStrokeDisplayOptions = fillAndStrokeDisplayOptions;
        this.fillAndStrokeFillColor = fillAndStrokeFillColor;
        this.fillAndStrokeStrokeColor = fillAndStrokeStrokeColor;
        this.fillAndStrokeStrokeWidth = fillAndStrokeStrokeWidth;
        this.paragraphAlignment = paragraphAlignment;
        this.paragraphBaselineShift = null;
        this.paragraphLeftMargin = paragraphLeftMargin;
        this.paragraphLineSpacing = null;
        this.paragraphRightMargin = null;
        this.pathOptionsControlPointsTangent1 = pathOptionsControlPointsTangent1;
        this.pathOptionsControlPointsTangent2 = pathOptionsControlPointsTangent2;
        this.pathOptionsControlPointsVertex1 = pathOptionsControlPointsVertex1;
        this.pathOptionsControlPointsVertex2 = pathOptionsControlPointsVertex2;
        this.pathOptionsCustomPath = pathOptionsCustomPath;
        this.pathOptionsReversePath = pathOptionsReversePath;
        this.pathOptionsShapeType = pathOptionsShapeType;
        this.text = text;
    }

    /**
     * Creates options for `CreatePathTextOptions` with positional values.
     */
    public CreatePathTextOptions(String text, Long pathOptionsShapeType, Vector2 pathOptionsControlPointsTangent1, Vector2 pathOptionsControlPointsVertex1, Vector2 pathOptionsControlPointsTangent2, Vector2 pathOptionsControlPointsVertex2, Double pathOptionsCustomPath, Boolean pathOptionsReversePath, Long fillAndStrokeDisplayOptions, Color4 fillAndStrokeFillColor, Color4 fillAndStrokeStrokeColor, Double fillAndStrokeStrokeWidth, Double characterSize, Double characterTracking, String characterKerning, Double characterOrientationCharacterRotation, Double characterOrientationCharacterShear, Double characterHorizontalShear, Double characterHorizontalScale, Double characterVerticalScale, Long paragraphAlignment, Double paragraphLeftMargin, Double paragraphRightMargin) {
        this.advancedFadeTime = null;
        this.advancedJitterSettingsBaselineJitterMax = null;
        this.advancedJitterSettingsKerningJitterMax = null;
        this.advancedJitterSettingsRotationJitterMax = null;
        this.advancedJitterSettingsScaleJitterMax = null;
        this.advancedVisibleCharacters = null;
        this.characterHorizontalScale = characterHorizontalScale;
        this.characterHorizontalShear = characterHorizontalShear;
        this.characterKerning = characterKerning;
        this.characterOrientationCharacterRotation = characterOrientationCharacterRotation;
        this.characterOrientationCharacterShear = characterOrientationCharacterShear;
        this.characterSize = characterSize;
        this.characterTracking = characterTracking;
        this.characterVerticalScale = characterVerticalScale;
        this.compositeOnOriginal = null;
        this.fillAndStrokeDisplayOptions = fillAndStrokeDisplayOptions;
        this.fillAndStrokeFillColor = fillAndStrokeFillColor;
        this.fillAndStrokeStrokeColor = fillAndStrokeStrokeColor;
        this.fillAndStrokeStrokeWidth = fillAndStrokeStrokeWidth;
        this.paragraphAlignment = paragraphAlignment;
        this.paragraphBaselineShift = null;
        this.paragraphLeftMargin = paragraphLeftMargin;
        this.paragraphLineSpacing = null;
        this.paragraphRightMargin = paragraphRightMargin;
        this.pathOptionsControlPointsTangent1 = pathOptionsControlPointsTangent1;
        this.pathOptionsControlPointsTangent2 = pathOptionsControlPointsTangent2;
        this.pathOptionsControlPointsVertex1 = pathOptionsControlPointsVertex1;
        this.pathOptionsControlPointsVertex2 = pathOptionsControlPointsVertex2;
        this.pathOptionsCustomPath = pathOptionsCustomPath;
        this.pathOptionsReversePath = pathOptionsReversePath;
        this.pathOptionsShapeType = pathOptionsShapeType;
        this.text = text;
    }

    /**
     * Creates options for `CreatePathTextOptions` with positional values.
     */
    public CreatePathTextOptions(String text, Long pathOptionsShapeType, Vector2 pathOptionsControlPointsTangent1, Vector2 pathOptionsControlPointsVertex1, Vector2 pathOptionsControlPointsTangent2, Vector2 pathOptionsControlPointsVertex2, Double pathOptionsCustomPath, Boolean pathOptionsReversePath, Long fillAndStrokeDisplayOptions, Color4 fillAndStrokeFillColor, Color4 fillAndStrokeStrokeColor, Double fillAndStrokeStrokeWidth, Double characterSize, Double characterTracking, String characterKerning, Double characterOrientationCharacterRotation, Double characterOrientationCharacterShear, Double characterHorizontalShear, Double characterHorizontalScale, Double characterVerticalScale, Long paragraphAlignment, Double paragraphLeftMargin, Double paragraphRightMargin, Double paragraphLineSpacing) {
        this.advancedFadeTime = null;
        this.advancedJitterSettingsBaselineJitterMax = null;
        this.advancedJitterSettingsKerningJitterMax = null;
        this.advancedJitterSettingsRotationJitterMax = null;
        this.advancedJitterSettingsScaleJitterMax = null;
        this.advancedVisibleCharacters = null;
        this.characterHorizontalScale = characterHorizontalScale;
        this.characterHorizontalShear = characterHorizontalShear;
        this.characterKerning = characterKerning;
        this.characterOrientationCharacterRotation = characterOrientationCharacterRotation;
        this.characterOrientationCharacterShear = characterOrientationCharacterShear;
        this.characterSize = characterSize;
        this.characterTracking = characterTracking;
        this.characterVerticalScale = characterVerticalScale;
        this.compositeOnOriginal = null;
        this.fillAndStrokeDisplayOptions = fillAndStrokeDisplayOptions;
        this.fillAndStrokeFillColor = fillAndStrokeFillColor;
        this.fillAndStrokeStrokeColor = fillAndStrokeStrokeColor;
        this.fillAndStrokeStrokeWidth = fillAndStrokeStrokeWidth;
        this.paragraphAlignment = paragraphAlignment;
        this.paragraphBaselineShift = null;
        this.paragraphLeftMargin = paragraphLeftMargin;
        this.paragraphLineSpacing = paragraphLineSpacing;
        this.paragraphRightMargin = paragraphRightMargin;
        this.pathOptionsControlPointsTangent1 = pathOptionsControlPointsTangent1;
        this.pathOptionsControlPointsTangent2 = pathOptionsControlPointsTangent2;
        this.pathOptionsControlPointsVertex1 = pathOptionsControlPointsVertex1;
        this.pathOptionsControlPointsVertex2 = pathOptionsControlPointsVertex2;
        this.pathOptionsCustomPath = pathOptionsCustomPath;
        this.pathOptionsReversePath = pathOptionsReversePath;
        this.pathOptionsShapeType = pathOptionsShapeType;
        this.text = text;
    }

    /**
     * Creates options for `CreatePathTextOptions` with positional values.
     */
    public CreatePathTextOptions(String text, Long pathOptionsShapeType, Vector2 pathOptionsControlPointsTangent1, Vector2 pathOptionsControlPointsVertex1, Vector2 pathOptionsControlPointsTangent2, Vector2 pathOptionsControlPointsVertex2, Double pathOptionsCustomPath, Boolean pathOptionsReversePath, Long fillAndStrokeDisplayOptions, Color4 fillAndStrokeFillColor, Color4 fillAndStrokeStrokeColor, Double fillAndStrokeStrokeWidth, Double characterSize, Double characterTracking, String characterKerning, Double characterOrientationCharacterRotation, Double characterOrientationCharacterShear, Double characterHorizontalShear, Double characterHorizontalScale, Double characterVerticalScale, Long paragraphAlignment, Double paragraphLeftMargin, Double paragraphRightMargin, Double paragraphLineSpacing, Double paragraphBaselineShift) {
        this.advancedFadeTime = null;
        this.advancedJitterSettingsBaselineJitterMax = null;
        this.advancedJitterSettingsKerningJitterMax = null;
        this.advancedJitterSettingsRotationJitterMax = null;
        this.advancedJitterSettingsScaleJitterMax = null;
        this.advancedVisibleCharacters = null;
        this.characterHorizontalScale = characterHorizontalScale;
        this.characterHorizontalShear = characterHorizontalShear;
        this.characterKerning = characterKerning;
        this.characterOrientationCharacterRotation = characterOrientationCharacterRotation;
        this.characterOrientationCharacterShear = characterOrientationCharacterShear;
        this.characterSize = characterSize;
        this.characterTracking = characterTracking;
        this.characterVerticalScale = characterVerticalScale;
        this.compositeOnOriginal = null;
        this.fillAndStrokeDisplayOptions = fillAndStrokeDisplayOptions;
        this.fillAndStrokeFillColor = fillAndStrokeFillColor;
        this.fillAndStrokeStrokeColor = fillAndStrokeStrokeColor;
        this.fillAndStrokeStrokeWidth = fillAndStrokeStrokeWidth;
        this.paragraphAlignment = paragraphAlignment;
        this.paragraphBaselineShift = paragraphBaselineShift;
        this.paragraphLeftMargin = paragraphLeftMargin;
        this.paragraphLineSpacing = paragraphLineSpacing;
        this.paragraphRightMargin = paragraphRightMargin;
        this.pathOptionsControlPointsTangent1 = pathOptionsControlPointsTangent1;
        this.pathOptionsControlPointsTangent2 = pathOptionsControlPointsTangent2;
        this.pathOptionsControlPointsVertex1 = pathOptionsControlPointsVertex1;
        this.pathOptionsControlPointsVertex2 = pathOptionsControlPointsVertex2;
        this.pathOptionsCustomPath = pathOptionsCustomPath;
        this.pathOptionsReversePath = pathOptionsReversePath;
        this.pathOptionsShapeType = pathOptionsShapeType;
        this.text = text;
    }

    /**
     * Creates options for `CreatePathTextOptions` with positional values.
     */
    public CreatePathTextOptions(String text, Long pathOptionsShapeType, Vector2 pathOptionsControlPointsTangent1, Vector2 pathOptionsControlPointsVertex1, Vector2 pathOptionsControlPointsTangent2, Vector2 pathOptionsControlPointsVertex2, Double pathOptionsCustomPath, Boolean pathOptionsReversePath, Long fillAndStrokeDisplayOptions, Color4 fillAndStrokeFillColor, Color4 fillAndStrokeStrokeColor, Double fillAndStrokeStrokeWidth, Double characterSize, Double characterTracking, String characterKerning, Double characterOrientationCharacterRotation, Double characterOrientationCharacterShear, Double characterHorizontalShear, Double characterHorizontalScale, Double characterVerticalScale, Long paragraphAlignment, Double paragraphLeftMargin, Double paragraphRightMargin, Double paragraphLineSpacing, Double paragraphBaselineShift, Double advancedVisibleCharacters) {
        this.advancedFadeTime = null;
        this.advancedJitterSettingsBaselineJitterMax = null;
        this.advancedJitterSettingsKerningJitterMax = null;
        this.advancedJitterSettingsRotationJitterMax = null;
        this.advancedJitterSettingsScaleJitterMax = null;
        this.advancedVisibleCharacters = advancedVisibleCharacters;
        this.characterHorizontalScale = characterHorizontalScale;
        this.characterHorizontalShear = characterHorizontalShear;
        this.characterKerning = characterKerning;
        this.characterOrientationCharacterRotation = characterOrientationCharacterRotation;
        this.characterOrientationCharacterShear = characterOrientationCharacterShear;
        this.characterSize = characterSize;
        this.characterTracking = characterTracking;
        this.characterVerticalScale = characterVerticalScale;
        this.compositeOnOriginal = null;
        this.fillAndStrokeDisplayOptions = fillAndStrokeDisplayOptions;
        this.fillAndStrokeFillColor = fillAndStrokeFillColor;
        this.fillAndStrokeStrokeColor = fillAndStrokeStrokeColor;
        this.fillAndStrokeStrokeWidth = fillAndStrokeStrokeWidth;
        this.paragraphAlignment = paragraphAlignment;
        this.paragraphBaselineShift = paragraphBaselineShift;
        this.paragraphLeftMargin = paragraphLeftMargin;
        this.paragraphLineSpacing = paragraphLineSpacing;
        this.paragraphRightMargin = paragraphRightMargin;
        this.pathOptionsControlPointsTangent1 = pathOptionsControlPointsTangent1;
        this.pathOptionsControlPointsTangent2 = pathOptionsControlPointsTangent2;
        this.pathOptionsControlPointsVertex1 = pathOptionsControlPointsVertex1;
        this.pathOptionsControlPointsVertex2 = pathOptionsControlPointsVertex2;
        this.pathOptionsCustomPath = pathOptionsCustomPath;
        this.pathOptionsReversePath = pathOptionsReversePath;
        this.pathOptionsShapeType = pathOptionsShapeType;
        this.text = text;
    }

    /**
     * Creates options for `CreatePathTextOptions` with positional values.
     */
    public CreatePathTextOptions(String text, Long pathOptionsShapeType, Vector2 pathOptionsControlPointsTangent1, Vector2 pathOptionsControlPointsVertex1, Vector2 pathOptionsControlPointsTangent2, Vector2 pathOptionsControlPointsVertex2, Double pathOptionsCustomPath, Boolean pathOptionsReversePath, Long fillAndStrokeDisplayOptions, Color4 fillAndStrokeFillColor, Color4 fillAndStrokeStrokeColor, Double fillAndStrokeStrokeWidth, Double characterSize, Double characterTracking, String characterKerning, Double characterOrientationCharacterRotation, Double characterOrientationCharacterShear, Double characterHorizontalShear, Double characterHorizontalScale, Double characterVerticalScale, Long paragraphAlignment, Double paragraphLeftMargin, Double paragraphRightMargin, Double paragraphLineSpacing, Double paragraphBaselineShift, Double advancedVisibleCharacters, Double advancedFadeTime) {
        this.advancedFadeTime = advancedFadeTime;
        this.advancedJitterSettingsBaselineJitterMax = null;
        this.advancedJitterSettingsKerningJitterMax = null;
        this.advancedJitterSettingsRotationJitterMax = null;
        this.advancedJitterSettingsScaleJitterMax = null;
        this.advancedVisibleCharacters = advancedVisibleCharacters;
        this.characterHorizontalScale = characterHorizontalScale;
        this.characterHorizontalShear = characterHorizontalShear;
        this.characterKerning = characterKerning;
        this.characterOrientationCharacterRotation = characterOrientationCharacterRotation;
        this.characterOrientationCharacterShear = characterOrientationCharacterShear;
        this.characterSize = characterSize;
        this.characterTracking = characterTracking;
        this.characterVerticalScale = characterVerticalScale;
        this.compositeOnOriginal = null;
        this.fillAndStrokeDisplayOptions = fillAndStrokeDisplayOptions;
        this.fillAndStrokeFillColor = fillAndStrokeFillColor;
        this.fillAndStrokeStrokeColor = fillAndStrokeStrokeColor;
        this.fillAndStrokeStrokeWidth = fillAndStrokeStrokeWidth;
        this.paragraphAlignment = paragraphAlignment;
        this.paragraphBaselineShift = paragraphBaselineShift;
        this.paragraphLeftMargin = paragraphLeftMargin;
        this.paragraphLineSpacing = paragraphLineSpacing;
        this.paragraphRightMargin = paragraphRightMargin;
        this.pathOptionsControlPointsTangent1 = pathOptionsControlPointsTangent1;
        this.pathOptionsControlPointsTangent2 = pathOptionsControlPointsTangent2;
        this.pathOptionsControlPointsVertex1 = pathOptionsControlPointsVertex1;
        this.pathOptionsControlPointsVertex2 = pathOptionsControlPointsVertex2;
        this.pathOptionsCustomPath = pathOptionsCustomPath;
        this.pathOptionsReversePath = pathOptionsReversePath;
        this.pathOptionsShapeType = pathOptionsShapeType;
        this.text = text;
    }

    /**
     * Creates options for `CreatePathTextOptions` with positional values.
     */
    public CreatePathTextOptions(String text, Long pathOptionsShapeType, Vector2 pathOptionsControlPointsTangent1, Vector2 pathOptionsControlPointsVertex1, Vector2 pathOptionsControlPointsTangent2, Vector2 pathOptionsControlPointsVertex2, Double pathOptionsCustomPath, Boolean pathOptionsReversePath, Long fillAndStrokeDisplayOptions, Color4 fillAndStrokeFillColor, Color4 fillAndStrokeStrokeColor, Double fillAndStrokeStrokeWidth, Double characterSize, Double characterTracking, String characterKerning, Double characterOrientationCharacterRotation, Double characterOrientationCharacterShear, Double characterHorizontalShear, Double characterHorizontalScale, Double characterVerticalScale, Long paragraphAlignment, Double paragraphLeftMargin, Double paragraphRightMargin, Double paragraphLineSpacing, Double paragraphBaselineShift, Double advancedVisibleCharacters, Double advancedFadeTime, Double advancedJitterSettingsBaselineJitterMax) {
        this.advancedFadeTime = advancedFadeTime;
        this.advancedJitterSettingsBaselineJitterMax = advancedJitterSettingsBaselineJitterMax;
        this.advancedJitterSettingsKerningJitterMax = null;
        this.advancedJitterSettingsRotationJitterMax = null;
        this.advancedJitterSettingsScaleJitterMax = null;
        this.advancedVisibleCharacters = advancedVisibleCharacters;
        this.characterHorizontalScale = characterHorizontalScale;
        this.characterHorizontalShear = characterHorizontalShear;
        this.characterKerning = characterKerning;
        this.characterOrientationCharacterRotation = characterOrientationCharacterRotation;
        this.characterOrientationCharacterShear = characterOrientationCharacterShear;
        this.characterSize = characterSize;
        this.characterTracking = characterTracking;
        this.characterVerticalScale = characterVerticalScale;
        this.compositeOnOriginal = null;
        this.fillAndStrokeDisplayOptions = fillAndStrokeDisplayOptions;
        this.fillAndStrokeFillColor = fillAndStrokeFillColor;
        this.fillAndStrokeStrokeColor = fillAndStrokeStrokeColor;
        this.fillAndStrokeStrokeWidth = fillAndStrokeStrokeWidth;
        this.paragraphAlignment = paragraphAlignment;
        this.paragraphBaselineShift = paragraphBaselineShift;
        this.paragraphLeftMargin = paragraphLeftMargin;
        this.paragraphLineSpacing = paragraphLineSpacing;
        this.paragraphRightMargin = paragraphRightMargin;
        this.pathOptionsControlPointsTangent1 = pathOptionsControlPointsTangent1;
        this.pathOptionsControlPointsTangent2 = pathOptionsControlPointsTangent2;
        this.pathOptionsControlPointsVertex1 = pathOptionsControlPointsVertex1;
        this.pathOptionsControlPointsVertex2 = pathOptionsControlPointsVertex2;
        this.pathOptionsCustomPath = pathOptionsCustomPath;
        this.pathOptionsReversePath = pathOptionsReversePath;
        this.pathOptionsShapeType = pathOptionsShapeType;
        this.text = text;
    }

    /**
     * Creates options for `CreatePathTextOptions` with positional values.
     */
    public CreatePathTextOptions(String text, Long pathOptionsShapeType, Vector2 pathOptionsControlPointsTangent1, Vector2 pathOptionsControlPointsVertex1, Vector2 pathOptionsControlPointsTangent2, Vector2 pathOptionsControlPointsVertex2, Double pathOptionsCustomPath, Boolean pathOptionsReversePath, Long fillAndStrokeDisplayOptions, Color4 fillAndStrokeFillColor, Color4 fillAndStrokeStrokeColor, Double fillAndStrokeStrokeWidth, Double characterSize, Double characterTracking, String characterKerning, Double characterOrientationCharacterRotation, Double characterOrientationCharacterShear, Double characterHorizontalShear, Double characterHorizontalScale, Double characterVerticalScale, Long paragraphAlignment, Double paragraphLeftMargin, Double paragraphRightMargin, Double paragraphLineSpacing, Double paragraphBaselineShift, Double advancedVisibleCharacters, Double advancedFadeTime, Double advancedJitterSettingsBaselineJitterMax, Double advancedJitterSettingsKerningJitterMax) {
        this.advancedFadeTime = advancedFadeTime;
        this.advancedJitterSettingsBaselineJitterMax = advancedJitterSettingsBaselineJitterMax;
        this.advancedJitterSettingsKerningJitterMax = advancedJitterSettingsKerningJitterMax;
        this.advancedJitterSettingsRotationJitterMax = null;
        this.advancedJitterSettingsScaleJitterMax = null;
        this.advancedVisibleCharacters = advancedVisibleCharacters;
        this.characterHorizontalScale = characterHorizontalScale;
        this.characterHorizontalShear = characterHorizontalShear;
        this.characterKerning = characterKerning;
        this.characterOrientationCharacterRotation = characterOrientationCharacterRotation;
        this.characterOrientationCharacterShear = characterOrientationCharacterShear;
        this.characterSize = characterSize;
        this.characterTracking = characterTracking;
        this.characterVerticalScale = characterVerticalScale;
        this.compositeOnOriginal = null;
        this.fillAndStrokeDisplayOptions = fillAndStrokeDisplayOptions;
        this.fillAndStrokeFillColor = fillAndStrokeFillColor;
        this.fillAndStrokeStrokeColor = fillAndStrokeStrokeColor;
        this.fillAndStrokeStrokeWidth = fillAndStrokeStrokeWidth;
        this.paragraphAlignment = paragraphAlignment;
        this.paragraphBaselineShift = paragraphBaselineShift;
        this.paragraphLeftMargin = paragraphLeftMargin;
        this.paragraphLineSpacing = paragraphLineSpacing;
        this.paragraphRightMargin = paragraphRightMargin;
        this.pathOptionsControlPointsTangent1 = pathOptionsControlPointsTangent1;
        this.pathOptionsControlPointsTangent2 = pathOptionsControlPointsTangent2;
        this.pathOptionsControlPointsVertex1 = pathOptionsControlPointsVertex1;
        this.pathOptionsControlPointsVertex2 = pathOptionsControlPointsVertex2;
        this.pathOptionsCustomPath = pathOptionsCustomPath;
        this.pathOptionsReversePath = pathOptionsReversePath;
        this.pathOptionsShapeType = pathOptionsShapeType;
        this.text = text;
    }

    /**
     * Creates options for `CreatePathTextOptions` with positional values.
     */
    public CreatePathTextOptions(String text, Long pathOptionsShapeType, Vector2 pathOptionsControlPointsTangent1, Vector2 pathOptionsControlPointsVertex1, Vector2 pathOptionsControlPointsTangent2, Vector2 pathOptionsControlPointsVertex2, Double pathOptionsCustomPath, Boolean pathOptionsReversePath, Long fillAndStrokeDisplayOptions, Color4 fillAndStrokeFillColor, Color4 fillAndStrokeStrokeColor, Double fillAndStrokeStrokeWidth, Double characterSize, Double characterTracking, String characterKerning, Double characterOrientationCharacterRotation, Double characterOrientationCharacterShear, Double characterHorizontalShear, Double characterHorizontalScale, Double characterVerticalScale, Long paragraphAlignment, Double paragraphLeftMargin, Double paragraphRightMargin, Double paragraphLineSpacing, Double paragraphBaselineShift, Double advancedVisibleCharacters, Double advancedFadeTime, Double advancedJitterSettingsBaselineJitterMax, Double advancedJitterSettingsKerningJitterMax, Double advancedJitterSettingsRotationJitterMax) {
        this.advancedFadeTime = advancedFadeTime;
        this.advancedJitterSettingsBaselineJitterMax = advancedJitterSettingsBaselineJitterMax;
        this.advancedJitterSettingsKerningJitterMax = advancedJitterSettingsKerningJitterMax;
        this.advancedJitterSettingsRotationJitterMax = advancedJitterSettingsRotationJitterMax;
        this.advancedJitterSettingsScaleJitterMax = null;
        this.advancedVisibleCharacters = advancedVisibleCharacters;
        this.characterHorizontalScale = characterHorizontalScale;
        this.characterHorizontalShear = characterHorizontalShear;
        this.characterKerning = characterKerning;
        this.characterOrientationCharacterRotation = characterOrientationCharacterRotation;
        this.characterOrientationCharacterShear = characterOrientationCharacterShear;
        this.characterSize = characterSize;
        this.characterTracking = characterTracking;
        this.characterVerticalScale = characterVerticalScale;
        this.compositeOnOriginal = null;
        this.fillAndStrokeDisplayOptions = fillAndStrokeDisplayOptions;
        this.fillAndStrokeFillColor = fillAndStrokeFillColor;
        this.fillAndStrokeStrokeColor = fillAndStrokeStrokeColor;
        this.fillAndStrokeStrokeWidth = fillAndStrokeStrokeWidth;
        this.paragraphAlignment = paragraphAlignment;
        this.paragraphBaselineShift = paragraphBaselineShift;
        this.paragraphLeftMargin = paragraphLeftMargin;
        this.paragraphLineSpacing = paragraphLineSpacing;
        this.paragraphRightMargin = paragraphRightMargin;
        this.pathOptionsControlPointsTangent1 = pathOptionsControlPointsTangent1;
        this.pathOptionsControlPointsTangent2 = pathOptionsControlPointsTangent2;
        this.pathOptionsControlPointsVertex1 = pathOptionsControlPointsVertex1;
        this.pathOptionsControlPointsVertex2 = pathOptionsControlPointsVertex2;
        this.pathOptionsCustomPath = pathOptionsCustomPath;
        this.pathOptionsReversePath = pathOptionsReversePath;
        this.pathOptionsShapeType = pathOptionsShapeType;
        this.text = text;
    }

    /**
     * Creates options for `CreatePathTextOptions` with positional values.
     */
    public CreatePathTextOptions(String text, Long pathOptionsShapeType, Vector2 pathOptionsControlPointsTangent1, Vector2 pathOptionsControlPointsVertex1, Vector2 pathOptionsControlPointsTangent2, Vector2 pathOptionsControlPointsVertex2, Double pathOptionsCustomPath, Boolean pathOptionsReversePath, Long fillAndStrokeDisplayOptions, Color4 fillAndStrokeFillColor, Color4 fillAndStrokeStrokeColor, Double fillAndStrokeStrokeWidth, Double characterSize, Double characterTracking, String characterKerning, Double characterOrientationCharacterRotation, Double characterOrientationCharacterShear, Double characterHorizontalShear, Double characterHorizontalScale, Double characterVerticalScale, Long paragraphAlignment, Double paragraphLeftMargin, Double paragraphRightMargin, Double paragraphLineSpacing, Double paragraphBaselineShift, Double advancedVisibleCharacters, Double advancedFadeTime, Double advancedJitterSettingsBaselineJitterMax, Double advancedJitterSettingsKerningJitterMax, Double advancedJitterSettingsRotationJitterMax, Double advancedJitterSettingsScaleJitterMax) {
        this.advancedFadeTime = advancedFadeTime;
        this.advancedJitterSettingsBaselineJitterMax = advancedJitterSettingsBaselineJitterMax;
        this.advancedJitterSettingsKerningJitterMax = advancedJitterSettingsKerningJitterMax;
        this.advancedJitterSettingsRotationJitterMax = advancedJitterSettingsRotationJitterMax;
        this.advancedJitterSettingsScaleJitterMax = advancedJitterSettingsScaleJitterMax;
        this.advancedVisibleCharacters = advancedVisibleCharacters;
        this.characterHorizontalScale = characterHorizontalScale;
        this.characterHorizontalShear = characterHorizontalShear;
        this.characterKerning = characterKerning;
        this.characterOrientationCharacterRotation = characterOrientationCharacterRotation;
        this.characterOrientationCharacterShear = characterOrientationCharacterShear;
        this.characterSize = characterSize;
        this.characterTracking = characterTracking;
        this.characterVerticalScale = characterVerticalScale;
        this.compositeOnOriginal = null;
        this.fillAndStrokeDisplayOptions = fillAndStrokeDisplayOptions;
        this.fillAndStrokeFillColor = fillAndStrokeFillColor;
        this.fillAndStrokeStrokeColor = fillAndStrokeStrokeColor;
        this.fillAndStrokeStrokeWidth = fillAndStrokeStrokeWidth;
        this.paragraphAlignment = paragraphAlignment;
        this.paragraphBaselineShift = paragraphBaselineShift;
        this.paragraphLeftMargin = paragraphLeftMargin;
        this.paragraphLineSpacing = paragraphLineSpacing;
        this.paragraphRightMargin = paragraphRightMargin;
        this.pathOptionsControlPointsTangent1 = pathOptionsControlPointsTangent1;
        this.pathOptionsControlPointsTangent2 = pathOptionsControlPointsTangent2;
        this.pathOptionsControlPointsVertex1 = pathOptionsControlPointsVertex1;
        this.pathOptionsControlPointsVertex2 = pathOptionsControlPointsVertex2;
        this.pathOptionsCustomPath = pathOptionsCustomPath;
        this.pathOptionsReversePath = pathOptionsReversePath;
        this.pathOptionsShapeType = pathOptionsShapeType;
        this.text = text;
    }

    /**
     * Creates options for `CreatePathTextOptions` with positional values.
     */
    public CreatePathTextOptions(String text, Long pathOptionsShapeType, Vector2 pathOptionsControlPointsTangent1, Vector2 pathOptionsControlPointsVertex1, Vector2 pathOptionsControlPointsTangent2, Vector2 pathOptionsControlPointsVertex2, Double pathOptionsCustomPath, Boolean pathOptionsReversePath, Long fillAndStrokeDisplayOptions, Color4 fillAndStrokeFillColor, Color4 fillAndStrokeStrokeColor, Double fillAndStrokeStrokeWidth, Double characterSize, Double characterTracking, String characterKerning, Double characterOrientationCharacterRotation, Double characterOrientationCharacterShear, Double characterHorizontalShear, Double characterHorizontalScale, Double characterVerticalScale, Long paragraphAlignment, Double paragraphLeftMargin, Double paragraphRightMargin, Double paragraphLineSpacing, Double paragraphBaselineShift, Double advancedVisibleCharacters, Double advancedFadeTime, Double advancedJitterSettingsBaselineJitterMax, Double advancedJitterSettingsKerningJitterMax, Double advancedJitterSettingsRotationJitterMax, Double advancedJitterSettingsScaleJitterMax, Boolean compositeOnOriginal) {
        this.advancedFadeTime = advancedFadeTime;
        this.advancedJitterSettingsBaselineJitterMax = advancedJitterSettingsBaselineJitterMax;
        this.advancedJitterSettingsKerningJitterMax = advancedJitterSettingsKerningJitterMax;
        this.advancedJitterSettingsRotationJitterMax = advancedJitterSettingsRotationJitterMax;
        this.advancedJitterSettingsScaleJitterMax = advancedJitterSettingsScaleJitterMax;
        this.advancedVisibleCharacters = advancedVisibleCharacters;
        this.characterHorizontalScale = characterHorizontalScale;
        this.characterHorizontalShear = characterHorizontalShear;
        this.characterKerning = characterKerning;
        this.characterOrientationCharacterRotation = characterOrientationCharacterRotation;
        this.characterOrientationCharacterShear = characterOrientationCharacterShear;
        this.characterSize = characterSize;
        this.characterTracking = characterTracking;
        this.characterVerticalScale = characterVerticalScale;
        this.compositeOnOriginal = compositeOnOriginal;
        this.fillAndStrokeDisplayOptions = fillAndStrokeDisplayOptions;
        this.fillAndStrokeFillColor = fillAndStrokeFillColor;
        this.fillAndStrokeStrokeColor = fillAndStrokeStrokeColor;
        this.fillAndStrokeStrokeWidth = fillAndStrokeStrokeWidth;
        this.paragraphAlignment = paragraphAlignment;
        this.paragraphBaselineShift = paragraphBaselineShift;
        this.paragraphLeftMargin = paragraphLeftMargin;
        this.paragraphLineSpacing = paragraphLineSpacing;
        this.paragraphRightMargin = paragraphRightMargin;
        this.pathOptionsControlPointsTangent1 = pathOptionsControlPointsTangent1;
        this.pathOptionsControlPointsTangent2 = pathOptionsControlPointsTangent2;
        this.pathOptionsControlPointsVertex1 = pathOptionsControlPointsVertex1;
        this.pathOptionsControlPointsVertex2 = pathOptionsControlPointsVertex2;
        this.pathOptionsCustomPath = pathOptionsCustomPath;
        this.pathOptionsReversePath = pathOptionsReversePath;
        this.pathOptionsShapeType = pathOptionsShapeType;
        this.text = text;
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
     * Builder for {@link CreatePathTextOptions}.
     */
    public static final class Builder {
        private Double advancedFadeTime;
        private Double advancedJitterSettingsBaselineJitterMax;
        private Double advancedJitterSettingsKerningJitterMax;
        private Double advancedJitterSettingsRotationJitterMax;
        private Double advancedJitterSettingsScaleJitterMax;
        private Double advancedVisibleCharacters;
        private Double characterHorizontalScale;
        private Double characterHorizontalShear;
        private String characterKerning;
        private Double characterOrientationCharacterRotation;
        private Double characterOrientationCharacterShear;
        private Double characterSize;
        private Double characterTracking;
        private Double characterVerticalScale;
        private Boolean compositeOnOriginal;
        private Long fillAndStrokeDisplayOptions;
        private Color4 fillAndStrokeFillColor;
        private Color4 fillAndStrokeStrokeColor;
        private Double fillAndStrokeStrokeWidth;
        private Long paragraphAlignment;
        private Double paragraphBaselineShift;
        private Double paragraphLeftMargin;
        private Double paragraphLineSpacing;
        private Double paragraphRightMargin;
        private Vector2 pathOptionsControlPointsTangent1;
        private Vector2 pathOptionsControlPointsTangent2;
        private Vector2 pathOptionsControlPointsVertex1;
        private Vector2 pathOptionsControlPointsVertex2;
        private Double pathOptionsCustomPath;
        private Boolean pathOptionsReversePath;
        private Long pathOptionsShapeType;
        private String text;

        /**
         * Fade Time [range 0..100].
         */
        public Builder advancedFadeTime(Double value) {
            this.advancedFadeTime = value;
            return this;
        }

        /**
         * Baseline Jitter Max [range 0..1000].
         */
        public Builder advancedJitterSettingsBaselineJitterMax(Double value) {
            this.advancedJitterSettingsBaselineJitterMax = value;
            return this;
        }

        /**
         * Kerning Jitter Max [range 0..1000].
         */
        public Builder advancedJitterSettingsKerningJitterMax(Double value) {
            this.advancedJitterSettingsKerningJitterMax = value;
            return this;
        }

        /**
         * Rotation Jitter Max [range 0..360].
         */
        public Builder advancedJitterSettingsRotationJitterMax(Double value) {
            this.advancedJitterSettingsRotationJitterMax = value;
            return this;
        }

        /**
         * Scale Jitter Max [range 0..1000].
         */
        public Builder advancedJitterSettingsScaleJitterMax(Double value) {
            this.advancedJitterSettingsScaleJitterMax = value;
            return this;
        }

        /**
         * Visible Characters [range 0..1024].
         */
        public Builder advancedVisibleCharacters(Double value) {
            this.advancedVisibleCharacters = value;
            return this;
        }

        /**
         * Horizontal Scale [range 1..1000].
         */
        public Builder characterHorizontalScale(Double value) {
            this.characterHorizontalScale = value;
            return this;
        }

        /**
         * Horizontal Shear [range -70..70].
         */
        public Builder characterHorizontalShear(Double value) {
            this.characterHorizontalShear = value;
            return this;
        }

        /**
         * Kerning.
         */
        public Builder characterKerning(String value) {
            this.characterKerning = value;
            return this;
        }

        /**
         * Character Rotation.
         */
        public Builder characterOrientationCharacterRotation(Double value) {
            this.characterOrientationCharacterRotation = value;
            return this;
        }

        /**
         * Character Shear [range -70..70].
         */
        public Builder characterOrientationCharacterShear(Double value) {
            this.characterOrientationCharacterShear = value;
            return this;
        }

        /**
         * Size [range 0..512].
         */
        public Builder characterSize(Double value) {
            this.characterSize = value;
            return this;
        }

        /**
         * Tracking [range -100..100].
         */
        public Builder characterTracking(Double value) {
            this.characterTracking = value;
            return this;
        }

        /**
         * Vertical Scale [range 1..1000].
         */
        public Builder characterVerticalScale(Double value) {
            this.characterVerticalScale = value;
            return this;
        }

        /**
         * Composite On Original.
         */
        public Builder compositeOnOriginal(Boolean value) {
            this.compositeOnOriginal = value;
            return this;
        }

        /**
         * Options (0: Fill Only, 1: Stroke Only, 2: Fill Over Stroke, 3: Stroke Over Fill).
         */
        public Builder fillAndStrokeDisplayOptions(Long value) {
            this.fillAndStrokeDisplayOptions = value;
            return this;
        }

        /**
         * Fill Color.
         */
        public Builder fillAndStrokeFillColor(Color4 value) {
            this.fillAndStrokeFillColor = value;
            return this;
        }

        /**
         * Stroke Color.
         */
        public Builder fillAndStrokeStrokeColor(Color4 value) {
            this.fillAndStrokeStrokeColor = value;
            return this;
        }

        /**
         * Stroke Width [range 0..50].
         */
        public Builder fillAndStrokeStrokeWidth(Double value) {
            this.fillAndStrokeStrokeWidth = value;
            return this;
        }

        /**
         * Alignment (0: Left, 1: Right, 2: Center, 3: Force).
         */
        public Builder paragraphAlignment(Long value) {
            this.paragraphAlignment = value;
            return this;
        }

        /**
         * Baseline Shift [range -1000..1000].
         */
        public Builder paragraphBaselineShift(Double value) {
            this.paragraphBaselineShift = value;
            return this;
        }

        /**
         * Left Margin [range -10000..10000].
         */
        public Builder paragraphLeftMargin(Double value) {
            this.paragraphLeftMargin = value;
            return this;
        }

        /**
         * Line Spacing [range -1000..1000].
         */
        public Builder paragraphLineSpacing(Double value) {
            this.paragraphLineSpacing = value;
            return this;
        }

        /**
         * Right Margin [range -10000..10000].
         */
        public Builder paragraphRightMargin(Double value) {
            this.paragraphRightMargin = value;
            return this;
        }

        /**
         * Tangent 1/Circle Point.
         */
        public Builder pathOptionsControlPointsTangent1(Vector2 value) {
            this.pathOptionsControlPointsTangent1 = value;
            return this;
        }

        /**
         * Tangent 2.
         */
        public Builder pathOptionsControlPointsTangent2(Vector2 value) {
            this.pathOptionsControlPointsTangent2 = value;
            return this;
        }

        /**
         * Vertex 1/Circle Center.
         */
        public Builder pathOptionsControlPointsVertex1(Vector2 value) {
            this.pathOptionsControlPointsVertex1 = value;
            return this;
        }

        /**
         * Vertex 2/Line Right.
         */
        public Builder pathOptionsControlPointsVertex2(Vector2 value) {
            this.pathOptionsControlPointsVertex2 = value;
            return this;
        }

        /**
         * Custom Path [range 0..32].
         */
        public Builder pathOptionsCustomPath(Double value) {
            this.pathOptionsCustomPath = value;
            return this;
        }

        /**
         * Reverse Path.
         */
        public Builder pathOptionsReversePath(Boolean value) {
            this.pathOptionsReversePath = value;
            return this;
        }

        /**
         * Shape Type (0: Bezier, 1: Circle, 2: Loop, 3: Line).
         */
        public Builder pathOptionsShapeType(Long value) {
            this.pathOptionsShapeType = value;
            return this;
        }

        /**
         * Text.
         */
        public Builder text(String value) {
            this.text = value;
            return this;
        }

        /**
         * Builds the options.
         *
         * @return the built options
         */
        public CreatePathTextOptions build() {
            return new CreatePathTextOptions(this);
        }
    }
}
