package moe.tochi.osbtk.client;

import moe.tochi.osbtk.model.Color4;
import moe.tochi.osbtk.model.Vector2;
import java.util.List;
import java.util.Map;

/**
 * Request to create the `Liquid Particles` Simulation effect.
 */
public final class CreateLiquidParticlesOptions {
    /**
     * Animation (0: Explosive, 1: Direction Axis, 2: Cone Axis, 3: Viscouse, 4: Twirly, 5: Vortex, 6: Fire, 7: Jet Sideways, 8: Fractal Omni, 9: Fractal Uni).
     */
    public final Long animation;
    /**
     * Birth Rate [range 0..20].
     */
    public final Double birthRate;
    /**
     * Blob Birth Size [range 0..10].
     */
    public final Double blobBirthSize;
    /**
     * Blob Death Size [range 0..10].
     */
    public final Double blobDeathSize;
    /**
     * Blob Influence [range 0..400].
     */
    public final Double blobInfluence;
    /**
     * Direction.
     */
    public final Double direction;
    /**
     * Extra [range 0..10].
     */
    public final Double extra;
    /**
     * Gravity [range -20..20].
     */
    public final Double gravity;
    /**
     * Influence Map (0: Constant Blobs, 1: Blob In, 2: Blob Out, 3: Blob In & Out).
     */
    public final Long influenceMap;
    /**
     * Light Color.
     */
    public final Color4 lightLightColor;
    /**
     * Light Direction.
     */
    public final Double lightLightDirection;
    /**
     * Light Height [range -100..100].
     */
    public final Double lightLightHeight;
    /**
     * Light Intensity [range 0..400].
     */
    public final Double lightLightIntensity;
    /**
     * Light Position.
     */
    public final Vector2 lightLightPosition;
    /**
     * Light Type (0: Distant Light, 1: Point Light).
     */
    public final Long lightLightType;
    /**
     * Using (0: Effect Light, 1: Comp Lights).
     */
    public final Long lightUsing;
    /**
     * Longevity (sec) [range 0..100].
     */
    public final Double longevity;
    /**
     * Producer.
     */
    public final Vector2 producer;
    /**
     * Radius X [range 0..2000].
     */
    public final Double radiusX;
    /**
     * Radius Y [range 0..2000].
     */
    public final Double radiusY;
    /**
     * Resistance [range 0..20].
     */
    public final Double resistance;
    /**
     * Ambient [range -200..200].
     */
    public final Double shadingAmbient;
    /**
     * Diffuse [range 0..200].
     */
    public final Double shadingDiffuse;
    /**
     * Material Opacity [range 0..100].
     */
    public final Double shadingMaterialOpacity;
    /**
     * Metal [range 0..100].
     */
    public final Double shadingMetal;
    /**
     * Roughness [range 0.001..1].
     */
    public final Double shadingRoughness;
    /**
     * Specular [range 0..200].
     */
    public final Double shadingSpecular;
    /**
     * Velocity [range -20..20].
     */
    public final Double velocity;

    private CreateLiquidParticlesOptions(Builder builder) {
        this.animation = builder.animation;
        this.birthRate = builder.birthRate;
        this.blobBirthSize = builder.blobBirthSize;
        this.blobDeathSize = builder.blobDeathSize;
        this.blobInfluence = builder.blobInfluence;
        this.direction = builder.direction;
        this.extra = builder.extra;
        this.gravity = builder.gravity;
        this.influenceMap = builder.influenceMap;
        this.lightLightColor = builder.lightLightColor;
        this.lightLightDirection = builder.lightLightDirection;
        this.lightLightHeight = builder.lightLightHeight;
        this.lightLightIntensity = builder.lightLightIntensity;
        this.lightLightPosition = builder.lightLightPosition;
        this.lightLightType = builder.lightLightType;
        this.lightUsing = builder.lightUsing;
        this.longevity = builder.longevity;
        this.producer = builder.producer;
        this.radiusX = builder.radiusX;
        this.radiusY = builder.radiusY;
        this.resistance = builder.resistance;
        this.shadingAmbient = builder.shadingAmbient;
        this.shadingDiffuse = builder.shadingDiffuse;
        this.shadingMaterialOpacity = builder.shadingMaterialOpacity;
        this.shadingMetal = builder.shadingMetal;
        this.shadingRoughness = builder.shadingRoughness;
        this.shadingSpecular = builder.shadingSpecular;
        this.velocity = builder.velocity;
    }

    /**
     * Creates options for `CreateLiquidParticlesOptions` with positional values.
     */
    public CreateLiquidParticlesOptions() {
        this.animation = null;
        this.birthRate = null;
        this.blobBirthSize = null;
        this.blobDeathSize = null;
        this.blobInfluence = null;
        this.direction = null;
        this.extra = null;
        this.gravity = null;
        this.influenceMap = null;
        this.lightLightColor = null;
        this.lightLightDirection = null;
        this.lightLightHeight = null;
        this.lightLightIntensity = null;
        this.lightLightPosition = null;
        this.lightLightType = null;
        this.lightUsing = null;
        this.longevity = null;
        this.producer = null;
        this.radiusX = null;
        this.radiusY = null;
        this.resistance = null;
        this.shadingAmbient = null;
        this.shadingDiffuse = null;
        this.shadingMaterialOpacity = null;
        this.shadingMetal = null;
        this.shadingRoughness = null;
        this.shadingSpecular = null;
        this.velocity = null;
    }

    /**
     * Creates options for `CreateLiquidParticlesOptions` with positional values.
     */
    public CreateLiquidParticlesOptions(Double radiusX) {
        this.animation = null;
        this.birthRate = null;
        this.blobBirthSize = null;
        this.blobDeathSize = null;
        this.blobInfluence = null;
        this.direction = null;
        this.extra = null;
        this.gravity = null;
        this.influenceMap = null;
        this.lightLightColor = null;
        this.lightLightDirection = null;
        this.lightLightHeight = null;
        this.lightLightIntensity = null;
        this.lightLightPosition = null;
        this.lightLightType = null;
        this.lightUsing = null;
        this.longevity = null;
        this.producer = null;
        this.radiusX = radiusX;
        this.radiusY = null;
        this.resistance = null;
        this.shadingAmbient = null;
        this.shadingDiffuse = null;
        this.shadingMaterialOpacity = null;
        this.shadingMetal = null;
        this.shadingRoughness = null;
        this.shadingSpecular = null;
        this.velocity = null;
    }

