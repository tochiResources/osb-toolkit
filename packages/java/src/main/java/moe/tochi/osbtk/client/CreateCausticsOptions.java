package moe.tochi.osbtk.client;

import moe.tochi.osbtk.model.Color4;
import moe.tochi.osbtk.model.Vector2;
import java.util.List;
import java.util.Map;

/**
 * Request to create the `Caustics` Simulation effect.
 */
public final class CreateCausticsOptions {
    /**
     * Blur [range 0..100].
     */
    public final Double bottomBlur;
    /**
     * Bottom.
     */
    public final Integer bottomBottom;
    /**
     * If Layer Size Differs (0: Center, 1: Stretch to Fit).
     */
    public final Long bottomBottomSizeDiffers;
    /**
     * Repeat Mode (0: Once, 1: Tiled, 2: Reflected).
     */
    public final Long bottomRepeatMode;
    /**
     * Scaling [range 0.01..10].
     */
    public final Double bottomScaling;
    /**
     * Ambient Light [range 0..2].
     */
    public final Double lightingAmbientLight;
    /**
     * Light Color.
     */
    public final Color4 lightingLightColor;
    /**
     * Light Height [range 0..10].
     */
    public final Double lightingLightHeight;
    /**
     * Light Intensity [range 0..4].
     */
    public final Double lightingLightIntensity;
    /**
     * Light Position.
     */
    public final Vector2 lightingLightPosition;
    /**
     * Light Type (0: Distant Source, 1: Point Source, 2: First Comp Light).
     */
    public final Long lightingLightType;
    /**
     * Diffuse Reflection [range 0..2].
     */
    public final Double materialDiffuse;
    /**
     * Highlight Sharpness [range 1..100].
     */
    public final Double materialHighlightSharpness;
    /**
     * Specular Reflection [range 0..2].
     */
    public final Double materialSpecular;
    /**
     * Convergence [range 0..1].
     */
    public final Double skyConvergence;
    /**
     * Intensity [range 0..1].
     */
    public final Double skyIntensity;
    /**
     * Repeat Mode (0: Once, 1: Tiled, 2: Reflected).
     */
    public final Long skyRepeatMode;
    /**
     * Scaling [range 0.01..10].
     */
    public final Double skyScaling;
    /**
     * Sky.
     */
    public final Integer skySky;
    /**
     * If Layer Size Differs (0: Center, 1: Stretch to Fit).
     */
    public final Long skySkySizeDiffers;
    /**
     * Caustics Strength [range 0..1].
     */
    public final Double waterCausticsStrength;
    /**
     * Refractive Index [range 1..3].
     */
    public final Double waterRefractiveIndex;
    /**
     * Smoothing [range 0..100].
     */
    public final Double waterSmoothing;
    /**
     * Surface Color.
     */
    public final Color4 waterSurfaceColor;
    /**
     * Surface Opacity [range 0..1].
     */
    public final Double waterSurfaceOpacity;
    /**
     * Water Depth [range 0..1].
     */
    public final Double waterWaterDepth;
    /**
     * Water Surface.
     */
    public final Integer waterWaterSurface;
    /**
     * Wave Height [range -1..1].
     */
    public final Double waterWaveHeight;

    private CreateCausticsOptions(Builder builder) {
        this.bottomBlur = builder.bottomBlur;
        this.bottomBottom = builder.bottomBottom;
        this.bottomBottomSizeDiffers = builder.bottomBottomSizeDiffers;
        this.bottomRepeatMode = builder.bottomRepeatMode;
        this.bottomScaling = builder.bottomScaling;
        this.lightingAmbientLight = builder.lightingAmbientLight;
        this.lightingLightColor = builder.lightingLightColor;
        this.lightingLightHeight = builder.lightingLightHeight;
        this.lightingLightIntensity = builder.lightingLightIntensity;
        this.lightingLightPosition = builder.lightingLightPosition;
        this.lightingLightType = builder.lightingLightType;
        this.materialDiffuse = builder.materialDiffuse;
        this.materialHighlightSharpness = builder.materialHighlightSharpness;
        this.materialSpecular = builder.materialSpecular;
        this.skyConvergence = builder.skyConvergence;
        this.skyIntensity = builder.skyIntensity;
        this.skyRepeatMode = builder.skyRepeatMode;
        this.skyScaling = builder.skyScaling;
        this.skySky = builder.skySky;
        this.skySkySizeDiffers = builder.skySkySizeDiffers;
        this.waterCausticsStrength = builder.waterCausticsStrength;
        this.waterRefractiveIndex = builder.waterRefractiveIndex;
        this.waterSmoothing = builder.waterSmoothing;
        this.waterSurfaceColor = builder.waterSurfaceColor;
        this.waterSurfaceOpacity = builder.waterSurfaceOpacity;
        this.waterWaterDepth = builder.waterWaterDepth;
        this.waterWaterSurface = builder.waterWaterSurface;
        this.waterWaveHeight = builder.waterWaveHeight;
    }

    /**
     * Creates options for `CreateCausticsOptions` with positional values.
     */
    public CreateCausticsOptions() {
        this.bottomBlur = null;
        this.bottomBottom = null;
        this.bottomBottomSizeDiffers = null;
        this.bottomRepeatMode = null;
        this.bottomScaling = null;
        this.lightingAmbientLight = null;
        this.lightingLightColor = null;
        this.lightingLightHeight = null;
        this.lightingLightIntensity = null;
        this.lightingLightPosition = null;
        this.lightingLightType = null;
        this.materialDiffuse = null;
        this.materialHighlightSharpness = null;
        this.materialSpecular = null;
        this.skyConvergence = null;
        this.skyIntensity = null;
        this.skyRepeatMode = null;
        this.skyScaling = null;
        this.skySky = null;
        this.skySkySizeDiffers = null;
        this.waterCausticsStrength = null;
        this.waterRefractiveIndex = null;
        this.waterSmoothing = null;
        this.waterSurfaceColor = null;
        this.waterSurfaceOpacity = null;
        this.waterWaterDepth = null;
        this.waterWaterSurface = null;
        this.waterWaveHeight = null;
    }

    /**
     * Creates options for `CreateCausticsOptions` with positional values.
     */
    public CreateCausticsOptions(Integer bottomBottom) {
        this.bottomBlur = null;
        this.bottomBottom = bottomBottom;
        this.bottomBottomSizeDiffers = null;
        this.bottomRepeatMode = null;
        this.bottomScaling = null;
        this.lightingAmbientLight = null;
        this.lightingLightColor = null;
        this.lightingLightHeight = null;
        this.lightingLightIntensity = null;
        this.lightingLightPosition = null;
        this.lightingLightType = null;
        this.materialDiffuse = null;
        this.materialHighlightSharpness = null;
        this.materialSpecular = null;
        this.skyConvergence = null;
        this.skyIntensity = null;
        this.skyRepeatMode = null;
        this.skyScaling = null;
        this.skySky = null;
        this.skySkySizeDiffers = null;
        this.waterCausticsStrength = null;
        this.waterRefractiveIndex = null;
        this.waterSmoothing = null;
        this.waterSurfaceColor = null;
        this.waterSurfaceOpacity = null;
        this.waterWaterDepth = null;
        this.waterWaterSurface = null;
        this.waterWaveHeight = null;
    }

