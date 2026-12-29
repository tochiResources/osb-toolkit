package moe.tochi.osbtk.client;

import java.util.List;
import java.util.Map;

/**
 * Request to create the `Fractal` Generate effect.
 */
public final class CreateFractalOptions {
    /**
     * Equation (0: z = z^2 + c, 1: z = z^3 + c, 2: z = z^4 + c).
     */
    public final Long equation;
    /**
     * Cycle Offset.
     */
    public final Double fractalColorCycleOffset;
    /**
     * Cycle Steps [range 1..1000].
     */
    public final Double fractalColorCycleSteps;
    /**
     * Edge Highlight.
     */
    public final Boolean fractalColorEdgeHighlight;
    /**
     * Hue.
     */
    public final Double fractalColorHue;
    /**
     * Overlay.
     */
    public final Boolean fractalColorOverlay;
    /**
     * Palette (0: Lightness Gradient, 1: Hue Wheel, 2: Black And White, 3: Solid Color).
     */
    public final Long fractalColorPalette;
    /**
     * Transparency.
     */
    public final Boolean fractalColorTransparency;
    /**
     * Oversample Factor [range 1..9].
     */
    public final Double highQualitySettingsSamplingFactor;
    /**
     * Oversample Method (0: Edge Detect-Fast-May Miss Pixels, 1: Brute Force-Slow-Every Pixel).
     */
    public final Long highQualitySettingsSamplingMethod;
    /**
     * Escape Limit [range 1..1000].
     */
    public final Double juliaJuliaEscapeLimit;
    /**
     * Magnification [range -5..30].
     */
    public final Double juliaJuliaMagnification;
    /**
     * X (Real) [range -2..2].
     */
    public final Double juliaJuliaX;
    /**
     * Y (Imaginary) [range -2..2].
     */
    public final Double juliaJuliaY;
    /**
     * Escape Limit [range 1..1000].
     */
    public final Double mandelbrotMandelbrotEscapeLimit;
    /**
     * Magnification [range -5..30].
     */
    public final Double mandelbrotMandelbrotMagnification;
    /**
     * X (Real) [range -2..2].
     */
    public final Double mandelbrotMandelbrotX;
    /**
     * Y (Imaginary) [range -2..2].
     */
    public final Double mandelbrotMandelbrotY;
    /**
     * X Offset [range -2..2].
     */
    public final Double postInversionOffsetPostInversionX;
    /**
     * Y Offset [range -2..2].
     */
    public final Double postInversionOffsetPostInversionY;
    /**
     * Set Choice (0: Mandelbrot, 1: Mandelbrot Inverse, 2: Mandelbrot Over Julia, 3: Mandelbrot Inverse Over Julia, 4: Julia, 5: Julia Inverse).
     */
    public final Long setChoice;

    private CreateFractalOptions(Builder builder) {
        this.equation = builder.equation;
        this.fractalColorCycleOffset = builder.fractalColorCycleOffset;
        this.fractalColorCycleSteps = builder.fractalColorCycleSteps;
        this.fractalColorEdgeHighlight = builder.fractalColorEdgeHighlight;
        this.fractalColorHue = builder.fractalColorHue;
        this.fractalColorOverlay = builder.fractalColorOverlay;
        this.fractalColorPalette = builder.fractalColorPalette;
        this.fractalColorTransparency = builder.fractalColorTransparency;
        this.highQualitySettingsSamplingFactor = builder.highQualitySettingsSamplingFactor;
        this.highQualitySettingsSamplingMethod = builder.highQualitySettingsSamplingMethod;
        this.juliaJuliaEscapeLimit = builder.juliaJuliaEscapeLimit;
        this.juliaJuliaMagnification = builder.juliaJuliaMagnification;
        this.juliaJuliaX = builder.juliaJuliaX;
        this.juliaJuliaY = builder.juliaJuliaY;
        this.mandelbrotMandelbrotEscapeLimit = builder.mandelbrotMandelbrotEscapeLimit;
        this.mandelbrotMandelbrotMagnification = builder.mandelbrotMandelbrotMagnification;
        this.mandelbrotMandelbrotX = builder.mandelbrotMandelbrotX;
        this.mandelbrotMandelbrotY = builder.mandelbrotMandelbrotY;
        this.postInversionOffsetPostInversionX = builder.postInversionOffsetPostInversionX;
        this.postInversionOffsetPostInversionY = builder.postInversionOffsetPostInversionY;
        this.setChoice = builder.setChoice;
    }

    /**
     * Creates options for `CreateFractalOptions` with positional values.
     */
    public CreateFractalOptions() {
        this.equation = null;
        this.fractalColorCycleOffset = null;
        this.fractalColorCycleSteps = null;
        this.fractalColorEdgeHighlight = null;
        this.fractalColorHue = null;
        this.fractalColorOverlay = null;
        this.fractalColorPalette = null;
        this.fractalColorTransparency = null;
        this.highQualitySettingsSamplingFactor = null;
        this.highQualitySettingsSamplingMethod = null;
        this.juliaJuliaEscapeLimit = null;
        this.juliaJuliaMagnification = null;
        this.juliaJuliaX = null;
        this.juliaJuliaY = null;
        this.mandelbrotMandelbrotEscapeLimit = null;
        this.mandelbrotMandelbrotMagnification = null;
        this.mandelbrotMandelbrotX = null;
        this.mandelbrotMandelbrotY = null;
        this.postInversionOffsetPostInversionX = null;
        this.postInversionOffsetPostInversionY = null;
        this.setChoice = null;
    }

