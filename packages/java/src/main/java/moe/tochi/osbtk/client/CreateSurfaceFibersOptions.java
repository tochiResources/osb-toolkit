package moe.tochi.osbtk.client;

import moe.tochi.osbtk.model.Color4;
import java.util.List;
import java.util.Map;

/**
 * Request to create the `Surface Fibers` Simulation effect.
 */
public final class CreateSurfaceFibersOptions {
    /**
     * Constant Mass.
     */
    public final Boolean constantMass;
    /**
     * Density [range 0..10000].
     */
    public final Double density;
    /**
     * Brightness [range 0..4000].
     */
    public final Double hairColorBrightness;
    /**
     * Color Inheritance [range 0..100].
     */
    public final Double hairColorColorInheritance;
    /**
     * Color.
     */
    public final Color4 hairColorHairColor;
    /**
     * Opacity [range 0..100].
     */
    public final Double hairColorOpacity;
    /**
     * Add Noise [range 0..100].
     */
    public final Double hairfallMapAddNoise;
    /**
     * Map Layer.
     */
    public final Integer hairfallMapMapLayer;
    /**
     * Map Property (0: Length, 1: Thickness, 2: Density).
     */
    public final Long hairfallMapMapProperty;
    /**
     * Map Softness [range 0..1000].
     */
    public final Double hairfallMapMapSoftness;
    /**
     * Map Strength [range 0..100].
     */
    public final Double hairfallMapMapStrength;
    /**
     * Length [range 0..2000].
     */
    public final Double length;
    /**
     * Light Direction.
     */
    public final Double lightLightDirection;
    /**
     * Light Intensity [range 0..4000].
     */
    public final Double lightLightIntensity;
    /**
     * Random Seed [range 0..10000].
     */
    public final Double randomSeed;
    /**
     * Ambient [range 0..100].
     */
    public final Double shadingAmbient;
    /**
     * Diffuse [range 0..100].
     */
    public final Double shadingDiffuse;
    /**
     * Roughness [range 0..100].
     */
    public final Double shadingRoughness;
    /**
     * Specular [range 0..100].
     */
    public final Double shadingSpecular;
    /**
     * Thickness [range 0.05..20].
     */
    public final Double thickness;
    /**
     * Weight [range -10..10].
     */
    public final Double weight;

    private CreateSurfaceFibersOptions(Builder builder) {
        this.constantMass = builder.constantMass;
        this.density = builder.density;
        this.hairColorBrightness = builder.hairColorBrightness;
        this.hairColorColorInheritance = builder.hairColorColorInheritance;
        this.hairColorHairColor = builder.hairColorHairColor;
        this.hairColorOpacity = builder.hairColorOpacity;
        this.hairfallMapAddNoise = builder.hairfallMapAddNoise;
        this.hairfallMapMapLayer = builder.hairfallMapMapLayer;
        this.hairfallMapMapProperty = builder.hairfallMapMapProperty;
        this.hairfallMapMapSoftness = builder.hairfallMapMapSoftness;
        this.hairfallMapMapStrength = builder.hairfallMapMapStrength;
        this.length = builder.length;
        this.lightLightDirection = builder.lightLightDirection;
        this.lightLightIntensity = builder.lightLightIntensity;
        this.randomSeed = builder.randomSeed;
        this.shadingAmbient = builder.shadingAmbient;
        this.shadingDiffuse = builder.shadingDiffuse;
        this.shadingRoughness = builder.shadingRoughness;
        this.shadingSpecular = builder.shadingSpecular;
        this.thickness = builder.thickness;
        this.weight = builder.weight;
    }

    /**
     * Creates options for `CreateSurfaceFibersOptions` with positional values.
     */
    public CreateSurfaceFibersOptions() {
        this.constantMass = null;
        this.density = null;
        this.hairColorBrightness = null;
        this.hairColorColorInheritance = null;
        this.hairColorHairColor = null;
        this.hairColorOpacity = null;
        this.hairfallMapAddNoise = null;
        this.hairfallMapMapLayer = null;
        this.hairfallMapMapProperty = null;
        this.hairfallMapMapSoftness = null;
        this.hairfallMapMapStrength = null;
        this.length = null;
        this.lightLightDirection = null;
        this.lightLightIntensity = null;
        this.randomSeed = null;
        this.shadingAmbient = null;
        this.shadingDiffuse = null;
        this.shadingRoughness = null;
        this.shadingSpecular = null;
        this.thickness = null;
        this.weight = null;
    }

