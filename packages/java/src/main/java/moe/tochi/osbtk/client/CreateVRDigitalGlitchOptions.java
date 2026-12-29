package moe.tochi.osbtk.client;

import java.util.List;
import java.util.Map;

/**
 * Request to create the `VR Digital Glitch` Immersive Video effect.
 */
public final class CreateVRDigitalGlitchOptions {
    /**
     * Blue Offset [range -10..10].
     */
    public final Double colorBlueOffset;
    /**
     * Color Distortion [range 0..100].
     */
    public final Double colorDistortion;
    /**
     * Color Evolution.
     */
    public final Double colorEvolution;
    /**
     * Green Offset [range -10..10].
     */
    public final Double colorGreenOffset;
    /**
     * Red Offset [range -10..10].
     */
    public final Double colorRedOffset;
    /**
     * Distortion Complexity [range 1..100].
     */
    public final Double distortionComplexity;
    /**
     * Distortion Evolution.
     */
    public final Double distortionEvolution;
    /**
     * Distortion Rate [range 0..60].
     */
    public final Double distortionRate;
    /**
     * Cycle (in Revolutions) [range 1..1000].
     */
    public final Double evolutionOptionsCycle;
    /**
     * Cycle Evolution.
     */
    public final Boolean evolutionOptionsCycleEvolution;
    /**
     * Frame Layout (0: Monoscopic, 1: Stereo - Over/Under, 2: Stereo - Side by Side).
     */
    public final Long frameLayout;
    /**
     * Geometric Distortion [range 0..100].
     */
    public final Double geometricDistortion;
    /**
     * Horizontal Displacement [range 0..400].
     */
    public final Double geometricHorizontalDisplacement;
    /**
     * Vertical Displacement [range 0..400].
     */
    public final Double geometricVerticalDisplacement;
    /**
     * Geometry Distortion X [range 0..400].
     */
    public final Double geometryDistortionX;
    /**
     * Geometry Distortion Y [range 0..400].
     */
    public final Double geometryDistortionY;
    /**
     * Geometry Distortion Z [range 0..400].
     */
    public final Double geometryDistortionZ;
    /**
     * Horizontal Field of View [range 1..360].
     */
    public final Double horizontalFieldOfView;
    /**
     * Master Amplitude [range 0..500].
     */
    public final Double masterAmplitude;
    /**
     * Color Noise [range 0..100].
     */
    public final Double noiseColorNoise;
    /**
     * Noise Evolution.
     */
    public final Double noiseEvolution;
    /**
     * Noise Quantity [range 0..100].
     */
    public final Double noiseQuantity;
    /**
     * Noise Scale [range 1..100].
     */
    public final Double noiseScale;
    /**
     * Noise Strength [range 0..100].
     */
    public final Double noiseStrength;
    /**
     * POI Aspect [range 0.01..100].
     */
    public final Double poiAspect;
    /**
     * POI Scale [range 0..1000].
     */
    public final Double poiScale;
    /**
     * Random Seed [range 0..10000].
     */
    public final Double randomSeed;
    /**
     * Scanlines [range 0..100].
     */
    public final Double scanlines;
    /**
     * Scanline Spacing [range 2..100].
     */
    public final Double scanlineSpacing;
    /**
     * Sub Influence [range 0..100].
     */
    public final Double subSettingsSubInfluence;
    /**
     * Sub Scaling [range 10..100].
     */
    public final Double subSettingsSubScaling;
    /**
     * Target Feather [range 0..180].
     */
    public final Double targetFeather;
    /**
     * Target Pan.
     */
    public final Double targetPan;
    /**
     * Target Radius [range 0..180].
     */
    public final Double targetRadius;
    /**
     * Target Tilt.
     */
    public final Double targetTilt;
    /**
     * Scale X [range 1..10000].
     */
    public final Double transformScaleX;
    /**
     * Scale Y [range 1..10000].
     */
    public final Double transformScaleY;
    /**
     * Scale Z [range 1..10000].
     */
    public final Double transformScaleZ;
    /**
     * Translate X [range -10000..10000].
     */
    public final Double transformTranslateX;
    /**
     * Translate Y [range -10000..10000].
     */
    public final Double transformTranslateY;
    /**
     * Translate Z [range -10000..10000].
     */
    public final Double transformTranslateZ;
    /**
     * Vertical Field of View [range 1..180].
     */
    public final Double verticalFieldOfView;

    private CreateVRDigitalGlitchOptions(Builder builder) {
        this.colorBlueOffset = builder.colorBlueOffset;
        this.colorDistortion = builder.colorDistortion;
        this.colorEvolution = builder.colorEvolution;
        this.colorGreenOffset = builder.colorGreenOffset;
        this.colorRedOffset = builder.colorRedOffset;
        this.distortionComplexity = builder.distortionComplexity;
        this.distortionEvolution = builder.distortionEvolution;
        this.distortionRate = builder.distortionRate;
        this.evolutionOptionsCycle = builder.evolutionOptionsCycle;
        this.evolutionOptionsCycleEvolution = builder.evolutionOptionsCycleEvolution;
        this.frameLayout = builder.frameLayout;
        this.geometricDistortion = builder.geometricDistortion;
        this.geometricHorizontalDisplacement = builder.geometricHorizontalDisplacement;
        this.geometricVerticalDisplacement = builder.geometricVerticalDisplacement;
        this.geometryDistortionX = builder.geometryDistortionX;
        this.geometryDistortionY = builder.geometryDistortionY;
        this.geometryDistortionZ = builder.geometryDistortionZ;
        this.horizontalFieldOfView = builder.horizontalFieldOfView;
        this.masterAmplitude = builder.masterAmplitude;
        this.noiseColorNoise = builder.noiseColorNoise;
        this.noiseEvolution = builder.noiseEvolution;
        this.noiseQuantity = builder.noiseQuantity;
        this.noiseScale = builder.noiseScale;
        this.noiseStrength = builder.noiseStrength;
        this.poiAspect = builder.poiAspect;
        this.poiScale = builder.poiScale;
        this.randomSeed = builder.randomSeed;
        this.scanlines = builder.scanlines;
        this.scanlineSpacing = builder.scanlineSpacing;
        this.subSettingsSubInfluence = builder.subSettingsSubInfluence;
        this.subSettingsSubScaling = builder.subSettingsSubScaling;
        this.targetFeather = builder.targetFeather;
        this.targetPan = builder.targetPan;
        this.targetRadius = builder.targetRadius;
        this.targetTilt = builder.targetTilt;
        this.transformScaleX = builder.transformScaleX;
        this.transformScaleY = builder.transformScaleY;
        this.transformScaleZ = builder.transformScaleZ;
        this.transformTranslateX = builder.transformTranslateX;
        this.transformTranslateY = builder.transformTranslateY;
        this.transformTranslateZ = builder.transformTranslateZ;
        this.verticalFieldOfView = builder.verticalFieldOfView;
    }

    /**
     * Creates options for `CreateVRDigitalGlitchOptions` with positional values.
     */
    public CreateVRDigitalGlitchOptions() {
        this.colorBlueOffset = null;
        this.colorDistortion = null;
        this.colorEvolution = null;
        this.colorGreenOffset = null;
        this.colorRedOffset = null;
        this.distortionComplexity = null;
        this.distortionEvolution = null;
        this.distortionRate = null;
        this.evolutionOptionsCycle = null;
        this.evolutionOptionsCycleEvolution = null;
        this.frameLayout = null;
        this.geometricDistortion = null;
        this.geometricHorizontalDisplacement = null;
        this.geometricVerticalDisplacement = null;
        this.geometryDistortionX = null;
        this.geometryDistortionY = null;
        this.geometryDistortionZ = null;
        this.horizontalFieldOfView = null;
        this.masterAmplitude = null;
        this.noiseColorNoise = null;
        this.noiseEvolution = null;
        this.noiseQuantity = null;
        this.noiseScale = null;
        this.noiseStrength = null;
        this.poiAspect = null;
        this.poiScale = null;
        this.randomSeed = null;
        this.scanlines = null;
        this.scanlineSpacing = null;
        this.subSettingsSubInfluence = null;
        this.subSettingsSubScaling = null;
        this.targetFeather = null;
        this.targetPan = null;
        this.targetRadius = null;
        this.targetTilt = null;
        this.transformScaleX = null;
        this.transformScaleY = null;
        this.transformScaleZ = null;
        this.transformTranslateX = null;
        this.transformTranslateY = null;
        this.transformTranslateZ = null;
        this.verticalFieldOfView = null;
    }

    /**
     * Creates options for `CreateVRDigitalGlitchOptions` with positional values.
     */
    public CreateVRDigitalGlitchOptions(Long frameLayout) {
        this.colorBlueOffset = null;
        this.colorDistortion = null;
        this.colorEvolution = null;
        this.colorGreenOffset = null;
        this.colorRedOffset = null;
        this.distortionComplexity = null;
        this.distortionEvolution = null;
        this.distortionRate = null;
        this.evolutionOptionsCycle = null;
        this.evolutionOptionsCycleEvolution = null;
        this.frameLayout = frameLayout;
        this.geometricDistortion = null;
        this.geometricHorizontalDisplacement = null;
        this.geometricVerticalDisplacement = null;
        this.geometryDistortionX = null;
        this.geometryDistortionY = null;
        this.geometryDistortionZ = null;
        this.horizontalFieldOfView = null;
        this.masterAmplitude = null;
        this.noiseColorNoise = null;
        this.noiseEvolution = null;
        this.noiseQuantity = null;
        this.noiseScale = null;
        this.noiseStrength = null;
        this.poiAspect = null;
        this.poiScale = null;
        this.randomSeed = null;
        this.scanlines = null;
        this.scanlineSpacing = null;
        this.subSettingsSubInfluence = null;
        this.subSettingsSubScaling = null;
        this.targetFeather = null;
        this.targetPan = null;
        this.targetRadius = null;
        this.targetTilt = null;
        this.transformScaleX = null;
        this.transformScaleY = null;
        this.transformScaleZ = null;
        this.transformTranslateX = null;
        this.transformTranslateY = null;
        this.transformTranslateZ = null;
        this.verticalFieldOfView = null;
    }

    /**
     * Creates options for `CreateVRDigitalGlitchOptions` with positional values.
     */
    public CreateVRDigitalGlitchOptions(Long frameLayout, Double horizontalFieldOfView) {
        this.colorBlueOffset = null;
        this.colorDistortion = null;
        this.colorEvolution = null;
        this.colorGreenOffset = null;
        this.colorRedOffset = null;
        this.distortionComplexity = null;
        this.distortionEvolution = null;
        this.distortionRate = null;
        this.evolutionOptionsCycle = null;
        this.evolutionOptionsCycleEvolution = null;
        this.frameLayout = frameLayout;
        this.geometricDistortion = null;
        this.geometricHorizontalDisplacement = null;
        this.geometricVerticalDisplacement = null;
        this.geometryDistortionX = null;
        this.geometryDistortionY = null;
        this.geometryDistortionZ = null;
        this.horizontalFieldOfView = horizontalFieldOfView;
        this.masterAmplitude = null;
        this.noiseColorNoise = null;
        this.noiseEvolution = null;
        this.noiseQuantity = null;
        this.noiseScale = null;
        this.noiseStrength = null;
        this.poiAspect = null;
        this.poiScale = null;
        this.randomSeed = null;
        this.scanlines = null;
        this.scanlineSpacing = null;
        this.subSettingsSubInfluence = null;
        this.subSettingsSubScaling = null;
        this.targetFeather = null;
        this.targetPan = null;
        this.targetRadius = null;
        this.targetTilt = null;
        this.transformScaleX = null;
        this.transformScaleY = null;
        this.transformScaleZ = null;
        this.transformTranslateX = null;
        this.transformTranslateY = null;
        this.transformTranslateZ = null;
        this.verticalFieldOfView = null;
    }

    /**
     * Creates options for `CreateVRDigitalGlitchOptions` with positional values.
     */
    public CreateVRDigitalGlitchOptions(Long frameLayout, Double horizontalFieldOfView, Double verticalFieldOfView) {
        this.colorBlueOffset = null;
        this.colorDistortion = null;
        this.colorEvolution = null;
        this.colorGreenOffset = null;
        this.colorRedOffset = null;
        this.distortionComplexity = null;
        this.distortionEvolution = null;
        this.distortionRate = null;
        this.evolutionOptionsCycle = null;
        this.evolutionOptionsCycleEvolution = null;
        this.frameLayout = frameLayout;
        this.geometricDistortion = null;
        this.geometricHorizontalDisplacement = null;
        this.geometricVerticalDisplacement = null;
        this.geometryDistortionX = null;
        this.geometryDistortionY = null;
        this.geometryDistortionZ = null;
        this.horizontalFieldOfView = horizontalFieldOfView;
        this.masterAmplitude = null;
        this.noiseColorNoise = null;
        this.noiseEvolution = null;
        this.noiseQuantity = null;
        this.noiseScale = null;
        this.noiseStrength = null;
        this.poiAspect = null;
        this.poiScale = null;
        this.randomSeed = null;
        this.scanlines = null;
        this.scanlineSpacing = null;
        this.subSettingsSubInfluence = null;
        this.subSettingsSubScaling = null;
        this.targetFeather = null;
        this.targetPan = null;
        this.targetRadius = null;
        this.targetTilt = null;
        this.transformScaleX = null;
        this.transformScaleY = null;
        this.transformScaleZ = null;
        this.transformTranslateX = null;
        this.transformTranslateY = null;
        this.transformTranslateZ = null;
        this.verticalFieldOfView = verticalFieldOfView;
    }

    /**
     * Creates options for `CreateVRDigitalGlitchOptions` with positional values.
     */
    public CreateVRDigitalGlitchOptions(Long frameLayout, Double horizontalFieldOfView, Double verticalFieldOfView, Double poiScale) {
        this.colorBlueOffset = null;
        this.colorDistortion = null;
        this.colorEvolution = null;
        this.colorGreenOffset = null;
        this.colorRedOffset = null;
        this.distortionComplexity = null;
        this.distortionEvolution = null;
        this.distortionRate = null;
        this.evolutionOptionsCycle = null;
        this.evolutionOptionsCycleEvolution = null;
        this.frameLayout = frameLayout;
        this.geometricDistortion = null;
        this.geometricHorizontalDisplacement = null;
        this.geometricVerticalDisplacement = null;
        this.geometryDistortionX = null;
        this.geometryDistortionY = null;
        this.geometryDistortionZ = null;
        this.horizontalFieldOfView = horizontalFieldOfView;
        this.masterAmplitude = null;
        this.noiseColorNoise = null;
        this.noiseEvolution = null;
        this.noiseQuantity = null;
        this.noiseScale = null;
        this.noiseStrength = null;
        this.poiAspect = null;
        this.poiScale = poiScale;
        this.randomSeed = null;
        this.scanlines = null;
        this.scanlineSpacing = null;
        this.subSettingsSubInfluence = null;
        this.subSettingsSubScaling = null;
        this.targetFeather = null;
        this.targetPan = null;
        this.targetRadius = null;
        this.targetTilt = null;
        this.transformScaleX = null;
        this.transformScaleY = null;
        this.transformScaleZ = null;
        this.transformTranslateX = null;
        this.transformTranslateY = null;
        this.transformTranslateZ = null;
        this.verticalFieldOfView = verticalFieldOfView;
    }

