package moe.tochi.osbtk.client;

import moe.tochi.osbtk.model.Color4;
import moe.tochi.osbtk.model.Vector2;
import java.util.List;
import java.util.Map;

/**
 * Request to create the `Particle Emitter 2D` Simulation effect.
 */
public final class CreateParticleEmitter2DOptions {
    /**
     * Birth Rate [range 0..100].
     */
    public final Double birthRate;
    /**
     * Longevity (sec) [range 0..100].
     */
    public final Double longevity;
    /**
     * Birth Color.
     */
    public final Color4 particleBirthColor;
    /**
     * Birth Size [range 0..20].
     */
    public final Double particleBirthSize;
    /**
     * Color Map (0: Birth to Death, 1: Origin to Death, 2: Origin Constant).
     */
    public final Long particleColorMap;
    /**
     * Death Color.
     */
    public final Color4 particleDeathColor;
    /**
     * Death Size [range 0..20].
     */
    public final Double particleDeathSize;
    /**
     * Max Opacity [range 0..100].
     */
    public final Double particleMaxOpacity;
    /**
     * Opacity Map (0: Fade In and Out, 1: Constant, 2: Fade In, 3: Fade Out).
     */
    public final Long particleOpacityMap;
    /**
     * Particle Type (0: Line, 1: Shaded Sphere, 2: Faded Sphere, 3: Bubble, 4: Star, 5: Motion Polygon, 6: Tri-Polygon, 7: Cube, 8: Textured Square).
     */
    public final Long particleParticleType;
    /**
     * Size Variation [range 0..100].
     */
    public final Double particleSizeVariation;
    /**
     * Source Alpha Inheritance.
     */
    public final Boolean particleSourceAlphaInheritance;
    /**
     * Transfer Mode (0: Composite, 1: Screen, 2: Add, 3: Black Matte).
     */
    public final Long particleTransferMode;
    /**
     * Animation (0: Explosive, 1: Direction Axis, 2: Cone Axis, 3: Viscouse, 4: Twirly, 5: Vortex, 6: Fire, 7: Jet Sideways, 8: Fractal Omni, 9: Fractal Uni).
     */
    public final Long physicsAnimation;
    /**
     * Direction.
     */
    public final Double physicsDirection;
    /**
     * Extra [range 0..10].
     */
    public final Double physicsExtra;
    /**
     * Gravity [range -20..20].
     */
    public final Double physicsGravity;
    /**
     * Inherit Velocity % [range -100..100].
     */
    public final Double physicsInheritVelocity;
    /**
     * Resistance [range 0..20].
     */
    public final Double physicsResistance;
    /**
     * Velocity [range -20..20].
     */
    public final Double physicsVelocity;
    /**
     * Position.
     */
    public final Vector2 producerPosition;
    /**
     * Radius X [range 0..2000].
     */
    public final Double producerRadiusX;
    /**
     * Radius Y [range 0..2000].
     */
    public final Double producerRadiusY;
    /**
     * Random Seed [range 0..10000].
     */
    public final Double randomSeed;

    private CreateParticleEmitter2DOptions(Builder builder) {
        this.birthRate = builder.birthRate;
        this.longevity = builder.longevity;
        this.particleBirthColor = builder.particleBirthColor;
        this.particleBirthSize = builder.particleBirthSize;
        this.particleColorMap = builder.particleColorMap;
        this.particleDeathColor = builder.particleDeathColor;
        this.particleDeathSize = builder.particleDeathSize;
        this.particleMaxOpacity = builder.particleMaxOpacity;
        this.particleOpacityMap = builder.particleOpacityMap;
        this.particleParticleType = builder.particleParticleType;
        this.particleSizeVariation = builder.particleSizeVariation;
        this.particleSourceAlphaInheritance = builder.particleSourceAlphaInheritance;
        this.particleTransferMode = builder.particleTransferMode;
        this.physicsAnimation = builder.physicsAnimation;
        this.physicsDirection = builder.physicsDirection;
        this.physicsExtra = builder.physicsExtra;
        this.physicsGravity = builder.physicsGravity;
        this.physicsInheritVelocity = builder.physicsInheritVelocity;
        this.physicsResistance = builder.physicsResistance;
        this.physicsVelocity = builder.physicsVelocity;
        this.producerPosition = builder.producerPosition;
        this.producerRadiusX = builder.producerRadiusX;
        this.producerRadiusY = builder.producerRadiusY;
        this.randomSeed = builder.randomSeed;
    }

    /**
     * Creates options for `CreateParticleEmitter2DOptions` with positional values.
     */
    public CreateParticleEmitter2DOptions() {
        this.birthRate = null;
        this.longevity = null;
        this.particleBirthColor = null;
        this.particleBirthSize = null;
        this.particleColorMap = null;
        this.particleDeathColor = null;
        this.particleDeathSize = null;
        this.particleMaxOpacity = null;
        this.particleOpacityMap = null;
        this.particleParticleType = null;
        this.particleSizeVariation = null;
        this.particleSourceAlphaInheritance = null;
        this.particleTransferMode = null;
        this.physicsAnimation = null;
        this.physicsDirection = null;
        this.physicsExtra = null;
        this.physicsGravity = null;
        this.physicsInheritVelocity = null;
        this.physicsResistance = null;
        this.physicsVelocity = null;
        this.producerPosition = null;
        this.producerRadiusX = null;
        this.producerRadiusY = null;
        this.randomSeed = null;
    }