    /**
     * Creates options for `CreateSurfaceFibersOptions` with positional values.
     */
    public CreateSurfaceFibersOptions(Double length) {
        this.constantMass = null;
        this.density = null;
        this.hairColorBrightness = null;
        this.hairColorColorInheritance = null;
        this.hairColorHairColor = null;
        this.hairColorOpacity = null;
        this.hairfallMapAddNoise = null;
        this.hairfallMapMapLayer = null;
        this.hairfallMapMapProperty = null;
        this.hairfallMapMapSoftness = null;
        this.hairfallMapMapStrength = null;
        this.length = length;
        this.lightLightDirection = null;
        this.lightLightIntensity = null;
        this.randomSeed = null;
        this.shadingAmbient = null;
        this.shadingDiffuse = null;
        this.shadingRoughness = null;
        this.shadingSpecular = null;
        this.thickness = null;
        this.weight = null;
    }

    /**
     * Creates options for `CreateSurfaceFibersOptions` with positional values.
     */
    public CreateSurfaceFibersOptions(Double length, Double thickness) {
        this.constantMass = null;
        this.density = null;
        this.hairColorBrightness = null;
        this.hairColorColorInheritance = null;
        this.hairColorHairColor = null;
        this.hairColorOpacity = null;
        this.hairfallMapAddNoise = null;
        this.hairfallMapMapLayer = null;
        this.hairfallMapMapProperty = null;
        this.hairfallMapMapSoftness = null;
        this.hairfallMapMapStrength = null;
        this.length = length;
        this.lightLightDirection = null;
        this.lightLightIntensity = null;
        this.randomSeed = null;
        this.shadingAmbient = null;
        this.shadingDiffuse = null;
        this.shadingRoughness = null;
        this.shadingSpecular = null;
        this.thickness = thickness;
        this.weight = null;
    }

    /**
     * Creates options for `CreateSurfaceFibersOptions` with positional values.
     */
    public CreateSurfaceFibersOptions(Double length, Double thickness, Double weight) {
        this.constantMass = null;
        this.density = null;
        this.hairColorBrightness = null;
        this.hairColorColorInheritance = null;
        this.hairColorHairColor = null;
        this.hairColorOpacity = null;
        this.hairfallMapAddNoise = null;
        this.hairfallMapMapLayer = null;
        this.hairfallMapMapProperty = null;
        this.hairfallMapMapSoftness = null;
        this.hairfallMapMapStrength = null;
        this.length = length;
        this.lightLightDirection = null;
        this.lightLightIntensity = null;
        this.randomSeed = null;
        this.shadingAmbient = null;
        this.shadingDiffuse = null;
        this.shadingRoughness = null;
        this.shadingSpecular = null;
        this.thickness = thickness;
        this.weight = weight;
    }

    /**
     * Creates options for `CreateSurfaceFibersOptions` with positional values.
     */
    public CreateSurfaceFibersOptions(Double length, Double thickness, Double weight, Boolean constantMass) {
        this.constantMass = constantMass;
        this.density = null;
        this.hairColorBrightness = null;
        this.hairColorColorInheritance = null;
        this.hairColorHairColor = null;
        this.hairColorOpacity = null;
        this.hairfallMapAddNoise = null;
        this.hairfallMapMapLayer = null;
        this.hairfallMapMapProperty = null;
        this.hairfallMapMapSoftness = null;
        this.hairfallMapMapStrength = null;
        this.length = length;
        this.lightLightDirection = null;
        this.lightLightIntensity = null;
        this.randomSeed = null;
        this.shadingAmbient = null;
        this.shadingDiffuse = null;
        this.shadingRoughness = null;
        this.shadingSpecular = null;
        this.thickness = thickness;
        this.weight = weight;
    }

    /**
     * Creates options for `CreateSurfaceFibersOptions` with positional values.
     */
    public CreateSurfaceFibersOptions(Double length, Double thickness, Double weight, Boolean constantMass, Double density) {
        this.constantMass = constantMass;
        this.density = density;
        this.hairColorBrightness = null;
        this.hairColorColorInheritance = null;
        this.hairColorHairColor = null;
        this.hairColorOpacity = null;
        this.hairfallMapAddNoise = null;
        this.hairfallMapMapLayer = null;
        this.hairfallMapMapProperty = null;
        this.hairfallMapMapSoftness = null;
        this.hairfallMapMapStrength = null;
        this.length = length;
        this.lightLightDirection = null;
        this.lightLightIntensity = null;
        this.randomSeed = null;
        this.shadingAmbient = null;
        this.shadingDiffuse = null;
        this.shadingRoughness = null;
        this.shadingSpecular = null;
        this.thickness = thickness;
        this.weight = weight;
    }

