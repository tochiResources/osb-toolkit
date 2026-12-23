package moe.tochi.osbtk.client;

import moe.tochi.osbtk.model.Color4;
import java.util.List;
import java.util.Map;

/**
 * Request to create the `Colorama` Color Correction effect.
 */
public final class CreateColoramaOptions {
    /**
     * Blend With Original [range 0..100].
     */
    public final Double blend;
    /**
     * Add Mode (0: Wrap, 1: Clamp, 2: Average, 3: Screen).
     */
    public final Long inputPhaseAddMode;
    /**
     * Add Phase.
     */
    public final Integer inputPhaseAddPhase;
    /**
     * Add Phase From (0: Intensity, 1: Red, 2: Green, 3: Blue, 4: Hue, 5: Lightness, 6: Saturation, 7: Value, 8: Alpha, 9: Zero).
     */
    public final Long inputPhaseAddPhaseFrom;
    /**
     * Get Phase From (0: Intensity, 1: Red, 2: Green, 3: Blue, 4: Hue, 5: Lightness, 6: Saturation, 7: Value, 8: Alpha, 9: Zero).
     */
    public final Long inputPhaseMode;
    /**
     * Phase Shift.
     */
    public final Double inputPhasePhaseShift;
    /**
     * Composite Over Layer.
     */
    public final Boolean maskingCompositeOverLayer;
    /**
     * Masking Mode (0: Off, 1: Luminance, 2: Inverted Luminance, 3: Alpha, 4: Inverted Alpha).
     */
    public final Long maskingMaskingMode;
    /**
     * Mask Layer.
     */
    public final Integer maskingMaskLayer;
    /**
     * Change Empty Pixels.
     */
    public final Boolean modifyChangeEmptyPixels;
    /**
     * Modify (0: All, 1: Red, 2: Green, 3: Blue, 4: Hue, 5: Lightness, 6: Saturation, 7: Value, 8: Red & Green, 9: Green & Blue, 10: Blue & Red, 11: None).
     */
    public final Long modifyModify;
    /**
     * Modify Alpha.
     */
    public final Boolean modifyModifyAlpha;
    /**
     * Cycle Repetitions [range 0..100].
     */
    public final Double outputCycleCycles;
    /**
     * Interpolate Palette.
     */
    public final Boolean outputCycleInterpolatePalette;
    /**
     * Output Cycle.
     */
    public final String outputCyclePalette;
    /**
     * Use Preset Palette (0: Hue Cycle, 1: Ramp Grayscale, 2: Fire, 3: Ice, 4: Ramp Red, 5: Ramp Green, 6: Ramp Blue, 7: Pastel Cycle, 8: Custom).
     */
    public final Long outputCycleUsePresetPalette;
    /**
     * Matching Color.
     */
    public final Color4 pixelSelectionMatchingColor;
    /**
     * Matching Mode (0: Off, 1: RGB, 2: Hue, 3: Chroma).
     */
    public final Long pixelSelectionMatchingMode;
    /**
     * Matching Softness [range 0..100].
     */
    public final Double pixelSelectionMatchingSoftness;
    /**
     * Matching Tolerance [range 0..100].
     */
    public final Double pixelSelectionMatchingTolerance;

    private CreateColoramaOptions(Builder builder) {
        this.blend = builder.blend;
        this.inputPhaseAddMode = builder.inputPhaseAddMode;
        this.inputPhaseAddPhase = builder.inputPhaseAddPhase;
        this.inputPhaseAddPhaseFrom = builder.inputPhaseAddPhaseFrom;
        this.inputPhaseMode = builder.inputPhaseMode;
        this.inputPhasePhaseShift = builder.inputPhasePhaseShift;
        this.maskingCompositeOverLayer = builder.maskingCompositeOverLayer;
        this.maskingMaskingMode = builder.maskingMaskingMode;
        this.maskingMaskLayer = builder.maskingMaskLayer;
        this.modifyChangeEmptyPixels = builder.modifyChangeEmptyPixels;
        this.modifyModify = builder.modifyModify;
        this.modifyModifyAlpha = builder.modifyModifyAlpha;
        this.outputCycleCycles = builder.outputCycleCycles;
        this.outputCycleInterpolatePalette = builder.outputCycleInterpolatePalette;
        this.outputCyclePalette = builder.outputCyclePalette;
        this.outputCycleUsePresetPalette = builder.outputCycleUsePresetPalette;
        this.pixelSelectionMatchingColor = builder.pixelSelectionMatchingColor;
        this.pixelSelectionMatchingMode = builder.pixelSelectionMatchingMode;
        this.pixelSelectionMatchingSoftness = builder.pixelSelectionMatchingSoftness;
        this.pixelSelectionMatchingTolerance = builder.pixelSelectionMatchingTolerance;
    }

    /**
     * Creates options for `CreateColoramaOptions` with positional values.
     */
    public CreateColoramaOptions() {
        this.blend = null;
        this.inputPhaseAddMode = null;
        this.inputPhaseAddPhase = null;
        this.inputPhaseAddPhaseFrom = null;
        this.inputPhaseMode = null;
        this.inputPhasePhaseShift = null;
        this.maskingCompositeOverLayer = null;
        this.maskingMaskingMode = null;
        this.maskingMaskLayer = null;
        this.modifyChangeEmptyPixels = null;
        this.modifyModify = null;
        this.modifyModifyAlpha = null;
        this.outputCycleCycles = null;
        this.outputCycleInterpolatePalette = null;
        this.outputCyclePalette = null;
        this.outputCycleUsePresetPalette = null;
        this.pixelSelectionMatchingColor = null;
        this.pixelSelectionMatchingMode = null;
        this.pixelSelectionMatchingSoftness = null;
        this.pixelSelectionMatchingTolerance = null;
    }