    /**
     * Creates options for `CreateParticleEmitter2DOptions` with positional values.
     */
    public CreateParticleEmitter2DOptions(Double birthRate) {
        this.birthRate = birthRate;
        this.longevity = null;
        this.particleBirthColor = null;
        this.particleBirthSize = null;
        this.particleColorMap = null;
        this.particleDeathColor = null;
        this.particleDeathSize = null;
        this.particleMaxOpacity = null;
        this.particleOpacityMap = null;
        this.particleParticleType = null;
        this.particleSizeVariation = null;
        this.particleSourceAlphaInheritance = null;
        this.particleTransferMode = null;
        this.physicsAnimation = null;
        this.physicsDirection = null;
        this.physicsExtra = null;
        this.physicsGravity = null;
        this.physicsInheritVelocity = null;
        this.physicsResistance = null;
        this.physicsVelocity = null;
        this.producerPosition = null;
        this.producerRadiusX = null;
        this.producerRadiusY = null;
        this.randomSeed = null;
    }

    /**
     * Creates options for `CreateParticleEmitter2DOptions` with positional values.
     */
    public CreateParticleEmitter2DOptions(Double birthRate, Double longevity) {
        this.birthRate = birthRate;
        this.longevity = longevity;
        this.particleBirthColor = null;
        this.particleBirthSize = null;
        this.particleColorMap = null;
        this.particleDeathColor = null;
        this.particleDeathSize = null;
        this.particleMaxOpacity = null;
        this.particleOpacityMap = null;
        this.particleParticleType = null;
        this.particleSizeVariation = null;
        this.particleSourceAlphaInheritance = null;
        this.particleTransferMode = null;
        this.physicsAnimation = null;
        this.physicsDirection = null;
        this.physicsExtra = null;
        this.physicsGravity = null;
        this.physicsInheritVelocity = null;
        this.physicsResistance = null;
        this.physicsVelocity = null;
        this.producerPosition = null;
        this.producerRadiusX = null;
        this.producerRadiusY = null;
        this.randomSeed = null;
    }

    /**
     * Creates options for `CreateParticleEmitter2DOptions` with positional values.
     */
    public CreateParticleEmitter2DOptions(Double birthRate, Double longevity, Vector2 producerPosition) {
        this.birthRate = birthRate;
        this.longevity = longevity;
        this.particleBirthColor = null;
        this.particleBirthSize = null;
        this.particleColorMap = null;
        this.particleDeathColor = null;
        this.particleDeathSize = null;
        this.particleMaxOpacity = null;
        this.particleOpacityMap = null;
        this.particleParticleType = null;
        this.particleSizeVariation = null;
        this.particleSourceAlphaInheritance = null;
        this.particleTransferMode = null;
        this.physicsAnimation = null;
        this.physicsDirection = null;
        this.physicsExtra = null;
        this.physicsGravity = null;
        this.physicsInheritVelocity = null;
        this.physicsResistance = null;
        this.physicsVelocity = null;
        this.producerPosition = producerPosition;
        this.producerRadiusX = null;
        this.producerRadiusY = null;
        this.randomSeed = null;
    }

    /**
     * Creates options for `CreateParticleEmitter2DOptions` with positional values.
     */
    public CreateParticleEmitter2DOptions(Double birthRate, Double longevity, Vector2 producerPosition, Double producerRadiusX) {
        this.birthRate = birthRate;
        this.longevity = longevity;
        this.particleBirthColor = null;
        this.particleBirthSize = null;
        this.particleColorMap = null;
        this.particleDeathColor = null;
        this.particleDeathSize = null;
        this.particleMaxOpacity = null;
        this.particleOpacityMap = null;
        this.particleParticleType = null;
        this.particleSizeVariation = null;
        this.particleSourceAlphaInheritance = null;
        this.particleTransferMode = null;
        this.physicsAnimation = null;
        this.physicsDirection = null;
        this.physicsExtra = null;
        this.physicsGravity = null;
        this.physicsInheritVelocity = null;
        this.physicsResistance = null;
        this.physicsVelocity = null;
        this.producerPosition = producerPosition;
        this.producerRadiusX = producerRadiusX;
        this.producerRadiusY = null;
        this.randomSeed = null;
    }

    /**
     * Creates options for `CreateParticleEmitter2DOptions` with positional values.
     */
    public CreateParticleEmitter2DOptions(Double birthRate, Double longevity, Vector2 producerPosition, Double producerRadiusX, Double producerRadiusY) {
        this.birthRate = birthRate;
        this.longevity = longevity;
        this.particleBirthColor = null;
        this.particleBirthSize = null;
        this.particleColorMap = null;
        this.particleDeathColor = null;
        this.particleDeathSize = null;
        this.particleMaxOpacity = null;
        this.particleOpacityMap = null;
        this.particleParticleType = null;
        this.particleSizeVariation = null;
        this.particleSourceAlphaInheritance = null;
        this.particleTransferMode = null;
        this.physicsAnimation = null;
        this.physicsDirection = null;
        this.physicsExtra = null;
        this.physicsGravity = null;
        this.physicsInheritVelocity = null;
        this.physicsResistance = null;
        this.physicsVelocity = null;
        this.producerPosition = producerPosition;
        this.producerRadiusX = producerRadiusX;
        this.producerRadiusY = producerRadiusY;
        this.randomSeed = null;
    }