    /**
     * Creates options for `CreateVRDigitalGlitchOptions` with positional values.
     */
    public CreateVRDigitalGlitchOptions(Long frameLayout, Double horizontalFieldOfView, Double verticalFieldOfView, Double poiScale, Double poiAspect) {
        this.colorBlueOffset = null;
        this.colorDistortion = null;
        this.colorEvolution = null;
        this.colorGreenOffset = null;
        this.colorRedOffset = null;
        this.distortionComplexity = null;
        this.distortionEvolution = null;
        this.distortionRate = null;
        this.evolutionOptionsCycle = null;
        this.evolutionOptionsCycleEvolution = null;
        this.frameLayout = frameLayout;
        this.geometricDistortion = null;
        this.geometricHorizontalDisplacement = null;
        this.geometricVerticalDisplacement = null;
        this.geometryDistortionX = null;
        this.geometryDistortionY = null;
        this.geometryDistortionZ = null;
        this.horizontalFieldOfView = horizontalFieldOfView;
        this.masterAmplitude = null;
        this.noiseColorNoise = null;
        this.noiseEvolution = null;
        this.noiseQuantity = null;
        this.noiseScale = null;
        this.noiseStrength = null;
        this.poiAspect = poiAspect;
        this.poiScale = poiScale;
        this.randomSeed = null;
        this.scanlines = null;
        this.scanlineSpacing = null;
        this.subSettingsSubInfluence = null;
        this.subSettingsSubScaling = null;
        this.targetFeather = null;
        this.targetPan = null;
        this.targetRadius = null;
        this.targetTilt = null;
        this.transformScaleX = null;
        this.transformScaleY = null;
        this.transformScaleZ = null;
        this.transformTranslateX = null;
        this.transformTranslateY = null;
        this.transformTranslateZ = null;
        this.verticalFieldOfView = verticalFieldOfView;
    }

    /**
     * Creates options for `CreateVRDigitalGlitchOptions` with positional values.
     */
    public CreateVRDigitalGlitchOptions(Long frameLayout, Double horizontalFieldOfView, Double verticalFieldOfView, Double poiScale, Double poiAspect, Double masterAmplitude) {
        this.colorBlueOffset = null;
        this.colorDistortion = null;
        this.colorEvolution = null;
        this.colorGreenOffset = null;
        this.colorRedOffset = null;
        this.distortionComplexity = null;
        this.distortionEvolution = null;
        this.distortionRate = null;
        this.evolutionOptionsCycle = null;
        this.evolutionOptionsCycleEvolution = null;
        this.frameLayout = frameLayout;
        this.geometricDistortion = null;
        this.geometricHorizontalDisplacement = null;
        this.geometricVerticalDisplacement = null;
        this.geometryDistortionX = null;
        this.geometryDistortionY = null;
        this.geometryDistortionZ = null;
        this.horizontalFieldOfView = horizontalFieldOfView;
        this.masterAmplitude = masterAmplitude;
        this.noiseColorNoise = null;
        this.noiseEvolution = null;
        this.noiseQuantity = null;
        this.noiseScale = null;
        this.noiseStrength = null;
        this.poiAspect = poiAspect;
        this.poiScale = poiScale;
        this.randomSeed = null;
        this.scanlines = null;
        this.scanlineSpacing = null;
        this.subSettingsSubInfluence = null;
        this.subSettingsSubScaling = null;
        this.targetFeather = null;
        this.targetPan = null;
        this.targetRadius = null;
        this.targetTilt = null;
        this.transformScaleX = null;
        this.transformScaleY = null;
        this.transformScaleZ = null;
        this.transformTranslateX = null;
        this.transformTranslateY = null;
        this.transformTranslateZ = null;
        this.verticalFieldOfView = verticalFieldOfView;
    }

    /**
     * Creates options for `CreateVRDigitalGlitchOptions` with positional values.
     */
    public CreateVRDigitalGlitchOptions(Long frameLayout, Double horizontalFieldOfView, Double verticalFieldOfView, Double poiScale, Double poiAspect, Double masterAmplitude, Double distortionRate) {
        this.colorBlueOffset = null;
        this.colorDistortion = null;
        this.colorEvolution = null;
        this.colorGreenOffset = null;
        this.colorRedOffset = null;
        this.distortionComplexity = null;
        this.distortionEvolution = null;
        this.distortionRate = distortionRate;
        this.evolutionOptionsCycle = null;
        this.evolutionOptionsCycleEvolution = null;
        this.frameLayout = frameLayout;
        this.geometricDistortion = null;
        this.geometricHorizontalDisplacement = null;
        this.geometricVerticalDisplacement = null;
        this.geometryDistortionX = null;
        this.geometryDistortionY = null;
        this.geometryDistortionZ = null;
        this.horizontalFieldOfView = horizontalFieldOfView;
        this.masterAmplitude = masterAmplitude;
        this.noiseColorNoise = null;
        this.noiseEvolution = null;
        this.noiseQuantity = null;
        this.noiseScale = null;
        this.noiseStrength = null;
        this.poiAspect = poiAspect;
        this.poiScale = poiScale;
        this.randomSeed = null;
        this.scanlines = null;
        this.scanlineSpacing = null;
        this.subSettingsSubInfluence = null;
        this.subSettingsSubScaling = null;
        this.targetFeather = null;
        this.targetPan = null;
        this.targetRadius = null;
        this.targetTilt = null;
        this.transformScaleX = null;
        this.transformScaleY = null;
        this.transformScaleZ = null;
        this.transformTranslateX = null;
        this.transformTranslateY = null;
        this.transformTranslateZ = null;
        this.verticalFieldOfView = verticalFieldOfView;
    }

    /**
     * Creates options for `CreateVRDigitalGlitchOptions` with positional values.
     */
    public CreateVRDigitalGlitchOptions(Long frameLayout, Double horizontalFieldOfView, Double verticalFieldOfView, Double poiScale, Double poiAspect, Double masterAmplitude, Double distortionRate, Double distortionComplexity) {
        this.colorBlueOffset = null;
        this.colorDistortion = null;
        this.colorEvolution = null;
        this.colorGreenOffset = null;
        this.colorRedOffset = null;
        this.distortionComplexity = distortionComplexity;
        this.distortionEvolution = null;
        this.distortionRate = distortionRate;
        this.evolutionOptionsCycle = null;
        this.evolutionOptionsCycleEvolution = null;
        this.frameLayout = frameLayout;
        this.geometricDistortion = null;
        this.geometricHorizontalDisplacement = null;
        this.geometricVerticalDisplacement = null;
        this.geometryDistortionX = null;
        this.geometryDistortionY = null;
        this.geometryDistortionZ = null;
        this.horizontalFieldOfView = horizontalFieldOfView;
        this.masterAmplitude = masterAmplitude;
        this.noiseColorNoise = null;
        this.noiseEvolution = null;
        this.noiseQuantity = null;
        this.noiseScale = null;
        this.noiseStrength = null;
        this.poiAspect = poiAspect;
        this.poiScale = poiScale;
        this.randomSeed = null;
        this.scanlines = null;
        this.scanlineSpacing = null;
        this.subSettingsSubInfluence = null;
        this.subSettingsSubScaling = null;
        this.targetFeather = null;
        this.targetPan = null;
        this.targetRadius = null;
        this.targetTilt = null;
        this.transformScaleX = null;
        this.transformScaleY = null;
        this.transformScaleZ = null;
        this.transformTranslateX = null;
        this.transformTranslateY = null;
        this.transformTranslateZ = null;
        this.verticalFieldOfView = verticalFieldOfView;
    }

    /**
     * Creates options for `CreateVRDigitalGlitchOptions` with positional values.
     */
    public CreateVRDigitalGlitchOptions(Long frameLayout, Double horizontalFieldOfView, Double verticalFieldOfView, Double poiScale, Double poiAspect, Double masterAmplitude, Double distortionRate, Double distortionComplexity, Double distortionEvolution) {
        this.colorBlueOffset = null;
        this.colorDistortion = null;
        this.colorEvolution = null;
        this.colorGreenOffset = null;
        this.colorRedOffset = null;
        this.distortionComplexity = distortionComplexity;
        this.distortionEvolution = distortionEvolution;
        this.distortionRate = distortionRate;
        this.evolutionOptionsCycle = null;
        this.evolutionOptionsCycleEvolution = null;
        this.frameLayout = frameLayout;
        this.geometricDistortion = null;
        this.geometricHorizontalDisplacement = null;
        this.geometricVerticalDisplacement = null;
        this.geometryDistortionX = null;
        this.geometryDistortionY = null;
        this.geometryDistortionZ = null;
        this.horizontalFieldOfView = horizontalFieldOfView;
        this.masterAmplitude = masterAmplitude;
        this.noiseColorNoise = null;
        this.noiseEvolution = null;
        this.noiseQuantity = null;
        this.noiseScale = null;
        this.noiseStrength = null;
        this.poiAspect = poiAspect;
        this.poiScale = poiScale;
        this.randomSeed = null;
        this.scanlines = null;
        this.scanlineSpacing = null;
        this.subSettingsSubInfluence = null;
        this.subSettingsSubScaling = null;
        this.targetFeather = null;
        this.targetPan = null;
        this.targetRadius = null;
        this.targetTilt = null;
        this.transformScaleX = null;
        this.transformScaleY = null;
        this.transformScaleZ = null;
        this.transformTranslateX = null;
        this.transformTranslateY = null;
        this.transformTranslateZ = null;
        this.verticalFieldOfView = verticalFieldOfView;
    }

    /**
     * Creates options for `CreateVRDigitalGlitchOptions` with positional values.
     */
    public CreateVRDigitalGlitchOptions(Long frameLayout, Double horizontalFieldOfView, Double verticalFieldOfView, Double poiScale, Double poiAspect, Double masterAmplitude, Double distortionRate, Double distortionComplexity, Double distortionEvolution, Boolean evolutionOptionsCycleEvolution) {
        this.colorBlueOffset = null;
        this.colorDistortion = null;
        this.colorEvolution = null;
        this.colorGreenOffset = null;
        this.colorRedOffset = null;
        this.distortionComplexity = distortionComplexity;
        this.distortionEvolution = distortionEvolution;
        this.distortionRate = distortionRate;
        this.evolutionOptionsCycle = null;
        this.evolutionOptionsCycleEvolution = evolutionOptionsCycleEvolution;
        this.frameLayout = frameLayout;
        this.geometricDistortion = null;
        this.geometricHorizontalDisplacement = null;
        this.geometricVerticalDisplacement = null;
        this.geometryDistortionX = null;
        this.geometryDistortionY = null;
        this.geometryDistortionZ = null;
        this.horizontalFieldOfView = horizontalFieldOfView;
        this.masterAmplitude = masterAmplitude;
        this.noiseColorNoise = null;
        this.noiseEvolution = null;
        this.noiseQuantity = null;
        this.noiseScale = null;
        this.noiseStrength = null;
        this.poiAspect = poiAspect;
        this.poiScale = poiScale;
        this.randomSeed = null;
        this.scanlines = null;
        this.scanlineSpacing = null;
        this.subSettingsSubInfluence = null;
        this.subSettingsSubScaling = null;
        this.targetFeather = null;
        this.targetPan = null;
        this.targetRadius = null;
        this.targetTilt = null;
        this.transformScaleX = null;
        this.transformScaleY = null;
        this.transformScaleZ = null;
        this.transformTranslateX = null;
        this.transformTranslateY = null;
        this.transformTranslateZ = null;
        this.verticalFieldOfView = verticalFieldOfView;
    }

    /**
     * Creates options for `CreateVRDigitalGlitchOptions` with positional values.
     */
    public CreateVRDigitalGlitchOptions(Long frameLayout, Double horizontalFieldOfView, Double verticalFieldOfView, Double poiScale, Double poiAspect, Double masterAmplitude, Double distortionRate, Double distortionComplexity, Double distortionEvolution, Boolean evolutionOptionsCycleEvolution, Double evolutionOptionsCycle) {
        this.colorBlueOffset = null;
        this.colorDistortion = null;
        this.colorEvolution = null;
        this.colorGreenOffset = null;
        this.colorRedOffset = null;
        this.distortionComplexity = distortionComplexity;
        this.distortionEvolution = distortionEvolution;
        this.distortionRate = distortionRate;
        this.evolutionOptionsCycle = evolutionOptionsCycle;
        this.evolutionOptionsCycleEvolution = evolutionOptionsCycleEvolution;
        this.frameLayout = frameLayout;
        this.geometricDistortion = null;
        this.geometricHorizontalDisplacement = null;
        this.geometricVerticalDisplacement = null;
        this.geometryDistortionX = null;
        this.geometryDistortionY = null;
        this.geometryDistortionZ = null;
        this.horizontalFieldOfView = horizontalFieldOfView;
        this.masterAmplitude = masterAmplitude;
        this.noiseColorNoise = null;
        this.noiseEvolution = null;
        this.noiseQuantity = null;
        this.noiseScale = null;
        this.noiseStrength = null;
        this.poiAspect = poiAspect;
        this.poiScale = poiScale;
        this.randomSeed = null;
        this.scanlines = null;
        this.scanlineSpacing = null;
        this.subSettingsSubInfluence = null;
        this.subSettingsSubScaling = null;
        this.targetFeather = null;
        this.targetPan = null;
        this.targetRadius = null;
        this.targetTilt = null;
        this.transformScaleX = null;
        this.transformScaleY = null;
        this.transformScaleZ = null;
        this.transformTranslateX = null;
        this.transformTranslateY = null;
        this.transformTranslateZ = null;
        this.verticalFieldOfView = verticalFieldOfView;
    }

    /**
     * Creates options for `CreateVRDigitalGlitchOptions` with positional values.
     */
    public CreateVRDigitalGlitchOptions(Long frameLayout, Double horizontalFieldOfView, Double verticalFieldOfView, Double poiScale, Double poiAspect, Double masterAmplitude, Double distortionRate, Double distortionComplexity, Double distortionEvolution, Boolean evolutionOptionsCycleEvolution, Double evolutionOptionsCycle, Double geometricDistortion) {
        this.colorBlueOffset = null;
        this.colorDistortion = null;
        this.colorEvolution = null;
        this.colorGreenOffset = null;
        this.colorRedOffset = null;
        this.distortionComplexity = distortionComplexity;
        this.distortionEvolution = distortionEvolution;
        this.distortionRate = distortionRate;
        this.evolutionOptionsCycle = evolutionOptionsCycle;
        this.evolutionOptionsCycleEvolution = evolutionOptionsCycleEvolution;
        this.frameLayout = frameLayout;
        this.geometricDistortion = geometricDistortion;
        this.geometricHorizontalDisplacement = null;
        this.geometricVerticalDisplacement = null;
        this.geometryDistortionX = null;
        this.geometryDistortionY = null;
        this.geometryDistortionZ = null;
        this.horizontalFieldOfView = horizontalFieldOfView;
        this.masterAmplitude = masterAmplitude;
        this.noiseColorNoise = null;
        this.noiseEvolution = null;
        this.noiseQuantity = null;
        this.noiseScale = null;
        this.noiseStrength = null;
        this.poiAspect = poiAspect;
        this.poiScale = poiScale;
        this.randomSeed = null;
        this.scanlines = null;
        this.scanlineSpacing = null;
        this.subSettingsSubInfluence = null;
        this.subSettingsSubScaling = null;
        this.targetFeather = null;
        this.targetPan = null;
        this.targetRadius = null;
        this.targetTilt = null;
        this.transformScaleX = null;
        this.transformScaleY = null;
        this.transformScaleZ = null;
        this.transformTranslateX = null;
        this.transformTranslateY = null;
        this.transformTranslateZ = null;
        this.verticalFieldOfView = verticalFieldOfView;
    }