    /**
     * Creates options for `CreateCausticsOptions` with positional values.
     */
    public CreateCausticsOptions(Integer bottomBottom, Double bottomScaling) {
        this.bottomBlur = null;
        this.bottomBottom = bottomBottom;
        this.bottomBottomSizeDiffers = null;
        this.bottomRepeatMode = null;
        this.bottomScaling = bottomScaling;
        this.lightingAmbientLight = null;
        this.lightingLightColor = null;
        this.lightingLightHeight = null;
        this.lightingLightIntensity = null;
        this.lightingLightPosition = null;
        this.lightingLightType = null;
        this.materialDiffuse = null;
        this.materialHighlightSharpness = null;
        this.materialSpecular = null;
        this.skyConvergence = null;
        this.skyIntensity = null;
        this.skyRepeatMode = null;
        this.skyScaling = null;
        this.skySky = null;
        this.skySkySizeDiffers = null;
        this.waterCausticsStrength = null;
        this.waterRefractiveIndex = null;
        this.waterSmoothing = null;
        this.waterSurfaceColor = null;
        this.waterSurfaceOpacity = null;
        this.waterWaterDepth = null;
        this.waterWaterSurface = null;
        this.waterWaveHeight = null;
    }

    /**
     * Creates options for `CreateCausticsOptions` with positional values.
     */
    public CreateCausticsOptions(Integer bottomBottom, Double bottomScaling, Long bottomRepeatMode) {
        this.bottomBlur = null;
        this.bottomBottom = bottomBottom;
        this.bottomBottomSizeDiffers = null;
        this.bottomRepeatMode = bottomRepeatMode;
        this.bottomScaling = bottomScaling;
        this.lightingAmbientLight = null;
        this.lightingLightColor = null;
        this.lightingLightHeight = null;
        this.lightingLightIntensity = null;
        this.lightingLightPosition = null;
        this.lightingLightType = null;
        this.materialDiffuse = null;
        this.materialHighlightSharpness = null;
        this.materialSpecular = null;
        this.skyConvergence = null;
        this.skyIntensity = null;
        this.skyRepeatMode = null;
        this.skyScaling = null;
        this.skySky = null;
        this.skySkySizeDiffers = null;
        this.waterCausticsStrength = null;
        this.waterRefractiveIndex = null;
        this.waterSmoothing = null;
        this.waterSurfaceColor = null;
        this.waterSurfaceOpacity = null;
        this.waterWaterDepth = null;
        this.waterWaterSurface = null;
        this.waterWaveHeight = null;
    }

    /**
     * Creates options for `CreateCausticsOptions` with positional values.
     */
    public CreateCausticsOptions(Integer bottomBottom, Double bottomScaling, Long bottomRepeatMode, Long bottomBottomSizeDiffers) {
        this.bottomBlur = null;
        this.bottomBottom = bottomBottom;
        this.bottomBottomSizeDiffers = bottomBottomSizeDiffers;
        this.bottomRepeatMode = bottomRepeatMode;
        this.bottomScaling = bottomScaling;
        this.lightingAmbientLight = null;
        this.lightingLightColor = null;
        this.lightingLightHeight = null;
        this.lightingLightIntensity = null;
        this.lightingLightPosition = null;
        this.lightingLightType = null;
        this.materialDiffuse = null;
        this.materialHighlightSharpness = null;
        this.materialSpecular = null;
        this.skyConvergence = null;
        this.skyIntensity = null;
        this.skyRepeatMode = null;
        this.skyScaling = null;
        this.skySky = null;
        this.skySkySizeDiffers = null;
        this.waterCausticsStrength = null;
        this.waterRefractiveIndex = null;
        this.waterSmoothing = null;
        this.waterSurfaceColor = null;
        this.waterSurfaceOpacity = null;
        this.waterWaterDepth = null;
        this.waterWaterSurface = null;
        this.waterWaveHeight = null;
    }

    /**
     * Creates options for `CreateCausticsOptions` with positional values.
     */
    public CreateCausticsOptions(Integer bottomBottom, Double bottomScaling, Long bottomRepeatMode, Long bottomBottomSizeDiffers, Double bottomBlur) {
        this.bottomBlur = bottomBlur;
        this.bottomBottom = bottomBottom;
        this.bottomBottomSizeDiffers = bottomBottomSizeDiffers;
        this.bottomRepeatMode = bottomRepeatMode;
        this.bottomScaling = bottomScaling;
        this.lightingAmbientLight = null;
        this.lightingLightColor = null;
        this.lightingLightHeight = null;
        this.lightingLightIntensity = null;
        this.lightingLightPosition = null;
        this.lightingLightType = null;
        this.materialDiffuse = null;
        this.materialHighlightSharpness = null;
        this.materialSpecular = null;
        this.skyConvergence = null;
        this.skyIntensity = null;
        this.skyRepeatMode = null;
        this.skyScaling = null;
        this.skySky = null;
        this.skySkySizeDiffers = null;
        this.waterCausticsStrength = null;
        this.waterRefractiveIndex = null;
        this.waterSmoothing = null;
        this.waterSurfaceColor = null;
        this.waterSurfaceOpacity = null;
        this.waterWaterDepth = null;
        this.waterWaterSurface = null;
        this.waterWaveHeight = null;
    }

    /**
     * Creates options for `CreateCausticsOptions` with positional values.
     */
    public CreateCausticsOptions(Integer bottomBottom, Double bottomScaling, Long bottomRepeatMode, Long bottomBottomSizeDiffers, Double bottomBlur, Integer waterWaterSurface) {
        this.bottomBlur = bottomBlur;
        this.bottomBottom = bottomBottom;
        this.bottomBottomSizeDiffers = bottomBottomSizeDiffers;
        this.bottomRepeatMode = bottomRepeatMode;
        this.bottomScaling = bottomScaling;
        this.lightingAmbientLight = null;
        this.lightingLightColor = null;
        this.lightingLightHeight = null;
        this.lightingLightIntensity = null;
        this.lightingLightPosition = null;
        this.lightingLightType = null;
        this.materialDiffuse = null;
        this.materialHighlightSharpness = null;
        this.materialSpecular = null;
        this.skyConvergence = null;
        this.skyIntensity = null;
        this.skyRepeatMode = null;
        this.skyScaling = null;
        this.skySky = null;
        this.skySkySizeDiffers = null;
        this.waterCausticsStrength = null;
        this.waterRefractiveIndex = null;
        this.waterSmoothing = null;
        this.waterSurfaceColor = null;
        this.waterSurfaceOpacity = null;
        this.waterWaterDepth = null;
        this.waterWaterSurface = waterWaterSurface;
        this.waterWaveHeight = null;
    }

    /**
     * Creates options for `CreateCausticsOptions` with positional values.
     */
    public CreateCausticsOptions(Integer bottomBottom, Double bottomScaling, Long bottomRepeatMode, Long bottomBottomSizeDiffers, Double bottomBlur, Integer waterWaterSurface, Double waterWaveHeight) {
        this.bottomBlur = bottomBlur;
        this.bottomBottom = bottomBottom;
        this.bottomBottomSizeDiffers = bottomBottomSizeDiffers;
        this.bottomRepeatMode = bottomRepeatMode;
        this.bottomScaling = bottomScaling;
        this.lightingAmbientLight = null;
        this.lightingLightColor = null;
        this.lightingLightHeight = null;
        this.lightingLightIntensity = null;
        this.lightingLightPosition = null;
        this.lightingLightType = null;
        this.materialDiffuse = null;
        this.materialHighlightSharpness = null;
        this.materialSpecular = null;
        this.skyConvergence = null;
        this.skyIntensity = null;
        this.skyRepeatMode = null;
        this.skyScaling = null;
        this.skySky = null;
        this.skySkySizeDiffers = null;
        this.waterCausticsStrength = null;
        this.waterRefractiveIndex = null;
        this.waterSmoothing = null;
        this.waterSurfaceColor = null;
        this.waterSurfaceOpacity = null;
        this.waterWaterDepth = null;
        this.waterWaterSurface = waterWaterSurface;
        this.waterWaveHeight = waterWaveHeight;
    }