    /**
     * Creates options for `CreateColoramaOptions` with positional values.
     */
    public CreateColoramaOptions(Long inputPhaseMode) {
        this.blend = null;
        this.inputPhaseAddMode = null;
        this.inputPhaseAddPhase = null;
        this.inputPhaseAddPhaseFrom = null;
        this.inputPhaseMode = inputPhaseMode;
        this.inputPhasePhaseShift = null;
        this.maskingCompositeOverLayer = null;
        this.maskingMaskingMode = null;
        this.maskingMaskLayer = null;
        this.modifyChangeEmptyPixels = null;
        this.modifyModify = null;
        this.modifyModifyAlpha = null;
        this.outputCycleCycles = null;
        this.outputCycleInterpolatePalette = null;
        this.outputCyclePalette = null;
        this.outputCycleUsePresetPalette = null;
        this.pixelSelectionMatchingColor = null;
        this.pixelSelectionMatchingMode = null;
        this.pixelSelectionMatchingSoftness = null;
        this.pixelSelectionMatchingTolerance = null;
    }

    /**
     * Creates options for `CreateColoramaOptions` with positional values.
     */
    public CreateColoramaOptions(Long inputPhaseMode, Integer inputPhaseAddPhase) {
        this.blend = null;
        this.inputPhaseAddMode = null;
        this.inputPhaseAddPhase = inputPhaseAddPhase;
        this.inputPhaseAddPhaseFrom = null;
        this.inputPhaseMode = inputPhaseMode;
        this.inputPhasePhaseShift = null;
        this.maskingCompositeOverLayer = null;
        this.maskingMaskingMode = null;
        this.maskingMaskLayer = null;
        this.modifyChangeEmptyPixels = null;
        this.modifyModify = null;
        this.modifyModifyAlpha = null;
        this.outputCycleCycles = null;
        this.outputCycleInterpolatePalette = null;
        this.outputCyclePalette = null;
        this.outputCycleUsePresetPalette = null;
        this.pixelSelectionMatchingColor = null;
        this.pixelSelectionMatchingMode = null;
        this.pixelSelectionMatchingSoftness = null;
        this.pixelSelectionMatchingTolerance = null;
    }

    /**
     * Creates options for `CreateColoramaOptions` with positional values.
     */
    public CreateColoramaOptions(Long inputPhaseMode, Integer inputPhaseAddPhase, Long inputPhaseAddPhaseFrom) {
        this.blend = null;
        this.inputPhaseAddMode = null;
        this.inputPhaseAddPhase = inputPhaseAddPhase;
        this.inputPhaseAddPhaseFrom = inputPhaseAddPhaseFrom;
        this.inputPhaseMode = inputPhaseMode;
        this.inputPhasePhaseShift = null;
        this.maskingCompositeOverLayer = null;
        this.maskingMaskingMode = null;
        this.maskingMaskLayer = null;
        this.modifyChangeEmptyPixels = null;
        this.modifyModify = null;
        this.modifyModifyAlpha = null;
        this.outputCycleCycles = null;
        this.outputCycleInterpolatePalette = null;
        this.outputCyclePalette = null;
        this.outputCycleUsePresetPalette = null;
        this.pixelSelectionMatchingColor = null;
        this.pixelSelectionMatchingMode = null;
        this.pixelSelectionMatchingSoftness = null;
        this.pixelSelectionMatchingTolerance = null;
    }

    /**
     * Creates options for `CreateColoramaOptions` with positional values.
     */
    public CreateColoramaOptions(Long inputPhaseMode, Integer inputPhaseAddPhase, Long inputPhaseAddPhaseFrom, Long inputPhaseAddMode) {
        this.blend = null;
        this.inputPhaseAddMode = inputPhaseAddMode;
        this.inputPhaseAddPhase = inputPhaseAddPhase;
        this.inputPhaseAddPhaseFrom = inputPhaseAddPhaseFrom;
        this.inputPhaseMode = inputPhaseMode;
        this.inputPhasePhaseShift = null;
        this.maskingCompositeOverLayer = null;
        this.maskingMaskingMode = null;
        this.maskingMaskLayer = null;
        this.modifyChangeEmptyPixels = null;
        this.modifyModify = null;
        this.modifyModifyAlpha = null;
        this.outputCycleCycles = null;
        this.outputCycleInterpolatePalette = null;
        this.outputCyclePalette = null;
        this.outputCycleUsePresetPalette = null;
        this.pixelSelectionMatchingColor = null;
        this.pixelSelectionMatchingMode = null;
        this.pixelSelectionMatchingSoftness = null;
        this.pixelSelectionMatchingTolerance = null;
    }