    /**
     * Creates options for `CreateVRDigitalGlitchOptions` with positional values.
     */
    public CreateVRDigitalGlitchOptions(Long frameLayout, Double horizontalFieldOfView, Double verticalFieldOfView, Double poiScale, Double poiAspect, Double masterAmplitude, Double distortionRate, Double distortionComplexity, Double distortionEvolution, Boolean evolutionOptionsCycleEvolution, Double evolutionOptionsCycle, Double geometricDistortion, Double geometryDistortionX) {
        this.colorBlueOffset = null;
        this.colorDistortion = null;
        this.colorEvolution = null;
        this.colorGreenOffset = null;
        this.colorRedOffset = null;
        this.distortionComplexity = distortionComplexity;
        this.distortionEvolution = distortionEvolution;
        this.distortionRate = distortionRate;
        this.evolutionOptionsCycle = evolutionOptionsCycle;
        this.evolutionOptionsCycleEvolution = evolutionOptionsCycleEvolution;
        this.frameLayout = frameLayout;
        this.geometricDistortion = geometricDistortion;
        this.geometricHorizontalDisplacement = null;
        this.geometricVerticalDisplacement = null;
        this.geometryDistortionX = geometryDistortionX;
        this.geometryDistortionY = null;
        this.geometryDistortionZ = null;
        this.horizontalFieldOfView = horizontalFieldOfView;
        this.masterAmplitude = masterAmplitude;
        this.noiseColorNoise = null;
        this.noiseEvolution = null;
        this.noiseQuantity = null;
        this.noiseScale = null;
        this.noiseStrength = null;
        this.poiAspect = poiAspect;
        this.poiScale = poiScale;
        this.randomSeed = null;
        this.scanlines = null;
        this.scanlineSpacing = null;
        this.subSettingsSubInfluence = null;
        this.subSettingsSubScaling = null;
        this.targetFeather = null;
        this.targetPan = null;
        this.targetRadius = null;
        this.targetTilt = null;
        this.transformScaleX = null;
        this.transformScaleY = null;
        this.transformScaleZ = null;
        this.transformTranslateX = null;
        this.transformTranslateY = null;
        this.transformTranslateZ = null;
        this.verticalFieldOfView = verticalFieldOfView;
    }

    /**
     * Creates options for `CreateVRDigitalGlitchOptions` with positional values.
     */
    public CreateVRDigitalGlitchOptions(Long frameLayout, Double horizontalFieldOfView, Double verticalFieldOfView, Double poiScale, Double poiAspect, Double masterAmplitude, Double distortionRate, Double distortionComplexity, Double distortionEvolution, Boolean evolutionOptionsCycleEvolution, Double evolutionOptionsCycle, Double geometricDistortion, Double geometryDistortionX, Double geometryDistortionY) {
        this.colorBlueOffset = null;
        this.colorDistortion = null;
        this.colorEvolution = null;
        this.colorGreenOffset = null;
        this.colorRedOffset = null;
        this.distortionComplexity = distortionComplexity;
        this.distortionEvolution = distortionEvolution;
        this.distortionRate = distortionRate;
        this.evolutionOptionsCycle = evolutionOptionsCycle;
        this.evolutionOptionsCycleEvolution = evolutionOptionsCycleEvolution;
        this.frameLayout = frameLayout;
        this.geometricDistortion = geometricDistortion;
        this.geometricHorizontalDisplacement = null;
        this.geometricVerticalDisplacement = null;
        this.geometryDistortionX = geometryDistortionX;
        this.geometryDistortionY = geometryDistortionY;
        this.geometryDistortionZ = null;
        this.horizontalFieldOfView = horizontalFieldOfView;
        this.masterAmplitude = masterAmplitude;
        this.noiseColorNoise = null;
        this.noiseEvolution = null;
        this.noiseQuantity = null;
        this.noiseScale = null;
        this.noiseStrength = null;
        this.poiAspect = poiAspect;
        this.poiScale = poiScale;
        this.randomSeed = null;
        this.scanlines = null;
        this.scanlineSpacing = null;
        this.subSettingsSubInfluence = null;
        this.subSettingsSubScaling = null;
        this.targetFeather = null;
        this.targetPan = null;
        this.targetRadius = null;
        this.targetTilt = null;
        this.transformScaleX = null;
        this.transformScaleY = null;
        this.transformScaleZ = null;
        this.transformTranslateX = null;
        this.transformTranslateY = null;
        this.transformTranslateZ = null;
        this.verticalFieldOfView = verticalFieldOfView;
    }

    /**
     * Creates options for `CreateVRDigitalGlitchOptions` with positional values.
     */
    public CreateVRDigitalGlitchOptions(Long frameLayout, Double horizontalFieldOfView, Double verticalFieldOfView, Double poiScale, Double poiAspect, Double masterAmplitude, Double distortionRate, Double distortionComplexity, Double distortionEvolution, Boolean evolutionOptionsCycleEvolution, Double evolutionOptionsCycle, Double geometricDistortion, Double geometryDistortionX, Double geometryDistortionY, Double geometryDistortionZ) {
        this.colorBlueOffset = null;
        this.colorDistortion = null;
        this.colorEvolution = null;
        this.colorGreenOffset = null;
        this.colorRedOffset = null;
        this.distortionComplexity = distortionComplexity;
        this.distortionEvolution = distortionEvolution;
        this.distortionRate = distortionRate;
        this.evolutionOptionsCycle = evolutionOptionsCycle;
        this.evolutionOptionsCycleEvolution = evolutionOptionsCycleEvolution;
        this.frameLayout = frameLayout;
        this.geometricDistortion = geometricDistortion;
        this.geometricHorizontalDisplacement = null;
        this.geometricVerticalDisplacement = null;
        this.geometryDistortionX = geometryDistortionX;
        this.geometryDistortionY = geometryDistortionY;
        this.geometryDistortionZ = geometryDistortionZ;
        this.horizontalFieldOfView = horizontalFieldOfView;
        this.masterAmplitude = masterAmplitude;
        this.noiseColorNoise = null;
        this.noiseEvolution = null;
        this.noiseQuantity = null;
        this.noiseScale = null;
        this.noiseStrength = null;
        this.poiAspect = poiAspect;
        this.poiScale = poiScale;
        this.randomSeed = null;
        this.scanlines = null;
        this.scanlineSpacing = null;
        this.subSettingsSubInfluence = null;
        this.subSettingsSubScaling = null;
        this.targetFeather = null;
        this.targetPan = null;
        this.targetRadius = null;
        this.targetTilt = null;
        this.transformScaleX = null;
        this.transformScaleY = null;
        this.transformScaleZ = null;
        this.transformTranslateX = null;
        this.transformTranslateY = null;
        this.transformTranslateZ = null;
        this.verticalFieldOfView = verticalFieldOfView;
    }

    /**
     * Creates options for `CreateVRDigitalGlitchOptions` with positional values.
     */
    public CreateVRDigitalGlitchOptions(Long frameLayout, Double horizontalFieldOfView, Double verticalFieldOfView, Double poiScale, Double poiAspect, Double masterAmplitude, Double distortionRate, Double distortionComplexity, Double distortionEvolution, Boolean evolutionOptionsCycleEvolution, Double evolutionOptionsCycle, Double geometricDistortion, Double geometryDistortionX, Double geometryDistortionY, Double geometryDistortionZ, Double geometricHorizontalDisplacement) {
        this.colorBlueOffset = null;
        this.colorDistortion = null;
        this.colorEvolution = null;
        this.colorGreenOffset = null;
        this.colorRedOffset = null;
        this.distortionComplexity = distortionComplexity;
        this.distortionEvolution = distortionEvolution;
        this.distortionRate = distortionRate;
        this.evolutionOptionsCycle = evolutionOptionsCycle;
        this.evolutionOptionsCycleEvolution = evolutionOptionsCycleEvolution;
        this.frameLayout = frameLayout;
        this.geometricDistortion = geometricDistortion;
        this.geometricHorizontalDisplacement = geometricHorizontalDisplacement;
        this.geometricVerticalDisplacement = null;
        this.geometryDistortionX = geometryDistortionX;
        this.geometryDistortionY = geometryDistortionY;
        this.geometryDistortionZ = geometryDistortionZ;
        this.horizontalFieldOfView = horizontalFieldOfView;
        this.masterAmplitude = masterAmplitude;
        this.noiseColorNoise = null;
        this.noiseEvolution = null;
        this.noiseQuantity = null;
        this.noiseScale = null;
        this.noiseStrength = null;
        this.poiAspect = poiAspect;
        this.poiScale = poiScale;
        this.randomSeed = null;
        this.scanlines = null;
        this.scanlineSpacing = null;
        this.subSettingsSubInfluence = null;
        this.subSettingsSubScaling = null;
        this.targetFeather = null;
        this.targetPan = null;
        this.targetRadius = null;
        this.targetTilt = null;
        this.transformScaleX = null;
        this.transformScaleY = null;
        this.transformScaleZ = null;
        this.transformTranslateX = null;
        this.transformTranslateY = null;
        this.transformTranslateZ = null;
        this.verticalFieldOfView = verticalFieldOfView;
    }

    /**
     * Creates options for `CreateVRDigitalGlitchOptions` with positional values.
     */
    public CreateVRDigitalGlitchOptions(Long frameLayout, Double horizontalFieldOfView, Double verticalFieldOfView, Double poiScale, Double poiAspect, Double masterAmplitude, Double distortionRate, Double distortionComplexity, Double distortionEvolution, Boolean evolutionOptionsCycleEvolution, Double evolutionOptionsCycle, Double geometricDistortion, Double geometryDistortionX, Double geometryDistortionY, Double geometryDistortionZ, Double geometricHorizontalDisplacement, Double geometricVerticalDisplacement) {
        this.colorBlueOffset = null;
        this.colorDistortion = null;
        this.colorEvolution = null;
        this.colorGreenOffset = null;
        this.colorRedOffset = null;
        this.distortionComplexity = distortionComplexity;
        this.distortionEvolution = distortionEvolution;
        this.distortionRate = distortionRate;
        this.evolutionOptionsCycle = evolutionOptionsCycle;
        this.evolutionOptionsCycleEvolution = evolutionOptionsCycleEvolution;
        this.frameLayout = frameLayout;
        this.geometricDistortion = geometricDistortion;
        this.geometricHorizontalDisplacement = geometricHorizontalDisplacement;
        this.geometricVerticalDisplacement = geometricVerticalDisplacement;
        this.geometryDistortionX = geometryDistortionX;
        this.geometryDistortionY = geometryDistortionY;
        this.geometryDistortionZ = geometryDistortionZ;
        this.horizontalFieldOfView = horizontalFieldOfView;
        this.masterAmplitude = masterAmplitude;
        this.noiseColorNoise = null;
        this.noiseEvolution = null;
        this.noiseQuantity = null;
        this.noiseScale = null;
        this.noiseStrength = null;
        this.poiAspect = poiAspect;
        this.poiScale = poiScale;
        this.randomSeed = null;
        this.scanlines = null;
        this.scanlineSpacing = null;
        this.subSettingsSubInfluence = null;
        this.subSettingsSubScaling = null;
        this.targetFeather = null;
        this.targetPan = null;
        this.targetRadius = null;
        this.targetTilt = null;
        this.transformScaleX = null;
        this.transformScaleY = null;
        this.transformScaleZ = null;
        this.transformTranslateX = null;
        this.transformTranslateY = null;
        this.transformTranslateZ = null;
        this.verticalFieldOfView = verticalFieldOfView;
    }

    /**
     * Creates options for `CreateVRDigitalGlitchOptions` with positional values.
     */
    public CreateVRDigitalGlitchOptions(Long frameLayout, Double horizontalFieldOfView, Double verticalFieldOfView, Double poiScale, Double poiAspect, Double masterAmplitude, Double distortionRate, Double distortionComplexity, Double distortionEvolution, Boolean evolutionOptionsCycleEvolution, Double evolutionOptionsCycle, Double geometricDistortion, Double geometryDistortionX, Double geometryDistortionY, Double geometryDistortionZ, Double geometricHorizontalDisplacement, Double geometricVerticalDisplacement, Double colorDistortion) {
        this.colorBlueOffset = null;
        this.colorDistortion = colorDistortion;
        this.colorEvolution = null;
        this.colorGreenOffset = null;
        this.colorRedOffset = null;
        this.distortionComplexity = distortionComplexity;
        this.distortionEvolution = distortionEvolution;
        this.distortionRate = distortionRate;
        this.evolutionOptionsCycle = evolutionOptionsCycle;
        this.evolutionOptionsCycleEvolution = evolutionOptionsCycleEvolution;
        this.frameLayout = frameLayout;
        this.geometricDistortion = geometricDistortion;
        this.geometricHorizontalDisplacement = geometricHorizontalDisplacement;
        this.geometricVerticalDisplacement = geometricVerticalDisplacement;
        this.geometryDistortionX = geometryDistortionX;
        this.geometryDistortionY = geometryDistortionY;
        this.geometryDistortionZ = geometryDistortionZ;
        this.horizontalFieldOfView = horizontalFieldOfView;
        this.masterAmplitude = masterAmplitude;
        this.noiseColorNoise = null;
        this.noiseEvolution = null;
        this.noiseQuantity = null;
        this.noiseScale = null;
        this.noiseStrength = null;
        this.poiAspect = poiAspect;
        this.poiScale = poiScale;
        this.randomSeed = null;
        this.scanlines = null;
        this.scanlineSpacing = null;
        this.subSettingsSubInfluence = null;
        this.subSettingsSubScaling = null;
        this.targetFeather = null;
        this.targetPan = null;
        this.targetRadius = null;
        this.targetTilt = null;
        this.transformScaleX = null;
        this.transformScaleY = null;
        this.transformScaleZ = null;
        this.transformTranslateX = null;
        this.transformTranslateY = null;
        this.transformTranslateZ = null;
        this.verticalFieldOfView = verticalFieldOfView;
    }