    /**
     * Creates options for `CreateSurfaceFibersOptions` with positional values.
     */
    public CreateSurfaceFibersOptions(Double length, Double thickness, Double weight, Boolean constantMass, Double density, Double hairfallMapMapStrength) {
        this.constantMass = constantMass;
        this.density = density;
        this.hairColorBrightness = null;
        this.hairColorColorInheritance = null;
        this.hairColorHairColor = null;
        this.hairColorOpacity = null;
        this.hairfallMapAddNoise = null;
        this.hairfallMapMapLayer = null;
        this.hairfallMapMapProperty = null;
        this.hairfallMapMapSoftness = null;
        this.hairfallMapMapStrength = hairfallMapMapStrength;
        this.length = length;
        this.lightLightDirection = null;
        this.lightLightIntensity = null;
        this.randomSeed = null;
        this.shadingAmbient = null;
        this.shadingDiffuse = null;
        this.shadingRoughness = null;
        this.shadingSpecular = null;
        this.thickness = thickness;
        this.weight = weight;
    }

    /**
     * Creates options for `CreateSurfaceFibersOptions` with positional values.
     */
    public CreateSurfaceFibersOptions(Double length, Double thickness, Double weight, Boolean constantMass, Double density, Double hairfallMapMapStrength, Integer hairfallMapMapLayer) {
        this.constantMass = constantMass;
        this.density = density;
        this.hairColorBrightness = null;
        this.hairColorColorInheritance = null;
        this.hairColorHairColor = null;
        this.hairColorOpacity = null;
        this.hairfallMapAddNoise = null;
        this.hairfallMapMapLayer = hairfallMapMapLayer;
        this.hairfallMapMapProperty = null;
        this.hairfallMapMapSoftness = null;
        this.hairfallMapMapStrength = hairfallMapMapStrength;
        this.length = length;
        this.lightLightDirection = null;
        this.lightLightIntensity = null;
        this.randomSeed = null;
        this.shadingAmbient = null;
        this.shadingDiffuse = null;
        this.shadingRoughness = null;
        this.shadingSpecular = null;
        this.thickness = thickness;
        this.weight = weight;
    }

    /**
     * Creates options for `CreateSurfaceFibersOptions` with positional values.
     */
    public CreateSurfaceFibersOptions(Double length, Double thickness, Double weight, Boolean constantMass, Double density, Double hairfallMapMapStrength, Integer hairfallMapMapLayer, Long hairfallMapMapProperty) {
        this.constantMass = constantMass;
        this.density = density;
        this.hairColorBrightness = null;
        this.hairColorColorInheritance = null;
        this.hairColorHairColor = null;
        this.hairColorOpacity = null;
        this.hairfallMapAddNoise = null;
        this.hairfallMapMapLayer = hairfallMapMapLayer;
        this.hairfallMapMapProperty = hairfallMapMapProperty;
        this.hairfallMapMapSoftness = null;
        this.hairfallMapMapStrength = hairfallMapMapStrength;
        this.length = length;
        this.lightLightDirection = null;
        this.lightLightIntensity = null;
        this.randomSeed = null;
        this.shadingAmbient = null;
        this.shadingDiffuse = null;
        this.shadingRoughness = null;
        this.shadingSpecular = null;
        this.thickness = thickness;
        this.weight = weight;
    }

    /**
     * Creates options for `CreateSurfaceFibersOptions` with positional values.
     */
    public CreateSurfaceFibersOptions(Double length, Double thickness, Double weight, Boolean constantMass, Double density, Double hairfallMapMapStrength, Integer hairfallMapMapLayer, Long hairfallMapMapProperty, Double hairfallMapMapSoftness) {
        this.constantMass = constantMass;
        this.density = density;
        this.hairColorBrightness = null;
        this.hairColorColorInheritance = null;
        this.hairColorHairColor = null;
        this.hairColorOpacity = null;
        this.hairfallMapAddNoise = null;
        this.hairfallMapMapLayer = hairfallMapMapLayer;
        this.hairfallMapMapProperty = hairfallMapMapProperty;
        this.hairfallMapMapSoftness = hairfallMapMapSoftness;
        this.hairfallMapMapStrength = hairfallMapMapStrength;
        this.length = length;
        this.lightLightDirection = null;
        this.lightLightIntensity = null;
        this.randomSeed = null;
        this.shadingAmbient = null;
        this.shadingDiffuse = null;
        this.shadingRoughness = null;
        this.shadingSpecular = null;
        this.thickness = thickness;
        this.weight = weight;
    }