    /**
     * Creates options for `CreateParticleEmitter2DOptions` with positional values.
     */
    public CreateParticleEmitter2DOptions(Double birthRate, Double longevity, Vector2 producerPosition, Double producerRadiusX, Double producerRadiusY, Long physicsAnimation) {
        this.birthRate = birthRate;
        this.longevity = longevity;
        this.particleBirthColor = null;
        this.particleBirthSize = null;
        this.particleColorMap = null;
        this.particleDeathColor = null;
        this.particleDeathSize = null;
        this.particleMaxOpacity = null;
        this.particleOpacityMap = null;
        this.particleParticleType = null;
        this.particleSizeVariation = null;
        this.particleSourceAlphaInheritance = null;
        this.particleTransferMode = null;
        this.physicsAnimation = physicsAnimation;
        this.physicsDirection = null;
        this.physicsExtra = null;
        this.physicsGravity = null;
        this.physicsInheritVelocity = null;
        this.physicsResistance = null;
        this.physicsVelocity = null;
        this.producerPosition = producerPosition;
        this.producerRadiusX = producerRadiusX;
        this.producerRadiusY = producerRadiusY;
        this.randomSeed = null;
    }

    /**
     * Creates options for `CreateParticleEmitter2DOptions` with positional values.
     */
    public CreateParticleEmitter2DOptions(Double birthRate, Double longevity, Vector2 producerPosition, Double producerRadiusX, Double producerRadiusY, Long physicsAnimation, Double physicsVelocity) {
        this.birthRate = birthRate;
        this.longevity = longevity;
        this.particleBirthColor = null;
        this.particleBirthSize = null;
        this.particleColorMap = null;
        this.particleDeathColor = null;
        this.particleDeathSize = null;
        this.particleMaxOpacity = null;
        this.particleOpacityMap = null;
        this.particleParticleType = null;
        this.particleSizeVariation = null;
        this.particleSourceAlphaInheritance = null;
        this.particleTransferMode = null;
        this.physicsAnimation = physicsAnimation;
        this.physicsDirection = null;
        this.physicsExtra = null;
        this.physicsGravity = null;
        this.physicsInheritVelocity = null;
        this.physicsResistance = null;
        this.physicsVelocity = physicsVelocity;
        this.producerPosition = producerPosition;
        this.producerRadiusX = producerRadiusX;
        this.producerRadiusY = producerRadiusY;
        this.randomSeed = null;
    }

    /**
     * Creates options for `CreateParticleEmitter2DOptions` with positional values.
     */
    public CreateParticleEmitter2DOptions(Double birthRate, Double longevity, Vector2 producerPosition, Double producerRadiusX, Double producerRadiusY, Long physicsAnimation, Double physicsVelocity, Double physicsInheritVelocity) {
        this.birthRate = birthRate;
        this.longevity = longevity;
        this.particleBirthColor = null;
        this.particleBirthSize = null;
        this.particleColorMap = null;
        this.particleDeathColor = null;
        this.particleDeathSize = null;
        this.particleMaxOpacity = null;
        this.particleOpacityMap = null;
        this.particleParticleType = null;
        this.particleSizeVariation = null;
        this.particleSourceAlphaInheritance = null;
        this.particleTransferMode = null;
        this.physicsAnimation = physicsAnimation;
        this.physicsDirection = null;
        this.physicsExtra = null;
        this.physicsGravity = null;
        this.physicsInheritVelocity = physicsInheritVelocity;
        this.physicsResistance = null;
        this.physicsVelocity = physicsVelocity;
        this.producerPosition = producerPosition;
        this.producerRadiusX = producerRadiusX;
        this.producerRadiusY = producerRadiusY;
        this.randomSeed = null;
    }

    /**
     * Creates options for `CreateParticleEmitter2DOptions` with positional values.
     */
    public CreateParticleEmitter2DOptions(Double birthRate, Double longevity, Vector2 producerPosition, Double producerRadiusX, Double producerRadiusY, Long physicsAnimation, Double physicsVelocity, Double physicsInheritVelocity, Double physicsGravity) {
        this.birthRate = birthRate;
        this.longevity = longevity;
        this.particleBirthColor = null;
        this.particleBirthSize = null;
        this.particleColorMap = null;
        this.particleDeathColor = null;
        this.particleDeathSize = null;
        this.particleMaxOpacity = null;
        this.particleOpacityMap = null;
        this.particleParticleType = null;
        this.particleSizeVariation = null;
        this.particleSourceAlphaInheritance = null;
        this.particleTransferMode = null;
        this.physicsAnimation = physicsAnimation;
        this.physicsDirection = null;
        this.physicsExtra = null;
        this.physicsGravity = physicsGravity;
        this.physicsInheritVelocity = physicsInheritVelocity;
        this.physicsResistance = null;
        this.physicsVelocity = physicsVelocity;
        this.producerPosition = producerPosition;
        this.producerRadiusX = producerRadiusX;
        this.producerRadiusY = producerRadiusY;
        this.randomSeed = null;
    }

    /**
     * Creates options for `CreateParticleEmitter2DOptions` with positional values.
     */
    public CreateParticleEmitter2DOptions(Double birthRate, Double longevity, Vector2 producerPosition, Double producerRadiusX, Double producerRadiusY, Long physicsAnimation, Double physicsVelocity, Double physicsInheritVelocity, Double physicsGravity, Double physicsResistance) {
        this.birthRate = birthRate;
        this.longevity = longevity;
        this.particleBirthColor = null;
        this.particleBirthSize = null;
        this.particleColorMap = null;
        this.particleDeathColor = null;
        this.particleDeathSize = null;
        this.particleMaxOpacity = null;
        this.particleOpacityMap = null;
        this.particleParticleType = null;
        this.particleSizeVariation = null;
        this.particleSourceAlphaInheritance = null;
        this.particleTransferMode = null;
        this.physicsAnimation = physicsAnimation;
        this.physicsDirection = null;
        this.physicsExtra = null;
        this.physicsGravity = physicsGravity;
        this.physicsInheritVelocity = physicsInheritVelocity;
        this.physicsResistance = physicsResistance;
        this.physicsVelocity = physicsVelocity;
        this.producerPosition = producerPosition;
        this.producerRadiusX = producerRadiusX;
        this.producerRadiusY = producerRadiusY;
        this.randomSeed = null;
    }