    /**
     * Creates options for `CreateVRDigitalGlitchOptions` with positional values.
     */
    public CreateVRDigitalGlitchOptions(Long frameLayout, Double horizontalFieldOfView, Double verticalFieldOfView, Double poiScale, Double poiAspect, Double masterAmplitude, Double distortionRate, Double distortionComplexity, Double distortionEvolution, Boolean evolutionOptionsCycleEvolution, Double evolutionOptionsCycle, Double geometricDistortion, Double geometryDistortionX, Double geometryDistortionY, Double geometryDistortionZ, Double geometricHorizontalDisplacement, Double geometricVerticalDisplacement, Double colorDistortion, Double colorEvolution) {
        this.colorBlueOffset = null;
        this.colorDistortion = colorDistortion;
        this.colorEvolution = colorEvolution;
        this.colorGreenOffset = null;
        this.colorRedOffset = null;
        this.distortionComplexity = distortionComplexity;
        this.distortionEvolution = distortionEvolution;
        this.distortionRate = distortionRate;
        this.evolutionOptionsCycle = evolutionOptionsCycle;
        this.evolutionOptionsCycleEvolution = evolutionOptionsCycleEvolution;
        this.frameLayout = frameLayout;
        this.geometricDistortion = geometricDistortion;
        this.geometricHorizontalDisplacement = geometricHorizontalDisplacement;
        this.geometricVerticalDisplacement = geometricVerticalDisplacement;
        this.geometryDistortionX = geometryDistortionX;
        this.geometryDistortionY = geometryDistortionY;
        this.geometryDistortionZ = geometryDistortionZ;
        this.horizontalFieldOfView = horizontalFieldOfView;
        this.masterAmplitude = masterAmplitude;
        this.noiseColorNoise = null;
        this.noiseEvolution = null;
        this.noiseQuantity = null;
        this.noiseScale = null;
        this.noiseStrength = null;
        this.poiAspect = poiAspect;
        this.poiScale = poiScale;
        this.randomSeed = null;
        this.scanlines = null;
        this.scanlineSpacing = null;
        this.subSettingsSubInfluence = null;
        this.subSettingsSubScaling = null;
        this.targetFeather = null;
        this.targetPan = null;
        this.targetRadius = null;
        this.targetTilt = null;
        this.transformScaleX = null;
        this.transformScaleY = null;
        this.transformScaleZ = null;
        this.transformTranslateX = null;
        this.transformTranslateY = null;
        this.transformTranslateZ = null;
        this.verticalFieldOfView = verticalFieldOfView;
    }

    /**
     * Creates options for `CreateVRDigitalGlitchOptions` with positional values.
     */
    public CreateVRDigitalGlitchOptions(Long frameLayout, Double horizontalFieldOfView, Double verticalFieldOfView, Double poiScale, Double poiAspect, Double masterAmplitude, Double distortionRate, Double distortionComplexity, Double distortionEvolution, Boolean evolutionOptionsCycleEvolution, Double evolutionOptionsCycle, Double geometricDistortion, Double geometryDistortionX, Double geometryDistortionY, Double geometryDistortionZ, Double geometricHorizontalDisplacement, Double geometricVerticalDisplacement, Double colorDistortion, Double colorEvolution, Double colorRedOffset) {
        this.colorBlueOffset = null;
        this.colorDistortion = colorDistortion;
        this.colorEvolution = colorEvolution;
        this.colorGreenOffset = null;
        this.colorRedOffset = colorRedOffset;
        this.distortionComplexity = distortionComplexity;
        this.distortionEvolution = distortionEvolution;
        this.distortionRate = distortionRate;
        this.evolutionOptionsCycle = evolutionOptionsCycle;
        this.evolutionOptionsCycleEvolution = evolutionOptionsCycleEvolution;
        this.frameLayout = frameLayout;
        this.geometricDistortion = geometricDistortion;
        this.geometricHorizontalDisplacement = geometricHorizontalDisplacement;
        this.geometricVerticalDisplacement = geometricVerticalDisplacement;
        this.geometryDistortionX = geometryDistortionX;
        this.geometryDistortionY = geometryDistortionY;
        this.geometryDistortionZ = geometryDistortionZ;
        this.horizontalFieldOfView = horizontalFieldOfView;
        this.masterAmplitude = masterAmplitude;
        this.noiseColorNoise = null;
        this.noiseEvolution = null;
        this.noiseQuantity = null;
        this.noiseScale = null;
        this.noiseStrength = null;
        this.poiAspect = poiAspect;
        this.poiScale = poiScale;
        this.randomSeed = null;
        this.scanlines = null;
        this.scanlineSpacing = null;
        this.subSettingsSubInfluence = null;
        this.subSettingsSubScaling = null;
        this.targetFeather = null;
        this.targetPan = null;
        this.targetRadius = null;
        this.targetTilt = null;
        this.transformScaleX = null;
        this.transformScaleY = null;
        this.transformScaleZ = null;
        this.transformTranslateX = null;
        this.transformTranslateY = null;
        this.transformTranslateZ = null;
        this.verticalFieldOfView = verticalFieldOfView;
    }

    /**
     * Creates options for `CreateVRDigitalGlitchOptions` with positional values.
     */
    public CreateVRDigitalGlitchOptions(Long frameLayout, Double horizontalFieldOfView, Double verticalFieldOfView, Double poiScale, Double poiAspect, Double masterAmplitude, Double distortionRate, Double distortionComplexity, Double distortionEvolution, Boolean evolutionOptionsCycleEvolution, Double evolutionOptionsCycle, Double geometricDistortion, Double geometryDistortionX, Double geometryDistortionY, Double geometryDistortionZ, Double geometricHorizontalDisplacement, Double geometricVerticalDisplacement, Double colorDistortion, Double colorEvolution, Double colorRedOffset, Double colorGreenOffset) {
        this.colorBlueOffset = null;
        this.colorDistortion = colorDistortion;
        this.colorEvolution = colorEvolution;
        this.colorGreenOffset = colorGreenOffset;
        this.colorRedOffset = colorRedOffset;
        this.distortionComplexity = distortionComplexity;
        this.distortionEvolution = distortionEvolution;
        this.distortionRate = distortionRate;
        this.evolutionOptionsCycle = evolutionOptionsCycle;
        this.evolutionOptionsCycleEvolution = evolutionOptionsCycleEvolution;
        this.frameLayout = frameLayout;
        this.geometricDistortion = geometricDistortion;
        this.geometricHorizontalDisplacement = geometricHorizontalDisplacement;
        this.geometricVerticalDisplacement = geometricVerticalDisplacement;
        this.geometryDistortionX = geometryDistortionX;
        this.geometryDistortionY = geometryDistortionY;
        this.geometryDistortionZ = geometryDistortionZ;
        this.horizontalFieldOfView = horizontalFieldOfView;
        this.masterAmplitude = masterAmplitude;
        this.noiseColorNoise = null;
        this.noiseEvolution = null;
        this.noiseQuantity = null;
        this.noiseScale = null;
        this.noiseStrength = null;
        this.poiAspect = poiAspect;
        this.poiScale = poiScale;
        this.randomSeed = null;
        this.scanlines = null;
        this.scanlineSpacing = null;
        this.subSettingsSubInfluence = null;
        this.subSettingsSubScaling = null;
        this.targetFeather = null;
        this.targetPan = null;
        this.targetRadius = null;
        this.targetTilt = null;
        this.transformScaleX = null;
        this.transformScaleY = null;
        this.transformScaleZ = null;
        this.transformTranslateX = null;
        this.transformTranslateY = null;
        this.transformTranslateZ = null;
        this.verticalFieldOfView = verticalFieldOfView;
    }

    /**
     * Creates options for `CreateVRDigitalGlitchOptions` with positional values.
     */
    public CreateVRDigitalGlitchOptions(Long frameLayout, Double horizontalFieldOfView, Double verticalFieldOfView, Double poiScale, Double poiAspect, Double masterAmplitude, Double distortionRate, Double distortionComplexity, Double distortionEvolution, Boolean evolutionOptionsCycleEvolution, Double evolutionOptionsCycle, Double geometricDistortion, Double geometryDistortionX, Double geometryDistortionY, Double geometryDistortionZ, Double geometricHorizontalDisplacement, Double geometricVerticalDisplacement, Double colorDistortion, Double colorEvolution, Double colorRedOffset, Double colorGreenOffset, Double colorBlueOffset) {
        this.colorBlueOffset = colorBlueOffset;
        this.colorDistortion = colorDistortion;
        this.colorEvolution = colorEvolution;
        this.colorGreenOffset = colorGreenOffset;
        this.colorRedOffset = colorRedOffset;
        this.distortionComplexity = distortionComplexity;
        this.distortionEvolution = distortionEvolution;
        this.distortionRate = distortionRate;
        this.evolutionOptionsCycle = evolutionOptionsCycle;
        this.evolutionOptionsCycleEvolution = evolutionOptionsCycleEvolution;
        this.frameLayout = frameLayout;
        this.geometricDistortion = geometricDistortion;
        this.geometricHorizontalDisplacement = geometricHorizontalDisplacement;
        this.geometricVerticalDisplacement = geometricVerticalDisplacement;
        this.geometryDistortionX = geometryDistortionX;
        this.geometryDistortionY = geometryDistortionY;
        this.geometryDistortionZ = geometryDistortionZ;
        this.horizontalFieldOfView = horizontalFieldOfView;
        this.masterAmplitude = masterAmplitude;
        this.noiseColorNoise = null;
        this.noiseEvolution = null;
        this.noiseQuantity = null;
        this.noiseScale = null;
        this.noiseStrength = null;
        this.poiAspect = poiAspect;
        this.poiScale = poiScale;
        this.randomSeed = null;
        this.scanlines = null;
        this.scanlineSpacing = null;
        this.subSettingsSubInfluence = null;
        this.subSettingsSubScaling = null;
        this.targetFeather = null;
        this.targetPan = null;
        this.targetRadius = null;
        this.targetTilt = null;
        this.transformScaleX = null;
        this.transformScaleY = null;
        this.transformScaleZ = null;
        this.transformTranslateX = null;
        this.transformTranslateY = null;
        this.transformTranslateZ = null;
        this.verticalFieldOfView = verticalFieldOfView;
    }

    /**
     * Creates options for `CreateVRDigitalGlitchOptions` with positional values.
     */
    public CreateVRDigitalGlitchOptions(Long frameLayout, Double horizontalFieldOfView, Double verticalFieldOfView, Double poiScale, Double poiAspect, Double masterAmplitude, Double distortionRate, Double distortionComplexity, Double distortionEvolution, Boolean evolutionOptionsCycleEvolution, Double evolutionOptionsCycle, Double geometricDistortion, Double geometryDistortionX, Double geometryDistortionY, Double geometryDistortionZ, Double geometricHorizontalDisplacement, Double geometricVerticalDisplacement, Double colorDistortion, Double colorEvolution, Double colorRedOffset, Double colorGreenOffset, Double colorBlueOffset, Double scanlines) {
        this.colorBlueOffset = colorBlueOffset;
        this.colorDistortion = colorDistortion;
        this.colorEvolution = colorEvolution;
        this.colorGreenOffset = colorGreenOffset;
        this.colorRedOffset = colorRedOffset;
        this.distortionComplexity = distortionComplexity;
        this.distortionEvolution = distortionEvolution;
        this.distortionRate = distortionRate;
        this.evolutionOptionsCycle = evolutionOptionsCycle;
        this.evolutionOptionsCycleEvolution = evolutionOptionsCycleEvolution;
        this.frameLayout = frameLayout;
        this.geometricDistortion = geometricDistortion;
        this.geometricHorizontalDisplacement = geometricHorizontalDisplacement;
        this.geometricVerticalDisplacement = geometricVerticalDisplacement;
        this.geometryDistortionX = geometryDistortionX;
        this.geometryDistortionY = geometryDistortionY;
        this.geometryDistortionZ = geometryDistortionZ;
        this.horizontalFieldOfView = horizontalFieldOfView;
        this.masterAmplitude = masterAmplitude;
        this.noiseColorNoise = null;
        this.noiseEvolution = null;
        this.noiseQuantity = null;
        this.noiseScale = null;
        this.noiseStrength = null;
        this.poiAspect = poiAspect;
        this.poiScale = poiScale;
        this.randomSeed = null;
        this.scanlines = scanlines;
        this.scanlineSpacing = null;
        this.subSettingsSubInfluence = null;
        this.subSettingsSubScaling = null;
        this.targetFeather = null;
        this.targetPan = null;
        this.targetRadius = null;
        this.targetTilt = null;
        this.transformScaleX = null;
        this.transformScaleY = null;
        this.transformScaleZ = null;
        this.transformTranslateX = null;
        this.transformTranslateY = null;
        this.transformTranslateZ = null;
        this.verticalFieldOfView = verticalFieldOfView;
    }

    /**
     * Creates options for `CreateVRDigitalGlitchOptions` with positional values.
     */
    public CreateVRDigitalGlitchOptions(Long frameLayout, Double horizontalFieldOfView, Double verticalFieldOfView, Double poiScale, Double poiAspect, Double masterAmplitude, Double distortionRate, Double distortionComplexity, Double distortionEvolution, Boolean evolutionOptionsCycleEvolution, Double evolutionOptionsCycle, Double geometricDistortion, Double geometryDistortionX, Double geometryDistortionY, Double geometryDistortionZ, Double geometricHorizontalDisplacement, Double geometricVerticalDisplacement, Double colorDistortion, Double colorEvolution, Double colorRedOffset, Double colorGreenOffset, Double colorBlueOffset, Double scanlines, Double scanlineSpacing) {
        this.colorBlueOffset = colorBlueOffset;
        this.colorDistortion = colorDistortion;
        this.colorEvolution = colorEvolution;
        this.colorGreenOffset = colorGreenOffset;
        this.colorRedOffset = colorRedOffset;
        this.distortionComplexity = distortionComplexity;
        this.distortionEvolution = distortionEvolution;
        this.distortionRate = distortionRate;
        this.evolutionOptionsCycle = evolutionOptionsCycle;
        this.evolutionOptionsCycleEvolution = evolutionOptionsCycleEvolution;
        this.frameLayout = frameLayout;
        this.geometricDistortion = geometricDistortion;
        this.geometricHorizontalDisplacement = geometricHorizontalDisplacement;
        this.geometricVerticalDisplacement = geometricVerticalDisplacement;
        this.geometryDistortionX = geometryDistortionX;
        this.geometryDistortionY = geometryDistortionY;
        this.geometryDistortionZ = geometryDistortionZ;
        this.horizontalFieldOfView = horizontalFieldOfView;
        this.masterAmplitude = masterAmplitude;
        this.noiseColorNoise = null;
        this.noiseEvolution = null;
        this.noiseQuantity = null;
        this.noiseScale = null;
        this.noiseStrength = null;
        this.poiAspect = poiAspect;
        this.poiScale = poiScale;
        this.randomSeed = null;
        this.scanlines = scanlines;
        this.scanlineSpacing = scanlineSpacing;
        this.subSettingsSubInfluence = null;
        this.subSettingsSubScaling = null;
        this.targetFeather = null;
        this.targetPan = null;
        this.targetRadius = null;
        this.targetTilt = null;
        this.transformScaleX = null;
        this.transformScaleY = null;
        this.transformScaleZ = null;
        this.transformTranslateX = null;
        this.transformTranslateY = null;
        this.transformTranslateZ = null;
        this.verticalFieldOfView = verticalFieldOfView;
    }