    /**
     * Creates options for `CreateSurfaceFibersOptions` with positional values.
     */
    public CreateSurfaceFibersOptions(Double length, Double thickness, Double weight, Boolean constantMass, Double density, Double hairfallMapMapStrength, Integer hairfallMapMapLayer, Long hairfallMapMapProperty, Double hairfallMapMapSoftness, Double hairfallMapAddNoise) {
        this.constantMass = constantMass;
        this.density = density;
        this.hairColorBrightness = null;
        this.hairColorColorInheritance = null;
        this.hairColorHairColor = null;
        this.hairColorOpacity = null;
        this.hairfallMapAddNoise = hairfallMapAddNoise;
        this.hairfallMapMapLayer = hairfallMapMapLayer;
        this.hairfallMapMapProperty = hairfallMapMapProperty;
        this.hairfallMapMapSoftness = hairfallMapMapSoftness;
        this.hairfallMapMapStrength = hairfallMapMapStrength;
        this.length = length;
        this.lightLightDirection = null;
        this.lightLightIntensity = null;
        this.randomSeed = null;
        this.shadingAmbient = null;
        this.shadingDiffuse = null;
        this.shadingRoughness = null;
        this.shadingSpecular = null;
        this.thickness = thickness;
        this.weight = weight;
    }

    /**
     * Creates options for `CreateSurfaceFibersOptions` with positional values.
     */
    public CreateSurfaceFibersOptions(Double length, Double thickness, Double weight, Boolean constantMass, Double density, Double hairfallMapMapStrength, Integer hairfallMapMapLayer, Long hairfallMapMapProperty, Double hairfallMapMapSoftness, Double hairfallMapAddNoise, Color4 hairColorHairColor) {
        this.constantMass = constantMass;
        this.density = density;
        this.hairColorBrightness = null;
        this.hairColorColorInheritance = null;
        this.hairColorHairColor = hairColorHairColor;
        this.hairColorOpacity = null;
        this.hairfallMapAddNoise = hairfallMapAddNoise;
        this.hairfallMapMapLayer = hairfallMapMapLayer;
        this.hairfallMapMapProperty = hairfallMapMapProperty;
        this.hairfallMapMapSoftness = hairfallMapMapSoftness;
        this.hairfallMapMapStrength = hairfallMapMapStrength;
        this.length = length;
        this.lightLightDirection = null;
        this.lightLightIntensity = null;
        this.randomSeed = null;
        this.shadingAmbient = null;
        this.shadingDiffuse = null;
        this.shadingRoughness = null;
        this.shadingSpecular = null;
        this.thickness = thickness;
        this.weight = weight;
    }

    /**
     * Creates options for `CreateSurfaceFibersOptions` with positional values.
     */
    public CreateSurfaceFibersOptions(Double length, Double thickness, Double weight, Boolean constantMass, Double density, Double hairfallMapMapStrength, Integer hairfallMapMapLayer, Long hairfallMapMapProperty, Double hairfallMapMapSoftness, Double hairfallMapAddNoise, Color4 hairColorHairColor, Double hairColorBrightness) {
        this.constantMass = constantMass;
        this.density = density;
        this.hairColorBrightness = hairColorBrightness;
        this.hairColorColorInheritance = null;
        this.hairColorHairColor = hairColorHairColor;
        this.hairColorOpacity = null;
        this.hairfallMapAddNoise = hairfallMapAddNoise;
        this.hairfallMapMapLayer = hairfallMapMapLayer;
        this.hairfallMapMapProperty = hairfallMapMapProperty;
        this.hairfallMapMapSoftness = hairfallMapMapSoftness;
        this.hairfallMapMapStrength = hairfallMapMapStrength;
        this.length = length;
        this.lightLightDirection = null;
        this.lightLightIntensity = null;
        this.randomSeed = null;
        this.shadingAmbient = null;
        this.shadingDiffuse = null;
        this.shadingRoughness = null;
        this.shadingSpecular = null;
        this.thickness = thickness;
        this.weight = weight;
    }