    /**
     * Creates options for `CreateFractalOptions` with positional values.
     */
    public CreateFractalOptions(Long setChoice) {
        this.equation = null;
        this.fractalColorCycleOffset = null;
        this.fractalColorCycleSteps = null;
        this.fractalColorEdgeHighlight = null;
        this.fractalColorHue = null;
        this.fractalColorOverlay = null;
        this.fractalColorPalette = null;
        this.fractalColorTransparency = null;
        this.highQualitySettingsSamplingFactor = null;
        this.highQualitySettingsSamplingMethod = null;
        this.juliaJuliaEscapeLimit = null;
        this.juliaJuliaMagnification = null;
        this.juliaJuliaX = null;
        this.juliaJuliaY = null;
        this.mandelbrotMandelbrotEscapeLimit = null;
        this.mandelbrotMandelbrotMagnification = null;
        this.mandelbrotMandelbrotX = null;
        this.mandelbrotMandelbrotY = null;
        this.postInversionOffsetPostInversionX = null;
        this.postInversionOffsetPostInversionY = null;
        this.setChoice = setChoice;
    }

    /**
     * Creates options for `CreateFractalOptions` with positional values.
     */
    public CreateFractalOptions(Long setChoice, Long equation) {
        this.equation = equation;
        this.fractalColorCycleOffset = null;
        this.fractalColorCycleSteps = null;
        this.fractalColorEdgeHighlight = null;
        this.fractalColorHue = null;
        this.fractalColorOverlay = null;
        this.fractalColorPalette = null;
        this.fractalColorTransparency = null;
        this.highQualitySettingsSamplingFactor = null;
        this.highQualitySettingsSamplingMethod = null;
        this.juliaJuliaEscapeLimit = null;
        this.juliaJuliaMagnification = null;
        this.juliaJuliaX = null;
        this.juliaJuliaY = null;
        this.mandelbrotMandelbrotEscapeLimit = null;
        this.mandelbrotMandelbrotMagnification = null;
        this.mandelbrotMandelbrotX = null;
        this.mandelbrotMandelbrotY = null;
        this.postInversionOffsetPostInversionX = null;
        this.postInversionOffsetPostInversionY = null;
        this.setChoice = setChoice;
    }

    /**
     * Creates options for `CreateFractalOptions` with positional values.
     */
    public CreateFractalOptions(Long setChoice, Long equation, Double mandelbrotMandelbrotX) {
        this.equation = equation;
        this.fractalColorCycleOffset = null;
        this.fractalColorCycleSteps = null;
        this.fractalColorEdgeHighlight = null;
        this.fractalColorHue = null;
        this.fractalColorOverlay = null;
        this.fractalColorPalette = null;
        this.fractalColorTransparency = null;
        this.highQualitySettingsSamplingFactor = null;
        this.highQualitySettingsSamplingMethod = null;
        this.juliaJuliaEscapeLimit = null;
        this.juliaJuliaMagnification = null;
        this.juliaJuliaX = null;
        this.juliaJuliaY = null;
        this.mandelbrotMandelbrotEscapeLimit = null;
        this.mandelbrotMandelbrotMagnification = null;
        this.mandelbrotMandelbrotX = mandelbrotMandelbrotX;
        this.mandelbrotMandelbrotY = null;
        this.postInversionOffsetPostInversionX = null;
        this.postInversionOffsetPostInversionY = null;
        this.setChoice = setChoice;
    }

    /**
     * Creates options for `CreateFractalOptions` with positional values.
     */
    public CreateFractalOptions(Long setChoice, Long equation, Double mandelbrotMandelbrotX, Double mandelbrotMandelbrotY) {
        this.equation = equation;
        this.fractalColorCycleOffset = null;
        this.fractalColorCycleSteps = null;
        this.fractalColorEdgeHighlight = null;
        this.fractalColorHue = null;
        this.fractalColorOverlay = null;
        this.fractalColorPalette = null;
        this.fractalColorTransparency = null;
        this.highQualitySettingsSamplingFactor = null;
        this.highQualitySettingsSamplingMethod = null;
        this.juliaJuliaEscapeLimit = null;
        this.juliaJuliaMagnification = null;
        this.juliaJuliaX = null;
        this.juliaJuliaY = null;
        this.mandelbrotMandelbrotEscapeLimit = null;
        this.mandelbrotMandelbrotMagnification = null;
        this.mandelbrotMandelbrotX = mandelbrotMandelbrotX;
        this.mandelbrotMandelbrotY = mandelbrotMandelbrotY;
        this.postInversionOffsetPostInversionX = null;
        this.postInversionOffsetPostInversionY = null;
        this.setChoice = setChoice;
    }

    /**
     * Creates options for `CreateFractalOptions` with positional values.
     */
    public CreateFractalOptions(Long setChoice, Long equation, Double mandelbrotMandelbrotX, Double mandelbrotMandelbrotY, Double mandelbrotMandelbrotMagnification) {
        this.equation = equation;
        this.fractalColorCycleOffset = null;
        this.fractalColorCycleSteps = null;
        this.fractalColorEdgeHighlight = null;
        this.fractalColorHue = null;
        this.fractalColorOverlay = null;
        this.fractalColorPalette = null;
        this.fractalColorTransparency = null;
        this.highQualitySettingsSamplingFactor = null;
        this.highQualitySettingsSamplingMethod = null;
        this.juliaJuliaEscapeLimit = null;
        this.juliaJuliaMagnification = null;
        this.juliaJuliaX = null;
        this.juliaJuliaY = null;
        this.mandelbrotMandelbrotEscapeLimit = null;
        this.mandelbrotMandelbrotMagnification = mandelbrotMandelbrotMagnification;
        this.mandelbrotMandelbrotX = mandelbrotMandelbrotX;
        this.mandelbrotMandelbrotY = mandelbrotMandelbrotY;
        this.postInversionOffsetPostInversionX = null;
        this.postInversionOffsetPostInversionY = null;
        this.setChoice = setChoice;
    }