    /**
     * Creates options for `CreateLiquidParticlesOptions` with positional values.
     */
    public CreateLiquidParticlesOptions(Double radiusX, Double radiusY) {
        this.animation = null;
        this.birthRate = null;
        this.blobBirthSize = null;
        this.blobDeathSize = null;
        this.blobInfluence = null;
        this.direction = null;
        this.extra = null;
        this.gravity = null;
        this.influenceMap = null;
        this.lightLightColor = null;
        this.lightLightDirection = null;
        this.lightLightHeight = null;
        this.lightLightIntensity = null;
        this.lightLightPosition = null;
        this.lightLightType = null;
        this.lightUsing = null;
        this.longevity = null;
        this.producer = null;
        this.radiusX = radiusX;
        this.radiusY = radiusY;
        this.resistance = null;
        this.shadingAmbient = null;
        this.shadingDiffuse = null;
        this.shadingMaterialOpacity = null;
        this.shadingMetal = null;
        this.shadingRoughness = null;
        this.shadingSpecular = null;
        this.velocity = null;
    }

    /**
     * Creates options for `CreateLiquidParticlesOptions` with positional values.
     */
    public CreateLiquidParticlesOptions(Double radiusX, Double radiusY, Vector2 producer) {
        this.animation = null;
        this.birthRate = null;
        this.blobBirthSize = null;
        this.blobDeathSize = null;
        this.blobInfluence = null;
        this.direction = null;
        this.extra = null;
        this.gravity = null;
        this.influenceMap = null;
        this.lightLightColor = null;
        this.lightLightDirection = null;
        this.lightLightHeight = null;
        this.lightLightIntensity = null;
        this.lightLightPosition = null;
        this.lightLightType = null;
        this.lightUsing = null;
        this.longevity = null;
        this.producer = producer;
        this.radiusX = radiusX;
        this.radiusY = radiusY;
        this.resistance = null;
        this.shadingAmbient = null;
        this.shadingDiffuse = null;
        this.shadingMaterialOpacity = null;
        this.shadingMetal = null;
        this.shadingRoughness = null;
        this.shadingSpecular = null;
        this.velocity = null;
    }

    /**
     * Creates options for `CreateLiquidParticlesOptions` with positional values.
     */
    public CreateLiquidParticlesOptions(Double radiusX, Double radiusY, Vector2 producer, Double direction) {
        this.animation = null;
        this.birthRate = null;
        this.blobBirthSize = null;
        this.blobDeathSize = null;
        this.blobInfluence = null;
        this.direction = direction;
        this.extra = null;
        this.gravity = null;
        this.influenceMap = null;
        this.lightLightColor = null;
        this.lightLightDirection = null;
        this.lightLightHeight = null;
        this.lightLightIntensity = null;
        this.lightLightPosition = null;
        this.lightLightType = null;
        this.lightUsing = null;
        this.longevity = null;
        this.producer = producer;
        this.radiusX = radiusX;
        this.radiusY = radiusY;
        this.resistance = null;
        this.shadingAmbient = null;
        this.shadingDiffuse = null;
        this.shadingMaterialOpacity = null;
        this.shadingMetal = null;
        this.shadingRoughness = null;
        this.shadingSpecular = null;
        this.velocity = null;
    }

    /**
     * Creates options for `CreateLiquidParticlesOptions` with positional values.
     */
    public CreateLiquidParticlesOptions(Double radiusX, Double radiusY, Vector2 producer, Double direction, Double velocity) {
        this.animation = null;
        this.birthRate = null;
        this.blobBirthSize = null;
        this.blobDeathSize = null;
        this.blobInfluence = null;
        this.direction = direction;
        this.extra = null;
        this.gravity = null;
        this.influenceMap = null;
        this.lightLightColor = null;
        this.lightLightDirection = null;
        this.lightLightHeight = null;
        this.lightLightIntensity = null;
        this.lightLightPosition = null;
        this.lightLightType = null;
        this.lightUsing = null;
        this.longevity = null;
        this.producer = producer;
        this.radiusX = radiusX;
        this.radiusY = radiusY;
        this.resistance = null;
        this.shadingAmbient = null;
        this.shadingDiffuse = null;
        this.shadingMaterialOpacity = null;
        this.shadingMetal = null;
        this.shadingRoughness = null;
        this.shadingSpecular = null;
        this.velocity = velocity;
    }

    /**
     * Creates options for `CreateLiquidParticlesOptions` with positional values.
     */
    public CreateLiquidParticlesOptions(Double radiusX, Double radiusY, Vector2 producer, Double direction, Double velocity, Double birthRate) {
        this.animation = null;
        this.birthRate = birthRate;
        this.blobBirthSize = null;
        this.blobDeathSize = null;
        this.blobInfluence = null;
        this.direction = direction;
        this.extra = null;
        this.gravity = null;
        this.influenceMap = null;
        this.lightLightColor = null;
        this.lightLightDirection = null;
        this.lightLightHeight = null;
        this.lightLightIntensity = null;
        this.lightLightPosition = null;
        this.lightLightType = null;
        this.lightUsing = null;
        this.longevity = null;
        this.producer = producer;
        this.radiusX = radiusX;
        this.radiusY = radiusY;
        this.resistance = null;
        this.shadingAmbient = null;
        this.shadingDiffuse = null;
        this.shadingMaterialOpacity = null;
        this.shadingMetal = null;
        this.shadingRoughness = null;
        this.shadingSpecular = null;
        this.velocity = velocity;
    }