    /**
     * Creates options for `CreateParticleEmitter2DOptions` with positional values.
     */
    public CreateParticleEmitter2DOptions(Double birthRate, Double longevity, Vector2 producerPosition, Double producerRadiusX, Double producerRadiusY, Long physicsAnimation, Double physicsVelocity, Double physicsInheritVelocity, Double physicsGravity, Double physicsResistance, Double physicsDirection) {
        this.birthRate = birthRate;
        this.longevity = longevity;
        this.particleBirthColor = null;
        this.particleBirthSize = null;
        this.particleColorMap = null;
        this.particleDeathColor = null;
        this.particleDeathSize = null;
        this.particleMaxOpacity = null;
        this.particleOpacityMap = null;
        this.particleParticleType = null;
        this.particleSizeVariation = null;
        this.particleSourceAlphaInheritance = null;
        this.particleTransferMode = null;
        this.physicsAnimation = physicsAnimation;
        this.physicsDirection = physicsDirection;
        this.physicsExtra = null;
        this.physicsGravity = physicsGravity;
        this.physicsInheritVelocity = physicsInheritVelocity;
        this.physicsResistance = physicsResistance;
        this.physicsVelocity = physicsVelocity;
        this.producerPosition = producerPosition;
        this.producerRadiusX = producerRadiusX;
        this.producerRadiusY = producerRadiusY;
        this.randomSeed = null;
    }

    /**
     * Creates options for `CreateParticleEmitter2DOptions` with positional values.
     */
    public CreateParticleEmitter2DOptions(Double birthRate, Double longevity, Vector2 producerPosition, Double producerRadiusX, Double producerRadiusY, Long physicsAnimation, Double physicsVelocity, Double physicsInheritVelocity, Double physicsGravity, Double physicsResistance, Double physicsDirection, Double physicsExtra) {
        this.birthRate = birthRate;
        this.longevity = longevity;
        this.particleBirthColor = null;
        this.particleBirthSize = null;
        this.particleColorMap = null;
        this.particleDeathColor = null;
        this.particleDeathSize = null;
        this.particleMaxOpacity = null;
        this.particleOpacityMap = null;
        this.particleParticleType = null;
        this.particleSizeVariation = null;
        this.particleSourceAlphaInheritance = null;
        this.particleTransferMode = null;
        this.physicsAnimation = physicsAnimation;
        this.physicsDirection = physicsDirection;
        this.physicsExtra = physicsExtra;
        this.physicsGravity = physicsGravity;
        this.physicsInheritVelocity = physicsInheritVelocity;
        this.physicsResistance = physicsResistance;
        this.physicsVelocity = physicsVelocity;
        this.producerPosition = producerPosition;
        this.producerRadiusX = producerRadiusX;
        this.producerRadiusY = producerRadiusY;
        this.randomSeed = null;
    }

    /**
     * Creates options for `CreateParticleEmitter2DOptions` with positional values.
     */
    public CreateParticleEmitter2DOptions(Double birthRate, Double longevity, Vector2 producerPosition, Double producerRadiusX, Double producerRadiusY, Long physicsAnimation, Double physicsVelocity, Double physicsInheritVelocity, Double physicsGravity, Double physicsResistance, Double physicsDirection, Double physicsExtra, Long particleParticleType) {
        this.birthRate = birthRate;
        this.longevity = longevity;
        this.particleBirthColor = null;
        this.particleBirthSize = null;
        this.particleColorMap = null;
        this.particleDeathColor = null;
        this.particleDeathSize = null;
        this.particleMaxOpacity = null;
        this.particleOpacityMap = null;
        this.particleParticleType = particleParticleType;
        this.particleSizeVariation = null;
        this.particleSourceAlphaInheritance = null;
        this.particleTransferMode = null;
        this.physicsAnimation = physicsAnimation;
        this.physicsDirection = physicsDirection;
        this.physicsExtra = physicsExtra;
        this.physicsGravity = physicsGravity;
        this.physicsInheritVelocity = physicsInheritVelocity;
        this.physicsResistance = physicsResistance;
        this.physicsVelocity = physicsVelocity;
        this.producerPosition = producerPosition;
        this.producerRadiusX = producerRadiusX;
        this.producerRadiusY = producerRadiusY;
        this.randomSeed = null;
    }

    /**
     * Creates options for `CreateParticleEmitter2DOptions` with positional values.
     */
    public CreateParticleEmitter2DOptions(Double birthRate, Double longevity, Vector2 producerPosition, Double producerRadiusX, Double producerRadiusY, Long physicsAnimation, Double physicsVelocity, Double physicsInheritVelocity, Double physicsGravity, Double physicsResistance, Double physicsDirection, Double physicsExtra, Long particleParticleType, Double particleBirthSize) {
        this.birthRate = birthRate;
        this.longevity = longevity;
        this.particleBirthColor = null;
        this.particleBirthSize = particleBirthSize;
        this.particleColorMap = null;
        this.particleDeathColor = null;
        this.particleDeathSize = null;
        this.particleMaxOpacity = null;
        this.particleOpacityMap = null;
        this.particleParticleType = particleParticleType;
        this.particleSizeVariation = null;
        this.particleSourceAlphaInheritance = null;
        this.particleTransferMode = null;
        this.physicsAnimation = physicsAnimation;
        this.physicsDirection = physicsDirection;
        this.physicsExtra = physicsExtra;
        this.physicsGravity = physicsGravity;
        this.physicsInheritVelocity = physicsInheritVelocity;
        this.physicsResistance = physicsResistance;
        this.physicsVelocity = physicsVelocity;
        this.producerPosition = producerPosition;
        this.producerRadiusX = producerRadiusX;
        this.producerRadiusY = producerRadiusY;
        this.randomSeed = null;
    }