    /**
     * Creates options for `CreateFractalOptions` with positional values.
     */
    public CreateFractalOptions(Long setChoice, Long equation, Double mandelbrotMandelbrotX, Double mandelbrotMandelbrotY, Double mandelbrotMandelbrotMagnification, Double mandelbrotMandelbrotEscapeLimit) {
        this.equation = equation;
        this.fractalColorCycleOffset = null;
        this.fractalColorCycleSteps = null;
        this.fractalColorEdgeHighlight = null;
        this.fractalColorHue = null;
        this.fractalColorOverlay = null;
        this.fractalColorPalette = null;
        this.fractalColorTransparency = null;
        this.highQualitySettingsSamplingFactor = null;
        this.highQualitySettingsSamplingMethod = null;
        this.juliaJuliaEscapeLimit = null;
        this.juliaJuliaMagnification = null;
        this.juliaJuliaX = null;
        this.juliaJuliaY = null;
        this.mandelbrotMandelbrotEscapeLimit = mandelbrotMandelbrotEscapeLimit;
        this.mandelbrotMandelbrotMagnification = mandelbrotMandelbrotMagnification;
        this.mandelbrotMandelbrotX = mandelbrotMandelbrotX;
        this.mandelbrotMandelbrotY = mandelbrotMandelbrotY;
        this.postInversionOffsetPostInversionX = null;
        this.postInversionOffsetPostInversionY = null;
        this.setChoice = setChoice;
    }

    /**
     * Creates options for `CreateFractalOptions` with positional values.
     */
    public CreateFractalOptions(Long setChoice, Long equation, Double mandelbrotMandelbrotX, Double mandelbrotMandelbrotY, Double mandelbrotMandelbrotMagnification, Double mandelbrotMandelbrotEscapeLimit, Double juliaJuliaX) {
        this.equation = equation;
        this.fractalColorCycleOffset = null;
        this.fractalColorCycleSteps = null;
        this.fractalColorEdgeHighlight = null;
        this.fractalColorHue = null;
        this.fractalColorOverlay = null;
        this.fractalColorPalette = null;
        this.fractalColorTransparency = null;
        this.highQualitySettingsSamplingFactor = null;
        this.highQualitySettingsSamplingMethod = null;
        this.juliaJuliaEscapeLimit = null;
        this.juliaJuliaMagnification = null;
        this.juliaJuliaX = juliaJuliaX;
        this.juliaJuliaY = null;
        this.mandelbrotMandelbrotEscapeLimit = mandelbrotMandelbrotEscapeLimit;
        this.mandelbrotMandelbrotMagnification = mandelbrotMandelbrotMagnification;
        this.mandelbrotMandelbrotX = mandelbrotMandelbrotX;
        this.mandelbrotMandelbrotY = mandelbrotMandelbrotY;
        this.postInversionOffsetPostInversionX = null;
        this.postInversionOffsetPostInversionY = null;
        this.setChoice = setChoice;
    }

    /**
     * Creates options for `CreateFractalOptions` with positional values.
     */
    public CreateFractalOptions(Long setChoice, Long equation, Double mandelbrotMandelbrotX, Double mandelbrotMandelbrotY, Double mandelbrotMandelbrotMagnification, Double mandelbrotMandelbrotEscapeLimit, Double juliaJuliaX, Double juliaJuliaY) {
        this.equation = equation;
        this.fractalColorCycleOffset = null;
        this.fractalColorCycleSteps = null;
        this.fractalColorEdgeHighlight = null;
        this.fractalColorHue = null;
        this.fractalColorOverlay = null;
        this.fractalColorPalette = null;
        this.fractalColorTransparency = null;
        this.highQualitySettingsSamplingFactor = null;
        this.highQualitySettingsSamplingMethod = null;
        this.juliaJuliaEscapeLimit = null;
        this.juliaJuliaMagnification = null;
        this.juliaJuliaX = juliaJuliaX;
        this.juliaJuliaY = juliaJuliaY;
        this.mandelbrotMandelbrotEscapeLimit = mandelbrotMandelbrotEscapeLimit;
        this.mandelbrotMandelbrotMagnification = mandelbrotMandelbrotMagnification;
        this.mandelbrotMandelbrotX = mandelbrotMandelbrotX;
        this.mandelbrotMandelbrotY = mandelbrotMandelbrotY;
        this.postInversionOffsetPostInversionX = null;
        this.postInversionOffsetPostInversionY = null;
        this.setChoice = setChoice;
    }

    /**
     * Creates options for `CreateFractalOptions` with positional values.
     */
    public CreateFractalOptions(Long setChoice, Long equation, Double mandelbrotMandelbrotX, Double mandelbrotMandelbrotY, Double mandelbrotMandelbrotMagnification, Double mandelbrotMandelbrotEscapeLimit, Double juliaJuliaX, Double juliaJuliaY, Double juliaJuliaMagnification) {
        this.equation = equation;
        this.fractalColorCycleOffset = null;
        this.fractalColorCycleSteps = null;
        this.fractalColorEdgeHighlight = null;
        this.fractalColorHue = null;
        this.fractalColorOverlay = null;
        this.fractalColorPalette = null;
        this.fractalColorTransparency = null;
        this.highQualitySettingsSamplingFactor = null;
        this.highQualitySettingsSamplingMethod = null;
        this.juliaJuliaEscapeLimit = null;
        this.juliaJuliaMagnification = juliaJuliaMagnification;
        this.juliaJuliaX = juliaJuliaX;
        this.juliaJuliaY = juliaJuliaY;
        this.mandelbrotMandelbrotEscapeLimit = mandelbrotMandelbrotEscapeLimit;
        this.mandelbrotMandelbrotMagnification = mandelbrotMandelbrotMagnification;
        this.mandelbrotMandelbrotX = mandelbrotMandelbrotX;
        this.mandelbrotMandelbrotY = mandelbrotMandelbrotY;
        this.postInversionOffsetPostInversionX = null;
        this.postInversionOffsetPostInversionY = null;
        this.setChoice = setChoice;
    }