    /**
     * Creates options for `CreateVRDigitalGlitchOptions` with positional values.
     */
    public CreateVRDigitalGlitchOptions(Long frameLayout, Double horizontalFieldOfView, Double verticalFieldOfView, Double poiScale, Double poiAspect, Double masterAmplitude, Double distortionRate, Double distortionComplexity, Double distortionEvolution, Boolean evolutionOptionsCycleEvolution, Double evolutionOptionsCycle, Double geometricDistortion, Double geometryDistortionX, Double geometryDistortionY, Double geometryDistortionZ, Double geometricHorizontalDisplacement, Double geometricVerticalDisplacement, Double colorDistortion, Double colorEvolution, Double colorRedOffset, Double colorGreenOffset, Double colorBlueOffset, Double scanlines, Double scanlineSpacing, Double targetTilt) {
        this.colorBlueOffset = colorBlueOffset;
        this.colorDistortion = colorDistortion;
        this.colorEvolution = colorEvolution;
        this.colorGreenOffset = colorGreenOffset;
        this.colorRedOffset = colorRedOffset;
        this.distortionComplexity = distortionComplexity;
        this.distortionEvolution = distortionEvolution;
        this.distortionRate = distortionRate;
        this.evolutionOptionsCycle = evolutionOptionsCycle;
        this.evolutionOptionsCycleEvolution = evolutionOptionsCycleEvolution;
        this.frameLayout = frameLayout;
        this.geometricDistortion = geometricDistortion;
        this.geometricHorizontalDisplacement = geometricHorizontalDisplacement;
        this.geometricVerticalDisplacement = geometricVerticalDisplacement;
        this.geometryDistortionX = geometryDistortionX;
        this.geometryDistortionY = geometryDistortionY;
        this.geometryDistortionZ = geometryDistortionZ;
        this.horizontalFieldOfView = horizontalFieldOfView;
        this.masterAmplitude = masterAmplitude;
        this.noiseColorNoise = null;
        this.noiseEvolution = null;
        this.noiseQuantity = null;
        this.noiseScale = null;
        this.noiseStrength = null;
        this.poiAspect = poiAspect;
        this.poiScale = poiScale;
        this.randomSeed = null;
        this.scanlines = scanlines;
        this.scanlineSpacing = scanlineSpacing;
        this.subSettingsSubInfluence = null;
        this.subSettingsSubScaling = null;
        this.targetFeather = null;
        this.targetPan = null;
        this.targetRadius = null;
        this.targetTilt = targetTilt;
        this.transformScaleX = null;
        this.transformScaleY = null;
        this.transformScaleZ = null;
        this.transformTranslateX = null;
        this.transformTranslateY = null;
        this.transformTranslateZ = null;
        this.verticalFieldOfView = verticalFieldOfView;
    }

    /**
     * Creates options for `CreateVRDigitalGlitchOptions` with positional values.
     */
    public CreateVRDigitalGlitchOptions(Long frameLayout, Double horizontalFieldOfView, Double verticalFieldOfView, Double poiScale, Double poiAspect, Double masterAmplitude, Double distortionRate, Double distortionComplexity, Double distortionEvolution, Boolean evolutionOptionsCycleEvolution, Double evolutionOptionsCycle, Double geometricDistortion, Double geometryDistortionX, Double geometryDistortionY, Double geometryDistortionZ, Double geometricHorizontalDisplacement, Double geometricVerticalDisplacement, Double colorDistortion, Double colorEvolution, Double colorRedOffset, Double colorGreenOffset, Double colorBlueOffset, Double scanlines, Double scanlineSpacing, Double targetTilt, Double targetPan) {
        this.colorBlueOffset = colorBlueOffset;
        this.colorDistortion = colorDistortion;
        this.colorEvolution = colorEvolution;
        this.colorGreenOffset = colorGreenOffset;
        this.colorRedOffset = colorRedOffset;
        this.distortionComplexity = distortionComplexity;
        this.distortionEvolution = distortionEvolution;
        this.distortionRate = distortionRate;
        this.evolutionOptionsCycle = evolutionOptionsCycle;
        this.evolutionOptionsCycleEvolution = evolutionOptionsCycleEvolution;
        this.frameLayout = frameLayout;
        this.geometricDistortion = geometricDistortion;
        this.geometricHorizontalDisplacement = geometricHorizontalDisplacement;
        this.geometricVerticalDisplacement = geometricVerticalDisplacement;
        this.geometryDistortionX = geometryDistortionX;
        this.geometryDistortionY = geometryDistortionY;
        this.geometryDistortionZ = geometryDistortionZ;
        this.horizontalFieldOfView = horizontalFieldOfView;
        this.masterAmplitude = masterAmplitude;
        this.noiseColorNoise = null;
        this.noiseEvolution = null;
        this.noiseQuantity = null;
        this.noiseScale = null;
        this.noiseStrength = null;
        this.poiAspect = poiAspect;
        this.poiScale = poiScale;
        this.randomSeed = null;
        this.scanlines = scanlines;
        this.scanlineSpacing = scanlineSpacing;
        this.subSettingsSubInfluence = null;
        this.subSettingsSubScaling = null;
        this.targetFeather = null;
        this.targetPan = targetPan;
        this.targetRadius = null;
        this.targetTilt = targetTilt;
        this.transformScaleX = null;
        this.transformScaleY = null;
        this.transformScaleZ = null;
        this.transformTranslateX = null;
        this.transformTranslateY = null;
        this.transformTranslateZ = null;
        this.verticalFieldOfView = verticalFieldOfView;
    }

    /**
     * Creates options for `CreateVRDigitalGlitchOptions` with positional values.
     */
    public CreateVRDigitalGlitchOptions(Long frameLayout, Double horizontalFieldOfView, Double verticalFieldOfView, Double poiScale, Double poiAspect, Double masterAmplitude, Double distortionRate, Double distortionComplexity, Double distortionEvolution, Boolean evolutionOptionsCycleEvolution, Double evolutionOptionsCycle, Double geometricDistortion, Double geometryDistortionX, Double geometryDistortionY, Double geometryDistortionZ, Double geometricHorizontalDisplacement, Double geometricVerticalDisplacement, Double colorDistortion, Double colorEvolution, Double colorRedOffset, Double colorGreenOffset, Double colorBlueOffset, Double scanlines, Double scanlineSpacing, Double targetTilt, Double targetPan, Double targetRadius) {
        this.colorBlueOffset = colorBlueOffset;
        this.colorDistortion = colorDistortion;
        this.colorEvolution = colorEvolution;
        this.colorGreenOffset = colorGreenOffset;
        this.colorRedOffset = colorRedOffset;
        this.distortionComplexity = distortionComplexity;
        this.distortionEvolution = distortionEvolution;
        this.distortionRate = distortionRate;
        this.evolutionOptionsCycle = evolutionOptionsCycle;
        this.evolutionOptionsCycleEvolution = evolutionOptionsCycleEvolution;
        this.frameLayout = frameLayout;
        this.geometricDistortion = geometricDistortion;
        this.geometricHorizontalDisplacement = geometricHorizontalDisplacement;
        this.geometricVerticalDisplacement = geometricVerticalDisplacement;
        this.geometryDistortionX = geometryDistortionX;
        this.geometryDistortionY = geometryDistortionY;
        this.geometryDistortionZ = geometryDistortionZ;
        this.horizontalFieldOfView = horizontalFieldOfView;
        this.masterAmplitude = masterAmplitude;
        this.noiseColorNoise = null;
        this.noiseEvolution = null;
        this.noiseQuantity = null;
        this.noiseScale = null;
        this.noiseStrength = null;
        this.poiAspect = poiAspect;
        this.poiScale = poiScale;
        this.randomSeed = null;
        this.scanlines = scanlines;
        this.scanlineSpacing = scanlineSpacing;
        this.subSettingsSubInfluence = null;
        this.subSettingsSubScaling = null;
        this.targetFeather = null;
        this.targetPan = targetPan;
        this.targetRadius = targetRadius;
        this.targetTilt = targetTilt;
        this.transformScaleX = null;
        this.transformScaleY = null;
        this.transformScaleZ = null;
        this.transformTranslateX = null;
        this.transformTranslateY = null;
        this.transformTranslateZ = null;
        this.verticalFieldOfView = verticalFieldOfView;
    }

    /**
     * Creates options for `CreateVRDigitalGlitchOptions` with positional values.
     */
    public CreateVRDigitalGlitchOptions(Long frameLayout, Double horizontalFieldOfView, Double verticalFieldOfView, Double poiScale, Double poiAspect, Double masterAmplitude, Double distortionRate, Double distortionComplexity, Double distortionEvolution, Boolean evolutionOptionsCycleEvolution, Double evolutionOptionsCycle, Double geometricDistortion, Double geometryDistortionX, Double geometryDistortionY, Double geometryDistortionZ, Double geometricHorizontalDisplacement, Double geometricVerticalDisplacement, Double colorDistortion, Double colorEvolution, Double colorRedOffset, Double colorGreenOffset, Double colorBlueOffset, Double scanlines, Double scanlineSpacing, Double targetTilt, Double targetPan, Double targetRadius, Double targetFeather) {
        this.colorBlueOffset = colorBlueOffset;
        this.colorDistortion = colorDistortion;
        this.colorEvolution = colorEvolution;
        this.colorGreenOffset = colorGreenOffset;
        this.colorRedOffset = colorRedOffset;
        this.distortionComplexity = distortionComplexity;
        this.distortionEvolution = distortionEvolution;
        this.distortionRate = distortionRate;
        this.evolutionOptionsCycle = evolutionOptionsCycle;
        this.evolutionOptionsCycleEvolution = evolutionOptionsCycleEvolution;
        this.frameLayout = frameLayout;
        this.geometricDistortion = geometricDistortion;
        this.geometricHorizontalDisplacement = geometricHorizontalDisplacement;
        this.geometricVerticalDisplacement = geometricVerticalDisplacement;
        this.geometryDistortionX = geometryDistortionX;
        this.geometryDistortionY = geometryDistortionY;
        this.geometryDistortionZ = geometryDistortionZ;
        this.horizontalFieldOfView = horizontalFieldOfView;
        this.masterAmplitude = masterAmplitude;
        this.noiseColorNoise = null;
        this.noiseEvolution = null;
        this.noiseQuantity = null;
        this.noiseScale = null;
        this.noiseStrength = null;
        this.poiAspect = poiAspect;
        this.poiScale = poiScale;
        this.randomSeed = null;
        this.scanlines = scanlines;
        this.scanlineSpacing = scanlineSpacing;
        this.subSettingsSubInfluence = null;
        this.subSettingsSubScaling = null;
        this.targetFeather = targetFeather;
        this.targetPan = targetPan;
        this.targetRadius = targetRadius;
        this.targetTilt = targetTilt;
        this.transformScaleX = null;
        this.transformScaleY = null;
        this.transformScaleZ = null;
        this.transformTranslateX = null;
        this.transformTranslateY = null;
        this.transformTranslateZ = null;
        this.verticalFieldOfView = verticalFieldOfView;
    }

    /**
     * Creates options for `CreateVRDigitalGlitchOptions` with positional values.
     */
    public CreateVRDigitalGlitchOptions(Long frameLayout, Double horizontalFieldOfView, Double verticalFieldOfView, Double poiScale, Double poiAspect, Double masterAmplitude, Double distortionRate, Double distortionComplexity, Double distortionEvolution, Boolean evolutionOptionsCycleEvolution, Double evolutionOptionsCycle, Double geometricDistortion, Double geometryDistortionX, Double geometryDistortionY, Double geometryDistortionZ, Double geometricHorizontalDisplacement, Double geometricVerticalDisplacement, Double colorDistortion, Double colorEvolution, Double colorRedOffset, Double colorGreenOffset, Double colorBlueOffset, Double scanlines, Double scanlineSpacing, Double targetTilt, Double targetPan, Double targetRadius, Double targetFeather, Double transformScaleX) {
        this.colorBlueOffset = colorBlueOffset;
        this.colorDistortion = colorDistortion;
        this.colorEvolution = colorEvolution;
        this.colorGreenOffset = colorGreenOffset;
        this.colorRedOffset = colorRedOffset;
        this.distortionComplexity = distortionComplexity;
        this.distortionEvolution = distortionEvolution;
        this.distortionRate = distortionRate;
        this.evolutionOptionsCycle = evolutionOptionsCycle;
        this.evolutionOptionsCycleEvolution = evolutionOptionsCycleEvolution;
        this.frameLayout = frameLayout;
        this.geometricDistortion = geometricDistortion;
        this.geometricHorizontalDisplacement = geometricHorizontalDisplacement;
        this.geometricVerticalDisplacement = geometricVerticalDisplacement;
        this.geometryDistortionX = geometryDistortionX;
        this.geometryDistortionY = geometryDistortionY;
        this.geometryDistortionZ = geometryDistortionZ;
        this.horizontalFieldOfView = horizontalFieldOfView;
        this.masterAmplitude = masterAmplitude;
        this.noiseColorNoise = null;
        this.noiseEvolution = null;
        this.noiseQuantity = null;
        this.noiseScale = null;
        this.noiseStrength = null;
        this.poiAspect = poiAspect;
        this.poiScale = poiScale;
        this.randomSeed = null;
        this.scanlines = scanlines;
        this.scanlineSpacing = scanlineSpacing;
        this.subSettingsSubInfluence = null;
        this.subSettingsSubScaling = null;
        this.targetFeather = targetFeather;
        this.targetPan = targetPan;
        this.targetRadius = targetRadius;
        this.targetTilt = targetTilt;
        this.transformScaleX = transformScaleX;
        this.transformScaleY = null;
        this.transformScaleZ = null;
        this.transformTranslateX = null;
        this.transformTranslateY = null;
        this.transformTranslateZ = null;
        this.verticalFieldOfView = verticalFieldOfView;
    }

    /**
     * Creates options for `CreateVRDigitalGlitchOptions` with positional values.
     */
    public CreateVRDigitalGlitchOptions(Long frameLayout, Double horizontalFieldOfView, Double verticalFieldOfView, Double poiScale, Double poiAspect, Double masterAmplitude, Double distortionRate, Double distortionComplexity, Double distortionEvolution, Boolean evolutionOptionsCycleEvolution, Double evolutionOptionsCycle, Double geometricDistortion, Double geometryDistortionX, Double geometryDistortionY, Double geometryDistortionZ, Double geometricHorizontalDisplacement, Double geometricVerticalDisplacement, Double colorDistortion, Double colorEvolution, Double colorRedOffset, Double colorGreenOffset, Double colorBlueOffset, Double scanlines, Double scanlineSpacing, Double targetTilt, Double targetPan, Double targetRadius, Double targetFeather, Double transformScaleX, Double transformScaleY) {
        this.colorBlueOffset = colorBlueOffset;
        this.colorDistortion = colorDistortion;
        this.colorEvolution = colorEvolution;
        this.colorGreenOffset = colorGreenOffset;
        this.colorRedOffset = colorRedOffset;
        this.distortionComplexity = distortionComplexity;
        this.distortionEvolution = distortionEvolution;
        this.distortionRate = distortionRate;
        this.evolutionOptionsCycle = evolutionOptionsCycle;
        this.evolutionOptionsCycleEvolution = evolutionOptionsCycleEvolution;
        this.frameLayout = frameLayout;
        this.geometricDistortion = geometricDistortion;
        this.geometricHorizontalDisplacement = geometricHorizontalDisplacement;
        this.geometricVerticalDisplacement = geometricVerticalDisplacement;
        this.geometryDistortionX = geometryDistortionX;
        this.geometryDistortionY = geometryDistortionY;
        this.geometryDistortionZ = geometryDistortionZ;
        this.horizontalFieldOfView = horizontalFieldOfView;
        this.masterAmplitude = masterAmplitude;
        this.noiseColorNoise = null;
        this.noiseEvolution = null;
        this.noiseQuantity = null;
        this.noiseScale = null;
        this.noiseStrength = null;
        this.poiAspect = poiAspect;
        this.poiScale = poiScale;
        this.randomSeed = null;
        this.scanlines = scanlines;
        this.scanlineSpacing = scanlineSpacing;
        this.subSettingsSubInfluence = null;
        this.subSettingsSubScaling = null;
        this.targetFeather = targetFeather;
        this.targetPan = targetPan;
        this.targetRadius = targetRadius;
        this.targetTilt = targetTilt;
        this.transformScaleX = transformScaleX;
        this.transformScaleY = transformScaleY;
        this.transformScaleZ = null;
        this.transformTranslateX = null;
        this.transformTranslateY = null;
        this.transformTranslateZ = null;
        this.verticalFieldOfView = verticalFieldOfView;
    }