    /**
     * Creates options for `CreateParticleEmitter2DOptions` with positional values.
     */
    public CreateParticleEmitter2DOptions(Double birthRate, Double longevity, Vector2 producerPosition, Double producerRadiusX, Double producerRadiusY, Long physicsAnimation, Double physicsVelocity, Double physicsInheritVelocity, Double physicsGravity, Double physicsResistance, Double physicsDirection, Double physicsExtra, Long particleParticleType, Double particleBirthSize, Double particleDeathSize) {
        this.birthRate = birthRate;
        this.longevity = longevity;
        this.particleBirthColor = null;
        this.particleBirthSize = particleBirthSize;
        this.particleColorMap = null;
        this.particleDeathColor = null;
        this.particleDeathSize = particleDeathSize;
        this.particleMaxOpacity = null;
        this.particleOpacityMap = null;
        this.particleParticleType = particleParticleType;
        this.particleSizeVariation = null;
        this.particleSourceAlphaInheritance = null;
        this.particleTransferMode = null;
        this.physicsAnimation = physicsAnimation;
        this.physicsDirection = physicsDirection;
        this.physicsExtra = physicsExtra;
        this.physicsGravity = physicsGravity;
        this.physicsInheritVelocity = physicsInheritVelocity;
        this.physicsResistance = physicsResistance;
        this.physicsVelocity = physicsVelocity;
        this.producerPosition = producerPosition;
        this.producerRadiusX = producerRadiusX;
        this.producerRadiusY = producerRadiusY;
        this.randomSeed = null;
    }

    /**
     * Creates options for `CreateParticleEmitter2DOptions` with positional values.
     */
    public CreateParticleEmitter2DOptions(Double birthRate, Double longevity, Vector2 producerPosition, Double producerRadiusX, Double producerRadiusY, Long physicsAnimation, Double physicsVelocity, Double physicsInheritVelocity, Double physicsGravity, Double physicsResistance, Double physicsDirection, Double physicsExtra, Long particleParticleType, Double particleBirthSize, Double particleDeathSize, Double particleSizeVariation) {
        this.birthRate = birthRate;
        this.longevity = longevity;
        this.particleBirthColor = null;
        this.particleBirthSize = particleBirthSize;
        this.particleColorMap = null;
        this.particleDeathColor = null;
        this.particleDeathSize = particleDeathSize;
        this.particleMaxOpacity = null;
        this.particleOpacityMap = null;
        this.particleParticleType = particleParticleType;
        this.particleSizeVariation = particleSizeVariation;
        this.particleSourceAlphaInheritance = null;
        this.particleTransferMode = null;
        this.physicsAnimation = physicsAnimation;
        this.physicsDirection = physicsDirection;
        this.physicsExtra = physicsExtra;
        this.physicsGravity = physicsGravity;
        this.physicsInheritVelocity = physicsInheritVelocity;
        this.physicsResistance = physicsResistance;
        this.physicsVelocity = physicsVelocity;
        this.producerPosition = producerPosition;
        this.producerRadiusX = producerRadiusX;
        this.producerRadiusY = producerRadiusY;
        this.randomSeed = null;
    }

    /**
     * Creates options for `CreateParticleEmitter2DOptions` with positional values.
     */
    public CreateParticleEmitter2DOptions(Double birthRate, Double longevity, Vector2 producerPosition, Double producerRadiusX, Double producerRadiusY, Long physicsAnimation, Double physicsVelocity, Double physicsInheritVelocity, Double physicsGravity, Double physicsResistance, Double physicsDirection, Double physicsExtra, Long particleParticleType, Double particleBirthSize, Double particleDeathSize, Double particleSizeVariation, Long particleOpacityMap) {
        this.birthRate = birthRate;
        this.longevity = longevity;
        this.particleBirthColor = null;
        this.particleBirthSize = particleBirthSize;
        this.particleColorMap = null;
        this.particleDeathColor = null;
        this.particleDeathSize = particleDeathSize;
        this.particleMaxOpacity = null;
        this.particleOpacityMap = particleOpacityMap;
        this.particleParticleType = particleParticleType;
        this.particleSizeVariation = particleSizeVariation;
        this.particleSourceAlphaInheritance = null;
        this.particleTransferMode = null;
        this.physicsAnimation = physicsAnimation;
        this.physicsDirection = physicsDirection;
        this.physicsExtra = physicsExtra;
        this.physicsGravity = physicsGravity;
        this.physicsInheritVelocity = physicsInheritVelocity;
        this.physicsResistance = physicsResistance;
        this.physicsVelocity = physicsVelocity;
        this.producerPosition = producerPosition;
        this.producerRadiusX = producerRadiusX;
        this.producerRadiusY = producerRadiusY;
        this.randomSeed = null;
    }