    /**
     * Creates options for `CreateColoramaOptions` with positional values.
     */
    public CreateColoramaOptions(Long inputPhaseMode, Integer inputPhaseAddPhase, Long inputPhaseAddPhaseFrom, Long inputPhaseAddMode, Double inputPhasePhaseShift) {
        this.blend = null;
        this.inputPhaseAddMode = inputPhaseAddMode;
        this.inputPhaseAddPhase = inputPhaseAddPhase;
        this.inputPhaseAddPhaseFrom = inputPhaseAddPhaseFrom;
        this.inputPhaseMode = inputPhaseMode;
        this.inputPhasePhaseShift = inputPhasePhaseShift;
        this.maskingCompositeOverLayer = null;
        this.maskingMaskingMode = null;
        this.maskingMaskLayer = null;
        this.modifyChangeEmptyPixels = null;
        this.modifyModify = null;
        this.modifyModifyAlpha = null;
        this.outputCycleCycles = null;
        this.outputCycleInterpolatePalette = null;
        this.outputCyclePalette = null;
        this.outputCycleUsePresetPalette = null;
        this.pixelSelectionMatchingColor = null;
        this.pixelSelectionMatchingMode = null;
        this.pixelSelectionMatchingSoftness = null;
        this.pixelSelectionMatchingTolerance = null;
    }

    /**
     * Creates options for `CreateColoramaOptions` with positional values.
     */
    public CreateColoramaOptions(Long inputPhaseMode, Integer inputPhaseAddPhase, Long inputPhaseAddPhaseFrom, Long inputPhaseAddMode, Double inputPhasePhaseShift, Long outputCycleUsePresetPalette) {
        this.blend = null;
        this.inputPhaseAddMode = inputPhaseAddMode;
        this.inputPhaseAddPhase = inputPhaseAddPhase;
        this.inputPhaseAddPhaseFrom = inputPhaseAddPhaseFrom;
        this.inputPhaseMode = inputPhaseMode;
        this.inputPhasePhaseShift = inputPhasePhaseShift;
        this.maskingCompositeOverLayer = null;
        this.maskingMaskingMode = null;
        this.maskingMaskLayer = null;
        this.modifyChangeEmptyPixels = null;
        this.modifyModify = null;
        this.modifyModifyAlpha = null;
        this.outputCycleCycles = null;
        this.outputCycleInterpolatePalette = null;
        this.outputCyclePalette = null;
        this.outputCycleUsePresetPalette = outputCycleUsePresetPalette;
        this.pixelSelectionMatchingColor = null;
        this.pixelSelectionMatchingMode = null;
        this.pixelSelectionMatchingSoftness = null;
        this.pixelSelectionMatchingTolerance = null;
    }

    /**
     * Creates options for `CreateColoramaOptions` with positional values.
     */
    public CreateColoramaOptions(Long inputPhaseMode, Integer inputPhaseAddPhase, Long inputPhaseAddPhaseFrom, Long inputPhaseAddMode, Double inputPhasePhaseShift, Long outputCycleUsePresetPalette, String outputCyclePalette) {
        this.blend = null;
        this.inputPhaseAddMode = inputPhaseAddMode;
        this.inputPhaseAddPhase = inputPhaseAddPhase;
        this.inputPhaseAddPhaseFrom = inputPhaseAddPhaseFrom;
        this.inputPhaseMode = inputPhaseMode;
        this.inputPhasePhaseShift = inputPhasePhaseShift;
        this.maskingCompositeOverLayer = null;
        this.maskingMaskingMode = null;
        this.maskingMaskLayer = null;
        this.modifyChangeEmptyPixels = null;
        this.modifyModify = null;
        this.modifyModifyAlpha = null;
        this.outputCycleCycles = null;
        this.outputCycleInterpolatePalette = null;
        this.outputCyclePalette = outputCyclePalette;
        this.outputCycleUsePresetPalette = outputCycleUsePresetPalette;
        this.pixelSelectionMatchingColor = null;
        this.pixelSelectionMatchingMode = null;
        this.pixelSelectionMatchingSoftness = null;
        this.pixelSelectionMatchingTolerance = null;
    }

    /**
     * Creates options for `CreateColoramaOptions` with positional values.
     */
    public CreateColoramaOptions(Long inputPhaseMode, Integer inputPhaseAddPhase, Long inputPhaseAddPhaseFrom, Long inputPhaseAddMode, Double inputPhasePhaseShift, Long outputCycleUsePresetPalette, String outputCyclePalette, Double outputCycleCycles) {
        this.blend = null;
        this.inputPhaseAddMode = inputPhaseAddMode;
        this.inputPhaseAddPhase = inputPhaseAddPhase;
        this.inputPhaseAddPhaseFrom = inputPhaseAddPhaseFrom;
        this.inputPhaseMode = inputPhaseMode;
        this.inputPhasePhaseShift = inputPhasePhaseShift;
        this.maskingCompositeOverLayer = null;
        this.maskingMaskingMode = null;
        this.maskingMaskLayer = null;
        this.modifyChangeEmptyPixels = null;
        this.modifyModify = null;
        this.modifyModifyAlpha = null;
        this.outputCycleCycles = outputCycleCycles;
        this.outputCycleInterpolatePalette = null;
        this.outputCyclePalette = outputCyclePalette;
        this.outputCycleUsePresetPalette = outputCycleUsePresetPalette;
        this.pixelSelectionMatchingColor = null;
        this.pixelSelectionMatchingMode = null;
        this.pixelSelectionMatchingSoftness = null;
        this.pixelSelectionMatchingTolerance = null;
    }