    /**
     * Creates options for `CreateFractalOptions` with positional values.
     */
    public CreateFractalOptions(Long setChoice, Long equation, Double mandelbrotMandelbrotX, Double mandelbrotMandelbrotY, Double mandelbrotMandelbrotMagnification, Double mandelbrotMandelbrotEscapeLimit, Double juliaJuliaX, Double juliaJuliaY, Double juliaJuliaMagnification, Double juliaJuliaEscapeLimit) {
        this.equation = equation;
        this.fractalColorCycleOffset = null;
        this.fractalColorCycleSteps = null;
        this.fractalColorEdgeHighlight = null;
        this.fractalColorHue = null;
        this.fractalColorOverlay = null;
        this.fractalColorPalette = null;
        this.fractalColorTransparency = null;
        this.highQualitySettingsSamplingFactor = null;
        this.highQualitySettingsSamplingMethod = null;
        this.juliaJuliaEscapeLimit = juliaJuliaEscapeLimit;
        this.juliaJuliaMagnification = juliaJuliaMagnification;
        this.juliaJuliaX = juliaJuliaX;
        this.juliaJuliaY = juliaJuliaY;
        this.mandelbrotMandelbrotEscapeLimit = mandelbrotMandelbrotEscapeLimit;
        this.mandelbrotMandelbrotMagnification = mandelbrotMandelbrotMagnification;
        this.mandelbrotMandelbrotX = mandelbrotMandelbrotX;
        this.mandelbrotMandelbrotY = mandelbrotMandelbrotY;
        this.postInversionOffsetPostInversionX = null;
        this.postInversionOffsetPostInversionY = null;
        this.setChoice = setChoice;
    }

    /**
     * Creates options for `CreateFractalOptions` with positional values.
     */
    public CreateFractalOptions(Long setChoice, Long equation, Double mandelbrotMandelbrotX, Double mandelbrotMandelbrotY, Double mandelbrotMandelbrotMagnification, Double mandelbrotMandelbrotEscapeLimit, Double juliaJuliaX, Double juliaJuliaY, Double juliaJuliaMagnification, Double juliaJuliaEscapeLimit, Double postInversionOffsetPostInversionX) {
        this.equation = equation;
        this.fractalColorCycleOffset = null;
        this.fractalColorCycleSteps = null;
        this.fractalColorEdgeHighlight = null;
        this.fractalColorHue = null;
        this.fractalColorOverlay = null;
        this.fractalColorPalette = null;
        this.fractalColorTransparency = null;
        this.highQualitySettingsSamplingFactor = null;
        this.highQualitySettingsSamplingMethod = null;
        this.juliaJuliaEscapeLimit = juliaJuliaEscapeLimit;
        this.juliaJuliaMagnification = juliaJuliaMagnification;
        this.juliaJuliaX = juliaJuliaX;
        this.juliaJuliaY = juliaJuliaY;
        this.mandelbrotMandelbrotEscapeLimit = mandelbrotMandelbrotEscapeLimit;
        this.mandelbrotMandelbrotMagnification = mandelbrotMandelbrotMagnification;
        this.mandelbrotMandelbrotX = mandelbrotMandelbrotX;
        this.mandelbrotMandelbrotY = mandelbrotMandelbrotY;
        this.postInversionOffsetPostInversionX = postInversionOffsetPostInversionX;
        this.postInversionOffsetPostInversionY = null;
        this.setChoice = setChoice;
    }

    /**
     * Creates options for `CreateFractalOptions` with positional values.
     */
    public CreateFractalOptions(Long setChoice, Long equation, Double mandelbrotMandelbrotX, Double mandelbrotMandelbrotY, Double mandelbrotMandelbrotMagnification, Double mandelbrotMandelbrotEscapeLimit, Double juliaJuliaX, Double juliaJuliaY, Double juliaJuliaMagnification, Double juliaJuliaEscapeLimit, Double postInversionOffsetPostInversionX, Double postInversionOffsetPostInversionY) {
        this.equation = equation;
        this.fractalColorCycleOffset = null;
        this.fractalColorCycleSteps = null;
        this.fractalColorEdgeHighlight = null;
        this.fractalColorHue = null;
        this.fractalColorOverlay = null;
        this.fractalColorPalette = null;
        this.fractalColorTransparency = null;
        this.highQualitySettingsSamplingFactor = null;
        this.highQualitySettingsSamplingMethod = null;
        this.juliaJuliaEscapeLimit = juliaJuliaEscapeLimit;
        this.juliaJuliaMagnification = juliaJuliaMagnification;
        this.juliaJuliaX = juliaJuliaX;
        this.juliaJuliaY = juliaJuliaY;
        this.mandelbrotMandelbrotEscapeLimit = mandelbrotMandelbrotEscapeLimit;
        this.mandelbrotMandelbrotMagnification = mandelbrotMandelbrotMagnification;
        this.mandelbrotMandelbrotX = mandelbrotMandelbrotX;
        this.mandelbrotMandelbrotY = mandelbrotMandelbrotY;
        this.postInversionOffsetPostInversionX = postInversionOffsetPostInversionX;
        this.postInversionOffsetPostInversionY = postInversionOffsetPostInversionY;
        this.setChoice = setChoice;
    }