    /**
     * Creates options for `CreateLiquidParticlesOptions` with positional values.
     */
    public CreateLiquidParticlesOptions(Double radiusX, Double radiusY, Vector2 producer, Double direction, Double velocity, Double birthRate, Double longevity) {
        this.animation = null;
        this.birthRate = birthRate;
        this.blobBirthSize = null;
        this.blobDeathSize = null;
        this.blobInfluence = null;
        this.direction = direction;
        this.extra = null;
        this.gravity = null;
        this.influenceMap = null;
        this.lightLightColor = null;
        this.lightLightDirection = null;
        this.lightLightHeight = null;
        this.lightLightIntensity = null;
        this.lightLightPosition = null;
        this.lightLightType = null;
        this.lightUsing = null;
        this.longevity = longevity;
        this.producer = producer;
        this.radiusX = radiusX;
        this.radiusY = radiusY;
        this.resistance = null;
        this.shadingAmbient = null;
        this.shadingDiffuse = null;
        this.shadingMaterialOpacity = null;
        this.shadingMetal = null;
        this.shadingRoughness = null;
        this.shadingSpecular = null;
        this.velocity = velocity;
    }

    /**
     * Creates options for `CreateLiquidParticlesOptions` with positional values.
     */
    public CreateLiquidParticlesOptions(Double radiusX, Double radiusY, Vector2 producer, Double direction, Double velocity, Double birthRate, Double longevity, Double gravity) {
        this.animation = null;
        this.birthRate = birthRate;
        this.blobBirthSize = null;
        this.blobDeathSize = null;
        this.blobInfluence = null;
        this.direction = direction;
        this.extra = null;
        this.gravity = gravity;
        this.influenceMap = null;
        this.lightLightColor = null;
        this.lightLightDirection = null;
        this.lightLightHeight = null;
        this.lightLightIntensity = null;
        this.lightLightPosition = null;
        this.lightLightType = null;
        this.lightUsing = null;
        this.longevity = longevity;
        this.producer = producer;
        this.radiusX = radiusX;
        this.radiusY = radiusY;
        this.resistance = null;
        this.shadingAmbient = null;
        this.shadingDiffuse = null;
        this.shadingMaterialOpacity = null;
        this.shadingMetal = null;
        this.shadingRoughness = null;
        this.shadingSpecular = null;
        this.velocity = velocity;
    }

    /**
     * Creates options for `CreateLiquidParticlesOptions` with positional values.
     */
    public CreateLiquidParticlesOptions(Double radiusX, Double radiusY, Vector2 producer, Double direction, Double velocity, Double birthRate, Double longevity, Double gravity, Double resistance) {
        this.animation = null;
        this.birthRate = birthRate;
        this.blobBirthSize = null;
        this.blobDeathSize = null;
        this.blobInfluence = null;
        this.direction = direction;
        this.extra = null;
        this.gravity = gravity;
        this.influenceMap = null;
        this.lightLightColor = null;
        this.lightLightDirection = null;
        this.lightLightHeight = null;
        this.lightLightIntensity = null;
        this.lightLightPosition = null;
        this.lightLightType = null;
        this.lightUsing = null;
        this.longevity = longevity;
        this.producer = producer;
        this.radiusX = radiusX;
        this.radiusY = radiusY;
        this.resistance = resistance;
        this.shadingAmbient = null;
        this.shadingDiffuse = null;
        this.shadingMaterialOpacity = null;
        this.shadingMetal = null;
        this.shadingRoughness = null;
        this.shadingSpecular = null;
        this.velocity = velocity;
    }

    /**
     * Creates options for `CreateLiquidParticlesOptions` with positional values.
     */
    public CreateLiquidParticlesOptions(Double radiusX, Double radiusY, Vector2 producer, Double direction, Double velocity, Double birthRate, Double longevity, Double gravity, Double resistance, Double extra) {
        this.animation = null;
        this.birthRate = birthRate;
        this.blobBirthSize = null;
        this.blobDeathSize = null;
        this.blobInfluence = null;
        this.direction = direction;
        this.extra = extra;
        this.gravity = gravity;
        this.influenceMap = null;
        this.lightLightColor = null;
        this.lightLightDirection = null;
        this.lightLightHeight = null;
        this.lightLightIntensity = null;
        this.lightLightPosition = null;
        this.lightLightType = null;
        this.lightUsing = null;
        this.longevity = longevity;
        this.producer = producer;
        this.radiusX = radiusX;
        this.radiusY = radiusY;
        this.resistance = resistance;
        this.shadingAmbient = null;
        this.shadingDiffuse = null;
        this.shadingMaterialOpacity = null;
        this.shadingMetal = null;
        this.shadingRoughness = null;
        this.shadingSpecular = null;
        this.velocity = velocity;
    }

    /**
     * Creates options for `CreateLiquidParticlesOptions` with positional values.
     */
    public CreateLiquidParticlesOptions(Double radiusX, Double radiusY, Vector2 producer, Double direction, Double velocity, Double birthRate, Double longevity, Double gravity, Double resistance, Double extra, Long animation) {
        this.animation = animation;
        this.birthRate = birthRate;
        this.blobBirthSize = null;
        this.blobDeathSize = null;
        this.blobInfluence = null;
        this.direction = direction;
        this.extra = extra;
        this.gravity = gravity;
        this.influenceMap = null;
        this.lightLightColor = null;
        this.lightLightDirection = null;
        this.lightLightHeight = null;
        this.lightLightIntensity = null;
        this.lightLightPosition = null;
        this.lightLightType = null;
        this.lightUsing = null;
        this.longevity = longevity;
        this.producer = producer;
        this.radiusX = radiusX;
        this.radiusY = radiusY;
        this.resistance = resistance;
        this.shadingAmbient = null;
        this.shadingDiffuse = null;
        this.shadingMaterialOpacity = null;
        this.shadingMetal = null;
        this.shadingRoughness = null;
        this.shadingSpecular = null;
        this.velocity = velocity;
    }

    /**
     * Creates options for `CreateLiquidParticlesOptions` with positional values.
     */
    public CreateLiquidParticlesOptions(Double radiusX, Double radiusY, Vector2 producer, Double direction, Double velocity, Double birthRate, Double longevity, Double gravity, Double resistance, Double extra, Long animation, Double blobInfluence) {
        this.animation = animation;
        this.birthRate = birthRate;
        this.blobBirthSize = null;
        this.blobDeathSize = null;
        this.blobInfluence = blobInfluence;
        this.direction = direction;
        this.extra = extra;
        this.gravity = gravity;
        this.influenceMap = null;
        this.lightLightColor = null;
        this.lightLightDirection = null;
        this.lightLightHeight = null;
        this.lightLightIntensity = null;
        this.lightLightPosition = null;
        this.lightLightType = null;
        this.lightUsing = null;
        this.longevity = longevity;
        this.producer = producer;
        this.radiusX = radiusX;
        this.radiusY = radiusY;
        this.resistance = resistance;
        this.shadingAmbient = null;
        this.shadingDiffuse = null;
        this.shadingMaterialOpacity = null;
        this.shadingMetal = null;
        this.shadingRoughness = null;
        this.shadingSpecular = null;
        this.velocity = velocity;
    }