    /**
     * Creates options for `CreateVRDigitalGlitchOptions` with positional values.
     */
    public CreateVRDigitalGlitchOptions(Long frameLayout, Double horizontalFieldOfView, Double verticalFieldOfView, Double poiScale, Double poiAspect, Double masterAmplitude, Double distortionRate, Double distortionComplexity, Double distortionEvolution, Boolean evolutionOptionsCycleEvolution, Double evolutionOptionsCycle, Double geometricDistortion, Double geometryDistortionX, Double geometryDistortionY, Double geometryDistortionZ, Double geometricHorizontalDisplacement, Double geometricVerticalDisplacement, Double colorDistortion, Double colorEvolution, Double colorRedOffset, Double colorGreenOffset, Double colorBlueOffset, Double scanlines, Double scanlineSpacing, Double targetTilt, Double targetPan, Double targetRadius, Double targetFeather, Double transformScaleX, Double transformScaleY, Double transformScaleZ) {
        this.colorBlueOffset = colorBlueOffset;
        this.colorDistortion = colorDistortion;
        this.colorEvolution = colorEvolution;
        this.colorGreenOffset = colorGreenOffset;
        this.colorRedOffset = colorRedOffset;
        this.distortionComplexity = distortionComplexity;
        this.distortionEvolution = distortionEvolution;
        this.distortionRate = distortionRate;
        this.evolutionOptionsCycle = evolutionOptionsCycle;
        this.evolutionOptionsCycleEvolution = evolutionOptionsCycleEvolution;
        this.frameLayout = frameLayout;
        this.geometricDistortion = geometricDistortion;
        this.geometricHorizontalDisplacement = geometricHorizontalDisplacement;
        this.geometricVerticalDisplacement = geometricVerticalDisplacement;
        this.geometryDistortionX = geometryDistortionX;
        this.geometryDistortionY = geometryDistortionY;
        this.geometryDistortionZ = geometryDistortionZ;
        this.horizontalFieldOfView = horizontalFieldOfView;
        this.masterAmplitude = masterAmplitude;
        this.noiseColorNoise = null;
        this.noiseEvolution = null;
        this.noiseQuantity = null;
        this.noiseScale = null;
        this.noiseStrength = null;
        this.poiAspect = poiAspect;
        this.poiScale = poiScale;
        this.randomSeed = null;
        this.scanlines = scanlines;
        this.scanlineSpacing = scanlineSpacing;
        this.subSettingsSubInfluence = null;
        this.subSettingsSubScaling = null;
        this.targetFeather = targetFeather;
        this.targetPan = targetPan;
        this.targetRadius = targetRadius;
        this.targetTilt = targetTilt;
        this.transformScaleX = transformScaleX;
        this.transformScaleY = transformScaleY;
        this.transformScaleZ = transformScaleZ;
        this.transformTranslateX = null;
        this.transformTranslateY = null;
        this.transformTranslateZ = null;
        this.verticalFieldOfView = verticalFieldOfView;
    }

    /**
     * Creates options for `CreateVRDigitalGlitchOptions` with positional values.
     */
    public CreateVRDigitalGlitchOptions(Long frameLayout, Double horizontalFieldOfView, Double verticalFieldOfView, Double poiScale, Double poiAspect, Double masterAmplitude, Double distortionRate, Double distortionComplexity, Double distortionEvolution, Boolean evolutionOptionsCycleEvolution, Double evolutionOptionsCycle, Double geometricDistortion, Double geometryDistortionX, Double geometryDistortionY, Double geometryDistortionZ, Double geometricHorizontalDisplacement, Double geometricVerticalDisplacement, Double colorDistortion, Double colorEvolution, Double colorRedOffset, Double colorGreenOffset, Double colorBlueOffset, Double scanlines, Double scanlineSpacing, Double targetTilt, Double targetPan, Double targetRadius, Double targetFeather, Double transformScaleX, Double transformScaleY, Double transformScaleZ, Double transformTranslateX) {
        this.colorBlueOffset = colorBlueOffset;
        this.colorDistortion = colorDistortion;
        this.colorEvolution = colorEvolution;
        this.colorGreenOffset = colorGreenOffset;
        this.colorRedOffset = colorRedOffset;
        this.distortionComplexity = distortionComplexity;
        this.distortionEvolution = distortionEvolution;
        this.distortionRate = distortionRate;
        this.evolutionOptionsCycle = evolutionOptionsCycle;
        this.evolutionOptionsCycleEvolution = evolutionOptionsCycleEvolution;
        this.frameLayout = frameLayout;
        this.geometricDistortion = geometricDistortion;
        this.geometricHorizontalDisplacement = geometricHorizontalDisplacement;
        this.geometricVerticalDisplacement = geometricVerticalDisplacement;
        this.geometryDistortionX = geometryDistortionX;
        this.geometryDistortionY = geometryDistortionY;
        this.geometryDistortionZ = geometryDistortionZ;
        this.horizontalFieldOfView = horizontalFieldOfView;
        this.masterAmplitude = masterAmplitude;
        this.noiseColorNoise = null;
        this.noiseEvolution = null;
        this.noiseQuantity = null;
        this.noiseScale = null;
        this.noiseStrength = null;
        this.poiAspect = poiAspect;
        this.poiScale = poiScale;
        this.randomSeed = null;
        this.scanlines = scanlines;
        this.scanlineSpacing = scanlineSpacing;
        this.subSettingsSubInfluence = null;
        this.subSettingsSubScaling = null;
        this.targetFeather = targetFeather;
        this.targetPan = targetPan;
        this.targetRadius = targetRadius;
        this.targetTilt = targetTilt;
        this.transformScaleX = transformScaleX;
        this.transformScaleY = transformScaleY;
        this.transformScaleZ = transformScaleZ;
        this.transformTranslateX = transformTranslateX;
        this.transformTranslateY = null;
        this.transformTranslateZ = null;
        this.verticalFieldOfView = verticalFieldOfView;
    }

    /**
     * Creates options for `CreateVRDigitalGlitchOptions` with positional values.
     */
    public CreateVRDigitalGlitchOptions(Long frameLayout, Double horizontalFieldOfView, Double verticalFieldOfView, Double poiScale, Double poiAspect, Double masterAmplitude, Double distortionRate, Double distortionComplexity, Double distortionEvolution, Boolean evolutionOptionsCycleEvolution, Double evolutionOptionsCycle, Double geometricDistortion, Double geometryDistortionX, Double geometryDistortionY, Double geometryDistortionZ, Double geometricHorizontalDisplacement, Double geometricVerticalDisplacement, Double colorDistortion, Double colorEvolution, Double colorRedOffset, Double colorGreenOffset, Double colorBlueOffset, Double scanlines, Double scanlineSpacing, Double targetTilt, Double targetPan, Double targetRadius, Double targetFeather, Double transformScaleX, Double transformScaleY, Double transformScaleZ, Double transformTranslateX, Double transformTranslateY) {
        this.colorBlueOffset = colorBlueOffset;
        this.colorDistortion = colorDistortion;
        this.colorEvolution = colorEvolution;
        this.colorGreenOffset = colorGreenOffset;
        this.colorRedOffset = colorRedOffset;
        this.distortionComplexity = distortionComplexity;
        this.distortionEvolution = distortionEvolution;
        this.distortionRate = distortionRate;
        this.evolutionOptionsCycle = evolutionOptionsCycle;
        this.evolutionOptionsCycleEvolution = evolutionOptionsCycleEvolution;
        this.frameLayout = frameLayout;
        this.geometricDistortion = geometricDistortion;
        this.geometricHorizontalDisplacement = geometricHorizontalDisplacement;
        this.geometricVerticalDisplacement = geometricVerticalDisplacement;
        this.geometryDistortionX = geometryDistortionX;
        this.geometryDistortionY = geometryDistortionY;
        this.geometryDistortionZ = geometryDistortionZ;
        this.horizontalFieldOfView = horizontalFieldOfView;
        this.masterAmplitude = masterAmplitude;
        this.noiseColorNoise = null;
        this.noiseEvolution = null;
        this.noiseQuantity = null;
        this.noiseScale = null;
        this.noiseStrength = null;
        this.poiAspect = poiAspect;
        this.poiScale = poiScale;
        this.randomSeed = null;
        this.scanlines = scanlines;
        this.scanlineSpacing = scanlineSpacing;
        this.subSettingsSubInfluence = null;
        this.subSettingsSubScaling = null;
        this.targetFeather = targetFeather;
        this.targetPan = targetPan;
        this.targetRadius = targetRadius;
        this.targetTilt = targetTilt;
        this.transformScaleX = transformScaleX;
        this.transformScaleY = transformScaleY;
        this.transformScaleZ = transformScaleZ;
        this.transformTranslateX = transformTranslateX;
        this.transformTranslateY = transformTranslateY;
        this.transformTranslateZ = null;
        this.verticalFieldOfView = verticalFieldOfView;
    }

    /**
     * Creates options for `CreateVRDigitalGlitchOptions` with positional values.
     */
    public CreateVRDigitalGlitchOptions(Long frameLayout, Double horizontalFieldOfView, Double verticalFieldOfView, Double poiScale, Double poiAspect, Double masterAmplitude, Double distortionRate, Double distortionComplexity, Double distortionEvolution, Boolean evolutionOptionsCycleEvolution, Double evolutionOptionsCycle, Double geometricDistortion, Double geometryDistortionX, Double geometryDistortionY, Double geometryDistortionZ, Double geometricHorizontalDisplacement, Double geometricVerticalDisplacement, Double colorDistortion, Double colorEvolution, Double colorRedOffset, Double colorGreenOffset, Double colorBlueOffset, Double scanlines, Double scanlineSpacing, Double targetTilt, Double targetPan, Double targetRadius, Double targetFeather, Double transformScaleX, Double transformScaleY, Double transformScaleZ, Double transformTranslateX, Double transformTranslateY, Double transformTranslateZ) {
        this.colorBlueOffset = colorBlueOffset;
        this.colorDistortion = colorDistortion;
        this.colorEvolution = colorEvolution;
        this.colorGreenOffset = colorGreenOffset;
        this.colorRedOffset = colorRedOffset;
        this.distortionComplexity = distortionComplexity;
        this.distortionEvolution = distortionEvolution;
        this.distortionRate = distortionRate;
        this.evolutionOptionsCycle = evolutionOptionsCycle;
        this.evolutionOptionsCycleEvolution = evolutionOptionsCycleEvolution;
        this.frameLayout = frameLayout;
        this.geometricDistortion = geometricDistortion;
        this.geometricHorizontalDisplacement = geometricHorizontalDisplacement;
        this.geometricVerticalDisplacement = geometricVerticalDisplacement;
        this.geometryDistortionX = geometryDistortionX;
        this.geometryDistortionY = geometryDistortionY;
        this.geometryDistortionZ = geometryDistortionZ;
        this.horizontalFieldOfView = horizontalFieldOfView;
        this.masterAmplitude = masterAmplitude;
        this.noiseColorNoise = null;
        this.noiseEvolution = null;
        this.noiseQuantity = null;
        this.noiseScale = null;
        this.noiseStrength = null;
        this.poiAspect = poiAspect;
        this.poiScale = poiScale;
        this.randomSeed = null;
        this.scanlines = scanlines;
        this.scanlineSpacing = scanlineSpacing;
        this.subSettingsSubInfluence = null;
        this.subSettingsSubScaling = null;
        this.targetFeather = targetFeather;
        this.targetPan = targetPan;
        this.targetRadius = targetRadius;
        this.targetTilt = targetTilt;
        this.transformScaleX = transformScaleX;
        this.transformScaleY = transformScaleY;
        this.transformScaleZ = transformScaleZ;
        this.transformTranslateX = transformTranslateX;
        this.transformTranslateY = transformTranslateY;
        this.transformTranslateZ = transformTranslateZ;
        this.verticalFieldOfView = verticalFieldOfView;
    }

    /**
     * Creates options for `CreateVRDigitalGlitchOptions` with positional values.
     */
    public CreateVRDigitalGlitchOptions(Long frameLayout, Double horizontalFieldOfView, Double verticalFieldOfView, Double poiScale, Double poiAspect, Double masterAmplitude, Double distortionRate, Double distortionComplexity, Double distortionEvolution, Boolean evolutionOptionsCycleEvolution, Double evolutionOptionsCycle, Double geometricDistortion, Double geometryDistortionX, Double geometryDistortionY, Double geometryDistortionZ, Double geometricHorizontalDisplacement, Double geometricVerticalDisplacement, Double colorDistortion, Double colorEvolution, Double colorRedOffset, Double colorGreenOffset, Double colorBlueOffset, Double scanlines, Double scanlineSpacing, Double targetTilt, Double targetPan, Double targetRadius, Double targetFeather, Double transformScaleX, Double transformScaleY, Double transformScaleZ, Double transformTranslateX, Double transformTranslateY, Double transformTranslateZ, Double subSettingsSubInfluence) {
        this.colorBlueOffset = colorBlueOffset;
        this.colorDistortion = colorDistortion;
        this.colorEvolution = colorEvolution;
        this.colorGreenOffset = colorGreenOffset;
        this.colorRedOffset = colorRedOffset;
        this.distortionComplexity = distortionComplexity;
        this.distortionEvolution = distortionEvolution;
        this.distortionRate = distortionRate;
        this.evolutionOptionsCycle = evolutionOptionsCycle;
        this.evolutionOptionsCycleEvolution = evolutionOptionsCycleEvolution;
        this.frameLayout = frameLayout;
        this.geometricDistortion = geometricDistortion;
        this.geometricHorizontalDisplacement = geometricHorizontalDisplacement;
        this.geometricVerticalDisplacement = geometricVerticalDisplacement;
        this.geometryDistortionX = geometryDistortionX;
        this.geometryDistortionY = geometryDistortionY;
        this.geometryDistortionZ = geometryDistortionZ;
        this.horizontalFieldOfView = horizontalFieldOfView;
        this.masterAmplitude = masterAmplitude;
        this.noiseColorNoise = null;
        this.noiseEvolution = null;
        this.noiseQuantity = null;
        this.noiseScale = null;
        this.noiseStrength = null;
        this.poiAspect = poiAspect;
        this.poiScale = poiScale;
        this.randomSeed = null;
        this.scanlines = scanlines;
        this.scanlineSpacing = scanlineSpacing;
        this.subSettingsSubInfluence = subSettingsSubInfluence;
        this.subSettingsSubScaling = null;
        this.targetFeather = targetFeather;
        this.targetPan = targetPan;
        this.targetRadius = targetRadius;
        this.targetTilt = targetTilt;
        this.transformScaleX = transformScaleX;
        this.transformScaleY = transformScaleY;
        this.transformScaleZ = transformScaleZ;
        this.transformTranslateX = transformTranslateX;
        this.transformTranslateY = transformTranslateY;
        this.transformTranslateZ = transformTranslateZ;
        this.verticalFieldOfView = verticalFieldOfView;
    }