    /**
     * Creates options for `CreateFractalOptions` with positional values.
     */
    public CreateFractalOptions(Long setChoice, Long equation, Double mandelbrotMandelbrotX, Double mandelbrotMandelbrotY, Double mandelbrotMandelbrotMagnification, Double mandelbrotMandelbrotEscapeLimit, Double juliaJuliaX, Double juliaJuliaY, Double juliaJuliaMagnification, Double juliaJuliaEscapeLimit, Double postInversionOffsetPostInversionX, Double postInversionOffsetPostInversionY, Boolean fractalColorOverlay) {
        this.equation = equation;
        this.fractalColorCycleOffset = null;
        this.fractalColorCycleSteps = null;
        this.fractalColorEdgeHighlight = null;
        this.fractalColorHue = null;
        this.fractalColorOverlay = fractalColorOverlay;
        this.fractalColorPalette = null;
        this.fractalColorTransparency = null;
        this.highQualitySettingsSamplingFactor = null;
        this.highQualitySettingsSamplingMethod = null;
        this.juliaJuliaEscapeLimit = juliaJuliaEscapeLimit;
        this.juliaJuliaMagnification = juliaJuliaMagnification;
        this.juliaJuliaX = juliaJuliaX;
        this.juliaJuliaY = juliaJuliaY;
        this.mandelbrotMandelbrotEscapeLimit = mandelbrotMandelbrotEscapeLimit;
        this.mandelbrotMandelbrotMagnification = mandelbrotMandelbrotMagnification;
        this.mandelbrotMandelbrotX = mandelbrotMandelbrotX;
        this.mandelbrotMandelbrotY = mandelbrotMandelbrotY;
        this.postInversionOffsetPostInversionX = postInversionOffsetPostInversionX;
        this.postInversionOffsetPostInversionY = postInversionOffsetPostInversionY;
        this.setChoice = setChoice;
    }

    /**
     * Creates options for `CreateFractalOptions` with positional values.
     */
    public CreateFractalOptions(Long setChoice, Long equation, Double mandelbrotMandelbrotX, Double mandelbrotMandelbrotY, Double mandelbrotMandelbrotMagnification, Double mandelbrotMandelbrotEscapeLimit, Double juliaJuliaX, Double juliaJuliaY, Double juliaJuliaMagnification, Double juliaJuliaEscapeLimit, Double postInversionOffsetPostInversionX, Double postInversionOffsetPostInversionY, Boolean fractalColorOverlay, Boolean fractalColorTransparency) {
        this.equation = equation;
        this.fractalColorCycleOffset = null;
        this.fractalColorCycleSteps = null;
        this.fractalColorEdgeHighlight = null;
        this.fractalColorHue = null;
        this.fractalColorOverlay = fractalColorOverlay;
        this.fractalColorPalette = null;
        this.fractalColorTransparency = fractalColorTransparency;
        this.highQualitySettingsSamplingFactor = null;
        this.highQualitySettingsSamplingMethod = null;
        this.juliaJuliaEscapeLimit = juliaJuliaEscapeLimit;
        this.juliaJuliaMagnification = juliaJuliaMagnification;
        this.juliaJuliaX = juliaJuliaX;
        this.juliaJuliaY = juliaJuliaY;
        this.mandelbrotMandelbrotEscapeLimit = mandelbrotMandelbrotEscapeLimit;
        this.mandelbrotMandelbrotMagnification = mandelbrotMandelbrotMagnification;
        this.mandelbrotMandelbrotX = mandelbrotMandelbrotX;
        this.mandelbrotMandelbrotY = mandelbrotMandelbrotY;
        this.postInversionOffsetPostInversionX = postInversionOffsetPostInversionX;
        this.postInversionOffsetPostInversionY = postInversionOffsetPostInversionY;
        this.setChoice = setChoice;
    }

    /**
     * Creates options for `CreateFractalOptions` with positional values.
     */
    public CreateFractalOptions(Long setChoice, Long equation, Double mandelbrotMandelbrotX, Double mandelbrotMandelbrotY, Double mandelbrotMandelbrotMagnification, Double mandelbrotMandelbrotEscapeLimit, Double juliaJuliaX, Double juliaJuliaY, Double juliaJuliaMagnification, Double juliaJuliaEscapeLimit, Double postInversionOffsetPostInversionX, Double postInversionOffsetPostInversionY, Boolean fractalColorOverlay, Boolean fractalColorTransparency, Long fractalColorPalette) {
        this.equation = equation;
        this.fractalColorCycleOffset = null;
        this.fractalColorCycleSteps = null;
        this.fractalColorEdgeHighlight = null;
        this.fractalColorHue = null;
        this.fractalColorOverlay = fractalColorOverlay;
        this.fractalColorPalette = fractalColorPalette;
        this.fractalColorTransparency = fractalColorTransparency;
        this.highQualitySettingsSamplingFactor = null;
        this.highQualitySettingsSamplingMethod = null;
        this.juliaJuliaEscapeLimit = juliaJuliaEscapeLimit;
        this.juliaJuliaMagnification = juliaJuliaMagnification;
        this.juliaJuliaX = juliaJuliaX;
        this.juliaJuliaY = juliaJuliaY;
        this.mandelbrotMandelbrotEscapeLimit = mandelbrotMandelbrotEscapeLimit;
        this.mandelbrotMandelbrotMagnification = mandelbrotMandelbrotMagnification;
        this.mandelbrotMandelbrotX = mandelbrotMandelbrotX;
        this.mandelbrotMandelbrotY = mandelbrotMandelbrotY;
        this.postInversionOffsetPostInversionX = postInversionOffsetPostInversionX;
        this.postInversionOffsetPostInversionY = postInversionOffsetPostInversionY;
        this.setChoice = setChoice;
    }