    /**
     * Creates options for `CreateSurfaceFibersOptions` with positional values.
     */
    public CreateSurfaceFibersOptions(Double length, Double thickness, Double weight, Boolean constantMass, Double density, Double hairfallMapMapStrength, Integer hairfallMapMapLayer, Long hairfallMapMapProperty, Double hairfallMapMapSoftness, Double hairfallMapAddNoise, Color4 hairColorHairColor, Double hairColorBrightness, Double hairColorOpacity) {
        this.constantMass = constantMass;
        this.density = density;
        this.hairColorBrightness = hairColorBrightness;
        this.hairColorColorInheritance = null;
        this.hairColorHairColor = hairColorHairColor;
        this.hairColorOpacity = hairColorOpacity;
        this.hairfallMapAddNoise = hairfallMapAddNoise;
        this.hairfallMapMapLayer = hairfallMapMapLayer;
        this.hairfallMapMapProperty = hairfallMapMapProperty;
        this.hairfallMapMapSoftness = hairfallMapMapSoftness;
        this.hairfallMapMapStrength = hairfallMapMapStrength;
        this.length = length;
        this.lightLightDirection = null;
        this.lightLightIntensity = null;
        this.randomSeed = null;
        this.shadingAmbient = null;
        this.shadingDiffuse = null;
        this.shadingRoughness = null;
        this.shadingSpecular = null;
        this.thickness = thickness;
        this.weight = weight;
    }

    /**
     * Creates options for `CreateSurfaceFibersOptions` with positional values.
     */
    public CreateSurfaceFibersOptions(Double length, Double thickness, Double weight, Boolean constantMass, Double density, Double hairfallMapMapStrength, Integer hairfallMapMapLayer, Long hairfallMapMapProperty, Double hairfallMapMapSoftness, Double hairfallMapAddNoise, Color4 hairColorHairColor, Double hairColorBrightness, Double hairColorOpacity, Double hairColorColorInheritance) {
        this.constantMass = constantMass;
        this.density = density;
        this.hairColorBrightness = hairColorBrightness;
        this.hairColorColorInheritance = hairColorColorInheritance;
        this.hairColorHairColor = hairColorHairColor;
        this.hairColorOpacity = hairColorOpacity;
        this.hairfallMapAddNoise = hairfallMapAddNoise;
        this.hairfallMapMapLayer = hairfallMapMapLayer;
        this.hairfallMapMapProperty = hairfallMapMapProperty;
        this.hairfallMapMapSoftness = hairfallMapMapSoftness;
        this.hairfallMapMapStrength = hairfallMapMapStrength;
        this.length = length;
        this.lightLightDirection = null;
        this.lightLightIntensity = null;
        this.randomSeed = null;
        this.shadingAmbient = null;
        this.shadingDiffuse = null;
        this.shadingRoughness = null;
        this.shadingSpecular = null;
        this.thickness = thickness;
        this.weight = weight;
    }

    /**
     * Creates options for `CreateSurfaceFibersOptions` with positional values.
     */
    public CreateSurfaceFibersOptions(Double length, Double thickness, Double weight, Boolean constantMass, Double density, Double hairfallMapMapStrength, Integer hairfallMapMapLayer, Long hairfallMapMapProperty, Double hairfallMapMapSoftness, Double hairfallMapAddNoise, Color4 hairColorHairColor, Double hairColorBrightness, Double hairColorOpacity, Double hairColorColorInheritance, Double lightLightIntensity) {
        this.constantMass = constantMass;
        this.density = density;
        this.hairColorBrightness = hairColorBrightness;
        this.hairColorColorInheritance = hairColorColorInheritance;
        this.hairColorHairColor = hairColorHairColor;
        this.hairColorOpacity = hairColorOpacity;
        this.hairfallMapAddNoise = hairfallMapAddNoise;
        this.hairfallMapMapLayer = hairfallMapMapLayer;
        this.hairfallMapMapProperty = hairfallMapMapProperty;
        this.hairfallMapMapSoftness = hairfallMapMapSoftness;
        this.hairfallMapMapStrength = hairfallMapMapStrength;
        this.length = length;
        this.lightLightDirection = null;
        this.lightLightIntensity = lightLightIntensity;
        this.randomSeed = null;
        this.shadingAmbient = null;
        this.shadingDiffuse = null;
        this.shadingRoughness = null;
        this.shadingSpecular = null;
        this.thickness = thickness;
        this.weight = weight;
    }