    /**
     * Creates options for `CreateColoramaOptions` with positional values.
     */
    public CreateColoramaOptions(Long inputPhaseMode, Integer inputPhaseAddPhase, Long inputPhaseAddPhaseFrom, Long inputPhaseAddMode, Double inputPhasePhaseShift, Long outputCycleUsePresetPalette, String outputCyclePalette, Double outputCycleCycles, Boolean outputCycleInterpolatePalette) {
        this.blend = null;
        this.inputPhaseAddMode = inputPhaseAddMode;
        this.inputPhaseAddPhase = inputPhaseAddPhase;
        this.inputPhaseAddPhaseFrom = inputPhaseAddPhaseFrom;
        this.inputPhaseMode = inputPhaseMode;
        this.inputPhasePhaseShift = inputPhasePhaseShift;
        this.maskingCompositeOverLayer = null;
        this.maskingMaskingMode = null;
        this.maskingMaskLayer = null;
        this.modifyChangeEmptyPixels = null;
        this.modifyModify = null;
        this.modifyModifyAlpha = null;
        this.outputCycleCycles = outputCycleCycles;
        this.outputCycleInterpolatePalette = outputCycleInterpolatePalette;
        this.outputCyclePalette = outputCyclePalette;
        this.outputCycleUsePresetPalette = outputCycleUsePresetPalette;
        this.pixelSelectionMatchingColor = null;
        this.pixelSelectionMatchingMode = null;
        this.pixelSelectionMatchingSoftness = null;
        this.pixelSelectionMatchingTolerance = null;
    }

    /**
     * Creates options for `CreateColoramaOptions` with positional values.
     */
    public CreateColoramaOptions(Long inputPhaseMode, Integer inputPhaseAddPhase, Long inputPhaseAddPhaseFrom, Long inputPhaseAddMode, Double inputPhasePhaseShift, Long outputCycleUsePresetPalette, String outputCyclePalette, Double outputCycleCycles, Boolean outputCycleInterpolatePalette, Long modifyModify) {
        this.blend = null;
        this.inputPhaseAddMode = inputPhaseAddMode;
        this.inputPhaseAddPhase = inputPhaseAddPhase;
        this.inputPhaseAddPhaseFrom = inputPhaseAddPhaseFrom;
        this.inputPhaseMode = inputPhaseMode;
        this.inputPhasePhaseShift = inputPhasePhaseShift;
        this.maskingCompositeOverLayer = null;
        this.maskingMaskingMode = null;
        this.maskingMaskLayer = null;
        this.modifyChangeEmptyPixels = null;
        this.modifyModify = modifyModify;
        this.modifyModifyAlpha = null;
        this.outputCycleCycles = outputCycleCycles;
        this.outputCycleInterpolatePalette = outputCycleInterpolatePalette;
        this.outputCyclePalette = outputCyclePalette;
        this.outputCycleUsePresetPalette = outputCycleUsePresetPalette;
        this.pixelSelectionMatchingColor = null;
        this.pixelSelectionMatchingMode = null;
        this.pixelSelectionMatchingSoftness = null;
        this.pixelSelectionMatchingTolerance = null;
    }

    /**
     * Creates options for `CreateColoramaOptions` with positional values.
     */
    public CreateColoramaOptions(Long inputPhaseMode, Integer inputPhaseAddPhase, Long inputPhaseAddPhaseFrom, Long inputPhaseAddMode, Double inputPhasePhaseShift, Long outputCycleUsePresetPalette, String outputCyclePalette, Double outputCycleCycles, Boolean outputCycleInterpolatePalette, Long modifyModify, Boolean modifyModifyAlpha) {
        this.blend = null;
        this.inputPhaseAddMode = inputPhaseAddMode;
        this.inputPhaseAddPhase = inputPhaseAddPhase;
        this.inputPhaseAddPhaseFrom = inputPhaseAddPhaseFrom;
        this.inputPhaseMode = inputPhaseMode;
        this.inputPhasePhaseShift = inputPhasePhaseShift;
        this.maskingCompositeOverLayer = null;
        this.maskingMaskingMode = null;
        this.maskingMaskLayer = null;
        this.modifyChangeEmptyPixels = null;
        this.modifyModify = modifyModify;
        this.modifyModifyAlpha = modifyModifyAlpha;
        this.outputCycleCycles = outputCycleCycles;
        this.outputCycleInterpolatePalette = outputCycleInterpolatePalette;
        this.outputCyclePalette = outputCyclePalette;
        this.outputCycleUsePresetPalette = outputCycleUsePresetPalette;
        this.pixelSelectionMatchingColor = null;
        this.pixelSelectionMatchingMode = null;
        this.pixelSelectionMatchingSoftness = null;
        this.pixelSelectionMatchingTolerance = null;
    }

    /**
     * Creates options for `CreateColoramaOptions` with positional values.
     */
    public CreateColoramaOptions(Long inputPhaseMode, Integer inputPhaseAddPhase, Long inputPhaseAddPhaseFrom, Long inputPhaseAddMode, Double inputPhasePhaseShift, Long outputCycleUsePresetPalette, String outputCyclePalette, Double outputCycleCycles, Boolean outputCycleInterpolatePalette, Long modifyModify, Boolean modifyModifyAlpha, Boolean modifyChangeEmptyPixels) {
        this.blend = null;
        this.inputPhaseAddMode = inputPhaseAddMode;
        this.inputPhaseAddPhase = inputPhaseAddPhase;
        this.inputPhaseAddPhaseFrom = inputPhaseAddPhaseFrom;
        this.inputPhaseMode = inputPhaseMode;
        this.inputPhasePhaseShift = inputPhasePhaseShift;
        this.maskingCompositeOverLayer = null;
        this.maskingMaskingMode = null;
        this.maskingMaskLayer = null;
        this.modifyChangeEmptyPixels = modifyChangeEmptyPixels;
        this.modifyModify = modifyModify;
        this.modifyModifyAlpha = modifyModifyAlpha;
        this.outputCycleCycles = outputCycleCycles;
        this.outputCycleInterpolatePalette = outputCycleInterpolatePalette;
        this.outputCyclePalette = outputCyclePalette;
        this.outputCycleUsePresetPalette = outputCycleUsePresetPalette;
        this.pixelSelectionMatchingColor = null;
        this.pixelSelectionMatchingMode = null;
        this.pixelSelectionMatchingSoftness = null;
        this.pixelSelectionMatchingTolerance = null;
    }