    /**
     * Creates options for `CreateCausticsOptions` with positional values.
     */
    public CreateCausticsOptions(Integer bottomBottom, Double bottomScaling, Long bottomRepeatMode, Long bottomBottomSizeDiffers, Double bottomBlur, Integer waterWaterSurface, Double waterWaveHeight, Double waterSmoothing) {
        this.bottomBlur = bottomBlur;
        this.bottomBottom = bottomBottom;
        this.bottomBottomSizeDiffers = bottomBottomSizeDiffers;
        this.bottomRepeatMode = bottomRepeatMode;
        this.bottomScaling = bottomScaling;
        this.lightingAmbientLight = null;
        this.lightingLightColor = null;
        this.lightingLightHeight = null;
        this.lightingLightIntensity = null;
        this.lightingLightPosition = null;
        this.lightingLightType = null;
        this.materialDiffuse = null;
        this.materialHighlightSharpness = null;
        this.materialSpecular = null;
        this.skyConvergence = null;
        this.skyIntensity = null;
        this.skyRepeatMode = null;
        this.skyScaling = null;
        this.skySky = null;
        this.skySkySizeDiffers = null;
        this.waterCausticsStrength = null;
        this.waterRefractiveIndex = null;
        this.waterSmoothing = waterSmoothing;
        this.waterSurfaceColor = null;
        this.waterSurfaceOpacity = null;
        this.waterWaterDepth = null;
        this.waterWaterSurface = waterWaterSurface;
        this.waterWaveHeight = waterWaveHeight;
    }

    /**
     * Creates options for `CreateCausticsOptions` with positional values.
     */
    public CreateCausticsOptions(Integer bottomBottom, Double bottomScaling, Long bottomRepeatMode, Long bottomBottomSizeDiffers, Double bottomBlur, Integer waterWaterSurface, Double waterWaveHeight, Double waterSmoothing, Double waterWaterDepth) {
        this.bottomBlur = bottomBlur;
        this.bottomBottom = bottomBottom;
        this.bottomBottomSizeDiffers = bottomBottomSizeDiffers;
        this.bottomRepeatMode = bottomRepeatMode;
        this.bottomScaling = bottomScaling;
        this.lightingAmbientLight = null;
        this.lightingLightColor = null;
        this.lightingLightHeight = null;
        this.lightingLightIntensity = null;
        this.lightingLightPosition = null;
        this.lightingLightType = null;
        this.materialDiffuse = null;
        this.materialHighlightSharpness = null;
        this.materialSpecular = null;
        this.skyConvergence = null;
        this.skyIntensity = null;
        this.skyRepeatMode = null;
        this.skyScaling = null;
        this.skySky = null;
        this.skySkySizeDiffers = null;
        this.waterCausticsStrength = null;
        this.waterRefractiveIndex = null;
        this.waterSmoothing = waterSmoothing;
        this.waterSurfaceColor = null;
        this.waterSurfaceOpacity = null;
        this.waterWaterDepth = waterWaterDepth;
        this.waterWaterSurface = waterWaterSurface;
        this.waterWaveHeight = waterWaveHeight;
    }

    /**
     * Creates options for `CreateCausticsOptions` with positional values.
     */
    public CreateCausticsOptions(Integer bottomBottom, Double bottomScaling, Long bottomRepeatMode, Long bottomBottomSizeDiffers, Double bottomBlur, Integer waterWaterSurface, Double waterWaveHeight, Double waterSmoothing, Double waterWaterDepth, Double waterRefractiveIndex) {
        this.bottomBlur = bottomBlur;
        this.bottomBottom = bottomBottom;
        this.bottomBottomSizeDiffers = bottomBottomSizeDiffers;
        this.bottomRepeatMode = bottomRepeatMode;
        this.bottomScaling = bottomScaling;
        this.lightingAmbientLight = null;
        this.lightingLightColor = null;
        this.lightingLightHeight = null;
        this.lightingLightIntensity = null;
        this.lightingLightPosition = null;
        this.lightingLightType = null;
        this.materialDiffuse = null;
        this.materialHighlightSharpness = null;
        this.materialSpecular = null;
        this.skyConvergence = null;
        this.skyIntensity = null;
        this.skyRepeatMode = null;
        this.skyScaling = null;
        this.skySky = null;
        this.skySkySizeDiffers = null;
        this.waterCausticsStrength = null;
        this.waterRefractiveIndex = waterRefractiveIndex;
        this.waterSmoothing = waterSmoothing;
        this.waterSurfaceColor = null;
        this.waterSurfaceOpacity = null;
        this.waterWaterDepth = waterWaterDepth;
        this.waterWaterSurface = waterWaterSurface;
        this.waterWaveHeight = waterWaveHeight;
    }

    /**
     * Creates options for `CreateCausticsOptions` with positional values.
     */
    public CreateCausticsOptions(Integer bottomBottom, Double bottomScaling, Long bottomRepeatMode, Long bottomBottomSizeDiffers, Double bottomBlur, Integer waterWaterSurface, Double waterWaveHeight, Double waterSmoothing, Double waterWaterDepth, Double waterRefractiveIndex, Color4 waterSurfaceColor) {
        this.bottomBlur = bottomBlur;
        this.bottomBottom = bottomBottom;
        this.bottomBottomSizeDiffers = bottomBottomSizeDiffers;
        this.bottomRepeatMode = bottomRepeatMode;
        this.bottomScaling = bottomScaling;
        this.lightingAmbientLight = null;
        this.lightingLightColor = null;
        this.lightingLightHeight = null;
        this.lightingLightIntensity = null;
        this.lightingLightPosition = null;
        this.lightingLightType = null;
        this.materialDiffuse = null;
        this.materialHighlightSharpness = null;
        this.materialSpecular = null;
        this.skyConvergence = null;
        this.skyIntensity = null;
        this.skyRepeatMode = null;
        this.skyScaling = null;
        this.skySky = null;
        this.skySkySizeDiffers = null;
        this.waterCausticsStrength = null;
        this.waterRefractiveIndex = waterRefractiveIndex;
        this.waterSmoothing = waterSmoothing;
        this.waterSurfaceColor = waterSurfaceColor;
        this.waterSurfaceOpacity = null;
        this.waterWaterDepth = waterWaterDepth;
        this.waterWaterSurface = waterWaterSurface;
        this.waterWaveHeight = waterWaveHeight;
    }

    /**
     * Creates options for `CreateCausticsOptions` with positional values.
     */
    public CreateCausticsOptions(Integer bottomBottom, Double bottomScaling, Long bottomRepeatMode, Long bottomBottomSizeDiffers, Double bottomBlur, Integer waterWaterSurface, Double waterWaveHeight, Double waterSmoothing, Double waterWaterDepth, Double waterRefractiveIndex, Color4 waterSurfaceColor, Double waterSurfaceOpacity) {
        this.bottomBlur = bottomBlur;
        this.bottomBottom = bottomBottom;
        this.bottomBottomSizeDiffers = bottomBottomSizeDiffers;
        this.bottomRepeatMode = bottomRepeatMode;
        this.bottomScaling = bottomScaling;
        this.lightingAmbientLight = null;
        this.lightingLightColor = null;
        this.lightingLightHeight = null;
        this.lightingLightIntensity = null;
        this.lightingLightPosition = null;
        this.lightingLightType = null;
        this.materialDiffuse = null;
        this.materialHighlightSharpness = null;
        this.materialSpecular = null;
        this.skyConvergence = null;
        this.skyIntensity = null;
        this.skyRepeatMode = null;
        this.skyScaling = null;
        this.skySky = null;
        this.skySkySizeDiffers = null;
        this.waterCausticsStrength = null;
        this.waterRefractiveIndex = waterRefractiveIndex;
        this.waterSmoothing = waterSmoothing;
        this.waterSurfaceColor = waterSurfaceColor;
        this.waterSurfaceOpacity = waterSurfaceOpacity;
        this.waterWaterDepth = waterWaterDepth;
        this.waterWaterSurface = waterWaterSurface;
        this.waterWaveHeight = waterWaveHeight;
    }