    /**
     * Creates options for `CreateParticleEmitter2DOptions` with positional values.
     */
    public CreateParticleEmitter2DOptions(Double birthRate, Double longevity, Vector2 producerPosition, Double producerRadiusX, Double producerRadiusY, Long physicsAnimation, Double physicsVelocity, Double physicsInheritVelocity, Double physicsGravity, Double physicsResistance, Double physicsDirection, Double physicsExtra, Long particleParticleType, Double particleBirthSize, Double particleDeathSize, Double particleSizeVariation, Long particleOpacityMap, Double particleMaxOpacity) {
        this.birthRate = birthRate;
        this.longevity = longevity;
        this.particleBirthColor = null;
        this.particleBirthSize = particleBirthSize;
        this.particleColorMap = null;
        this.particleDeathColor = null;
        this.particleDeathSize = particleDeathSize;
        this.particleMaxOpacity = particleMaxOpacity;
        this.particleOpacityMap = particleOpacityMap;
        this.particleParticleType = particleParticleType;
        this.particleSizeVariation = particleSizeVariation;
        this.particleSourceAlphaInheritance = null;
        this.particleTransferMode = null;
        this.physicsAnimation = physicsAnimation;
        this.physicsDirection = physicsDirection;
        this.physicsExtra = physicsExtra;
        this.physicsGravity = physicsGravity;
        this.physicsInheritVelocity = physicsInheritVelocity;
        this.physicsResistance = physicsResistance;
        this.physicsVelocity = physicsVelocity;
        this.producerPosition = producerPosition;
        this.producerRadiusX = producerRadiusX;
        this.producerRadiusY = producerRadiusY;
        this.randomSeed = null;
    }

    /**
     * Creates options for `CreateParticleEmitter2DOptions` with positional values.
     */
    public CreateParticleEmitter2DOptions(Double birthRate, Double longevity, Vector2 producerPosition, Double producerRadiusX, Double producerRadiusY, Long physicsAnimation, Double physicsVelocity, Double physicsInheritVelocity, Double physicsGravity, Double physicsResistance, Double physicsDirection, Double physicsExtra, Long particleParticleType, Double particleBirthSize, Double particleDeathSize, Double particleSizeVariation, Long particleOpacityMap, Double particleMaxOpacity, Boolean particleSourceAlphaInheritance) {
        this.birthRate = birthRate;
        this.longevity = longevity;
        this.particleBirthColor = null;
        this.particleBirthSize = particleBirthSize;
        this.particleColorMap = null;
        this.particleDeathColor = null;
        this.particleDeathSize = particleDeathSize;
        this.particleMaxOpacity = particleMaxOpacity;
        this.particleOpacityMap = particleOpacityMap;
        this.particleParticleType = particleParticleType;
        this.particleSizeVariation = particleSizeVariation;
        this.particleSourceAlphaInheritance = particleSourceAlphaInheritance;
        this.particleTransferMode = null;
        this.physicsAnimation = physicsAnimation;
        this.physicsDirection = physicsDirection;
        this.physicsExtra = physicsExtra;
        this.physicsGravity = physicsGravity;
        this.physicsInheritVelocity = physicsInheritVelocity;
        this.physicsResistance = physicsResistance;
        this.physicsVelocity = physicsVelocity;
        this.producerPosition = producerPosition;
        this.producerRadiusX = producerRadiusX;
        this.producerRadiusY = producerRadiusY;
        this.randomSeed = null;
    }

    /**
     * Creates options for `CreateParticleEmitter2DOptions` with positional values.
     */
    public CreateParticleEmitter2DOptions(Double birthRate, Double longevity, Vector2 producerPosition, Double producerRadiusX, Double producerRadiusY, Long physicsAnimation, Double physicsVelocity, Double physicsInheritVelocity, Double physicsGravity, Double physicsResistance, Double physicsDirection, Double physicsExtra, Long particleParticleType, Double particleBirthSize, Double particleDeathSize, Double particleSizeVariation, Long particleOpacityMap, Double particleMaxOpacity, Boolean particleSourceAlphaInheritance, Long particleColorMap) {
        this.birthRate = birthRate;
        this.longevity = longevity;
        this.particleBirthColor = null;
        this.particleBirthSize = particleBirthSize;
        this.particleColorMap = particleColorMap;
        this.particleDeathColor = null;
        this.particleDeathSize = particleDeathSize;
        this.particleMaxOpacity = particleMaxOpacity;
        this.particleOpacityMap = particleOpacityMap;
        this.particleParticleType = particleParticleType;
        this.particleSizeVariation = particleSizeVariation;
        this.particleSourceAlphaInheritance = particleSourceAlphaInheritance;
        this.particleTransferMode = null;
        this.physicsAnimation = physicsAnimation;
        this.physicsDirection = physicsDirection;
        this.physicsExtra = physicsExtra;
        this.physicsGravity = physicsGravity;
        this.physicsInheritVelocity = physicsInheritVelocity;
        this.physicsResistance = physicsResistance;
        this.physicsVelocity = physicsVelocity;
        this.producerPosition = producerPosition;
        this.producerRadiusX = producerRadiusX;
        this.producerRadiusY = producerRadiusY;
        this.randomSeed = null;
    }

    /**
     * Creates options for `CreateParticleEmitter2DOptions` with positional values.
     */
    public CreateParticleEmitter2DOptions(Double birthRate, Double longevity, Vector2 producerPosition, Double producerRadiusX, Double producerRadiusY, Long physicsAnimation, Double physicsVelocity, Double physicsInheritVelocity, Double physicsGravity, Double physicsResistance, Double physicsDirection, Double physicsExtra, Long particleParticleType, Double particleBirthSize, Double particleDeathSize, Double particleSizeVariation, Long particleOpacityMap, Double particleMaxOpacity, Boolean particleSourceAlphaInheritance, Long particleColorMap, Color4 particleBirthColor) {
        this.birthRate = birthRate;
        this.longevity = longevity;
        this.particleBirthColor = particleBirthColor;
        this.particleBirthSize = particleBirthSize;
        this.particleColorMap = particleColorMap;
        this.particleDeathColor = null;
        this.particleDeathSize = particleDeathSize;
        this.particleMaxOpacity = particleMaxOpacity;
        this.particleOpacityMap = particleOpacityMap;
        this.particleParticleType = particleParticleType;
        this.particleSizeVariation = particleSizeVariation;
        this.particleSourceAlphaInheritance = particleSourceAlphaInheritance;
        this.particleTransferMode = null;
        this.physicsAnimation = physicsAnimation;
        this.physicsDirection = physicsDirection;
        this.physicsExtra = physicsExtra;
        this.physicsGravity = physicsGravity;
        this.physicsInheritVelocity = physicsInheritVelocity;
        this.physicsResistance = physicsResistance;
        this.physicsVelocity = physicsVelocity;
        this.producerPosition = producerPosition;
        this.producerRadiusX = producerRadiusX;
        this.producerRadiusY = producerRadiusY;
        this.randomSeed = null;
    }