    /**
     * Creates options for `CreateFractalOptions` with positional values.
     */
    public CreateFractalOptions(Long setChoice, Long equation, Double mandelbrotMandelbrotX, Double mandelbrotMandelbrotY, Double mandelbrotMandelbrotMagnification, Double mandelbrotMandelbrotEscapeLimit, Double juliaJuliaX, Double juliaJuliaY, Double juliaJuliaMagnification, Double juliaJuliaEscapeLimit, Double postInversionOffsetPostInversionX, Double postInversionOffsetPostInversionY, Boolean fractalColorOverlay, Boolean fractalColorTransparency, Long fractalColorPalette, Double fractalColorHue) {
        this.equation = equation;
        this.fractalColorCycleOffset = null;
        this.fractalColorCycleSteps = null;
        this.fractalColorEdgeHighlight = null;
        this.fractalColorHue = fractalColorHue;
        this.fractalColorOverlay = fractalColorOverlay;
        this.fractalColorPalette = fractalColorPalette;
        this.fractalColorTransparency = fractalColorTransparency;
        this.highQualitySettingsSamplingFactor = null;
        this.highQualitySettingsSamplingMethod = null;
        this.juliaJuliaEscapeLimit = juliaJuliaEscapeLimit;
        this.juliaJuliaMagnification = juliaJuliaMagnification;
        this.juliaJuliaX = juliaJuliaX;
        this.juliaJuliaY = juliaJuliaY;
        this.mandelbrotMandelbrotEscapeLimit = mandelbrotMandelbrotEscapeLimit;
        this.mandelbrotMandelbrotMagnification = mandelbrotMandelbrotMagnification;
        this.mandelbrotMandelbrotX = mandelbrotMandelbrotX;
        this.mandelbrotMandelbrotY = mandelbrotMandelbrotY;
        this.postInversionOffsetPostInversionX = postInversionOffsetPostInversionX;
        this.postInversionOffsetPostInversionY = postInversionOffsetPostInversionY;
        this.setChoice = setChoice;
    }

    /**
     * Creates options for `CreateFractalOptions` with positional values.
     */
    public CreateFractalOptions(Long setChoice, Long equation, Double mandelbrotMandelbrotX, Double mandelbrotMandelbrotY, Double mandelbrotMandelbrotMagnification, Double mandelbrotMandelbrotEscapeLimit, Double juliaJuliaX, Double juliaJuliaY, Double juliaJuliaMagnification, Double juliaJuliaEscapeLimit, Double postInversionOffsetPostInversionX, Double postInversionOffsetPostInversionY, Boolean fractalColorOverlay, Boolean fractalColorTransparency, Long fractalColorPalette, Double fractalColorHue, Double fractalColorCycleSteps) {
        this.equation = equation;
        this.fractalColorCycleOffset = null;
        this.fractalColorCycleSteps = fractalColorCycleSteps;
        this.fractalColorEdgeHighlight = null;
        this.fractalColorHue = fractalColorHue;
        this.fractalColorOverlay = fractalColorOverlay;
        this.fractalColorPalette = fractalColorPalette;
        this.fractalColorTransparency = fractalColorTransparency;
        this.highQualitySettingsSamplingFactor = null;
        this.highQualitySettingsSamplingMethod = null;
        this.juliaJuliaEscapeLimit = juliaJuliaEscapeLimit;
        this.juliaJuliaMagnification = juliaJuliaMagnification;
        this.juliaJuliaX = juliaJuliaX;
        this.juliaJuliaY = juliaJuliaY;
        this.mandelbrotMandelbrotEscapeLimit = mandelbrotMandelbrotEscapeLimit;
        this.mandelbrotMandelbrotMagnification = mandelbrotMandelbrotMagnification;
        this.mandelbrotMandelbrotX = mandelbrotMandelbrotX;
        this.mandelbrotMandelbrotY = mandelbrotMandelbrotY;
        this.postInversionOffsetPostInversionX = postInversionOffsetPostInversionX;
        this.postInversionOffsetPostInversionY = postInversionOffsetPostInversionY;
        this.setChoice = setChoice;
    }

    /**
     * Creates options for `CreateFractalOptions` with positional values.
     */
    public CreateFractalOptions(Long setChoice, Long equation, Double mandelbrotMandelbrotX, Double mandelbrotMandelbrotY, Double mandelbrotMandelbrotMagnification, Double mandelbrotMandelbrotEscapeLimit, Double juliaJuliaX, Double juliaJuliaY, Double juliaJuliaMagnification, Double juliaJuliaEscapeLimit, Double postInversionOffsetPostInversionX, Double postInversionOffsetPostInversionY, Boolean fractalColorOverlay, Boolean fractalColorTransparency, Long fractalColorPalette, Double fractalColorHue, Double fractalColorCycleSteps, Double fractalColorCycleOffset) {
        this.equation = equation;
        this.fractalColorCycleOffset = fractalColorCycleOffset;
        this.fractalColorCycleSteps = fractalColorCycleSteps;
        this.fractalColorEdgeHighlight = null;
        this.fractalColorHue = fractalColorHue;
        this.fractalColorOverlay = fractalColorOverlay;
        this.fractalColorPalette = fractalColorPalette;
        this.fractalColorTransparency = fractalColorTransparency;
        this.highQualitySettingsSamplingFactor = null;
        this.highQualitySettingsSamplingMethod = null;
        this.juliaJuliaEscapeLimit = juliaJuliaEscapeLimit;
        this.juliaJuliaMagnification = juliaJuliaMagnification;
        this.juliaJuliaX = juliaJuliaX;
        this.juliaJuliaY = juliaJuliaY;
        this.mandelbrotMandelbrotEscapeLimit = mandelbrotMandelbrotEscapeLimit;
        this.mandelbrotMandelbrotMagnification = mandelbrotMandelbrotMagnification;
        this.mandelbrotMandelbrotX = mandelbrotMandelbrotX;
        this.mandelbrotMandelbrotY = mandelbrotMandelbrotY;
        this.postInversionOffsetPostInversionX = postInversionOffsetPostInversionX;
        this.postInversionOffsetPostInversionY = postInversionOffsetPostInversionY;
        this.setChoice = setChoice;
    }