    /**
     * Creates options for `CreateLiquidParticlesOptions` with positional values.
     */
    public CreateLiquidParticlesOptions(Double radiusX, Double radiusY, Vector2 producer, Double direction, Double velocity, Double birthRate, Double longevity, Double gravity, Double resistance, Double extra, Long animation, Double blobInfluence, Long influenceMap) {
        this.animation = animation;
        this.birthRate = birthRate;
        this.blobBirthSize = null;
        this.blobDeathSize = null;
        this.blobInfluence = blobInfluence;
        this.direction = direction;
        this.extra = extra;
        this.gravity = gravity;
        this.influenceMap = influenceMap;
        this.lightLightColor = null;
        this.lightLightDirection = null;
        this.lightLightHeight = null;
        this.lightLightIntensity = null;
        this.lightLightPosition = null;
        this.lightLightType = null;
        this.lightUsing = null;
        this.longevity = longevity;
        this.producer = producer;
        this.radiusX = radiusX;
        this.radiusY = radiusY;
        this.resistance = resistance;
        this.shadingAmbient = null;
        this.shadingDiffuse = null;
        this.shadingMaterialOpacity = null;
        this.shadingMetal = null;
        this.shadingRoughness = null;
        this.shadingSpecular = null;
        this.velocity = velocity;
    }

    /**
     * Creates options for `CreateLiquidParticlesOptions` with positional values.
     */
    public CreateLiquidParticlesOptions(Double radiusX, Double radiusY, Vector2 producer, Double direction, Double velocity, Double birthRate, Double longevity, Double gravity, Double resistance, Double extra, Long animation, Double blobInfluence, Long influenceMap, Double blobBirthSize) {
        this.animation = animation;
        this.birthRate = birthRate;
        this.blobBirthSize = blobBirthSize;
        this.blobDeathSize = null;
        this.blobInfluence = blobInfluence;
        this.direction = direction;
        this.extra = extra;
        this.gravity = gravity;
        this.influenceMap = influenceMap;
        this.lightLightColor = null;
        this.lightLightDirection = null;
        this.lightLightHeight = null;
        this.lightLightIntensity = null;
        this.lightLightPosition = null;
        this.lightLightType = null;
        this.lightUsing = null;
        this.longevity = longevity;
        this.producer = producer;
        this.radiusX = radiusX;
        this.radiusY = radiusY;
        this.resistance = resistance;
        this.shadingAmbient = null;
        this.shadingDiffuse = null;
        this.shadingMaterialOpacity = null;
        this.shadingMetal = null;
        this.shadingRoughness = null;
        this.shadingSpecular = null;
        this.velocity = velocity;
    }

    /**
     * Creates options for `CreateLiquidParticlesOptions` with positional values.
     */
    public CreateLiquidParticlesOptions(Double radiusX, Double radiusY, Vector2 producer, Double direction, Double velocity, Double birthRate, Double longevity, Double gravity, Double resistance, Double extra, Long animation, Double blobInfluence, Long influenceMap, Double blobBirthSize, Double blobDeathSize) {
        this.animation = animation;
        this.birthRate = birthRate;
        this.blobBirthSize = blobBirthSize;
        this.blobDeathSize = blobDeathSize;
        this.blobInfluence = blobInfluence;
        this.direction = direction;
        this.extra = extra;
        this.gravity = gravity;
        this.influenceMap = influenceMap;
        this.lightLightColor = null;
        this.lightLightDirection = null;
        this.lightLightHeight = null;
        this.lightLightIntensity = null;
        this.lightLightPosition = null;
        this.lightLightType = null;
        this.lightUsing = null;
        this.longevity = longevity;
        this.producer = producer;
        this.radiusX = radiusX;
        this.radiusY = radiusY;
        this.resistance = resistance;
        this.shadingAmbient = null;
        this.shadingDiffuse = null;
        this.shadingMaterialOpacity = null;
        this.shadingMetal = null;
        this.shadingRoughness = null;
        this.shadingSpecular = null;
        this.velocity = velocity;
    }

    /**
     * Creates options for `CreateLiquidParticlesOptions` with positional values.
     */
    public CreateLiquidParticlesOptions(Double radiusX, Double radiusY, Vector2 producer, Double direction, Double velocity, Double birthRate, Double longevity, Double gravity, Double resistance, Double extra, Long animation, Double blobInfluence, Long influenceMap, Double blobBirthSize, Double blobDeathSize, Long lightUsing) {
        this.animation = animation;
        this.birthRate = birthRate;
        this.blobBirthSize = blobBirthSize;
        this.blobDeathSize = blobDeathSize;
        this.blobInfluence = blobInfluence;
        this.direction = direction;
        this.extra = extra;
        this.gravity = gravity;
        this.influenceMap = influenceMap;
        this.lightLightColor = null;
        this.lightLightDirection = null;
        this.lightLightHeight = null;
        this.lightLightIntensity = null;
        this.lightLightPosition = null;
        this.lightLightType = null;
        this.lightUsing = lightUsing;
        this.longevity = longevity;
        this.producer = producer;
        this.radiusX = radiusX;
        this.radiusY = radiusY;
        this.resistance = resistance;
        this.shadingAmbient = null;
        this.shadingDiffuse = null;
        this.shadingMaterialOpacity = null;
        this.shadingMetal = null;
        this.shadingRoughness = null;
        this.shadingSpecular = null;
        this.velocity = velocity;
    }