    /**
     * Creates options for `CreateVRDigitalGlitchOptions` with positional values.
     */
    public CreateVRDigitalGlitchOptions(Long frameLayout, Double horizontalFieldOfView, Double verticalFieldOfView, Double poiScale, Double poiAspect, Double masterAmplitude, Double distortionRate, Double distortionComplexity, Double distortionEvolution, Boolean evolutionOptionsCycleEvolution, Double evolutionOptionsCycle, Double geometricDistortion, Double geometryDistortionX, Double geometryDistortionY, Double geometryDistortionZ, Double geometricHorizontalDisplacement, Double geometricVerticalDisplacement, Double colorDistortion, Double colorEvolution, Double colorRedOffset, Double colorGreenOffset, Double colorBlueOffset, Double scanlines, Double scanlineSpacing, Double targetTilt, Double targetPan, Double targetRadius, Double targetFeather, Double transformScaleX, Double transformScaleY, Double transformScaleZ, Double transformTranslateX, Double transformTranslateY, Double transformTranslateZ, Double subSettingsSubInfluence, Double subSettingsSubScaling) {
        this.colorBlueOffset = colorBlueOffset;
        this.colorDistortion = colorDistortion;
        this.colorEvolution = colorEvolution;
        this.colorGreenOffset = colorGreenOffset;
        this.colorRedOffset = colorRedOffset;
        this.distortionComplexity = distortionComplexity;
        this.distortionEvolution = distortionEvolution;
        this.distortionRate = distortionRate;
        this.evolutionOptionsCycle = evolutionOptionsCycle;
        this.evolutionOptionsCycleEvolution = evolutionOptionsCycleEvolution;
        this.frameLayout = frameLayout;
        this.geometricDistortion = geometricDistortion;
        this.geometricHorizontalDisplacement = geometricHorizontalDisplacement;
        this.geometricVerticalDisplacement = geometricVerticalDisplacement;
        this.geometryDistortionX = geometryDistortionX;
        this.geometryDistortionY = geometryDistortionY;
        this.geometryDistortionZ = geometryDistortionZ;
        this.horizontalFieldOfView = horizontalFieldOfView;
        this.masterAmplitude = masterAmplitude;
        this.noiseColorNoise = null;
        this.noiseEvolution = null;
        this.noiseQuantity = null;
        this.noiseScale = null;
        this.noiseStrength = null;
        this.poiAspect = poiAspect;
        this.poiScale = poiScale;
        this.randomSeed = null;
        this.scanlines = scanlines;
        this.scanlineSpacing = scanlineSpacing;
        this.subSettingsSubInfluence = subSettingsSubInfluence;
        this.subSettingsSubScaling = subSettingsSubScaling;
        this.targetFeather = targetFeather;
        this.targetPan = targetPan;
        this.targetRadius = targetRadius;
        this.targetTilt = targetTilt;
        this.transformScaleX = transformScaleX;
        this.transformScaleY = transformScaleY;
        this.transformScaleZ = transformScaleZ;
        this.transformTranslateX = transformTranslateX;
        this.transformTranslateY = transformTranslateY;
        this.transformTranslateZ = transformTranslateZ;
        this.verticalFieldOfView = verticalFieldOfView;
    }

    /**
     * Creates options for `CreateVRDigitalGlitchOptions` with positional values.
     */
    public CreateVRDigitalGlitchOptions(Long frameLayout, Double horizontalFieldOfView, Double verticalFieldOfView, Double poiScale, Double poiAspect, Double masterAmplitude, Double distortionRate, Double distortionComplexity, Double distortionEvolution, Boolean evolutionOptionsCycleEvolution, Double evolutionOptionsCycle, Double geometricDistortion, Double geometryDistortionX, Double geometryDistortionY, Double geometryDistortionZ, Double geometricHorizontalDisplacement, Double geometricVerticalDisplacement, Double colorDistortion, Double colorEvolution, Double colorRedOffset, Double colorGreenOffset, Double colorBlueOffset, Double scanlines, Double scanlineSpacing, Double targetTilt, Double targetPan, Double targetRadius, Double targetFeather, Double transformScaleX, Double transformScaleY, Double transformScaleZ, Double transformTranslateX, Double transformTranslateY, Double transformTranslateZ, Double subSettingsSubInfluence, Double subSettingsSubScaling, Double noiseStrength) {
        this.colorBlueOffset = colorBlueOffset;
        this.colorDistortion = colorDistortion;
        this.colorEvolution = colorEvolution;
        this.colorGreenOffset = colorGreenOffset;
        this.colorRedOffset = colorRedOffset;
        this.distortionComplexity = distortionComplexity;
        this.distortionEvolution = distortionEvolution;
        this.distortionRate = distortionRate;
        this.evolutionOptionsCycle = evolutionOptionsCycle;
        this.evolutionOptionsCycleEvolution = evolutionOptionsCycleEvolution;
        this.frameLayout = frameLayout;
        this.geometricDistortion = geometricDistortion;
        this.geometricHorizontalDisplacement = geometricHorizontalDisplacement;
        this.geometricVerticalDisplacement = geometricVerticalDisplacement;
        this.geometryDistortionX = geometryDistortionX;
        this.geometryDistortionY = geometryDistortionY;
        this.geometryDistortionZ = geometryDistortionZ;
        this.horizontalFieldOfView = horizontalFieldOfView;
        this.masterAmplitude = masterAmplitude;
        this.noiseColorNoise = null;
        this.noiseEvolution = null;
        this.noiseQuantity = null;
        this.noiseScale = null;
        this.noiseStrength = noiseStrength;
        this.poiAspect = poiAspect;
        this.poiScale = poiScale;
        this.randomSeed = null;
        this.scanlines = scanlines;
        this.scanlineSpacing = scanlineSpacing;
        this.subSettingsSubInfluence = subSettingsSubInfluence;
        this.subSettingsSubScaling = subSettingsSubScaling;
        this.targetFeather = targetFeather;
        this.targetPan = targetPan;
        this.targetRadius = targetRadius;
        this.targetTilt = targetTilt;
        this.transformScaleX = transformScaleX;
        this.transformScaleY = transformScaleY;
        this.transformScaleZ = transformScaleZ;
        this.transformTranslateX = transformTranslateX;
        this.transformTranslateY = transformTranslateY;
        this.transformTranslateZ = transformTranslateZ;
        this.verticalFieldOfView = verticalFieldOfView;
    }

    /**
     * Creates options for `CreateVRDigitalGlitchOptions` with positional values.
     */
    public CreateVRDigitalGlitchOptions(Long frameLayout, Double horizontalFieldOfView, Double verticalFieldOfView, Double poiScale, Double poiAspect, Double masterAmplitude, Double distortionRate, Double distortionComplexity, Double distortionEvolution, Boolean evolutionOptionsCycleEvolution, Double evolutionOptionsCycle, Double geometricDistortion, Double geometryDistortionX, Double geometryDistortionY, Double geometryDistortionZ, Double geometricHorizontalDisplacement, Double geometricVerticalDisplacement, Double colorDistortion, Double colorEvolution, Double colorRedOffset, Double colorGreenOffset, Double colorBlueOffset, Double scanlines, Double scanlineSpacing, Double targetTilt, Double targetPan, Double targetRadius, Double targetFeather, Double transformScaleX, Double transformScaleY, Double transformScaleZ, Double transformTranslateX, Double transformTranslateY, Double transformTranslateZ, Double subSettingsSubInfluence, Double subSettingsSubScaling, Double noiseStrength, Double noiseQuantity) {
        this.colorBlueOffset = colorBlueOffset;
        this.colorDistortion = colorDistortion;
        this.colorEvolution = colorEvolution;
        this.colorGreenOffset = colorGreenOffset;
        this.colorRedOffset = colorRedOffset;
        this.distortionComplexity = distortionComplexity;
        this.distortionEvolution = distortionEvolution;
        this.distortionRate = distortionRate;
        this.evolutionOptionsCycle = evolutionOptionsCycle;
        this.evolutionOptionsCycleEvolution = evolutionOptionsCycleEvolution;
        this.frameLayout = frameLayout;
        this.geometricDistortion = geometricDistortion;
        this.geometricHorizontalDisplacement = geometricHorizontalDisplacement;
        this.geometricVerticalDisplacement = geometricVerticalDisplacement;
        this.geometryDistortionX = geometryDistortionX;
        this.geometryDistortionY = geometryDistortionY;
        this.geometryDistortionZ = geometryDistortionZ;
        this.horizontalFieldOfView = horizontalFieldOfView;
        this.masterAmplitude = masterAmplitude;
        this.noiseColorNoise = null;
        this.noiseEvolution = null;
        this.noiseQuantity = noiseQuantity;
        this.noiseScale = null;
        this.noiseStrength = noiseStrength;
        this.poiAspect = poiAspect;
        this.poiScale = poiScale;
        this.randomSeed = null;
        this.scanlines = scanlines;
        this.scanlineSpacing = scanlineSpacing;
        this.subSettingsSubInfluence = subSettingsSubInfluence;
        this.subSettingsSubScaling = subSettingsSubScaling;
        this.targetFeather = targetFeather;
        this.targetPan = targetPan;
        this.targetRadius = targetRadius;
        this.targetTilt = targetTilt;
        this.transformScaleX = transformScaleX;
        this.transformScaleY = transformScaleY;
        this.transformScaleZ = transformScaleZ;
        this.transformTranslateX = transformTranslateX;
        this.transformTranslateY = transformTranslateY;
        this.transformTranslateZ = transformTranslateZ;
        this.verticalFieldOfView = verticalFieldOfView;
    }

    /**
     * Creates options for `CreateVRDigitalGlitchOptions` with positional values.
     */
    public CreateVRDigitalGlitchOptions(Long frameLayout, Double horizontalFieldOfView, Double verticalFieldOfView, Double poiScale, Double poiAspect, Double masterAmplitude, Double distortionRate, Double distortionComplexity, Double distortionEvolution, Boolean evolutionOptionsCycleEvolution, Double evolutionOptionsCycle, Double geometricDistortion, Double geometryDistortionX, Double geometryDistortionY, Double geometryDistortionZ, Double geometricHorizontalDisplacement, Double geometricVerticalDisplacement, Double colorDistortion, Double colorEvolution, Double colorRedOffset, Double colorGreenOffset, Double colorBlueOffset, Double scanlines, Double scanlineSpacing, Double targetTilt, Double targetPan, Double targetRadius, Double targetFeather, Double transformScaleX, Double transformScaleY, Double transformScaleZ, Double transformTranslateX, Double transformTranslateY, Double transformTranslateZ, Double subSettingsSubInfluence, Double subSettingsSubScaling, Double noiseStrength, Double noiseQuantity, Double noiseScale) {
        this.colorBlueOffset = colorBlueOffset;
        this.colorDistortion = colorDistortion;
        this.colorEvolution = colorEvolution;
        this.colorGreenOffset = colorGreenOffset;
        this.colorRedOffset = colorRedOffset;
        this.distortionComplexity = distortionComplexity;
        this.distortionEvolution = distortionEvolution;
        this.distortionRate = distortionRate;
        this.evolutionOptionsCycle = evolutionOptionsCycle;
        this.evolutionOptionsCycleEvolution = evolutionOptionsCycleEvolution;
        this.frameLayout = frameLayout;
        this.geometricDistortion = geometricDistortion;
        this.geometricHorizontalDisplacement = geometricHorizontalDisplacement;
        this.geometricVerticalDisplacement = geometricVerticalDisplacement;
        this.geometryDistortionX = geometryDistortionX;
        this.geometryDistortionY = geometryDistortionY;
        this.geometryDistortionZ = geometryDistortionZ;
        this.horizontalFieldOfView = horizontalFieldOfView;
        this.masterAmplitude = masterAmplitude;
        this.noiseColorNoise = null;
        this.noiseEvolution = null;
        this.noiseQuantity = noiseQuantity;
        this.noiseScale = noiseScale;
        this.noiseStrength = noiseStrength;
        this.poiAspect = poiAspect;
        this.poiScale = poiScale;
        this.randomSeed = null;
        this.scanlines = scanlines;
        this.scanlineSpacing = scanlineSpacing;
        this.subSettingsSubInfluence = subSettingsSubInfluence;
        this.subSettingsSubScaling = subSettingsSubScaling;
        this.targetFeather = targetFeather;
        this.targetPan = targetPan;
        this.targetRadius = targetRadius;
        this.targetTilt = targetTilt;
        this.transformScaleX = transformScaleX;
        this.transformScaleY = transformScaleY;
        this.transformScaleZ = transformScaleZ;
        this.transformTranslateX = transformTranslateX;
        this.transformTranslateY = transformTranslateY;
        this.transformTranslateZ = transformTranslateZ;
        this.verticalFieldOfView = verticalFieldOfView;
    }

    /**
     * Creates options for `CreateVRDigitalGlitchOptions` with positional values.
     */
    public CreateVRDigitalGlitchOptions(Long frameLayout, Double horizontalFieldOfView, Double verticalFieldOfView, Double poiScale, Double poiAspect, Double masterAmplitude, Double distortionRate, Double distortionComplexity, Double distortionEvolution, Boolean evolutionOptionsCycleEvolution, Double evolutionOptionsCycle, Double geometricDistortion, Double geometryDistortionX, Double geometryDistortionY, Double geometryDistortionZ, Double geometricHorizontalDisplacement, Double geometricVerticalDisplacement, Double colorDistortion, Double colorEvolution, Double colorRedOffset, Double colorGreenOffset, Double colorBlueOffset, Double scanlines, Double scanlineSpacing, Double targetTilt, Double targetPan, Double targetRadius, Double targetFeather, Double transformScaleX, Double transformScaleY, Double transformScaleZ, Double transformTranslateX, Double transformTranslateY, Double transformTranslateZ, Double subSettingsSubInfluence, Double subSettingsSubScaling, Double noiseStrength, Double noiseQuantity, Double noiseScale, Double noiseEvolution) {
        this.colorBlueOffset = colorBlueOffset;
        this.colorDistortion = colorDistortion;
        this.colorEvolution = colorEvolution;
        this.colorGreenOffset = colorGreenOffset;
        this.colorRedOffset = colorRedOffset;
        this.distortionComplexity = distortionComplexity;
        this.distortionEvolution = distortionEvolution;
        this.distortionRate = distortionRate;
        this.evolutionOptionsCycle = evolutionOptionsCycle;
        this.evolutionOptionsCycleEvolution = evolutionOptionsCycleEvolution;
        this.frameLayout = frameLayout;
        this.geometricDistortion = geometricDistortion;
        this.geometricHorizontalDisplacement = geometricHorizontalDisplacement;
        this.geometricVerticalDisplacement = geometricVerticalDisplacement;
        this.geometryDistortionX = geometryDistortionX;
        this.geometryDistortionY = geometryDistortionY;
        this.geometryDistortionZ = geometryDistortionZ;
        this.horizontalFieldOfView = horizontalFieldOfView;
        this.masterAmplitude = masterAmplitude;
        this.noiseColorNoise = null;
        this.noiseEvolution = noiseEvolution;
        this.noiseQuantity = noiseQuantity;
        this.noiseScale = noiseScale;
        this.noiseStrength = noiseStrength;
        this.poiAspect = poiAspect;
        this.poiScale = poiScale;
        this.randomSeed = null;
        this.scanlines = scanlines;
        this.scanlineSpacing = scanlineSpacing;
        this.subSettingsSubInfluence = subSettingsSubInfluence;
        this.subSettingsSubScaling = subSettingsSubScaling;
        this.targetFeather = targetFeather;
        this.targetPan = targetPan;
        this.targetRadius = targetRadius;
        this.targetTilt = targetTilt;
        this.transformScaleX = transformScaleX;
        this.transformScaleY = transformScaleY;
        this.transformScaleZ = transformScaleZ;
        this.transformTranslateX = transformTranslateX;
        this.transformTranslateY = transformTranslateY;
        this.transformTranslateZ = transformTranslateZ;
        this.verticalFieldOfView = verticalFieldOfView;
    }