    /**
     * Creates options for `CreateFractalOptions` with positional values.
     */
    public CreateFractalOptions(Long setChoice, Long equation, Double mandelbrotMandelbrotX, Double mandelbrotMandelbrotY, Double mandelbrotMandelbrotMagnification, Double mandelbrotMandelbrotEscapeLimit, Double juliaJuliaX, Double juliaJuliaY, Double juliaJuliaMagnification, Double juliaJuliaEscapeLimit, Double postInversionOffsetPostInversionX, Double postInversionOffsetPostInversionY, Boolean fractalColorOverlay, Boolean fractalColorTransparency, Long fractalColorPalette, Double fractalColorHue, Double fractalColorCycleSteps, Double fractalColorCycleOffset, Boolean fractalColorEdgeHighlight) {
        this.equation = equation;
        this.fractalColorCycleOffset = fractalColorCycleOffset;
        this.fractalColorCycleSteps = fractalColorCycleSteps;
        this.fractalColorEdgeHighlight = fractalColorEdgeHighlight;
        this.fractalColorHue = fractalColorHue;
        this.fractalColorOverlay = fractalColorOverlay;
        this.fractalColorPalette = fractalColorPalette;
        this.fractalColorTransparency = fractalColorTransparency;
        this.highQualitySettingsSamplingFactor = null;
        this.highQualitySettingsSamplingMethod = null;
        this.juliaJuliaEscapeLimit = juliaJuliaEscapeLimit;
        this.juliaJuliaMagnification = juliaJuliaMagnification;
        this.juliaJuliaX = juliaJuliaX;
        this.juliaJuliaY = juliaJuliaY;
        this.mandelbrotMandelbrotEscapeLimit = mandelbrotMandelbrotEscapeLimit;
        this.mandelbrotMandelbrotMagnification = mandelbrotMandelbrotMagnification;
        this.mandelbrotMandelbrotX = mandelbrotMandelbrotX;
        this.mandelbrotMandelbrotY = mandelbrotMandelbrotY;
        this.postInversionOffsetPostInversionX = postInversionOffsetPostInversionX;
        this.postInversionOffsetPostInversionY = postInversionOffsetPostInversionY;
        this.setChoice = setChoice;
    }

    /**
     * Creates options for `CreateFractalOptions` with positional values.
     */
    public CreateFractalOptions(Long setChoice, Long equation, Double mandelbrotMandelbrotX, Double mandelbrotMandelbrotY, Double mandelbrotMandelbrotMagnification, Double mandelbrotMandelbrotEscapeLimit, Double juliaJuliaX, Double juliaJuliaY, Double juliaJuliaMagnification, Double juliaJuliaEscapeLimit, Double postInversionOffsetPostInversionX, Double postInversionOffsetPostInversionY, Boolean fractalColorOverlay, Boolean fractalColorTransparency, Long fractalColorPalette, Double fractalColorHue, Double fractalColorCycleSteps, Double fractalColorCycleOffset, Boolean fractalColorEdgeHighlight, Long highQualitySettingsSamplingMethod) {
        this.equation = equation;
        this.fractalColorCycleOffset = fractalColorCycleOffset;
        this.fractalColorCycleSteps = fractalColorCycleSteps;
        this.fractalColorEdgeHighlight = fractalColorEdgeHighlight;
        this.fractalColorHue = fractalColorHue;
        this.fractalColorOverlay = fractalColorOverlay;
        this.fractalColorPalette = fractalColorPalette;
        this.fractalColorTransparency = fractalColorTransparency;
        this.highQualitySettingsSamplingFactor = null;
        this.highQualitySettingsSamplingMethod = highQualitySettingsSamplingMethod;
        this.juliaJuliaEscapeLimit = juliaJuliaEscapeLimit;
        this.juliaJuliaMagnification = juliaJuliaMagnification;
        this.juliaJuliaX = juliaJuliaX;
        this.juliaJuliaY = juliaJuliaY;
        this.mandelbrotMandelbrotEscapeLimit = mandelbrotMandelbrotEscapeLimit;
        this.mandelbrotMandelbrotMagnification = mandelbrotMandelbrotMagnification;
        this.mandelbrotMandelbrotX = mandelbrotMandelbrotX;
        this.mandelbrotMandelbrotY = mandelbrotMandelbrotY;
        this.postInversionOffsetPostInversionX = postInversionOffsetPostInversionX;
        this.postInversionOffsetPostInversionY = postInversionOffsetPostInversionY;
        this.setChoice = setChoice;
    }