    /**
     * Creates options for `CreateCausticsOptions` with positional values.
     */
    public CreateCausticsOptions(Integer bottomBottom, Double bottomScaling, Long bottomRepeatMode, Long bottomBottomSizeDiffers, Double bottomBlur, Integer waterWaterSurface, Double waterWaveHeight, Double waterSmoothing, Double waterWaterDepth, Double waterRefractiveIndex, Color4 waterSurfaceColor, Double waterSurfaceOpacity, Double waterCausticsStrength) {
        this.bottomBlur = bottomBlur;
        this.bottomBottom = bottomBottom;
        this.bottomBottomSizeDiffers = bottomBottomSizeDiffers;
        this.bottomRepeatMode = bottomRepeatMode;
        this.bottomScaling = bottomScaling;
        this.lightingAmbientLight = null;
        this.lightingLightColor = null;
        this.lightingLightHeight = null;
        this.lightingLightIntensity = null;
        this.lightingLightPosition = null;
        this.lightingLightType = null;
        this.materialDiffuse = null;
        this.materialHighlightSharpness = null;
        this.materialSpecular = null;
        this.skyConvergence = null;
        this.skyIntensity = null;
        this.skyRepeatMode = null;
        this.skyScaling = null;
        this.skySky = null;
        this.skySkySizeDiffers = null;
        this.waterCausticsStrength = waterCausticsStrength;
        this.waterRefractiveIndex = waterRefractiveIndex;
        this.waterSmoothing = waterSmoothing;
        this.waterSurfaceColor = waterSurfaceColor;
        this.waterSurfaceOpacity = waterSurfaceOpacity;
        this.waterWaterDepth = waterWaterDepth;
        this.waterWaterSurface = waterWaterSurface;
        this.waterWaveHeight = waterWaveHeight;
    }

    /**
     * Creates options for `CreateCausticsOptions` with positional values.
     */
    public CreateCausticsOptions(Integer bottomBottom, Double bottomScaling, Long bottomRepeatMode, Long bottomBottomSizeDiffers, Double bottomBlur, Integer waterWaterSurface, Double waterWaveHeight, Double waterSmoothing, Double waterWaterDepth, Double waterRefractiveIndex, Color4 waterSurfaceColor, Double waterSurfaceOpacity, Double waterCausticsStrength, Integer skySky) {
        this.bottomBlur = bottomBlur;
        this.bottomBottom = bottomBottom;
        this.bottomBottomSizeDiffers = bottomBottomSizeDiffers;
        this.bottomRepeatMode = bottomRepeatMode;
        this.bottomScaling = bottomScaling;
        this.lightingAmbientLight = null;
        this.lightingLightColor = null;
        this.lightingLightHeight = null;
        this.lightingLightIntensity = null;
        this.lightingLightPosition = null;
        this.lightingLightType = null;
        this.materialDiffuse = null;
        this.materialHighlightSharpness = null;
        this.materialSpecular = null;
        this.skyConvergence = null;
        this.skyIntensity = null;
        this.skyRepeatMode = null;
        this.skyScaling = null;
        this.skySky = skySky;
        this.skySkySizeDiffers = null;
        this.waterCausticsStrength = waterCausticsStrength;
        this.waterRefractiveIndex = waterRefractiveIndex;
        this.waterSmoothing = waterSmoothing;
        this.waterSurfaceColor = waterSurfaceColor;
        this.waterSurfaceOpacity = waterSurfaceOpacity;
        this.waterWaterDepth = waterWaterDepth;
        this.waterWaterSurface = waterWaterSurface;
        this.waterWaveHeight = waterWaveHeight;
    }

    /**
     * Creates options for `CreateCausticsOptions` with positional values.
     */
    public CreateCausticsOptions(Integer bottomBottom, Double bottomScaling, Long bottomRepeatMode, Long bottomBottomSizeDiffers, Double bottomBlur, Integer waterWaterSurface, Double waterWaveHeight, Double waterSmoothing, Double waterWaterDepth, Double waterRefractiveIndex, Color4 waterSurfaceColor, Double waterSurfaceOpacity, Double waterCausticsStrength, Integer skySky, Double skyScaling) {
        this.bottomBlur = bottomBlur;
        this.bottomBottom = bottomBottom;
        this.bottomBottomSizeDiffers = bottomBottomSizeDiffers;
        this.bottomRepeatMode = bottomRepeatMode;
        this.bottomScaling = bottomScaling;
        this.lightingAmbientLight = null;
        this.lightingLightColor = null;
        this.lightingLightHeight = null;
        this.lightingLightIntensity = null;
        this.lightingLightPosition = null;
        this.lightingLightType = null;
        this.materialDiffuse = null;
        this.materialHighlightSharpness = null;
        this.materialSpecular = null;
        this.skyConvergence = null;
        this.skyIntensity = null;
        this.skyRepeatMode = null;
        this.skyScaling = skyScaling;
        this.skySky = skySky;
        this.skySkySizeDiffers = null;
        this.waterCausticsStrength = waterCausticsStrength;
        this.waterRefractiveIndex = waterRefractiveIndex;
        this.waterSmoothing = waterSmoothing;
        this.waterSurfaceColor = waterSurfaceColor;
        this.waterSurfaceOpacity = waterSurfaceOpacity;
        this.waterWaterDepth = waterWaterDepth;
        this.waterWaterSurface = waterWaterSurface;
        this.waterWaveHeight = waterWaveHeight;
    }

    /**
     * Creates options for `CreateCausticsOptions` with positional values.
     */
    public CreateCausticsOptions(Integer bottomBottom, Double bottomScaling, Long bottomRepeatMode, Long bottomBottomSizeDiffers, Double bottomBlur, Integer waterWaterSurface, Double waterWaveHeight, Double waterSmoothing, Double waterWaterDepth, Double waterRefractiveIndex, Color4 waterSurfaceColor, Double waterSurfaceOpacity, Double waterCausticsStrength, Integer skySky, Double skyScaling, Long skyRepeatMode) {
        this.bottomBlur = bottomBlur;
        this.bottomBottom = bottomBottom;
        this.bottomBottomSizeDiffers = bottomBottomSizeDiffers;
        this.bottomRepeatMode = bottomRepeatMode;
        this.bottomScaling = bottomScaling;
        this.lightingAmbientLight = null;
        this.lightingLightColor = null;
        this.lightingLightHeight = null;
        this.lightingLightIntensity = null;
        this.lightingLightPosition = null;
        this.lightingLightType = null;
        this.materialDiffuse = null;
        this.materialHighlightSharpness = null;
        this.materialSpecular = null;
        this.skyConvergence = null;
        this.skyIntensity = null;
        this.skyRepeatMode = skyRepeatMode;
        this.skyScaling = skyScaling;
        this.skySky = skySky;
        this.skySkySizeDiffers = null;
        this.waterCausticsStrength = waterCausticsStrength;
        this.waterRefractiveIndex = waterRefractiveIndex;
        this.waterSmoothing = waterSmoothing;
        this.waterSurfaceColor = waterSurfaceColor;
        this.waterSurfaceOpacity = waterSurfaceOpacity;
        this.waterWaterDepth = waterWaterDepth;
        this.waterWaterSurface = waterWaterSurface;
        this.waterWaveHeight = waterWaveHeight;
    }