    /**
     * Creates options for `CreateSurfaceFibersOptions` with positional values.
     */
    public CreateSurfaceFibersOptions(Double length, Double thickness, Double weight, Boolean constantMass, Double density, Double hairfallMapMapStrength, Integer hairfallMapMapLayer, Long hairfallMapMapProperty, Double hairfallMapMapSoftness, Double hairfallMapAddNoise, Color4 hairColorHairColor, Double hairColorBrightness, Double hairColorOpacity, Double hairColorColorInheritance, Double lightLightIntensity, Double lightLightDirection) {
        this.constantMass = constantMass;
        this.density = density;
        this.hairColorBrightness = hairColorBrightness;
        this.hairColorColorInheritance = hairColorColorInheritance;
        this.hairColorHairColor = hairColorHairColor;
        this.hairColorOpacity = hairColorOpacity;
        this.hairfallMapAddNoise = hairfallMapAddNoise;
        this.hairfallMapMapLayer = hairfallMapMapLayer;
        this.hairfallMapMapProperty = hairfallMapMapProperty;
        this.hairfallMapMapSoftness = hairfallMapMapSoftness;
        this.hairfallMapMapStrength = hairfallMapMapStrength;
        this.length = length;
        this.lightLightDirection = lightLightDirection;
        this.lightLightIntensity = lightLightIntensity;
        this.randomSeed = null;
        this.shadingAmbient = null;
        this.shadingDiffuse = null;
        this.shadingRoughness = null;
        this.shadingSpecular = null;
        this.thickness = thickness;
        this.weight = weight;
    }

    /**
     * Creates options for `CreateSurfaceFibersOptions` with positional values.
     */
    public CreateSurfaceFibersOptions(Double length, Double thickness, Double weight, Boolean constantMass, Double density, Double hairfallMapMapStrength, Integer hairfallMapMapLayer, Long hairfallMapMapProperty, Double hairfallMapMapSoftness, Double hairfallMapAddNoise, Color4 hairColorHairColor, Double hairColorBrightness, Double hairColorOpacity, Double hairColorColorInheritance, Double lightLightIntensity, Double lightLightDirection, Double shadingAmbient) {
        this.constantMass = constantMass;
        this.density = density;
        this.hairColorBrightness = hairColorBrightness;
        this.hairColorColorInheritance = hairColorColorInheritance;
        this.hairColorHairColor = hairColorHairColor;
        this.hairColorOpacity = hairColorOpacity;
        this.hairfallMapAddNoise = hairfallMapAddNoise;
        this.hairfallMapMapLayer = hairfallMapMapLayer;
        this.hairfallMapMapProperty = hairfallMapMapProperty;
        this.hairfallMapMapSoftness = hairfallMapMapSoftness;
        this.hairfallMapMapStrength = hairfallMapMapStrength;
        this.length = length;
        this.lightLightDirection = lightLightDirection;
        this.lightLightIntensity = lightLightIntensity;
        this.randomSeed = null;
        this.shadingAmbient = shadingAmbient;
        this.shadingDiffuse = null;
        this.shadingRoughness = null;
        this.shadingSpecular = null;
        this.thickness = thickness;
        this.weight = weight;
    }

    /**
     * Creates options for `CreateSurfaceFibersOptions` with positional values.
     */
    public CreateSurfaceFibersOptions(Double length, Double thickness, Double weight, Boolean constantMass, Double density, Double hairfallMapMapStrength, Integer hairfallMapMapLayer, Long hairfallMapMapProperty, Double hairfallMapMapSoftness, Double hairfallMapAddNoise, Color4 hairColorHairColor, Double hairColorBrightness, Double hairColorOpacity, Double hairColorColorInheritance, Double lightLightIntensity, Double lightLightDirection, Double shadingAmbient, Double shadingDiffuse) {
        this.constantMass = constantMass;
        this.density = density;
        this.hairColorBrightness = hairColorBrightness;
        this.hairColorColorInheritance = hairColorColorInheritance;
        this.hairColorHairColor = hairColorHairColor;
        this.hairColorOpacity = hairColorOpacity;
        this.hairfallMapAddNoise = hairfallMapAddNoise;
        this.hairfallMapMapLayer = hairfallMapMapLayer;
        this.hairfallMapMapProperty = hairfallMapMapProperty;
        this.hairfallMapMapSoftness = hairfallMapMapSoftness;
        this.hairfallMapMapStrength = hairfallMapMapStrength;
        this.length = length;
        this.lightLightDirection = lightLightDirection;
        this.lightLightIntensity = lightLightIntensity;
        this.randomSeed = null;
        this.shadingAmbient = shadingAmbient;
        this.shadingDiffuse = shadingDiffuse;
        this.shadingRoughness = null;
        this.shadingSpecular = null;
        this.thickness = thickness;
        this.weight = weight;
    }