    /**
     * Creates options for `CreateLiquidParticlesOptions` with positional values.
     */
    public CreateLiquidParticlesOptions(Double radiusX, Double radiusY, Vector2 producer, Double direction, Double velocity, Double birthRate, Double longevity, Double gravity, Double resistance, Double extra, Long animation, Double blobInfluence, Long influenceMap, Double blobBirthSize, Double blobDeathSize, Long lightUsing, Double lightLightIntensity) {
        this.animation = animation;
        this.birthRate = birthRate;
        this.blobBirthSize = blobBirthSize;
        this.blobDeathSize = blobDeathSize;
        this.blobInfluence = blobInfluence;
        this.direction = direction;
        this.extra = extra;
        this.gravity = gravity;
        this.influenceMap = influenceMap;
        this.lightLightColor = null;
        this.lightLightDirection = null;
        this.lightLightHeight = null;
        this.lightLightIntensity = lightLightIntensity;
        this.lightLightPosition = null;
        this.lightLightType = null;
        this.lightUsing = lightUsing;
        this.longevity = longevity;
        this.producer = producer;
        this.radiusX = radiusX;
        this.radiusY = radiusY;
        this.resistance = resistance;
        this.shadingAmbient = null;
        this.shadingDiffuse = null;
        this.shadingMaterialOpacity = null;
        this.shadingMetal = null;
        this.shadingRoughness = null;
        this.shadingSpecular = null;
        this.velocity = velocity;
    }

    /**
     * Creates options for `CreateLiquidParticlesOptions` with positional values.
     */
    public CreateLiquidParticlesOptions(Double radiusX, Double radiusY, Vector2 producer, Double direction, Double velocity, Double birthRate, Double longevity, Double gravity, Double resistance, Double extra, Long animation, Double blobInfluence, Long influenceMap, Double blobBirthSize, Double blobDeathSize, Long lightUsing, Double lightLightIntensity, Color4 lightLightColor) {
        this.animation = animation;
        this.birthRate = birthRate;
        this.blobBirthSize = blobBirthSize;
        this.blobDeathSize = blobDeathSize;
        this.blobInfluence = blobInfluence;
        this.direction = direction;
        this.extra = extra;
        this.gravity = gravity;
        this.influenceMap = influenceMap;
        this.lightLightColor = lightLightColor;
        this.lightLightDirection = null;
        this.lightLightHeight = null;
        this.lightLightIntensity = lightLightIntensity;
        this.lightLightPosition = null;
        this.lightLightType = null;
        this.lightUsing = lightUsing;
        this.longevity = longevity;
        this.producer = producer;
        this.radiusX = radiusX;
        this.radiusY = radiusY;
        this.resistance = resistance;
        this.shadingAmbient = null;
        this.shadingDiffuse = null;
        this.shadingMaterialOpacity = null;
        this.shadingMetal = null;
        this.shadingRoughness = null;
        this.shadingSpecular = null;
        this.velocity = velocity;
    }

    /**
     * Creates options for `CreateLiquidParticlesOptions` with positional values.
     */
    public CreateLiquidParticlesOptions(Double radiusX, Double radiusY, Vector2 producer, Double direction, Double velocity, Double birthRate, Double longevity, Double gravity, Double resistance, Double extra, Long animation, Double blobInfluence, Long influenceMap, Double blobBirthSize, Double blobDeathSize, Long lightUsing, Double lightLightIntensity, Color4 lightLightColor, Long lightLightType) {
        this.animation = animation;
        this.birthRate = birthRate;
        this.blobBirthSize = blobBirthSize;
        this.blobDeathSize = blobDeathSize;
        this.blobInfluence = blobInfluence;
        this.direction = direction;
        this.extra = extra;
        this.gravity = gravity;
        this.influenceMap = influenceMap;
        this.lightLightColor = lightLightColor;
        this.lightLightDirection = null;
        this.lightLightHeight = null;
        this.lightLightIntensity = lightLightIntensity;
        this.lightLightPosition = null;
        this.lightLightType = lightLightType;
        this.lightUsing = lightUsing;
        this.longevity = longevity;
        this.producer = producer;
        this.radiusX = radiusX;
        this.radiusY = radiusY;
        this.resistance = resistance;
        this.shadingAmbient = null;
        this.shadingDiffuse = null;
        this.shadingMaterialOpacity = null;
        this.shadingMetal = null;
        this.shadingRoughness = null;
        this.shadingSpecular = null;
        this.velocity = velocity;
    }

    /**
     * Creates options for `CreateLiquidParticlesOptions` with positional values.
     */
    public CreateLiquidParticlesOptions(Double radiusX, Double radiusY, Vector2 producer, Double direction, Double velocity, Double birthRate, Double longevity, Double gravity, Double resistance, Double extra, Long animation, Double blobInfluence, Long influenceMap, Double blobBirthSize, Double blobDeathSize, Long lightUsing, Double lightLightIntensity, Color4 lightLightColor, Long lightLightType, Double lightLightHeight) {
        this.animation = animation;
        this.birthRate = birthRate;
        this.blobBirthSize = blobBirthSize;
        this.blobDeathSize = blobDeathSize;
        this.blobInfluence = blobInfluence;
        this.direction = direction;
        this.extra = extra;
        this.gravity = gravity;
        this.influenceMap = influenceMap;
        this.lightLightColor = lightLightColor;
        this.lightLightDirection = null;
        this.lightLightHeight = lightLightHeight;
        this.lightLightIntensity = lightLightIntensity;
        this.lightLightPosition = null;
        this.lightLightType = lightLightType;
        this.lightUsing = lightUsing;
        this.longevity = longevity;
        this.producer = producer;
        this.radiusX = radiusX;
        this.radiusY = radiusY;
        this.resistance = resistance;
        this.shadingAmbient = null;
        this.shadingDiffuse = null;
        this.shadingMaterialOpacity = null;
        this.shadingMetal = null;
        this.shadingRoughness = null;
        this.shadingSpecular = null;
        this.velocity = velocity;
    }