    /**
     * Creates options for `CreateColoramaOptions` with positional values.
     */
    public CreateColoramaOptions(Long inputPhaseMode, Integer inputPhaseAddPhase, Long inputPhaseAddPhaseFrom, Long inputPhaseAddMode, Double inputPhasePhaseShift, Long outputCycleUsePresetPalette, String outputCyclePalette, Double outputCycleCycles, Boolean outputCycleInterpolatePalette, Long modifyModify, Boolean modifyModifyAlpha, Boolean modifyChangeEmptyPixels, Color4 pixelSelectionMatchingColor) {
        this.blend = null;
        this.inputPhaseAddMode = inputPhaseAddMode;
        this.inputPhaseAddPhase = inputPhaseAddPhase;
        this.inputPhaseAddPhaseFrom = inputPhaseAddPhaseFrom;
        this.inputPhaseMode = inputPhaseMode;
        this.inputPhasePhaseShift = inputPhasePhaseShift;
        this.maskingCompositeOverLayer = null;
        this.maskingMaskingMode = null;
        this.maskingMaskLayer = null;
        this.modifyChangeEmptyPixels = modifyChangeEmptyPixels;
        this.modifyModify = modifyModify;
        this.modifyModifyAlpha = modifyModifyAlpha;
        this.outputCycleCycles = outputCycleCycles;
        this.outputCycleInterpolatePalette = outputCycleInterpolatePalette;
        this.outputCyclePalette = outputCyclePalette;
        this.outputCycleUsePresetPalette = outputCycleUsePresetPalette;
        this.pixelSelectionMatchingColor = pixelSelectionMatchingColor;
        this.pixelSelectionMatchingMode = null;
        this.pixelSelectionMatchingSoftness = null;
        this.pixelSelectionMatchingTolerance = null;
    }

    /**
     * Creates options for `CreateColoramaOptions` with positional values.
     */
    public CreateColoramaOptions(Long inputPhaseMode, Integer inputPhaseAddPhase, Long inputPhaseAddPhaseFrom, Long inputPhaseAddMode, Double inputPhasePhaseShift, Long outputCycleUsePresetPalette, String outputCyclePalette, Double outputCycleCycles, Boolean outputCycleInterpolatePalette, Long modifyModify, Boolean modifyModifyAlpha, Boolean modifyChangeEmptyPixels, Color4 pixelSelectionMatchingColor, Double pixelSelectionMatchingTolerance) {
        this.blend = null;
        this.inputPhaseAddMode = inputPhaseAddMode;
        this.inputPhaseAddPhase = inputPhaseAddPhase;
        this.inputPhaseAddPhaseFrom = inputPhaseAddPhaseFrom;
        this.inputPhaseMode = inputPhaseMode;
        this.inputPhasePhaseShift = inputPhasePhaseShift;
        this.maskingCompositeOverLayer = null;
        this.maskingMaskingMode = null;
        this.maskingMaskLayer = null;
        this.modifyChangeEmptyPixels = modifyChangeEmptyPixels;
        this.modifyModify = modifyModify;
        this.modifyModifyAlpha = modifyModifyAlpha;
        this.outputCycleCycles = outputCycleCycles;
        this.outputCycleInterpolatePalette = outputCycleInterpolatePalette;
        this.outputCyclePalette = outputCyclePalette;
        this.outputCycleUsePresetPalette = outputCycleUsePresetPalette;
        this.pixelSelectionMatchingColor = pixelSelectionMatchingColor;
        this.pixelSelectionMatchingMode = null;
        this.pixelSelectionMatchingSoftness = null;
        this.pixelSelectionMatchingTolerance = pixelSelectionMatchingTolerance;
    }

    /**
     * Creates options for `CreateColoramaOptions` with positional values.
     */
    public CreateColoramaOptions(Long inputPhaseMode, Integer inputPhaseAddPhase, Long inputPhaseAddPhaseFrom, Long inputPhaseAddMode, Double inputPhasePhaseShift, Long outputCycleUsePresetPalette, String outputCyclePalette, Double outputCycleCycles, Boolean outputCycleInterpolatePalette, Long modifyModify, Boolean modifyModifyAlpha, Boolean modifyChangeEmptyPixels, Color4 pixelSelectionMatchingColor, Double pixelSelectionMatchingTolerance, Double pixelSelectionMatchingSoftness) {
        this.blend = null;
        this.inputPhaseAddMode = inputPhaseAddMode;
        this.inputPhaseAddPhase = inputPhaseAddPhase;
        this.inputPhaseAddPhaseFrom = inputPhaseAddPhaseFrom;
        this.inputPhaseMode = inputPhaseMode;
        this.inputPhasePhaseShift = inputPhasePhaseShift;
        this.maskingCompositeOverLayer = null;
        this.maskingMaskingMode = null;
        this.maskingMaskLayer = null;
        this.modifyChangeEmptyPixels = modifyChangeEmptyPixels;
        this.modifyModify = modifyModify;
        this.modifyModifyAlpha = modifyModifyAlpha;
        this.outputCycleCycles = outputCycleCycles;
        this.outputCycleInterpolatePalette = outputCycleInterpolatePalette;
        this.outputCyclePalette = outputCyclePalette;
        this.outputCycleUsePresetPalette = outputCycleUsePresetPalette;
        this.pixelSelectionMatchingColor = pixelSelectionMatchingColor;
        this.pixelSelectionMatchingMode = null;
        this.pixelSelectionMatchingSoftness = pixelSelectionMatchingSoftness;
        this.pixelSelectionMatchingTolerance = pixelSelectionMatchingTolerance;
    }