    /**
     * Creates options for `CreateVRDigitalGlitchOptions` with positional values.
     */
    public CreateVRDigitalGlitchOptions(Long frameLayout, Double horizontalFieldOfView, Double verticalFieldOfView, Double poiScale, Double poiAspect, Double masterAmplitude, Double distortionRate, Double distortionComplexity, Double distortionEvolution, Boolean evolutionOptionsCycleEvolution, Double evolutionOptionsCycle, Double geometricDistortion, Double geometryDistortionX, Double geometryDistortionY, Double geometryDistortionZ, Double geometricHorizontalDisplacement, Double geometricVerticalDisplacement, Double colorDistortion, Double colorEvolution, Double colorRedOffset, Double colorGreenOffset, Double colorBlueOffset, Double scanlines, Double scanlineSpacing, Double targetTilt, Double targetPan, Double targetRadius, Double targetFeather, Double transformScaleX, Double transformScaleY, Double transformScaleZ, Double transformTranslateX, Double transformTranslateY, Double transformTranslateZ, Double subSettingsSubInfluence, Double subSettingsSubScaling, Double noiseStrength, Double noiseQuantity, Double noiseScale, Double noiseEvolution, Double noiseColorNoise) {
        this.colorBlueOffset = colorBlueOffset;
        this.colorDistortion = colorDistortion;
        this.colorEvolution = colorEvolution;
        this.colorGreenOffset = colorGreenOffset;
        this.colorRedOffset = colorRedOffset;
        this.distortionComplexity = distortionComplexity;
        this.distortionEvolution = distortionEvolution;
        this.distortionRate = distortionRate;
        this.evolutionOptionsCycle = evolutionOptionsCycle;
        this.evolutionOptionsCycleEvolution = evolutionOptionsCycleEvolution;
        this.frameLayout = frameLayout;
        this.geometricDistortion = geometricDistortion;
        this.geometricHorizontalDisplacement = geometricHorizontalDisplacement;
        this.geometricVerticalDisplacement = geometricVerticalDisplacement;
        this.geometryDistortionX = geometryDistortionX;
        this.geometryDistortionY = geometryDistortionY;
        this.geometryDistortionZ = geometryDistortionZ;
        this.horizontalFieldOfView = horizontalFieldOfView;
        this.masterAmplitude = masterAmplitude;
        this.noiseColorNoise = noiseColorNoise;
        this.noiseEvolution = noiseEvolution;
        this.noiseQuantity = noiseQuantity;
        this.noiseScale = noiseScale;
        this.noiseStrength = noiseStrength;
        this.poiAspect = poiAspect;
        this.poiScale = poiScale;
        this.randomSeed = null;
        this.scanlines = scanlines;
        this.scanlineSpacing = scanlineSpacing;
        this.subSettingsSubInfluence = subSettingsSubInfluence;
        this.subSettingsSubScaling = subSettingsSubScaling;
        this.targetFeather = targetFeather;
        this.targetPan = targetPan;
        this.targetRadius = targetRadius;
        this.targetTilt = targetTilt;
        this.transformScaleX = transformScaleX;
        this.transformScaleY = transformScaleY;
        this.transformScaleZ = transformScaleZ;
        this.transformTranslateX = transformTranslateX;
        this.transformTranslateY = transformTranslateY;
        this.transformTranslateZ = transformTranslateZ;
        this.verticalFieldOfView = verticalFieldOfView;
    }

    /**
     * Creates options for `CreateVRDigitalGlitchOptions` with positional values.
     */
    public CreateVRDigitalGlitchOptions(Long frameLayout, Double horizontalFieldOfView, Double verticalFieldOfView, Double poiScale, Double poiAspect, Double masterAmplitude, Double distortionRate, Double distortionComplexity, Double distortionEvolution, Boolean evolutionOptionsCycleEvolution, Double evolutionOptionsCycle, Double geometricDistortion, Double geometryDistortionX, Double geometryDistortionY, Double geometryDistortionZ, Double geometricHorizontalDisplacement, Double geometricVerticalDisplacement, Double colorDistortion, Double colorEvolution, Double colorRedOffset, Double colorGreenOffset, Double colorBlueOffset, Double scanlines, Double scanlineSpacing, Double targetTilt, Double targetPan, Double targetRadius, Double targetFeather, Double transformScaleX, Double transformScaleY, Double transformScaleZ, Double transformTranslateX, Double transformTranslateY, Double transformTranslateZ, Double subSettingsSubInfluence, Double subSettingsSubScaling, Double noiseStrength, Double noiseQuantity, Double noiseScale, Double noiseEvolution, Double noiseColorNoise, Double randomSeed) {
        this.colorBlueOffset = colorBlueOffset;
        this.colorDistortion = colorDistortion;
        this.colorEvolution = colorEvolution;
        this.colorGreenOffset = colorGreenOffset;
        this.colorRedOffset = colorRedOffset;
        this.distortionComplexity = distortionComplexity;
        this.distortionEvolution = distortionEvolution;
        this.distortionRate = distortionRate;
        this.evolutionOptionsCycle = evolutionOptionsCycle;
        this.evolutionOptionsCycleEvolution = evolutionOptionsCycleEvolution;
        this.frameLayout = frameLayout;
        this.geometricDistortion = geometricDistortion;
        this.geometricHorizontalDisplacement = geometricHorizontalDisplacement;
        this.geometricVerticalDisplacement = geometricVerticalDisplacement;
        this.geometryDistortionX = geometryDistortionX;
        this.geometryDistortionY = geometryDistortionY;
        this.geometryDistortionZ = geometryDistortionZ;
        this.horizontalFieldOfView = horizontalFieldOfView;
        this.masterAmplitude = masterAmplitude;
        this.noiseColorNoise = noiseColorNoise;
        this.noiseEvolution = noiseEvolution;
        this.noiseQuantity = noiseQuantity;
        this.noiseScale = noiseScale;
        this.noiseStrength = noiseStrength;
        this.poiAspect = poiAspect;
        this.poiScale = poiScale;
        this.randomSeed = randomSeed;
        this.scanlines = scanlines;
        this.scanlineSpacing = scanlineSpacing;
        this.subSettingsSubInfluence = subSettingsSubInfluence;
        this.subSettingsSubScaling = subSettingsSubScaling;
        this.targetFeather = targetFeather;
        this.targetPan = targetPan;
        this.targetRadius = targetRadius;
        this.targetTilt = targetTilt;
        this.transformScaleX = transformScaleX;
        this.transformScaleY = transformScaleY;
        this.transformScaleZ = transformScaleZ;
        this.transformTranslateX = transformTranslateX;
        this.transformTranslateY = transformTranslateY;
        this.transformTranslateZ = transformTranslateZ;
        this.verticalFieldOfView = verticalFieldOfView;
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
     * Builder for {@link CreateVRDigitalGlitchOptions}.
     */
    public static final class Builder {
        private Double colorBlueOffset;
        private Double colorDistortion;
        private Double colorEvolution;
        private Double colorGreenOffset;
        private Double colorRedOffset;
        private Double distortionComplexity;
        private Double distortionEvolution;
        private Double distortionRate;
        private Double evolutionOptionsCycle;
        private Boolean evolutionOptionsCycleEvolution;
        private Long frameLayout;
        private Double geometricDistortion;
        private Double geometricHorizontalDisplacement;
        private Double geometricVerticalDisplacement;
        private Double geometryDistortionX;
        private Double geometryDistortionY;
        private Double geometryDistortionZ;
        private Double horizontalFieldOfView;
        private Double masterAmplitude;
        private Double noiseColorNoise;
        private Double noiseEvolution;
        private Double noiseQuantity;
        private Double noiseScale;
        private Double noiseStrength;
        private Double poiAspect;
        private Double poiScale;
        private Double randomSeed;
        private Double scanlines;
        private Double scanlineSpacing;
        private Double subSettingsSubInfluence;
        private Double subSettingsSubScaling;
        private Double targetFeather;
        private Double targetPan;
        private Double targetRadius;
        private Double targetTilt;
        private Double transformScaleX;
        private Double transformScaleY;
        private Double transformScaleZ;
        private Double transformTranslateX;
        private Double transformTranslateY;
        private Double transformTranslateZ;
        private Double verticalFieldOfView;

        /**
         * Blue Offset [range -10..10].
         */
        public Builder colorBlueOffset(Double value) {
            this.colorBlueOffset = value;
            return this;
        }

        /**
         * Color Distortion [range 0..100].
         */
        public Builder colorDistortion(Double value) {
            this.colorDistortion = value;
            return this;
        }

        /**
         * Color Evolution.
         */
        public Builder colorEvolution(Double value) {
            this.colorEvolution = value;
            return this;
        }

        /**
         * Green Offset [range -10..10].
         */
        public Builder colorGreenOffset(Double value) {
            this.colorGreenOffset = value;
            return this;
        }

        /**
         * Red Offset [range -10..10].
         */
        public Builder colorRedOffset(Double value) {
            this.colorRedOffset = value;
            return this;
        }

        /**
         * Distortion Complexity [range 1..100].
         */
        public Builder distortionComplexity(Double value) {
            this.distortionComplexity = value;
            return this;
        }

        /**
         * Distortion Evolution.
         */
        public Builder distortionEvolution(Double value) {
            this.distortionEvolution = value;
            return this;
        }

        /**
         * Distortion Rate [range 0..60].
         */
        public Builder distortionRate(Double value) {
            this.distortionRate = value;
            return this;
        }

        /**
         * Cycle (in Revolutions) [range 1..1000].
         */
        public Builder evolutionOptionsCycle(Double value) {
            this.evolutionOptionsCycle = value;
            return this;
        }

        /**
         * Cycle Evolution.
         */
        public Builder evolutionOptionsCycleEvolution(Boolean value) {
            this.evolutionOptionsCycleEvolution = value;
            return this;
        }

        /**
         * Frame Layout (0: Monoscopic, 1: Stereo - Over/Under, 2: Stereo - Side by Side).
         */
        public Builder frameLayout(Long value) {
            this.frameLayout = value;
            return this;
        }

        /**
         * Geometric Distortion [range 0..100].
         */
        public Builder geometricDistortion(Double value) {
            this.geometricDistortion = value;
            return this;
        }

        /**
         * Horizontal Displacement [range 0..400].
         */
        public Builder geometricHorizontalDisplacement(Double value) {
            this.geometricHorizontalDisplacement = value;
            return this;
        }

        /**
         * Vertical Displacement [range 0..400].
         */
        public Builder geometricVerticalDisplacement(Double value) {
            this.geometricVerticalDisplacement = value;
            return this;
        }

        /**
         * Geometry Distortion X [range 0..400].
         */
        public Builder geometryDistortionX(Double value) {
            this.geometryDistortionX = value;
            return this;
        }

        /**
         * Geometry Distortion Y [range 0..400].
         */
        public Builder geometryDistortionY(Double value) {
            this.geometryDistortionY = value;
            return this;
        }

        /**
         * Geometry Distortion Z [range 0..400].
         */
        public Builder geometryDistortionZ(Double value) {
            this.geometryDistortionZ = value;
            return this;
        }

        /**
         * Horizontal Field of View [range 1..360].
         */
        public Builder horizontalFieldOfView(Double value) {
            this.horizontalFieldOfView = value;
            return this;
        }

        /**
         * Master Amplitude [range 0..500].
         */
        public Builder masterAmplitude(Double value) {
            this.masterAmplitude = value;
            return this;
        }

        /**
         * Color Noise [range 0..100].
         */
        public Builder noiseColorNoise(Double value) {
            this.noiseColorNoise = value;
            return this;
        }

        /**
         * Noise Evolution.
         */
        public Builder noiseEvolution(Double value) {
            this.noiseEvolution = value;
            return this;
        }

        /**
         * Noise Quantity [range 0..100].
         */
        public Builder noiseQuantity(Double value) {
            this.noiseQuantity = value;
            return this;
        }

        /**
         * Noise Scale [range 1..100].
         */
        public Builder noiseScale(Double value) {
            this.noiseScale = value;
            return this;
        }

        /**
         * Noise Strength [range 0..100].
         */
        public Builder noiseStrength(Double value) {
            this.noiseStrength = value;
            return this;
        }

        /**
         * POI Aspect [range 0.01..100].
         */
        public Builder poiAspect(Double value) {
            this.poiAspect = value;
            return this;
        }

        /**
         * POI Scale [range 0..1000].
         */
        public Builder poiScale(Double value) {
            this.poiScale = value;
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
         * Scanlines [range 0..100].
         */
        public Builder scanlines(Double value) {
            this.scanlines = value;
            return this;
        }

        /**
         * Scanline Spacing [range 2..100].
         */
        public Builder scanlineSpacing(Double value) {
            this.scanlineSpacing = value;
            return this;
        }

        /**
         * Sub Influence [range 0..100].
         */
        public Builder subSettingsSubInfluence(Double value) {
            this.subSettingsSubInfluence = value;
            return this;
        }

        /**
         * Sub Scaling [range 10..100].
         */
        public Builder subSettingsSubScaling(Double value) {
            this.subSettingsSubScaling = value;
            return this;
        }

        /**
         * Target Feather [range 0..180].
         */
        public Builder targetFeather(Double value) {
            this.targetFeather = value;
            return this;
        }

        /**
         * Target Pan.
         */
        public Builder targetPan(Double value) {
            this.targetPan = value;
            return this;
        }

        /**
         * Target Radius [range 0..180].
         */
        public Builder targetRadius(Double value) {
            this.targetRadius = value;
            return this;
        }

        /**
         * Target Tilt.
         */
        public Builder targetTilt(Double value) {
            this.targetTilt = value;
            return this;
        }

        /**
         * Scale X [range 1..10000].
         */
        public Builder transformScaleX(Double value) {
            this.transformScaleX = value;
            return this;
        }

        /**
         * Scale Y [range 1..10000].
         */
        public Builder transformScaleY(Double value) {
            this.transformScaleY = value;
            return this;
        }

        /**
         * Scale Z [range 1..10000].
         */
        public Builder transformScaleZ(Double value) {
            this.transformScaleZ = value;
            return this;
        }

        /**
         * Translate X [range -10000..10000].
         */
        public Builder transformTranslateX(Double value) {
            this.transformTranslateX = value;
            return this;
        }

        /**
         * Translate Y [range -10000..10000].
         */
        public Builder transformTranslateY(Double value) {
            this.transformTranslateY = value;
            return this;
        }

        /**
         * Translate Z [range -10000..10000].
         */
        public Builder transformTranslateZ(Double value) {
            this.transformTranslateZ = value;
            return this;
        }

        /**
         * Vertical Field of View [range 1..180].
         */
        public Builder verticalFieldOfView(Double value) {
            this.verticalFieldOfView = value;
            return this;
        }

        /**
         * Builds the options.
         *
         * @return the built options
         */
        public CreateVRDigitalGlitchOptions build() {
            return new CreateVRDigitalGlitchOptions(this);
        }
    }
}