    /**
     * Creates options for `CreateParticleEmitter2DOptions` with positional values.
     */
    public CreateParticleEmitter2DOptions(Double birthRate, Double longevity, Vector2 producerPosition, Double producerRadiusX, Double producerRadiusY, Long physicsAnimation, Double physicsVelocity, Double physicsInheritVelocity, Double physicsGravity, Double physicsResistance, Double physicsDirection, Double physicsExtra, Long particleParticleType, Double particleBirthSize, Double particleDeathSize, Double particleSizeVariation, Long particleOpacityMap, Double particleMaxOpacity, Boolean particleSourceAlphaInheritance, Long particleColorMap, Color4 particleBirthColor, Color4 particleDeathColor) {
        this.birthRate = birthRate;
        this.longevity = longevity;
        this.particleBirthColor = particleBirthColor;
        this.particleBirthSize = particleBirthSize;
        this.particleColorMap = particleColorMap;
        this.particleDeathColor = particleDeathColor;
        this.particleDeathSize = particleDeathSize;
        this.particleMaxOpacity = particleMaxOpacity;
        this.particleOpacityMap = particleOpacityMap;
        this.particleParticleType = particleParticleType;
        this.particleSizeVariation = particleSizeVariation;
        this.particleSourceAlphaInheritance = particleSourceAlphaInheritance;
        this.particleTransferMode = null;
        this.physicsAnimation = physicsAnimation;
        this.physicsDirection = physicsDirection;
        this.physicsExtra = physicsExtra;
        this.physicsGravity = physicsGravity;
        this.physicsInheritVelocity = physicsInheritVelocity;
        this.physicsResistance = physicsResistance;
        this.physicsVelocity = physicsVelocity;
        this.producerPosition = producerPosition;
        this.producerRadiusX = producerRadiusX;
        this.producerRadiusY = producerRadiusY;
        this.randomSeed = null;
    }

    /**
     * Creates options for `CreateParticleEmitter2DOptions` with positional values.
     */
    public CreateParticleEmitter2DOptions(Double birthRate, Double longevity, Vector2 producerPosition, Double producerRadiusX, Double producerRadiusY, Long physicsAnimation, Double physicsVelocity, Double physicsInheritVelocity, Double physicsGravity, Double physicsResistance, Double physicsDirection, Double physicsExtra, Long particleParticleType, Double particleBirthSize, Double particleDeathSize, Double particleSizeVariation, Long particleOpacityMap, Double particleMaxOpacity, Boolean particleSourceAlphaInheritance, Long particleColorMap, Color4 particleBirthColor, Color4 particleDeathColor, Long particleTransferMode) {
        this.birthRate = birthRate;
        this.longevity = longevity;
        this.particleBirthColor = particleBirthColor;
        this.particleBirthSize = particleBirthSize;
        this.particleColorMap = particleColorMap;
        this.particleDeathColor = particleDeathColor;
        this.particleDeathSize = particleDeathSize;
        this.particleMaxOpacity = particleMaxOpacity;
        this.particleOpacityMap = particleOpacityMap;
        this.particleParticleType = particleParticleType;
        this.particleSizeVariation = particleSizeVariation;
        this.particleSourceAlphaInheritance = particleSourceAlphaInheritance;
        this.particleTransferMode = particleTransferMode;
        this.physicsAnimation = physicsAnimation;
        this.physicsDirection = physicsDirection;
        this.physicsExtra = physicsExtra;
        this.physicsGravity = physicsGravity;
        this.physicsInheritVelocity = physicsInheritVelocity;
        this.physicsResistance = physicsResistance;
        this.physicsVelocity = physicsVelocity;
        this.producerPosition = producerPosition;
        this.producerRadiusX = producerRadiusX;
        this.producerRadiusY = producerRadiusY;
        this.randomSeed = null;
    }