    /**
     * Creates options for `CreateColoramaOptions` with positional values.
     */
    public CreateColoramaOptions(Long inputPhaseMode, Integer inputPhaseAddPhase, Long inputPhaseAddPhaseFrom, Long inputPhaseAddMode, Double inputPhasePhaseShift, Long outputCycleUsePresetPalette, String outputCyclePalette, Double outputCycleCycles, Boolean outputCycleInterpolatePalette, Long modifyModify, Boolean modifyModifyAlpha, Boolean modifyChangeEmptyPixels, Color4 pixelSelectionMatchingColor, Double pixelSelectionMatchingTolerance, Double pixelSelectionMatchingSoftness, Long pixelSelectionMatchingMode) {
        this.blend = null;
        this.inputPhaseAddMode = inputPhaseAddMode;
        this.inputPhaseAddPhase = inputPhaseAddPhase;
        this.inputPhaseAddPhaseFrom = inputPhaseAddPhaseFrom;
        this.inputPhaseMode = inputPhaseMode;
        this.inputPhasePhaseShift = inputPhasePhaseShift;
        this.maskingCompositeOverLayer = null;
        this.maskingMaskingMode = null;
        this.maskingMaskLayer = null;
        this.modifyChangeEmptyPixels = modifyChangeEmptyPixels;
        this.modifyModify = modifyModify;
        this.modifyModifyAlpha = modifyModifyAlpha;
        this.outputCycleCycles = outputCycleCycles;
        this.outputCycleInterpolatePalette = outputCycleInterpolatePalette;
        this.outputCyclePalette = outputCyclePalette;
        this.outputCycleUsePresetPalette = outputCycleUsePresetPalette;
        this.pixelSelectionMatchingColor = pixelSelectionMatchingColor;
        this.pixelSelectionMatchingMode = pixelSelectionMatchingMode;
        this.pixelSelectionMatchingSoftness = pixelSelectionMatchingSoftness;
        this.pixelSelectionMatchingTolerance = pixelSelectionMatchingTolerance;
    }

    /**
     * Creates options for `CreateColoramaOptions` with positional values.
     */
    public CreateColoramaOptions(Long inputPhaseMode, Integer inputPhaseAddPhase, Long inputPhaseAddPhaseFrom, Long inputPhaseAddMode, Double inputPhasePhaseShift, Long outputCycleUsePresetPalette, String outputCyclePalette, Double outputCycleCycles, Boolean outputCycleInterpolatePalette, Long modifyModify, Boolean modifyModifyAlpha, Boolean modifyChangeEmptyPixels, Color4 pixelSelectionMatchingColor, Double pixelSelectionMatchingTolerance, Double pixelSelectionMatchingSoftness, Long pixelSelectionMatchingMode, Integer maskingMaskLayer) {
        this.blend = null;
        this.inputPhaseAddMode = inputPhaseAddMode;
        this.inputPhaseAddPhase = inputPhaseAddPhase;
        this.inputPhaseAddPhaseFrom = inputPhaseAddPhaseFrom;
        this.inputPhaseMode = inputPhaseMode;
        this.inputPhasePhaseShift = inputPhasePhaseShift;
        this.maskingCompositeOverLayer = null;
        this.maskingMaskingMode = null;
        this.maskingMaskLayer = maskingMaskLayer;
        this.modifyChangeEmptyPixels = modifyChangeEmptyPixels;
        this.modifyModify = modifyModify;
        this.modifyModifyAlpha = modifyModifyAlpha;
        this.outputCycleCycles = outputCycleCycles;
        this.outputCycleInterpolatePalette = outputCycleInterpolatePalette;
        this.outputCyclePalette = outputCyclePalette;
        this.outputCycleUsePresetPalette = outputCycleUsePresetPalette;
        this.pixelSelectionMatchingColor = pixelSelectionMatchingColor;
        this.pixelSelectionMatchingMode = pixelSelectionMatchingMode;
        this.pixelSelectionMatchingSoftness = pixelSelectionMatchingSoftness;
        this.pixelSelectionMatchingTolerance = pixelSelectionMatchingTolerance;
    }