    /**
     * Creates options for `CreateFractalOptions` with positional values.
     */
    public CreateFractalOptions(Long setChoice, Long equation, Double mandelbrotMandelbrotX, Double mandelbrotMandelbrotY, Double mandelbrotMandelbrotMagnification, Double mandelbrotMandelbrotEscapeLimit, Double juliaJuliaX, Double juliaJuliaY, Double juliaJuliaMagnification, Double juliaJuliaEscapeLimit, Double postInversionOffsetPostInversionX, Double postInversionOffsetPostInversionY, Boolean fractalColorOverlay, Boolean fractalColorTransparency, Long fractalColorPalette, Double fractalColorHue, Double fractalColorCycleSteps, Double fractalColorCycleOffset, Boolean fractalColorEdgeHighlight, Long highQualitySettingsSamplingMethod, Double highQualitySettingsSamplingFactor) {
        this.equation = equation;
        this.fractalColorCycleOffset = fractalColorCycleOffset;
        this.fractalColorCycleSteps = fractalColorCycleSteps;
        this.fractalColorEdgeHighlight = fractalColorEdgeHighlight;
        this.fractalColorHue = fractalColorHue;
        this.fractalColorOverlay = fractalColorOverlay;
        this.fractalColorPalette = fractalColorPalette;
        this.fractalColorTransparency = fractalColorTransparency;
        this.highQualitySettingsSamplingFactor = highQualitySettingsSamplingFactor;
        this.highQualitySettingsSamplingMethod = highQualitySettingsSamplingMethod;
        this.juliaJuliaEscapeLimit = juliaJuliaEscapeLimit;
        this.juliaJuliaMagnification = juliaJuliaMagnification;
        this.juliaJuliaX = juliaJuliaX;
        this.juliaJuliaY = juliaJuliaY;
        this.mandelbrotMandelbrotEscapeLimit = mandelbrotMandelbrotEscapeLimit;
        this.mandelbrotMandelbrotMagnification = mandelbrotMandelbrotMagnification;
        this.mandelbrotMandelbrotX = mandelbrotMandelbrotX;
        this.mandelbrotMandelbrotY = mandelbrotMandelbrotY;
        this.postInversionOffsetPostInversionX = postInversionOffsetPostInversionX;
        this.postInversionOffsetPostInversionY = postInversionOffsetPostInversionY;
        this.setChoice = setChoice;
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
     * Builder for {@link CreateFractalOptions}.
     */
    public static final class Builder {
        private Long equation;
        private Double fractalColorCycleOffset;
        private Double fractalColorCycleSteps;
        private Boolean fractalColorEdgeHighlight;
        private Double fractalColorHue;
        private Boolean fractalColorOverlay;
        private Long fractalColorPalette;
        private Boolean fractalColorTransparency;
        private Double highQualitySettingsSamplingFactor;
        private Long highQualitySettingsSamplingMethod;
        private Double juliaJuliaEscapeLimit;
        private Double juliaJuliaMagnification;
        private Double juliaJuliaX;
        private Double juliaJuliaY;
        private Double mandelbrotMandelbrotEscapeLimit;
        private Double mandelbrotMandelbrotMagnification;
        private Double mandelbrotMandelbrotX;
        private Double mandelbrotMandelbrotY;
        private Double postInversionOffsetPostInversionX;
        private Double postInversionOffsetPostInversionY;
        private Long setChoice;

        /**
         * Equation (0: z = z^2 + c, 1: z = z^3 + c, 2: z = z^4 + c).
         */
        public Builder equation(Long value) {
            this.equation = value;
            return this;
        }

        /**
         * Cycle Offset.
         */
        public Builder fractalColorCycleOffset(Double value) {
            this.fractalColorCycleOffset = value;
            return this;
        }

        /**
         * Cycle Steps [range 1..1000].
         */
        public Builder fractalColorCycleSteps(Double value) {
            this.fractalColorCycleSteps = value;
            return this;
        }

        /**
         * Edge Highlight.
         */
        public Builder fractalColorEdgeHighlight(Boolean value) {
            this.fractalColorEdgeHighlight = value;
            return this;
        }

        /**
         * Hue.
         */
        public Builder fractalColorHue(Double value) {
            this.fractalColorHue = value;
            return this;
        }

        /**
         * Overlay.
         */
        public Builder fractalColorOverlay(Boolean value) {
            this.fractalColorOverlay = value;
            return this;
        }

        /**
         * Palette (0: Lightness Gradient, 1: Hue Wheel, 2: Black And White, 3: Solid Color).
         */
        public Builder fractalColorPalette(Long value) {
            this.fractalColorPalette = value;
            return this;
        }

        /**
         * Transparency.
         */
        public Builder fractalColorTransparency(Boolean value) {
            this.fractalColorTransparency = value;
            return this;
        }

        /**
         * Oversample Factor [range 1..9].
         */
        public Builder highQualitySettingsSamplingFactor(Double value) {
            this.highQualitySettingsSamplingFactor = value;
            return this;
        }

        /**
         * Oversample Method (0: Edge Detect-Fast-May Miss Pixels, 1: Brute Force-Slow-Every Pixel).
         */
        public Builder highQualitySettingsSamplingMethod(Long value) {
            this.highQualitySettingsSamplingMethod = value;
            return this;
        }

        /**
         * Escape Limit [range 1..1000].
         */
        public Builder juliaJuliaEscapeLimit(Double value) {
            this.juliaJuliaEscapeLimit = value;
            return this;
        }

        /**
         * Magnification [range -5..30].
         */
        public Builder juliaJuliaMagnification(Double value) {
            this.juliaJuliaMagnification = value;
            return this;
        }

        /**
         * X (Real) [range -2..2].
         */
        public Builder juliaJuliaX(Double value) {
            this.juliaJuliaX = value;
            return this;
        }

        /**
         * Y (Imaginary) [range -2..2].
         */
        public Builder juliaJuliaY(Double value) {
            this.juliaJuliaY = value;
            return this;
        }

        /**
         * Escape Limit [range 1..1000].
         */
        public Builder mandelbrotMandelbrotEscapeLimit(Double value) {
            this.mandelbrotMandelbrotEscapeLimit = value;
            return this;
        }

        /**
         * Magnification [range -5..30].
         */
        public Builder mandelbrotMandelbrotMagnification(Double value) {
            this.mandelbrotMandelbrotMagnification = value;
            return this;
        }

        /**
         * X (Real) [range -2..2].
         */
        public Builder mandelbrotMandelbrotX(Double value) {
            this.mandelbrotMandelbrotX = value;
            return this;
        }

        /**
         * Y (Imaginary) [range -2..2].
         */
        public Builder mandelbrotMandelbrotY(Double value) {
            this.mandelbrotMandelbrotY = value;
            return this;
        }

        /**
         * X Offset [range -2..2].
         */
        public Builder postInversionOffsetPostInversionX(Double value) {
            this.postInversionOffsetPostInversionX = value;
            return this;
        }

        /**
         * Y Offset [range -2..2].
         */
        public Builder postInversionOffsetPostInversionY(Double value) {
            this.postInversionOffsetPostInversionY = value;
            return this;
        }

        /**
         * Set Choice (0: Mandelbrot, 1: Mandelbrot Inverse, 2: Mandelbrot Over Julia, 3: Mandelbrot Inverse Over Julia, 4: Julia, 5: Julia Inverse).
         */
        public Builder setChoice(Long value) {
            this.setChoice = value;
            return this;
        }

        /**
         * Builds the options.
         *
         * @return the built options
         */
        public CreateFractalOptions build() {
            return new CreateFractalOptions(this);
        }
    }
}