    /**
     * Creates options for `CreateLiquidParticlesOptions` with positional values.
     */
    public CreateLiquidParticlesOptions(Double radiusX, Double radiusY, Vector2 producer, Double direction, Double velocity, Double birthRate, Double longevity, Double gravity, Double resistance, Double extra, Long animation, Double blobInfluence, Long influenceMap, Double blobBirthSize, Double blobDeathSize, Long lightUsing, Double lightLightIntensity, Color4 lightLightColor, Long lightLightType, Double lightLightHeight, Vector2 lightLightPosition) {
        this.animation = animation;
        this.birthRate = birthRate;
        this.blobBirthSize = blobBirthSize;
        this.blobDeathSize = blobDeathSize;
        this.blobInfluence = blobInfluence;
        this.direction = direction;
        this.extra = extra;
        this.gravity = gravity;
        this.influenceMap = influenceMap;
        this.lightLightColor = lightLightColor;
        this.lightLightDirection = null;
        this.lightLightHeight = lightLightHeight;
        this.lightLightIntensity = lightLightIntensity;
        this.lightLightPosition = lightLightPosition;
        this.lightLightType = lightLightType;
        this.lightUsing = lightUsing;
        this.longevity = longevity;
        this.producer = producer;
        this.radiusX = radiusX;
        this.radiusY = radiusY;
        this.resistance = resistance;
        this.shadingAmbient = null;
        this.shadingDiffuse = null;
        this.shadingMaterialOpacity = null;
        this.shadingMetal = null;
        this.shadingRoughness = null;
        this.shadingSpecular = null;
        this.velocity = velocity;
    }

    /**
     * Creates options for `CreateLiquidParticlesOptions` with positional values.
     */
    public CreateLiquidParticlesOptions(Double radiusX, Double radiusY, Vector2 producer, Double direction, Double velocity, Double birthRate, Double longevity, Double gravity, Double resistance, Double extra, Long animation, Double blobInfluence, Long influenceMap, Double blobBirthSize, Double blobDeathSize, Long lightUsing, Double lightLightIntensity, Color4 lightLightColor, Long lightLightType, Double lightLightHeight, Vector2 lightLightPosition, Double lightLightDirection) {
        this.animation = animation;
        this.birthRate = birthRate;
        this.blobBirthSize = blobBirthSize;
        this.blobDeathSize = blobDeathSize;
        this.blobInfluence = blobInfluence;
        this.direction = direction;
        this.extra = extra;
        this.gravity = gravity;
        this.influenceMap = influenceMap;
        this.lightLightColor = lightLightColor;
        this.lightLightDirection = lightLightDirection;
        this.lightLightHeight = lightLightHeight;
        this.lightLightIntensity = lightLightIntensity;
        this.lightLightPosition = lightLightPosition;
        this.lightLightType = lightLightType;
        this.lightUsing = lightUsing;
        this.longevity = longevity;
        this.producer = producer;
        this.radiusX = radiusX;
        this.radiusY = radiusY;
        this.resistance = resistance;
        this.shadingAmbient = null;
        this.shadingDiffuse = null;
        this.shadingMaterialOpacity = null;
        this.shadingMetal = null;
        this.shadingRoughness = null;
        this.shadingSpecular = null;
        this.velocity = velocity;
    }

    /**
     * Creates options for `CreateLiquidParticlesOptions` with positional values.
     */
    public CreateLiquidParticlesOptions(Double radiusX, Double radiusY, Vector2 producer, Double direction, Double velocity, Double birthRate, Double longevity, Double gravity, Double resistance, Double extra, Long animation, Double blobInfluence, Long influenceMap, Double blobBirthSize, Double blobDeathSize, Long lightUsing, Double lightLightIntensity, Color4 lightLightColor, Long lightLightType, Double lightLightHeight, Vector2 lightLightPosition, Double lightLightDirection, Double shadingAmbient) {
        this.animation = animation;
        this.birthRate = birthRate;
        this.blobBirthSize = blobBirthSize;
        this.blobDeathSize = blobDeathSize;
        this.blobInfluence = blobInfluence;
        this.direction = direction;
        this.extra = extra;
        this.gravity = gravity;
        this.influenceMap = influenceMap;
        this.lightLightColor = lightLightColor;
        this.lightLightDirection = lightLightDirection;
        this.lightLightHeight = lightLightHeight;
        this.lightLightIntensity = lightLightIntensity;
        this.lightLightPosition = lightLightPosition;
        this.lightLightType = lightLightType;
        this.lightUsing = lightUsing;
        this.longevity = longevity;
        this.producer = producer;
        this.radiusX = radiusX;
        this.radiusY = radiusY;
        this.resistance = resistance;
        this.shadingAmbient = shadingAmbient;
        this.shadingDiffuse = null;
        this.shadingMaterialOpacity = null;
        this.shadingMetal = null;
        this.shadingRoughness = null;
        this.shadingSpecular = null;
        this.velocity = velocity;
    }

    /**
     * Creates options for `CreateLiquidParticlesOptions` with positional values.
     */
    public CreateLiquidParticlesOptions(Double radiusX, Double radiusY, Vector2 producer, Double direction, Double velocity, Double birthRate, Double longevity, Double gravity, Double resistance, Double extra, Long animation, Double blobInfluence, Long influenceMap, Double blobBirthSize, Double blobDeathSize, Long lightUsing, Double lightLightIntensity, Color4 lightLightColor, Long lightLightType, Double lightLightHeight, Vector2 lightLightPosition, Double lightLightDirection, Double shadingAmbient, Double shadingDiffuse) {
        this.animation = animation;
        this.birthRate = birthRate;
        this.blobBirthSize = blobBirthSize;
        this.blobDeathSize = blobDeathSize;
        this.blobInfluence = blobInfluence;
        this.direction = direction;
        this.extra = extra;
        this.gravity = gravity;
        this.influenceMap = influenceMap;
        this.lightLightColor = lightLightColor;
        this.lightLightDirection = lightLightDirection;
        this.lightLightHeight = lightLightHeight;
        this.lightLightIntensity = lightLightIntensity;
        this.lightLightPosition = lightLightPosition;
        this.lightLightType = lightLightType;
        this.lightUsing = lightUsing;
        this.longevity = longevity;
        this.producer = producer;
        this.radiusX = radiusX;
        this.radiusY = radiusY;
        this.resistance = resistance;
        this.shadingAmbient = shadingAmbient;
        this.shadingDiffuse = shadingDiffuse;
        this.shadingMaterialOpacity = null;
        this.shadingMetal = null;
        this.shadingRoughness = null;
        this.shadingSpecular = null;
        this.velocity = velocity;
    }