    /**
     * Creates options for `CreateColoramaOptions` with positional values.
     */
    public CreateColoramaOptions(Long inputPhaseMode, Integer inputPhaseAddPhase, Long inputPhaseAddPhaseFrom, Long inputPhaseAddMode, Double inputPhasePhaseShift, Long outputCycleUsePresetPalette, String outputCyclePalette, Double outputCycleCycles, Boolean outputCycleInterpolatePalette, Long modifyModify, Boolean modifyModifyAlpha, Boolean modifyChangeEmptyPixels, Color4 pixelSelectionMatchingColor, Double pixelSelectionMatchingTolerance, Double pixelSelectionMatchingSoftness, Long pixelSelectionMatchingMode, Integer maskingMaskLayer, Long maskingMaskingMode) {
        this.blend = null;
        this.inputPhaseAddMode = inputPhaseAddMode;
        this.inputPhaseAddPhase = inputPhaseAddPhase;
        this.inputPhaseAddPhaseFrom = inputPhaseAddPhaseFrom;
        this.inputPhaseMode = inputPhaseMode;
        this.inputPhasePhaseShift = inputPhasePhaseShift;
        this.maskingCompositeOverLayer = null;
        this.maskingMaskingMode = maskingMaskingMode;
        this.maskingMaskLayer = maskingMaskLayer;
        this.modifyChangeEmptyPixels = modifyChangeEmptyPixels;
        this.modifyModify = modifyModify;
        this.modifyModifyAlpha = modifyModifyAlpha;
        this.outputCycleCycles = outputCycleCycles;
        this.outputCycleInterpolatePalette = outputCycleInterpolatePalette;
        this.outputCyclePalette = outputCyclePalette;
        this.outputCycleUsePresetPalette = outputCycleUsePresetPalette;
        this.pixelSelectionMatchingColor = pixelSelectionMatchingColor;
        this.pixelSelectionMatchingMode = pixelSelectionMatchingMode;
        this.pixelSelectionMatchingSoftness = pixelSelectionMatchingSoftness;
        this.pixelSelectionMatchingTolerance = pixelSelectionMatchingTolerance;
    }

    /**
     * Creates options for `CreateColoramaOptions` with positional values.
     */
    public CreateColoramaOptions(Long inputPhaseMode, Integer inputPhaseAddPhase, Long inputPhaseAddPhaseFrom, Long inputPhaseAddMode, Double inputPhasePhaseShift, Long outputCycleUsePresetPalette, String outputCyclePalette, Double outputCycleCycles, Boolean outputCycleInterpolatePalette, Long modifyModify, Boolean modifyModifyAlpha, Boolean modifyChangeEmptyPixels, Color4 pixelSelectionMatchingColor, Double pixelSelectionMatchingTolerance, Double pixelSelectionMatchingSoftness, Long pixelSelectionMatchingMode, Integer maskingMaskLayer, Long maskingMaskingMode, Boolean maskingCompositeOverLayer) {
        this.blend = null;
        this.inputPhaseAddMode = inputPhaseAddMode;
        this.inputPhaseAddPhase = inputPhaseAddPhase;
        this.inputPhaseAddPhaseFrom = inputPhaseAddPhaseFrom;
        this.inputPhaseMode = inputPhaseMode;
        this.inputPhasePhaseShift = inputPhasePhaseShift;
        this.maskingCompositeOverLayer = maskingCompositeOverLayer;
        this.maskingMaskingMode = maskingMaskingMode;
        this.maskingMaskLayer = maskingMaskLayer;
        this.modifyChangeEmptyPixels = modifyChangeEmptyPixels;
        this.modifyModify = modifyModify;
        this.modifyModifyAlpha = modifyModifyAlpha;
        this.outputCycleCycles = outputCycleCycles;
        this.outputCycleInterpolatePalette = outputCycleInterpolatePalette;
        this.outputCyclePalette = outputCyclePalette;
        this.outputCycleUsePresetPalette = outputCycleUsePresetPalette;
        this.pixelSelectionMatchingColor = pixelSelectionMatchingColor;
        this.pixelSelectionMatchingMode = pixelSelectionMatchingMode;
        this.pixelSelectionMatchingSoftness = pixelSelectionMatchingSoftness;
        this.pixelSelectionMatchingTolerance = pixelSelectionMatchingTolerance;
    }