    /**
     * Creates options for `CreateSurfaceFibersOptions` with positional values.
     */
    public CreateSurfaceFibersOptions(Double length, Double thickness, Double weight, Boolean constantMass, Double density, Double hairfallMapMapStrength, Integer hairfallMapMapLayer, Long hairfallMapMapProperty, Double hairfallMapMapSoftness, Double hairfallMapAddNoise, Color4 hairColorHairColor, Double hairColorBrightness, Double hairColorOpacity, Double hairColorColorInheritance, Double lightLightIntensity, Double lightLightDirection, Double shadingAmbient, Double shadingDiffuse, Double shadingSpecular) {
        this.constantMass = constantMass;
        this.density = density;
        this.hairColorBrightness = hairColorBrightness;
        this.hairColorColorInheritance = hairColorColorInheritance;
        this.hairColorHairColor = hairColorHairColor;
        this.hairColorOpacity = hairColorOpacity;
        this.hairfallMapAddNoise = hairfallMapAddNoise;
        this.hairfallMapMapLayer = hairfallMapMapLayer;
        this.hairfallMapMapProperty = hairfallMapMapProperty;
        this.hairfallMapMapSoftness = hairfallMapMapSoftness;
        this.hairfallMapMapStrength = hairfallMapMapStrength;
        this.length = length;
        this.lightLightDirection = lightLightDirection;
        this.lightLightIntensity = lightLightIntensity;
        this.randomSeed = null;
        this.shadingAmbient = shadingAmbient;
        this.shadingDiffuse = shadingDiffuse;
        this.shadingRoughness = null;
        this.shadingSpecular = shadingSpecular;
        this.thickness = thickness;
        this.weight = weight;
    }

    /**
     * Creates options for `CreateSurfaceFibersOptions` with positional values.
     */
    public CreateSurfaceFibersOptions(Double length, Double thickness, Double weight, Boolean constantMass, Double density, Double hairfallMapMapStrength, Integer hairfallMapMapLayer, Long hairfallMapMapProperty, Double hairfallMapMapSoftness, Double hairfallMapAddNoise, Color4 hairColorHairColor, Double hairColorBrightness, Double hairColorOpacity, Double hairColorColorInheritance, Double lightLightIntensity, Double lightLightDirection, Double shadingAmbient, Double shadingDiffuse, Double shadingSpecular, Double shadingRoughness) {
        this.constantMass = constantMass;
        this.density = density;
        this.hairColorBrightness = hairColorBrightness;
        this.hairColorColorInheritance = hairColorColorInheritance;
        this.hairColorHairColor = hairColorHairColor;
        this.hairColorOpacity = hairColorOpacity;
        this.hairfallMapAddNoise = hairfallMapAddNoise;
        this.hairfallMapMapLayer = hairfallMapMapLayer;
        this.hairfallMapMapProperty = hairfallMapMapProperty;
        this.hairfallMapMapSoftness = hairfallMapMapSoftness;
        this.hairfallMapMapStrength = hairfallMapMapStrength;
        this.length = length;
        this.lightLightDirection = lightLightDirection;
        this.lightLightIntensity = lightLightIntensity;
        this.randomSeed = null;
        this.shadingAmbient = shadingAmbient;
        this.shadingDiffuse = shadingDiffuse;
        this.shadingRoughness = shadingRoughness;
        this.shadingSpecular = shadingSpecular;
        this.thickness = thickness;
        this.weight = weight;
    }