    /**
     * Creates options for `CreateParticleEmitter2DOptions` with positional values.
     */
    public CreateParticleEmitter2DOptions(Double birthRate, Double longevity, Vector2 producerPosition, Double producerRadiusX, Double producerRadiusY, Long physicsAnimation, Double physicsVelocity, Double physicsInheritVelocity, Double physicsGravity, Double physicsResistance, Double physicsDirection, Double physicsExtra, Long particleParticleType, Double particleBirthSize, Double particleDeathSize, Double particleSizeVariation, Long particleOpacityMap, Double particleMaxOpacity, Boolean particleSourceAlphaInheritance, Long particleColorMap, Color4 particleBirthColor, Color4 particleDeathColor, Long particleTransferMode, Double randomSeed) {
        this.birthRate = birthRate;
        this.longevity = longevity;
        this.particleBirthColor = particleBirthColor;
        this.particleBirthSize = particleBirthSize;
        this.particleColorMap = particleColorMap;
        this.particleDeathColor = particleDeathColor;
        this.particleDeathSize = particleDeathSize;
        this.particleMaxOpacity = particleMaxOpacity;
        this.particleOpacityMap = particleOpacityMap;
        this.particleParticleType = particleParticleType;
        this.particleSizeVariation = particleSizeVariation;
        this.particleSourceAlphaInheritance = particleSourceAlphaInheritance;
        this.particleTransferMode = particleTransferMode;
        this.physicsAnimation = physicsAnimation;
        this.physicsDirection = physicsDirection;
        this.physicsExtra = physicsExtra;
        this.physicsGravity = physicsGravity;
        this.physicsInheritVelocity = physicsInheritVelocity;
        this.physicsResistance = physicsResistance;
        this.physicsVelocity = physicsVelocity;
        this.producerPosition = producerPosition;
        this.producerRadiusX = producerRadiusX;
        this.producerRadiusY = producerRadiusY;
        this.randomSeed = randomSeed;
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
     * Builder for {@link CreateParticleEmitter2DOptions}.
     */
    public static final class Builder {
        private Double birthRate;
        private Double longevity;
        private Color4 particleBirthColor;
        private Double particleBirthSize;
        private Long particleColorMap;
        private Color4 particleDeathColor;
        private Double particleDeathSize;
        private Double particleMaxOpacity;
        private Long particleOpacityMap;
        private Long particleParticleType;
        private Double particleSizeVariation;
        private Boolean particleSourceAlphaInheritance;
        private Long particleTransferMode;
        private Long physicsAnimation;
        private Double physicsDirection;
        private Double physicsExtra;
        private Double physicsGravity;
        private Double physicsInheritVelocity;
        private Double physicsResistance;
        private Double physicsVelocity;
        private Vector2 producerPosition;
        private Double producerRadiusX;
        private Double producerRadiusY;
        private Double randomSeed;

        /**
         * Birth Rate [range 0..100].
         */
        public Builder birthRate(Double value) {
            this.birthRate = value;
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
         * Birth Color.
         */
        public Builder particleBirthColor(Color4 value) {
            this.particleBirthColor = value;
            return this;
        }

        /**
         * Birth Size [range 0..20].
         */
        public Builder particleBirthSize(Double value) {
            this.particleBirthSize = value;
            return this;
        }

        /**
         * Color Map (0: Birth to Death, 1: Origin to Death, 2: Origin Constant).
         */
        public Builder particleColorMap(Long value) {
            this.particleColorMap = value;
            return this;
        }

        /**
         * Death Color.
         */
        public Builder particleDeathColor(Color4 value) {
            this.particleDeathColor = value;
            return this;
        }

        /**
         * Death Size [range 0..20].
         */
        public Builder particleDeathSize(Double value) {
            this.particleDeathSize = value;
            return this;
        }

        /**
         * Max Opacity [range 0..100].
         */
        public Builder particleMaxOpacity(Double value) {
            this.particleMaxOpacity = value;
            return this;
        }

        /**
         * Opacity Map (0: Fade In and Out, 1: Constant, 2: Fade In, 3: Fade Out).
         */
        public Builder particleOpacityMap(Long value) {
            this.particleOpacityMap = value;
            return this;
        }

        /**
         * Particle Type (0: Line, 1: Shaded Sphere, 2: Faded Sphere, 3: Bubble, 4: Star, 5: Motion Polygon, 6: Tri-Polygon, 7: Cube, 8: Textured Square).
         */
        public Builder particleParticleType(Long value) {
            this.particleParticleType = value;
            return this;
        }

        /**
         * Size Variation [range 0..100].
         */
        public Builder particleSizeVariation(Double value) {
            this.particleSizeVariation = value;
            return this;
        }

        /**
         * Source Alpha Inheritance.
         */
        public Builder particleSourceAlphaInheritance(Boolean value) {
            this.particleSourceAlphaInheritance = value;
            return this;
        }

        /**
         * Transfer Mode (0: Composite, 1: Screen, 2: Add, 3: Black Matte).
         */
        public Builder particleTransferMode(Long value) {
            this.particleTransferMode = value;
            return this;
        }

        /**
         * Animation (0: Explosive, 1: Direction Axis, 2: Cone Axis, 3: Viscouse, 4: Twirly, 5: Vortex, 6: Fire, 7: Jet Sideways, 8: Fractal Omni, 9: Fractal Uni).
         */
        public Builder physicsAnimation(Long value) {
            this.physicsAnimation = value;
            return this;
        }

        /**
         * Direction.
         */
        public Builder physicsDirection(Double value) {
            this.physicsDirection = value;
            return this;
        }

        /**
         * Extra [range 0..10].
         */
        public Builder physicsExtra(Double value) {
            this.physicsExtra = value;
            return this;
        }

        /**
         * Gravity [range -20..20].
         */
        public Builder physicsGravity(Double value) {
            this.physicsGravity = value;
            return this;
        }

        /**
         * Inherit Velocity % [range -100..100].
         */
        public Builder physicsInheritVelocity(Double value) {
            this.physicsInheritVelocity = value;
            return this;
        }

        /**
         * Resistance [range 0..20].
         */
        public Builder physicsResistance(Double value) {
            this.physicsResistance = value;
            return this;
        }

        /**
         * Velocity [range -20..20].
         */
        public Builder physicsVelocity(Double value) {
            this.physicsVelocity = value;
            return this;
        }

        /**
         * Position.
         */
        public Builder producerPosition(Vector2 value) {
            this.producerPosition = value;
            return this;
        }

        /**
         * Radius X [range 0..2000].
         */
        public Builder producerRadiusX(Double value) {
            this.producerRadiusX = value;
            return this;
        }

        /**
         * Radius Y [range 0..2000].
         */
        public Builder producerRadiusY(Double value) {
            this.producerRadiusY = value;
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
         * Builds the options.
         *
         * @return the built options
         */
        public CreateParticleEmitter2DOptions build() {
            return new CreateParticleEmitter2DOptions(this);
        }
    }
}