    /**
     * Creates options for `CreateCausticsOptions` with positional values.
     */
    public CreateCausticsOptions(Integer bottomBottom, Double bottomScaling, Long bottomRepeatMode, Long bottomBottomSizeDiffers, Double bottomBlur, Integer waterWaterSurface, Double waterWaveHeight, Double waterSmoothing, Double waterWaterDepth, Double waterRefractiveIndex, Color4 waterSurfaceColor, Double waterSurfaceOpacity, Double waterCausticsStrength, Integer skySky, Double skyScaling, Long skyRepeatMode, Long skySkySizeDiffers) {
        this.bottomBlur = bottomBlur;
        this.bottomBottom = bottomBottom;
        this.bottomBottomSizeDiffers = bottomBottomSizeDiffers;
        this.bottomRepeatMode = bottomRepeatMode;
        this.bottomScaling = bottomScaling;
        this.lightingAmbientLight = null;
        this.lightingLightColor = null;
        this.lightingLightHeight = null;
        this.lightingLightIntensity = null;
        this.lightingLightPosition = null;
        this.lightingLightType = null;
        this.materialDiffuse = null;
        this.materialHighlightSharpness = null;
        this.materialSpecular = null;
        this.skyConvergence = null;
        this.skyIntensity = null;
        this.skyRepeatMode = skyRepeatMode;
        this.skyScaling = skyScaling;
        this.skySky = skySky;
        this.skySkySizeDiffers = skySkySizeDiffers;
        this.waterCausticsStrength = waterCausticsStrength;
        this.waterRefractiveIndex = waterRefractiveIndex;
        this.waterSmoothing = waterSmoothing;
        this.waterSurfaceColor = waterSurfaceColor;
        this.waterSurfaceOpacity = waterSurfaceOpacity;
        this.waterWaterDepth = waterWaterDepth;
        this.waterWaterSurface = waterWaterSurface;
        this.waterWaveHeight = waterWaveHeight;
    }

    /**
     * Creates options for `CreateCausticsOptions` with positional values.
     */
    public CreateCausticsOptions(Integer bottomBottom, Double bottomScaling, Long bottomRepeatMode, Long bottomBottomSizeDiffers, Double bottomBlur, Integer waterWaterSurface, Double waterWaveHeight, Double waterSmoothing, Double waterWaterDepth, Double waterRefractiveIndex, Color4 waterSurfaceColor, Double waterSurfaceOpacity, Double waterCausticsStrength, Integer skySky, Double skyScaling, Long skyRepeatMode, Long skySkySizeDiffers, Double skyIntensity) {
        this.bottomBlur = bottomBlur;
        this.bottomBottom = bottomBottom;
        this.bottomBottomSizeDiffers = bottomBottomSizeDiffers;
        this.bottomRepeatMode = bottomRepeatMode;
        this.bottomScaling = bottomScaling;
        this.lightingAmbientLight = null;
        this.lightingLightColor = null;
        this.lightingLightHeight = null;
        this.lightingLightIntensity = null;
        this.lightingLightPosition = null;
        this.lightingLightType = null;
        this.materialDiffuse = null;
        this.materialHighlightSharpness = null;
        this.materialSpecular = null;
        this.skyConvergence = null;
        this.skyIntensity = skyIntensity;
        this.skyRepeatMode = skyRepeatMode;
        this.skyScaling = skyScaling;
        this.skySky = skySky;
        this.skySkySizeDiffers = skySkySizeDiffers;
        this.waterCausticsStrength = waterCausticsStrength;
        this.waterRefractiveIndex = waterRefractiveIndex;
        this.waterSmoothing = waterSmoothing;
        this.waterSurfaceColor = waterSurfaceColor;
        this.waterSurfaceOpacity = waterSurfaceOpacity;
        this.waterWaterDepth = waterWaterDepth;
        this.waterWaterSurface = waterWaterSurface;
        this.waterWaveHeight = waterWaveHeight;
    }

    /**
     * Creates options for `CreateCausticsOptions` with positional values.
     */
    public CreateCausticsOptions(Integer bottomBottom, Double bottomScaling, Long bottomRepeatMode, Long bottomBottomSizeDiffers, Double bottomBlur, Integer waterWaterSurface, Double waterWaveHeight, Double waterSmoothing, Double waterWaterDepth, Double waterRefractiveIndex, Color4 waterSurfaceColor, Double waterSurfaceOpacity, Double waterCausticsStrength, Integer skySky, Double skyScaling, Long skyRepeatMode, Long skySkySizeDiffers, Double skyIntensity, Double skyConvergence) {
        this.bottomBlur = bottomBlur;
        this.bottomBottom = bottomBottom;
        this.bottomBottomSizeDiffers = bottomBottomSizeDiffers;
        this.bottomRepeatMode = bottomRepeatMode;
        this.bottomScaling = bottomScaling;
        this.lightingAmbientLight = null;
        this.lightingLightColor = null;
        this.lightingLightHeight = null;
        this.lightingLightIntensity = null;
        this.lightingLightPosition = null;
        this.lightingLightType = null;
        this.materialDiffuse = null;
        this.materialHighlightSharpness = null;
        this.materialSpecular = null;
        this.skyConvergence = skyConvergence;
        this.skyIntensity = skyIntensity;
        this.skyRepeatMode = skyRepeatMode;
        this.skyScaling = skyScaling;
        this.skySky = skySky;
        this.skySkySizeDiffers = skySkySizeDiffers;
        this.waterCausticsStrength = waterCausticsStrength;
        this.waterRefractiveIndex = waterRefractiveIndex;
        this.waterSmoothing = waterSmoothing;
        this.waterSurfaceColor = waterSurfaceColor;
        this.waterSurfaceOpacity = waterSurfaceOpacity;
        this.waterWaterDepth = waterWaterDepth;
        this.waterWaterSurface = waterWaterSurface;
        this.waterWaveHeight = waterWaveHeight;
    }

    /**
     * Creates options for `CreateCausticsOptions` with positional values.
     */
    public CreateCausticsOptions(Integer bottomBottom, Double bottomScaling, Long bottomRepeatMode, Long bottomBottomSizeDiffers, Double bottomBlur, Integer waterWaterSurface, Double waterWaveHeight, Double waterSmoothing, Double waterWaterDepth, Double waterRefractiveIndex, Color4 waterSurfaceColor, Double waterSurfaceOpacity, Double waterCausticsStrength, Integer skySky, Double skyScaling, Long skyRepeatMode, Long skySkySizeDiffers, Double skyIntensity, Double skyConvergence, Long lightingLightType) {
        this.bottomBlur = bottomBlur;
        this.bottomBottom = bottomBottom;
        this.bottomBottomSizeDiffers = bottomBottomSizeDiffers;
        this.bottomRepeatMode = bottomRepeatMode;
        this.bottomScaling = bottomScaling;
        this.lightingAmbientLight = null;
        this.lightingLightColor = null;
        this.lightingLightHeight = null;
        this.lightingLightIntensity = null;
        this.lightingLightPosition = null;
        this.lightingLightType = lightingLightType;
        this.materialDiffuse = null;
        this.materialHighlightSharpness = null;
        this.materialSpecular = null;
        this.skyConvergence = skyConvergence;
        this.skyIntensity = skyIntensity;
        this.skyRepeatMode = skyRepeatMode;
        this.skyScaling = skyScaling;
        this.skySky = skySky;
        this.skySkySizeDiffers = skySkySizeDiffers;
        this.waterCausticsStrength = waterCausticsStrength;
        this.waterRefractiveIndex = waterRefractiveIndex;
        this.waterSmoothing = waterSmoothing;
        this.waterSurfaceColor = waterSurfaceColor;
        this.waterSurfaceOpacity = waterSurfaceOpacity;
        this.waterWaterDepth = waterWaterDepth;
        this.waterWaterSurface = waterWaterSurface;
        this.waterWaveHeight = waterWaveHeight;
    }