    /**
     * Creates options for `CreateLiquidParticlesOptions` with positional values.
     */
    public CreateLiquidParticlesOptions(Double radiusX, Double radiusY, Vector2 producer, Double direction, Double velocity, Double birthRate, Double longevity, Double gravity, Double resistance, Double extra, Long animation, Double blobInfluence, Long influenceMap, Double blobBirthSize, Double blobDeathSize, Long lightUsing, Double lightLightIntensity, Color4 lightLightColor, Long lightLightType, Double lightLightHeight, Vector2 lightLightPosition, Double lightLightDirection, Double shadingAmbient, Double shadingDiffuse, Double shadingSpecular) {
        this.animation = animation;
        this.birthRate = birthRate;
        this.blobBirthSize = blobBirthSize;
        this.blobDeathSize = blobDeathSize;
        this.blobInfluence = blobInfluence;
        this.direction = direction;
        this.extra = extra;
        this.gravity = gravity;
        this.influenceMap = influenceMap;
        this.lightLightColor = lightLightColor;
        this.lightLightDirection = lightLightDirection;
        this.lightLightHeight = lightLightHeight;
        this.lightLightIntensity = lightLightIntensity;
        this.lightLightPosition = lightLightPosition;
        this.lightLightType = lightLightType;
        this.lightUsing = lightUsing;
        this.longevity = longevity;
        this.producer = producer;
        this.radiusX = radiusX;
        this.radiusY = radiusY;
        this.resistance = resistance;
        this.shadingAmbient = shadingAmbient;
        this.shadingDiffuse = shadingDiffuse;
        this.shadingMaterialOpacity = null;
        this.shadingMetal = null;
        this.shadingRoughness = null;
        this.shadingSpecular = shadingSpecular;
        this.velocity = velocity;
    }

    /**
     * Creates options for `CreateLiquidParticlesOptions` with positional values.
     */
    public CreateLiquidParticlesOptions(Double radiusX, Double radiusY, Vector2 producer, Double direction, Double velocity, Double birthRate, Double longevity, Double gravity, Double resistance, Double extra, Long animation, Double blobInfluence, Long influenceMap, Double blobBirthSize, Double blobDeathSize, Long lightUsing, Double lightLightIntensity, Color4 lightLightColor, Long lightLightType, Double lightLightHeight, Vector2 lightLightPosition, Double lightLightDirection, Double shadingAmbient, Double shadingDiffuse, Double shadingSpecular, Double shadingRoughness) {
        this.animation = animation;
        this.birthRate = birthRate;
        this.blobBirthSize = blobBirthSize;
        this.blobDeathSize = blobDeathSize;
        this.blobInfluence = blobInfluence;
        this.direction = direction;
        this.extra = extra;
        this.gravity = gravity;
        this.influenceMap = influenceMap;
        this.lightLightColor = lightLightColor;
        this.lightLightDirection = lightLightDirection;
        this.lightLightHeight = lightLightHeight;
        this.lightLightIntensity = lightLightIntensity;
        this.lightLightPosition = lightLightPosition;
        this.lightLightType = lightLightType;
        this.lightUsing = lightUsing;
        this.longevity = longevity;
        this.producer = producer;
        this.radiusX = radiusX;
        this.radiusY = radiusY;
        this.resistance = resistance;
        this.shadingAmbient = shadingAmbient;
        this.shadingDiffuse = shadingDiffuse;
        this.shadingMaterialOpacity = null;
        this.shadingMetal = null;
        this.shadingRoughness = shadingRoughness;
        this.shadingSpecular = shadingSpecular;
        this.velocity = velocity;
    }

    /**
     * Creates options for `CreateLiquidParticlesOptions` with positional values.
     */
    public CreateLiquidParticlesOptions(Double radiusX, Double radiusY, Vector2 producer, Double direction, Double velocity, Double birthRate, Double longevity, Double gravity, Double resistance, Double extra, Long animation, Double blobInfluence, Long influenceMap, Double blobBirthSize, Double blobDeathSize, Long lightUsing, Double lightLightIntensity, Color4 lightLightColor, Long lightLightType, Double lightLightHeight, Vector2 lightLightPosition, Double lightLightDirection, Double shadingAmbient, Double shadingDiffuse, Double shadingSpecular, Double shadingRoughness, Double shadingMetal) {
        this.animation = animation;
        this.birthRate = birthRate;
        this.blobBirthSize = blobBirthSize;
        this.blobDeathSize = blobDeathSize;
        this.blobInfluence = blobInfluence;
        this.direction = direction;
        this.extra = extra;
        this.gravity = gravity;
        this.influenceMap = influenceMap;
        this.lightLightColor = lightLightColor;
        this.lightLightDirection = lightLightDirection;
        this.lightLightHeight = lightLightHeight;
        this.lightLightIntensity = lightLightIntensity;
        this.lightLightPosition = lightLightPosition;
        this.lightLightType = lightLightType;
        this.lightUsing = lightUsing;
        this.longevity = longevity;
        this.producer = producer;
        this.radiusX = radiusX;
        this.radiusY = radiusY;
        this.resistance = resistance;
        this.shadingAmbient = shadingAmbient;
        this.shadingDiffuse = shadingDiffuse;
        this.shadingMaterialOpacity = null;
        this.shadingMetal = shadingMetal;
        this.shadingRoughness = shadingRoughness;
        this.shadingSpecular = shadingSpecular;
        this.velocity = velocity;
    }

