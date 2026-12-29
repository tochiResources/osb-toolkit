package moe.tochi.osbtk.client;

import moe.tochi.osbtk.model.Color4;
import java.util.List;
import java.util.Map;

/**
 * Request to create the `Particle Emitter 3D` Simulation effect.
 */
public final class CreateParticleEmitter3DOptions {
    /**
     * Birth Rate [range 0..100].
     */
    public final Double birthRate;
    /**
     * Composite With Original.
     */
    public final Boolean extrasCompositeWithOriginal;
    /**
     * Distance [range 0.01..100].
     */
    public final Double extrasDepthCueDistance;
    /**
     * Fog Color.
     */
    public final Color4 extrasDepthCueFogColor;
    /**
     * Type (0: None, 1: Fade, 2: Fog).
     */
    public final Long extrasDepthCueType;
    /**
     * Distance [range 0..100].
     */
    public final Double extrasEffectCameraDistance;
    /**
     * FOV [range 1..179].
     */
    public final Double extrasEffectCameraFov;
    /**
     * Rotation X.
     */
    public final Double extrasEffectCameraRotationX;
    /**
     * Rotation Y.
     */
    public final Double extrasEffectCameraRotationY;
    /**
     * Rotation Z.
     */
    public final Double extrasEffectCameraRotationZ;
    /**
     * Hold Particle Release.
     */
    public final Boolean extrasHoldParticleRelease;
    /**
     * Light X [range -1..1].
     */
    public final Double extrasLightDirectionLightX;
    /**
     * Light Y [range -1..1].
     */
    public final Double extrasLightDirectionLightY;
    /**
     * Light Z [range -1..1].
     */
    public final Double extrasLightDirectionLightZ;
    /**
     * Random Seed [range 0..10000].
     */
    public final Double extrasRandomSeed;
    /**
     * Longevity (sec) [range 0..100].
     */
    public final Double longevity;
    /**
     * Birth Color.
     */
    public final Color4 particleBirthColor;
    /**
     * Birth Size [range 0..10].
     */
    public final Double particleBirthSize;
    /**
     * Color Map (0: Birth to Death, 1: Custom).
     */
    public final Long particleColorMap;
    /**
     * Color At 25%.
     */
    public final Color4 particleCustomColorMapColorAt25;
    /**
     * Color At 50%.
     */
    public final Color4 particleCustomColorMapColorAt50;
    /**
     * Color At 75%.
     */
    public final Color4 particleCustomColorMapColorAt75;
    /**
     * Color At Birth.
     */
    public final Color4 particleCustomColorMapColorAtBirth;
    /**
     * Color At Death.
     */
    public final Color4 particleCustomColorMapColorAtDeath;
    /**
     * Death Color.
     */
    public final Color4 particleDeathColor;
    /**
     * Death Size [range 0..10].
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
     * Rotation Axis (0: Z Axis, 1: X Axis, 2: Y Axis, 3: Random Axis).
     */
    public final Long particleRotationAxis;
    /**
     * Initial Rotation.
     */
    public final Double particleRotationInitial;
    /**
     * Random Initial Rotation [range 0..360].
     */
    public final Double particleRotationInitialVariation;
    /**
     * Rotation Speed (°/s) [range -3600..3600].
     */
    public final Double particleRotationSpeed;
    /**
     * Random Rotation Speed [range 0..100].
     */
    public final Double particleRotationSpeedVariation;
    /**
     * Size Variation [range 0..100].
     */
    public final Double particleSizeVariation;
    /**
     * Align To Direction.
     */
    public final Boolean particleTextureAlignToDirection;
    /**
     * Scatter [range 0..100].
     */
    public final Double particleTextureScatter;
    /**
     * Texture Layer.
     */
    public final Integer particleTextureTextureLayer;
    /**
     * Texture Time (0: Current, 1: Birth).
     */
    public final Long particleTextureTextureTime;
    /**
     * Transfer Mode (0: Composite, 1: Screen, 2: Add, 3: Black Matte).
     */
    public final Long particleTransferMode;
    /**
     * Volume Shade (approx.) [range 0..100].
     */
    public final Double particleVolumeShade;
    /**
     * Animation (0: Explosive, 1: Direction Axis, 2: Cone Axis, 3: Viscouse, 4: Twirly, 5: Vortex, 6: Fire, 7: Jet Sideways, 8: Fractal Omni, 9: Fractal Uni).
     */
    public final Long physicsAnimation;
    /**
     * Axis X [range -1..1].
     */
    public final Double physicsDirectionAxisAxisX;
    /**
     * Axis Y [range -1..1].
     */
    public final Double physicsDirectionAxisAxisY;
    /**
     * Axis Z [range -1..1].
     */
    public final Double physicsDirectionAxisAxisZ;
    /**
     * Extra [range 0..10].
     */
    public final Double physicsExtra;
    /**
     * Extra Angle.
     */
    public final Double physicsExtraAngle;
    /**
     * Bounce Spread [range 0..100].
     */
    public final Double physicsFloorBounceSpread;
    /**
     * Bounciness [range 0..200].
     */
    public final Double physicsFloorBounciness;
    /**
     * Floor Action (0: None, 1: Bounce, 2: Stick).
     */
    public final Long physicsFloorFloorAction;
    /**
     * Floor Position [range -10..10].
     */
    public final Double physicsFloorFloorPosition;
    /**
     * Particle Visibility (0: All, 1: Above Floor, 2: Below Floor).
     */
    public final Long physicsFloorParticleVisibility;
    /**
     * Random Bounciness [range 0..100].
     */
    public final Double physicsFloorRandomBounciness;
    /**
     * Render Animation.
     */
    public final Boolean physicsFloorRenderAnimation;
    /**
     * Gravity [range -10..10].
     */
    public final Double physicsGravity;
    /**
     * Gravity X [range -1..1].
     */
    public final Double physicsGravityVectorGravityX;
    /**
     * Gravity Y [range -1..1].
     */
    public final Double physicsGravityVectorGravityY;
    /**
     * Gravity Z [range -1..1].
     */
    public final Double physicsGravityVectorGravityZ;
    /**
     * Inherit Velocity % [range -100..100].
     */
    public final Double physicsInheritVelocity;
    /**
     * Resistance [range 0..20].
     */
    public final Double physicsResistance;
    /**
     * Velocity [range -10..10].
     */
    public final Double physicsVelocity;
    /**
     * Position X [range -10..10].
     */
    public final Double producerProducerX;
    /**
     * Position Y [range -10..10].
     */
    public final Double producerProducerY;
    /**
     * Position Z [range -10..10].
     */
    public final Double producerProducerZ;
    /**
     * Radius X [range 0..10].
     */
    public final Double producerRadiusX;
    /**
     * Radius Y [range 0..10].
     */
    public final Double producerRadiusY;
    /**
     * Radius Z [range 0..10].
     */
    public final Double producerRadiusZ;

    private CreateParticleEmitter3DOptions(Builder builder) {
        this.birthRate = builder.birthRate;
        this.extrasCompositeWithOriginal = builder.extrasCompositeWithOriginal;
        this.extrasDepthCueDistance = builder.extrasDepthCueDistance;
        this.extrasDepthCueFogColor = builder.extrasDepthCueFogColor;
        this.extrasDepthCueType = builder.extrasDepthCueType;
        this.extrasEffectCameraDistance = builder.extrasEffectCameraDistance;
        this.extrasEffectCameraFov = builder.extrasEffectCameraFov;
        this.extrasEffectCameraRotationX = builder.extrasEffectCameraRotationX;
        this.extrasEffectCameraRotationY = builder.extrasEffectCameraRotationY;
        this.extrasEffectCameraRotationZ = builder.extrasEffectCameraRotationZ;
        this.extrasHoldParticleRelease = builder.extrasHoldParticleRelease;
        this.extrasLightDirectionLightX = builder.extrasLightDirectionLightX;
        this.extrasLightDirectionLightY = builder.extrasLightDirectionLightY;
        this.extrasLightDirectionLightZ = builder.extrasLightDirectionLightZ;
        this.extrasRandomSeed = builder.extrasRandomSeed;
        this.longevity = builder.longevity;
        this.particleBirthColor = builder.particleBirthColor;
        this.particleBirthSize = builder.particleBirthSize;
        this.particleColorMap = builder.particleColorMap;
        this.particleCustomColorMapColorAt25 = builder.particleCustomColorMapColorAt25;
        this.particleCustomColorMapColorAt50 = builder.particleCustomColorMapColorAt50;
        this.particleCustomColorMapColorAt75 = builder.particleCustomColorMapColorAt75;
        this.particleCustomColorMapColorAtBirth = builder.particleCustomColorMapColorAtBirth;
        this.particleCustomColorMapColorAtDeath = builder.particleCustomColorMapColorAtDeath;
        this.particleDeathColor = builder.particleDeathColor;
        this.particleDeathSize = builder.particleDeathSize;
        this.particleMaxOpacity = builder.particleMaxOpacity;
        this.particleOpacityMap = builder.particleOpacityMap;
        this.particleParticleType = builder.particleParticleType;
        this.particleRotationAxis = builder.particleRotationAxis;
        this.particleRotationInitial = builder.particleRotationInitial;
        this.particleRotationInitialVariation = builder.particleRotationInitialVariation;
        this.particleRotationSpeed = builder.particleRotationSpeed;
        this.particleRotationSpeedVariation = builder.particleRotationSpeedVariation;
        this.particleSizeVariation = builder.particleSizeVariation;
        this.particleTextureAlignToDirection = builder.particleTextureAlignToDirection;
        this.particleTextureScatter = builder.particleTextureScatter;
        this.particleTextureTextureLayer = builder.particleTextureTextureLayer;
        this.particleTextureTextureTime = builder.particleTextureTextureTime;
        this.particleTransferMode = builder.particleTransferMode;
        this.particleVolumeShade = builder.particleVolumeShade;
        this.physicsAnimation = builder.physicsAnimation;
        this.physicsDirectionAxisAxisX = builder.physicsDirectionAxisAxisX;
        this.physicsDirectionAxisAxisY = builder.physicsDirectionAxisAxisY;
        this.physicsDirectionAxisAxisZ = builder.physicsDirectionAxisAxisZ;
        this.physicsExtra = builder.physicsExtra;
        this.physicsExtraAngle = builder.physicsExtraAngle;
        this.physicsFloorBounceSpread = builder.physicsFloorBounceSpread;
        this.physicsFloorBounciness = builder.physicsFloorBounciness;
        this.physicsFloorFloorAction = builder.physicsFloorFloorAction;
        this.physicsFloorFloorPosition = builder.physicsFloorFloorPosition;
        this.physicsFloorParticleVisibility = builder.physicsFloorParticleVisibility;
        this.physicsFloorRandomBounciness = builder.physicsFloorRandomBounciness;
        this.physicsFloorRenderAnimation = builder.physicsFloorRenderAnimation;
        this.physicsGravity = builder.physicsGravity;
        this.physicsGravityVectorGravityX = builder.physicsGravityVectorGravityX;
        this.physicsGravityVectorGravityY = builder.physicsGravityVectorGravityY;
        this.physicsGravityVectorGravityZ = builder.physicsGravityVectorGravityZ;
        this.physicsInheritVelocity = builder.physicsInheritVelocity;
        this.physicsResistance = builder.physicsResistance;
        this.physicsVelocity = builder.physicsVelocity;
        this.producerProducerX = builder.producerProducerX;
        this.producerProducerY = builder.producerProducerY;
        this.producerProducerZ = builder.producerProducerZ;
        this.producerRadiusX = builder.producerRadiusX;
        this.producerRadiusY = builder.producerRadiusY;
        this.producerRadiusZ = builder.producerRadiusZ;
    }

    /**
     * Creates options for `CreateParticleEmitter3DOptions` with positional values.
     */
    public CreateParticleEmitter3DOptions() {
        this.birthRate = null;
        this.extrasCompositeWithOriginal = null;
        this.extrasDepthCueDistance = null;
        this.extrasDepthCueFogColor = null;
        this.extrasDepthCueType = null;
        this.extrasEffectCameraDistance = null;
        this.extrasEffectCameraFov = null;
        this.extrasEffectCameraRotationX = null;
        this.extrasEffectCameraRotationY = null;
        this.extrasEffectCameraRotationZ = null;
        this.extrasHoldParticleRelease = null;
        this.extrasLightDirectionLightX = null;
        this.extrasLightDirectionLightY = null;
        this.extrasLightDirectionLightZ = null;
        this.extrasRandomSeed = null;
        this.longevity = null;
        this.particleBirthColor = null;
        this.particleBirthSize = null;
        this.particleColorMap = null;
        this.particleCustomColorMapColorAt25 = null;
        this.particleCustomColorMapColorAt50 = null;
        this.particleCustomColorMapColorAt75 = null;
        this.particleCustomColorMapColorAtBirth = null;
        this.particleCustomColorMapColorAtDeath = null;
        this.particleDeathColor = null;
        this.particleDeathSize = null;
        this.particleMaxOpacity = null;
        this.particleOpacityMap = null;
        this.particleParticleType = null;
        this.particleRotationAxis = null;
        this.particleRotationInitial = null;
        this.particleRotationInitialVariation = null;
        this.particleRotationSpeed = null;
        this.particleRotationSpeedVariation = null;
        this.particleSizeVariation = null;
        this.particleTextureAlignToDirection = null;
        this.particleTextureScatter = null;
        this.particleTextureTextureLayer = null;
        this.particleTextureTextureTime = null;
        this.particleTransferMode = null;
        this.particleVolumeShade = null;
        this.physicsAnimation = null;
        this.physicsDirectionAxisAxisX = null;
        this.physicsDirectionAxisAxisY = null;
        this.physicsDirectionAxisAxisZ = null;
        this.physicsExtra = null;
        this.physicsExtraAngle = null;
        this.physicsFloorBounceSpread = null;
        this.physicsFloorBounciness = null;
        this.physicsFloorFloorAction = null;
        this.physicsFloorFloorPosition = null;
        this.physicsFloorParticleVisibility = null;
        this.physicsFloorRandomBounciness = null;
        this.physicsFloorRenderAnimation = null;
        this.physicsGravity = null;
        this.physicsGravityVectorGravityX = null;
        this.physicsGravityVectorGravityY = null;
        this.physicsGravityVectorGravityZ = null;
        this.physicsInheritVelocity = null;
        this.physicsResistance = null;
        this.physicsVelocity = null;
        this.producerProducerX = null;
        this.producerProducerY = null;
        this.producerProducerZ = null;
        this.producerRadiusX = null;
        this.producerRadiusY = null;
        this.producerRadiusZ = null;
    }

    /**
     * Creates options for `CreateParticleEmitter3DOptions` with positional values.
     */
    public CreateParticleEmitter3DOptions(Double birthRate) {
        this.birthRate = birthRate;
        this.extrasCompositeWithOriginal = null;
        this.extrasDepthCueDistance = null;
        this.extrasDepthCueFogColor = null;
        this.extrasDepthCueType = null;
        this.extrasEffectCameraDistance = null;
        this.extrasEffectCameraFov = null;
        this.extrasEffectCameraRotationX = null;
        this.extrasEffectCameraRotationY = null;
        this.extrasEffectCameraRotationZ = null;
        this.extrasHoldParticleRelease = null;
        this.extrasLightDirectionLightX = null;
        this.extrasLightDirectionLightY = null;
        this.extrasLightDirectionLightZ = null;
        this.extrasRandomSeed = null;
        this.longevity = null;
        this.particleBirthColor = null;
        this.particleBirthSize = null;
        this.particleColorMap = null;
        this.particleCustomColorMapColorAt25 = null;
        this.particleCustomColorMapColorAt50 = null;
        this.particleCustomColorMapColorAt75 = null;
        this.particleCustomColorMapColorAtBirth = null;
        this.particleCustomColorMapColorAtDeath = null;
        this.particleDeathColor = null;
        this.particleDeathSize = null;
        this.particleMaxOpacity = null;
        this.particleOpacityMap = null;
        this.particleParticleType = null;
        this.particleRotationAxis = null;
        this.particleRotationInitial = null;
        this.particleRotationInitialVariation = null;
        this.particleRotationSpeed = null;
        this.particleRotationSpeedVariation = null;
        this.particleSizeVariation = null;
        this.particleTextureAlignToDirection = null;
        this.particleTextureScatter = null;
        this.particleTextureTextureLayer = null;
        this.particleTextureTextureTime = null;
        this.particleTransferMode = null;
        this.particleVolumeShade = null;
        this.physicsAnimation = null;
        this.physicsDirectionAxisAxisX = null;
        this.physicsDirectionAxisAxisY = null;
        this.physicsDirectionAxisAxisZ = null;
        this.physicsExtra = null;
        this.physicsExtraAngle = null;
        this.physicsFloorBounceSpread = null;
        this.physicsFloorBounciness = null;
        this.physicsFloorFloorAction = null;
        this.physicsFloorFloorPosition = null;
        this.physicsFloorParticleVisibility = null;
        this.physicsFloorRandomBounciness = null;
        this.physicsFloorRenderAnimation = null;
        this.physicsGravity = null;
        this.physicsGravityVectorGravityX = null;
        this.physicsGravityVectorGravityY = null;
        this.physicsGravityVectorGravityZ = null;
        this.physicsInheritVelocity = null;
        this.physicsResistance = null;
        this.physicsVelocity = null;
        this.producerProducerX = null;
        this.producerProducerY = null;
        this.producerProducerZ = null;
        this.producerRadiusX = null;
        this.producerRadiusY = null;
        this.producerRadiusZ = null;
    }

    /**
     * Creates options for `CreateParticleEmitter3DOptions` with positional values.
     */
    public CreateParticleEmitter3DOptions(Double birthRate, Double longevity) {
        this.birthRate = birthRate;
        this.extrasCompositeWithOriginal = null;
        this.extrasDepthCueDistance = null;
        this.extrasDepthCueFogColor = null;
        this.extrasDepthCueType = null;
        this.extrasEffectCameraDistance = null;
        this.extrasEffectCameraFov = null;
        this.extrasEffectCameraRotationX = null;
        this.extrasEffectCameraRotationY = null;
        this.extrasEffectCameraRotationZ = null;
        this.extrasHoldParticleRelease = null;
        this.extrasLightDirectionLightX = null;
        this.extrasLightDirectionLightY = null;
        this.extrasLightDirectionLightZ = null;
        this.extrasRandomSeed = null;
        this.longevity = longevity;
        this.particleBirthColor = null;
        this.particleBirthSize = null;
        this.particleColorMap = null;
        this.particleCustomColorMapColorAt25 = null;
        this.particleCustomColorMapColorAt50 = null;
        this.particleCustomColorMapColorAt75 = null;
        this.particleCustomColorMapColorAtBirth = null;
        this.particleCustomColorMapColorAtDeath = null;
        this.particleDeathColor = null;
        this.particleDeathSize = null;
        this.particleMaxOpacity = null;
        this.particleOpacityMap = null;
        this.particleParticleType = null;
        this.particleRotationAxis = null;
        this.particleRotationInitial = null;
        this.particleRotationInitialVariation = null;
        this.particleRotationSpeed = null;
        this.particleRotationSpeedVariation = null;
        this.particleSizeVariation = null;
        this.particleTextureAlignToDirection = null;
        this.particleTextureScatter = null;
        this.particleTextureTextureLayer = null;
        this.particleTextureTextureTime = null;
        this.particleTransferMode = null;
        this.particleVolumeShade = null;
        this.physicsAnimation = null;
        this.physicsDirectionAxisAxisX = null;
        this.physicsDirectionAxisAxisY = null;
        this.physicsDirectionAxisAxisZ = null;
        this.physicsExtra = null;
        this.physicsExtraAngle = null;
        this.physicsFloorBounceSpread = null;
        this.physicsFloorBounciness = null;
        this.physicsFloorFloorAction = null;
        this.physicsFloorFloorPosition = null;
        this.physicsFloorParticleVisibility = null;
        this.physicsFloorRandomBounciness = null;
        this.physicsFloorRenderAnimation = null;
        this.physicsGravity = null;
        this.physicsGravityVectorGravityX = null;
        this.physicsGravityVectorGravityY = null;
        this.physicsGravityVectorGravityZ = null;
        this.physicsInheritVelocity = null;
        this.physicsResistance = null;
        this.physicsVelocity = null;
        this.producerProducerX = null;
        this.producerProducerY = null;
        this.producerProducerZ = null;
        this.producerRadiusX = null;
        this.producerRadiusY = null;
        this.producerRadiusZ = null;
    }

    /**
     * Creates options for `CreateParticleEmitter3DOptions` with positional values.
     */
    public CreateParticleEmitter3DOptions(Double birthRate, Double longevity, Double producerProducerX) {
        this.birthRate = birthRate;
        this.extrasCompositeWithOriginal = null;
        this.extrasDepthCueDistance = null;
        this.extrasDepthCueFogColor = null;
        this.extrasDepthCueType = null;
        this.extrasEffectCameraDistance = null;
        this.extrasEffectCameraFov = null;
        this.extrasEffectCameraRotationX = null;
        this.extrasEffectCameraRotationY = null;
        this.extrasEffectCameraRotationZ = null;
        this.extrasHoldParticleRelease = null;
        this.extrasLightDirectionLightX = null;
        this.extrasLightDirectionLightY = null;
        this.extrasLightDirectionLightZ = null;
        this.extrasRandomSeed = null;
        this.longevity = longevity;
        this.particleBirthColor = null;
        this.particleBirthSize = null;
        this.particleColorMap = null;
        this.particleCustomColorMapColorAt25 = null;
        this.particleCustomColorMapColorAt50 = null;
        this.particleCustomColorMapColorAt75 = null;
        this.particleCustomColorMapColorAtBirth = null;
        this.particleCustomColorMapColorAtDeath = null;
        this.particleDeathColor = null;
        this.particleDeathSize = null;
        this.particleMaxOpacity = null;
        this.particleOpacityMap = null;
        this.particleParticleType = null;
        this.particleRotationAxis = null;
        this.particleRotationInitial = null;
        this.particleRotationInitialVariation = null;
        this.particleRotationSpeed = null;
        this.particleRotationSpeedVariation = null;
        this.particleSizeVariation = null;
        this.particleTextureAlignToDirection = null;
        this.particleTextureScatter = null;
        this.particleTextureTextureLayer = null;
        this.particleTextureTextureTime = null;
        this.particleTransferMode = null;
        this.particleVolumeShade = null;
        this.physicsAnimation = null;
        this.physicsDirectionAxisAxisX = null;
        this.physicsDirectionAxisAxisY = null;
        this.physicsDirectionAxisAxisZ = null;
        this.physicsExtra = null;
        this.physicsExtraAngle = null;
        this.physicsFloorBounceSpread = null;
        this.physicsFloorBounciness = null;
        this.physicsFloorFloorAction = null;
        this.physicsFloorFloorPosition = null;
        this.physicsFloorParticleVisibility = null;
        this.physicsFloorRandomBounciness = null;
        this.physicsFloorRenderAnimation = null;
        this.physicsGravity = null;
        this.physicsGravityVectorGravityX = null;
        this.physicsGravityVectorGravityY = null;
        this.physicsGravityVectorGravityZ = null;
        this.physicsInheritVelocity = null;
        this.physicsResistance = null;
        this.physicsVelocity = null;
        this.producerProducerX = producerProducerX;
        this.producerProducerY = null;
        this.producerProducerZ = null;
        this.producerRadiusX = null;
        this.producerRadiusY = null;
        this.producerRadiusZ = null;
    }

    /**
     * Creates options for `CreateParticleEmitter3DOptions` with positional values.
     */
    public CreateParticleEmitter3DOptions(Double birthRate, Double longevity, Double producerProducerX, Double producerProducerY) {
        this.birthRate = birthRate;
        this.extrasCompositeWithOriginal = null;
        this.extrasDepthCueDistance = null;
        this.extrasDepthCueFogColor = null;
        this.extrasDepthCueType = null;
        this.extrasEffectCameraDistance = null;
        this.extrasEffectCameraFov = null;
        this.extrasEffectCameraRotationX = null;
        this.extrasEffectCameraRotationY = null;
        this.extrasEffectCameraRotationZ = null;
        this.extrasHoldParticleRelease = null;
        this.extrasLightDirectionLightX = null;
        this.extrasLightDirectionLightY = null;
        this.extrasLightDirectionLightZ = null;
        this.extrasRandomSeed = null;
        this.longevity = longevity;
        this.particleBirthColor = null;
        this.particleBirthSize = null;
        this.particleColorMap = null;
        this.particleCustomColorMapColorAt25 = null;
        this.particleCustomColorMapColorAt50 = null;
        this.particleCustomColorMapColorAt75 = null;
        this.particleCustomColorMapColorAtBirth = null;
        this.particleCustomColorMapColorAtDeath = null;
        this.particleDeathColor = null;
        this.particleDeathSize = null;
        this.particleMaxOpacity = null;
        this.particleOpacityMap = null;
        this.particleParticleType = null;
        this.particleRotationAxis = null;
        this.particleRotationInitial = null;
        this.particleRotationInitialVariation = null;
        this.particleRotationSpeed = null;
        this.particleRotationSpeedVariation = null;
        this.particleSizeVariation = null;
        this.particleTextureAlignToDirection = null;
        this.particleTextureScatter = null;
        this.particleTextureTextureLayer = null;
        this.particleTextureTextureTime = null;
        this.particleTransferMode = null;
        this.particleVolumeShade = null;
        this.physicsAnimation = null;
        this.physicsDirectionAxisAxisX = null;
        this.physicsDirectionAxisAxisY = null;
        this.physicsDirectionAxisAxisZ = null;
        this.physicsExtra = null;
        this.physicsExtraAngle = null;
        this.physicsFloorBounceSpread = null;
        this.physicsFloorBounciness = null;
        this.physicsFloorFloorAction = null;
        this.physicsFloorFloorPosition = null;
        this.physicsFloorParticleVisibility = null;
        this.physicsFloorRandomBounciness = null;
        this.physicsFloorRenderAnimation = null;
        this.physicsGravity = null;
        this.physicsGravityVectorGravityX = null;
        this.physicsGravityVectorGravityY = null;
        this.physicsGravityVectorGravityZ = null;
        this.physicsInheritVelocity = null;
        this.physicsResistance = null;
        this.physicsVelocity = null;
        this.producerProducerX = producerProducerX;
        this.producerProducerY = producerProducerY;
        this.producerProducerZ = null;
        this.producerRadiusX = null;
        this.producerRadiusY = null;
        this.producerRadiusZ = null;
    }

    /**
     * Creates options for `CreateParticleEmitter3DOptions` with positional values.
     */
    public CreateParticleEmitter3DOptions(Double birthRate, Double longevity, Double producerProducerX, Double producerProducerY, Double producerProducerZ) {
        this.birthRate = birthRate;
        this.extrasCompositeWithOriginal = null;
        this.extrasDepthCueDistance = null;
        this.extrasDepthCueFogColor = null;
        this.extrasDepthCueType = null;
        this.extrasEffectCameraDistance = null;
        this.extrasEffectCameraFov = null;
        this.extrasEffectCameraRotationX = null;
        this.extrasEffectCameraRotationY = null;
        this.extrasEffectCameraRotationZ = null;
        this.extrasHoldParticleRelease = null;
        this.extrasLightDirectionLightX = null;
        this.extrasLightDirectionLightY = null;
        this.extrasLightDirectionLightZ = null;
        this.extrasRandomSeed = null;
        this.longevity = longevity;
        this.particleBirthColor = null;
        this.particleBirthSize = null;
        this.particleColorMap = null;
        this.particleCustomColorMapColorAt25 = null;
        this.particleCustomColorMapColorAt50 = null;
        this.particleCustomColorMapColorAt75 = null;
        this.particleCustomColorMapColorAtBirth = null;
        this.particleCustomColorMapColorAtDeath = null;
        this.particleDeathColor = null;
        this.particleDeathSize = null;
        this.particleMaxOpacity = null;
        this.particleOpacityMap = null;
        this.particleParticleType = null;
        this.particleRotationAxis = null;
        this.particleRotationInitial = null;
        this.particleRotationInitialVariation = null;
        this.particleRotationSpeed = null;
        this.particleRotationSpeedVariation = null;
        this.particleSizeVariation = null;
        this.particleTextureAlignToDirection = null;
        this.particleTextureScatter = null;
        this.particleTextureTextureLayer = null;
        this.particleTextureTextureTime = null;
        this.particleTransferMode = null;
        this.particleVolumeShade = null;
        this.physicsAnimation = null;
        this.physicsDirectionAxisAxisX = null;
        this.physicsDirectionAxisAxisY = null;
        this.physicsDirectionAxisAxisZ = null;
        this.physicsExtra = null;
        this.physicsExtraAngle = null;
        this.physicsFloorBounceSpread = null;
        this.physicsFloorBounciness = null;
        this.physicsFloorFloorAction = null;
        this.physicsFloorFloorPosition = null;
        this.physicsFloorParticleVisibility = null;
        this.physicsFloorRandomBounciness = null;
        this.physicsFloorRenderAnimation = null;
        this.physicsGravity = null;
        this.physicsGravityVectorGravityX = null;
        this.physicsGravityVectorGravityY = null;
        this.physicsGravityVectorGravityZ = null;
        this.physicsInheritVelocity = null;
        this.physicsResistance = null;
        this.physicsVelocity = null;
        this.producerProducerX = producerProducerX;
        this.producerProducerY = producerProducerY;
        this.producerProducerZ = producerProducerZ;
        this.producerRadiusX = null;
        this.producerRadiusY = null;
        this.producerRadiusZ = null;
    }

    /**
     * Creates options for `CreateParticleEmitter3DOptions` with positional values.
     */
    public CreateParticleEmitter3DOptions(Double birthRate, Double longevity, Double producerProducerX, Double producerProducerY, Double producerProducerZ, Double producerRadiusX) {
        this.birthRate = birthRate;
        this.extrasCompositeWithOriginal = null;
        this.extrasDepthCueDistance = null;
        this.extrasDepthCueFogColor = null;
        this.extrasDepthCueType = null;
        this.extrasEffectCameraDistance = null;
        this.extrasEffectCameraFov = null;
        this.extrasEffectCameraRotationX = null;
        this.extrasEffectCameraRotationY = null;
        this.extrasEffectCameraRotationZ = null;
        this.extrasHoldParticleRelease = null;
        this.extrasLightDirectionLightX = null;
        this.extrasLightDirectionLightY = null;
        this.extrasLightDirectionLightZ = null;
        this.extrasRandomSeed = null;
        this.longevity = longevity;
        this.particleBirthColor = null;
        this.particleBirthSize = null;
        this.particleColorMap = null;
        this.particleCustomColorMapColorAt25 = null;
        this.particleCustomColorMapColorAt50 = null;
        this.particleCustomColorMapColorAt75 = null;
        this.particleCustomColorMapColorAtBirth = null;
        this.particleCustomColorMapColorAtDeath = null;
        this.particleDeathColor = null;
        this.particleDeathSize = null;
        this.particleMaxOpacity = null;
        this.particleOpacityMap = null;
        this.particleParticleType = null;
        this.particleRotationAxis = null;
        this.particleRotationInitial = null;
        this.particleRotationInitialVariation = null;
        this.particleRotationSpeed = null;
        this.particleRotationSpeedVariation = null;
        this.particleSizeVariation = null;
        this.particleTextureAlignToDirection = null;
        this.particleTextureScatter = null;
        this.particleTextureTextureLayer = null;
        this.particleTextureTextureTime = null;
        this.particleTransferMode = null;
        this.particleVolumeShade = null;
        this.physicsAnimation = null;
        this.physicsDirectionAxisAxisX = null;
        this.physicsDirectionAxisAxisY = null;
        this.physicsDirectionAxisAxisZ = null;
        this.physicsExtra = null;
        this.physicsExtraAngle = null;
        this.physicsFloorBounceSpread = null;
        this.physicsFloorBounciness = null;
        this.physicsFloorFloorAction = null;
        this.physicsFloorFloorPosition = null;
        this.physicsFloorParticleVisibility = null;
        this.physicsFloorRandomBounciness = null;
        this.physicsFloorRenderAnimation = null;
        this.physicsGravity = null;
        this.physicsGravityVectorGravityX = null;
        this.physicsGravityVectorGravityY = null;
        this.physicsGravityVectorGravityZ = null;
        this.physicsInheritVelocity = null;
        this.physicsResistance = null;
        this.physicsVelocity = null;
        this.producerProducerX = producerProducerX;
        this.producerProducerY = producerProducerY;
        this.producerProducerZ = producerProducerZ;
        this.producerRadiusX = producerRadiusX;
        this.producerRadiusY = null;
        this.producerRadiusZ = null;
    }

    /**
     * Creates options for `CreateParticleEmitter3DOptions` with positional values.
     */
    public CreateParticleEmitter3DOptions(Double birthRate, Double longevity, Double producerProducerX, Double producerProducerY, Double producerProducerZ, Double producerRadiusX, Double producerRadiusY) {
        this.birthRate = birthRate;
        this.extrasCompositeWithOriginal = null;
        this.extrasDepthCueDistance = null;
        this.extrasDepthCueFogColor = null;
        this.extrasDepthCueType = null;
        this.extrasEffectCameraDistance = null;
        this.extrasEffectCameraFov = null;
        this.extrasEffectCameraRotationX = null;
        this.extrasEffectCameraRotationY = null;
        this.extrasEffectCameraRotationZ = null;
        this.extrasHoldParticleRelease = null;
        this.extrasLightDirectionLightX = null;
        this.extrasLightDirectionLightY = null;
        this.extrasLightDirectionLightZ = null;
        this.extrasRandomSeed = null;
        this.longevity = longevity;
        this.particleBirthColor = null;
        this.particleBirthSize = null;
        this.particleColorMap = null;
        this.particleCustomColorMapColorAt25 = null;
        this.particleCustomColorMapColorAt50 = null;
        this.particleCustomColorMapColorAt75 = null;
        this.particleCustomColorMapColorAtBirth = null;
        this.particleCustomColorMapColorAtDeath = null;
        this.particleDeathColor = null;
        this.particleDeathSize = null;
        this.particleMaxOpacity = null;
        this.particleOpacityMap = null;
        this.particleParticleType = null;
        this.particleRotationAxis = null;
        this.particleRotationInitial = null;
        this.particleRotationInitialVariation = null;
        this.particleRotationSpeed = null;
        this.particleRotationSpeedVariation = null;
        this.particleSizeVariation = null;
        this.particleTextureAlignToDirection = null;
        this.particleTextureScatter = null;
        this.particleTextureTextureLayer = null;
        this.particleTextureTextureTime = null;
        this.particleTransferMode = null;
        this.particleVolumeShade = null;
        this.physicsAnimation = null;
        this.physicsDirectionAxisAxisX = null;
        this.physicsDirectionAxisAxisY = null;
        this.physicsDirectionAxisAxisZ = null;
        this.physicsExtra = null;
        this.physicsExtraAngle = null;
        this.physicsFloorBounceSpread = null;
        this.physicsFloorBounciness = null;
        this.physicsFloorFloorAction = null;
        this.physicsFloorFloorPosition = null;
        this.physicsFloorParticleVisibility = null;
        this.physicsFloorRandomBounciness = null;
        this.physicsFloorRenderAnimation = null;
        this.physicsGravity = null;
        this.physicsGravityVectorGravityX = null;
        this.physicsGravityVectorGravityY = null;
        this.physicsGravityVectorGravityZ = null;
        this.physicsInheritVelocity = null;
        this.physicsResistance = null;
        this.physicsVelocity = null;
        this.producerProducerX = producerProducerX;
        this.producerProducerY = producerProducerY;
        this.producerProducerZ = producerProducerZ;
        this.producerRadiusX = producerRadiusX;
        this.producerRadiusY = producerRadiusY;
        this.producerRadiusZ = null;
    }

    /**
     * Creates options for `CreateParticleEmitter3DOptions` with positional values.
     */
    public CreateParticleEmitter3DOptions(Double birthRate, Double longevity, Double producerProducerX, Double producerProducerY, Double producerProducerZ, Double producerRadiusX, Double producerRadiusY, Double producerRadiusZ) {
        this.birthRate = birthRate;
        this.extrasCompositeWithOriginal = null;
        this.extrasDepthCueDistance = null;
        this.extrasDepthCueFogColor = null;
        this.extrasDepthCueType = null;
        this.extrasEffectCameraDistance = null;
        this.extrasEffectCameraFov = null;
        this.extrasEffectCameraRotationX = null;
        this.extrasEffectCameraRotationY = null;
        this.extrasEffectCameraRotationZ = null;
        this.extrasHoldParticleRelease = null;
        this.extrasLightDirectionLightX = null;
        this.extrasLightDirectionLightY = null;
        this.extrasLightDirectionLightZ = null;
        this.extrasRandomSeed = null;
        this.longevity = longevity;
        this.particleBirthColor = null;
        this.particleBirthSize = null;
        this.particleColorMap = null;
        this.particleCustomColorMapColorAt25 = null;
        this.particleCustomColorMapColorAt50 = null;
        this.particleCustomColorMapColorAt75 = null;
        this.particleCustomColorMapColorAtBirth = null;
        this.particleCustomColorMapColorAtDeath = null;
        this.particleDeathColor = null;
        this.particleDeathSize = null;
        this.particleMaxOpacity = null;
        this.particleOpacityMap = null;
        this.particleParticleType = null;
        this.particleRotationAxis = null;
        this.particleRotationInitial = null;
        this.particleRotationInitialVariation = null;
        this.particleRotationSpeed = null;
        this.particleRotationSpeedVariation = null;
        this.particleSizeVariation = null;
        this.particleTextureAlignToDirection = null;
        this.particleTextureScatter = null;
        this.particleTextureTextureLayer = null;
        this.particleTextureTextureTime = null;
        this.particleTransferMode = null;
        this.particleVolumeShade = null;
        this.physicsAnimation = null;
        this.physicsDirectionAxisAxisX = null;
        this.physicsDirectionAxisAxisY = null;
        this.physicsDirectionAxisAxisZ = null;
        this.physicsExtra = null;
        this.physicsExtraAngle = null;
        this.physicsFloorBounceSpread = null;
        this.physicsFloorBounciness = null;
        this.physicsFloorFloorAction = null;
        this.physicsFloorFloorPosition = null;
        this.physicsFloorParticleVisibility = null;
        this.physicsFloorRandomBounciness = null;
        this.physicsFloorRenderAnimation = null;
        this.physicsGravity = null;
        this.physicsGravityVectorGravityX = null;
        this.physicsGravityVectorGravityY = null;
        this.physicsGravityVectorGravityZ = null;
        this.physicsInheritVelocity = null;
        this.physicsResistance = null;
        this.physicsVelocity = null;
        this.producerProducerX = producerProducerX;
        this.producerProducerY = producerProducerY;
        this.producerProducerZ = producerProducerZ;
        this.producerRadiusX = producerRadiusX;
        this.producerRadiusY = producerRadiusY;
        this.producerRadiusZ = producerRadiusZ;
    }

    /**
     * Creates options for `CreateParticleEmitter3DOptions` with positional values.
     */
    public CreateParticleEmitter3DOptions(Double birthRate, Double longevity, Double producerProducerX, Double producerProducerY, Double producerProducerZ, Double producerRadiusX, Double producerRadiusY, Double producerRadiusZ, Long physicsAnimation) {
        this.birthRate = birthRate;
        this.extrasCompositeWithOriginal = null;
        this.extrasDepthCueDistance = null;
        this.extrasDepthCueFogColor = null;
        this.extrasDepthCueType = null;
        this.extrasEffectCameraDistance = null;
        this.extrasEffectCameraFov = null;
        this.extrasEffectCameraRotationX = null;
        this.extrasEffectCameraRotationY = null;
        this.extrasEffectCameraRotationZ = null;
        this.extrasHoldParticleRelease = null;
        this.extrasLightDirectionLightX = null;
        this.extrasLightDirectionLightY = null;
        this.extrasLightDirectionLightZ = null;
        this.extrasRandomSeed = null;
        this.longevity = longevity;
        this.particleBirthColor = null;
        this.particleBirthSize = null;
        this.particleColorMap = null;
        this.particleCustomColorMapColorAt25 = null;
        this.particleCustomColorMapColorAt50 = null;
        this.particleCustomColorMapColorAt75 = null;
        this.particleCustomColorMapColorAtBirth = null;
        this.particleCustomColorMapColorAtDeath = null;
        this.particleDeathColor = null;
        this.particleDeathSize = null;
        this.particleMaxOpacity = null;
        this.particleOpacityMap = null;
        this.particleParticleType = null;
        this.particleRotationAxis = null;
        this.particleRotationInitial = null;
        this.particleRotationInitialVariation = null;
        this.particleRotationSpeed = null;
        this.particleRotationSpeedVariation = null;
        this.particleSizeVariation = null;
        this.particleTextureAlignToDirection = null;
        this.particleTextureScatter = null;
        this.particleTextureTextureLayer = null;
        this.particleTextureTextureTime = null;
        this.particleTransferMode = null;
        this.particleVolumeShade = null;
        this.physicsAnimation = physicsAnimation;
        this.physicsDirectionAxisAxisX = null;
        this.physicsDirectionAxisAxisY = null;
        this.physicsDirectionAxisAxisZ = null;
        this.physicsExtra = null;
        this.physicsExtraAngle = null;
        this.physicsFloorBounceSpread = null;
        this.physicsFloorBounciness = null;
        this.physicsFloorFloorAction = null;
        this.physicsFloorFloorPosition = null;
        this.physicsFloorParticleVisibility = null;
        this.physicsFloorRandomBounciness = null;
        this.physicsFloorRenderAnimation = null;
        this.physicsGravity = null;
        this.physicsGravityVectorGravityX = null;
        this.physicsGravityVectorGravityY = null;
        this.physicsGravityVectorGravityZ = null;
        this.physicsInheritVelocity = null;
        this.physicsResistance = null;
        this.physicsVelocity = null;
        this.producerProducerX = producerProducerX;
        this.producerProducerY = producerProducerY;
        this.producerProducerZ = producerProducerZ;
        this.producerRadiusX = producerRadiusX;
        this.producerRadiusY = producerRadiusY;
        this.producerRadiusZ = producerRadiusZ;
    }

    /**
     * Creates options for `CreateParticleEmitter3DOptions` with positional values.
     */
    public CreateParticleEmitter3DOptions(Double birthRate, Double longevity, Double producerProducerX, Double producerProducerY, Double producerProducerZ, Double producerRadiusX, Double producerRadiusY, Double producerRadiusZ, Long physicsAnimation, Double physicsVelocity) {
        this.birthRate = birthRate;
        this.extrasCompositeWithOriginal = null;
        this.extrasDepthCueDistance = null;
        this.extrasDepthCueFogColor = null;
        this.extrasDepthCueType = null;
        this.extrasEffectCameraDistance = null;
        this.extrasEffectCameraFov = null;
        this.extrasEffectCameraRotationX = null;
        this.extrasEffectCameraRotationY = null;
        this.extrasEffectCameraRotationZ = null;
        this.extrasHoldParticleRelease = null;
        this.extrasLightDirectionLightX = null;
        this.extrasLightDirectionLightY = null;
        this.extrasLightDirectionLightZ = null;
        this.extrasRandomSeed = null;
        this.longevity = longevity;
        this.particleBirthColor = null;
        this.particleBirthSize = null;
        this.particleColorMap = null;
        this.particleCustomColorMapColorAt25 = null;
        this.particleCustomColorMapColorAt50 = null;
        this.particleCustomColorMapColorAt75 = null;
        this.particleCustomColorMapColorAtBirth = null;
        this.particleCustomColorMapColorAtDeath = null;
        this.particleDeathColor = null;
        this.particleDeathSize = null;
        this.particleMaxOpacity = null;
        this.particleOpacityMap = null;
        this.particleParticleType = null;
        this.particleRotationAxis = null;
        this.particleRotationInitial = null;
        this.particleRotationInitialVariation = null;
        this.particleRotationSpeed = null;
        this.particleRotationSpeedVariation = null;
        this.particleSizeVariation = null;
        this.particleTextureAlignToDirection = null;
        this.particleTextureScatter = null;
        this.particleTextureTextureLayer = null;
        this.particleTextureTextureTime = null;
        this.particleTransferMode = null;
        this.particleVolumeShade = null;
        this.physicsAnimation = physicsAnimation;
        this.physicsDirectionAxisAxisX = null;
        this.physicsDirectionAxisAxisY = null;
        this.physicsDirectionAxisAxisZ = null;
        this.physicsExtra = null;
        this.physicsExtraAngle = null;
        this.physicsFloorBounceSpread = null;
        this.physicsFloorBounciness = null;
        this.physicsFloorFloorAction = null;
        this.physicsFloorFloorPosition = null;
        this.physicsFloorParticleVisibility = null;
        this.physicsFloorRandomBounciness = null;
        this.physicsFloorRenderAnimation = null;
        this.physicsGravity = null;
        this.physicsGravityVectorGravityX = null;
        this.physicsGravityVectorGravityY = null;
        this.physicsGravityVectorGravityZ = null;
        this.physicsInheritVelocity = null;
        this.physicsResistance = null;
        this.physicsVelocity = physicsVelocity;
        this.producerProducerX = producerProducerX;
        this.producerProducerY = producerProducerY;
        this.producerProducerZ = producerProducerZ;
        this.producerRadiusX = producerRadiusX;
        this.producerRadiusY = producerRadiusY;
        this.producerRadiusZ = producerRadiusZ;
    }

    /**
     * Creates options for `CreateParticleEmitter3DOptions` with positional values.
     */
    public CreateParticleEmitter3DOptions(Double birthRate, Double longevity, Double producerProducerX, Double producerProducerY, Double producerProducerZ, Double producerRadiusX, Double producerRadiusY, Double producerRadiusZ, Long physicsAnimation, Double physicsVelocity, Double physicsInheritVelocity) {
        this.birthRate = birthRate;
        this.extrasCompositeWithOriginal = null;
        this.extrasDepthCueDistance = null;
        this.extrasDepthCueFogColor = null;
        this.extrasDepthCueType = null;
        this.extrasEffectCameraDistance = null;
        this.extrasEffectCameraFov = null;
        this.extrasEffectCameraRotationX = null;
        this.extrasEffectCameraRotationY = null;
        this.extrasEffectCameraRotationZ = null;
        this.extrasHoldParticleRelease = null;
        this.extrasLightDirectionLightX = null;
        this.extrasLightDirectionLightY = null;
        this.extrasLightDirectionLightZ = null;
        this.extrasRandomSeed = null;
        this.longevity = longevity;
        this.particleBirthColor = null;
        this.particleBirthSize = null;
        this.particleColorMap = null;
        this.particleCustomColorMapColorAt25 = null;
        this.particleCustomColorMapColorAt50 = null;
        this.particleCustomColorMapColorAt75 = null;
        this.particleCustomColorMapColorAtBirth = null;
        this.particleCustomColorMapColorAtDeath = null;
        this.particleDeathColor = null;
        this.particleDeathSize = null;
        this.particleMaxOpacity = null;
        this.particleOpacityMap = null;
        this.particleParticleType = null;
        this.particleRotationAxis = null;
        this.particleRotationInitial = null;
        this.particleRotationInitialVariation = null;
        this.particleRotationSpeed = null;
        this.particleRotationSpeedVariation = null;
        this.particleSizeVariation = null;
        this.particleTextureAlignToDirection = null;
        this.particleTextureScatter = null;
        this.particleTextureTextureLayer = null;
        this.particleTextureTextureTime = null;
        this.particleTransferMode = null;
        this.particleVolumeShade = null;
        this.physicsAnimation = physicsAnimation;
        this.physicsDirectionAxisAxisX = null;
        this.physicsDirectionAxisAxisY = null;
        this.physicsDirectionAxisAxisZ = null;
        this.physicsExtra = null;
        this.physicsExtraAngle = null;
        this.physicsFloorBounceSpread = null;
        this.physicsFloorBounciness = null;
        this.physicsFloorFloorAction = null;
        this.physicsFloorFloorPosition = null;
        this.physicsFloorParticleVisibility = null;
        this.physicsFloorRandomBounciness = null;
        this.physicsFloorRenderAnimation = null;
        this.physicsGravity = null;
        this.physicsGravityVectorGravityX = null;
        this.physicsGravityVectorGravityY = null;
        this.physicsGravityVectorGravityZ = null;
        this.physicsInheritVelocity = physicsInheritVelocity;
        this.physicsResistance = null;
        this.physicsVelocity = physicsVelocity;
        this.producerProducerX = producerProducerX;
        this.producerProducerY = producerProducerY;
        this.producerProducerZ = producerProducerZ;
        this.producerRadiusX = producerRadiusX;
        this.producerRadiusY = producerRadiusY;
        this.producerRadiusZ = producerRadiusZ;
    }

    /**
     * Creates options for `CreateParticleEmitter3DOptions` with positional values.
     */
    public CreateParticleEmitter3DOptions(Double birthRate, Double longevity, Double producerProducerX, Double producerProducerY, Double producerProducerZ, Double producerRadiusX, Double producerRadiusY, Double producerRadiusZ, Long physicsAnimation, Double physicsVelocity, Double physicsInheritVelocity, Double physicsGravity) {
        this.birthRate = birthRate;
        this.extrasCompositeWithOriginal = null;
        this.extrasDepthCueDistance = null;
        this.extrasDepthCueFogColor = null;
        this.extrasDepthCueType = null;
        this.extrasEffectCameraDistance = null;
        this.extrasEffectCameraFov = null;
        this.extrasEffectCameraRotationX = null;
        this.extrasEffectCameraRotationY = null;
        this.extrasEffectCameraRotationZ = null;
        this.extrasHoldParticleRelease = null;
        this.extrasLightDirectionLightX = null;
        this.extrasLightDirectionLightY = null;
        this.extrasLightDirectionLightZ = null;
        this.extrasRandomSeed = null;
        this.longevity = longevity;
        this.particleBirthColor = null;
        this.particleBirthSize = null;
        this.particleColorMap = null;
        this.particleCustomColorMapColorAt25 = null;
        this.particleCustomColorMapColorAt50 = null;
        this.particleCustomColorMapColorAt75 = null;
        this.particleCustomColorMapColorAtBirth = null;
        this.particleCustomColorMapColorAtDeath = null;
        this.particleDeathColor = null;
        this.particleDeathSize = null;
        this.particleMaxOpacity = null;
        this.particleOpacityMap = null;
        this.particleParticleType = null;
        this.particleRotationAxis = null;
        this.particleRotationInitial = null;
        this.particleRotationInitialVariation = null;
        this.particleRotationSpeed = null;
        this.particleRotationSpeedVariation = null;
        this.particleSizeVariation = null;
        this.particleTextureAlignToDirection = null;
        this.particleTextureScatter = null;
        this.particleTextureTextureLayer = null;
        this.particleTextureTextureTime = null;
        this.particleTransferMode = null;
        this.particleVolumeShade = null;
        this.physicsAnimation = physicsAnimation;
        this.physicsDirectionAxisAxisX = null;
        this.physicsDirectionAxisAxisY = null;
        this.physicsDirectionAxisAxisZ = null;
        this.physicsExtra = null;
        this.physicsExtraAngle = null;
        this.physicsFloorBounceSpread = null;
        this.physicsFloorBounciness = null;
        this.physicsFloorFloorAction = null;
        this.physicsFloorFloorPosition = null;
        this.physicsFloorParticleVisibility = null;
        this.physicsFloorRandomBounciness = null;
        this.physicsFloorRenderAnimation = null;
        this.physicsGravity = physicsGravity;
        this.physicsGravityVectorGravityX = null;
        this.physicsGravityVectorGravityY = null;
        this.physicsGravityVectorGravityZ = null;
        this.physicsInheritVelocity = physicsInheritVelocity;
        this.physicsResistance = null;
        this.physicsVelocity = physicsVelocity;
        this.producerProducerX = producerProducerX;
        this.producerProducerY = producerProducerY;
        this.producerProducerZ = producerProducerZ;
        this.producerRadiusX = producerRadiusX;
        this.producerRadiusY = producerRadiusY;
        this.producerRadiusZ = producerRadiusZ;
    }

    /**
     * Creates options for `CreateParticleEmitter3DOptions` with positional values.
     */
    public CreateParticleEmitter3DOptions(Double birthRate, Double longevity, Double producerProducerX, Double producerProducerY, Double producerProducerZ, Double producerRadiusX, Double producerRadiusY, Double producerRadiusZ, Long physicsAnimation, Double physicsVelocity, Double physicsInheritVelocity, Double physicsGravity, Double physicsResistance) {
        this.birthRate = birthRate;
        this.extrasCompositeWithOriginal = null;
        this.extrasDepthCueDistance = null;
        this.extrasDepthCueFogColor = null;
        this.extrasDepthCueType = null;
        this.extrasEffectCameraDistance = null;
        this.extrasEffectCameraFov = null;
        this.extrasEffectCameraRotationX = null;
        this.extrasEffectCameraRotationY = null;
        this.extrasEffectCameraRotationZ = null;
        this.extrasHoldParticleRelease = null;
        this.extrasLightDirectionLightX = null;
        this.extrasLightDirectionLightY = null;
        this.extrasLightDirectionLightZ = null;
        this.extrasRandomSeed = null;
        this.longevity = longevity;
        this.particleBirthColor = null;
        this.particleBirthSize = null;
        this.particleColorMap = null;
        this.particleCustomColorMapColorAt25 = null;
        this.particleCustomColorMapColorAt50 = null;
        this.particleCustomColorMapColorAt75 = null;
        this.particleCustomColorMapColorAtBirth = null;
        this.particleCustomColorMapColorAtDeath = null;
        this.particleDeathColor = null;
        this.particleDeathSize = null;
        this.particleMaxOpacity = null;
        this.particleOpacityMap = null;
        this.particleParticleType = null;
        this.particleRotationAxis = null;
        this.particleRotationInitial = null;
        this.particleRotationInitialVariation = null;
        this.particleRotationSpeed = null;
        this.particleRotationSpeedVariation = null;
        this.particleSizeVariation = null;
        this.particleTextureAlignToDirection = null;
        this.particleTextureScatter = null;
        this.particleTextureTextureLayer = null;
        this.particleTextureTextureTime = null;
        this.particleTransferMode = null;
        this.particleVolumeShade = null;
        this.physicsAnimation = physicsAnimation;
        this.physicsDirectionAxisAxisX = null;
        this.physicsDirectionAxisAxisY = null;
        this.physicsDirectionAxisAxisZ = null;
        this.physicsExtra = null;
        this.physicsExtraAngle = null;
        this.physicsFloorBounceSpread = null;
        this.physicsFloorBounciness = null;
        this.physicsFloorFloorAction = null;
        this.physicsFloorFloorPosition = null;
        this.physicsFloorParticleVisibility = null;
        this.physicsFloorRandomBounciness = null;
        this.physicsFloorRenderAnimation = null;
        this.physicsGravity = physicsGravity;
        this.physicsGravityVectorGravityX = null;
        this.physicsGravityVectorGravityY = null;
        this.physicsGravityVectorGravityZ = null;
        this.physicsInheritVelocity = physicsInheritVelocity;
        this.physicsResistance = physicsResistance;
        this.physicsVelocity = physicsVelocity;
        this.producerProducerX = producerProducerX;
        this.producerProducerY = producerProducerY;
        this.producerProducerZ = producerProducerZ;
        this.producerRadiusX = producerRadiusX;
        this.producerRadiusY = producerRadiusY;
        this.producerRadiusZ = producerRadiusZ;
    }

    /**
     * Creates options for `CreateParticleEmitter3DOptions` with positional values.
     */
    public CreateParticleEmitter3DOptions(Double birthRate, Double longevity, Double producerProducerX, Double producerProducerY, Double producerProducerZ, Double producerRadiusX, Double producerRadiusY, Double producerRadiusZ, Long physicsAnimation, Double physicsVelocity, Double physicsInheritVelocity, Double physicsGravity, Double physicsResistance, Double physicsExtra) {
        this.birthRate = birthRate;
        this.extrasCompositeWithOriginal = null;
        this.extrasDepthCueDistance = null;
        this.extrasDepthCueFogColor = null;
        this.extrasDepthCueType = null;
        this.extrasEffectCameraDistance = null;
        this.extrasEffectCameraFov = null;
        this.extrasEffectCameraRotationX = null;
        this.extrasEffectCameraRotationY = null;
        this.extrasEffectCameraRotationZ = null;
        this.extrasHoldParticleRelease = null;
        this.extrasLightDirectionLightX = null;
        this.extrasLightDirectionLightY = null;
        this.extrasLightDirectionLightZ = null;
        this.extrasRandomSeed = null;
        this.longevity = longevity;
        this.particleBirthColor = null;
        this.particleBirthSize = null;
        this.particleColorMap = null;
        this.particleCustomColorMapColorAt25 = null;
        this.particleCustomColorMapColorAt50 = null;
        this.particleCustomColorMapColorAt75 = null;
        this.particleCustomColorMapColorAtBirth = null;
        this.particleCustomColorMapColorAtDeath = null;
        this.particleDeathColor = null;
        this.particleDeathSize = null;
        this.particleMaxOpacity = null;
        this.particleOpacityMap = null;
        this.particleParticleType = null;
        this.particleRotationAxis = null;
        this.particleRotationInitial = null;
        this.particleRotationInitialVariation = null;
        this.particleRotationSpeed = null;
        this.particleRotationSpeedVariation = null;
        this.particleSizeVariation = null;
        this.particleTextureAlignToDirection = null;
        this.particleTextureScatter = null;
        this.particleTextureTextureLayer = null;
        this.particleTextureTextureTime = null;
        this.particleTransferMode = null;
        this.particleVolumeShade = null;
        this.physicsAnimation = physicsAnimation;
        this.physicsDirectionAxisAxisX = null;
        this.physicsDirectionAxisAxisY = null;
        this.physicsDirectionAxisAxisZ = null;
        this.physicsExtra = physicsExtra;
        this.physicsExtraAngle = null;
        this.physicsFloorBounceSpread = null;
        this.physicsFloorBounciness = null;
        this.physicsFloorFloorAction = null;
        this.physicsFloorFloorPosition = null;
        this.physicsFloorParticleVisibility = null;
        this.physicsFloorRandomBounciness = null;
        this.physicsFloorRenderAnimation = null;
        this.physicsGravity = physicsGravity;
        this.physicsGravityVectorGravityX = null;
        this.physicsGravityVectorGravityY = null;
        this.physicsGravityVectorGravityZ = null;
        this.physicsInheritVelocity = physicsInheritVelocity;
        this.physicsResistance = physicsResistance;
        this.physicsVelocity = physicsVelocity;
        this.producerProducerX = producerProducerX;
        this.producerProducerY = producerProducerY;
        this.producerProducerZ = producerProducerZ;
        this.producerRadiusX = producerRadiusX;
        this.producerRadiusY = producerRadiusY;
        this.producerRadiusZ = producerRadiusZ;
    }

    /**
     * Creates options for `CreateParticleEmitter3DOptions` with positional values.
     */
    public CreateParticleEmitter3DOptions(Double birthRate, Double longevity, Double producerProducerX, Double producerProducerY, Double producerProducerZ, Double producerRadiusX, Double producerRadiusY, Double producerRadiusZ, Long physicsAnimation, Double physicsVelocity, Double physicsInheritVelocity, Double physicsGravity, Double physicsResistance, Double physicsExtra, Double physicsExtraAngle) {
        this.birthRate = birthRate;
        this.extrasCompositeWithOriginal = null;
        this.extrasDepthCueDistance = null;
        this.extrasDepthCueFogColor = null;
        this.extrasDepthCueType = null;
        this.extrasEffectCameraDistance = null;
        this.extrasEffectCameraFov = null;
        this.extrasEffectCameraRotationX = null;
        this.extrasEffectCameraRotationY = null;
        this.extrasEffectCameraRotationZ = null;
        this.extrasHoldParticleRelease = null;
        this.extrasLightDirectionLightX = null;
        this.extrasLightDirectionLightY = null;
        this.extrasLightDirectionLightZ = null;
        this.extrasRandomSeed = null;
        this.longevity = longevity;
        this.particleBirthColor = null;
        this.particleBirthSize = null;
        this.particleColorMap = null;
        this.particleCustomColorMapColorAt25 = null;
        this.particleCustomColorMapColorAt50 = null;
        this.particleCustomColorMapColorAt75 = null;
        this.particleCustomColorMapColorAtBirth = null;
        this.particleCustomColorMapColorAtDeath = null;
        this.particleDeathColor = null;
        this.particleDeathSize = null;
        this.particleMaxOpacity = null;
        this.particleOpacityMap = null;
        this.particleParticleType = null;
        this.particleRotationAxis = null;
        this.particleRotationInitial = null;
        this.particleRotationInitialVariation = null;
        this.particleRotationSpeed = null;
        this.particleRotationSpeedVariation = null;
        this.particleSizeVariation = null;
        this.particleTextureAlignToDirection = null;
        this.particleTextureScatter = null;
        this.particleTextureTextureLayer = null;
        this.particleTextureTextureTime = null;
        this.particleTransferMode = null;
        this.particleVolumeShade = null;
        this.physicsAnimation = physicsAnimation;
        this.physicsDirectionAxisAxisX = null;
        this.physicsDirectionAxisAxisY = null;
        this.physicsDirectionAxisAxisZ = null;
        this.physicsExtra = physicsExtra;
        this.physicsExtraAngle = physicsExtraAngle;
        this.physicsFloorBounceSpread = null;
        this.physicsFloorBounciness = null;
        this.physicsFloorFloorAction = null;
        this.physicsFloorFloorPosition = null;
        this.physicsFloorParticleVisibility = null;
        this.physicsFloorRandomBounciness = null;
        this.physicsFloorRenderAnimation = null;
        this.physicsGravity = physicsGravity;
        this.physicsGravityVectorGravityX = null;
        this.physicsGravityVectorGravityY = null;
        this.physicsGravityVectorGravityZ = null;
        this.physicsInheritVelocity = physicsInheritVelocity;
        this.physicsResistance = physicsResistance;
        this.physicsVelocity = physicsVelocity;
        this.producerProducerX = producerProducerX;
        this.producerProducerY = producerProducerY;
        this.producerProducerZ = producerProducerZ;
        this.producerRadiusX = producerRadiusX;
        this.producerRadiusY = producerRadiusY;
        this.producerRadiusZ = producerRadiusZ;
    }

    /**
     * Creates options for `CreateParticleEmitter3DOptions` with positional values.
     */
    public CreateParticleEmitter3DOptions(Double birthRate, Double longevity, Double producerProducerX, Double producerProducerY, Double producerProducerZ, Double producerRadiusX, Double producerRadiusY, Double producerRadiusZ, Long physicsAnimation, Double physicsVelocity, Double physicsInheritVelocity, Double physicsGravity, Double physicsResistance, Double physicsExtra, Double physicsExtraAngle, Double physicsFloorFloorPosition) {
        this.birthRate = birthRate;
        this.extrasCompositeWithOriginal = null;
        this.extrasDepthCueDistance = null;
        this.extrasDepthCueFogColor = null;
        this.extrasDepthCueType = null;
        this.extrasEffectCameraDistance = null;
        this.extrasEffectCameraFov = null;
        this.extrasEffectCameraRotationX = null;
        this.extrasEffectCameraRotationY = null;
        this.extrasEffectCameraRotationZ = null;
        this.extrasHoldParticleRelease = null;
        this.extrasLightDirectionLightX = null;
        this.extrasLightDirectionLightY = null;
        this.extrasLightDirectionLightZ = null;
        this.extrasRandomSeed = null;
        this.longevity = longevity;
        this.particleBirthColor = null;
        this.particleBirthSize = null;
        this.particleColorMap = null;
        this.particleCustomColorMapColorAt25 = null;
        this.particleCustomColorMapColorAt50 = null;
        this.particleCustomColorMapColorAt75 = null;
        this.particleCustomColorMapColorAtBirth = null;
        this.particleCustomColorMapColorAtDeath = null;
        this.particleDeathColor = null;
        this.particleDeathSize = null;
        this.particleMaxOpacity = null;
        this.particleOpacityMap = null;
        this.particleParticleType = null;
        this.particleRotationAxis = null;
        this.particleRotationInitial = null;
        this.particleRotationInitialVariation = null;
        this.particleRotationSpeed = null;
        this.particleRotationSpeedVariation = null;
        this.particleSizeVariation = null;
        this.particleTextureAlignToDirection = null;
        this.particleTextureScatter = null;
        this.particleTextureTextureLayer = null;
        this.particleTextureTextureTime = null;
        this.particleTransferMode = null;
        this.particleVolumeShade = null;
        this.physicsAnimation = physicsAnimation;
        this.physicsDirectionAxisAxisX = null;
        this.physicsDirectionAxisAxisY = null;
        this.physicsDirectionAxisAxisZ = null;
        this.physicsExtra = physicsExtra;
        this.physicsExtraAngle = physicsExtraAngle;
        this.physicsFloorBounceSpread = null;
        this.physicsFloorBounciness = null;
        this.physicsFloorFloorAction = null;
        this.physicsFloorFloorPosition = physicsFloorFloorPosition;
        this.physicsFloorParticleVisibility = null;
        this.physicsFloorRandomBounciness = null;
        this.physicsFloorRenderAnimation = null;
        this.physicsGravity = physicsGravity;
        this.physicsGravityVectorGravityX = null;
        this.physicsGravityVectorGravityY = null;
        this.physicsGravityVectorGravityZ = null;
        this.physicsInheritVelocity = physicsInheritVelocity;
        this.physicsResistance = physicsResistance;
        this.physicsVelocity = physicsVelocity;
        this.producerProducerX = producerProducerX;
        this.producerProducerY = producerProducerY;
        this.producerProducerZ = producerProducerZ;
        this.producerRadiusX = producerRadiusX;
        this.producerRadiusY = producerRadiusY;
        this.producerRadiusZ = producerRadiusZ;
    }

    /**
     * Creates options for `CreateParticleEmitter3DOptions` with positional values.
     */
    public CreateParticleEmitter3DOptions(Double birthRate, Double longevity, Double producerProducerX, Double producerProducerY, Double producerProducerZ, Double producerRadiusX, Double producerRadiusY, Double producerRadiusZ, Long physicsAnimation, Double physicsVelocity, Double physicsInheritVelocity, Double physicsGravity, Double physicsResistance, Double physicsExtra, Double physicsExtraAngle, Double physicsFloorFloorPosition, Long physicsFloorParticleVisibility) {
        this.birthRate = birthRate;
        this.extrasCompositeWithOriginal = null;
        this.extrasDepthCueDistance = null;
        this.extrasDepthCueFogColor = null;
        this.extrasDepthCueType = null;
        this.extrasEffectCameraDistance = null;
        this.extrasEffectCameraFov = null;
        this.extrasEffectCameraRotationX = null;
        this.extrasEffectCameraRotationY = null;
        this.extrasEffectCameraRotationZ = null;
        this.extrasHoldParticleRelease = null;
        this.extrasLightDirectionLightX = null;
        this.extrasLightDirectionLightY = null;
        this.extrasLightDirectionLightZ = null;
        this.extrasRandomSeed = null;
        this.longevity = longevity;
        this.particleBirthColor = null;
        this.particleBirthSize = null;
        this.particleColorMap = null;
        this.particleCustomColorMapColorAt25 = null;
        this.particleCustomColorMapColorAt50 = null;
        this.particleCustomColorMapColorAt75 = null;
        this.particleCustomColorMapColorAtBirth = null;
        this.particleCustomColorMapColorAtDeath = null;
        this.particleDeathColor = null;
        this.particleDeathSize = null;
        this.particleMaxOpacity = null;
        this.particleOpacityMap = null;
        this.particleParticleType = null;
        this.particleRotationAxis = null;
        this.particleRotationInitial = null;
        this.particleRotationInitialVariation = null;
        this.particleRotationSpeed = null;
        this.particleRotationSpeedVariation = null;
        this.particleSizeVariation = null;
        this.particleTextureAlignToDirection = null;
        this.particleTextureScatter = null;
        this.particleTextureTextureLayer = null;
        this.particleTextureTextureTime = null;
        this.particleTransferMode = null;
        this.particleVolumeShade = null;
        this.physicsAnimation = physicsAnimation;
        this.physicsDirectionAxisAxisX = null;
        this.physicsDirectionAxisAxisY = null;
        this.physicsDirectionAxisAxisZ = null;
        this.physicsExtra = physicsExtra;
        this.physicsExtraAngle = physicsExtraAngle;
        this.physicsFloorBounceSpread = null;
        this.physicsFloorBounciness = null;
        this.physicsFloorFloorAction = null;
        this.physicsFloorFloorPosition = physicsFloorFloorPosition;
        this.physicsFloorParticleVisibility = physicsFloorParticleVisibility;
        this.physicsFloorRandomBounciness = null;
        this.physicsFloorRenderAnimation = null;
        this.physicsGravity = physicsGravity;
        this.physicsGravityVectorGravityX = null;
        this.physicsGravityVectorGravityY = null;
        this.physicsGravityVectorGravityZ = null;
        this.physicsInheritVelocity = physicsInheritVelocity;
        this.physicsResistance = physicsResistance;
        this.physicsVelocity = physicsVelocity;
        this.producerProducerX = producerProducerX;
        this.producerProducerY = producerProducerY;
        this.producerProducerZ = producerProducerZ;
        this.producerRadiusX = producerRadiusX;
        this.producerRadiusY = producerRadiusY;
        this.producerRadiusZ = producerRadiusZ;
    }

    /**
     * Creates options for `CreateParticleEmitter3DOptions` with positional values.
     */
    public CreateParticleEmitter3DOptions(Double birthRate, Double longevity, Double producerProducerX, Double producerProducerY, Double producerProducerZ, Double producerRadiusX, Double producerRadiusY, Double producerRadiusZ, Long physicsAnimation, Double physicsVelocity, Double physicsInheritVelocity, Double physicsGravity, Double physicsResistance, Double physicsExtra, Double physicsExtraAngle, Double physicsFloorFloorPosition, Long physicsFloorParticleVisibility, Boolean physicsFloorRenderAnimation) {
        this.birthRate = birthRate;
        this.extrasCompositeWithOriginal = null;
        this.extrasDepthCueDistance = null;
        this.extrasDepthCueFogColor = null;
        this.extrasDepthCueType = null;
        this.extrasEffectCameraDistance = null;
        this.extrasEffectCameraFov = null;
        this.extrasEffectCameraRotationX = null;
        this.extrasEffectCameraRotationY = null;
        this.extrasEffectCameraRotationZ = null;
        this.extrasHoldParticleRelease = null;
        this.extrasLightDirectionLightX = null;
        this.extrasLightDirectionLightY = null;
        this.extrasLightDirectionLightZ = null;
        this.extrasRandomSeed = null;
        this.longevity = longevity;
        this.particleBirthColor = null;
        this.particleBirthSize = null;
        this.particleColorMap = null;
        this.particleCustomColorMapColorAt25 = null;
        this.particleCustomColorMapColorAt50 = null;
        this.particleCustomColorMapColorAt75 = null;
        this.particleCustomColorMapColorAtBirth = null;
        this.particleCustomColorMapColorAtDeath = null;
        this.particleDeathColor = null;
        this.particleDeathSize = null;
        this.particleMaxOpacity = null;
        this.particleOpacityMap = null;
        this.particleParticleType = null;
        this.particleRotationAxis = null;
        this.particleRotationInitial = null;
        this.particleRotationInitialVariation = null;
        this.particleRotationSpeed = null;
        this.particleRotationSpeedVariation = null;
        this.particleSizeVariation = null;
        this.particleTextureAlignToDirection = null;
        this.particleTextureScatter = null;
        this.particleTextureTextureLayer = null;
        this.particleTextureTextureTime = null;
        this.particleTransferMode = null;
        this.particleVolumeShade = null;
        this.physicsAnimation = physicsAnimation;
        this.physicsDirectionAxisAxisX = null;
        this.physicsDirectionAxisAxisY = null;
        this.physicsDirectionAxisAxisZ = null;
        this.physicsExtra = physicsExtra;
        this.physicsExtraAngle = physicsExtraAngle;
        this.physicsFloorBounceSpread = null;
        this.physicsFloorBounciness = null;
        this.physicsFloorFloorAction = null;
        this.physicsFloorFloorPosition = physicsFloorFloorPosition;
        this.physicsFloorParticleVisibility = physicsFloorParticleVisibility;
        this.physicsFloorRandomBounciness = null;
        this.physicsFloorRenderAnimation = physicsFloorRenderAnimation;
        this.physicsGravity = physicsGravity;
        this.physicsGravityVectorGravityX = null;
        this.physicsGravityVectorGravityY = null;
        this.physicsGravityVectorGravityZ = null;
        this.physicsInheritVelocity = physicsInheritVelocity;
        this.physicsResistance = physicsResistance;
        this.physicsVelocity = physicsVelocity;
        this.producerProducerX = producerProducerX;
        this.producerProducerY = producerProducerY;
        this.producerProducerZ = producerProducerZ;
        this.producerRadiusX = producerRadiusX;
        this.producerRadiusY = producerRadiusY;
        this.producerRadiusZ = producerRadiusZ;
    }

    /**
     * Creates options for `CreateParticleEmitter3DOptions` with positional values.
     */
    public CreateParticleEmitter3DOptions(Double birthRate, Double longevity, Double producerProducerX, Double producerProducerY, Double producerProducerZ, Double producerRadiusX, Double producerRadiusY, Double producerRadiusZ, Long physicsAnimation, Double physicsVelocity, Double physicsInheritVelocity, Double physicsGravity, Double physicsResistance, Double physicsExtra, Double physicsExtraAngle, Double physicsFloorFloorPosition, Long physicsFloorParticleVisibility, Boolean physicsFloorRenderAnimation, Long physicsFloorFloorAction) {
        this.birthRate = birthRate;
        this.extrasCompositeWithOriginal = null;
        this.extrasDepthCueDistance = null;
        this.extrasDepthCueFogColor = null;
        this.extrasDepthCueType = null;
        this.extrasEffectCameraDistance = null;
        this.extrasEffectCameraFov = null;
        this.extrasEffectCameraRotationX = null;
        this.extrasEffectCameraRotationY = null;
        this.extrasEffectCameraRotationZ = null;
        this.extrasHoldParticleRelease = null;
        this.extrasLightDirectionLightX = null;
        this.extrasLightDirectionLightY = null;
        this.extrasLightDirectionLightZ = null;
        this.extrasRandomSeed = null;
        this.longevity = longevity;
        this.particleBirthColor = null;
        this.particleBirthSize = null;
        this.particleColorMap = null;
        this.particleCustomColorMapColorAt25 = null;
        this.particleCustomColorMapColorAt50 = null;
        this.particleCustomColorMapColorAt75 = null;
        this.particleCustomColorMapColorAtBirth = null;
        this.particleCustomColorMapColorAtDeath = null;
        this.particleDeathColor = null;
        this.particleDeathSize = null;
        this.particleMaxOpacity = null;
        this.particleOpacityMap = null;
        this.particleParticleType = null;
        this.particleRotationAxis = null;
        this.particleRotationInitial = null;
        this.particleRotationInitialVariation = null;
        this.particleRotationSpeed = null;
        this.particleRotationSpeedVariation = null;
        this.particleSizeVariation = null;
        this.particleTextureAlignToDirection = null;
        this.particleTextureScatter = null;
        this.particleTextureTextureLayer = null;
        this.particleTextureTextureTime = null;
        this.particleTransferMode = null;
        this.particleVolumeShade = null;
        this.physicsAnimation = physicsAnimation;
        this.physicsDirectionAxisAxisX = null;
        this.physicsDirectionAxisAxisY = null;
        this.physicsDirectionAxisAxisZ = null;
        this.physicsExtra = physicsExtra;
        this.physicsExtraAngle = physicsExtraAngle;
        this.physicsFloorBounceSpread = null;
        this.physicsFloorBounciness = null;
        this.physicsFloorFloorAction = physicsFloorFloorAction;
        this.physicsFloorFloorPosition = physicsFloorFloorPosition;
        this.physicsFloorParticleVisibility = physicsFloorParticleVisibility;
        this.physicsFloorRandomBounciness = null;
        this.physicsFloorRenderAnimation = physicsFloorRenderAnimation;
        this.physicsGravity = physicsGravity;
        this.physicsGravityVectorGravityX = null;
        this.physicsGravityVectorGravityY = null;
        this.physicsGravityVectorGravityZ = null;
        this.physicsInheritVelocity = physicsInheritVelocity;
        this.physicsResistance = physicsResistance;
        this.physicsVelocity = physicsVelocity;
        this.producerProducerX = producerProducerX;
        this.producerProducerY = producerProducerY;
        this.producerProducerZ = producerProducerZ;
        this.producerRadiusX = producerRadiusX;
        this.producerRadiusY = producerRadiusY;
        this.producerRadiusZ = producerRadiusZ;
    }

    /**
     * Creates options for `CreateParticleEmitter3DOptions` with positional values.
     */
    public CreateParticleEmitter3DOptions(Double birthRate, Double longevity, Double producerProducerX, Double producerProducerY, Double producerProducerZ, Double producerRadiusX, Double producerRadiusY, Double producerRadiusZ, Long physicsAnimation, Double physicsVelocity, Double physicsInheritVelocity, Double physicsGravity, Double physicsResistance, Double physicsExtra, Double physicsExtraAngle, Double physicsFloorFloorPosition, Long physicsFloorParticleVisibility, Boolean physicsFloorRenderAnimation, Long physicsFloorFloorAction, Double physicsFloorBounciness) {
        this.birthRate = birthRate;
        this.extrasCompositeWithOriginal = null;
        this.extrasDepthCueDistance = null;
        this.extrasDepthCueFogColor = null;
        this.extrasDepthCueType = null;
        this.extrasEffectCameraDistance = null;
        this.extrasEffectCameraFov = null;
        this.extrasEffectCameraRotationX = null;
        this.extrasEffectCameraRotationY = null;
        this.extrasEffectCameraRotationZ = null;
        this.extrasHoldParticleRelease = null;
        this.extrasLightDirectionLightX = null;
        this.extrasLightDirectionLightY = null;
        this.extrasLightDirectionLightZ = null;
        this.extrasRandomSeed = null;
        this.longevity = longevity;
        this.particleBirthColor = null;
        this.particleBirthSize = null;
        this.particleColorMap = null;
        this.particleCustomColorMapColorAt25 = null;
        this.particleCustomColorMapColorAt50 = null;
        this.particleCustomColorMapColorAt75 = null;
        this.particleCustomColorMapColorAtBirth = null;
        this.particleCustomColorMapColorAtDeath = null;
        this.particleDeathColor = null;
        this.particleDeathSize = null;
        this.particleMaxOpacity = null;
        this.particleOpacityMap = null;
        this.particleParticleType = null;
        this.particleRotationAxis = null;
        this.particleRotationInitial = null;
        this.particleRotationInitialVariation = null;
        this.particleRotationSpeed = null;
        this.particleRotationSpeedVariation = null;
        this.particleSizeVariation = null;
        this.particleTextureAlignToDirection = null;
        this.particleTextureScatter = null;
        this.particleTextureTextureLayer = null;
        this.particleTextureTextureTime = null;
        this.particleTransferMode = null;
        this.particleVolumeShade = null;
        this.physicsAnimation = physicsAnimation;
        this.physicsDirectionAxisAxisX = null;
        this.physicsDirectionAxisAxisY = null;
        this.physicsDirectionAxisAxisZ = null;
        this.physicsExtra = physicsExtra;
        this.physicsExtraAngle = physicsExtraAngle;
        this.physicsFloorBounceSpread = null;
        this.physicsFloorBounciness = physicsFloorBounciness;
        this.physicsFloorFloorAction = physicsFloorFloorAction;
        this.physicsFloorFloorPosition = physicsFloorFloorPosition;
        this.physicsFloorParticleVisibility = physicsFloorParticleVisibility;
        this.physicsFloorRandomBounciness = null;
        this.physicsFloorRenderAnimation = physicsFloorRenderAnimation;
        this.physicsGravity = physicsGravity;
        this.physicsGravityVectorGravityX = null;
        this.physicsGravityVectorGravityY = null;
        this.physicsGravityVectorGravityZ = null;
        this.physicsInheritVelocity = physicsInheritVelocity;
        this.physicsResistance = physicsResistance;
        this.physicsVelocity = physicsVelocity;
        this.producerProducerX = producerProducerX;
        this.producerProducerY = producerProducerY;
        this.producerProducerZ = producerProducerZ;
        this.producerRadiusX = producerRadiusX;
        this.producerRadiusY = producerRadiusY;
        this.producerRadiusZ = producerRadiusZ;
    }

    /**
     * Creates options for `CreateParticleEmitter3DOptions` with positional values.
     */
    public CreateParticleEmitter3DOptions(Double birthRate, Double longevity, Double producerProducerX, Double producerProducerY, Double producerProducerZ, Double producerRadiusX, Double producerRadiusY, Double producerRadiusZ, Long physicsAnimation, Double physicsVelocity, Double physicsInheritVelocity, Double physicsGravity, Double physicsResistance, Double physicsExtra, Double physicsExtraAngle, Double physicsFloorFloorPosition, Long physicsFloorParticleVisibility, Boolean physicsFloorRenderAnimation, Long physicsFloorFloorAction, Double physicsFloorBounciness, Double physicsFloorRandomBounciness) {
        this.birthRate = birthRate;
        this.extrasCompositeWithOriginal = null;
        this.extrasDepthCueDistance = null;
        this.extrasDepthCueFogColor = null;
        this.extrasDepthCueType = null;
        this.extrasEffectCameraDistance = null;
        this.extrasEffectCameraFov = null;
        this.extrasEffectCameraRotationX = null;
        this.extrasEffectCameraRotationY = null;
        this.extrasEffectCameraRotationZ = null;
        this.extrasHoldParticleRelease = null;
        this.extrasLightDirectionLightX = null;
        this.extrasLightDirectionLightY = null;
        this.extrasLightDirectionLightZ = null;
        this.extrasRandomSeed = null;
        this.longevity = longevity;
        this.particleBirthColor = null;
        this.particleBirthSize = null;
        this.particleColorMap = null;
        this.particleCustomColorMapColorAt25 = null;
        this.particleCustomColorMapColorAt50 = null;
        this.particleCustomColorMapColorAt75 = null;
        this.particleCustomColorMapColorAtBirth = null;
        this.particleCustomColorMapColorAtDeath = null;
        this.particleDeathColor = null;
        this.particleDeathSize = null;
        this.particleMaxOpacity = null;
        this.particleOpacityMap = null;
        this.particleParticleType = null;
        this.particleRotationAxis = null;
        this.particleRotationInitial = null;
        this.particleRotationInitialVariation = null;
        this.particleRotationSpeed = null;
        this.particleRotationSpeedVariation = null;
        this.particleSizeVariation = null;
        this.particleTextureAlignToDirection = null;
        this.particleTextureScatter = null;
        this.particleTextureTextureLayer = null;
        this.particleTextureTextureTime = null;
        this.particleTransferMode = null;
        this.particleVolumeShade = null;
        this.physicsAnimation = physicsAnimation;
        this.physicsDirectionAxisAxisX = null;
        this.physicsDirectionAxisAxisY = null;
        this.physicsDirectionAxisAxisZ = null;
        this.physicsExtra = physicsExtra;
        this.physicsExtraAngle = physicsExtraAngle;
        this.physicsFloorBounceSpread = null;
        this.physicsFloorBounciness = physicsFloorBounciness;
        this.physicsFloorFloorAction = physicsFloorFloorAction;
        this.physicsFloorFloorPosition = physicsFloorFloorPosition;
        this.physicsFloorParticleVisibility = physicsFloorParticleVisibility;
        this.physicsFloorRandomBounciness = physicsFloorRandomBounciness;
        this.physicsFloorRenderAnimation = physicsFloorRenderAnimation;
        this.physicsGravity = physicsGravity;
        this.physicsGravityVectorGravityX = null;
        this.physicsGravityVectorGravityY = null;
        this.physicsGravityVectorGravityZ = null;
        this.physicsInheritVelocity = physicsInheritVelocity;
        this.physicsResistance = physicsResistance;
        this.physicsVelocity = physicsVelocity;
        this.producerProducerX = producerProducerX;
        this.producerProducerY = producerProducerY;
        this.producerProducerZ = producerProducerZ;
        this.producerRadiusX = producerRadiusX;
        this.producerRadiusY = producerRadiusY;
        this.producerRadiusZ = producerRadiusZ;
    }

    /**
     * Creates options for `CreateParticleEmitter3DOptions` with positional values.
     */
    public CreateParticleEmitter3DOptions(Double birthRate, Double longevity, Double producerProducerX, Double producerProducerY, Double producerProducerZ, Double producerRadiusX, Double producerRadiusY, Double producerRadiusZ, Long physicsAnimation, Double physicsVelocity, Double physicsInheritVelocity, Double physicsGravity, Double physicsResistance, Double physicsExtra, Double physicsExtraAngle, Double physicsFloorFloorPosition, Long physicsFloorParticleVisibility, Boolean physicsFloorRenderAnimation, Long physicsFloorFloorAction, Double physicsFloorBounciness, Double physicsFloorRandomBounciness, Double physicsFloorBounceSpread) {
        this.birthRate = birthRate;
        this.extrasCompositeWithOriginal = null;
        this.extrasDepthCueDistance = null;
        this.extrasDepthCueFogColor = null;
        this.extrasDepthCueType = null;
        this.extrasEffectCameraDistance = null;
        this.extrasEffectCameraFov = null;
        this.extrasEffectCameraRotationX = null;
        this.extrasEffectCameraRotationY = null;
        this.extrasEffectCameraRotationZ = null;
        this.extrasHoldParticleRelease = null;
        this.extrasLightDirectionLightX = null;
        this.extrasLightDirectionLightY = null;
        this.extrasLightDirectionLightZ = null;
        this.extrasRandomSeed = null;
        this.longevity = longevity;
        this.particleBirthColor = null;
        this.particleBirthSize = null;
        this.particleColorMap = null;
        this.particleCustomColorMapColorAt25 = null;
        this.particleCustomColorMapColorAt50 = null;
        this.particleCustomColorMapColorAt75 = null;
        this.particleCustomColorMapColorAtBirth = null;
        this.particleCustomColorMapColorAtDeath = null;
        this.particleDeathColor = null;
        this.particleDeathSize = null;
        this.particleMaxOpacity = null;
        this.particleOpacityMap = null;
        this.particleParticleType = null;
        this.particleRotationAxis = null;
        this.particleRotationInitial = null;
        this.particleRotationInitialVariation = null;
        this.particleRotationSpeed = null;
        this.particleRotationSpeedVariation = null;
        this.particleSizeVariation = null;
        this.particleTextureAlignToDirection = null;
        this.particleTextureScatter = null;
        this.particleTextureTextureLayer = null;
        this.particleTextureTextureTime = null;
        this.particleTransferMode = null;
        this.particleVolumeShade = null;
        this.physicsAnimation = physicsAnimation;
        this.physicsDirectionAxisAxisX = null;
        this.physicsDirectionAxisAxisY = null;
        this.physicsDirectionAxisAxisZ = null;
        this.physicsExtra = physicsExtra;
        this.physicsExtraAngle = physicsExtraAngle;
        this.physicsFloorBounceSpread = physicsFloorBounceSpread;
        this.physicsFloorBounciness = physicsFloorBounciness;
        this.physicsFloorFloorAction = physicsFloorFloorAction;
        this.physicsFloorFloorPosition = physicsFloorFloorPosition;
        this.physicsFloorParticleVisibility = physicsFloorParticleVisibility;
        this.physicsFloorRandomBounciness = physicsFloorRandomBounciness;
        this.physicsFloorRenderAnimation = physicsFloorRenderAnimation;
        this.physicsGravity = physicsGravity;
        this.physicsGravityVectorGravityX = null;
        this.physicsGravityVectorGravityY = null;
        this.physicsGravityVectorGravityZ = null;
        this.physicsInheritVelocity = physicsInheritVelocity;
        this.physicsResistance = physicsResistance;
        this.physicsVelocity = physicsVelocity;
        this.producerProducerX = producerProducerX;
        this.producerProducerY = producerProducerY;
        this.producerProducerZ = producerProducerZ;
        this.producerRadiusX = producerRadiusX;
        this.producerRadiusY = producerRadiusY;
        this.producerRadiusZ = producerRadiusZ;
    }

    /**
     * Creates options for `CreateParticleEmitter3DOptions` with positional values.
     */
    public CreateParticleEmitter3DOptions(Double birthRate, Double longevity, Double producerProducerX, Double producerProducerY, Double producerProducerZ, Double producerRadiusX, Double producerRadiusY, Double producerRadiusZ, Long physicsAnimation, Double physicsVelocity, Double physicsInheritVelocity, Double physicsGravity, Double physicsResistance, Double physicsExtra, Double physicsExtraAngle, Double physicsFloorFloorPosition, Long physicsFloorParticleVisibility, Boolean physicsFloorRenderAnimation, Long physicsFloorFloorAction, Double physicsFloorBounciness, Double physicsFloorRandomBounciness, Double physicsFloorBounceSpread, Double physicsDirectionAxisAxisX) {
        this.birthRate = birthRate;
        this.extrasCompositeWithOriginal = null;
        this.extrasDepthCueDistance = null;
        this.extrasDepthCueFogColor = null;
        this.extrasDepthCueType = null;
        this.extrasEffectCameraDistance = null;
        this.extrasEffectCameraFov = null;
        this.extrasEffectCameraRotationX = null;
        this.extrasEffectCameraRotationY = null;
        this.extrasEffectCameraRotationZ = null;
        this.extrasHoldParticleRelease = null;
        this.extrasLightDirectionLightX = null;
        this.extrasLightDirectionLightY = null;
        this.extrasLightDirectionLightZ = null;
        this.extrasRandomSeed = null;
        this.longevity = longevity;
        this.particleBirthColor = null;
        this.particleBirthSize = null;
        this.particleColorMap = null;
        this.particleCustomColorMapColorAt25 = null;
        this.particleCustomColorMapColorAt50 = null;
        this.particleCustomColorMapColorAt75 = null;
        this.particleCustomColorMapColorAtBirth = null;
        this.particleCustomColorMapColorAtDeath = null;
        this.particleDeathColor = null;
        this.particleDeathSize = null;
        this.particleMaxOpacity = null;
        this.particleOpacityMap = null;
        this.particleParticleType = null;
        this.particleRotationAxis = null;
        this.particleRotationInitial = null;
        this.particleRotationInitialVariation = null;
        this.particleRotationSpeed = null;
        this.particleRotationSpeedVariation = null;
        this.particleSizeVariation = null;
        this.particleTextureAlignToDirection = null;
        this.particleTextureScatter = null;
        this.particleTextureTextureLayer = null;
        this.particleTextureTextureTime = null;
        this.particleTransferMode = null;
        this.particleVolumeShade = null;
        this.physicsAnimation = physicsAnimation;
        this.physicsDirectionAxisAxisX = physicsDirectionAxisAxisX;
        this.physicsDirectionAxisAxisY = null;
        this.physicsDirectionAxisAxisZ = null;
        this.physicsExtra = physicsExtra;
        this.physicsExtraAngle = physicsExtraAngle;
        this.physicsFloorBounceSpread = physicsFloorBounceSpread;
        this.physicsFloorBounciness = physicsFloorBounciness;
        this.physicsFloorFloorAction = physicsFloorFloorAction;
        this.physicsFloorFloorPosition = physicsFloorFloorPosition;
        this.physicsFloorParticleVisibility = physicsFloorParticleVisibility;
        this.physicsFloorRandomBounciness = physicsFloorRandomBounciness;
        this.physicsFloorRenderAnimation = physicsFloorRenderAnimation;
        this.physicsGravity = physicsGravity;
        this.physicsGravityVectorGravityX = null;
        this.physicsGravityVectorGravityY = null;
        this.physicsGravityVectorGravityZ = null;
        this.physicsInheritVelocity = physicsInheritVelocity;
        this.physicsResistance = physicsResistance;
        this.physicsVelocity = physicsVelocity;
        this.producerProducerX = producerProducerX;
        this.producerProducerY = producerProducerY;
        this.producerProducerZ = producerProducerZ;
        this.producerRadiusX = producerRadiusX;
        this.producerRadiusY = producerRadiusY;
        this.producerRadiusZ = producerRadiusZ;
    }

    /**
     * Creates options for `CreateParticleEmitter3DOptions` with positional values.
     */
    public CreateParticleEmitter3DOptions(Double birthRate, Double longevity, Double producerProducerX, Double producerProducerY, Double producerProducerZ, Double producerRadiusX, Double producerRadiusY, Double producerRadiusZ, Long physicsAnimation, Double physicsVelocity, Double physicsInheritVelocity, Double physicsGravity, Double physicsResistance, Double physicsExtra, Double physicsExtraAngle, Double physicsFloorFloorPosition, Long physicsFloorParticleVisibility, Boolean physicsFloorRenderAnimation, Long physicsFloorFloorAction, Double physicsFloorBounciness, Double physicsFloorRandomBounciness, Double physicsFloorBounceSpread, Double physicsDirectionAxisAxisX, Double physicsDirectionAxisAxisY) {
        this.birthRate = birthRate;
        this.extrasCompositeWithOriginal = null;
        this.extrasDepthCueDistance = null;
        this.extrasDepthCueFogColor = null;
        this.extrasDepthCueType = null;
        this.extrasEffectCameraDistance = null;
        this.extrasEffectCameraFov = null;
        this.extrasEffectCameraRotationX = null;
        this.extrasEffectCameraRotationY = null;
        this.extrasEffectCameraRotationZ = null;
        this.extrasHoldParticleRelease = null;
        this.extrasLightDirectionLightX = null;
        this.extrasLightDirectionLightY = null;
        this.extrasLightDirectionLightZ = null;
        this.extrasRandomSeed = null;
        this.longevity = longevity;
        this.particleBirthColor = null;
        this.particleBirthSize = null;
        this.particleColorMap = null;
        this.particleCustomColorMapColorAt25 = null;
        this.particleCustomColorMapColorAt50 = null;
        this.particleCustomColorMapColorAt75 = null;
        this.particleCustomColorMapColorAtBirth = null;
        this.particleCustomColorMapColorAtDeath = null;
        this.particleDeathColor = null;
        this.particleDeathSize = null;
        this.particleMaxOpacity = null;
        this.particleOpacityMap = null;
        this.particleParticleType = null;
        this.particleRotationAxis = null;
        this.particleRotationInitial = null;
        this.particleRotationInitialVariation = null;
        this.particleRotationSpeed = null;
        this.particleRotationSpeedVariation = null;
        this.particleSizeVariation = null;
        this.particleTextureAlignToDirection = null;
        this.particleTextureScatter = null;
        this.particleTextureTextureLayer = null;
        this.particleTextureTextureTime = null;
        this.particleTransferMode = null;
        this.particleVolumeShade = null;
        this.physicsAnimation = physicsAnimation;
        this.physicsDirectionAxisAxisX = physicsDirectionAxisAxisX;
        this.physicsDirectionAxisAxisY = physicsDirectionAxisAxisY;
        this.physicsDirectionAxisAxisZ = null;
        this.physicsExtra = physicsExtra;
        this.physicsExtraAngle = physicsExtraAngle;
        this.physicsFloorBounceSpread = physicsFloorBounceSpread;
        this.physicsFloorBounciness = physicsFloorBounciness;
        this.physicsFloorFloorAction = physicsFloorFloorAction;
        this.physicsFloorFloorPosition = physicsFloorFloorPosition;
        this.physicsFloorParticleVisibility = physicsFloorParticleVisibility;
        this.physicsFloorRandomBounciness = physicsFloorRandomBounciness;
        this.physicsFloorRenderAnimation = physicsFloorRenderAnimation;
        this.physicsGravity = physicsGravity;
        this.physicsGravityVectorGravityX = null;
        this.physicsGravityVectorGravityY = null;
        this.physicsGravityVectorGravityZ = null;
        this.physicsInheritVelocity = physicsInheritVelocity;
        this.physicsResistance = physicsResistance;
        this.physicsVelocity = physicsVelocity;
        this.producerProducerX = producerProducerX;
        this.producerProducerY = producerProducerY;
        this.producerProducerZ = producerProducerZ;
        this.producerRadiusX = producerRadiusX;
        this.producerRadiusY = producerRadiusY;
        this.producerRadiusZ = producerRadiusZ;
    }

    /**
     * Creates options for `CreateParticleEmitter3DOptions` with positional values.
     */
    public CreateParticleEmitter3DOptions(Double birthRate, Double longevity, Double producerProducerX, Double producerProducerY, Double producerProducerZ, Double producerRadiusX, Double producerRadiusY, Double producerRadiusZ, Long physicsAnimation, Double physicsVelocity, Double physicsInheritVelocity, Double physicsGravity, Double physicsResistance, Double physicsExtra, Double physicsExtraAngle, Double physicsFloorFloorPosition, Long physicsFloorParticleVisibility, Boolean physicsFloorRenderAnimation, Long physicsFloorFloorAction, Double physicsFloorBounciness, Double physicsFloorRandomBounciness, Double physicsFloorBounceSpread, Double physicsDirectionAxisAxisX, Double physicsDirectionAxisAxisY, Double physicsDirectionAxisAxisZ) {
        this.birthRate = birthRate;
        this.extrasCompositeWithOriginal = null;
        this.extrasDepthCueDistance = null;
        this.extrasDepthCueFogColor = null;
        this.extrasDepthCueType = null;
        this.extrasEffectCameraDistance = null;
        this.extrasEffectCameraFov = null;
        this.extrasEffectCameraRotationX = null;
        this.extrasEffectCameraRotationY = null;
        this.extrasEffectCameraRotationZ = null;
        this.extrasHoldParticleRelease = null;
        this.extrasLightDirectionLightX = null;
        this.extrasLightDirectionLightY = null;
        this.extrasLightDirectionLightZ = null;
        this.extrasRandomSeed = null;
        this.longevity = longevity;
        this.particleBirthColor = null;
        this.particleBirthSize = null;
        this.particleColorMap = null;
        this.particleCustomColorMapColorAt25 = null;
        this.particleCustomColorMapColorAt50 = null;
        this.particleCustomColorMapColorAt75 = null;
        this.particleCustomColorMapColorAtBirth = null;
        this.particleCustomColorMapColorAtDeath = null;
        this.particleDeathColor = null;
        this.particleDeathSize = null;
        this.particleMaxOpacity = null;
        this.particleOpacityMap = null;
        this.particleParticleType = null;
        this.particleRotationAxis = null;
        this.particleRotationInitial = null;
        this.particleRotationInitialVariation = null;
        this.particleRotationSpeed = null;
        this.particleRotationSpeedVariation = null;
        this.particleSizeVariation = null;
        this.particleTextureAlignToDirection = null;
        this.particleTextureScatter = null;
        this.particleTextureTextureLayer = null;
        this.particleTextureTextureTime = null;
        this.particleTransferMode = null;
        this.particleVolumeShade = null;
        this.physicsAnimation = physicsAnimation;
        this.physicsDirectionAxisAxisX = physicsDirectionAxisAxisX;
        this.physicsDirectionAxisAxisY = physicsDirectionAxisAxisY;
        this.physicsDirectionAxisAxisZ = physicsDirectionAxisAxisZ;
        this.physicsExtra = physicsExtra;
        this.physicsExtraAngle = physicsExtraAngle;
        this.physicsFloorBounceSpread = physicsFloorBounceSpread;
        this.physicsFloorBounciness = physicsFloorBounciness;
        this.physicsFloorFloorAction = physicsFloorFloorAction;
        this.physicsFloorFloorPosition = physicsFloorFloorPosition;
        this.physicsFloorParticleVisibility = physicsFloorParticleVisibility;
        this.physicsFloorRandomBounciness = physicsFloorRandomBounciness;
        this.physicsFloorRenderAnimation = physicsFloorRenderAnimation;
        this.physicsGravity = physicsGravity;
        this.physicsGravityVectorGravityX = null;
        this.physicsGravityVectorGravityY = null;
        this.physicsGravityVectorGravityZ = null;
        this.physicsInheritVelocity = physicsInheritVelocity;
        this.physicsResistance = physicsResistance;
        this.physicsVelocity = physicsVelocity;
        this.producerProducerX = producerProducerX;
        this.producerProducerY = producerProducerY;
        this.producerProducerZ = producerProducerZ;
        this.producerRadiusX = producerRadiusX;
        this.producerRadiusY = producerRadiusY;
        this.producerRadiusZ = producerRadiusZ;
    }

    /**
     * Creates options for `CreateParticleEmitter3DOptions` with positional values.
     */
    public CreateParticleEmitter3DOptions(Double birthRate, Double longevity, Double producerProducerX, Double producerProducerY, Double producerProducerZ, Double producerRadiusX, Double producerRadiusY, Double producerRadiusZ, Long physicsAnimation, Double physicsVelocity, Double physicsInheritVelocity, Double physicsGravity, Double physicsResistance, Double physicsExtra, Double physicsExtraAngle, Double physicsFloorFloorPosition, Long physicsFloorParticleVisibility, Boolean physicsFloorRenderAnimation, Long physicsFloorFloorAction, Double physicsFloorBounciness, Double physicsFloorRandomBounciness, Double physicsFloorBounceSpread, Double physicsDirectionAxisAxisX, Double physicsDirectionAxisAxisY, Double physicsDirectionAxisAxisZ, Double physicsGravityVectorGravityX) {
        this.birthRate = birthRate;
        this.extrasCompositeWithOriginal = null;
        this.extrasDepthCueDistance = null;
        this.extrasDepthCueFogColor = null;
        this.extrasDepthCueType = null;
        this.extrasEffectCameraDistance = null;
        this.extrasEffectCameraFov = null;
        this.extrasEffectCameraRotationX = null;
        this.extrasEffectCameraRotationY = null;
        this.extrasEffectCameraRotationZ = null;
        this.extrasHoldParticleRelease = null;
        this.extrasLightDirectionLightX = null;
        this.extrasLightDirectionLightY = null;
        this.extrasLightDirectionLightZ = null;
        this.extrasRandomSeed = null;
        this.longevity = longevity;
        this.particleBirthColor = null;
        this.particleBirthSize = null;
        this.particleColorMap = null;
        this.particleCustomColorMapColorAt25 = null;
        this.particleCustomColorMapColorAt50 = null;
        this.particleCustomColorMapColorAt75 = null;
        this.particleCustomColorMapColorAtBirth = null;
        this.particleCustomColorMapColorAtDeath = null;
        this.particleDeathColor = null;
        this.particleDeathSize = null;
        this.particleMaxOpacity = null;
        this.particleOpacityMap = null;
        this.particleParticleType = null;
        this.particleRotationAxis = null;
        this.particleRotationInitial = null;
        this.particleRotationInitialVariation = null;
        this.particleRotationSpeed = null;
        this.particleRotationSpeedVariation = null;
        this.particleSizeVariation = null;
        this.particleTextureAlignToDirection = null;
        this.particleTextureScatter = null;
        this.particleTextureTextureLayer = null;
        this.particleTextureTextureTime = null;
        this.particleTransferMode = null;
        this.particleVolumeShade = null;
        this.physicsAnimation = physicsAnimation;
        this.physicsDirectionAxisAxisX = physicsDirectionAxisAxisX;
        this.physicsDirectionAxisAxisY = physicsDirectionAxisAxisY;
        this.physicsDirectionAxisAxisZ = physicsDirectionAxisAxisZ;
        this.physicsExtra = physicsExtra;
        this.physicsExtraAngle = physicsExtraAngle;
        this.physicsFloorBounceSpread = physicsFloorBounceSpread;
        this.physicsFloorBounciness = physicsFloorBounciness;
        this.physicsFloorFloorAction = physicsFloorFloorAction;
        this.physicsFloorFloorPosition = physicsFloorFloorPosition;
        this.physicsFloorParticleVisibility = physicsFloorParticleVisibility;
        this.physicsFloorRandomBounciness = physicsFloorRandomBounciness;
        this.physicsFloorRenderAnimation = physicsFloorRenderAnimation;
        this.physicsGravity = physicsGravity;
        this.physicsGravityVectorGravityX = physicsGravityVectorGravityX;
        this.physicsGravityVectorGravityY = null;
        this.physicsGravityVectorGravityZ = null;
        this.physicsInheritVelocity = physicsInheritVelocity;
        this.physicsResistance = physicsResistance;
        this.physicsVelocity = physicsVelocity;
        this.producerProducerX = producerProducerX;
        this.producerProducerY = producerProducerY;
        this.producerProducerZ = producerProducerZ;
        this.producerRadiusX = producerRadiusX;
        this.producerRadiusY = producerRadiusY;
        this.producerRadiusZ = producerRadiusZ;
    }

    /**
     * Creates options for `CreateParticleEmitter3DOptions` with positional values.
     */
    public CreateParticleEmitter3DOptions(Double birthRate, Double longevity, Double producerProducerX, Double producerProducerY, Double producerProducerZ, Double producerRadiusX, Double producerRadiusY, Double producerRadiusZ, Long physicsAnimation, Double physicsVelocity, Double physicsInheritVelocity, Double physicsGravity, Double physicsResistance, Double physicsExtra, Double physicsExtraAngle, Double physicsFloorFloorPosition, Long physicsFloorParticleVisibility, Boolean physicsFloorRenderAnimation, Long physicsFloorFloorAction, Double physicsFloorBounciness, Double physicsFloorRandomBounciness, Double physicsFloorBounceSpread, Double physicsDirectionAxisAxisX, Double physicsDirectionAxisAxisY, Double physicsDirectionAxisAxisZ, Double physicsGravityVectorGravityX, Double physicsGravityVectorGravityY) {
        this.birthRate = birthRate;
        this.extrasCompositeWithOriginal = null;
        this.extrasDepthCueDistance = null;
        this.extrasDepthCueFogColor = null;
        this.extrasDepthCueType = null;
        this.extrasEffectCameraDistance = null;
        this.extrasEffectCameraFov = null;
        this.extrasEffectCameraRotationX = null;
        this.extrasEffectCameraRotationY = null;
        this.extrasEffectCameraRotationZ = null;
        this.extrasHoldParticleRelease = null;
        this.extrasLightDirectionLightX = null;
        this.extrasLightDirectionLightY = null;
        this.extrasLightDirectionLightZ = null;
        this.extrasRandomSeed = null;
        this.longevity = longevity;
        this.particleBirthColor = null;
        this.particleBirthSize = null;
        this.particleColorMap = null;
        this.particleCustomColorMapColorAt25 = null;
        this.particleCustomColorMapColorAt50 = null;
        this.particleCustomColorMapColorAt75 = null;
        this.particleCustomColorMapColorAtBirth = null;
        this.particleCustomColorMapColorAtDeath = null;
        this.particleDeathColor = null;
        this.particleDeathSize = null;
        this.particleMaxOpacity = null;
        this.particleOpacityMap = null;
        this.particleParticleType = null;
        this.particleRotationAxis = null;
        this.particleRotationInitial = null;
        this.particleRotationInitialVariation = null;
        this.particleRotationSpeed = null;
        this.particleRotationSpeedVariation = null;
        this.particleSizeVariation = null;
        this.particleTextureAlignToDirection = null;
        this.particleTextureScatter = null;
        this.particleTextureTextureLayer = null;
        this.particleTextureTextureTime = null;
        this.particleTransferMode = null;
        this.particleVolumeShade = null;
        this.physicsAnimation = physicsAnimation;
        this.physicsDirectionAxisAxisX = physicsDirectionAxisAxisX;
        this.physicsDirectionAxisAxisY = physicsDirectionAxisAxisY;
        this.physicsDirectionAxisAxisZ = physicsDirectionAxisAxisZ;
        this.physicsExtra = physicsExtra;
        this.physicsExtraAngle = physicsExtraAngle;
        this.physicsFloorBounceSpread = physicsFloorBounceSpread;
        this.physicsFloorBounciness = physicsFloorBounciness;
        this.physicsFloorFloorAction = physicsFloorFloorAction;
        this.physicsFloorFloorPosition = physicsFloorFloorPosition;
        this.physicsFloorParticleVisibility = physicsFloorParticleVisibility;
        this.physicsFloorRandomBounciness = physicsFloorRandomBounciness;
        this.physicsFloorRenderAnimation = physicsFloorRenderAnimation;
        this.physicsGravity = physicsGravity;
        this.physicsGravityVectorGravityX = physicsGravityVectorGravityX;
        this.physicsGravityVectorGravityY = physicsGravityVectorGravityY;
        this.physicsGravityVectorGravityZ = null;
        this.physicsInheritVelocity = physicsInheritVelocity;
        this.physicsResistance = physicsResistance;
        this.physicsVelocity = physicsVelocity;
        this.producerProducerX = producerProducerX;
        this.producerProducerY = producerProducerY;
        this.producerProducerZ = producerProducerZ;
        this.producerRadiusX = producerRadiusX;
        this.producerRadiusY = producerRadiusY;
        this.producerRadiusZ = producerRadiusZ;
    }

    /**
     * Creates options for `CreateParticleEmitter3DOptions` with positional values.
     */
    public CreateParticleEmitter3DOptions(Double birthRate, Double longevity, Double producerProducerX, Double producerProducerY, Double producerProducerZ, Double producerRadiusX, Double producerRadiusY, Double producerRadiusZ, Long physicsAnimation, Double physicsVelocity, Double physicsInheritVelocity, Double physicsGravity, Double physicsResistance, Double physicsExtra, Double physicsExtraAngle, Double physicsFloorFloorPosition, Long physicsFloorParticleVisibility, Boolean physicsFloorRenderAnimation, Long physicsFloorFloorAction, Double physicsFloorBounciness, Double physicsFloorRandomBounciness, Double physicsFloorBounceSpread, Double physicsDirectionAxisAxisX, Double physicsDirectionAxisAxisY, Double physicsDirectionAxisAxisZ, Double physicsGravityVectorGravityX, Double physicsGravityVectorGravityY, Double physicsGravityVectorGravityZ) {
        this.birthRate = birthRate;
        this.extrasCompositeWithOriginal = null;
        this.extrasDepthCueDistance = null;
        this.extrasDepthCueFogColor = null;
        this.extrasDepthCueType = null;
        this.extrasEffectCameraDistance = null;
        this.extrasEffectCameraFov = null;
        this.extrasEffectCameraRotationX = null;
        this.extrasEffectCameraRotationY = null;
        this.extrasEffectCameraRotationZ = null;
        this.extrasHoldParticleRelease = null;
        this.extrasLightDirectionLightX = null;
        this.extrasLightDirectionLightY = null;
        this.extrasLightDirectionLightZ = null;
        this.extrasRandomSeed = null;
        this.longevity = longevity;
        this.particleBirthColor = null;
        this.particleBirthSize = null;
        this.particleColorMap = null;
        this.particleCustomColorMapColorAt25 = null;
        this.particleCustomColorMapColorAt50 = null;
        this.particleCustomColorMapColorAt75 = null;
        this.particleCustomColorMapColorAtBirth = null;
        this.particleCustomColorMapColorAtDeath = null;
        this.particleDeathColor = null;
        this.particleDeathSize = null;
        this.particleMaxOpacity = null;
        this.particleOpacityMap = null;
        this.particleParticleType = null;
        this.particleRotationAxis = null;
        this.particleRotationInitial = null;
        this.particleRotationInitialVariation = null;
        this.particleRotationSpeed = null;
        this.particleRotationSpeedVariation = null;
        this.particleSizeVariation = null;
        this.particleTextureAlignToDirection = null;
        this.particleTextureScatter = null;
        this.particleTextureTextureLayer = null;
        this.particleTextureTextureTime = null;
        this.particleTransferMode = null;
        this.particleVolumeShade = null;
        this.physicsAnimation = physicsAnimation;
        this.physicsDirectionAxisAxisX = physicsDirectionAxisAxisX;
        this.physicsDirectionAxisAxisY = physicsDirectionAxisAxisY;
        this.physicsDirectionAxisAxisZ = physicsDirectionAxisAxisZ;
        this.physicsExtra = physicsExtra;
        this.physicsExtraAngle = physicsExtraAngle;
        this.physicsFloorBounceSpread = physicsFloorBounceSpread;
        this.physicsFloorBounciness = physicsFloorBounciness;
        this.physicsFloorFloorAction = physicsFloorFloorAction;
        this.physicsFloorFloorPosition = physicsFloorFloorPosition;
        this.physicsFloorParticleVisibility = physicsFloorParticleVisibility;
        this.physicsFloorRandomBounciness = physicsFloorRandomBounciness;
        this.physicsFloorRenderAnimation = physicsFloorRenderAnimation;
        this.physicsGravity = physicsGravity;
        this.physicsGravityVectorGravityX = physicsGravityVectorGravityX;
        this.physicsGravityVectorGravityY = physicsGravityVectorGravityY;
        this.physicsGravityVectorGravityZ = physicsGravityVectorGravityZ;
        this.physicsInheritVelocity = physicsInheritVelocity;
        this.physicsResistance = physicsResistance;
        this.physicsVelocity = physicsVelocity;
        this.producerProducerX = producerProducerX;
        this.producerProducerY = producerProducerY;
        this.producerProducerZ = producerProducerZ;
        this.producerRadiusX = producerRadiusX;
        this.producerRadiusY = producerRadiusY;
        this.producerRadiusZ = producerRadiusZ;
    }

    /**
     * Creates options for `CreateParticleEmitter3DOptions` with positional values.
     */
    public CreateParticleEmitter3DOptions(Double birthRate, Double longevity, Double producerProducerX, Double producerProducerY, Double producerProducerZ, Double producerRadiusX, Double producerRadiusY, Double producerRadiusZ, Long physicsAnimation, Double physicsVelocity, Double physicsInheritVelocity, Double physicsGravity, Double physicsResistance, Double physicsExtra, Double physicsExtraAngle, Double physicsFloorFloorPosition, Long physicsFloorParticleVisibility, Boolean physicsFloorRenderAnimation, Long physicsFloorFloorAction, Double physicsFloorBounciness, Double physicsFloorRandomBounciness, Double physicsFloorBounceSpread, Double physicsDirectionAxisAxisX, Double physicsDirectionAxisAxisY, Double physicsDirectionAxisAxisZ, Double physicsGravityVectorGravityX, Double physicsGravityVectorGravityY, Double physicsGravityVectorGravityZ, Long particleParticleType) {
        this.birthRate = birthRate;
        this.extrasCompositeWithOriginal = null;
        this.extrasDepthCueDistance = null;
        this.extrasDepthCueFogColor = null;
        this.extrasDepthCueType = null;
        this.extrasEffectCameraDistance = null;
        this.extrasEffectCameraFov = null;
        this.extrasEffectCameraRotationX = null;
        this.extrasEffectCameraRotationY = null;
        this.extrasEffectCameraRotationZ = null;
        this.extrasHoldParticleRelease = null;
        this.extrasLightDirectionLightX = null;
        this.extrasLightDirectionLightY = null;
        this.extrasLightDirectionLightZ = null;
        this.extrasRandomSeed = null;
        this.longevity = longevity;
        this.particleBirthColor = null;
        this.particleBirthSize = null;
        this.particleColorMap = null;
        this.particleCustomColorMapColorAt25 = null;
        this.particleCustomColorMapColorAt50 = null;
        this.particleCustomColorMapColorAt75 = null;
        this.particleCustomColorMapColorAtBirth = null;
        this.particleCustomColorMapColorAtDeath = null;
        this.particleDeathColor = null;
        this.particleDeathSize = null;
        this.particleMaxOpacity = null;
        this.particleOpacityMap = null;
        this.particleParticleType = particleParticleType;
        this.particleRotationAxis = null;
        this.particleRotationInitial = null;
        this.particleRotationInitialVariation = null;
        this.particleRotationSpeed = null;
        this.particleRotationSpeedVariation = null;
        this.particleSizeVariation = null;
        this.particleTextureAlignToDirection = null;
        this.particleTextureScatter = null;
        this.particleTextureTextureLayer = null;
        this.particleTextureTextureTime = null;
        this.particleTransferMode = null;
        this.particleVolumeShade = null;
        this.physicsAnimation = physicsAnimation;
        this.physicsDirectionAxisAxisX = physicsDirectionAxisAxisX;
        this.physicsDirectionAxisAxisY = physicsDirectionAxisAxisY;
        this.physicsDirectionAxisAxisZ = physicsDirectionAxisAxisZ;
        this.physicsExtra = physicsExtra;
        this.physicsExtraAngle = physicsExtraAngle;
        this.physicsFloorBounceSpread = physicsFloorBounceSpread;
        this.physicsFloorBounciness = physicsFloorBounciness;
        this.physicsFloorFloorAction = physicsFloorFloorAction;
        this.physicsFloorFloorPosition = physicsFloorFloorPosition;
        this.physicsFloorParticleVisibility = physicsFloorParticleVisibility;
        this.physicsFloorRandomBounciness = physicsFloorRandomBounciness;
        this.physicsFloorRenderAnimation = physicsFloorRenderAnimation;
        this.physicsGravity = physicsGravity;
        this.physicsGravityVectorGravityX = physicsGravityVectorGravityX;
        this.physicsGravityVectorGravityY = physicsGravityVectorGravityY;
        this.physicsGravityVectorGravityZ = physicsGravityVectorGravityZ;
        this.physicsInheritVelocity = physicsInheritVelocity;
        this.physicsResistance = physicsResistance;
        this.physicsVelocity = physicsVelocity;
        this.producerProducerX = producerProducerX;
        this.producerProducerY = producerProducerY;
        this.producerProducerZ = producerProducerZ;
        this.producerRadiusX = producerRadiusX;
        this.producerRadiusY = producerRadiusY;
        this.producerRadiusZ = producerRadiusZ;
    }

    /**
     * Creates options for `CreateParticleEmitter3DOptions` with positional values.
     */
    public CreateParticleEmitter3DOptions(Double birthRate, Double longevity, Double producerProducerX, Double producerProducerY, Double producerProducerZ, Double producerRadiusX, Double producerRadiusY, Double producerRadiusZ, Long physicsAnimation, Double physicsVelocity, Double physicsInheritVelocity, Double physicsGravity, Double physicsResistance, Double physicsExtra, Double physicsExtraAngle, Double physicsFloorFloorPosition, Long physicsFloorParticleVisibility, Boolean physicsFloorRenderAnimation, Long physicsFloorFloorAction, Double physicsFloorBounciness, Double physicsFloorRandomBounciness, Double physicsFloorBounceSpread, Double physicsDirectionAxisAxisX, Double physicsDirectionAxisAxisY, Double physicsDirectionAxisAxisZ, Double physicsGravityVectorGravityX, Double physicsGravityVectorGravityY, Double physicsGravityVectorGravityZ, Long particleParticleType, Integer particleTextureTextureLayer) {
        this.birthRate = birthRate;
        this.extrasCompositeWithOriginal = null;
        this.extrasDepthCueDistance = null;
        this.extrasDepthCueFogColor = null;
        this.extrasDepthCueType = null;
        this.extrasEffectCameraDistance = null;
        this.extrasEffectCameraFov = null;
        this.extrasEffectCameraRotationX = null;
        this.extrasEffectCameraRotationY = null;
        this.extrasEffectCameraRotationZ = null;
        this.extrasHoldParticleRelease = null;
        this.extrasLightDirectionLightX = null;
        this.extrasLightDirectionLightY = null;
        this.extrasLightDirectionLightZ = null;
        this.extrasRandomSeed = null;
        this.longevity = longevity;
        this.particleBirthColor = null;
        this.particleBirthSize = null;
        this.particleColorMap = null;
        this.particleCustomColorMapColorAt25 = null;
        this.particleCustomColorMapColorAt50 = null;
        this.particleCustomColorMapColorAt75 = null;
        this.particleCustomColorMapColorAtBirth = null;
        this.particleCustomColorMapColorAtDeath = null;
        this.particleDeathColor = null;
        this.particleDeathSize = null;
        this.particleMaxOpacity = null;
        this.particleOpacityMap = null;
        this.particleParticleType = particleParticleType;
        this.particleRotationAxis = null;
        this.particleRotationInitial = null;
        this.particleRotationInitialVariation = null;
        this.particleRotationSpeed = null;
        this.particleRotationSpeedVariation = null;
        this.particleSizeVariation = null;
        this.particleTextureAlignToDirection = null;
        this.particleTextureScatter = null;
        this.particleTextureTextureLayer = particleTextureTextureLayer;
        this.particleTextureTextureTime = null;
        this.particleTransferMode = null;
        this.particleVolumeShade = null;
        this.physicsAnimation = physicsAnimation;
        this.physicsDirectionAxisAxisX = physicsDirectionAxisAxisX;
        this.physicsDirectionAxisAxisY = physicsDirectionAxisAxisY;
        this.physicsDirectionAxisAxisZ = physicsDirectionAxisAxisZ;
        this.physicsExtra = physicsExtra;
        this.physicsExtraAngle = physicsExtraAngle;
        this.physicsFloorBounceSpread = physicsFloorBounceSpread;
        this.physicsFloorBounciness = physicsFloorBounciness;
        this.physicsFloorFloorAction = physicsFloorFloorAction;
        this.physicsFloorFloorPosition = physicsFloorFloorPosition;
        this.physicsFloorParticleVisibility = physicsFloorParticleVisibility;
        this.physicsFloorRandomBounciness = physicsFloorRandomBounciness;
        this.physicsFloorRenderAnimation = physicsFloorRenderAnimation;
        this.physicsGravity = physicsGravity;
        this.physicsGravityVectorGravityX = physicsGravityVectorGravityX;
        this.physicsGravityVectorGravityY = physicsGravityVectorGravityY;
        this.physicsGravityVectorGravityZ = physicsGravityVectorGravityZ;
        this.physicsInheritVelocity = physicsInheritVelocity;
        this.physicsResistance = physicsResistance;
        this.physicsVelocity = physicsVelocity;
        this.producerProducerX = producerProducerX;
        this.producerProducerY = producerProducerY;
        this.producerProducerZ = producerProducerZ;
        this.producerRadiusX = producerRadiusX;
        this.producerRadiusY = producerRadiusY;
        this.producerRadiusZ = producerRadiusZ;
    }

    /**
     * Creates options for `CreateParticleEmitter3DOptions` with positional values.
     */
    public CreateParticleEmitter3DOptions(Double birthRate, Double longevity, Double producerProducerX, Double producerProducerY, Double producerProducerZ, Double producerRadiusX, Double producerRadiusY, Double producerRadiusZ, Long physicsAnimation, Double physicsVelocity, Double physicsInheritVelocity, Double physicsGravity, Double physicsResistance, Double physicsExtra, Double physicsExtraAngle, Double physicsFloorFloorPosition, Long physicsFloorParticleVisibility, Boolean physicsFloorRenderAnimation, Long physicsFloorFloorAction, Double physicsFloorBounciness, Double physicsFloorRandomBounciness, Double physicsFloorBounceSpread, Double physicsDirectionAxisAxisX, Double physicsDirectionAxisAxisY, Double physicsDirectionAxisAxisZ, Double physicsGravityVectorGravityX, Double physicsGravityVectorGravityY, Double physicsGravityVectorGravityZ, Long particleParticleType, Integer particleTextureTextureLayer, Double particleTextureScatter) {
        this.birthRate = birthRate;
        this.extrasCompositeWithOriginal = null;
        this.extrasDepthCueDistance = null;
        this.extrasDepthCueFogColor = null;
        this.extrasDepthCueType = null;
        this.extrasEffectCameraDistance = null;
        this.extrasEffectCameraFov = null;
        this.extrasEffectCameraRotationX = null;
        this.extrasEffectCameraRotationY = null;
        this.extrasEffectCameraRotationZ = null;
        this.extrasHoldParticleRelease = null;
        this.extrasLightDirectionLightX = null;
        this.extrasLightDirectionLightY = null;
        this.extrasLightDirectionLightZ = null;
        this.extrasRandomSeed = null;
        this.longevity = longevity;
        this.particleBirthColor = null;
        this.particleBirthSize = null;
        this.particleColorMap = null;
        this.particleCustomColorMapColorAt25 = null;
        this.particleCustomColorMapColorAt50 = null;
        this.particleCustomColorMapColorAt75 = null;
        this.particleCustomColorMapColorAtBirth = null;
        this.particleCustomColorMapColorAtDeath = null;
        this.particleDeathColor = null;
        this.particleDeathSize = null;
        this.particleMaxOpacity = null;
        this.particleOpacityMap = null;
        this.particleParticleType = particleParticleType;
        this.particleRotationAxis = null;
        this.particleRotationInitial = null;
        this.particleRotationInitialVariation = null;
        this.particleRotationSpeed = null;
        this.particleRotationSpeedVariation = null;
        this.particleSizeVariation = null;
        this.particleTextureAlignToDirection = null;
        this.particleTextureScatter = particleTextureScatter;
        this.particleTextureTextureLayer = particleTextureTextureLayer;
        this.particleTextureTextureTime = null;
        this.particleTransferMode = null;
        this.particleVolumeShade = null;
        this.physicsAnimation = physicsAnimation;
        this.physicsDirectionAxisAxisX = physicsDirectionAxisAxisX;
        this.physicsDirectionAxisAxisY = physicsDirectionAxisAxisY;
        this.physicsDirectionAxisAxisZ = physicsDirectionAxisAxisZ;
        this.physicsExtra = physicsExtra;
        this.physicsExtraAngle = physicsExtraAngle;
        this.physicsFloorBounceSpread = physicsFloorBounceSpread;
        this.physicsFloorBounciness = physicsFloorBounciness;
        this.physicsFloorFloorAction = physicsFloorFloorAction;
        this.physicsFloorFloorPosition = physicsFloorFloorPosition;
        this.physicsFloorParticleVisibility = physicsFloorParticleVisibility;
        this.physicsFloorRandomBounciness = physicsFloorRandomBounciness;
        this.physicsFloorRenderAnimation = physicsFloorRenderAnimation;
        this.physicsGravity = physicsGravity;
        this.physicsGravityVectorGravityX = physicsGravityVectorGravityX;
        this.physicsGravityVectorGravityY = physicsGravityVectorGravityY;
        this.physicsGravityVectorGravityZ = physicsGravityVectorGravityZ;
        this.physicsInheritVelocity = physicsInheritVelocity;
        this.physicsResistance = physicsResistance;
        this.physicsVelocity = physicsVelocity;
        this.producerProducerX = producerProducerX;
        this.producerProducerY = producerProducerY;
        this.producerProducerZ = producerProducerZ;
        this.producerRadiusX = producerRadiusX;
        this.producerRadiusY = producerRadiusY;
        this.producerRadiusZ = producerRadiusZ;
    }

    /**
     * Creates options for `CreateParticleEmitter3DOptions` with positional values.
     */
    public CreateParticleEmitter3DOptions(Double birthRate, Double longevity, Double producerProducerX, Double producerProducerY, Double producerProducerZ, Double producerRadiusX, Double producerRadiusY, Double producerRadiusZ, Long physicsAnimation, Double physicsVelocity, Double physicsInheritVelocity, Double physicsGravity, Double physicsResistance, Double physicsExtra, Double physicsExtraAngle, Double physicsFloorFloorPosition, Long physicsFloorParticleVisibility, Boolean physicsFloorRenderAnimation, Long physicsFloorFloorAction, Double physicsFloorBounciness, Double physicsFloorRandomBounciness, Double physicsFloorBounceSpread, Double physicsDirectionAxisAxisX, Double physicsDirectionAxisAxisY, Double physicsDirectionAxisAxisZ, Double physicsGravityVectorGravityX, Double physicsGravityVectorGravityY, Double physicsGravityVectorGravityZ, Long particleParticleType, Integer particleTextureTextureLayer, Double particleTextureScatter, Long particleTextureTextureTime) {
        this.birthRate = birthRate;
        this.extrasCompositeWithOriginal = null;
        this.extrasDepthCueDistance = null;
        this.extrasDepthCueFogColor = null;
        this.extrasDepthCueType = null;
        this.extrasEffectCameraDistance = null;
        this.extrasEffectCameraFov = null;
        this.extrasEffectCameraRotationX = null;
        this.extrasEffectCameraRotationY = null;
        this.extrasEffectCameraRotationZ = null;
        this.extrasHoldParticleRelease = null;
        this.extrasLightDirectionLightX = null;
        this.extrasLightDirectionLightY = null;
        this.extrasLightDirectionLightZ = null;
        this.extrasRandomSeed = null;
        this.longevity = longevity;
        this.particleBirthColor = null;
        this.particleBirthSize = null;
        this.particleColorMap = null;
        this.particleCustomColorMapColorAt25 = null;
        this.particleCustomColorMapColorAt50 = null;
        this.particleCustomColorMapColorAt75 = null;
        this.particleCustomColorMapColorAtBirth = null;
        this.particleCustomColorMapColorAtDeath = null;
        this.particleDeathColor = null;
        this.particleDeathSize = null;
        this.particleMaxOpacity = null;
        this.particleOpacityMap = null;
        this.particleParticleType = particleParticleType;
        this.particleRotationAxis = null;
        this.particleRotationInitial = null;
        this.particleRotationInitialVariation = null;
        this.particleRotationSpeed = null;
        this.particleRotationSpeedVariation = null;
        this.particleSizeVariation = null;
        this.particleTextureAlignToDirection = null;
        this.particleTextureScatter = particleTextureScatter;
        this.particleTextureTextureLayer = particleTextureTextureLayer;
        this.particleTextureTextureTime = particleTextureTextureTime;
        this.particleTransferMode = null;
        this.particleVolumeShade = null;
        this.physicsAnimation = physicsAnimation;
        this.physicsDirectionAxisAxisX = physicsDirectionAxisAxisX;
        this.physicsDirectionAxisAxisY = physicsDirectionAxisAxisY;
        this.physicsDirectionAxisAxisZ = physicsDirectionAxisAxisZ;
        this.physicsExtra = physicsExtra;
        this.physicsExtraAngle = physicsExtraAngle;
        this.physicsFloorBounceSpread = physicsFloorBounceSpread;
        this.physicsFloorBounciness = physicsFloorBounciness;
        this.physicsFloorFloorAction = physicsFloorFloorAction;
        this.physicsFloorFloorPosition = physicsFloorFloorPosition;
        this.physicsFloorParticleVisibility = physicsFloorParticleVisibility;
        this.physicsFloorRandomBounciness = physicsFloorRandomBounciness;
        this.physicsFloorRenderAnimation = physicsFloorRenderAnimation;
        this.physicsGravity = physicsGravity;
        this.physicsGravityVectorGravityX = physicsGravityVectorGravityX;
        this.physicsGravityVectorGravityY = physicsGravityVectorGravityY;
        this.physicsGravityVectorGravityZ = physicsGravityVectorGravityZ;
        this.physicsInheritVelocity = physicsInheritVelocity;
        this.physicsResistance = physicsResistance;
        this.physicsVelocity = physicsVelocity;
        this.producerProducerX = producerProducerX;
        this.producerProducerY = producerProducerY;
        this.producerProducerZ = producerProducerZ;
        this.producerRadiusX = producerRadiusX;
        this.producerRadiusY = producerRadiusY;
        this.producerRadiusZ = producerRadiusZ;
    }

    /**
     * Creates options for `CreateParticleEmitter3DOptions` with positional values.
     */
    public CreateParticleEmitter3DOptions(Double birthRate, Double longevity, Double producerProducerX, Double producerProducerY, Double producerProducerZ, Double producerRadiusX, Double producerRadiusY, Double producerRadiusZ, Long physicsAnimation, Double physicsVelocity, Double physicsInheritVelocity, Double physicsGravity, Double physicsResistance, Double physicsExtra, Double physicsExtraAngle, Double physicsFloorFloorPosition, Long physicsFloorParticleVisibility, Boolean physicsFloorRenderAnimation, Long physicsFloorFloorAction, Double physicsFloorBounciness, Double physicsFloorRandomBounciness, Double physicsFloorBounceSpread, Double physicsDirectionAxisAxisX, Double physicsDirectionAxisAxisY, Double physicsDirectionAxisAxisZ, Double physicsGravityVectorGravityX, Double physicsGravityVectorGravityY, Double physicsGravityVectorGravityZ, Long particleParticleType, Integer particleTextureTextureLayer, Double particleTextureScatter, Long particleTextureTextureTime, Boolean particleTextureAlignToDirection) {
        this.birthRate = birthRate;
        this.extrasCompositeWithOriginal = null;
        this.extrasDepthCueDistance = null;
        this.extrasDepthCueFogColor = null;
        this.extrasDepthCueType = null;
        this.extrasEffectCameraDistance = null;
        this.extrasEffectCameraFov = null;
        this.extrasEffectCameraRotationX = null;
        this.extrasEffectCameraRotationY = null;
        this.extrasEffectCameraRotationZ = null;
        this.extrasHoldParticleRelease = null;
        this.extrasLightDirectionLightX = null;
        this.extrasLightDirectionLightY = null;
        this.extrasLightDirectionLightZ = null;
        this.extrasRandomSeed = null;
        this.longevity = longevity;
        this.particleBirthColor = null;
        this.particleBirthSize = null;
        this.particleColorMap = null;
        this.particleCustomColorMapColorAt25 = null;
        this.particleCustomColorMapColorAt50 = null;
        this.particleCustomColorMapColorAt75 = null;
        this.particleCustomColorMapColorAtBirth = null;
        this.particleCustomColorMapColorAtDeath = null;
        this.particleDeathColor = null;
        this.particleDeathSize = null;
        this.particleMaxOpacity = null;
        this.particleOpacityMap = null;
        this.particleParticleType = particleParticleType;
        this.particleRotationAxis = null;
        this.particleRotationInitial = null;
        this.particleRotationInitialVariation = null;
        this.particleRotationSpeed = null;
        this.particleRotationSpeedVariation = null;
        this.particleSizeVariation = null;
        this.particleTextureAlignToDirection = particleTextureAlignToDirection;
        this.particleTextureScatter = particleTextureScatter;
        this.particleTextureTextureLayer = particleTextureTextureLayer;
        this.particleTextureTextureTime = particleTextureTextureTime;
        this.particleTransferMode = null;
        this.particleVolumeShade = null;
        this.physicsAnimation = physicsAnimation;
        this.physicsDirectionAxisAxisX = physicsDirectionAxisAxisX;
        this.physicsDirectionAxisAxisY = physicsDirectionAxisAxisY;
        this.physicsDirectionAxisAxisZ = physicsDirectionAxisAxisZ;
        this.physicsExtra = physicsExtra;
        this.physicsExtraAngle = physicsExtraAngle;
        this.physicsFloorBounceSpread = physicsFloorBounceSpread;
        this.physicsFloorBounciness = physicsFloorBounciness;
        this.physicsFloorFloorAction = physicsFloorFloorAction;
        this.physicsFloorFloorPosition = physicsFloorFloorPosition;
        this.physicsFloorParticleVisibility = physicsFloorParticleVisibility;
        this.physicsFloorRandomBounciness = physicsFloorRandomBounciness;
        this.physicsFloorRenderAnimation = physicsFloorRenderAnimation;
        this.physicsGravity = physicsGravity;
        this.physicsGravityVectorGravityX = physicsGravityVectorGravityX;
        this.physicsGravityVectorGravityY = physicsGravityVectorGravityY;
        this.physicsGravityVectorGravityZ = physicsGravityVectorGravityZ;
        this.physicsInheritVelocity = physicsInheritVelocity;
        this.physicsResistance = physicsResistance;
        this.physicsVelocity = physicsVelocity;
        this.producerProducerX = producerProducerX;
        this.producerProducerY = producerProducerY;
        this.producerProducerZ = producerProducerZ;
        this.producerRadiusX = producerRadiusX;
        this.producerRadiusY = producerRadiusY;
        this.producerRadiusZ = producerRadiusZ;
    }

    /**
     * Creates options for `CreateParticleEmitter3DOptions` with positional values.
     */
    public CreateParticleEmitter3DOptions(Double birthRate, Double longevity, Double producerProducerX, Double producerProducerY, Double producerProducerZ, Double producerRadiusX, Double producerRadiusY, Double producerRadiusZ, Long physicsAnimation, Double physicsVelocity, Double physicsInheritVelocity, Double physicsGravity, Double physicsResistance, Double physicsExtra, Double physicsExtraAngle, Double physicsFloorFloorPosition, Long physicsFloorParticleVisibility, Boolean physicsFloorRenderAnimation, Long physicsFloorFloorAction, Double physicsFloorBounciness, Double physicsFloorRandomBounciness, Double physicsFloorBounceSpread, Double physicsDirectionAxisAxisX, Double physicsDirectionAxisAxisY, Double physicsDirectionAxisAxisZ, Double physicsGravityVectorGravityX, Double physicsGravityVectorGravityY, Double physicsGravityVectorGravityZ, Long particleParticleType, Integer particleTextureTextureLayer, Double particleTextureScatter, Long particleTextureTextureTime, Boolean particleTextureAlignToDirection, Double particleRotationSpeed) {
        this.birthRate = birthRate;
        this.extrasCompositeWithOriginal = null;
        this.extrasDepthCueDistance = null;
        this.extrasDepthCueFogColor = null;
        this.extrasDepthCueType = null;
        this.extrasEffectCameraDistance = null;
        this.extrasEffectCameraFov = null;
        this.extrasEffectCameraRotationX = null;
        this.extrasEffectCameraRotationY = null;
        this.extrasEffectCameraRotationZ = null;
        this.extrasHoldParticleRelease = null;
        this.extrasLightDirectionLightX = null;
        this.extrasLightDirectionLightY = null;
        this.extrasLightDirectionLightZ = null;
        this.extrasRandomSeed = null;
        this.longevity = longevity;
        this.particleBirthColor = null;
        this.particleBirthSize = null;
        this.particleColorMap = null;
        this.particleCustomColorMapColorAt25 = null;
        this.particleCustomColorMapColorAt50 = null;
        this.particleCustomColorMapColorAt75 = null;
        this.particleCustomColorMapColorAtBirth = null;
        this.particleCustomColorMapColorAtDeath = null;
        this.particleDeathColor = null;
        this.particleDeathSize = null;
        this.particleMaxOpacity = null;
        this.particleOpacityMap = null;
        this.particleParticleType = particleParticleType;
        this.particleRotationAxis = null;
        this.particleRotationInitial = null;
        this.particleRotationInitialVariation = null;
        this.particleRotationSpeed = particleRotationSpeed;
        this.particleRotationSpeedVariation = null;
        this.particleSizeVariation = null;
        this.particleTextureAlignToDirection = particleTextureAlignToDirection;
        this.particleTextureScatter = particleTextureScatter;
        this.particleTextureTextureLayer = particleTextureTextureLayer;
        this.particleTextureTextureTime = particleTextureTextureTime;
        this.particleTransferMode = null;
        this.particleVolumeShade = null;
        this.physicsAnimation = physicsAnimation;
        this.physicsDirectionAxisAxisX = physicsDirectionAxisAxisX;
        this.physicsDirectionAxisAxisY = physicsDirectionAxisAxisY;
        this.physicsDirectionAxisAxisZ = physicsDirectionAxisAxisZ;
        this.physicsExtra = physicsExtra;
        this.physicsExtraAngle = physicsExtraAngle;
        this.physicsFloorBounceSpread = physicsFloorBounceSpread;
        this.physicsFloorBounciness = physicsFloorBounciness;
        this.physicsFloorFloorAction = physicsFloorFloorAction;
        this.physicsFloorFloorPosition = physicsFloorFloorPosition;
        this.physicsFloorParticleVisibility = physicsFloorParticleVisibility;
        this.physicsFloorRandomBounciness = physicsFloorRandomBounciness;
        this.physicsFloorRenderAnimation = physicsFloorRenderAnimation;
        this.physicsGravity = physicsGravity;
        this.physicsGravityVectorGravityX = physicsGravityVectorGravityX;
        this.physicsGravityVectorGravityY = physicsGravityVectorGravityY;
        this.physicsGravityVectorGravityZ = physicsGravityVectorGravityZ;
        this.physicsInheritVelocity = physicsInheritVelocity;
        this.physicsResistance = physicsResistance;
        this.physicsVelocity = physicsVelocity;
        this.producerProducerX = producerProducerX;
        this.producerProducerY = producerProducerY;
        this.producerProducerZ = producerProducerZ;
        this.producerRadiusX = producerRadiusX;
        this.producerRadiusY = producerRadiusY;
        this.producerRadiusZ = producerRadiusZ;
    }

    /**
     * Creates options for `CreateParticleEmitter3DOptions` with positional values.
     */
    public CreateParticleEmitter3DOptions(Double birthRate, Double longevity, Double producerProducerX, Double producerProducerY, Double producerProducerZ, Double producerRadiusX, Double producerRadiusY, Double producerRadiusZ, Long physicsAnimation, Double physicsVelocity, Double physicsInheritVelocity, Double physicsGravity, Double physicsResistance, Double physicsExtra, Double physicsExtraAngle, Double physicsFloorFloorPosition, Long physicsFloorParticleVisibility, Boolean physicsFloorRenderAnimation, Long physicsFloorFloorAction, Double physicsFloorBounciness, Double physicsFloorRandomBounciness, Double physicsFloorBounceSpread, Double physicsDirectionAxisAxisX, Double physicsDirectionAxisAxisY, Double physicsDirectionAxisAxisZ, Double physicsGravityVectorGravityX, Double physicsGravityVectorGravityY, Double physicsGravityVectorGravityZ, Long particleParticleType, Integer particleTextureTextureLayer, Double particleTextureScatter, Long particleTextureTextureTime, Boolean particleTextureAlignToDirection, Double particleRotationSpeed, Double particleRotationInitial) {
        this.birthRate = birthRate;
        this.extrasCompositeWithOriginal = null;
        this.extrasDepthCueDistance = null;
        this.extrasDepthCueFogColor = null;
        this.extrasDepthCueType = null;
        this.extrasEffectCameraDistance = null;
        this.extrasEffectCameraFov = null;
        this.extrasEffectCameraRotationX = null;
        this.extrasEffectCameraRotationY = null;
        this.extrasEffectCameraRotationZ = null;
        this.extrasHoldParticleRelease = null;
        this.extrasLightDirectionLightX = null;
        this.extrasLightDirectionLightY = null;
        this.extrasLightDirectionLightZ = null;
        this.extrasRandomSeed = null;
        this.longevity = longevity;
        this.particleBirthColor = null;
        this.particleBirthSize = null;
        this.particleColorMap = null;
        this.particleCustomColorMapColorAt25 = null;
        this.particleCustomColorMapColorAt50 = null;
        this.particleCustomColorMapColorAt75 = null;
        this.particleCustomColorMapColorAtBirth = null;
        this.particleCustomColorMapColorAtDeath = null;
        this.particleDeathColor = null;
        this.particleDeathSize = null;
        this.particleMaxOpacity = null;
        this.particleOpacityMap = null;
        this.particleParticleType = particleParticleType;
        this.particleRotationAxis = null;
        this.particleRotationInitial = particleRotationInitial;
        this.particleRotationInitialVariation = null;
        this.particleRotationSpeed = particleRotationSpeed;
        this.particleRotationSpeedVariation = null;
        this.particleSizeVariation = null;
        this.particleTextureAlignToDirection = particleTextureAlignToDirection;
        this.particleTextureScatter = particleTextureScatter;
        this.particleTextureTextureLayer = particleTextureTextureLayer;
        this.particleTextureTextureTime = particleTextureTextureTime;
        this.particleTransferMode = null;
        this.particleVolumeShade = null;
        this.physicsAnimation = physicsAnimation;
        this.physicsDirectionAxisAxisX = physicsDirectionAxisAxisX;
        this.physicsDirectionAxisAxisY = physicsDirectionAxisAxisY;
        this.physicsDirectionAxisAxisZ = physicsDirectionAxisAxisZ;
        this.physicsExtra = physicsExtra;
        this.physicsExtraAngle = physicsExtraAngle;
        this.physicsFloorBounceSpread = physicsFloorBounceSpread;
        this.physicsFloorBounciness = physicsFloorBounciness;
        this.physicsFloorFloorAction = physicsFloorFloorAction;
        this.physicsFloorFloorPosition = physicsFloorFloorPosition;
        this.physicsFloorParticleVisibility = physicsFloorParticleVisibility;
        this.physicsFloorRandomBounciness = physicsFloorRandomBounciness;
        this.physicsFloorRenderAnimation = physicsFloorRenderAnimation;
        this.physicsGravity = physicsGravity;
        this.physicsGravityVectorGravityX = physicsGravityVectorGravityX;
        this.physicsGravityVectorGravityY = physicsGravityVectorGravityY;
        this.physicsGravityVectorGravityZ = physicsGravityVectorGravityZ;
        this.physicsInheritVelocity = physicsInheritVelocity;
        this.physicsResistance = physicsResistance;
        this.physicsVelocity = physicsVelocity;
        this.producerProducerX = producerProducerX;
        this.producerProducerY = producerProducerY;
        this.producerProducerZ = producerProducerZ;
        this.producerRadiusX = producerRadiusX;
        this.producerRadiusY = producerRadiusY;
        this.producerRadiusZ = producerRadiusZ;
    }

    /**
     * Creates options for `CreateParticleEmitter3DOptions` with positional values.
     */
    public CreateParticleEmitter3DOptions(Double birthRate, Double longevity, Double producerProducerX, Double producerProducerY, Double producerProducerZ, Double producerRadiusX, Double producerRadiusY, Double producerRadiusZ, Long physicsAnimation, Double physicsVelocity, Double physicsInheritVelocity, Double physicsGravity, Double physicsResistance, Double physicsExtra, Double physicsExtraAngle, Double physicsFloorFloorPosition, Long physicsFloorParticleVisibility, Boolean physicsFloorRenderAnimation, Long physicsFloorFloorAction, Double physicsFloorBounciness, Double physicsFloorRandomBounciness, Double physicsFloorBounceSpread, Double physicsDirectionAxisAxisX, Double physicsDirectionAxisAxisY, Double physicsDirectionAxisAxisZ, Double physicsGravityVectorGravityX, Double physicsGravityVectorGravityY, Double physicsGravityVectorGravityZ, Long particleParticleType, Integer particleTextureTextureLayer, Double particleTextureScatter, Long particleTextureTextureTime, Boolean particleTextureAlignToDirection, Double particleRotationSpeed, Double particleRotationInitial, Double particleRotationInitialVariation) {
        this.birthRate = birthRate;
        this.extrasCompositeWithOriginal = null;
        this.extrasDepthCueDistance = null;
        this.extrasDepthCueFogColor = null;
        this.extrasDepthCueType = null;
        this.extrasEffectCameraDistance = null;
        this.extrasEffectCameraFov = null;
        this.extrasEffectCameraRotationX = null;
        this.extrasEffectCameraRotationY = null;
        this.extrasEffectCameraRotationZ = null;
        this.extrasHoldParticleRelease = null;
        this.extrasLightDirectionLightX = null;
        this.extrasLightDirectionLightY = null;
        this.extrasLightDirectionLightZ = null;
        this.extrasRandomSeed = null;
        this.longevity = longevity;
        this.particleBirthColor = null;
        this.particleBirthSize = null;
        this.particleColorMap = null;
        this.particleCustomColorMapColorAt25 = null;
        this.particleCustomColorMapColorAt50 = null;
        this.particleCustomColorMapColorAt75 = null;
        this.particleCustomColorMapColorAtBirth = null;
        this.particleCustomColorMapColorAtDeath = null;
        this.particleDeathColor = null;
        this.particleDeathSize = null;
        this.particleMaxOpacity = null;
        this.particleOpacityMap = null;
        this.particleParticleType = particleParticleType;
        this.particleRotationAxis = null;
        this.particleRotationInitial = particleRotationInitial;
        this.particleRotationInitialVariation = particleRotationInitialVariation;
        this.particleRotationSpeed = particleRotationSpeed;
        this.particleRotationSpeedVariation = null;
        this.particleSizeVariation = null;
        this.particleTextureAlignToDirection = particleTextureAlignToDirection;
        this.particleTextureScatter = particleTextureScatter;
        this.particleTextureTextureLayer = particleTextureTextureLayer;
        this.particleTextureTextureTime = particleTextureTextureTime;
        this.particleTransferMode = null;
        this.particleVolumeShade = null;
        this.physicsAnimation = physicsAnimation;
        this.physicsDirectionAxisAxisX = physicsDirectionAxisAxisX;
        this.physicsDirectionAxisAxisY = physicsDirectionAxisAxisY;
        this.physicsDirectionAxisAxisZ = physicsDirectionAxisAxisZ;
        this.physicsExtra = physicsExtra;
        this.physicsExtraAngle = physicsExtraAngle;
        this.physicsFloorBounceSpread = physicsFloorBounceSpread;
        this.physicsFloorBounciness = physicsFloorBounciness;
        this.physicsFloorFloorAction = physicsFloorFloorAction;
        this.physicsFloorFloorPosition = physicsFloorFloorPosition;
        this.physicsFloorParticleVisibility = physicsFloorParticleVisibility;
        this.physicsFloorRandomBounciness = physicsFloorRandomBounciness;
        this.physicsFloorRenderAnimation = physicsFloorRenderAnimation;
        this.physicsGravity = physicsGravity;
        this.physicsGravityVectorGravityX = physicsGravityVectorGravityX;
        this.physicsGravityVectorGravityY = physicsGravityVectorGravityY;
        this.physicsGravityVectorGravityZ = physicsGravityVectorGravityZ;
        this.physicsInheritVelocity = physicsInheritVelocity;
        this.physicsResistance = physicsResistance;
        this.physicsVelocity = physicsVelocity;
        this.producerProducerX = producerProducerX;
        this.producerProducerY = producerProducerY;
        this.producerProducerZ = producerProducerZ;
        this.producerRadiusX = producerRadiusX;
        this.producerRadiusY = producerRadiusY;
        this.producerRadiusZ = producerRadiusZ;
    }

    /**
     * Creates options for `CreateParticleEmitter3DOptions` with positional values.
     */
    public CreateParticleEmitter3DOptions(Double birthRate, Double longevity, Double producerProducerX, Double producerProducerY, Double producerProducerZ, Double producerRadiusX, Double producerRadiusY, Double producerRadiusZ, Long physicsAnimation, Double physicsVelocity, Double physicsInheritVelocity, Double physicsGravity, Double physicsResistance, Double physicsExtra, Double physicsExtraAngle, Double physicsFloorFloorPosition, Long physicsFloorParticleVisibility, Boolean physicsFloorRenderAnimation, Long physicsFloorFloorAction, Double physicsFloorBounciness, Double physicsFloorRandomBounciness, Double physicsFloorBounceSpread, Double physicsDirectionAxisAxisX, Double physicsDirectionAxisAxisY, Double physicsDirectionAxisAxisZ, Double physicsGravityVectorGravityX, Double physicsGravityVectorGravityY, Double physicsGravityVectorGravityZ, Long particleParticleType, Integer particleTextureTextureLayer, Double particleTextureScatter, Long particleTextureTextureTime, Boolean particleTextureAlignToDirection, Double particleRotationSpeed, Double particleRotationInitial, Double particleRotationInitialVariation, Double particleRotationSpeedVariation) {
        this.birthRate = birthRate;
        this.extrasCompositeWithOriginal = null;
        this.extrasDepthCueDistance = null;
        this.extrasDepthCueFogColor = null;
        this.extrasDepthCueType = null;
        this.extrasEffectCameraDistance = null;
        this.extrasEffectCameraFov = null;
        this.extrasEffectCameraRotationX = null;
        this.extrasEffectCameraRotationY = null;
        this.extrasEffectCameraRotationZ = null;
        this.extrasHoldParticleRelease = null;
        this.extrasLightDirectionLightX = null;
        this.extrasLightDirectionLightY = null;
        this.extrasLightDirectionLightZ = null;
        this.extrasRandomSeed = null;
        this.longevity = longevity;
        this.particleBirthColor = null;
        this.particleBirthSize = null;
        this.particleColorMap = null;
        this.particleCustomColorMapColorAt25 = null;
        this.particleCustomColorMapColorAt50 = null;
        this.particleCustomColorMapColorAt75 = null;
        this.particleCustomColorMapColorAtBirth = null;
        this.particleCustomColorMapColorAtDeath = null;
        this.particleDeathColor = null;
        this.particleDeathSize = null;
        this.particleMaxOpacity = null;
        this.particleOpacityMap = null;
        this.particleParticleType = particleParticleType;
        this.particleRotationAxis = null;
        this.particleRotationInitial = particleRotationInitial;
        this.particleRotationInitialVariation = particleRotationInitialVariation;
        this.particleRotationSpeed = particleRotationSpeed;
        this.particleRotationSpeedVariation = particleRotationSpeedVariation;
        this.particleSizeVariation = null;
        this.particleTextureAlignToDirection = particleTextureAlignToDirection;
        this.particleTextureScatter = particleTextureScatter;
        this.particleTextureTextureLayer = particleTextureTextureLayer;
        this.particleTextureTextureTime = particleTextureTextureTime;
        this.particleTransferMode = null;
        this.particleVolumeShade = null;
        this.physicsAnimation = physicsAnimation;
        this.physicsDirectionAxisAxisX = physicsDirectionAxisAxisX;
        this.physicsDirectionAxisAxisY = physicsDirectionAxisAxisY;
        this.physicsDirectionAxisAxisZ = physicsDirectionAxisAxisZ;
        this.physicsExtra = physicsExtra;
        this.physicsExtraAngle = physicsExtraAngle;
        this.physicsFloorBounceSpread = physicsFloorBounceSpread;
        this.physicsFloorBounciness = physicsFloorBounciness;
        this.physicsFloorFloorAction = physicsFloorFloorAction;
        this.physicsFloorFloorPosition = physicsFloorFloorPosition;
        this.physicsFloorParticleVisibility = physicsFloorParticleVisibility;
        this.physicsFloorRandomBounciness = physicsFloorRandomBounciness;
        this.physicsFloorRenderAnimation = physicsFloorRenderAnimation;
        this.physicsGravity = physicsGravity;
        this.physicsGravityVectorGravityX = physicsGravityVectorGravityX;
        this.physicsGravityVectorGravityY = physicsGravityVectorGravityY;
        this.physicsGravityVectorGravityZ = physicsGravityVectorGravityZ;
        this.physicsInheritVelocity = physicsInheritVelocity;
        this.physicsResistance = physicsResistance;
        this.physicsVelocity = physicsVelocity;
        this.producerProducerX = producerProducerX;
        this.producerProducerY = producerProducerY;
        this.producerProducerZ = producerProducerZ;
        this.producerRadiusX = producerRadiusX;
        this.producerRadiusY = producerRadiusY;
        this.producerRadiusZ = producerRadiusZ;
    }

    /**
     * Creates options for `CreateParticleEmitter3DOptions` with positional values.
     */
    public CreateParticleEmitter3DOptions(Double birthRate, Double longevity, Double producerProducerX, Double producerProducerY, Double producerProducerZ, Double producerRadiusX, Double producerRadiusY, Double producerRadiusZ, Long physicsAnimation, Double physicsVelocity, Double physicsInheritVelocity, Double physicsGravity, Double physicsResistance, Double physicsExtra, Double physicsExtraAngle, Double physicsFloorFloorPosition, Long physicsFloorParticleVisibility, Boolean physicsFloorRenderAnimation, Long physicsFloorFloorAction, Double physicsFloorBounciness, Double physicsFloorRandomBounciness, Double physicsFloorBounceSpread, Double physicsDirectionAxisAxisX, Double physicsDirectionAxisAxisY, Double physicsDirectionAxisAxisZ, Double physicsGravityVectorGravityX, Double physicsGravityVectorGravityY, Double physicsGravityVectorGravityZ, Long particleParticleType, Integer particleTextureTextureLayer, Double particleTextureScatter, Long particleTextureTextureTime, Boolean particleTextureAlignToDirection, Double particleRotationSpeed, Double particleRotationInitial, Double particleRotationInitialVariation, Double particleRotationSpeedVariation, Long particleRotationAxis) {
        this.birthRate = birthRate;
        this.extrasCompositeWithOriginal = null;
        this.extrasDepthCueDistance = null;
        this.extrasDepthCueFogColor = null;
        this.extrasDepthCueType = null;
        this.extrasEffectCameraDistance = null;
        this.extrasEffectCameraFov = null;
        this.extrasEffectCameraRotationX = null;
        this.extrasEffectCameraRotationY = null;
        this.extrasEffectCameraRotationZ = null;
        this.extrasHoldParticleRelease = null;
        this.extrasLightDirectionLightX = null;
        this.extrasLightDirectionLightY = null;
        this.extrasLightDirectionLightZ = null;
        this.extrasRandomSeed = null;
        this.longevity = longevity;
        this.particleBirthColor = null;
        this.particleBirthSize = null;
        this.particleColorMap = null;
        this.particleCustomColorMapColorAt25 = null;
        this.particleCustomColorMapColorAt50 = null;
        this.particleCustomColorMapColorAt75 = null;
        this.particleCustomColorMapColorAtBirth = null;
        this.particleCustomColorMapColorAtDeath = null;
        this.particleDeathColor = null;
        this.particleDeathSize = null;
        this.particleMaxOpacity = null;
        this.particleOpacityMap = null;
        this.particleParticleType = particleParticleType;
        this.particleRotationAxis = particleRotationAxis;
        this.particleRotationInitial = particleRotationInitial;
        this.particleRotationInitialVariation = particleRotationInitialVariation;
        this.particleRotationSpeed = particleRotationSpeed;
        this.particleRotationSpeedVariation = particleRotationSpeedVariation;
        this.particleSizeVariation = null;
        this.particleTextureAlignToDirection = particleTextureAlignToDirection;
        this.particleTextureScatter = particleTextureScatter;
        this.particleTextureTextureLayer = particleTextureTextureLayer;
        this.particleTextureTextureTime = particleTextureTextureTime;
        this.particleTransferMode = null;
        this.particleVolumeShade = null;
        this.physicsAnimation = physicsAnimation;
        this.physicsDirectionAxisAxisX = physicsDirectionAxisAxisX;
        this.physicsDirectionAxisAxisY = physicsDirectionAxisAxisY;
        this.physicsDirectionAxisAxisZ = physicsDirectionAxisAxisZ;
        this.physicsExtra = physicsExtra;
        this.physicsExtraAngle = physicsExtraAngle;
        this.physicsFloorBounceSpread = physicsFloorBounceSpread;
        this.physicsFloorBounciness = physicsFloorBounciness;
        this.physicsFloorFloorAction = physicsFloorFloorAction;
        this.physicsFloorFloorPosition = physicsFloorFloorPosition;
        this.physicsFloorParticleVisibility = physicsFloorParticleVisibility;
        this.physicsFloorRandomBounciness = physicsFloorRandomBounciness;
        this.physicsFloorRenderAnimation = physicsFloorRenderAnimation;
        this.physicsGravity = physicsGravity;
        this.physicsGravityVectorGravityX = physicsGravityVectorGravityX;
        this.physicsGravityVectorGravityY = physicsGravityVectorGravityY;
        this.physicsGravityVectorGravityZ = physicsGravityVectorGravityZ;
        this.physicsInheritVelocity = physicsInheritVelocity;
        this.physicsResistance = physicsResistance;
        this.physicsVelocity = physicsVelocity;
        this.producerProducerX = producerProducerX;
        this.producerProducerY = producerProducerY;
        this.producerProducerZ = producerProducerZ;
        this.producerRadiusX = producerRadiusX;
        this.producerRadiusY = producerRadiusY;
        this.producerRadiusZ = producerRadiusZ;
    }

    /**
     * Creates options for `CreateParticleEmitter3DOptions` with positional values.
     */
    public CreateParticleEmitter3DOptions(Double birthRate, Double longevity, Double producerProducerX, Double producerProducerY, Double producerProducerZ, Double producerRadiusX, Double producerRadiusY, Double producerRadiusZ, Long physicsAnimation, Double physicsVelocity, Double physicsInheritVelocity, Double physicsGravity, Double physicsResistance, Double physicsExtra, Double physicsExtraAngle, Double physicsFloorFloorPosition, Long physicsFloorParticleVisibility, Boolean physicsFloorRenderAnimation, Long physicsFloorFloorAction, Double physicsFloorBounciness, Double physicsFloorRandomBounciness, Double physicsFloorBounceSpread, Double physicsDirectionAxisAxisX, Double physicsDirectionAxisAxisY, Double physicsDirectionAxisAxisZ, Double physicsGravityVectorGravityX, Double physicsGravityVectorGravityY, Double physicsGravityVectorGravityZ, Long particleParticleType, Integer particleTextureTextureLayer, Double particleTextureScatter, Long particleTextureTextureTime, Boolean particleTextureAlignToDirection, Double particleRotationSpeed, Double particleRotationInitial, Double particleRotationInitialVariation, Double particleRotationSpeedVariation, Long particleRotationAxis, Double particleBirthSize) {
        this.birthRate = birthRate;
        this.extrasCompositeWithOriginal = null;
        this.extrasDepthCueDistance = null;
        this.extrasDepthCueFogColor = null;
        this.extrasDepthCueType = null;
        this.extrasEffectCameraDistance = null;
        this.extrasEffectCameraFov = null;
        this.extrasEffectCameraRotationX = null;
        this.extrasEffectCameraRotationY = null;
        this.extrasEffectCameraRotationZ = null;
        this.extrasHoldParticleRelease = null;
        this.extrasLightDirectionLightX = null;
        this.extrasLightDirectionLightY = null;
        this.extrasLightDirectionLightZ = null;
        this.extrasRandomSeed = null;
        this.longevity = longevity;
        this.particleBirthColor = null;
        this.particleBirthSize = particleBirthSize;
        this.particleColorMap = null;
        this.particleCustomColorMapColorAt25 = null;
        this.particleCustomColorMapColorAt50 = null;
        this.particleCustomColorMapColorAt75 = null;
        this.particleCustomColorMapColorAtBirth = null;
        this.particleCustomColorMapColorAtDeath = null;
        this.particleDeathColor = null;
        this.particleDeathSize = null;
        this.particleMaxOpacity = null;
        this.particleOpacityMap = null;
        this.particleParticleType = particleParticleType;
        this.particleRotationAxis = particleRotationAxis;
        this.particleRotationInitial = particleRotationInitial;
        this.particleRotationInitialVariation = particleRotationInitialVariation;
        this.particleRotationSpeed = particleRotationSpeed;
        this.particleRotationSpeedVariation = particleRotationSpeedVariation;
        this.particleSizeVariation = null;
        this.particleTextureAlignToDirection = particleTextureAlignToDirection;
        this.particleTextureScatter = particleTextureScatter;
        this.particleTextureTextureLayer = particleTextureTextureLayer;
        this.particleTextureTextureTime = particleTextureTextureTime;
        this.particleTransferMode = null;
        this.particleVolumeShade = null;
        this.physicsAnimation = physicsAnimation;
        this.physicsDirectionAxisAxisX = physicsDirectionAxisAxisX;
        this.physicsDirectionAxisAxisY = physicsDirectionAxisAxisY;
        this.physicsDirectionAxisAxisZ = physicsDirectionAxisAxisZ;
        this.physicsExtra = physicsExtra;
        this.physicsExtraAngle = physicsExtraAngle;
        this.physicsFloorBounceSpread = physicsFloorBounceSpread;
        this.physicsFloorBounciness = physicsFloorBounciness;
        this.physicsFloorFloorAction = physicsFloorFloorAction;
        this.physicsFloorFloorPosition = physicsFloorFloorPosition;
        this.physicsFloorParticleVisibility = physicsFloorParticleVisibility;
        this.physicsFloorRandomBounciness = physicsFloorRandomBounciness;
        this.physicsFloorRenderAnimation = physicsFloorRenderAnimation;
        this.physicsGravity = physicsGravity;
        this.physicsGravityVectorGravityX = physicsGravityVectorGravityX;
        this.physicsGravityVectorGravityY = physicsGravityVectorGravityY;
        this.physicsGravityVectorGravityZ = physicsGravityVectorGravityZ;
        this.physicsInheritVelocity = physicsInheritVelocity;
        this.physicsResistance = physicsResistance;
        this.physicsVelocity = physicsVelocity;
        this.producerProducerX = producerProducerX;
        this.producerProducerY = producerProducerY;
        this.producerProducerZ = producerProducerZ;
        this.producerRadiusX = producerRadiusX;
        this.producerRadiusY = producerRadiusY;
        this.producerRadiusZ = producerRadiusZ;
    }

    /**
     * Creates options for `CreateParticleEmitter3DOptions` with positional values.
     */
    public CreateParticleEmitter3DOptions(Double birthRate, Double longevity, Double producerProducerX, Double producerProducerY, Double producerProducerZ, Double producerRadiusX, Double producerRadiusY, Double producerRadiusZ, Long physicsAnimation, Double physicsVelocity, Double physicsInheritVelocity, Double physicsGravity, Double physicsResistance, Double physicsExtra, Double physicsExtraAngle, Double physicsFloorFloorPosition, Long physicsFloorParticleVisibility, Boolean physicsFloorRenderAnimation, Long physicsFloorFloorAction, Double physicsFloorBounciness, Double physicsFloorRandomBounciness, Double physicsFloorBounceSpread, Double physicsDirectionAxisAxisX, Double physicsDirectionAxisAxisY, Double physicsDirectionAxisAxisZ, Double physicsGravityVectorGravityX, Double physicsGravityVectorGravityY, Double physicsGravityVectorGravityZ, Long particleParticleType, Integer particleTextureTextureLayer, Double particleTextureScatter, Long particleTextureTextureTime, Boolean particleTextureAlignToDirection, Double particleRotationSpeed, Double particleRotationInitial, Double particleRotationInitialVariation, Double particleRotationSpeedVariation, Long particleRotationAxis, Double particleBirthSize, Double particleDeathSize) {
        this.birthRate = birthRate;
        this.extrasCompositeWithOriginal = null;
        this.extrasDepthCueDistance = null;
        this.extrasDepthCueFogColor = null;
        this.extrasDepthCueType = null;
        this.extrasEffectCameraDistance = null;
        this.extrasEffectCameraFov = null;
        this.extrasEffectCameraRotationX = null;
        this.extrasEffectCameraRotationY = null;
        this.extrasEffectCameraRotationZ = null;
        this.extrasHoldParticleRelease = null;
        this.extrasLightDirectionLightX = null;
        this.extrasLightDirectionLightY = null;
        this.extrasLightDirectionLightZ = null;
        this.extrasRandomSeed = null;
        this.longevity = longevity;
        this.particleBirthColor = null;
        this.particleBirthSize = particleBirthSize;
        this.particleColorMap = null;
        this.particleCustomColorMapColorAt25 = null;
        this.particleCustomColorMapColorAt50 = null;
        this.particleCustomColorMapColorAt75 = null;
        this.particleCustomColorMapColorAtBirth = null;
        this.particleCustomColorMapColorAtDeath = null;
        this.particleDeathColor = null;
        this.particleDeathSize = particleDeathSize;
        this.particleMaxOpacity = null;
        this.particleOpacityMap = null;
        this.particleParticleType = particleParticleType;
        this.particleRotationAxis = particleRotationAxis;
        this.particleRotationInitial = particleRotationInitial;
        this.particleRotationInitialVariation = particleRotationInitialVariation;
        this.particleRotationSpeed = particleRotationSpeed;
        this.particleRotationSpeedVariation = particleRotationSpeedVariation;
        this.particleSizeVariation = null;
        this.particleTextureAlignToDirection = particleTextureAlignToDirection;
        this.particleTextureScatter = particleTextureScatter;
        this.particleTextureTextureLayer = particleTextureTextureLayer;
        this.particleTextureTextureTime = particleTextureTextureTime;
        this.particleTransferMode = null;
        this.particleVolumeShade = null;
        this.physicsAnimation = physicsAnimation;
        this.physicsDirectionAxisAxisX = physicsDirectionAxisAxisX;
        this.physicsDirectionAxisAxisY = physicsDirectionAxisAxisY;
        this.physicsDirectionAxisAxisZ = physicsDirectionAxisAxisZ;
        this.physicsExtra = physicsExtra;
        this.physicsExtraAngle = physicsExtraAngle;
        this.physicsFloorBounceSpread = physicsFloorBounceSpread;
        this.physicsFloorBounciness = physicsFloorBounciness;
        this.physicsFloorFloorAction = physicsFloorFloorAction;
        this.physicsFloorFloorPosition = physicsFloorFloorPosition;
        this.physicsFloorParticleVisibility = physicsFloorParticleVisibility;
        this.physicsFloorRandomBounciness = physicsFloorRandomBounciness;
        this.physicsFloorRenderAnimation = physicsFloorRenderAnimation;
        this.physicsGravity = physicsGravity;
        this.physicsGravityVectorGravityX = physicsGravityVectorGravityX;
        this.physicsGravityVectorGravityY = physicsGravityVectorGravityY;
        this.physicsGravityVectorGravityZ = physicsGravityVectorGravityZ;
        this.physicsInheritVelocity = physicsInheritVelocity;
        this.physicsResistance = physicsResistance;
        this.physicsVelocity = physicsVelocity;
        this.producerProducerX = producerProducerX;
        this.producerProducerY = producerProducerY;
        this.producerProducerZ = producerProducerZ;
        this.producerRadiusX = producerRadiusX;
        this.producerRadiusY = producerRadiusY;
        this.producerRadiusZ = producerRadiusZ;
    }

    /**
     * Creates options for `CreateParticleEmitter3DOptions` with positional values.
     */
    public CreateParticleEmitter3DOptions(Double birthRate, Double longevity, Double producerProducerX, Double producerProducerY, Double producerProducerZ, Double producerRadiusX, Double producerRadiusY, Double producerRadiusZ, Long physicsAnimation, Double physicsVelocity, Double physicsInheritVelocity, Double physicsGravity, Double physicsResistance, Double physicsExtra, Double physicsExtraAngle, Double physicsFloorFloorPosition, Long physicsFloorParticleVisibility, Boolean physicsFloorRenderAnimation, Long physicsFloorFloorAction, Double physicsFloorBounciness, Double physicsFloorRandomBounciness, Double physicsFloorBounceSpread, Double physicsDirectionAxisAxisX, Double physicsDirectionAxisAxisY, Double physicsDirectionAxisAxisZ, Double physicsGravityVectorGravityX, Double physicsGravityVectorGravityY, Double physicsGravityVectorGravityZ, Long particleParticleType, Integer particleTextureTextureLayer, Double particleTextureScatter, Long particleTextureTextureTime, Boolean particleTextureAlignToDirection, Double particleRotationSpeed, Double particleRotationInitial, Double particleRotationInitialVariation, Double particleRotationSpeedVariation, Long particleRotationAxis, Double particleBirthSize, Double particleDeathSize, Double particleSizeVariation) {
        this.birthRate = birthRate;
        this.extrasCompositeWithOriginal = null;
        this.extrasDepthCueDistance = null;
        this.extrasDepthCueFogColor = null;
        this.extrasDepthCueType = null;
        this.extrasEffectCameraDistance = null;
        this.extrasEffectCameraFov = null;
        this.extrasEffectCameraRotationX = null;
        this.extrasEffectCameraRotationY = null;
        this.extrasEffectCameraRotationZ = null;
        this.extrasHoldParticleRelease = null;
        this.extrasLightDirectionLightX = null;
        this.extrasLightDirectionLightY = null;
        this.extrasLightDirectionLightZ = null;
        this.extrasRandomSeed = null;
        this.longevity = longevity;
        this.particleBirthColor = null;
        this.particleBirthSize = particleBirthSize;
        this.particleColorMap = null;
        this.particleCustomColorMapColorAt25 = null;
        this.particleCustomColorMapColorAt50 = null;
        this.particleCustomColorMapColorAt75 = null;
        this.particleCustomColorMapColorAtBirth = null;
        this.particleCustomColorMapColorAtDeath = null;
        this.particleDeathColor = null;
        this.particleDeathSize = particleDeathSize;
        this.particleMaxOpacity = null;
        this.particleOpacityMap = null;
        this.particleParticleType = particleParticleType;
        this.particleRotationAxis = particleRotationAxis;
        this.particleRotationInitial = particleRotationInitial;
        this.particleRotationInitialVariation = particleRotationInitialVariation;
        this.particleRotationSpeed = particleRotationSpeed;
        this.particleRotationSpeedVariation = particleRotationSpeedVariation;
        this.particleSizeVariation = particleSizeVariation;
        this.particleTextureAlignToDirection = particleTextureAlignToDirection;
        this.particleTextureScatter = particleTextureScatter;
        this.particleTextureTextureLayer = particleTextureTextureLayer;
        this.particleTextureTextureTime = particleTextureTextureTime;
        this.particleTransferMode = null;
        this.particleVolumeShade = null;
        this.physicsAnimation = physicsAnimation;
        this.physicsDirectionAxisAxisX = physicsDirectionAxisAxisX;
        this.physicsDirectionAxisAxisY = physicsDirectionAxisAxisY;
        this.physicsDirectionAxisAxisZ = physicsDirectionAxisAxisZ;
        this.physicsExtra = physicsExtra;
        this.physicsExtraAngle = physicsExtraAngle;
        this.physicsFloorBounceSpread = physicsFloorBounceSpread;
        this.physicsFloorBounciness = physicsFloorBounciness;
        this.physicsFloorFloorAction = physicsFloorFloorAction;
        this.physicsFloorFloorPosition = physicsFloorFloorPosition;
        this.physicsFloorParticleVisibility = physicsFloorParticleVisibility;
        this.physicsFloorRandomBounciness = physicsFloorRandomBounciness;
        this.physicsFloorRenderAnimation = physicsFloorRenderAnimation;
        this.physicsGravity = physicsGravity;
        this.physicsGravityVectorGravityX = physicsGravityVectorGravityX;
        this.physicsGravityVectorGravityY = physicsGravityVectorGravityY;
        this.physicsGravityVectorGravityZ = physicsGravityVectorGravityZ;
        this.physicsInheritVelocity = physicsInheritVelocity;
        this.physicsResistance = physicsResistance;
        this.physicsVelocity = physicsVelocity;
        this.producerProducerX = producerProducerX;
        this.producerProducerY = producerProducerY;
        this.producerProducerZ = producerProducerZ;
        this.producerRadiusX = producerRadiusX;
        this.producerRadiusY = producerRadiusY;
        this.producerRadiusZ = producerRadiusZ;
    }

    /**
     * Creates options for `CreateParticleEmitter3DOptions` with positional values.
     */
    public CreateParticleEmitter3DOptions(Double birthRate, Double longevity, Double producerProducerX, Double producerProducerY, Double producerProducerZ, Double producerRadiusX, Double producerRadiusY, Double producerRadiusZ, Long physicsAnimation, Double physicsVelocity, Double physicsInheritVelocity, Double physicsGravity, Double physicsResistance, Double physicsExtra, Double physicsExtraAngle, Double physicsFloorFloorPosition, Long physicsFloorParticleVisibility, Boolean physicsFloorRenderAnimation, Long physicsFloorFloorAction, Double physicsFloorBounciness, Double physicsFloorRandomBounciness, Double physicsFloorBounceSpread, Double physicsDirectionAxisAxisX, Double physicsDirectionAxisAxisY, Double physicsDirectionAxisAxisZ, Double physicsGravityVectorGravityX, Double physicsGravityVectorGravityY, Double physicsGravityVectorGravityZ, Long particleParticleType, Integer particleTextureTextureLayer, Double particleTextureScatter, Long particleTextureTextureTime, Boolean particleTextureAlignToDirection, Double particleRotationSpeed, Double particleRotationInitial, Double particleRotationInitialVariation, Double particleRotationSpeedVariation, Long particleRotationAxis, Double particleBirthSize, Double particleDeathSize, Double particleSizeVariation, Double particleMaxOpacity) {
        this.birthRate = birthRate;
        this.extrasCompositeWithOriginal = null;
        this.extrasDepthCueDistance = null;
        this.extrasDepthCueFogColor = null;
        this.extrasDepthCueType = null;
        this.extrasEffectCameraDistance = null;
        this.extrasEffectCameraFov = null;
        this.extrasEffectCameraRotationX = null;
        this.extrasEffectCameraRotationY = null;
        this.extrasEffectCameraRotationZ = null;
        this.extrasHoldParticleRelease = null;
        this.extrasLightDirectionLightX = null;
        this.extrasLightDirectionLightY = null;
        this.extrasLightDirectionLightZ = null;
        this.extrasRandomSeed = null;
        this.longevity = longevity;
        this.particleBirthColor = null;
        this.particleBirthSize = particleBirthSize;
        this.particleColorMap = null;
        this.particleCustomColorMapColorAt25 = null;
        this.particleCustomColorMapColorAt50 = null;
        this.particleCustomColorMapColorAt75 = null;
        this.particleCustomColorMapColorAtBirth = null;
        this.particleCustomColorMapColorAtDeath = null;
        this.particleDeathColor = null;
        this.particleDeathSize = particleDeathSize;
        this.particleMaxOpacity = particleMaxOpacity;
        this.particleOpacityMap = null;
        this.particleParticleType = particleParticleType;
        this.particleRotationAxis = particleRotationAxis;
        this.particleRotationInitial = particleRotationInitial;
        this.particleRotationInitialVariation = particleRotationInitialVariation;
        this.particleRotationSpeed = particleRotationSpeed;
        this.particleRotationSpeedVariation = particleRotationSpeedVariation;
        this.particleSizeVariation = particleSizeVariation;
        this.particleTextureAlignToDirection = particleTextureAlignToDirection;
        this.particleTextureScatter = particleTextureScatter;
        this.particleTextureTextureLayer = particleTextureTextureLayer;
        this.particleTextureTextureTime = particleTextureTextureTime;
        this.particleTransferMode = null;
        this.particleVolumeShade = null;
        this.physicsAnimation = physicsAnimation;
        this.physicsDirectionAxisAxisX = physicsDirectionAxisAxisX;
        this.physicsDirectionAxisAxisY = physicsDirectionAxisAxisY;
        this.physicsDirectionAxisAxisZ = physicsDirectionAxisAxisZ;
        this.physicsExtra = physicsExtra;
        this.physicsExtraAngle = physicsExtraAngle;
        this.physicsFloorBounceSpread = physicsFloorBounceSpread;
        this.physicsFloorBounciness = physicsFloorBounciness;
        this.physicsFloorFloorAction = physicsFloorFloorAction;
        this.physicsFloorFloorPosition = physicsFloorFloorPosition;
        this.physicsFloorParticleVisibility = physicsFloorParticleVisibility;
        this.physicsFloorRandomBounciness = physicsFloorRandomBounciness;
        this.physicsFloorRenderAnimation = physicsFloorRenderAnimation;
        this.physicsGravity = physicsGravity;
        this.physicsGravityVectorGravityX = physicsGravityVectorGravityX;
        this.physicsGravityVectorGravityY = physicsGravityVectorGravityY;
        this.physicsGravityVectorGravityZ = physicsGravityVectorGravityZ;
        this.physicsInheritVelocity = physicsInheritVelocity;
        this.physicsResistance = physicsResistance;
        this.physicsVelocity = physicsVelocity;
        this.producerProducerX = producerProducerX;
        this.producerProducerY = producerProducerY;
        this.producerProducerZ = producerProducerZ;
        this.producerRadiusX = producerRadiusX;
        this.producerRadiusY = producerRadiusY;
        this.producerRadiusZ = producerRadiusZ;
    }

    /**
     * Creates options for `CreateParticleEmitter3DOptions` with positional values.
     */
    public CreateParticleEmitter3DOptions(Double birthRate, Double longevity, Double producerProducerX, Double producerProducerY, Double producerProducerZ, Double producerRadiusX, Double producerRadiusY, Double producerRadiusZ, Long physicsAnimation, Double physicsVelocity, Double physicsInheritVelocity, Double physicsGravity, Double physicsResistance, Double physicsExtra, Double physicsExtraAngle, Double physicsFloorFloorPosition, Long physicsFloorParticleVisibility, Boolean physicsFloorRenderAnimation, Long physicsFloorFloorAction, Double physicsFloorBounciness, Double physicsFloorRandomBounciness, Double physicsFloorBounceSpread, Double physicsDirectionAxisAxisX, Double physicsDirectionAxisAxisY, Double physicsDirectionAxisAxisZ, Double physicsGravityVectorGravityX, Double physicsGravityVectorGravityY, Double physicsGravityVectorGravityZ, Long particleParticleType, Integer particleTextureTextureLayer, Double particleTextureScatter, Long particleTextureTextureTime, Boolean particleTextureAlignToDirection, Double particleRotationSpeed, Double particleRotationInitial, Double particleRotationInitialVariation, Double particleRotationSpeedVariation, Long particleRotationAxis, Double particleBirthSize, Double particleDeathSize, Double particleSizeVariation, Double particleMaxOpacity, Long particleOpacityMap) {
        this.birthRate = birthRate;
        this.extrasCompositeWithOriginal = null;
        this.extrasDepthCueDistance = null;
        this.extrasDepthCueFogColor = null;
        this.extrasDepthCueType = null;
        this.extrasEffectCameraDistance = null;
        this.extrasEffectCameraFov = null;
        this.extrasEffectCameraRotationX = null;
        this.extrasEffectCameraRotationY = null;
        this.extrasEffectCameraRotationZ = null;
        this.extrasHoldParticleRelease = null;
        this.extrasLightDirectionLightX = null;
        this.extrasLightDirectionLightY = null;
        this.extrasLightDirectionLightZ = null;
        this.extrasRandomSeed = null;
        this.longevity = longevity;
        this.particleBirthColor = null;
        this.particleBirthSize = particleBirthSize;
        this.particleColorMap = null;
        this.particleCustomColorMapColorAt25 = null;
        this.particleCustomColorMapColorAt50 = null;
        this.particleCustomColorMapColorAt75 = null;
        this.particleCustomColorMapColorAtBirth = null;
        this.particleCustomColorMapColorAtDeath = null;
        this.particleDeathColor = null;
        this.particleDeathSize = particleDeathSize;
        this.particleMaxOpacity = particleMaxOpacity;
        this.particleOpacityMap = particleOpacityMap;
        this.particleParticleType = particleParticleType;
        this.particleRotationAxis = particleRotationAxis;
        this.particleRotationInitial = particleRotationInitial;
        this.particleRotationInitialVariation = particleRotationInitialVariation;
        this.particleRotationSpeed = particleRotationSpeed;
        this.particleRotationSpeedVariation = particleRotationSpeedVariation;
        this.particleSizeVariation = particleSizeVariation;
        this.particleTextureAlignToDirection = particleTextureAlignToDirection;
        this.particleTextureScatter = particleTextureScatter;
        this.particleTextureTextureLayer = particleTextureTextureLayer;
        this.particleTextureTextureTime = particleTextureTextureTime;
        this.particleTransferMode = null;
        this.particleVolumeShade = null;
        this.physicsAnimation = physicsAnimation;
        this.physicsDirectionAxisAxisX = physicsDirectionAxisAxisX;
        this.physicsDirectionAxisAxisY = physicsDirectionAxisAxisY;
        this.physicsDirectionAxisAxisZ = physicsDirectionAxisAxisZ;
        this.physicsExtra = physicsExtra;
        this.physicsExtraAngle = physicsExtraAngle;
        this.physicsFloorBounceSpread = physicsFloorBounceSpread;
        this.physicsFloorBounciness = physicsFloorBounciness;
        this.physicsFloorFloorAction = physicsFloorFloorAction;
        this.physicsFloorFloorPosition = physicsFloorFloorPosition;
        this.physicsFloorParticleVisibility = physicsFloorParticleVisibility;
        this.physicsFloorRandomBounciness = physicsFloorRandomBounciness;
        this.physicsFloorRenderAnimation = physicsFloorRenderAnimation;
        this.physicsGravity = physicsGravity;
        this.physicsGravityVectorGravityX = physicsGravityVectorGravityX;
        this.physicsGravityVectorGravityY = physicsGravityVectorGravityY;
        this.physicsGravityVectorGravityZ = physicsGravityVectorGravityZ;
        this.physicsInheritVelocity = physicsInheritVelocity;
        this.physicsResistance = physicsResistance;
        this.physicsVelocity = physicsVelocity;
        this.producerProducerX = producerProducerX;
        this.producerProducerY = producerProducerY;
        this.producerProducerZ = producerProducerZ;
        this.producerRadiusX = producerRadiusX;
        this.producerRadiusY = producerRadiusY;
        this.producerRadiusZ = producerRadiusZ;
    }

    /**
     * Creates options for `CreateParticleEmitter3DOptions` with positional values.
     */
    public CreateParticleEmitter3DOptions(Double birthRate, Double longevity, Double producerProducerX, Double producerProducerY, Double producerProducerZ, Double producerRadiusX, Double producerRadiusY, Double producerRadiusZ, Long physicsAnimation, Double physicsVelocity, Double physicsInheritVelocity, Double physicsGravity, Double physicsResistance, Double physicsExtra, Double physicsExtraAngle, Double physicsFloorFloorPosition, Long physicsFloorParticleVisibility, Boolean physicsFloorRenderAnimation, Long physicsFloorFloorAction, Double physicsFloorBounciness, Double physicsFloorRandomBounciness, Double physicsFloorBounceSpread, Double physicsDirectionAxisAxisX, Double physicsDirectionAxisAxisY, Double physicsDirectionAxisAxisZ, Double physicsGravityVectorGravityX, Double physicsGravityVectorGravityY, Double physicsGravityVectorGravityZ, Long particleParticleType, Integer particleTextureTextureLayer, Double particleTextureScatter, Long particleTextureTextureTime, Boolean particleTextureAlignToDirection, Double particleRotationSpeed, Double particleRotationInitial, Double particleRotationInitialVariation, Double particleRotationSpeedVariation, Long particleRotationAxis, Double particleBirthSize, Double particleDeathSize, Double particleSizeVariation, Double particleMaxOpacity, Long particleOpacityMap, Long particleColorMap) {
        this.birthRate = birthRate;
        this.extrasCompositeWithOriginal = null;
        this.extrasDepthCueDistance = null;
        this.extrasDepthCueFogColor = null;
        this.extrasDepthCueType = null;
        this.extrasEffectCameraDistance = null;
        this.extrasEffectCameraFov = null;
        this.extrasEffectCameraRotationX = null;
        this.extrasEffectCameraRotationY = null;
        this.extrasEffectCameraRotationZ = null;
        this.extrasHoldParticleRelease = null;
        this.extrasLightDirectionLightX = null;
        this.extrasLightDirectionLightY = null;
        this.extrasLightDirectionLightZ = null;
        this.extrasRandomSeed = null;
        this.longevity = longevity;
        this.particleBirthColor = null;
        this.particleBirthSize = particleBirthSize;
        this.particleColorMap = particleColorMap;
        this.particleCustomColorMapColorAt25 = null;
        this.particleCustomColorMapColorAt50 = null;
        this.particleCustomColorMapColorAt75 = null;
        this.particleCustomColorMapColorAtBirth = null;
        this.particleCustomColorMapColorAtDeath = null;
        this.particleDeathColor = null;
        this.particleDeathSize = particleDeathSize;
        this.particleMaxOpacity = particleMaxOpacity;
        this.particleOpacityMap = particleOpacityMap;
        this.particleParticleType = particleParticleType;
        this.particleRotationAxis = particleRotationAxis;
        this.particleRotationInitial = particleRotationInitial;
        this.particleRotationInitialVariation = particleRotationInitialVariation;
        this.particleRotationSpeed = particleRotationSpeed;
        this.particleRotationSpeedVariation = particleRotationSpeedVariation;
        this.particleSizeVariation = particleSizeVariation;
        this.particleTextureAlignToDirection = particleTextureAlignToDirection;
        this.particleTextureScatter = particleTextureScatter;
        this.particleTextureTextureLayer = particleTextureTextureLayer;
        this.particleTextureTextureTime = particleTextureTextureTime;
        this.particleTransferMode = null;
        this.particleVolumeShade = null;
        this.physicsAnimation = physicsAnimation;
        this.physicsDirectionAxisAxisX = physicsDirectionAxisAxisX;
        this.physicsDirectionAxisAxisY = physicsDirectionAxisAxisY;
        this.physicsDirectionAxisAxisZ = physicsDirectionAxisAxisZ;
        this.physicsExtra = physicsExtra;
        this.physicsExtraAngle = physicsExtraAngle;
        this.physicsFloorBounceSpread = physicsFloorBounceSpread;
        this.physicsFloorBounciness = physicsFloorBounciness;
        this.physicsFloorFloorAction = physicsFloorFloorAction;
        this.physicsFloorFloorPosition = physicsFloorFloorPosition;
        this.physicsFloorParticleVisibility = physicsFloorParticleVisibility;
        this.physicsFloorRandomBounciness = physicsFloorRandomBounciness;
        this.physicsFloorRenderAnimation = physicsFloorRenderAnimation;
        this.physicsGravity = physicsGravity;
        this.physicsGravityVectorGravityX = physicsGravityVectorGravityX;
        this.physicsGravityVectorGravityY = physicsGravityVectorGravityY;
        this.physicsGravityVectorGravityZ = physicsGravityVectorGravityZ;
        this.physicsInheritVelocity = physicsInheritVelocity;
        this.physicsResistance = physicsResistance;
        this.physicsVelocity = physicsVelocity;
        this.producerProducerX = producerProducerX;
        this.producerProducerY = producerProducerY;
        this.producerProducerZ = producerProducerZ;
        this.producerRadiusX = producerRadiusX;
        this.producerRadiusY = producerRadiusY;
        this.producerRadiusZ = producerRadiusZ;
    }

    /**
     * Creates options for `CreateParticleEmitter3DOptions` with positional values.
     */
    public CreateParticleEmitter3DOptions(Double birthRate, Double longevity, Double producerProducerX, Double producerProducerY, Double producerProducerZ, Double producerRadiusX, Double producerRadiusY, Double producerRadiusZ, Long physicsAnimation, Double physicsVelocity, Double physicsInheritVelocity, Double physicsGravity, Double physicsResistance, Double physicsExtra, Double physicsExtraAngle, Double physicsFloorFloorPosition, Long physicsFloorParticleVisibility, Boolean physicsFloorRenderAnimation, Long physicsFloorFloorAction, Double physicsFloorBounciness, Double physicsFloorRandomBounciness, Double physicsFloorBounceSpread, Double physicsDirectionAxisAxisX, Double physicsDirectionAxisAxisY, Double physicsDirectionAxisAxisZ, Double physicsGravityVectorGravityX, Double physicsGravityVectorGravityY, Double physicsGravityVectorGravityZ, Long particleParticleType, Integer particleTextureTextureLayer, Double particleTextureScatter, Long particleTextureTextureTime, Boolean particleTextureAlignToDirection, Double particleRotationSpeed, Double particleRotationInitial, Double particleRotationInitialVariation, Double particleRotationSpeedVariation, Long particleRotationAxis, Double particleBirthSize, Double particleDeathSize, Double particleSizeVariation, Double particleMaxOpacity, Long particleOpacityMap, Long particleColorMap, Color4 particleBirthColor) {
        this.birthRate = birthRate;
        this.extrasCompositeWithOriginal = null;
        this.extrasDepthCueDistance = null;
        this.extrasDepthCueFogColor = null;
        this.extrasDepthCueType = null;
        this.extrasEffectCameraDistance = null;
        this.extrasEffectCameraFov = null;
        this.extrasEffectCameraRotationX = null;
        this.extrasEffectCameraRotationY = null;
        this.extrasEffectCameraRotationZ = null;
        this.extrasHoldParticleRelease = null;
        this.extrasLightDirectionLightX = null;
        this.extrasLightDirectionLightY = null;
        this.extrasLightDirectionLightZ = null;
        this.extrasRandomSeed = null;
        this.longevity = longevity;
        this.particleBirthColor = particleBirthColor;
        this.particleBirthSize = particleBirthSize;
        this.particleColorMap = particleColorMap;
        this.particleCustomColorMapColorAt25 = null;
        this.particleCustomColorMapColorAt50 = null;
        this.particleCustomColorMapColorAt75 = null;
        this.particleCustomColorMapColorAtBirth = null;
        this.particleCustomColorMapColorAtDeath = null;
        this.particleDeathColor = null;
        this.particleDeathSize = particleDeathSize;
        this.particleMaxOpacity = particleMaxOpacity;
        this.particleOpacityMap = particleOpacityMap;
        this.particleParticleType = particleParticleType;
        this.particleRotationAxis = particleRotationAxis;
        this.particleRotationInitial = particleRotationInitial;
        this.particleRotationInitialVariation = particleRotationInitialVariation;
        this.particleRotationSpeed = particleRotationSpeed;
        this.particleRotationSpeedVariation = particleRotationSpeedVariation;
        this.particleSizeVariation = particleSizeVariation;
        this.particleTextureAlignToDirection = particleTextureAlignToDirection;
        this.particleTextureScatter = particleTextureScatter;
        this.particleTextureTextureLayer = particleTextureTextureLayer;
        this.particleTextureTextureTime = particleTextureTextureTime;
        this.particleTransferMode = null;
        this.particleVolumeShade = null;
        this.physicsAnimation = physicsAnimation;
        this.physicsDirectionAxisAxisX = physicsDirectionAxisAxisX;
        this.physicsDirectionAxisAxisY = physicsDirectionAxisAxisY;
        this.physicsDirectionAxisAxisZ = physicsDirectionAxisAxisZ;
        this.physicsExtra = physicsExtra;
        this.physicsExtraAngle = physicsExtraAngle;
        this.physicsFloorBounceSpread = physicsFloorBounceSpread;
        this.physicsFloorBounciness = physicsFloorBounciness;
        this.physicsFloorFloorAction = physicsFloorFloorAction;
        this.physicsFloorFloorPosition = physicsFloorFloorPosition;
        this.physicsFloorParticleVisibility = physicsFloorParticleVisibility;
        this.physicsFloorRandomBounciness = physicsFloorRandomBounciness;
        this.physicsFloorRenderAnimation = physicsFloorRenderAnimation;
        this.physicsGravity = physicsGravity;
        this.physicsGravityVectorGravityX = physicsGravityVectorGravityX;
        this.physicsGravityVectorGravityY = physicsGravityVectorGravityY;
        this.physicsGravityVectorGravityZ = physicsGravityVectorGravityZ;
        this.physicsInheritVelocity = physicsInheritVelocity;
        this.physicsResistance = physicsResistance;
        this.physicsVelocity = physicsVelocity;
        this.producerProducerX = producerProducerX;
        this.producerProducerY = producerProducerY;
        this.producerProducerZ = producerProducerZ;
        this.producerRadiusX = producerRadiusX;
        this.producerRadiusY = producerRadiusY;
        this.producerRadiusZ = producerRadiusZ;
    }

    /**
     * Creates options for `CreateParticleEmitter3DOptions` with positional values.
     */
    public CreateParticleEmitter3DOptions(Double birthRate, Double longevity, Double producerProducerX, Double producerProducerY, Double producerProducerZ, Double producerRadiusX, Double producerRadiusY, Double producerRadiusZ, Long physicsAnimation, Double physicsVelocity, Double physicsInheritVelocity, Double physicsGravity, Double physicsResistance, Double physicsExtra, Double physicsExtraAngle, Double physicsFloorFloorPosition, Long physicsFloorParticleVisibility, Boolean physicsFloorRenderAnimation, Long physicsFloorFloorAction, Double physicsFloorBounciness, Double physicsFloorRandomBounciness, Double physicsFloorBounceSpread, Double physicsDirectionAxisAxisX, Double physicsDirectionAxisAxisY, Double physicsDirectionAxisAxisZ, Double physicsGravityVectorGravityX, Double physicsGravityVectorGravityY, Double physicsGravityVectorGravityZ, Long particleParticleType, Integer particleTextureTextureLayer, Double particleTextureScatter, Long particleTextureTextureTime, Boolean particleTextureAlignToDirection, Double particleRotationSpeed, Double particleRotationInitial, Double particleRotationInitialVariation, Double particleRotationSpeedVariation, Long particleRotationAxis, Double particleBirthSize, Double particleDeathSize, Double particleSizeVariation, Double particleMaxOpacity, Long particleOpacityMap, Long particleColorMap, Color4 particleBirthColor, Color4 particleDeathColor) {
        this.birthRate = birthRate;
        this.extrasCompositeWithOriginal = null;
        this.extrasDepthCueDistance = null;
        this.extrasDepthCueFogColor = null;
        this.extrasDepthCueType = null;
        this.extrasEffectCameraDistance = null;
        this.extrasEffectCameraFov = null;
        this.extrasEffectCameraRotationX = null;
        this.extrasEffectCameraRotationY = null;
        this.extrasEffectCameraRotationZ = null;
        this.extrasHoldParticleRelease = null;
        this.extrasLightDirectionLightX = null;
        this.extrasLightDirectionLightY = null;
        this.extrasLightDirectionLightZ = null;
        this.extrasRandomSeed = null;
        this.longevity = longevity;
        this.particleBirthColor = particleBirthColor;
        this.particleBirthSize = particleBirthSize;
        this.particleColorMap = particleColorMap;
        this.particleCustomColorMapColorAt25 = null;
        this.particleCustomColorMapColorAt50 = null;
        this.particleCustomColorMapColorAt75 = null;
        this.particleCustomColorMapColorAtBirth = null;
        this.particleCustomColorMapColorAtDeath = null;
        this.particleDeathColor = particleDeathColor;
        this.particleDeathSize = particleDeathSize;
        this.particleMaxOpacity = particleMaxOpacity;
        this.particleOpacityMap = particleOpacityMap;
        this.particleParticleType = particleParticleType;
        this.particleRotationAxis = particleRotationAxis;
        this.particleRotationInitial = particleRotationInitial;
        this.particleRotationInitialVariation = particleRotationInitialVariation;
        this.particleRotationSpeed = particleRotationSpeed;
        this.particleRotationSpeedVariation = particleRotationSpeedVariation;
        this.particleSizeVariation = particleSizeVariation;
        this.particleTextureAlignToDirection = particleTextureAlignToDirection;
        this.particleTextureScatter = particleTextureScatter;
        this.particleTextureTextureLayer = particleTextureTextureLayer;
        this.particleTextureTextureTime = particleTextureTextureTime;
        this.particleTransferMode = null;
        this.particleVolumeShade = null;
        this.physicsAnimation = physicsAnimation;
        this.physicsDirectionAxisAxisX = physicsDirectionAxisAxisX;
        this.physicsDirectionAxisAxisY = physicsDirectionAxisAxisY;
        this.physicsDirectionAxisAxisZ = physicsDirectionAxisAxisZ;
        this.physicsExtra = physicsExtra;
        this.physicsExtraAngle = physicsExtraAngle;
        this.physicsFloorBounceSpread = physicsFloorBounceSpread;
        this.physicsFloorBounciness = physicsFloorBounciness;
        this.physicsFloorFloorAction = physicsFloorFloorAction;
        this.physicsFloorFloorPosition = physicsFloorFloorPosition;
        this.physicsFloorParticleVisibility = physicsFloorParticleVisibility;
        this.physicsFloorRandomBounciness = physicsFloorRandomBounciness;
        this.physicsFloorRenderAnimation = physicsFloorRenderAnimation;
        this.physicsGravity = physicsGravity;
        this.physicsGravityVectorGravityX = physicsGravityVectorGravityX;
        this.physicsGravityVectorGravityY = physicsGravityVectorGravityY;
        this.physicsGravityVectorGravityZ = physicsGravityVectorGravityZ;
        this.physicsInheritVelocity = physicsInheritVelocity;
        this.physicsResistance = physicsResistance;
        this.physicsVelocity = physicsVelocity;
        this.producerProducerX = producerProducerX;
        this.producerProducerY = producerProducerY;
        this.producerProducerZ = producerProducerZ;
        this.producerRadiusX = producerRadiusX;
        this.producerRadiusY = producerRadiusY;
        this.producerRadiusZ = producerRadiusZ;
    }

    /**
     * Creates options for `CreateParticleEmitter3DOptions` with positional values.
     */
    public CreateParticleEmitter3DOptions(Double birthRate, Double longevity, Double producerProducerX, Double producerProducerY, Double producerProducerZ, Double producerRadiusX, Double producerRadiusY, Double producerRadiusZ, Long physicsAnimation, Double physicsVelocity, Double physicsInheritVelocity, Double physicsGravity, Double physicsResistance, Double physicsExtra, Double physicsExtraAngle, Double physicsFloorFloorPosition, Long physicsFloorParticleVisibility, Boolean physicsFloorRenderAnimation, Long physicsFloorFloorAction, Double physicsFloorBounciness, Double physicsFloorRandomBounciness, Double physicsFloorBounceSpread, Double physicsDirectionAxisAxisX, Double physicsDirectionAxisAxisY, Double physicsDirectionAxisAxisZ, Double physicsGravityVectorGravityX, Double physicsGravityVectorGravityY, Double physicsGravityVectorGravityZ, Long particleParticleType, Integer particleTextureTextureLayer, Double particleTextureScatter, Long particleTextureTextureTime, Boolean particleTextureAlignToDirection, Double particleRotationSpeed, Double particleRotationInitial, Double particleRotationInitialVariation, Double particleRotationSpeedVariation, Long particleRotationAxis, Double particleBirthSize, Double particleDeathSize, Double particleSizeVariation, Double particleMaxOpacity, Long particleOpacityMap, Long particleColorMap, Color4 particleBirthColor, Color4 particleDeathColor, Color4 particleCustomColorMapColorAtBirth) {
        this.birthRate = birthRate;
        this.extrasCompositeWithOriginal = null;
        this.extrasDepthCueDistance = null;
        this.extrasDepthCueFogColor = null;
        this.extrasDepthCueType = null;
        this.extrasEffectCameraDistance = null;
        this.extrasEffectCameraFov = null;
        this.extrasEffectCameraRotationX = null;
        this.extrasEffectCameraRotationY = null;
        this.extrasEffectCameraRotationZ = null;
        this.extrasHoldParticleRelease = null;
        this.extrasLightDirectionLightX = null;
        this.extrasLightDirectionLightY = null;
        this.extrasLightDirectionLightZ = null;
        this.extrasRandomSeed = null;
        this.longevity = longevity;
        this.particleBirthColor = particleBirthColor;
        this.particleBirthSize = particleBirthSize;
        this.particleColorMap = particleColorMap;
        this.particleCustomColorMapColorAt25 = null;
        this.particleCustomColorMapColorAt50 = null;
        this.particleCustomColorMapColorAt75 = null;
        this.particleCustomColorMapColorAtBirth = particleCustomColorMapColorAtBirth;
        this.particleCustomColorMapColorAtDeath = null;
        this.particleDeathColor = particleDeathColor;
        this.particleDeathSize = particleDeathSize;
        this.particleMaxOpacity = particleMaxOpacity;
        this.particleOpacityMap = particleOpacityMap;
        this.particleParticleType = particleParticleType;
        this.particleRotationAxis = particleRotationAxis;
        this.particleRotationInitial = particleRotationInitial;
        this.particleRotationInitialVariation = particleRotationInitialVariation;
        this.particleRotationSpeed = particleRotationSpeed;
        this.particleRotationSpeedVariation = particleRotationSpeedVariation;
        this.particleSizeVariation = particleSizeVariation;
        this.particleTextureAlignToDirection = particleTextureAlignToDirection;
        this.particleTextureScatter = particleTextureScatter;
        this.particleTextureTextureLayer = particleTextureTextureLayer;
        this.particleTextureTextureTime = particleTextureTextureTime;
        this.particleTransferMode = null;
        this.particleVolumeShade = null;
        this.physicsAnimation = physicsAnimation;
        this.physicsDirectionAxisAxisX = physicsDirectionAxisAxisX;
        this.physicsDirectionAxisAxisY = physicsDirectionAxisAxisY;
        this.physicsDirectionAxisAxisZ = physicsDirectionAxisAxisZ;
        this.physicsExtra = physicsExtra;
        this.physicsExtraAngle = physicsExtraAngle;
        this.physicsFloorBounceSpread = physicsFloorBounceSpread;
        this.physicsFloorBounciness = physicsFloorBounciness;
        this.physicsFloorFloorAction = physicsFloorFloorAction;
        this.physicsFloorFloorPosition = physicsFloorFloorPosition;
        this.physicsFloorParticleVisibility = physicsFloorParticleVisibility;
        this.physicsFloorRandomBounciness = physicsFloorRandomBounciness;
        this.physicsFloorRenderAnimation = physicsFloorRenderAnimation;
        this.physicsGravity = physicsGravity;
        this.physicsGravityVectorGravityX = physicsGravityVectorGravityX;
        this.physicsGravityVectorGravityY = physicsGravityVectorGravityY;
        this.physicsGravityVectorGravityZ = physicsGravityVectorGravityZ;
        this.physicsInheritVelocity = physicsInheritVelocity;
        this.physicsResistance = physicsResistance;
        this.physicsVelocity = physicsVelocity;
        this.producerProducerX = producerProducerX;
        this.producerProducerY = producerProducerY;
        this.producerProducerZ = producerProducerZ;
        this.producerRadiusX = producerRadiusX;
        this.producerRadiusY = producerRadiusY;
        this.producerRadiusZ = producerRadiusZ;
    }

    /**
     * Creates options for `CreateParticleEmitter3DOptions` with positional values.
     */
    public CreateParticleEmitter3DOptions(Double birthRate, Double longevity, Double producerProducerX, Double producerProducerY, Double producerProducerZ, Double producerRadiusX, Double producerRadiusY, Double producerRadiusZ, Long physicsAnimation, Double physicsVelocity, Double physicsInheritVelocity, Double physicsGravity, Double physicsResistance, Double physicsExtra, Double physicsExtraAngle, Double physicsFloorFloorPosition, Long physicsFloorParticleVisibility, Boolean physicsFloorRenderAnimation, Long physicsFloorFloorAction, Double physicsFloorBounciness, Double physicsFloorRandomBounciness, Double physicsFloorBounceSpread, Double physicsDirectionAxisAxisX, Double physicsDirectionAxisAxisY, Double physicsDirectionAxisAxisZ, Double physicsGravityVectorGravityX, Double physicsGravityVectorGravityY, Double physicsGravityVectorGravityZ, Long particleParticleType, Integer particleTextureTextureLayer, Double particleTextureScatter, Long particleTextureTextureTime, Boolean particleTextureAlignToDirection, Double particleRotationSpeed, Double particleRotationInitial, Double particleRotationInitialVariation, Double particleRotationSpeedVariation, Long particleRotationAxis, Double particleBirthSize, Double particleDeathSize, Double particleSizeVariation, Double particleMaxOpacity, Long particleOpacityMap, Long particleColorMap, Color4 particleBirthColor, Color4 particleDeathColor, Color4 particleCustomColorMapColorAtBirth, Color4 particleCustomColorMapColorAt25) {
        this.birthRate = birthRate;
        this.extrasCompositeWithOriginal = null;
        this.extrasDepthCueDistance = null;
        this.extrasDepthCueFogColor = null;
        this.extrasDepthCueType = null;
        this.extrasEffectCameraDistance = null;
        this.extrasEffectCameraFov = null;
        this.extrasEffectCameraRotationX = null;
        this.extrasEffectCameraRotationY = null;
        this.extrasEffectCameraRotationZ = null;
        this.extrasHoldParticleRelease = null;
        this.extrasLightDirectionLightX = null;
        this.extrasLightDirectionLightY = null;
        this.extrasLightDirectionLightZ = null;
        this.extrasRandomSeed = null;
        this.longevity = longevity;
        this.particleBirthColor = particleBirthColor;
        this.particleBirthSize = particleBirthSize;
        this.particleColorMap = particleColorMap;
        this.particleCustomColorMapColorAt25 = particleCustomColorMapColorAt25;
        this.particleCustomColorMapColorAt50 = null;
        this.particleCustomColorMapColorAt75 = null;
        this.particleCustomColorMapColorAtBirth = particleCustomColorMapColorAtBirth;
        this.particleCustomColorMapColorAtDeath = null;
        this.particleDeathColor = particleDeathColor;
        this.particleDeathSize = particleDeathSize;
        this.particleMaxOpacity = particleMaxOpacity;
        this.particleOpacityMap = particleOpacityMap;
        this.particleParticleType = particleParticleType;
        this.particleRotationAxis = particleRotationAxis;
        this.particleRotationInitial = particleRotationInitial;
        this.particleRotationInitialVariation = particleRotationInitialVariation;
        this.particleRotationSpeed = particleRotationSpeed;
        this.particleRotationSpeedVariation = particleRotationSpeedVariation;
        this.particleSizeVariation = particleSizeVariation;
        this.particleTextureAlignToDirection = particleTextureAlignToDirection;
        this.particleTextureScatter = particleTextureScatter;
        this.particleTextureTextureLayer = particleTextureTextureLayer;
        this.particleTextureTextureTime = particleTextureTextureTime;
        this.particleTransferMode = null;
        this.particleVolumeShade = null;
        this.physicsAnimation = physicsAnimation;
        this.physicsDirectionAxisAxisX = physicsDirectionAxisAxisX;
        this.physicsDirectionAxisAxisY = physicsDirectionAxisAxisY;
        this.physicsDirectionAxisAxisZ = physicsDirectionAxisAxisZ;
        this.physicsExtra = physicsExtra;
        this.physicsExtraAngle = physicsExtraAngle;
        this.physicsFloorBounceSpread = physicsFloorBounceSpread;
        this.physicsFloorBounciness = physicsFloorBounciness;
        this.physicsFloorFloorAction = physicsFloorFloorAction;
        this.physicsFloorFloorPosition = physicsFloorFloorPosition;
        this.physicsFloorParticleVisibility = physicsFloorParticleVisibility;
        this.physicsFloorRandomBounciness = physicsFloorRandomBounciness;
        this.physicsFloorRenderAnimation = physicsFloorRenderAnimation;
        this.physicsGravity = physicsGravity;
        this.physicsGravityVectorGravityX = physicsGravityVectorGravityX;
        this.physicsGravityVectorGravityY = physicsGravityVectorGravityY;
        this.physicsGravityVectorGravityZ = physicsGravityVectorGravityZ;
        this.physicsInheritVelocity = physicsInheritVelocity;
        this.physicsResistance = physicsResistance;
        this.physicsVelocity = physicsVelocity;
        this.producerProducerX = producerProducerX;
        this.producerProducerY = producerProducerY;
        this.producerProducerZ = producerProducerZ;
        this.producerRadiusX = producerRadiusX;
        this.producerRadiusY = producerRadiusY;
        this.producerRadiusZ = producerRadiusZ;
    }

    /**
     * Creates options for `CreateParticleEmitter3DOptions` with positional values.
     */
    public CreateParticleEmitter3DOptions(Double birthRate, Double longevity, Double producerProducerX, Double producerProducerY, Double producerProducerZ, Double producerRadiusX, Double producerRadiusY, Double producerRadiusZ, Long physicsAnimation, Double physicsVelocity, Double physicsInheritVelocity, Double physicsGravity, Double physicsResistance, Double physicsExtra, Double physicsExtraAngle, Double physicsFloorFloorPosition, Long physicsFloorParticleVisibility, Boolean physicsFloorRenderAnimation, Long physicsFloorFloorAction, Double physicsFloorBounciness, Double physicsFloorRandomBounciness, Double physicsFloorBounceSpread, Double physicsDirectionAxisAxisX, Double physicsDirectionAxisAxisY, Double physicsDirectionAxisAxisZ, Double physicsGravityVectorGravityX, Double physicsGravityVectorGravityY, Double physicsGravityVectorGravityZ, Long particleParticleType, Integer particleTextureTextureLayer, Double particleTextureScatter, Long particleTextureTextureTime, Boolean particleTextureAlignToDirection, Double particleRotationSpeed, Double particleRotationInitial, Double particleRotationInitialVariation, Double particleRotationSpeedVariation, Long particleRotationAxis, Double particleBirthSize, Double particleDeathSize, Double particleSizeVariation, Double particleMaxOpacity, Long particleOpacityMap, Long particleColorMap, Color4 particleBirthColor, Color4 particleDeathColor, Color4 particleCustomColorMapColorAtBirth, Color4 particleCustomColorMapColorAt25, Color4 particleCustomColorMapColorAt50) {
        this.birthRate = birthRate;
        this.extrasCompositeWithOriginal = null;
        this.extrasDepthCueDistance = null;
        this.extrasDepthCueFogColor = null;
        this.extrasDepthCueType = null;
        this.extrasEffectCameraDistance = null;
        this.extrasEffectCameraFov = null;
        this.extrasEffectCameraRotationX = null;
        this.extrasEffectCameraRotationY = null;
        this.extrasEffectCameraRotationZ = null;
        this.extrasHoldParticleRelease = null;
        this.extrasLightDirectionLightX = null;
        this.extrasLightDirectionLightY = null;
        this.extrasLightDirectionLightZ = null;
        this.extrasRandomSeed = null;
        this.longevity = longevity;
        this.particleBirthColor = particleBirthColor;
        this.particleBirthSize = particleBirthSize;
        this.particleColorMap = particleColorMap;
        this.particleCustomColorMapColorAt25 = particleCustomColorMapColorAt25;
        this.particleCustomColorMapColorAt50 = particleCustomColorMapColorAt50;
        this.particleCustomColorMapColorAt75 = null;
        this.particleCustomColorMapColorAtBirth = particleCustomColorMapColorAtBirth;
        this.particleCustomColorMapColorAtDeath = null;
        this.particleDeathColor = particleDeathColor;
        this.particleDeathSize = particleDeathSize;
        this.particleMaxOpacity = particleMaxOpacity;
        this.particleOpacityMap = particleOpacityMap;
        this.particleParticleType = particleParticleType;
        this.particleRotationAxis = particleRotationAxis;
        this.particleRotationInitial = particleRotationInitial;
        this.particleRotationInitialVariation = particleRotationInitialVariation;
        this.particleRotationSpeed = particleRotationSpeed;
        this.particleRotationSpeedVariation = particleRotationSpeedVariation;
        this.particleSizeVariation = particleSizeVariation;
        this.particleTextureAlignToDirection = particleTextureAlignToDirection;
        this.particleTextureScatter = particleTextureScatter;
        this.particleTextureTextureLayer = particleTextureTextureLayer;
        this.particleTextureTextureTime = particleTextureTextureTime;
        this.particleTransferMode = null;
        this.particleVolumeShade = null;
        this.physicsAnimation = physicsAnimation;
        this.physicsDirectionAxisAxisX = physicsDirectionAxisAxisX;
        this.physicsDirectionAxisAxisY = physicsDirectionAxisAxisY;
        this.physicsDirectionAxisAxisZ = physicsDirectionAxisAxisZ;
        this.physicsExtra = physicsExtra;
        this.physicsExtraAngle = physicsExtraAngle;
        this.physicsFloorBounceSpread = physicsFloorBounceSpread;
        this.physicsFloorBounciness = physicsFloorBounciness;
        this.physicsFloorFloorAction = physicsFloorFloorAction;
        this.physicsFloorFloorPosition = physicsFloorFloorPosition;
        this.physicsFloorParticleVisibility = physicsFloorParticleVisibility;
        this.physicsFloorRandomBounciness = physicsFloorRandomBounciness;
        this.physicsFloorRenderAnimation = physicsFloorRenderAnimation;
        this.physicsGravity = physicsGravity;
        this.physicsGravityVectorGravityX = physicsGravityVectorGravityX;
        this.physicsGravityVectorGravityY = physicsGravityVectorGravityY;
        this.physicsGravityVectorGravityZ = physicsGravityVectorGravityZ;
        this.physicsInheritVelocity = physicsInheritVelocity;
        this.physicsResistance = physicsResistance;
        this.physicsVelocity = physicsVelocity;
        this.producerProducerX = producerProducerX;
        this.producerProducerY = producerProducerY;
        this.producerProducerZ = producerProducerZ;
        this.producerRadiusX = producerRadiusX;
        this.producerRadiusY = producerRadiusY;
        this.producerRadiusZ = producerRadiusZ;
    }

    /**
     * Creates options for `CreateParticleEmitter3DOptions` with positional values.
     */
    public CreateParticleEmitter3DOptions(Double birthRate, Double longevity, Double producerProducerX, Double producerProducerY, Double producerProducerZ, Double producerRadiusX, Double producerRadiusY, Double producerRadiusZ, Long physicsAnimation, Double physicsVelocity, Double physicsInheritVelocity, Double physicsGravity, Double physicsResistance, Double physicsExtra, Double physicsExtraAngle, Double physicsFloorFloorPosition, Long physicsFloorParticleVisibility, Boolean physicsFloorRenderAnimation, Long physicsFloorFloorAction, Double physicsFloorBounciness, Double physicsFloorRandomBounciness, Double physicsFloorBounceSpread, Double physicsDirectionAxisAxisX, Double physicsDirectionAxisAxisY, Double physicsDirectionAxisAxisZ, Double physicsGravityVectorGravityX, Double physicsGravityVectorGravityY, Double physicsGravityVectorGravityZ, Long particleParticleType, Integer particleTextureTextureLayer, Double particleTextureScatter, Long particleTextureTextureTime, Boolean particleTextureAlignToDirection, Double particleRotationSpeed, Double particleRotationInitial, Double particleRotationInitialVariation, Double particleRotationSpeedVariation, Long particleRotationAxis, Double particleBirthSize, Double particleDeathSize, Double particleSizeVariation, Double particleMaxOpacity, Long particleOpacityMap, Long particleColorMap, Color4 particleBirthColor, Color4 particleDeathColor, Color4 particleCustomColorMapColorAtBirth, Color4 particleCustomColorMapColorAt25, Color4 particleCustomColorMapColorAt50, Color4 particleCustomColorMapColorAt75) {
        this.birthRate = birthRate;
        this.extrasCompositeWithOriginal = null;
        this.extrasDepthCueDistance = null;
        this.extrasDepthCueFogColor = null;
        this.extrasDepthCueType = null;
        this.extrasEffectCameraDistance = null;
        this.extrasEffectCameraFov = null;
        this.extrasEffectCameraRotationX = null;
        this.extrasEffectCameraRotationY = null;
        this.extrasEffectCameraRotationZ = null;
        this.extrasHoldParticleRelease = null;
        this.extrasLightDirectionLightX = null;
        this.extrasLightDirectionLightY = null;
        this.extrasLightDirectionLightZ = null;
        this.extrasRandomSeed = null;
        this.longevity = longevity;
        this.particleBirthColor = particleBirthColor;
        this.particleBirthSize = particleBirthSize;
        this.particleColorMap = particleColorMap;
        this.particleCustomColorMapColorAt25 = particleCustomColorMapColorAt25;
        this.particleCustomColorMapColorAt50 = particleCustomColorMapColorAt50;
        this.particleCustomColorMapColorAt75 = particleCustomColorMapColorAt75;
        this.particleCustomColorMapColorAtBirth = particleCustomColorMapColorAtBirth;
        this.particleCustomColorMapColorAtDeath = null;
        this.particleDeathColor = particleDeathColor;
        this.particleDeathSize = particleDeathSize;
        this.particleMaxOpacity = particleMaxOpacity;
        this.particleOpacityMap = particleOpacityMap;
        this.particleParticleType = particleParticleType;
        this.particleRotationAxis = particleRotationAxis;
        this.particleRotationInitial = particleRotationInitial;
        this.particleRotationInitialVariation = particleRotationInitialVariation;
        this.particleRotationSpeed = particleRotationSpeed;
        this.particleRotationSpeedVariation = particleRotationSpeedVariation;
        this.particleSizeVariation = particleSizeVariation;
        this.particleTextureAlignToDirection = particleTextureAlignToDirection;
        this.particleTextureScatter = particleTextureScatter;
        this.particleTextureTextureLayer = particleTextureTextureLayer;
        this.particleTextureTextureTime = particleTextureTextureTime;
        this.particleTransferMode = null;
        this.particleVolumeShade = null;
        this.physicsAnimation = physicsAnimation;
        this.physicsDirectionAxisAxisX = physicsDirectionAxisAxisX;
        this.physicsDirectionAxisAxisY = physicsDirectionAxisAxisY;
        this.physicsDirectionAxisAxisZ = physicsDirectionAxisAxisZ;
        this.physicsExtra = physicsExtra;
        this.physicsExtraAngle = physicsExtraAngle;
        this.physicsFloorBounceSpread = physicsFloorBounceSpread;
        this.physicsFloorBounciness = physicsFloorBounciness;
        this.physicsFloorFloorAction = physicsFloorFloorAction;
        this.physicsFloorFloorPosition = physicsFloorFloorPosition;
        this.physicsFloorParticleVisibility = physicsFloorParticleVisibility;
        this.physicsFloorRandomBounciness = physicsFloorRandomBounciness;
        this.physicsFloorRenderAnimation = physicsFloorRenderAnimation;
        this.physicsGravity = physicsGravity;
        this.physicsGravityVectorGravityX = physicsGravityVectorGravityX;
        this.physicsGravityVectorGravityY = physicsGravityVectorGravityY;
        this.physicsGravityVectorGravityZ = physicsGravityVectorGravityZ;
        this.physicsInheritVelocity = physicsInheritVelocity;
        this.physicsResistance = physicsResistance;
        this.physicsVelocity = physicsVelocity;
        this.producerProducerX = producerProducerX;
        this.producerProducerY = producerProducerY;
        this.producerProducerZ = producerProducerZ;
        this.producerRadiusX = producerRadiusX;
        this.producerRadiusY = producerRadiusY;
        this.producerRadiusZ = producerRadiusZ;
    }

    /**
     * Creates options for `CreateParticleEmitter3DOptions` with positional values.
     */
    public CreateParticleEmitter3DOptions(Double birthRate, Double longevity, Double producerProducerX, Double producerProducerY, Double producerProducerZ, Double producerRadiusX, Double producerRadiusY, Double producerRadiusZ, Long physicsAnimation, Double physicsVelocity, Double physicsInheritVelocity, Double physicsGravity, Double physicsResistance, Double physicsExtra, Double physicsExtraAngle, Double physicsFloorFloorPosition, Long physicsFloorParticleVisibility, Boolean physicsFloorRenderAnimation, Long physicsFloorFloorAction, Double physicsFloorBounciness, Double physicsFloorRandomBounciness, Double physicsFloorBounceSpread, Double physicsDirectionAxisAxisX, Double physicsDirectionAxisAxisY, Double physicsDirectionAxisAxisZ, Double physicsGravityVectorGravityX, Double physicsGravityVectorGravityY, Double physicsGravityVectorGravityZ, Long particleParticleType, Integer particleTextureTextureLayer, Double particleTextureScatter, Long particleTextureTextureTime, Boolean particleTextureAlignToDirection, Double particleRotationSpeed, Double particleRotationInitial, Double particleRotationInitialVariation, Double particleRotationSpeedVariation, Long particleRotationAxis, Double particleBirthSize, Double particleDeathSize, Double particleSizeVariation, Double particleMaxOpacity, Long particleOpacityMap, Long particleColorMap, Color4 particleBirthColor, Color4 particleDeathColor, Color4 particleCustomColorMapColorAtBirth, Color4 particleCustomColorMapColorAt25, Color4 particleCustomColorMapColorAt50, Color4 particleCustomColorMapColorAt75, Color4 particleCustomColorMapColorAtDeath) {
        this.birthRate = birthRate;
        this.extrasCompositeWithOriginal = null;
        this.extrasDepthCueDistance = null;
        this.extrasDepthCueFogColor = null;
        this.extrasDepthCueType = null;
        this.extrasEffectCameraDistance = null;
        this.extrasEffectCameraFov = null;
        this.extrasEffectCameraRotationX = null;
        this.extrasEffectCameraRotationY = null;
        this.extrasEffectCameraRotationZ = null;
        this.extrasHoldParticleRelease = null;
        this.extrasLightDirectionLightX = null;
        this.extrasLightDirectionLightY = null;
        this.extrasLightDirectionLightZ = null;
        this.extrasRandomSeed = null;
        this.longevity = longevity;
        this.particleBirthColor = particleBirthColor;
        this.particleBirthSize = particleBirthSize;
        this.particleColorMap = particleColorMap;
        this.particleCustomColorMapColorAt25 = particleCustomColorMapColorAt25;
        this.particleCustomColorMapColorAt50 = particleCustomColorMapColorAt50;
        this.particleCustomColorMapColorAt75 = particleCustomColorMapColorAt75;
        this.particleCustomColorMapColorAtBirth = particleCustomColorMapColorAtBirth;
        this.particleCustomColorMapColorAtDeath = particleCustomColorMapColorAtDeath;
        this.particleDeathColor = particleDeathColor;
        this.particleDeathSize = particleDeathSize;
        this.particleMaxOpacity = particleMaxOpacity;
        this.particleOpacityMap = particleOpacityMap;
        this.particleParticleType = particleParticleType;
        this.particleRotationAxis = particleRotationAxis;
        this.particleRotationInitial = particleRotationInitial;
        this.particleRotationInitialVariation = particleRotationInitialVariation;
        this.particleRotationSpeed = particleRotationSpeed;
        this.particleRotationSpeedVariation = particleRotationSpeedVariation;
        this.particleSizeVariation = particleSizeVariation;
        this.particleTextureAlignToDirection = particleTextureAlignToDirection;
        this.particleTextureScatter = particleTextureScatter;
        this.particleTextureTextureLayer = particleTextureTextureLayer;
        this.particleTextureTextureTime = particleTextureTextureTime;
        this.particleTransferMode = null;
        this.particleVolumeShade = null;
        this.physicsAnimation = physicsAnimation;
        this.physicsDirectionAxisAxisX = physicsDirectionAxisAxisX;
        this.physicsDirectionAxisAxisY = physicsDirectionAxisAxisY;
        this.physicsDirectionAxisAxisZ = physicsDirectionAxisAxisZ;
        this.physicsExtra = physicsExtra;
        this.physicsExtraAngle = physicsExtraAngle;
        this.physicsFloorBounceSpread = physicsFloorBounceSpread;
        this.physicsFloorBounciness = physicsFloorBounciness;
        this.physicsFloorFloorAction = physicsFloorFloorAction;
        this.physicsFloorFloorPosition = physicsFloorFloorPosition;
        this.physicsFloorParticleVisibility = physicsFloorParticleVisibility;
        this.physicsFloorRandomBounciness = physicsFloorRandomBounciness;
        this.physicsFloorRenderAnimation = physicsFloorRenderAnimation;
        this.physicsGravity = physicsGravity;
        this.physicsGravityVectorGravityX = physicsGravityVectorGravityX;
        this.physicsGravityVectorGravityY = physicsGravityVectorGravityY;
        this.physicsGravityVectorGravityZ = physicsGravityVectorGravityZ;
        this.physicsInheritVelocity = physicsInheritVelocity;
        this.physicsResistance = physicsResistance;
        this.physicsVelocity = physicsVelocity;
        this.producerProducerX = producerProducerX;
        this.producerProducerY = producerProducerY;
        this.producerProducerZ = producerProducerZ;
        this.producerRadiusX = producerRadiusX;
        this.producerRadiusY = producerRadiusY;
        this.producerRadiusZ = producerRadiusZ;
    }

    /**
     * Creates options for `CreateParticleEmitter3DOptions` with positional values.
     */
    public CreateParticleEmitter3DOptions(Double birthRate, Double longevity, Double producerProducerX, Double producerProducerY, Double producerProducerZ, Double producerRadiusX, Double producerRadiusY, Double producerRadiusZ, Long physicsAnimation, Double physicsVelocity, Double physicsInheritVelocity, Double physicsGravity, Double physicsResistance, Double physicsExtra, Double physicsExtraAngle, Double physicsFloorFloorPosition, Long physicsFloorParticleVisibility, Boolean physicsFloorRenderAnimation, Long physicsFloorFloorAction, Double physicsFloorBounciness, Double physicsFloorRandomBounciness, Double physicsFloorBounceSpread, Double physicsDirectionAxisAxisX, Double physicsDirectionAxisAxisY, Double physicsDirectionAxisAxisZ, Double physicsGravityVectorGravityX, Double physicsGravityVectorGravityY, Double physicsGravityVectorGravityZ, Long particleParticleType, Integer particleTextureTextureLayer, Double particleTextureScatter, Long particleTextureTextureTime, Boolean particleTextureAlignToDirection, Double particleRotationSpeed, Double particleRotationInitial, Double particleRotationInitialVariation, Double particleRotationSpeedVariation, Long particleRotationAxis, Double particleBirthSize, Double particleDeathSize, Double particleSizeVariation, Double particleMaxOpacity, Long particleOpacityMap, Long particleColorMap, Color4 particleBirthColor, Color4 particleDeathColor, Color4 particleCustomColorMapColorAtBirth, Color4 particleCustomColorMapColorAt25, Color4 particleCustomColorMapColorAt50, Color4 particleCustomColorMapColorAt75, Color4 particleCustomColorMapColorAtDeath, Double particleVolumeShade) {
        this.birthRate = birthRate;
        this.extrasCompositeWithOriginal = null;
        this.extrasDepthCueDistance = null;
        this.extrasDepthCueFogColor = null;
        this.extrasDepthCueType = null;
        this.extrasEffectCameraDistance = null;
        this.extrasEffectCameraFov = null;
        this.extrasEffectCameraRotationX = null;
        this.extrasEffectCameraRotationY = null;
        this.extrasEffectCameraRotationZ = null;
        this.extrasHoldParticleRelease = null;
        this.extrasLightDirectionLightX = null;
        this.extrasLightDirectionLightY = null;
        this.extrasLightDirectionLightZ = null;
        this.extrasRandomSeed = null;
        this.longevity = longevity;
        this.particleBirthColor = particleBirthColor;
        this.particleBirthSize = particleBirthSize;
        this.particleColorMap = particleColorMap;
        this.particleCustomColorMapColorAt25 = particleCustomColorMapColorAt25;
        this.particleCustomColorMapColorAt50 = particleCustomColorMapColorAt50;
        this.particleCustomColorMapColorAt75 = particleCustomColorMapColorAt75;
        this.particleCustomColorMapColorAtBirth = particleCustomColorMapColorAtBirth;
        this.particleCustomColorMapColorAtDeath = particleCustomColorMapColorAtDeath;
        this.particleDeathColor = particleDeathColor;
        this.particleDeathSize = particleDeathSize;
        this.particleMaxOpacity = particleMaxOpacity;
        this.particleOpacityMap = particleOpacityMap;
        this.particleParticleType = particleParticleType;
        this.particleRotationAxis = particleRotationAxis;
        this.particleRotationInitial = particleRotationInitial;
        this.particleRotationInitialVariation = particleRotationInitialVariation;
        this.particleRotationSpeed = particleRotationSpeed;
        this.particleRotationSpeedVariation = particleRotationSpeedVariation;
        this.particleSizeVariation = particleSizeVariation;
        this.particleTextureAlignToDirection = particleTextureAlignToDirection;
        this.particleTextureScatter = particleTextureScatter;
        this.particleTextureTextureLayer = particleTextureTextureLayer;
        this.particleTextureTextureTime = particleTextureTextureTime;
        this.particleTransferMode = null;
        this.particleVolumeShade = particleVolumeShade;
        this.physicsAnimation = physicsAnimation;
        this.physicsDirectionAxisAxisX = physicsDirectionAxisAxisX;
        this.physicsDirectionAxisAxisY = physicsDirectionAxisAxisY;
        this.physicsDirectionAxisAxisZ = physicsDirectionAxisAxisZ;
        this.physicsExtra = physicsExtra;
        this.physicsExtraAngle = physicsExtraAngle;
        this.physicsFloorBounceSpread = physicsFloorBounceSpread;
        this.physicsFloorBounciness = physicsFloorBounciness;
        this.physicsFloorFloorAction = physicsFloorFloorAction;
        this.physicsFloorFloorPosition = physicsFloorFloorPosition;
        this.physicsFloorParticleVisibility = physicsFloorParticleVisibility;
        this.physicsFloorRandomBounciness = physicsFloorRandomBounciness;
        this.physicsFloorRenderAnimation = physicsFloorRenderAnimation;
        this.physicsGravity = physicsGravity;
        this.physicsGravityVectorGravityX = physicsGravityVectorGravityX;
        this.physicsGravityVectorGravityY = physicsGravityVectorGravityY;
        this.physicsGravityVectorGravityZ = physicsGravityVectorGravityZ;
        this.physicsInheritVelocity = physicsInheritVelocity;
        this.physicsResistance = physicsResistance;
        this.physicsVelocity = physicsVelocity;
        this.producerProducerX = producerProducerX;
        this.producerProducerY = producerProducerY;
        this.producerProducerZ = producerProducerZ;
        this.producerRadiusX = producerRadiusX;
        this.producerRadiusY = producerRadiusY;
        this.producerRadiusZ = producerRadiusZ;
    }

    /**
     * Creates options for `CreateParticleEmitter3DOptions` with positional values.
     */
    public CreateParticleEmitter3DOptions(Double birthRate, Double longevity, Double producerProducerX, Double producerProducerY, Double producerProducerZ, Double producerRadiusX, Double producerRadiusY, Double producerRadiusZ, Long physicsAnimation, Double physicsVelocity, Double physicsInheritVelocity, Double physicsGravity, Double physicsResistance, Double physicsExtra, Double physicsExtraAngle, Double physicsFloorFloorPosition, Long physicsFloorParticleVisibility, Boolean physicsFloorRenderAnimation, Long physicsFloorFloorAction, Double physicsFloorBounciness, Double physicsFloorRandomBounciness, Double physicsFloorBounceSpread, Double physicsDirectionAxisAxisX, Double physicsDirectionAxisAxisY, Double physicsDirectionAxisAxisZ, Double physicsGravityVectorGravityX, Double physicsGravityVectorGravityY, Double physicsGravityVectorGravityZ, Long particleParticleType, Integer particleTextureTextureLayer, Double particleTextureScatter, Long particleTextureTextureTime, Boolean particleTextureAlignToDirection, Double particleRotationSpeed, Double particleRotationInitial, Double particleRotationInitialVariation, Double particleRotationSpeedVariation, Long particleRotationAxis, Double particleBirthSize, Double particleDeathSize, Double particleSizeVariation, Double particleMaxOpacity, Long particleOpacityMap, Long particleColorMap, Color4 particleBirthColor, Color4 particleDeathColor, Color4 particleCustomColorMapColorAtBirth, Color4 particleCustomColorMapColorAt25, Color4 particleCustomColorMapColorAt50, Color4 particleCustomColorMapColorAt75, Color4 particleCustomColorMapColorAtDeath, Double particleVolumeShade, Long particleTransferMode) {
        this.birthRate = birthRate;
        this.extrasCompositeWithOriginal = null;
        this.extrasDepthCueDistance = null;
        this.extrasDepthCueFogColor = null;
        this.extrasDepthCueType = null;
        this.extrasEffectCameraDistance = null;
        this.extrasEffectCameraFov = null;
        this.extrasEffectCameraRotationX = null;
        this.extrasEffectCameraRotationY = null;
        this.extrasEffectCameraRotationZ = null;
        this.extrasHoldParticleRelease = null;
        this.extrasLightDirectionLightX = null;
        this.extrasLightDirectionLightY = null;
        this.extrasLightDirectionLightZ = null;
        this.extrasRandomSeed = null;
        this.longevity = longevity;
        this.particleBirthColor = particleBirthColor;
        this.particleBirthSize = particleBirthSize;
        this.particleColorMap = particleColorMap;
        this.particleCustomColorMapColorAt25 = particleCustomColorMapColorAt25;
        this.particleCustomColorMapColorAt50 = particleCustomColorMapColorAt50;
        this.particleCustomColorMapColorAt75 = particleCustomColorMapColorAt75;
        this.particleCustomColorMapColorAtBirth = particleCustomColorMapColorAtBirth;
        this.particleCustomColorMapColorAtDeath = particleCustomColorMapColorAtDeath;
        this.particleDeathColor = particleDeathColor;
        this.particleDeathSize = particleDeathSize;
        this.particleMaxOpacity = particleMaxOpacity;
        this.particleOpacityMap = particleOpacityMap;
        this.particleParticleType = particleParticleType;
        this.particleRotationAxis = particleRotationAxis;
        this.particleRotationInitial = particleRotationInitial;
        this.particleRotationInitialVariation = particleRotationInitialVariation;
        this.particleRotationSpeed = particleRotationSpeed;
        this.particleRotationSpeedVariation = particleRotationSpeedVariation;
        this.particleSizeVariation = particleSizeVariation;
        this.particleTextureAlignToDirection = particleTextureAlignToDirection;
        this.particleTextureScatter = particleTextureScatter;
        this.particleTextureTextureLayer = particleTextureTextureLayer;
        this.particleTextureTextureTime = particleTextureTextureTime;
        this.particleTransferMode = particleTransferMode;
        this.particleVolumeShade = particleVolumeShade;
        this.physicsAnimation = physicsAnimation;
        this.physicsDirectionAxisAxisX = physicsDirectionAxisAxisX;
        this.physicsDirectionAxisAxisY = physicsDirectionAxisAxisY;
        this.physicsDirectionAxisAxisZ = physicsDirectionAxisAxisZ;
        this.physicsExtra = physicsExtra;
        this.physicsExtraAngle = physicsExtraAngle;
        this.physicsFloorBounceSpread = physicsFloorBounceSpread;
        this.physicsFloorBounciness = physicsFloorBounciness;
        this.physicsFloorFloorAction = physicsFloorFloorAction;
        this.physicsFloorFloorPosition = physicsFloorFloorPosition;
        this.physicsFloorParticleVisibility = physicsFloorParticleVisibility;
        this.physicsFloorRandomBounciness = physicsFloorRandomBounciness;
        this.physicsFloorRenderAnimation = physicsFloorRenderAnimation;
        this.physicsGravity = physicsGravity;
        this.physicsGravityVectorGravityX = physicsGravityVectorGravityX;
        this.physicsGravityVectorGravityY = physicsGravityVectorGravityY;
        this.physicsGravityVectorGravityZ = physicsGravityVectorGravityZ;
        this.physicsInheritVelocity = physicsInheritVelocity;
        this.physicsResistance = physicsResistance;
        this.physicsVelocity = physicsVelocity;
        this.producerProducerX = producerProducerX;
        this.producerProducerY = producerProducerY;
        this.producerProducerZ = producerProducerZ;
        this.producerRadiusX = producerRadiusX;
        this.producerRadiusY = producerRadiusY;
        this.producerRadiusZ = producerRadiusZ;
    }

    /**
     * Creates options for `CreateParticleEmitter3DOptions` with positional values.
     */
    public CreateParticleEmitter3DOptions(Double birthRate, Double longevity, Double producerProducerX, Double producerProducerY, Double producerProducerZ, Double producerRadiusX, Double producerRadiusY, Double producerRadiusZ, Long physicsAnimation, Double physicsVelocity, Double physicsInheritVelocity, Double physicsGravity, Double physicsResistance, Double physicsExtra, Double physicsExtraAngle, Double physicsFloorFloorPosition, Long physicsFloorParticleVisibility, Boolean physicsFloorRenderAnimation, Long physicsFloorFloorAction, Double physicsFloorBounciness, Double physicsFloorRandomBounciness, Double physicsFloorBounceSpread, Double physicsDirectionAxisAxisX, Double physicsDirectionAxisAxisY, Double physicsDirectionAxisAxisZ, Double physicsGravityVectorGravityX, Double physicsGravityVectorGravityY, Double physicsGravityVectorGravityZ, Long particleParticleType, Integer particleTextureTextureLayer, Double particleTextureScatter, Long particleTextureTextureTime, Boolean particleTextureAlignToDirection, Double particleRotationSpeed, Double particleRotationInitial, Double particleRotationInitialVariation, Double particleRotationSpeedVariation, Long particleRotationAxis, Double particleBirthSize, Double particleDeathSize, Double particleSizeVariation, Double particleMaxOpacity, Long particleOpacityMap, Long particleColorMap, Color4 particleBirthColor, Color4 particleDeathColor, Color4 particleCustomColorMapColorAtBirth, Color4 particleCustomColorMapColorAt25, Color4 particleCustomColorMapColorAt50, Color4 particleCustomColorMapColorAt75, Color4 particleCustomColorMapColorAtDeath, Double particleVolumeShade, Long particleTransferMode, Double extrasEffectCameraDistance) {
        this.birthRate = birthRate;
        this.extrasCompositeWithOriginal = null;
        this.extrasDepthCueDistance = null;
        this.extrasDepthCueFogColor = null;
        this.extrasDepthCueType = null;
        this.extrasEffectCameraDistance = extrasEffectCameraDistance;
        this.extrasEffectCameraFov = null;
        this.extrasEffectCameraRotationX = null;
        this.extrasEffectCameraRotationY = null;
        this.extrasEffectCameraRotationZ = null;
        this.extrasHoldParticleRelease = null;
        this.extrasLightDirectionLightX = null;
        this.extrasLightDirectionLightY = null;
        this.extrasLightDirectionLightZ = null;
        this.extrasRandomSeed = null;
        this.longevity = longevity;
        this.particleBirthColor = particleBirthColor;
        this.particleBirthSize = particleBirthSize;
        this.particleColorMap = particleColorMap;
        this.particleCustomColorMapColorAt25 = particleCustomColorMapColorAt25;
        this.particleCustomColorMapColorAt50 = particleCustomColorMapColorAt50;
        this.particleCustomColorMapColorAt75 = particleCustomColorMapColorAt75;
        this.particleCustomColorMapColorAtBirth = particleCustomColorMapColorAtBirth;
        this.particleCustomColorMapColorAtDeath = particleCustomColorMapColorAtDeath;
        this.particleDeathColor = particleDeathColor;
        this.particleDeathSize = particleDeathSize;
        this.particleMaxOpacity = particleMaxOpacity;
        this.particleOpacityMap = particleOpacityMap;
        this.particleParticleType = particleParticleType;
        this.particleRotationAxis = particleRotationAxis;
        this.particleRotationInitial = particleRotationInitial;
        this.particleRotationInitialVariation = particleRotationInitialVariation;
        this.particleRotationSpeed = particleRotationSpeed;
        this.particleRotationSpeedVariation = particleRotationSpeedVariation;
        this.particleSizeVariation = particleSizeVariation;
        this.particleTextureAlignToDirection = particleTextureAlignToDirection;
        this.particleTextureScatter = particleTextureScatter;
        this.particleTextureTextureLayer = particleTextureTextureLayer;
        this.particleTextureTextureTime = particleTextureTextureTime;
        this.particleTransferMode = particleTransferMode;
        this.particleVolumeShade = particleVolumeShade;
        this.physicsAnimation = physicsAnimation;
        this.physicsDirectionAxisAxisX = physicsDirectionAxisAxisX;
        this.physicsDirectionAxisAxisY = physicsDirectionAxisAxisY;
        this.physicsDirectionAxisAxisZ = physicsDirectionAxisAxisZ;
        this.physicsExtra = physicsExtra;
        this.physicsExtraAngle = physicsExtraAngle;
        this.physicsFloorBounceSpread = physicsFloorBounceSpread;
        this.physicsFloorBounciness = physicsFloorBounciness;
        this.physicsFloorFloorAction = physicsFloorFloorAction;
        this.physicsFloorFloorPosition = physicsFloorFloorPosition;
        this.physicsFloorParticleVisibility = physicsFloorParticleVisibility;
        this.physicsFloorRandomBounciness = physicsFloorRandomBounciness;
        this.physicsFloorRenderAnimation = physicsFloorRenderAnimation;
        this.physicsGravity = physicsGravity;
        this.physicsGravityVectorGravityX = physicsGravityVectorGravityX;
        this.physicsGravityVectorGravityY = physicsGravityVectorGravityY;
        this.physicsGravityVectorGravityZ = physicsGravityVectorGravityZ;
        this.physicsInheritVelocity = physicsInheritVelocity;
        this.physicsResistance = physicsResistance;
        this.physicsVelocity = physicsVelocity;
        this.producerProducerX = producerProducerX;
        this.producerProducerY = producerProducerY;
        this.producerProducerZ = producerProducerZ;
        this.producerRadiusX = producerRadiusX;
        this.producerRadiusY = producerRadiusY;
        this.producerRadiusZ = producerRadiusZ;
    }

    /**
     * Creates options for `CreateParticleEmitter3DOptions` with positional values.
     */
    public CreateParticleEmitter3DOptions(Double birthRate, Double longevity, Double producerProducerX, Double producerProducerY, Double producerProducerZ, Double producerRadiusX, Double producerRadiusY, Double producerRadiusZ, Long physicsAnimation, Double physicsVelocity, Double physicsInheritVelocity, Double physicsGravity, Double physicsResistance, Double physicsExtra, Double physicsExtraAngle, Double physicsFloorFloorPosition, Long physicsFloorParticleVisibility, Boolean physicsFloorRenderAnimation, Long physicsFloorFloorAction, Double physicsFloorBounciness, Double physicsFloorRandomBounciness, Double physicsFloorBounceSpread, Double physicsDirectionAxisAxisX, Double physicsDirectionAxisAxisY, Double physicsDirectionAxisAxisZ, Double physicsGravityVectorGravityX, Double physicsGravityVectorGravityY, Double physicsGravityVectorGravityZ, Long particleParticleType, Integer particleTextureTextureLayer, Double particleTextureScatter, Long particleTextureTextureTime, Boolean particleTextureAlignToDirection, Double particleRotationSpeed, Double particleRotationInitial, Double particleRotationInitialVariation, Double particleRotationSpeedVariation, Long particleRotationAxis, Double particleBirthSize, Double particleDeathSize, Double particleSizeVariation, Double particleMaxOpacity, Long particleOpacityMap, Long particleColorMap, Color4 particleBirthColor, Color4 particleDeathColor, Color4 particleCustomColorMapColorAtBirth, Color4 particleCustomColorMapColorAt25, Color4 particleCustomColorMapColorAt50, Color4 particleCustomColorMapColorAt75, Color4 particleCustomColorMapColorAtDeath, Double particleVolumeShade, Long particleTransferMode, Double extrasEffectCameraDistance, Double extrasEffectCameraRotationX) {
        this.birthRate = birthRate;
        this.extrasCompositeWithOriginal = null;
        this.extrasDepthCueDistance = null;
        this.extrasDepthCueFogColor = null;
        this.extrasDepthCueType = null;
        this.extrasEffectCameraDistance = extrasEffectCameraDistance;
        this.extrasEffectCameraFov = null;
        this.extrasEffectCameraRotationX = extrasEffectCameraRotationX;
        this.extrasEffectCameraRotationY = null;
        this.extrasEffectCameraRotationZ = null;
        this.extrasHoldParticleRelease = null;
        this.extrasLightDirectionLightX = null;
        this.extrasLightDirectionLightY = null;
        this.extrasLightDirectionLightZ = null;
        this.extrasRandomSeed = null;
        this.longevity = longevity;
        this.particleBirthColor = particleBirthColor;
        this.particleBirthSize = particleBirthSize;
        this.particleColorMap = particleColorMap;
        this.particleCustomColorMapColorAt25 = particleCustomColorMapColorAt25;
        this.particleCustomColorMapColorAt50 = particleCustomColorMapColorAt50;
        this.particleCustomColorMapColorAt75 = particleCustomColorMapColorAt75;
        this.particleCustomColorMapColorAtBirth = particleCustomColorMapColorAtBirth;
        this.particleCustomColorMapColorAtDeath = particleCustomColorMapColorAtDeath;
        this.particleDeathColor = particleDeathColor;
        this.particleDeathSize = particleDeathSize;
        this.particleMaxOpacity = particleMaxOpacity;
        this.particleOpacityMap = particleOpacityMap;
        this.particleParticleType = particleParticleType;
        this.particleRotationAxis = particleRotationAxis;
        this.particleRotationInitial = particleRotationInitial;
        this.particleRotationInitialVariation = particleRotationInitialVariation;
        this.particleRotationSpeed = particleRotationSpeed;
        this.particleRotationSpeedVariation = particleRotationSpeedVariation;
        this.particleSizeVariation = particleSizeVariation;
        this.particleTextureAlignToDirection = particleTextureAlignToDirection;
        this.particleTextureScatter = particleTextureScatter;
        this.particleTextureTextureLayer = particleTextureTextureLayer;
        this.particleTextureTextureTime = particleTextureTextureTime;
        this.particleTransferMode = particleTransferMode;
        this.particleVolumeShade = particleVolumeShade;
        this.physicsAnimation = physicsAnimation;
        this.physicsDirectionAxisAxisX = physicsDirectionAxisAxisX;
        this.physicsDirectionAxisAxisY = physicsDirectionAxisAxisY;
        this.physicsDirectionAxisAxisZ = physicsDirectionAxisAxisZ;
        this.physicsExtra = physicsExtra;
        this.physicsExtraAngle = physicsExtraAngle;
        this.physicsFloorBounceSpread = physicsFloorBounceSpread;
        this.physicsFloorBounciness = physicsFloorBounciness;
        this.physicsFloorFloorAction = physicsFloorFloorAction;
        this.physicsFloorFloorPosition = physicsFloorFloorPosition;
        this.physicsFloorParticleVisibility = physicsFloorParticleVisibility;
        this.physicsFloorRandomBounciness = physicsFloorRandomBounciness;
        this.physicsFloorRenderAnimation = physicsFloorRenderAnimation;
        this.physicsGravity = physicsGravity;
        this.physicsGravityVectorGravityX = physicsGravityVectorGravityX;
        this.physicsGravityVectorGravityY = physicsGravityVectorGravityY;
        this.physicsGravityVectorGravityZ = physicsGravityVectorGravityZ;
        this.physicsInheritVelocity = physicsInheritVelocity;
        this.physicsResistance = physicsResistance;
        this.physicsVelocity = physicsVelocity;
        this.producerProducerX = producerProducerX;
        this.producerProducerY = producerProducerY;
        this.producerProducerZ = producerProducerZ;
        this.producerRadiusX = producerRadiusX;
        this.producerRadiusY = producerRadiusY;
        this.producerRadiusZ = producerRadiusZ;
    }

    /**
     * Creates options for `CreateParticleEmitter3DOptions` with positional values.
     */
    public CreateParticleEmitter3DOptions(Double birthRate, Double longevity, Double producerProducerX, Double producerProducerY, Double producerProducerZ, Double producerRadiusX, Double producerRadiusY, Double producerRadiusZ, Long physicsAnimation, Double physicsVelocity, Double physicsInheritVelocity, Double physicsGravity, Double physicsResistance, Double physicsExtra, Double physicsExtraAngle, Double physicsFloorFloorPosition, Long physicsFloorParticleVisibility, Boolean physicsFloorRenderAnimation, Long physicsFloorFloorAction, Double physicsFloorBounciness, Double physicsFloorRandomBounciness, Double physicsFloorBounceSpread, Double physicsDirectionAxisAxisX, Double physicsDirectionAxisAxisY, Double physicsDirectionAxisAxisZ, Double physicsGravityVectorGravityX, Double physicsGravityVectorGravityY, Double physicsGravityVectorGravityZ, Long particleParticleType, Integer particleTextureTextureLayer, Double particleTextureScatter, Long particleTextureTextureTime, Boolean particleTextureAlignToDirection, Double particleRotationSpeed, Double particleRotationInitial, Double particleRotationInitialVariation, Double particleRotationSpeedVariation, Long particleRotationAxis, Double particleBirthSize, Double particleDeathSize, Double particleSizeVariation, Double particleMaxOpacity, Long particleOpacityMap, Long particleColorMap, Color4 particleBirthColor, Color4 particleDeathColor, Color4 particleCustomColorMapColorAtBirth, Color4 particleCustomColorMapColorAt25, Color4 particleCustomColorMapColorAt50, Color4 particleCustomColorMapColorAt75, Color4 particleCustomColorMapColorAtDeath, Double particleVolumeShade, Long particleTransferMode, Double extrasEffectCameraDistance, Double extrasEffectCameraRotationX, Double extrasEffectCameraRotationY) {
        this.birthRate = birthRate;
        this.extrasCompositeWithOriginal = null;
        this.extrasDepthCueDistance = null;
        this.extrasDepthCueFogColor = null;
        this.extrasDepthCueType = null;
        this.extrasEffectCameraDistance = extrasEffectCameraDistance;
        this.extrasEffectCameraFov = null;
        this.extrasEffectCameraRotationX = extrasEffectCameraRotationX;
        this.extrasEffectCameraRotationY = extrasEffectCameraRotationY;
        this.extrasEffectCameraRotationZ = null;
        this.extrasHoldParticleRelease = null;
        this.extrasLightDirectionLightX = null;
        this.extrasLightDirectionLightY = null;
        this.extrasLightDirectionLightZ = null;
        this.extrasRandomSeed = null;
        this.longevity = longevity;
        this.particleBirthColor = particleBirthColor;
        this.particleBirthSize = particleBirthSize;
        this.particleColorMap = particleColorMap;
        this.particleCustomColorMapColorAt25 = particleCustomColorMapColorAt25;
        this.particleCustomColorMapColorAt50 = particleCustomColorMapColorAt50;
        this.particleCustomColorMapColorAt75 = particleCustomColorMapColorAt75;
        this.particleCustomColorMapColorAtBirth = particleCustomColorMapColorAtBirth;
        this.particleCustomColorMapColorAtDeath = particleCustomColorMapColorAtDeath;
        this.particleDeathColor = particleDeathColor;
        this.particleDeathSize = particleDeathSize;
        this.particleMaxOpacity = particleMaxOpacity;
        this.particleOpacityMap = particleOpacityMap;
        this.particleParticleType = particleParticleType;
        this.particleRotationAxis = particleRotationAxis;
        this.particleRotationInitial = particleRotationInitial;
        this.particleRotationInitialVariation = particleRotationInitialVariation;
        this.particleRotationSpeed = particleRotationSpeed;
        this.particleRotationSpeedVariation = particleRotationSpeedVariation;
        this.particleSizeVariation = particleSizeVariation;
        this.particleTextureAlignToDirection = particleTextureAlignToDirection;
        this.particleTextureScatter = particleTextureScatter;
        this.particleTextureTextureLayer = particleTextureTextureLayer;
        this.particleTextureTextureTime = particleTextureTextureTime;
        this.particleTransferMode = particleTransferMode;
        this.particleVolumeShade = particleVolumeShade;
        this.physicsAnimation = physicsAnimation;
        this.physicsDirectionAxisAxisX = physicsDirectionAxisAxisX;
        this.physicsDirectionAxisAxisY = physicsDirectionAxisAxisY;
        this.physicsDirectionAxisAxisZ = physicsDirectionAxisAxisZ;
        this.physicsExtra = physicsExtra;
        this.physicsExtraAngle = physicsExtraAngle;
        this.physicsFloorBounceSpread = physicsFloorBounceSpread;
        this.physicsFloorBounciness = physicsFloorBounciness;
        this.physicsFloorFloorAction = physicsFloorFloorAction;
        this.physicsFloorFloorPosition = physicsFloorFloorPosition;
        this.physicsFloorParticleVisibility = physicsFloorParticleVisibility;
        this.physicsFloorRandomBounciness = physicsFloorRandomBounciness;
        this.physicsFloorRenderAnimation = physicsFloorRenderAnimation;
        this.physicsGravity = physicsGravity;
        this.physicsGravityVectorGravityX = physicsGravityVectorGravityX;
        this.physicsGravityVectorGravityY = physicsGravityVectorGravityY;
        this.physicsGravityVectorGravityZ = physicsGravityVectorGravityZ;
        this.physicsInheritVelocity = physicsInheritVelocity;
        this.physicsResistance = physicsResistance;
        this.physicsVelocity = physicsVelocity;
        this.producerProducerX = producerProducerX;
        this.producerProducerY = producerProducerY;
        this.producerProducerZ = producerProducerZ;
        this.producerRadiusX = producerRadiusX;
        this.producerRadiusY = producerRadiusY;
        this.producerRadiusZ = producerRadiusZ;
    }

    /**
     * Creates options for `CreateParticleEmitter3DOptions` with positional values.
     */
    public CreateParticleEmitter3DOptions(Double birthRate, Double longevity, Double producerProducerX, Double producerProducerY, Double producerProducerZ, Double producerRadiusX, Double producerRadiusY, Double producerRadiusZ, Long physicsAnimation, Double physicsVelocity, Double physicsInheritVelocity, Double physicsGravity, Double physicsResistance, Double physicsExtra, Double physicsExtraAngle, Double physicsFloorFloorPosition, Long physicsFloorParticleVisibility, Boolean physicsFloorRenderAnimation, Long physicsFloorFloorAction, Double physicsFloorBounciness, Double physicsFloorRandomBounciness, Double physicsFloorBounceSpread, Double physicsDirectionAxisAxisX, Double physicsDirectionAxisAxisY, Double physicsDirectionAxisAxisZ, Double physicsGravityVectorGravityX, Double physicsGravityVectorGravityY, Double physicsGravityVectorGravityZ, Long particleParticleType, Integer particleTextureTextureLayer, Double particleTextureScatter, Long particleTextureTextureTime, Boolean particleTextureAlignToDirection, Double particleRotationSpeed, Double particleRotationInitial, Double particleRotationInitialVariation, Double particleRotationSpeedVariation, Long particleRotationAxis, Double particleBirthSize, Double particleDeathSize, Double particleSizeVariation, Double particleMaxOpacity, Long particleOpacityMap, Long particleColorMap, Color4 particleBirthColor, Color4 particleDeathColor, Color4 particleCustomColorMapColorAtBirth, Color4 particleCustomColorMapColorAt25, Color4 particleCustomColorMapColorAt50, Color4 particleCustomColorMapColorAt75, Color4 particleCustomColorMapColorAtDeath, Double particleVolumeShade, Long particleTransferMode, Double extrasEffectCameraDistance, Double extrasEffectCameraRotationX, Double extrasEffectCameraRotationY, Double extrasEffectCameraRotationZ) {
        this.birthRate = birthRate;
        this.extrasCompositeWithOriginal = null;
        this.extrasDepthCueDistance = null;
        this.extrasDepthCueFogColor = null;
        this.extrasDepthCueType = null;
        this.extrasEffectCameraDistance = extrasEffectCameraDistance;
        this.extrasEffectCameraFov = null;
        this.extrasEffectCameraRotationX = extrasEffectCameraRotationX;
        this.extrasEffectCameraRotationY = extrasEffectCameraRotationY;
        this.extrasEffectCameraRotationZ = extrasEffectCameraRotationZ;
        this.extrasHoldParticleRelease = null;
        this.extrasLightDirectionLightX = null;
        this.extrasLightDirectionLightY = null;
        this.extrasLightDirectionLightZ = null;
        this.extrasRandomSeed = null;
        this.longevity = longevity;
        this.particleBirthColor = particleBirthColor;
        this.particleBirthSize = particleBirthSize;
        this.particleColorMap = particleColorMap;
        this.particleCustomColorMapColorAt25 = particleCustomColorMapColorAt25;
        this.particleCustomColorMapColorAt50 = particleCustomColorMapColorAt50;
        this.particleCustomColorMapColorAt75 = particleCustomColorMapColorAt75;
        this.particleCustomColorMapColorAtBirth = particleCustomColorMapColorAtBirth;
        this.particleCustomColorMapColorAtDeath = particleCustomColorMapColorAtDeath;
        this.particleDeathColor = particleDeathColor;
        this.particleDeathSize = particleDeathSize;
        this.particleMaxOpacity = particleMaxOpacity;
        this.particleOpacityMap = particleOpacityMap;
        this.particleParticleType = particleParticleType;
        this.particleRotationAxis = particleRotationAxis;
        this.particleRotationInitial = particleRotationInitial;
        this.particleRotationInitialVariation = particleRotationInitialVariation;
        this.particleRotationSpeed = particleRotationSpeed;
        this.particleRotationSpeedVariation = particleRotationSpeedVariation;
        this.particleSizeVariation = particleSizeVariation;
        this.particleTextureAlignToDirection = particleTextureAlignToDirection;
        this.particleTextureScatter = particleTextureScatter;
        this.particleTextureTextureLayer = particleTextureTextureLayer;
        this.particleTextureTextureTime = particleTextureTextureTime;
        this.particleTransferMode = particleTransferMode;
        this.particleVolumeShade = particleVolumeShade;
        this.physicsAnimation = physicsAnimation;
        this.physicsDirectionAxisAxisX = physicsDirectionAxisAxisX;
        this.physicsDirectionAxisAxisY = physicsDirectionAxisAxisY;
        this.physicsDirectionAxisAxisZ = physicsDirectionAxisAxisZ;
        this.physicsExtra = physicsExtra;
        this.physicsExtraAngle = physicsExtraAngle;
        this.physicsFloorBounceSpread = physicsFloorBounceSpread;
        this.physicsFloorBounciness = physicsFloorBounciness;
        this.physicsFloorFloorAction = physicsFloorFloorAction;
        this.physicsFloorFloorPosition = physicsFloorFloorPosition;
        this.physicsFloorParticleVisibility = physicsFloorParticleVisibility;
        this.physicsFloorRandomBounciness = physicsFloorRandomBounciness;
        this.physicsFloorRenderAnimation = physicsFloorRenderAnimation;
        this.physicsGravity = physicsGravity;
        this.physicsGravityVectorGravityX = physicsGravityVectorGravityX;
        this.physicsGravityVectorGravityY = physicsGravityVectorGravityY;
        this.physicsGravityVectorGravityZ = physicsGravityVectorGravityZ;
        this.physicsInheritVelocity = physicsInheritVelocity;
        this.physicsResistance = physicsResistance;
        this.physicsVelocity = physicsVelocity;
        this.producerProducerX = producerProducerX;
        this.producerProducerY = producerProducerY;
        this.producerProducerZ = producerProducerZ;
        this.producerRadiusX = producerRadiusX;
        this.producerRadiusY = producerRadiusY;
        this.producerRadiusZ = producerRadiusZ;
    }

    /**
     * Creates options for `CreateParticleEmitter3DOptions` with positional values.
     */
    public CreateParticleEmitter3DOptions(Double birthRate, Double longevity, Double producerProducerX, Double producerProducerY, Double producerProducerZ, Double producerRadiusX, Double producerRadiusY, Double producerRadiusZ, Long physicsAnimation, Double physicsVelocity, Double physicsInheritVelocity, Double physicsGravity, Double physicsResistance, Double physicsExtra, Double physicsExtraAngle, Double physicsFloorFloorPosition, Long physicsFloorParticleVisibility, Boolean physicsFloorRenderAnimation, Long physicsFloorFloorAction, Double physicsFloorBounciness, Double physicsFloorRandomBounciness, Double physicsFloorBounceSpread, Double physicsDirectionAxisAxisX, Double physicsDirectionAxisAxisY, Double physicsDirectionAxisAxisZ, Double physicsGravityVectorGravityX, Double physicsGravityVectorGravityY, Double physicsGravityVectorGravityZ, Long particleParticleType, Integer particleTextureTextureLayer, Double particleTextureScatter, Long particleTextureTextureTime, Boolean particleTextureAlignToDirection, Double particleRotationSpeed, Double particleRotationInitial, Double particleRotationInitialVariation, Double particleRotationSpeedVariation, Long particleRotationAxis, Double particleBirthSize, Double particleDeathSize, Double particleSizeVariation, Double particleMaxOpacity, Long particleOpacityMap, Long particleColorMap, Color4 particleBirthColor, Color4 particleDeathColor, Color4 particleCustomColorMapColorAtBirth, Color4 particleCustomColorMapColorAt25, Color4 particleCustomColorMapColorAt50, Color4 particleCustomColorMapColorAt75, Color4 particleCustomColorMapColorAtDeath, Double particleVolumeShade, Long particleTransferMode, Double extrasEffectCameraDistance, Double extrasEffectCameraRotationX, Double extrasEffectCameraRotationY, Double extrasEffectCameraRotationZ, Double extrasEffectCameraFov) {
        this.birthRate = birthRate;
        this.extrasCompositeWithOriginal = null;
        this.extrasDepthCueDistance = null;
        this.extrasDepthCueFogColor = null;
        this.extrasDepthCueType = null;
        this.extrasEffectCameraDistance = extrasEffectCameraDistance;
        this.extrasEffectCameraFov = extrasEffectCameraFov;
        this.extrasEffectCameraRotationX = extrasEffectCameraRotationX;
        this.extrasEffectCameraRotationY = extrasEffectCameraRotationY;
        this.extrasEffectCameraRotationZ = extrasEffectCameraRotationZ;
        this.extrasHoldParticleRelease = null;
        this.extrasLightDirectionLightX = null;
        this.extrasLightDirectionLightY = null;
        this.extrasLightDirectionLightZ = null;
        this.extrasRandomSeed = null;
        this.longevity = longevity;
        this.particleBirthColor = particleBirthColor;
        this.particleBirthSize = particleBirthSize;
        this.particleColorMap = particleColorMap;
        this.particleCustomColorMapColorAt25 = particleCustomColorMapColorAt25;
        this.particleCustomColorMapColorAt50 = particleCustomColorMapColorAt50;
        this.particleCustomColorMapColorAt75 = particleCustomColorMapColorAt75;
        this.particleCustomColorMapColorAtBirth = particleCustomColorMapColorAtBirth;
        this.particleCustomColorMapColorAtDeath = particleCustomColorMapColorAtDeath;
        this.particleDeathColor = particleDeathColor;
        this.particleDeathSize = particleDeathSize;
        this.particleMaxOpacity = particleMaxOpacity;
        this.particleOpacityMap = particleOpacityMap;
        this.particleParticleType = particleParticleType;
        this.particleRotationAxis = particleRotationAxis;
        this.particleRotationInitial = particleRotationInitial;
        this.particleRotationInitialVariation = particleRotationInitialVariation;
        this.particleRotationSpeed = particleRotationSpeed;
        this.particleRotationSpeedVariation = particleRotationSpeedVariation;
        this.particleSizeVariation = particleSizeVariation;
        this.particleTextureAlignToDirection = particleTextureAlignToDirection;
        this.particleTextureScatter = particleTextureScatter;
        this.particleTextureTextureLayer = particleTextureTextureLayer;
        this.particleTextureTextureTime = particleTextureTextureTime;
        this.particleTransferMode = particleTransferMode;
        this.particleVolumeShade = particleVolumeShade;
        this.physicsAnimation = physicsAnimation;
        this.physicsDirectionAxisAxisX = physicsDirectionAxisAxisX;
        this.physicsDirectionAxisAxisY = physicsDirectionAxisAxisY;
        this.physicsDirectionAxisAxisZ = physicsDirectionAxisAxisZ;
        this.physicsExtra = physicsExtra;
        this.physicsExtraAngle = physicsExtraAngle;
        this.physicsFloorBounceSpread = physicsFloorBounceSpread;
        this.physicsFloorBounciness = physicsFloorBounciness;
        this.physicsFloorFloorAction = physicsFloorFloorAction;
        this.physicsFloorFloorPosition = physicsFloorFloorPosition;
        this.physicsFloorParticleVisibility = physicsFloorParticleVisibility;
        this.physicsFloorRandomBounciness = physicsFloorRandomBounciness;
        this.physicsFloorRenderAnimation = physicsFloorRenderAnimation;
        this.physicsGravity = physicsGravity;
        this.physicsGravityVectorGravityX = physicsGravityVectorGravityX;
        this.physicsGravityVectorGravityY = physicsGravityVectorGravityY;
        this.physicsGravityVectorGravityZ = physicsGravityVectorGravityZ;
        this.physicsInheritVelocity = physicsInheritVelocity;
        this.physicsResistance = physicsResistance;
        this.physicsVelocity = physicsVelocity;
        this.producerProducerX = producerProducerX;
        this.producerProducerY = producerProducerY;
        this.producerProducerZ = producerProducerZ;
        this.producerRadiusX = producerRadiusX;
        this.producerRadiusY = producerRadiusY;
        this.producerRadiusZ = producerRadiusZ;
    }

    /**
     * Creates options for `CreateParticleEmitter3DOptions` with positional values.
     */
    public CreateParticleEmitter3DOptions(Double birthRate, Double longevity, Double producerProducerX, Double producerProducerY, Double producerProducerZ, Double producerRadiusX, Double producerRadiusY, Double producerRadiusZ, Long physicsAnimation, Double physicsVelocity, Double physicsInheritVelocity, Double physicsGravity, Double physicsResistance, Double physicsExtra, Double physicsExtraAngle, Double physicsFloorFloorPosition, Long physicsFloorParticleVisibility, Boolean physicsFloorRenderAnimation, Long physicsFloorFloorAction, Double physicsFloorBounciness, Double physicsFloorRandomBounciness, Double physicsFloorBounceSpread, Double physicsDirectionAxisAxisX, Double physicsDirectionAxisAxisY, Double physicsDirectionAxisAxisZ, Double physicsGravityVectorGravityX, Double physicsGravityVectorGravityY, Double physicsGravityVectorGravityZ, Long particleParticleType, Integer particleTextureTextureLayer, Double particleTextureScatter, Long particleTextureTextureTime, Boolean particleTextureAlignToDirection, Double particleRotationSpeed, Double particleRotationInitial, Double particleRotationInitialVariation, Double particleRotationSpeedVariation, Long particleRotationAxis, Double particleBirthSize, Double particleDeathSize, Double particleSizeVariation, Double particleMaxOpacity, Long particleOpacityMap, Long particleColorMap, Color4 particleBirthColor, Color4 particleDeathColor, Color4 particleCustomColorMapColorAtBirth, Color4 particleCustomColorMapColorAt25, Color4 particleCustomColorMapColorAt50, Color4 particleCustomColorMapColorAt75, Color4 particleCustomColorMapColorAtDeath, Double particleVolumeShade, Long particleTransferMode, Double extrasEffectCameraDistance, Double extrasEffectCameraRotationX, Double extrasEffectCameraRotationY, Double extrasEffectCameraRotationZ, Double extrasEffectCameraFov, Long extrasDepthCueType) {
        this.birthRate = birthRate;
        this.extrasCompositeWithOriginal = null;
        this.extrasDepthCueDistance = null;
        this.extrasDepthCueFogColor = null;
        this.extrasDepthCueType = extrasDepthCueType;
        this.extrasEffectCameraDistance = extrasEffectCameraDistance;
        this.extrasEffectCameraFov = extrasEffectCameraFov;
        this.extrasEffectCameraRotationX = extrasEffectCameraRotationX;
        this.extrasEffectCameraRotationY = extrasEffectCameraRotationY;
        this.extrasEffectCameraRotationZ = extrasEffectCameraRotationZ;
        this.extrasHoldParticleRelease = null;
        this.extrasLightDirectionLightX = null;
        this.extrasLightDirectionLightY = null;
        this.extrasLightDirectionLightZ = null;
        this.extrasRandomSeed = null;
        this.longevity = longevity;
        this.particleBirthColor = particleBirthColor;
        this.particleBirthSize = particleBirthSize;
        this.particleColorMap = particleColorMap;
        this.particleCustomColorMapColorAt25 = particleCustomColorMapColorAt25;
        this.particleCustomColorMapColorAt50 = particleCustomColorMapColorAt50;
        this.particleCustomColorMapColorAt75 = particleCustomColorMapColorAt75;
        this.particleCustomColorMapColorAtBirth = particleCustomColorMapColorAtBirth;
        this.particleCustomColorMapColorAtDeath = particleCustomColorMapColorAtDeath;
        this.particleDeathColor = particleDeathColor;
        this.particleDeathSize = particleDeathSize;
        this.particleMaxOpacity = particleMaxOpacity;
        this.particleOpacityMap = particleOpacityMap;
        this.particleParticleType = particleParticleType;
        this.particleRotationAxis = particleRotationAxis;
        this.particleRotationInitial = particleRotationInitial;
        this.particleRotationInitialVariation = particleRotationInitialVariation;
        this.particleRotationSpeed = particleRotationSpeed;
        this.particleRotationSpeedVariation = particleRotationSpeedVariation;
        this.particleSizeVariation = particleSizeVariation;
        this.particleTextureAlignToDirection = particleTextureAlignToDirection;
        this.particleTextureScatter = particleTextureScatter;
        this.particleTextureTextureLayer = particleTextureTextureLayer;
        this.particleTextureTextureTime = particleTextureTextureTime;
        this.particleTransferMode = particleTransferMode;
        this.particleVolumeShade = particleVolumeShade;
        this.physicsAnimation = physicsAnimation;
        this.physicsDirectionAxisAxisX = physicsDirectionAxisAxisX;
        this.physicsDirectionAxisAxisY = physicsDirectionAxisAxisY;
        this.physicsDirectionAxisAxisZ = physicsDirectionAxisAxisZ;
        this.physicsExtra = physicsExtra;
        this.physicsExtraAngle = physicsExtraAngle;
        this.physicsFloorBounceSpread = physicsFloorBounceSpread;
        this.physicsFloorBounciness = physicsFloorBounciness;
        this.physicsFloorFloorAction = physicsFloorFloorAction;
        this.physicsFloorFloorPosition = physicsFloorFloorPosition;
        this.physicsFloorParticleVisibility = physicsFloorParticleVisibility;
        this.physicsFloorRandomBounciness = physicsFloorRandomBounciness;
        this.physicsFloorRenderAnimation = physicsFloorRenderAnimation;
        this.physicsGravity = physicsGravity;
        this.physicsGravityVectorGravityX = physicsGravityVectorGravityX;
        this.physicsGravityVectorGravityY = physicsGravityVectorGravityY;
        this.physicsGravityVectorGravityZ = physicsGravityVectorGravityZ;
        this.physicsInheritVelocity = physicsInheritVelocity;
        this.physicsResistance = physicsResistance;
        this.physicsVelocity = physicsVelocity;
        this.producerProducerX = producerProducerX;
        this.producerProducerY = producerProducerY;
        this.producerProducerZ = producerProducerZ;
        this.producerRadiusX = producerRadiusX;
        this.producerRadiusY = producerRadiusY;
        this.producerRadiusZ = producerRadiusZ;
    }

    /**
     * Creates options for `CreateParticleEmitter3DOptions` with positional values.
     */
    public CreateParticleEmitter3DOptions(Double birthRate, Double longevity, Double producerProducerX, Double producerProducerY, Double producerProducerZ, Double producerRadiusX, Double producerRadiusY, Double producerRadiusZ, Long physicsAnimation, Double physicsVelocity, Double physicsInheritVelocity, Double physicsGravity, Double physicsResistance, Double physicsExtra, Double physicsExtraAngle, Double physicsFloorFloorPosition, Long physicsFloorParticleVisibility, Boolean physicsFloorRenderAnimation, Long physicsFloorFloorAction, Double physicsFloorBounciness, Double physicsFloorRandomBounciness, Double physicsFloorBounceSpread, Double physicsDirectionAxisAxisX, Double physicsDirectionAxisAxisY, Double physicsDirectionAxisAxisZ, Double physicsGravityVectorGravityX, Double physicsGravityVectorGravityY, Double physicsGravityVectorGravityZ, Long particleParticleType, Integer particleTextureTextureLayer, Double particleTextureScatter, Long particleTextureTextureTime, Boolean particleTextureAlignToDirection, Double particleRotationSpeed, Double particleRotationInitial, Double particleRotationInitialVariation, Double particleRotationSpeedVariation, Long particleRotationAxis, Double particleBirthSize, Double particleDeathSize, Double particleSizeVariation, Double particleMaxOpacity, Long particleOpacityMap, Long particleColorMap, Color4 particleBirthColor, Color4 particleDeathColor, Color4 particleCustomColorMapColorAtBirth, Color4 particleCustomColorMapColorAt25, Color4 particleCustomColorMapColorAt50, Color4 particleCustomColorMapColorAt75, Color4 particleCustomColorMapColorAtDeath, Double particleVolumeShade, Long particleTransferMode, Double extrasEffectCameraDistance, Double extrasEffectCameraRotationX, Double extrasEffectCameraRotationY, Double extrasEffectCameraRotationZ, Double extrasEffectCameraFov, Long extrasDepthCueType, Double extrasDepthCueDistance) {
        this.birthRate = birthRate;
        this.extrasCompositeWithOriginal = null;
        this.extrasDepthCueDistance = extrasDepthCueDistance;
        this.extrasDepthCueFogColor = null;
        this.extrasDepthCueType = extrasDepthCueType;
        this.extrasEffectCameraDistance = extrasEffectCameraDistance;
        this.extrasEffectCameraFov = extrasEffectCameraFov;
        this.extrasEffectCameraRotationX = extrasEffectCameraRotationX;
        this.extrasEffectCameraRotationY = extrasEffectCameraRotationY;
        this.extrasEffectCameraRotationZ = extrasEffectCameraRotationZ;
        this.extrasHoldParticleRelease = null;
        this.extrasLightDirectionLightX = null;
        this.extrasLightDirectionLightY = null;
        this.extrasLightDirectionLightZ = null;
        this.extrasRandomSeed = null;
        this.longevity = longevity;
        this.particleBirthColor = particleBirthColor;
        this.particleBirthSize = particleBirthSize;
        this.particleColorMap = particleColorMap;
        this.particleCustomColorMapColorAt25 = particleCustomColorMapColorAt25;
        this.particleCustomColorMapColorAt50 = particleCustomColorMapColorAt50;
        this.particleCustomColorMapColorAt75 = particleCustomColorMapColorAt75;
        this.particleCustomColorMapColorAtBirth = particleCustomColorMapColorAtBirth;
        this.particleCustomColorMapColorAtDeath = particleCustomColorMapColorAtDeath;
        this.particleDeathColor = particleDeathColor;
        this.particleDeathSize = particleDeathSize;
        this.particleMaxOpacity = particleMaxOpacity;
        this.particleOpacityMap = particleOpacityMap;
        this.particleParticleType = particleParticleType;
        this.particleRotationAxis = particleRotationAxis;
        this.particleRotationInitial = particleRotationInitial;
        this.particleRotationInitialVariation = particleRotationInitialVariation;
        this.particleRotationSpeed = particleRotationSpeed;
        this.particleRotationSpeedVariation = particleRotationSpeedVariation;
        this.particleSizeVariation = particleSizeVariation;
        this.particleTextureAlignToDirection = particleTextureAlignToDirection;
        this.particleTextureScatter = particleTextureScatter;
        this.particleTextureTextureLayer = particleTextureTextureLayer;
        this.particleTextureTextureTime = particleTextureTextureTime;
        this.particleTransferMode = particleTransferMode;
        this.particleVolumeShade = particleVolumeShade;
        this.physicsAnimation = physicsAnimation;
        this.physicsDirectionAxisAxisX = physicsDirectionAxisAxisX;
        this.physicsDirectionAxisAxisY = physicsDirectionAxisAxisY;
        this.physicsDirectionAxisAxisZ = physicsDirectionAxisAxisZ;
        this.physicsExtra = physicsExtra;
        this.physicsExtraAngle = physicsExtraAngle;
        this.physicsFloorBounceSpread = physicsFloorBounceSpread;
        this.physicsFloorBounciness = physicsFloorBounciness;
        this.physicsFloorFloorAction = physicsFloorFloorAction;
        this.physicsFloorFloorPosition = physicsFloorFloorPosition;
        this.physicsFloorParticleVisibility = physicsFloorParticleVisibility;
        this.physicsFloorRandomBounciness = physicsFloorRandomBounciness;
        this.physicsFloorRenderAnimation = physicsFloorRenderAnimation;
        this.physicsGravity = physicsGravity;
        this.physicsGravityVectorGravityX = physicsGravityVectorGravityX;
        this.physicsGravityVectorGravityY = physicsGravityVectorGravityY;
        this.physicsGravityVectorGravityZ = physicsGravityVectorGravityZ;
        this.physicsInheritVelocity = physicsInheritVelocity;
        this.physicsResistance = physicsResistance;
        this.physicsVelocity = physicsVelocity;
        this.producerProducerX = producerProducerX;
        this.producerProducerY = producerProducerY;
        this.producerProducerZ = producerProducerZ;
        this.producerRadiusX = producerRadiusX;
        this.producerRadiusY = producerRadiusY;
        this.producerRadiusZ = producerRadiusZ;
    }

    /**
     * Creates options for `CreateParticleEmitter3DOptions` with positional values.
     */
    public CreateParticleEmitter3DOptions(Double birthRate, Double longevity, Double producerProducerX, Double producerProducerY, Double producerProducerZ, Double producerRadiusX, Double producerRadiusY, Double producerRadiusZ, Long physicsAnimation, Double physicsVelocity, Double physicsInheritVelocity, Double physicsGravity, Double physicsResistance, Double physicsExtra, Double physicsExtraAngle, Double physicsFloorFloorPosition, Long physicsFloorParticleVisibility, Boolean physicsFloorRenderAnimation, Long physicsFloorFloorAction, Double physicsFloorBounciness, Double physicsFloorRandomBounciness, Double physicsFloorBounceSpread, Double physicsDirectionAxisAxisX, Double physicsDirectionAxisAxisY, Double physicsDirectionAxisAxisZ, Double physicsGravityVectorGravityX, Double physicsGravityVectorGravityY, Double physicsGravityVectorGravityZ, Long particleParticleType, Integer particleTextureTextureLayer, Double particleTextureScatter, Long particleTextureTextureTime, Boolean particleTextureAlignToDirection, Double particleRotationSpeed, Double particleRotationInitial, Double particleRotationInitialVariation, Double particleRotationSpeedVariation, Long particleRotationAxis, Double particleBirthSize, Double particleDeathSize, Double particleSizeVariation, Double particleMaxOpacity, Long particleOpacityMap, Long particleColorMap, Color4 particleBirthColor, Color4 particleDeathColor, Color4 particleCustomColorMapColorAtBirth, Color4 particleCustomColorMapColorAt25, Color4 particleCustomColorMapColorAt50, Color4 particleCustomColorMapColorAt75, Color4 particleCustomColorMapColorAtDeath, Double particleVolumeShade, Long particleTransferMode, Double extrasEffectCameraDistance, Double extrasEffectCameraRotationX, Double extrasEffectCameraRotationY, Double extrasEffectCameraRotationZ, Double extrasEffectCameraFov, Long extrasDepthCueType, Double extrasDepthCueDistance, Color4 extrasDepthCueFogColor) {
        this.birthRate = birthRate;
        this.extrasCompositeWithOriginal = null;
        this.extrasDepthCueDistance = extrasDepthCueDistance;
        this.extrasDepthCueFogColor = extrasDepthCueFogColor;
        this.extrasDepthCueType = extrasDepthCueType;
        this.extrasEffectCameraDistance = extrasEffectCameraDistance;
        this.extrasEffectCameraFov = extrasEffectCameraFov;
        this.extrasEffectCameraRotationX = extrasEffectCameraRotationX;
        this.extrasEffectCameraRotationY = extrasEffectCameraRotationY;
        this.extrasEffectCameraRotationZ = extrasEffectCameraRotationZ;
        this.extrasHoldParticleRelease = null;
        this.extrasLightDirectionLightX = null;
        this.extrasLightDirectionLightY = null;
        this.extrasLightDirectionLightZ = null;
        this.extrasRandomSeed = null;
        this.longevity = longevity;
        this.particleBirthColor = particleBirthColor;
        this.particleBirthSize = particleBirthSize;
        this.particleColorMap = particleColorMap;
        this.particleCustomColorMapColorAt25 = particleCustomColorMapColorAt25;
        this.particleCustomColorMapColorAt50 = particleCustomColorMapColorAt50;
        this.particleCustomColorMapColorAt75 = particleCustomColorMapColorAt75;
        this.particleCustomColorMapColorAtBirth = particleCustomColorMapColorAtBirth;
        this.particleCustomColorMapColorAtDeath = particleCustomColorMapColorAtDeath;
        this.particleDeathColor = particleDeathColor;
        this.particleDeathSize = particleDeathSize;
        this.particleMaxOpacity = particleMaxOpacity;
        this.particleOpacityMap = particleOpacityMap;
        this.particleParticleType = particleParticleType;
        this.particleRotationAxis = particleRotationAxis;
        this.particleRotationInitial = particleRotationInitial;
        this.particleRotationInitialVariation = particleRotationInitialVariation;
        this.particleRotationSpeed = particleRotationSpeed;
        this.particleRotationSpeedVariation = particleRotationSpeedVariation;
        this.particleSizeVariation = particleSizeVariation;
        this.particleTextureAlignToDirection = particleTextureAlignToDirection;
        this.particleTextureScatter = particleTextureScatter;
        this.particleTextureTextureLayer = particleTextureTextureLayer;
        this.particleTextureTextureTime = particleTextureTextureTime;
        this.particleTransferMode = particleTransferMode;
        this.particleVolumeShade = particleVolumeShade;
        this.physicsAnimation = physicsAnimation;
        this.physicsDirectionAxisAxisX = physicsDirectionAxisAxisX;
        this.physicsDirectionAxisAxisY = physicsDirectionAxisAxisY;
        this.physicsDirectionAxisAxisZ = physicsDirectionAxisAxisZ;
        this.physicsExtra = physicsExtra;
        this.physicsExtraAngle = physicsExtraAngle;
        this.physicsFloorBounceSpread = physicsFloorBounceSpread;
        this.physicsFloorBounciness = physicsFloorBounciness;
        this.physicsFloorFloorAction = physicsFloorFloorAction;
        this.physicsFloorFloorPosition = physicsFloorFloorPosition;
        this.physicsFloorParticleVisibility = physicsFloorParticleVisibility;
        this.physicsFloorRandomBounciness = physicsFloorRandomBounciness;
        this.physicsFloorRenderAnimation = physicsFloorRenderAnimation;
        this.physicsGravity = physicsGravity;
        this.physicsGravityVectorGravityX = physicsGravityVectorGravityX;
        this.physicsGravityVectorGravityY = physicsGravityVectorGravityY;
        this.physicsGravityVectorGravityZ = physicsGravityVectorGravityZ;
        this.physicsInheritVelocity = physicsInheritVelocity;
        this.physicsResistance = physicsResistance;
        this.physicsVelocity = physicsVelocity;
        this.producerProducerX = producerProducerX;
        this.producerProducerY = producerProducerY;
        this.producerProducerZ = producerProducerZ;
        this.producerRadiusX = producerRadiusX;
        this.producerRadiusY = producerRadiusY;
        this.producerRadiusZ = producerRadiusZ;
    }

    /**
     * Creates options for `CreateParticleEmitter3DOptions` with positional values.
     */
    public CreateParticleEmitter3DOptions(Double birthRate, Double longevity, Double producerProducerX, Double producerProducerY, Double producerProducerZ, Double producerRadiusX, Double producerRadiusY, Double producerRadiusZ, Long physicsAnimation, Double physicsVelocity, Double physicsInheritVelocity, Double physicsGravity, Double physicsResistance, Double physicsExtra, Double physicsExtraAngle, Double physicsFloorFloorPosition, Long physicsFloorParticleVisibility, Boolean physicsFloorRenderAnimation, Long physicsFloorFloorAction, Double physicsFloorBounciness, Double physicsFloorRandomBounciness, Double physicsFloorBounceSpread, Double physicsDirectionAxisAxisX, Double physicsDirectionAxisAxisY, Double physicsDirectionAxisAxisZ, Double physicsGravityVectorGravityX, Double physicsGravityVectorGravityY, Double physicsGravityVectorGravityZ, Long particleParticleType, Integer particleTextureTextureLayer, Double particleTextureScatter, Long particleTextureTextureTime, Boolean particleTextureAlignToDirection, Double particleRotationSpeed, Double particleRotationInitial, Double particleRotationInitialVariation, Double particleRotationSpeedVariation, Long particleRotationAxis, Double particleBirthSize, Double particleDeathSize, Double particleSizeVariation, Double particleMaxOpacity, Long particleOpacityMap, Long particleColorMap, Color4 particleBirthColor, Color4 particleDeathColor, Color4 particleCustomColorMapColorAtBirth, Color4 particleCustomColorMapColorAt25, Color4 particleCustomColorMapColorAt50, Color4 particleCustomColorMapColorAt75, Color4 particleCustomColorMapColorAtDeath, Double particleVolumeShade, Long particleTransferMode, Double extrasEffectCameraDistance, Double extrasEffectCameraRotationX, Double extrasEffectCameraRotationY, Double extrasEffectCameraRotationZ, Double extrasEffectCameraFov, Long extrasDepthCueType, Double extrasDepthCueDistance, Color4 extrasDepthCueFogColor, Double extrasLightDirectionLightX) {
        this.birthRate = birthRate;
        this.extrasCompositeWithOriginal = null;
        this.extrasDepthCueDistance = extrasDepthCueDistance;
        this.extrasDepthCueFogColor = extrasDepthCueFogColor;
        this.extrasDepthCueType = extrasDepthCueType;
        this.extrasEffectCameraDistance = extrasEffectCameraDistance;
        this.extrasEffectCameraFov = extrasEffectCameraFov;
        this.extrasEffectCameraRotationX = extrasEffectCameraRotationX;
        this.extrasEffectCameraRotationY = extrasEffectCameraRotationY;
        this.extrasEffectCameraRotationZ = extrasEffectCameraRotationZ;
        this.extrasHoldParticleRelease = null;
        this.extrasLightDirectionLightX = extrasLightDirectionLightX;
        this.extrasLightDirectionLightY = null;
        this.extrasLightDirectionLightZ = null;
        this.extrasRandomSeed = null;
        this.longevity = longevity;
        this.particleBirthColor = particleBirthColor;
        this.particleBirthSize = particleBirthSize;
        this.particleColorMap = particleColorMap;
        this.particleCustomColorMapColorAt25 = particleCustomColorMapColorAt25;
        this.particleCustomColorMapColorAt50 = particleCustomColorMapColorAt50;
        this.particleCustomColorMapColorAt75 = particleCustomColorMapColorAt75;
        this.particleCustomColorMapColorAtBirth = particleCustomColorMapColorAtBirth;
        this.particleCustomColorMapColorAtDeath = particleCustomColorMapColorAtDeath;
        this.particleDeathColor = particleDeathColor;
        this.particleDeathSize = particleDeathSize;
        this.particleMaxOpacity = particleMaxOpacity;
        this.particleOpacityMap = particleOpacityMap;
        this.particleParticleType = particleParticleType;
        this.particleRotationAxis = particleRotationAxis;
        this.particleRotationInitial = particleRotationInitial;
        this.particleRotationInitialVariation = particleRotationInitialVariation;
        this.particleRotationSpeed = particleRotationSpeed;
        this.particleRotationSpeedVariation = particleRotationSpeedVariation;
        this.particleSizeVariation = particleSizeVariation;
        this.particleTextureAlignToDirection = particleTextureAlignToDirection;
        this.particleTextureScatter = particleTextureScatter;
        this.particleTextureTextureLayer = particleTextureTextureLayer;
        this.particleTextureTextureTime = particleTextureTextureTime;
        this.particleTransferMode = particleTransferMode;
        this.particleVolumeShade = particleVolumeShade;
        this.physicsAnimation = physicsAnimation;
        this.physicsDirectionAxisAxisX = physicsDirectionAxisAxisX;
        this.physicsDirectionAxisAxisY = physicsDirectionAxisAxisY;
        this.physicsDirectionAxisAxisZ = physicsDirectionAxisAxisZ;
        this.physicsExtra = physicsExtra;
        this.physicsExtraAngle = physicsExtraAngle;
        this.physicsFloorBounceSpread = physicsFloorBounceSpread;
        this.physicsFloorBounciness = physicsFloorBounciness;
        this.physicsFloorFloorAction = physicsFloorFloorAction;
        this.physicsFloorFloorPosition = physicsFloorFloorPosition;
        this.physicsFloorParticleVisibility = physicsFloorParticleVisibility;
        this.physicsFloorRandomBounciness = physicsFloorRandomBounciness;
        this.physicsFloorRenderAnimation = physicsFloorRenderAnimation;
        this.physicsGravity = physicsGravity;
        this.physicsGravityVectorGravityX = physicsGravityVectorGravityX;
        this.physicsGravityVectorGravityY = physicsGravityVectorGravityY;
        this.physicsGravityVectorGravityZ = physicsGravityVectorGravityZ;
        this.physicsInheritVelocity = physicsInheritVelocity;
        this.physicsResistance = physicsResistance;
        this.physicsVelocity = physicsVelocity;
        this.producerProducerX = producerProducerX;
        this.producerProducerY = producerProducerY;
        this.producerProducerZ = producerProducerZ;
        this.producerRadiusX = producerRadiusX;
        this.producerRadiusY = producerRadiusY;
        this.producerRadiusZ = producerRadiusZ;
    }

    /**
     * Creates options for `CreateParticleEmitter3DOptions` with positional values.
     */
    public CreateParticleEmitter3DOptions(Double birthRate, Double longevity, Double producerProducerX, Double producerProducerY, Double producerProducerZ, Double producerRadiusX, Double producerRadiusY, Double producerRadiusZ, Long physicsAnimation, Double physicsVelocity, Double physicsInheritVelocity, Double physicsGravity, Double physicsResistance, Double physicsExtra, Double physicsExtraAngle, Double physicsFloorFloorPosition, Long physicsFloorParticleVisibility, Boolean physicsFloorRenderAnimation, Long physicsFloorFloorAction, Double physicsFloorBounciness, Double physicsFloorRandomBounciness, Double physicsFloorBounceSpread, Double physicsDirectionAxisAxisX, Double physicsDirectionAxisAxisY, Double physicsDirectionAxisAxisZ, Double physicsGravityVectorGravityX, Double physicsGravityVectorGravityY, Double physicsGravityVectorGravityZ, Long particleParticleType, Integer particleTextureTextureLayer, Double particleTextureScatter, Long particleTextureTextureTime, Boolean particleTextureAlignToDirection, Double particleRotationSpeed, Double particleRotationInitial, Double particleRotationInitialVariation, Double particleRotationSpeedVariation, Long particleRotationAxis, Double particleBirthSize, Double particleDeathSize, Double particleSizeVariation, Double particleMaxOpacity, Long particleOpacityMap, Long particleColorMap, Color4 particleBirthColor, Color4 particleDeathColor, Color4 particleCustomColorMapColorAtBirth, Color4 particleCustomColorMapColorAt25, Color4 particleCustomColorMapColorAt50, Color4 particleCustomColorMapColorAt75, Color4 particleCustomColorMapColorAtDeath, Double particleVolumeShade, Long particleTransferMode, Double extrasEffectCameraDistance, Double extrasEffectCameraRotationX, Double extrasEffectCameraRotationY, Double extrasEffectCameraRotationZ, Double extrasEffectCameraFov, Long extrasDepthCueType, Double extrasDepthCueDistance, Color4 extrasDepthCueFogColor, Double extrasLightDirectionLightX, Double extrasLightDirectionLightY) {
        this.birthRate = birthRate;
        this.extrasCompositeWithOriginal = null;
        this.extrasDepthCueDistance = extrasDepthCueDistance;
        this.extrasDepthCueFogColor = extrasDepthCueFogColor;
        this.extrasDepthCueType = extrasDepthCueType;
        this.extrasEffectCameraDistance = extrasEffectCameraDistance;
        this.extrasEffectCameraFov = extrasEffectCameraFov;
        this.extrasEffectCameraRotationX = extrasEffectCameraRotationX;
        this.extrasEffectCameraRotationY = extrasEffectCameraRotationY;
        this.extrasEffectCameraRotationZ = extrasEffectCameraRotationZ;
        this.extrasHoldParticleRelease = null;
        this.extrasLightDirectionLightX = extrasLightDirectionLightX;
        this.extrasLightDirectionLightY = extrasLightDirectionLightY;
        this.extrasLightDirectionLightZ = null;
        this.extrasRandomSeed = null;
        this.longevity = longevity;
        this.particleBirthColor = particleBirthColor;
        this.particleBirthSize = particleBirthSize;
        this.particleColorMap = particleColorMap;
        this.particleCustomColorMapColorAt25 = particleCustomColorMapColorAt25;
        this.particleCustomColorMapColorAt50 = particleCustomColorMapColorAt50;
        this.particleCustomColorMapColorAt75 = particleCustomColorMapColorAt75;
        this.particleCustomColorMapColorAtBirth = particleCustomColorMapColorAtBirth;
        this.particleCustomColorMapColorAtDeath = particleCustomColorMapColorAtDeath;
        this.particleDeathColor = particleDeathColor;
        this.particleDeathSize = particleDeathSize;
        this.particleMaxOpacity = particleMaxOpacity;
        this.particleOpacityMap = particleOpacityMap;
        this.particleParticleType = particleParticleType;
        this.particleRotationAxis = particleRotationAxis;
        this.particleRotationInitial = particleRotationInitial;
        this.particleRotationInitialVariation = particleRotationInitialVariation;
        this.particleRotationSpeed = particleRotationSpeed;
        this.particleRotationSpeedVariation = particleRotationSpeedVariation;
        this.particleSizeVariation = particleSizeVariation;
        this.particleTextureAlignToDirection = particleTextureAlignToDirection;
        this.particleTextureScatter = particleTextureScatter;
        this.particleTextureTextureLayer = particleTextureTextureLayer;
        this.particleTextureTextureTime = particleTextureTextureTime;
        this.particleTransferMode = particleTransferMode;
        this.particleVolumeShade = particleVolumeShade;
        this.physicsAnimation = physicsAnimation;
        this.physicsDirectionAxisAxisX = physicsDirectionAxisAxisX;
        this.physicsDirectionAxisAxisY = physicsDirectionAxisAxisY;
        this.physicsDirectionAxisAxisZ = physicsDirectionAxisAxisZ;
        this.physicsExtra = physicsExtra;
        this.physicsExtraAngle = physicsExtraAngle;
        this.physicsFloorBounceSpread = physicsFloorBounceSpread;
        this.physicsFloorBounciness = physicsFloorBounciness;
        this.physicsFloorFloorAction = physicsFloorFloorAction;
        this.physicsFloorFloorPosition = physicsFloorFloorPosition;
        this.physicsFloorParticleVisibility = physicsFloorParticleVisibility;
        this.physicsFloorRandomBounciness = physicsFloorRandomBounciness;
        this.physicsFloorRenderAnimation = physicsFloorRenderAnimation;
        this.physicsGravity = physicsGravity;
        this.physicsGravityVectorGravityX = physicsGravityVectorGravityX;
        this.physicsGravityVectorGravityY = physicsGravityVectorGravityY;
        this.physicsGravityVectorGravityZ = physicsGravityVectorGravityZ;
        this.physicsInheritVelocity = physicsInheritVelocity;
        this.physicsResistance = physicsResistance;
        this.physicsVelocity = physicsVelocity;
        this.producerProducerX = producerProducerX;
        this.producerProducerY = producerProducerY;
        this.producerProducerZ = producerProducerZ;
        this.producerRadiusX = producerRadiusX;
        this.producerRadiusY = producerRadiusY;
        this.producerRadiusZ = producerRadiusZ;
    }

    /**
     * Creates options for `CreateParticleEmitter3DOptions` with positional values.
     */
    public CreateParticleEmitter3DOptions(Double birthRate, Double longevity, Double producerProducerX, Double producerProducerY, Double producerProducerZ, Double producerRadiusX, Double producerRadiusY, Double producerRadiusZ, Long physicsAnimation, Double physicsVelocity, Double physicsInheritVelocity, Double physicsGravity, Double physicsResistance, Double physicsExtra, Double physicsExtraAngle, Double physicsFloorFloorPosition, Long physicsFloorParticleVisibility, Boolean physicsFloorRenderAnimation, Long physicsFloorFloorAction, Double physicsFloorBounciness, Double physicsFloorRandomBounciness, Double physicsFloorBounceSpread, Double physicsDirectionAxisAxisX, Double physicsDirectionAxisAxisY, Double physicsDirectionAxisAxisZ, Double physicsGravityVectorGravityX, Double physicsGravityVectorGravityY, Double physicsGravityVectorGravityZ, Long particleParticleType, Integer particleTextureTextureLayer, Double particleTextureScatter, Long particleTextureTextureTime, Boolean particleTextureAlignToDirection, Double particleRotationSpeed, Double particleRotationInitial, Double particleRotationInitialVariation, Double particleRotationSpeedVariation, Long particleRotationAxis, Double particleBirthSize, Double particleDeathSize, Double particleSizeVariation, Double particleMaxOpacity, Long particleOpacityMap, Long particleColorMap, Color4 particleBirthColor, Color4 particleDeathColor, Color4 particleCustomColorMapColorAtBirth, Color4 particleCustomColorMapColorAt25, Color4 particleCustomColorMapColorAt50, Color4 particleCustomColorMapColorAt75, Color4 particleCustomColorMapColorAtDeath, Double particleVolumeShade, Long particleTransferMode, Double extrasEffectCameraDistance, Double extrasEffectCameraRotationX, Double extrasEffectCameraRotationY, Double extrasEffectCameraRotationZ, Double extrasEffectCameraFov, Long extrasDepthCueType, Double extrasDepthCueDistance, Color4 extrasDepthCueFogColor, Double extrasLightDirectionLightX, Double extrasLightDirectionLightY, Double extrasLightDirectionLightZ) {
        this.birthRate = birthRate;
        this.extrasCompositeWithOriginal = null;
        this.extrasDepthCueDistance = extrasDepthCueDistance;
        this.extrasDepthCueFogColor = extrasDepthCueFogColor;
        this.extrasDepthCueType = extrasDepthCueType;
        this.extrasEffectCameraDistance = extrasEffectCameraDistance;
        this.extrasEffectCameraFov = extrasEffectCameraFov;
        this.extrasEffectCameraRotationX = extrasEffectCameraRotationX;
        this.extrasEffectCameraRotationY = extrasEffectCameraRotationY;
        this.extrasEffectCameraRotationZ = extrasEffectCameraRotationZ;
        this.extrasHoldParticleRelease = null;
        this.extrasLightDirectionLightX = extrasLightDirectionLightX;
        this.extrasLightDirectionLightY = extrasLightDirectionLightY;
        this.extrasLightDirectionLightZ = extrasLightDirectionLightZ;
        this.extrasRandomSeed = null;
        this.longevity = longevity;
        this.particleBirthColor = particleBirthColor;
        this.particleBirthSize = particleBirthSize;
        this.particleColorMap = particleColorMap;
        this.particleCustomColorMapColorAt25 = particleCustomColorMapColorAt25;
        this.particleCustomColorMapColorAt50 = particleCustomColorMapColorAt50;
        this.particleCustomColorMapColorAt75 = particleCustomColorMapColorAt75;
        this.particleCustomColorMapColorAtBirth = particleCustomColorMapColorAtBirth;
        this.particleCustomColorMapColorAtDeath = particleCustomColorMapColorAtDeath;
        this.particleDeathColor = particleDeathColor;
        this.particleDeathSize = particleDeathSize;
        this.particleMaxOpacity = particleMaxOpacity;
        this.particleOpacityMap = particleOpacityMap;
        this.particleParticleType = particleParticleType;
        this.particleRotationAxis = particleRotationAxis;
        this.particleRotationInitial = particleRotationInitial;
        this.particleRotationInitialVariation = particleRotationInitialVariation;
        this.particleRotationSpeed = particleRotationSpeed;
        this.particleRotationSpeedVariation = particleRotationSpeedVariation;
        this.particleSizeVariation = particleSizeVariation;
        this.particleTextureAlignToDirection = particleTextureAlignToDirection;
        this.particleTextureScatter = particleTextureScatter;
        this.particleTextureTextureLayer = particleTextureTextureLayer;
        this.particleTextureTextureTime = particleTextureTextureTime;
        this.particleTransferMode = particleTransferMode;
        this.particleVolumeShade = particleVolumeShade;
        this.physicsAnimation = physicsAnimation;
        this.physicsDirectionAxisAxisX = physicsDirectionAxisAxisX;
        this.physicsDirectionAxisAxisY = physicsDirectionAxisAxisY;
        this.physicsDirectionAxisAxisZ = physicsDirectionAxisAxisZ;
        this.physicsExtra = physicsExtra;
        this.physicsExtraAngle = physicsExtraAngle;
        this.physicsFloorBounceSpread = physicsFloorBounceSpread;
        this.physicsFloorBounciness = physicsFloorBounciness;
        this.physicsFloorFloorAction = physicsFloorFloorAction;
        this.physicsFloorFloorPosition = physicsFloorFloorPosition;
        this.physicsFloorParticleVisibility = physicsFloorParticleVisibility;
        this.physicsFloorRandomBounciness = physicsFloorRandomBounciness;
        this.physicsFloorRenderAnimation = physicsFloorRenderAnimation;
        this.physicsGravity = physicsGravity;
        this.physicsGravityVectorGravityX = physicsGravityVectorGravityX;
        this.physicsGravityVectorGravityY = physicsGravityVectorGravityY;
        this.physicsGravityVectorGravityZ = physicsGravityVectorGravityZ;
        this.physicsInheritVelocity = physicsInheritVelocity;
        this.physicsResistance = physicsResistance;
        this.physicsVelocity = physicsVelocity;
        this.producerProducerX = producerProducerX;
        this.producerProducerY = producerProducerY;
        this.producerProducerZ = producerProducerZ;
        this.producerRadiusX = producerRadiusX;
        this.producerRadiusY = producerRadiusY;
        this.producerRadiusZ = producerRadiusZ;
    }

    /**
     * Creates options for `CreateParticleEmitter3DOptions` with positional values.
     */
    public CreateParticleEmitter3DOptions(Double birthRate, Double longevity, Double producerProducerX, Double producerProducerY, Double producerProducerZ, Double producerRadiusX, Double producerRadiusY, Double producerRadiusZ, Long physicsAnimation, Double physicsVelocity, Double physicsInheritVelocity, Double physicsGravity, Double physicsResistance, Double physicsExtra, Double physicsExtraAngle, Double physicsFloorFloorPosition, Long physicsFloorParticleVisibility, Boolean physicsFloorRenderAnimation, Long physicsFloorFloorAction, Double physicsFloorBounciness, Double physicsFloorRandomBounciness, Double physicsFloorBounceSpread, Double physicsDirectionAxisAxisX, Double physicsDirectionAxisAxisY, Double physicsDirectionAxisAxisZ, Double physicsGravityVectorGravityX, Double physicsGravityVectorGravityY, Double physicsGravityVectorGravityZ, Long particleParticleType, Integer particleTextureTextureLayer, Double particleTextureScatter, Long particleTextureTextureTime, Boolean particleTextureAlignToDirection, Double particleRotationSpeed, Double particleRotationInitial, Double particleRotationInitialVariation, Double particleRotationSpeedVariation, Long particleRotationAxis, Double particleBirthSize, Double particleDeathSize, Double particleSizeVariation, Double particleMaxOpacity, Long particleOpacityMap, Long particleColorMap, Color4 particleBirthColor, Color4 particleDeathColor, Color4 particleCustomColorMapColorAtBirth, Color4 particleCustomColorMapColorAt25, Color4 particleCustomColorMapColorAt50, Color4 particleCustomColorMapColorAt75, Color4 particleCustomColorMapColorAtDeath, Double particleVolumeShade, Long particleTransferMode, Double extrasEffectCameraDistance, Double extrasEffectCameraRotationX, Double extrasEffectCameraRotationY, Double extrasEffectCameraRotationZ, Double extrasEffectCameraFov, Long extrasDepthCueType, Double extrasDepthCueDistance, Color4 extrasDepthCueFogColor, Double extrasLightDirectionLightX, Double extrasLightDirectionLightY, Double extrasLightDirectionLightZ, Boolean extrasHoldParticleRelease) {
        this.birthRate = birthRate;
        this.extrasCompositeWithOriginal = null;
        this.extrasDepthCueDistance = extrasDepthCueDistance;
        this.extrasDepthCueFogColor = extrasDepthCueFogColor;
        this.extrasDepthCueType = extrasDepthCueType;
        this.extrasEffectCameraDistance = extrasEffectCameraDistance;
        this.extrasEffectCameraFov = extrasEffectCameraFov;
        this.extrasEffectCameraRotationX = extrasEffectCameraRotationX;
        this.extrasEffectCameraRotationY = extrasEffectCameraRotationY;
        this.extrasEffectCameraRotationZ = extrasEffectCameraRotationZ;
        this.extrasHoldParticleRelease = extrasHoldParticleRelease;
        this.extrasLightDirectionLightX = extrasLightDirectionLightX;
        this.extrasLightDirectionLightY = extrasLightDirectionLightY;
        this.extrasLightDirectionLightZ = extrasLightDirectionLightZ;
        this.extrasRandomSeed = null;
        this.longevity = longevity;
        this.particleBirthColor = particleBirthColor;
        this.particleBirthSize = particleBirthSize;
        this.particleColorMap = particleColorMap;
        this.particleCustomColorMapColorAt25 = particleCustomColorMapColorAt25;
        this.particleCustomColorMapColorAt50 = particleCustomColorMapColorAt50;
        this.particleCustomColorMapColorAt75 = particleCustomColorMapColorAt75;
        this.particleCustomColorMapColorAtBirth = particleCustomColorMapColorAtBirth;
        this.particleCustomColorMapColorAtDeath = particleCustomColorMapColorAtDeath;
        this.particleDeathColor = particleDeathColor;
        this.particleDeathSize = particleDeathSize;
        this.particleMaxOpacity = particleMaxOpacity;
        this.particleOpacityMap = particleOpacityMap;
        this.particleParticleType = particleParticleType;
        this.particleRotationAxis = particleRotationAxis;
        this.particleRotationInitial = particleRotationInitial;
        this.particleRotationInitialVariation = particleRotationInitialVariation;
        this.particleRotationSpeed = particleRotationSpeed;
        this.particleRotationSpeedVariation = particleRotationSpeedVariation;
        this.particleSizeVariation = particleSizeVariation;
        this.particleTextureAlignToDirection = particleTextureAlignToDirection;
        this.particleTextureScatter = particleTextureScatter;
        this.particleTextureTextureLayer = particleTextureTextureLayer;
        this.particleTextureTextureTime = particleTextureTextureTime;
        this.particleTransferMode = particleTransferMode;
        this.particleVolumeShade = particleVolumeShade;
        this.physicsAnimation = physicsAnimation;
        this.physicsDirectionAxisAxisX = physicsDirectionAxisAxisX;
        this.physicsDirectionAxisAxisY = physicsDirectionAxisAxisY;
        this.physicsDirectionAxisAxisZ = physicsDirectionAxisAxisZ;
        this.physicsExtra = physicsExtra;
        this.physicsExtraAngle = physicsExtraAngle;
        this.physicsFloorBounceSpread = physicsFloorBounceSpread;
        this.physicsFloorBounciness = physicsFloorBounciness;
        this.physicsFloorFloorAction = physicsFloorFloorAction;
        this.physicsFloorFloorPosition = physicsFloorFloorPosition;
        this.physicsFloorParticleVisibility = physicsFloorParticleVisibility;
        this.physicsFloorRandomBounciness = physicsFloorRandomBounciness;
        this.physicsFloorRenderAnimation = physicsFloorRenderAnimation;
        this.physicsGravity = physicsGravity;
        this.physicsGravityVectorGravityX = physicsGravityVectorGravityX;
        this.physicsGravityVectorGravityY = physicsGravityVectorGravityY;
        this.physicsGravityVectorGravityZ = physicsGravityVectorGravityZ;
        this.physicsInheritVelocity = physicsInheritVelocity;
        this.physicsResistance = physicsResistance;
        this.physicsVelocity = physicsVelocity;
        this.producerProducerX = producerProducerX;
        this.producerProducerY = producerProducerY;
        this.producerProducerZ = producerProducerZ;
        this.producerRadiusX = producerRadiusX;
        this.producerRadiusY = producerRadiusY;
        this.producerRadiusZ = producerRadiusZ;
    }

    /**
     * Creates options for `CreateParticleEmitter3DOptions` with positional values.
     */
    public CreateParticleEmitter3DOptions(Double birthRate, Double longevity, Double producerProducerX, Double producerProducerY, Double producerProducerZ, Double producerRadiusX, Double producerRadiusY, Double producerRadiusZ, Long physicsAnimation, Double physicsVelocity, Double physicsInheritVelocity, Double physicsGravity, Double physicsResistance, Double physicsExtra, Double physicsExtraAngle, Double physicsFloorFloorPosition, Long physicsFloorParticleVisibility, Boolean physicsFloorRenderAnimation, Long physicsFloorFloorAction, Double physicsFloorBounciness, Double physicsFloorRandomBounciness, Double physicsFloorBounceSpread, Double physicsDirectionAxisAxisX, Double physicsDirectionAxisAxisY, Double physicsDirectionAxisAxisZ, Double physicsGravityVectorGravityX, Double physicsGravityVectorGravityY, Double physicsGravityVectorGravityZ, Long particleParticleType, Integer particleTextureTextureLayer, Double particleTextureScatter, Long particleTextureTextureTime, Boolean particleTextureAlignToDirection, Double particleRotationSpeed, Double particleRotationInitial, Double particleRotationInitialVariation, Double particleRotationSpeedVariation, Long particleRotationAxis, Double particleBirthSize, Double particleDeathSize, Double particleSizeVariation, Double particleMaxOpacity, Long particleOpacityMap, Long particleColorMap, Color4 particleBirthColor, Color4 particleDeathColor, Color4 particleCustomColorMapColorAtBirth, Color4 particleCustomColorMapColorAt25, Color4 particleCustomColorMapColorAt50, Color4 particleCustomColorMapColorAt75, Color4 particleCustomColorMapColorAtDeath, Double particleVolumeShade, Long particleTransferMode, Double extrasEffectCameraDistance, Double extrasEffectCameraRotationX, Double extrasEffectCameraRotationY, Double extrasEffectCameraRotationZ, Double extrasEffectCameraFov, Long extrasDepthCueType, Double extrasDepthCueDistance, Color4 extrasDepthCueFogColor, Double extrasLightDirectionLightX, Double extrasLightDirectionLightY, Double extrasLightDirectionLightZ, Boolean extrasHoldParticleRelease, Boolean extrasCompositeWithOriginal) {
        this.birthRate = birthRate;
        this.extrasCompositeWithOriginal = extrasCompositeWithOriginal;
        this.extrasDepthCueDistance = extrasDepthCueDistance;
        this.extrasDepthCueFogColor = extrasDepthCueFogColor;
        this.extrasDepthCueType = extrasDepthCueType;
        this.extrasEffectCameraDistance = extrasEffectCameraDistance;
        this.extrasEffectCameraFov = extrasEffectCameraFov;
        this.extrasEffectCameraRotationX = extrasEffectCameraRotationX;
        this.extrasEffectCameraRotationY = extrasEffectCameraRotationY;
        this.extrasEffectCameraRotationZ = extrasEffectCameraRotationZ;
        this.extrasHoldParticleRelease = extrasHoldParticleRelease;
        this.extrasLightDirectionLightX = extrasLightDirectionLightX;
        this.extrasLightDirectionLightY = extrasLightDirectionLightY;
        this.extrasLightDirectionLightZ = extrasLightDirectionLightZ;
        this.extrasRandomSeed = null;
        this.longevity = longevity;
        this.particleBirthColor = particleBirthColor;
        this.particleBirthSize = particleBirthSize;
        this.particleColorMap = particleColorMap;
        this.particleCustomColorMapColorAt25 = particleCustomColorMapColorAt25;
        this.particleCustomColorMapColorAt50 = particleCustomColorMapColorAt50;
        this.particleCustomColorMapColorAt75 = particleCustomColorMapColorAt75;
        this.particleCustomColorMapColorAtBirth = particleCustomColorMapColorAtBirth;
        this.particleCustomColorMapColorAtDeath = particleCustomColorMapColorAtDeath;
        this.particleDeathColor = particleDeathColor;
        this.particleDeathSize = particleDeathSize;
        this.particleMaxOpacity = particleMaxOpacity;
        this.particleOpacityMap = particleOpacityMap;
        this.particleParticleType = particleParticleType;
        this.particleRotationAxis = particleRotationAxis;
        this.particleRotationInitial = particleRotationInitial;
        this.particleRotationInitialVariation = particleRotationInitialVariation;
        this.particleRotationSpeed = particleRotationSpeed;
        this.particleRotationSpeedVariation = particleRotationSpeedVariation;
        this.particleSizeVariation = particleSizeVariation;
        this.particleTextureAlignToDirection = particleTextureAlignToDirection;
        this.particleTextureScatter = particleTextureScatter;
        this.particleTextureTextureLayer = particleTextureTextureLayer;
        this.particleTextureTextureTime = particleTextureTextureTime;
        this.particleTransferMode = particleTransferMode;
        this.particleVolumeShade = particleVolumeShade;
        this.physicsAnimation = physicsAnimation;
        this.physicsDirectionAxisAxisX = physicsDirectionAxisAxisX;
        this.physicsDirectionAxisAxisY = physicsDirectionAxisAxisY;
        this.physicsDirectionAxisAxisZ = physicsDirectionAxisAxisZ;
        this.physicsExtra = physicsExtra;
        this.physicsExtraAngle = physicsExtraAngle;
        this.physicsFloorBounceSpread = physicsFloorBounceSpread;
        this.physicsFloorBounciness = physicsFloorBounciness;
        this.physicsFloorFloorAction = physicsFloorFloorAction;
        this.physicsFloorFloorPosition = physicsFloorFloorPosition;
        this.physicsFloorParticleVisibility = physicsFloorParticleVisibility;
        this.physicsFloorRandomBounciness = physicsFloorRandomBounciness;
        this.physicsFloorRenderAnimation = physicsFloorRenderAnimation;
        this.physicsGravity = physicsGravity;
        this.physicsGravityVectorGravityX = physicsGravityVectorGravityX;
        this.physicsGravityVectorGravityY = physicsGravityVectorGravityY;
        this.physicsGravityVectorGravityZ = physicsGravityVectorGravityZ;
        this.physicsInheritVelocity = physicsInheritVelocity;
        this.physicsResistance = physicsResistance;
        this.physicsVelocity = physicsVelocity;
        this.producerProducerX = producerProducerX;
        this.producerProducerY = producerProducerY;
        this.producerProducerZ = producerProducerZ;
        this.producerRadiusX = producerRadiusX;
        this.producerRadiusY = producerRadiusY;
        this.producerRadiusZ = producerRadiusZ;
    }

    /**
     * Creates options for `CreateParticleEmitter3DOptions` with positional values.
     */
    public CreateParticleEmitter3DOptions(Double birthRate, Double longevity, Double producerProducerX, Double producerProducerY, Double producerProducerZ, Double producerRadiusX, Double producerRadiusY, Double producerRadiusZ, Long physicsAnimation, Double physicsVelocity, Double physicsInheritVelocity, Double physicsGravity, Double physicsResistance, Double physicsExtra, Double physicsExtraAngle, Double physicsFloorFloorPosition, Long physicsFloorParticleVisibility, Boolean physicsFloorRenderAnimation, Long physicsFloorFloorAction, Double physicsFloorBounciness, Double physicsFloorRandomBounciness, Double physicsFloorBounceSpread, Double physicsDirectionAxisAxisX, Double physicsDirectionAxisAxisY, Double physicsDirectionAxisAxisZ, Double physicsGravityVectorGravityX, Double physicsGravityVectorGravityY, Double physicsGravityVectorGravityZ, Long particleParticleType, Integer particleTextureTextureLayer, Double particleTextureScatter, Long particleTextureTextureTime, Boolean particleTextureAlignToDirection, Double particleRotationSpeed, Double particleRotationInitial, Double particleRotationInitialVariation, Double particleRotationSpeedVariation, Long particleRotationAxis, Double particleBirthSize, Double particleDeathSize, Double particleSizeVariation, Double particleMaxOpacity, Long particleOpacityMap, Long particleColorMap, Color4 particleBirthColor, Color4 particleDeathColor, Color4 particleCustomColorMapColorAtBirth, Color4 particleCustomColorMapColorAt25, Color4 particleCustomColorMapColorAt50, Color4 particleCustomColorMapColorAt75, Color4 particleCustomColorMapColorAtDeath, Double particleVolumeShade, Long particleTransferMode, Double extrasEffectCameraDistance, Double extrasEffectCameraRotationX, Double extrasEffectCameraRotationY, Double extrasEffectCameraRotationZ, Double extrasEffectCameraFov, Long extrasDepthCueType, Double extrasDepthCueDistance, Color4 extrasDepthCueFogColor, Double extrasLightDirectionLightX, Double extrasLightDirectionLightY, Double extrasLightDirectionLightZ, Boolean extrasHoldParticleRelease, Boolean extrasCompositeWithOriginal, Double extrasRandomSeed) {
        this.birthRate = birthRate;
        this.extrasCompositeWithOriginal = extrasCompositeWithOriginal;
        this.extrasDepthCueDistance = extrasDepthCueDistance;
        this.extrasDepthCueFogColor = extrasDepthCueFogColor;
        this.extrasDepthCueType = extrasDepthCueType;
        this.extrasEffectCameraDistance = extrasEffectCameraDistance;
        this.extrasEffectCameraFov = extrasEffectCameraFov;
        this.extrasEffectCameraRotationX = extrasEffectCameraRotationX;
        this.extrasEffectCameraRotationY = extrasEffectCameraRotationY;
        this.extrasEffectCameraRotationZ = extrasEffectCameraRotationZ;
        this.extrasHoldParticleRelease = extrasHoldParticleRelease;
        this.extrasLightDirectionLightX = extrasLightDirectionLightX;
        this.extrasLightDirectionLightY = extrasLightDirectionLightY;
        this.extrasLightDirectionLightZ = extrasLightDirectionLightZ;
        this.extrasRandomSeed = extrasRandomSeed;
        this.longevity = longevity;
        this.particleBirthColor = particleBirthColor;
        this.particleBirthSize = particleBirthSize;
        this.particleColorMap = particleColorMap;
        this.particleCustomColorMapColorAt25 = particleCustomColorMapColorAt25;
        this.particleCustomColorMapColorAt50 = particleCustomColorMapColorAt50;
        this.particleCustomColorMapColorAt75 = particleCustomColorMapColorAt75;
        this.particleCustomColorMapColorAtBirth = particleCustomColorMapColorAtBirth;
        this.particleCustomColorMapColorAtDeath = particleCustomColorMapColorAtDeath;
        this.particleDeathColor = particleDeathColor;
        this.particleDeathSize = particleDeathSize;
        this.particleMaxOpacity = particleMaxOpacity;
        this.particleOpacityMap = particleOpacityMap;
        this.particleParticleType = particleParticleType;
        this.particleRotationAxis = particleRotationAxis;
        this.particleRotationInitial = particleRotationInitial;
        this.particleRotationInitialVariation = particleRotationInitialVariation;
        this.particleRotationSpeed = particleRotationSpeed;
        this.particleRotationSpeedVariation = particleRotationSpeedVariation;
        this.particleSizeVariation = particleSizeVariation;
        this.particleTextureAlignToDirection = particleTextureAlignToDirection;
        this.particleTextureScatter = particleTextureScatter;
        this.particleTextureTextureLayer = particleTextureTextureLayer;
        this.particleTextureTextureTime = particleTextureTextureTime;
        this.particleTransferMode = particleTransferMode;
        this.particleVolumeShade = particleVolumeShade;
        this.physicsAnimation = physicsAnimation;
        this.physicsDirectionAxisAxisX = physicsDirectionAxisAxisX;
        this.physicsDirectionAxisAxisY = physicsDirectionAxisAxisY;
        this.physicsDirectionAxisAxisZ = physicsDirectionAxisAxisZ;
        this.physicsExtra = physicsExtra;
        this.physicsExtraAngle = physicsExtraAngle;
        this.physicsFloorBounceSpread = physicsFloorBounceSpread;
        this.physicsFloorBounciness = physicsFloorBounciness;
        this.physicsFloorFloorAction = physicsFloorFloorAction;
        this.physicsFloorFloorPosition = physicsFloorFloorPosition;
        this.physicsFloorParticleVisibility = physicsFloorParticleVisibility;
        this.physicsFloorRandomBounciness = physicsFloorRandomBounciness;
        this.physicsFloorRenderAnimation = physicsFloorRenderAnimation;
        this.physicsGravity = physicsGravity;
        this.physicsGravityVectorGravityX = physicsGravityVectorGravityX;
        this.physicsGravityVectorGravityY = physicsGravityVectorGravityY;
        this.physicsGravityVectorGravityZ = physicsGravityVectorGravityZ;
        this.physicsInheritVelocity = physicsInheritVelocity;
        this.physicsResistance = physicsResistance;
        this.physicsVelocity = physicsVelocity;
        this.producerProducerX = producerProducerX;
        this.producerProducerY = producerProducerY;
        this.producerProducerZ = producerProducerZ;
        this.producerRadiusX = producerRadiusX;
        this.producerRadiusY = producerRadiusY;
        this.producerRadiusZ = producerRadiusZ;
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
     * Builder for {@link CreateParticleEmitter3DOptions}.
     */
    public static final class Builder {
        private Double birthRate;
        private Boolean extrasCompositeWithOriginal;
        private Double extrasDepthCueDistance;
        private Color4 extrasDepthCueFogColor;
        private Long extrasDepthCueType;
        private Double extrasEffectCameraDistance;
        private Double extrasEffectCameraFov;
        private Double extrasEffectCameraRotationX;
        private Double extrasEffectCameraRotationY;
        private Double extrasEffectCameraRotationZ;
        private Boolean extrasHoldParticleRelease;
        private Double extrasLightDirectionLightX;
        private Double extrasLightDirectionLightY;
        private Double extrasLightDirectionLightZ;
        private Double extrasRandomSeed;
        private Double longevity;
        private Color4 particleBirthColor;
        private Double particleBirthSize;
        private Long particleColorMap;
        private Color4 particleCustomColorMapColorAt25;
        private Color4 particleCustomColorMapColorAt50;
        private Color4 particleCustomColorMapColorAt75;
        private Color4 particleCustomColorMapColorAtBirth;
        private Color4 particleCustomColorMapColorAtDeath;
        private Color4 particleDeathColor;
        private Double particleDeathSize;
        private Double particleMaxOpacity;
        private Long particleOpacityMap;
        private Long particleParticleType;
        private Long particleRotationAxis;
        private Double particleRotationInitial;
        private Double particleRotationInitialVariation;
        private Double particleRotationSpeed;
        private Double particleRotationSpeedVariation;
        private Double particleSizeVariation;
        private Boolean particleTextureAlignToDirection;
        private Double particleTextureScatter;
        private Integer particleTextureTextureLayer;
        private Long particleTextureTextureTime;
        private Long particleTransferMode;
        private Double particleVolumeShade;
        private Long physicsAnimation;
        private Double physicsDirectionAxisAxisX;
        private Double physicsDirectionAxisAxisY;
        private Double physicsDirectionAxisAxisZ;
        private Double physicsExtra;
        private Double physicsExtraAngle;
        private Double physicsFloorBounceSpread;
        private Double physicsFloorBounciness;
        private Long physicsFloorFloorAction;
        private Double physicsFloorFloorPosition;
        private Long physicsFloorParticleVisibility;
        private Double physicsFloorRandomBounciness;
        private Boolean physicsFloorRenderAnimation;
        private Double physicsGravity;
        private Double physicsGravityVectorGravityX;
        private Double physicsGravityVectorGravityY;
        private Double physicsGravityVectorGravityZ;
        private Double physicsInheritVelocity;
        private Double physicsResistance;
        private Double physicsVelocity;
        private Double producerProducerX;
        private Double producerProducerY;
        private Double producerProducerZ;
        private Double producerRadiusX;
        private Double producerRadiusY;
        private Double producerRadiusZ;

        /**
         * Birth Rate [range 0..100].
         */
        public Builder birthRate(Double value) {
            this.birthRate = value;
            return this;
        }

        /**
         * Composite With Original.
         */
        public Builder extrasCompositeWithOriginal(Boolean value) {
            this.extrasCompositeWithOriginal = value;
            return this;
        }

        /**
         * Distance [range 0.01..100].
         */
        public Builder extrasDepthCueDistance(Double value) {
            this.extrasDepthCueDistance = value;
            return this;
        }

        /**
         * Fog Color.
         */
        public Builder extrasDepthCueFogColor(Color4 value) {
            this.extrasDepthCueFogColor = value;
            return this;
        }

        /**
         * Type (0: None, 1: Fade, 2: Fog).
         */
        public Builder extrasDepthCueType(Long value) {
            this.extrasDepthCueType = value;
            return this;
        }

        /**
         * Distance [range 0..100].
         */
        public Builder extrasEffectCameraDistance(Double value) {
            this.extrasEffectCameraDistance = value;
            return this;
        }

        /**
         * FOV [range 1..179].
         */
        public Builder extrasEffectCameraFov(Double value) {
            this.extrasEffectCameraFov = value;
            return this;
        }

        /**
         * Rotation X.
         */
        public Builder extrasEffectCameraRotationX(Double value) {
            this.extrasEffectCameraRotationX = value;
            return this;
        }

        /**
         * Rotation Y.
         */
        public Builder extrasEffectCameraRotationY(Double value) {
            this.extrasEffectCameraRotationY = value;
            return this;
        }

        /**
         * Rotation Z.
         */
        public Builder extrasEffectCameraRotationZ(Double value) {
            this.extrasEffectCameraRotationZ = value;
            return this;
        }

        /**
         * Hold Particle Release.
         */
        public Builder extrasHoldParticleRelease(Boolean value) {
            this.extrasHoldParticleRelease = value;
            return this;
        }

        /**
         * Light X [range -1..1].
         */
        public Builder extrasLightDirectionLightX(Double value) {
            this.extrasLightDirectionLightX = value;
            return this;
        }

        /**
         * Light Y [range -1..1].
         */
        public Builder extrasLightDirectionLightY(Double value) {
            this.extrasLightDirectionLightY = value;
            return this;
        }

        /**
         * Light Z [range -1..1].
         */
        public Builder extrasLightDirectionLightZ(Double value) {
            this.extrasLightDirectionLightZ = value;
            return this;
        }

        /**
         * Random Seed [range 0..10000].
         */
        public Builder extrasRandomSeed(Double value) {
            this.extrasRandomSeed = value;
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
         * Birth Size [range 0..10].
         */
        public Builder particleBirthSize(Double value) {
            this.particleBirthSize = value;
            return this;
        }

        /**
         * Color Map (0: Birth to Death, 1: Custom).
         */
        public Builder particleColorMap(Long value) {
            this.particleColorMap = value;
            return this;
        }

        /**
         * Color At 25%.
         */
        public Builder particleCustomColorMapColorAt25(Color4 value) {
            this.particleCustomColorMapColorAt25 = value;
            return this;
        }

        /**
         * Color At 50%.
         */
        public Builder particleCustomColorMapColorAt50(Color4 value) {
            this.particleCustomColorMapColorAt50 = value;
            return this;
        }

        /**
         * Color At 75%.
         */
        public Builder particleCustomColorMapColorAt75(Color4 value) {
            this.particleCustomColorMapColorAt75 = value;
            return this;
        }

        /**
         * Color At Birth.
         */
        public Builder particleCustomColorMapColorAtBirth(Color4 value) {
            this.particleCustomColorMapColorAtBirth = value;
            return this;
        }

        /**
         * Color At Death.
         */
        public Builder particleCustomColorMapColorAtDeath(Color4 value) {
            this.particleCustomColorMapColorAtDeath = value;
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
         * Death Size [range 0..10].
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
         * Rotation Axis (0: Z Axis, 1: X Axis, 2: Y Axis, 3: Random Axis).
         */
        public Builder particleRotationAxis(Long value) {
            this.particleRotationAxis = value;
            return this;
        }

        /**
         * Initial Rotation.
         */
        public Builder particleRotationInitial(Double value) {
            this.particleRotationInitial = value;
            return this;
        }

        /**
         * Random Initial Rotation [range 0..360].
         */
        public Builder particleRotationInitialVariation(Double value) {
            this.particleRotationInitialVariation = value;
            return this;
        }

        /**
         * Rotation Speed (°/s) [range -3600..3600].
         */
        public Builder particleRotationSpeed(Double value) {
            this.particleRotationSpeed = value;
            return this;
        }

        /**
         * Random Rotation Speed [range 0..100].
         */
        public Builder particleRotationSpeedVariation(Double value) {
            this.particleRotationSpeedVariation = value;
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
         * Align To Direction.
         */
        public Builder particleTextureAlignToDirection(Boolean value) {
            this.particleTextureAlignToDirection = value;
            return this;
        }

        /**
         * Scatter [range 0..100].
         */
        public Builder particleTextureScatter(Double value) {
            this.particleTextureScatter = value;
            return this;
        }

        /**
         * Texture Layer.
         */
        public Builder particleTextureTextureLayer(Integer value) {
            this.particleTextureTextureLayer = value;
            return this;
        }

        /**
         * Texture Time (0: Current, 1: Birth).
         */
        public Builder particleTextureTextureTime(Long value) {
            this.particleTextureTextureTime = value;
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
         * Volume Shade (approx.) [range 0..100].
         */
        public Builder particleVolumeShade(Double value) {
            this.particleVolumeShade = value;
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
         * Axis X [range -1..1].
         */
        public Builder physicsDirectionAxisAxisX(Double value) {
            this.physicsDirectionAxisAxisX = value;
            return this;
        }

        /**
         * Axis Y [range -1..1].
         */
        public Builder physicsDirectionAxisAxisY(Double value) {
            this.physicsDirectionAxisAxisY = value;
            return this;
        }

        /**
         * Axis Z [range -1..1].
         */
        public Builder physicsDirectionAxisAxisZ(Double value) {
            this.physicsDirectionAxisAxisZ = value;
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
         * Extra Angle.
         */
        public Builder physicsExtraAngle(Double value) {
            this.physicsExtraAngle = value;
            return this;
        }

        /**
         * Bounce Spread [range 0..100].
         */
        public Builder physicsFloorBounceSpread(Double value) {
            this.physicsFloorBounceSpread = value;
            return this;
        }

        /**
         * Bounciness [range 0..200].
         */
        public Builder physicsFloorBounciness(Double value) {
            this.physicsFloorBounciness = value;
            return this;
        }

        /**
         * Floor Action (0: None, 1: Bounce, 2: Stick).
         */
        public Builder physicsFloorFloorAction(Long value) {
            this.physicsFloorFloorAction = value;
            return this;
        }

        /**
         * Floor Position [range -10..10].
         */
        public Builder physicsFloorFloorPosition(Double value) {
            this.physicsFloorFloorPosition = value;
            return this;
        }

        /**
         * Particle Visibility (0: All, 1: Above Floor, 2: Below Floor).
         */
        public Builder physicsFloorParticleVisibility(Long value) {
            this.physicsFloorParticleVisibility = value;
            return this;
        }

        /**
         * Random Bounciness [range 0..100].
         */
        public Builder physicsFloorRandomBounciness(Double value) {
            this.physicsFloorRandomBounciness = value;
            return this;
        }

        /**
         * Render Animation.
         */
        public Builder physicsFloorRenderAnimation(Boolean value) {
            this.physicsFloorRenderAnimation = value;
            return this;
        }

        /**
         * Gravity [range -10..10].
         */
        public Builder physicsGravity(Double value) {
            this.physicsGravity = value;
            return this;
        }

        /**
         * Gravity X [range -1..1].
         */
        public Builder physicsGravityVectorGravityX(Double value) {
            this.physicsGravityVectorGravityX = value;
            return this;
        }

        /**
         * Gravity Y [range -1..1].
         */
        public Builder physicsGravityVectorGravityY(Double value) {
            this.physicsGravityVectorGravityY = value;
            return this;
        }

        /**
         * Gravity Z [range -1..1].
         */
        public Builder physicsGravityVectorGravityZ(Double value) {
            this.physicsGravityVectorGravityZ = value;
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
         * Velocity [range -10..10].
         */
        public Builder physicsVelocity(Double value) {
            this.physicsVelocity = value;
            return this;
        }

        /**
         * Position X [range -10..10].
         */
        public Builder producerProducerX(Double value) {
            this.producerProducerX = value;
            return this;
        }

        /**
         * Position Y [range -10..10].
         */
        public Builder producerProducerY(Double value) {
            this.producerProducerY = value;
            return this;
        }

        /**
         * Position Z [range -10..10].
         */
        public Builder producerProducerZ(Double value) {
            this.producerProducerZ = value;
            return this;
        }

        /**
         * Radius X [range 0..10].
         */
        public Builder producerRadiusX(Double value) {
            this.producerRadiusX = value;
            return this;
        }

        /**
         * Radius Y [range 0..10].
         */
        public Builder producerRadiusY(Double value) {
            this.producerRadiusY = value;
            return this;
        }

        /**
         * Radius Z [range 0..10].
         */
        public Builder producerRadiusZ(Double value) {
            this.producerRadiusZ = value;
            return this;
        }

        /**
         * Builds the options.
         *
         * @return the built options
         */
        public CreateParticleEmitter3DOptions build() {
            return new CreateParticleEmitter3DOptions(this);
        }
    }
}