    /**
     * Creates options for `CreateSurfaceFibersOptions` with positional values.
     */
    public CreateSurfaceFibersOptions(Double length, Double thickness, Double weight, Boolean constantMass, Double density, Double hairfallMapMapStrength, Integer hairfallMapMapLayer, Long hairfallMapMapProperty, Double hairfallMapMapSoftness, Double hairfallMapAddNoise, Color4 hairColorHairColor, Double hairColorBrightness, Double hairColorOpacity, Double hairColorColorInheritance, Double lightLightIntensity, Double lightLightDirection, Double shadingAmbient, Double shadingDiffuse, Double shadingSpecular, Double shadingRoughness, Double randomSeed) {
        this.constantMass = constantMass;
        this.density = density;
        this.hairColorBrightness = hairColorBrightness;
        this.hairColorColorInheritance = hairColorColorInheritance;
        this.hairColorHairColor = hairColorHairColor;
        this.hairColorOpacity = hairColorOpacity;
        this.hairfallMapAddNoise = hairfallMapAddNoise;
        this.hairfallMapMapLayer = hairfallMapMapLayer;
        this.hairfallMapMapProperty = hairfallMapMapProperty;
        this.hairfallMapMapSoftness = hairfallMapMapSoftness;
        this.hairfallMapMapStrength = hairfallMapMapStrength;
        this.length = length;
        this.lightLightDirection = lightLightDirection;
        this.lightLightIntensity = lightLightIntensity;
        this.randomSeed = randomSeed;
        this.shadingAmbient = shadingAmbient;
        this.shadingDiffuse = shadingDiffuse;
        this.shadingRoughness = shadingRoughness;
        this.shadingSpecular = shadingSpecular;
        this.thickness = thickness;
        this.weight = weight;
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
     * Builder for {@link CreateSurfaceFibersOptions}.
     */
    public static final class Builder {
        private Boolean constantMass;
        private Double density;
        private Double hairColorBrightness;
        private Double hairColorColorInheritance;
        private Color4 hairColorHairColor;
        private Double hairColorOpacity;
        private Double hairfallMapAddNoise;
        private Integer hairfallMapMapLayer;
        private Long hairfallMapMapProperty;
        private Double hairfallMapMapSoftness;
        private Double hairfallMapMapStrength;
        private Double length;
        private Double lightLightDirection;
        private Double lightLightIntensity;
        private Double randomSeed;
        private Double shadingAmbient;
        private Double shadingDiffuse;
        private Double shadingRoughness;
        private Double shadingSpecular;
        private Double thickness;
        private Double weight;

        /**
         * Constant Mass.
         */
        public Builder constantMass(Boolean value) {
            this.constantMass = value;
            return this;
        }

        /**
         * Density [range 0..10000].
         */
        public Builder density(Double value) {
            this.density = value;
            return this;
        }

        /**
         * Brightness [range 0..4000].
         */
        public Builder hairColorBrightness(Double value) {
            this.hairColorBrightness = value;
            return this;
        }

        /**
         * Color Inheritance [range 0..100].
         */
        public Builder hairColorColorInheritance(Double value) {
            this.hairColorColorInheritance = value;
            return this;
        }

        /**
         * Color.
         */
        public Builder hairColorHairColor(Color4 value) {
            this.hairColorHairColor = value;
            return this;
        }

        /**
         * Opacity [range 0..100].
         */
        public Builder hairColorOpacity(Double value) {
            this.hairColorOpacity = value;
            return this;
        }

        /**
         * Add Noise [range 0..100].
         */
        public Builder hairfallMapAddNoise(Double value) {
            this.hairfallMapAddNoise = value;
            return this;
        }

        /**
         * Map Layer.
         */
        public Builder hairfallMapMapLayer(Integer value) {
            this.hairfallMapMapLayer = value;
            return this;
        }

        /**
         * Map Property (0: Length, 1: Thickness, 2: Density).
         */
        public Builder hairfallMapMapProperty(Long value) {
            this.hairfallMapMapProperty = value;
            return this;
        }

        /**
         * Map Softness [range 0..1000].
         */
        public Builder hairfallMapMapSoftness(Double value) {
            this.hairfallMapMapSoftness = value;
            return this;
        }

        /**
         * Map Strength [range 0..100].
         */
        public Builder hairfallMapMapStrength(Double value) {
            this.hairfallMapMapStrength = value;
            return this;
        }

        /**
         * Length [range 0..2000].
         */
        public Builder length(Double value) {
            this.length = value;
            return this;
        }

        /**
         * Light Direction.
         */
        public Builder lightLightDirection(Double value) {
            this.lightLightDirection = value;
            return this;
        }

        /**
         * Light Intensity [range 0..4000].
         */
        public Builder lightLightIntensity(Double value) {
            this.lightLightIntensity = value;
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
         * Ambient [range 0..100].
         */
        public Builder shadingAmbient(Double value) {
            this.shadingAmbient = value;
            return this;
        }

        /**
         * Diffuse [range 0..100].
         */
        public Builder shadingDiffuse(Double value) {
            this.shadingDiffuse = value;
            return this;
        }

        /**
         * Roughness [range 0..100].
         */
        public Builder shadingRoughness(Double value) {
            this.shadingRoughness = value;
            return this;
        }

        /**
         * Specular [range 0..100].
         */
        public Builder shadingSpecular(Double value) {
            this.shadingSpecular = value;
            return this;
        }

        /**
         * Thickness [range 0.05..20].
         */
        public Builder thickness(Double value) {
            this.thickness = value;
            return this;
        }

        /**
         * Weight [range -10..10].
         */
        public Builder weight(Double value) {
            this.weight = value;
            return this;
        }

        /**
         * Builds the options.
         *
         * @return the built options
         */
        public CreateSurfaceFibersOptions build() {
            return new CreateSurfaceFibersOptions(this);
        }
    }
}