    /**
     * Creates options for `CreateCausticsOptions` with positional values.
     */
    public CreateCausticsOptions(Integer bottomBottom, Double bottomScaling, Long bottomRepeatMode, Long bottomBottomSizeDiffers, Double bottomBlur, Integer waterWaterSurface, Double waterWaveHeight, Double waterSmoothing, Double waterWaterDepth, Double waterRefractiveIndex, Color4 waterSurfaceColor, Double waterSurfaceOpacity, Double waterCausticsStrength, Integer skySky, Double skyScaling, Long skyRepeatMode, Long skySkySizeDiffers, Double skyIntensity, Double skyConvergence, Long lightingLightType, Double lightingLightIntensity) {
        this.bottomBlur = bottomBlur;
        this.bottomBottom = bottomBottom;
        this.bottomBottomSizeDiffers = bottomBottomSizeDiffers;
        this.bottomRepeatMode = bottomRepeatMode;
        this.bottomScaling = bottomScaling;
        this.lightingAmbientLight = null;
        this.lightingLightColor = null;
        this.lightingLightHeight = null;
        this.lightingLightIntensity = lightingLightIntensity;
        this.lightingLightPosition = null;
        this.lightingLightType = lightingLightType;
        this.materialDiffuse = null;
        this.materialHighlightSharpness = null;
        this.materialSpecular = null;
        this.skyConvergence = skyConvergence;
        this.skyIntensity = skyIntensity;
        this.skyRepeatMode = skyRepeatMode;
        this.skyScaling = skyScaling;
        this.skySky = skySky;
        this.skySkySizeDiffers = skySkySizeDiffers;
        this.waterCausticsStrength = waterCausticsStrength;
        this.waterRefractiveIndex = waterRefractiveIndex;
        this.waterSmoothing = waterSmoothing;
        this.waterSurfaceColor = waterSurfaceColor;
        this.waterSurfaceOpacity = waterSurfaceOpacity;
        this.waterWaterDepth = waterWaterDepth;
        this.waterWaterSurface = waterWaterSurface;
        this.waterWaveHeight = waterWaveHeight;
    }

    /**
     * Creates options for `CreateCausticsOptions` with positional values.
     */
    public CreateCausticsOptions(Integer bottomBottom, Double bottomScaling, Long bottomRepeatMode, Long bottomBottomSizeDiffers, Double bottomBlur, Integer waterWaterSurface, Double waterWaveHeight, Double waterSmoothing, Double waterWaterDepth, Double waterRefractiveIndex, Color4 waterSurfaceColor, Double waterSurfaceOpacity, Double waterCausticsStrength, Integer skySky, Double skyScaling, Long skyRepeatMode, Long skySkySizeDiffers, Double skyIntensity, Double skyConvergence, Long lightingLightType, Double lightingLightIntensity, Color4 lightingLightColor) {
        this.bottomBlur = bottomBlur;
        this.bottomBottom = bottomBottom;
        this.bottomBottomSizeDiffers = bottomBottomSizeDiffers;
        this.bottomRepeatMode = bottomRepeatMode;
        this.bottomScaling = bottomScaling;
        this.lightingAmbientLight = null;
        this.lightingLightColor = lightingLightColor;
        this.lightingLightHeight = null;
        this.lightingLightIntensity = lightingLightIntensity;
        this.lightingLightPosition = null;
        this.lightingLightType = lightingLightType;
        this.materialDiffuse = null;
        this.materialHighlightSharpness = null;
        this.materialSpecular = null;
        this.skyConvergence = skyConvergence;
        this.skyIntensity = skyIntensity;
        this.skyRepeatMode = skyRepeatMode;
        this.skyScaling = skyScaling;
        this.skySky = skySky;
        this.skySkySizeDiffers = skySkySizeDiffers;
        this.waterCausticsStrength = waterCausticsStrength;
        this.waterRefractiveIndex = waterRefractiveIndex;
        this.waterSmoothing = waterSmoothing;
        this.waterSurfaceColor = waterSurfaceColor;
        this.waterSurfaceOpacity = waterSurfaceOpacity;
        this.waterWaterDepth = waterWaterDepth;
        this.waterWaterSurface = waterWaterSurface;
        this.waterWaveHeight = waterWaveHeight;
    }

    /**
     * Creates options for `CreateCausticsOptions` with positional values.
     */
    public CreateCausticsOptions(Integer bottomBottom, Double bottomScaling, Long bottomRepeatMode, Long bottomBottomSizeDiffers, Double bottomBlur, Integer waterWaterSurface, Double waterWaveHeight, Double waterSmoothing, Double waterWaterDepth, Double waterRefractiveIndex, Color4 waterSurfaceColor, Double waterSurfaceOpacity, Double waterCausticsStrength, Integer skySky, Double skyScaling, Long skyRepeatMode, Long skySkySizeDiffers, Double skyIntensity, Double skyConvergence, Long lightingLightType, Double lightingLightIntensity, Color4 lightingLightColor, Vector2 lightingLightPosition) {
        this.bottomBlur = bottomBlur;
        this.bottomBottom = bottomBottom;
        this.bottomBottomSizeDiffers = bottomBottomSizeDiffers;
        this.bottomRepeatMode = bottomRepeatMode;
        this.bottomScaling = bottomScaling;
        this.lightingAmbientLight = null;
        this.lightingLightColor = lightingLightColor;
        this.lightingLightHeight = null;
        this.lightingLightIntensity = lightingLightIntensity;
        this.lightingLightPosition = lightingLightPosition;
        this.lightingLightType = lightingLightType;
        this.materialDiffuse = null;
        this.materialHighlightSharpness = null;
        this.materialSpecular = null;
        this.skyConvergence = skyConvergence;
        this.skyIntensity = skyIntensity;
        this.skyRepeatMode = skyRepeatMode;
        this.skyScaling = skyScaling;
        this.skySky = skySky;
        this.skySkySizeDiffers = skySkySizeDiffers;
        this.waterCausticsStrength = waterCausticsStrength;
        this.waterRefractiveIndex = waterRefractiveIndex;
        this.waterSmoothing = waterSmoothing;
        this.waterSurfaceColor = waterSurfaceColor;
        this.waterSurfaceOpacity = waterSurfaceOpacity;
        this.waterWaterDepth = waterWaterDepth;
        this.waterWaterSurface = waterWaterSurface;
        this.waterWaveHeight = waterWaveHeight;
    }

    /**
     * Creates options for `CreateCausticsOptions` with positional values.
     */
    public CreateCausticsOptions(Integer bottomBottom, Double bottomScaling, Long bottomRepeatMode, Long bottomBottomSizeDiffers, Double bottomBlur, Integer waterWaterSurface, Double waterWaveHeight, Double waterSmoothing, Double waterWaterDepth, Double waterRefractiveIndex, Color4 waterSurfaceColor, Double waterSurfaceOpacity, Double waterCausticsStrength, Integer skySky, Double skyScaling, Long skyRepeatMode, Long skySkySizeDiffers, Double skyIntensity, Double skyConvergence, Long lightingLightType, Double lightingLightIntensity, Color4 lightingLightColor, Vector2 lightingLightPosition, Double lightingLightHeight) {
        this.bottomBlur = bottomBlur;
        this.bottomBottom = bottomBottom;
        this.bottomBottomSizeDiffers = bottomBottomSizeDiffers;
        this.bottomRepeatMode = bottomRepeatMode;
        this.bottomScaling = bottomScaling;
        this.lightingAmbientLight = null;
        this.lightingLightColor = lightingLightColor;
        this.lightingLightHeight = lightingLightHeight;
        this.lightingLightIntensity = lightingLightIntensity;
        this.lightingLightPosition = lightingLightPosition;
        this.lightingLightType = lightingLightType;
        this.materialDiffuse = null;
        this.materialHighlightSharpness = null;
        this.materialSpecular = null;
        this.skyConvergence = skyConvergence;
        this.skyIntensity = skyIntensity;
        this.skyRepeatMode = skyRepeatMode;
        this.skyScaling = skyScaling;
        this.skySky = skySky;
        this.skySkySizeDiffers = skySkySizeDiffers;
        this.waterCausticsStrength = waterCausticsStrength;
        this.waterRefractiveIndex = waterRefractiveIndex;
        this.waterSmoothing = waterSmoothing;
        this.waterSurfaceColor = waterSurfaceColor;
        this.waterSurfaceOpacity = waterSurfaceOpacity;
        this.waterWaterDepth = waterWaterDepth;
        this.waterWaterSurface = waterWaterSurface;
        this.waterWaveHeight = waterWaveHeight;
    }