    /**
     * Creates options for `CreateColoramaOptions` with positional values.
     */
    public CreateColoramaOptions(Long inputPhaseMode, Integer inputPhaseAddPhase, Long inputPhaseAddPhaseFrom, Long inputPhaseAddMode, Double inputPhasePhaseShift, Long outputCycleUsePresetPalette, String outputCyclePalette, Double outputCycleCycles, Boolean outputCycleInterpolatePalette, Long modifyModify, Boolean modifyModifyAlpha, Boolean modifyChangeEmptyPixels, Color4 pixelSelectionMatchingColor, Double pixelSelectionMatchingTolerance, Double pixelSelectionMatchingSoftness, Long pixelSelectionMatchingMode, Integer maskingMaskLayer, Long maskingMaskingMode, Boolean maskingCompositeOverLayer, Double blend) {
        this.blend = blend;
        this.inputPhaseAddMode = inputPhaseAddMode;
        this.inputPhaseAddPhase = inputPhaseAddPhase;
        this.inputPhaseAddPhaseFrom = inputPhaseAddPhaseFrom;
        this.inputPhaseMode = inputPhaseMode;
        this.inputPhasePhaseShift = inputPhasePhaseShift;
        this.maskingCompositeOverLayer = maskingCompositeOverLayer;
        this.maskingMaskingMode = maskingMaskingMode;
        this.maskingMaskLayer = maskingMaskLayer;
        this.modifyChangeEmptyPixels = modifyChangeEmptyPixels;
        this.modifyModify = modifyModify;
        this.modifyModifyAlpha = modifyModifyAlpha;
        this.outputCycleCycles = outputCycleCycles;
        this.outputCycleInterpolatePalette = outputCycleInterpolatePalette;
        this.outputCyclePalette = outputCyclePalette;
        this.outputCycleUsePresetPalette = outputCycleUsePresetPalette;
        this.pixelSelectionMatchingColor = pixelSelectionMatchingColor;
        this.pixelSelectionMatchingMode = pixelSelectionMatchingMode;
        this.pixelSelectionMatchingSoftness = pixelSelectionMatchingSoftness;
        this.pixelSelectionMatchingTolerance = pixelSelectionMatchingTolerance;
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
     * Builder for {@link CreateColoramaOptions}.
     */
    public static final class Builder {
        private Double blend;
        private Long inputPhaseAddMode;
        private Integer inputPhaseAddPhase;
        private Long inputPhaseAddPhaseFrom;
        private Long inputPhaseMode;
        private Double inputPhasePhaseShift;
        private Boolean maskingCompositeOverLayer;
        private Long maskingMaskingMode;
        private Integer maskingMaskLayer;
        private Boolean modifyChangeEmptyPixels;
        private Long modifyModify;
        private Boolean modifyModifyAlpha;
        private Double outputCycleCycles;
        private Boolean outputCycleInterpolatePalette;
        private String outputCyclePalette;
        private Long outputCycleUsePresetPalette;
        private Color4 pixelSelectionMatchingColor;
        private Long pixelSelectionMatchingMode;
        private Double pixelSelectionMatchingSoftness;
        private Double pixelSelectionMatchingTolerance;

        /**
         * Blend With Original [range 0..100].
         */
        public Builder blend(Double value) {
            this.blend = value;
            return this;
        }

        /**
         * Add Mode (0: Wrap, 1: Clamp, 2: Average, 3: Screen).
         */
        public Builder inputPhaseAddMode(Long value) {
            this.inputPhaseAddMode = value;
            return this;
        }

        /**
         * Add Phase.
         */
        public Builder inputPhaseAddPhase(Integer value) {
            this.inputPhaseAddPhase = value;
            return this;
        }

        /**
         * Add Phase From (0: Intensity, 1: Red, 2: Green, 3: Blue, 4: Hue, 5: Lightness, 6: Saturation, 7: Value, 8: Alpha, 9: Zero).
         */
        public Builder inputPhaseAddPhaseFrom(Long value) {
            this.inputPhaseAddPhaseFrom = value;
            return this;
        }

        /**
         * Get Phase From (0: Intensity, 1: Red, 2: Green, 3: Blue, 4: Hue, 5: Lightness, 6: Saturation, 7: Value, 8: Alpha, 9: Zero).
         */
        public Builder inputPhaseMode(Long value) {
            this.inputPhaseMode = value;
            return this;
        }

        /**
         * Phase Shift.
         */
        public Builder inputPhasePhaseShift(Double value) {
            this.inputPhasePhaseShift = value;
            return this;
        }

        /**
         * Composite Over Layer.
         */
        public Builder maskingCompositeOverLayer(Boolean value) {
            this.maskingCompositeOverLayer = value;
            return this;
        }

        /**
         * Masking Mode (0: Off, 1: Luminance, 2: Inverted Luminance, 3: Alpha, 4: Inverted Alpha).
         */
        public Builder maskingMaskingMode(Long value) {
            this.maskingMaskingMode = value;
            return this;
        }

        /**
         * Mask Layer.
         */
        public Builder maskingMaskLayer(Integer value) {
            this.maskingMaskLayer = value;
            return this;
        }

        /**
         * Change Empty Pixels.
         */
        public Builder modifyChangeEmptyPixels(Boolean value) {
            this.modifyChangeEmptyPixels = value;
            return this;
        }

        /**
         * Modify (0: All, 1: Red, 2: Green, 3: Blue, 4: Hue, 5: Lightness, 6: Saturation, 7: Value, 8: Red & Green, 9: Green & Blue, 10: Blue & Red, 11: None).
         */
        public Builder modifyModify(Long value) {
            this.modifyModify = value;
            return this;
        }

        /**
         * Modify Alpha.
         */
        public Builder modifyModifyAlpha(Boolean value) {
            this.modifyModifyAlpha = value;
            return this;
        }

        /**
         * Cycle Repetitions [range 0..100].
         */
        public Builder outputCycleCycles(Double value) {
            this.outputCycleCycles = value;
            return this;
        }

        /**
         * Interpolate Palette.
         */
        public Builder outputCycleInterpolatePalette(Boolean value) {
            this.outputCycleInterpolatePalette = value;
            return this;
        }

        /**
         * Output Cycle.
         */
        public Builder outputCyclePalette(String value) {
            this.outputCyclePalette = value;
            return this;
        }

        /**
         * Use Preset Palette (0: Hue Cycle, 1: Ramp Grayscale, 2: Fire, 3: Ice, 4: Ramp Red, 5: Ramp Green, 6: Ramp Blue, 7: Pastel Cycle, 8: Custom).
         */
        public Builder outputCycleUsePresetPalette(Long value) {
            this.outputCycleUsePresetPalette = value;
            return this;
        }

        /**
         * Matching Color.
         */
        public Builder pixelSelectionMatchingColor(Color4 value) {
            this.pixelSelectionMatchingColor = value;
            return this;
        }

        /**
         * Matching Mode (0: Off, 1: RGB, 2: Hue, 3: Chroma).
         */
        public Builder pixelSelectionMatchingMode(Long value) {
            this.pixelSelectionMatchingMode = value;
            return this;
        }

        /**
         * Matching Softness [range 0..100].
         */
        public Builder pixelSelectionMatchingSoftness(Double value) {
            this.pixelSelectionMatchingSoftness = value;
            return this;
        }

        /**
         * Matching Tolerance [range 0..100].
         */
        public Builder pixelSelectionMatchingTolerance(Double value) {
            this.pixelSelectionMatchingTolerance = value;
            return this;
        }

        /**
         * Builds the options.
         *
         * @return the built options
         */
        public CreateColoramaOptions build() {
            return new CreateColoramaOptions(this);
        }
    }
}