    /**
     * Creates options for `CreateLiquidParticlesOptions` with positional values.
     */
    public CreateLiquidParticlesOptions(Double radiusX, Double radiusY, Vector2 producer, Double direction, Double velocity, Double birthRate, Double longevity, Double gravity, Double resistance, Double extra, Long animation, Double blobInfluence, Long influenceMap, Double blobBirthSize, Double blobDeathSize, Long lightUsing, Double lightLightIntensity, Color4 lightLightColor, Long lightLightType, Double lightLightHeight, Vector2 lightLightPosition, Double lightLightDirection, Double shadingAmbient, Double shadingDiffuse, Double shadingSpecular, Double shadingRoughness, Double shadingMetal, Double shadingMaterialOpacity) {
        this.animation = animation;
        this.birthRate = birthRate;
        this.blobBirthSize = blobBirthSize;
        this.blobDeathSize = blobDeathSize;
        this.blobInfluence = blobInfluence;
        this.direction = direction;
        this.extra = extra;
        this.gravity = gravity;
        this.influenceMap = influenceMap;
        this.lightLightColor = lightLightColor;
        this.lightLightDirection = lightLightDirection;
        this.lightLightHeight = lightLightHeight;
        this.lightLightIntensity = lightLightIntensity;
        this.lightLightPosition = lightLightPosition;
        this.lightLightType = lightLightType;
        this.lightUsing = lightUsing;
        this.longevity = longevity;
        this.producer = producer;
        this.radiusX = radiusX;
        this.radiusY = radiusY;
        this.resistance = resistance;
        this.shadingAmbient = shadingAmbient;
        this.shadingDiffuse = shadingDiffuse;
        this.shadingMaterialOpacity = shadingMaterialOpacity;
        this.shadingMetal = shadingMetal;
        this.shadingRoughness = shadingRoughness;
        this.shadingSpecular = shadingSpecular;
        this.velocity = velocity;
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
     * Builder for {@link CreateLiquidParticlesOptions}.
     */
    public static final class Builder {
        private Long animation;
        private Double birthRate;
        private Double blobBirthSize;
        private Double blobDeathSize;
        private Double blobInfluence;
        private Double direction;
        private Double extra;
        private Double gravity;
        private Long influenceMap;
        private Color4 lightLightColor;
        private Double lightLightDirection;
        private Double lightLightHeight;
        private Double lightLightIntensity;
        private Vector2 lightLightPosition;
        private Long lightLightType;
        private Long lightUsing;
        private Double longevity;
        private Vector2 producer;
        private Double radiusX;
        private Double radiusY;
        private Double resistance;
        private Double shadingAmbient;
        private Double shadingDiffuse;
        private Double shadingMaterialOpacity;
        private Double shadingMetal;
        private Double shadingRoughness;
        private Double shadingSpecular;
        private Double velocity;

        /**
         * Animation (0: Explosive, 1: Direction Axis, 2: Cone Axis, 3: Viscouse, 4: Twirly, 5: Vortex, 6: Fire, 7: Jet Sideways, 8: Fractal Omni, 9: Fractal Uni).
         */
        public Builder animation(Long value) {
            this.animation = value;
            return this;
        }

        /**
         * Birth Rate [range 0..20].
         */
        public Builder birthRate(Double value) {
            this.birthRate = value;
            return this;
        }

        /**
         * Blob Birth Size [range 0..10].
         */
        public Builder blobBirthSize(Double value) {
            this.blobBirthSize = value;
            return this;
        }

        /**
         * Blob Death Size [range 0..10].
         */
        public Builder blobDeathSize(Double value) {
            this.blobDeathSize = value;
            return this;
        }

        /**
         * Blob Influence [range 0..400].
         */
        public Builder blobInfluence(Double value) {
            this.blobInfluence = value;
            return this;
        }

        /**
         * Direction.
         */
        public Builder direction(Double value) {
            this.direction = value;
            return this;
        }

        /**
         * Extra [range 0..10].
         */
        public Builder extra(Double value) {
            this.extra = value;
            return this;
        }

        /**
         * Gravity [range -20..20].
         */
        public Builder gravity(Double value) {
            this.gravity = value;
            return this;
        }

        /**
         * Influence Map (0: Constant Blobs, 1: Blob In, 2: Blob Out, 3: Blob In & Out).
         */
        public Builder influenceMap(Long value) {
            this.influenceMap = value;
            return this;
        }

        /**
         * Light Color.
         */
        public Builder lightLightColor(Color4 value) {
            this.lightLightColor = value;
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
         * Light Height [range -100..100].
         */
        public Builder lightLightHeight(Double value) {
            this.lightLightHeight = value;
            return this;
        }

        /**
         * Light Intensity [range 0..400].
         */
        public Builder lightLightIntensity(Double value) {
            this.lightLightIntensity = value;
            return this;
        }

        /**
         * Light Position.
         */
        public Builder lightLightPosition(Vector2 value) {
            this.lightLightPosition = value;
            return this;
        }

        /**
         * Light Type (0: Distant Light, 1: Point Light).
         */
        public Builder lightLightType(Long value) {
            this.lightLightType = value;
            return this;
        }

        /**
         * Using (0: Effect Light, 1: Comp Lights).
         */
        public Builder lightUsing(Long value) {
            this.lightUsing = value;
            return this;
        }

        /**
         * Longevity (sec) [range 0..100].
         */
        public Builder longevity(Double value) {
            this.longevity = value;
            return this;
        }

        /**
         * Producer.
         */
        public Builder producer(Vector2 value) {
            this.producer = value;
            return this;
        }

        /**
         * Radius X [range 0..2000].
         */
        public Builder radiusX(Double value) {
            this.radiusX = value;
            return this;
        }

        /**
         * Radius Y [range 0..2000].
         */
        public Builder radiusY(Double value) {
            this.radiusY = value;
            return this;
        }

        /**
         * Resistance [range 0..20].
         */
        public Builder resistance(Double value) {
            this.resistance = value;
            return this;
        }

        /**
         * Ambient [range -200..200].
         */
        public Builder shadingAmbient(Double value) {
            this.shadingAmbient = value;
            return this;
        }

        /**
         * Diffuse [range 0..200].
         */
        public Builder shadingDiffuse(Double value) {
            this.shadingDiffuse = value;
            return this;
        }

        /**
         * Material Opacity [range 0..100].
         */
        public Builder shadingMaterialOpacity(Double value) {
            this.shadingMaterialOpacity = value;
            return this;
        }

        /**
         * Metal [range 0..100].
         */
        public Builder shadingMetal(Double value) {
            this.shadingMetal = value;
            return this;
        }

        /**
         * Roughness [range 0.001..1].
         */
        public Builder shadingRoughness(Double value) {
            this.shadingRoughness = value;
            return this;
        }

        /**
         * Specular [range 0..200].
         */
        public Builder shadingSpecular(Double value) {
            this.shadingSpecular = value;
            return this;
        }

        /**
         * Velocity [range -20..20].
         */
        public Builder velocity(Double value) {
            this.velocity = value;
            return this;
        }

        /**
         * Builds the options.
         *
         * @return the built options
         */
        public CreateLiquidParticlesOptions build() {
            return new CreateLiquidParticlesOptions(this);
        }
    }
}