    /**
     * Creates options for `CreateCausticsOptions` with positional values.
     */
    public CreateCausticsOptions(Integer bottomBottom, Double bottomScaling, Long bottomRepeatMode, Long bottomBottomSizeDiffers, Double bottomBlur, Integer waterWaterSurface, Double waterWaveHeight, Double waterSmoothing, Double waterWaterDepth, Double waterRefractiveIndex, Color4 waterSurfaceColor, Double waterSurfaceOpacity, Double waterCausticsStrength, Integer skySky, Double skyScaling, Long skyRepeatMode, Long skySkySizeDiffers, Double skyIntensity, Double skyConvergence, Long lightingLightType, Double lightingLightIntensity, Color4 lightingLightColor, Vector2 lightingLightPosition, Double lightingLightHeight, Double lightingAmbientLight) {
        this.bottomBlur = bottomBlur;
        this.bottomBottom = bottomBottom;
        this.bottomBottomSizeDiffers = bottomBottomSizeDiffers;
        this.bottomRepeatMode = bottomRepeatMode;
        this.bottomScaling = bottomScaling;
        this.lightingAmbientLight = lightingAmbientLight;
        this.lightingLightColor = lightingLightColor;
        this.lightingLightHeight = lightingLightHeight;
        this.lightingLightIntensity = lightingLightIntensity;
        this.lightingLightPosition = lightingLightPosition;
        this.lightingLightType = lightingLightType;
        this.materialDiffuse = null;
        this.materialHighlightSharpness = null;
        this.materialSpecular = null;
        this.skyConvergence = skyConvergence;
        this.skyIntensity = skyIntensity;
        this.skyRepeatMode = skyRepeatMode;
        this.skyScaling = skyScaling;
        this.skySky = skySky;
        this.skySkySizeDiffers = skySkySizeDiffers;
        this.waterCausticsStrength = waterCausticsStrength;
        this.waterRefractiveIndex = waterRefractiveIndex;
        this.waterSmoothing = waterSmoothing;
        this.waterSurfaceColor = waterSurfaceColor;
        this.waterSurfaceOpacity = waterSurfaceOpacity;
        this.waterWaterDepth = waterWaterDepth;
        this.waterWaterSurface = waterWaterSurface;
        this.waterWaveHeight = waterWaveHeight;
    }

    /**
     * Creates options for `CreateCausticsOptions` with positional values.
     */
    public CreateCausticsOptions(Integer bottomBottom, Double bottomScaling, Long bottomRepeatMode, Long bottomBottomSizeDiffers, Double bottomBlur, Integer waterWaterSurface, Double waterWaveHeight, Double waterSmoothing, Double waterWaterDepth, Double waterRefractiveIndex, Color4 waterSurfaceColor, Double waterSurfaceOpacity, Double waterCausticsStrength, Integer skySky, Double skyScaling, Long skyRepeatMode, Long skySkySizeDiffers, Double skyIntensity, Double skyConvergence, Long lightingLightType, Double lightingLightIntensity, Color4 lightingLightColor, Vector2 lightingLightPosition, Double lightingLightHeight, Double lightingAmbientLight, Double materialDiffuse) {
        this.bottomBlur = bottomBlur;
        this.bottomBottom = bottomBottom;
        this.bottomBottomSizeDiffers = bottomBottomSizeDiffers;
        this.bottomRepeatMode = bottomRepeatMode;
        this.bottomScaling = bottomScaling;
        this.lightingAmbientLight = lightingAmbientLight;
        this.lightingLightColor = lightingLightColor;
        this.lightingLightHeight = lightingLightHeight;
        this.lightingLightIntensity = lightingLightIntensity;
        this.lightingLightPosition = lightingLightPosition;
        this.lightingLightType = lightingLightType;
        this.materialDiffuse = materialDiffuse;
        this.materialHighlightSharpness = null;
        this.materialSpecular = null;
        this.skyConvergence = skyConvergence;
        this.skyIntensity = skyIntensity;
        this.skyRepeatMode = skyRepeatMode;
        this.skyScaling = skyScaling;
        this.skySky = skySky;
        this.skySkySizeDiffers = skySkySizeDiffers;
        this.waterCausticsStrength = waterCausticsStrength;
        this.waterRefractiveIndex = waterRefractiveIndex;
        this.waterSmoothing = waterSmoothing;
        this.waterSurfaceColor = waterSurfaceColor;
        this.waterSurfaceOpacity = waterSurfaceOpacity;
        this.waterWaterDepth = waterWaterDepth;
        this.waterWaterSurface = waterWaterSurface;
        this.waterWaveHeight = waterWaveHeight;
    }

    /**
     * Creates options for `CreateCausticsOptions` with positional values.
     */
    public CreateCausticsOptions(Integer bottomBottom, Double bottomScaling, Long bottomRepeatMode, Long bottomBottomSizeDiffers, Double bottomBlur, Integer waterWaterSurface, Double waterWaveHeight, Double waterSmoothing, Double waterWaterDepth, Double waterRefractiveIndex, Color4 waterSurfaceColor, Double waterSurfaceOpacity, Double waterCausticsStrength, Integer skySky, Double skyScaling, Long skyRepeatMode, Long skySkySizeDiffers, Double skyIntensity, Double skyConvergence, Long lightingLightType, Double lightingLightIntensity, Color4 lightingLightColor, Vector2 lightingLightPosition, Double lightingLightHeight, Double lightingAmbientLight, Double materialDiffuse, Double materialSpecular) {
        this.bottomBlur = bottomBlur;
        this.bottomBottom = bottomBottom;
        this.bottomBottomSizeDiffers = bottomBottomSizeDiffers;
        this.bottomRepeatMode = bottomRepeatMode;
        this.bottomScaling = bottomScaling;
        this.lightingAmbientLight = lightingAmbientLight;
        this.lightingLightColor = lightingLightColor;
        this.lightingLightHeight = lightingLightHeight;
        this.lightingLightIntensity = lightingLightIntensity;
        this.lightingLightPosition = lightingLightPosition;
        this.lightingLightType = lightingLightType;
        this.materialDiffuse = materialDiffuse;
        this.materialHighlightSharpness = null;
        this.materialSpecular = materialSpecular;
        this.skyConvergence = skyConvergence;
        this.skyIntensity = skyIntensity;
        this.skyRepeatMode = skyRepeatMode;
        this.skyScaling = skyScaling;
        this.skySky = skySky;
        this.skySkySizeDiffers = skySkySizeDiffers;
        this.waterCausticsStrength = waterCausticsStrength;
        this.waterRefractiveIndex = waterRefractiveIndex;
        this.waterSmoothing = waterSmoothing;
        this.waterSurfaceColor = waterSurfaceColor;
        this.waterSurfaceOpacity = waterSurfaceOpacity;
        this.waterWaterDepth = waterWaterDepth;
        this.waterWaterSurface = waterWaterSurface;
        this.waterWaveHeight = waterWaveHeight;
    }

    /**
     * Creates options for `CreateCausticsOptions` with positional values.
     */
    public CreateCausticsOptions(Integer bottomBottom, Double bottomScaling, Long bottomRepeatMode, Long bottomBottomSizeDiffers, Double bottomBlur, Integer waterWaterSurface, Double waterWaveHeight, Double waterSmoothing, Double waterWaterDepth, Double waterRefractiveIndex, Color4 waterSurfaceColor, Double waterSurfaceOpacity, Double waterCausticsStrength, Integer skySky, Double skyScaling, Long skyRepeatMode, Long skySkySizeDiffers, Double skyIntensity, Double skyConvergence, Long lightingLightType, Double lightingLightIntensity, Color4 lightingLightColor, Vector2 lightingLightPosition, Double lightingLightHeight, Double lightingAmbientLight, Double materialDiffuse, Double materialSpecular, Double materialHighlightSharpness) {
        this.bottomBlur = bottomBlur;
        this.bottomBottom = bottomBottom;
        this.bottomBottomSizeDiffers = bottomBottomSizeDiffers;
        this.bottomRepeatMode = bottomRepeatMode;
        this.bottomScaling = bottomScaling;
        this.lightingAmbientLight = lightingAmbientLight;
        this.lightingLightColor = lightingLightColor;
        this.lightingLightHeight = lightingLightHeight;
        this.lightingLightIntensity = lightingLightIntensity;
        this.lightingLightPosition = lightingLightPosition;
        this.lightingLightType = lightingLightType;
        this.materialDiffuse = materialDiffuse;
        this.materialHighlightSharpness = materialHighlightSharpness;
        this.materialSpecular = materialSpecular;
        this.skyConvergence = skyConvergence;
        this.skyIntensity = skyIntensity;
        this.skyRepeatMode = skyRepeatMode;
        this.skyScaling = skyScaling;
        this.skySky = skySky;
        this.skySkySizeDiffers = skySkySizeDiffers;
        this.waterCausticsStrength = waterCausticsStrength;
        this.waterRefractiveIndex = waterRefractiveIndex;
        this.waterSmoothing = waterSmoothing;
        this.waterSurfaceColor = waterSurfaceColor;
        this.waterSurfaceOpacity = waterSurfaceOpacity;
        this.waterWaterDepth = waterWaterDepth;
        this.waterWaterSurface = waterWaterSurface;
        this.waterWaveHeight = waterWaveHeight;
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
     * Builder for {@link CreateCausticsOptions}.
     */
    public static final class Builder {
        private Double bottomBlur;
        private Integer bottomBottom;
        private Long bottomBottomSizeDiffers;
        private Long bottomRepeatMode;
        private Double bottomScaling;
        private Double lightingAmbientLight;
        private Color4 lightingLightColor;
        private Double lightingLightHeight;
        private Double lightingLightIntensity;
        private Vector2 lightingLightPosition;
        private Long lightingLightType;
        private Double materialDiffuse;
        private Double materialHighlightSharpness;
        private Double materialSpecular;
        private Double skyConvergence;
        private Double skyIntensity;
        private Long skyRepeatMode;
        private Double skyScaling;
        private Integer skySky;
        private Long skySkySizeDiffers;
        private Double waterCausticsStrength;
        private Double waterRefractiveIndex;
        private Double waterSmoothing;
        private Color4 waterSurfaceColor;
        private Double waterSurfaceOpacity;
        private Double waterWaterDepth;
        private Integer waterWaterSurface;
        private Double waterWaveHeight;

        /**
         * Blur [range 0..100].
         */
        public Builder bottomBlur(Double value) {
            this.bottomBlur = value;
            return this;
        }

        /**
         * Bottom.
         */
        public Builder bottomBottom(Integer value) {
            this.bottomBottom = value;
            return this;
        }

        /**
         * If Layer Size Differs (0: Center, 1: Stretch to Fit).
         */
        public Builder bottomBottomSizeDiffers(Long value) {
            this.bottomBottomSizeDiffers = value;
            return this;
        }

        /**
         * Repeat Mode (0: Once, 1: Tiled, 2: Reflected).
         */
        public Builder bottomRepeatMode(Long value) {
            this.bottomRepeatMode = value;
            return this;
        }

        /**
         * Scaling [range 0.01..10].
         */
        public Builder bottomScaling(Double value) {
            this.bottomScaling = value;
            return this;
        }

        /**
         * Ambient Light [range 0..2].
         */
        public Builder lightingAmbientLight(Double value) {
            this.lightingAmbientLight = value;
            return this;
        }

        /**
         * Light Color.
         */
        public Builder lightingLightColor(Color4 value) {
            this.lightingLightColor = value;
            return this;
        }

        /**
         * Light Height [range 0..10].
         */
        public Builder lightingLightHeight(Double value) {
            this.lightingLightHeight = value;
            return this;
        }

        /**
         * Light Intensity [range 0..4].
         */
        public Builder lightingLightIntensity(Double value) {
            this.lightingLightIntensity = value;
            return this;
        }

        /**
         * Light Position.
         */
        public Builder lightingLightPosition(Vector2 value) {
            this.lightingLightPosition = value;
            return this;
        }

        /**
         * Light Type (0: Distant Source, 1: Point Source, 2: First Comp Light).
         */
        public Builder lightingLightType(Long value) {
            this.lightingLightType = value;
            return this;
        }

        /**
         * Diffuse Reflection [range 0..2].
         */
        public Builder materialDiffuse(Double value) {
            this.materialDiffuse = value;
            return this;
        }

        /**
         * Highlight Sharpness [range 1..100].
         */
        public Builder materialHighlightSharpness(Double value) {
            this.materialHighlightSharpness = value;
            return this;
        }

        /**
         * Specular Reflection [range 0..2].
         */
        public Builder materialSpecular(Double value) {
            this.materialSpecular = value;
            return this;
        }

        /**
         * Convergence [range 0..1].
         */
        public Builder skyConvergence(Double value) {
            this.skyConvergence = value;
            return this;
        }

        /**
         * Intensity [range 0..1].
         */
        public Builder skyIntensity(Double value) {
            this.skyIntensity = value;
            return this;
        }

        /**
         * Repeat Mode (0: Once, 1: Tiled, 2: Reflected).
         */
        public Builder skyRepeatMode(Long value) {
            this.skyRepeatMode = value;
            return this;
        }

        /**
         * Scaling [range 0.01..10].
         */
        public Builder skyScaling(Double value) {
            this.skyScaling = value;
            return this;
        }

        /**
         * Sky.
         */
        public Builder skySky(Integer value) {
            this.skySky = value;
            return this;
        }

        /**
         * If Layer Size Differs (0: Center, 1: Stretch to Fit).
         */
        public Builder skySkySizeDiffers(Long value) {
            this.skySkySizeDiffers = value;
            return this;
        }

        /**
         * Caustics Strength [range 0..1].
         */
        public Builder waterCausticsStrength(Double value) {
            this.waterCausticsStrength = value;
            return this;
        }

        /**
         * Refractive Index [range 1..3].
         */
        public Builder waterRefractiveIndex(Double value) {
            this.waterRefractiveIndex = value;
            return this;
        }

        /**
         * Smoothing [range 0..100].
         */
        public Builder waterSmoothing(Double value) {
            this.waterSmoothing = value;
            return this;
        }

        /**
         * Surface Color.
         */
        public Builder waterSurfaceColor(Color4 value) {
            this.waterSurfaceColor = value;
            return this;
        }

        /**
         * Surface Opacity [range 0..1].
         */
        public Builder waterSurfaceOpacity(Double value) {
            this.waterSurfaceOpacity = value;
            return this;
        }

        /**
         * Water Depth [range 0..1].
         */
        public Builder waterWaterDepth(Double value) {
            this.waterWaterDepth = value;
            return this;
        }

        /**
         * Water Surface.
         */
        public Builder waterWaterSurface(Integer value) {
            this.waterWaterSurface = value;
            return this;
        }

        /**
         * Wave Height [range -1..1].
         */
        public Builder waterWaveHeight(Double value) {
            this.waterWaveHeight = value;
            return this;
        }

        /**
         * Builds the options.
         *
         * @return the built options
         */
        public CreateCausticsOptions build() {
            return new CreateCausticsOptions(this);
        }
    }
}
