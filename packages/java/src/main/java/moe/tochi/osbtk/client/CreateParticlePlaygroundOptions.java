package moe.tochi.osbtk.client;

import moe.tochi.osbtk.model.Color4;
import moe.tochi.osbtk.model.Vector2;
import java.util.List;
import java.util.Map;

/**
 * Request to create the `Particle Playground` Simulation effect.
 */
public final class CreateParticlePlaygroundOptions {
    /**
     * Direction.
     */
    public final Double cannonBarrelAngle;
    /**
     * Barrel Radius [range -1000..1000].
     */
    public final Double cannonBarrelRadius;
    /**
     * Color.
     */
    public final Color4 cannonCannonColor;
    /**
     * Particle Radius [range 0..500].
     */
    public final Double cannonCannonParticleRadius;
    /**
     * Position.
     */
    public final Vector2 cannonCannonPosition;
    /**
     * Direction Random Spread [range 0..3600].
     */
    public final Double cannonDirectionRandomSpread;
    /**
     * Particles Per Second [range 0..5000].
     */
    public final Double cannonParticlesPerSecond;
    /**
     * Velocity [range 0..10000].
     */
    public final Double cannonVelocity;
    /**
     * Velocity Random Spread [range 0..5000].
     */
    public final Double cannonVelocityRandomSpread;
    /**
     * Age Feather [range 0..1000].
     */
    public final Double ephemeralPropertyMapperAffectsAgeFeather;
    /**
     * Characters.
     */
    public final String ephemeralPropertyMapperAffectsCharacters;
    /**
     * Older/Younger than [range -1000..1000].
     */
    public final Double ephemeralPropertyMapperAffectsOlderYoungerThan;
    /**
     * Particles From (0: All, 1: Cannon, 2: Grid, 3: Layer Exploder, 4: Particle Exploder, 5: Grid & Layer Exploder, 6: Cannon & Grid, 7: Cannon & Particle Exploder).
     */
    public final Long ephemeralPropertyMapperAffectsParticlesFrom;
    /**
     * Selection Map.
     */
    public final Integer ephemeralPropertyMapperAffectsSelectionMap;
    /**
     * Max [range -10000..10000].
     */
    public final Double ephemeralPropertyMapperBlueMax;
    /**
     * Min [range -10000..10000].
     */
    public final Double ephemeralPropertyMapperBlueMin;
    /**
     * Operator (0: Set, 1: Add, 2: Difference, 3: Subtract, 4: Multiply, 5: Min, 6: Max).
     */
    public final Long ephemeralPropertyMapperBlueOperator;
    /**
     * Max [range -10000..10000].
     */
    public final Double ephemeralPropertyMapperGreenMax;
    /**
     * Min [range -10000..10000].
     */
    public final Double ephemeralPropertyMapperGreenMin;
    /**
     * Operator (0: Set, 1: Add, 2: Difference, 3: Subtract, 4: Multiply, 5: Min, 6: Max).
     */
    public final Long ephemeralPropertyMapperGreenOperator;
    /**
     * Map Blue To (0: None, 1: Red, 2: Green, 3: Blue, 4: Kinetic Friction, 5: Static Friction, 6: Angle, 7: Angular Velocity, 8: Torque, 9: Scale, 10: X Scale, 11: Y Scale, 12: X, 13: Y, 14: Gradient Velocity, 15: X Speed, 16: Y Speed, 17: Gradient Force, 18: X Force, 19: Y Force, 20: Opacity, 21: Mass, 22: Lifespan, 23: Character, 24: Font Size, 25: Time Offset, 26: Scale Speed).
     */
    public final Long ephemeralPropertyMapperMapBlueTo;
    /**
     * Map Green To (0: None, 1: Red, 2: Green, 3: Blue, 4: Kinetic Friction, 5: Static Friction, 6: Angle, 7: Angular Velocity, 8: Torque, 9: Scale, 10: X Scale, 11: Y Scale, 12: X, 13: Y, 14: Gradient Velocity, 15: X Speed, 16: Y Speed, 17: Gradient Force, 18: X Force, 19: Y Force, 20: Opacity, 21: Mass, 22: Lifespan, 23: Character, 24: Font Size, 25: Time Offset, 26: Scale Speed).
     */
    public final Long ephemeralPropertyMapperMapGreenTo;
    /**
     * Map Red To (0: None, 1: Red, 2: Green, 3: Blue, 4: Kinetic Friction, 5: Static Friction, 6: Angle, 7: Angular Velocity, 8: Torque, 9: Scale, 10: X Scale, 11: Y Scale, 12: X, 13: Y, 14: Gradient Velocity, 15: X Speed, 16: Y Speed, 17: Gradient Force, 18: X Force, 19: Y Force, 20: Opacity, 21: Mass, 22: Lifespan, 23: Character, 24: Font Size, 25: Time Offset, 26: Scale Speed).
     */
    public final Long ephemeralPropertyMapperMapRedTo;
    /**
     * Max [range -10000..10000].
     */
    public final Double ephemeralPropertyMapperRedMax;
    /**
     * Min [range -10000..10000].
     */
    public final Double ephemeralPropertyMapperRedMin;
    /**
     * Operator (0: Set, 1: Add, 2: Difference, 3: Subtract, 4: Multiply, 5: Min, 6: Max).
     */
    public final Long ephemeralPropertyMapperRedOperator;
    /**
     * Use Layer As Map.
     */
    public final Integer ephemeralPropertyMapperUseLayerAsMap;
    /**
     * Age Feather [range 0..1000].
     */
    public final Double gravityAffectsAgeFeather;
    /**
     * Characters.
     */
    public final String gravityAffectsCharacters;
    /**
     * Older/Younger than [range -1000..1000].
     */
    public final Double gravityAffectsOlderYoungerThan;
    /**
     * Particles From (0: All, 1: Cannon, 2: Grid, 3: Layer Exploder, 4: Particle Exploder, 5: Grid & Layer Exploder, 6: Cannon & Grid, 7: Cannon & Particle Exploder).
     */
    public final Long gravityAffectsParticlesFrom;
    /**
     * Selection Map.
     */
    public final Integer gravityAffectsSelectionMap;
    /**
     * Direction.
     */
    public final Double gravityGravityDirection;
    /**
     * Force [range 0..10000].
     */
    public final Double gravityGravityForce;
    /**
     * Force Random Spread [range 0..1000].
     */
    public final Double gravityGravityForceRandomSpread;
    /**
     * Color.
     */
    public final Color4 gridGridColor;
    /**
     * Height [range 0..20000].
     */
    public final Double gridGridHeight;
    /**
     * Particle Radius [range 0..500].
     */
    public final Double gridGridParticleRadius;
    /**
     * Position.
     */
    public final Vector2 gridGridPosition;
    /**
     * Width [range 0..20000].
     */
    public final Double gridGridWidth;
    /**
     * Particles Across [range 0..1000].
     */
    public final Double gridParticlesAcross;
    /**
     * Particles Down [range 0..1000].
     */
    public final Double gridParticlesDown;
    /**
     * Explode Layer.
     */
    public final Integer layerExploderExplodeLayer;
    /**
     * Radius of New Particles [range 0..500].
     */
    public final Double layerExploderRadiusOfNewParticles;
    /**
     * Velocity Dispersion [range 0..5000].
     */
    public final Double layerExploderVelocityDispersion;
    /**
     * Age Feather [range 0..1000].
     */
    public final Double layerMapAffectsAgeFeather;
    /**
     * Characters.
     */
    public final String layerMapAffectsCharacters;
    /**
     * Older/Younger than [range -1000..1000].
     */
    public final Double layerMapAffectsOlderYoungerThan;
    /**
     * Particles From (0: All, 1: Cannon, 2: Grid, 3: Layer Exploder, 4: Particle Exploder, 5: Grid & Layer Exploder, 6: Cannon & Grid, 7: Cannon & Particle Exploder).
     */
    public final Long layerMapAffectsParticlesFrom;
    /**
     * Selection Map.
     */
    public final Integer layerMapAffectsSelectionMap;
    /**
     * Use Layer.
     */
    public final Integer layerMapLayerMapLayer;
    /**
     * Time Offset [range -1000..1000].
     */
    public final Double layerMapTimeOffset;
    /**
     * Time Offset Type (0: Relative, 1: Absolute, 2: Relative Random, 3: Absolute Random).
     */
    public final Long layerMapTimeOffsetType;
    /**
     * Auto-Orient Rotation.
     */
    public final Boolean optionsAutoOrientRotation;
    /**
     * Cannon Text.
     */
    public final String optionsCannonText;
    /**
     * Grid Text.
     */
    public final String optionsGridText;
    /**
     * Age Feather [range 0..1000].
     */
    public final Double particleExploderAffectsAgeFeather;
    /**
     * Characters.
     */
    public final String particleExploderAffectsCharacters;
    /**
     * Older/Younger than [range -1000..1000].
     */
    public final Double particleExploderAffectsOlderYoungerThan;
    /**
     * Particles From (0: All, 1: Cannon, 2: Grid, 3: Layer Exploder, 4: Particle Exploder, 5: Grid & Layer Exploder, 6: Cannon & Grid, 7: Cannon & Particle Exploder).
     */
    public final Long particleExploderAffectsParticlesFrom;
    /**
     * Selection Map.
     */
    public final Integer particleExploderAffectsSelectionMap;
    /**
     * Radius of New Particles [range 0..500].
     */
    public final Double particleExploderRadiusOfNewParticles;
    /**
     * Velocity Dispersion [range 0..5000].
     */
    public final Double particleExploderVelocityDispersion;
    /**
     * Age Feather [range 0..1000].
     */
    public final Double persistentPropertyMapperAffectsAgeFeather;
    /**
     * Characters.
     */
    public final String persistentPropertyMapperAffectsCharacters;
    /**
     * Older/Younger than [range -1000..1000].
     */
    public final Double persistentPropertyMapperAffectsOlderYoungerThan;
    /**
     * Particles From (0: All, 1: Cannon, 2: Grid, 3: Layer Exploder, 4: Particle Exploder, 5: Grid & Layer Exploder, 6: Cannon & Grid, 7: Cannon & Particle Exploder).
     */
    public final Long persistentPropertyMapperAffectsParticlesFrom;
    /**
     * Selection Map.
     */
    public final Integer persistentPropertyMapperAffectsSelectionMap;
    /**
     * Max [range -10000..10000].
     */
    public final Double persistentPropertyMapperBlueMax;
    /**
     * Min [range -10000..10000].
     */
    public final Double persistentPropertyMapperBlueMin;
    /**
     * Max [range -10000..10000].
     */
    public final Double persistentPropertyMapperGreenMax;
    /**
     * Min [range -10000..10000].
     */
    public final Double persistentPropertyMapperGreenMin;
    /**
     * Map Blue To (0: None, 1: Red, 2: Green, 3: Blue, 4: Kinetic Friction, 5: Static Friction, 6: Angle, 7: Angular Velocity, 8: Torque, 9: Scale, 10: X Scale, 11: Y Scale, 12: X, 13: Y, 14: Gradient Velocity, 15: X Speed, 16: Y Speed, 17: Gradient Force, 18: X Force, 19: Y Force, 20: Opacity, 21: Mass, 22: Lifespan, 23: Character, 24: Font Size, 25: Time Offset, 26: Scale Speed).
     */
    public final Long persistentPropertyMapperMapBlueTo;
    /**
     * Map Green To (0: None, 1: Red, 2: Green, 3: Blue, 4: Kinetic Friction, 5: Static Friction, 6: Angle, 7: Angular Velocity, 8: Torque, 9: Scale, 10: X Scale, 11: Y Scale, 12: X, 13: Y, 14: Gradient Velocity, 15: X Speed, 16: Y Speed, 17: Gradient Force, 18: X Force, 19: Y Force, 20: Opacity, 21: Mass, 22: Lifespan, 23: Character, 24: Font Size, 25: Time Offset, 26: Scale Speed).
     */
    public final Long persistentPropertyMapperMapGreenTo;
    /**
     * Map Red To (0: None, 1: Red, 2: Green, 3: Blue, 4: Kinetic Friction, 5: Static Friction, 6: Angle, 7: Angular Velocity, 8: Torque, 9: Scale, 10: X Scale, 11: Y Scale, 12: X, 13: Y, 14: Gradient Velocity, 15: X Speed, 16: Y Speed, 17: Gradient Force, 18: X Force, 19: Y Force, 20: Opacity, 21: Mass, 22: Lifespan, 23: Character, 24: Font Size, 25: Time Offset, 26: Scale Speed).
     */
    public final Long persistentPropertyMapperMapRedTo;
    /**
     * Max [range -10000..10000].
     */
    public final Double persistentPropertyMapperRedMax;
    /**
     * Min [range -10000..10000].
     */
    public final Double persistentPropertyMapperRedMin;
    /**
     * Use Layer As Map.
     */
    public final Integer persistentPropertyMapperUseLayerAsMap;
    /**
     * Random Seed [range 0..10000].
     */
    public final Double randomSeed;
    /**
     * Age Feather [range 0..1000].
     */
    public final Double repelAffectsAgeFeather;
    /**
     * Characters.
     */
    public final String repelAffectsCharacters;
    /**
     * Older/Younger than [range -1000..1000].
     */
    public final Double repelAffectsOlderYoungerThan;
    /**
     * Particles From (0: All, 1: Cannon, 2: Grid, 3: Layer Exploder, 4: Particle Exploder, 5: Grid & Layer Exploder, 6: Cannon & Grid, 7: Cannon & Particle Exploder).
     */
    public final Long repelAffectsParticlesFrom;
    /**
     * Selection Map.
     */
    public final Integer repelAffectsSelectionMap;
    /**
     * Force [range -100..100].
     */
    public final Double repelRepelForce;
    /**
     * Force Radius [range 0..1000].
     */
    public final Double repelRepelForceRadius;
    /**
     * Age Feather [range 0..1000].
     */
    public final Double repelRepellerAgeFeather;
    /**
     * Characters.
     */
    public final String repelRepellerCharacters;
    /**
     * Older/Younger than [range -1000..1000].
     */
    public final Double repelRepellerOlderYoungerThan;
    /**
     * Particles From (0: All, 1: Cannon, 2: Grid, 3: Layer Exploder, 4: Particle Exploder, 5: Grid & Layer Exploder, 6: Cannon & Grid, 7: Cannon & Particle Exploder).
     */
    public final Long repelRepellerParticlesFrom;
    /**
     * Selection Map.
     */
    public final Integer repelRepellerSelectionMap;
    /**
     * Age Feather [range 0..1000].
     */
    public final Double wallAffectsAgeFeather;
    /**
     * Characters.
     */
    public final String wallAffectsCharacters;
    /**
     * Older/Younger than [range -1000..1000].
     */
    public final Double wallAffectsOlderYoungerThan;
    /**
     * Particles From (0: All, 1: Cannon, 2: Grid, 3: Layer Exploder, 4: Particle Exploder, 5: Grid & Layer Exploder, 6: Cannon & Grid, 7: Cannon & Particle Exploder).
     */
    public final Long wallAffectsParticlesFrom;
    /**
     * Selection Map.
     */
    public final Integer wallAffectsSelectionMap;
    /**
     * Boundary.
     */
    public final Double wallWallBoundary;

    private CreateParticlePlaygroundOptions(Builder builder) {
        this.cannonBarrelAngle = builder.cannonBarrelAngle;
        this.cannonBarrelRadius = builder.cannonBarrelRadius;
        this.cannonCannonColor = builder.cannonCannonColor;
        this.cannonCannonParticleRadius = builder.cannonCannonParticleRadius;
        this.cannonCannonPosition = builder.cannonCannonPosition;
        this.cannonDirectionRandomSpread = builder.cannonDirectionRandomSpread;
        this.cannonParticlesPerSecond = builder.cannonParticlesPerSecond;
        this.cannonVelocity = builder.cannonVelocity;
        this.cannonVelocityRandomSpread = builder.cannonVelocityRandomSpread;
        this.ephemeralPropertyMapperAffectsAgeFeather = builder.ephemeralPropertyMapperAffectsAgeFeather;
        this.ephemeralPropertyMapperAffectsCharacters = builder.ephemeralPropertyMapperAffectsCharacters;
        this.ephemeralPropertyMapperAffectsOlderYoungerThan = builder.ephemeralPropertyMapperAffectsOlderYoungerThan;
        this.ephemeralPropertyMapperAffectsParticlesFrom = builder.ephemeralPropertyMapperAffectsParticlesFrom;
        this.ephemeralPropertyMapperAffectsSelectionMap = builder.ephemeralPropertyMapperAffectsSelectionMap;
        this.ephemeralPropertyMapperBlueMax = builder.ephemeralPropertyMapperBlueMax;
        this.ephemeralPropertyMapperBlueMin = builder.ephemeralPropertyMapperBlueMin;
        this.ephemeralPropertyMapperBlueOperator = builder.ephemeralPropertyMapperBlueOperator;
        this.ephemeralPropertyMapperGreenMax = builder.ephemeralPropertyMapperGreenMax;
        this.ephemeralPropertyMapperGreenMin = builder.ephemeralPropertyMapperGreenMin;
        this.ephemeralPropertyMapperGreenOperator = builder.ephemeralPropertyMapperGreenOperator;
        this.ephemeralPropertyMapperMapBlueTo = builder.ephemeralPropertyMapperMapBlueTo;
        this.ephemeralPropertyMapperMapGreenTo = builder.ephemeralPropertyMapperMapGreenTo;
        this.ephemeralPropertyMapperMapRedTo = builder.ephemeralPropertyMapperMapRedTo;
        this.ephemeralPropertyMapperRedMax = builder.ephemeralPropertyMapperRedMax;
        this.ephemeralPropertyMapperRedMin = builder.ephemeralPropertyMapperRedMin;
        this.ephemeralPropertyMapperRedOperator = builder.ephemeralPropertyMapperRedOperator;
        this.ephemeralPropertyMapperUseLayerAsMap = builder.ephemeralPropertyMapperUseLayerAsMap;
        this.gravityAffectsAgeFeather = builder.gravityAffectsAgeFeather;
        this.gravityAffectsCharacters = builder.gravityAffectsCharacters;
        this.gravityAffectsOlderYoungerThan = builder.gravityAffectsOlderYoungerThan;
        this.gravityAffectsParticlesFrom = builder.gravityAffectsParticlesFrom;
        this.gravityAffectsSelectionMap = builder.gravityAffectsSelectionMap;
        this.gravityGravityDirection = builder.gravityGravityDirection;
        this.gravityGravityForce = builder.gravityGravityForce;
        this.gravityGravityForceRandomSpread = builder.gravityGravityForceRandomSpread;
        this.gridGridColor = builder.gridGridColor;
        this.gridGridHeight = builder.gridGridHeight;
        this.gridGridParticleRadius = builder.gridGridParticleRadius;
        this.gridGridPosition = builder.gridGridPosition;
        this.gridGridWidth = builder.gridGridWidth;
        this.gridParticlesAcross = builder.gridParticlesAcross;
        this.gridParticlesDown = builder.gridParticlesDown;
        this.layerExploderExplodeLayer = builder.layerExploderExplodeLayer;
        this.layerExploderRadiusOfNewParticles = builder.layerExploderRadiusOfNewParticles;
        this.layerExploderVelocityDispersion = builder.layerExploderVelocityDispersion;
        this.layerMapAffectsAgeFeather = builder.layerMapAffectsAgeFeather;
        this.layerMapAffectsCharacters = builder.layerMapAffectsCharacters;
        this.layerMapAffectsOlderYoungerThan = builder.layerMapAffectsOlderYoungerThan;
        this.layerMapAffectsParticlesFrom = builder.layerMapAffectsParticlesFrom;
        this.layerMapAffectsSelectionMap = builder.layerMapAffectsSelectionMap;
        this.layerMapLayerMapLayer = builder.layerMapLayerMapLayer;
        this.layerMapTimeOffset = builder.layerMapTimeOffset;
        this.layerMapTimeOffsetType = builder.layerMapTimeOffsetType;
        this.optionsAutoOrientRotation = builder.optionsAutoOrientRotation;
        this.optionsCannonText = builder.optionsCannonText;
        this.optionsGridText = builder.optionsGridText;
        this.particleExploderAffectsAgeFeather = builder.particleExploderAffectsAgeFeather;
        this.particleExploderAffectsCharacters = builder.particleExploderAffectsCharacters;
        this.particleExploderAffectsOlderYoungerThan = builder.particleExploderAffectsOlderYoungerThan;
        this.particleExploderAffectsParticlesFrom = builder.particleExploderAffectsParticlesFrom;
        this.particleExploderAffectsSelectionMap = builder.particleExploderAffectsSelectionMap;
        this.particleExploderRadiusOfNewParticles = builder.particleExploderRadiusOfNewParticles;
        this.particleExploderVelocityDispersion = builder.particleExploderVelocityDispersion;
        this.persistentPropertyMapperAffectsAgeFeather = builder.persistentPropertyMapperAffectsAgeFeather;
        this.persistentPropertyMapperAffectsCharacters = builder.persistentPropertyMapperAffectsCharacters;
        this.persistentPropertyMapperAffectsOlderYoungerThan = builder.persistentPropertyMapperAffectsOlderYoungerThan;
        this.persistentPropertyMapperAffectsParticlesFrom = builder.persistentPropertyMapperAffectsParticlesFrom;
        this.persistentPropertyMapperAffectsSelectionMap = builder.persistentPropertyMapperAffectsSelectionMap;
        this.persistentPropertyMapperBlueMax = builder.persistentPropertyMapperBlueMax;
        this.persistentPropertyMapperBlueMin = builder.persistentPropertyMapperBlueMin;
        this.persistentPropertyMapperGreenMax = builder.persistentPropertyMapperGreenMax;
        this.persistentPropertyMapperGreenMin = builder.persistentPropertyMapperGreenMin;
        this.persistentPropertyMapperMapBlueTo = builder.persistentPropertyMapperMapBlueTo;
        this.persistentPropertyMapperMapGreenTo = builder.persistentPropertyMapperMapGreenTo;
        this.persistentPropertyMapperMapRedTo = builder.persistentPropertyMapperMapRedTo;
        this.persistentPropertyMapperRedMax = builder.persistentPropertyMapperRedMax;
        this.persistentPropertyMapperRedMin = builder.persistentPropertyMapperRedMin;
        this.persistentPropertyMapperUseLayerAsMap = builder.persistentPropertyMapperUseLayerAsMap;
        this.randomSeed = builder.randomSeed;
        this.repelAffectsAgeFeather = builder.repelAffectsAgeFeather;
        this.repelAffectsCharacters = builder.repelAffectsCharacters;
        this.repelAffectsOlderYoungerThan = builder.repelAffectsOlderYoungerThan;
        this.repelAffectsParticlesFrom = builder.repelAffectsParticlesFrom;
        this.repelAffectsSelectionMap = builder.repelAffectsSelectionMap;
        this.repelRepelForce = builder.repelRepelForce;
        this.repelRepelForceRadius = builder.repelRepelForceRadius;
        this.repelRepellerAgeFeather = builder.repelRepellerAgeFeather;
        this.repelRepellerCharacters = builder.repelRepellerCharacters;
        this.repelRepellerOlderYoungerThan = builder.repelRepellerOlderYoungerThan;
        this.repelRepellerParticlesFrom = builder.repelRepellerParticlesFrom;
        this.repelRepellerSelectionMap = builder.repelRepellerSelectionMap;
        this.wallAffectsAgeFeather = builder.wallAffectsAgeFeather;
        this.wallAffectsCharacters = builder.wallAffectsCharacters;
        this.wallAffectsOlderYoungerThan = builder.wallAffectsOlderYoungerThan;
        this.wallAffectsParticlesFrom = builder.wallAffectsParticlesFrom;
        this.wallAffectsSelectionMap = builder.wallAffectsSelectionMap;
        this.wallWallBoundary = builder.wallWallBoundary;
    }

    /**
     * Creates options for `CreateParticlePlaygroundOptions` with positional values.
     */
    public CreateParticlePlaygroundOptions() {
        this.cannonBarrelAngle = null;
        this.cannonBarrelRadius = null;
        this.cannonCannonColor = null;
        this.cannonCannonParticleRadius = null;
        this.cannonCannonPosition = null;
        this.cannonDirectionRandomSpread = null;
        this.cannonParticlesPerSecond = null;
        this.cannonVelocity = null;
        this.cannonVelocityRandomSpread = null;
        this.ephemeralPropertyMapperAffectsAgeFeather = null;
        this.ephemeralPropertyMapperAffectsCharacters = null;
        this.ephemeralPropertyMapperAffectsOlderYoungerThan = null;
        this.ephemeralPropertyMapperAffectsParticlesFrom = null;
        this.ephemeralPropertyMapperAffectsSelectionMap = null;
        this.ephemeralPropertyMapperBlueMax = null;
        this.ephemeralPropertyMapperBlueMin = null;
        this.ephemeralPropertyMapperBlueOperator = null;
        this.ephemeralPropertyMapperGreenMax = null;
        this.ephemeralPropertyMapperGreenMin = null;
        this.ephemeralPropertyMapperGreenOperator = null;
        this.ephemeralPropertyMapperMapBlueTo = null;
        this.ephemeralPropertyMapperMapGreenTo = null;
        this.ephemeralPropertyMapperMapRedTo = null;
        this.ephemeralPropertyMapperRedMax = null;
        this.ephemeralPropertyMapperRedMin = null;
        this.ephemeralPropertyMapperRedOperator = null;
        this.ephemeralPropertyMapperUseLayerAsMap = null;
        this.gravityAffectsAgeFeather = null;
        this.gravityAffectsCharacters = null;
        this.gravityAffectsOlderYoungerThan = null;
        this.gravityAffectsParticlesFrom = null;
        this.gravityAffectsSelectionMap = null;
        this.gravityGravityDirection = null;
        this.gravityGravityForce = null;
        this.gravityGravityForceRandomSpread = null;
        this.gridGridColor = null;
        this.gridGridHeight = null;
        this.gridGridParticleRadius = null;
        this.gridGridPosition = null;
        this.gridGridWidth = null;
        this.gridParticlesAcross = null;
        this.gridParticlesDown = null;
        this.layerExploderExplodeLayer = null;
        this.layerExploderRadiusOfNewParticles = null;
        this.layerExploderVelocityDispersion = null;
        this.layerMapAffectsAgeFeather = null;
        this.layerMapAffectsCharacters = null;
        this.layerMapAffectsOlderYoungerThan = null;
        this.layerMapAffectsParticlesFrom = null;
        this.layerMapAffectsSelectionMap = null;
        this.layerMapLayerMapLayer = null;
        this.layerMapTimeOffset = null;
        this.layerMapTimeOffsetType = null;
        this.optionsAutoOrientRotation = null;
        this.optionsCannonText = null;
        this.optionsGridText = null;
        this.particleExploderAffectsAgeFeather = null;
        this.particleExploderAffectsCharacters = null;
        this.particleExploderAffectsOlderYoungerThan = null;
        this.particleExploderAffectsParticlesFrom = null;
        this.particleExploderAffectsSelectionMap = null;
        this.particleExploderRadiusOfNewParticles = null;
        this.particleExploderVelocityDispersion = null;
        this.persistentPropertyMapperAffectsAgeFeather = null;
        this.persistentPropertyMapperAffectsCharacters = null;
        this.persistentPropertyMapperAffectsOlderYoungerThan = null;
        this.persistentPropertyMapperAffectsParticlesFrom = null;
        this.persistentPropertyMapperAffectsSelectionMap = null;
        this.persistentPropertyMapperBlueMax = null;
        this.persistentPropertyMapperBlueMin = null;
        this.persistentPropertyMapperGreenMax = null;
        this.persistentPropertyMapperGreenMin = null;
        this.persistentPropertyMapperMapBlueTo = null;
        this.persistentPropertyMapperMapGreenTo = null;
        this.persistentPropertyMapperMapRedTo = null;
        this.persistentPropertyMapperRedMax = null;
        this.persistentPropertyMapperRedMin = null;
        this.persistentPropertyMapperUseLayerAsMap = null;
        this.randomSeed = null;
        this.repelAffectsAgeFeather = null;
        this.repelAffectsCharacters = null;
        this.repelAffectsOlderYoungerThan = null;
        this.repelAffectsParticlesFrom = null;
        this.repelAffectsSelectionMap = null;
        this.repelRepelForce = null;
        this.repelRepelForceRadius = null;
        this.repelRepellerAgeFeather = null;
        this.repelRepellerCharacters = null;
        this.repelRepellerOlderYoungerThan = null;
        this.repelRepellerParticlesFrom = null;
        this.repelRepellerSelectionMap = null;
        this.wallAffectsAgeFeather = null;
        this.wallAffectsCharacters = null;
        this.wallAffectsOlderYoungerThan = null;
        this.wallAffectsParticlesFrom = null;
        this.wallAffectsSelectionMap = null;
        this.wallWallBoundary = null;
    }

    /**
     * Creates options for `CreateParticlePlaygroundOptions` with positional values.
     */
    public CreateParticlePlaygroundOptions(String optionsCannonText) {
        this.cannonBarrelAngle = null;
        this.cannonBarrelRadius = null;
        this.cannonCannonColor = null;
        this.cannonCannonParticleRadius = null;
        this.cannonCannonPosition = null;
        this.cannonDirectionRandomSpread = null;
        this.cannonParticlesPerSecond = null;
        this.cannonVelocity = null;
        this.cannonVelocityRandomSpread = null;
        this.ephemeralPropertyMapperAffectsAgeFeather = null;
        this.ephemeralPropertyMapperAffectsCharacters = null;
        this.ephemeralPropertyMapperAffectsOlderYoungerThan = null;
        this.ephemeralPropertyMapperAffectsParticlesFrom = null;
        this.ephemeralPropertyMapperAffectsSelectionMap = null;
        this.ephemeralPropertyMapperBlueMax = null;
        this.ephemeralPropertyMapperBlueMin = null;
        this.ephemeralPropertyMapperBlueOperator = null;
        this.ephemeralPropertyMapperGreenMax = null;
        this.ephemeralPropertyMapperGreenMin = null;
        this.ephemeralPropertyMapperGreenOperator = null;
        this.ephemeralPropertyMapperMapBlueTo = null;
        this.ephemeralPropertyMapperMapGreenTo = null;
        this.ephemeralPropertyMapperMapRedTo = null;
        this.ephemeralPropertyMapperRedMax = null;
        this.ephemeralPropertyMapperRedMin = null;
        this.ephemeralPropertyMapperRedOperator = null;
        this.ephemeralPropertyMapperUseLayerAsMap = null;
        this.gravityAffectsAgeFeather = null;
        this.gravityAffectsCharacters = null;
        this.gravityAffectsOlderYoungerThan = null;
        this.gravityAffectsParticlesFrom = null;
        this.gravityAffectsSelectionMap = null;
        this.gravityGravityDirection = null;
        this.gravityGravityForce = null;
        this.gravityGravityForceRandomSpread = null;
        this.gridGridColor = null;
        this.gridGridHeight = null;
        this.gridGridParticleRadius = null;
        this.gridGridPosition = null;
        this.gridGridWidth = null;
        this.gridParticlesAcross = null;
        this.gridParticlesDown = null;
        this.layerExploderExplodeLayer = null;
        this.layerExploderRadiusOfNewParticles = null;
        this.layerExploderVelocityDispersion = null;
        this.layerMapAffectsAgeFeather = null;
        this.layerMapAffectsCharacters = null;
        this.layerMapAffectsOlderYoungerThan = null;
        this.layerMapAffectsParticlesFrom = null;
        this.layerMapAffectsSelectionMap = null;
        this.layerMapLayerMapLayer = null;
        this.layerMapTimeOffset = null;
        this.layerMapTimeOffsetType = null;
        this.optionsAutoOrientRotation = null;
        this.optionsCannonText = optionsCannonText;
        this.optionsGridText = null;
        this.particleExploderAffectsAgeFeather = null;
        this.particleExploderAffectsCharacters = null;
        this.particleExploderAffectsOlderYoungerThan = null;
        this.particleExploderAffectsParticlesFrom = null;
        this.particleExploderAffectsSelectionMap = null;
        this.particleExploderRadiusOfNewParticles = null;
        this.particleExploderVelocityDispersion = null;
        this.persistentPropertyMapperAffectsAgeFeather = null;
        this.persistentPropertyMapperAffectsCharacters = null;
        this.persistentPropertyMapperAffectsOlderYoungerThan = null;
        this.persistentPropertyMapperAffectsParticlesFrom = null;
        this.persistentPropertyMapperAffectsSelectionMap = null;
        this.persistentPropertyMapperBlueMax = null;
        this.persistentPropertyMapperBlueMin = null;
        this.persistentPropertyMapperGreenMax = null;
        this.persistentPropertyMapperGreenMin = null;
        this.persistentPropertyMapperMapBlueTo = null;
        this.persistentPropertyMapperMapGreenTo = null;
        this.persistentPropertyMapperMapRedTo = null;
        this.persistentPropertyMapperRedMax = null;
        this.persistentPropertyMapperRedMin = null;
        this.persistentPropertyMapperUseLayerAsMap = null;
        this.randomSeed = null;
        this.repelAffectsAgeFeather = null;
        this.repelAffectsCharacters = null;
        this.repelAffectsOlderYoungerThan = null;
        this.repelAffectsParticlesFrom = null;
        this.repelAffectsSelectionMap = null;
        this.repelRepelForce = null;
        this.repelRepelForceRadius = null;
        this.repelRepellerAgeFeather = null;
        this.repelRepellerCharacters = null;
        this.repelRepellerOlderYoungerThan = null;
        this.repelRepellerParticlesFrom = null;
        this.repelRepellerSelectionMap = null;
        this.wallAffectsAgeFeather = null;
        this.wallAffectsCharacters = null;
        this.wallAffectsOlderYoungerThan = null;
        this.wallAffectsParticlesFrom = null;
        this.wallAffectsSelectionMap = null;
        this.wallWallBoundary = null;
    }

    /**
     * Creates options for `CreateParticlePlaygroundOptions` with positional values.
     */
    public CreateParticlePlaygroundOptions(String optionsCannonText, String optionsGridText) {
        this.cannonBarrelAngle = null;
        this.cannonBarrelRadius = null;
        this.cannonCannonColor = null;
        this.cannonCannonParticleRadius = null;
        this.cannonCannonPosition = null;
        this.cannonDirectionRandomSpread = null;
        this.cannonParticlesPerSecond = null;
        this.cannonVelocity = null;
        this.cannonVelocityRandomSpread = null;
        this.ephemeralPropertyMapperAffectsAgeFeather = null;
        this.ephemeralPropertyMapperAffectsCharacters = null;
        this.ephemeralPropertyMapperAffectsOlderYoungerThan = null;
        this.ephemeralPropertyMapperAffectsParticlesFrom = null;
        this.ephemeralPropertyMapperAffectsSelectionMap = null;
        this.ephemeralPropertyMapperBlueMax = null;
        this.ephemeralPropertyMapperBlueMin = null;
        this.ephemeralPropertyMapperBlueOperator = null;
        this.ephemeralPropertyMapperGreenMax = null;
        this.ephemeralPropertyMapperGreenMin = null;
        this.ephemeralPropertyMapperGreenOperator = null;
        this.ephemeralPropertyMapperMapBlueTo = null;
        this.ephemeralPropertyMapperMapGreenTo = null;
        this.ephemeralPropertyMapperMapRedTo = null;
        this.ephemeralPropertyMapperRedMax = null;
        this.ephemeralPropertyMapperRedMin = null;
        this.ephemeralPropertyMapperRedOperator = null;
        this.ephemeralPropertyMapperUseLayerAsMap = null;
        this.gravityAffectsAgeFeather = null;
        this.gravityAffectsCharacters = null;
        this.gravityAffectsOlderYoungerThan = null;
        this.gravityAffectsParticlesFrom = null;
        this.gravityAffectsSelectionMap = null;
        this.gravityGravityDirection = null;
        this.gravityGravityForce = null;
        this.gravityGravityForceRandomSpread = null;
        this.gridGridColor = null;
        this.gridGridHeight = null;
        this.gridGridParticleRadius = null;
        this.gridGridPosition = null;
        this.gridGridWidth = null;
        this.gridParticlesAcross = null;
        this.gridParticlesDown = null;
        this.layerExploderExplodeLayer = null;
        this.layerExploderRadiusOfNewParticles = null;
        this.layerExploderVelocityDispersion = null;
        this.layerMapAffectsAgeFeather = null;
        this.layerMapAffectsCharacters = null;
        this.layerMapAffectsOlderYoungerThan = null;
        this.layerMapAffectsParticlesFrom = null;
        this.layerMapAffectsSelectionMap = null;
        this.layerMapLayerMapLayer = null;
        this.layerMapTimeOffset = null;
        this.layerMapTimeOffsetType = null;
        this.optionsAutoOrientRotation = null;
        this.optionsCannonText = optionsCannonText;
        this.optionsGridText = optionsGridText;
        this.particleExploderAffectsAgeFeather = null;
        this.particleExploderAffectsCharacters = null;
        this.particleExploderAffectsOlderYoungerThan = null;
        this.particleExploderAffectsParticlesFrom = null;
        this.particleExploderAffectsSelectionMap = null;
        this.particleExploderRadiusOfNewParticles = null;
        this.particleExploderVelocityDispersion = null;
        this.persistentPropertyMapperAffectsAgeFeather = null;
        this.persistentPropertyMapperAffectsCharacters = null;
        this.persistentPropertyMapperAffectsOlderYoungerThan = null;
        this.persistentPropertyMapperAffectsParticlesFrom = null;
        this.persistentPropertyMapperAffectsSelectionMap = null;
        this.persistentPropertyMapperBlueMax = null;
        this.persistentPropertyMapperBlueMin = null;
        this.persistentPropertyMapperGreenMax = null;
        this.persistentPropertyMapperGreenMin = null;
        this.persistentPropertyMapperMapBlueTo = null;
        this.persistentPropertyMapperMapGreenTo = null;
        this.persistentPropertyMapperMapRedTo = null;
        this.persistentPropertyMapperRedMax = null;
        this.persistentPropertyMapperRedMin = null;
        this.persistentPropertyMapperUseLayerAsMap = null;
        this.randomSeed = null;
        this.repelAffectsAgeFeather = null;
        this.repelAffectsCharacters = null;
        this.repelAffectsOlderYoungerThan = null;
        this.repelAffectsParticlesFrom = null;
        this.repelAffectsSelectionMap = null;
        this.repelRepelForce = null;
        this.repelRepelForceRadius = null;
        this.repelRepellerAgeFeather = null;
        this.repelRepellerCharacters = null;
        this.repelRepellerOlderYoungerThan = null;
        this.repelRepellerParticlesFrom = null;
        this.repelRepellerSelectionMap = null;
        this.wallAffectsAgeFeather = null;
        this.wallAffectsCharacters = null;
        this.wallAffectsOlderYoungerThan = null;
        this.wallAffectsParticlesFrom = null;
        this.wallAffectsSelectionMap = null;
        this.wallWallBoundary = null;
    }

    /**
     * Creates options for `CreateParticlePlaygroundOptions` with positional values.
     */
    public CreateParticlePlaygroundOptions(String optionsCannonText, String optionsGridText, Boolean optionsAutoOrientRotation) {
        this.cannonBarrelAngle = null;
        this.cannonBarrelRadius = null;
        this.cannonCannonColor = null;
        this.cannonCannonParticleRadius = null;
        this.cannonCannonPosition = null;
        this.cannonDirectionRandomSpread = null;
        this.cannonParticlesPerSecond = null;
        this.cannonVelocity = null;
        this.cannonVelocityRandomSpread = null;
        this.ephemeralPropertyMapperAffectsAgeFeather = null;
        this.ephemeralPropertyMapperAffectsCharacters = null;
        this.ephemeralPropertyMapperAffectsOlderYoungerThan = null;
        this.ephemeralPropertyMapperAffectsParticlesFrom = null;
        this.ephemeralPropertyMapperAffectsSelectionMap = null;
        this.ephemeralPropertyMapperBlueMax = null;
        this.ephemeralPropertyMapperBlueMin = null;
        this.ephemeralPropertyMapperBlueOperator = null;
        this.ephemeralPropertyMapperGreenMax = null;
        this.ephemeralPropertyMapperGreenMin = null;
        this.ephemeralPropertyMapperGreenOperator = null;
        this.ephemeralPropertyMapperMapBlueTo = null;
        this.ephemeralPropertyMapperMapGreenTo = null;
        this.ephemeralPropertyMapperMapRedTo = null;
        this.ephemeralPropertyMapperRedMax = null;
        this.ephemeralPropertyMapperRedMin = null;
        this.ephemeralPropertyMapperRedOperator = null;
        this.ephemeralPropertyMapperUseLayerAsMap = null;
        this.gravityAffectsAgeFeather = null;
        this.gravityAffectsCharacters = null;
        this.gravityAffectsOlderYoungerThan = null;
        this.gravityAffectsParticlesFrom = null;
        this.gravityAffectsSelectionMap = null;
        this.gravityGravityDirection = null;
        this.gravityGravityForce = null;
        this.gravityGravityForceRandomSpread = null;
        this.gridGridColor = null;
        this.gridGridHeight = null;
        this.gridGridParticleRadius = null;
        this.gridGridPosition = null;
        this.gridGridWidth = null;
        this.gridParticlesAcross = null;
        this.gridParticlesDown = null;
        this.layerExploderExplodeLayer = null;
        this.layerExploderRadiusOfNewParticles = null;
        this.layerExploderVelocityDispersion = null;
        this.layerMapAffectsAgeFeather = null;
        this.layerMapAffectsCharacters = null;
        this.layerMapAffectsOlderYoungerThan = null;
        this.layerMapAffectsParticlesFrom = null;
        this.layerMapAffectsSelectionMap = null;
        this.layerMapLayerMapLayer = null;
        this.layerMapTimeOffset = null;
        this.layerMapTimeOffsetType = null;
        this.optionsAutoOrientRotation = optionsAutoOrientRotation;
        this.optionsCannonText = optionsCannonText;
        this.optionsGridText = optionsGridText;
        this.particleExploderAffectsAgeFeather = null;
        this.particleExploderAffectsCharacters = null;
        this.particleExploderAffectsOlderYoungerThan = null;
        this.particleExploderAffectsParticlesFrom = null;
        this.particleExploderAffectsSelectionMap = null;
        this.particleExploderRadiusOfNewParticles = null;
        this.particleExploderVelocityDispersion = null;
        this.persistentPropertyMapperAffectsAgeFeather = null;
        this.persistentPropertyMapperAffectsCharacters = null;
        this.persistentPropertyMapperAffectsOlderYoungerThan = null;
        this.persistentPropertyMapperAffectsParticlesFrom = null;
        this.persistentPropertyMapperAffectsSelectionMap = null;
        this.persistentPropertyMapperBlueMax = null;
        this.persistentPropertyMapperBlueMin = null;
        this.persistentPropertyMapperGreenMax = null;
        this.persistentPropertyMapperGreenMin = null;
        this.persistentPropertyMapperMapBlueTo = null;
        this.persistentPropertyMapperMapGreenTo = null;
        this.persistentPropertyMapperMapRedTo = null;
        this.persistentPropertyMapperRedMax = null;
        this.persistentPropertyMapperRedMin = null;
        this.persistentPropertyMapperUseLayerAsMap = null;
        this.randomSeed = null;
        this.repelAffectsAgeFeather = null;
        this.repelAffectsCharacters = null;
        this.repelAffectsOlderYoungerThan = null;
        this.repelAffectsParticlesFrom = null;
        this.repelAffectsSelectionMap = null;
        this.repelRepelForce = null;
        this.repelRepelForceRadius = null;
        this.repelRepellerAgeFeather = null;
        this.repelRepellerCharacters = null;
        this.repelRepellerOlderYoungerThan = null;
        this.repelRepellerParticlesFrom = null;
        this.repelRepellerSelectionMap = null;
        this.wallAffectsAgeFeather = null;
        this.wallAffectsCharacters = null;
        this.wallAffectsOlderYoungerThan = null;
        this.wallAffectsParticlesFrom = null;
        this.wallAffectsSelectionMap = null;
        this.wallWallBoundary = null;
    }

    /**
     * Creates options for `CreateParticlePlaygroundOptions` with positional values.
     */
    public CreateParticlePlaygroundOptions(String optionsCannonText, String optionsGridText, Boolean optionsAutoOrientRotation, Vector2 cannonCannonPosition) {
        this.cannonBarrelAngle = null;
        this.cannonBarrelRadius = null;
        this.cannonCannonColor = null;
        this.cannonCannonParticleRadius = null;
        this.cannonCannonPosition = cannonCannonPosition;
        this.cannonDirectionRandomSpread = null;
        this.cannonParticlesPerSecond = null;
        this.cannonVelocity = null;
        this.cannonVelocityRandomSpread = null;
        this.ephemeralPropertyMapperAffectsAgeFeather = null;
        this.ephemeralPropertyMapperAffectsCharacters = null;
        this.ephemeralPropertyMapperAffectsOlderYoungerThan = null;
        this.ephemeralPropertyMapperAffectsParticlesFrom = null;
        this.ephemeralPropertyMapperAffectsSelectionMap = null;
        this.ephemeralPropertyMapperBlueMax = null;
        this.ephemeralPropertyMapperBlueMin = null;
        this.ephemeralPropertyMapperBlueOperator = null;
        this.ephemeralPropertyMapperGreenMax = null;
        this.ephemeralPropertyMapperGreenMin = null;
        this.ephemeralPropertyMapperGreenOperator = null;
        this.ephemeralPropertyMapperMapBlueTo = null;
        this.ephemeralPropertyMapperMapGreenTo = null;
        this.ephemeralPropertyMapperMapRedTo = null;
        this.ephemeralPropertyMapperRedMax = null;
        this.ephemeralPropertyMapperRedMin = null;
        this.ephemeralPropertyMapperRedOperator = null;
        this.ephemeralPropertyMapperUseLayerAsMap = null;
        this.gravityAffectsAgeFeather = null;
        this.gravityAffectsCharacters = null;
        this.gravityAffectsOlderYoungerThan = null;
        this.gravityAffectsParticlesFrom = null;
        this.gravityAffectsSelectionMap = null;
        this.gravityGravityDirection = null;
        this.gravityGravityForce = null;
        this.gravityGravityForceRandomSpread = null;
        this.gridGridColor = null;
        this.gridGridHeight = null;
        this.gridGridParticleRadius = null;
        this.gridGridPosition = null;
        this.gridGridWidth = null;
        this.gridParticlesAcross = null;
        this.gridParticlesDown = null;
        this.layerExploderExplodeLayer = null;
        this.layerExploderRadiusOfNewParticles = null;
        this.layerExploderVelocityDispersion = null;
        this.layerMapAffectsAgeFeather = null;
        this.layerMapAffectsCharacters = null;
        this.layerMapAffectsOlderYoungerThan = null;
        this.layerMapAffectsParticlesFrom = null;
        this.layerMapAffectsSelectionMap = null;
        this.layerMapLayerMapLayer = null;
        this.layerMapTimeOffset = null;
        this.layerMapTimeOffsetType = null;
        this.optionsAutoOrientRotation = optionsAutoOrientRotation;
        this.optionsCannonText = optionsCannonText;
        this.optionsGridText = optionsGridText;
        this.particleExploderAffectsAgeFeather = null;
        this.particleExploderAffectsCharacters = null;
        this.particleExploderAffectsOlderYoungerThan = null;
        this.particleExploderAffectsParticlesFrom = null;
        this.particleExploderAffectsSelectionMap = null;
        this.particleExploderRadiusOfNewParticles = null;
        this.particleExploderVelocityDispersion = null;
        this.persistentPropertyMapperAffectsAgeFeather = null;
        this.persistentPropertyMapperAffectsCharacters = null;
        this.persistentPropertyMapperAffectsOlderYoungerThan = null;
        this.persistentPropertyMapperAffectsParticlesFrom = null;
        this.persistentPropertyMapperAffectsSelectionMap = null;
        this.persistentPropertyMapperBlueMax = null;
        this.persistentPropertyMapperBlueMin = null;
        this.persistentPropertyMapperGreenMax = null;
        this.persistentPropertyMapperGreenMin = null;
        this.persistentPropertyMapperMapBlueTo = null;
        this.persistentPropertyMapperMapGreenTo = null;
        this.persistentPropertyMapperMapRedTo = null;
        this.persistentPropertyMapperRedMax = null;
        this.persistentPropertyMapperRedMin = null;
        this.persistentPropertyMapperUseLayerAsMap = null;
        this.randomSeed = null;
        this.repelAffectsAgeFeather = null;
        this.repelAffectsCharacters = null;
        this.repelAffectsOlderYoungerThan = null;
        this.repelAffectsParticlesFrom = null;
        this.repelAffectsSelectionMap = null;
        this.repelRepelForce = null;
        this.repelRepelForceRadius = null;
        this.repelRepellerAgeFeather = null;
        this.repelRepellerCharacters = null;
        this.repelRepellerOlderYoungerThan = null;
        this.repelRepellerParticlesFrom = null;
        this.repelRepellerSelectionMap = null;
        this.wallAffectsAgeFeather = null;
        this.wallAffectsCharacters = null;
        this.wallAffectsOlderYoungerThan = null;
        this.wallAffectsParticlesFrom = null;
        this.wallAffectsSelectionMap = null;
        this.wallWallBoundary = null;
    }

    /**
     * Creates options for `CreateParticlePlaygroundOptions` with positional values.
     */
    public CreateParticlePlaygroundOptions(String optionsCannonText, String optionsGridText, Boolean optionsAutoOrientRotation, Vector2 cannonCannonPosition, Double cannonBarrelRadius) {
        this.cannonBarrelAngle = null;
        this.cannonBarrelRadius = cannonBarrelRadius;
        this.cannonCannonColor = null;
        this.cannonCannonParticleRadius = null;
        this.cannonCannonPosition = cannonCannonPosition;
        this.cannonDirectionRandomSpread = null;
        this.cannonParticlesPerSecond = null;
        this.cannonVelocity = null;
        this.cannonVelocityRandomSpread = null;
        this.ephemeralPropertyMapperAffectsAgeFeather = null;
        this.ephemeralPropertyMapperAffectsCharacters = null;
        this.ephemeralPropertyMapperAffectsOlderYoungerThan = null;
        this.ephemeralPropertyMapperAffectsParticlesFrom = null;
        this.ephemeralPropertyMapperAffectsSelectionMap = null;
        this.ephemeralPropertyMapperBlueMax = null;
        this.ephemeralPropertyMapperBlueMin = null;
        this.ephemeralPropertyMapperBlueOperator = null;
        this.ephemeralPropertyMapperGreenMax = null;
        this.ephemeralPropertyMapperGreenMin = null;
        this.ephemeralPropertyMapperGreenOperator = null;
        this.ephemeralPropertyMapperMapBlueTo = null;
        this.ephemeralPropertyMapperMapGreenTo = null;
        this.ephemeralPropertyMapperMapRedTo = null;
        this.ephemeralPropertyMapperRedMax = null;
        this.ephemeralPropertyMapperRedMin = null;
        this.ephemeralPropertyMapperRedOperator = null;
        this.ephemeralPropertyMapperUseLayerAsMap = null;
        this.gravityAffectsAgeFeather = null;
        this.gravityAffectsCharacters = null;
        this.gravityAffectsOlderYoungerThan = null;
        this.gravityAffectsParticlesFrom = null;
        this.gravityAffectsSelectionMap = null;
        this.gravityGravityDirection = null;
        this.gravityGravityForce = null;
        this.gravityGravityForceRandomSpread = null;
        this.gridGridColor = null;
        this.gridGridHeight = null;
        this.gridGridParticleRadius = null;
        this.gridGridPosition = null;
        this.gridGridWidth = null;
        this.gridParticlesAcross = null;
        this.gridParticlesDown = null;
        this.layerExploderExplodeLayer = null;
        this.layerExploderRadiusOfNewParticles = null;
        this.layerExploderVelocityDispersion = null;
        this.layerMapAffectsAgeFeather = null;
        this.layerMapAffectsCharacters = null;
        this.layerMapAffectsOlderYoungerThan = null;
        this.layerMapAffectsParticlesFrom = null;
        this.layerMapAffectsSelectionMap = null;
        this.layerMapLayerMapLayer = null;
        this.layerMapTimeOffset = null;
        this.layerMapTimeOffsetType = null;
        this.optionsAutoOrientRotation = optionsAutoOrientRotation;
        this.optionsCannonText = optionsCannonText;
        this.optionsGridText = optionsGridText;
        this.particleExploderAffectsAgeFeather = null;
        this.particleExploderAffectsCharacters = null;
        this.particleExploderAffectsOlderYoungerThan = null;
        this.particleExploderAffectsParticlesFrom = null;
        this.particleExploderAffectsSelectionMap = null;
        this.particleExploderRadiusOfNewParticles = null;
        this.particleExploderVelocityDispersion = null;
        this.persistentPropertyMapperAffectsAgeFeather = null;
        this.persistentPropertyMapperAffectsCharacters = null;
        this.persistentPropertyMapperAffectsOlderYoungerThan = null;
        this.persistentPropertyMapperAffectsParticlesFrom = null;
        this.persistentPropertyMapperAffectsSelectionMap = null;
        this.persistentPropertyMapperBlueMax = null;
        this.persistentPropertyMapperBlueMin = null;
        this.persistentPropertyMapperGreenMax = null;
        this.persistentPropertyMapperGreenMin = null;
        this.persistentPropertyMapperMapBlueTo = null;
        this.persistentPropertyMapperMapGreenTo = null;
        this.persistentPropertyMapperMapRedTo = null;
        this.persistentPropertyMapperRedMax = null;
        this.persistentPropertyMapperRedMin = null;
        this.persistentPropertyMapperUseLayerAsMap = null;
        this.randomSeed = null;
        this.repelAffectsAgeFeather = null;
        this.repelAffectsCharacters = null;
        this.repelAffectsOlderYoungerThan = null;
        this.repelAffectsParticlesFrom = null;
        this.repelAffectsSelectionMap = null;
        this.repelRepelForce = null;
        this.repelRepelForceRadius = null;
        this.repelRepellerAgeFeather = null;
        this.repelRepellerCharacters = null;
        this.repelRepellerOlderYoungerThan = null;
        this.repelRepellerParticlesFrom = null;
        this.repelRepellerSelectionMap = null;
        this.wallAffectsAgeFeather = null;
        this.wallAffectsCharacters = null;
        this.wallAffectsOlderYoungerThan = null;
        this.wallAffectsParticlesFrom = null;
        this.wallAffectsSelectionMap = null;
        this.wallWallBoundary = null;
    }

    /**
     * Creates options for `CreateParticlePlaygroundOptions` with positional values.
     */
    public CreateParticlePlaygroundOptions(String optionsCannonText, String optionsGridText, Boolean optionsAutoOrientRotation, Vector2 cannonCannonPosition, Double cannonBarrelRadius, Double cannonParticlesPerSecond) {
        this.cannonBarrelAngle = null;
        this.cannonBarrelRadius = cannonBarrelRadius;
        this.cannonCannonColor = null;
        this.cannonCannonParticleRadius = null;
        this.cannonCannonPosition = cannonCannonPosition;
        this.cannonDirectionRandomSpread = null;
        this.cannonParticlesPerSecond = cannonParticlesPerSecond;
        this.cannonVelocity = null;
        this.cannonVelocityRandomSpread = null;
        this.ephemeralPropertyMapperAffectsAgeFeather = null;
        this.ephemeralPropertyMapperAffectsCharacters = null;
        this.ephemeralPropertyMapperAffectsOlderYoungerThan = null;
        this.ephemeralPropertyMapperAffectsParticlesFrom = null;
        this.ephemeralPropertyMapperAffectsSelectionMap = null;
        this.ephemeralPropertyMapperBlueMax = null;
        this.ephemeralPropertyMapperBlueMin = null;
        this.ephemeralPropertyMapperBlueOperator = null;
        this.ephemeralPropertyMapperGreenMax = null;
        this.ephemeralPropertyMapperGreenMin = null;
        this.ephemeralPropertyMapperGreenOperator = null;
        this.ephemeralPropertyMapperMapBlueTo = null;
        this.ephemeralPropertyMapperMapGreenTo = null;
        this.ephemeralPropertyMapperMapRedTo = null;
        this.ephemeralPropertyMapperRedMax = null;
        this.ephemeralPropertyMapperRedMin = null;
        this.ephemeralPropertyMapperRedOperator = null;
        this.ephemeralPropertyMapperUseLayerAsMap = null;
        this.gravityAffectsAgeFeather = null;
        this.gravityAffectsCharacters = null;
        this.gravityAffectsOlderYoungerThan = null;
        this.gravityAffectsParticlesFrom = null;
        this.gravityAffectsSelectionMap = null;
        this.gravityGravityDirection = null;
        this.gravityGravityForce = null;
        this.gravityGravityForceRandomSpread = null;
        this.gridGridColor = null;
        this.gridGridHeight = null;
        this.gridGridParticleRadius = null;
        this.gridGridPosition = null;
        this.gridGridWidth = null;
        this.gridParticlesAcross = null;
        this.gridParticlesDown = null;
        this.layerExploderExplodeLayer = null;
        this.layerExploderRadiusOfNewParticles = null;
        this.layerExploderVelocityDispersion = null;
        this.layerMapAffectsAgeFeather = null;
        this.layerMapAffectsCharacters = null;
        this.layerMapAffectsOlderYoungerThan = null;
        this.layerMapAffectsParticlesFrom = null;
        this.layerMapAffectsSelectionMap = null;
        this.layerMapLayerMapLayer = null;
        this.layerMapTimeOffset = null;
        this.layerMapTimeOffsetType = null;
        this.optionsAutoOrientRotation = optionsAutoOrientRotation;
        this.optionsCannonText = optionsCannonText;
        this.optionsGridText = optionsGridText;
        this.particleExploderAffectsAgeFeather = null;
        this.particleExploderAffectsCharacters = null;
        this.particleExploderAffectsOlderYoungerThan = null;
        this.particleExploderAffectsParticlesFrom = null;
        this.particleExploderAffectsSelectionMap = null;
        this.particleExploderRadiusOfNewParticles = null;
        this.particleExploderVelocityDispersion = null;
        this.persistentPropertyMapperAffectsAgeFeather = null;
        this.persistentPropertyMapperAffectsCharacters = null;
        this.persistentPropertyMapperAffectsOlderYoungerThan = null;
        this.persistentPropertyMapperAffectsParticlesFrom = null;
        this.persistentPropertyMapperAffectsSelectionMap = null;
        this.persistentPropertyMapperBlueMax = null;
        this.persistentPropertyMapperBlueMin = null;
        this.persistentPropertyMapperGreenMax = null;
        this.persistentPropertyMapperGreenMin = null;
        this.persistentPropertyMapperMapBlueTo = null;
        this.persistentPropertyMapperMapGreenTo = null;
        this.persistentPropertyMapperMapRedTo = null;
        this.persistentPropertyMapperRedMax = null;
        this.persistentPropertyMapperRedMin = null;
        this.persistentPropertyMapperUseLayerAsMap = null;
        this.randomSeed = null;
        this.repelAffectsAgeFeather = null;
        this.repelAffectsCharacters = null;
        this.repelAffectsOlderYoungerThan = null;
        this.repelAffectsParticlesFrom = null;
        this.repelAffectsSelectionMap = null;
        this.repelRepelForce = null;
        this.repelRepelForceRadius = null;
        this.repelRepellerAgeFeather = null;
        this.repelRepellerCharacters = null;
        this.repelRepellerOlderYoungerThan = null;
        this.repelRepellerParticlesFrom = null;
        this.repelRepellerSelectionMap = null;
        this.wallAffectsAgeFeather = null;
        this.wallAffectsCharacters = null;
        this.wallAffectsOlderYoungerThan = null;
        this.wallAffectsParticlesFrom = null;
        this.wallAffectsSelectionMap = null;
        this.wallWallBoundary = null;
    }

    /**
     * Creates options for `CreateParticlePlaygroundOptions` with positional values.
     */
    public CreateParticlePlaygroundOptions(String optionsCannonText, String optionsGridText, Boolean optionsAutoOrientRotation, Vector2 cannonCannonPosition, Double cannonBarrelRadius, Double cannonParticlesPerSecond, Double cannonBarrelAngle) {
        this.cannonBarrelAngle = cannonBarrelAngle;
        this.cannonBarrelRadius = cannonBarrelRadius;
        this.cannonCannonColor = null;
        this.cannonCannonParticleRadius = null;
        this.cannonCannonPosition = cannonCannonPosition;
        this.cannonDirectionRandomSpread = null;
        this.cannonParticlesPerSecond = cannonParticlesPerSecond;
        this.cannonVelocity = null;
        this.cannonVelocityRandomSpread = null;
        this.ephemeralPropertyMapperAffectsAgeFeather = null;
        this.ephemeralPropertyMapperAffectsCharacters = null;
        this.ephemeralPropertyMapperAffectsOlderYoungerThan = null;
        this.ephemeralPropertyMapperAffectsParticlesFrom = null;
        this.ephemeralPropertyMapperAffectsSelectionMap = null;
        this.ephemeralPropertyMapperBlueMax = null;
        this.ephemeralPropertyMapperBlueMin = null;
        this.ephemeralPropertyMapperBlueOperator = null;
        this.ephemeralPropertyMapperGreenMax = null;
        this.ephemeralPropertyMapperGreenMin = null;
        this.ephemeralPropertyMapperGreenOperator = null;
        this.ephemeralPropertyMapperMapBlueTo = null;
        this.ephemeralPropertyMapperMapGreenTo = null;
        this.ephemeralPropertyMapperMapRedTo = null;
        this.ephemeralPropertyMapperRedMax = null;
        this.ephemeralPropertyMapperRedMin = null;
        this.ephemeralPropertyMapperRedOperator = null;
        this.ephemeralPropertyMapperUseLayerAsMap = null;
        this.gravityAffectsAgeFeather = null;
        this.gravityAffectsCharacters = null;
        this.gravityAffectsOlderYoungerThan = null;
        this.gravityAffectsParticlesFrom = null;
        this.gravityAffectsSelectionMap = null;
        this.gravityGravityDirection = null;
        this.gravityGravityForce = null;
        this.gravityGravityForceRandomSpread = null;
        this.gridGridColor = null;
        this.gridGridHeight = null;
        this.gridGridParticleRadius = null;
        this.gridGridPosition = null;
        this.gridGridWidth = null;
        this.gridParticlesAcross = null;
        this.gridParticlesDown = null;
        this.layerExploderExplodeLayer = null;
        this.layerExploderRadiusOfNewParticles = null;
        this.layerExploderVelocityDispersion = null;
        this.layerMapAffectsAgeFeather = null;
        this.layerMapAffectsCharacters = null;
        this.layerMapAffectsOlderYoungerThan = null;
        this.layerMapAffectsParticlesFrom = null;
        this.layerMapAffectsSelectionMap = null;
        this.layerMapLayerMapLayer = null;
        this.layerMapTimeOffset = null;
        this.layerMapTimeOffsetType = null;
        this.optionsAutoOrientRotation = optionsAutoOrientRotation;
        this.optionsCannonText = optionsCannonText;
        this.optionsGridText = optionsGridText;
        this.particleExploderAffectsAgeFeather = null;
        this.particleExploderAffectsCharacters = null;
        this.particleExploderAffectsOlderYoungerThan = null;
        this.particleExploderAffectsParticlesFrom = null;
        this.particleExploderAffectsSelectionMap = null;
        this.particleExploderRadiusOfNewParticles = null;
        this.particleExploderVelocityDispersion = null;
        this.persistentPropertyMapperAffectsAgeFeather = null;
        this.persistentPropertyMapperAffectsCharacters = null;
        this.persistentPropertyMapperAffectsOlderYoungerThan = null;
        this.persistentPropertyMapperAffectsParticlesFrom = null;
        this.persistentPropertyMapperAffectsSelectionMap = null;
        this.persistentPropertyMapperBlueMax = null;
        this.persistentPropertyMapperBlueMin = null;
        this.persistentPropertyMapperGreenMax = null;
        this.persistentPropertyMapperGreenMin = null;
        this.persistentPropertyMapperMapBlueTo = null;
        this.persistentPropertyMapperMapGreenTo = null;
        this.persistentPropertyMapperMapRedTo = null;
        this.persistentPropertyMapperRedMax = null;
        this.persistentPropertyMapperRedMin = null;
        this.persistentPropertyMapperUseLayerAsMap = null;
        this.randomSeed = null;
        this.repelAffectsAgeFeather = null;
        this.repelAffectsCharacters = null;
        this.repelAffectsOlderYoungerThan = null;
        this.repelAffectsParticlesFrom = null;
        this.repelAffectsSelectionMap = null;
        this.repelRepelForce = null;
        this.repelRepelForceRadius = null;
        this.repelRepellerAgeFeather = null;
        this.repelRepellerCharacters = null;
        this.repelRepellerOlderYoungerThan = null;
        this.repelRepellerParticlesFrom = null;
        this.repelRepellerSelectionMap = null;
        this.wallAffectsAgeFeather = null;
        this.wallAffectsCharacters = null;
        this.wallAffectsOlderYoungerThan = null;
        this.wallAffectsParticlesFrom = null;
        this.wallAffectsSelectionMap = null;
        this.wallWallBoundary = null;
    }

    /**
     * Creates options for `CreateParticlePlaygroundOptions` with positional values.
     */
    public CreateParticlePlaygroundOptions(String optionsCannonText, String optionsGridText, Boolean optionsAutoOrientRotation, Vector2 cannonCannonPosition, Double cannonBarrelRadius, Double cannonParticlesPerSecond, Double cannonBarrelAngle, Double cannonDirectionRandomSpread) {
        this.cannonBarrelAngle = cannonBarrelAngle;
        this.cannonBarrelRadius = cannonBarrelRadius;
        this.cannonCannonColor = null;
        this.cannonCannonParticleRadius = null;
        this.cannonCannonPosition = cannonCannonPosition;
        this.cannonDirectionRandomSpread = cannonDirectionRandomSpread;
        this.cannonParticlesPerSecond = cannonParticlesPerSecond;
        this.cannonVelocity = null;
        this.cannonVelocityRandomSpread = null;
        this.ephemeralPropertyMapperAffectsAgeFeather = null;
        this.ephemeralPropertyMapperAffectsCharacters = null;
        this.ephemeralPropertyMapperAffectsOlderYoungerThan = null;
        this.ephemeralPropertyMapperAffectsParticlesFrom = null;
        this.ephemeralPropertyMapperAffectsSelectionMap = null;
        this.ephemeralPropertyMapperBlueMax = null;
        this.ephemeralPropertyMapperBlueMin = null;
        this.ephemeralPropertyMapperBlueOperator = null;
        this.ephemeralPropertyMapperGreenMax = null;
        this.ephemeralPropertyMapperGreenMin = null;
        this.ephemeralPropertyMapperGreenOperator = null;
        this.ephemeralPropertyMapperMapBlueTo = null;
        this.ephemeralPropertyMapperMapGreenTo = null;
        this.ephemeralPropertyMapperMapRedTo = null;
        this.ephemeralPropertyMapperRedMax = null;
        this.ephemeralPropertyMapperRedMin = null;
        this.ephemeralPropertyMapperRedOperator = null;
        this.ephemeralPropertyMapperUseLayerAsMap = null;
        this.gravityAffectsAgeFeather = null;
        this.gravityAffectsCharacters = null;
        this.gravityAffectsOlderYoungerThan = null;
        this.gravityAffectsParticlesFrom = null;
        this.gravityAffectsSelectionMap = null;
        this.gravityGravityDirection = null;
        this.gravityGravityForce = null;
        this.gravityGravityForceRandomSpread = null;
        this.gridGridColor = null;
        this.gridGridHeight = null;
        this.gridGridParticleRadius = null;
        this.gridGridPosition = null;
        this.gridGridWidth = null;
        this.gridParticlesAcross = null;
        this.gridParticlesDown = null;
        this.layerExploderExplodeLayer = null;
        this.layerExploderRadiusOfNewParticles = null;
        this.layerExploderVelocityDispersion = null;
        this.layerMapAffectsAgeFeather = null;
        this.layerMapAffectsCharacters = null;
        this.layerMapAffectsOlderYoungerThan = null;
        this.layerMapAffectsParticlesFrom = null;
        this.layerMapAffectsSelectionMap = null;
        this.layerMapLayerMapLayer = null;
        this.layerMapTimeOffset = null;
        this.layerMapTimeOffsetType = null;
        this.optionsAutoOrientRotation = optionsAutoOrientRotation;
        this.optionsCannonText = optionsCannonText;
        this.optionsGridText = optionsGridText;
        this.particleExploderAffectsAgeFeather = null;
        this.particleExploderAffectsCharacters = null;
        this.particleExploderAffectsOlderYoungerThan = null;
        this.particleExploderAffectsParticlesFrom = null;
        this.particleExploderAffectsSelectionMap = null;
        this.particleExploderRadiusOfNewParticles = null;
        this.particleExploderVelocityDispersion = null;
        this.persistentPropertyMapperAffectsAgeFeather = null;
        this.persistentPropertyMapperAffectsCharacters = null;
        this.persistentPropertyMapperAffectsOlderYoungerThan = null;
        this.persistentPropertyMapperAffectsParticlesFrom = null;
        this.persistentPropertyMapperAffectsSelectionMap = null;
        this.persistentPropertyMapperBlueMax = null;
        this.persistentPropertyMapperBlueMin = null;
        this.persistentPropertyMapperGreenMax = null;
        this.persistentPropertyMapperGreenMin = null;
        this.persistentPropertyMapperMapBlueTo = null;
        this.persistentPropertyMapperMapGreenTo = null;
        this.persistentPropertyMapperMapRedTo = null;
        this.persistentPropertyMapperRedMax = null;
        this.persistentPropertyMapperRedMin = null;
        this.persistentPropertyMapperUseLayerAsMap = null;
        this.randomSeed = null;
        this.repelAffectsAgeFeather = null;
        this.repelAffectsCharacters = null;
        this.repelAffectsOlderYoungerThan = null;
        this.repelAffectsParticlesFrom = null;
        this.repelAffectsSelectionMap = null;
        this.repelRepelForce = null;
        this.repelRepelForceRadius = null;
        this.repelRepellerAgeFeather = null;
        this.repelRepellerCharacters = null;
        this.repelRepellerOlderYoungerThan = null;
        this.repelRepellerParticlesFrom = null;
        this.repelRepellerSelectionMap = null;
        this.wallAffectsAgeFeather = null;
        this.wallAffectsCharacters = null;
        this.wallAffectsOlderYoungerThan = null;
        this.wallAffectsParticlesFrom = null;
        this.wallAffectsSelectionMap = null;
        this.wallWallBoundary = null;
    }

    /**
     * Creates options for `CreateParticlePlaygroundOptions` with positional values.
     */
    public CreateParticlePlaygroundOptions(String optionsCannonText, String optionsGridText, Boolean optionsAutoOrientRotation, Vector2 cannonCannonPosition, Double cannonBarrelRadius, Double cannonParticlesPerSecond, Double cannonBarrelAngle, Double cannonDirectionRandomSpread, Double cannonVelocity) {
        this.cannonBarrelAngle = cannonBarrelAngle;
        this.cannonBarrelRadius = cannonBarrelRadius;
        this.cannonCannonColor = null;
        this.cannonCannonParticleRadius = null;
        this.cannonCannonPosition = cannonCannonPosition;
        this.cannonDirectionRandomSpread = cannonDirectionRandomSpread;
        this.cannonParticlesPerSecond = cannonParticlesPerSecond;
        this.cannonVelocity = cannonVelocity;
        this.cannonVelocityRandomSpread = null;
        this.ephemeralPropertyMapperAffectsAgeFeather = null;
        this.ephemeralPropertyMapperAffectsCharacters = null;
        this.ephemeralPropertyMapperAffectsOlderYoungerThan = null;
        this.ephemeralPropertyMapperAffectsParticlesFrom = null;
        this.ephemeralPropertyMapperAffectsSelectionMap = null;
        this.ephemeralPropertyMapperBlueMax = null;
        this.ephemeralPropertyMapperBlueMin = null;
        this.ephemeralPropertyMapperBlueOperator = null;
        this.ephemeralPropertyMapperGreenMax = null;
        this.ephemeralPropertyMapperGreenMin = null;
        this.ephemeralPropertyMapperGreenOperator = null;
        this.ephemeralPropertyMapperMapBlueTo = null;
        this.ephemeralPropertyMapperMapGreenTo = null;
        this.ephemeralPropertyMapperMapRedTo = null;
        this.ephemeralPropertyMapperRedMax = null;
        this.ephemeralPropertyMapperRedMin = null;
        this.ephemeralPropertyMapperRedOperator = null;
        this.ephemeralPropertyMapperUseLayerAsMap = null;
        this.gravityAffectsAgeFeather = null;
        this.gravityAffectsCharacters = null;
        this.gravityAffectsOlderYoungerThan = null;
        this.gravityAffectsParticlesFrom = null;
        this.gravityAffectsSelectionMap = null;
        this.gravityGravityDirection = null;
        this.gravityGravityForce = null;
        this.gravityGravityForceRandomSpread = null;
        this.gridGridColor = null;
        this.gridGridHeight = null;
        this.gridGridParticleRadius = null;
        this.gridGridPosition = null;
        this.gridGridWidth = null;
        this.gridParticlesAcross = null;
        this.gridParticlesDown = null;
        this.layerExploderExplodeLayer = null;
        this.layerExploderRadiusOfNewParticles = null;
        this.layerExploderVelocityDispersion = null;
        this.layerMapAffectsAgeFeather = null;
        this.layerMapAffectsCharacters = null;
        this.layerMapAffectsOlderYoungerThan = null;
        this.layerMapAffectsParticlesFrom = null;
        this.layerMapAffectsSelectionMap = null;
        this.layerMapLayerMapLayer = null;
        this.layerMapTimeOffset = null;
        this.layerMapTimeOffsetType = null;
        this.optionsAutoOrientRotation = optionsAutoOrientRotation;
        this.optionsCannonText = optionsCannonText;
        this.optionsGridText = optionsGridText;
        this.particleExploderAffectsAgeFeather = null;
        this.particleExploderAffectsCharacters = null;
        this.particleExploderAffectsOlderYoungerThan = null;
        this.particleExploderAffectsParticlesFrom = null;
        this.particleExploderAffectsSelectionMap = null;
        this.particleExploderRadiusOfNewParticles = null;
        this.particleExploderVelocityDispersion = null;
        this.persistentPropertyMapperAffectsAgeFeather = null;
        this.persistentPropertyMapperAffectsCharacters = null;
        this.persistentPropertyMapperAffectsOlderYoungerThan = null;
        this.persistentPropertyMapperAffectsParticlesFrom = null;
        this.persistentPropertyMapperAffectsSelectionMap = null;
        this.persistentPropertyMapperBlueMax = null;
        this.persistentPropertyMapperBlueMin = null;
        this.persistentPropertyMapperGreenMax = null;
        this.persistentPropertyMapperGreenMin = null;
        this.persistentPropertyMapperMapBlueTo = null;
        this.persistentPropertyMapperMapGreenTo = null;
        this.persistentPropertyMapperMapRedTo = null;
        this.persistentPropertyMapperRedMax = null;
        this.persistentPropertyMapperRedMin = null;
        this.persistentPropertyMapperUseLayerAsMap = null;
        this.randomSeed = null;
        this.repelAffectsAgeFeather = null;
        this.repelAffectsCharacters = null;
        this.repelAffectsOlderYoungerThan = null;
        this.repelAffectsParticlesFrom = null;
        this.repelAffectsSelectionMap = null;
        this.repelRepelForce = null;
        this.repelRepelForceRadius = null;
        this.repelRepellerAgeFeather = null;
        this.repelRepellerCharacters = null;
        this.repelRepellerOlderYoungerThan = null;
        this.repelRepellerParticlesFrom = null;
        this.repelRepellerSelectionMap = null;
        this.wallAffectsAgeFeather = null;
        this.wallAffectsCharacters = null;
        this.wallAffectsOlderYoungerThan = null;
        this.wallAffectsParticlesFrom = null;
        this.wallAffectsSelectionMap = null;
        this.wallWallBoundary = null;
    }

    /**
     * Creates options for `CreateParticlePlaygroundOptions` with positional values.
     */
    public CreateParticlePlaygroundOptions(String optionsCannonText, String optionsGridText, Boolean optionsAutoOrientRotation, Vector2 cannonCannonPosition, Double cannonBarrelRadius, Double cannonParticlesPerSecond, Double cannonBarrelAngle, Double cannonDirectionRandomSpread, Double cannonVelocity, Double cannonVelocityRandomSpread) {
        this.cannonBarrelAngle = cannonBarrelAngle;
        this.cannonBarrelRadius = cannonBarrelRadius;
        this.cannonCannonColor = null;
        this.cannonCannonParticleRadius = null;
        this.cannonCannonPosition = cannonCannonPosition;
        this.cannonDirectionRandomSpread = cannonDirectionRandomSpread;
        this.cannonParticlesPerSecond = cannonParticlesPerSecond;
        this.cannonVelocity = cannonVelocity;
        this.cannonVelocityRandomSpread = cannonVelocityRandomSpread;
        this.ephemeralPropertyMapperAffectsAgeFeather = null;
        this.ephemeralPropertyMapperAffectsCharacters = null;
        this.ephemeralPropertyMapperAffectsOlderYoungerThan = null;
        this.ephemeralPropertyMapperAffectsParticlesFrom = null;
        this.ephemeralPropertyMapperAffectsSelectionMap = null;
        this.ephemeralPropertyMapperBlueMax = null;
        this.ephemeralPropertyMapperBlueMin = null;
        this.ephemeralPropertyMapperBlueOperator = null;
        this.ephemeralPropertyMapperGreenMax = null;
        this.ephemeralPropertyMapperGreenMin = null;
        this.ephemeralPropertyMapperGreenOperator = null;
        this.ephemeralPropertyMapperMapBlueTo = null;
        this.ephemeralPropertyMapperMapGreenTo = null;
        this.ephemeralPropertyMapperMapRedTo = null;
        this.ephemeralPropertyMapperRedMax = null;
        this.ephemeralPropertyMapperRedMin = null;
        this.ephemeralPropertyMapperRedOperator = null;
        this.ephemeralPropertyMapperUseLayerAsMap = null;
        this.gravityAffectsAgeFeather = null;
        this.gravityAffectsCharacters = null;
        this.gravityAffectsOlderYoungerThan = null;
        this.gravityAffectsParticlesFrom = null;
        this.gravityAffectsSelectionMap = null;
        this.gravityGravityDirection = null;
        this.gravityGravityForce = null;
        this.gravityGravityForceRandomSpread = null;
        this.gridGridColor = null;
        this.gridGridHeight = null;
        this.gridGridParticleRadius = null;
        this.gridGridPosition = null;
        this.gridGridWidth = null;
        this.gridParticlesAcross = null;
        this.gridParticlesDown = null;
        this.layerExploderExplodeLayer = null;
        this.layerExploderRadiusOfNewParticles = null;
        this.layerExploderVelocityDispersion = null;
        this.layerMapAffectsAgeFeather = null;
        this.layerMapAffectsCharacters = null;
        this.layerMapAffectsOlderYoungerThan = null;
        this.layerMapAffectsParticlesFrom = null;
        this.layerMapAffectsSelectionMap = null;
        this.layerMapLayerMapLayer = null;
        this.layerMapTimeOffset = null;
        this.layerMapTimeOffsetType = null;
        this.optionsAutoOrientRotation = optionsAutoOrientRotation;
        this.optionsCannonText = optionsCannonText;
        this.optionsGridText = optionsGridText;
        this.particleExploderAffectsAgeFeather = null;
        this.particleExploderAffectsCharacters = null;
        this.particleExploderAffectsOlderYoungerThan = null;
        this.particleExploderAffectsParticlesFrom = null;
        this.particleExploderAffectsSelectionMap = null;
        this.particleExploderRadiusOfNewParticles = null;
        this.particleExploderVelocityDispersion = null;
        this.persistentPropertyMapperAffectsAgeFeather = null;
        this.persistentPropertyMapperAffectsCharacters = null;
        this.persistentPropertyMapperAffectsOlderYoungerThan = null;
        this.persistentPropertyMapperAffectsParticlesFrom = null;
        this.persistentPropertyMapperAffectsSelectionMap = null;
        this.persistentPropertyMapperBlueMax = null;
        this.persistentPropertyMapperBlueMin = null;
        this.persistentPropertyMapperGreenMax = null;
        this.persistentPropertyMapperGreenMin = null;
        this.persistentPropertyMapperMapBlueTo = null;
        this.persistentPropertyMapperMapGreenTo = null;
        this.persistentPropertyMapperMapRedTo = null;
        this.persistentPropertyMapperRedMax = null;
        this.persistentPropertyMapperRedMin = null;
        this.persistentPropertyMapperUseLayerAsMap = null;
        this.randomSeed = null;
        this.repelAffectsAgeFeather = null;
        this.repelAffectsCharacters = null;
        this.repelAffectsOlderYoungerThan = null;
        this.repelAffectsParticlesFrom = null;
        this.repelAffectsSelectionMap = null;
        this.repelRepelForce = null;
        this.repelRepelForceRadius = null;
        this.repelRepellerAgeFeather = null;
        this.repelRepellerCharacters = null;
        this.repelRepellerOlderYoungerThan = null;
        this.repelRepellerParticlesFrom = null;
        this.repelRepellerSelectionMap = null;
        this.wallAffectsAgeFeather = null;
        this.wallAffectsCharacters = null;
        this.wallAffectsOlderYoungerThan = null;
        this.wallAffectsParticlesFrom = null;
        this.wallAffectsSelectionMap = null;
        this.wallWallBoundary = null;
    }

    /**
     * Creates options for `CreateParticlePlaygroundOptions` with positional values.
     */
    public CreateParticlePlaygroundOptions(String optionsCannonText, String optionsGridText, Boolean optionsAutoOrientRotation, Vector2 cannonCannonPosition, Double cannonBarrelRadius, Double cannonParticlesPerSecond, Double cannonBarrelAngle, Double cannonDirectionRandomSpread, Double cannonVelocity, Double cannonVelocityRandomSpread, Color4 cannonCannonColor) {
        this.cannonBarrelAngle = cannonBarrelAngle;
        this.cannonBarrelRadius = cannonBarrelRadius;
        this.cannonCannonColor = cannonCannonColor;
        this.cannonCannonParticleRadius = null;
        this.cannonCannonPosition = cannonCannonPosition;
        this.cannonDirectionRandomSpread = cannonDirectionRandomSpread;
        this.cannonParticlesPerSecond = cannonParticlesPerSecond;
        this.cannonVelocity = cannonVelocity;
        this.cannonVelocityRandomSpread = cannonVelocityRandomSpread;
        this.ephemeralPropertyMapperAffectsAgeFeather = null;
        this.ephemeralPropertyMapperAffectsCharacters = null;
        this.ephemeralPropertyMapperAffectsOlderYoungerThan = null;
        this.ephemeralPropertyMapperAffectsParticlesFrom = null;
        this.ephemeralPropertyMapperAffectsSelectionMap = null;
        this.ephemeralPropertyMapperBlueMax = null;
        this.ephemeralPropertyMapperBlueMin = null;
        this.ephemeralPropertyMapperBlueOperator = null;
        this.ephemeralPropertyMapperGreenMax = null;
        this.ephemeralPropertyMapperGreenMin = null;
        this.ephemeralPropertyMapperGreenOperator = null;
        this.ephemeralPropertyMapperMapBlueTo = null;
        this.ephemeralPropertyMapperMapGreenTo = null;
        this.ephemeralPropertyMapperMapRedTo = null;
        this.ephemeralPropertyMapperRedMax = null;
        this.ephemeralPropertyMapperRedMin = null;
        this.ephemeralPropertyMapperRedOperator = null;
        this.ephemeralPropertyMapperUseLayerAsMap = null;
        this.gravityAffectsAgeFeather = null;
        this.gravityAffectsCharacters = null;
        this.gravityAffectsOlderYoungerThan = null;
        this.gravityAffectsParticlesFrom = null;
        this.gravityAffectsSelectionMap = null;
        this.gravityGravityDirection = null;
        this.gravityGravityForce = null;
        this.gravityGravityForceRandomSpread = null;
        this.gridGridColor = null;
        this.gridGridHeight = null;
        this.gridGridParticleRadius = null;
        this.gridGridPosition = null;
        this.gridGridWidth = null;
        this.gridParticlesAcross = null;
        this.gridParticlesDown = null;
        this.layerExploderExplodeLayer = null;
        this.layerExploderRadiusOfNewParticles = null;
        this.layerExploderVelocityDispersion = null;
        this.layerMapAffectsAgeFeather = null;
        this.layerMapAffectsCharacters = null;
        this.layerMapAffectsOlderYoungerThan = null;
        this.layerMapAffectsParticlesFrom = null;
        this.layerMapAffectsSelectionMap = null;
        this.layerMapLayerMapLayer = null;
        this.layerMapTimeOffset = null;
        this.layerMapTimeOffsetType = null;
        this.optionsAutoOrientRotation = optionsAutoOrientRotation;
        this.optionsCannonText = optionsCannonText;
        this.optionsGridText = optionsGridText;
        this.particleExploderAffectsAgeFeather = null;
        this.particleExploderAffectsCharacters = null;
        this.particleExploderAffectsOlderYoungerThan = null;
        this.particleExploderAffectsParticlesFrom = null;
        this.particleExploderAffectsSelectionMap = null;
        this.particleExploderRadiusOfNewParticles = null;
        this.particleExploderVelocityDispersion = null;
        this.persistentPropertyMapperAffectsAgeFeather = null;
        this.persistentPropertyMapperAffectsCharacters = null;
        this.persistentPropertyMapperAffectsOlderYoungerThan = null;
        this.persistentPropertyMapperAffectsParticlesFrom = null;
        this.persistentPropertyMapperAffectsSelectionMap = null;
        this.persistentPropertyMapperBlueMax = null;
        this.persistentPropertyMapperBlueMin = null;
        this.persistentPropertyMapperGreenMax = null;
        this.persistentPropertyMapperGreenMin = null;
        this.persistentPropertyMapperMapBlueTo = null;
        this.persistentPropertyMapperMapGreenTo = null;
        this.persistentPropertyMapperMapRedTo = null;
        this.persistentPropertyMapperRedMax = null;
        this.persistentPropertyMapperRedMin = null;
        this.persistentPropertyMapperUseLayerAsMap = null;
        this.randomSeed = null;
        this.repelAffectsAgeFeather = null;
        this.repelAffectsCharacters = null;
        this.repelAffectsOlderYoungerThan = null;
        this.repelAffectsParticlesFrom = null;
        this.repelAffectsSelectionMap = null;
        this.repelRepelForce = null;
        this.repelRepelForceRadius = null;
        this.repelRepellerAgeFeather = null;
        this.repelRepellerCharacters = null;
        this.repelRepellerOlderYoungerThan = null;
        this.repelRepellerParticlesFrom = null;
        this.repelRepellerSelectionMap = null;
        this.wallAffectsAgeFeather = null;
        this.wallAffectsCharacters = null;
        this.wallAffectsOlderYoungerThan = null;
        this.wallAffectsParticlesFrom = null;
        this.wallAffectsSelectionMap = null;
        this.wallWallBoundary = null;
    }

    /**
     * Creates options for `CreateParticlePlaygroundOptions` with positional values.
     */
    public CreateParticlePlaygroundOptions(String optionsCannonText, String optionsGridText, Boolean optionsAutoOrientRotation, Vector2 cannonCannonPosition, Double cannonBarrelRadius, Double cannonParticlesPerSecond, Double cannonBarrelAngle, Double cannonDirectionRandomSpread, Double cannonVelocity, Double cannonVelocityRandomSpread, Color4 cannonCannonColor, Double cannonCannonParticleRadius) {
        this.cannonBarrelAngle = cannonBarrelAngle;
        this.cannonBarrelRadius = cannonBarrelRadius;
        this.cannonCannonColor = cannonCannonColor;
        this.cannonCannonParticleRadius = cannonCannonParticleRadius;
        this.cannonCannonPosition = cannonCannonPosition;
        this.cannonDirectionRandomSpread = cannonDirectionRandomSpread;
        this.cannonParticlesPerSecond = cannonParticlesPerSecond;
        this.cannonVelocity = cannonVelocity;
        this.cannonVelocityRandomSpread = cannonVelocityRandomSpread;
        this.ephemeralPropertyMapperAffectsAgeFeather = null;
        this.ephemeralPropertyMapperAffectsCharacters = null;
        this.ephemeralPropertyMapperAffectsOlderYoungerThan = null;
        this.ephemeralPropertyMapperAffectsParticlesFrom = null;
        this.ephemeralPropertyMapperAffectsSelectionMap = null;
        this.ephemeralPropertyMapperBlueMax = null;
        this.ephemeralPropertyMapperBlueMin = null;
        this.ephemeralPropertyMapperBlueOperator = null;
        this.ephemeralPropertyMapperGreenMax = null;
        this.ephemeralPropertyMapperGreenMin = null;
        this.ephemeralPropertyMapperGreenOperator = null;
        this.ephemeralPropertyMapperMapBlueTo = null;
        this.ephemeralPropertyMapperMapGreenTo = null;
        this.ephemeralPropertyMapperMapRedTo = null;
        this.ephemeralPropertyMapperRedMax = null;
        this.ephemeralPropertyMapperRedMin = null;
        this.ephemeralPropertyMapperRedOperator = null;
        this.ephemeralPropertyMapperUseLayerAsMap = null;
        this.gravityAffectsAgeFeather = null;
        this.gravityAffectsCharacters = null;
        this.gravityAffectsOlderYoungerThan = null;
        this.gravityAffectsParticlesFrom = null;
        this.gravityAffectsSelectionMap = null;
        this.gravityGravityDirection = null;
        this.gravityGravityForce = null;
        this.gravityGravityForceRandomSpread = null;
        this.gridGridColor = null;
        this.gridGridHeight = null;
        this.gridGridParticleRadius = null;
        this.gridGridPosition = null;
        this.gridGridWidth = null;
        this.gridParticlesAcross = null;
        this.gridParticlesDown = null;
        this.layerExploderExplodeLayer = null;
        this.layerExploderRadiusOfNewParticles = null;
        this.layerExploderVelocityDispersion = null;
        this.layerMapAffectsAgeFeather = null;
        this.layerMapAffectsCharacters = null;
        this.layerMapAffectsOlderYoungerThan = null;
        this.layerMapAffectsParticlesFrom = null;
        this.layerMapAffectsSelectionMap = null;
        this.layerMapLayerMapLayer = null;
        this.layerMapTimeOffset = null;
        this.layerMapTimeOffsetType = null;
        this.optionsAutoOrientRotation = optionsAutoOrientRotation;
        this.optionsCannonText = optionsCannonText;
        this.optionsGridText = optionsGridText;
        this.particleExploderAffectsAgeFeather = null;
        this.particleExploderAffectsCharacters = null;
        this.particleExploderAffectsOlderYoungerThan = null;
        this.particleExploderAffectsParticlesFrom = null;
        this.particleExploderAffectsSelectionMap = null;
        this.particleExploderRadiusOfNewParticles = null;
        this.particleExploderVelocityDispersion = null;
        this.persistentPropertyMapperAffectsAgeFeather = null;
        this.persistentPropertyMapperAffectsCharacters = null;
        this.persistentPropertyMapperAffectsOlderYoungerThan = null;
        this.persistentPropertyMapperAffectsParticlesFrom = null;
        this.persistentPropertyMapperAffectsSelectionMap = null;
        this.persistentPropertyMapperBlueMax = null;
        this.persistentPropertyMapperBlueMin = null;
        this.persistentPropertyMapperGreenMax = null;
        this.persistentPropertyMapperGreenMin = null;
        this.persistentPropertyMapperMapBlueTo = null;
        this.persistentPropertyMapperMapGreenTo = null;
        this.persistentPropertyMapperMapRedTo = null;
        this.persistentPropertyMapperRedMax = null;
        this.persistentPropertyMapperRedMin = null;
        this.persistentPropertyMapperUseLayerAsMap = null;
        this.randomSeed = null;
        this.repelAffectsAgeFeather = null;
        this.repelAffectsCharacters = null;
        this.repelAffectsOlderYoungerThan = null;
        this.repelAffectsParticlesFrom = null;
        this.repelAffectsSelectionMap = null;
        this.repelRepelForce = null;
        this.repelRepelForceRadius = null;
        this.repelRepellerAgeFeather = null;
        this.repelRepellerCharacters = null;
        this.repelRepellerOlderYoungerThan = null;
        this.repelRepellerParticlesFrom = null;
        this.repelRepellerSelectionMap = null;
        this.wallAffectsAgeFeather = null;
        this.wallAffectsCharacters = null;
        this.wallAffectsOlderYoungerThan = null;
        this.wallAffectsParticlesFrom = null;
        this.wallAffectsSelectionMap = null;
        this.wallWallBoundary = null;
    }

    /**
     * Creates options for `CreateParticlePlaygroundOptions` with positional values.
     */
    public CreateParticlePlaygroundOptions(String optionsCannonText, String optionsGridText, Boolean optionsAutoOrientRotation, Vector2 cannonCannonPosition, Double cannonBarrelRadius, Double cannonParticlesPerSecond, Double cannonBarrelAngle, Double cannonDirectionRandomSpread, Double cannonVelocity, Double cannonVelocityRandomSpread, Color4 cannonCannonColor, Double cannonCannonParticleRadius, Vector2 gridGridPosition) {
        this.cannonBarrelAngle = cannonBarrelAngle;
        this.cannonBarrelRadius = cannonBarrelRadius;
        this.cannonCannonColor = cannonCannonColor;
        this.cannonCannonParticleRadius = cannonCannonParticleRadius;
        this.cannonCannonPosition = cannonCannonPosition;
        this.cannonDirectionRandomSpread = cannonDirectionRandomSpread;
        this.cannonParticlesPerSecond = cannonParticlesPerSecond;
        this.cannonVelocity = cannonVelocity;
        this.cannonVelocityRandomSpread = cannonVelocityRandomSpread;
        this.ephemeralPropertyMapperAffectsAgeFeather = null;
        this.ephemeralPropertyMapperAffectsCharacters = null;
        this.ephemeralPropertyMapperAffectsOlderYoungerThan = null;
        this.ephemeralPropertyMapperAffectsParticlesFrom = null;
        this.ephemeralPropertyMapperAffectsSelectionMap = null;
        this.ephemeralPropertyMapperBlueMax = null;
        this.ephemeralPropertyMapperBlueMin = null;
        this.ephemeralPropertyMapperBlueOperator = null;
        this.ephemeralPropertyMapperGreenMax = null;
        this.ephemeralPropertyMapperGreenMin = null;
        this.ephemeralPropertyMapperGreenOperator = null;
        this.ephemeralPropertyMapperMapBlueTo = null;
        this.ephemeralPropertyMapperMapGreenTo = null;
        this.ephemeralPropertyMapperMapRedTo = null;
        this.ephemeralPropertyMapperRedMax = null;
        this.ephemeralPropertyMapperRedMin = null;
        this.ephemeralPropertyMapperRedOperator = null;
        this.ephemeralPropertyMapperUseLayerAsMap = null;
        this.gravityAffectsAgeFeather = null;
        this.gravityAffectsCharacters = null;
        this.gravityAffectsOlderYoungerThan = null;
        this.gravityAffectsParticlesFrom = null;
        this.gravityAffectsSelectionMap = null;
        this.gravityGravityDirection = null;
        this.gravityGravityForce = null;
        this.gravityGravityForceRandomSpread = null;
        this.gridGridColor = null;
        this.gridGridHeight = null;
        this.gridGridParticleRadius = null;
        this.gridGridPosition = gridGridPosition;
        this.gridGridWidth = null;
        this.gridParticlesAcross = null;
        this.gridParticlesDown = null;
        this.layerExploderExplodeLayer = null;
        this.layerExploderRadiusOfNewParticles = null;
        this.layerExploderVelocityDispersion = null;
        this.layerMapAffectsAgeFeather = null;
        this.layerMapAffectsCharacters = null;
        this.layerMapAffectsOlderYoungerThan = null;
        this.layerMapAffectsParticlesFrom = null;
        this.layerMapAffectsSelectionMap = null;
        this.layerMapLayerMapLayer = null;
        this.layerMapTimeOffset = null;
        this.layerMapTimeOffsetType = null;
        this.optionsAutoOrientRotation = optionsAutoOrientRotation;
        this.optionsCannonText = optionsCannonText;
        this.optionsGridText = optionsGridText;
        this.particleExploderAffectsAgeFeather = null;
        this.particleExploderAffectsCharacters = null;
        this.particleExploderAffectsOlderYoungerThan = null;
        this.particleExploderAffectsParticlesFrom = null;
        this.particleExploderAffectsSelectionMap = null;
        this.particleExploderRadiusOfNewParticles = null;
        this.particleExploderVelocityDispersion = null;
        this.persistentPropertyMapperAffectsAgeFeather = null;
        this.persistentPropertyMapperAffectsCharacters = null;
        this.persistentPropertyMapperAffectsOlderYoungerThan = null;
        this.persistentPropertyMapperAffectsParticlesFrom = null;
        this.persistentPropertyMapperAffectsSelectionMap = null;
        this.persistentPropertyMapperBlueMax = null;
        this.persistentPropertyMapperBlueMin = null;
        this.persistentPropertyMapperGreenMax = null;
        this.persistentPropertyMapperGreenMin = null;
        this.persistentPropertyMapperMapBlueTo = null;
        this.persistentPropertyMapperMapGreenTo = null;
        this.persistentPropertyMapperMapRedTo = null;
        this.persistentPropertyMapperRedMax = null;
        this.persistentPropertyMapperRedMin = null;
        this.persistentPropertyMapperUseLayerAsMap = null;
        this.randomSeed = null;
        this.repelAffectsAgeFeather = null;
        this.repelAffectsCharacters = null;
        this.repelAffectsOlderYoungerThan = null;
        this.repelAffectsParticlesFrom = null;
        this.repelAffectsSelectionMap = null;
        this.repelRepelForce = null;
        this.repelRepelForceRadius = null;
        this.repelRepellerAgeFeather = null;
        this.repelRepellerCharacters = null;
        this.repelRepellerOlderYoungerThan = null;
        this.repelRepellerParticlesFrom = null;
        this.repelRepellerSelectionMap = null;
        this.wallAffectsAgeFeather = null;
        this.wallAffectsCharacters = null;
        this.wallAffectsOlderYoungerThan = null;
        this.wallAffectsParticlesFrom = null;
        this.wallAffectsSelectionMap = null;
        this.wallWallBoundary = null;
    }

    /**
     * Creates options for `CreateParticlePlaygroundOptions` with positional values.
     */
    public CreateParticlePlaygroundOptions(String optionsCannonText, String optionsGridText, Boolean optionsAutoOrientRotation, Vector2 cannonCannonPosition, Double cannonBarrelRadius, Double cannonParticlesPerSecond, Double cannonBarrelAngle, Double cannonDirectionRandomSpread, Double cannonVelocity, Double cannonVelocityRandomSpread, Color4 cannonCannonColor, Double cannonCannonParticleRadius, Vector2 gridGridPosition, Double gridGridWidth) {
        this.cannonBarrelAngle = cannonBarrelAngle;
        this.cannonBarrelRadius = cannonBarrelRadius;
        this.cannonCannonColor = cannonCannonColor;
        this.cannonCannonParticleRadius = cannonCannonParticleRadius;
        this.cannonCannonPosition = cannonCannonPosition;
        this.cannonDirectionRandomSpread = cannonDirectionRandomSpread;
        this.cannonParticlesPerSecond = cannonParticlesPerSecond;
        this.cannonVelocity = cannonVelocity;
        this.cannonVelocityRandomSpread = cannonVelocityRandomSpread;
        this.ephemeralPropertyMapperAffectsAgeFeather = null;
        this.ephemeralPropertyMapperAffectsCharacters = null;
        this.ephemeralPropertyMapperAffectsOlderYoungerThan = null;
        this.ephemeralPropertyMapperAffectsParticlesFrom = null;
        this.ephemeralPropertyMapperAffectsSelectionMap = null;
        this.ephemeralPropertyMapperBlueMax = null;
        this.ephemeralPropertyMapperBlueMin = null;
        this.ephemeralPropertyMapperBlueOperator = null;
        this.ephemeralPropertyMapperGreenMax = null;
        this.ephemeralPropertyMapperGreenMin = null;
        this.ephemeralPropertyMapperGreenOperator = null;
        this.ephemeralPropertyMapperMapBlueTo = null;
        this.ephemeralPropertyMapperMapGreenTo = null;
        this.ephemeralPropertyMapperMapRedTo = null;
        this.ephemeralPropertyMapperRedMax = null;
        this.ephemeralPropertyMapperRedMin = null;
        this.ephemeralPropertyMapperRedOperator = null;
        this.ephemeralPropertyMapperUseLayerAsMap = null;
        this.gravityAffectsAgeFeather = null;
        this.gravityAffectsCharacters = null;
        this.gravityAffectsOlderYoungerThan = null;
        this.gravityAffectsParticlesFrom = null;
        this.gravityAffectsSelectionMap = null;
        this.gravityGravityDirection = null;
        this.gravityGravityForce = null;
        this.gravityGravityForceRandomSpread = null;
        this.gridGridColor = null;
        this.gridGridHeight = null;
        this.gridGridParticleRadius = null;
        this.gridGridPosition = gridGridPosition;
        this.gridGridWidth = gridGridWidth;
        this.gridParticlesAcross = null;
        this.gridParticlesDown = null;
        this.layerExploderExplodeLayer = null;
        this.layerExploderRadiusOfNewParticles = null;
        this.layerExploderVelocityDispersion = null;
        this.layerMapAffectsAgeFeather = null;
        this.layerMapAffectsCharacters = null;
        this.layerMapAffectsOlderYoungerThan = null;
        this.layerMapAffectsParticlesFrom = null;
        this.layerMapAffectsSelectionMap = null;
        this.layerMapLayerMapLayer = null;
        this.layerMapTimeOffset = null;
        this.layerMapTimeOffsetType = null;
        this.optionsAutoOrientRotation = optionsAutoOrientRotation;
        this.optionsCannonText = optionsCannonText;
        this.optionsGridText = optionsGridText;
        this.particleExploderAffectsAgeFeather = null;
        this.particleExploderAffectsCharacters = null;
        this.particleExploderAffectsOlderYoungerThan = null;
        this.particleExploderAffectsParticlesFrom = null;
        this.particleExploderAffectsSelectionMap = null;
        this.particleExploderRadiusOfNewParticles = null;
        this.particleExploderVelocityDispersion = null;
        this.persistentPropertyMapperAffectsAgeFeather = null;
        this.persistentPropertyMapperAffectsCharacters = null;
        this.persistentPropertyMapperAffectsOlderYoungerThan = null;
        this.persistentPropertyMapperAffectsParticlesFrom = null;
        this.persistentPropertyMapperAffectsSelectionMap = null;
        this.persistentPropertyMapperBlueMax = null;
        this.persistentPropertyMapperBlueMin = null;
        this.persistentPropertyMapperGreenMax = null;
        this.persistentPropertyMapperGreenMin = null;
        this.persistentPropertyMapperMapBlueTo = null;
        this.persistentPropertyMapperMapGreenTo = null;
        this.persistentPropertyMapperMapRedTo = null;
        this.persistentPropertyMapperRedMax = null;
        this.persistentPropertyMapperRedMin = null;
        this.persistentPropertyMapperUseLayerAsMap = null;
        this.randomSeed = null;
        this.repelAffectsAgeFeather = null;
        this.repelAffectsCharacters = null;
        this.repelAffectsOlderYoungerThan = null;
        this.repelAffectsParticlesFrom = null;
        this.repelAffectsSelectionMap = null;
        this.repelRepelForce = null;
        this.repelRepelForceRadius = null;
        this.repelRepellerAgeFeather = null;
        this.repelRepellerCharacters = null;
        this.repelRepellerOlderYoungerThan = null;
        this.repelRepellerParticlesFrom = null;
        this.repelRepellerSelectionMap = null;
        this.wallAffectsAgeFeather = null;
        this.wallAffectsCharacters = null;
        this.wallAffectsOlderYoungerThan = null;
        this.wallAffectsParticlesFrom = null;
        this.wallAffectsSelectionMap = null;
        this.wallWallBoundary = null;
    }

    /**
     * Creates options for `CreateParticlePlaygroundOptions` with positional values.
     */
    public CreateParticlePlaygroundOptions(String optionsCannonText, String optionsGridText, Boolean optionsAutoOrientRotation, Vector2 cannonCannonPosition, Double cannonBarrelRadius, Double cannonParticlesPerSecond, Double cannonBarrelAngle, Double cannonDirectionRandomSpread, Double cannonVelocity, Double cannonVelocityRandomSpread, Color4 cannonCannonColor, Double cannonCannonParticleRadius, Vector2 gridGridPosition, Double gridGridWidth, Double gridGridHeight) {
        this.cannonBarrelAngle = cannonBarrelAngle;
        this.cannonBarrelRadius = cannonBarrelRadius;
        this.cannonCannonColor = cannonCannonColor;
        this.cannonCannonParticleRadius = cannonCannonParticleRadius;
        this.cannonCannonPosition = cannonCannonPosition;
        this.cannonDirectionRandomSpread = cannonDirectionRandomSpread;
        this.cannonParticlesPerSecond = cannonParticlesPerSecond;
        this.cannonVelocity = cannonVelocity;
        this.cannonVelocityRandomSpread = cannonVelocityRandomSpread;
        this.ephemeralPropertyMapperAffectsAgeFeather = null;
        this.ephemeralPropertyMapperAffectsCharacters = null;
        this.ephemeralPropertyMapperAffectsOlderYoungerThan = null;
        this.ephemeralPropertyMapperAffectsParticlesFrom = null;
        this.ephemeralPropertyMapperAffectsSelectionMap = null;
        this.ephemeralPropertyMapperBlueMax = null;
        this.ephemeralPropertyMapperBlueMin = null;
        this.ephemeralPropertyMapperBlueOperator = null;
        this.ephemeralPropertyMapperGreenMax = null;
        this.ephemeralPropertyMapperGreenMin = null;
        this.ephemeralPropertyMapperGreenOperator = null;
        this.ephemeralPropertyMapperMapBlueTo = null;
        this.ephemeralPropertyMapperMapGreenTo = null;
        this.ephemeralPropertyMapperMapRedTo = null;
        this.ephemeralPropertyMapperRedMax = null;
        this.ephemeralPropertyMapperRedMin = null;
        this.ephemeralPropertyMapperRedOperator = null;
        this.ephemeralPropertyMapperUseLayerAsMap = null;
        this.gravityAffectsAgeFeather = null;
        this.gravityAffectsCharacters = null;
        this.gravityAffectsOlderYoungerThan = null;
        this.gravityAffectsParticlesFrom = null;
        this.gravityAffectsSelectionMap = null;
        this.gravityGravityDirection = null;
        this.gravityGravityForce = null;
        this.gravityGravityForceRandomSpread = null;
        this.gridGridColor = null;
        this.gridGridHeight = gridGridHeight;
        this.gridGridParticleRadius = null;
        this.gridGridPosition = gridGridPosition;
        this.gridGridWidth = gridGridWidth;
        this.gridParticlesAcross = null;
        this.gridParticlesDown = null;
        this.layerExploderExplodeLayer = null;
        this.layerExploderRadiusOfNewParticles = null;
        this.layerExploderVelocityDispersion = null;
        this.layerMapAffectsAgeFeather = null;
        this.layerMapAffectsCharacters = null;
        this.layerMapAffectsOlderYoungerThan = null;
        this.layerMapAffectsParticlesFrom = null;
        this.layerMapAffectsSelectionMap = null;
        this.layerMapLayerMapLayer = null;
        this.layerMapTimeOffset = null;
        this.layerMapTimeOffsetType = null;
        this.optionsAutoOrientRotation = optionsAutoOrientRotation;
        this.optionsCannonText = optionsCannonText;
        this.optionsGridText = optionsGridText;
        this.particleExploderAffectsAgeFeather = null;
        this.particleExploderAffectsCharacters = null;
        this.particleExploderAffectsOlderYoungerThan = null;
        this.particleExploderAffectsParticlesFrom = null;
        this.particleExploderAffectsSelectionMap = null;
        this.particleExploderRadiusOfNewParticles = null;
        this.particleExploderVelocityDispersion = null;
        this.persistentPropertyMapperAffectsAgeFeather = null;
        this.persistentPropertyMapperAffectsCharacters = null;
        this.persistentPropertyMapperAffectsOlderYoungerThan = null;
        this.persistentPropertyMapperAffectsParticlesFrom = null;
        this.persistentPropertyMapperAffectsSelectionMap = null;
        this.persistentPropertyMapperBlueMax = null;
        this.persistentPropertyMapperBlueMin = null;
        this.persistentPropertyMapperGreenMax = null;
        this.persistentPropertyMapperGreenMin = null;
        this.persistentPropertyMapperMapBlueTo = null;
        this.persistentPropertyMapperMapGreenTo = null;
        this.persistentPropertyMapperMapRedTo = null;
        this.persistentPropertyMapperRedMax = null;
        this.persistentPropertyMapperRedMin = null;
        this.persistentPropertyMapperUseLayerAsMap = null;
        this.randomSeed = null;
        this.repelAffectsAgeFeather = null;
        this.repelAffectsCharacters = null;
        this.repelAffectsOlderYoungerThan = null;
        this.repelAffectsParticlesFrom = null;
        this.repelAffectsSelectionMap = null;
        this.repelRepelForce = null;
        this.repelRepelForceRadius = null;
        this.repelRepellerAgeFeather = null;
        this.repelRepellerCharacters = null;
        this.repelRepellerOlderYoungerThan = null;
        this.repelRepellerParticlesFrom = null;
        this.repelRepellerSelectionMap = null;
        this.wallAffectsAgeFeather = null;
        this.wallAffectsCharacters = null;
        this.wallAffectsOlderYoungerThan = null;
        this.wallAffectsParticlesFrom = null;
        this.wallAffectsSelectionMap = null;
        this.wallWallBoundary = null;
    }

    /**
     * Creates options for `CreateParticlePlaygroundOptions` with positional values.
     */
    public CreateParticlePlaygroundOptions(String optionsCannonText, String optionsGridText, Boolean optionsAutoOrientRotation, Vector2 cannonCannonPosition, Double cannonBarrelRadius, Double cannonParticlesPerSecond, Double cannonBarrelAngle, Double cannonDirectionRandomSpread, Double cannonVelocity, Double cannonVelocityRandomSpread, Color4 cannonCannonColor, Double cannonCannonParticleRadius, Vector2 gridGridPosition, Double gridGridWidth, Double gridGridHeight, Double gridParticlesAcross) {
        this.cannonBarrelAngle = cannonBarrelAngle;
        this.cannonBarrelRadius = cannonBarrelRadius;
        this.cannonCannonColor = cannonCannonColor;
        this.cannonCannonParticleRadius = cannonCannonParticleRadius;
        this.cannonCannonPosition = cannonCannonPosition;
        this.cannonDirectionRandomSpread = cannonDirectionRandomSpread;
        this.cannonParticlesPerSecond = cannonParticlesPerSecond;
        this.cannonVelocity = cannonVelocity;
        this.cannonVelocityRandomSpread = cannonVelocityRandomSpread;
        this.ephemeralPropertyMapperAffectsAgeFeather = null;
        this.ephemeralPropertyMapperAffectsCharacters = null;
        this.ephemeralPropertyMapperAffectsOlderYoungerThan = null;
        this.ephemeralPropertyMapperAffectsParticlesFrom = null;
        this.ephemeralPropertyMapperAffectsSelectionMap = null;
        this.ephemeralPropertyMapperBlueMax = null;
        this.ephemeralPropertyMapperBlueMin = null;
        this.ephemeralPropertyMapperBlueOperator = null;
        this.ephemeralPropertyMapperGreenMax = null;
        this.ephemeralPropertyMapperGreenMin = null;
        this.ephemeralPropertyMapperGreenOperator = null;
        this.ephemeralPropertyMapperMapBlueTo = null;
        this.ephemeralPropertyMapperMapGreenTo = null;
        this.ephemeralPropertyMapperMapRedTo = null;
        this.ephemeralPropertyMapperRedMax = null;
        this.ephemeralPropertyMapperRedMin = null;
        this.ephemeralPropertyMapperRedOperator = null;
        this.ephemeralPropertyMapperUseLayerAsMap = null;
        this.gravityAffectsAgeFeather = null;
        this.gravityAffectsCharacters = null;
        this.gravityAffectsOlderYoungerThan = null;
        this.gravityAffectsParticlesFrom = null;
        this.gravityAffectsSelectionMap = null;
        this.gravityGravityDirection = null;
        this.gravityGravityForce = null;
        this.gravityGravityForceRandomSpread = null;
        this.gridGridColor = null;
        this.gridGridHeight = gridGridHeight;
        this.gridGridParticleRadius = null;
        this.gridGridPosition = gridGridPosition;
        this.gridGridWidth = gridGridWidth;
        this.gridParticlesAcross = gridParticlesAcross;
        this.gridParticlesDown = null;
        this.layerExploderExplodeLayer = null;
        this.layerExploderRadiusOfNewParticles = null;
        this.layerExploderVelocityDispersion = null;
        this.layerMapAffectsAgeFeather = null;
        this.layerMapAffectsCharacters = null;
        this.layerMapAffectsOlderYoungerThan = null;
        this.layerMapAffectsParticlesFrom = null;
        this.layerMapAffectsSelectionMap = null;
        this.layerMapLayerMapLayer = null;
        this.layerMapTimeOffset = null;
        this.layerMapTimeOffsetType = null;
        this.optionsAutoOrientRotation = optionsAutoOrientRotation;
        this.optionsCannonText = optionsCannonText;
        this.optionsGridText = optionsGridText;
        this.particleExploderAffectsAgeFeather = null;
        this.particleExploderAffectsCharacters = null;
        this.particleExploderAffectsOlderYoungerThan = null;
        this.particleExploderAffectsParticlesFrom = null;
        this.particleExploderAffectsSelectionMap = null;
        this.particleExploderRadiusOfNewParticles = null;
        this.particleExploderVelocityDispersion = null;
        this.persistentPropertyMapperAffectsAgeFeather = null;
        this.persistentPropertyMapperAffectsCharacters = null;
        this.persistentPropertyMapperAffectsOlderYoungerThan = null;
        this.persistentPropertyMapperAffectsParticlesFrom = null;
        this.persistentPropertyMapperAffectsSelectionMap = null;
        this.persistentPropertyMapperBlueMax = null;
        this.persistentPropertyMapperBlueMin = null;
        this.persistentPropertyMapperGreenMax = null;
        this.persistentPropertyMapperGreenMin = null;
        this.persistentPropertyMapperMapBlueTo = null;
        this.persistentPropertyMapperMapGreenTo = null;
        this.persistentPropertyMapperMapRedTo = null;
        this.persistentPropertyMapperRedMax = null;
        this.persistentPropertyMapperRedMin = null;
        this.persistentPropertyMapperUseLayerAsMap = null;
        this.randomSeed = null;
        this.repelAffectsAgeFeather = null;
        this.repelAffectsCharacters = null;
        this.repelAffectsOlderYoungerThan = null;
        this.repelAffectsParticlesFrom = null;
        this.repelAffectsSelectionMap = null;
        this.repelRepelForce = null;
        this.repelRepelForceRadius = null;
        this.repelRepellerAgeFeather = null;
        this.repelRepellerCharacters = null;
        this.repelRepellerOlderYoungerThan = null;
        this.repelRepellerParticlesFrom = null;
        this.repelRepellerSelectionMap = null;
        this.wallAffectsAgeFeather = null;
        this.wallAffectsCharacters = null;
        this.wallAffectsOlderYoungerThan = null;
        this.wallAffectsParticlesFrom = null;
        this.wallAffectsSelectionMap = null;
        this.wallWallBoundary = null;
    }

    /**
     * Creates options for `CreateParticlePlaygroundOptions` with positional values.
     */
    public CreateParticlePlaygroundOptions(String optionsCannonText, String optionsGridText, Boolean optionsAutoOrientRotation, Vector2 cannonCannonPosition, Double cannonBarrelRadius, Double cannonParticlesPerSecond, Double cannonBarrelAngle, Double cannonDirectionRandomSpread, Double cannonVelocity, Double cannonVelocityRandomSpread, Color4 cannonCannonColor, Double cannonCannonParticleRadius, Vector2 gridGridPosition, Double gridGridWidth, Double gridGridHeight, Double gridParticlesAcross, Double gridParticlesDown) {
        this.cannonBarrelAngle = cannonBarrelAngle;
        this.cannonBarrelRadius = cannonBarrelRadius;
        this.cannonCannonColor = cannonCannonColor;
        this.cannonCannonParticleRadius = cannonCannonParticleRadius;
        this.cannonCannonPosition = cannonCannonPosition;
        this.cannonDirectionRandomSpread = cannonDirectionRandomSpread;
        this.cannonParticlesPerSecond = cannonParticlesPerSecond;
        this.cannonVelocity = cannonVelocity;
        this.cannonVelocityRandomSpread = cannonVelocityRandomSpread;
        this.ephemeralPropertyMapperAffectsAgeFeather = null;
        this.ephemeralPropertyMapperAffectsCharacters = null;
        this.ephemeralPropertyMapperAffectsOlderYoungerThan = null;
        this.ephemeralPropertyMapperAffectsParticlesFrom = null;
        this.ephemeralPropertyMapperAffectsSelectionMap = null;
        this.ephemeralPropertyMapperBlueMax = null;
        this.ephemeralPropertyMapperBlueMin = null;
        this.ephemeralPropertyMapperBlueOperator = null;
        this.ephemeralPropertyMapperGreenMax = null;
        this.ephemeralPropertyMapperGreenMin = null;
        this.ephemeralPropertyMapperGreenOperator = null;
        this.ephemeralPropertyMapperMapBlueTo = null;
        this.ephemeralPropertyMapperMapGreenTo = null;
        this.ephemeralPropertyMapperMapRedTo = null;
        this.ephemeralPropertyMapperRedMax = null;
        this.ephemeralPropertyMapperRedMin = null;
        this.ephemeralPropertyMapperRedOperator = null;
        this.ephemeralPropertyMapperUseLayerAsMap = null;
        this.gravityAffectsAgeFeather = null;
        this.gravityAffectsCharacters = null;
        this.gravityAffectsOlderYoungerThan = null;
        this.gravityAffectsParticlesFrom = null;
        this.gravityAffectsSelectionMap = null;
        this.gravityGravityDirection = null;
        this.gravityGravityForce = null;
        this.gravityGravityForceRandomSpread = null;
        this.gridGridColor = null;
        this.gridGridHeight = gridGridHeight;
        this.gridGridParticleRadius = null;
        this.gridGridPosition = gridGridPosition;
        this.gridGridWidth = gridGridWidth;
        this.gridParticlesAcross = gridParticlesAcross;
        this.gridParticlesDown = gridParticlesDown;
        this.layerExploderExplodeLayer = null;
        this.layerExploderRadiusOfNewParticles = null;
        this.layerExploderVelocityDispersion = null;
        this.layerMapAffectsAgeFeather = null;
        this.layerMapAffectsCharacters = null;
        this.layerMapAffectsOlderYoungerThan = null;
        this.layerMapAffectsParticlesFrom = null;
        this.layerMapAffectsSelectionMap = null;
        this.layerMapLayerMapLayer = null;
        this.layerMapTimeOffset = null;
        this.layerMapTimeOffsetType = null;
        this.optionsAutoOrientRotation = optionsAutoOrientRotation;
        this.optionsCannonText = optionsCannonText;
        this.optionsGridText = optionsGridText;
        this.particleExploderAffectsAgeFeather = null;
        this.particleExploderAffectsCharacters = null;
        this.particleExploderAffectsOlderYoungerThan = null;
        this.particleExploderAffectsParticlesFrom = null;
        this.particleExploderAffectsSelectionMap = null;
        this.particleExploderRadiusOfNewParticles = null;
        this.particleExploderVelocityDispersion = null;
        this.persistentPropertyMapperAffectsAgeFeather = null;
        this.persistentPropertyMapperAffectsCharacters = null;
        this.persistentPropertyMapperAffectsOlderYoungerThan = null;
        this.persistentPropertyMapperAffectsParticlesFrom = null;
        this.persistentPropertyMapperAffectsSelectionMap = null;
        this.persistentPropertyMapperBlueMax = null;
        this.persistentPropertyMapperBlueMin = null;
        this.persistentPropertyMapperGreenMax = null;
        this.persistentPropertyMapperGreenMin = null;
        this.persistentPropertyMapperMapBlueTo = null;
        this.persistentPropertyMapperMapGreenTo = null;
        this.persistentPropertyMapperMapRedTo = null;
        this.persistentPropertyMapperRedMax = null;
        this.persistentPropertyMapperRedMin = null;
        this.persistentPropertyMapperUseLayerAsMap = null;
        this.randomSeed = null;
        this.repelAffectsAgeFeather = null;
        this.repelAffectsCharacters = null;
        this.repelAffectsOlderYoungerThan = null;
        this.repelAffectsParticlesFrom = null;
        this.repelAffectsSelectionMap = null;
        this.repelRepelForce = null;
        this.repelRepelForceRadius = null;
        this.repelRepellerAgeFeather = null;
        this.repelRepellerCharacters = null;
        this.repelRepellerOlderYoungerThan = null;
        this.repelRepellerParticlesFrom = null;
        this.repelRepellerSelectionMap = null;
        this.wallAffectsAgeFeather = null;
        this.wallAffectsCharacters = null;
        this.wallAffectsOlderYoungerThan = null;
        this.wallAffectsParticlesFrom = null;
        this.wallAffectsSelectionMap = null;
        this.wallWallBoundary = null;
    }

    /**
     * Creates options for `CreateParticlePlaygroundOptions` with positional values.
     */
    public CreateParticlePlaygroundOptions(String optionsCannonText, String optionsGridText, Boolean optionsAutoOrientRotation, Vector2 cannonCannonPosition, Double cannonBarrelRadius, Double cannonParticlesPerSecond, Double cannonBarrelAngle, Double cannonDirectionRandomSpread, Double cannonVelocity, Double cannonVelocityRandomSpread, Color4 cannonCannonColor, Double cannonCannonParticleRadius, Vector2 gridGridPosition, Double gridGridWidth, Double gridGridHeight, Double gridParticlesAcross, Double gridParticlesDown, Color4 gridGridColor) {
        this.cannonBarrelAngle = cannonBarrelAngle;
        this.cannonBarrelRadius = cannonBarrelRadius;
        this.cannonCannonColor = cannonCannonColor;
        this.cannonCannonParticleRadius = cannonCannonParticleRadius;
        this.cannonCannonPosition = cannonCannonPosition;
        this.cannonDirectionRandomSpread = cannonDirectionRandomSpread;
        this.cannonParticlesPerSecond = cannonParticlesPerSecond;
        this.cannonVelocity = cannonVelocity;
        this.cannonVelocityRandomSpread = cannonVelocityRandomSpread;
        this.ephemeralPropertyMapperAffectsAgeFeather = null;
        this.ephemeralPropertyMapperAffectsCharacters = null;
        this.ephemeralPropertyMapperAffectsOlderYoungerThan = null;
        this.ephemeralPropertyMapperAffectsParticlesFrom = null;
        this.ephemeralPropertyMapperAffectsSelectionMap = null;
        this.ephemeralPropertyMapperBlueMax = null;
        this.ephemeralPropertyMapperBlueMin = null;
        this.ephemeralPropertyMapperBlueOperator = null;
        this.ephemeralPropertyMapperGreenMax = null;
        this.ephemeralPropertyMapperGreenMin = null;
        this.ephemeralPropertyMapperGreenOperator = null;
        this.ephemeralPropertyMapperMapBlueTo = null;
        this.ephemeralPropertyMapperMapGreenTo = null;
        this.ephemeralPropertyMapperMapRedTo = null;
        this.ephemeralPropertyMapperRedMax = null;
        this.ephemeralPropertyMapperRedMin = null;
        this.ephemeralPropertyMapperRedOperator = null;
        this.ephemeralPropertyMapperUseLayerAsMap = null;
        this.gravityAffectsAgeFeather = null;
        this.gravityAffectsCharacters = null;
        this.gravityAffectsOlderYoungerThan = null;
        this.gravityAffectsParticlesFrom = null;
        this.gravityAffectsSelectionMap = null;
        this.gravityGravityDirection = null;
        this.gravityGravityForce = null;
        this.gravityGravityForceRandomSpread = null;
        this.gridGridColor = gridGridColor;
        this.gridGridHeight = gridGridHeight;
        this.gridGridParticleRadius = null;
        this.gridGridPosition = gridGridPosition;
        this.gridGridWidth = gridGridWidth;
        this.gridParticlesAcross = gridParticlesAcross;
        this.gridParticlesDown = gridParticlesDown;
        this.layerExploderExplodeLayer = null;
        this.layerExploderRadiusOfNewParticles = null;
        this.layerExploderVelocityDispersion = null;
        this.layerMapAffectsAgeFeather = null;
        this.layerMapAffectsCharacters = null;
        this.layerMapAffectsOlderYoungerThan = null;
        this.layerMapAffectsParticlesFrom = null;
        this.layerMapAffectsSelectionMap = null;
        this.layerMapLayerMapLayer = null;
        this.layerMapTimeOffset = null;
        this.layerMapTimeOffsetType = null;
        this.optionsAutoOrientRotation = optionsAutoOrientRotation;
        this.optionsCannonText = optionsCannonText;
        this.optionsGridText = optionsGridText;
        this.particleExploderAffectsAgeFeather = null;
        this.particleExploderAffectsCharacters = null;
        this.particleExploderAffectsOlderYoungerThan = null;
        this.particleExploderAffectsParticlesFrom = null;
        this.particleExploderAffectsSelectionMap = null;
        this.particleExploderRadiusOfNewParticles = null;
        this.particleExploderVelocityDispersion = null;
        this.persistentPropertyMapperAffectsAgeFeather = null;
        this.persistentPropertyMapperAffectsCharacters = null;
        this.persistentPropertyMapperAffectsOlderYoungerThan = null;
        this.persistentPropertyMapperAffectsParticlesFrom = null;
        this.persistentPropertyMapperAffectsSelectionMap = null;
        this.persistentPropertyMapperBlueMax = null;
        this.persistentPropertyMapperBlueMin = null;
        this.persistentPropertyMapperGreenMax = null;
        this.persistentPropertyMapperGreenMin = null;
        this.persistentPropertyMapperMapBlueTo = null;
        this.persistentPropertyMapperMapGreenTo = null;
        this.persistentPropertyMapperMapRedTo = null;
        this.persistentPropertyMapperRedMax = null;
        this.persistentPropertyMapperRedMin = null;
        this.persistentPropertyMapperUseLayerAsMap = null;
        this.randomSeed = null;
        this.repelAffectsAgeFeather = null;
        this.repelAffectsCharacters = null;
        this.repelAffectsOlderYoungerThan = null;
        this.repelAffectsParticlesFrom = null;
        this.repelAffectsSelectionMap = null;
        this.repelRepelForce = null;
        this.repelRepelForceRadius = null;
        this.repelRepellerAgeFeather = null;
        this.repelRepellerCharacters = null;
        this.repelRepellerOlderYoungerThan = null;
        this.repelRepellerParticlesFrom = null;
        this.repelRepellerSelectionMap = null;
        this.wallAffectsAgeFeather = null;
        this.wallAffectsCharacters = null;
        this.wallAffectsOlderYoungerThan = null;
        this.wallAffectsParticlesFrom = null;
        this.wallAffectsSelectionMap = null;
        this.wallWallBoundary = null;
    }

    /**
     * Creates options for `CreateParticlePlaygroundOptions` with positional values.
     */
    public CreateParticlePlaygroundOptions(String optionsCannonText, String optionsGridText, Boolean optionsAutoOrientRotation, Vector2 cannonCannonPosition, Double cannonBarrelRadius, Double cannonParticlesPerSecond, Double cannonBarrelAngle, Double cannonDirectionRandomSpread, Double cannonVelocity, Double cannonVelocityRandomSpread, Color4 cannonCannonColor, Double cannonCannonParticleRadius, Vector2 gridGridPosition, Double gridGridWidth, Double gridGridHeight, Double gridParticlesAcross, Double gridParticlesDown, Color4 gridGridColor, Double gridGridParticleRadius) {
        this.cannonBarrelAngle = cannonBarrelAngle;
        this.cannonBarrelRadius = cannonBarrelRadius;
        this.cannonCannonColor = cannonCannonColor;
        this.cannonCannonParticleRadius = cannonCannonParticleRadius;
        this.cannonCannonPosition = cannonCannonPosition;
        this.cannonDirectionRandomSpread = cannonDirectionRandomSpread;
        this.cannonParticlesPerSecond = cannonParticlesPerSecond;
        this.cannonVelocity = cannonVelocity;
        this.cannonVelocityRandomSpread = cannonVelocityRandomSpread;
        this.ephemeralPropertyMapperAffectsAgeFeather = null;
        this.ephemeralPropertyMapperAffectsCharacters = null;
        this.ephemeralPropertyMapperAffectsOlderYoungerThan = null;
        this.ephemeralPropertyMapperAffectsParticlesFrom = null;
        this.ephemeralPropertyMapperAffectsSelectionMap = null;
        this.ephemeralPropertyMapperBlueMax = null;
        this.ephemeralPropertyMapperBlueMin = null;
        this.ephemeralPropertyMapperBlueOperator = null;
        this.ephemeralPropertyMapperGreenMax = null;
        this.ephemeralPropertyMapperGreenMin = null;
        this.ephemeralPropertyMapperGreenOperator = null;
        this.ephemeralPropertyMapperMapBlueTo = null;
        this.ephemeralPropertyMapperMapGreenTo = null;
        this.ephemeralPropertyMapperMapRedTo = null;
        this.ephemeralPropertyMapperRedMax = null;
        this.ephemeralPropertyMapperRedMin = null;
        this.ephemeralPropertyMapperRedOperator = null;
        this.ephemeralPropertyMapperUseLayerAsMap = null;
        this.gravityAffectsAgeFeather = null;
        this.gravityAffectsCharacters = null;
        this.gravityAffectsOlderYoungerThan = null;
        this.gravityAffectsParticlesFrom = null;
        this.gravityAffectsSelectionMap = null;
        this.gravityGravityDirection = null;
        this.gravityGravityForce = null;
        this.gravityGravityForceRandomSpread = null;
        this.gridGridColor = gridGridColor;
        this.gridGridHeight = gridGridHeight;
        this.gridGridParticleRadius = gridGridParticleRadius;
        this.gridGridPosition = gridGridPosition;
        this.gridGridWidth = gridGridWidth;
        this.gridParticlesAcross = gridParticlesAcross;
        this.gridParticlesDown = gridParticlesDown;
        this.layerExploderExplodeLayer = null;
        this.layerExploderRadiusOfNewParticles = null;
        this.layerExploderVelocityDispersion = null;
        this.layerMapAffectsAgeFeather = null;
        this.layerMapAffectsCharacters = null;
        this.layerMapAffectsOlderYoungerThan = null;
        this.layerMapAffectsParticlesFrom = null;
        this.layerMapAffectsSelectionMap = null;
        this.layerMapLayerMapLayer = null;
        this.layerMapTimeOffset = null;
        this.layerMapTimeOffsetType = null;
        this.optionsAutoOrientRotation = optionsAutoOrientRotation;
        this.optionsCannonText = optionsCannonText;
        this.optionsGridText = optionsGridText;
        this.particleExploderAffectsAgeFeather = null;
        this.particleExploderAffectsCharacters = null;
        this.particleExploderAffectsOlderYoungerThan = null;
        this.particleExploderAffectsParticlesFrom = null;
        this.particleExploderAffectsSelectionMap = null;
        this.particleExploderRadiusOfNewParticles = null;
        this.particleExploderVelocityDispersion = null;
        this.persistentPropertyMapperAffectsAgeFeather = null;
        this.persistentPropertyMapperAffectsCharacters = null;
        this.persistentPropertyMapperAffectsOlderYoungerThan = null;
        this.persistentPropertyMapperAffectsParticlesFrom = null;
        this.persistentPropertyMapperAffectsSelectionMap = null;
        this.persistentPropertyMapperBlueMax = null;
        this.persistentPropertyMapperBlueMin = null;
        this.persistentPropertyMapperGreenMax = null;
        this.persistentPropertyMapperGreenMin = null;
        this.persistentPropertyMapperMapBlueTo = null;
        this.persistentPropertyMapperMapGreenTo = null;
        this.persistentPropertyMapperMapRedTo = null;
        this.persistentPropertyMapperRedMax = null;
        this.persistentPropertyMapperRedMin = null;
        this.persistentPropertyMapperUseLayerAsMap = null;
        this.randomSeed = null;
        this.repelAffectsAgeFeather = null;
        this.repelAffectsCharacters = null;
        this.repelAffectsOlderYoungerThan = null;
        this.repelAffectsParticlesFrom = null;
        this.repelAffectsSelectionMap = null;
        this.repelRepelForce = null;
        this.repelRepelForceRadius = null;
        this.repelRepellerAgeFeather = null;
        this.repelRepellerCharacters = null;
        this.repelRepellerOlderYoungerThan = null;
        this.repelRepellerParticlesFrom = null;
        this.repelRepellerSelectionMap = null;
        this.wallAffectsAgeFeather = null;
        this.wallAffectsCharacters = null;
        this.wallAffectsOlderYoungerThan = null;
        this.wallAffectsParticlesFrom = null;
        this.wallAffectsSelectionMap = null;
        this.wallWallBoundary = null;
    }

    /**
     * Creates options for `CreateParticlePlaygroundOptions` with positional values.
     */
    public CreateParticlePlaygroundOptions(String optionsCannonText, String optionsGridText, Boolean optionsAutoOrientRotation, Vector2 cannonCannonPosition, Double cannonBarrelRadius, Double cannonParticlesPerSecond, Double cannonBarrelAngle, Double cannonDirectionRandomSpread, Double cannonVelocity, Double cannonVelocityRandomSpread, Color4 cannonCannonColor, Double cannonCannonParticleRadius, Vector2 gridGridPosition, Double gridGridWidth, Double gridGridHeight, Double gridParticlesAcross, Double gridParticlesDown, Color4 gridGridColor, Double gridGridParticleRadius, Integer layerExploderExplodeLayer) {
        this.cannonBarrelAngle = cannonBarrelAngle;
        this.cannonBarrelRadius = cannonBarrelRadius;
        this.cannonCannonColor = cannonCannonColor;
        this.cannonCannonParticleRadius = cannonCannonParticleRadius;
        this.cannonCannonPosition = cannonCannonPosition;
        this.cannonDirectionRandomSpread = cannonDirectionRandomSpread;
        this.cannonParticlesPerSecond = cannonParticlesPerSecond;
        this.cannonVelocity = cannonVelocity;
        this.cannonVelocityRandomSpread = cannonVelocityRandomSpread;
        this.ephemeralPropertyMapperAffectsAgeFeather = null;
        this.ephemeralPropertyMapperAffectsCharacters = null;
        this.ephemeralPropertyMapperAffectsOlderYoungerThan = null;
        this.ephemeralPropertyMapperAffectsParticlesFrom = null;
        this.ephemeralPropertyMapperAffectsSelectionMap = null;
        this.ephemeralPropertyMapperBlueMax = null;
        this.ephemeralPropertyMapperBlueMin = null;
        this.ephemeralPropertyMapperBlueOperator = null;
        this.ephemeralPropertyMapperGreenMax = null;
        this.ephemeralPropertyMapperGreenMin = null;
        this.ephemeralPropertyMapperGreenOperator = null;
        this.ephemeralPropertyMapperMapBlueTo = null;
        this.ephemeralPropertyMapperMapGreenTo = null;
        this.ephemeralPropertyMapperMapRedTo = null;
        this.ephemeralPropertyMapperRedMax = null;
        this.ephemeralPropertyMapperRedMin = null;
        this.ephemeralPropertyMapperRedOperator = null;
        this.ephemeralPropertyMapperUseLayerAsMap = null;
        this.gravityAffectsAgeFeather = null;
        this.gravityAffectsCharacters = null;
        this.gravityAffectsOlderYoungerThan = null;
        this.gravityAffectsParticlesFrom = null;
        this.gravityAffectsSelectionMap = null;
        this.gravityGravityDirection = null;
        this.gravityGravityForce = null;
        this.gravityGravityForceRandomSpread = null;
        this.gridGridColor = gridGridColor;
        this.gridGridHeight = gridGridHeight;
        this.gridGridParticleRadius = gridGridParticleRadius;
        this.gridGridPosition = gridGridPosition;
        this.gridGridWidth = gridGridWidth;
        this.gridParticlesAcross = gridParticlesAcross;
        this.gridParticlesDown = gridParticlesDown;
        this.layerExploderExplodeLayer = layerExploderExplodeLayer;
        this.layerExploderRadiusOfNewParticles = null;
        this.layerExploderVelocityDispersion = null;
        this.layerMapAffectsAgeFeather = null;
        this.layerMapAffectsCharacters = null;
        this.layerMapAffectsOlderYoungerThan = null;
        this.layerMapAffectsParticlesFrom = null;
        this.layerMapAffectsSelectionMap = null;
        this.layerMapLayerMapLayer = null;
        this.layerMapTimeOffset = null;
        this.layerMapTimeOffsetType = null;
        this.optionsAutoOrientRotation = optionsAutoOrientRotation;
        this.optionsCannonText = optionsCannonText;
        this.optionsGridText = optionsGridText;
        this.particleExploderAffectsAgeFeather = null;
        this.particleExploderAffectsCharacters = null;
        this.particleExploderAffectsOlderYoungerThan = null;
        this.particleExploderAffectsParticlesFrom = null;
        this.particleExploderAffectsSelectionMap = null;
        this.particleExploderRadiusOfNewParticles = null;
        this.particleExploderVelocityDispersion = null;
        this.persistentPropertyMapperAffectsAgeFeather = null;
        this.persistentPropertyMapperAffectsCharacters = null;
        this.persistentPropertyMapperAffectsOlderYoungerThan = null;
        this.persistentPropertyMapperAffectsParticlesFrom = null;
        this.persistentPropertyMapperAffectsSelectionMap = null;
        this.persistentPropertyMapperBlueMax = null;
        this.persistentPropertyMapperBlueMin = null;
        this.persistentPropertyMapperGreenMax = null;
        this.persistentPropertyMapperGreenMin = null;
        this.persistentPropertyMapperMapBlueTo = null;
        this.persistentPropertyMapperMapGreenTo = null;
        this.persistentPropertyMapperMapRedTo = null;
        this.persistentPropertyMapperRedMax = null;
        this.persistentPropertyMapperRedMin = null;
        this.persistentPropertyMapperUseLayerAsMap = null;
        this.randomSeed = null;
        this.repelAffectsAgeFeather = null;
        this.repelAffectsCharacters = null;
        this.repelAffectsOlderYoungerThan = null;
        this.repelAffectsParticlesFrom = null;
        this.repelAffectsSelectionMap = null;
        this.repelRepelForce = null;
        this.repelRepelForceRadius = null;
        this.repelRepellerAgeFeather = null;
        this.repelRepellerCharacters = null;
        this.repelRepellerOlderYoungerThan = null;
        this.repelRepellerParticlesFrom = null;
        this.repelRepellerSelectionMap = null;
        this.wallAffectsAgeFeather = null;
        this.wallAffectsCharacters = null;
        this.wallAffectsOlderYoungerThan = null;
        this.wallAffectsParticlesFrom = null;
        this.wallAffectsSelectionMap = null;
        this.wallWallBoundary = null;
    }

    /**
     * Creates options for `CreateParticlePlaygroundOptions` with positional values.
     */
    public CreateParticlePlaygroundOptions(String optionsCannonText, String optionsGridText, Boolean optionsAutoOrientRotation, Vector2 cannonCannonPosition, Double cannonBarrelRadius, Double cannonParticlesPerSecond, Double cannonBarrelAngle, Double cannonDirectionRandomSpread, Double cannonVelocity, Double cannonVelocityRandomSpread, Color4 cannonCannonColor, Double cannonCannonParticleRadius, Vector2 gridGridPosition, Double gridGridWidth, Double gridGridHeight, Double gridParticlesAcross, Double gridParticlesDown, Color4 gridGridColor, Double gridGridParticleRadius, Integer layerExploderExplodeLayer, Double layerExploderRadiusOfNewParticles) {
        this.cannonBarrelAngle = cannonBarrelAngle;
        this.cannonBarrelRadius = cannonBarrelRadius;
        this.cannonCannonColor = cannonCannonColor;
        this.cannonCannonParticleRadius = cannonCannonParticleRadius;
        this.cannonCannonPosition = cannonCannonPosition;
        this.cannonDirectionRandomSpread = cannonDirectionRandomSpread;
        this.cannonParticlesPerSecond = cannonParticlesPerSecond;
        this.cannonVelocity = cannonVelocity;
        this.cannonVelocityRandomSpread = cannonVelocityRandomSpread;
        this.ephemeralPropertyMapperAffectsAgeFeather = null;
        this.ephemeralPropertyMapperAffectsCharacters = null;
        this.ephemeralPropertyMapperAffectsOlderYoungerThan = null;
        this.ephemeralPropertyMapperAffectsParticlesFrom = null;
        this.ephemeralPropertyMapperAffectsSelectionMap = null;
        this.ephemeralPropertyMapperBlueMax = null;
        this.ephemeralPropertyMapperBlueMin = null;
        this.ephemeralPropertyMapperBlueOperator = null;
        this.ephemeralPropertyMapperGreenMax = null;
        this.ephemeralPropertyMapperGreenMin = null;
        this.ephemeralPropertyMapperGreenOperator = null;
        this.ephemeralPropertyMapperMapBlueTo = null;
        this.ephemeralPropertyMapperMapGreenTo = null;
        this.ephemeralPropertyMapperMapRedTo = null;
        this.ephemeralPropertyMapperRedMax = null;
        this.ephemeralPropertyMapperRedMin = null;
        this.ephemeralPropertyMapperRedOperator = null;
        this.ephemeralPropertyMapperUseLayerAsMap = null;
        this.gravityAffectsAgeFeather = null;
        this.gravityAffectsCharacters = null;
        this.gravityAffectsOlderYoungerThan = null;
        this.gravityAffectsParticlesFrom = null;
        this.gravityAffectsSelectionMap = null;
        this.gravityGravityDirection = null;
        this.gravityGravityForce = null;
        this.gravityGravityForceRandomSpread = null;
        this.gridGridColor = gridGridColor;
        this.gridGridHeight = gridGridHeight;
        this.gridGridParticleRadius = gridGridParticleRadius;
        this.gridGridPosition = gridGridPosition;
        this.gridGridWidth = gridGridWidth;
        this.gridParticlesAcross = gridParticlesAcross;
        this.gridParticlesDown = gridParticlesDown;
        this.layerExploderExplodeLayer = layerExploderExplodeLayer;
        this.layerExploderRadiusOfNewParticles = layerExploderRadiusOfNewParticles;
        this.layerExploderVelocityDispersion = null;
        this.layerMapAffectsAgeFeather = null;
        this.layerMapAffectsCharacters = null;
        this.layerMapAffectsOlderYoungerThan = null;
        this.layerMapAffectsParticlesFrom = null;
        this.layerMapAffectsSelectionMap = null;
        this.layerMapLayerMapLayer = null;
        this.layerMapTimeOffset = null;
        this.layerMapTimeOffsetType = null;
        this.optionsAutoOrientRotation = optionsAutoOrientRotation;
        this.optionsCannonText = optionsCannonText;
        this.optionsGridText = optionsGridText;
        this.particleExploderAffectsAgeFeather = null;
        this.particleExploderAffectsCharacters = null;
        this.particleExploderAffectsOlderYoungerThan = null;
        this.particleExploderAffectsParticlesFrom = null;
        this.particleExploderAffectsSelectionMap = null;
        this.particleExploderRadiusOfNewParticles = null;
        this.particleExploderVelocityDispersion = null;
        this.persistentPropertyMapperAffectsAgeFeather = null;
        this.persistentPropertyMapperAffectsCharacters = null;
        this.persistentPropertyMapperAffectsOlderYoungerThan = null;
        this.persistentPropertyMapperAffectsParticlesFrom = null;
        this.persistentPropertyMapperAffectsSelectionMap = null;
        this.persistentPropertyMapperBlueMax = null;
        this.persistentPropertyMapperBlueMin = null;
        this.persistentPropertyMapperGreenMax = null;
        this.persistentPropertyMapperGreenMin = null;
        this.persistentPropertyMapperMapBlueTo = null;
        this.persistentPropertyMapperMapGreenTo = null;
        this.persistentPropertyMapperMapRedTo = null;
        this.persistentPropertyMapperRedMax = null;
        this.persistentPropertyMapperRedMin = null;
        this.persistentPropertyMapperUseLayerAsMap = null;
        this.randomSeed = null;
        this.repelAffectsAgeFeather = null;
        this.repelAffectsCharacters = null;
        this.repelAffectsOlderYoungerThan = null;
        this.repelAffectsParticlesFrom = null;
        this.repelAffectsSelectionMap = null;
        this.repelRepelForce = null;
        this.repelRepelForceRadius = null;
        this.repelRepellerAgeFeather = null;
        this.repelRepellerCharacters = null;
        this.repelRepellerOlderYoungerThan = null;
        this.repelRepellerParticlesFrom = null;
        this.repelRepellerSelectionMap = null;
        this.wallAffectsAgeFeather = null;
        this.wallAffectsCharacters = null;
        this.wallAffectsOlderYoungerThan = null;
        this.wallAffectsParticlesFrom = null;
        this.wallAffectsSelectionMap = null;
        this.wallWallBoundary = null;
    }

    /**
     * Creates options for `CreateParticlePlaygroundOptions` with positional values.
     */
    public CreateParticlePlaygroundOptions(String optionsCannonText, String optionsGridText, Boolean optionsAutoOrientRotation, Vector2 cannonCannonPosition, Double cannonBarrelRadius, Double cannonParticlesPerSecond, Double cannonBarrelAngle, Double cannonDirectionRandomSpread, Double cannonVelocity, Double cannonVelocityRandomSpread, Color4 cannonCannonColor, Double cannonCannonParticleRadius, Vector2 gridGridPosition, Double gridGridWidth, Double gridGridHeight, Double gridParticlesAcross, Double gridParticlesDown, Color4 gridGridColor, Double gridGridParticleRadius, Integer layerExploderExplodeLayer, Double layerExploderRadiusOfNewParticles, Double layerExploderVelocityDispersion) {
        this.cannonBarrelAngle = cannonBarrelAngle;
        this.cannonBarrelRadius = cannonBarrelRadius;
        this.cannonCannonColor = cannonCannonColor;
        this.cannonCannonParticleRadius = cannonCannonParticleRadius;
        this.cannonCannonPosition = cannonCannonPosition;
        this.cannonDirectionRandomSpread = cannonDirectionRandomSpread;
        this.cannonParticlesPerSecond = cannonParticlesPerSecond;
        this.cannonVelocity = cannonVelocity;
        this.cannonVelocityRandomSpread = cannonVelocityRandomSpread;
        this.ephemeralPropertyMapperAffectsAgeFeather = null;
        this.ephemeralPropertyMapperAffectsCharacters = null;
        this.ephemeralPropertyMapperAffectsOlderYoungerThan = null;
        this.ephemeralPropertyMapperAffectsParticlesFrom = null;
        this.ephemeralPropertyMapperAffectsSelectionMap = null;
        this.ephemeralPropertyMapperBlueMax = null;
        this.ephemeralPropertyMapperBlueMin = null;
        this.ephemeralPropertyMapperBlueOperator = null;
        this.ephemeralPropertyMapperGreenMax = null;
        this.ephemeralPropertyMapperGreenMin = null;
        this.ephemeralPropertyMapperGreenOperator = null;
        this.ephemeralPropertyMapperMapBlueTo = null;
        this.ephemeralPropertyMapperMapGreenTo = null;
        this.ephemeralPropertyMapperMapRedTo = null;
        this.ephemeralPropertyMapperRedMax = null;
        this.ephemeralPropertyMapperRedMin = null;
        this.ephemeralPropertyMapperRedOperator = null;
        this.ephemeralPropertyMapperUseLayerAsMap = null;
        this.gravityAffectsAgeFeather = null;
        this.gravityAffectsCharacters = null;
        this.gravityAffectsOlderYoungerThan = null;
        this.gravityAffectsParticlesFrom = null;
        this.gravityAffectsSelectionMap = null;
        this.gravityGravityDirection = null;
        this.gravityGravityForce = null;
        this.gravityGravityForceRandomSpread = null;
        this.gridGridColor = gridGridColor;
        this.gridGridHeight = gridGridHeight;
        this.gridGridParticleRadius = gridGridParticleRadius;
        this.gridGridPosition = gridGridPosition;
        this.gridGridWidth = gridGridWidth;
        this.gridParticlesAcross = gridParticlesAcross;
        this.gridParticlesDown = gridParticlesDown;
        this.layerExploderExplodeLayer = layerExploderExplodeLayer;
        this.layerExploderRadiusOfNewParticles = layerExploderRadiusOfNewParticles;
        this.layerExploderVelocityDispersion = layerExploderVelocityDispersion;
        this.layerMapAffectsAgeFeather = null;
        this.layerMapAffectsCharacters = null;
        this.layerMapAffectsOlderYoungerThan = null;
        this.layerMapAffectsParticlesFrom = null;
        this.layerMapAffectsSelectionMap = null;
        this.layerMapLayerMapLayer = null;
        this.layerMapTimeOffset = null;
        this.layerMapTimeOffsetType = null;
        this.optionsAutoOrientRotation = optionsAutoOrientRotation;
        this.optionsCannonText = optionsCannonText;
        this.optionsGridText = optionsGridText;
        this.particleExploderAffectsAgeFeather = null;
        this.particleExploderAffectsCharacters = null;
        this.particleExploderAffectsOlderYoungerThan = null;
        this.particleExploderAffectsParticlesFrom = null;
        this.particleExploderAffectsSelectionMap = null;
        this.particleExploderRadiusOfNewParticles = null;
        this.particleExploderVelocityDispersion = null;
        this.persistentPropertyMapperAffectsAgeFeather = null;
        this.persistentPropertyMapperAffectsCharacters = null;
        this.persistentPropertyMapperAffectsOlderYoungerThan = null;
        this.persistentPropertyMapperAffectsParticlesFrom = null;
        this.persistentPropertyMapperAffectsSelectionMap = null;
        this.persistentPropertyMapperBlueMax = null;
        this.persistentPropertyMapperBlueMin = null;
        this.persistentPropertyMapperGreenMax = null;
        this.persistentPropertyMapperGreenMin = null;
        this.persistentPropertyMapperMapBlueTo = null;
        this.persistentPropertyMapperMapGreenTo = null;
        this.persistentPropertyMapperMapRedTo = null;
        this.persistentPropertyMapperRedMax = null;
        this.persistentPropertyMapperRedMin = null;
        this.persistentPropertyMapperUseLayerAsMap = null;
        this.randomSeed = null;
        this.repelAffectsAgeFeather = null;
        this.repelAffectsCharacters = null;
        this.repelAffectsOlderYoungerThan = null;
        this.repelAffectsParticlesFrom = null;
        this.repelAffectsSelectionMap = null;
        this.repelRepelForce = null;
        this.repelRepelForceRadius = null;
        this.repelRepellerAgeFeather = null;
        this.repelRepellerCharacters = null;
        this.repelRepellerOlderYoungerThan = null;
        this.repelRepellerParticlesFrom = null;
        this.repelRepellerSelectionMap = null;
        this.wallAffectsAgeFeather = null;
        this.wallAffectsCharacters = null;
        this.wallAffectsOlderYoungerThan = null;
        this.wallAffectsParticlesFrom = null;
        this.wallAffectsSelectionMap = null;
        this.wallWallBoundary = null;
    }

    /**
     * Creates options for `CreateParticlePlaygroundOptions` with positional values.
     */
    public CreateParticlePlaygroundOptions(String optionsCannonText, String optionsGridText, Boolean optionsAutoOrientRotation, Vector2 cannonCannonPosition, Double cannonBarrelRadius, Double cannonParticlesPerSecond, Double cannonBarrelAngle, Double cannonDirectionRandomSpread, Double cannonVelocity, Double cannonVelocityRandomSpread, Color4 cannonCannonColor, Double cannonCannonParticleRadius, Vector2 gridGridPosition, Double gridGridWidth, Double gridGridHeight, Double gridParticlesAcross, Double gridParticlesDown, Color4 gridGridColor, Double gridGridParticleRadius, Integer layerExploderExplodeLayer, Double layerExploderRadiusOfNewParticles, Double layerExploderVelocityDispersion, Double particleExploderRadiusOfNewParticles) {
        this.cannonBarrelAngle = cannonBarrelAngle;
        this.cannonBarrelRadius = cannonBarrelRadius;
        this.cannonCannonColor = cannonCannonColor;
        this.cannonCannonParticleRadius = cannonCannonParticleRadius;
        this.cannonCannonPosition = cannonCannonPosition;
        this.cannonDirectionRandomSpread = cannonDirectionRandomSpread;
        this.cannonParticlesPerSecond = cannonParticlesPerSecond;
        this.cannonVelocity = cannonVelocity;
        this.cannonVelocityRandomSpread = cannonVelocityRandomSpread;
        this.ephemeralPropertyMapperAffectsAgeFeather = null;
        this.ephemeralPropertyMapperAffectsCharacters = null;
        this.ephemeralPropertyMapperAffectsOlderYoungerThan = null;
        this.ephemeralPropertyMapperAffectsParticlesFrom = null;
        this.ephemeralPropertyMapperAffectsSelectionMap = null;
        this.ephemeralPropertyMapperBlueMax = null;
        this.ephemeralPropertyMapperBlueMin = null;
        this.ephemeralPropertyMapperBlueOperator = null;
        this.ephemeralPropertyMapperGreenMax = null;
        this.ephemeralPropertyMapperGreenMin = null;
        this.ephemeralPropertyMapperGreenOperator = null;
        this.ephemeralPropertyMapperMapBlueTo = null;
        this.ephemeralPropertyMapperMapGreenTo = null;
        this.ephemeralPropertyMapperMapRedTo = null;
        this.ephemeralPropertyMapperRedMax = null;
        this.ephemeralPropertyMapperRedMin = null;
        this.ephemeralPropertyMapperRedOperator = null;
        this.ephemeralPropertyMapperUseLayerAsMap = null;
        this.gravityAffectsAgeFeather = null;
        this.gravityAffectsCharacters = null;
        this.gravityAffectsOlderYoungerThan = null;
        this.gravityAffectsParticlesFrom = null;
        this.gravityAffectsSelectionMap = null;
        this.gravityGravityDirection = null;
        this.gravityGravityForce = null;
        this.gravityGravityForceRandomSpread = null;
        this.gridGridColor = gridGridColor;
        this.gridGridHeight = gridGridHeight;
        this.gridGridParticleRadius = gridGridParticleRadius;
        this.gridGridPosition = gridGridPosition;
        this.gridGridWidth = gridGridWidth;
        this.gridParticlesAcross = gridParticlesAcross;
        this.gridParticlesDown = gridParticlesDown;
        this.layerExploderExplodeLayer = layerExploderExplodeLayer;
        this.layerExploderRadiusOfNewParticles = layerExploderRadiusOfNewParticles;
        this.layerExploderVelocityDispersion = layerExploderVelocityDispersion;
        this.layerMapAffectsAgeFeather = null;
        this.layerMapAffectsCharacters = null;
        this.layerMapAffectsOlderYoungerThan = null;
        this.layerMapAffectsParticlesFrom = null;
        this.layerMapAffectsSelectionMap = null;
        this.layerMapLayerMapLayer = null;
        this.layerMapTimeOffset = null;
        this.layerMapTimeOffsetType = null;
        this.optionsAutoOrientRotation = optionsAutoOrientRotation;
        this.optionsCannonText = optionsCannonText;
        this.optionsGridText = optionsGridText;
        this.particleExploderAffectsAgeFeather = null;
        this.particleExploderAffectsCharacters = null;
        this.particleExploderAffectsOlderYoungerThan = null;
        this.particleExploderAffectsParticlesFrom = null;
        this.particleExploderAffectsSelectionMap = null;
        this.particleExploderRadiusOfNewParticles = particleExploderRadiusOfNewParticles;
        this.particleExploderVelocityDispersion = null;
        this.persistentPropertyMapperAffectsAgeFeather = null;
        this.persistentPropertyMapperAffectsCharacters = null;
        this.persistentPropertyMapperAffectsOlderYoungerThan = null;
        this.persistentPropertyMapperAffectsParticlesFrom = null;
        this.persistentPropertyMapperAffectsSelectionMap = null;
        this.persistentPropertyMapperBlueMax = null;
        this.persistentPropertyMapperBlueMin = null;
        this.persistentPropertyMapperGreenMax = null;
        this.persistentPropertyMapperGreenMin = null;
        this.persistentPropertyMapperMapBlueTo = null;
        this.persistentPropertyMapperMapGreenTo = null;
        this.persistentPropertyMapperMapRedTo = null;
        this.persistentPropertyMapperRedMax = null;
        this.persistentPropertyMapperRedMin = null;
        this.persistentPropertyMapperUseLayerAsMap = null;
        this.randomSeed = null;
        this.repelAffectsAgeFeather = null;
        this.repelAffectsCharacters = null;
        this.repelAffectsOlderYoungerThan = null;
        this.repelAffectsParticlesFrom = null;
        this.repelAffectsSelectionMap = null;
        this.repelRepelForce = null;
        this.repelRepelForceRadius = null;
        this.repelRepellerAgeFeather = null;
        this.repelRepellerCharacters = null;
        this.repelRepellerOlderYoungerThan = null;
        this.repelRepellerParticlesFrom = null;
        this.repelRepellerSelectionMap = null;
        this.wallAffectsAgeFeather = null;
        this.wallAffectsCharacters = null;
        this.wallAffectsOlderYoungerThan = null;
        this.wallAffectsParticlesFrom = null;
        this.wallAffectsSelectionMap = null;
        this.wallWallBoundary = null;
    }

    /**
     * Creates options for `CreateParticlePlaygroundOptions` with positional values.
     */
    public CreateParticlePlaygroundOptions(String optionsCannonText, String optionsGridText, Boolean optionsAutoOrientRotation, Vector2 cannonCannonPosition, Double cannonBarrelRadius, Double cannonParticlesPerSecond, Double cannonBarrelAngle, Double cannonDirectionRandomSpread, Double cannonVelocity, Double cannonVelocityRandomSpread, Color4 cannonCannonColor, Double cannonCannonParticleRadius, Vector2 gridGridPosition, Double gridGridWidth, Double gridGridHeight, Double gridParticlesAcross, Double gridParticlesDown, Color4 gridGridColor, Double gridGridParticleRadius, Integer layerExploderExplodeLayer, Double layerExploderRadiusOfNewParticles, Double layerExploderVelocityDispersion, Double particleExploderRadiusOfNewParticles, Double particleExploderVelocityDispersion) {
        this.cannonBarrelAngle = cannonBarrelAngle;
        this.cannonBarrelRadius = cannonBarrelRadius;
        this.cannonCannonColor = cannonCannonColor;
        this.cannonCannonParticleRadius = cannonCannonParticleRadius;
        this.cannonCannonPosition = cannonCannonPosition;
        this.cannonDirectionRandomSpread = cannonDirectionRandomSpread;
        this.cannonParticlesPerSecond = cannonParticlesPerSecond;
        this.cannonVelocity = cannonVelocity;
        this.cannonVelocityRandomSpread = cannonVelocityRandomSpread;
        this.ephemeralPropertyMapperAffectsAgeFeather = null;
        this.ephemeralPropertyMapperAffectsCharacters = null;
        this.ephemeralPropertyMapperAffectsOlderYoungerThan = null;
        this.ephemeralPropertyMapperAffectsParticlesFrom = null;
        this.ephemeralPropertyMapperAffectsSelectionMap = null;
        this.ephemeralPropertyMapperBlueMax = null;
        this.ephemeralPropertyMapperBlueMin = null;
        this.ephemeralPropertyMapperBlueOperator = null;
        this.ephemeralPropertyMapperGreenMax = null;
        this.ephemeralPropertyMapperGreenMin = null;
        this.ephemeralPropertyMapperGreenOperator = null;
        this.ephemeralPropertyMapperMapBlueTo = null;
        this.ephemeralPropertyMapperMapGreenTo = null;
        this.ephemeralPropertyMapperMapRedTo = null;
        this.ephemeralPropertyMapperRedMax = null;
        this.ephemeralPropertyMapperRedMin = null;
        this.ephemeralPropertyMapperRedOperator = null;
        this.ephemeralPropertyMapperUseLayerAsMap = null;
        this.gravityAffectsAgeFeather = null;
        this.gravityAffectsCharacters = null;
        this.gravityAffectsOlderYoungerThan = null;
        this.gravityAffectsParticlesFrom = null;
        this.gravityAffectsSelectionMap = null;
        this.gravityGravityDirection = null;
        this.gravityGravityForce = null;
        this.gravityGravityForceRandomSpread = null;
        this.gridGridColor = gridGridColor;
        this.gridGridHeight = gridGridHeight;
        this.gridGridParticleRadius = gridGridParticleRadius;
        this.gridGridPosition = gridGridPosition;
        this.gridGridWidth = gridGridWidth;
        this.gridParticlesAcross = gridParticlesAcross;
        this.gridParticlesDown = gridParticlesDown;
        this.layerExploderExplodeLayer = layerExploderExplodeLayer;
        this.layerExploderRadiusOfNewParticles = layerExploderRadiusOfNewParticles;
        this.layerExploderVelocityDispersion = layerExploderVelocityDispersion;
        this.layerMapAffectsAgeFeather = null;
        this.layerMapAffectsCharacters = null;
        this.layerMapAffectsOlderYoungerThan = null;
        this.layerMapAffectsParticlesFrom = null;
        this.layerMapAffectsSelectionMap = null;
        this.layerMapLayerMapLayer = null;
        this.layerMapTimeOffset = null;
        this.layerMapTimeOffsetType = null;
        this.optionsAutoOrientRotation = optionsAutoOrientRotation;
        this.optionsCannonText = optionsCannonText;
        this.optionsGridText = optionsGridText;
        this.particleExploderAffectsAgeFeather = null;
        this.particleExploderAffectsCharacters = null;
        this.particleExploderAffectsOlderYoungerThan = null;
        this.particleExploderAffectsParticlesFrom = null;
        this.particleExploderAffectsSelectionMap = null;
        this.particleExploderRadiusOfNewParticles = particleExploderRadiusOfNewParticles;
        this.particleExploderVelocityDispersion = particleExploderVelocityDispersion;
        this.persistentPropertyMapperAffectsAgeFeather = null;
        this.persistentPropertyMapperAffectsCharacters = null;
        this.persistentPropertyMapperAffectsOlderYoungerThan = null;
        this.persistentPropertyMapperAffectsParticlesFrom = null;
        this.persistentPropertyMapperAffectsSelectionMap = null;
        this.persistentPropertyMapperBlueMax = null;
        this.persistentPropertyMapperBlueMin = null;
        this.persistentPropertyMapperGreenMax = null;
        this.persistentPropertyMapperGreenMin = null;
        this.persistentPropertyMapperMapBlueTo = null;
        this.persistentPropertyMapperMapGreenTo = null;
        this.persistentPropertyMapperMapRedTo = null;
        this.persistentPropertyMapperRedMax = null;
        this.persistentPropertyMapperRedMin = null;
        this.persistentPropertyMapperUseLayerAsMap = null;
        this.randomSeed = null;
        this.repelAffectsAgeFeather = null;
        this.repelAffectsCharacters = null;
        this.repelAffectsOlderYoungerThan = null;
        this.repelAffectsParticlesFrom = null;
        this.repelAffectsSelectionMap = null;
        this.repelRepelForce = null;
        this.repelRepelForceRadius = null;
        this.repelRepellerAgeFeather = null;
        this.repelRepellerCharacters = null;
        this.repelRepellerOlderYoungerThan = null;
        this.repelRepellerParticlesFrom = null;
        this.repelRepellerSelectionMap = null;
        this.wallAffectsAgeFeather = null;
        this.wallAffectsCharacters = null;
        this.wallAffectsOlderYoungerThan = null;
        this.wallAffectsParticlesFrom = null;
        this.wallAffectsSelectionMap = null;
        this.wallWallBoundary = null;
    }

    /**
     * Creates options for `CreateParticlePlaygroundOptions` with positional values.
     */
    public CreateParticlePlaygroundOptions(String optionsCannonText, String optionsGridText, Boolean optionsAutoOrientRotation, Vector2 cannonCannonPosition, Double cannonBarrelRadius, Double cannonParticlesPerSecond, Double cannonBarrelAngle, Double cannonDirectionRandomSpread, Double cannonVelocity, Double cannonVelocityRandomSpread, Color4 cannonCannonColor, Double cannonCannonParticleRadius, Vector2 gridGridPosition, Double gridGridWidth, Double gridGridHeight, Double gridParticlesAcross, Double gridParticlesDown, Color4 gridGridColor, Double gridGridParticleRadius, Integer layerExploderExplodeLayer, Double layerExploderRadiusOfNewParticles, Double layerExploderVelocityDispersion, Double particleExploderRadiusOfNewParticles, Double particleExploderVelocityDispersion, Long particleExploderAffectsParticlesFrom) {
        this.cannonBarrelAngle = cannonBarrelAngle;
        this.cannonBarrelRadius = cannonBarrelRadius;
        this.cannonCannonColor = cannonCannonColor;
        this.cannonCannonParticleRadius = cannonCannonParticleRadius;
        this.cannonCannonPosition = cannonCannonPosition;
        this.cannonDirectionRandomSpread = cannonDirectionRandomSpread;
        this.cannonParticlesPerSecond = cannonParticlesPerSecond;
        this.cannonVelocity = cannonVelocity;
        this.cannonVelocityRandomSpread = cannonVelocityRandomSpread;
        this.ephemeralPropertyMapperAffectsAgeFeather = null;
        this.ephemeralPropertyMapperAffectsCharacters = null;
        this.ephemeralPropertyMapperAffectsOlderYoungerThan = null;
        this.ephemeralPropertyMapperAffectsParticlesFrom = null;
        this.ephemeralPropertyMapperAffectsSelectionMap = null;
        this.ephemeralPropertyMapperBlueMax = null;
        this.ephemeralPropertyMapperBlueMin = null;
        this.ephemeralPropertyMapperBlueOperator = null;
        this.ephemeralPropertyMapperGreenMax = null;
        this.ephemeralPropertyMapperGreenMin = null;
        this.ephemeralPropertyMapperGreenOperator = null;
        this.ephemeralPropertyMapperMapBlueTo = null;
        this.ephemeralPropertyMapperMapGreenTo = null;
        this.ephemeralPropertyMapperMapRedTo = null;
        this.ephemeralPropertyMapperRedMax = null;
        this.ephemeralPropertyMapperRedMin = null;
        this.ephemeralPropertyMapperRedOperator = null;
        this.ephemeralPropertyMapperUseLayerAsMap = null;
        this.gravityAffectsAgeFeather = null;
        this.gravityAffectsCharacters = null;
        this.gravityAffectsOlderYoungerThan = null;
        this.gravityAffectsParticlesFrom = null;
        this.gravityAffectsSelectionMap = null;
        this.gravityGravityDirection = null;
        this.gravityGravityForce = null;
        this.gravityGravityForceRandomSpread = null;
        this.gridGridColor = gridGridColor;
        this.gridGridHeight = gridGridHeight;
        this.gridGridParticleRadius = gridGridParticleRadius;
        this.gridGridPosition = gridGridPosition;
        this.gridGridWidth = gridGridWidth;
        this.gridParticlesAcross = gridParticlesAcross;
        this.gridParticlesDown = gridParticlesDown;
        this.layerExploderExplodeLayer = layerExploderExplodeLayer;
        this.layerExploderRadiusOfNewParticles = layerExploderRadiusOfNewParticles;
        this.layerExploderVelocityDispersion = layerExploderVelocityDispersion;
        this.layerMapAffectsAgeFeather = null;
        this.layerMapAffectsCharacters = null;
        this.layerMapAffectsOlderYoungerThan = null;
        this.layerMapAffectsParticlesFrom = null;
        this.layerMapAffectsSelectionMap = null;
        this.layerMapLayerMapLayer = null;
        this.layerMapTimeOffset = null;
        this.layerMapTimeOffsetType = null;
        this.optionsAutoOrientRotation = optionsAutoOrientRotation;
        this.optionsCannonText = optionsCannonText;
        this.optionsGridText = optionsGridText;
        this.particleExploderAffectsAgeFeather = null;
        this.particleExploderAffectsCharacters = null;
        this.particleExploderAffectsOlderYoungerThan = null;
        this.particleExploderAffectsParticlesFrom = particleExploderAffectsParticlesFrom;
        this.particleExploderAffectsSelectionMap = null;
        this.particleExploderRadiusOfNewParticles = particleExploderRadiusOfNewParticles;
        this.particleExploderVelocityDispersion = particleExploderVelocityDispersion;
        this.persistentPropertyMapperAffectsAgeFeather = null;
        this.persistentPropertyMapperAffectsCharacters = null;
        this.persistentPropertyMapperAffectsOlderYoungerThan = null;
        this.persistentPropertyMapperAffectsParticlesFrom = null;
        this.persistentPropertyMapperAffectsSelectionMap = null;
        this.persistentPropertyMapperBlueMax = null;
        this.persistentPropertyMapperBlueMin = null;
        this.persistentPropertyMapperGreenMax = null;
        this.persistentPropertyMapperGreenMin = null;
        this.persistentPropertyMapperMapBlueTo = null;
        this.persistentPropertyMapperMapGreenTo = null;
        this.persistentPropertyMapperMapRedTo = null;
        this.persistentPropertyMapperRedMax = null;
        this.persistentPropertyMapperRedMin = null;
        this.persistentPropertyMapperUseLayerAsMap = null;
        this.randomSeed = null;
        this.repelAffectsAgeFeather = null;
        this.repelAffectsCharacters = null;
        this.repelAffectsOlderYoungerThan = null;
        this.repelAffectsParticlesFrom = null;
        this.repelAffectsSelectionMap = null;
        this.repelRepelForce = null;
        this.repelRepelForceRadius = null;
        this.repelRepellerAgeFeather = null;
        this.repelRepellerCharacters = null;
        this.repelRepellerOlderYoungerThan = null;
        this.repelRepellerParticlesFrom = null;
        this.repelRepellerSelectionMap = null;
        this.wallAffectsAgeFeather = null;
        this.wallAffectsCharacters = null;
        this.wallAffectsOlderYoungerThan = null;
        this.wallAffectsParticlesFrom = null;
        this.wallAffectsSelectionMap = null;
        this.wallWallBoundary = null;
    }

    /**
     * Creates options for `CreateParticlePlaygroundOptions` with positional values.
     */
    public CreateParticlePlaygroundOptions(String optionsCannonText, String optionsGridText, Boolean optionsAutoOrientRotation, Vector2 cannonCannonPosition, Double cannonBarrelRadius, Double cannonParticlesPerSecond, Double cannonBarrelAngle, Double cannonDirectionRandomSpread, Double cannonVelocity, Double cannonVelocityRandomSpread, Color4 cannonCannonColor, Double cannonCannonParticleRadius, Vector2 gridGridPosition, Double gridGridWidth, Double gridGridHeight, Double gridParticlesAcross, Double gridParticlesDown, Color4 gridGridColor, Double gridGridParticleRadius, Integer layerExploderExplodeLayer, Double layerExploderRadiusOfNewParticles, Double layerExploderVelocityDispersion, Double particleExploderRadiusOfNewParticles, Double particleExploderVelocityDispersion, Long particleExploderAffectsParticlesFrom, Integer particleExploderAffectsSelectionMap) {
        this.cannonBarrelAngle = cannonBarrelAngle;
        this.cannonBarrelRadius = cannonBarrelRadius;
        this.cannonCannonColor = cannonCannonColor;
        this.cannonCannonParticleRadius = cannonCannonParticleRadius;
        this.cannonCannonPosition = cannonCannonPosition;
        this.cannonDirectionRandomSpread = cannonDirectionRandomSpread;
        this.cannonParticlesPerSecond = cannonParticlesPerSecond;
        this.cannonVelocity = cannonVelocity;
        this.cannonVelocityRandomSpread = cannonVelocityRandomSpread;
        this.ephemeralPropertyMapperAffectsAgeFeather = null;
        this.ephemeralPropertyMapperAffectsCharacters = null;
        this.ephemeralPropertyMapperAffectsOlderYoungerThan = null;
        this.ephemeralPropertyMapperAffectsParticlesFrom = null;
        this.ephemeralPropertyMapperAffectsSelectionMap = null;
        this.ephemeralPropertyMapperBlueMax = null;
        this.ephemeralPropertyMapperBlueMin = null;
        this.ephemeralPropertyMapperBlueOperator = null;
        this.ephemeralPropertyMapperGreenMax = null;
        this.ephemeralPropertyMapperGreenMin = null;
        this.ephemeralPropertyMapperGreenOperator = null;
        this.ephemeralPropertyMapperMapBlueTo = null;
        this.ephemeralPropertyMapperMapGreenTo = null;
        this.ephemeralPropertyMapperMapRedTo = null;
        this.ephemeralPropertyMapperRedMax = null;
        this.ephemeralPropertyMapperRedMin = null;
        this.ephemeralPropertyMapperRedOperator = null;
        this.ephemeralPropertyMapperUseLayerAsMap = null;
        this.gravityAffectsAgeFeather = null;
        this.gravityAffectsCharacters = null;
        this.gravityAffectsOlderYoungerThan = null;
        this.gravityAffectsParticlesFrom = null;
        this.gravityAffectsSelectionMap = null;
        this.gravityGravityDirection = null;
        this.gravityGravityForce = null;
        this.gravityGravityForceRandomSpread = null;
        this.gridGridColor = gridGridColor;
        this.gridGridHeight = gridGridHeight;
        this.gridGridParticleRadius = gridGridParticleRadius;
        this.gridGridPosition = gridGridPosition;
        this.gridGridWidth = gridGridWidth;
        this.gridParticlesAcross = gridParticlesAcross;
        this.gridParticlesDown = gridParticlesDown;
        this.layerExploderExplodeLayer = layerExploderExplodeLayer;
        this.layerExploderRadiusOfNewParticles = layerExploderRadiusOfNewParticles;
        this.layerExploderVelocityDispersion = layerExploderVelocityDispersion;
        this.layerMapAffectsAgeFeather = null;
        this.layerMapAffectsCharacters = null;
        this.layerMapAffectsOlderYoungerThan = null;
        this.layerMapAffectsParticlesFrom = null;
        this.layerMapAffectsSelectionMap = null;
        this.layerMapLayerMapLayer = null;
        this.layerMapTimeOffset = null;
        this.layerMapTimeOffsetType = null;
        this.optionsAutoOrientRotation = optionsAutoOrientRotation;
        this.optionsCannonText = optionsCannonText;
        this.optionsGridText = optionsGridText;
        this.particleExploderAffectsAgeFeather = null;
        this.particleExploderAffectsCharacters = null;
        this.particleExploderAffectsOlderYoungerThan = null;
        this.particleExploderAffectsParticlesFrom = particleExploderAffectsParticlesFrom;
        this.particleExploderAffectsSelectionMap = particleExploderAffectsSelectionMap;
        this.particleExploderRadiusOfNewParticles = particleExploderRadiusOfNewParticles;
        this.particleExploderVelocityDispersion = particleExploderVelocityDispersion;
        this.persistentPropertyMapperAffectsAgeFeather = null;
        this.persistentPropertyMapperAffectsCharacters = null;
        this.persistentPropertyMapperAffectsOlderYoungerThan = null;
        this.persistentPropertyMapperAffectsParticlesFrom = null;
        this.persistentPropertyMapperAffectsSelectionMap = null;
        this.persistentPropertyMapperBlueMax = null;
        this.persistentPropertyMapperBlueMin = null;
        this.persistentPropertyMapperGreenMax = null;
        this.persistentPropertyMapperGreenMin = null;
        this.persistentPropertyMapperMapBlueTo = null;
        this.persistentPropertyMapperMapGreenTo = null;
        this.persistentPropertyMapperMapRedTo = null;
        this.persistentPropertyMapperRedMax = null;
        this.persistentPropertyMapperRedMin = null;
        this.persistentPropertyMapperUseLayerAsMap = null;
        this.randomSeed = null;
        this.repelAffectsAgeFeather = null;
        this.repelAffectsCharacters = null;
        this.repelAffectsOlderYoungerThan = null;
        this.repelAffectsParticlesFrom = null;
        this.repelAffectsSelectionMap = null;
        this.repelRepelForce = null;
        this.repelRepelForceRadius = null;
        this.repelRepellerAgeFeather = null;
        this.repelRepellerCharacters = null;
        this.repelRepellerOlderYoungerThan = null;
        this.repelRepellerParticlesFrom = null;
        this.repelRepellerSelectionMap = null;
        this.wallAffectsAgeFeather = null;
        this.wallAffectsCharacters = null;
        this.wallAffectsOlderYoungerThan = null;
        this.wallAffectsParticlesFrom = null;
        this.wallAffectsSelectionMap = null;
        this.wallWallBoundary = null;
    }

    /**
     * Creates options for `CreateParticlePlaygroundOptions` with positional values.
     */
    public CreateParticlePlaygroundOptions(String optionsCannonText, String optionsGridText, Boolean optionsAutoOrientRotation, Vector2 cannonCannonPosition, Double cannonBarrelRadius, Double cannonParticlesPerSecond, Double cannonBarrelAngle, Double cannonDirectionRandomSpread, Double cannonVelocity, Double cannonVelocityRandomSpread, Color4 cannonCannonColor, Double cannonCannonParticleRadius, Vector2 gridGridPosition, Double gridGridWidth, Double gridGridHeight, Double gridParticlesAcross, Double gridParticlesDown, Color4 gridGridColor, Double gridGridParticleRadius, Integer layerExploderExplodeLayer, Double layerExploderRadiusOfNewParticles, Double layerExploderVelocityDispersion, Double particleExploderRadiusOfNewParticles, Double particleExploderVelocityDispersion, Long particleExploderAffectsParticlesFrom, Integer particleExploderAffectsSelectionMap, String particleExploderAffectsCharacters) {
        this.cannonBarrelAngle = cannonBarrelAngle;
        this.cannonBarrelRadius = cannonBarrelRadius;
        this.cannonCannonColor = cannonCannonColor;
        this.cannonCannonParticleRadius = cannonCannonParticleRadius;
        this.cannonCannonPosition = cannonCannonPosition;
        this.cannonDirectionRandomSpread = cannonDirectionRandomSpread;
        this.cannonParticlesPerSecond = cannonParticlesPerSecond;
        this.cannonVelocity = cannonVelocity;
        this.cannonVelocityRandomSpread = cannonVelocityRandomSpread;
        this.ephemeralPropertyMapperAffectsAgeFeather = null;
        this.ephemeralPropertyMapperAffectsCharacters = null;
        this.ephemeralPropertyMapperAffectsOlderYoungerThan = null;
        this.ephemeralPropertyMapperAffectsParticlesFrom = null;
        this.ephemeralPropertyMapperAffectsSelectionMap = null;
        this.ephemeralPropertyMapperBlueMax = null;
        this.ephemeralPropertyMapperBlueMin = null;
        this.ephemeralPropertyMapperBlueOperator = null;
        this.ephemeralPropertyMapperGreenMax = null;
        this.ephemeralPropertyMapperGreenMin = null;
        this.ephemeralPropertyMapperGreenOperator = null;
        this.ephemeralPropertyMapperMapBlueTo = null;
        this.ephemeralPropertyMapperMapGreenTo = null;
        this.ephemeralPropertyMapperMapRedTo = null;
        this.ephemeralPropertyMapperRedMax = null;
        this.ephemeralPropertyMapperRedMin = null;
        this.ephemeralPropertyMapperRedOperator = null;
        this.ephemeralPropertyMapperUseLayerAsMap = null;
        this.gravityAffectsAgeFeather = null;
        this.gravityAffectsCharacters = null;
        this.gravityAffectsOlderYoungerThan = null;
        this.gravityAffectsParticlesFrom = null;
        this.gravityAffectsSelectionMap = null;
        this.gravityGravityDirection = null;
        this.gravityGravityForce = null;
        this.gravityGravityForceRandomSpread = null;
        this.gridGridColor = gridGridColor;
        this.gridGridHeight = gridGridHeight;
        this.gridGridParticleRadius = gridGridParticleRadius;
        this.gridGridPosition = gridGridPosition;
        this.gridGridWidth = gridGridWidth;
        this.gridParticlesAcross = gridParticlesAcross;
        this.gridParticlesDown = gridParticlesDown;
        this.layerExploderExplodeLayer = layerExploderExplodeLayer;
        this.layerExploderRadiusOfNewParticles = layerExploderRadiusOfNewParticles;
        this.layerExploderVelocityDispersion = layerExploderVelocityDispersion;
        this.layerMapAffectsAgeFeather = null;
        this.layerMapAffectsCharacters = null;
        this.layerMapAffectsOlderYoungerThan = null;
        this.layerMapAffectsParticlesFrom = null;
        this.layerMapAffectsSelectionMap = null;
        this.layerMapLayerMapLayer = null;
        this.layerMapTimeOffset = null;
        this.layerMapTimeOffsetType = null;
        this.optionsAutoOrientRotation = optionsAutoOrientRotation;
        this.optionsCannonText = optionsCannonText;
        this.optionsGridText = optionsGridText;
        this.particleExploderAffectsAgeFeather = null;
        this.particleExploderAffectsCharacters = particleExploderAffectsCharacters;
        this.particleExploderAffectsOlderYoungerThan = null;
        this.particleExploderAffectsParticlesFrom = particleExploderAffectsParticlesFrom;
        this.particleExploderAffectsSelectionMap = particleExploderAffectsSelectionMap;
        this.particleExploderRadiusOfNewParticles = particleExploderRadiusOfNewParticles;
        this.particleExploderVelocityDispersion = particleExploderVelocityDispersion;
        this.persistentPropertyMapperAffectsAgeFeather = null;
        this.persistentPropertyMapperAffectsCharacters = null;
        this.persistentPropertyMapperAffectsOlderYoungerThan = null;
        this.persistentPropertyMapperAffectsParticlesFrom = null;
        this.persistentPropertyMapperAffectsSelectionMap = null;
        this.persistentPropertyMapperBlueMax = null;
        this.persistentPropertyMapperBlueMin = null;
        this.persistentPropertyMapperGreenMax = null;
        this.persistentPropertyMapperGreenMin = null;
        this.persistentPropertyMapperMapBlueTo = null;
        this.persistentPropertyMapperMapGreenTo = null;
        this.persistentPropertyMapperMapRedTo = null;
        this.persistentPropertyMapperRedMax = null;
        this.persistentPropertyMapperRedMin = null;
        this.persistentPropertyMapperUseLayerAsMap = null;
        this.randomSeed = null;
        this.repelAffectsAgeFeather = null;
        this.repelAffectsCharacters = null;
        this.repelAffectsOlderYoungerThan = null;
        this.repelAffectsParticlesFrom = null;
        this.repelAffectsSelectionMap = null;
        this.repelRepelForce = null;
        this.repelRepelForceRadius = null;
        this.repelRepellerAgeFeather = null;
        this.repelRepellerCharacters = null;
        this.repelRepellerOlderYoungerThan = null;
        this.repelRepellerParticlesFrom = null;
        this.repelRepellerSelectionMap = null;
        this.wallAffectsAgeFeather = null;
        this.wallAffectsCharacters = null;
        this.wallAffectsOlderYoungerThan = null;
        this.wallAffectsParticlesFrom = null;
        this.wallAffectsSelectionMap = null;
        this.wallWallBoundary = null;
    }

    /**
     * Creates options for `CreateParticlePlaygroundOptions` with positional values.
     */
    public CreateParticlePlaygroundOptions(String optionsCannonText, String optionsGridText, Boolean optionsAutoOrientRotation, Vector2 cannonCannonPosition, Double cannonBarrelRadius, Double cannonParticlesPerSecond, Double cannonBarrelAngle, Double cannonDirectionRandomSpread, Double cannonVelocity, Double cannonVelocityRandomSpread, Color4 cannonCannonColor, Double cannonCannonParticleRadius, Vector2 gridGridPosition, Double gridGridWidth, Double gridGridHeight, Double gridParticlesAcross, Double gridParticlesDown, Color4 gridGridColor, Double gridGridParticleRadius, Integer layerExploderExplodeLayer, Double layerExploderRadiusOfNewParticles, Double layerExploderVelocityDispersion, Double particleExploderRadiusOfNewParticles, Double particleExploderVelocityDispersion, Long particleExploderAffectsParticlesFrom, Integer particleExploderAffectsSelectionMap, String particleExploderAffectsCharacters, Double particleExploderAffectsOlderYoungerThan) {
        this.cannonBarrelAngle = cannonBarrelAngle;
        this.cannonBarrelRadius = cannonBarrelRadius;
        this.cannonCannonColor = cannonCannonColor;
        this.cannonCannonParticleRadius = cannonCannonParticleRadius;
        this.cannonCannonPosition = cannonCannonPosition;
        this.cannonDirectionRandomSpread = cannonDirectionRandomSpread;
        this.cannonParticlesPerSecond = cannonParticlesPerSecond;
        this.cannonVelocity = cannonVelocity;
        this.cannonVelocityRandomSpread = cannonVelocityRandomSpread;
        this.ephemeralPropertyMapperAffectsAgeFeather = null;
        this.ephemeralPropertyMapperAffectsCharacters = null;
        this.ephemeralPropertyMapperAffectsOlderYoungerThan = null;
        this.ephemeralPropertyMapperAffectsParticlesFrom = null;
        this.ephemeralPropertyMapperAffectsSelectionMap = null;
        this.ephemeralPropertyMapperBlueMax = null;
        this.ephemeralPropertyMapperBlueMin = null;
        this.ephemeralPropertyMapperBlueOperator = null;
        this.ephemeralPropertyMapperGreenMax = null;
        this.ephemeralPropertyMapperGreenMin = null;
        this.ephemeralPropertyMapperGreenOperator = null;
        this.ephemeralPropertyMapperMapBlueTo = null;
        this.ephemeralPropertyMapperMapGreenTo = null;
        this.ephemeralPropertyMapperMapRedTo = null;
        this.ephemeralPropertyMapperRedMax = null;
        this.ephemeralPropertyMapperRedMin = null;
        this.ephemeralPropertyMapperRedOperator = null;
        this.ephemeralPropertyMapperUseLayerAsMap = null;
        this.gravityAffectsAgeFeather = null;
        this.gravityAffectsCharacters = null;
        this.gravityAffectsOlderYoungerThan = null;
        this.gravityAffectsParticlesFrom = null;
        this.gravityAffectsSelectionMap = null;
        this.gravityGravityDirection = null;
        this.gravityGravityForce = null;
        this.gravityGravityForceRandomSpread = null;
        this.gridGridColor = gridGridColor;
        this.gridGridHeight = gridGridHeight;
        this.gridGridParticleRadius = gridGridParticleRadius;
        this.gridGridPosition = gridGridPosition;
        this.gridGridWidth = gridGridWidth;
        this.gridParticlesAcross = gridParticlesAcross;
        this.gridParticlesDown = gridParticlesDown;
        this.layerExploderExplodeLayer = layerExploderExplodeLayer;
        this.layerExploderRadiusOfNewParticles = layerExploderRadiusOfNewParticles;
        this.layerExploderVelocityDispersion = layerExploderVelocityDispersion;
        this.layerMapAffectsAgeFeather = null;
        this.layerMapAffectsCharacters = null;
        this.layerMapAffectsOlderYoungerThan = null;
        this.layerMapAffectsParticlesFrom = null;
        this.layerMapAffectsSelectionMap = null;
        this.layerMapLayerMapLayer = null;
        this.layerMapTimeOffset = null;
        this.layerMapTimeOffsetType = null;
        this.optionsAutoOrientRotation = optionsAutoOrientRotation;
        this.optionsCannonText = optionsCannonText;
        this.optionsGridText = optionsGridText;
        this.particleExploderAffectsAgeFeather = null;
        this.particleExploderAffectsCharacters = particleExploderAffectsCharacters;
        this.particleExploderAffectsOlderYoungerThan = particleExploderAffectsOlderYoungerThan;
        this.particleExploderAffectsParticlesFrom = particleExploderAffectsParticlesFrom;
        this.particleExploderAffectsSelectionMap = particleExploderAffectsSelectionMap;
        this.particleExploderRadiusOfNewParticles = particleExploderRadiusOfNewParticles;
        this.particleExploderVelocityDispersion = particleExploderVelocityDispersion;
        this.persistentPropertyMapperAffectsAgeFeather = null;
        this.persistentPropertyMapperAffectsCharacters = null;
        this.persistentPropertyMapperAffectsOlderYoungerThan = null;
        this.persistentPropertyMapperAffectsParticlesFrom = null;
        this.persistentPropertyMapperAffectsSelectionMap = null;
        this.persistentPropertyMapperBlueMax = null;
        this.persistentPropertyMapperBlueMin = null;
        this.persistentPropertyMapperGreenMax = null;
        this.persistentPropertyMapperGreenMin = null;
        this.persistentPropertyMapperMapBlueTo = null;
        this.persistentPropertyMapperMapGreenTo = null;
        this.persistentPropertyMapperMapRedTo = null;
        this.persistentPropertyMapperRedMax = null;
        this.persistentPropertyMapperRedMin = null;
        this.persistentPropertyMapperUseLayerAsMap = null;
        this.randomSeed = null;
        this.repelAffectsAgeFeather = null;
        this.repelAffectsCharacters = null;
        this.repelAffectsOlderYoungerThan = null;
        this.repelAffectsParticlesFrom = null;
        this.repelAffectsSelectionMap = null;
        this.repelRepelForce = null;
        this.repelRepelForceRadius = null;
        this.repelRepellerAgeFeather = null;
        this.repelRepellerCharacters = null;
        this.repelRepellerOlderYoungerThan = null;
        this.repelRepellerParticlesFrom = null;
        this.repelRepellerSelectionMap = null;
        this.wallAffectsAgeFeather = null;
        this.wallAffectsCharacters = null;
        this.wallAffectsOlderYoungerThan = null;
        this.wallAffectsParticlesFrom = null;
        this.wallAffectsSelectionMap = null;
        this.wallWallBoundary = null;
    }

    /**
     * Creates options for `CreateParticlePlaygroundOptions` with positional values.
     */
    public CreateParticlePlaygroundOptions(String optionsCannonText, String optionsGridText, Boolean optionsAutoOrientRotation, Vector2 cannonCannonPosition, Double cannonBarrelRadius, Double cannonParticlesPerSecond, Double cannonBarrelAngle, Double cannonDirectionRandomSpread, Double cannonVelocity, Double cannonVelocityRandomSpread, Color4 cannonCannonColor, Double cannonCannonParticleRadius, Vector2 gridGridPosition, Double gridGridWidth, Double gridGridHeight, Double gridParticlesAcross, Double gridParticlesDown, Color4 gridGridColor, Double gridGridParticleRadius, Integer layerExploderExplodeLayer, Double layerExploderRadiusOfNewParticles, Double layerExploderVelocityDispersion, Double particleExploderRadiusOfNewParticles, Double particleExploderVelocityDispersion, Long particleExploderAffectsParticlesFrom, Integer particleExploderAffectsSelectionMap, String particleExploderAffectsCharacters, Double particleExploderAffectsOlderYoungerThan, Double particleExploderAffectsAgeFeather) {
        this.cannonBarrelAngle = cannonBarrelAngle;
        this.cannonBarrelRadius = cannonBarrelRadius;
        this.cannonCannonColor = cannonCannonColor;
        this.cannonCannonParticleRadius = cannonCannonParticleRadius;
        this.cannonCannonPosition = cannonCannonPosition;
        this.cannonDirectionRandomSpread = cannonDirectionRandomSpread;
        this.cannonParticlesPerSecond = cannonParticlesPerSecond;
        this.cannonVelocity = cannonVelocity;
        this.cannonVelocityRandomSpread = cannonVelocityRandomSpread;
        this.ephemeralPropertyMapperAffectsAgeFeather = null;
        this.ephemeralPropertyMapperAffectsCharacters = null;
        this.ephemeralPropertyMapperAffectsOlderYoungerThan = null;
        this.ephemeralPropertyMapperAffectsParticlesFrom = null;
        this.ephemeralPropertyMapperAffectsSelectionMap = null;
        this.ephemeralPropertyMapperBlueMax = null;
        this.ephemeralPropertyMapperBlueMin = null;
        this.ephemeralPropertyMapperBlueOperator = null;
        this.ephemeralPropertyMapperGreenMax = null;
        this.ephemeralPropertyMapperGreenMin = null;
        this.ephemeralPropertyMapperGreenOperator = null;
        this.ephemeralPropertyMapperMapBlueTo = null;
        this.ephemeralPropertyMapperMapGreenTo = null;
        this.ephemeralPropertyMapperMapRedTo = null;
        this.ephemeralPropertyMapperRedMax = null;
        this.ephemeralPropertyMapperRedMin = null;
        this.ephemeralPropertyMapperRedOperator = null;
        this.ephemeralPropertyMapperUseLayerAsMap = null;
        this.gravityAffectsAgeFeather = null;
        this.gravityAffectsCharacters = null;
        this.gravityAffectsOlderYoungerThan = null;
        this.gravityAffectsParticlesFrom = null;
        this.gravityAffectsSelectionMap = null;
        this.gravityGravityDirection = null;
        this.gravityGravityForce = null;
        this.gravityGravityForceRandomSpread = null;
        this.gridGridColor = gridGridColor;
        this.gridGridHeight = gridGridHeight;
        this.gridGridParticleRadius = gridGridParticleRadius;
        this.gridGridPosition = gridGridPosition;
        this.gridGridWidth = gridGridWidth;
        this.gridParticlesAcross = gridParticlesAcross;
        this.gridParticlesDown = gridParticlesDown;
        this.layerExploderExplodeLayer = layerExploderExplodeLayer;
        this.layerExploderRadiusOfNewParticles = layerExploderRadiusOfNewParticles;
        this.layerExploderVelocityDispersion = layerExploderVelocityDispersion;
        this.layerMapAffectsAgeFeather = null;
        this.layerMapAffectsCharacters = null;
        this.layerMapAffectsOlderYoungerThan = null;
        this.layerMapAffectsParticlesFrom = null;
        this.layerMapAffectsSelectionMap = null;
        this.layerMapLayerMapLayer = null;
        this.layerMapTimeOffset = null;
        this.layerMapTimeOffsetType = null;
        this.optionsAutoOrientRotation = optionsAutoOrientRotation;
        this.optionsCannonText = optionsCannonText;
        this.optionsGridText = optionsGridText;
        this.particleExploderAffectsAgeFeather = particleExploderAffectsAgeFeather;
        this.particleExploderAffectsCharacters = particleExploderAffectsCharacters;
        this.particleExploderAffectsOlderYoungerThan = particleExploderAffectsOlderYoungerThan;
        this.particleExploderAffectsParticlesFrom = particleExploderAffectsParticlesFrom;
        this.particleExploderAffectsSelectionMap = particleExploderAffectsSelectionMap;
        this.particleExploderRadiusOfNewParticles = particleExploderRadiusOfNewParticles;
        this.particleExploderVelocityDispersion = particleExploderVelocityDispersion;
        this.persistentPropertyMapperAffectsAgeFeather = null;
        this.persistentPropertyMapperAffectsCharacters = null;
        this.persistentPropertyMapperAffectsOlderYoungerThan = null;
        this.persistentPropertyMapperAffectsParticlesFrom = null;
        this.persistentPropertyMapperAffectsSelectionMap = null;
        this.persistentPropertyMapperBlueMax = null;
        this.persistentPropertyMapperBlueMin = null;
        this.persistentPropertyMapperGreenMax = null;
        this.persistentPropertyMapperGreenMin = null;
        this.persistentPropertyMapperMapBlueTo = null;
        this.persistentPropertyMapperMapGreenTo = null;
        this.persistentPropertyMapperMapRedTo = null;
        this.persistentPropertyMapperRedMax = null;
        this.persistentPropertyMapperRedMin = null;
        this.persistentPropertyMapperUseLayerAsMap = null;
        this.randomSeed = null;
        this.repelAffectsAgeFeather = null;
        this.repelAffectsCharacters = null;
        this.repelAffectsOlderYoungerThan = null;
        this.repelAffectsParticlesFrom = null;
        this.repelAffectsSelectionMap = null;
        this.repelRepelForce = null;
        this.repelRepelForceRadius = null;
        this.repelRepellerAgeFeather = null;
        this.repelRepellerCharacters = null;
        this.repelRepellerOlderYoungerThan = null;
        this.repelRepellerParticlesFrom = null;
        this.repelRepellerSelectionMap = null;
        this.wallAffectsAgeFeather = null;
        this.wallAffectsCharacters = null;
        this.wallAffectsOlderYoungerThan = null;
        this.wallAffectsParticlesFrom = null;
        this.wallAffectsSelectionMap = null;
        this.wallWallBoundary = null;
    }

    /**
     * Creates options for `CreateParticlePlaygroundOptions` with positional values.
     */
    public CreateParticlePlaygroundOptions(String optionsCannonText, String optionsGridText, Boolean optionsAutoOrientRotation, Vector2 cannonCannonPosition, Double cannonBarrelRadius, Double cannonParticlesPerSecond, Double cannonBarrelAngle, Double cannonDirectionRandomSpread, Double cannonVelocity, Double cannonVelocityRandomSpread, Color4 cannonCannonColor, Double cannonCannonParticleRadius, Vector2 gridGridPosition, Double gridGridWidth, Double gridGridHeight, Double gridParticlesAcross, Double gridParticlesDown, Color4 gridGridColor, Double gridGridParticleRadius, Integer layerExploderExplodeLayer, Double layerExploderRadiusOfNewParticles, Double layerExploderVelocityDispersion, Double particleExploderRadiusOfNewParticles, Double particleExploderVelocityDispersion, Long particleExploderAffectsParticlesFrom, Integer particleExploderAffectsSelectionMap, String particleExploderAffectsCharacters, Double particleExploderAffectsOlderYoungerThan, Double particleExploderAffectsAgeFeather, Integer layerMapLayerMapLayer) {
        this.cannonBarrelAngle = cannonBarrelAngle;
        this.cannonBarrelRadius = cannonBarrelRadius;
        this.cannonCannonColor = cannonCannonColor;
        this.cannonCannonParticleRadius = cannonCannonParticleRadius;
        this.cannonCannonPosition = cannonCannonPosition;
        this.cannonDirectionRandomSpread = cannonDirectionRandomSpread;
        this.cannonParticlesPerSecond = cannonParticlesPerSecond;
        this.cannonVelocity = cannonVelocity;
        this.cannonVelocityRandomSpread = cannonVelocityRandomSpread;
        this.ephemeralPropertyMapperAffectsAgeFeather = null;
        this.ephemeralPropertyMapperAffectsCharacters = null;
        this.ephemeralPropertyMapperAffectsOlderYoungerThan = null;
        this.ephemeralPropertyMapperAffectsParticlesFrom = null;
        this.ephemeralPropertyMapperAffectsSelectionMap = null;
        this.ephemeralPropertyMapperBlueMax = null;
        this.ephemeralPropertyMapperBlueMin = null;
        this.ephemeralPropertyMapperBlueOperator = null;
        this.ephemeralPropertyMapperGreenMax = null;
        this.ephemeralPropertyMapperGreenMin = null;
        this.ephemeralPropertyMapperGreenOperator = null;
        this.ephemeralPropertyMapperMapBlueTo = null;
        this.ephemeralPropertyMapperMapGreenTo = null;
        this.ephemeralPropertyMapperMapRedTo = null;
        this.ephemeralPropertyMapperRedMax = null;
        this.ephemeralPropertyMapperRedMin = null;
        this.ephemeralPropertyMapperRedOperator = null;
        this.ephemeralPropertyMapperUseLayerAsMap = null;
        this.gravityAffectsAgeFeather = null;
        this.gravityAffectsCharacters = null;
        this.gravityAffectsOlderYoungerThan = null;
        this.gravityAffectsParticlesFrom = null;
        this.gravityAffectsSelectionMap = null;
        this.gravityGravityDirection = null;
        this.gravityGravityForce = null;
        this.gravityGravityForceRandomSpread = null;
        this.gridGridColor = gridGridColor;
        this.gridGridHeight = gridGridHeight;
        this.gridGridParticleRadius = gridGridParticleRadius;
        this.gridGridPosition = gridGridPosition;
        this.gridGridWidth = gridGridWidth;
        this.gridParticlesAcross = gridParticlesAcross;
        this.gridParticlesDown = gridParticlesDown;
        this.layerExploderExplodeLayer = layerExploderExplodeLayer;
        this.layerExploderRadiusOfNewParticles = layerExploderRadiusOfNewParticles;
        this.layerExploderVelocityDispersion = layerExploderVelocityDispersion;
        this.layerMapAffectsAgeFeather = null;
        this.layerMapAffectsCharacters = null;
        this.layerMapAffectsOlderYoungerThan = null;
        this.layerMapAffectsParticlesFrom = null;
        this.layerMapAffectsSelectionMap = null;
        this.layerMapLayerMapLayer = layerMapLayerMapLayer;
        this.layerMapTimeOffset = null;
        this.layerMapTimeOffsetType = null;
        this.optionsAutoOrientRotation = optionsAutoOrientRotation;
        this.optionsCannonText = optionsCannonText;
        this.optionsGridText = optionsGridText;
        this.particleExploderAffectsAgeFeather = particleExploderAffectsAgeFeather;
        this.particleExploderAffectsCharacters = particleExploderAffectsCharacters;
        this.particleExploderAffectsOlderYoungerThan = particleExploderAffectsOlderYoungerThan;
        this.particleExploderAffectsParticlesFrom = particleExploderAffectsParticlesFrom;
        this.particleExploderAffectsSelectionMap = particleExploderAffectsSelectionMap;
        this.particleExploderRadiusOfNewParticles = particleExploderRadiusOfNewParticles;
        this.particleExploderVelocityDispersion = particleExploderVelocityDispersion;
        this.persistentPropertyMapperAffectsAgeFeather = null;
        this.persistentPropertyMapperAffectsCharacters = null;
        this.persistentPropertyMapperAffectsOlderYoungerThan = null;
        this.persistentPropertyMapperAffectsParticlesFrom = null;
        this.persistentPropertyMapperAffectsSelectionMap = null;
        this.persistentPropertyMapperBlueMax = null;
        this.persistentPropertyMapperBlueMin = null;
        this.persistentPropertyMapperGreenMax = null;
        this.persistentPropertyMapperGreenMin = null;
        this.persistentPropertyMapperMapBlueTo = null;
        this.persistentPropertyMapperMapGreenTo = null;
        this.persistentPropertyMapperMapRedTo = null;
        this.persistentPropertyMapperRedMax = null;
        this.persistentPropertyMapperRedMin = null;
        this.persistentPropertyMapperUseLayerAsMap = null;
        this.randomSeed = null;
        this.repelAffectsAgeFeather = null;
        this.repelAffectsCharacters = null;
        this.repelAffectsOlderYoungerThan = null;
        this.repelAffectsParticlesFrom = null;
        this.repelAffectsSelectionMap = null;
        this.repelRepelForce = null;
        this.repelRepelForceRadius = null;
        this.repelRepellerAgeFeather = null;
        this.repelRepellerCharacters = null;
        this.repelRepellerOlderYoungerThan = null;
        this.repelRepellerParticlesFrom = null;
        this.repelRepellerSelectionMap = null;
        this.wallAffectsAgeFeather = null;
        this.wallAffectsCharacters = null;
        this.wallAffectsOlderYoungerThan = null;
        this.wallAffectsParticlesFrom = null;
        this.wallAffectsSelectionMap = null;
        this.wallWallBoundary = null;
    }

    /**
     * Creates options for `CreateParticlePlaygroundOptions` with positional values.
     */
    public CreateParticlePlaygroundOptions(String optionsCannonText, String optionsGridText, Boolean optionsAutoOrientRotation, Vector2 cannonCannonPosition, Double cannonBarrelRadius, Double cannonParticlesPerSecond, Double cannonBarrelAngle, Double cannonDirectionRandomSpread, Double cannonVelocity, Double cannonVelocityRandomSpread, Color4 cannonCannonColor, Double cannonCannonParticleRadius, Vector2 gridGridPosition, Double gridGridWidth, Double gridGridHeight, Double gridParticlesAcross, Double gridParticlesDown, Color4 gridGridColor, Double gridGridParticleRadius, Integer layerExploderExplodeLayer, Double layerExploderRadiusOfNewParticles, Double layerExploderVelocityDispersion, Double particleExploderRadiusOfNewParticles, Double particleExploderVelocityDispersion, Long particleExploderAffectsParticlesFrom, Integer particleExploderAffectsSelectionMap, String particleExploderAffectsCharacters, Double particleExploderAffectsOlderYoungerThan, Double particleExploderAffectsAgeFeather, Integer layerMapLayerMapLayer, Long layerMapTimeOffsetType) {
        this.cannonBarrelAngle = cannonBarrelAngle;
        this.cannonBarrelRadius = cannonBarrelRadius;
        this.cannonCannonColor = cannonCannonColor;
        this.cannonCannonParticleRadius = cannonCannonParticleRadius;
        this.cannonCannonPosition = cannonCannonPosition;
        this.cannonDirectionRandomSpread = cannonDirectionRandomSpread;
        this.cannonParticlesPerSecond = cannonParticlesPerSecond;
        this.cannonVelocity = cannonVelocity;
        this.cannonVelocityRandomSpread = cannonVelocityRandomSpread;
        this.ephemeralPropertyMapperAffectsAgeFeather = null;
        this.ephemeralPropertyMapperAffectsCharacters = null;
        this.ephemeralPropertyMapperAffectsOlderYoungerThan = null;
        this.ephemeralPropertyMapperAffectsParticlesFrom = null;
        this.ephemeralPropertyMapperAffectsSelectionMap = null;
        this.ephemeralPropertyMapperBlueMax = null;
        this.ephemeralPropertyMapperBlueMin = null;
        this.ephemeralPropertyMapperBlueOperator = null;
        this.ephemeralPropertyMapperGreenMax = null;
        this.ephemeralPropertyMapperGreenMin = null;
        this.ephemeralPropertyMapperGreenOperator = null;
        this.ephemeralPropertyMapperMapBlueTo = null;
        this.ephemeralPropertyMapperMapGreenTo = null;
        this.ephemeralPropertyMapperMapRedTo = null;
        this.ephemeralPropertyMapperRedMax = null;
        this.ephemeralPropertyMapperRedMin = null;
        this.ephemeralPropertyMapperRedOperator = null;
        this.ephemeralPropertyMapperUseLayerAsMap = null;
        this.gravityAffectsAgeFeather = null;
        this.gravityAffectsCharacters = null;
        this.gravityAffectsOlderYoungerThan = null;
        this.gravityAffectsParticlesFrom = null;
        this.gravityAffectsSelectionMap = null;
        this.gravityGravityDirection = null;
        this.gravityGravityForce = null;
        this.gravityGravityForceRandomSpread = null;
        this.gridGridColor = gridGridColor;
        this.gridGridHeight = gridGridHeight;
        this.gridGridParticleRadius = gridGridParticleRadius;
        this.gridGridPosition = gridGridPosition;
        this.gridGridWidth = gridGridWidth;
        this.gridParticlesAcross = gridParticlesAcross;
        this.gridParticlesDown = gridParticlesDown;
        this.layerExploderExplodeLayer = layerExploderExplodeLayer;
        this.layerExploderRadiusOfNewParticles = layerExploderRadiusOfNewParticles;
        this.layerExploderVelocityDispersion = layerExploderVelocityDispersion;
        this.layerMapAffectsAgeFeather = null;
        this.layerMapAffectsCharacters = null;
        this.layerMapAffectsOlderYoungerThan = null;
        this.layerMapAffectsParticlesFrom = null;
        this.layerMapAffectsSelectionMap = null;
        this.layerMapLayerMapLayer = layerMapLayerMapLayer;
        this.layerMapTimeOffset = null;
        this.layerMapTimeOffsetType = layerMapTimeOffsetType;
        this.optionsAutoOrientRotation = optionsAutoOrientRotation;
        this.optionsCannonText = optionsCannonText;
        this.optionsGridText = optionsGridText;
        this.particleExploderAffectsAgeFeather = particleExploderAffectsAgeFeather;
        this.particleExploderAffectsCharacters = particleExploderAffectsCharacters;
        this.particleExploderAffectsOlderYoungerThan = particleExploderAffectsOlderYoungerThan;
        this.particleExploderAffectsParticlesFrom = particleExploderAffectsParticlesFrom;
        this.particleExploderAffectsSelectionMap = particleExploderAffectsSelectionMap;
        this.particleExploderRadiusOfNewParticles = particleExploderRadiusOfNewParticles;
        this.particleExploderVelocityDispersion = particleExploderVelocityDispersion;
        this.persistentPropertyMapperAffectsAgeFeather = null;
        this.persistentPropertyMapperAffectsCharacters = null;
        this.persistentPropertyMapperAffectsOlderYoungerThan = null;
        this.persistentPropertyMapperAffectsParticlesFrom = null;
        this.persistentPropertyMapperAffectsSelectionMap = null;
        this.persistentPropertyMapperBlueMax = null;
        this.persistentPropertyMapperBlueMin = null;
        this.persistentPropertyMapperGreenMax = null;
        this.persistentPropertyMapperGreenMin = null;
        this.persistentPropertyMapperMapBlueTo = null;
        this.persistentPropertyMapperMapGreenTo = null;
        this.persistentPropertyMapperMapRedTo = null;
        this.persistentPropertyMapperRedMax = null;
        this.persistentPropertyMapperRedMin = null;
        this.persistentPropertyMapperUseLayerAsMap = null;
        this.randomSeed = null;
        this.repelAffectsAgeFeather = null;
        this.repelAffectsCharacters = null;
        this.repelAffectsOlderYoungerThan = null;
        this.repelAffectsParticlesFrom = null;
        this.repelAffectsSelectionMap = null;
        this.repelRepelForce = null;
        this.repelRepelForceRadius = null;
        this.repelRepellerAgeFeather = null;
        this.repelRepellerCharacters = null;
        this.repelRepellerOlderYoungerThan = null;
        this.repelRepellerParticlesFrom = null;
        this.repelRepellerSelectionMap = null;
        this.wallAffectsAgeFeather = null;
        this.wallAffectsCharacters = null;
        this.wallAffectsOlderYoungerThan = null;
        this.wallAffectsParticlesFrom = null;
        this.wallAffectsSelectionMap = null;
        this.wallWallBoundary = null;
    }

    /**
     * Creates options for `CreateParticlePlaygroundOptions` with positional values.
     */
    public CreateParticlePlaygroundOptions(String optionsCannonText, String optionsGridText, Boolean optionsAutoOrientRotation, Vector2 cannonCannonPosition, Double cannonBarrelRadius, Double cannonParticlesPerSecond, Double cannonBarrelAngle, Double cannonDirectionRandomSpread, Double cannonVelocity, Double cannonVelocityRandomSpread, Color4 cannonCannonColor, Double cannonCannonParticleRadius, Vector2 gridGridPosition, Double gridGridWidth, Double gridGridHeight, Double gridParticlesAcross, Double gridParticlesDown, Color4 gridGridColor, Double gridGridParticleRadius, Integer layerExploderExplodeLayer, Double layerExploderRadiusOfNewParticles, Double layerExploderVelocityDispersion, Double particleExploderRadiusOfNewParticles, Double particleExploderVelocityDispersion, Long particleExploderAffectsParticlesFrom, Integer particleExploderAffectsSelectionMap, String particleExploderAffectsCharacters, Double particleExploderAffectsOlderYoungerThan, Double particleExploderAffectsAgeFeather, Integer layerMapLayerMapLayer, Long layerMapTimeOffsetType, Double layerMapTimeOffset) {
        this.cannonBarrelAngle = cannonBarrelAngle;
        this.cannonBarrelRadius = cannonBarrelRadius;
        this.cannonCannonColor = cannonCannonColor;
        this.cannonCannonParticleRadius = cannonCannonParticleRadius;
        this.cannonCannonPosition = cannonCannonPosition;
        this.cannonDirectionRandomSpread = cannonDirectionRandomSpread;
        this.cannonParticlesPerSecond = cannonParticlesPerSecond;
        this.cannonVelocity = cannonVelocity;
        this.cannonVelocityRandomSpread = cannonVelocityRandomSpread;
        this.ephemeralPropertyMapperAffectsAgeFeather = null;
        this.ephemeralPropertyMapperAffectsCharacters = null;
        this.ephemeralPropertyMapperAffectsOlderYoungerThan = null;
        this.ephemeralPropertyMapperAffectsParticlesFrom = null;
        this.ephemeralPropertyMapperAffectsSelectionMap = null;
        this.ephemeralPropertyMapperBlueMax = null;
        this.ephemeralPropertyMapperBlueMin = null;
        this.ephemeralPropertyMapperBlueOperator = null;
        this.ephemeralPropertyMapperGreenMax = null;
        this.ephemeralPropertyMapperGreenMin = null;
        this.ephemeralPropertyMapperGreenOperator = null;
        this.ephemeralPropertyMapperMapBlueTo = null;
        this.ephemeralPropertyMapperMapGreenTo = null;
        this.ephemeralPropertyMapperMapRedTo = null;
        this.ephemeralPropertyMapperRedMax = null;
        this.ephemeralPropertyMapperRedMin = null;
        this.ephemeralPropertyMapperRedOperator = null;
        this.ephemeralPropertyMapperUseLayerAsMap = null;
        this.gravityAffectsAgeFeather = null;
        this.gravityAffectsCharacters = null;
        this.gravityAffectsOlderYoungerThan = null;
        this.gravityAffectsParticlesFrom = null;
        this.gravityAffectsSelectionMap = null;
        this.gravityGravityDirection = null;
        this.gravityGravityForce = null;
        this.gravityGravityForceRandomSpread = null;
        this.gridGridColor = gridGridColor;
        this.gridGridHeight = gridGridHeight;
        this.gridGridParticleRadius = gridGridParticleRadius;
        this.gridGridPosition = gridGridPosition;
        this.gridGridWidth = gridGridWidth;
        this.gridParticlesAcross = gridParticlesAcross;
        this.gridParticlesDown = gridParticlesDown;
        this.layerExploderExplodeLayer = layerExploderExplodeLayer;
        this.layerExploderRadiusOfNewParticles = layerExploderRadiusOfNewParticles;
        this.layerExploderVelocityDispersion = layerExploderVelocityDispersion;
        this.layerMapAffectsAgeFeather = null;
        this.layerMapAffectsCharacters = null;
        this.layerMapAffectsOlderYoungerThan = null;
        this.layerMapAffectsParticlesFrom = null;
        this.layerMapAffectsSelectionMap = null;
        this.layerMapLayerMapLayer = layerMapLayerMapLayer;
        this.layerMapTimeOffset = layerMapTimeOffset;
        this.layerMapTimeOffsetType = layerMapTimeOffsetType;
        this.optionsAutoOrientRotation = optionsAutoOrientRotation;
        this.optionsCannonText = optionsCannonText;
        this.optionsGridText = optionsGridText;
        this.particleExploderAffectsAgeFeather = particleExploderAffectsAgeFeather;
        this.particleExploderAffectsCharacters = particleExploderAffectsCharacters;
        this.particleExploderAffectsOlderYoungerThan = particleExploderAffectsOlderYoungerThan;
        this.particleExploderAffectsParticlesFrom = particleExploderAffectsParticlesFrom;
        this.particleExploderAffectsSelectionMap = particleExploderAffectsSelectionMap;
        this.particleExploderRadiusOfNewParticles = particleExploderRadiusOfNewParticles;
        this.particleExploderVelocityDispersion = particleExploderVelocityDispersion;
        this.persistentPropertyMapperAffectsAgeFeather = null;
        this.persistentPropertyMapperAffectsCharacters = null;
        this.persistentPropertyMapperAffectsOlderYoungerThan = null;
        this.persistentPropertyMapperAffectsParticlesFrom = null;
        this.persistentPropertyMapperAffectsSelectionMap = null;
        this.persistentPropertyMapperBlueMax = null;
        this.persistentPropertyMapperBlueMin = null;
        this.persistentPropertyMapperGreenMax = null;
        this.persistentPropertyMapperGreenMin = null;
        this.persistentPropertyMapperMapBlueTo = null;
        this.persistentPropertyMapperMapGreenTo = null;
        this.persistentPropertyMapperMapRedTo = null;
        this.persistentPropertyMapperRedMax = null;
        this.persistentPropertyMapperRedMin = null;
        this.persistentPropertyMapperUseLayerAsMap = null;
        this.randomSeed = null;
        this.repelAffectsAgeFeather = null;
        this.repelAffectsCharacters = null;
        this.repelAffectsOlderYoungerThan = null;
        this.repelAffectsParticlesFrom = null;
        this.repelAffectsSelectionMap = null;
        this.repelRepelForce = null;
        this.repelRepelForceRadius = null;
        this.repelRepellerAgeFeather = null;
        this.repelRepellerCharacters = null;
        this.repelRepellerOlderYoungerThan = null;
        this.repelRepellerParticlesFrom = null;
        this.repelRepellerSelectionMap = null;
        this.wallAffectsAgeFeather = null;
        this.wallAffectsCharacters = null;
        this.wallAffectsOlderYoungerThan = null;
        this.wallAffectsParticlesFrom = null;
        this.wallAffectsSelectionMap = null;
        this.wallWallBoundary = null;
    }

    /**
     * Creates options for `CreateParticlePlaygroundOptions` with positional values.
     */
    public CreateParticlePlaygroundOptions(String optionsCannonText, String optionsGridText, Boolean optionsAutoOrientRotation, Vector2 cannonCannonPosition, Double cannonBarrelRadius, Double cannonParticlesPerSecond, Double cannonBarrelAngle, Double cannonDirectionRandomSpread, Double cannonVelocity, Double cannonVelocityRandomSpread, Color4 cannonCannonColor, Double cannonCannonParticleRadius, Vector2 gridGridPosition, Double gridGridWidth, Double gridGridHeight, Double gridParticlesAcross, Double gridParticlesDown, Color4 gridGridColor, Double gridGridParticleRadius, Integer layerExploderExplodeLayer, Double layerExploderRadiusOfNewParticles, Double layerExploderVelocityDispersion, Double particleExploderRadiusOfNewParticles, Double particleExploderVelocityDispersion, Long particleExploderAffectsParticlesFrom, Integer particleExploderAffectsSelectionMap, String particleExploderAffectsCharacters, Double particleExploderAffectsOlderYoungerThan, Double particleExploderAffectsAgeFeather, Integer layerMapLayerMapLayer, Long layerMapTimeOffsetType, Double layerMapTimeOffset, Long layerMapAffectsParticlesFrom) {
        this.cannonBarrelAngle = cannonBarrelAngle;
        this.cannonBarrelRadius = cannonBarrelRadius;
        this.cannonCannonColor = cannonCannonColor;
        this.cannonCannonParticleRadius = cannonCannonParticleRadius;
        this.cannonCannonPosition = cannonCannonPosition;
        this.cannonDirectionRandomSpread = cannonDirectionRandomSpread;
        this.cannonParticlesPerSecond = cannonParticlesPerSecond;
        this.cannonVelocity = cannonVelocity;
        this.cannonVelocityRandomSpread = cannonVelocityRandomSpread;
        this.ephemeralPropertyMapperAffectsAgeFeather = null;
        this.ephemeralPropertyMapperAffectsCharacters = null;
        this.ephemeralPropertyMapperAffectsOlderYoungerThan = null;
        this.ephemeralPropertyMapperAffectsParticlesFrom = null;
        this.ephemeralPropertyMapperAffectsSelectionMap = null;
        this.ephemeralPropertyMapperBlueMax = null;
        this.ephemeralPropertyMapperBlueMin = null;
        this.ephemeralPropertyMapperBlueOperator = null;
        this.ephemeralPropertyMapperGreenMax = null;
        this.ephemeralPropertyMapperGreenMin = null;
        this.ephemeralPropertyMapperGreenOperator = null;
        this.ephemeralPropertyMapperMapBlueTo = null;
        this.ephemeralPropertyMapperMapGreenTo = null;
        this.ephemeralPropertyMapperMapRedTo = null;
        this.ephemeralPropertyMapperRedMax = null;
        this.ephemeralPropertyMapperRedMin = null;
        this.ephemeralPropertyMapperRedOperator = null;
        this.ephemeralPropertyMapperUseLayerAsMap = null;
        this.gravityAffectsAgeFeather = null;
        this.gravityAffectsCharacters = null;
        this.gravityAffectsOlderYoungerThan = null;
        this.gravityAffectsParticlesFrom = null;
        this.gravityAffectsSelectionMap = null;
        this.gravityGravityDirection = null;
        this.gravityGravityForce = null;
        this.gravityGravityForceRandomSpread = null;
        this.gridGridColor = gridGridColor;
        this.gridGridHeight = gridGridHeight;
        this.gridGridParticleRadius = gridGridParticleRadius;
        this.gridGridPosition = gridGridPosition;
        this.gridGridWidth = gridGridWidth;
        this.gridParticlesAcross = gridParticlesAcross;
        this.gridParticlesDown = gridParticlesDown;
        this.layerExploderExplodeLayer = layerExploderExplodeLayer;
        this.layerExploderRadiusOfNewParticles = layerExploderRadiusOfNewParticles;
        this.layerExploderVelocityDispersion = layerExploderVelocityDispersion;
        this.layerMapAffectsAgeFeather = null;
        this.layerMapAffectsCharacters = null;
        this.layerMapAffectsOlderYoungerThan = null;
        this.layerMapAffectsParticlesFrom = layerMapAffectsParticlesFrom;
        this.layerMapAffectsSelectionMap = null;
        this.layerMapLayerMapLayer = layerMapLayerMapLayer;
        this.layerMapTimeOffset = layerMapTimeOffset;
        this.layerMapTimeOffsetType = layerMapTimeOffsetType;
        this.optionsAutoOrientRotation = optionsAutoOrientRotation;
        this.optionsCannonText = optionsCannonText;
        this.optionsGridText = optionsGridText;
        this.particleExploderAffectsAgeFeather = particleExploderAffectsAgeFeather;
        this.particleExploderAffectsCharacters = particleExploderAffectsCharacters;
        this.particleExploderAffectsOlderYoungerThan = particleExploderAffectsOlderYoungerThan;
        this.particleExploderAffectsParticlesFrom = particleExploderAffectsParticlesFrom;
        this.particleExploderAffectsSelectionMap = particleExploderAffectsSelectionMap;
        this.particleExploderRadiusOfNewParticles = particleExploderRadiusOfNewParticles;
        this.particleExploderVelocityDispersion = particleExploderVelocityDispersion;
        this.persistentPropertyMapperAffectsAgeFeather = null;
        this.persistentPropertyMapperAffectsCharacters = null;
        this.persistentPropertyMapperAffectsOlderYoungerThan = null;
        this.persistentPropertyMapperAffectsParticlesFrom = null;
        this.persistentPropertyMapperAffectsSelectionMap = null;
        this.persistentPropertyMapperBlueMax = null;
        this.persistentPropertyMapperBlueMin = null;
        this.persistentPropertyMapperGreenMax = null;
        this.persistentPropertyMapperGreenMin = null;
        this.persistentPropertyMapperMapBlueTo = null;
        this.persistentPropertyMapperMapGreenTo = null;
        this.persistentPropertyMapperMapRedTo = null;
        this.persistentPropertyMapperRedMax = null;
        this.persistentPropertyMapperRedMin = null;
        this.persistentPropertyMapperUseLayerAsMap = null;
        this.randomSeed = null;
        this.repelAffectsAgeFeather = null;
        this.repelAffectsCharacters = null;
        this.repelAffectsOlderYoungerThan = null;
        this.repelAffectsParticlesFrom = null;
        this.repelAffectsSelectionMap = null;
        this.repelRepelForce = null;
        this.repelRepelForceRadius = null;
        this.repelRepellerAgeFeather = null;
        this.repelRepellerCharacters = null;
        this.repelRepellerOlderYoungerThan = null;
        this.repelRepellerParticlesFrom = null;
        this.repelRepellerSelectionMap = null;
        this.wallAffectsAgeFeather = null;
        this.wallAffectsCharacters = null;
        this.wallAffectsOlderYoungerThan = null;
        this.wallAffectsParticlesFrom = null;
        this.wallAffectsSelectionMap = null;
        this.wallWallBoundary = null;
    }

    /**
     * Creates options for `CreateParticlePlaygroundOptions` with positional values.
     */
    public CreateParticlePlaygroundOptions(String optionsCannonText, String optionsGridText, Boolean optionsAutoOrientRotation, Vector2 cannonCannonPosition, Double cannonBarrelRadius, Double cannonParticlesPerSecond, Double cannonBarrelAngle, Double cannonDirectionRandomSpread, Double cannonVelocity, Double cannonVelocityRandomSpread, Color4 cannonCannonColor, Double cannonCannonParticleRadius, Vector2 gridGridPosition, Double gridGridWidth, Double gridGridHeight, Double gridParticlesAcross, Double gridParticlesDown, Color4 gridGridColor, Double gridGridParticleRadius, Integer layerExploderExplodeLayer, Double layerExploderRadiusOfNewParticles, Double layerExploderVelocityDispersion, Double particleExploderRadiusOfNewParticles, Double particleExploderVelocityDispersion, Long particleExploderAffectsParticlesFrom, Integer particleExploderAffectsSelectionMap, String particleExploderAffectsCharacters, Double particleExploderAffectsOlderYoungerThan, Double particleExploderAffectsAgeFeather, Integer layerMapLayerMapLayer, Long layerMapTimeOffsetType, Double layerMapTimeOffset, Long layerMapAffectsParticlesFrom, Integer layerMapAffectsSelectionMap) {
        this.cannonBarrelAngle = cannonBarrelAngle;
        this.cannonBarrelRadius = cannonBarrelRadius;
        this.cannonCannonColor = cannonCannonColor;
        this.cannonCannonParticleRadius = cannonCannonParticleRadius;
        this.cannonCannonPosition = cannonCannonPosition;
        this.cannonDirectionRandomSpread = cannonDirectionRandomSpread;
        this.cannonParticlesPerSecond = cannonParticlesPerSecond;
        this.cannonVelocity = cannonVelocity;
        this.cannonVelocityRandomSpread = cannonVelocityRandomSpread;
        this.ephemeralPropertyMapperAffectsAgeFeather = null;
        this.ephemeralPropertyMapperAffectsCharacters = null;
        this.ephemeralPropertyMapperAffectsOlderYoungerThan = null;
        this.ephemeralPropertyMapperAffectsParticlesFrom = null;
        this.ephemeralPropertyMapperAffectsSelectionMap = null;
        this.ephemeralPropertyMapperBlueMax = null;
        this.ephemeralPropertyMapperBlueMin = null;
        this.ephemeralPropertyMapperBlueOperator = null;
        this.ephemeralPropertyMapperGreenMax = null;
        this.ephemeralPropertyMapperGreenMin = null;
        this.ephemeralPropertyMapperGreenOperator = null;
        this.ephemeralPropertyMapperMapBlueTo = null;
        this.ephemeralPropertyMapperMapGreenTo = null;
        this.ephemeralPropertyMapperMapRedTo = null;
        this.ephemeralPropertyMapperRedMax = null;
        this.ephemeralPropertyMapperRedMin = null;
        this.ephemeralPropertyMapperRedOperator = null;
        this.ephemeralPropertyMapperUseLayerAsMap = null;
        this.gravityAffectsAgeFeather = null;
        this.gravityAffectsCharacters = null;
        this.gravityAffectsOlderYoungerThan = null;
        this.gravityAffectsParticlesFrom = null;
        this.gravityAffectsSelectionMap = null;
        this.gravityGravityDirection = null;
        this.gravityGravityForce = null;
        this.gravityGravityForceRandomSpread = null;
        this.gridGridColor = gridGridColor;
        this.gridGridHeight = gridGridHeight;
        this.gridGridParticleRadius = gridGridParticleRadius;
        this.gridGridPosition = gridGridPosition;
        this.gridGridWidth = gridGridWidth;
        this.gridParticlesAcross = gridParticlesAcross;
        this.gridParticlesDown = gridParticlesDown;
        this.layerExploderExplodeLayer = layerExploderExplodeLayer;
        this.layerExploderRadiusOfNewParticles = layerExploderRadiusOfNewParticles;
        this.layerExploderVelocityDispersion = layerExploderVelocityDispersion;
        this.layerMapAffectsAgeFeather = null;
        this.layerMapAffectsCharacters = null;
        this.layerMapAffectsOlderYoungerThan = null;
        this.layerMapAffectsParticlesFrom = layerMapAffectsParticlesFrom;
        this.layerMapAffectsSelectionMap = layerMapAffectsSelectionMap;
        this.layerMapLayerMapLayer = layerMapLayerMapLayer;
        this.layerMapTimeOffset = layerMapTimeOffset;
        this.layerMapTimeOffsetType = layerMapTimeOffsetType;
        this.optionsAutoOrientRotation = optionsAutoOrientRotation;
        this.optionsCannonText = optionsCannonText;
        this.optionsGridText = optionsGridText;
        this.particleExploderAffectsAgeFeather = particleExploderAffectsAgeFeather;
        this.particleExploderAffectsCharacters = particleExploderAffectsCharacters;
        this.particleExploderAffectsOlderYoungerThan = particleExploderAffectsOlderYoungerThan;
        this.particleExploderAffectsParticlesFrom = particleExploderAffectsParticlesFrom;
        this.particleExploderAffectsSelectionMap = particleExploderAffectsSelectionMap;
        this.particleExploderRadiusOfNewParticles = particleExploderRadiusOfNewParticles;
        this.particleExploderVelocityDispersion = particleExploderVelocityDispersion;
        this.persistentPropertyMapperAffectsAgeFeather = null;
        this.persistentPropertyMapperAffectsCharacters = null;
        this.persistentPropertyMapperAffectsOlderYoungerThan = null;
        this.persistentPropertyMapperAffectsParticlesFrom = null;
        this.persistentPropertyMapperAffectsSelectionMap = null;
        this.persistentPropertyMapperBlueMax = null;
        this.persistentPropertyMapperBlueMin = null;
        this.persistentPropertyMapperGreenMax = null;
        this.persistentPropertyMapperGreenMin = null;
        this.persistentPropertyMapperMapBlueTo = null;
        this.persistentPropertyMapperMapGreenTo = null;
        this.persistentPropertyMapperMapRedTo = null;
        this.persistentPropertyMapperRedMax = null;
        this.persistentPropertyMapperRedMin = null;
        this.persistentPropertyMapperUseLayerAsMap = null;
        this.randomSeed = null;
        this.repelAffectsAgeFeather = null;
        this.repelAffectsCharacters = null;
        this.repelAffectsOlderYoungerThan = null;
        this.repelAffectsParticlesFrom = null;
        this.repelAffectsSelectionMap = null;
        this.repelRepelForce = null;
        this.repelRepelForceRadius = null;
        this.repelRepellerAgeFeather = null;
        this.repelRepellerCharacters = null;
        this.repelRepellerOlderYoungerThan = null;
        this.repelRepellerParticlesFrom = null;
        this.repelRepellerSelectionMap = null;
        this.wallAffectsAgeFeather = null;
        this.wallAffectsCharacters = null;
        this.wallAffectsOlderYoungerThan = null;
        this.wallAffectsParticlesFrom = null;
        this.wallAffectsSelectionMap = null;
        this.wallWallBoundary = null;
    }

    /**
     * Creates options for `CreateParticlePlaygroundOptions` with positional values.
     */
    public CreateParticlePlaygroundOptions(String optionsCannonText, String optionsGridText, Boolean optionsAutoOrientRotation, Vector2 cannonCannonPosition, Double cannonBarrelRadius, Double cannonParticlesPerSecond, Double cannonBarrelAngle, Double cannonDirectionRandomSpread, Double cannonVelocity, Double cannonVelocityRandomSpread, Color4 cannonCannonColor, Double cannonCannonParticleRadius, Vector2 gridGridPosition, Double gridGridWidth, Double gridGridHeight, Double gridParticlesAcross, Double gridParticlesDown, Color4 gridGridColor, Double gridGridParticleRadius, Integer layerExploderExplodeLayer, Double layerExploderRadiusOfNewParticles, Double layerExploderVelocityDispersion, Double particleExploderRadiusOfNewParticles, Double particleExploderVelocityDispersion, Long particleExploderAffectsParticlesFrom, Integer particleExploderAffectsSelectionMap, String particleExploderAffectsCharacters, Double particleExploderAffectsOlderYoungerThan, Double particleExploderAffectsAgeFeather, Integer layerMapLayerMapLayer, Long layerMapTimeOffsetType, Double layerMapTimeOffset, Long layerMapAffectsParticlesFrom, Integer layerMapAffectsSelectionMap, String layerMapAffectsCharacters) {
        this.cannonBarrelAngle = cannonBarrelAngle;
        this.cannonBarrelRadius = cannonBarrelRadius;
        this.cannonCannonColor = cannonCannonColor;
        this.cannonCannonParticleRadius = cannonCannonParticleRadius;
        this.cannonCannonPosition = cannonCannonPosition;
        this.cannonDirectionRandomSpread = cannonDirectionRandomSpread;
        this.cannonParticlesPerSecond = cannonParticlesPerSecond;
        this.cannonVelocity = cannonVelocity;
        this.cannonVelocityRandomSpread = cannonVelocityRandomSpread;
        this.ephemeralPropertyMapperAffectsAgeFeather = null;
        this.ephemeralPropertyMapperAffectsCharacters = null;
        this.ephemeralPropertyMapperAffectsOlderYoungerThan = null;
        this.ephemeralPropertyMapperAffectsParticlesFrom = null;
        this.ephemeralPropertyMapperAffectsSelectionMap = null;
        this.ephemeralPropertyMapperBlueMax = null;
        this.ephemeralPropertyMapperBlueMin = null;
        this.ephemeralPropertyMapperBlueOperator = null;
        this.ephemeralPropertyMapperGreenMax = null;
        this.ephemeralPropertyMapperGreenMin = null;
        this.ephemeralPropertyMapperGreenOperator = null;
        this.ephemeralPropertyMapperMapBlueTo = null;
        this.ephemeralPropertyMapperMapGreenTo = null;
        this.ephemeralPropertyMapperMapRedTo = null;
        this.ephemeralPropertyMapperRedMax = null;
        this.ephemeralPropertyMapperRedMin = null;
        this.ephemeralPropertyMapperRedOperator = null;
        this.ephemeralPropertyMapperUseLayerAsMap = null;
        this.gravityAffectsAgeFeather = null;
        this.gravityAffectsCharacters = null;
        this.gravityAffectsOlderYoungerThan = null;
        this.gravityAffectsParticlesFrom = null;
        this.gravityAffectsSelectionMap = null;
        this.gravityGravityDirection = null;
        this.gravityGravityForce = null;
        this.gravityGravityForceRandomSpread = null;
        this.gridGridColor = gridGridColor;
        this.gridGridHeight = gridGridHeight;
        this.gridGridParticleRadius = gridGridParticleRadius;
        this.gridGridPosition = gridGridPosition;
        this.gridGridWidth = gridGridWidth;
        this.gridParticlesAcross = gridParticlesAcross;
        this.gridParticlesDown = gridParticlesDown;
        this.layerExploderExplodeLayer = layerExploderExplodeLayer;
        this.layerExploderRadiusOfNewParticles = layerExploderRadiusOfNewParticles;
        this.layerExploderVelocityDispersion = layerExploderVelocityDispersion;
        this.layerMapAffectsAgeFeather = null;
        this.layerMapAffectsCharacters = layerMapAffectsCharacters;
        this.layerMapAffectsOlderYoungerThan = null;
        this.layerMapAffectsParticlesFrom = layerMapAffectsParticlesFrom;
        this.layerMapAffectsSelectionMap = layerMapAffectsSelectionMap;
        this.layerMapLayerMapLayer = layerMapLayerMapLayer;
        this.layerMapTimeOffset = layerMapTimeOffset;
        this.layerMapTimeOffsetType = layerMapTimeOffsetType;
        this.optionsAutoOrientRotation = optionsAutoOrientRotation;
        this.optionsCannonText = optionsCannonText;
        this.optionsGridText = optionsGridText;
        this.particleExploderAffectsAgeFeather = particleExploderAffectsAgeFeather;
        this.particleExploderAffectsCharacters = particleExploderAffectsCharacters;
        this.particleExploderAffectsOlderYoungerThan = particleExploderAffectsOlderYoungerThan;
        this.particleExploderAffectsParticlesFrom = particleExploderAffectsParticlesFrom;
        this.particleExploderAffectsSelectionMap = particleExploderAffectsSelectionMap;
        this.particleExploderRadiusOfNewParticles = particleExploderRadiusOfNewParticles;
        this.particleExploderVelocityDispersion = particleExploderVelocityDispersion;
        this.persistentPropertyMapperAffectsAgeFeather = null;
        this.persistentPropertyMapperAffectsCharacters = null;
        this.persistentPropertyMapperAffectsOlderYoungerThan = null;
        this.persistentPropertyMapperAffectsParticlesFrom = null;
        this.persistentPropertyMapperAffectsSelectionMap = null;
        this.persistentPropertyMapperBlueMax = null;
        this.persistentPropertyMapperBlueMin = null;
        this.persistentPropertyMapperGreenMax = null;
        this.persistentPropertyMapperGreenMin = null;
        this.persistentPropertyMapperMapBlueTo = null;
        this.persistentPropertyMapperMapGreenTo = null;
        this.persistentPropertyMapperMapRedTo = null;
        this.persistentPropertyMapperRedMax = null;
        this.persistentPropertyMapperRedMin = null;
        this.persistentPropertyMapperUseLayerAsMap = null;
        this.randomSeed = null;
        this.repelAffectsAgeFeather = null;
        this.repelAffectsCharacters = null;
        this.repelAffectsOlderYoungerThan = null;
        this.repelAffectsParticlesFrom = null;
        this.repelAffectsSelectionMap = null;
        this.repelRepelForce = null;
        this.repelRepelForceRadius = null;
        this.repelRepellerAgeFeather = null;
        this.repelRepellerCharacters = null;
        this.repelRepellerOlderYoungerThan = null;
        this.repelRepellerParticlesFrom = null;
        this.repelRepellerSelectionMap = null;
        this.wallAffectsAgeFeather = null;
        this.wallAffectsCharacters = null;
        this.wallAffectsOlderYoungerThan = null;
        this.wallAffectsParticlesFrom = null;
        this.wallAffectsSelectionMap = null;
        this.wallWallBoundary = null;
    }

    /**
     * Creates options for `CreateParticlePlaygroundOptions` with positional values.
     */
    public CreateParticlePlaygroundOptions(String optionsCannonText, String optionsGridText, Boolean optionsAutoOrientRotation, Vector2 cannonCannonPosition, Double cannonBarrelRadius, Double cannonParticlesPerSecond, Double cannonBarrelAngle, Double cannonDirectionRandomSpread, Double cannonVelocity, Double cannonVelocityRandomSpread, Color4 cannonCannonColor, Double cannonCannonParticleRadius, Vector2 gridGridPosition, Double gridGridWidth, Double gridGridHeight, Double gridParticlesAcross, Double gridParticlesDown, Color4 gridGridColor, Double gridGridParticleRadius, Integer layerExploderExplodeLayer, Double layerExploderRadiusOfNewParticles, Double layerExploderVelocityDispersion, Double particleExploderRadiusOfNewParticles, Double particleExploderVelocityDispersion, Long particleExploderAffectsParticlesFrom, Integer particleExploderAffectsSelectionMap, String particleExploderAffectsCharacters, Double particleExploderAffectsOlderYoungerThan, Double particleExploderAffectsAgeFeather, Integer layerMapLayerMapLayer, Long layerMapTimeOffsetType, Double layerMapTimeOffset, Long layerMapAffectsParticlesFrom, Integer layerMapAffectsSelectionMap, String layerMapAffectsCharacters, Double layerMapAffectsOlderYoungerThan) {
        this.cannonBarrelAngle = cannonBarrelAngle;
        this.cannonBarrelRadius = cannonBarrelRadius;
        this.cannonCannonColor = cannonCannonColor;
        this.cannonCannonParticleRadius = cannonCannonParticleRadius;
        this.cannonCannonPosition = cannonCannonPosition;
        this.cannonDirectionRandomSpread = cannonDirectionRandomSpread;
        this.cannonParticlesPerSecond = cannonParticlesPerSecond;
        this.cannonVelocity = cannonVelocity;
        this.cannonVelocityRandomSpread = cannonVelocityRandomSpread;
        this.ephemeralPropertyMapperAffectsAgeFeather = null;
        this.ephemeralPropertyMapperAffectsCharacters = null;
        this.ephemeralPropertyMapperAffectsOlderYoungerThan = null;
        this.ephemeralPropertyMapperAffectsParticlesFrom = null;
        this.ephemeralPropertyMapperAffectsSelectionMap = null;
        this.ephemeralPropertyMapperBlueMax = null;
        this.ephemeralPropertyMapperBlueMin = null;
        this.ephemeralPropertyMapperBlueOperator = null;
        this.ephemeralPropertyMapperGreenMax = null;
        this.ephemeralPropertyMapperGreenMin = null;
        this.ephemeralPropertyMapperGreenOperator = null;
        this.ephemeralPropertyMapperMapBlueTo = null;
        this.ephemeralPropertyMapperMapGreenTo = null;
        this.ephemeralPropertyMapperMapRedTo = null;
        this.ephemeralPropertyMapperRedMax = null;
        this.ephemeralPropertyMapperRedMin = null;
        this.ephemeralPropertyMapperRedOperator = null;
        this.ephemeralPropertyMapperUseLayerAsMap = null;
        this.gravityAffectsAgeFeather = null;
        this.gravityAffectsCharacters = null;
        this.gravityAffectsOlderYoungerThan = null;
        this.gravityAffectsParticlesFrom = null;
        this.gravityAffectsSelectionMap = null;
        this.gravityGravityDirection = null;
        this.gravityGravityForce = null;
        this.gravityGravityForceRandomSpread = null;
        this.gridGridColor = gridGridColor;
        this.gridGridHeight = gridGridHeight;
        this.gridGridParticleRadius = gridGridParticleRadius;
        this.gridGridPosition = gridGridPosition;
        this.gridGridWidth = gridGridWidth;
        this.gridParticlesAcross = gridParticlesAcross;
        this.gridParticlesDown = gridParticlesDown;
        this.layerExploderExplodeLayer = layerExploderExplodeLayer;
        this.layerExploderRadiusOfNewParticles = layerExploderRadiusOfNewParticles;
        this.layerExploderVelocityDispersion = layerExploderVelocityDispersion;
        this.layerMapAffectsAgeFeather = null;
        this.layerMapAffectsCharacters = layerMapAffectsCharacters;
        this.layerMapAffectsOlderYoungerThan = layerMapAffectsOlderYoungerThan;
        this.layerMapAffectsParticlesFrom = layerMapAffectsParticlesFrom;
        this.layerMapAffectsSelectionMap = layerMapAffectsSelectionMap;
        this.layerMapLayerMapLayer = layerMapLayerMapLayer;
        this.layerMapTimeOffset = layerMapTimeOffset;
        this.layerMapTimeOffsetType = layerMapTimeOffsetType;
        this.optionsAutoOrientRotation = optionsAutoOrientRotation;
        this.optionsCannonText = optionsCannonText;
        this.optionsGridText = optionsGridText;
        this.particleExploderAffectsAgeFeather = particleExploderAffectsAgeFeather;
        this.particleExploderAffectsCharacters = particleExploderAffectsCharacters;
        this.particleExploderAffectsOlderYoungerThan = particleExploderAffectsOlderYoungerThan;
        this.particleExploderAffectsParticlesFrom = particleExploderAffectsParticlesFrom;
        this.particleExploderAffectsSelectionMap = particleExploderAffectsSelectionMap;
        this.particleExploderRadiusOfNewParticles = particleExploderRadiusOfNewParticles;
        this.particleExploderVelocityDispersion = particleExploderVelocityDispersion;
        this.persistentPropertyMapperAffectsAgeFeather = null;
        this.persistentPropertyMapperAffectsCharacters = null;
        this.persistentPropertyMapperAffectsOlderYoungerThan = null;
        this.persistentPropertyMapperAffectsParticlesFrom = null;
        this.persistentPropertyMapperAffectsSelectionMap = null;
        this.persistentPropertyMapperBlueMax = null;
        this.persistentPropertyMapperBlueMin = null;
        this.persistentPropertyMapperGreenMax = null;
        this.persistentPropertyMapperGreenMin = null;
        this.persistentPropertyMapperMapBlueTo = null;
        this.persistentPropertyMapperMapGreenTo = null;
        this.persistentPropertyMapperMapRedTo = null;
        this.persistentPropertyMapperRedMax = null;
        this.persistentPropertyMapperRedMin = null;
        this.persistentPropertyMapperUseLayerAsMap = null;
        this.randomSeed = null;
        this.repelAffectsAgeFeather = null;
        this.repelAffectsCharacters = null;
        this.repelAffectsOlderYoungerThan = null;
        this.repelAffectsParticlesFrom = null;
        this.repelAffectsSelectionMap = null;
        this.repelRepelForce = null;
        this.repelRepelForceRadius = null;
        this.repelRepellerAgeFeather = null;
        this.repelRepellerCharacters = null;
        this.repelRepellerOlderYoungerThan = null;
        this.repelRepellerParticlesFrom = null;
        this.repelRepellerSelectionMap = null;
        this.wallAffectsAgeFeather = null;
        this.wallAffectsCharacters = null;
        this.wallAffectsOlderYoungerThan = null;
        this.wallAffectsParticlesFrom = null;
        this.wallAffectsSelectionMap = null;
        this.wallWallBoundary = null;
    }

    /**
     * Creates options for `CreateParticlePlaygroundOptions` with positional values.
     */
    public CreateParticlePlaygroundOptions(String optionsCannonText, String optionsGridText, Boolean optionsAutoOrientRotation, Vector2 cannonCannonPosition, Double cannonBarrelRadius, Double cannonParticlesPerSecond, Double cannonBarrelAngle, Double cannonDirectionRandomSpread, Double cannonVelocity, Double cannonVelocityRandomSpread, Color4 cannonCannonColor, Double cannonCannonParticleRadius, Vector2 gridGridPosition, Double gridGridWidth, Double gridGridHeight, Double gridParticlesAcross, Double gridParticlesDown, Color4 gridGridColor, Double gridGridParticleRadius, Integer layerExploderExplodeLayer, Double layerExploderRadiusOfNewParticles, Double layerExploderVelocityDispersion, Double particleExploderRadiusOfNewParticles, Double particleExploderVelocityDispersion, Long particleExploderAffectsParticlesFrom, Integer particleExploderAffectsSelectionMap, String particleExploderAffectsCharacters, Double particleExploderAffectsOlderYoungerThan, Double particleExploderAffectsAgeFeather, Integer layerMapLayerMapLayer, Long layerMapTimeOffsetType, Double layerMapTimeOffset, Long layerMapAffectsParticlesFrom, Integer layerMapAffectsSelectionMap, String layerMapAffectsCharacters, Double layerMapAffectsOlderYoungerThan, Double layerMapAffectsAgeFeather) {
        this.cannonBarrelAngle = cannonBarrelAngle;
        this.cannonBarrelRadius = cannonBarrelRadius;
        this.cannonCannonColor = cannonCannonColor;
        this.cannonCannonParticleRadius = cannonCannonParticleRadius;
        this.cannonCannonPosition = cannonCannonPosition;
        this.cannonDirectionRandomSpread = cannonDirectionRandomSpread;
        this.cannonParticlesPerSecond = cannonParticlesPerSecond;
        this.cannonVelocity = cannonVelocity;
        this.cannonVelocityRandomSpread = cannonVelocityRandomSpread;
        this.ephemeralPropertyMapperAffectsAgeFeather = null;
        this.ephemeralPropertyMapperAffectsCharacters = null;
        this.ephemeralPropertyMapperAffectsOlderYoungerThan = null;
        this.ephemeralPropertyMapperAffectsParticlesFrom = null;
        this.ephemeralPropertyMapperAffectsSelectionMap = null;
        this.ephemeralPropertyMapperBlueMax = null;
        this.ephemeralPropertyMapperBlueMin = null;
        this.ephemeralPropertyMapperBlueOperator = null;
        this.ephemeralPropertyMapperGreenMax = null;
        this.ephemeralPropertyMapperGreenMin = null;
        this.ephemeralPropertyMapperGreenOperator = null;
        this.ephemeralPropertyMapperMapBlueTo = null;
        this.ephemeralPropertyMapperMapGreenTo = null;
        this.ephemeralPropertyMapperMapRedTo = null;
        this.ephemeralPropertyMapperRedMax = null;
        this.ephemeralPropertyMapperRedMin = null;
        this.ephemeralPropertyMapperRedOperator = null;
        this.ephemeralPropertyMapperUseLayerAsMap = null;
        this.gravityAffectsAgeFeather = null;
        this.gravityAffectsCharacters = null;
        this.gravityAffectsOlderYoungerThan = null;
        this.gravityAffectsParticlesFrom = null;
        this.gravityAffectsSelectionMap = null;
        this.gravityGravityDirection = null;
        this.gravityGravityForce = null;
        this.gravityGravityForceRandomSpread = null;
        this.gridGridColor = gridGridColor;
        this.gridGridHeight = gridGridHeight;
        this.gridGridParticleRadius = gridGridParticleRadius;
        this.gridGridPosition = gridGridPosition;
        this.gridGridWidth = gridGridWidth;
        this.gridParticlesAcross = gridParticlesAcross;
        this.gridParticlesDown = gridParticlesDown;
        this.layerExploderExplodeLayer = layerExploderExplodeLayer;
        this.layerExploderRadiusOfNewParticles = layerExploderRadiusOfNewParticles;
        this.layerExploderVelocityDispersion = layerExploderVelocityDispersion;
        this.layerMapAffectsAgeFeather = layerMapAffectsAgeFeather;
        this.layerMapAffectsCharacters = layerMapAffectsCharacters;
        this.layerMapAffectsOlderYoungerThan = layerMapAffectsOlderYoungerThan;
        this.layerMapAffectsParticlesFrom = layerMapAffectsParticlesFrom;
        this.layerMapAffectsSelectionMap = layerMapAffectsSelectionMap;
        this.layerMapLayerMapLayer = layerMapLayerMapLayer;
        this.layerMapTimeOffset = layerMapTimeOffset;
        this.layerMapTimeOffsetType = layerMapTimeOffsetType;
        this.optionsAutoOrientRotation = optionsAutoOrientRotation;
        this.optionsCannonText = optionsCannonText;
        this.optionsGridText = optionsGridText;
        this.particleExploderAffectsAgeFeather = particleExploderAffectsAgeFeather;
        this.particleExploderAffectsCharacters = particleExploderAffectsCharacters;
        this.particleExploderAffectsOlderYoungerThan = particleExploderAffectsOlderYoungerThan;
        this.particleExploderAffectsParticlesFrom = particleExploderAffectsParticlesFrom;
        this.particleExploderAffectsSelectionMap = particleExploderAffectsSelectionMap;
        this.particleExploderRadiusOfNewParticles = particleExploderRadiusOfNewParticles;
        this.particleExploderVelocityDispersion = particleExploderVelocityDispersion;
        this.persistentPropertyMapperAffectsAgeFeather = null;
        this.persistentPropertyMapperAffectsCharacters = null;
        this.persistentPropertyMapperAffectsOlderYoungerThan = null;
        this.persistentPropertyMapperAffectsParticlesFrom = null;
        this.persistentPropertyMapperAffectsSelectionMap = null;
        this.persistentPropertyMapperBlueMax = null;
        this.persistentPropertyMapperBlueMin = null;
        this.persistentPropertyMapperGreenMax = null;
        this.persistentPropertyMapperGreenMin = null;
        this.persistentPropertyMapperMapBlueTo = null;
        this.persistentPropertyMapperMapGreenTo = null;
        this.persistentPropertyMapperMapRedTo = null;
        this.persistentPropertyMapperRedMax = null;
        this.persistentPropertyMapperRedMin = null;
        this.persistentPropertyMapperUseLayerAsMap = null;
        this.randomSeed = null;
        this.repelAffectsAgeFeather = null;
        this.repelAffectsCharacters = null;
        this.repelAffectsOlderYoungerThan = null;
        this.repelAffectsParticlesFrom = null;
        this.repelAffectsSelectionMap = null;
        this.repelRepelForce = null;
        this.repelRepelForceRadius = null;
        this.repelRepellerAgeFeather = null;
        this.repelRepellerCharacters = null;
        this.repelRepellerOlderYoungerThan = null;
        this.repelRepellerParticlesFrom = null;
        this.repelRepellerSelectionMap = null;
        this.wallAffectsAgeFeather = null;
        this.wallAffectsCharacters = null;
        this.wallAffectsOlderYoungerThan = null;
        this.wallAffectsParticlesFrom = null;
        this.wallAffectsSelectionMap = null;
        this.wallWallBoundary = null;
    }

    /**
     * Creates options for `CreateParticlePlaygroundOptions` with positional values.
     */
    public CreateParticlePlaygroundOptions(String optionsCannonText, String optionsGridText, Boolean optionsAutoOrientRotation, Vector2 cannonCannonPosition, Double cannonBarrelRadius, Double cannonParticlesPerSecond, Double cannonBarrelAngle, Double cannonDirectionRandomSpread, Double cannonVelocity, Double cannonVelocityRandomSpread, Color4 cannonCannonColor, Double cannonCannonParticleRadius, Vector2 gridGridPosition, Double gridGridWidth, Double gridGridHeight, Double gridParticlesAcross, Double gridParticlesDown, Color4 gridGridColor, Double gridGridParticleRadius, Integer layerExploderExplodeLayer, Double layerExploderRadiusOfNewParticles, Double layerExploderVelocityDispersion, Double particleExploderRadiusOfNewParticles, Double particleExploderVelocityDispersion, Long particleExploderAffectsParticlesFrom, Integer particleExploderAffectsSelectionMap, String particleExploderAffectsCharacters, Double particleExploderAffectsOlderYoungerThan, Double particleExploderAffectsAgeFeather, Integer layerMapLayerMapLayer, Long layerMapTimeOffsetType, Double layerMapTimeOffset, Long layerMapAffectsParticlesFrom, Integer layerMapAffectsSelectionMap, String layerMapAffectsCharacters, Double layerMapAffectsOlderYoungerThan, Double layerMapAffectsAgeFeather, Double gravityGravityForce) {
        this.cannonBarrelAngle = cannonBarrelAngle;
        this.cannonBarrelRadius = cannonBarrelRadius;
        this.cannonCannonColor = cannonCannonColor;
        this.cannonCannonParticleRadius = cannonCannonParticleRadius;
        this.cannonCannonPosition = cannonCannonPosition;
        this.cannonDirectionRandomSpread = cannonDirectionRandomSpread;
        this.cannonParticlesPerSecond = cannonParticlesPerSecond;
        this.cannonVelocity = cannonVelocity;
        this.cannonVelocityRandomSpread = cannonVelocityRandomSpread;
        this.ephemeralPropertyMapperAffectsAgeFeather = null;
        this.ephemeralPropertyMapperAffectsCharacters = null;
        this.ephemeralPropertyMapperAffectsOlderYoungerThan = null;
        this.ephemeralPropertyMapperAffectsParticlesFrom = null;
        this.ephemeralPropertyMapperAffectsSelectionMap = null;
        this.ephemeralPropertyMapperBlueMax = null;
        this.ephemeralPropertyMapperBlueMin = null;
        this.ephemeralPropertyMapperBlueOperator = null;
        this.ephemeralPropertyMapperGreenMax = null;
        this.ephemeralPropertyMapperGreenMin = null;
        this.ephemeralPropertyMapperGreenOperator = null;
        this.ephemeralPropertyMapperMapBlueTo = null;
        this.ephemeralPropertyMapperMapGreenTo = null;
        this.ephemeralPropertyMapperMapRedTo = null;
        this.ephemeralPropertyMapperRedMax = null;
        this.ephemeralPropertyMapperRedMin = null;
        this.ephemeralPropertyMapperRedOperator = null;
        this.ephemeralPropertyMapperUseLayerAsMap = null;
        this.gravityAffectsAgeFeather = null;
        this.gravityAffectsCharacters = null;
        this.gravityAffectsOlderYoungerThan = null;
        this.gravityAffectsParticlesFrom = null;
        this.gravityAffectsSelectionMap = null;
        this.gravityGravityDirection = null;
        this.gravityGravityForce = gravityGravityForce;
        this.gravityGravityForceRandomSpread = null;
        this.gridGridColor = gridGridColor;
        this.gridGridHeight = gridGridHeight;
        this.gridGridParticleRadius = gridGridParticleRadius;
        this.gridGridPosition = gridGridPosition;
        this.gridGridWidth = gridGridWidth;
        this.gridParticlesAcross = gridParticlesAcross;
        this.gridParticlesDown = gridParticlesDown;
        this.layerExploderExplodeLayer = layerExploderExplodeLayer;
        this.layerExploderRadiusOfNewParticles = layerExploderRadiusOfNewParticles;
        this.layerExploderVelocityDispersion = layerExploderVelocityDispersion;
        this.layerMapAffectsAgeFeather = layerMapAffectsAgeFeather;
        this.layerMapAffectsCharacters = layerMapAffectsCharacters;
        this.layerMapAffectsOlderYoungerThan = layerMapAffectsOlderYoungerThan;
        this.layerMapAffectsParticlesFrom = layerMapAffectsParticlesFrom;
        this.layerMapAffectsSelectionMap = layerMapAffectsSelectionMap;
        this.layerMapLayerMapLayer = layerMapLayerMapLayer;
        this.layerMapTimeOffset = layerMapTimeOffset;
        this.layerMapTimeOffsetType = layerMapTimeOffsetType;
        this.optionsAutoOrientRotation = optionsAutoOrientRotation;
        this.optionsCannonText = optionsCannonText;
        this.optionsGridText = optionsGridText;
        this.particleExploderAffectsAgeFeather = particleExploderAffectsAgeFeather;
        this.particleExploderAffectsCharacters = particleExploderAffectsCharacters;
        this.particleExploderAffectsOlderYoungerThan = particleExploderAffectsOlderYoungerThan;
        this.particleExploderAffectsParticlesFrom = particleExploderAffectsParticlesFrom;
        this.particleExploderAffectsSelectionMap = particleExploderAffectsSelectionMap;
        this.particleExploderRadiusOfNewParticles = particleExploderRadiusOfNewParticles;
        this.particleExploderVelocityDispersion = particleExploderVelocityDispersion;
        this.persistentPropertyMapperAffectsAgeFeather = null;
        this.persistentPropertyMapperAffectsCharacters = null;
        this.persistentPropertyMapperAffectsOlderYoungerThan = null;
        this.persistentPropertyMapperAffectsParticlesFrom = null;
        this.persistentPropertyMapperAffectsSelectionMap = null;
        this.persistentPropertyMapperBlueMax = null;
        this.persistentPropertyMapperBlueMin = null;
        this.persistentPropertyMapperGreenMax = null;
        this.persistentPropertyMapperGreenMin = null;
        this.persistentPropertyMapperMapBlueTo = null;
        this.persistentPropertyMapperMapGreenTo = null;
        this.persistentPropertyMapperMapRedTo = null;
        this.persistentPropertyMapperRedMax = null;
        this.persistentPropertyMapperRedMin = null;
        this.persistentPropertyMapperUseLayerAsMap = null;
        this.randomSeed = null;
        this.repelAffectsAgeFeather = null;
        this.repelAffectsCharacters = null;
        this.repelAffectsOlderYoungerThan = null;
        this.repelAffectsParticlesFrom = null;
        this.repelAffectsSelectionMap = null;
        this.repelRepelForce = null;
        this.repelRepelForceRadius = null;
        this.repelRepellerAgeFeather = null;
        this.repelRepellerCharacters = null;
        this.repelRepellerOlderYoungerThan = null;
        this.repelRepellerParticlesFrom = null;
        this.repelRepellerSelectionMap = null;
        this.wallAffectsAgeFeather = null;
        this.wallAffectsCharacters = null;
        this.wallAffectsOlderYoungerThan = null;
        this.wallAffectsParticlesFrom = null;
        this.wallAffectsSelectionMap = null;
        this.wallWallBoundary = null;
    }

    /**
     * Creates options for `CreateParticlePlaygroundOptions` with positional values.
     */
    public CreateParticlePlaygroundOptions(String optionsCannonText, String optionsGridText, Boolean optionsAutoOrientRotation, Vector2 cannonCannonPosition, Double cannonBarrelRadius, Double cannonParticlesPerSecond, Double cannonBarrelAngle, Double cannonDirectionRandomSpread, Double cannonVelocity, Double cannonVelocityRandomSpread, Color4 cannonCannonColor, Double cannonCannonParticleRadius, Vector2 gridGridPosition, Double gridGridWidth, Double gridGridHeight, Double gridParticlesAcross, Double gridParticlesDown, Color4 gridGridColor, Double gridGridParticleRadius, Integer layerExploderExplodeLayer, Double layerExploderRadiusOfNewParticles, Double layerExploderVelocityDispersion, Double particleExploderRadiusOfNewParticles, Double particleExploderVelocityDispersion, Long particleExploderAffectsParticlesFrom, Integer particleExploderAffectsSelectionMap, String particleExploderAffectsCharacters, Double particleExploderAffectsOlderYoungerThan, Double particleExploderAffectsAgeFeather, Integer layerMapLayerMapLayer, Long layerMapTimeOffsetType, Double layerMapTimeOffset, Long layerMapAffectsParticlesFrom, Integer layerMapAffectsSelectionMap, String layerMapAffectsCharacters, Double layerMapAffectsOlderYoungerThan, Double layerMapAffectsAgeFeather, Double gravityGravityForce, Double gravityGravityForceRandomSpread) {
        this.cannonBarrelAngle = cannonBarrelAngle;
        this.cannonBarrelRadius = cannonBarrelRadius;
        this.cannonCannonColor = cannonCannonColor;
        this.cannonCannonParticleRadius = cannonCannonParticleRadius;
        this.cannonCannonPosition = cannonCannonPosition;
        this.cannonDirectionRandomSpread = cannonDirectionRandomSpread;
        this.cannonParticlesPerSecond = cannonParticlesPerSecond;
        this.cannonVelocity = cannonVelocity;
        this.cannonVelocityRandomSpread = cannonVelocityRandomSpread;
        this.ephemeralPropertyMapperAffectsAgeFeather = null;
        this.ephemeralPropertyMapperAffectsCharacters = null;
        this.ephemeralPropertyMapperAffectsOlderYoungerThan = null;
        this.ephemeralPropertyMapperAffectsParticlesFrom = null;
        this.ephemeralPropertyMapperAffectsSelectionMap = null;
        this.ephemeralPropertyMapperBlueMax = null;
        this.ephemeralPropertyMapperBlueMin = null;
        this.ephemeralPropertyMapperBlueOperator = null;
        this.ephemeralPropertyMapperGreenMax = null;
        this.ephemeralPropertyMapperGreenMin = null;
        this.ephemeralPropertyMapperGreenOperator = null;
        this.ephemeralPropertyMapperMapBlueTo = null;
        this.ephemeralPropertyMapperMapGreenTo = null;
        this.ephemeralPropertyMapperMapRedTo = null;
        this.ephemeralPropertyMapperRedMax = null;
        this.ephemeralPropertyMapperRedMin = null;
        this.ephemeralPropertyMapperRedOperator = null;
        this.ephemeralPropertyMapperUseLayerAsMap = null;
        this.gravityAffectsAgeFeather = null;
        this.gravityAffectsCharacters = null;
        this.gravityAffectsOlderYoungerThan = null;
        this.gravityAffectsParticlesFrom = null;
        this.gravityAffectsSelectionMap = null;
        this.gravityGravityDirection = null;
        this.gravityGravityForce = gravityGravityForce;
        this.gravityGravityForceRandomSpread = gravityGravityForceRandomSpread;
        this.gridGridColor = gridGridColor;
        this.gridGridHeight = gridGridHeight;
        this.gridGridParticleRadius = gridGridParticleRadius;
        this.gridGridPosition = gridGridPosition;
        this.gridGridWidth = gridGridWidth;
        this.gridParticlesAcross = gridParticlesAcross;
        this.gridParticlesDown = gridParticlesDown;
        this.layerExploderExplodeLayer = layerExploderExplodeLayer;
        this.layerExploderRadiusOfNewParticles = layerExploderRadiusOfNewParticles;
        this.layerExploderVelocityDispersion = layerExploderVelocityDispersion;
        this.layerMapAffectsAgeFeather = layerMapAffectsAgeFeather;
        this.layerMapAffectsCharacters = layerMapAffectsCharacters;
        this.layerMapAffectsOlderYoungerThan = layerMapAffectsOlderYoungerThan;
        this.layerMapAffectsParticlesFrom = layerMapAffectsParticlesFrom;
        this.layerMapAffectsSelectionMap = layerMapAffectsSelectionMap;
        this.layerMapLayerMapLayer = layerMapLayerMapLayer;
        this.layerMapTimeOffset = layerMapTimeOffset;
        this.layerMapTimeOffsetType = layerMapTimeOffsetType;
        this.optionsAutoOrientRotation = optionsAutoOrientRotation;
        this.optionsCannonText = optionsCannonText;
        this.optionsGridText = optionsGridText;
        this.particleExploderAffectsAgeFeather = particleExploderAffectsAgeFeather;
        this.particleExploderAffectsCharacters = particleExploderAffectsCharacters;
        this.particleExploderAffectsOlderYoungerThan = particleExploderAffectsOlderYoungerThan;
        this.particleExploderAffectsParticlesFrom = particleExploderAffectsParticlesFrom;
        this.particleExploderAffectsSelectionMap = particleExploderAffectsSelectionMap;
        this.particleExploderRadiusOfNewParticles = particleExploderRadiusOfNewParticles;
        this.particleExploderVelocityDispersion = particleExploderVelocityDispersion;
        this.persistentPropertyMapperAffectsAgeFeather = null;
        this.persistentPropertyMapperAffectsCharacters = null;
        this.persistentPropertyMapperAffectsOlderYoungerThan = null;
        this.persistentPropertyMapperAffectsParticlesFrom = null;
        this.persistentPropertyMapperAffectsSelectionMap = null;
        this.persistentPropertyMapperBlueMax = null;
        this.persistentPropertyMapperBlueMin = null;
        this.persistentPropertyMapperGreenMax = null;
        this.persistentPropertyMapperGreenMin = null;
        this.persistentPropertyMapperMapBlueTo = null;
        this.persistentPropertyMapperMapGreenTo = null;
        this.persistentPropertyMapperMapRedTo = null;
        this.persistentPropertyMapperRedMax = null;
        this.persistentPropertyMapperRedMin = null;
        this.persistentPropertyMapperUseLayerAsMap = null;
        this.randomSeed = null;
        this.repelAffectsAgeFeather = null;
        this.repelAffectsCharacters = null;
        this.repelAffectsOlderYoungerThan = null;
        this.repelAffectsParticlesFrom = null;
        this.repelAffectsSelectionMap = null;
        this.repelRepelForce = null;
        this.repelRepelForceRadius = null;
        this.repelRepellerAgeFeather = null;
        this.repelRepellerCharacters = null;
        this.repelRepellerOlderYoungerThan = null;
        this.repelRepellerParticlesFrom = null;
        this.repelRepellerSelectionMap = null;
        this.wallAffectsAgeFeather = null;
        this.wallAffectsCharacters = null;
        this.wallAffectsOlderYoungerThan = null;
        this.wallAffectsParticlesFrom = null;
        this.wallAffectsSelectionMap = null;
        this.wallWallBoundary = null;
    }

    /**
     * Creates options for `CreateParticlePlaygroundOptions` with positional values.
     */
    public CreateParticlePlaygroundOptions(String optionsCannonText, String optionsGridText, Boolean optionsAutoOrientRotation, Vector2 cannonCannonPosition, Double cannonBarrelRadius, Double cannonParticlesPerSecond, Double cannonBarrelAngle, Double cannonDirectionRandomSpread, Double cannonVelocity, Double cannonVelocityRandomSpread, Color4 cannonCannonColor, Double cannonCannonParticleRadius, Vector2 gridGridPosition, Double gridGridWidth, Double gridGridHeight, Double gridParticlesAcross, Double gridParticlesDown, Color4 gridGridColor, Double gridGridParticleRadius, Integer layerExploderExplodeLayer, Double layerExploderRadiusOfNewParticles, Double layerExploderVelocityDispersion, Double particleExploderRadiusOfNewParticles, Double particleExploderVelocityDispersion, Long particleExploderAffectsParticlesFrom, Integer particleExploderAffectsSelectionMap, String particleExploderAffectsCharacters, Double particleExploderAffectsOlderYoungerThan, Double particleExploderAffectsAgeFeather, Integer layerMapLayerMapLayer, Long layerMapTimeOffsetType, Double layerMapTimeOffset, Long layerMapAffectsParticlesFrom, Integer layerMapAffectsSelectionMap, String layerMapAffectsCharacters, Double layerMapAffectsOlderYoungerThan, Double layerMapAffectsAgeFeather, Double gravityGravityForce, Double gravityGravityForceRandomSpread, Double gravityGravityDirection) {
        this.cannonBarrelAngle = cannonBarrelAngle;
        this.cannonBarrelRadius = cannonBarrelRadius;
        this.cannonCannonColor = cannonCannonColor;
        this.cannonCannonParticleRadius = cannonCannonParticleRadius;
        this.cannonCannonPosition = cannonCannonPosition;
        this.cannonDirectionRandomSpread = cannonDirectionRandomSpread;
        this.cannonParticlesPerSecond = cannonParticlesPerSecond;
        this.cannonVelocity = cannonVelocity;
        this.cannonVelocityRandomSpread = cannonVelocityRandomSpread;
        this.ephemeralPropertyMapperAffectsAgeFeather = null;
        this.ephemeralPropertyMapperAffectsCharacters = null;
        this.ephemeralPropertyMapperAffectsOlderYoungerThan = null;
        this.ephemeralPropertyMapperAffectsParticlesFrom = null;
        this.ephemeralPropertyMapperAffectsSelectionMap = null;
        this.ephemeralPropertyMapperBlueMax = null;
        this.ephemeralPropertyMapperBlueMin = null;
        this.ephemeralPropertyMapperBlueOperator = null;
        this.ephemeralPropertyMapperGreenMax = null;
        this.ephemeralPropertyMapperGreenMin = null;
        this.ephemeralPropertyMapperGreenOperator = null;
        this.ephemeralPropertyMapperMapBlueTo = null;
        this.ephemeralPropertyMapperMapGreenTo = null;
        this.ephemeralPropertyMapperMapRedTo = null;
        this.ephemeralPropertyMapperRedMax = null;
        this.ephemeralPropertyMapperRedMin = null;
        this.ephemeralPropertyMapperRedOperator = null;
        this.ephemeralPropertyMapperUseLayerAsMap = null;
        this.gravityAffectsAgeFeather = null;
        this.gravityAffectsCharacters = null;
        this.gravityAffectsOlderYoungerThan = null;
        this.gravityAffectsParticlesFrom = null;
        this.gravityAffectsSelectionMap = null;
        this.gravityGravityDirection = gravityGravityDirection;
        this.gravityGravityForce = gravityGravityForce;
        this.gravityGravityForceRandomSpread = gravityGravityForceRandomSpread;
        this.gridGridColor = gridGridColor;
        this.gridGridHeight = gridGridHeight;
        this.gridGridParticleRadius = gridGridParticleRadius;
        this.gridGridPosition = gridGridPosition;
        this.gridGridWidth = gridGridWidth;
        this.gridParticlesAcross = gridParticlesAcross;
        this.gridParticlesDown = gridParticlesDown;
        this.layerExploderExplodeLayer = layerExploderExplodeLayer;
        this.layerExploderRadiusOfNewParticles = layerExploderRadiusOfNewParticles;
        this.layerExploderVelocityDispersion = layerExploderVelocityDispersion;
        this.layerMapAffectsAgeFeather = layerMapAffectsAgeFeather;
        this.layerMapAffectsCharacters = layerMapAffectsCharacters;
        this.layerMapAffectsOlderYoungerThan = layerMapAffectsOlderYoungerThan;
        this.layerMapAffectsParticlesFrom = layerMapAffectsParticlesFrom;
        this.layerMapAffectsSelectionMap = layerMapAffectsSelectionMap;
        this.layerMapLayerMapLayer = layerMapLayerMapLayer;
        this.layerMapTimeOffset = layerMapTimeOffset;
        this.layerMapTimeOffsetType = layerMapTimeOffsetType;
        this.optionsAutoOrientRotation = optionsAutoOrientRotation;
        this.optionsCannonText = optionsCannonText;
        this.optionsGridText = optionsGridText;
        this.particleExploderAffectsAgeFeather = particleExploderAffectsAgeFeather;
        this.particleExploderAffectsCharacters = particleExploderAffectsCharacters;
        this.particleExploderAffectsOlderYoungerThan = particleExploderAffectsOlderYoungerThan;
        this.particleExploderAffectsParticlesFrom = particleExploderAffectsParticlesFrom;
        this.particleExploderAffectsSelectionMap = particleExploderAffectsSelectionMap;
        this.particleExploderRadiusOfNewParticles = particleExploderRadiusOfNewParticles;
        this.particleExploderVelocityDispersion = particleExploderVelocityDispersion;
        this.persistentPropertyMapperAffectsAgeFeather = null;
        this.persistentPropertyMapperAffectsCharacters = null;
        this.persistentPropertyMapperAffectsOlderYoungerThan = null;
        this.persistentPropertyMapperAffectsParticlesFrom = null;
        this.persistentPropertyMapperAffectsSelectionMap = null;
        this.persistentPropertyMapperBlueMax = null;
        this.persistentPropertyMapperBlueMin = null;
        this.persistentPropertyMapperGreenMax = null;
        this.persistentPropertyMapperGreenMin = null;
        this.persistentPropertyMapperMapBlueTo = null;
        this.persistentPropertyMapperMapGreenTo = null;
        this.persistentPropertyMapperMapRedTo = null;
        this.persistentPropertyMapperRedMax = null;
        this.persistentPropertyMapperRedMin = null;
        this.persistentPropertyMapperUseLayerAsMap = null;
        this.randomSeed = null;
        this.repelAffectsAgeFeather = null;
        this.repelAffectsCharacters = null;
        this.repelAffectsOlderYoungerThan = null;
        this.repelAffectsParticlesFrom = null;
        this.repelAffectsSelectionMap = null;
        this.repelRepelForce = null;
        this.repelRepelForceRadius = null;
        this.repelRepellerAgeFeather = null;
        this.repelRepellerCharacters = null;
        this.repelRepellerOlderYoungerThan = null;
        this.repelRepellerParticlesFrom = null;
        this.repelRepellerSelectionMap = null;
        this.wallAffectsAgeFeather = null;
        this.wallAffectsCharacters = null;
        this.wallAffectsOlderYoungerThan = null;
        this.wallAffectsParticlesFrom = null;
        this.wallAffectsSelectionMap = null;
        this.wallWallBoundary = null;
    }

    /**
     * Creates options for `CreateParticlePlaygroundOptions` with positional values.
     */
    public CreateParticlePlaygroundOptions(String optionsCannonText, String optionsGridText, Boolean optionsAutoOrientRotation, Vector2 cannonCannonPosition, Double cannonBarrelRadius, Double cannonParticlesPerSecond, Double cannonBarrelAngle, Double cannonDirectionRandomSpread, Double cannonVelocity, Double cannonVelocityRandomSpread, Color4 cannonCannonColor, Double cannonCannonParticleRadius, Vector2 gridGridPosition, Double gridGridWidth, Double gridGridHeight, Double gridParticlesAcross, Double gridParticlesDown, Color4 gridGridColor, Double gridGridParticleRadius, Integer layerExploderExplodeLayer, Double layerExploderRadiusOfNewParticles, Double layerExploderVelocityDispersion, Double particleExploderRadiusOfNewParticles, Double particleExploderVelocityDispersion, Long particleExploderAffectsParticlesFrom, Integer particleExploderAffectsSelectionMap, String particleExploderAffectsCharacters, Double particleExploderAffectsOlderYoungerThan, Double particleExploderAffectsAgeFeather, Integer layerMapLayerMapLayer, Long layerMapTimeOffsetType, Double layerMapTimeOffset, Long layerMapAffectsParticlesFrom, Integer layerMapAffectsSelectionMap, String layerMapAffectsCharacters, Double layerMapAffectsOlderYoungerThan, Double layerMapAffectsAgeFeather, Double gravityGravityForce, Double gravityGravityForceRandomSpread, Double gravityGravityDirection, Long gravityAffectsParticlesFrom) {
        this.cannonBarrelAngle = cannonBarrelAngle;
        this.cannonBarrelRadius = cannonBarrelRadius;
        this.cannonCannonColor = cannonCannonColor;
        this.cannonCannonParticleRadius = cannonCannonParticleRadius;
        this.cannonCannonPosition = cannonCannonPosition;
        this.cannonDirectionRandomSpread = cannonDirectionRandomSpread;
        this.cannonParticlesPerSecond = cannonParticlesPerSecond;
        this.cannonVelocity = cannonVelocity;
        this.cannonVelocityRandomSpread = cannonVelocityRandomSpread;
        this.ephemeralPropertyMapperAffectsAgeFeather = null;
        this.ephemeralPropertyMapperAffectsCharacters = null;
        this.ephemeralPropertyMapperAffectsOlderYoungerThan = null;
        this.ephemeralPropertyMapperAffectsParticlesFrom = null;
        this.ephemeralPropertyMapperAffectsSelectionMap = null;
        this.ephemeralPropertyMapperBlueMax = null;
        this.ephemeralPropertyMapperBlueMin = null;
        this.ephemeralPropertyMapperBlueOperator = null;
        this.ephemeralPropertyMapperGreenMax = null;
        this.ephemeralPropertyMapperGreenMin = null;
        this.ephemeralPropertyMapperGreenOperator = null;
        this.ephemeralPropertyMapperMapBlueTo = null;
        this.ephemeralPropertyMapperMapGreenTo = null;
        this.ephemeralPropertyMapperMapRedTo = null;
        this.ephemeralPropertyMapperRedMax = null;
        this.ephemeralPropertyMapperRedMin = null;
        this.ephemeralPropertyMapperRedOperator = null;
        this.ephemeralPropertyMapperUseLayerAsMap = null;
        this.gravityAffectsAgeFeather = null;
        this.gravityAffectsCharacters = null;
        this.gravityAffectsOlderYoungerThan = null;
        this.gravityAffectsParticlesFrom = gravityAffectsParticlesFrom;
        this.gravityAffectsSelectionMap = null;
        this.gravityGravityDirection = gravityGravityDirection;
        this.gravityGravityForce = gravityGravityForce;
        this.gravityGravityForceRandomSpread = gravityGravityForceRandomSpread;
        this.gridGridColor = gridGridColor;
        this.gridGridHeight = gridGridHeight;
        this.gridGridParticleRadius = gridGridParticleRadius;
        this.gridGridPosition = gridGridPosition;
        this.gridGridWidth = gridGridWidth;
        this.gridParticlesAcross = gridParticlesAcross;
        this.gridParticlesDown = gridParticlesDown;
        this.layerExploderExplodeLayer = layerExploderExplodeLayer;
        this.layerExploderRadiusOfNewParticles = layerExploderRadiusOfNewParticles;
        this.layerExploderVelocityDispersion = layerExploderVelocityDispersion;
        this.layerMapAffectsAgeFeather = layerMapAffectsAgeFeather;
        this.layerMapAffectsCharacters = layerMapAffectsCharacters;
        this.layerMapAffectsOlderYoungerThan = layerMapAffectsOlderYoungerThan;
        this.layerMapAffectsParticlesFrom = layerMapAffectsParticlesFrom;
        this.layerMapAffectsSelectionMap = layerMapAffectsSelectionMap;
        this.layerMapLayerMapLayer = layerMapLayerMapLayer;
        this.layerMapTimeOffset = layerMapTimeOffset;
        this.layerMapTimeOffsetType = layerMapTimeOffsetType;
        this.optionsAutoOrientRotation = optionsAutoOrientRotation;
        this.optionsCannonText = optionsCannonText;
        this.optionsGridText = optionsGridText;
        this.particleExploderAffectsAgeFeather = particleExploderAffectsAgeFeather;
        this.particleExploderAffectsCharacters = particleExploderAffectsCharacters;
        this.particleExploderAffectsOlderYoungerThan = particleExploderAffectsOlderYoungerThan;
        this.particleExploderAffectsParticlesFrom = particleExploderAffectsParticlesFrom;
        this.particleExploderAffectsSelectionMap = particleExploderAffectsSelectionMap;
        this.particleExploderRadiusOfNewParticles = particleExploderRadiusOfNewParticles;
        this.particleExploderVelocityDispersion = particleExploderVelocityDispersion;
        this.persistentPropertyMapperAffectsAgeFeather = null;
        this.persistentPropertyMapperAffectsCharacters = null;
        this.persistentPropertyMapperAffectsOlderYoungerThan = null;
        this.persistentPropertyMapperAffectsParticlesFrom = null;
        this.persistentPropertyMapperAffectsSelectionMap = null;
        this.persistentPropertyMapperBlueMax = null;
        this.persistentPropertyMapperBlueMin = null;
        this.persistentPropertyMapperGreenMax = null;
        this.persistentPropertyMapperGreenMin = null;
        this.persistentPropertyMapperMapBlueTo = null;
        this.persistentPropertyMapperMapGreenTo = null;
        this.persistentPropertyMapperMapRedTo = null;
        this.persistentPropertyMapperRedMax = null;
        this.persistentPropertyMapperRedMin = null;
        this.persistentPropertyMapperUseLayerAsMap = null;
        this.randomSeed = null;
        this.repelAffectsAgeFeather = null;
        this.repelAffectsCharacters = null;
        this.repelAffectsOlderYoungerThan = null;
        this.repelAffectsParticlesFrom = null;
        this.repelAffectsSelectionMap = null;
        this.repelRepelForce = null;
        this.repelRepelForceRadius = null;
        this.repelRepellerAgeFeather = null;
        this.repelRepellerCharacters = null;
        this.repelRepellerOlderYoungerThan = null;
        this.repelRepellerParticlesFrom = null;
        this.repelRepellerSelectionMap = null;
        this.wallAffectsAgeFeather = null;
        this.wallAffectsCharacters = null;
        this.wallAffectsOlderYoungerThan = null;
        this.wallAffectsParticlesFrom = null;
        this.wallAffectsSelectionMap = null;
        this.wallWallBoundary = null;
    }

    /**
     * Creates options for `CreateParticlePlaygroundOptions` with positional values.
     */
    public CreateParticlePlaygroundOptions(String optionsCannonText, String optionsGridText, Boolean optionsAutoOrientRotation, Vector2 cannonCannonPosition, Double cannonBarrelRadius, Double cannonParticlesPerSecond, Double cannonBarrelAngle, Double cannonDirectionRandomSpread, Double cannonVelocity, Double cannonVelocityRandomSpread, Color4 cannonCannonColor, Double cannonCannonParticleRadius, Vector2 gridGridPosition, Double gridGridWidth, Double gridGridHeight, Double gridParticlesAcross, Double gridParticlesDown, Color4 gridGridColor, Double gridGridParticleRadius, Integer layerExploderExplodeLayer, Double layerExploderRadiusOfNewParticles, Double layerExploderVelocityDispersion, Double particleExploderRadiusOfNewParticles, Double particleExploderVelocityDispersion, Long particleExploderAffectsParticlesFrom, Integer particleExploderAffectsSelectionMap, String particleExploderAffectsCharacters, Double particleExploderAffectsOlderYoungerThan, Double particleExploderAffectsAgeFeather, Integer layerMapLayerMapLayer, Long layerMapTimeOffsetType, Double layerMapTimeOffset, Long layerMapAffectsParticlesFrom, Integer layerMapAffectsSelectionMap, String layerMapAffectsCharacters, Double layerMapAffectsOlderYoungerThan, Double layerMapAffectsAgeFeather, Double gravityGravityForce, Double gravityGravityForceRandomSpread, Double gravityGravityDirection, Long gravityAffectsParticlesFrom, Integer gravityAffectsSelectionMap) {
        this.cannonBarrelAngle = cannonBarrelAngle;
        this.cannonBarrelRadius = cannonBarrelRadius;
        this.cannonCannonColor = cannonCannonColor;
        this.cannonCannonParticleRadius = cannonCannonParticleRadius;
        this.cannonCannonPosition = cannonCannonPosition;
        this.cannonDirectionRandomSpread = cannonDirectionRandomSpread;
        this.cannonParticlesPerSecond = cannonParticlesPerSecond;
        this.cannonVelocity = cannonVelocity;
        this.cannonVelocityRandomSpread = cannonVelocityRandomSpread;
        this.ephemeralPropertyMapperAffectsAgeFeather = null;
        this.ephemeralPropertyMapperAffectsCharacters = null;
        this.ephemeralPropertyMapperAffectsOlderYoungerThan = null;
        this.ephemeralPropertyMapperAffectsParticlesFrom = null;
        this.ephemeralPropertyMapperAffectsSelectionMap = null;
        this.ephemeralPropertyMapperBlueMax = null;
        this.ephemeralPropertyMapperBlueMin = null;
        this.ephemeralPropertyMapperBlueOperator = null;
        this.ephemeralPropertyMapperGreenMax = null;
        this.ephemeralPropertyMapperGreenMin = null;
        this.ephemeralPropertyMapperGreenOperator = null;
        this.ephemeralPropertyMapperMapBlueTo = null;
        this.ephemeralPropertyMapperMapGreenTo = null;
        this.ephemeralPropertyMapperMapRedTo = null;
        this.ephemeralPropertyMapperRedMax = null;
        this.ephemeralPropertyMapperRedMin = null;
        this.ephemeralPropertyMapperRedOperator = null;
        this.ephemeralPropertyMapperUseLayerAsMap = null;
        this.gravityAffectsAgeFeather = null;
        this.gravityAffectsCharacters = null;
        this.gravityAffectsOlderYoungerThan = null;
        this.gravityAffectsParticlesFrom = gravityAffectsParticlesFrom;
        this.gravityAffectsSelectionMap = gravityAffectsSelectionMap;
        this.gravityGravityDirection = gravityGravityDirection;
        this.gravityGravityForce = gravityGravityForce;
        this.gravityGravityForceRandomSpread = gravityGravityForceRandomSpread;
        this.gridGridColor = gridGridColor;
        this.gridGridHeight = gridGridHeight;
        this.gridGridParticleRadius = gridGridParticleRadius;
        this.gridGridPosition = gridGridPosition;
        this.gridGridWidth = gridGridWidth;
        this.gridParticlesAcross = gridParticlesAcross;
        this.gridParticlesDown = gridParticlesDown;
        this.layerExploderExplodeLayer = layerExploderExplodeLayer;
        this.layerExploderRadiusOfNewParticles = layerExploderRadiusOfNewParticles;
        this.layerExploderVelocityDispersion = layerExploderVelocityDispersion;
        this.layerMapAffectsAgeFeather = layerMapAffectsAgeFeather;
        this.layerMapAffectsCharacters = layerMapAffectsCharacters;
        this.layerMapAffectsOlderYoungerThan = layerMapAffectsOlderYoungerThan;
        this.layerMapAffectsParticlesFrom = layerMapAffectsParticlesFrom;
        this.layerMapAffectsSelectionMap = layerMapAffectsSelectionMap;
        this.layerMapLayerMapLayer = layerMapLayerMapLayer;
        this.layerMapTimeOffset = layerMapTimeOffset;
        this.layerMapTimeOffsetType = layerMapTimeOffsetType;
        this.optionsAutoOrientRotation = optionsAutoOrientRotation;
        this.optionsCannonText = optionsCannonText;
        this.optionsGridText = optionsGridText;
        this.particleExploderAffectsAgeFeather = particleExploderAffectsAgeFeather;
        this.particleExploderAffectsCharacters = particleExploderAffectsCharacters;
        this.particleExploderAffectsOlderYoungerThan = particleExploderAffectsOlderYoungerThan;
        this.particleExploderAffectsParticlesFrom = particleExploderAffectsParticlesFrom;
        this.particleExploderAffectsSelectionMap = particleExploderAffectsSelectionMap;
        this.particleExploderRadiusOfNewParticles = particleExploderRadiusOfNewParticles;
        this.particleExploderVelocityDispersion = particleExploderVelocityDispersion;
        this.persistentPropertyMapperAffectsAgeFeather = null;
        this.persistentPropertyMapperAffectsCharacters = null;
        this.persistentPropertyMapperAffectsOlderYoungerThan = null;
        this.persistentPropertyMapperAffectsParticlesFrom = null;
        this.persistentPropertyMapperAffectsSelectionMap = null;
        this.persistentPropertyMapperBlueMax = null;
        this.persistentPropertyMapperBlueMin = null;
        this.persistentPropertyMapperGreenMax = null;
        this.persistentPropertyMapperGreenMin = null;
        this.persistentPropertyMapperMapBlueTo = null;
        this.persistentPropertyMapperMapGreenTo = null;
        this.persistentPropertyMapperMapRedTo = null;
        this.persistentPropertyMapperRedMax = null;
        this.persistentPropertyMapperRedMin = null;
        this.persistentPropertyMapperUseLayerAsMap = null;
        this.randomSeed = null;
        this.repelAffectsAgeFeather = null;
        this.repelAffectsCharacters = null;
        this.repelAffectsOlderYoungerThan = null;
        this.repelAffectsParticlesFrom = null;
        this.repelAffectsSelectionMap = null;
        this.repelRepelForce = null;
        this.repelRepelForceRadius = null;
        this.repelRepellerAgeFeather = null;
        this.repelRepellerCharacters = null;
        this.repelRepellerOlderYoungerThan = null;
        this.repelRepellerParticlesFrom = null;
        this.repelRepellerSelectionMap = null;
        this.wallAffectsAgeFeather = null;
        this.wallAffectsCharacters = null;
        this.wallAffectsOlderYoungerThan = null;
        this.wallAffectsParticlesFrom = null;
        this.wallAffectsSelectionMap = null;
        this.wallWallBoundary = null;
    }

    /**
     * Creates options for `CreateParticlePlaygroundOptions` with positional values.
     */
    public CreateParticlePlaygroundOptions(String optionsCannonText, String optionsGridText, Boolean optionsAutoOrientRotation, Vector2 cannonCannonPosition, Double cannonBarrelRadius, Double cannonParticlesPerSecond, Double cannonBarrelAngle, Double cannonDirectionRandomSpread, Double cannonVelocity, Double cannonVelocityRandomSpread, Color4 cannonCannonColor, Double cannonCannonParticleRadius, Vector2 gridGridPosition, Double gridGridWidth, Double gridGridHeight, Double gridParticlesAcross, Double gridParticlesDown, Color4 gridGridColor, Double gridGridParticleRadius, Integer layerExploderExplodeLayer, Double layerExploderRadiusOfNewParticles, Double layerExploderVelocityDispersion, Double particleExploderRadiusOfNewParticles, Double particleExploderVelocityDispersion, Long particleExploderAffectsParticlesFrom, Integer particleExploderAffectsSelectionMap, String particleExploderAffectsCharacters, Double particleExploderAffectsOlderYoungerThan, Double particleExploderAffectsAgeFeather, Integer layerMapLayerMapLayer, Long layerMapTimeOffsetType, Double layerMapTimeOffset, Long layerMapAffectsParticlesFrom, Integer layerMapAffectsSelectionMap, String layerMapAffectsCharacters, Double layerMapAffectsOlderYoungerThan, Double layerMapAffectsAgeFeather, Double gravityGravityForce, Double gravityGravityForceRandomSpread, Double gravityGravityDirection, Long gravityAffectsParticlesFrom, Integer gravityAffectsSelectionMap, String gravityAffectsCharacters) {
        this.cannonBarrelAngle = cannonBarrelAngle;
        this.cannonBarrelRadius = cannonBarrelRadius;
        this.cannonCannonColor = cannonCannonColor;
        this.cannonCannonParticleRadius = cannonCannonParticleRadius;
        this.cannonCannonPosition = cannonCannonPosition;
        this.cannonDirectionRandomSpread = cannonDirectionRandomSpread;
        this.cannonParticlesPerSecond = cannonParticlesPerSecond;
        this.cannonVelocity = cannonVelocity;
        this.cannonVelocityRandomSpread = cannonVelocityRandomSpread;
        this.ephemeralPropertyMapperAffectsAgeFeather = null;
        this.ephemeralPropertyMapperAffectsCharacters = null;
        this.ephemeralPropertyMapperAffectsOlderYoungerThan = null;
        this.ephemeralPropertyMapperAffectsParticlesFrom = null;
        this.ephemeralPropertyMapperAffectsSelectionMap = null;
        this.ephemeralPropertyMapperBlueMax = null;
        this.ephemeralPropertyMapperBlueMin = null;
        this.ephemeralPropertyMapperBlueOperator = null;
        this.ephemeralPropertyMapperGreenMax = null;
        this.ephemeralPropertyMapperGreenMin = null;
        this.ephemeralPropertyMapperGreenOperator = null;
        this.ephemeralPropertyMapperMapBlueTo = null;
        this.ephemeralPropertyMapperMapGreenTo = null;
        this.ephemeralPropertyMapperMapRedTo = null;
        this.ephemeralPropertyMapperRedMax = null;
        this.ephemeralPropertyMapperRedMin = null;
        this.ephemeralPropertyMapperRedOperator = null;
        this.ephemeralPropertyMapperUseLayerAsMap = null;
        this.gravityAffectsAgeFeather = null;
        this.gravityAffectsCharacters = gravityAffectsCharacters;
        this.gravityAffectsOlderYoungerThan = null;
        this.gravityAffectsParticlesFrom = gravityAffectsParticlesFrom;
        this.gravityAffectsSelectionMap = gravityAffectsSelectionMap;
        this.gravityGravityDirection = gravityGravityDirection;
        this.gravityGravityForce = gravityGravityForce;
        this.gravityGravityForceRandomSpread = gravityGravityForceRandomSpread;
        this.gridGridColor = gridGridColor;
        this.gridGridHeight = gridGridHeight;
        this.gridGridParticleRadius = gridGridParticleRadius;
        this.gridGridPosition = gridGridPosition;
        this.gridGridWidth = gridGridWidth;
        this.gridParticlesAcross = gridParticlesAcross;
        this.gridParticlesDown = gridParticlesDown;
        this.layerExploderExplodeLayer = layerExploderExplodeLayer;
        this.layerExploderRadiusOfNewParticles = layerExploderRadiusOfNewParticles;
        this.layerExploderVelocityDispersion = layerExploderVelocityDispersion;
        this.layerMapAffectsAgeFeather = layerMapAffectsAgeFeather;
        this.layerMapAffectsCharacters = layerMapAffectsCharacters;
        this.layerMapAffectsOlderYoungerThan = layerMapAffectsOlderYoungerThan;
        this.layerMapAffectsParticlesFrom = layerMapAffectsParticlesFrom;
        this.layerMapAffectsSelectionMap = layerMapAffectsSelectionMap;
        this.layerMapLayerMapLayer = layerMapLayerMapLayer;
        this.layerMapTimeOffset = layerMapTimeOffset;
        this.layerMapTimeOffsetType = layerMapTimeOffsetType;
        this.optionsAutoOrientRotation = optionsAutoOrientRotation;
        this.optionsCannonText = optionsCannonText;
        this.optionsGridText = optionsGridText;
        this.particleExploderAffectsAgeFeather = particleExploderAffectsAgeFeather;
        this.particleExploderAffectsCharacters = particleExploderAffectsCharacters;
        this.particleExploderAffectsOlderYoungerThan = particleExploderAffectsOlderYoungerThan;
        this.particleExploderAffectsParticlesFrom = particleExploderAffectsParticlesFrom;
        this.particleExploderAffectsSelectionMap = particleExploderAffectsSelectionMap;
        this.particleExploderRadiusOfNewParticles = particleExploderRadiusOfNewParticles;
        this.particleExploderVelocityDispersion = particleExploderVelocityDispersion;
        this.persistentPropertyMapperAffectsAgeFeather = null;
        this.persistentPropertyMapperAffectsCharacters = null;
        this.persistentPropertyMapperAffectsOlderYoungerThan = null;
        this.persistentPropertyMapperAffectsParticlesFrom = null;
        this.persistentPropertyMapperAffectsSelectionMap = null;
        this.persistentPropertyMapperBlueMax = null;
        this.persistentPropertyMapperBlueMin = null;
        this.persistentPropertyMapperGreenMax = null;
        this.persistentPropertyMapperGreenMin = null;
        this.persistentPropertyMapperMapBlueTo = null;
        this.persistentPropertyMapperMapGreenTo = null;
        this.persistentPropertyMapperMapRedTo = null;
        this.persistentPropertyMapperRedMax = null;
        this.persistentPropertyMapperRedMin = null;
        this.persistentPropertyMapperUseLayerAsMap = null;
        this.randomSeed = null;
        this.repelAffectsAgeFeather = null;
        this.repelAffectsCharacters = null;
        this.repelAffectsOlderYoungerThan = null;
        this.repelAffectsParticlesFrom = null;
        this.repelAffectsSelectionMap = null;
        this.repelRepelForce = null;
        this.repelRepelForceRadius = null;
        this.repelRepellerAgeFeather = null;
        this.repelRepellerCharacters = null;
        this.repelRepellerOlderYoungerThan = null;
        this.repelRepellerParticlesFrom = null;
        this.repelRepellerSelectionMap = null;
        this.wallAffectsAgeFeather = null;
        this.wallAffectsCharacters = null;
        this.wallAffectsOlderYoungerThan = null;
        this.wallAffectsParticlesFrom = null;
        this.wallAffectsSelectionMap = null;
        this.wallWallBoundary = null;
    }

    /**
     * Creates options for `CreateParticlePlaygroundOptions` with positional values.
     */
    public CreateParticlePlaygroundOptions(String optionsCannonText, String optionsGridText, Boolean optionsAutoOrientRotation, Vector2 cannonCannonPosition, Double cannonBarrelRadius, Double cannonParticlesPerSecond, Double cannonBarrelAngle, Double cannonDirectionRandomSpread, Double cannonVelocity, Double cannonVelocityRandomSpread, Color4 cannonCannonColor, Double cannonCannonParticleRadius, Vector2 gridGridPosition, Double gridGridWidth, Double gridGridHeight, Double gridParticlesAcross, Double gridParticlesDown, Color4 gridGridColor, Double gridGridParticleRadius, Integer layerExploderExplodeLayer, Double layerExploderRadiusOfNewParticles, Double layerExploderVelocityDispersion, Double particleExploderRadiusOfNewParticles, Double particleExploderVelocityDispersion, Long particleExploderAffectsParticlesFrom, Integer particleExploderAffectsSelectionMap, String particleExploderAffectsCharacters, Double particleExploderAffectsOlderYoungerThan, Double particleExploderAffectsAgeFeather, Integer layerMapLayerMapLayer, Long layerMapTimeOffsetType, Double layerMapTimeOffset, Long layerMapAffectsParticlesFrom, Integer layerMapAffectsSelectionMap, String layerMapAffectsCharacters, Double layerMapAffectsOlderYoungerThan, Double layerMapAffectsAgeFeather, Double gravityGravityForce, Double gravityGravityForceRandomSpread, Double gravityGravityDirection, Long gravityAffectsParticlesFrom, Integer gravityAffectsSelectionMap, String gravityAffectsCharacters, Double gravityAffectsOlderYoungerThan) {
        this.cannonBarrelAngle = cannonBarrelAngle;
        this.cannonBarrelRadius = cannonBarrelRadius;
        this.cannonCannonColor = cannonCannonColor;
        this.cannonCannonParticleRadius = cannonCannonParticleRadius;
        this.cannonCannonPosition = cannonCannonPosition;
        this.cannonDirectionRandomSpread = cannonDirectionRandomSpread;
        this.cannonParticlesPerSecond = cannonParticlesPerSecond;
        this.cannonVelocity = cannonVelocity;
        this.cannonVelocityRandomSpread = cannonVelocityRandomSpread;
        this.ephemeralPropertyMapperAffectsAgeFeather = null;
        this.ephemeralPropertyMapperAffectsCharacters = null;
        this.ephemeralPropertyMapperAffectsOlderYoungerThan = null;
        this.ephemeralPropertyMapperAffectsParticlesFrom = null;
        this.ephemeralPropertyMapperAffectsSelectionMap = null;
        this.ephemeralPropertyMapperBlueMax = null;
        this.ephemeralPropertyMapperBlueMin = null;
        this.ephemeralPropertyMapperBlueOperator = null;
        this.ephemeralPropertyMapperGreenMax = null;
        this.ephemeralPropertyMapperGreenMin = null;
        this.ephemeralPropertyMapperGreenOperator = null;
        this.ephemeralPropertyMapperMapBlueTo = null;
        this.ephemeralPropertyMapperMapGreenTo = null;
        this.ephemeralPropertyMapperMapRedTo = null;
        this.ephemeralPropertyMapperRedMax = null;
        this.ephemeralPropertyMapperRedMin = null;
        this.ephemeralPropertyMapperRedOperator = null;
        this.ephemeralPropertyMapperUseLayerAsMap = null;
        this.gravityAffectsAgeFeather = null;
        this.gravityAffectsCharacters = gravityAffectsCharacters;
        this.gravityAffectsOlderYoungerThan = gravityAffectsOlderYoungerThan;
        this.gravityAffectsParticlesFrom = gravityAffectsParticlesFrom;
        this.gravityAffectsSelectionMap = gravityAffectsSelectionMap;
        this.gravityGravityDirection = gravityGravityDirection;
        this.gravityGravityForce = gravityGravityForce;
        this.gravityGravityForceRandomSpread = gravityGravityForceRandomSpread;
        this.gridGridColor = gridGridColor;
        this.gridGridHeight = gridGridHeight;
        this.gridGridParticleRadius = gridGridParticleRadius;
        this.gridGridPosition = gridGridPosition;
        this.gridGridWidth = gridGridWidth;
        this.gridParticlesAcross = gridParticlesAcross;
        this.gridParticlesDown = gridParticlesDown;
        this.layerExploderExplodeLayer = layerExploderExplodeLayer;
        this.layerExploderRadiusOfNewParticles = layerExploderRadiusOfNewParticles;
        this.layerExploderVelocityDispersion = layerExploderVelocityDispersion;
        this.layerMapAffectsAgeFeather = layerMapAffectsAgeFeather;
        this.layerMapAffectsCharacters = layerMapAffectsCharacters;
        this.layerMapAffectsOlderYoungerThan = layerMapAffectsOlderYoungerThan;
        this.layerMapAffectsParticlesFrom = layerMapAffectsParticlesFrom;
        this.layerMapAffectsSelectionMap = layerMapAffectsSelectionMap;
        this.layerMapLayerMapLayer = layerMapLayerMapLayer;
        this.layerMapTimeOffset = layerMapTimeOffset;
        this.layerMapTimeOffsetType = layerMapTimeOffsetType;
        this.optionsAutoOrientRotation = optionsAutoOrientRotation;
        this.optionsCannonText = optionsCannonText;
        this.optionsGridText = optionsGridText;
        this.particleExploderAffectsAgeFeather = particleExploderAffectsAgeFeather;
        this.particleExploderAffectsCharacters = particleExploderAffectsCharacters;
        this.particleExploderAffectsOlderYoungerThan = particleExploderAffectsOlderYoungerThan;
        this.particleExploderAffectsParticlesFrom = particleExploderAffectsParticlesFrom;
        this.particleExploderAffectsSelectionMap = particleExploderAffectsSelectionMap;
        this.particleExploderRadiusOfNewParticles = particleExploderRadiusOfNewParticles;
        this.particleExploderVelocityDispersion = particleExploderVelocityDispersion;
        this.persistentPropertyMapperAffectsAgeFeather = null;
        this.persistentPropertyMapperAffectsCharacters = null;
        this.persistentPropertyMapperAffectsOlderYoungerThan = null;
        this.persistentPropertyMapperAffectsParticlesFrom = null;
        this.persistentPropertyMapperAffectsSelectionMap = null;
        this.persistentPropertyMapperBlueMax = null;
        this.persistentPropertyMapperBlueMin = null;
        this.persistentPropertyMapperGreenMax = null;
        this.persistentPropertyMapperGreenMin = null;
        this.persistentPropertyMapperMapBlueTo = null;
        this.persistentPropertyMapperMapGreenTo = null;
        this.persistentPropertyMapperMapRedTo = null;
        this.persistentPropertyMapperRedMax = null;
        this.persistentPropertyMapperRedMin = null;
        this.persistentPropertyMapperUseLayerAsMap = null;
        this.randomSeed = null;
        this.repelAffectsAgeFeather = null;
        this.repelAffectsCharacters = null;
        this.repelAffectsOlderYoungerThan = null;
        this.repelAffectsParticlesFrom = null;
        this.repelAffectsSelectionMap = null;
        this.repelRepelForce = null;
        this.repelRepelForceRadius = null;
        this.repelRepellerAgeFeather = null;
        this.repelRepellerCharacters = null;
        this.repelRepellerOlderYoungerThan = null;
        this.repelRepellerParticlesFrom = null;
        this.repelRepellerSelectionMap = null;
        this.wallAffectsAgeFeather = null;
        this.wallAffectsCharacters = null;
        this.wallAffectsOlderYoungerThan = null;
        this.wallAffectsParticlesFrom = null;
        this.wallAffectsSelectionMap = null;
        this.wallWallBoundary = null;
    }

    /**
     * Creates options for `CreateParticlePlaygroundOptions` with positional values.
     */
    public CreateParticlePlaygroundOptions(String optionsCannonText, String optionsGridText, Boolean optionsAutoOrientRotation, Vector2 cannonCannonPosition, Double cannonBarrelRadius, Double cannonParticlesPerSecond, Double cannonBarrelAngle, Double cannonDirectionRandomSpread, Double cannonVelocity, Double cannonVelocityRandomSpread, Color4 cannonCannonColor, Double cannonCannonParticleRadius, Vector2 gridGridPosition, Double gridGridWidth, Double gridGridHeight, Double gridParticlesAcross, Double gridParticlesDown, Color4 gridGridColor, Double gridGridParticleRadius, Integer layerExploderExplodeLayer, Double layerExploderRadiusOfNewParticles, Double layerExploderVelocityDispersion, Double particleExploderRadiusOfNewParticles, Double particleExploderVelocityDispersion, Long particleExploderAffectsParticlesFrom, Integer particleExploderAffectsSelectionMap, String particleExploderAffectsCharacters, Double particleExploderAffectsOlderYoungerThan, Double particleExploderAffectsAgeFeather, Integer layerMapLayerMapLayer, Long layerMapTimeOffsetType, Double layerMapTimeOffset, Long layerMapAffectsParticlesFrom, Integer layerMapAffectsSelectionMap, String layerMapAffectsCharacters, Double layerMapAffectsOlderYoungerThan, Double layerMapAffectsAgeFeather, Double gravityGravityForce, Double gravityGravityForceRandomSpread, Double gravityGravityDirection, Long gravityAffectsParticlesFrom, Integer gravityAffectsSelectionMap, String gravityAffectsCharacters, Double gravityAffectsOlderYoungerThan, Double gravityAffectsAgeFeather) {
        this.cannonBarrelAngle = cannonBarrelAngle;
        this.cannonBarrelRadius = cannonBarrelRadius;
        this.cannonCannonColor = cannonCannonColor;
        this.cannonCannonParticleRadius = cannonCannonParticleRadius;
        this.cannonCannonPosition = cannonCannonPosition;
        this.cannonDirectionRandomSpread = cannonDirectionRandomSpread;
        this.cannonParticlesPerSecond = cannonParticlesPerSecond;
        this.cannonVelocity = cannonVelocity;
        this.cannonVelocityRandomSpread = cannonVelocityRandomSpread;
        this.ephemeralPropertyMapperAffectsAgeFeather = null;
        this.ephemeralPropertyMapperAffectsCharacters = null;
        this.ephemeralPropertyMapperAffectsOlderYoungerThan = null;
        this.ephemeralPropertyMapperAffectsParticlesFrom = null;
        this.ephemeralPropertyMapperAffectsSelectionMap = null;
        this.ephemeralPropertyMapperBlueMax = null;
        this.ephemeralPropertyMapperBlueMin = null;
        this.ephemeralPropertyMapperBlueOperator = null;
        this.ephemeralPropertyMapperGreenMax = null;
        this.ephemeralPropertyMapperGreenMin = null;
        this.ephemeralPropertyMapperGreenOperator = null;
        this.ephemeralPropertyMapperMapBlueTo = null;
        this.ephemeralPropertyMapperMapGreenTo = null;
        this.ephemeralPropertyMapperMapRedTo = null;
        this.ephemeralPropertyMapperRedMax = null;
        this.ephemeralPropertyMapperRedMin = null;
        this.ephemeralPropertyMapperRedOperator = null;
        this.ephemeralPropertyMapperUseLayerAsMap = null;
        this.gravityAffectsAgeFeather = gravityAffectsAgeFeather;
        this.gravityAffectsCharacters = gravityAffectsCharacters;
        this.gravityAffectsOlderYoungerThan = gravityAffectsOlderYoungerThan;
        this.gravityAffectsParticlesFrom = gravityAffectsParticlesFrom;
        this.gravityAffectsSelectionMap = gravityAffectsSelectionMap;
        this.gravityGravityDirection = gravityGravityDirection;
        this.gravityGravityForce = gravityGravityForce;
        this.gravityGravityForceRandomSpread = gravityGravityForceRandomSpread;
        this.gridGridColor = gridGridColor;
        this.gridGridHeight = gridGridHeight;
        this.gridGridParticleRadius = gridGridParticleRadius;
        this.gridGridPosition = gridGridPosition;
        this.gridGridWidth = gridGridWidth;
        this.gridParticlesAcross = gridParticlesAcross;
        this.gridParticlesDown = gridParticlesDown;
        this.layerExploderExplodeLayer = layerExploderExplodeLayer;
        this.layerExploderRadiusOfNewParticles = layerExploderRadiusOfNewParticles;
        this.layerExploderVelocityDispersion = layerExploderVelocityDispersion;
        this.layerMapAffectsAgeFeather = layerMapAffectsAgeFeather;
        this.layerMapAffectsCharacters = layerMapAffectsCharacters;
        this.layerMapAffectsOlderYoungerThan = layerMapAffectsOlderYoungerThan;
        this.layerMapAffectsParticlesFrom = layerMapAffectsParticlesFrom;
        this.layerMapAffectsSelectionMap = layerMapAffectsSelectionMap;
        this.layerMapLayerMapLayer = layerMapLayerMapLayer;
        this.layerMapTimeOffset = layerMapTimeOffset;
        this.layerMapTimeOffsetType = layerMapTimeOffsetType;
        this.optionsAutoOrientRotation = optionsAutoOrientRotation;
        this.optionsCannonText = optionsCannonText;
        this.optionsGridText = optionsGridText;
        this.particleExploderAffectsAgeFeather = particleExploderAffectsAgeFeather;
        this.particleExploderAffectsCharacters = particleExploderAffectsCharacters;
        this.particleExploderAffectsOlderYoungerThan = particleExploderAffectsOlderYoungerThan;
        this.particleExploderAffectsParticlesFrom = particleExploderAffectsParticlesFrom;
        this.particleExploderAffectsSelectionMap = particleExploderAffectsSelectionMap;
        this.particleExploderRadiusOfNewParticles = particleExploderRadiusOfNewParticles;
        this.particleExploderVelocityDispersion = particleExploderVelocityDispersion;
        this.persistentPropertyMapperAffectsAgeFeather = null;
        this.persistentPropertyMapperAffectsCharacters = null;
        this.persistentPropertyMapperAffectsOlderYoungerThan = null;
        this.persistentPropertyMapperAffectsParticlesFrom = null;
        this.persistentPropertyMapperAffectsSelectionMap = null;
        this.persistentPropertyMapperBlueMax = null;
        this.persistentPropertyMapperBlueMin = null;
        this.persistentPropertyMapperGreenMax = null;
        this.persistentPropertyMapperGreenMin = null;
        this.persistentPropertyMapperMapBlueTo = null;
        this.persistentPropertyMapperMapGreenTo = null;
        this.persistentPropertyMapperMapRedTo = null;
        this.persistentPropertyMapperRedMax = null;
        this.persistentPropertyMapperRedMin = null;
        this.persistentPropertyMapperUseLayerAsMap = null;
        this.randomSeed = null;
        this.repelAffectsAgeFeather = null;
        this.repelAffectsCharacters = null;
        this.repelAffectsOlderYoungerThan = null;
        this.repelAffectsParticlesFrom = null;
        this.repelAffectsSelectionMap = null;
        this.repelRepelForce = null;
        this.repelRepelForceRadius = null;
        this.repelRepellerAgeFeather = null;
        this.repelRepellerCharacters = null;
        this.repelRepellerOlderYoungerThan = null;
        this.repelRepellerParticlesFrom = null;
        this.repelRepellerSelectionMap = null;
        this.wallAffectsAgeFeather = null;
        this.wallAffectsCharacters = null;
        this.wallAffectsOlderYoungerThan = null;
        this.wallAffectsParticlesFrom = null;
        this.wallAffectsSelectionMap = null;
        this.wallWallBoundary = null;
    }

    /**
     * Creates options for `CreateParticlePlaygroundOptions` with positional values.
     */
    public CreateParticlePlaygroundOptions(String optionsCannonText, String optionsGridText, Boolean optionsAutoOrientRotation, Vector2 cannonCannonPosition, Double cannonBarrelRadius, Double cannonParticlesPerSecond, Double cannonBarrelAngle, Double cannonDirectionRandomSpread, Double cannonVelocity, Double cannonVelocityRandomSpread, Color4 cannonCannonColor, Double cannonCannonParticleRadius, Vector2 gridGridPosition, Double gridGridWidth, Double gridGridHeight, Double gridParticlesAcross, Double gridParticlesDown, Color4 gridGridColor, Double gridGridParticleRadius, Integer layerExploderExplodeLayer, Double layerExploderRadiusOfNewParticles, Double layerExploderVelocityDispersion, Double particleExploderRadiusOfNewParticles, Double particleExploderVelocityDispersion, Long particleExploderAffectsParticlesFrom, Integer particleExploderAffectsSelectionMap, String particleExploderAffectsCharacters, Double particleExploderAffectsOlderYoungerThan, Double particleExploderAffectsAgeFeather, Integer layerMapLayerMapLayer, Long layerMapTimeOffsetType, Double layerMapTimeOffset, Long layerMapAffectsParticlesFrom, Integer layerMapAffectsSelectionMap, String layerMapAffectsCharacters, Double layerMapAffectsOlderYoungerThan, Double layerMapAffectsAgeFeather, Double gravityGravityForce, Double gravityGravityForceRandomSpread, Double gravityGravityDirection, Long gravityAffectsParticlesFrom, Integer gravityAffectsSelectionMap, String gravityAffectsCharacters, Double gravityAffectsOlderYoungerThan, Double gravityAffectsAgeFeather, Double repelRepelForce) {
        this.cannonBarrelAngle = cannonBarrelAngle;
        this.cannonBarrelRadius = cannonBarrelRadius;
        this.cannonCannonColor = cannonCannonColor;
        this.cannonCannonParticleRadius = cannonCannonParticleRadius;
        this.cannonCannonPosition = cannonCannonPosition;
        this.cannonDirectionRandomSpread = cannonDirectionRandomSpread;
        this.cannonParticlesPerSecond = cannonParticlesPerSecond;
        this.cannonVelocity = cannonVelocity;
        this.cannonVelocityRandomSpread = cannonVelocityRandomSpread;
        this.ephemeralPropertyMapperAffectsAgeFeather = null;
        this.ephemeralPropertyMapperAffectsCharacters = null;
        this.ephemeralPropertyMapperAffectsOlderYoungerThan = null;
        this.ephemeralPropertyMapperAffectsParticlesFrom = null;
        this.ephemeralPropertyMapperAffectsSelectionMap = null;
        this.ephemeralPropertyMapperBlueMax = null;
        this.ephemeralPropertyMapperBlueMin = null;
        this.ephemeralPropertyMapperBlueOperator = null;
        this.ephemeralPropertyMapperGreenMax = null;
        this.ephemeralPropertyMapperGreenMin = null;
        this.ephemeralPropertyMapperGreenOperator = null;
        this.ephemeralPropertyMapperMapBlueTo = null;
        this.ephemeralPropertyMapperMapGreenTo = null;
        this.ephemeralPropertyMapperMapRedTo = null;
        this.ephemeralPropertyMapperRedMax = null;
        this.ephemeralPropertyMapperRedMin = null;
        this.ephemeralPropertyMapperRedOperator = null;
        this.ephemeralPropertyMapperUseLayerAsMap = null;
        this.gravityAffectsAgeFeather = gravityAffectsAgeFeather;
        this.gravityAffectsCharacters = gravityAffectsCharacters;
        this.gravityAffectsOlderYoungerThan = gravityAffectsOlderYoungerThan;
        this.gravityAffectsParticlesFrom = gravityAffectsParticlesFrom;
        this.gravityAffectsSelectionMap = gravityAffectsSelectionMap;
        this.gravityGravityDirection = gravityGravityDirection;
        this.gravityGravityForce = gravityGravityForce;
        this.gravityGravityForceRandomSpread = gravityGravityForceRandomSpread;
        this.gridGridColor = gridGridColor;
        this.gridGridHeight = gridGridHeight;
        this.gridGridParticleRadius = gridGridParticleRadius;
        this.gridGridPosition = gridGridPosition;
        this.gridGridWidth = gridGridWidth;
        this.gridParticlesAcross = gridParticlesAcross;
        this.gridParticlesDown = gridParticlesDown;
        this.layerExploderExplodeLayer = layerExploderExplodeLayer;
        this.layerExploderRadiusOfNewParticles = layerExploderRadiusOfNewParticles;
        this.layerExploderVelocityDispersion = layerExploderVelocityDispersion;
        this.layerMapAffectsAgeFeather = layerMapAffectsAgeFeather;
        this.layerMapAffectsCharacters = layerMapAffectsCharacters;
        this.layerMapAffectsOlderYoungerThan = layerMapAffectsOlderYoungerThan;
        this.layerMapAffectsParticlesFrom = layerMapAffectsParticlesFrom;
        this.layerMapAffectsSelectionMap = layerMapAffectsSelectionMap;
        this.layerMapLayerMapLayer = layerMapLayerMapLayer;
        this.layerMapTimeOffset = layerMapTimeOffset;
        this.layerMapTimeOffsetType = layerMapTimeOffsetType;
        this.optionsAutoOrientRotation = optionsAutoOrientRotation;
        this.optionsCannonText = optionsCannonText;
        this.optionsGridText = optionsGridText;
        this.particleExploderAffectsAgeFeather = particleExploderAffectsAgeFeather;
        this.particleExploderAffectsCharacters = particleExploderAffectsCharacters;
        this.particleExploderAffectsOlderYoungerThan = particleExploderAffectsOlderYoungerThan;
        this.particleExploderAffectsParticlesFrom = particleExploderAffectsParticlesFrom;
        this.particleExploderAffectsSelectionMap = particleExploderAffectsSelectionMap;
        this.particleExploderRadiusOfNewParticles = particleExploderRadiusOfNewParticles;
        this.particleExploderVelocityDispersion = particleExploderVelocityDispersion;
        this.persistentPropertyMapperAffectsAgeFeather = null;
        this.persistentPropertyMapperAffectsCharacters = null;
        this.persistentPropertyMapperAffectsOlderYoungerThan = null;
        this.persistentPropertyMapperAffectsParticlesFrom = null;
        this.persistentPropertyMapperAffectsSelectionMap = null;
        this.persistentPropertyMapperBlueMax = null;
        this.persistentPropertyMapperBlueMin = null;
        this.persistentPropertyMapperGreenMax = null;
        this.persistentPropertyMapperGreenMin = null;
        this.persistentPropertyMapperMapBlueTo = null;
        this.persistentPropertyMapperMapGreenTo = null;
        this.persistentPropertyMapperMapRedTo = null;
        this.persistentPropertyMapperRedMax = null;
        this.persistentPropertyMapperRedMin = null;
        this.persistentPropertyMapperUseLayerAsMap = null;
        this.randomSeed = null;
        this.repelAffectsAgeFeather = null;
        this.repelAffectsCharacters = null;
        this.repelAffectsOlderYoungerThan = null;
        this.repelAffectsParticlesFrom = null;
        this.repelAffectsSelectionMap = null;
        this.repelRepelForce = repelRepelForce;
        this.repelRepelForceRadius = null;
        this.repelRepellerAgeFeather = null;
        this.repelRepellerCharacters = null;
        this.repelRepellerOlderYoungerThan = null;
        this.repelRepellerParticlesFrom = null;
        this.repelRepellerSelectionMap = null;
        this.wallAffectsAgeFeather = null;
        this.wallAffectsCharacters = null;
        this.wallAffectsOlderYoungerThan = null;
        this.wallAffectsParticlesFrom = null;
        this.wallAffectsSelectionMap = null;
        this.wallWallBoundary = null;
    }

    /**
     * Creates options for `CreateParticlePlaygroundOptions` with positional values.
     */
    public CreateParticlePlaygroundOptions(String optionsCannonText, String optionsGridText, Boolean optionsAutoOrientRotation, Vector2 cannonCannonPosition, Double cannonBarrelRadius, Double cannonParticlesPerSecond, Double cannonBarrelAngle, Double cannonDirectionRandomSpread, Double cannonVelocity, Double cannonVelocityRandomSpread, Color4 cannonCannonColor, Double cannonCannonParticleRadius, Vector2 gridGridPosition, Double gridGridWidth, Double gridGridHeight, Double gridParticlesAcross, Double gridParticlesDown, Color4 gridGridColor, Double gridGridParticleRadius, Integer layerExploderExplodeLayer, Double layerExploderRadiusOfNewParticles, Double layerExploderVelocityDispersion, Double particleExploderRadiusOfNewParticles, Double particleExploderVelocityDispersion, Long particleExploderAffectsParticlesFrom, Integer particleExploderAffectsSelectionMap, String particleExploderAffectsCharacters, Double particleExploderAffectsOlderYoungerThan, Double particleExploderAffectsAgeFeather, Integer layerMapLayerMapLayer, Long layerMapTimeOffsetType, Double layerMapTimeOffset, Long layerMapAffectsParticlesFrom, Integer layerMapAffectsSelectionMap, String layerMapAffectsCharacters, Double layerMapAffectsOlderYoungerThan, Double layerMapAffectsAgeFeather, Double gravityGravityForce, Double gravityGravityForceRandomSpread, Double gravityGravityDirection, Long gravityAffectsParticlesFrom, Integer gravityAffectsSelectionMap, String gravityAffectsCharacters, Double gravityAffectsOlderYoungerThan, Double gravityAffectsAgeFeather, Double repelRepelForce, Double repelRepelForceRadius) {
        this.cannonBarrelAngle = cannonBarrelAngle;
        this.cannonBarrelRadius = cannonBarrelRadius;
        this.cannonCannonColor = cannonCannonColor;
        this.cannonCannonParticleRadius = cannonCannonParticleRadius;
        this.cannonCannonPosition = cannonCannonPosition;
        this.cannonDirectionRandomSpread = cannonDirectionRandomSpread;
        this.cannonParticlesPerSecond = cannonParticlesPerSecond;
        this.cannonVelocity = cannonVelocity;
        this.cannonVelocityRandomSpread = cannonVelocityRandomSpread;
        this.ephemeralPropertyMapperAffectsAgeFeather = null;
        this.ephemeralPropertyMapperAffectsCharacters = null;
        this.ephemeralPropertyMapperAffectsOlderYoungerThan = null;
        this.ephemeralPropertyMapperAffectsParticlesFrom = null;
        this.ephemeralPropertyMapperAffectsSelectionMap = null;
        this.ephemeralPropertyMapperBlueMax = null;
        this.ephemeralPropertyMapperBlueMin = null;
        this.ephemeralPropertyMapperBlueOperator = null;
        this.ephemeralPropertyMapperGreenMax = null;
        this.ephemeralPropertyMapperGreenMin = null;
        this.ephemeralPropertyMapperGreenOperator = null;
        this.ephemeralPropertyMapperMapBlueTo = null;
        this.ephemeralPropertyMapperMapGreenTo = null;
        this.ephemeralPropertyMapperMapRedTo = null;
        this.ephemeralPropertyMapperRedMax = null;
        this.ephemeralPropertyMapperRedMin = null;
        this.ephemeralPropertyMapperRedOperator = null;
        this.ephemeralPropertyMapperUseLayerAsMap = null;
        this.gravityAffectsAgeFeather = gravityAffectsAgeFeather;
        this.gravityAffectsCharacters = gravityAffectsCharacters;
        this.gravityAffectsOlderYoungerThan = gravityAffectsOlderYoungerThan;
        this.gravityAffectsParticlesFrom = gravityAffectsParticlesFrom;
        this.gravityAffectsSelectionMap = gravityAffectsSelectionMap;
        this.gravityGravityDirection = gravityGravityDirection;
        this.gravityGravityForce = gravityGravityForce;
        this.gravityGravityForceRandomSpread = gravityGravityForceRandomSpread;
        this.gridGridColor = gridGridColor;
        this.gridGridHeight = gridGridHeight;
        this.gridGridParticleRadius = gridGridParticleRadius;
        this.gridGridPosition = gridGridPosition;
        this.gridGridWidth = gridGridWidth;
        this.gridParticlesAcross = gridParticlesAcross;
        this.gridParticlesDown = gridParticlesDown;
        this.layerExploderExplodeLayer = layerExploderExplodeLayer;
        this.layerExploderRadiusOfNewParticles = layerExploderRadiusOfNewParticles;
        this.layerExploderVelocityDispersion = layerExploderVelocityDispersion;
        this.layerMapAffectsAgeFeather = layerMapAffectsAgeFeather;
        this.layerMapAffectsCharacters = layerMapAffectsCharacters;
        this.layerMapAffectsOlderYoungerThan = layerMapAffectsOlderYoungerThan;
        this.layerMapAffectsParticlesFrom = layerMapAffectsParticlesFrom;
        this.layerMapAffectsSelectionMap = layerMapAffectsSelectionMap;
        this.layerMapLayerMapLayer = layerMapLayerMapLayer;
        this.layerMapTimeOffset = layerMapTimeOffset;
        this.layerMapTimeOffsetType = layerMapTimeOffsetType;
        this.optionsAutoOrientRotation = optionsAutoOrientRotation;
        this.optionsCannonText = optionsCannonText;
        this.optionsGridText = optionsGridText;
        this.particleExploderAffectsAgeFeather = particleExploderAffectsAgeFeather;
        this.particleExploderAffectsCharacters = particleExploderAffectsCharacters;
        this.particleExploderAffectsOlderYoungerThan = particleExploderAffectsOlderYoungerThan;
        this.particleExploderAffectsParticlesFrom = particleExploderAffectsParticlesFrom;
        this.particleExploderAffectsSelectionMap = particleExploderAffectsSelectionMap;
        this.particleExploderRadiusOfNewParticles = particleExploderRadiusOfNewParticles;
        this.particleExploderVelocityDispersion = particleExploderVelocityDispersion;
        this.persistentPropertyMapperAffectsAgeFeather = null;
        this.persistentPropertyMapperAffectsCharacters = null;
        this.persistentPropertyMapperAffectsOlderYoungerThan = null;
        this.persistentPropertyMapperAffectsParticlesFrom = null;
        this.persistentPropertyMapperAffectsSelectionMap = null;
        this.persistentPropertyMapperBlueMax = null;
        this.persistentPropertyMapperBlueMin = null;
        this.persistentPropertyMapperGreenMax = null;
        this.persistentPropertyMapperGreenMin = null;
        this.persistentPropertyMapperMapBlueTo = null;
        this.persistentPropertyMapperMapGreenTo = null;
        this.persistentPropertyMapperMapRedTo = null;
        this.persistentPropertyMapperRedMax = null;
        this.persistentPropertyMapperRedMin = null;
        this.persistentPropertyMapperUseLayerAsMap = null;
        this.randomSeed = null;
        this.repelAffectsAgeFeather = null;
        this.repelAffectsCharacters = null;
        this.repelAffectsOlderYoungerThan = null;
        this.repelAffectsParticlesFrom = null;
        this.repelAffectsSelectionMap = null;
        this.repelRepelForce = repelRepelForce;
        this.repelRepelForceRadius = repelRepelForceRadius;
        this.repelRepellerAgeFeather = null;
        this.repelRepellerCharacters = null;
        this.repelRepellerOlderYoungerThan = null;
        this.repelRepellerParticlesFrom = null;
        this.repelRepellerSelectionMap = null;
        this.wallAffectsAgeFeather = null;
        this.wallAffectsCharacters = null;
        this.wallAffectsOlderYoungerThan = null;
        this.wallAffectsParticlesFrom = null;
        this.wallAffectsSelectionMap = null;
        this.wallWallBoundary = null;
    }

    /**
     * Creates options for `CreateParticlePlaygroundOptions` with positional values.
     */
    public CreateParticlePlaygroundOptions(String optionsCannonText, String optionsGridText, Boolean optionsAutoOrientRotation, Vector2 cannonCannonPosition, Double cannonBarrelRadius, Double cannonParticlesPerSecond, Double cannonBarrelAngle, Double cannonDirectionRandomSpread, Double cannonVelocity, Double cannonVelocityRandomSpread, Color4 cannonCannonColor, Double cannonCannonParticleRadius, Vector2 gridGridPosition, Double gridGridWidth, Double gridGridHeight, Double gridParticlesAcross, Double gridParticlesDown, Color4 gridGridColor, Double gridGridParticleRadius, Integer layerExploderExplodeLayer, Double layerExploderRadiusOfNewParticles, Double layerExploderVelocityDispersion, Double particleExploderRadiusOfNewParticles, Double particleExploderVelocityDispersion, Long particleExploderAffectsParticlesFrom, Integer particleExploderAffectsSelectionMap, String particleExploderAffectsCharacters, Double particleExploderAffectsOlderYoungerThan, Double particleExploderAffectsAgeFeather, Integer layerMapLayerMapLayer, Long layerMapTimeOffsetType, Double layerMapTimeOffset, Long layerMapAffectsParticlesFrom, Integer layerMapAffectsSelectionMap, String layerMapAffectsCharacters, Double layerMapAffectsOlderYoungerThan, Double layerMapAffectsAgeFeather, Double gravityGravityForce, Double gravityGravityForceRandomSpread, Double gravityGravityDirection, Long gravityAffectsParticlesFrom, Integer gravityAffectsSelectionMap, String gravityAffectsCharacters, Double gravityAffectsOlderYoungerThan, Double gravityAffectsAgeFeather, Double repelRepelForce, Double repelRepelForceRadius, Long repelRepellerParticlesFrom) {
        this.cannonBarrelAngle = cannonBarrelAngle;
        this.cannonBarrelRadius = cannonBarrelRadius;
        this.cannonCannonColor = cannonCannonColor;
        this.cannonCannonParticleRadius = cannonCannonParticleRadius;
        this.cannonCannonPosition = cannonCannonPosition;
        this.cannonDirectionRandomSpread = cannonDirectionRandomSpread;
        this.cannonParticlesPerSecond = cannonParticlesPerSecond;
        this.cannonVelocity = cannonVelocity;
        this.cannonVelocityRandomSpread = cannonVelocityRandomSpread;
        this.ephemeralPropertyMapperAffectsAgeFeather = null;
        this.ephemeralPropertyMapperAffectsCharacters = null;
        this.ephemeralPropertyMapperAffectsOlderYoungerThan = null;
        this.ephemeralPropertyMapperAffectsParticlesFrom = null;
        this.ephemeralPropertyMapperAffectsSelectionMap = null;
        this.ephemeralPropertyMapperBlueMax = null;
        this.ephemeralPropertyMapperBlueMin = null;
        this.ephemeralPropertyMapperBlueOperator = null;
        this.ephemeralPropertyMapperGreenMax = null;
        this.ephemeralPropertyMapperGreenMin = null;
        this.ephemeralPropertyMapperGreenOperator = null;
        this.ephemeralPropertyMapperMapBlueTo = null;
        this.ephemeralPropertyMapperMapGreenTo = null;
        this.ephemeralPropertyMapperMapRedTo = null;
        this.ephemeralPropertyMapperRedMax = null;
        this.ephemeralPropertyMapperRedMin = null;
        this.ephemeralPropertyMapperRedOperator = null;
        this.ephemeralPropertyMapperUseLayerAsMap = null;
        this.gravityAffectsAgeFeather = gravityAffectsAgeFeather;
        this.gravityAffectsCharacters = gravityAffectsCharacters;
        this.gravityAffectsOlderYoungerThan = gravityAffectsOlderYoungerThan;
        this.gravityAffectsParticlesFrom = gravityAffectsParticlesFrom;
        this.gravityAffectsSelectionMap = gravityAffectsSelectionMap;
        this.gravityGravityDirection = gravityGravityDirection;
        this.gravityGravityForce = gravityGravityForce;
        this.gravityGravityForceRandomSpread = gravityGravityForceRandomSpread;
        this.gridGridColor = gridGridColor;
        this.gridGridHeight = gridGridHeight;
        this.gridGridParticleRadius = gridGridParticleRadius;
        this.gridGridPosition = gridGridPosition;
        this.gridGridWidth = gridGridWidth;
        this.gridParticlesAcross = gridParticlesAcross;
        this.gridParticlesDown = gridParticlesDown;
        this.layerExploderExplodeLayer = layerExploderExplodeLayer;
        this.layerExploderRadiusOfNewParticles = layerExploderRadiusOfNewParticles;
        this.layerExploderVelocityDispersion = layerExploderVelocityDispersion;
        this.layerMapAffectsAgeFeather = layerMapAffectsAgeFeather;
        this.layerMapAffectsCharacters = layerMapAffectsCharacters;
        this.layerMapAffectsOlderYoungerThan = layerMapAffectsOlderYoungerThan;
        this.layerMapAffectsParticlesFrom = layerMapAffectsParticlesFrom;
        this.layerMapAffectsSelectionMap = layerMapAffectsSelectionMap;
        this.layerMapLayerMapLayer = layerMapLayerMapLayer;
        this.layerMapTimeOffset = layerMapTimeOffset;
        this.layerMapTimeOffsetType = layerMapTimeOffsetType;
        this.optionsAutoOrientRotation = optionsAutoOrientRotation;
        this.optionsCannonText = optionsCannonText;
        this.optionsGridText = optionsGridText;
        this.particleExploderAffectsAgeFeather = particleExploderAffectsAgeFeather;
        this.particleExploderAffectsCharacters = particleExploderAffectsCharacters;
        this.particleExploderAffectsOlderYoungerThan = particleExploderAffectsOlderYoungerThan;
        this.particleExploderAffectsParticlesFrom = particleExploderAffectsParticlesFrom;
        this.particleExploderAffectsSelectionMap = particleExploderAffectsSelectionMap;
        this.particleExploderRadiusOfNewParticles = particleExploderRadiusOfNewParticles;
        this.particleExploderVelocityDispersion = particleExploderVelocityDispersion;
        this.persistentPropertyMapperAffectsAgeFeather = null;
        this.persistentPropertyMapperAffectsCharacters = null;
        this.persistentPropertyMapperAffectsOlderYoungerThan = null;
        this.persistentPropertyMapperAffectsParticlesFrom = null;
        this.persistentPropertyMapperAffectsSelectionMap = null;
        this.persistentPropertyMapperBlueMax = null;
        this.persistentPropertyMapperBlueMin = null;
        this.persistentPropertyMapperGreenMax = null;
        this.persistentPropertyMapperGreenMin = null;
        this.persistentPropertyMapperMapBlueTo = null;
        this.persistentPropertyMapperMapGreenTo = null;
        this.persistentPropertyMapperMapRedTo = null;
        this.persistentPropertyMapperRedMax = null;
        this.persistentPropertyMapperRedMin = null;
        this.persistentPropertyMapperUseLayerAsMap = null;
        this.randomSeed = null;
        this.repelAffectsAgeFeather = null;
        this.repelAffectsCharacters = null;
        this.repelAffectsOlderYoungerThan = null;
        this.repelAffectsParticlesFrom = null;
        this.repelAffectsSelectionMap = null;
        this.repelRepelForce = repelRepelForce;
        this.repelRepelForceRadius = repelRepelForceRadius;
        this.repelRepellerAgeFeather = null;
        this.repelRepellerCharacters = null;
        this.repelRepellerOlderYoungerThan = null;
        this.repelRepellerParticlesFrom = repelRepellerParticlesFrom;
        this.repelRepellerSelectionMap = null;
        this.wallAffectsAgeFeather = null;
        this.wallAffectsCharacters = null;
        this.wallAffectsOlderYoungerThan = null;
        this.wallAffectsParticlesFrom = null;
        this.wallAffectsSelectionMap = null;
        this.wallWallBoundary = null;
    }

    /**
     * Creates options for `CreateParticlePlaygroundOptions` with positional values.
     */
    public CreateParticlePlaygroundOptions(String optionsCannonText, String optionsGridText, Boolean optionsAutoOrientRotation, Vector2 cannonCannonPosition, Double cannonBarrelRadius, Double cannonParticlesPerSecond, Double cannonBarrelAngle, Double cannonDirectionRandomSpread, Double cannonVelocity, Double cannonVelocityRandomSpread, Color4 cannonCannonColor, Double cannonCannonParticleRadius, Vector2 gridGridPosition, Double gridGridWidth, Double gridGridHeight, Double gridParticlesAcross, Double gridParticlesDown, Color4 gridGridColor, Double gridGridParticleRadius, Integer layerExploderExplodeLayer, Double layerExploderRadiusOfNewParticles, Double layerExploderVelocityDispersion, Double particleExploderRadiusOfNewParticles, Double particleExploderVelocityDispersion, Long particleExploderAffectsParticlesFrom, Integer particleExploderAffectsSelectionMap, String particleExploderAffectsCharacters, Double particleExploderAffectsOlderYoungerThan, Double particleExploderAffectsAgeFeather, Integer layerMapLayerMapLayer, Long layerMapTimeOffsetType, Double layerMapTimeOffset, Long layerMapAffectsParticlesFrom, Integer layerMapAffectsSelectionMap, String layerMapAffectsCharacters, Double layerMapAffectsOlderYoungerThan, Double layerMapAffectsAgeFeather, Double gravityGravityForce, Double gravityGravityForceRandomSpread, Double gravityGravityDirection, Long gravityAffectsParticlesFrom, Integer gravityAffectsSelectionMap, String gravityAffectsCharacters, Double gravityAffectsOlderYoungerThan, Double gravityAffectsAgeFeather, Double repelRepelForce, Double repelRepelForceRadius, Long repelRepellerParticlesFrom, Integer repelRepellerSelectionMap) {
        this.cannonBarrelAngle = cannonBarrelAngle;
        this.cannonBarrelRadius = cannonBarrelRadius;
        this.cannonCannonColor = cannonCannonColor;
        this.cannonCannonParticleRadius = cannonCannonParticleRadius;
        this.cannonCannonPosition = cannonCannonPosition;
        this.cannonDirectionRandomSpread = cannonDirectionRandomSpread;
        this.cannonParticlesPerSecond = cannonParticlesPerSecond;
        this.cannonVelocity = cannonVelocity;
        this.cannonVelocityRandomSpread = cannonVelocityRandomSpread;
        this.ephemeralPropertyMapperAffectsAgeFeather = null;
        this.ephemeralPropertyMapperAffectsCharacters = null;
        this.ephemeralPropertyMapperAffectsOlderYoungerThan = null;
        this.ephemeralPropertyMapperAffectsParticlesFrom = null;
        this.ephemeralPropertyMapperAffectsSelectionMap = null;
        this.ephemeralPropertyMapperBlueMax = null;
        this.ephemeralPropertyMapperBlueMin = null;
        this.ephemeralPropertyMapperBlueOperator = null;
        this.ephemeralPropertyMapperGreenMax = null;
        this.ephemeralPropertyMapperGreenMin = null;
        this.ephemeralPropertyMapperGreenOperator = null;
        this.ephemeralPropertyMapperMapBlueTo = null;
        this.ephemeralPropertyMapperMapGreenTo = null;
        this.ephemeralPropertyMapperMapRedTo = null;
        this.ephemeralPropertyMapperRedMax = null;
        this.ephemeralPropertyMapperRedMin = null;
        this.ephemeralPropertyMapperRedOperator = null;
        this.ephemeralPropertyMapperUseLayerAsMap = null;
        this.gravityAffectsAgeFeather = gravityAffectsAgeFeather;
        this.gravityAffectsCharacters = gravityAffectsCharacters;
        this.gravityAffectsOlderYoungerThan = gravityAffectsOlderYoungerThan;
        this.gravityAffectsParticlesFrom = gravityAffectsParticlesFrom;
        this.gravityAffectsSelectionMap = gravityAffectsSelectionMap;
        this.gravityGravityDirection = gravityGravityDirection;
        this.gravityGravityForce = gravityGravityForce;
        this.gravityGravityForceRandomSpread = gravityGravityForceRandomSpread;
        this.gridGridColor = gridGridColor;
        this.gridGridHeight = gridGridHeight;
        this.gridGridParticleRadius = gridGridParticleRadius;
        this.gridGridPosition = gridGridPosition;
        this.gridGridWidth = gridGridWidth;
        this.gridParticlesAcross = gridParticlesAcross;
        this.gridParticlesDown = gridParticlesDown;
        this.layerExploderExplodeLayer = layerExploderExplodeLayer;
        this.layerExploderRadiusOfNewParticles = layerExploderRadiusOfNewParticles;
        this.layerExploderVelocityDispersion = layerExploderVelocityDispersion;
        this.layerMapAffectsAgeFeather = layerMapAffectsAgeFeather;
        this.layerMapAffectsCharacters = layerMapAffectsCharacters;
        this.layerMapAffectsOlderYoungerThan = layerMapAffectsOlderYoungerThan;
        this.layerMapAffectsParticlesFrom = layerMapAffectsParticlesFrom;
        this.layerMapAffectsSelectionMap = layerMapAffectsSelectionMap;
        this.layerMapLayerMapLayer = layerMapLayerMapLayer;
        this.layerMapTimeOffset = layerMapTimeOffset;
        this.layerMapTimeOffsetType = layerMapTimeOffsetType;
        this.optionsAutoOrientRotation = optionsAutoOrientRotation;
        this.optionsCannonText = optionsCannonText;
        this.optionsGridText = optionsGridText;
        this.particleExploderAffectsAgeFeather = particleExploderAffectsAgeFeather;
        this.particleExploderAffectsCharacters = particleExploderAffectsCharacters;
        this.particleExploderAffectsOlderYoungerThan = particleExploderAffectsOlderYoungerThan;
        this.particleExploderAffectsParticlesFrom = particleExploderAffectsParticlesFrom;
        this.particleExploderAffectsSelectionMap = particleExploderAffectsSelectionMap;
        this.particleExploderRadiusOfNewParticles = particleExploderRadiusOfNewParticles;
        this.particleExploderVelocityDispersion = particleExploderVelocityDispersion;
        this.persistentPropertyMapperAffectsAgeFeather = null;
        this.persistentPropertyMapperAffectsCharacters = null;
        this.persistentPropertyMapperAffectsOlderYoungerThan = null;
        this.persistentPropertyMapperAffectsParticlesFrom = null;
        this.persistentPropertyMapperAffectsSelectionMap = null;
        this.persistentPropertyMapperBlueMax = null;
        this.persistentPropertyMapperBlueMin = null;
        this.persistentPropertyMapperGreenMax = null;
        this.persistentPropertyMapperGreenMin = null;
        this.persistentPropertyMapperMapBlueTo = null;
        this.persistentPropertyMapperMapGreenTo = null;
        this.persistentPropertyMapperMapRedTo = null;
        this.persistentPropertyMapperRedMax = null;
        this.persistentPropertyMapperRedMin = null;
        this.persistentPropertyMapperUseLayerAsMap = null;
        this.randomSeed = null;
        this.repelAffectsAgeFeather = null;
        this.repelAffectsCharacters = null;
        this.repelAffectsOlderYoungerThan = null;
        this.repelAffectsParticlesFrom = null;
        this.repelAffectsSelectionMap = null;
        this.repelRepelForce = repelRepelForce;
        this.repelRepelForceRadius = repelRepelForceRadius;
        this.repelRepellerAgeFeather = null;
        this.repelRepellerCharacters = null;
        this.repelRepellerOlderYoungerThan = null;
        this.repelRepellerParticlesFrom = repelRepellerParticlesFrom;
        this.repelRepellerSelectionMap = repelRepellerSelectionMap;
        this.wallAffectsAgeFeather = null;
        this.wallAffectsCharacters = null;
        this.wallAffectsOlderYoungerThan = null;
        this.wallAffectsParticlesFrom = null;
        this.wallAffectsSelectionMap = null;
        this.wallWallBoundary = null;
    }

    /**
     * Creates options for `CreateParticlePlaygroundOptions` with positional values.
     */
    public CreateParticlePlaygroundOptions(String optionsCannonText, String optionsGridText, Boolean optionsAutoOrientRotation, Vector2 cannonCannonPosition, Double cannonBarrelRadius, Double cannonParticlesPerSecond, Double cannonBarrelAngle, Double cannonDirectionRandomSpread, Double cannonVelocity, Double cannonVelocityRandomSpread, Color4 cannonCannonColor, Double cannonCannonParticleRadius, Vector2 gridGridPosition, Double gridGridWidth, Double gridGridHeight, Double gridParticlesAcross, Double gridParticlesDown, Color4 gridGridColor, Double gridGridParticleRadius, Integer layerExploderExplodeLayer, Double layerExploderRadiusOfNewParticles, Double layerExploderVelocityDispersion, Double particleExploderRadiusOfNewParticles, Double particleExploderVelocityDispersion, Long particleExploderAffectsParticlesFrom, Integer particleExploderAffectsSelectionMap, String particleExploderAffectsCharacters, Double particleExploderAffectsOlderYoungerThan, Double particleExploderAffectsAgeFeather, Integer layerMapLayerMapLayer, Long layerMapTimeOffsetType, Double layerMapTimeOffset, Long layerMapAffectsParticlesFrom, Integer layerMapAffectsSelectionMap, String layerMapAffectsCharacters, Double layerMapAffectsOlderYoungerThan, Double layerMapAffectsAgeFeather, Double gravityGravityForce, Double gravityGravityForceRandomSpread, Double gravityGravityDirection, Long gravityAffectsParticlesFrom, Integer gravityAffectsSelectionMap, String gravityAffectsCharacters, Double gravityAffectsOlderYoungerThan, Double gravityAffectsAgeFeather, Double repelRepelForce, Double repelRepelForceRadius, Long repelRepellerParticlesFrom, Integer repelRepellerSelectionMap, String repelRepellerCharacters) {
        this.cannonBarrelAngle = cannonBarrelAngle;
        this.cannonBarrelRadius = cannonBarrelRadius;
        this.cannonCannonColor = cannonCannonColor;
        this.cannonCannonParticleRadius = cannonCannonParticleRadius;
        this.cannonCannonPosition = cannonCannonPosition;
        this.cannonDirectionRandomSpread = cannonDirectionRandomSpread;
        this.cannonParticlesPerSecond = cannonParticlesPerSecond;
        this.cannonVelocity = cannonVelocity;
        this.cannonVelocityRandomSpread = cannonVelocityRandomSpread;
        this.ephemeralPropertyMapperAffectsAgeFeather = null;
        this.ephemeralPropertyMapperAffectsCharacters = null;
        this.ephemeralPropertyMapperAffectsOlderYoungerThan = null;
        this.ephemeralPropertyMapperAffectsParticlesFrom = null;
        this.ephemeralPropertyMapperAffectsSelectionMap = null;
        this.ephemeralPropertyMapperBlueMax = null;
        this.ephemeralPropertyMapperBlueMin = null;
        this.ephemeralPropertyMapperBlueOperator = null;
        this.ephemeralPropertyMapperGreenMax = null;
        this.ephemeralPropertyMapperGreenMin = null;
        this.ephemeralPropertyMapperGreenOperator = null;
        this.ephemeralPropertyMapperMapBlueTo = null;
        this.ephemeralPropertyMapperMapGreenTo = null;
        this.ephemeralPropertyMapperMapRedTo = null;
        this.ephemeralPropertyMapperRedMax = null;
        this.ephemeralPropertyMapperRedMin = null;
        this.ephemeralPropertyMapperRedOperator = null;
        this.ephemeralPropertyMapperUseLayerAsMap = null;
        this.gravityAffectsAgeFeather = gravityAffectsAgeFeather;
        this.gravityAffectsCharacters = gravityAffectsCharacters;
        this.gravityAffectsOlderYoungerThan = gravityAffectsOlderYoungerThan;
        this.gravityAffectsParticlesFrom = gravityAffectsParticlesFrom;
        this.gravityAffectsSelectionMap = gravityAffectsSelectionMap;
        this.gravityGravityDirection = gravityGravityDirection;
        this.gravityGravityForce = gravityGravityForce;
        this.gravityGravityForceRandomSpread = gravityGravityForceRandomSpread;
        this.gridGridColor = gridGridColor;
        this.gridGridHeight = gridGridHeight;
        this.gridGridParticleRadius = gridGridParticleRadius;
        this.gridGridPosition = gridGridPosition;
        this.gridGridWidth = gridGridWidth;
        this.gridParticlesAcross = gridParticlesAcross;
        this.gridParticlesDown = gridParticlesDown;
        this.layerExploderExplodeLayer = layerExploderExplodeLayer;
        this.layerExploderRadiusOfNewParticles = layerExploderRadiusOfNewParticles;
        this.layerExploderVelocityDispersion = layerExploderVelocityDispersion;
        this.layerMapAffectsAgeFeather = layerMapAffectsAgeFeather;
        this.layerMapAffectsCharacters = layerMapAffectsCharacters;
        this.layerMapAffectsOlderYoungerThan = layerMapAffectsOlderYoungerThan;
        this.layerMapAffectsParticlesFrom = layerMapAffectsParticlesFrom;
        this.layerMapAffectsSelectionMap = layerMapAffectsSelectionMap;
        this.layerMapLayerMapLayer = layerMapLayerMapLayer;
        this.layerMapTimeOffset = layerMapTimeOffset;
        this.layerMapTimeOffsetType = layerMapTimeOffsetType;
        this.optionsAutoOrientRotation = optionsAutoOrientRotation;
        this.optionsCannonText = optionsCannonText;
        this.optionsGridText = optionsGridText;
        this.particleExploderAffectsAgeFeather = particleExploderAffectsAgeFeather;
        this.particleExploderAffectsCharacters = particleExploderAffectsCharacters;
        this.particleExploderAffectsOlderYoungerThan = particleExploderAffectsOlderYoungerThan;
        this.particleExploderAffectsParticlesFrom = particleExploderAffectsParticlesFrom;
        this.particleExploderAffectsSelectionMap = particleExploderAffectsSelectionMap;
        this.particleExploderRadiusOfNewParticles = particleExploderRadiusOfNewParticles;
        this.particleExploderVelocityDispersion = particleExploderVelocityDispersion;
        this.persistentPropertyMapperAffectsAgeFeather = null;
        this.persistentPropertyMapperAffectsCharacters = null;
        this.persistentPropertyMapperAffectsOlderYoungerThan = null;
        this.persistentPropertyMapperAffectsParticlesFrom = null;
        this.persistentPropertyMapperAffectsSelectionMap = null;
        this.persistentPropertyMapperBlueMax = null;
        this.persistentPropertyMapperBlueMin = null;
        this.persistentPropertyMapperGreenMax = null;
        this.persistentPropertyMapperGreenMin = null;
        this.persistentPropertyMapperMapBlueTo = null;
        this.persistentPropertyMapperMapGreenTo = null;
        this.persistentPropertyMapperMapRedTo = null;
        this.persistentPropertyMapperRedMax = null;
        this.persistentPropertyMapperRedMin = null;
        this.persistentPropertyMapperUseLayerAsMap = null;
        this.randomSeed = null;
        this.repelAffectsAgeFeather = null;
        this.repelAffectsCharacters = null;
        this.repelAffectsOlderYoungerThan = null;
        this.repelAffectsParticlesFrom = null;
        this.repelAffectsSelectionMap = null;
        this.repelRepelForce = repelRepelForce;
        this.repelRepelForceRadius = repelRepelForceRadius;
        this.repelRepellerAgeFeather = null;
        this.repelRepellerCharacters = repelRepellerCharacters;
        this.repelRepellerOlderYoungerThan = null;
        this.repelRepellerParticlesFrom = repelRepellerParticlesFrom;
        this.repelRepellerSelectionMap = repelRepellerSelectionMap;
        this.wallAffectsAgeFeather = null;
        this.wallAffectsCharacters = null;
        this.wallAffectsOlderYoungerThan = null;
        this.wallAffectsParticlesFrom = null;
        this.wallAffectsSelectionMap = null;
        this.wallWallBoundary = null;
    }

    /**
     * Creates options for `CreateParticlePlaygroundOptions` with positional values.
     */
    public CreateParticlePlaygroundOptions(String optionsCannonText, String optionsGridText, Boolean optionsAutoOrientRotation, Vector2 cannonCannonPosition, Double cannonBarrelRadius, Double cannonParticlesPerSecond, Double cannonBarrelAngle, Double cannonDirectionRandomSpread, Double cannonVelocity, Double cannonVelocityRandomSpread, Color4 cannonCannonColor, Double cannonCannonParticleRadius, Vector2 gridGridPosition, Double gridGridWidth, Double gridGridHeight, Double gridParticlesAcross, Double gridParticlesDown, Color4 gridGridColor, Double gridGridParticleRadius, Integer layerExploderExplodeLayer, Double layerExploderRadiusOfNewParticles, Double layerExploderVelocityDispersion, Double particleExploderRadiusOfNewParticles, Double particleExploderVelocityDispersion, Long particleExploderAffectsParticlesFrom, Integer particleExploderAffectsSelectionMap, String particleExploderAffectsCharacters, Double particleExploderAffectsOlderYoungerThan, Double particleExploderAffectsAgeFeather, Integer layerMapLayerMapLayer, Long layerMapTimeOffsetType, Double layerMapTimeOffset, Long layerMapAffectsParticlesFrom, Integer layerMapAffectsSelectionMap, String layerMapAffectsCharacters, Double layerMapAffectsOlderYoungerThan, Double layerMapAffectsAgeFeather, Double gravityGravityForce, Double gravityGravityForceRandomSpread, Double gravityGravityDirection, Long gravityAffectsParticlesFrom, Integer gravityAffectsSelectionMap, String gravityAffectsCharacters, Double gravityAffectsOlderYoungerThan, Double gravityAffectsAgeFeather, Double repelRepelForce, Double repelRepelForceRadius, Long repelRepellerParticlesFrom, Integer repelRepellerSelectionMap, String repelRepellerCharacters, Double repelRepellerOlderYoungerThan) {
        this.cannonBarrelAngle = cannonBarrelAngle;
        this.cannonBarrelRadius = cannonBarrelRadius;
        this.cannonCannonColor = cannonCannonColor;
        this.cannonCannonParticleRadius = cannonCannonParticleRadius;
        this.cannonCannonPosition = cannonCannonPosition;
        this.cannonDirectionRandomSpread = cannonDirectionRandomSpread;
        this.cannonParticlesPerSecond = cannonParticlesPerSecond;
        this.cannonVelocity = cannonVelocity;
        this.cannonVelocityRandomSpread = cannonVelocityRandomSpread;
        this.ephemeralPropertyMapperAffectsAgeFeather = null;
        this.ephemeralPropertyMapperAffectsCharacters = null;
        this.ephemeralPropertyMapperAffectsOlderYoungerThan = null;
        this.ephemeralPropertyMapperAffectsParticlesFrom = null;
        this.ephemeralPropertyMapperAffectsSelectionMap = null;
        this.ephemeralPropertyMapperBlueMax = null;
        this.ephemeralPropertyMapperBlueMin = null;
        this.ephemeralPropertyMapperBlueOperator = null;
        this.ephemeralPropertyMapperGreenMax = null;
        this.ephemeralPropertyMapperGreenMin = null;
        this.ephemeralPropertyMapperGreenOperator = null;
        this.ephemeralPropertyMapperMapBlueTo = null;
        this.ephemeralPropertyMapperMapGreenTo = null;
        this.ephemeralPropertyMapperMapRedTo = null;
        this.ephemeralPropertyMapperRedMax = null;
        this.ephemeralPropertyMapperRedMin = null;
        this.ephemeralPropertyMapperRedOperator = null;
        this.ephemeralPropertyMapperUseLayerAsMap = null;
        this.gravityAffectsAgeFeather = gravityAffectsAgeFeather;
        this.gravityAffectsCharacters = gravityAffectsCharacters;
        this.gravityAffectsOlderYoungerThan = gravityAffectsOlderYoungerThan;
        this.gravityAffectsParticlesFrom = gravityAffectsParticlesFrom;
        this.gravityAffectsSelectionMap = gravityAffectsSelectionMap;
        this.gravityGravityDirection = gravityGravityDirection;
        this.gravityGravityForce = gravityGravityForce;
        this.gravityGravityForceRandomSpread = gravityGravityForceRandomSpread;
        this.gridGridColor = gridGridColor;
        this.gridGridHeight = gridGridHeight;
        this.gridGridParticleRadius = gridGridParticleRadius;
        this.gridGridPosition = gridGridPosition;
        this.gridGridWidth = gridGridWidth;
        this.gridParticlesAcross = gridParticlesAcross;
        this.gridParticlesDown = gridParticlesDown;
        this.layerExploderExplodeLayer = layerExploderExplodeLayer;
        this.layerExploderRadiusOfNewParticles = layerExploderRadiusOfNewParticles;
        this.layerExploderVelocityDispersion = layerExploderVelocityDispersion;
        this.layerMapAffectsAgeFeather = layerMapAffectsAgeFeather;
        this.layerMapAffectsCharacters = layerMapAffectsCharacters;
        this.layerMapAffectsOlderYoungerThan = layerMapAffectsOlderYoungerThan;
        this.layerMapAffectsParticlesFrom = layerMapAffectsParticlesFrom;
        this.layerMapAffectsSelectionMap = layerMapAffectsSelectionMap;
        this.layerMapLayerMapLayer = layerMapLayerMapLayer;
        this.layerMapTimeOffset = layerMapTimeOffset;
        this.layerMapTimeOffsetType = layerMapTimeOffsetType;
        this.optionsAutoOrientRotation = optionsAutoOrientRotation;
        this.optionsCannonText = optionsCannonText;
        this.optionsGridText = optionsGridText;
        this.particleExploderAffectsAgeFeather = particleExploderAffectsAgeFeather;
        this.particleExploderAffectsCharacters = particleExploderAffectsCharacters;
        this.particleExploderAffectsOlderYoungerThan = particleExploderAffectsOlderYoungerThan;
        this.particleExploderAffectsParticlesFrom = particleExploderAffectsParticlesFrom;
        this.particleExploderAffectsSelectionMap = particleExploderAffectsSelectionMap;
        this.particleExploderRadiusOfNewParticles = particleExploderRadiusOfNewParticles;
        this.particleExploderVelocityDispersion = particleExploderVelocityDispersion;
        this.persistentPropertyMapperAffectsAgeFeather = null;
        this.persistentPropertyMapperAffectsCharacters = null;
        this.persistentPropertyMapperAffectsOlderYoungerThan = null;
        this.persistentPropertyMapperAffectsParticlesFrom = null;
        this.persistentPropertyMapperAffectsSelectionMap = null;
        this.persistentPropertyMapperBlueMax = null;
        this.persistentPropertyMapperBlueMin = null;
        this.persistentPropertyMapperGreenMax = null;
        this.persistentPropertyMapperGreenMin = null;
        this.persistentPropertyMapperMapBlueTo = null;
        this.persistentPropertyMapperMapGreenTo = null;
        this.persistentPropertyMapperMapRedTo = null;
        this.persistentPropertyMapperRedMax = null;
        this.persistentPropertyMapperRedMin = null;
        this.persistentPropertyMapperUseLayerAsMap = null;
        this.randomSeed = null;
        this.repelAffectsAgeFeather = null;
        this.repelAffectsCharacters = null;
        this.repelAffectsOlderYoungerThan = null;
        this.repelAffectsParticlesFrom = null;
        this.repelAffectsSelectionMap = null;
        this.repelRepelForce = repelRepelForce;
        this.repelRepelForceRadius = repelRepelForceRadius;
        this.repelRepellerAgeFeather = null;
        this.repelRepellerCharacters = repelRepellerCharacters;
        this.repelRepellerOlderYoungerThan = repelRepellerOlderYoungerThan;
        this.repelRepellerParticlesFrom = repelRepellerParticlesFrom;
        this.repelRepellerSelectionMap = repelRepellerSelectionMap;
        this.wallAffectsAgeFeather = null;
        this.wallAffectsCharacters = null;
        this.wallAffectsOlderYoungerThan = null;
        this.wallAffectsParticlesFrom = null;
        this.wallAffectsSelectionMap = null;
        this.wallWallBoundary = null;
    }

    /**
     * Creates options for `CreateParticlePlaygroundOptions` with positional values.
     */
    public CreateParticlePlaygroundOptions(String optionsCannonText, String optionsGridText, Boolean optionsAutoOrientRotation, Vector2 cannonCannonPosition, Double cannonBarrelRadius, Double cannonParticlesPerSecond, Double cannonBarrelAngle, Double cannonDirectionRandomSpread, Double cannonVelocity, Double cannonVelocityRandomSpread, Color4 cannonCannonColor, Double cannonCannonParticleRadius, Vector2 gridGridPosition, Double gridGridWidth, Double gridGridHeight, Double gridParticlesAcross, Double gridParticlesDown, Color4 gridGridColor, Double gridGridParticleRadius, Integer layerExploderExplodeLayer, Double layerExploderRadiusOfNewParticles, Double layerExploderVelocityDispersion, Double particleExploderRadiusOfNewParticles, Double particleExploderVelocityDispersion, Long particleExploderAffectsParticlesFrom, Integer particleExploderAffectsSelectionMap, String particleExploderAffectsCharacters, Double particleExploderAffectsOlderYoungerThan, Double particleExploderAffectsAgeFeather, Integer layerMapLayerMapLayer, Long layerMapTimeOffsetType, Double layerMapTimeOffset, Long layerMapAffectsParticlesFrom, Integer layerMapAffectsSelectionMap, String layerMapAffectsCharacters, Double layerMapAffectsOlderYoungerThan, Double layerMapAffectsAgeFeather, Double gravityGravityForce, Double gravityGravityForceRandomSpread, Double gravityGravityDirection, Long gravityAffectsParticlesFrom, Integer gravityAffectsSelectionMap, String gravityAffectsCharacters, Double gravityAffectsOlderYoungerThan, Double gravityAffectsAgeFeather, Double repelRepelForce, Double repelRepelForceRadius, Long repelRepellerParticlesFrom, Integer repelRepellerSelectionMap, String repelRepellerCharacters, Double repelRepellerOlderYoungerThan, Double repelRepellerAgeFeather) {
        this.cannonBarrelAngle = cannonBarrelAngle;
        this.cannonBarrelRadius = cannonBarrelRadius;
        this.cannonCannonColor = cannonCannonColor;
        this.cannonCannonParticleRadius = cannonCannonParticleRadius;
        this.cannonCannonPosition = cannonCannonPosition;
        this.cannonDirectionRandomSpread = cannonDirectionRandomSpread;
        this.cannonParticlesPerSecond = cannonParticlesPerSecond;
        this.cannonVelocity = cannonVelocity;
        this.cannonVelocityRandomSpread = cannonVelocityRandomSpread;
        this.ephemeralPropertyMapperAffectsAgeFeather = null;
        this.ephemeralPropertyMapperAffectsCharacters = null;
        this.ephemeralPropertyMapperAffectsOlderYoungerThan = null;
        this.ephemeralPropertyMapperAffectsParticlesFrom = null;
        this.ephemeralPropertyMapperAffectsSelectionMap = null;
        this.ephemeralPropertyMapperBlueMax = null;
        this.ephemeralPropertyMapperBlueMin = null;
        this.ephemeralPropertyMapperBlueOperator = null;
        this.ephemeralPropertyMapperGreenMax = null;
        this.ephemeralPropertyMapperGreenMin = null;
        this.ephemeralPropertyMapperGreenOperator = null;
        this.ephemeralPropertyMapperMapBlueTo = null;
        this.ephemeralPropertyMapperMapGreenTo = null;
        this.ephemeralPropertyMapperMapRedTo = null;
        this.ephemeralPropertyMapperRedMax = null;
        this.ephemeralPropertyMapperRedMin = null;
        this.ephemeralPropertyMapperRedOperator = null;
        this.ephemeralPropertyMapperUseLayerAsMap = null;
        this.gravityAffectsAgeFeather = gravityAffectsAgeFeather;
        this.gravityAffectsCharacters = gravityAffectsCharacters;
        this.gravityAffectsOlderYoungerThan = gravityAffectsOlderYoungerThan;
        this.gravityAffectsParticlesFrom = gravityAffectsParticlesFrom;
        this.gravityAffectsSelectionMap = gravityAffectsSelectionMap;
        this.gravityGravityDirection = gravityGravityDirection;
        this.gravityGravityForce = gravityGravityForce;
        this.gravityGravityForceRandomSpread = gravityGravityForceRandomSpread;
        this.gridGridColor = gridGridColor;
        this.gridGridHeight = gridGridHeight;
        this.gridGridParticleRadius = gridGridParticleRadius;
        this.gridGridPosition = gridGridPosition;
        this.gridGridWidth = gridGridWidth;
        this.gridParticlesAcross = gridParticlesAcross;
        this.gridParticlesDown = gridParticlesDown;
        this.layerExploderExplodeLayer = layerExploderExplodeLayer;
        this.layerExploderRadiusOfNewParticles = layerExploderRadiusOfNewParticles;
        this.layerExploderVelocityDispersion = layerExploderVelocityDispersion;
        this.layerMapAffectsAgeFeather = layerMapAffectsAgeFeather;
        this.layerMapAffectsCharacters = layerMapAffectsCharacters;
        this.layerMapAffectsOlderYoungerThan = layerMapAffectsOlderYoungerThan;
        this.layerMapAffectsParticlesFrom = layerMapAffectsParticlesFrom;
        this.layerMapAffectsSelectionMap = layerMapAffectsSelectionMap;
        this.layerMapLayerMapLayer = layerMapLayerMapLayer;
        this.layerMapTimeOffset = layerMapTimeOffset;
        this.layerMapTimeOffsetType = layerMapTimeOffsetType;
        this.optionsAutoOrientRotation = optionsAutoOrientRotation;
        this.optionsCannonText = optionsCannonText;
        this.optionsGridText = optionsGridText;
        this.particleExploderAffectsAgeFeather = particleExploderAffectsAgeFeather;
        this.particleExploderAffectsCharacters = particleExploderAffectsCharacters;
        this.particleExploderAffectsOlderYoungerThan = particleExploderAffectsOlderYoungerThan;
        this.particleExploderAffectsParticlesFrom = particleExploderAffectsParticlesFrom;
        this.particleExploderAffectsSelectionMap = particleExploderAffectsSelectionMap;
        this.particleExploderRadiusOfNewParticles = particleExploderRadiusOfNewParticles;
        this.particleExploderVelocityDispersion = particleExploderVelocityDispersion;
        this.persistentPropertyMapperAffectsAgeFeather = null;
        this.persistentPropertyMapperAffectsCharacters = null;
        this.persistentPropertyMapperAffectsOlderYoungerThan = null;
        this.persistentPropertyMapperAffectsParticlesFrom = null;
        this.persistentPropertyMapperAffectsSelectionMap = null;
        this.persistentPropertyMapperBlueMax = null;
        this.persistentPropertyMapperBlueMin = null;
        this.persistentPropertyMapperGreenMax = null;
        this.persistentPropertyMapperGreenMin = null;
        this.persistentPropertyMapperMapBlueTo = null;
        this.persistentPropertyMapperMapGreenTo = null;
        this.persistentPropertyMapperMapRedTo = null;
        this.persistentPropertyMapperRedMax = null;
        this.persistentPropertyMapperRedMin = null;
        this.persistentPropertyMapperUseLayerAsMap = null;
        this.randomSeed = null;
        this.repelAffectsAgeFeather = null;
        this.repelAffectsCharacters = null;
        this.repelAffectsOlderYoungerThan = null;
        this.repelAffectsParticlesFrom = null;
        this.repelAffectsSelectionMap = null;
        this.repelRepelForce = repelRepelForce;
        this.repelRepelForceRadius = repelRepelForceRadius;
        this.repelRepellerAgeFeather = repelRepellerAgeFeather;
        this.repelRepellerCharacters = repelRepellerCharacters;
        this.repelRepellerOlderYoungerThan = repelRepellerOlderYoungerThan;
        this.repelRepellerParticlesFrom = repelRepellerParticlesFrom;
        this.repelRepellerSelectionMap = repelRepellerSelectionMap;
        this.wallAffectsAgeFeather = null;
        this.wallAffectsCharacters = null;
        this.wallAffectsOlderYoungerThan = null;
        this.wallAffectsParticlesFrom = null;
        this.wallAffectsSelectionMap = null;
        this.wallWallBoundary = null;
    }

    /**
     * Creates options for `CreateParticlePlaygroundOptions` with positional values.
     */
    public CreateParticlePlaygroundOptions(String optionsCannonText, String optionsGridText, Boolean optionsAutoOrientRotation, Vector2 cannonCannonPosition, Double cannonBarrelRadius, Double cannonParticlesPerSecond, Double cannonBarrelAngle, Double cannonDirectionRandomSpread, Double cannonVelocity, Double cannonVelocityRandomSpread, Color4 cannonCannonColor, Double cannonCannonParticleRadius, Vector2 gridGridPosition, Double gridGridWidth, Double gridGridHeight, Double gridParticlesAcross, Double gridParticlesDown, Color4 gridGridColor, Double gridGridParticleRadius, Integer layerExploderExplodeLayer, Double layerExploderRadiusOfNewParticles, Double layerExploderVelocityDispersion, Double particleExploderRadiusOfNewParticles, Double particleExploderVelocityDispersion, Long particleExploderAffectsParticlesFrom, Integer particleExploderAffectsSelectionMap, String particleExploderAffectsCharacters, Double particleExploderAffectsOlderYoungerThan, Double particleExploderAffectsAgeFeather, Integer layerMapLayerMapLayer, Long layerMapTimeOffsetType, Double layerMapTimeOffset, Long layerMapAffectsParticlesFrom, Integer layerMapAffectsSelectionMap, String layerMapAffectsCharacters, Double layerMapAffectsOlderYoungerThan, Double layerMapAffectsAgeFeather, Double gravityGravityForce, Double gravityGravityForceRandomSpread, Double gravityGravityDirection, Long gravityAffectsParticlesFrom, Integer gravityAffectsSelectionMap, String gravityAffectsCharacters, Double gravityAffectsOlderYoungerThan, Double gravityAffectsAgeFeather, Double repelRepelForce, Double repelRepelForceRadius, Long repelRepellerParticlesFrom, Integer repelRepellerSelectionMap, String repelRepellerCharacters, Double repelRepellerOlderYoungerThan, Double repelRepellerAgeFeather, Long repelAffectsParticlesFrom) {
        this.cannonBarrelAngle = cannonBarrelAngle;
        this.cannonBarrelRadius = cannonBarrelRadius;
        this.cannonCannonColor = cannonCannonColor;
        this.cannonCannonParticleRadius = cannonCannonParticleRadius;
        this.cannonCannonPosition = cannonCannonPosition;
        this.cannonDirectionRandomSpread = cannonDirectionRandomSpread;
        this.cannonParticlesPerSecond = cannonParticlesPerSecond;
        this.cannonVelocity = cannonVelocity;
        this.cannonVelocityRandomSpread = cannonVelocityRandomSpread;
        this.ephemeralPropertyMapperAffectsAgeFeather = null;
        this.ephemeralPropertyMapperAffectsCharacters = null;
        this.ephemeralPropertyMapperAffectsOlderYoungerThan = null;
        this.ephemeralPropertyMapperAffectsParticlesFrom = null;
        this.ephemeralPropertyMapperAffectsSelectionMap = null;
        this.ephemeralPropertyMapperBlueMax = null;
        this.ephemeralPropertyMapperBlueMin = null;
        this.ephemeralPropertyMapperBlueOperator = null;
        this.ephemeralPropertyMapperGreenMax = null;
        this.ephemeralPropertyMapperGreenMin = null;
        this.ephemeralPropertyMapperGreenOperator = null;
        this.ephemeralPropertyMapperMapBlueTo = null;
        this.ephemeralPropertyMapperMapGreenTo = null;
        this.ephemeralPropertyMapperMapRedTo = null;
        this.ephemeralPropertyMapperRedMax = null;
        this.ephemeralPropertyMapperRedMin = null;
        this.ephemeralPropertyMapperRedOperator = null;
        this.ephemeralPropertyMapperUseLayerAsMap = null;
        this.gravityAffectsAgeFeather = gravityAffectsAgeFeather;
        this.gravityAffectsCharacters = gravityAffectsCharacters;
        this.gravityAffectsOlderYoungerThan = gravityAffectsOlderYoungerThan;
        this.gravityAffectsParticlesFrom = gravityAffectsParticlesFrom;
        this.gravityAffectsSelectionMap = gravityAffectsSelectionMap;
        this.gravityGravityDirection = gravityGravityDirection;
        this.gravityGravityForce = gravityGravityForce;
        this.gravityGravityForceRandomSpread = gravityGravityForceRandomSpread;
        this.gridGridColor = gridGridColor;
        this.gridGridHeight = gridGridHeight;
        this.gridGridParticleRadius = gridGridParticleRadius;
        this.gridGridPosition = gridGridPosition;
        this.gridGridWidth = gridGridWidth;
        this.gridParticlesAcross = gridParticlesAcross;
        this.gridParticlesDown = gridParticlesDown;
        this.layerExploderExplodeLayer = layerExploderExplodeLayer;
        this.layerExploderRadiusOfNewParticles = layerExploderRadiusOfNewParticles;
        this.layerExploderVelocityDispersion = layerExploderVelocityDispersion;
        this.layerMapAffectsAgeFeather = layerMapAffectsAgeFeather;
        this.layerMapAffectsCharacters = layerMapAffectsCharacters;
        this.layerMapAffectsOlderYoungerThan = layerMapAffectsOlderYoungerThan;
        this.layerMapAffectsParticlesFrom = layerMapAffectsParticlesFrom;
        this.layerMapAffectsSelectionMap = layerMapAffectsSelectionMap;
        this.layerMapLayerMapLayer = layerMapLayerMapLayer;
        this.layerMapTimeOffset = layerMapTimeOffset;
        this.layerMapTimeOffsetType = layerMapTimeOffsetType;
        this.optionsAutoOrientRotation = optionsAutoOrientRotation;
        this.optionsCannonText = optionsCannonText;
        this.optionsGridText = optionsGridText;
        this.particleExploderAffectsAgeFeather = particleExploderAffectsAgeFeather;
        this.particleExploderAffectsCharacters = particleExploderAffectsCharacters;
        this.particleExploderAffectsOlderYoungerThan = particleExploderAffectsOlderYoungerThan;
        this.particleExploderAffectsParticlesFrom = particleExploderAffectsParticlesFrom;
        this.particleExploderAffectsSelectionMap = particleExploderAffectsSelectionMap;
        this.particleExploderRadiusOfNewParticles = particleExploderRadiusOfNewParticles;
        this.particleExploderVelocityDispersion = particleExploderVelocityDispersion;
        this.persistentPropertyMapperAffectsAgeFeather = null;
        this.persistentPropertyMapperAffectsCharacters = null;
        this.persistentPropertyMapperAffectsOlderYoungerThan = null;
        this.persistentPropertyMapperAffectsParticlesFrom = null;
        this.persistentPropertyMapperAffectsSelectionMap = null;
        this.persistentPropertyMapperBlueMax = null;
        this.persistentPropertyMapperBlueMin = null;
        this.persistentPropertyMapperGreenMax = null;
        this.persistentPropertyMapperGreenMin = null;
        this.persistentPropertyMapperMapBlueTo = null;
        this.persistentPropertyMapperMapGreenTo = null;
        this.persistentPropertyMapperMapRedTo = null;
        this.persistentPropertyMapperRedMax = null;
        this.persistentPropertyMapperRedMin = null;
        this.persistentPropertyMapperUseLayerAsMap = null;
        this.randomSeed = null;
        this.repelAffectsAgeFeather = null;
        this.repelAffectsCharacters = null;
        this.repelAffectsOlderYoungerThan = null;
        this.repelAffectsParticlesFrom = repelAffectsParticlesFrom;
        this.repelAffectsSelectionMap = null;
        this.repelRepelForce = repelRepelForce;
        this.repelRepelForceRadius = repelRepelForceRadius;
        this.repelRepellerAgeFeather = repelRepellerAgeFeather;
        this.repelRepellerCharacters = repelRepellerCharacters;
        this.repelRepellerOlderYoungerThan = repelRepellerOlderYoungerThan;
        this.repelRepellerParticlesFrom = repelRepellerParticlesFrom;
        this.repelRepellerSelectionMap = repelRepellerSelectionMap;
        this.wallAffectsAgeFeather = null;
        this.wallAffectsCharacters = null;
        this.wallAffectsOlderYoungerThan = null;
        this.wallAffectsParticlesFrom = null;
        this.wallAffectsSelectionMap = null;
        this.wallWallBoundary = null;
    }

    /**
     * Creates options for `CreateParticlePlaygroundOptions` with positional values.
     */
    public CreateParticlePlaygroundOptions(String optionsCannonText, String optionsGridText, Boolean optionsAutoOrientRotation, Vector2 cannonCannonPosition, Double cannonBarrelRadius, Double cannonParticlesPerSecond, Double cannonBarrelAngle, Double cannonDirectionRandomSpread, Double cannonVelocity, Double cannonVelocityRandomSpread, Color4 cannonCannonColor, Double cannonCannonParticleRadius, Vector2 gridGridPosition, Double gridGridWidth, Double gridGridHeight, Double gridParticlesAcross, Double gridParticlesDown, Color4 gridGridColor, Double gridGridParticleRadius, Integer layerExploderExplodeLayer, Double layerExploderRadiusOfNewParticles, Double layerExploderVelocityDispersion, Double particleExploderRadiusOfNewParticles, Double particleExploderVelocityDispersion, Long particleExploderAffectsParticlesFrom, Integer particleExploderAffectsSelectionMap, String particleExploderAffectsCharacters, Double particleExploderAffectsOlderYoungerThan, Double particleExploderAffectsAgeFeather, Integer layerMapLayerMapLayer, Long layerMapTimeOffsetType, Double layerMapTimeOffset, Long layerMapAffectsParticlesFrom, Integer layerMapAffectsSelectionMap, String layerMapAffectsCharacters, Double layerMapAffectsOlderYoungerThan, Double layerMapAffectsAgeFeather, Double gravityGravityForce, Double gravityGravityForceRandomSpread, Double gravityGravityDirection, Long gravityAffectsParticlesFrom, Integer gravityAffectsSelectionMap, String gravityAffectsCharacters, Double gravityAffectsOlderYoungerThan, Double gravityAffectsAgeFeather, Double repelRepelForce, Double repelRepelForceRadius, Long repelRepellerParticlesFrom, Integer repelRepellerSelectionMap, String repelRepellerCharacters, Double repelRepellerOlderYoungerThan, Double repelRepellerAgeFeather, Long repelAffectsParticlesFrom, Integer repelAffectsSelectionMap) {
        this.cannonBarrelAngle = cannonBarrelAngle;
        this.cannonBarrelRadius = cannonBarrelRadius;
        this.cannonCannonColor = cannonCannonColor;
        this.cannonCannonParticleRadius = cannonCannonParticleRadius;
        this.cannonCannonPosition = cannonCannonPosition;
        this.cannonDirectionRandomSpread = cannonDirectionRandomSpread;
        this.cannonParticlesPerSecond = cannonParticlesPerSecond;
        this.cannonVelocity = cannonVelocity;
        this.cannonVelocityRandomSpread = cannonVelocityRandomSpread;
        this.ephemeralPropertyMapperAffectsAgeFeather = null;
        this.ephemeralPropertyMapperAffectsCharacters = null;
        this.ephemeralPropertyMapperAffectsOlderYoungerThan = null;
        this.ephemeralPropertyMapperAffectsParticlesFrom = null;
        this.ephemeralPropertyMapperAffectsSelectionMap = null;
        this.ephemeralPropertyMapperBlueMax = null;
        this.ephemeralPropertyMapperBlueMin = null;
        this.ephemeralPropertyMapperBlueOperator = null;
        this.ephemeralPropertyMapperGreenMax = null;
        this.ephemeralPropertyMapperGreenMin = null;
        this.ephemeralPropertyMapperGreenOperator = null;
        this.ephemeralPropertyMapperMapBlueTo = null;
        this.ephemeralPropertyMapperMapGreenTo = null;
        this.ephemeralPropertyMapperMapRedTo = null;
        this.ephemeralPropertyMapperRedMax = null;
        this.ephemeralPropertyMapperRedMin = null;
        this.ephemeralPropertyMapperRedOperator = null;
        this.ephemeralPropertyMapperUseLayerAsMap = null;
        this.gravityAffectsAgeFeather = gravityAffectsAgeFeather;
        this.gravityAffectsCharacters = gravityAffectsCharacters;
        this.gravityAffectsOlderYoungerThan = gravityAffectsOlderYoungerThan;
        this.gravityAffectsParticlesFrom = gravityAffectsParticlesFrom;
        this.gravityAffectsSelectionMap = gravityAffectsSelectionMap;
        this.gravityGravityDirection = gravityGravityDirection;
        this.gravityGravityForce = gravityGravityForce;
        this.gravityGravityForceRandomSpread = gravityGravityForceRandomSpread;
        this.gridGridColor = gridGridColor;
        this.gridGridHeight = gridGridHeight;
        this.gridGridParticleRadius = gridGridParticleRadius;
        this.gridGridPosition = gridGridPosition;
        this.gridGridWidth = gridGridWidth;
        this.gridParticlesAcross = gridParticlesAcross;
        this.gridParticlesDown = gridParticlesDown;
        this.layerExploderExplodeLayer = layerExploderExplodeLayer;
        this.layerExploderRadiusOfNewParticles = layerExploderRadiusOfNewParticles;
        this.layerExploderVelocityDispersion = layerExploderVelocityDispersion;
        this.layerMapAffectsAgeFeather = layerMapAffectsAgeFeather;
        this.layerMapAffectsCharacters = layerMapAffectsCharacters;
        this.layerMapAffectsOlderYoungerThan = layerMapAffectsOlderYoungerThan;
        this.layerMapAffectsParticlesFrom = layerMapAffectsParticlesFrom;
        this.layerMapAffectsSelectionMap = layerMapAffectsSelectionMap;
        this.layerMapLayerMapLayer = layerMapLayerMapLayer;
        this.layerMapTimeOffset = layerMapTimeOffset;
        this.layerMapTimeOffsetType = layerMapTimeOffsetType;
        this.optionsAutoOrientRotation = optionsAutoOrientRotation;
        this.optionsCannonText = optionsCannonText;
        this.optionsGridText = optionsGridText;
        this.particleExploderAffectsAgeFeather = particleExploderAffectsAgeFeather;
        this.particleExploderAffectsCharacters = particleExploderAffectsCharacters;
        this.particleExploderAffectsOlderYoungerThan = particleExploderAffectsOlderYoungerThan;
        this.particleExploderAffectsParticlesFrom = particleExploderAffectsParticlesFrom;
        this.particleExploderAffectsSelectionMap = particleExploderAffectsSelectionMap;
        this.particleExploderRadiusOfNewParticles = particleExploderRadiusOfNewParticles;
        this.particleExploderVelocityDispersion = particleExploderVelocityDispersion;
        this.persistentPropertyMapperAffectsAgeFeather = null;
        this.persistentPropertyMapperAffectsCharacters = null;
        this.persistentPropertyMapperAffectsOlderYoungerThan = null;
        this.persistentPropertyMapperAffectsParticlesFrom = null;
        this.persistentPropertyMapperAffectsSelectionMap = null;
        this.persistentPropertyMapperBlueMax = null;
        this.persistentPropertyMapperBlueMin = null;
        this.persistentPropertyMapperGreenMax = null;
        this.persistentPropertyMapperGreenMin = null;
        this.persistentPropertyMapperMapBlueTo = null;
        this.persistentPropertyMapperMapGreenTo = null;
        this.persistentPropertyMapperMapRedTo = null;
        this.persistentPropertyMapperRedMax = null;
        this.persistentPropertyMapperRedMin = null;
        this.persistentPropertyMapperUseLayerAsMap = null;
        this.randomSeed = null;
        this.repelAffectsAgeFeather = null;
        this.repelAffectsCharacters = null;
        this.repelAffectsOlderYoungerThan = null;
        this.repelAffectsParticlesFrom = repelAffectsParticlesFrom;
        this.repelAffectsSelectionMap = repelAffectsSelectionMap;
        this.repelRepelForce = repelRepelForce;
        this.repelRepelForceRadius = repelRepelForceRadius;
        this.repelRepellerAgeFeather = repelRepellerAgeFeather;
        this.repelRepellerCharacters = repelRepellerCharacters;
        this.repelRepellerOlderYoungerThan = repelRepellerOlderYoungerThan;
        this.repelRepellerParticlesFrom = repelRepellerParticlesFrom;
        this.repelRepellerSelectionMap = repelRepellerSelectionMap;
        this.wallAffectsAgeFeather = null;
        this.wallAffectsCharacters = null;
        this.wallAffectsOlderYoungerThan = null;
        this.wallAffectsParticlesFrom = null;
        this.wallAffectsSelectionMap = null;
        this.wallWallBoundary = null;
    }

    /**
     * Creates options for `CreateParticlePlaygroundOptions` with positional values.
     */
    public CreateParticlePlaygroundOptions(String optionsCannonText, String optionsGridText, Boolean optionsAutoOrientRotation, Vector2 cannonCannonPosition, Double cannonBarrelRadius, Double cannonParticlesPerSecond, Double cannonBarrelAngle, Double cannonDirectionRandomSpread, Double cannonVelocity, Double cannonVelocityRandomSpread, Color4 cannonCannonColor, Double cannonCannonParticleRadius, Vector2 gridGridPosition, Double gridGridWidth, Double gridGridHeight, Double gridParticlesAcross, Double gridParticlesDown, Color4 gridGridColor, Double gridGridParticleRadius, Integer layerExploderExplodeLayer, Double layerExploderRadiusOfNewParticles, Double layerExploderVelocityDispersion, Double particleExploderRadiusOfNewParticles, Double particleExploderVelocityDispersion, Long particleExploderAffectsParticlesFrom, Integer particleExploderAffectsSelectionMap, String particleExploderAffectsCharacters, Double particleExploderAffectsOlderYoungerThan, Double particleExploderAffectsAgeFeather, Integer layerMapLayerMapLayer, Long layerMapTimeOffsetType, Double layerMapTimeOffset, Long layerMapAffectsParticlesFrom, Integer layerMapAffectsSelectionMap, String layerMapAffectsCharacters, Double layerMapAffectsOlderYoungerThan, Double layerMapAffectsAgeFeather, Double gravityGravityForce, Double gravityGravityForceRandomSpread, Double gravityGravityDirection, Long gravityAffectsParticlesFrom, Integer gravityAffectsSelectionMap, String gravityAffectsCharacters, Double gravityAffectsOlderYoungerThan, Double gravityAffectsAgeFeather, Double repelRepelForce, Double repelRepelForceRadius, Long repelRepellerParticlesFrom, Integer repelRepellerSelectionMap, String repelRepellerCharacters, Double repelRepellerOlderYoungerThan, Double repelRepellerAgeFeather, Long repelAffectsParticlesFrom, Integer repelAffectsSelectionMap, String repelAffectsCharacters) {
        this.cannonBarrelAngle = cannonBarrelAngle;
        this.cannonBarrelRadius = cannonBarrelRadius;
        this.cannonCannonColor = cannonCannonColor;
        this.cannonCannonParticleRadius = cannonCannonParticleRadius;
        this.cannonCannonPosition = cannonCannonPosition;
        this.cannonDirectionRandomSpread = cannonDirectionRandomSpread;
        this.cannonParticlesPerSecond = cannonParticlesPerSecond;
        this.cannonVelocity = cannonVelocity;
        this.cannonVelocityRandomSpread = cannonVelocityRandomSpread;
        this.ephemeralPropertyMapperAffectsAgeFeather = null;
        this.ephemeralPropertyMapperAffectsCharacters = null;
        this.ephemeralPropertyMapperAffectsOlderYoungerThan = null;
        this.ephemeralPropertyMapperAffectsParticlesFrom = null;
        this.ephemeralPropertyMapperAffectsSelectionMap = null;
        this.ephemeralPropertyMapperBlueMax = null;
        this.ephemeralPropertyMapperBlueMin = null;
        this.ephemeralPropertyMapperBlueOperator = null;
        this.ephemeralPropertyMapperGreenMax = null;
        this.ephemeralPropertyMapperGreenMin = null;
        this.ephemeralPropertyMapperGreenOperator = null;
        this.ephemeralPropertyMapperMapBlueTo = null;
        this.ephemeralPropertyMapperMapGreenTo = null;
        this.ephemeralPropertyMapperMapRedTo = null;
        this.ephemeralPropertyMapperRedMax = null;
        this.ephemeralPropertyMapperRedMin = null;
        this.ephemeralPropertyMapperRedOperator = null;
        this.ephemeralPropertyMapperUseLayerAsMap = null;
        this.gravityAffectsAgeFeather = gravityAffectsAgeFeather;
        this.gravityAffectsCharacters = gravityAffectsCharacters;
        this.gravityAffectsOlderYoungerThan = gravityAffectsOlderYoungerThan;
        this.gravityAffectsParticlesFrom = gravityAffectsParticlesFrom;
        this.gravityAffectsSelectionMap = gravityAffectsSelectionMap;
        this.gravityGravityDirection = gravityGravityDirection;
        this.gravityGravityForce = gravityGravityForce;
        this.gravityGravityForceRandomSpread = gravityGravityForceRandomSpread;
        this.gridGridColor = gridGridColor;
        this.gridGridHeight = gridGridHeight;
        this.gridGridParticleRadius = gridGridParticleRadius;
        this.gridGridPosition = gridGridPosition;
        this.gridGridWidth = gridGridWidth;
        this.gridParticlesAcross = gridParticlesAcross;
        this.gridParticlesDown = gridParticlesDown;
        this.layerExploderExplodeLayer = layerExploderExplodeLayer;
        this.layerExploderRadiusOfNewParticles = layerExploderRadiusOfNewParticles;
        this.layerExploderVelocityDispersion = layerExploderVelocityDispersion;
        this.layerMapAffectsAgeFeather = layerMapAffectsAgeFeather;
        this.layerMapAffectsCharacters = layerMapAffectsCharacters;
        this.layerMapAffectsOlderYoungerThan = layerMapAffectsOlderYoungerThan;
        this.layerMapAffectsParticlesFrom = layerMapAffectsParticlesFrom;
        this.layerMapAffectsSelectionMap = layerMapAffectsSelectionMap;
        this.layerMapLayerMapLayer = layerMapLayerMapLayer;
        this.layerMapTimeOffset = layerMapTimeOffset;
        this.layerMapTimeOffsetType = layerMapTimeOffsetType;
        this.optionsAutoOrientRotation = optionsAutoOrientRotation;
        this.optionsCannonText = optionsCannonText;
        this.optionsGridText = optionsGridText;
        this.particleExploderAffectsAgeFeather = particleExploderAffectsAgeFeather;
        this.particleExploderAffectsCharacters = particleExploderAffectsCharacters;
        this.particleExploderAffectsOlderYoungerThan = particleExploderAffectsOlderYoungerThan;
        this.particleExploderAffectsParticlesFrom = particleExploderAffectsParticlesFrom;
        this.particleExploderAffectsSelectionMap = particleExploderAffectsSelectionMap;
        this.particleExploderRadiusOfNewParticles = particleExploderRadiusOfNewParticles;
        this.particleExploderVelocityDispersion = particleExploderVelocityDispersion;
        this.persistentPropertyMapperAffectsAgeFeather = null;
        this.persistentPropertyMapperAffectsCharacters = null;
        this.persistentPropertyMapperAffectsOlderYoungerThan = null;
        this.persistentPropertyMapperAffectsParticlesFrom = null;
        this.persistentPropertyMapperAffectsSelectionMap = null;
        this.persistentPropertyMapperBlueMax = null;
        this.persistentPropertyMapperBlueMin = null;
        this.persistentPropertyMapperGreenMax = null;
        this.persistentPropertyMapperGreenMin = null;
        this.persistentPropertyMapperMapBlueTo = null;
        this.persistentPropertyMapperMapGreenTo = null;
        this.persistentPropertyMapperMapRedTo = null;
        this.persistentPropertyMapperRedMax = null;
        this.persistentPropertyMapperRedMin = null;
        this.persistentPropertyMapperUseLayerAsMap = null;
        this.randomSeed = null;
        this.repelAffectsAgeFeather = null;
        this.repelAffectsCharacters = repelAffectsCharacters;
        this.repelAffectsOlderYoungerThan = null;
        this.repelAffectsParticlesFrom = repelAffectsParticlesFrom;
        this.repelAffectsSelectionMap = repelAffectsSelectionMap;
        this.repelRepelForce = repelRepelForce;
        this.repelRepelForceRadius = repelRepelForceRadius;
        this.repelRepellerAgeFeather = repelRepellerAgeFeather;
        this.repelRepellerCharacters = repelRepellerCharacters;
        this.repelRepellerOlderYoungerThan = repelRepellerOlderYoungerThan;
        this.repelRepellerParticlesFrom = repelRepellerParticlesFrom;
        this.repelRepellerSelectionMap = repelRepellerSelectionMap;
        this.wallAffectsAgeFeather = null;
        this.wallAffectsCharacters = null;
        this.wallAffectsOlderYoungerThan = null;
        this.wallAffectsParticlesFrom = null;
        this.wallAffectsSelectionMap = null;
        this.wallWallBoundary = null;
    }

    /**
     * Creates options for `CreateParticlePlaygroundOptions` with positional values.
     */
    public CreateParticlePlaygroundOptions(String optionsCannonText, String optionsGridText, Boolean optionsAutoOrientRotation, Vector2 cannonCannonPosition, Double cannonBarrelRadius, Double cannonParticlesPerSecond, Double cannonBarrelAngle, Double cannonDirectionRandomSpread, Double cannonVelocity, Double cannonVelocityRandomSpread, Color4 cannonCannonColor, Double cannonCannonParticleRadius, Vector2 gridGridPosition, Double gridGridWidth, Double gridGridHeight, Double gridParticlesAcross, Double gridParticlesDown, Color4 gridGridColor, Double gridGridParticleRadius, Integer layerExploderExplodeLayer, Double layerExploderRadiusOfNewParticles, Double layerExploderVelocityDispersion, Double particleExploderRadiusOfNewParticles, Double particleExploderVelocityDispersion, Long particleExploderAffectsParticlesFrom, Integer particleExploderAffectsSelectionMap, String particleExploderAffectsCharacters, Double particleExploderAffectsOlderYoungerThan, Double particleExploderAffectsAgeFeather, Integer layerMapLayerMapLayer, Long layerMapTimeOffsetType, Double layerMapTimeOffset, Long layerMapAffectsParticlesFrom, Integer layerMapAffectsSelectionMap, String layerMapAffectsCharacters, Double layerMapAffectsOlderYoungerThan, Double layerMapAffectsAgeFeather, Double gravityGravityForce, Double gravityGravityForceRandomSpread, Double gravityGravityDirection, Long gravityAffectsParticlesFrom, Integer gravityAffectsSelectionMap, String gravityAffectsCharacters, Double gravityAffectsOlderYoungerThan, Double gravityAffectsAgeFeather, Double repelRepelForce, Double repelRepelForceRadius, Long repelRepellerParticlesFrom, Integer repelRepellerSelectionMap, String repelRepellerCharacters, Double repelRepellerOlderYoungerThan, Double repelRepellerAgeFeather, Long repelAffectsParticlesFrom, Integer repelAffectsSelectionMap, String repelAffectsCharacters, Double repelAffectsOlderYoungerThan) {
        this.cannonBarrelAngle = cannonBarrelAngle;
        this.cannonBarrelRadius = cannonBarrelRadius;
        this.cannonCannonColor = cannonCannonColor;
        this.cannonCannonParticleRadius = cannonCannonParticleRadius;
        this.cannonCannonPosition = cannonCannonPosition;
        this.cannonDirectionRandomSpread = cannonDirectionRandomSpread;
        this.cannonParticlesPerSecond = cannonParticlesPerSecond;
        this.cannonVelocity = cannonVelocity;
        this.cannonVelocityRandomSpread = cannonVelocityRandomSpread;
        this.ephemeralPropertyMapperAffectsAgeFeather = null;
        this.ephemeralPropertyMapperAffectsCharacters = null;
        this.ephemeralPropertyMapperAffectsOlderYoungerThan = null;
        this.ephemeralPropertyMapperAffectsParticlesFrom = null;
        this.ephemeralPropertyMapperAffectsSelectionMap = null;
        this.ephemeralPropertyMapperBlueMax = null;
        this.ephemeralPropertyMapperBlueMin = null;
        this.ephemeralPropertyMapperBlueOperator = null;
        this.ephemeralPropertyMapperGreenMax = null;
        this.ephemeralPropertyMapperGreenMin = null;
        this.ephemeralPropertyMapperGreenOperator = null;
        this.ephemeralPropertyMapperMapBlueTo = null;
        this.ephemeralPropertyMapperMapGreenTo = null;
        this.ephemeralPropertyMapperMapRedTo = null;
        this.ephemeralPropertyMapperRedMax = null;
        this.ephemeralPropertyMapperRedMin = null;
        this.ephemeralPropertyMapperRedOperator = null;
        this.ephemeralPropertyMapperUseLayerAsMap = null;
        this.gravityAffectsAgeFeather = gravityAffectsAgeFeather;
        this.gravityAffectsCharacters = gravityAffectsCharacters;
        this.gravityAffectsOlderYoungerThan = gravityAffectsOlderYoungerThan;
        this.gravityAffectsParticlesFrom = gravityAffectsParticlesFrom;
        this.gravityAffectsSelectionMap = gravityAffectsSelectionMap;
        this.gravityGravityDirection = gravityGravityDirection;
        this.gravityGravityForce = gravityGravityForce;
        this.gravityGravityForceRandomSpread = gravityGravityForceRandomSpread;
        this.gridGridColor = gridGridColor;
        this.gridGridHeight = gridGridHeight;
        this.gridGridParticleRadius = gridGridParticleRadius;
        this.gridGridPosition = gridGridPosition;
        this.gridGridWidth = gridGridWidth;
        this.gridParticlesAcross = gridParticlesAcross;
        this.gridParticlesDown = gridParticlesDown;
        this.layerExploderExplodeLayer = layerExploderExplodeLayer;
        this.layerExploderRadiusOfNewParticles = layerExploderRadiusOfNewParticles;
        this.layerExploderVelocityDispersion = layerExploderVelocityDispersion;
        this.layerMapAffectsAgeFeather = layerMapAffectsAgeFeather;
        this.layerMapAffectsCharacters = layerMapAffectsCharacters;
        this.layerMapAffectsOlderYoungerThan = layerMapAffectsOlderYoungerThan;
        this.layerMapAffectsParticlesFrom = layerMapAffectsParticlesFrom;
        this.layerMapAffectsSelectionMap = layerMapAffectsSelectionMap;
        this.layerMapLayerMapLayer = layerMapLayerMapLayer;
        this.layerMapTimeOffset = layerMapTimeOffset;
        this.layerMapTimeOffsetType = layerMapTimeOffsetType;
        this.optionsAutoOrientRotation = optionsAutoOrientRotation;
        this.optionsCannonText = optionsCannonText;
        this.optionsGridText = optionsGridText;
        this.particleExploderAffectsAgeFeather = particleExploderAffectsAgeFeather;
        this.particleExploderAffectsCharacters = particleExploderAffectsCharacters;
        this.particleExploderAffectsOlderYoungerThan = particleExploderAffectsOlderYoungerThan;
        this.particleExploderAffectsParticlesFrom = particleExploderAffectsParticlesFrom;
        this.particleExploderAffectsSelectionMap = particleExploderAffectsSelectionMap;
        this.particleExploderRadiusOfNewParticles = particleExploderRadiusOfNewParticles;
        this.particleExploderVelocityDispersion = particleExploderVelocityDispersion;
        this.persistentPropertyMapperAffectsAgeFeather = null;
        this.persistentPropertyMapperAffectsCharacters = null;
        this.persistentPropertyMapperAffectsOlderYoungerThan = null;
        this.persistentPropertyMapperAffectsParticlesFrom = null;
        this.persistentPropertyMapperAffectsSelectionMap = null;
        this.persistentPropertyMapperBlueMax = null;
        this.persistentPropertyMapperBlueMin = null;
        this.persistentPropertyMapperGreenMax = null;
        this.persistentPropertyMapperGreenMin = null;
        this.persistentPropertyMapperMapBlueTo = null;
        this.persistentPropertyMapperMapGreenTo = null;
        this.persistentPropertyMapperMapRedTo = null;
        this.persistentPropertyMapperRedMax = null;
        this.persistentPropertyMapperRedMin = null;
        this.persistentPropertyMapperUseLayerAsMap = null;
        this.randomSeed = null;
        this.repelAffectsAgeFeather = null;
        this.repelAffectsCharacters = repelAffectsCharacters;
        this.repelAffectsOlderYoungerThan = repelAffectsOlderYoungerThan;
        this.repelAffectsParticlesFrom = repelAffectsParticlesFrom;
        this.repelAffectsSelectionMap = repelAffectsSelectionMap;
        this.repelRepelForce = repelRepelForce;
        this.repelRepelForceRadius = repelRepelForceRadius;
        this.repelRepellerAgeFeather = repelRepellerAgeFeather;
        this.repelRepellerCharacters = repelRepellerCharacters;
        this.repelRepellerOlderYoungerThan = repelRepellerOlderYoungerThan;
        this.repelRepellerParticlesFrom = repelRepellerParticlesFrom;
        this.repelRepellerSelectionMap = repelRepellerSelectionMap;
        this.wallAffectsAgeFeather = null;
        this.wallAffectsCharacters = null;
        this.wallAffectsOlderYoungerThan = null;
        this.wallAffectsParticlesFrom = null;
        this.wallAffectsSelectionMap = null;
        this.wallWallBoundary = null;
    }

    /**
     * Creates options for `CreateParticlePlaygroundOptions` with positional values.
     */
    public CreateParticlePlaygroundOptions(String optionsCannonText, String optionsGridText, Boolean optionsAutoOrientRotation, Vector2 cannonCannonPosition, Double cannonBarrelRadius, Double cannonParticlesPerSecond, Double cannonBarrelAngle, Double cannonDirectionRandomSpread, Double cannonVelocity, Double cannonVelocityRandomSpread, Color4 cannonCannonColor, Double cannonCannonParticleRadius, Vector2 gridGridPosition, Double gridGridWidth, Double gridGridHeight, Double gridParticlesAcross, Double gridParticlesDown, Color4 gridGridColor, Double gridGridParticleRadius, Integer layerExploderExplodeLayer, Double layerExploderRadiusOfNewParticles, Double layerExploderVelocityDispersion, Double particleExploderRadiusOfNewParticles, Double particleExploderVelocityDispersion, Long particleExploderAffectsParticlesFrom, Integer particleExploderAffectsSelectionMap, String particleExploderAffectsCharacters, Double particleExploderAffectsOlderYoungerThan, Double particleExploderAffectsAgeFeather, Integer layerMapLayerMapLayer, Long layerMapTimeOffsetType, Double layerMapTimeOffset, Long layerMapAffectsParticlesFrom, Integer layerMapAffectsSelectionMap, String layerMapAffectsCharacters, Double layerMapAffectsOlderYoungerThan, Double layerMapAffectsAgeFeather, Double gravityGravityForce, Double gravityGravityForceRandomSpread, Double gravityGravityDirection, Long gravityAffectsParticlesFrom, Integer gravityAffectsSelectionMap, String gravityAffectsCharacters, Double gravityAffectsOlderYoungerThan, Double gravityAffectsAgeFeather, Double repelRepelForce, Double repelRepelForceRadius, Long repelRepellerParticlesFrom, Integer repelRepellerSelectionMap, String repelRepellerCharacters, Double repelRepellerOlderYoungerThan, Double repelRepellerAgeFeather, Long repelAffectsParticlesFrom, Integer repelAffectsSelectionMap, String repelAffectsCharacters, Double repelAffectsOlderYoungerThan, Double repelAffectsAgeFeather) {
        this.cannonBarrelAngle = cannonBarrelAngle;
        this.cannonBarrelRadius = cannonBarrelRadius;
        this.cannonCannonColor = cannonCannonColor;
        this.cannonCannonParticleRadius = cannonCannonParticleRadius;
        this.cannonCannonPosition = cannonCannonPosition;
        this.cannonDirectionRandomSpread = cannonDirectionRandomSpread;
        this.cannonParticlesPerSecond = cannonParticlesPerSecond;
        this.cannonVelocity = cannonVelocity;
        this.cannonVelocityRandomSpread = cannonVelocityRandomSpread;
        this.ephemeralPropertyMapperAffectsAgeFeather = null;
        this.ephemeralPropertyMapperAffectsCharacters = null;
        this.ephemeralPropertyMapperAffectsOlderYoungerThan = null;
        this.ephemeralPropertyMapperAffectsParticlesFrom = null;
        this.ephemeralPropertyMapperAffectsSelectionMap = null;
        this.ephemeralPropertyMapperBlueMax = null;
        this.ephemeralPropertyMapperBlueMin = null;
        this.ephemeralPropertyMapperBlueOperator = null;
        this.ephemeralPropertyMapperGreenMax = null;
        this.ephemeralPropertyMapperGreenMin = null;
        this.ephemeralPropertyMapperGreenOperator = null;
        this.ephemeralPropertyMapperMapBlueTo = null;
        this.ephemeralPropertyMapperMapGreenTo = null;
        this.ephemeralPropertyMapperMapRedTo = null;
        this.ephemeralPropertyMapperRedMax = null;
        this.ephemeralPropertyMapperRedMin = null;
        this.ephemeralPropertyMapperRedOperator = null;
        this.ephemeralPropertyMapperUseLayerAsMap = null;
        this.gravityAffectsAgeFeather = gravityAffectsAgeFeather;
        this.gravityAffectsCharacters = gravityAffectsCharacters;
        this.gravityAffectsOlderYoungerThan = gravityAffectsOlderYoungerThan;
        this.gravityAffectsParticlesFrom = gravityAffectsParticlesFrom;
        this.gravityAffectsSelectionMap = gravityAffectsSelectionMap;
        this.gravityGravityDirection = gravityGravityDirection;
        this.gravityGravityForce = gravityGravityForce;
        this.gravityGravityForceRandomSpread = gravityGravityForceRandomSpread;
        this.gridGridColor = gridGridColor;
        this.gridGridHeight = gridGridHeight;
        this.gridGridParticleRadius = gridGridParticleRadius;
        this.gridGridPosition = gridGridPosition;
        this.gridGridWidth = gridGridWidth;
        this.gridParticlesAcross = gridParticlesAcross;
        this.gridParticlesDown = gridParticlesDown;
        this.layerExploderExplodeLayer = layerExploderExplodeLayer;
        this.layerExploderRadiusOfNewParticles = layerExploderRadiusOfNewParticles;
        this.layerExploderVelocityDispersion = layerExploderVelocityDispersion;
        this.layerMapAffectsAgeFeather = layerMapAffectsAgeFeather;
        this.layerMapAffectsCharacters = layerMapAffectsCharacters;
        this.layerMapAffectsOlderYoungerThan = layerMapAffectsOlderYoungerThan;
        this.layerMapAffectsParticlesFrom = layerMapAffectsParticlesFrom;
        this.layerMapAffectsSelectionMap = layerMapAffectsSelectionMap;
        this.layerMapLayerMapLayer = layerMapLayerMapLayer;
        this.layerMapTimeOffset = layerMapTimeOffset;
        this.layerMapTimeOffsetType = layerMapTimeOffsetType;
        this.optionsAutoOrientRotation = optionsAutoOrientRotation;
        this.optionsCannonText = optionsCannonText;
        this.optionsGridText = optionsGridText;
        this.particleExploderAffectsAgeFeather = particleExploderAffectsAgeFeather;
        this.particleExploderAffectsCharacters = particleExploderAffectsCharacters;
        this.particleExploderAffectsOlderYoungerThan = particleExploderAffectsOlderYoungerThan;
        this.particleExploderAffectsParticlesFrom = particleExploderAffectsParticlesFrom;
        this.particleExploderAffectsSelectionMap = particleExploderAffectsSelectionMap;
        this.particleExploderRadiusOfNewParticles = particleExploderRadiusOfNewParticles;
        this.particleExploderVelocityDispersion = particleExploderVelocityDispersion;
        this.persistentPropertyMapperAffectsAgeFeather = null;
        this.persistentPropertyMapperAffectsCharacters = null;
        this.persistentPropertyMapperAffectsOlderYoungerThan = null;
        this.persistentPropertyMapperAffectsParticlesFrom = null;
        this.persistentPropertyMapperAffectsSelectionMap = null;
        this.persistentPropertyMapperBlueMax = null;
        this.persistentPropertyMapperBlueMin = null;
        this.persistentPropertyMapperGreenMax = null;
        this.persistentPropertyMapperGreenMin = null;
        this.persistentPropertyMapperMapBlueTo = null;
        this.persistentPropertyMapperMapGreenTo = null;
        this.persistentPropertyMapperMapRedTo = null;
        this.persistentPropertyMapperRedMax = null;
        this.persistentPropertyMapperRedMin = null;
        this.persistentPropertyMapperUseLayerAsMap = null;
        this.randomSeed = null;
        this.repelAffectsAgeFeather = repelAffectsAgeFeather;
        this.repelAffectsCharacters = repelAffectsCharacters;
        this.repelAffectsOlderYoungerThan = repelAffectsOlderYoungerThan;
        this.repelAffectsParticlesFrom = repelAffectsParticlesFrom;
        this.repelAffectsSelectionMap = repelAffectsSelectionMap;
        this.repelRepelForce = repelRepelForce;
        this.repelRepelForceRadius = repelRepelForceRadius;
        this.repelRepellerAgeFeather = repelRepellerAgeFeather;
        this.repelRepellerCharacters = repelRepellerCharacters;
        this.repelRepellerOlderYoungerThan = repelRepellerOlderYoungerThan;
        this.repelRepellerParticlesFrom = repelRepellerParticlesFrom;
        this.repelRepellerSelectionMap = repelRepellerSelectionMap;
        this.wallAffectsAgeFeather = null;
        this.wallAffectsCharacters = null;
        this.wallAffectsOlderYoungerThan = null;
        this.wallAffectsParticlesFrom = null;
        this.wallAffectsSelectionMap = null;
        this.wallWallBoundary = null;
    }

    /**
     * Creates options for `CreateParticlePlaygroundOptions` with positional values.
     */
    public CreateParticlePlaygroundOptions(String optionsCannonText, String optionsGridText, Boolean optionsAutoOrientRotation, Vector2 cannonCannonPosition, Double cannonBarrelRadius, Double cannonParticlesPerSecond, Double cannonBarrelAngle, Double cannonDirectionRandomSpread, Double cannonVelocity, Double cannonVelocityRandomSpread, Color4 cannonCannonColor, Double cannonCannonParticleRadius, Vector2 gridGridPosition, Double gridGridWidth, Double gridGridHeight, Double gridParticlesAcross, Double gridParticlesDown, Color4 gridGridColor, Double gridGridParticleRadius, Integer layerExploderExplodeLayer, Double layerExploderRadiusOfNewParticles, Double layerExploderVelocityDispersion, Double particleExploderRadiusOfNewParticles, Double particleExploderVelocityDispersion, Long particleExploderAffectsParticlesFrom, Integer particleExploderAffectsSelectionMap, String particleExploderAffectsCharacters, Double particleExploderAffectsOlderYoungerThan, Double particleExploderAffectsAgeFeather, Integer layerMapLayerMapLayer, Long layerMapTimeOffsetType, Double layerMapTimeOffset, Long layerMapAffectsParticlesFrom, Integer layerMapAffectsSelectionMap, String layerMapAffectsCharacters, Double layerMapAffectsOlderYoungerThan, Double layerMapAffectsAgeFeather, Double gravityGravityForce, Double gravityGravityForceRandomSpread, Double gravityGravityDirection, Long gravityAffectsParticlesFrom, Integer gravityAffectsSelectionMap, String gravityAffectsCharacters, Double gravityAffectsOlderYoungerThan, Double gravityAffectsAgeFeather, Double repelRepelForce, Double repelRepelForceRadius, Long repelRepellerParticlesFrom, Integer repelRepellerSelectionMap, String repelRepellerCharacters, Double repelRepellerOlderYoungerThan, Double repelRepellerAgeFeather, Long repelAffectsParticlesFrom, Integer repelAffectsSelectionMap, String repelAffectsCharacters, Double repelAffectsOlderYoungerThan, Double repelAffectsAgeFeather, Double wallWallBoundary) {
        this.cannonBarrelAngle = cannonBarrelAngle;
        this.cannonBarrelRadius = cannonBarrelRadius;
        this.cannonCannonColor = cannonCannonColor;
        this.cannonCannonParticleRadius = cannonCannonParticleRadius;
        this.cannonCannonPosition = cannonCannonPosition;
        this.cannonDirectionRandomSpread = cannonDirectionRandomSpread;
        this.cannonParticlesPerSecond = cannonParticlesPerSecond;
        this.cannonVelocity = cannonVelocity;
        this.cannonVelocityRandomSpread = cannonVelocityRandomSpread;
        this.ephemeralPropertyMapperAffectsAgeFeather = null;
        this.ephemeralPropertyMapperAffectsCharacters = null;
        this.ephemeralPropertyMapperAffectsOlderYoungerThan = null;
        this.ephemeralPropertyMapperAffectsParticlesFrom = null;
        this.ephemeralPropertyMapperAffectsSelectionMap = null;
        this.ephemeralPropertyMapperBlueMax = null;
        this.ephemeralPropertyMapperBlueMin = null;
        this.ephemeralPropertyMapperBlueOperator = null;
        this.ephemeralPropertyMapperGreenMax = null;
        this.ephemeralPropertyMapperGreenMin = null;
        this.ephemeralPropertyMapperGreenOperator = null;
        this.ephemeralPropertyMapperMapBlueTo = null;
        this.ephemeralPropertyMapperMapGreenTo = null;
        this.ephemeralPropertyMapperMapRedTo = null;
        this.ephemeralPropertyMapperRedMax = null;
        this.ephemeralPropertyMapperRedMin = null;
        this.ephemeralPropertyMapperRedOperator = null;
        this.ephemeralPropertyMapperUseLayerAsMap = null;
        this.gravityAffectsAgeFeather = gravityAffectsAgeFeather;
        this.gravityAffectsCharacters = gravityAffectsCharacters;
        this.gravityAffectsOlderYoungerThan = gravityAffectsOlderYoungerThan;
        this.gravityAffectsParticlesFrom = gravityAffectsParticlesFrom;
        this.gravityAffectsSelectionMap = gravityAffectsSelectionMap;
        this.gravityGravityDirection = gravityGravityDirection;
        this.gravityGravityForce = gravityGravityForce;
        this.gravityGravityForceRandomSpread = gravityGravityForceRandomSpread;
        this.gridGridColor = gridGridColor;
        this.gridGridHeight = gridGridHeight;
        this.gridGridParticleRadius = gridGridParticleRadius;
        this.gridGridPosition = gridGridPosition;
        this.gridGridWidth = gridGridWidth;
        this.gridParticlesAcross = gridParticlesAcross;
        this.gridParticlesDown = gridParticlesDown;
        this.layerExploderExplodeLayer = layerExploderExplodeLayer;
        this.layerExploderRadiusOfNewParticles = layerExploderRadiusOfNewParticles;
        this.layerExploderVelocityDispersion = layerExploderVelocityDispersion;
        this.layerMapAffectsAgeFeather = layerMapAffectsAgeFeather;
        this.layerMapAffectsCharacters = layerMapAffectsCharacters;
        this.layerMapAffectsOlderYoungerThan = layerMapAffectsOlderYoungerThan;
        this.layerMapAffectsParticlesFrom = layerMapAffectsParticlesFrom;
        this.layerMapAffectsSelectionMap = layerMapAffectsSelectionMap;
        this.layerMapLayerMapLayer = layerMapLayerMapLayer;
        this.layerMapTimeOffset = layerMapTimeOffset;
        this.layerMapTimeOffsetType = layerMapTimeOffsetType;
        this.optionsAutoOrientRotation = optionsAutoOrientRotation;
        this.optionsCannonText = optionsCannonText;
        this.optionsGridText = optionsGridText;
        this.particleExploderAffectsAgeFeather = particleExploderAffectsAgeFeather;
        this.particleExploderAffectsCharacters = particleExploderAffectsCharacters;
        this.particleExploderAffectsOlderYoungerThan = particleExploderAffectsOlderYoungerThan;
        this.particleExploderAffectsParticlesFrom = particleExploderAffectsParticlesFrom;
        this.particleExploderAffectsSelectionMap = particleExploderAffectsSelectionMap;
        this.particleExploderRadiusOfNewParticles = particleExploderRadiusOfNewParticles;
        this.particleExploderVelocityDispersion = particleExploderVelocityDispersion;
        this.persistentPropertyMapperAffectsAgeFeather = null;
        this.persistentPropertyMapperAffectsCharacters = null;
        this.persistentPropertyMapperAffectsOlderYoungerThan = null;
        this.persistentPropertyMapperAffectsParticlesFrom = null;
        this.persistentPropertyMapperAffectsSelectionMap = null;
        this.persistentPropertyMapperBlueMax = null;
        this.persistentPropertyMapperBlueMin = null;
        this.persistentPropertyMapperGreenMax = null;
        this.persistentPropertyMapperGreenMin = null;
        this.persistentPropertyMapperMapBlueTo = null;
        this.persistentPropertyMapperMapGreenTo = null;
        this.persistentPropertyMapperMapRedTo = null;
        this.persistentPropertyMapperRedMax = null;
        this.persistentPropertyMapperRedMin = null;
        this.persistentPropertyMapperUseLayerAsMap = null;
        this.randomSeed = null;
        this.repelAffectsAgeFeather = repelAffectsAgeFeather;
        this.repelAffectsCharacters = repelAffectsCharacters;
        this.repelAffectsOlderYoungerThan = repelAffectsOlderYoungerThan;
        this.repelAffectsParticlesFrom = repelAffectsParticlesFrom;
        this.repelAffectsSelectionMap = repelAffectsSelectionMap;
        this.repelRepelForce = repelRepelForce;
        this.repelRepelForceRadius = repelRepelForceRadius;
        this.repelRepellerAgeFeather = repelRepellerAgeFeather;
        this.repelRepellerCharacters = repelRepellerCharacters;
        this.repelRepellerOlderYoungerThan = repelRepellerOlderYoungerThan;
        this.repelRepellerParticlesFrom = repelRepellerParticlesFrom;
        this.repelRepellerSelectionMap = repelRepellerSelectionMap;
        this.wallAffectsAgeFeather = null;
        this.wallAffectsCharacters = null;
        this.wallAffectsOlderYoungerThan = null;
        this.wallAffectsParticlesFrom = null;
        this.wallAffectsSelectionMap = null;
        this.wallWallBoundary = wallWallBoundary;
    }

    /**
     * Creates options for `CreateParticlePlaygroundOptions` with positional values.
     */
    public CreateParticlePlaygroundOptions(String optionsCannonText, String optionsGridText, Boolean optionsAutoOrientRotation, Vector2 cannonCannonPosition, Double cannonBarrelRadius, Double cannonParticlesPerSecond, Double cannonBarrelAngle, Double cannonDirectionRandomSpread, Double cannonVelocity, Double cannonVelocityRandomSpread, Color4 cannonCannonColor, Double cannonCannonParticleRadius, Vector2 gridGridPosition, Double gridGridWidth, Double gridGridHeight, Double gridParticlesAcross, Double gridParticlesDown, Color4 gridGridColor, Double gridGridParticleRadius, Integer layerExploderExplodeLayer, Double layerExploderRadiusOfNewParticles, Double layerExploderVelocityDispersion, Double particleExploderRadiusOfNewParticles, Double particleExploderVelocityDispersion, Long particleExploderAffectsParticlesFrom, Integer particleExploderAffectsSelectionMap, String particleExploderAffectsCharacters, Double particleExploderAffectsOlderYoungerThan, Double particleExploderAffectsAgeFeather, Integer layerMapLayerMapLayer, Long layerMapTimeOffsetType, Double layerMapTimeOffset, Long layerMapAffectsParticlesFrom, Integer layerMapAffectsSelectionMap, String layerMapAffectsCharacters, Double layerMapAffectsOlderYoungerThan, Double layerMapAffectsAgeFeather, Double gravityGravityForce, Double gravityGravityForceRandomSpread, Double gravityGravityDirection, Long gravityAffectsParticlesFrom, Integer gravityAffectsSelectionMap, String gravityAffectsCharacters, Double gravityAffectsOlderYoungerThan, Double gravityAffectsAgeFeather, Double repelRepelForce, Double repelRepelForceRadius, Long repelRepellerParticlesFrom, Integer repelRepellerSelectionMap, String repelRepellerCharacters, Double repelRepellerOlderYoungerThan, Double repelRepellerAgeFeather, Long repelAffectsParticlesFrom, Integer repelAffectsSelectionMap, String repelAffectsCharacters, Double repelAffectsOlderYoungerThan, Double repelAffectsAgeFeather, Double wallWallBoundary, Long wallAffectsParticlesFrom) {
        this.cannonBarrelAngle = cannonBarrelAngle;
        this.cannonBarrelRadius = cannonBarrelRadius;
        this.cannonCannonColor = cannonCannonColor;
        this.cannonCannonParticleRadius = cannonCannonParticleRadius;
        this.cannonCannonPosition = cannonCannonPosition;
        this.cannonDirectionRandomSpread = cannonDirectionRandomSpread;
        this.cannonParticlesPerSecond = cannonParticlesPerSecond;
        this.cannonVelocity = cannonVelocity;
        this.cannonVelocityRandomSpread = cannonVelocityRandomSpread;
        this.ephemeralPropertyMapperAffectsAgeFeather = null;
        this.ephemeralPropertyMapperAffectsCharacters = null;
        this.ephemeralPropertyMapperAffectsOlderYoungerThan = null;
        this.ephemeralPropertyMapperAffectsParticlesFrom = null;
        this.ephemeralPropertyMapperAffectsSelectionMap = null;
        this.ephemeralPropertyMapperBlueMax = null;
        this.ephemeralPropertyMapperBlueMin = null;
        this.ephemeralPropertyMapperBlueOperator = null;
        this.ephemeralPropertyMapperGreenMax = null;
        this.ephemeralPropertyMapperGreenMin = null;
        this.ephemeralPropertyMapperGreenOperator = null;
        this.ephemeralPropertyMapperMapBlueTo = null;
        this.ephemeralPropertyMapperMapGreenTo = null;
        this.ephemeralPropertyMapperMapRedTo = null;
        this.ephemeralPropertyMapperRedMax = null;
        this.ephemeralPropertyMapperRedMin = null;
        this.ephemeralPropertyMapperRedOperator = null;
        this.ephemeralPropertyMapperUseLayerAsMap = null;
        this.gravityAffectsAgeFeather = gravityAffectsAgeFeather;
        this.gravityAffectsCharacters = gravityAffectsCharacters;
        this.gravityAffectsOlderYoungerThan = gravityAffectsOlderYoungerThan;
        this.gravityAffectsParticlesFrom = gravityAffectsParticlesFrom;
        this.gravityAffectsSelectionMap = gravityAffectsSelectionMap;
        this.gravityGravityDirection = gravityGravityDirection;
        this.gravityGravityForce = gravityGravityForce;
        this.gravityGravityForceRandomSpread = gravityGravityForceRandomSpread;
        this.gridGridColor = gridGridColor;
        this.gridGridHeight = gridGridHeight;
        this.gridGridParticleRadius = gridGridParticleRadius;
        this.gridGridPosition = gridGridPosition;
        this.gridGridWidth = gridGridWidth;
        this.gridParticlesAcross = gridParticlesAcross;
        this.gridParticlesDown = gridParticlesDown;
        this.layerExploderExplodeLayer = layerExploderExplodeLayer;
        this.layerExploderRadiusOfNewParticles = layerExploderRadiusOfNewParticles;
        this.layerExploderVelocityDispersion = layerExploderVelocityDispersion;
        this.layerMapAffectsAgeFeather = layerMapAffectsAgeFeather;
        this.layerMapAffectsCharacters = layerMapAffectsCharacters;
        this.layerMapAffectsOlderYoungerThan = layerMapAffectsOlderYoungerThan;
        this.layerMapAffectsParticlesFrom = layerMapAffectsParticlesFrom;
        this.layerMapAffectsSelectionMap = layerMapAffectsSelectionMap;
        this.layerMapLayerMapLayer = layerMapLayerMapLayer;
        this.layerMapTimeOffset = layerMapTimeOffset;
        this.layerMapTimeOffsetType = layerMapTimeOffsetType;
        this.optionsAutoOrientRotation = optionsAutoOrientRotation;
        this.optionsCannonText = optionsCannonText;
        this.optionsGridText = optionsGridText;
        this.particleExploderAffectsAgeFeather = particleExploderAffectsAgeFeather;
        this.particleExploderAffectsCharacters = particleExploderAffectsCharacters;
        this.particleExploderAffectsOlderYoungerThan = particleExploderAffectsOlderYoungerThan;
        this.particleExploderAffectsParticlesFrom = particleExploderAffectsParticlesFrom;
        this.particleExploderAffectsSelectionMap = particleExploderAffectsSelectionMap;
        this.particleExploderRadiusOfNewParticles = particleExploderRadiusOfNewParticles;
        this.particleExploderVelocityDispersion = particleExploderVelocityDispersion;
        this.persistentPropertyMapperAffectsAgeFeather = null;
        this.persistentPropertyMapperAffectsCharacters = null;
        this.persistentPropertyMapperAffectsOlderYoungerThan = null;
        this.persistentPropertyMapperAffectsParticlesFrom = null;
        this.persistentPropertyMapperAffectsSelectionMap = null;
        this.persistentPropertyMapperBlueMax = null;
        this.persistentPropertyMapperBlueMin = null;
        this.persistentPropertyMapperGreenMax = null;
        this.persistentPropertyMapperGreenMin = null;
        this.persistentPropertyMapperMapBlueTo = null;
        this.persistentPropertyMapperMapGreenTo = null;
        this.persistentPropertyMapperMapRedTo = null;
        this.persistentPropertyMapperRedMax = null;
        this.persistentPropertyMapperRedMin = null;
        this.persistentPropertyMapperUseLayerAsMap = null;
        this.randomSeed = null;
        this.repelAffectsAgeFeather = repelAffectsAgeFeather;
        this.repelAffectsCharacters = repelAffectsCharacters;
        this.repelAffectsOlderYoungerThan = repelAffectsOlderYoungerThan;
        this.repelAffectsParticlesFrom = repelAffectsParticlesFrom;
        this.repelAffectsSelectionMap = repelAffectsSelectionMap;
        this.repelRepelForce = repelRepelForce;
        this.repelRepelForceRadius = repelRepelForceRadius;
        this.repelRepellerAgeFeather = repelRepellerAgeFeather;
        this.repelRepellerCharacters = repelRepellerCharacters;
        this.repelRepellerOlderYoungerThan = repelRepellerOlderYoungerThan;
        this.repelRepellerParticlesFrom = repelRepellerParticlesFrom;
        this.repelRepellerSelectionMap = repelRepellerSelectionMap;
        this.wallAffectsAgeFeather = null;
        this.wallAffectsCharacters = null;
        this.wallAffectsOlderYoungerThan = null;
        this.wallAffectsParticlesFrom = wallAffectsParticlesFrom;
        this.wallAffectsSelectionMap = null;
        this.wallWallBoundary = wallWallBoundary;
    }

    /**
     * Creates options for `CreateParticlePlaygroundOptions` with positional values.
     */
    public CreateParticlePlaygroundOptions(String optionsCannonText, String optionsGridText, Boolean optionsAutoOrientRotation, Vector2 cannonCannonPosition, Double cannonBarrelRadius, Double cannonParticlesPerSecond, Double cannonBarrelAngle, Double cannonDirectionRandomSpread, Double cannonVelocity, Double cannonVelocityRandomSpread, Color4 cannonCannonColor, Double cannonCannonParticleRadius, Vector2 gridGridPosition, Double gridGridWidth, Double gridGridHeight, Double gridParticlesAcross, Double gridParticlesDown, Color4 gridGridColor, Double gridGridParticleRadius, Integer layerExploderExplodeLayer, Double layerExploderRadiusOfNewParticles, Double layerExploderVelocityDispersion, Double particleExploderRadiusOfNewParticles, Double particleExploderVelocityDispersion, Long particleExploderAffectsParticlesFrom, Integer particleExploderAffectsSelectionMap, String particleExploderAffectsCharacters, Double particleExploderAffectsOlderYoungerThan, Double particleExploderAffectsAgeFeather, Integer layerMapLayerMapLayer, Long layerMapTimeOffsetType, Double layerMapTimeOffset, Long layerMapAffectsParticlesFrom, Integer layerMapAffectsSelectionMap, String layerMapAffectsCharacters, Double layerMapAffectsOlderYoungerThan, Double layerMapAffectsAgeFeather, Double gravityGravityForce, Double gravityGravityForceRandomSpread, Double gravityGravityDirection, Long gravityAffectsParticlesFrom, Integer gravityAffectsSelectionMap, String gravityAffectsCharacters, Double gravityAffectsOlderYoungerThan, Double gravityAffectsAgeFeather, Double repelRepelForce, Double repelRepelForceRadius, Long repelRepellerParticlesFrom, Integer repelRepellerSelectionMap, String repelRepellerCharacters, Double repelRepellerOlderYoungerThan, Double repelRepellerAgeFeather, Long repelAffectsParticlesFrom, Integer repelAffectsSelectionMap, String repelAffectsCharacters, Double repelAffectsOlderYoungerThan, Double repelAffectsAgeFeather, Double wallWallBoundary, Long wallAffectsParticlesFrom, Integer wallAffectsSelectionMap) {
        this.cannonBarrelAngle = cannonBarrelAngle;
        this.cannonBarrelRadius = cannonBarrelRadius;
        this.cannonCannonColor = cannonCannonColor;
        this.cannonCannonParticleRadius = cannonCannonParticleRadius;
        this.cannonCannonPosition = cannonCannonPosition;
        this.cannonDirectionRandomSpread = cannonDirectionRandomSpread;
        this.cannonParticlesPerSecond = cannonParticlesPerSecond;
        this.cannonVelocity = cannonVelocity;
        this.cannonVelocityRandomSpread = cannonVelocityRandomSpread;
        this.ephemeralPropertyMapperAffectsAgeFeather = null;
        this.ephemeralPropertyMapperAffectsCharacters = null;
        this.ephemeralPropertyMapperAffectsOlderYoungerThan = null;
        this.ephemeralPropertyMapperAffectsParticlesFrom = null;
        this.ephemeralPropertyMapperAffectsSelectionMap = null;
        this.ephemeralPropertyMapperBlueMax = null;
        this.ephemeralPropertyMapperBlueMin = null;
        this.ephemeralPropertyMapperBlueOperator = null;
        this.ephemeralPropertyMapperGreenMax = null;
        this.ephemeralPropertyMapperGreenMin = null;
        this.ephemeralPropertyMapperGreenOperator = null;
        this.ephemeralPropertyMapperMapBlueTo = null;
        this.ephemeralPropertyMapperMapGreenTo = null;
        this.ephemeralPropertyMapperMapRedTo = null;
        this.ephemeralPropertyMapperRedMax = null;
        this.ephemeralPropertyMapperRedMin = null;
        this.ephemeralPropertyMapperRedOperator = null;
        this.ephemeralPropertyMapperUseLayerAsMap = null;
        this.gravityAffectsAgeFeather = gravityAffectsAgeFeather;
        this.gravityAffectsCharacters = gravityAffectsCharacters;
        this.gravityAffectsOlderYoungerThan = gravityAffectsOlderYoungerThan;
        this.gravityAffectsParticlesFrom = gravityAffectsParticlesFrom;
        this.gravityAffectsSelectionMap = gravityAffectsSelectionMap;
        this.gravityGravityDirection = gravityGravityDirection;
        this.gravityGravityForce = gravityGravityForce;
        this.gravityGravityForceRandomSpread = gravityGravityForceRandomSpread;
        this.gridGridColor = gridGridColor;
        this.gridGridHeight = gridGridHeight;
        this.gridGridParticleRadius = gridGridParticleRadius;
        this.gridGridPosition = gridGridPosition;
        this.gridGridWidth = gridGridWidth;
        this.gridParticlesAcross = gridParticlesAcross;
        this.gridParticlesDown = gridParticlesDown;
        this.layerExploderExplodeLayer = layerExploderExplodeLayer;
        this.layerExploderRadiusOfNewParticles = layerExploderRadiusOfNewParticles;
        this.layerExploderVelocityDispersion = layerExploderVelocityDispersion;
        this.layerMapAffectsAgeFeather = layerMapAffectsAgeFeather;
        this.layerMapAffectsCharacters = layerMapAffectsCharacters;
        this.layerMapAffectsOlderYoungerThan = layerMapAffectsOlderYoungerThan;
        this.layerMapAffectsParticlesFrom = layerMapAffectsParticlesFrom;
        this.layerMapAffectsSelectionMap = layerMapAffectsSelectionMap;
        this.layerMapLayerMapLayer = layerMapLayerMapLayer;
        this.layerMapTimeOffset = layerMapTimeOffset;
        this.layerMapTimeOffsetType = layerMapTimeOffsetType;
        this.optionsAutoOrientRotation = optionsAutoOrientRotation;
        this.optionsCannonText = optionsCannonText;
        this.optionsGridText = optionsGridText;
        this.particleExploderAffectsAgeFeather = particleExploderAffectsAgeFeather;
        this.particleExploderAffectsCharacters = particleExploderAffectsCharacters;
        this.particleExploderAffectsOlderYoungerThan = particleExploderAffectsOlderYoungerThan;
        this.particleExploderAffectsParticlesFrom = particleExploderAffectsParticlesFrom;
        this.particleExploderAffectsSelectionMap = particleExploderAffectsSelectionMap;
        this.particleExploderRadiusOfNewParticles = particleExploderRadiusOfNewParticles;
        this.particleExploderVelocityDispersion = particleExploderVelocityDispersion;
        this.persistentPropertyMapperAffectsAgeFeather = null;
        this.persistentPropertyMapperAffectsCharacters = null;
        this.persistentPropertyMapperAffectsOlderYoungerThan = null;
        this.persistentPropertyMapperAffectsParticlesFrom = null;
        this.persistentPropertyMapperAffectsSelectionMap = null;
        this.persistentPropertyMapperBlueMax = null;
        this.persistentPropertyMapperBlueMin = null;
        this.persistentPropertyMapperGreenMax = null;
        this.persistentPropertyMapperGreenMin = null;
        this.persistentPropertyMapperMapBlueTo = null;
        this.persistentPropertyMapperMapGreenTo = null;
        this.persistentPropertyMapperMapRedTo = null;
        this.persistentPropertyMapperRedMax = null;
        this.persistentPropertyMapperRedMin = null;
        this.persistentPropertyMapperUseLayerAsMap = null;
        this.randomSeed = null;
        this.repelAffectsAgeFeather = repelAffectsAgeFeather;
        this.repelAffectsCharacters = repelAffectsCharacters;
        this.repelAffectsOlderYoungerThan = repelAffectsOlderYoungerThan;
        this.repelAffectsParticlesFrom = repelAffectsParticlesFrom;
        this.repelAffectsSelectionMap = repelAffectsSelectionMap;
        this.repelRepelForce = repelRepelForce;
        this.repelRepelForceRadius = repelRepelForceRadius;
        this.repelRepellerAgeFeather = repelRepellerAgeFeather;
        this.repelRepellerCharacters = repelRepellerCharacters;
        this.repelRepellerOlderYoungerThan = repelRepellerOlderYoungerThan;
        this.repelRepellerParticlesFrom = repelRepellerParticlesFrom;
        this.repelRepellerSelectionMap = repelRepellerSelectionMap;
        this.wallAffectsAgeFeather = null;
        this.wallAffectsCharacters = null;
        this.wallAffectsOlderYoungerThan = null;
        this.wallAffectsParticlesFrom = wallAffectsParticlesFrom;
        this.wallAffectsSelectionMap = wallAffectsSelectionMap;
        this.wallWallBoundary = wallWallBoundary;
    }

    /**
     * Creates options for `CreateParticlePlaygroundOptions` with positional values.
     */
    public CreateParticlePlaygroundOptions(String optionsCannonText, String optionsGridText, Boolean optionsAutoOrientRotation, Vector2 cannonCannonPosition, Double cannonBarrelRadius, Double cannonParticlesPerSecond, Double cannonBarrelAngle, Double cannonDirectionRandomSpread, Double cannonVelocity, Double cannonVelocityRandomSpread, Color4 cannonCannonColor, Double cannonCannonParticleRadius, Vector2 gridGridPosition, Double gridGridWidth, Double gridGridHeight, Double gridParticlesAcross, Double gridParticlesDown, Color4 gridGridColor, Double gridGridParticleRadius, Integer layerExploderExplodeLayer, Double layerExploderRadiusOfNewParticles, Double layerExploderVelocityDispersion, Double particleExploderRadiusOfNewParticles, Double particleExploderVelocityDispersion, Long particleExploderAffectsParticlesFrom, Integer particleExploderAffectsSelectionMap, String particleExploderAffectsCharacters, Double particleExploderAffectsOlderYoungerThan, Double particleExploderAffectsAgeFeather, Integer layerMapLayerMapLayer, Long layerMapTimeOffsetType, Double layerMapTimeOffset, Long layerMapAffectsParticlesFrom, Integer layerMapAffectsSelectionMap, String layerMapAffectsCharacters, Double layerMapAffectsOlderYoungerThan, Double layerMapAffectsAgeFeather, Double gravityGravityForce, Double gravityGravityForceRandomSpread, Double gravityGravityDirection, Long gravityAffectsParticlesFrom, Integer gravityAffectsSelectionMap, String gravityAffectsCharacters, Double gravityAffectsOlderYoungerThan, Double gravityAffectsAgeFeather, Double repelRepelForce, Double repelRepelForceRadius, Long repelRepellerParticlesFrom, Integer repelRepellerSelectionMap, String repelRepellerCharacters, Double repelRepellerOlderYoungerThan, Double repelRepellerAgeFeather, Long repelAffectsParticlesFrom, Integer repelAffectsSelectionMap, String repelAffectsCharacters, Double repelAffectsOlderYoungerThan, Double repelAffectsAgeFeather, Double wallWallBoundary, Long wallAffectsParticlesFrom, Integer wallAffectsSelectionMap, String wallAffectsCharacters) {
        this.cannonBarrelAngle = cannonBarrelAngle;
        this.cannonBarrelRadius = cannonBarrelRadius;
        this.cannonCannonColor = cannonCannonColor;
        this.cannonCannonParticleRadius = cannonCannonParticleRadius;
        this.cannonCannonPosition = cannonCannonPosition;
        this.cannonDirectionRandomSpread = cannonDirectionRandomSpread;
        this.cannonParticlesPerSecond = cannonParticlesPerSecond;
        this.cannonVelocity = cannonVelocity;
        this.cannonVelocityRandomSpread = cannonVelocityRandomSpread;
        this.ephemeralPropertyMapperAffectsAgeFeather = null;
        this.ephemeralPropertyMapperAffectsCharacters = null;
        this.ephemeralPropertyMapperAffectsOlderYoungerThan = null;
        this.ephemeralPropertyMapperAffectsParticlesFrom = null;
        this.ephemeralPropertyMapperAffectsSelectionMap = null;
        this.ephemeralPropertyMapperBlueMax = null;
        this.ephemeralPropertyMapperBlueMin = null;
        this.ephemeralPropertyMapperBlueOperator = null;
        this.ephemeralPropertyMapperGreenMax = null;
        this.ephemeralPropertyMapperGreenMin = null;
        this.ephemeralPropertyMapperGreenOperator = null;
        this.ephemeralPropertyMapperMapBlueTo = null;
        this.ephemeralPropertyMapperMapGreenTo = null;
        this.ephemeralPropertyMapperMapRedTo = null;
        this.ephemeralPropertyMapperRedMax = null;
        this.ephemeralPropertyMapperRedMin = null;
        this.ephemeralPropertyMapperRedOperator = null;
        this.ephemeralPropertyMapperUseLayerAsMap = null;
        this.gravityAffectsAgeFeather = gravityAffectsAgeFeather;
        this.gravityAffectsCharacters = gravityAffectsCharacters;
        this.gravityAffectsOlderYoungerThan = gravityAffectsOlderYoungerThan;
        this.gravityAffectsParticlesFrom = gravityAffectsParticlesFrom;
        this.gravityAffectsSelectionMap = gravityAffectsSelectionMap;
        this.gravityGravityDirection = gravityGravityDirection;
        this.gravityGravityForce = gravityGravityForce;
        this.gravityGravityForceRandomSpread = gravityGravityForceRandomSpread;
        this.gridGridColor = gridGridColor;
        this.gridGridHeight = gridGridHeight;
        this.gridGridParticleRadius = gridGridParticleRadius;
        this.gridGridPosition = gridGridPosition;
        this.gridGridWidth = gridGridWidth;
        this.gridParticlesAcross = gridParticlesAcross;
        this.gridParticlesDown = gridParticlesDown;
        this.layerExploderExplodeLayer = layerExploderExplodeLayer;
        this.layerExploderRadiusOfNewParticles = layerExploderRadiusOfNewParticles;
        this.layerExploderVelocityDispersion = layerExploderVelocityDispersion;
        this.layerMapAffectsAgeFeather = layerMapAffectsAgeFeather;
        this.layerMapAffectsCharacters = layerMapAffectsCharacters;
        this.layerMapAffectsOlderYoungerThan = layerMapAffectsOlderYoungerThan;
        this.layerMapAffectsParticlesFrom = layerMapAffectsParticlesFrom;
        this.layerMapAffectsSelectionMap = layerMapAffectsSelectionMap;
        this.layerMapLayerMapLayer = layerMapLayerMapLayer;
        this.layerMapTimeOffset = layerMapTimeOffset;
        this.layerMapTimeOffsetType = layerMapTimeOffsetType;
        this.optionsAutoOrientRotation = optionsAutoOrientRotation;
        this.optionsCannonText = optionsCannonText;
        this.optionsGridText = optionsGridText;
        this.particleExploderAffectsAgeFeather = particleExploderAffectsAgeFeather;
        this.particleExploderAffectsCharacters = particleExploderAffectsCharacters;
        this.particleExploderAffectsOlderYoungerThan = particleExploderAffectsOlderYoungerThan;
        this.particleExploderAffectsParticlesFrom = particleExploderAffectsParticlesFrom;
        this.particleExploderAffectsSelectionMap = particleExploderAffectsSelectionMap;
        this.particleExploderRadiusOfNewParticles = particleExploderRadiusOfNewParticles;
        this.particleExploderVelocityDispersion = particleExploderVelocityDispersion;
        this.persistentPropertyMapperAffectsAgeFeather = null;
        this.persistentPropertyMapperAffectsCharacters = null;
        this.persistentPropertyMapperAffectsOlderYoungerThan = null;
        this.persistentPropertyMapperAffectsParticlesFrom = null;
        this.persistentPropertyMapperAffectsSelectionMap = null;
        this.persistentPropertyMapperBlueMax = null;
        this.persistentPropertyMapperBlueMin = null;
        this.persistentPropertyMapperGreenMax = null;
        this.persistentPropertyMapperGreenMin = null;
        this.persistentPropertyMapperMapBlueTo = null;
        this.persistentPropertyMapperMapGreenTo = null;
        this.persistentPropertyMapperMapRedTo = null;
        this.persistentPropertyMapperRedMax = null;
        this.persistentPropertyMapperRedMin = null;
        this.persistentPropertyMapperUseLayerAsMap = null;
        this.randomSeed = null;
        this.repelAffectsAgeFeather = repelAffectsAgeFeather;
        this.repelAffectsCharacters = repelAffectsCharacters;
        this.repelAffectsOlderYoungerThan = repelAffectsOlderYoungerThan;
        this.repelAffectsParticlesFrom = repelAffectsParticlesFrom;
        this.repelAffectsSelectionMap = repelAffectsSelectionMap;
        this.repelRepelForce = repelRepelForce;
        this.repelRepelForceRadius = repelRepelForceRadius;
        this.repelRepellerAgeFeather = repelRepellerAgeFeather;
        this.repelRepellerCharacters = repelRepellerCharacters;
        this.repelRepellerOlderYoungerThan = repelRepellerOlderYoungerThan;
        this.repelRepellerParticlesFrom = repelRepellerParticlesFrom;
        this.repelRepellerSelectionMap = repelRepellerSelectionMap;
        this.wallAffectsAgeFeather = null;
        this.wallAffectsCharacters = wallAffectsCharacters;
        this.wallAffectsOlderYoungerThan = null;
        this.wallAffectsParticlesFrom = wallAffectsParticlesFrom;
        this.wallAffectsSelectionMap = wallAffectsSelectionMap;
        this.wallWallBoundary = wallWallBoundary;
    }

    /**
     * Creates options for `CreateParticlePlaygroundOptions` with positional values.
     */
    public CreateParticlePlaygroundOptions(String optionsCannonText, String optionsGridText, Boolean optionsAutoOrientRotation, Vector2 cannonCannonPosition, Double cannonBarrelRadius, Double cannonParticlesPerSecond, Double cannonBarrelAngle, Double cannonDirectionRandomSpread, Double cannonVelocity, Double cannonVelocityRandomSpread, Color4 cannonCannonColor, Double cannonCannonParticleRadius, Vector2 gridGridPosition, Double gridGridWidth, Double gridGridHeight, Double gridParticlesAcross, Double gridParticlesDown, Color4 gridGridColor, Double gridGridParticleRadius, Integer layerExploderExplodeLayer, Double layerExploderRadiusOfNewParticles, Double layerExploderVelocityDispersion, Double particleExploderRadiusOfNewParticles, Double particleExploderVelocityDispersion, Long particleExploderAffectsParticlesFrom, Integer particleExploderAffectsSelectionMap, String particleExploderAffectsCharacters, Double particleExploderAffectsOlderYoungerThan, Double particleExploderAffectsAgeFeather, Integer layerMapLayerMapLayer, Long layerMapTimeOffsetType, Double layerMapTimeOffset, Long layerMapAffectsParticlesFrom, Integer layerMapAffectsSelectionMap, String layerMapAffectsCharacters, Double layerMapAffectsOlderYoungerThan, Double layerMapAffectsAgeFeather, Double gravityGravityForce, Double gravityGravityForceRandomSpread, Double gravityGravityDirection, Long gravityAffectsParticlesFrom, Integer gravityAffectsSelectionMap, String gravityAffectsCharacters, Double gravityAffectsOlderYoungerThan, Double gravityAffectsAgeFeather, Double repelRepelForce, Double repelRepelForceRadius, Long repelRepellerParticlesFrom, Integer repelRepellerSelectionMap, String repelRepellerCharacters, Double repelRepellerOlderYoungerThan, Double repelRepellerAgeFeather, Long repelAffectsParticlesFrom, Integer repelAffectsSelectionMap, String repelAffectsCharacters, Double repelAffectsOlderYoungerThan, Double repelAffectsAgeFeather, Double wallWallBoundary, Long wallAffectsParticlesFrom, Integer wallAffectsSelectionMap, String wallAffectsCharacters, Double wallAffectsOlderYoungerThan) {
        this.cannonBarrelAngle = cannonBarrelAngle;
        this.cannonBarrelRadius = cannonBarrelRadius;
        this.cannonCannonColor = cannonCannonColor;
        this.cannonCannonParticleRadius = cannonCannonParticleRadius;
        this.cannonCannonPosition = cannonCannonPosition;
        this.cannonDirectionRandomSpread = cannonDirectionRandomSpread;
        this.cannonParticlesPerSecond = cannonParticlesPerSecond;
        this.cannonVelocity = cannonVelocity;
        this.cannonVelocityRandomSpread = cannonVelocityRandomSpread;
        this.ephemeralPropertyMapperAffectsAgeFeather = null;
        this.ephemeralPropertyMapperAffectsCharacters = null;
        this.ephemeralPropertyMapperAffectsOlderYoungerThan = null;
        this.ephemeralPropertyMapperAffectsParticlesFrom = null;
        this.ephemeralPropertyMapperAffectsSelectionMap = null;
        this.ephemeralPropertyMapperBlueMax = null;
        this.ephemeralPropertyMapperBlueMin = null;
        this.ephemeralPropertyMapperBlueOperator = null;
        this.ephemeralPropertyMapperGreenMax = null;
        this.ephemeralPropertyMapperGreenMin = null;
        this.ephemeralPropertyMapperGreenOperator = null;
        this.ephemeralPropertyMapperMapBlueTo = null;
        this.ephemeralPropertyMapperMapGreenTo = null;
        this.ephemeralPropertyMapperMapRedTo = null;
        this.ephemeralPropertyMapperRedMax = null;
        this.ephemeralPropertyMapperRedMin = null;
        this.ephemeralPropertyMapperRedOperator = null;
        this.ephemeralPropertyMapperUseLayerAsMap = null;
        this.gravityAffectsAgeFeather = gravityAffectsAgeFeather;
        this.gravityAffectsCharacters = gravityAffectsCharacters;
        this.gravityAffectsOlderYoungerThan = gravityAffectsOlderYoungerThan;
        this.gravityAffectsParticlesFrom = gravityAffectsParticlesFrom;
        this.gravityAffectsSelectionMap = gravityAffectsSelectionMap;
        this.gravityGravityDirection = gravityGravityDirection;
        this.gravityGravityForce = gravityGravityForce;
        this.gravityGravityForceRandomSpread = gravityGravityForceRandomSpread;
        this.gridGridColor = gridGridColor;
        this.gridGridHeight = gridGridHeight;
        this.gridGridParticleRadius = gridGridParticleRadius;
        this.gridGridPosition = gridGridPosition;
        this.gridGridWidth = gridGridWidth;
        this.gridParticlesAcross = gridParticlesAcross;
        this.gridParticlesDown = gridParticlesDown;
        this.layerExploderExplodeLayer = layerExploderExplodeLayer;
        this.layerExploderRadiusOfNewParticles = layerExploderRadiusOfNewParticles;
        this.layerExploderVelocityDispersion = layerExploderVelocityDispersion;
        this.layerMapAffectsAgeFeather = layerMapAffectsAgeFeather;
        this.layerMapAffectsCharacters = layerMapAffectsCharacters;
        this.layerMapAffectsOlderYoungerThan = layerMapAffectsOlderYoungerThan;
        this.layerMapAffectsParticlesFrom = layerMapAffectsParticlesFrom;
        this.layerMapAffectsSelectionMap = layerMapAffectsSelectionMap;
        this.layerMapLayerMapLayer = layerMapLayerMapLayer;
        this.layerMapTimeOffset = layerMapTimeOffset;
        this.layerMapTimeOffsetType = layerMapTimeOffsetType;
        this.optionsAutoOrientRotation = optionsAutoOrientRotation;
        this.optionsCannonText = optionsCannonText;
        this.optionsGridText = optionsGridText;
        this.particleExploderAffectsAgeFeather = particleExploderAffectsAgeFeather;
        this.particleExploderAffectsCharacters = particleExploderAffectsCharacters;
        this.particleExploderAffectsOlderYoungerThan = particleExploderAffectsOlderYoungerThan;
        this.particleExploderAffectsParticlesFrom = particleExploderAffectsParticlesFrom;
        this.particleExploderAffectsSelectionMap = particleExploderAffectsSelectionMap;
        this.particleExploderRadiusOfNewParticles = particleExploderRadiusOfNewParticles;
        this.particleExploderVelocityDispersion = particleExploderVelocityDispersion;
        this.persistentPropertyMapperAffectsAgeFeather = null;
        this.persistentPropertyMapperAffectsCharacters = null;
        this.persistentPropertyMapperAffectsOlderYoungerThan = null;
        this.persistentPropertyMapperAffectsParticlesFrom = null;
        this.persistentPropertyMapperAffectsSelectionMap = null;
        this.persistentPropertyMapperBlueMax = null;
        this.persistentPropertyMapperBlueMin = null;
        this.persistentPropertyMapperGreenMax = null;
        this.persistentPropertyMapperGreenMin = null;
        this.persistentPropertyMapperMapBlueTo = null;
        this.persistentPropertyMapperMapGreenTo = null;
        this.persistentPropertyMapperMapRedTo = null;
        this.persistentPropertyMapperRedMax = null;
        this.persistentPropertyMapperRedMin = null;
        this.persistentPropertyMapperUseLayerAsMap = null;
        this.randomSeed = null;
        this.repelAffectsAgeFeather = repelAffectsAgeFeather;
        this.repelAffectsCharacters = repelAffectsCharacters;
        this.repelAffectsOlderYoungerThan = repelAffectsOlderYoungerThan;
        this.repelAffectsParticlesFrom = repelAffectsParticlesFrom;
        this.repelAffectsSelectionMap = repelAffectsSelectionMap;
        this.repelRepelForce = repelRepelForce;
        this.repelRepelForceRadius = repelRepelForceRadius;
        this.repelRepellerAgeFeather = repelRepellerAgeFeather;
        this.repelRepellerCharacters = repelRepellerCharacters;
        this.repelRepellerOlderYoungerThan = repelRepellerOlderYoungerThan;
        this.repelRepellerParticlesFrom = repelRepellerParticlesFrom;
        this.repelRepellerSelectionMap = repelRepellerSelectionMap;
        this.wallAffectsAgeFeather = null;
        this.wallAffectsCharacters = wallAffectsCharacters;
        this.wallAffectsOlderYoungerThan = wallAffectsOlderYoungerThan;
        this.wallAffectsParticlesFrom = wallAffectsParticlesFrom;
        this.wallAffectsSelectionMap = wallAffectsSelectionMap;
        this.wallWallBoundary = wallWallBoundary;
    }

    /**
     * Creates options for `CreateParticlePlaygroundOptions` with positional values.
     */
    public CreateParticlePlaygroundOptions(String optionsCannonText, String optionsGridText, Boolean optionsAutoOrientRotation, Vector2 cannonCannonPosition, Double cannonBarrelRadius, Double cannonParticlesPerSecond, Double cannonBarrelAngle, Double cannonDirectionRandomSpread, Double cannonVelocity, Double cannonVelocityRandomSpread, Color4 cannonCannonColor, Double cannonCannonParticleRadius, Vector2 gridGridPosition, Double gridGridWidth, Double gridGridHeight, Double gridParticlesAcross, Double gridParticlesDown, Color4 gridGridColor, Double gridGridParticleRadius, Integer layerExploderExplodeLayer, Double layerExploderRadiusOfNewParticles, Double layerExploderVelocityDispersion, Double particleExploderRadiusOfNewParticles, Double particleExploderVelocityDispersion, Long particleExploderAffectsParticlesFrom, Integer particleExploderAffectsSelectionMap, String particleExploderAffectsCharacters, Double particleExploderAffectsOlderYoungerThan, Double particleExploderAffectsAgeFeather, Integer layerMapLayerMapLayer, Long layerMapTimeOffsetType, Double layerMapTimeOffset, Long layerMapAffectsParticlesFrom, Integer layerMapAffectsSelectionMap, String layerMapAffectsCharacters, Double layerMapAffectsOlderYoungerThan, Double layerMapAffectsAgeFeather, Double gravityGravityForce, Double gravityGravityForceRandomSpread, Double gravityGravityDirection, Long gravityAffectsParticlesFrom, Integer gravityAffectsSelectionMap, String gravityAffectsCharacters, Double gravityAffectsOlderYoungerThan, Double gravityAffectsAgeFeather, Double repelRepelForce, Double repelRepelForceRadius, Long repelRepellerParticlesFrom, Integer repelRepellerSelectionMap, String repelRepellerCharacters, Double repelRepellerOlderYoungerThan, Double repelRepellerAgeFeather, Long repelAffectsParticlesFrom, Integer repelAffectsSelectionMap, String repelAffectsCharacters, Double repelAffectsOlderYoungerThan, Double repelAffectsAgeFeather, Double wallWallBoundary, Long wallAffectsParticlesFrom, Integer wallAffectsSelectionMap, String wallAffectsCharacters, Double wallAffectsOlderYoungerThan, Double wallAffectsAgeFeather) {
        this.cannonBarrelAngle = cannonBarrelAngle;
        this.cannonBarrelRadius = cannonBarrelRadius;
        this.cannonCannonColor = cannonCannonColor;
        this.cannonCannonParticleRadius = cannonCannonParticleRadius;
        this.cannonCannonPosition = cannonCannonPosition;
        this.cannonDirectionRandomSpread = cannonDirectionRandomSpread;
        this.cannonParticlesPerSecond = cannonParticlesPerSecond;
        this.cannonVelocity = cannonVelocity;
        this.cannonVelocityRandomSpread = cannonVelocityRandomSpread;
        this.ephemeralPropertyMapperAffectsAgeFeather = null;
        this.ephemeralPropertyMapperAffectsCharacters = null;
        this.ephemeralPropertyMapperAffectsOlderYoungerThan = null;
        this.ephemeralPropertyMapperAffectsParticlesFrom = null;
        this.ephemeralPropertyMapperAffectsSelectionMap = null;
        this.ephemeralPropertyMapperBlueMax = null;
        this.ephemeralPropertyMapperBlueMin = null;
        this.ephemeralPropertyMapperBlueOperator = null;
        this.ephemeralPropertyMapperGreenMax = null;
        this.ephemeralPropertyMapperGreenMin = null;
        this.ephemeralPropertyMapperGreenOperator = null;
        this.ephemeralPropertyMapperMapBlueTo = null;
        this.ephemeralPropertyMapperMapGreenTo = null;
        this.ephemeralPropertyMapperMapRedTo = null;
        this.ephemeralPropertyMapperRedMax = null;
        this.ephemeralPropertyMapperRedMin = null;
        this.ephemeralPropertyMapperRedOperator = null;
        this.ephemeralPropertyMapperUseLayerAsMap = null;
        this.gravityAffectsAgeFeather = gravityAffectsAgeFeather;
        this.gravityAffectsCharacters = gravityAffectsCharacters;
        this.gravityAffectsOlderYoungerThan = gravityAffectsOlderYoungerThan;
        this.gravityAffectsParticlesFrom = gravityAffectsParticlesFrom;
        this.gravityAffectsSelectionMap = gravityAffectsSelectionMap;
        this.gravityGravityDirection = gravityGravityDirection;
        this.gravityGravityForce = gravityGravityForce;
        this.gravityGravityForceRandomSpread = gravityGravityForceRandomSpread;
        this.gridGridColor = gridGridColor;
        this.gridGridHeight = gridGridHeight;
        this.gridGridParticleRadius = gridGridParticleRadius;
        this.gridGridPosition = gridGridPosition;
        this.gridGridWidth = gridGridWidth;
        this.gridParticlesAcross = gridParticlesAcross;
        this.gridParticlesDown = gridParticlesDown;
        this.layerExploderExplodeLayer = layerExploderExplodeLayer;
        this.layerExploderRadiusOfNewParticles = layerExploderRadiusOfNewParticles;
        this.layerExploderVelocityDispersion = layerExploderVelocityDispersion;
        this.layerMapAffectsAgeFeather = layerMapAffectsAgeFeather;
        this.layerMapAffectsCharacters = layerMapAffectsCharacters;
        this.layerMapAffectsOlderYoungerThan = layerMapAffectsOlderYoungerThan;
        this.layerMapAffectsParticlesFrom = layerMapAffectsParticlesFrom;
        this.layerMapAffectsSelectionMap = layerMapAffectsSelectionMap;
        this.layerMapLayerMapLayer = layerMapLayerMapLayer;
        this.layerMapTimeOffset = layerMapTimeOffset;
        this.layerMapTimeOffsetType = layerMapTimeOffsetType;
        this.optionsAutoOrientRotation = optionsAutoOrientRotation;
        this.optionsCannonText = optionsCannonText;
        this.optionsGridText = optionsGridText;
        this.particleExploderAffectsAgeFeather = particleExploderAffectsAgeFeather;
        this.particleExploderAffectsCharacters = particleExploderAffectsCharacters;
        this.particleExploderAffectsOlderYoungerThan = particleExploderAffectsOlderYoungerThan;
        this.particleExploderAffectsParticlesFrom = particleExploderAffectsParticlesFrom;
        this.particleExploderAffectsSelectionMap = particleExploderAffectsSelectionMap;
        this.particleExploderRadiusOfNewParticles = particleExploderRadiusOfNewParticles;
        this.particleExploderVelocityDispersion = particleExploderVelocityDispersion;
        this.persistentPropertyMapperAffectsAgeFeather = null;
        this.persistentPropertyMapperAffectsCharacters = null;
        this.persistentPropertyMapperAffectsOlderYoungerThan = null;
        this.persistentPropertyMapperAffectsParticlesFrom = null;
        this.persistentPropertyMapperAffectsSelectionMap = null;
        this.persistentPropertyMapperBlueMax = null;
        this.persistentPropertyMapperBlueMin = null;
        this.persistentPropertyMapperGreenMax = null;
        this.persistentPropertyMapperGreenMin = null;
        this.persistentPropertyMapperMapBlueTo = null;
        this.persistentPropertyMapperMapGreenTo = null;
        this.persistentPropertyMapperMapRedTo = null;
        this.persistentPropertyMapperRedMax = null;
        this.persistentPropertyMapperRedMin = null;
        this.persistentPropertyMapperUseLayerAsMap = null;
        this.randomSeed = null;
        this.repelAffectsAgeFeather = repelAffectsAgeFeather;
        this.repelAffectsCharacters = repelAffectsCharacters;
        this.repelAffectsOlderYoungerThan = repelAffectsOlderYoungerThan;
        this.repelAffectsParticlesFrom = repelAffectsParticlesFrom;
        this.repelAffectsSelectionMap = repelAffectsSelectionMap;
        this.repelRepelForce = repelRepelForce;
        this.repelRepelForceRadius = repelRepelForceRadius;
        this.repelRepellerAgeFeather = repelRepellerAgeFeather;
        this.repelRepellerCharacters = repelRepellerCharacters;
        this.repelRepellerOlderYoungerThan = repelRepellerOlderYoungerThan;
        this.repelRepellerParticlesFrom = repelRepellerParticlesFrom;
        this.repelRepellerSelectionMap = repelRepellerSelectionMap;
        this.wallAffectsAgeFeather = wallAffectsAgeFeather;
        this.wallAffectsCharacters = wallAffectsCharacters;
        this.wallAffectsOlderYoungerThan = wallAffectsOlderYoungerThan;
        this.wallAffectsParticlesFrom = wallAffectsParticlesFrom;
        this.wallAffectsSelectionMap = wallAffectsSelectionMap;
        this.wallWallBoundary = wallWallBoundary;
    }

    /**
     * Creates options for `CreateParticlePlaygroundOptions` with positional values.
     */
    public CreateParticlePlaygroundOptions(String optionsCannonText, String optionsGridText, Boolean optionsAutoOrientRotation, Vector2 cannonCannonPosition, Double cannonBarrelRadius, Double cannonParticlesPerSecond, Double cannonBarrelAngle, Double cannonDirectionRandomSpread, Double cannonVelocity, Double cannonVelocityRandomSpread, Color4 cannonCannonColor, Double cannonCannonParticleRadius, Vector2 gridGridPosition, Double gridGridWidth, Double gridGridHeight, Double gridParticlesAcross, Double gridParticlesDown, Color4 gridGridColor, Double gridGridParticleRadius, Integer layerExploderExplodeLayer, Double layerExploderRadiusOfNewParticles, Double layerExploderVelocityDispersion, Double particleExploderRadiusOfNewParticles, Double particleExploderVelocityDispersion, Long particleExploderAffectsParticlesFrom, Integer particleExploderAffectsSelectionMap, String particleExploderAffectsCharacters, Double particleExploderAffectsOlderYoungerThan, Double particleExploderAffectsAgeFeather, Integer layerMapLayerMapLayer, Long layerMapTimeOffsetType, Double layerMapTimeOffset, Long layerMapAffectsParticlesFrom, Integer layerMapAffectsSelectionMap, String layerMapAffectsCharacters, Double layerMapAffectsOlderYoungerThan, Double layerMapAffectsAgeFeather, Double gravityGravityForce, Double gravityGravityForceRandomSpread, Double gravityGravityDirection, Long gravityAffectsParticlesFrom, Integer gravityAffectsSelectionMap, String gravityAffectsCharacters, Double gravityAffectsOlderYoungerThan, Double gravityAffectsAgeFeather, Double repelRepelForce, Double repelRepelForceRadius, Long repelRepellerParticlesFrom, Integer repelRepellerSelectionMap, String repelRepellerCharacters, Double repelRepellerOlderYoungerThan, Double repelRepellerAgeFeather, Long repelAffectsParticlesFrom, Integer repelAffectsSelectionMap, String repelAffectsCharacters, Double repelAffectsOlderYoungerThan, Double repelAffectsAgeFeather, Double wallWallBoundary, Long wallAffectsParticlesFrom, Integer wallAffectsSelectionMap, String wallAffectsCharacters, Double wallAffectsOlderYoungerThan, Double wallAffectsAgeFeather, Integer persistentPropertyMapperUseLayerAsMap) {
        this.cannonBarrelAngle = cannonBarrelAngle;
        this.cannonBarrelRadius = cannonBarrelRadius;
        this.cannonCannonColor = cannonCannonColor;
        this.cannonCannonParticleRadius = cannonCannonParticleRadius;
        this.cannonCannonPosition = cannonCannonPosition;
        this.cannonDirectionRandomSpread = cannonDirectionRandomSpread;
        this.cannonParticlesPerSecond = cannonParticlesPerSecond;
        this.cannonVelocity = cannonVelocity;
        this.cannonVelocityRandomSpread = cannonVelocityRandomSpread;
        this.ephemeralPropertyMapperAffectsAgeFeather = null;
        this.ephemeralPropertyMapperAffectsCharacters = null;
        this.ephemeralPropertyMapperAffectsOlderYoungerThan = null;
        this.ephemeralPropertyMapperAffectsParticlesFrom = null;
        this.ephemeralPropertyMapperAffectsSelectionMap = null;
        this.ephemeralPropertyMapperBlueMax = null;
        this.ephemeralPropertyMapperBlueMin = null;
        this.ephemeralPropertyMapperBlueOperator = null;
        this.ephemeralPropertyMapperGreenMax = null;
        this.ephemeralPropertyMapperGreenMin = null;
        this.ephemeralPropertyMapperGreenOperator = null;
        this.ephemeralPropertyMapperMapBlueTo = null;
        this.ephemeralPropertyMapperMapGreenTo = null;
        this.ephemeralPropertyMapperMapRedTo = null;
        this.ephemeralPropertyMapperRedMax = null;
        this.ephemeralPropertyMapperRedMin = null;
        this.ephemeralPropertyMapperRedOperator = null;
        this.ephemeralPropertyMapperUseLayerAsMap = null;
        this.gravityAffectsAgeFeather = gravityAffectsAgeFeather;
        this.gravityAffectsCharacters = gravityAffectsCharacters;
        this.gravityAffectsOlderYoungerThan = gravityAffectsOlderYoungerThan;
        this.gravityAffectsParticlesFrom = gravityAffectsParticlesFrom;
        this.gravityAffectsSelectionMap = gravityAffectsSelectionMap;
        this.gravityGravityDirection = gravityGravityDirection;
        this.gravityGravityForce = gravityGravityForce;
        this.gravityGravityForceRandomSpread = gravityGravityForceRandomSpread;
        this.gridGridColor = gridGridColor;
        this.gridGridHeight = gridGridHeight;
        this.gridGridParticleRadius = gridGridParticleRadius;
        this.gridGridPosition = gridGridPosition;
        this.gridGridWidth = gridGridWidth;
        this.gridParticlesAcross = gridParticlesAcross;
        this.gridParticlesDown = gridParticlesDown;
        this.layerExploderExplodeLayer = layerExploderExplodeLayer;
        this.layerExploderRadiusOfNewParticles = layerExploderRadiusOfNewParticles;
        this.layerExploderVelocityDispersion = layerExploderVelocityDispersion;
        this.layerMapAffectsAgeFeather = layerMapAffectsAgeFeather;
        this.layerMapAffectsCharacters = layerMapAffectsCharacters;
        this.layerMapAffectsOlderYoungerThan = layerMapAffectsOlderYoungerThan;
        this.layerMapAffectsParticlesFrom = layerMapAffectsParticlesFrom;
        this.layerMapAffectsSelectionMap = layerMapAffectsSelectionMap;
        this.layerMapLayerMapLayer = layerMapLayerMapLayer;
        this.layerMapTimeOffset = layerMapTimeOffset;
        this.layerMapTimeOffsetType = layerMapTimeOffsetType;
        this.optionsAutoOrientRotation = optionsAutoOrientRotation;
        this.optionsCannonText = optionsCannonText;
        this.optionsGridText = optionsGridText;
        this.particleExploderAffectsAgeFeather = particleExploderAffectsAgeFeather;
        this.particleExploderAffectsCharacters = particleExploderAffectsCharacters;
        this.particleExploderAffectsOlderYoungerThan = particleExploderAffectsOlderYoungerThan;
        this.particleExploderAffectsParticlesFrom = particleExploderAffectsParticlesFrom;
        this.particleExploderAffectsSelectionMap = particleExploderAffectsSelectionMap;
        this.particleExploderRadiusOfNewParticles = particleExploderRadiusOfNewParticles;
        this.particleExploderVelocityDispersion = particleExploderVelocityDispersion;
        this.persistentPropertyMapperAffectsAgeFeather = null;
        this.persistentPropertyMapperAffectsCharacters = null;
        this.persistentPropertyMapperAffectsOlderYoungerThan = null;
        this.persistentPropertyMapperAffectsParticlesFrom = null;
        this.persistentPropertyMapperAffectsSelectionMap = null;
        this.persistentPropertyMapperBlueMax = null;
        this.persistentPropertyMapperBlueMin = null;
        this.persistentPropertyMapperGreenMax = null;
        this.persistentPropertyMapperGreenMin = null;
        this.persistentPropertyMapperMapBlueTo = null;
        this.persistentPropertyMapperMapGreenTo = null;
        this.persistentPropertyMapperMapRedTo = null;
        this.persistentPropertyMapperRedMax = null;
        this.persistentPropertyMapperRedMin = null;
        this.persistentPropertyMapperUseLayerAsMap = persistentPropertyMapperUseLayerAsMap;
        this.randomSeed = null;
        this.repelAffectsAgeFeather = repelAffectsAgeFeather;
        this.repelAffectsCharacters = repelAffectsCharacters;
        this.repelAffectsOlderYoungerThan = repelAffectsOlderYoungerThan;
        this.repelAffectsParticlesFrom = repelAffectsParticlesFrom;
        this.repelAffectsSelectionMap = repelAffectsSelectionMap;
        this.repelRepelForce = repelRepelForce;
        this.repelRepelForceRadius = repelRepelForceRadius;
        this.repelRepellerAgeFeather = repelRepellerAgeFeather;
        this.repelRepellerCharacters = repelRepellerCharacters;
        this.repelRepellerOlderYoungerThan = repelRepellerOlderYoungerThan;
        this.repelRepellerParticlesFrom = repelRepellerParticlesFrom;
        this.repelRepellerSelectionMap = repelRepellerSelectionMap;
        this.wallAffectsAgeFeather = wallAffectsAgeFeather;
        this.wallAffectsCharacters = wallAffectsCharacters;
        this.wallAffectsOlderYoungerThan = wallAffectsOlderYoungerThan;
        this.wallAffectsParticlesFrom = wallAffectsParticlesFrom;
        this.wallAffectsSelectionMap = wallAffectsSelectionMap;
        this.wallWallBoundary = wallWallBoundary;
    }

    /**
     * Creates options for `CreateParticlePlaygroundOptions` with positional values.
     */
    public CreateParticlePlaygroundOptions(String optionsCannonText, String optionsGridText, Boolean optionsAutoOrientRotation, Vector2 cannonCannonPosition, Double cannonBarrelRadius, Double cannonParticlesPerSecond, Double cannonBarrelAngle, Double cannonDirectionRandomSpread, Double cannonVelocity, Double cannonVelocityRandomSpread, Color4 cannonCannonColor, Double cannonCannonParticleRadius, Vector2 gridGridPosition, Double gridGridWidth, Double gridGridHeight, Double gridParticlesAcross, Double gridParticlesDown, Color4 gridGridColor, Double gridGridParticleRadius, Integer layerExploderExplodeLayer, Double layerExploderRadiusOfNewParticles, Double layerExploderVelocityDispersion, Double particleExploderRadiusOfNewParticles, Double particleExploderVelocityDispersion, Long particleExploderAffectsParticlesFrom, Integer particleExploderAffectsSelectionMap, String particleExploderAffectsCharacters, Double particleExploderAffectsOlderYoungerThan, Double particleExploderAffectsAgeFeather, Integer layerMapLayerMapLayer, Long layerMapTimeOffsetType, Double layerMapTimeOffset, Long layerMapAffectsParticlesFrom, Integer layerMapAffectsSelectionMap, String layerMapAffectsCharacters, Double layerMapAffectsOlderYoungerThan, Double layerMapAffectsAgeFeather, Double gravityGravityForce, Double gravityGravityForceRandomSpread, Double gravityGravityDirection, Long gravityAffectsParticlesFrom, Integer gravityAffectsSelectionMap, String gravityAffectsCharacters, Double gravityAffectsOlderYoungerThan, Double gravityAffectsAgeFeather, Double repelRepelForce, Double repelRepelForceRadius, Long repelRepellerParticlesFrom, Integer repelRepellerSelectionMap, String repelRepellerCharacters, Double repelRepellerOlderYoungerThan, Double repelRepellerAgeFeather, Long repelAffectsParticlesFrom, Integer repelAffectsSelectionMap, String repelAffectsCharacters, Double repelAffectsOlderYoungerThan, Double repelAffectsAgeFeather, Double wallWallBoundary, Long wallAffectsParticlesFrom, Integer wallAffectsSelectionMap, String wallAffectsCharacters, Double wallAffectsOlderYoungerThan, Double wallAffectsAgeFeather, Integer persistentPropertyMapperUseLayerAsMap, Long persistentPropertyMapperMapRedTo) {
        this.cannonBarrelAngle = cannonBarrelAngle;
        this.cannonBarrelRadius = cannonBarrelRadius;
        this.cannonCannonColor = cannonCannonColor;
        this.cannonCannonParticleRadius = cannonCannonParticleRadius;
        this.cannonCannonPosition = cannonCannonPosition;
        this.cannonDirectionRandomSpread = cannonDirectionRandomSpread;
        this.cannonParticlesPerSecond = cannonParticlesPerSecond;
        this.cannonVelocity = cannonVelocity;
        this.cannonVelocityRandomSpread = cannonVelocityRandomSpread;
        this.ephemeralPropertyMapperAffectsAgeFeather = null;
        this.ephemeralPropertyMapperAffectsCharacters = null;
        this.ephemeralPropertyMapperAffectsOlderYoungerThan = null;
        this.ephemeralPropertyMapperAffectsParticlesFrom = null;
        this.ephemeralPropertyMapperAffectsSelectionMap = null;
        this.ephemeralPropertyMapperBlueMax = null;
        this.ephemeralPropertyMapperBlueMin = null;
        this.ephemeralPropertyMapperBlueOperator = null;
        this.ephemeralPropertyMapperGreenMax = null;
        this.ephemeralPropertyMapperGreenMin = null;
        this.ephemeralPropertyMapperGreenOperator = null;
        this.ephemeralPropertyMapperMapBlueTo = null;
        this.ephemeralPropertyMapperMapGreenTo = null;
        this.ephemeralPropertyMapperMapRedTo = null;
        this.ephemeralPropertyMapperRedMax = null;
        this.ephemeralPropertyMapperRedMin = null;
        this.ephemeralPropertyMapperRedOperator = null;
        this.ephemeralPropertyMapperUseLayerAsMap = null;
        this.gravityAffectsAgeFeather = gravityAffectsAgeFeather;
        this.gravityAffectsCharacters = gravityAffectsCharacters;
        this.gravityAffectsOlderYoungerThan = gravityAffectsOlderYoungerThan;
        this.gravityAffectsParticlesFrom = gravityAffectsParticlesFrom;
        this.gravityAffectsSelectionMap = gravityAffectsSelectionMap;
        this.gravityGravityDirection = gravityGravityDirection;
        this.gravityGravityForce = gravityGravityForce;
        this.gravityGravityForceRandomSpread = gravityGravityForceRandomSpread;
        this.gridGridColor = gridGridColor;
        this.gridGridHeight = gridGridHeight;
        this.gridGridParticleRadius = gridGridParticleRadius;
        this.gridGridPosition = gridGridPosition;
        this.gridGridWidth = gridGridWidth;
        this.gridParticlesAcross = gridParticlesAcross;
        this.gridParticlesDown = gridParticlesDown;
        this.layerExploderExplodeLayer = layerExploderExplodeLayer;
        this.layerExploderRadiusOfNewParticles = layerExploderRadiusOfNewParticles;
        this.layerExploderVelocityDispersion = layerExploderVelocityDispersion;
        this.layerMapAffectsAgeFeather = layerMapAffectsAgeFeather;
        this.layerMapAffectsCharacters = layerMapAffectsCharacters;
        this.layerMapAffectsOlderYoungerThan = layerMapAffectsOlderYoungerThan;
        this.layerMapAffectsParticlesFrom = layerMapAffectsParticlesFrom;
        this.layerMapAffectsSelectionMap = layerMapAffectsSelectionMap;
        this.layerMapLayerMapLayer = layerMapLayerMapLayer;
        this.layerMapTimeOffset = layerMapTimeOffset;
        this.layerMapTimeOffsetType = layerMapTimeOffsetType;
        this.optionsAutoOrientRotation = optionsAutoOrientRotation;
        this.optionsCannonText = optionsCannonText;
        this.optionsGridText = optionsGridText;
        this.particleExploderAffectsAgeFeather = particleExploderAffectsAgeFeather;
        this.particleExploderAffectsCharacters = particleExploderAffectsCharacters;
        this.particleExploderAffectsOlderYoungerThan = particleExploderAffectsOlderYoungerThan;
        this.particleExploderAffectsParticlesFrom = particleExploderAffectsParticlesFrom;
        this.particleExploderAffectsSelectionMap = particleExploderAffectsSelectionMap;
        this.particleExploderRadiusOfNewParticles = particleExploderRadiusOfNewParticles;
        this.particleExploderVelocityDispersion = particleExploderVelocityDispersion;
        this.persistentPropertyMapperAffectsAgeFeather = null;
        this.persistentPropertyMapperAffectsCharacters = null;
        this.persistentPropertyMapperAffectsOlderYoungerThan = null;
        this.persistentPropertyMapperAffectsParticlesFrom = null;
        this.persistentPropertyMapperAffectsSelectionMap = null;
        this.persistentPropertyMapperBlueMax = null;
        this.persistentPropertyMapperBlueMin = null;
        this.persistentPropertyMapperGreenMax = null;
        this.persistentPropertyMapperGreenMin = null;
        this.persistentPropertyMapperMapBlueTo = null;
        this.persistentPropertyMapperMapGreenTo = null;
        this.persistentPropertyMapperMapRedTo = persistentPropertyMapperMapRedTo;
        this.persistentPropertyMapperRedMax = null;
        this.persistentPropertyMapperRedMin = null;
        this.persistentPropertyMapperUseLayerAsMap = persistentPropertyMapperUseLayerAsMap;
        this.randomSeed = null;
        this.repelAffectsAgeFeather = repelAffectsAgeFeather;
        this.repelAffectsCharacters = repelAffectsCharacters;
        this.repelAffectsOlderYoungerThan = repelAffectsOlderYoungerThan;
        this.repelAffectsParticlesFrom = repelAffectsParticlesFrom;
        this.repelAffectsSelectionMap = repelAffectsSelectionMap;
        this.repelRepelForce = repelRepelForce;
        this.repelRepelForceRadius = repelRepelForceRadius;
        this.repelRepellerAgeFeather = repelRepellerAgeFeather;
        this.repelRepellerCharacters = repelRepellerCharacters;
        this.repelRepellerOlderYoungerThan = repelRepellerOlderYoungerThan;
        this.repelRepellerParticlesFrom = repelRepellerParticlesFrom;
        this.repelRepellerSelectionMap = repelRepellerSelectionMap;
        this.wallAffectsAgeFeather = wallAffectsAgeFeather;
        this.wallAffectsCharacters = wallAffectsCharacters;
        this.wallAffectsOlderYoungerThan = wallAffectsOlderYoungerThan;
        this.wallAffectsParticlesFrom = wallAffectsParticlesFrom;
        this.wallAffectsSelectionMap = wallAffectsSelectionMap;
        this.wallWallBoundary = wallWallBoundary;
    }

    /**
     * Creates options for `CreateParticlePlaygroundOptions` with positional values.
     */
    public CreateParticlePlaygroundOptions(String optionsCannonText, String optionsGridText, Boolean optionsAutoOrientRotation, Vector2 cannonCannonPosition, Double cannonBarrelRadius, Double cannonParticlesPerSecond, Double cannonBarrelAngle, Double cannonDirectionRandomSpread, Double cannonVelocity, Double cannonVelocityRandomSpread, Color4 cannonCannonColor, Double cannonCannonParticleRadius, Vector2 gridGridPosition, Double gridGridWidth, Double gridGridHeight, Double gridParticlesAcross, Double gridParticlesDown, Color4 gridGridColor, Double gridGridParticleRadius, Integer layerExploderExplodeLayer, Double layerExploderRadiusOfNewParticles, Double layerExploderVelocityDispersion, Double particleExploderRadiusOfNewParticles, Double particleExploderVelocityDispersion, Long particleExploderAffectsParticlesFrom, Integer particleExploderAffectsSelectionMap, String particleExploderAffectsCharacters, Double particleExploderAffectsOlderYoungerThan, Double particleExploderAffectsAgeFeather, Integer layerMapLayerMapLayer, Long layerMapTimeOffsetType, Double layerMapTimeOffset, Long layerMapAffectsParticlesFrom, Integer layerMapAffectsSelectionMap, String layerMapAffectsCharacters, Double layerMapAffectsOlderYoungerThan, Double layerMapAffectsAgeFeather, Double gravityGravityForce, Double gravityGravityForceRandomSpread, Double gravityGravityDirection, Long gravityAffectsParticlesFrom, Integer gravityAffectsSelectionMap, String gravityAffectsCharacters, Double gravityAffectsOlderYoungerThan, Double gravityAffectsAgeFeather, Double repelRepelForce, Double repelRepelForceRadius, Long repelRepellerParticlesFrom, Integer repelRepellerSelectionMap, String repelRepellerCharacters, Double repelRepellerOlderYoungerThan, Double repelRepellerAgeFeather, Long repelAffectsParticlesFrom, Integer repelAffectsSelectionMap, String repelAffectsCharacters, Double repelAffectsOlderYoungerThan, Double repelAffectsAgeFeather, Double wallWallBoundary, Long wallAffectsParticlesFrom, Integer wallAffectsSelectionMap, String wallAffectsCharacters, Double wallAffectsOlderYoungerThan, Double wallAffectsAgeFeather, Integer persistentPropertyMapperUseLayerAsMap, Long persistentPropertyMapperMapRedTo, Double persistentPropertyMapperRedMin) {
        this.cannonBarrelAngle = cannonBarrelAngle;
        this.cannonBarrelRadius = cannonBarrelRadius;
        this.cannonCannonColor = cannonCannonColor;
        this.cannonCannonParticleRadius = cannonCannonParticleRadius;
        this.cannonCannonPosition = cannonCannonPosition;
        this.cannonDirectionRandomSpread = cannonDirectionRandomSpread;
        this.cannonParticlesPerSecond = cannonParticlesPerSecond;
        this.cannonVelocity = cannonVelocity;
        this.cannonVelocityRandomSpread = cannonVelocityRandomSpread;
        this.ephemeralPropertyMapperAffectsAgeFeather = null;
        this.ephemeralPropertyMapperAffectsCharacters = null;
        this.ephemeralPropertyMapperAffectsOlderYoungerThan = null;
        this.ephemeralPropertyMapperAffectsParticlesFrom = null;
        this.ephemeralPropertyMapperAffectsSelectionMap = null;
        this.ephemeralPropertyMapperBlueMax = null;
        this.ephemeralPropertyMapperBlueMin = null;
        this.ephemeralPropertyMapperBlueOperator = null;
        this.ephemeralPropertyMapperGreenMax = null;
        this.ephemeralPropertyMapperGreenMin = null;
        this.ephemeralPropertyMapperGreenOperator = null;
        this.ephemeralPropertyMapperMapBlueTo = null;
        this.ephemeralPropertyMapperMapGreenTo = null;
        this.ephemeralPropertyMapperMapRedTo = null;
        this.ephemeralPropertyMapperRedMax = null;
        this.ephemeralPropertyMapperRedMin = null;
        this.ephemeralPropertyMapperRedOperator = null;
        this.ephemeralPropertyMapperUseLayerAsMap = null;
        this.gravityAffectsAgeFeather = gravityAffectsAgeFeather;
        this.gravityAffectsCharacters = gravityAffectsCharacters;
        this.gravityAffectsOlderYoungerThan = gravityAffectsOlderYoungerThan;
        this.gravityAffectsParticlesFrom = gravityAffectsParticlesFrom;
        this.gravityAffectsSelectionMap = gravityAffectsSelectionMap;
        this.gravityGravityDirection = gravityGravityDirection;
        this.gravityGravityForce = gravityGravityForce;
        this.gravityGravityForceRandomSpread = gravityGravityForceRandomSpread;
        this.gridGridColor = gridGridColor;
        this.gridGridHeight = gridGridHeight;
        this.gridGridParticleRadius = gridGridParticleRadius;
        this.gridGridPosition = gridGridPosition;
        this.gridGridWidth = gridGridWidth;
        this.gridParticlesAcross = gridParticlesAcross;
        this.gridParticlesDown = gridParticlesDown;
        this.layerExploderExplodeLayer = layerExploderExplodeLayer;
        this.layerExploderRadiusOfNewParticles = layerExploderRadiusOfNewParticles;
        this.layerExploderVelocityDispersion = layerExploderVelocityDispersion;
        this.layerMapAffectsAgeFeather = layerMapAffectsAgeFeather;
        this.layerMapAffectsCharacters = layerMapAffectsCharacters;
        this.layerMapAffectsOlderYoungerThan = layerMapAffectsOlderYoungerThan;
        this.layerMapAffectsParticlesFrom = layerMapAffectsParticlesFrom;
        this.layerMapAffectsSelectionMap = layerMapAffectsSelectionMap;
        this.layerMapLayerMapLayer = layerMapLayerMapLayer;
        this.layerMapTimeOffset = layerMapTimeOffset;
        this.layerMapTimeOffsetType = layerMapTimeOffsetType;
        this.optionsAutoOrientRotation = optionsAutoOrientRotation;
        this.optionsCannonText = optionsCannonText;
        this.optionsGridText = optionsGridText;
        this.particleExploderAffectsAgeFeather = particleExploderAffectsAgeFeather;
        this.particleExploderAffectsCharacters = particleExploderAffectsCharacters;
        this.particleExploderAffectsOlderYoungerThan = particleExploderAffectsOlderYoungerThan;
        this.particleExploderAffectsParticlesFrom = particleExploderAffectsParticlesFrom;
        this.particleExploderAffectsSelectionMap = particleExploderAffectsSelectionMap;
        this.particleExploderRadiusOfNewParticles = particleExploderRadiusOfNewParticles;
        this.particleExploderVelocityDispersion = particleExploderVelocityDispersion;
        this.persistentPropertyMapperAffectsAgeFeather = null;
        this.persistentPropertyMapperAffectsCharacters = null;
        this.persistentPropertyMapperAffectsOlderYoungerThan = null;
        this.persistentPropertyMapperAffectsParticlesFrom = null;
        this.persistentPropertyMapperAffectsSelectionMap = null;
        this.persistentPropertyMapperBlueMax = null;
        this.persistentPropertyMapperBlueMin = null;
        this.persistentPropertyMapperGreenMax = null;
        this.persistentPropertyMapperGreenMin = null;
        this.persistentPropertyMapperMapBlueTo = null;
        this.persistentPropertyMapperMapGreenTo = null;
        this.persistentPropertyMapperMapRedTo = persistentPropertyMapperMapRedTo;
        this.persistentPropertyMapperRedMax = null;
        this.persistentPropertyMapperRedMin = persistentPropertyMapperRedMin;
        this.persistentPropertyMapperUseLayerAsMap = persistentPropertyMapperUseLayerAsMap;
        this.randomSeed = null;
        this.repelAffectsAgeFeather = repelAffectsAgeFeather;
        this.repelAffectsCharacters = repelAffectsCharacters;
        this.repelAffectsOlderYoungerThan = repelAffectsOlderYoungerThan;
        this.repelAffectsParticlesFrom = repelAffectsParticlesFrom;
        this.repelAffectsSelectionMap = repelAffectsSelectionMap;
        this.repelRepelForce = repelRepelForce;
        this.repelRepelForceRadius = repelRepelForceRadius;
        this.repelRepellerAgeFeather = repelRepellerAgeFeather;
        this.repelRepellerCharacters = repelRepellerCharacters;
        this.repelRepellerOlderYoungerThan = repelRepellerOlderYoungerThan;
        this.repelRepellerParticlesFrom = repelRepellerParticlesFrom;
        this.repelRepellerSelectionMap = repelRepellerSelectionMap;
        this.wallAffectsAgeFeather = wallAffectsAgeFeather;
        this.wallAffectsCharacters = wallAffectsCharacters;
        this.wallAffectsOlderYoungerThan = wallAffectsOlderYoungerThan;
        this.wallAffectsParticlesFrom = wallAffectsParticlesFrom;
        this.wallAffectsSelectionMap = wallAffectsSelectionMap;
        this.wallWallBoundary = wallWallBoundary;
    }

    /**
     * Creates options for `CreateParticlePlaygroundOptions` with positional values.
     */
    public CreateParticlePlaygroundOptions(String optionsCannonText, String optionsGridText, Boolean optionsAutoOrientRotation, Vector2 cannonCannonPosition, Double cannonBarrelRadius, Double cannonParticlesPerSecond, Double cannonBarrelAngle, Double cannonDirectionRandomSpread, Double cannonVelocity, Double cannonVelocityRandomSpread, Color4 cannonCannonColor, Double cannonCannonParticleRadius, Vector2 gridGridPosition, Double gridGridWidth, Double gridGridHeight, Double gridParticlesAcross, Double gridParticlesDown, Color4 gridGridColor, Double gridGridParticleRadius, Integer layerExploderExplodeLayer, Double layerExploderRadiusOfNewParticles, Double layerExploderVelocityDispersion, Double particleExploderRadiusOfNewParticles, Double particleExploderVelocityDispersion, Long particleExploderAffectsParticlesFrom, Integer particleExploderAffectsSelectionMap, String particleExploderAffectsCharacters, Double particleExploderAffectsOlderYoungerThan, Double particleExploderAffectsAgeFeather, Integer layerMapLayerMapLayer, Long layerMapTimeOffsetType, Double layerMapTimeOffset, Long layerMapAffectsParticlesFrom, Integer layerMapAffectsSelectionMap, String layerMapAffectsCharacters, Double layerMapAffectsOlderYoungerThan, Double layerMapAffectsAgeFeather, Double gravityGravityForce, Double gravityGravityForceRandomSpread, Double gravityGravityDirection, Long gravityAffectsParticlesFrom, Integer gravityAffectsSelectionMap, String gravityAffectsCharacters, Double gravityAffectsOlderYoungerThan, Double gravityAffectsAgeFeather, Double repelRepelForce, Double repelRepelForceRadius, Long repelRepellerParticlesFrom, Integer repelRepellerSelectionMap, String repelRepellerCharacters, Double repelRepellerOlderYoungerThan, Double repelRepellerAgeFeather, Long repelAffectsParticlesFrom, Integer repelAffectsSelectionMap, String repelAffectsCharacters, Double repelAffectsOlderYoungerThan, Double repelAffectsAgeFeather, Double wallWallBoundary, Long wallAffectsParticlesFrom, Integer wallAffectsSelectionMap, String wallAffectsCharacters, Double wallAffectsOlderYoungerThan, Double wallAffectsAgeFeather, Integer persistentPropertyMapperUseLayerAsMap, Long persistentPropertyMapperMapRedTo, Double persistentPropertyMapperRedMin, Double persistentPropertyMapperRedMax) {
        this.cannonBarrelAngle = cannonBarrelAngle;
        this.cannonBarrelRadius = cannonBarrelRadius;
        this.cannonCannonColor = cannonCannonColor;
        this.cannonCannonParticleRadius = cannonCannonParticleRadius;
        this.cannonCannonPosition = cannonCannonPosition;
        this.cannonDirectionRandomSpread = cannonDirectionRandomSpread;
        this.cannonParticlesPerSecond = cannonParticlesPerSecond;
        this.cannonVelocity = cannonVelocity;
        this.cannonVelocityRandomSpread = cannonVelocityRandomSpread;
        this.ephemeralPropertyMapperAffectsAgeFeather = null;
        this.ephemeralPropertyMapperAffectsCharacters = null;
        this.ephemeralPropertyMapperAffectsOlderYoungerThan = null;
        this.ephemeralPropertyMapperAffectsParticlesFrom = null;
        this.ephemeralPropertyMapperAffectsSelectionMap = null;
        this.ephemeralPropertyMapperBlueMax = null;
        this.ephemeralPropertyMapperBlueMin = null;
        this.ephemeralPropertyMapperBlueOperator = null;
        this.ephemeralPropertyMapperGreenMax = null;
        this.ephemeralPropertyMapperGreenMin = null;
        this.ephemeralPropertyMapperGreenOperator = null;
        this.ephemeralPropertyMapperMapBlueTo = null;
        this.ephemeralPropertyMapperMapGreenTo = null;
        this.ephemeralPropertyMapperMapRedTo = null;
        this.ephemeralPropertyMapperRedMax = null;
        this.ephemeralPropertyMapperRedMin = null;
        this.ephemeralPropertyMapperRedOperator = null;
        this.ephemeralPropertyMapperUseLayerAsMap = null;
        this.gravityAffectsAgeFeather = gravityAffectsAgeFeather;
        this.gravityAffectsCharacters = gravityAffectsCharacters;
        this.gravityAffectsOlderYoungerThan = gravityAffectsOlderYoungerThan;
        this.gravityAffectsParticlesFrom = gravityAffectsParticlesFrom;
        this.gravityAffectsSelectionMap = gravityAffectsSelectionMap;
        this.gravityGravityDirection = gravityGravityDirection;
        this.gravityGravityForce = gravityGravityForce;
        this.gravityGravityForceRandomSpread = gravityGravityForceRandomSpread;
        this.gridGridColor = gridGridColor;
        this.gridGridHeight = gridGridHeight;
        this.gridGridParticleRadius = gridGridParticleRadius;
        this.gridGridPosition = gridGridPosition;
        this.gridGridWidth = gridGridWidth;
        this.gridParticlesAcross = gridParticlesAcross;
        this.gridParticlesDown = gridParticlesDown;
        this.layerExploderExplodeLayer = layerExploderExplodeLayer;
        this.layerExploderRadiusOfNewParticles = layerExploderRadiusOfNewParticles;
        this.layerExploderVelocityDispersion = layerExploderVelocityDispersion;
        this.layerMapAffectsAgeFeather = layerMapAffectsAgeFeather;
        this.layerMapAffectsCharacters = layerMapAffectsCharacters;
        this.layerMapAffectsOlderYoungerThan = layerMapAffectsOlderYoungerThan;
        this.layerMapAffectsParticlesFrom = layerMapAffectsParticlesFrom;
        this.layerMapAffectsSelectionMap = layerMapAffectsSelectionMap;
        this.layerMapLayerMapLayer = layerMapLayerMapLayer;
        this.layerMapTimeOffset = layerMapTimeOffset;
        this.layerMapTimeOffsetType = layerMapTimeOffsetType;
        this.optionsAutoOrientRotation = optionsAutoOrientRotation;
        this.optionsCannonText = optionsCannonText;
        this.optionsGridText = optionsGridText;
        this.particleExploderAffectsAgeFeather = particleExploderAffectsAgeFeather;
        this.particleExploderAffectsCharacters = particleExploderAffectsCharacters;
        this.particleExploderAffectsOlderYoungerThan = particleExploderAffectsOlderYoungerThan;
        this.particleExploderAffectsParticlesFrom = particleExploderAffectsParticlesFrom;
        this.particleExploderAffectsSelectionMap = particleExploderAffectsSelectionMap;
        this.particleExploderRadiusOfNewParticles = particleExploderRadiusOfNewParticles;
        this.particleExploderVelocityDispersion = particleExploderVelocityDispersion;
        this.persistentPropertyMapperAffectsAgeFeather = null;
        this.persistentPropertyMapperAffectsCharacters = null;
        this.persistentPropertyMapperAffectsOlderYoungerThan = null;
        this.persistentPropertyMapperAffectsParticlesFrom = null;
        this.persistentPropertyMapperAffectsSelectionMap = null;
        this.persistentPropertyMapperBlueMax = null;
        this.persistentPropertyMapperBlueMin = null;
        this.persistentPropertyMapperGreenMax = null;
        this.persistentPropertyMapperGreenMin = null;
        this.persistentPropertyMapperMapBlueTo = null;
        this.persistentPropertyMapperMapGreenTo = null;
        this.persistentPropertyMapperMapRedTo = persistentPropertyMapperMapRedTo;
        this.persistentPropertyMapperRedMax = persistentPropertyMapperRedMax;
        this.persistentPropertyMapperRedMin = persistentPropertyMapperRedMin;
        this.persistentPropertyMapperUseLayerAsMap = persistentPropertyMapperUseLayerAsMap;
        this.randomSeed = null;
        this.repelAffectsAgeFeather = repelAffectsAgeFeather;
        this.repelAffectsCharacters = repelAffectsCharacters;
        this.repelAffectsOlderYoungerThan = repelAffectsOlderYoungerThan;
        this.repelAffectsParticlesFrom = repelAffectsParticlesFrom;
        this.repelAffectsSelectionMap = repelAffectsSelectionMap;
        this.repelRepelForce = repelRepelForce;
        this.repelRepelForceRadius = repelRepelForceRadius;
        this.repelRepellerAgeFeather = repelRepellerAgeFeather;
        this.repelRepellerCharacters = repelRepellerCharacters;
        this.repelRepellerOlderYoungerThan = repelRepellerOlderYoungerThan;
        this.repelRepellerParticlesFrom = repelRepellerParticlesFrom;
        this.repelRepellerSelectionMap = repelRepellerSelectionMap;
        this.wallAffectsAgeFeather = wallAffectsAgeFeather;
        this.wallAffectsCharacters = wallAffectsCharacters;
        this.wallAffectsOlderYoungerThan = wallAffectsOlderYoungerThan;
        this.wallAffectsParticlesFrom = wallAffectsParticlesFrom;
        this.wallAffectsSelectionMap = wallAffectsSelectionMap;
        this.wallWallBoundary = wallWallBoundary;
    }

    /**
     * Creates options for `CreateParticlePlaygroundOptions` with positional values.
     */
    public CreateParticlePlaygroundOptions(String optionsCannonText, String optionsGridText, Boolean optionsAutoOrientRotation, Vector2 cannonCannonPosition, Double cannonBarrelRadius, Double cannonParticlesPerSecond, Double cannonBarrelAngle, Double cannonDirectionRandomSpread, Double cannonVelocity, Double cannonVelocityRandomSpread, Color4 cannonCannonColor, Double cannonCannonParticleRadius, Vector2 gridGridPosition, Double gridGridWidth, Double gridGridHeight, Double gridParticlesAcross, Double gridParticlesDown, Color4 gridGridColor, Double gridGridParticleRadius, Integer layerExploderExplodeLayer, Double layerExploderRadiusOfNewParticles, Double layerExploderVelocityDispersion, Double particleExploderRadiusOfNewParticles, Double particleExploderVelocityDispersion, Long particleExploderAffectsParticlesFrom, Integer particleExploderAffectsSelectionMap, String particleExploderAffectsCharacters, Double particleExploderAffectsOlderYoungerThan, Double particleExploderAffectsAgeFeather, Integer layerMapLayerMapLayer, Long layerMapTimeOffsetType, Double layerMapTimeOffset, Long layerMapAffectsParticlesFrom, Integer layerMapAffectsSelectionMap, String layerMapAffectsCharacters, Double layerMapAffectsOlderYoungerThan, Double layerMapAffectsAgeFeather, Double gravityGravityForce, Double gravityGravityForceRandomSpread, Double gravityGravityDirection, Long gravityAffectsParticlesFrom, Integer gravityAffectsSelectionMap, String gravityAffectsCharacters, Double gravityAffectsOlderYoungerThan, Double gravityAffectsAgeFeather, Double repelRepelForce, Double repelRepelForceRadius, Long repelRepellerParticlesFrom, Integer repelRepellerSelectionMap, String repelRepellerCharacters, Double repelRepellerOlderYoungerThan, Double repelRepellerAgeFeather, Long repelAffectsParticlesFrom, Integer repelAffectsSelectionMap, String repelAffectsCharacters, Double repelAffectsOlderYoungerThan, Double repelAffectsAgeFeather, Double wallWallBoundary, Long wallAffectsParticlesFrom, Integer wallAffectsSelectionMap, String wallAffectsCharacters, Double wallAffectsOlderYoungerThan, Double wallAffectsAgeFeather, Integer persistentPropertyMapperUseLayerAsMap, Long persistentPropertyMapperMapRedTo, Double persistentPropertyMapperRedMin, Double persistentPropertyMapperRedMax, Long persistentPropertyMapperMapGreenTo) {
        this.cannonBarrelAngle = cannonBarrelAngle;
        this.cannonBarrelRadius = cannonBarrelRadius;
        this.cannonCannonColor = cannonCannonColor;
        this.cannonCannonParticleRadius = cannonCannonParticleRadius;
        this.cannonCannonPosition = cannonCannonPosition;
        this.cannonDirectionRandomSpread = cannonDirectionRandomSpread;
        this.cannonParticlesPerSecond = cannonParticlesPerSecond;
        this.cannonVelocity = cannonVelocity;
        this.cannonVelocityRandomSpread = cannonVelocityRandomSpread;
        this.ephemeralPropertyMapperAffectsAgeFeather = null;
        this.ephemeralPropertyMapperAffectsCharacters = null;
        this.ephemeralPropertyMapperAffectsOlderYoungerThan = null;
        this.ephemeralPropertyMapperAffectsParticlesFrom = null;
        this.ephemeralPropertyMapperAffectsSelectionMap = null;
        this.ephemeralPropertyMapperBlueMax = null;
        this.ephemeralPropertyMapperBlueMin = null;
        this.ephemeralPropertyMapperBlueOperator = null;
        this.ephemeralPropertyMapperGreenMax = null;
        this.ephemeralPropertyMapperGreenMin = null;
        this.ephemeralPropertyMapperGreenOperator = null;
        this.ephemeralPropertyMapperMapBlueTo = null;
        this.ephemeralPropertyMapperMapGreenTo = null;
        this.ephemeralPropertyMapperMapRedTo = null;
        this.ephemeralPropertyMapperRedMax = null;
        this.ephemeralPropertyMapperRedMin = null;
        this.ephemeralPropertyMapperRedOperator = null;
        this.ephemeralPropertyMapperUseLayerAsMap = null;
        this.gravityAffectsAgeFeather = gravityAffectsAgeFeather;
        this.gravityAffectsCharacters = gravityAffectsCharacters;
        this.gravityAffectsOlderYoungerThan = gravityAffectsOlderYoungerThan;
        this.gravityAffectsParticlesFrom = gravityAffectsParticlesFrom;
        this.gravityAffectsSelectionMap = gravityAffectsSelectionMap;
        this.gravityGravityDirection = gravityGravityDirection;
        this.gravityGravityForce = gravityGravityForce;
        this.gravityGravityForceRandomSpread = gravityGravityForceRandomSpread;
        this.gridGridColor = gridGridColor;
        this.gridGridHeight = gridGridHeight;
        this.gridGridParticleRadius = gridGridParticleRadius;
        this.gridGridPosition = gridGridPosition;
        this.gridGridWidth = gridGridWidth;
        this.gridParticlesAcross = gridParticlesAcross;
        this.gridParticlesDown = gridParticlesDown;
        this.layerExploderExplodeLayer = layerExploderExplodeLayer;
        this.layerExploderRadiusOfNewParticles = layerExploderRadiusOfNewParticles;
        this.layerExploderVelocityDispersion = layerExploderVelocityDispersion;
        this.layerMapAffectsAgeFeather = layerMapAffectsAgeFeather;
        this.layerMapAffectsCharacters = layerMapAffectsCharacters;
        this.layerMapAffectsOlderYoungerThan = layerMapAffectsOlderYoungerThan;
        this.layerMapAffectsParticlesFrom = layerMapAffectsParticlesFrom;
        this.layerMapAffectsSelectionMap = layerMapAffectsSelectionMap;
        this.layerMapLayerMapLayer = layerMapLayerMapLayer;
        this.layerMapTimeOffset = layerMapTimeOffset;
        this.layerMapTimeOffsetType = layerMapTimeOffsetType;
        this.optionsAutoOrientRotation = optionsAutoOrientRotation;
        this.optionsCannonText = optionsCannonText;
        this.optionsGridText = optionsGridText;
        this.particleExploderAffectsAgeFeather = particleExploderAffectsAgeFeather;
        this.particleExploderAffectsCharacters = particleExploderAffectsCharacters;
        this.particleExploderAffectsOlderYoungerThan = particleExploderAffectsOlderYoungerThan;
        this.particleExploderAffectsParticlesFrom = particleExploderAffectsParticlesFrom;
        this.particleExploderAffectsSelectionMap = particleExploderAffectsSelectionMap;
        this.particleExploderRadiusOfNewParticles = particleExploderRadiusOfNewParticles;
        this.particleExploderVelocityDispersion = particleExploderVelocityDispersion;
        this.persistentPropertyMapperAffectsAgeFeather = null;
        this.persistentPropertyMapperAffectsCharacters = null;
        this.persistentPropertyMapperAffectsOlderYoungerThan = null;
        this.persistentPropertyMapperAffectsParticlesFrom = null;
        this.persistentPropertyMapperAffectsSelectionMap = null;
        this.persistentPropertyMapperBlueMax = null;
        this.persistentPropertyMapperBlueMin = null;
        this.persistentPropertyMapperGreenMax = null;
        this.persistentPropertyMapperGreenMin = null;
        this.persistentPropertyMapperMapBlueTo = null;
        this.persistentPropertyMapperMapGreenTo = persistentPropertyMapperMapGreenTo;
        this.persistentPropertyMapperMapRedTo = persistentPropertyMapperMapRedTo;
        this.persistentPropertyMapperRedMax = persistentPropertyMapperRedMax;
        this.persistentPropertyMapperRedMin = persistentPropertyMapperRedMin;
        this.persistentPropertyMapperUseLayerAsMap = persistentPropertyMapperUseLayerAsMap;
        this.randomSeed = null;
        this.repelAffectsAgeFeather = repelAffectsAgeFeather;
        this.repelAffectsCharacters = repelAffectsCharacters;
        this.repelAffectsOlderYoungerThan = repelAffectsOlderYoungerThan;
        this.repelAffectsParticlesFrom = repelAffectsParticlesFrom;
        this.repelAffectsSelectionMap = repelAffectsSelectionMap;
        this.repelRepelForce = repelRepelForce;
        this.repelRepelForceRadius = repelRepelForceRadius;
        this.repelRepellerAgeFeather = repelRepellerAgeFeather;
        this.repelRepellerCharacters = repelRepellerCharacters;
        this.repelRepellerOlderYoungerThan = repelRepellerOlderYoungerThan;
        this.repelRepellerParticlesFrom = repelRepellerParticlesFrom;
        this.repelRepellerSelectionMap = repelRepellerSelectionMap;
        this.wallAffectsAgeFeather = wallAffectsAgeFeather;
        this.wallAffectsCharacters = wallAffectsCharacters;
        this.wallAffectsOlderYoungerThan = wallAffectsOlderYoungerThan;
        this.wallAffectsParticlesFrom = wallAffectsParticlesFrom;
        this.wallAffectsSelectionMap = wallAffectsSelectionMap;
        this.wallWallBoundary = wallWallBoundary;
    }

    /**
     * Creates options for `CreateParticlePlaygroundOptions` with positional values.
     */
    public CreateParticlePlaygroundOptions(String optionsCannonText, String optionsGridText, Boolean optionsAutoOrientRotation, Vector2 cannonCannonPosition, Double cannonBarrelRadius, Double cannonParticlesPerSecond, Double cannonBarrelAngle, Double cannonDirectionRandomSpread, Double cannonVelocity, Double cannonVelocityRandomSpread, Color4 cannonCannonColor, Double cannonCannonParticleRadius, Vector2 gridGridPosition, Double gridGridWidth, Double gridGridHeight, Double gridParticlesAcross, Double gridParticlesDown, Color4 gridGridColor, Double gridGridParticleRadius, Integer layerExploderExplodeLayer, Double layerExploderRadiusOfNewParticles, Double layerExploderVelocityDispersion, Double particleExploderRadiusOfNewParticles, Double particleExploderVelocityDispersion, Long particleExploderAffectsParticlesFrom, Integer particleExploderAffectsSelectionMap, String particleExploderAffectsCharacters, Double particleExploderAffectsOlderYoungerThan, Double particleExploderAffectsAgeFeather, Integer layerMapLayerMapLayer, Long layerMapTimeOffsetType, Double layerMapTimeOffset, Long layerMapAffectsParticlesFrom, Integer layerMapAffectsSelectionMap, String layerMapAffectsCharacters, Double layerMapAffectsOlderYoungerThan, Double layerMapAffectsAgeFeather, Double gravityGravityForce, Double gravityGravityForceRandomSpread, Double gravityGravityDirection, Long gravityAffectsParticlesFrom, Integer gravityAffectsSelectionMap, String gravityAffectsCharacters, Double gravityAffectsOlderYoungerThan, Double gravityAffectsAgeFeather, Double repelRepelForce, Double repelRepelForceRadius, Long repelRepellerParticlesFrom, Integer repelRepellerSelectionMap, String repelRepellerCharacters, Double repelRepellerOlderYoungerThan, Double repelRepellerAgeFeather, Long repelAffectsParticlesFrom, Integer repelAffectsSelectionMap, String repelAffectsCharacters, Double repelAffectsOlderYoungerThan, Double repelAffectsAgeFeather, Double wallWallBoundary, Long wallAffectsParticlesFrom, Integer wallAffectsSelectionMap, String wallAffectsCharacters, Double wallAffectsOlderYoungerThan, Double wallAffectsAgeFeather, Integer persistentPropertyMapperUseLayerAsMap, Long persistentPropertyMapperMapRedTo, Double persistentPropertyMapperRedMin, Double persistentPropertyMapperRedMax, Long persistentPropertyMapperMapGreenTo, Double persistentPropertyMapperGreenMin) {
        this.cannonBarrelAngle = cannonBarrelAngle;
        this.cannonBarrelRadius = cannonBarrelRadius;
        this.cannonCannonColor = cannonCannonColor;
        this.cannonCannonParticleRadius = cannonCannonParticleRadius;
        this.cannonCannonPosition = cannonCannonPosition;
        this.cannonDirectionRandomSpread = cannonDirectionRandomSpread;
        this.cannonParticlesPerSecond = cannonParticlesPerSecond;
        this.cannonVelocity = cannonVelocity;
        this.cannonVelocityRandomSpread = cannonVelocityRandomSpread;
        this.ephemeralPropertyMapperAffectsAgeFeather = null;
        this.ephemeralPropertyMapperAffectsCharacters = null;
        this.ephemeralPropertyMapperAffectsOlderYoungerThan = null;
        this.ephemeralPropertyMapperAffectsParticlesFrom = null;
        this.ephemeralPropertyMapperAffectsSelectionMap = null;
        this.ephemeralPropertyMapperBlueMax = null;
        this.ephemeralPropertyMapperBlueMin = null;
        this.ephemeralPropertyMapperBlueOperator = null;
        this.ephemeralPropertyMapperGreenMax = null;
        this.ephemeralPropertyMapperGreenMin = null;
        this.ephemeralPropertyMapperGreenOperator = null;
        this.ephemeralPropertyMapperMapBlueTo = null;
        this.ephemeralPropertyMapperMapGreenTo = null;
        this.ephemeralPropertyMapperMapRedTo = null;
        this.ephemeralPropertyMapperRedMax = null;
        this.ephemeralPropertyMapperRedMin = null;
        this.ephemeralPropertyMapperRedOperator = null;
        this.ephemeralPropertyMapperUseLayerAsMap = null;
        this.gravityAffectsAgeFeather = gravityAffectsAgeFeather;
        this.gravityAffectsCharacters = gravityAffectsCharacters;
        this.gravityAffectsOlderYoungerThan = gravityAffectsOlderYoungerThan;
        this.gravityAffectsParticlesFrom = gravityAffectsParticlesFrom;
        this.gravityAffectsSelectionMap = gravityAffectsSelectionMap;
        this.gravityGravityDirection = gravityGravityDirection;
        this.gravityGravityForce = gravityGravityForce;
        this.gravityGravityForceRandomSpread = gravityGravityForceRandomSpread;
        this.gridGridColor = gridGridColor;
        this.gridGridHeight = gridGridHeight;
        this.gridGridParticleRadius = gridGridParticleRadius;
        this.gridGridPosition = gridGridPosition;
        this.gridGridWidth = gridGridWidth;
        this.gridParticlesAcross = gridParticlesAcross;
        this.gridParticlesDown = gridParticlesDown;
        this.layerExploderExplodeLayer = layerExploderExplodeLayer;
        this.layerExploderRadiusOfNewParticles = layerExploderRadiusOfNewParticles;
        this.layerExploderVelocityDispersion = layerExploderVelocityDispersion;
        this.layerMapAffectsAgeFeather = layerMapAffectsAgeFeather;
        this.layerMapAffectsCharacters = layerMapAffectsCharacters;
        this.layerMapAffectsOlderYoungerThan = layerMapAffectsOlderYoungerThan;
        this.layerMapAffectsParticlesFrom = layerMapAffectsParticlesFrom;
        this.layerMapAffectsSelectionMap = layerMapAffectsSelectionMap;
        this.layerMapLayerMapLayer = layerMapLayerMapLayer;
        this.layerMapTimeOffset = layerMapTimeOffset;
        this.layerMapTimeOffsetType = layerMapTimeOffsetType;
        this.optionsAutoOrientRotation = optionsAutoOrientRotation;
        this.optionsCannonText = optionsCannonText;
        this.optionsGridText = optionsGridText;
        this.particleExploderAffectsAgeFeather = particleExploderAffectsAgeFeather;
        this.particleExploderAffectsCharacters = particleExploderAffectsCharacters;
        this.particleExploderAffectsOlderYoungerThan = particleExploderAffectsOlderYoungerThan;
        this.particleExploderAffectsParticlesFrom = particleExploderAffectsParticlesFrom;
        this.particleExploderAffectsSelectionMap = particleExploderAffectsSelectionMap;
        this.particleExploderRadiusOfNewParticles = particleExploderRadiusOfNewParticles;
        this.particleExploderVelocityDispersion = particleExploderVelocityDispersion;
        this.persistentPropertyMapperAffectsAgeFeather = null;
        this.persistentPropertyMapperAffectsCharacters = null;
        this.persistentPropertyMapperAffectsOlderYoungerThan = null;
        this.persistentPropertyMapperAffectsParticlesFrom = null;
        this.persistentPropertyMapperAffectsSelectionMap = null;
        this.persistentPropertyMapperBlueMax = null;
        this.persistentPropertyMapperBlueMin = null;
        this.persistentPropertyMapperGreenMax = null;
        this.persistentPropertyMapperGreenMin = persistentPropertyMapperGreenMin;
        this.persistentPropertyMapperMapBlueTo = null;
        this.persistentPropertyMapperMapGreenTo = persistentPropertyMapperMapGreenTo;
        this.persistentPropertyMapperMapRedTo = persistentPropertyMapperMapRedTo;
        this.persistentPropertyMapperRedMax = persistentPropertyMapperRedMax;
        this.persistentPropertyMapperRedMin = persistentPropertyMapperRedMin;
        this.persistentPropertyMapperUseLayerAsMap = persistentPropertyMapperUseLayerAsMap;
        this.randomSeed = null;
        this.repelAffectsAgeFeather = repelAffectsAgeFeather;
        this.repelAffectsCharacters = repelAffectsCharacters;
        this.repelAffectsOlderYoungerThan = repelAffectsOlderYoungerThan;
        this.repelAffectsParticlesFrom = repelAffectsParticlesFrom;
        this.repelAffectsSelectionMap = repelAffectsSelectionMap;
        this.repelRepelForce = repelRepelForce;
        this.repelRepelForceRadius = repelRepelForceRadius;
        this.repelRepellerAgeFeather = repelRepellerAgeFeather;
        this.repelRepellerCharacters = repelRepellerCharacters;
        this.repelRepellerOlderYoungerThan = repelRepellerOlderYoungerThan;
        this.repelRepellerParticlesFrom = repelRepellerParticlesFrom;
        this.repelRepellerSelectionMap = repelRepellerSelectionMap;
        this.wallAffectsAgeFeather = wallAffectsAgeFeather;
        this.wallAffectsCharacters = wallAffectsCharacters;
        this.wallAffectsOlderYoungerThan = wallAffectsOlderYoungerThan;
        this.wallAffectsParticlesFrom = wallAffectsParticlesFrom;
        this.wallAffectsSelectionMap = wallAffectsSelectionMap;
        this.wallWallBoundary = wallWallBoundary;
    }

    /**
     * Creates options for `CreateParticlePlaygroundOptions` with positional values.
     */
    public CreateParticlePlaygroundOptions(String optionsCannonText, String optionsGridText, Boolean optionsAutoOrientRotation, Vector2 cannonCannonPosition, Double cannonBarrelRadius, Double cannonParticlesPerSecond, Double cannonBarrelAngle, Double cannonDirectionRandomSpread, Double cannonVelocity, Double cannonVelocityRandomSpread, Color4 cannonCannonColor, Double cannonCannonParticleRadius, Vector2 gridGridPosition, Double gridGridWidth, Double gridGridHeight, Double gridParticlesAcross, Double gridParticlesDown, Color4 gridGridColor, Double gridGridParticleRadius, Integer layerExploderExplodeLayer, Double layerExploderRadiusOfNewParticles, Double layerExploderVelocityDispersion, Double particleExploderRadiusOfNewParticles, Double particleExploderVelocityDispersion, Long particleExploderAffectsParticlesFrom, Integer particleExploderAffectsSelectionMap, String particleExploderAffectsCharacters, Double particleExploderAffectsOlderYoungerThan, Double particleExploderAffectsAgeFeather, Integer layerMapLayerMapLayer, Long layerMapTimeOffsetType, Double layerMapTimeOffset, Long layerMapAffectsParticlesFrom, Integer layerMapAffectsSelectionMap, String layerMapAffectsCharacters, Double layerMapAffectsOlderYoungerThan, Double layerMapAffectsAgeFeather, Double gravityGravityForce, Double gravityGravityForceRandomSpread, Double gravityGravityDirection, Long gravityAffectsParticlesFrom, Integer gravityAffectsSelectionMap, String gravityAffectsCharacters, Double gravityAffectsOlderYoungerThan, Double gravityAffectsAgeFeather, Double repelRepelForce, Double repelRepelForceRadius, Long repelRepellerParticlesFrom, Integer repelRepellerSelectionMap, String repelRepellerCharacters, Double repelRepellerOlderYoungerThan, Double repelRepellerAgeFeather, Long repelAffectsParticlesFrom, Integer repelAffectsSelectionMap, String repelAffectsCharacters, Double repelAffectsOlderYoungerThan, Double repelAffectsAgeFeather, Double wallWallBoundary, Long wallAffectsParticlesFrom, Integer wallAffectsSelectionMap, String wallAffectsCharacters, Double wallAffectsOlderYoungerThan, Double wallAffectsAgeFeather, Integer persistentPropertyMapperUseLayerAsMap, Long persistentPropertyMapperMapRedTo, Double persistentPropertyMapperRedMin, Double persistentPropertyMapperRedMax, Long persistentPropertyMapperMapGreenTo, Double persistentPropertyMapperGreenMin, Double persistentPropertyMapperGreenMax) {
        this.cannonBarrelAngle = cannonBarrelAngle;
        this.cannonBarrelRadius = cannonBarrelRadius;
        this.cannonCannonColor = cannonCannonColor;
        this.cannonCannonParticleRadius = cannonCannonParticleRadius;
        this.cannonCannonPosition = cannonCannonPosition;
        this.cannonDirectionRandomSpread = cannonDirectionRandomSpread;
        this.cannonParticlesPerSecond = cannonParticlesPerSecond;
        this.cannonVelocity = cannonVelocity;
        this.cannonVelocityRandomSpread = cannonVelocityRandomSpread;
        this.ephemeralPropertyMapperAffectsAgeFeather = null;
        this.ephemeralPropertyMapperAffectsCharacters = null;
        this.ephemeralPropertyMapperAffectsOlderYoungerThan = null;
        this.ephemeralPropertyMapperAffectsParticlesFrom = null;
        this.ephemeralPropertyMapperAffectsSelectionMap = null;
        this.ephemeralPropertyMapperBlueMax = null;
        this.ephemeralPropertyMapperBlueMin = null;
        this.ephemeralPropertyMapperBlueOperator = null;
        this.ephemeralPropertyMapperGreenMax = null;
        this.ephemeralPropertyMapperGreenMin = null;
        this.ephemeralPropertyMapperGreenOperator = null;
        this.ephemeralPropertyMapperMapBlueTo = null;
        this.ephemeralPropertyMapperMapGreenTo = null;
        this.ephemeralPropertyMapperMapRedTo = null;
        this.ephemeralPropertyMapperRedMax = null;
        this.ephemeralPropertyMapperRedMin = null;
        this.ephemeralPropertyMapperRedOperator = null;
        this.ephemeralPropertyMapperUseLayerAsMap = null;
        this.gravityAffectsAgeFeather = gravityAffectsAgeFeather;
        this.gravityAffectsCharacters = gravityAffectsCharacters;
        this.gravityAffectsOlderYoungerThan = gravityAffectsOlderYoungerThan;
        this.gravityAffectsParticlesFrom = gravityAffectsParticlesFrom;
        this.gravityAffectsSelectionMap = gravityAffectsSelectionMap;
        this.gravityGravityDirection = gravityGravityDirection;
        this.gravityGravityForce = gravityGravityForce;
        this.gravityGravityForceRandomSpread = gravityGravityForceRandomSpread;
        this.gridGridColor = gridGridColor;
        this.gridGridHeight = gridGridHeight;
        this.gridGridParticleRadius = gridGridParticleRadius;
        this.gridGridPosition = gridGridPosition;
        this.gridGridWidth = gridGridWidth;
        this.gridParticlesAcross = gridParticlesAcross;
        this.gridParticlesDown = gridParticlesDown;
        this.layerExploderExplodeLayer = layerExploderExplodeLayer;
        this.layerExploderRadiusOfNewParticles = layerExploderRadiusOfNewParticles;
        this.layerExploderVelocityDispersion = layerExploderVelocityDispersion;
        this.layerMapAffectsAgeFeather = layerMapAffectsAgeFeather;
        this.layerMapAffectsCharacters = layerMapAffectsCharacters;
        this.layerMapAffectsOlderYoungerThan = layerMapAffectsOlderYoungerThan;
        this.layerMapAffectsParticlesFrom = layerMapAffectsParticlesFrom;
        this.layerMapAffectsSelectionMap = layerMapAffectsSelectionMap;
        this.layerMapLayerMapLayer = layerMapLayerMapLayer;
        this.layerMapTimeOffset = layerMapTimeOffset;
        this.layerMapTimeOffsetType = layerMapTimeOffsetType;
        this.optionsAutoOrientRotation = optionsAutoOrientRotation;
        this.optionsCannonText = optionsCannonText;
        this.optionsGridText = optionsGridText;
        this.particleExploderAffectsAgeFeather = particleExploderAffectsAgeFeather;
        this.particleExploderAffectsCharacters = particleExploderAffectsCharacters;
        this.particleExploderAffectsOlderYoungerThan = particleExploderAffectsOlderYoungerThan;
        this.particleExploderAffectsParticlesFrom = particleExploderAffectsParticlesFrom;
        this.particleExploderAffectsSelectionMap = particleExploderAffectsSelectionMap;
        this.particleExploderRadiusOfNewParticles = particleExploderRadiusOfNewParticles;
        this.particleExploderVelocityDispersion = particleExploderVelocityDispersion;
        this.persistentPropertyMapperAffectsAgeFeather = null;
        this.persistentPropertyMapperAffectsCharacters = null;
        this.persistentPropertyMapperAffectsOlderYoungerThan = null;
        this.persistentPropertyMapperAffectsParticlesFrom = null;
        this.persistentPropertyMapperAffectsSelectionMap = null;
        this.persistentPropertyMapperBlueMax = null;
        this.persistentPropertyMapperBlueMin = null;
        this.persistentPropertyMapperGreenMax = persistentPropertyMapperGreenMax;
        this.persistentPropertyMapperGreenMin = persistentPropertyMapperGreenMin;
        this.persistentPropertyMapperMapBlueTo = null;
        this.persistentPropertyMapperMapGreenTo = persistentPropertyMapperMapGreenTo;
        this.persistentPropertyMapperMapRedTo = persistentPropertyMapperMapRedTo;
        this.persistentPropertyMapperRedMax = persistentPropertyMapperRedMax;
        this.persistentPropertyMapperRedMin = persistentPropertyMapperRedMin;
        this.persistentPropertyMapperUseLayerAsMap = persistentPropertyMapperUseLayerAsMap;
        this.randomSeed = null;
        this.repelAffectsAgeFeather = repelAffectsAgeFeather;
        this.repelAffectsCharacters = repelAffectsCharacters;
        this.repelAffectsOlderYoungerThan = repelAffectsOlderYoungerThan;
        this.repelAffectsParticlesFrom = repelAffectsParticlesFrom;
        this.repelAffectsSelectionMap = repelAffectsSelectionMap;
        this.repelRepelForce = repelRepelForce;
        this.repelRepelForceRadius = repelRepelForceRadius;
        this.repelRepellerAgeFeather = repelRepellerAgeFeather;
        this.repelRepellerCharacters = repelRepellerCharacters;
        this.repelRepellerOlderYoungerThan = repelRepellerOlderYoungerThan;
        this.repelRepellerParticlesFrom = repelRepellerParticlesFrom;
        this.repelRepellerSelectionMap = repelRepellerSelectionMap;
        this.wallAffectsAgeFeather = wallAffectsAgeFeather;
        this.wallAffectsCharacters = wallAffectsCharacters;
        this.wallAffectsOlderYoungerThan = wallAffectsOlderYoungerThan;
        this.wallAffectsParticlesFrom = wallAffectsParticlesFrom;
        this.wallAffectsSelectionMap = wallAffectsSelectionMap;
        this.wallWallBoundary = wallWallBoundary;
    }

    /**
     * Creates options for `CreateParticlePlaygroundOptions` with positional values.
     */
    public CreateParticlePlaygroundOptions(String optionsCannonText, String optionsGridText, Boolean optionsAutoOrientRotation, Vector2 cannonCannonPosition, Double cannonBarrelRadius, Double cannonParticlesPerSecond, Double cannonBarrelAngle, Double cannonDirectionRandomSpread, Double cannonVelocity, Double cannonVelocityRandomSpread, Color4 cannonCannonColor, Double cannonCannonParticleRadius, Vector2 gridGridPosition, Double gridGridWidth, Double gridGridHeight, Double gridParticlesAcross, Double gridParticlesDown, Color4 gridGridColor, Double gridGridParticleRadius, Integer layerExploderExplodeLayer, Double layerExploderRadiusOfNewParticles, Double layerExploderVelocityDispersion, Double particleExploderRadiusOfNewParticles, Double particleExploderVelocityDispersion, Long particleExploderAffectsParticlesFrom, Integer particleExploderAffectsSelectionMap, String particleExploderAffectsCharacters, Double particleExploderAffectsOlderYoungerThan, Double particleExploderAffectsAgeFeather, Integer layerMapLayerMapLayer, Long layerMapTimeOffsetType, Double layerMapTimeOffset, Long layerMapAffectsParticlesFrom, Integer layerMapAffectsSelectionMap, String layerMapAffectsCharacters, Double layerMapAffectsOlderYoungerThan, Double layerMapAffectsAgeFeather, Double gravityGravityForce, Double gravityGravityForceRandomSpread, Double gravityGravityDirection, Long gravityAffectsParticlesFrom, Integer gravityAffectsSelectionMap, String gravityAffectsCharacters, Double gravityAffectsOlderYoungerThan, Double gravityAffectsAgeFeather, Double repelRepelForce, Double repelRepelForceRadius, Long repelRepellerParticlesFrom, Integer repelRepellerSelectionMap, String repelRepellerCharacters, Double repelRepellerOlderYoungerThan, Double repelRepellerAgeFeather, Long repelAffectsParticlesFrom, Integer repelAffectsSelectionMap, String repelAffectsCharacters, Double repelAffectsOlderYoungerThan, Double repelAffectsAgeFeather, Double wallWallBoundary, Long wallAffectsParticlesFrom, Integer wallAffectsSelectionMap, String wallAffectsCharacters, Double wallAffectsOlderYoungerThan, Double wallAffectsAgeFeather, Integer persistentPropertyMapperUseLayerAsMap, Long persistentPropertyMapperMapRedTo, Double persistentPropertyMapperRedMin, Double persistentPropertyMapperRedMax, Long persistentPropertyMapperMapGreenTo, Double persistentPropertyMapperGreenMin, Double persistentPropertyMapperGreenMax, Long persistentPropertyMapperMapBlueTo) {
        this.cannonBarrelAngle = cannonBarrelAngle;
        this.cannonBarrelRadius = cannonBarrelRadius;
        this.cannonCannonColor = cannonCannonColor;
        this.cannonCannonParticleRadius = cannonCannonParticleRadius;
        this.cannonCannonPosition = cannonCannonPosition;
        this.cannonDirectionRandomSpread = cannonDirectionRandomSpread;
        this.cannonParticlesPerSecond = cannonParticlesPerSecond;
        this.cannonVelocity = cannonVelocity;
        this.cannonVelocityRandomSpread = cannonVelocityRandomSpread;
        this.ephemeralPropertyMapperAffectsAgeFeather = null;
        this.ephemeralPropertyMapperAffectsCharacters = null;
        this.ephemeralPropertyMapperAffectsOlderYoungerThan = null;
        this.ephemeralPropertyMapperAffectsParticlesFrom = null;
        this.ephemeralPropertyMapperAffectsSelectionMap = null;
        this.ephemeralPropertyMapperBlueMax = null;
        this.ephemeralPropertyMapperBlueMin = null;
        this.ephemeralPropertyMapperBlueOperator = null;
        this.ephemeralPropertyMapperGreenMax = null;
        this.ephemeralPropertyMapperGreenMin = null;
        this.ephemeralPropertyMapperGreenOperator = null;
        this.ephemeralPropertyMapperMapBlueTo = null;
        this.ephemeralPropertyMapperMapGreenTo = null;
        this.ephemeralPropertyMapperMapRedTo = null;
        this.ephemeralPropertyMapperRedMax = null;
        this.ephemeralPropertyMapperRedMin = null;
        this.ephemeralPropertyMapperRedOperator = null;
        this.ephemeralPropertyMapperUseLayerAsMap = null;
        this.gravityAffectsAgeFeather = gravityAffectsAgeFeather;
        this.gravityAffectsCharacters = gravityAffectsCharacters;
        this.gravityAffectsOlderYoungerThan = gravityAffectsOlderYoungerThan;
        this.gravityAffectsParticlesFrom = gravityAffectsParticlesFrom;
        this.gravityAffectsSelectionMap = gravityAffectsSelectionMap;
        this.gravityGravityDirection = gravityGravityDirection;
        this.gravityGravityForce = gravityGravityForce;
        this.gravityGravityForceRandomSpread = gravityGravityForceRandomSpread;
        this.gridGridColor = gridGridColor;
        this.gridGridHeight = gridGridHeight;
        this.gridGridParticleRadius = gridGridParticleRadius;
        this.gridGridPosition = gridGridPosition;
        this.gridGridWidth = gridGridWidth;
        this.gridParticlesAcross = gridParticlesAcross;
        this.gridParticlesDown = gridParticlesDown;
        this.layerExploderExplodeLayer = layerExploderExplodeLayer;
        this.layerExploderRadiusOfNewParticles = layerExploderRadiusOfNewParticles;
        this.layerExploderVelocityDispersion = layerExploderVelocityDispersion;
        this.layerMapAffectsAgeFeather = layerMapAffectsAgeFeather;
        this.layerMapAffectsCharacters = layerMapAffectsCharacters;
        this.layerMapAffectsOlderYoungerThan = layerMapAffectsOlderYoungerThan;
        this.layerMapAffectsParticlesFrom = layerMapAffectsParticlesFrom;
        this.layerMapAffectsSelectionMap = layerMapAffectsSelectionMap;
        this.layerMapLayerMapLayer = layerMapLayerMapLayer;
        this.layerMapTimeOffset = layerMapTimeOffset;
        this.layerMapTimeOffsetType = layerMapTimeOffsetType;
        this.optionsAutoOrientRotation = optionsAutoOrientRotation;
        this.optionsCannonText = optionsCannonText;
        this.optionsGridText = optionsGridText;
        this.particleExploderAffectsAgeFeather = particleExploderAffectsAgeFeather;
        this.particleExploderAffectsCharacters = particleExploderAffectsCharacters;
        this.particleExploderAffectsOlderYoungerThan = particleExploderAffectsOlderYoungerThan;
        this.particleExploderAffectsParticlesFrom = particleExploderAffectsParticlesFrom;
        this.particleExploderAffectsSelectionMap = particleExploderAffectsSelectionMap;
        this.particleExploderRadiusOfNewParticles = particleExploderRadiusOfNewParticles;
        this.particleExploderVelocityDispersion = particleExploderVelocityDispersion;
        this.persistentPropertyMapperAffectsAgeFeather = null;
        this.persistentPropertyMapperAffectsCharacters = null;
        this.persistentPropertyMapperAffectsOlderYoungerThan = null;
        this.persistentPropertyMapperAffectsParticlesFrom = null;
        this.persistentPropertyMapperAffectsSelectionMap = null;
        this.persistentPropertyMapperBlueMax = null;
        this.persistentPropertyMapperBlueMin = null;
        this.persistentPropertyMapperGreenMax = persistentPropertyMapperGreenMax;
        this.persistentPropertyMapperGreenMin = persistentPropertyMapperGreenMin;
        this.persistentPropertyMapperMapBlueTo = persistentPropertyMapperMapBlueTo;
        this.persistentPropertyMapperMapGreenTo = persistentPropertyMapperMapGreenTo;
        this.persistentPropertyMapperMapRedTo = persistentPropertyMapperMapRedTo;
        this.persistentPropertyMapperRedMax = persistentPropertyMapperRedMax;
        this.persistentPropertyMapperRedMin = persistentPropertyMapperRedMin;
        this.persistentPropertyMapperUseLayerAsMap = persistentPropertyMapperUseLayerAsMap;
        this.randomSeed = null;
        this.repelAffectsAgeFeather = repelAffectsAgeFeather;
        this.repelAffectsCharacters = repelAffectsCharacters;
        this.repelAffectsOlderYoungerThan = repelAffectsOlderYoungerThan;
        this.repelAffectsParticlesFrom = repelAffectsParticlesFrom;
        this.repelAffectsSelectionMap = repelAffectsSelectionMap;
        this.repelRepelForce = repelRepelForce;
        this.repelRepelForceRadius = repelRepelForceRadius;
        this.repelRepellerAgeFeather = repelRepellerAgeFeather;
        this.repelRepellerCharacters = repelRepellerCharacters;
        this.repelRepellerOlderYoungerThan = repelRepellerOlderYoungerThan;
        this.repelRepellerParticlesFrom = repelRepellerParticlesFrom;
        this.repelRepellerSelectionMap = repelRepellerSelectionMap;
        this.wallAffectsAgeFeather = wallAffectsAgeFeather;
        this.wallAffectsCharacters = wallAffectsCharacters;
        this.wallAffectsOlderYoungerThan = wallAffectsOlderYoungerThan;
        this.wallAffectsParticlesFrom = wallAffectsParticlesFrom;
        this.wallAffectsSelectionMap = wallAffectsSelectionMap;
        this.wallWallBoundary = wallWallBoundary;
    }

    /**
     * Creates options for `CreateParticlePlaygroundOptions` with positional values.
     */
    public CreateParticlePlaygroundOptions(String optionsCannonText, String optionsGridText, Boolean optionsAutoOrientRotation, Vector2 cannonCannonPosition, Double cannonBarrelRadius, Double cannonParticlesPerSecond, Double cannonBarrelAngle, Double cannonDirectionRandomSpread, Double cannonVelocity, Double cannonVelocityRandomSpread, Color4 cannonCannonColor, Double cannonCannonParticleRadius, Vector2 gridGridPosition, Double gridGridWidth, Double gridGridHeight, Double gridParticlesAcross, Double gridParticlesDown, Color4 gridGridColor, Double gridGridParticleRadius, Integer layerExploderExplodeLayer, Double layerExploderRadiusOfNewParticles, Double layerExploderVelocityDispersion, Double particleExploderRadiusOfNewParticles, Double particleExploderVelocityDispersion, Long particleExploderAffectsParticlesFrom, Integer particleExploderAffectsSelectionMap, String particleExploderAffectsCharacters, Double particleExploderAffectsOlderYoungerThan, Double particleExploderAffectsAgeFeather, Integer layerMapLayerMapLayer, Long layerMapTimeOffsetType, Double layerMapTimeOffset, Long layerMapAffectsParticlesFrom, Integer layerMapAffectsSelectionMap, String layerMapAffectsCharacters, Double layerMapAffectsOlderYoungerThan, Double layerMapAffectsAgeFeather, Double gravityGravityForce, Double gravityGravityForceRandomSpread, Double gravityGravityDirection, Long gravityAffectsParticlesFrom, Integer gravityAffectsSelectionMap, String gravityAffectsCharacters, Double gravityAffectsOlderYoungerThan, Double gravityAffectsAgeFeather, Double repelRepelForce, Double repelRepelForceRadius, Long repelRepellerParticlesFrom, Integer repelRepellerSelectionMap, String repelRepellerCharacters, Double repelRepellerOlderYoungerThan, Double repelRepellerAgeFeather, Long repelAffectsParticlesFrom, Integer repelAffectsSelectionMap, String repelAffectsCharacters, Double repelAffectsOlderYoungerThan, Double repelAffectsAgeFeather, Double wallWallBoundary, Long wallAffectsParticlesFrom, Integer wallAffectsSelectionMap, String wallAffectsCharacters, Double wallAffectsOlderYoungerThan, Double wallAffectsAgeFeather, Integer persistentPropertyMapperUseLayerAsMap, Long persistentPropertyMapperMapRedTo, Double persistentPropertyMapperRedMin, Double persistentPropertyMapperRedMax, Long persistentPropertyMapperMapGreenTo, Double persistentPropertyMapperGreenMin, Double persistentPropertyMapperGreenMax, Long persistentPropertyMapperMapBlueTo, Double persistentPropertyMapperBlueMin) {
        this.cannonBarrelAngle = cannonBarrelAngle;
        this.cannonBarrelRadius = cannonBarrelRadius;
        this.cannonCannonColor = cannonCannonColor;
        this.cannonCannonParticleRadius = cannonCannonParticleRadius;
        this.cannonCannonPosition = cannonCannonPosition;
        this.cannonDirectionRandomSpread = cannonDirectionRandomSpread;
        this.cannonParticlesPerSecond = cannonParticlesPerSecond;
        this.cannonVelocity = cannonVelocity;
        this.cannonVelocityRandomSpread = cannonVelocityRandomSpread;
        this.ephemeralPropertyMapperAffectsAgeFeather = null;
        this.ephemeralPropertyMapperAffectsCharacters = null;
        this.ephemeralPropertyMapperAffectsOlderYoungerThan = null;
        this.ephemeralPropertyMapperAffectsParticlesFrom = null;
        this.ephemeralPropertyMapperAffectsSelectionMap = null;
        this.ephemeralPropertyMapperBlueMax = null;
        this.ephemeralPropertyMapperBlueMin = null;
        this.ephemeralPropertyMapperBlueOperator = null;
        this.ephemeralPropertyMapperGreenMax = null;
        this.ephemeralPropertyMapperGreenMin = null;
        this.ephemeralPropertyMapperGreenOperator = null;
        this.ephemeralPropertyMapperMapBlueTo = null;
        this.ephemeralPropertyMapperMapGreenTo = null;
        this.ephemeralPropertyMapperMapRedTo = null;
        this.ephemeralPropertyMapperRedMax = null;
        this.ephemeralPropertyMapperRedMin = null;
        this.ephemeralPropertyMapperRedOperator = null;
        this.ephemeralPropertyMapperUseLayerAsMap = null;
        this.gravityAffectsAgeFeather = gravityAffectsAgeFeather;
        this.gravityAffectsCharacters = gravityAffectsCharacters;
        this.gravityAffectsOlderYoungerThan = gravityAffectsOlderYoungerThan;
        this.gravityAffectsParticlesFrom = gravityAffectsParticlesFrom;
        this.gravityAffectsSelectionMap = gravityAffectsSelectionMap;
        this.gravityGravityDirection = gravityGravityDirection;
        this.gravityGravityForce = gravityGravityForce;
        this.gravityGravityForceRandomSpread = gravityGravityForceRandomSpread;
        this.gridGridColor = gridGridColor;
        this.gridGridHeight = gridGridHeight;
        this.gridGridParticleRadius = gridGridParticleRadius;
        this.gridGridPosition = gridGridPosition;
        this.gridGridWidth = gridGridWidth;
        this.gridParticlesAcross = gridParticlesAcross;
        this.gridParticlesDown = gridParticlesDown;
        this.layerExploderExplodeLayer = layerExploderExplodeLayer;
        this.layerExploderRadiusOfNewParticles = layerExploderRadiusOfNewParticles;
        this.layerExploderVelocityDispersion = layerExploderVelocityDispersion;
        this.layerMapAffectsAgeFeather = layerMapAffectsAgeFeather;
        this.layerMapAffectsCharacters = layerMapAffectsCharacters;
        this.layerMapAffectsOlderYoungerThan = layerMapAffectsOlderYoungerThan;
        this.layerMapAffectsParticlesFrom = layerMapAffectsParticlesFrom;
        this.layerMapAffectsSelectionMap = layerMapAffectsSelectionMap;
        this.layerMapLayerMapLayer = layerMapLayerMapLayer;
        this.layerMapTimeOffset = layerMapTimeOffset;
        this.layerMapTimeOffsetType = layerMapTimeOffsetType;
        this.optionsAutoOrientRotation = optionsAutoOrientRotation;
        this.optionsCannonText = optionsCannonText;
        this.optionsGridText = optionsGridText;
        this.particleExploderAffectsAgeFeather = particleExploderAffectsAgeFeather;
        this.particleExploderAffectsCharacters = particleExploderAffectsCharacters;
        this.particleExploderAffectsOlderYoungerThan = particleExploderAffectsOlderYoungerThan;
        this.particleExploderAffectsParticlesFrom = particleExploderAffectsParticlesFrom;
        this.particleExploderAffectsSelectionMap = particleExploderAffectsSelectionMap;
        this.particleExploderRadiusOfNewParticles = particleExploderRadiusOfNewParticles;
        this.particleExploderVelocityDispersion = particleExploderVelocityDispersion;
        this.persistentPropertyMapperAffectsAgeFeather = null;
        this.persistentPropertyMapperAffectsCharacters = null;
        this.persistentPropertyMapperAffectsOlderYoungerThan = null;
        this.persistentPropertyMapperAffectsParticlesFrom = null;
        this.persistentPropertyMapperAffectsSelectionMap = null;
        this.persistentPropertyMapperBlueMax = null;
        this.persistentPropertyMapperBlueMin = persistentPropertyMapperBlueMin;
        this.persistentPropertyMapperGreenMax = persistentPropertyMapperGreenMax;
        this.persistentPropertyMapperGreenMin = persistentPropertyMapperGreenMin;
        this.persistentPropertyMapperMapBlueTo = persistentPropertyMapperMapBlueTo;
        this.persistentPropertyMapperMapGreenTo = persistentPropertyMapperMapGreenTo;
        this.persistentPropertyMapperMapRedTo = persistentPropertyMapperMapRedTo;
        this.persistentPropertyMapperRedMax = persistentPropertyMapperRedMax;
        this.persistentPropertyMapperRedMin = persistentPropertyMapperRedMin;
        this.persistentPropertyMapperUseLayerAsMap = persistentPropertyMapperUseLayerAsMap;
        this.randomSeed = null;
        this.repelAffectsAgeFeather = repelAffectsAgeFeather;
        this.repelAffectsCharacters = repelAffectsCharacters;
        this.repelAffectsOlderYoungerThan = repelAffectsOlderYoungerThan;
        this.repelAffectsParticlesFrom = repelAffectsParticlesFrom;
        this.repelAffectsSelectionMap = repelAffectsSelectionMap;
        this.repelRepelForce = repelRepelForce;
        this.repelRepelForceRadius = repelRepelForceRadius;
        this.repelRepellerAgeFeather = repelRepellerAgeFeather;
        this.repelRepellerCharacters = repelRepellerCharacters;
        this.repelRepellerOlderYoungerThan = repelRepellerOlderYoungerThan;
        this.repelRepellerParticlesFrom = repelRepellerParticlesFrom;
        this.repelRepellerSelectionMap = repelRepellerSelectionMap;
        this.wallAffectsAgeFeather = wallAffectsAgeFeather;
        this.wallAffectsCharacters = wallAffectsCharacters;
        this.wallAffectsOlderYoungerThan = wallAffectsOlderYoungerThan;
        this.wallAffectsParticlesFrom = wallAffectsParticlesFrom;
        this.wallAffectsSelectionMap = wallAffectsSelectionMap;
        this.wallWallBoundary = wallWallBoundary;
    }

    /**
     * Creates options for `CreateParticlePlaygroundOptions` with positional values.
     */
    public CreateParticlePlaygroundOptions(String optionsCannonText, String optionsGridText, Boolean optionsAutoOrientRotation, Vector2 cannonCannonPosition, Double cannonBarrelRadius, Double cannonParticlesPerSecond, Double cannonBarrelAngle, Double cannonDirectionRandomSpread, Double cannonVelocity, Double cannonVelocityRandomSpread, Color4 cannonCannonColor, Double cannonCannonParticleRadius, Vector2 gridGridPosition, Double gridGridWidth, Double gridGridHeight, Double gridParticlesAcross, Double gridParticlesDown, Color4 gridGridColor, Double gridGridParticleRadius, Integer layerExploderExplodeLayer, Double layerExploderRadiusOfNewParticles, Double layerExploderVelocityDispersion, Double particleExploderRadiusOfNewParticles, Double particleExploderVelocityDispersion, Long particleExploderAffectsParticlesFrom, Integer particleExploderAffectsSelectionMap, String particleExploderAffectsCharacters, Double particleExploderAffectsOlderYoungerThan, Double particleExploderAffectsAgeFeather, Integer layerMapLayerMapLayer, Long layerMapTimeOffsetType, Double layerMapTimeOffset, Long layerMapAffectsParticlesFrom, Integer layerMapAffectsSelectionMap, String layerMapAffectsCharacters, Double layerMapAffectsOlderYoungerThan, Double layerMapAffectsAgeFeather, Double gravityGravityForce, Double gravityGravityForceRandomSpread, Double gravityGravityDirection, Long gravityAffectsParticlesFrom, Integer gravityAffectsSelectionMap, String gravityAffectsCharacters, Double gravityAffectsOlderYoungerThan, Double gravityAffectsAgeFeather, Double repelRepelForce, Double repelRepelForceRadius, Long repelRepellerParticlesFrom, Integer repelRepellerSelectionMap, String repelRepellerCharacters, Double repelRepellerOlderYoungerThan, Double repelRepellerAgeFeather, Long repelAffectsParticlesFrom, Integer repelAffectsSelectionMap, String repelAffectsCharacters, Double repelAffectsOlderYoungerThan, Double repelAffectsAgeFeather, Double wallWallBoundary, Long wallAffectsParticlesFrom, Integer wallAffectsSelectionMap, String wallAffectsCharacters, Double wallAffectsOlderYoungerThan, Double wallAffectsAgeFeather, Integer persistentPropertyMapperUseLayerAsMap, Long persistentPropertyMapperMapRedTo, Double persistentPropertyMapperRedMin, Double persistentPropertyMapperRedMax, Long persistentPropertyMapperMapGreenTo, Double persistentPropertyMapperGreenMin, Double persistentPropertyMapperGreenMax, Long persistentPropertyMapperMapBlueTo, Double persistentPropertyMapperBlueMin, Double persistentPropertyMapperBlueMax) {
        this.cannonBarrelAngle = cannonBarrelAngle;
        this.cannonBarrelRadius = cannonBarrelRadius;
        this.cannonCannonColor = cannonCannonColor;
        this.cannonCannonParticleRadius = cannonCannonParticleRadius;
        this.cannonCannonPosition = cannonCannonPosition;
        this.cannonDirectionRandomSpread = cannonDirectionRandomSpread;
        this.cannonParticlesPerSecond = cannonParticlesPerSecond;
        this.cannonVelocity = cannonVelocity;
        this.cannonVelocityRandomSpread = cannonVelocityRandomSpread;
        this.ephemeralPropertyMapperAffectsAgeFeather = null;
        this.ephemeralPropertyMapperAffectsCharacters = null;
        this.ephemeralPropertyMapperAffectsOlderYoungerThan = null;
        this.ephemeralPropertyMapperAffectsParticlesFrom = null;
        this.ephemeralPropertyMapperAffectsSelectionMap = null;
        this.ephemeralPropertyMapperBlueMax = null;
        this.ephemeralPropertyMapperBlueMin = null;
        this.ephemeralPropertyMapperBlueOperator = null;
        this.ephemeralPropertyMapperGreenMax = null;
        this.ephemeralPropertyMapperGreenMin = null;
        this.ephemeralPropertyMapperGreenOperator = null;
        this.ephemeralPropertyMapperMapBlueTo = null;
        this.ephemeralPropertyMapperMapGreenTo = null;
        this.ephemeralPropertyMapperMapRedTo = null;
        this.ephemeralPropertyMapperRedMax = null;
        this.ephemeralPropertyMapperRedMin = null;
        this.ephemeralPropertyMapperRedOperator = null;
        this.ephemeralPropertyMapperUseLayerAsMap = null;
        this.gravityAffectsAgeFeather = gravityAffectsAgeFeather;
        this.gravityAffectsCharacters = gravityAffectsCharacters;
        this.gravityAffectsOlderYoungerThan = gravityAffectsOlderYoungerThan;
        this.gravityAffectsParticlesFrom = gravityAffectsParticlesFrom;
        this.gravityAffectsSelectionMap = gravityAffectsSelectionMap;
        this.gravityGravityDirection = gravityGravityDirection;
        this.gravityGravityForce = gravityGravityForce;
        this.gravityGravityForceRandomSpread = gravityGravityForceRandomSpread;
        this.gridGridColor = gridGridColor;
        this.gridGridHeight = gridGridHeight;
        this.gridGridParticleRadius = gridGridParticleRadius;
        this.gridGridPosition = gridGridPosition;
        this.gridGridWidth = gridGridWidth;
        this.gridParticlesAcross = gridParticlesAcross;
        this.gridParticlesDown = gridParticlesDown;
        this.layerExploderExplodeLayer = layerExploderExplodeLayer;
        this.layerExploderRadiusOfNewParticles = layerExploderRadiusOfNewParticles;
        this.layerExploderVelocityDispersion = layerExploderVelocityDispersion;
        this.layerMapAffectsAgeFeather = layerMapAffectsAgeFeather;
        this.layerMapAffectsCharacters = layerMapAffectsCharacters;
        this.layerMapAffectsOlderYoungerThan = layerMapAffectsOlderYoungerThan;
        this.layerMapAffectsParticlesFrom = layerMapAffectsParticlesFrom;
        this.layerMapAffectsSelectionMap = layerMapAffectsSelectionMap;
        this.layerMapLayerMapLayer = layerMapLayerMapLayer;
        this.layerMapTimeOffset = layerMapTimeOffset;
        this.layerMapTimeOffsetType = layerMapTimeOffsetType;
        this.optionsAutoOrientRotation = optionsAutoOrientRotation;
        this.optionsCannonText = optionsCannonText;
        this.optionsGridText = optionsGridText;
        this.particleExploderAffectsAgeFeather = particleExploderAffectsAgeFeather;
        this.particleExploderAffectsCharacters = particleExploderAffectsCharacters;
        this.particleExploderAffectsOlderYoungerThan = particleExploderAffectsOlderYoungerThan;
        this.particleExploderAffectsParticlesFrom = particleExploderAffectsParticlesFrom;
        this.particleExploderAffectsSelectionMap = particleExploderAffectsSelectionMap;
        this.particleExploderRadiusOfNewParticles = particleExploderRadiusOfNewParticles;
        this.particleExploderVelocityDispersion = particleExploderVelocityDispersion;
        this.persistentPropertyMapperAffectsAgeFeather = null;
        this.persistentPropertyMapperAffectsCharacters = null;
        this.persistentPropertyMapperAffectsOlderYoungerThan = null;
        this.persistentPropertyMapperAffectsParticlesFrom = null;
        this.persistentPropertyMapperAffectsSelectionMap = null;
        this.persistentPropertyMapperBlueMax = persistentPropertyMapperBlueMax;
        this.persistentPropertyMapperBlueMin = persistentPropertyMapperBlueMin;
        this.persistentPropertyMapperGreenMax = persistentPropertyMapperGreenMax;
        this.persistentPropertyMapperGreenMin = persistentPropertyMapperGreenMin;
        this.persistentPropertyMapperMapBlueTo = persistentPropertyMapperMapBlueTo;
        this.persistentPropertyMapperMapGreenTo = persistentPropertyMapperMapGreenTo;
        this.persistentPropertyMapperMapRedTo = persistentPropertyMapperMapRedTo;
        this.persistentPropertyMapperRedMax = persistentPropertyMapperRedMax;
        this.persistentPropertyMapperRedMin = persistentPropertyMapperRedMin;
        this.persistentPropertyMapperUseLayerAsMap = persistentPropertyMapperUseLayerAsMap;
        this.randomSeed = null;
        this.repelAffectsAgeFeather = repelAffectsAgeFeather;
        this.repelAffectsCharacters = repelAffectsCharacters;
        this.repelAffectsOlderYoungerThan = repelAffectsOlderYoungerThan;
        this.repelAffectsParticlesFrom = repelAffectsParticlesFrom;
        this.repelAffectsSelectionMap = repelAffectsSelectionMap;
        this.repelRepelForce = repelRepelForce;
        this.repelRepelForceRadius = repelRepelForceRadius;
        this.repelRepellerAgeFeather = repelRepellerAgeFeather;
        this.repelRepellerCharacters = repelRepellerCharacters;
        this.repelRepellerOlderYoungerThan = repelRepellerOlderYoungerThan;
        this.repelRepellerParticlesFrom = repelRepellerParticlesFrom;
        this.repelRepellerSelectionMap = repelRepellerSelectionMap;
        this.wallAffectsAgeFeather = wallAffectsAgeFeather;
        this.wallAffectsCharacters = wallAffectsCharacters;
        this.wallAffectsOlderYoungerThan = wallAffectsOlderYoungerThan;
        this.wallAffectsParticlesFrom = wallAffectsParticlesFrom;
        this.wallAffectsSelectionMap = wallAffectsSelectionMap;
        this.wallWallBoundary = wallWallBoundary;
    }

    /**
     * Creates options for `CreateParticlePlaygroundOptions` with positional values.
     */
    public CreateParticlePlaygroundOptions(String optionsCannonText, String optionsGridText, Boolean optionsAutoOrientRotation, Vector2 cannonCannonPosition, Double cannonBarrelRadius, Double cannonParticlesPerSecond, Double cannonBarrelAngle, Double cannonDirectionRandomSpread, Double cannonVelocity, Double cannonVelocityRandomSpread, Color4 cannonCannonColor, Double cannonCannonParticleRadius, Vector2 gridGridPosition, Double gridGridWidth, Double gridGridHeight, Double gridParticlesAcross, Double gridParticlesDown, Color4 gridGridColor, Double gridGridParticleRadius, Integer layerExploderExplodeLayer, Double layerExploderRadiusOfNewParticles, Double layerExploderVelocityDispersion, Double particleExploderRadiusOfNewParticles, Double particleExploderVelocityDispersion, Long particleExploderAffectsParticlesFrom, Integer particleExploderAffectsSelectionMap, String particleExploderAffectsCharacters, Double particleExploderAffectsOlderYoungerThan, Double particleExploderAffectsAgeFeather, Integer layerMapLayerMapLayer, Long layerMapTimeOffsetType, Double layerMapTimeOffset, Long layerMapAffectsParticlesFrom, Integer layerMapAffectsSelectionMap, String layerMapAffectsCharacters, Double layerMapAffectsOlderYoungerThan, Double layerMapAffectsAgeFeather, Double gravityGravityForce, Double gravityGravityForceRandomSpread, Double gravityGravityDirection, Long gravityAffectsParticlesFrom, Integer gravityAffectsSelectionMap, String gravityAffectsCharacters, Double gravityAffectsOlderYoungerThan, Double gravityAffectsAgeFeather, Double repelRepelForce, Double repelRepelForceRadius, Long repelRepellerParticlesFrom, Integer repelRepellerSelectionMap, String repelRepellerCharacters, Double repelRepellerOlderYoungerThan, Double repelRepellerAgeFeather, Long repelAffectsParticlesFrom, Integer repelAffectsSelectionMap, String repelAffectsCharacters, Double repelAffectsOlderYoungerThan, Double repelAffectsAgeFeather, Double wallWallBoundary, Long wallAffectsParticlesFrom, Integer wallAffectsSelectionMap, String wallAffectsCharacters, Double wallAffectsOlderYoungerThan, Double wallAffectsAgeFeather, Integer persistentPropertyMapperUseLayerAsMap, Long persistentPropertyMapperMapRedTo, Double persistentPropertyMapperRedMin, Double persistentPropertyMapperRedMax, Long persistentPropertyMapperMapGreenTo, Double persistentPropertyMapperGreenMin, Double persistentPropertyMapperGreenMax, Long persistentPropertyMapperMapBlueTo, Double persistentPropertyMapperBlueMin, Double persistentPropertyMapperBlueMax, Long persistentPropertyMapperAffectsParticlesFrom) {
        this.cannonBarrelAngle = cannonBarrelAngle;
        this.cannonBarrelRadius = cannonBarrelRadius;
        this.cannonCannonColor = cannonCannonColor;
        this.cannonCannonParticleRadius = cannonCannonParticleRadius;
        this.cannonCannonPosition = cannonCannonPosition;
        this.cannonDirectionRandomSpread = cannonDirectionRandomSpread;
        this.cannonParticlesPerSecond = cannonParticlesPerSecond;
        this.cannonVelocity = cannonVelocity;
        this.cannonVelocityRandomSpread = cannonVelocityRandomSpread;
        this.ephemeralPropertyMapperAffectsAgeFeather = null;
        this.ephemeralPropertyMapperAffectsCharacters = null;
        this.ephemeralPropertyMapperAffectsOlderYoungerThan = null;
        this.ephemeralPropertyMapperAffectsParticlesFrom = null;
        this.ephemeralPropertyMapperAffectsSelectionMap = null;
        this.ephemeralPropertyMapperBlueMax = null;
        this.ephemeralPropertyMapperBlueMin = null;
        this.ephemeralPropertyMapperBlueOperator = null;
        this.ephemeralPropertyMapperGreenMax = null;
        this.ephemeralPropertyMapperGreenMin = null;
        this.ephemeralPropertyMapperGreenOperator = null;
        this.ephemeralPropertyMapperMapBlueTo = null;
        this.ephemeralPropertyMapperMapGreenTo = null;
        this.ephemeralPropertyMapperMapRedTo = null;
        this.ephemeralPropertyMapperRedMax = null;
        this.ephemeralPropertyMapperRedMin = null;
        this.ephemeralPropertyMapperRedOperator = null;
        this.ephemeralPropertyMapperUseLayerAsMap = null;
        this.gravityAffectsAgeFeather = gravityAffectsAgeFeather;
        this.gravityAffectsCharacters = gravityAffectsCharacters;
        this.gravityAffectsOlderYoungerThan = gravityAffectsOlderYoungerThan;
        this.gravityAffectsParticlesFrom = gravityAffectsParticlesFrom;
        this.gravityAffectsSelectionMap = gravityAffectsSelectionMap;
        this.gravityGravityDirection = gravityGravityDirection;
        this.gravityGravityForce = gravityGravityForce;
        this.gravityGravityForceRandomSpread = gravityGravityForceRandomSpread;
        this.gridGridColor = gridGridColor;
        this.gridGridHeight = gridGridHeight;
        this.gridGridParticleRadius = gridGridParticleRadius;
        this.gridGridPosition = gridGridPosition;
        this.gridGridWidth = gridGridWidth;
        this.gridParticlesAcross = gridParticlesAcross;
        this.gridParticlesDown = gridParticlesDown;
        this.layerExploderExplodeLayer = layerExploderExplodeLayer;
        this.layerExploderRadiusOfNewParticles = layerExploderRadiusOfNewParticles;
        this.layerExploderVelocityDispersion = layerExploderVelocityDispersion;
        this.layerMapAffectsAgeFeather = layerMapAffectsAgeFeather;
        this.layerMapAffectsCharacters = layerMapAffectsCharacters;
        this.layerMapAffectsOlderYoungerThan = layerMapAffectsOlderYoungerThan;
        this.layerMapAffectsParticlesFrom = layerMapAffectsParticlesFrom;
        this.layerMapAffectsSelectionMap = layerMapAffectsSelectionMap;
        this.layerMapLayerMapLayer = layerMapLayerMapLayer;
        this.layerMapTimeOffset = layerMapTimeOffset;
        this.layerMapTimeOffsetType = layerMapTimeOffsetType;
        this.optionsAutoOrientRotation = optionsAutoOrientRotation;
        this.optionsCannonText = optionsCannonText;
        this.optionsGridText = optionsGridText;
        this.particleExploderAffectsAgeFeather = particleExploderAffectsAgeFeather;
        this.particleExploderAffectsCharacters = particleExploderAffectsCharacters;
        this.particleExploderAffectsOlderYoungerThan = particleExploderAffectsOlderYoungerThan;
        this.particleExploderAffectsParticlesFrom = particleExploderAffectsParticlesFrom;
        this.particleExploderAffectsSelectionMap = particleExploderAffectsSelectionMap;
        this.particleExploderRadiusOfNewParticles = particleExploderRadiusOfNewParticles;
        this.particleExploderVelocityDispersion = particleExploderVelocityDispersion;
        this.persistentPropertyMapperAffectsAgeFeather = null;
        this.persistentPropertyMapperAffectsCharacters = null;
        this.persistentPropertyMapperAffectsOlderYoungerThan = null;
        this.persistentPropertyMapperAffectsParticlesFrom = persistentPropertyMapperAffectsParticlesFrom;
        this.persistentPropertyMapperAffectsSelectionMap = null;
        this.persistentPropertyMapperBlueMax = persistentPropertyMapperBlueMax;
        this.persistentPropertyMapperBlueMin = persistentPropertyMapperBlueMin;
        this.persistentPropertyMapperGreenMax = persistentPropertyMapperGreenMax;
        this.persistentPropertyMapperGreenMin = persistentPropertyMapperGreenMin;
        this.persistentPropertyMapperMapBlueTo = persistentPropertyMapperMapBlueTo;
        this.persistentPropertyMapperMapGreenTo = persistentPropertyMapperMapGreenTo;
        this.persistentPropertyMapperMapRedTo = persistentPropertyMapperMapRedTo;
        this.persistentPropertyMapperRedMax = persistentPropertyMapperRedMax;
        this.persistentPropertyMapperRedMin = persistentPropertyMapperRedMin;
        this.persistentPropertyMapperUseLayerAsMap = persistentPropertyMapperUseLayerAsMap;
        this.randomSeed = null;
        this.repelAffectsAgeFeather = repelAffectsAgeFeather;
        this.repelAffectsCharacters = repelAffectsCharacters;
        this.repelAffectsOlderYoungerThan = repelAffectsOlderYoungerThan;
        this.repelAffectsParticlesFrom = repelAffectsParticlesFrom;
        this.repelAffectsSelectionMap = repelAffectsSelectionMap;
        this.repelRepelForce = repelRepelForce;
        this.repelRepelForceRadius = repelRepelForceRadius;
        this.repelRepellerAgeFeather = repelRepellerAgeFeather;
        this.repelRepellerCharacters = repelRepellerCharacters;
        this.repelRepellerOlderYoungerThan = repelRepellerOlderYoungerThan;
        this.repelRepellerParticlesFrom = repelRepellerParticlesFrom;
        this.repelRepellerSelectionMap = repelRepellerSelectionMap;
        this.wallAffectsAgeFeather = wallAffectsAgeFeather;
        this.wallAffectsCharacters = wallAffectsCharacters;
        this.wallAffectsOlderYoungerThan = wallAffectsOlderYoungerThan;
        this.wallAffectsParticlesFrom = wallAffectsParticlesFrom;
        this.wallAffectsSelectionMap = wallAffectsSelectionMap;
        this.wallWallBoundary = wallWallBoundary;
    }

    /**
     * Creates options for `CreateParticlePlaygroundOptions` with positional values.
     */
    public CreateParticlePlaygroundOptions(String optionsCannonText, String optionsGridText, Boolean optionsAutoOrientRotation, Vector2 cannonCannonPosition, Double cannonBarrelRadius, Double cannonParticlesPerSecond, Double cannonBarrelAngle, Double cannonDirectionRandomSpread, Double cannonVelocity, Double cannonVelocityRandomSpread, Color4 cannonCannonColor, Double cannonCannonParticleRadius, Vector2 gridGridPosition, Double gridGridWidth, Double gridGridHeight, Double gridParticlesAcross, Double gridParticlesDown, Color4 gridGridColor, Double gridGridParticleRadius, Integer layerExploderExplodeLayer, Double layerExploderRadiusOfNewParticles, Double layerExploderVelocityDispersion, Double particleExploderRadiusOfNewParticles, Double particleExploderVelocityDispersion, Long particleExploderAffectsParticlesFrom, Integer particleExploderAffectsSelectionMap, String particleExploderAffectsCharacters, Double particleExploderAffectsOlderYoungerThan, Double particleExploderAffectsAgeFeather, Integer layerMapLayerMapLayer, Long layerMapTimeOffsetType, Double layerMapTimeOffset, Long layerMapAffectsParticlesFrom, Integer layerMapAffectsSelectionMap, String layerMapAffectsCharacters, Double layerMapAffectsOlderYoungerThan, Double layerMapAffectsAgeFeather, Double gravityGravityForce, Double gravityGravityForceRandomSpread, Double gravityGravityDirection, Long gravityAffectsParticlesFrom, Integer gravityAffectsSelectionMap, String gravityAffectsCharacters, Double gravityAffectsOlderYoungerThan, Double gravityAffectsAgeFeather, Double repelRepelForce, Double repelRepelForceRadius, Long repelRepellerParticlesFrom, Integer repelRepellerSelectionMap, String repelRepellerCharacters, Double repelRepellerOlderYoungerThan, Double repelRepellerAgeFeather, Long repelAffectsParticlesFrom, Integer repelAffectsSelectionMap, String repelAffectsCharacters, Double repelAffectsOlderYoungerThan, Double repelAffectsAgeFeather, Double wallWallBoundary, Long wallAffectsParticlesFrom, Integer wallAffectsSelectionMap, String wallAffectsCharacters, Double wallAffectsOlderYoungerThan, Double wallAffectsAgeFeather, Integer persistentPropertyMapperUseLayerAsMap, Long persistentPropertyMapperMapRedTo, Double persistentPropertyMapperRedMin, Double persistentPropertyMapperRedMax, Long persistentPropertyMapperMapGreenTo, Double persistentPropertyMapperGreenMin, Double persistentPropertyMapperGreenMax, Long persistentPropertyMapperMapBlueTo, Double persistentPropertyMapperBlueMin, Double persistentPropertyMapperBlueMax, Long persistentPropertyMapperAffectsParticlesFrom, Integer persistentPropertyMapperAffectsSelectionMap) {
        this.cannonBarrelAngle = cannonBarrelAngle;
        this.cannonBarrelRadius = cannonBarrelRadius;
        this.cannonCannonColor = cannonCannonColor;
        this.cannonCannonParticleRadius = cannonCannonParticleRadius;
        this.cannonCannonPosition = cannonCannonPosition;
        this.cannonDirectionRandomSpread = cannonDirectionRandomSpread;
        this.cannonParticlesPerSecond = cannonParticlesPerSecond;
        this.cannonVelocity = cannonVelocity;
        this.cannonVelocityRandomSpread = cannonVelocityRandomSpread;
        this.ephemeralPropertyMapperAffectsAgeFeather = null;
        this.ephemeralPropertyMapperAffectsCharacters = null;
        this.ephemeralPropertyMapperAffectsOlderYoungerThan = null;
        this.ephemeralPropertyMapperAffectsParticlesFrom = null;
        this.ephemeralPropertyMapperAffectsSelectionMap = null;
        this.ephemeralPropertyMapperBlueMax = null;
        this.ephemeralPropertyMapperBlueMin = null;
        this.ephemeralPropertyMapperBlueOperator = null;
        this.ephemeralPropertyMapperGreenMax = null;
        this.ephemeralPropertyMapperGreenMin = null;
        this.ephemeralPropertyMapperGreenOperator = null;
        this.ephemeralPropertyMapperMapBlueTo = null;
        this.ephemeralPropertyMapperMapGreenTo = null;
        this.ephemeralPropertyMapperMapRedTo = null;
        this.ephemeralPropertyMapperRedMax = null;
        this.ephemeralPropertyMapperRedMin = null;
        this.ephemeralPropertyMapperRedOperator = null;
        this.ephemeralPropertyMapperUseLayerAsMap = null;
        this.gravityAffectsAgeFeather = gravityAffectsAgeFeather;
        this.gravityAffectsCharacters = gravityAffectsCharacters;
        this.gravityAffectsOlderYoungerThan = gravityAffectsOlderYoungerThan;
        this.gravityAffectsParticlesFrom = gravityAffectsParticlesFrom;
        this.gravityAffectsSelectionMap = gravityAffectsSelectionMap;
        this.gravityGravityDirection = gravityGravityDirection;
        this.gravityGravityForce = gravityGravityForce;
        this.gravityGravityForceRandomSpread = gravityGravityForceRandomSpread;
        this.gridGridColor = gridGridColor;
        this.gridGridHeight = gridGridHeight;
        this.gridGridParticleRadius = gridGridParticleRadius;
        this.gridGridPosition = gridGridPosition;
        this.gridGridWidth = gridGridWidth;
        this.gridParticlesAcross = gridParticlesAcross;
        this.gridParticlesDown = gridParticlesDown;
        this.layerExploderExplodeLayer = layerExploderExplodeLayer;
        this.layerExploderRadiusOfNewParticles = layerExploderRadiusOfNewParticles;
        this.layerExploderVelocityDispersion = layerExploderVelocityDispersion;
        this.layerMapAffectsAgeFeather = layerMapAffectsAgeFeather;
        this.layerMapAffectsCharacters = layerMapAffectsCharacters;
        this.layerMapAffectsOlderYoungerThan = layerMapAffectsOlderYoungerThan;
        this.layerMapAffectsParticlesFrom = layerMapAffectsParticlesFrom;
        this.layerMapAffectsSelectionMap = layerMapAffectsSelectionMap;
        this.layerMapLayerMapLayer = layerMapLayerMapLayer;
        this.layerMapTimeOffset = layerMapTimeOffset;
        this.layerMapTimeOffsetType = layerMapTimeOffsetType;
        this.optionsAutoOrientRotation = optionsAutoOrientRotation;
        this.optionsCannonText = optionsCannonText;
        this.optionsGridText = optionsGridText;
        this.particleExploderAffectsAgeFeather = particleExploderAffectsAgeFeather;
        this.particleExploderAffectsCharacters = particleExploderAffectsCharacters;
        this.particleExploderAffectsOlderYoungerThan = particleExploderAffectsOlderYoungerThan;
        this.particleExploderAffectsParticlesFrom = particleExploderAffectsParticlesFrom;
        this.particleExploderAffectsSelectionMap = particleExploderAffectsSelectionMap;
        this.particleExploderRadiusOfNewParticles = particleExploderRadiusOfNewParticles;
        this.particleExploderVelocityDispersion = particleExploderVelocityDispersion;
        this.persistentPropertyMapperAffectsAgeFeather = null;
        this.persistentPropertyMapperAffectsCharacters = null;
        this.persistentPropertyMapperAffectsOlderYoungerThan = null;
        this.persistentPropertyMapperAffectsParticlesFrom = persistentPropertyMapperAffectsParticlesFrom;
        this.persistentPropertyMapperAffectsSelectionMap = persistentPropertyMapperAffectsSelectionMap;
        this.persistentPropertyMapperBlueMax = persistentPropertyMapperBlueMax;
        this.persistentPropertyMapperBlueMin = persistentPropertyMapperBlueMin;
        this.persistentPropertyMapperGreenMax = persistentPropertyMapperGreenMax;
        this.persistentPropertyMapperGreenMin = persistentPropertyMapperGreenMin;
        this.persistentPropertyMapperMapBlueTo = persistentPropertyMapperMapBlueTo;
        this.persistentPropertyMapperMapGreenTo = persistentPropertyMapperMapGreenTo;
        this.persistentPropertyMapperMapRedTo = persistentPropertyMapperMapRedTo;
        this.persistentPropertyMapperRedMax = persistentPropertyMapperRedMax;
        this.persistentPropertyMapperRedMin = persistentPropertyMapperRedMin;
        this.persistentPropertyMapperUseLayerAsMap = persistentPropertyMapperUseLayerAsMap;
        this.randomSeed = null;
        this.repelAffectsAgeFeather = repelAffectsAgeFeather;
        this.repelAffectsCharacters = repelAffectsCharacters;
        this.repelAffectsOlderYoungerThan = repelAffectsOlderYoungerThan;
        this.repelAffectsParticlesFrom = repelAffectsParticlesFrom;
        this.repelAffectsSelectionMap = repelAffectsSelectionMap;
        this.repelRepelForce = repelRepelForce;
        this.repelRepelForceRadius = repelRepelForceRadius;
        this.repelRepellerAgeFeather = repelRepellerAgeFeather;
        this.repelRepellerCharacters = repelRepellerCharacters;
        this.repelRepellerOlderYoungerThan = repelRepellerOlderYoungerThan;
        this.repelRepellerParticlesFrom = repelRepellerParticlesFrom;
        this.repelRepellerSelectionMap = repelRepellerSelectionMap;
        this.wallAffectsAgeFeather = wallAffectsAgeFeather;
        this.wallAffectsCharacters = wallAffectsCharacters;
        this.wallAffectsOlderYoungerThan = wallAffectsOlderYoungerThan;
        this.wallAffectsParticlesFrom = wallAffectsParticlesFrom;
        this.wallAffectsSelectionMap = wallAffectsSelectionMap;
        this.wallWallBoundary = wallWallBoundary;
    }

    /**
     * Creates options for `CreateParticlePlaygroundOptions` with positional values.
     */
    public CreateParticlePlaygroundOptions(String optionsCannonText, String optionsGridText, Boolean optionsAutoOrientRotation, Vector2 cannonCannonPosition, Double cannonBarrelRadius, Double cannonParticlesPerSecond, Double cannonBarrelAngle, Double cannonDirectionRandomSpread, Double cannonVelocity, Double cannonVelocityRandomSpread, Color4 cannonCannonColor, Double cannonCannonParticleRadius, Vector2 gridGridPosition, Double gridGridWidth, Double gridGridHeight, Double gridParticlesAcross, Double gridParticlesDown, Color4 gridGridColor, Double gridGridParticleRadius, Integer layerExploderExplodeLayer, Double layerExploderRadiusOfNewParticles, Double layerExploderVelocityDispersion, Double particleExploderRadiusOfNewParticles, Double particleExploderVelocityDispersion, Long particleExploderAffectsParticlesFrom, Integer particleExploderAffectsSelectionMap, String particleExploderAffectsCharacters, Double particleExploderAffectsOlderYoungerThan, Double particleExploderAffectsAgeFeather, Integer layerMapLayerMapLayer, Long layerMapTimeOffsetType, Double layerMapTimeOffset, Long layerMapAffectsParticlesFrom, Integer layerMapAffectsSelectionMap, String layerMapAffectsCharacters, Double layerMapAffectsOlderYoungerThan, Double layerMapAffectsAgeFeather, Double gravityGravityForce, Double gravityGravityForceRandomSpread, Double gravityGravityDirection, Long gravityAffectsParticlesFrom, Integer gravityAffectsSelectionMap, String gravityAffectsCharacters, Double gravityAffectsOlderYoungerThan, Double gravityAffectsAgeFeather, Double repelRepelForce, Double repelRepelForceRadius, Long repelRepellerParticlesFrom, Integer repelRepellerSelectionMap, String repelRepellerCharacters, Double repelRepellerOlderYoungerThan, Double repelRepellerAgeFeather, Long repelAffectsParticlesFrom, Integer repelAffectsSelectionMap, String repelAffectsCharacters, Double repelAffectsOlderYoungerThan, Double repelAffectsAgeFeather, Double wallWallBoundary, Long wallAffectsParticlesFrom, Integer wallAffectsSelectionMap, String wallAffectsCharacters, Double wallAffectsOlderYoungerThan, Double wallAffectsAgeFeather, Integer persistentPropertyMapperUseLayerAsMap, Long persistentPropertyMapperMapRedTo, Double persistentPropertyMapperRedMin, Double persistentPropertyMapperRedMax, Long persistentPropertyMapperMapGreenTo, Double persistentPropertyMapperGreenMin, Double persistentPropertyMapperGreenMax, Long persistentPropertyMapperMapBlueTo, Double persistentPropertyMapperBlueMin, Double persistentPropertyMapperBlueMax, Long persistentPropertyMapperAffectsParticlesFrom, Integer persistentPropertyMapperAffectsSelectionMap, String persistentPropertyMapperAffectsCharacters) {
        this.cannonBarrelAngle = cannonBarrelAngle;
        this.cannonBarrelRadius = cannonBarrelRadius;
        this.cannonCannonColor = cannonCannonColor;
        this.cannonCannonParticleRadius = cannonCannonParticleRadius;
        this.cannonCannonPosition = cannonCannonPosition;
        this.cannonDirectionRandomSpread = cannonDirectionRandomSpread;
        this.cannonParticlesPerSecond = cannonParticlesPerSecond;
        this.cannonVelocity = cannonVelocity;
        this.cannonVelocityRandomSpread = cannonVelocityRandomSpread;
        this.ephemeralPropertyMapperAffectsAgeFeather = null;
        this.ephemeralPropertyMapperAffectsCharacters = null;
        this.ephemeralPropertyMapperAffectsOlderYoungerThan = null;
        this.ephemeralPropertyMapperAffectsParticlesFrom = null;
        this.ephemeralPropertyMapperAffectsSelectionMap = null;
        this.ephemeralPropertyMapperBlueMax = null;
        this.ephemeralPropertyMapperBlueMin = null;
        this.ephemeralPropertyMapperBlueOperator = null;
        this.ephemeralPropertyMapperGreenMax = null;
        this.ephemeralPropertyMapperGreenMin = null;
        this.ephemeralPropertyMapperGreenOperator = null;
        this.ephemeralPropertyMapperMapBlueTo = null;
        this.ephemeralPropertyMapperMapGreenTo = null;
        this.ephemeralPropertyMapperMapRedTo = null;
        this.ephemeralPropertyMapperRedMax = null;
        this.ephemeralPropertyMapperRedMin = null;
        this.ephemeralPropertyMapperRedOperator = null;
        this.ephemeralPropertyMapperUseLayerAsMap = null;
        this.gravityAffectsAgeFeather = gravityAffectsAgeFeather;
        this.gravityAffectsCharacters = gravityAffectsCharacters;
        this.gravityAffectsOlderYoungerThan = gravityAffectsOlderYoungerThan;
        this.gravityAffectsParticlesFrom = gravityAffectsParticlesFrom;
        this.gravityAffectsSelectionMap = gravityAffectsSelectionMap;
        this.gravityGravityDirection = gravityGravityDirection;
        this.gravityGravityForce = gravityGravityForce;
        this.gravityGravityForceRandomSpread = gravityGravityForceRandomSpread;
        this.gridGridColor = gridGridColor;
        this.gridGridHeight = gridGridHeight;
        this.gridGridParticleRadius = gridGridParticleRadius;
        this.gridGridPosition = gridGridPosition;
        this.gridGridWidth = gridGridWidth;
        this.gridParticlesAcross = gridParticlesAcross;
        this.gridParticlesDown = gridParticlesDown;
        this.layerExploderExplodeLayer = layerExploderExplodeLayer;
        this.layerExploderRadiusOfNewParticles = layerExploderRadiusOfNewParticles;
        this.layerExploderVelocityDispersion = layerExploderVelocityDispersion;
        this.layerMapAffectsAgeFeather = layerMapAffectsAgeFeather;
        this.layerMapAffectsCharacters = layerMapAffectsCharacters;
        this.layerMapAffectsOlderYoungerThan = layerMapAffectsOlderYoungerThan;
        this.layerMapAffectsParticlesFrom = layerMapAffectsParticlesFrom;
        this.layerMapAffectsSelectionMap = layerMapAffectsSelectionMap;
        this.layerMapLayerMapLayer = layerMapLayerMapLayer;
        this.layerMapTimeOffset = layerMapTimeOffset;
        this.layerMapTimeOffsetType = layerMapTimeOffsetType;
        this.optionsAutoOrientRotation = optionsAutoOrientRotation;
        this.optionsCannonText = optionsCannonText;
        this.optionsGridText = optionsGridText;
        this.particleExploderAffectsAgeFeather = particleExploderAffectsAgeFeather;
        this.particleExploderAffectsCharacters = particleExploderAffectsCharacters;
        this.particleExploderAffectsOlderYoungerThan = particleExploderAffectsOlderYoungerThan;
        this.particleExploderAffectsParticlesFrom = particleExploderAffectsParticlesFrom;
        this.particleExploderAffectsSelectionMap = particleExploderAffectsSelectionMap;
        this.particleExploderRadiusOfNewParticles = particleExploderRadiusOfNewParticles;
        this.particleExploderVelocityDispersion = particleExploderVelocityDispersion;
        this.persistentPropertyMapperAffectsAgeFeather = null;
        this.persistentPropertyMapperAffectsCharacters = persistentPropertyMapperAffectsCharacters;
        this.persistentPropertyMapperAffectsOlderYoungerThan = null;
        this.persistentPropertyMapperAffectsParticlesFrom = persistentPropertyMapperAffectsParticlesFrom;
        this.persistentPropertyMapperAffectsSelectionMap = persistentPropertyMapperAffectsSelectionMap;
        this.persistentPropertyMapperBlueMax = persistentPropertyMapperBlueMax;
        this.persistentPropertyMapperBlueMin = persistentPropertyMapperBlueMin;
        this.persistentPropertyMapperGreenMax = persistentPropertyMapperGreenMax;
        this.persistentPropertyMapperGreenMin = persistentPropertyMapperGreenMin;
        this.persistentPropertyMapperMapBlueTo = persistentPropertyMapperMapBlueTo;
        this.persistentPropertyMapperMapGreenTo = persistentPropertyMapperMapGreenTo;
        this.persistentPropertyMapperMapRedTo = persistentPropertyMapperMapRedTo;
        this.persistentPropertyMapperRedMax = persistentPropertyMapperRedMax;
        this.persistentPropertyMapperRedMin = persistentPropertyMapperRedMin;
        this.persistentPropertyMapperUseLayerAsMap = persistentPropertyMapperUseLayerAsMap;
        this.randomSeed = null;
        this.repelAffectsAgeFeather = repelAffectsAgeFeather;
        this.repelAffectsCharacters = repelAffectsCharacters;
        this.repelAffectsOlderYoungerThan = repelAffectsOlderYoungerThan;
        this.repelAffectsParticlesFrom = repelAffectsParticlesFrom;
        this.repelAffectsSelectionMap = repelAffectsSelectionMap;
        this.repelRepelForce = repelRepelForce;
        this.repelRepelForceRadius = repelRepelForceRadius;
        this.repelRepellerAgeFeather = repelRepellerAgeFeather;
        this.repelRepellerCharacters = repelRepellerCharacters;
        this.repelRepellerOlderYoungerThan = repelRepellerOlderYoungerThan;
        this.repelRepellerParticlesFrom = repelRepellerParticlesFrom;
        this.repelRepellerSelectionMap = repelRepellerSelectionMap;
        this.wallAffectsAgeFeather = wallAffectsAgeFeather;
        this.wallAffectsCharacters = wallAffectsCharacters;
        this.wallAffectsOlderYoungerThan = wallAffectsOlderYoungerThan;
        this.wallAffectsParticlesFrom = wallAffectsParticlesFrom;
        this.wallAffectsSelectionMap = wallAffectsSelectionMap;
        this.wallWallBoundary = wallWallBoundary;
    }

    /**
     * Creates options for `CreateParticlePlaygroundOptions` with positional values.
     */
    public CreateParticlePlaygroundOptions(String optionsCannonText, String optionsGridText, Boolean optionsAutoOrientRotation, Vector2 cannonCannonPosition, Double cannonBarrelRadius, Double cannonParticlesPerSecond, Double cannonBarrelAngle, Double cannonDirectionRandomSpread, Double cannonVelocity, Double cannonVelocityRandomSpread, Color4 cannonCannonColor, Double cannonCannonParticleRadius, Vector2 gridGridPosition, Double gridGridWidth, Double gridGridHeight, Double gridParticlesAcross, Double gridParticlesDown, Color4 gridGridColor, Double gridGridParticleRadius, Integer layerExploderExplodeLayer, Double layerExploderRadiusOfNewParticles, Double layerExploderVelocityDispersion, Double particleExploderRadiusOfNewParticles, Double particleExploderVelocityDispersion, Long particleExploderAffectsParticlesFrom, Integer particleExploderAffectsSelectionMap, String particleExploderAffectsCharacters, Double particleExploderAffectsOlderYoungerThan, Double particleExploderAffectsAgeFeather, Integer layerMapLayerMapLayer, Long layerMapTimeOffsetType, Double layerMapTimeOffset, Long layerMapAffectsParticlesFrom, Integer layerMapAffectsSelectionMap, String layerMapAffectsCharacters, Double layerMapAffectsOlderYoungerThan, Double layerMapAffectsAgeFeather, Double gravityGravityForce, Double gravityGravityForceRandomSpread, Double gravityGravityDirection, Long gravityAffectsParticlesFrom, Integer gravityAffectsSelectionMap, String gravityAffectsCharacters, Double gravityAffectsOlderYoungerThan, Double gravityAffectsAgeFeather, Double repelRepelForce, Double repelRepelForceRadius, Long repelRepellerParticlesFrom, Integer repelRepellerSelectionMap, String repelRepellerCharacters, Double repelRepellerOlderYoungerThan, Double repelRepellerAgeFeather, Long repelAffectsParticlesFrom, Integer repelAffectsSelectionMap, String repelAffectsCharacters, Double repelAffectsOlderYoungerThan, Double repelAffectsAgeFeather, Double wallWallBoundary, Long wallAffectsParticlesFrom, Integer wallAffectsSelectionMap, String wallAffectsCharacters, Double wallAffectsOlderYoungerThan, Double wallAffectsAgeFeather, Integer persistentPropertyMapperUseLayerAsMap, Long persistentPropertyMapperMapRedTo, Double persistentPropertyMapperRedMin, Double persistentPropertyMapperRedMax, Long persistentPropertyMapperMapGreenTo, Double persistentPropertyMapperGreenMin, Double persistentPropertyMapperGreenMax, Long persistentPropertyMapperMapBlueTo, Double persistentPropertyMapperBlueMin, Double persistentPropertyMapperBlueMax, Long persistentPropertyMapperAffectsParticlesFrom, Integer persistentPropertyMapperAffectsSelectionMap, String persistentPropertyMapperAffectsCharacters, Double persistentPropertyMapperAffectsOlderYoungerThan) {
        this.cannonBarrelAngle = cannonBarrelAngle;
        this.cannonBarrelRadius = cannonBarrelRadius;
        this.cannonCannonColor = cannonCannonColor;
        this.cannonCannonParticleRadius = cannonCannonParticleRadius;
        this.cannonCannonPosition = cannonCannonPosition;
        this.cannonDirectionRandomSpread = cannonDirectionRandomSpread;
        this.cannonParticlesPerSecond = cannonParticlesPerSecond;
        this.cannonVelocity = cannonVelocity;
        this.cannonVelocityRandomSpread = cannonVelocityRandomSpread;
        this.ephemeralPropertyMapperAffectsAgeFeather = null;
        this.ephemeralPropertyMapperAffectsCharacters = null;
        this.ephemeralPropertyMapperAffectsOlderYoungerThan = null;
        this.ephemeralPropertyMapperAffectsParticlesFrom = null;
        this.ephemeralPropertyMapperAffectsSelectionMap = null;
        this.ephemeralPropertyMapperBlueMax = null;
        this.ephemeralPropertyMapperBlueMin = null;
        this.ephemeralPropertyMapperBlueOperator = null;
        this.ephemeralPropertyMapperGreenMax = null;
        this.ephemeralPropertyMapperGreenMin = null;
        this.ephemeralPropertyMapperGreenOperator = null;
        this.ephemeralPropertyMapperMapBlueTo = null;
        this.ephemeralPropertyMapperMapGreenTo = null;
        this.ephemeralPropertyMapperMapRedTo = null;
        this.ephemeralPropertyMapperRedMax = null;
        this.ephemeralPropertyMapperRedMin = null;
        this.ephemeralPropertyMapperRedOperator = null;
        this.ephemeralPropertyMapperUseLayerAsMap = null;
        this.gravityAffectsAgeFeather = gravityAffectsAgeFeather;
        this.gravityAffectsCharacters = gravityAffectsCharacters;
        this.gravityAffectsOlderYoungerThan = gravityAffectsOlderYoungerThan;
        this.gravityAffectsParticlesFrom = gravityAffectsParticlesFrom;
        this.gravityAffectsSelectionMap = gravityAffectsSelectionMap;
        this.gravityGravityDirection = gravityGravityDirection;
        this.gravityGravityForce = gravityGravityForce;
        this.gravityGravityForceRandomSpread = gravityGravityForceRandomSpread;
        this.gridGridColor = gridGridColor;
        this.gridGridHeight = gridGridHeight;
        this.gridGridParticleRadius = gridGridParticleRadius;
        this.gridGridPosition = gridGridPosition;
        this.gridGridWidth = gridGridWidth;
        this.gridParticlesAcross = gridParticlesAcross;
        this.gridParticlesDown = gridParticlesDown;
        this.layerExploderExplodeLayer = layerExploderExplodeLayer;
        this.layerExploderRadiusOfNewParticles = layerExploderRadiusOfNewParticles;
        this.layerExploderVelocityDispersion = layerExploderVelocityDispersion;
        this.layerMapAffectsAgeFeather = layerMapAffectsAgeFeather;
        this.layerMapAffectsCharacters = layerMapAffectsCharacters;
        this.layerMapAffectsOlderYoungerThan = layerMapAffectsOlderYoungerThan;
        this.layerMapAffectsParticlesFrom = layerMapAffectsParticlesFrom;
        this.layerMapAffectsSelectionMap = layerMapAffectsSelectionMap;
        this.layerMapLayerMapLayer = layerMapLayerMapLayer;
        this.layerMapTimeOffset = layerMapTimeOffset;
        this.layerMapTimeOffsetType = layerMapTimeOffsetType;
        this.optionsAutoOrientRotation = optionsAutoOrientRotation;
        this.optionsCannonText = optionsCannonText;
        this.optionsGridText = optionsGridText;
        this.particleExploderAffectsAgeFeather = particleExploderAffectsAgeFeather;
        this.particleExploderAffectsCharacters = particleExploderAffectsCharacters;
        this.particleExploderAffectsOlderYoungerThan = particleExploderAffectsOlderYoungerThan;
        this.particleExploderAffectsParticlesFrom = particleExploderAffectsParticlesFrom;
        this.particleExploderAffectsSelectionMap = particleExploderAffectsSelectionMap;
        this.particleExploderRadiusOfNewParticles = particleExploderRadiusOfNewParticles;
        this.particleExploderVelocityDispersion = particleExploderVelocityDispersion;
        this.persistentPropertyMapperAffectsAgeFeather = null;
        this.persistentPropertyMapperAffectsCharacters = persistentPropertyMapperAffectsCharacters;
        this.persistentPropertyMapperAffectsOlderYoungerThan = persistentPropertyMapperAffectsOlderYoungerThan;
        this.persistentPropertyMapperAffectsParticlesFrom = persistentPropertyMapperAffectsParticlesFrom;
        this.persistentPropertyMapperAffectsSelectionMap = persistentPropertyMapperAffectsSelectionMap;
        this.persistentPropertyMapperBlueMax = persistentPropertyMapperBlueMax;
        this.persistentPropertyMapperBlueMin = persistentPropertyMapperBlueMin;
        this.persistentPropertyMapperGreenMax = persistentPropertyMapperGreenMax;
        this.persistentPropertyMapperGreenMin = persistentPropertyMapperGreenMin;
        this.persistentPropertyMapperMapBlueTo = persistentPropertyMapperMapBlueTo;
        this.persistentPropertyMapperMapGreenTo = persistentPropertyMapperMapGreenTo;
        this.persistentPropertyMapperMapRedTo = persistentPropertyMapperMapRedTo;
        this.persistentPropertyMapperRedMax = persistentPropertyMapperRedMax;
        this.persistentPropertyMapperRedMin = persistentPropertyMapperRedMin;
        this.persistentPropertyMapperUseLayerAsMap = persistentPropertyMapperUseLayerAsMap;
        this.randomSeed = null;
        this.repelAffectsAgeFeather = repelAffectsAgeFeather;
        this.repelAffectsCharacters = repelAffectsCharacters;
        this.repelAffectsOlderYoungerThan = repelAffectsOlderYoungerThan;
        this.repelAffectsParticlesFrom = repelAffectsParticlesFrom;
        this.repelAffectsSelectionMap = repelAffectsSelectionMap;
        this.repelRepelForce = repelRepelForce;
        this.repelRepelForceRadius = repelRepelForceRadius;
        this.repelRepellerAgeFeather = repelRepellerAgeFeather;
        this.repelRepellerCharacters = repelRepellerCharacters;
        this.repelRepellerOlderYoungerThan = repelRepellerOlderYoungerThan;
        this.repelRepellerParticlesFrom = repelRepellerParticlesFrom;
        this.repelRepellerSelectionMap = repelRepellerSelectionMap;
        this.wallAffectsAgeFeather = wallAffectsAgeFeather;
        this.wallAffectsCharacters = wallAffectsCharacters;
        this.wallAffectsOlderYoungerThan = wallAffectsOlderYoungerThan;
        this.wallAffectsParticlesFrom = wallAffectsParticlesFrom;
        this.wallAffectsSelectionMap = wallAffectsSelectionMap;
        this.wallWallBoundary = wallWallBoundary;
    }

    /**
     * Creates options for `CreateParticlePlaygroundOptions` with positional values.
     */
    public CreateParticlePlaygroundOptions(String optionsCannonText, String optionsGridText, Boolean optionsAutoOrientRotation, Vector2 cannonCannonPosition, Double cannonBarrelRadius, Double cannonParticlesPerSecond, Double cannonBarrelAngle, Double cannonDirectionRandomSpread, Double cannonVelocity, Double cannonVelocityRandomSpread, Color4 cannonCannonColor, Double cannonCannonParticleRadius, Vector2 gridGridPosition, Double gridGridWidth, Double gridGridHeight, Double gridParticlesAcross, Double gridParticlesDown, Color4 gridGridColor, Double gridGridParticleRadius, Integer layerExploderExplodeLayer, Double layerExploderRadiusOfNewParticles, Double layerExploderVelocityDispersion, Double particleExploderRadiusOfNewParticles, Double particleExploderVelocityDispersion, Long particleExploderAffectsParticlesFrom, Integer particleExploderAffectsSelectionMap, String particleExploderAffectsCharacters, Double particleExploderAffectsOlderYoungerThan, Double particleExploderAffectsAgeFeather, Integer layerMapLayerMapLayer, Long layerMapTimeOffsetType, Double layerMapTimeOffset, Long layerMapAffectsParticlesFrom, Integer layerMapAffectsSelectionMap, String layerMapAffectsCharacters, Double layerMapAffectsOlderYoungerThan, Double layerMapAffectsAgeFeather, Double gravityGravityForce, Double gravityGravityForceRandomSpread, Double gravityGravityDirection, Long gravityAffectsParticlesFrom, Integer gravityAffectsSelectionMap, String gravityAffectsCharacters, Double gravityAffectsOlderYoungerThan, Double gravityAffectsAgeFeather, Double repelRepelForce, Double repelRepelForceRadius, Long repelRepellerParticlesFrom, Integer repelRepellerSelectionMap, String repelRepellerCharacters, Double repelRepellerOlderYoungerThan, Double repelRepellerAgeFeather, Long repelAffectsParticlesFrom, Integer repelAffectsSelectionMap, String repelAffectsCharacters, Double repelAffectsOlderYoungerThan, Double repelAffectsAgeFeather, Double wallWallBoundary, Long wallAffectsParticlesFrom, Integer wallAffectsSelectionMap, String wallAffectsCharacters, Double wallAffectsOlderYoungerThan, Double wallAffectsAgeFeather, Integer persistentPropertyMapperUseLayerAsMap, Long persistentPropertyMapperMapRedTo, Double persistentPropertyMapperRedMin, Double persistentPropertyMapperRedMax, Long persistentPropertyMapperMapGreenTo, Double persistentPropertyMapperGreenMin, Double persistentPropertyMapperGreenMax, Long persistentPropertyMapperMapBlueTo, Double persistentPropertyMapperBlueMin, Double persistentPropertyMapperBlueMax, Long persistentPropertyMapperAffectsParticlesFrom, Integer persistentPropertyMapperAffectsSelectionMap, String persistentPropertyMapperAffectsCharacters, Double persistentPropertyMapperAffectsOlderYoungerThan, Double persistentPropertyMapperAffectsAgeFeather) {
        this.cannonBarrelAngle = cannonBarrelAngle;
        this.cannonBarrelRadius = cannonBarrelRadius;
        this.cannonCannonColor = cannonCannonColor;
        this.cannonCannonParticleRadius = cannonCannonParticleRadius;
        this.cannonCannonPosition = cannonCannonPosition;
        this.cannonDirectionRandomSpread = cannonDirectionRandomSpread;
        this.cannonParticlesPerSecond = cannonParticlesPerSecond;
        this.cannonVelocity = cannonVelocity;
        this.cannonVelocityRandomSpread = cannonVelocityRandomSpread;
        this.ephemeralPropertyMapperAffectsAgeFeather = null;
        this.ephemeralPropertyMapperAffectsCharacters = null;
        this.ephemeralPropertyMapperAffectsOlderYoungerThan = null;
        this.ephemeralPropertyMapperAffectsParticlesFrom = null;
        this.ephemeralPropertyMapperAffectsSelectionMap = null;
        this.ephemeralPropertyMapperBlueMax = null;
        this.ephemeralPropertyMapperBlueMin = null;
        this.ephemeralPropertyMapperBlueOperator = null;
        this.ephemeralPropertyMapperGreenMax = null;
        this.ephemeralPropertyMapperGreenMin = null;
        this.ephemeralPropertyMapperGreenOperator = null;
        this.ephemeralPropertyMapperMapBlueTo = null;
        this.ephemeralPropertyMapperMapGreenTo = null;
        this.ephemeralPropertyMapperMapRedTo = null;
        this.ephemeralPropertyMapperRedMax = null;
        this.ephemeralPropertyMapperRedMin = null;
        this.ephemeralPropertyMapperRedOperator = null;
        this.ephemeralPropertyMapperUseLayerAsMap = null;
        this.gravityAffectsAgeFeather = gravityAffectsAgeFeather;
        this.gravityAffectsCharacters = gravityAffectsCharacters;
        this.gravityAffectsOlderYoungerThan = gravityAffectsOlderYoungerThan;
        this.gravityAffectsParticlesFrom = gravityAffectsParticlesFrom;
        this.gravityAffectsSelectionMap = gravityAffectsSelectionMap;
        this.gravityGravityDirection = gravityGravityDirection;
        this.gravityGravityForce = gravityGravityForce;
        this.gravityGravityForceRandomSpread = gravityGravityForceRandomSpread;
        this.gridGridColor = gridGridColor;
        this.gridGridHeight = gridGridHeight;
        this.gridGridParticleRadius = gridGridParticleRadius;
        this.gridGridPosition = gridGridPosition;
        this.gridGridWidth = gridGridWidth;
        this.gridParticlesAcross = gridParticlesAcross;
        this.gridParticlesDown = gridParticlesDown;
        this.layerExploderExplodeLayer = layerExploderExplodeLayer;
        this.layerExploderRadiusOfNewParticles = layerExploderRadiusOfNewParticles;
        this.layerExploderVelocityDispersion = layerExploderVelocityDispersion;
        this.layerMapAffectsAgeFeather = layerMapAffectsAgeFeather;
        this.layerMapAffectsCharacters = layerMapAffectsCharacters;
        this.layerMapAffectsOlderYoungerThan = layerMapAffectsOlderYoungerThan;
        this.layerMapAffectsParticlesFrom = layerMapAffectsParticlesFrom;
        this.layerMapAffectsSelectionMap = layerMapAffectsSelectionMap;
        this.layerMapLayerMapLayer = layerMapLayerMapLayer;
        this.layerMapTimeOffset = layerMapTimeOffset;
        this.layerMapTimeOffsetType = layerMapTimeOffsetType;
        this.optionsAutoOrientRotation = optionsAutoOrientRotation;
        this.optionsCannonText = optionsCannonText;
        this.optionsGridText = optionsGridText;
        this.particleExploderAffectsAgeFeather = particleExploderAffectsAgeFeather;
        this.particleExploderAffectsCharacters = particleExploderAffectsCharacters;
        this.particleExploderAffectsOlderYoungerThan = particleExploderAffectsOlderYoungerThan;
        this.particleExploderAffectsParticlesFrom = particleExploderAffectsParticlesFrom;
        this.particleExploderAffectsSelectionMap = particleExploderAffectsSelectionMap;
        this.particleExploderRadiusOfNewParticles = particleExploderRadiusOfNewParticles;
        this.particleExploderVelocityDispersion = particleExploderVelocityDispersion;
        this.persistentPropertyMapperAffectsAgeFeather = persistentPropertyMapperAffectsAgeFeather;
        this.persistentPropertyMapperAffectsCharacters = persistentPropertyMapperAffectsCharacters;
        this.persistentPropertyMapperAffectsOlderYoungerThan = persistentPropertyMapperAffectsOlderYoungerThan;
        this.persistentPropertyMapperAffectsParticlesFrom = persistentPropertyMapperAffectsParticlesFrom;
        this.persistentPropertyMapperAffectsSelectionMap = persistentPropertyMapperAffectsSelectionMap;
        this.persistentPropertyMapperBlueMax = persistentPropertyMapperBlueMax;
        this.persistentPropertyMapperBlueMin = persistentPropertyMapperBlueMin;
        this.persistentPropertyMapperGreenMax = persistentPropertyMapperGreenMax;
        this.persistentPropertyMapperGreenMin = persistentPropertyMapperGreenMin;
        this.persistentPropertyMapperMapBlueTo = persistentPropertyMapperMapBlueTo;
        this.persistentPropertyMapperMapGreenTo = persistentPropertyMapperMapGreenTo;
        this.persistentPropertyMapperMapRedTo = persistentPropertyMapperMapRedTo;
        this.persistentPropertyMapperRedMax = persistentPropertyMapperRedMax;
        this.persistentPropertyMapperRedMin = persistentPropertyMapperRedMin;
        this.persistentPropertyMapperUseLayerAsMap = persistentPropertyMapperUseLayerAsMap;
        this.randomSeed = null;
        this.repelAffectsAgeFeather = repelAffectsAgeFeather;
        this.repelAffectsCharacters = repelAffectsCharacters;
        this.repelAffectsOlderYoungerThan = repelAffectsOlderYoungerThan;
        this.repelAffectsParticlesFrom = repelAffectsParticlesFrom;
        this.repelAffectsSelectionMap = repelAffectsSelectionMap;
        this.repelRepelForce = repelRepelForce;
        this.repelRepelForceRadius = repelRepelForceRadius;
        this.repelRepellerAgeFeather = repelRepellerAgeFeather;
        this.repelRepellerCharacters = repelRepellerCharacters;
        this.repelRepellerOlderYoungerThan = repelRepellerOlderYoungerThan;
        this.repelRepellerParticlesFrom = repelRepellerParticlesFrom;
        this.repelRepellerSelectionMap = repelRepellerSelectionMap;
        this.wallAffectsAgeFeather = wallAffectsAgeFeather;
        this.wallAffectsCharacters = wallAffectsCharacters;
        this.wallAffectsOlderYoungerThan = wallAffectsOlderYoungerThan;
        this.wallAffectsParticlesFrom = wallAffectsParticlesFrom;
        this.wallAffectsSelectionMap = wallAffectsSelectionMap;
        this.wallWallBoundary = wallWallBoundary;
    }

    /**
     * Creates options for `CreateParticlePlaygroundOptions` with positional values.
     */
    public CreateParticlePlaygroundOptions(String optionsCannonText, String optionsGridText, Boolean optionsAutoOrientRotation, Vector2 cannonCannonPosition, Double cannonBarrelRadius, Double cannonParticlesPerSecond, Double cannonBarrelAngle, Double cannonDirectionRandomSpread, Double cannonVelocity, Double cannonVelocityRandomSpread, Color4 cannonCannonColor, Double cannonCannonParticleRadius, Vector2 gridGridPosition, Double gridGridWidth, Double gridGridHeight, Double gridParticlesAcross, Double gridParticlesDown, Color4 gridGridColor, Double gridGridParticleRadius, Integer layerExploderExplodeLayer, Double layerExploderRadiusOfNewParticles, Double layerExploderVelocityDispersion, Double particleExploderRadiusOfNewParticles, Double particleExploderVelocityDispersion, Long particleExploderAffectsParticlesFrom, Integer particleExploderAffectsSelectionMap, String particleExploderAffectsCharacters, Double particleExploderAffectsOlderYoungerThan, Double particleExploderAffectsAgeFeather, Integer layerMapLayerMapLayer, Long layerMapTimeOffsetType, Double layerMapTimeOffset, Long layerMapAffectsParticlesFrom, Integer layerMapAffectsSelectionMap, String layerMapAffectsCharacters, Double layerMapAffectsOlderYoungerThan, Double layerMapAffectsAgeFeather, Double gravityGravityForce, Double gravityGravityForceRandomSpread, Double gravityGravityDirection, Long gravityAffectsParticlesFrom, Integer gravityAffectsSelectionMap, String gravityAffectsCharacters, Double gravityAffectsOlderYoungerThan, Double gravityAffectsAgeFeather, Double repelRepelForce, Double repelRepelForceRadius, Long repelRepellerParticlesFrom, Integer repelRepellerSelectionMap, String repelRepellerCharacters, Double repelRepellerOlderYoungerThan, Double repelRepellerAgeFeather, Long repelAffectsParticlesFrom, Integer repelAffectsSelectionMap, String repelAffectsCharacters, Double repelAffectsOlderYoungerThan, Double repelAffectsAgeFeather, Double wallWallBoundary, Long wallAffectsParticlesFrom, Integer wallAffectsSelectionMap, String wallAffectsCharacters, Double wallAffectsOlderYoungerThan, Double wallAffectsAgeFeather, Integer persistentPropertyMapperUseLayerAsMap, Long persistentPropertyMapperMapRedTo, Double persistentPropertyMapperRedMin, Double persistentPropertyMapperRedMax, Long persistentPropertyMapperMapGreenTo, Double persistentPropertyMapperGreenMin, Double persistentPropertyMapperGreenMax, Long persistentPropertyMapperMapBlueTo, Double persistentPropertyMapperBlueMin, Double persistentPropertyMapperBlueMax, Long persistentPropertyMapperAffectsParticlesFrom, Integer persistentPropertyMapperAffectsSelectionMap, String persistentPropertyMapperAffectsCharacters, Double persistentPropertyMapperAffectsOlderYoungerThan, Double persistentPropertyMapperAffectsAgeFeather, Integer ephemeralPropertyMapperUseLayerAsMap) {
        this.cannonBarrelAngle = cannonBarrelAngle;
        this.cannonBarrelRadius = cannonBarrelRadius;
        this.cannonCannonColor = cannonCannonColor;
        this.cannonCannonParticleRadius = cannonCannonParticleRadius;
        this.cannonCannonPosition = cannonCannonPosition;
        this.cannonDirectionRandomSpread = cannonDirectionRandomSpread;
        this.cannonParticlesPerSecond = cannonParticlesPerSecond;
        this.cannonVelocity = cannonVelocity;
        this.cannonVelocityRandomSpread = cannonVelocityRandomSpread;
        this.ephemeralPropertyMapperAffectsAgeFeather = null;
        this.ephemeralPropertyMapperAffectsCharacters = null;
        this.ephemeralPropertyMapperAffectsOlderYoungerThan = null;
        this.ephemeralPropertyMapperAffectsParticlesFrom = null;
        this.ephemeralPropertyMapperAffectsSelectionMap = null;
        this.ephemeralPropertyMapperBlueMax = null;
        this.ephemeralPropertyMapperBlueMin = null;
        this.ephemeralPropertyMapperBlueOperator = null;
        this.ephemeralPropertyMapperGreenMax = null;
        this.ephemeralPropertyMapperGreenMin = null;
        this.ephemeralPropertyMapperGreenOperator = null;
        this.ephemeralPropertyMapperMapBlueTo = null;
        this.ephemeralPropertyMapperMapGreenTo = null;
        this.ephemeralPropertyMapperMapRedTo = null;
        this.ephemeralPropertyMapperRedMax = null;
        this.ephemeralPropertyMapperRedMin = null;
        this.ephemeralPropertyMapperRedOperator = null;
        this.ephemeralPropertyMapperUseLayerAsMap = ephemeralPropertyMapperUseLayerAsMap;
        this.gravityAffectsAgeFeather = gravityAffectsAgeFeather;
        this.gravityAffectsCharacters = gravityAffectsCharacters;
        this.gravityAffectsOlderYoungerThan = gravityAffectsOlderYoungerThan;
        this.gravityAffectsParticlesFrom = gravityAffectsParticlesFrom;
        this.gravityAffectsSelectionMap = gravityAffectsSelectionMap;
        this.gravityGravityDirection = gravityGravityDirection;
        this.gravityGravityForce = gravityGravityForce;
        this.gravityGravityForceRandomSpread = gravityGravityForceRandomSpread;
        this.gridGridColor = gridGridColor;
        this.gridGridHeight = gridGridHeight;
        this.gridGridParticleRadius = gridGridParticleRadius;
        this.gridGridPosition = gridGridPosition;
        this.gridGridWidth = gridGridWidth;
        this.gridParticlesAcross = gridParticlesAcross;
        this.gridParticlesDown = gridParticlesDown;
        this.layerExploderExplodeLayer = layerExploderExplodeLayer;
        this.layerExploderRadiusOfNewParticles = layerExploderRadiusOfNewParticles;
        this.layerExploderVelocityDispersion = layerExploderVelocityDispersion;
        this.layerMapAffectsAgeFeather = layerMapAffectsAgeFeather;
        this.layerMapAffectsCharacters = layerMapAffectsCharacters;
        this.layerMapAffectsOlderYoungerThan = layerMapAffectsOlderYoungerThan;
        this.layerMapAffectsParticlesFrom = layerMapAffectsParticlesFrom;
        this.layerMapAffectsSelectionMap = layerMapAffectsSelectionMap;
        this.layerMapLayerMapLayer = layerMapLayerMapLayer;
        this.layerMapTimeOffset = layerMapTimeOffset;
        this.layerMapTimeOffsetType = layerMapTimeOffsetType;
        this.optionsAutoOrientRotation = optionsAutoOrientRotation;
        this.optionsCannonText = optionsCannonText;
        this.optionsGridText = optionsGridText;
        this.particleExploderAffectsAgeFeather = particleExploderAffectsAgeFeather;
        this.particleExploderAffectsCharacters = particleExploderAffectsCharacters;
        this.particleExploderAffectsOlderYoungerThan = particleExploderAffectsOlderYoungerThan;
        this.particleExploderAffectsParticlesFrom = particleExploderAffectsParticlesFrom;
        this.particleExploderAffectsSelectionMap = particleExploderAffectsSelectionMap;
        this.particleExploderRadiusOfNewParticles = particleExploderRadiusOfNewParticles;
        this.particleExploderVelocityDispersion = particleExploderVelocityDispersion;
        this.persistentPropertyMapperAffectsAgeFeather = persistentPropertyMapperAffectsAgeFeather;
        this.persistentPropertyMapperAffectsCharacters = persistentPropertyMapperAffectsCharacters;
        this.persistentPropertyMapperAffectsOlderYoungerThan = persistentPropertyMapperAffectsOlderYoungerThan;
        this.persistentPropertyMapperAffectsParticlesFrom = persistentPropertyMapperAffectsParticlesFrom;
        this.persistentPropertyMapperAffectsSelectionMap = persistentPropertyMapperAffectsSelectionMap;
        this.persistentPropertyMapperBlueMax = persistentPropertyMapperBlueMax;
        this.persistentPropertyMapperBlueMin = persistentPropertyMapperBlueMin;
        this.persistentPropertyMapperGreenMax = persistentPropertyMapperGreenMax;
        this.persistentPropertyMapperGreenMin = persistentPropertyMapperGreenMin;
        this.persistentPropertyMapperMapBlueTo = persistentPropertyMapperMapBlueTo;
        this.persistentPropertyMapperMapGreenTo = persistentPropertyMapperMapGreenTo;
        this.persistentPropertyMapperMapRedTo = persistentPropertyMapperMapRedTo;
        this.persistentPropertyMapperRedMax = persistentPropertyMapperRedMax;
        this.persistentPropertyMapperRedMin = persistentPropertyMapperRedMin;
        this.persistentPropertyMapperUseLayerAsMap = persistentPropertyMapperUseLayerAsMap;
        this.randomSeed = null;
        this.repelAffectsAgeFeather = repelAffectsAgeFeather;
        this.repelAffectsCharacters = repelAffectsCharacters;
        this.repelAffectsOlderYoungerThan = repelAffectsOlderYoungerThan;
        this.repelAffectsParticlesFrom = repelAffectsParticlesFrom;
        this.repelAffectsSelectionMap = repelAffectsSelectionMap;
        this.repelRepelForce = repelRepelForce;
        this.repelRepelForceRadius = repelRepelForceRadius;
        this.repelRepellerAgeFeather = repelRepellerAgeFeather;
        this.repelRepellerCharacters = repelRepellerCharacters;
        this.repelRepellerOlderYoungerThan = repelRepellerOlderYoungerThan;
        this.repelRepellerParticlesFrom = repelRepellerParticlesFrom;
        this.repelRepellerSelectionMap = repelRepellerSelectionMap;
        this.wallAffectsAgeFeather = wallAffectsAgeFeather;
        this.wallAffectsCharacters = wallAffectsCharacters;
        this.wallAffectsOlderYoungerThan = wallAffectsOlderYoungerThan;
        this.wallAffectsParticlesFrom = wallAffectsParticlesFrom;
        this.wallAffectsSelectionMap = wallAffectsSelectionMap;
        this.wallWallBoundary = wallWallBoundary;
    }

    /**
     * Creates options for `CreateParticlePlaygroundOptions` with positional values.
     */
    public CreateParticlePlaygroundOptions(String optionsCannonText, String optionsGridText, Boolean optionsAutoOrientRotation, Vector2 cannonCannonPosition, Double cannonBarrelRadius, Double cannonParticlesPerSecond, Double cannonBarrelAngle, Double cannonDirectionRandomSpread, Double cannonVelocity, Double cannonVelocityRandomSpread, Color4 cannonCannonColor, Double cannonCannonParticleRadius, Vector2 gridGridPosition, Double gridGridWidth, Double gridGridHeight, Double gridParticlesAcross, Double gridParticlesDown, Color4 gridGridColor, Double gridGridParticleRadius, Integer layerExploderExplodeLayer, Double layerExploderRadiusOfNewParticles, Double layerExploderVelocityDispersion, Double particleExploderRadiusOfNewParticles, Double particleExploderVelocityDispersion, Long particleExploderAffectsParticlesFrom, Integer particleExploderAffectsSelectionMap, String particleExploderAffectsCharacters, Double particleExploderAffectsOlderYoungerThan, Double particleExploderAffectsAgeFeather, Integer layerMapLayerMapLayer, Long layerMapTimeOffsetType, Double layerMapTimeOffset, Long layerMapAffectsParticlesFrom, Integer layerMapAffectsSelectionMap, String layerMapAffectsCharacters, Double layerMapAffectsOlderYoungerThan, Double layerMapAffectsAgeFeather, Double gravityGravityForce, Double gravityGravityForceRandomSpread, Double gravityGravityDirection, Long gravityAffectsParticlesFrom, Integer gravityAffectsSelectionMap, String gravityAffectsCharacters, Double gravityAffectsOlderYoungerThan, Double gravityAffectsAgeFeather, Double repelRepelForce, Double repelRepelForceRadius, Long repelRepellerParticlesFrom, Integer repelRepellerSelectionMap, String repelRepellerCharacters, Double repelRepellerOlderYoungerThan, Double repelRepellerAgeFeather, Long repelAffectsParticlesFrom, Integer repelAffectsSelectionMap, String repelAffectsCharacters, Double repelAffectsOlderYoungerThan, Double repelAffectsAgeFeather, Double wallWallBoundary, Long wallAffectsParticlesFrom, Integer wallAffectsSelectionMap, String wallAffectsCharacters, Double wallAffectsOlderYoungerThan, Double wallAffectsAgeFeather, Integer persistentPropertyMapperUseLayerAsMap, Long persistentPropertyMapperMapRedTo, Double persistentPropertyMapperRedMin, Double persistentPropertyMapperRedMax, Long persistentPropertyMapperMapGreenTo, Double persistentPropertyMapperGreenMin, Double persistentPropertyMapperGreenMax, Long persistentPropertyMapperMapBlueTo, Double persistentPropertyMapperBlueMin, Double persistentPropertyMapperBlueMax, Long persistentPropertyMapperAffectsParticlesFrom, Integer persistentPropertyMapperAffectsSelectionMap, String persistentPropertyMapperAffectsCharacters, Double persistentPropertyMapperAffectsOlderYoungerThan, Double persistentPropertyMapperAffectsAgeFeather, Integer ephemeralPropertyMapperUseLayerAsMap, Long ephemeralPropertyMapperMapRedTo) {
        this.cannonBarrelAngle = cannonBarrelAngle;
        this.cannonBarrelRadius = cannonBarrelRadius;
        this.cannonCannonColor = cannonCannonColor;
        this.cannonCannonParticleRadius = cannonCannonParticleRadius;
        this.cannonCannonPosition = cannonCannonPosition;
        this.cannonDirectionRandomSpread = cannonDirectionRandomSpread;
        this.cannonParticlesPerSecond = cannonParticlesPerSecond;
        this.cannonVelocity = cannonVelocity;
        this.cannonVelocityRandomSpread = cannonVelocityRandomSpread;
        this.ephemeralPropertyMapperAffectsAgeFeather = null;
        this.ephemeralPropertyMapperAffectsCharacters = null;
        this.ephemeralPropertyMapperAffectsOlderYoungerThan = null;
        this.ephemeralPropertyMapperAffectsParticlesFrom = null;
        this.ephemeralPropertyMapperAffectsSelectionMap = null;
        this.ephemeralPropertyMapperBlueMax = null;
        this.ephemeralPropertyMapperBlueMin = null;
        this.ephemeralPropertyMapperBlueOperator = null;
        this.ephemeralPropertyMapperGreenMax = null;
        this.ephemeralPropertyMapperGreenMin = null;
        this.ephemeralPropertyMapperGreenOperator = null;
        this.ephemeralPropertyMapperMapBlueTo = null;
        this.ephemeralPropertyMapperMapGreenTo = null;
        this.ephemeralPropertyMapperMapRedTo = ephemeralPropertyMapperMapRedTo;
        this.ephemeralPropertyMapperRedMax = null;
        this.ephemeralPropertyMapperRedMin = null;
        this.ephemeralPropertyMapperRedOperator = null;
        this.ephemeralPropertyMapperUseLayerAsMap = ephemeralPropertyMapperUseLayerAsMap;
        this.gravityAffectsAgeFeather = gravityAffectsAgeFeather;
        this.gravityAffectsCharacters = gravityAffectsCharacters;
        this.gravityAffectsOlderYoungerThan = gravityAffectsOlderYoungerThan;
        this.gravityAffectsParticlesFrom = gravityAffectsParticlesFrom;
        this.gravityAffectsSelectionMap = gravityAffectsSelectionMap;
        this.gravityGravityDirection = gravityGravityDirection;
        this.gravityGravityForce = gravityGravityForce;
        this.gravityGravityForceRandomSpread = gravityGravityForceRandomSpread;
        this.gridGridColor = gridGridColor;
        this.gridGridHeight = gridGridHeight;
        this.gridGridParticleRadius = gridGridParticleRadius;
        this.gridGridPosition = gridGridPosition;
        this.gridGridWidth = gridGridWidth;
        this.gridParticlesAcross = gridParticlesAcross;
        this.gridParticlesDown = gridParticlesDown;
        this.layerExploderExplodeLayer = layerExploderExplodeLayer;
        this.layerExploderRadiusOfNewParticles = layerExploderRadiusOfNewParticles;
        this.layerExploderVelocityDispersion = layerExploderVelocityDispersion;
        this.layerMapAffectsAgeFeather = layerMapAffectsAgeFeather;
        this.layerMapAffectsCharacters = layerMapAffectsCharacters;
        this.layerMapAffectsOlderYoungerThan = layerMapAffectsOlderYoungerThan;
        this.layerMapAffectsParticlesFrom = layerMapAffectsParticlesFrom;
        this.layerMapAffectsSelectionMap = layerMapAffectsSelectionMap;
        this.layerMapLayerMapLayer = layerMapLayerMapLayer;
        this.layerMapTimeOffset = layerMapTimeOffset;
        this.layerMapTimeOffsetType = layerMapTimeOffsetType;
        this.optionsAutoOrientRotation = optionsAutoOrientRotation;
        this.optionsCannonText = optionsCannonText;
        this.optionsGridText = optionsGridText;
        this.particleExploderAffectsAgeFeather = particleExploderAffectsAgeFeather;
        this.particleExploderAffectsCharacters = particleExploderAffectsCharacters;
        this.particleExploderAffectsOlderYoungerThan = particleExploderAffectsOlderYoungerThan;
        this.particleExploderAffectsParticlesFrom = particleExploderAffectsParticlesFrom;
        this.particleExploderAffectsSelectionMap = particleExploderAffectsSelectionMap;
        this.particleExploderRadiusOfNewParticles = particleExploderRadiusOfNewParticles;
        this.particleExploderVelocityDispersion = particleExploderVelocityDispersion;
        this.persistentPropertyMapperAffectsAgeFeather = persistentPropertyMapperAffectsAgeFeather;
        this.persistentPropertyMapperAffectsCharacters = persistentPropertyMapperAffectsCharacters;
        this.persistentPropertyMapperAffectsOlderYoungerThan = persistentPropertyMapperAffectsOlderYoungerThan;
        this.persistentPropertyMapperAffectsParticlesFrom = persistentPropertyMapperAffectsParticlesFrom;
        this.persistentPropertyMapperAffectsSelectionMap = persistentPropertyMapperAffectsSelectionMap;
        this.persistentPropertyMapperBlueMax = persistentPropertyMapperBlueMax;
        this.persistentPropertyMapperBlueMin = persistentPropertyMapperBlueMin;
        this.persistentPropertyMapperGreenMax = persistentPropertyMapperGreenMax;
        this.persistentPropertyMapperGreenMin = persistentPropertyMapperGreenMin;
        this.persistentPropertyMapperMapBlueTo = persistentPropertyMapperMapBlueTo;
        this.persistentPropertyMapperMapGreenTo = persistentPropertyMapperMapGreenTo;
        this.persistentPropertyMapperMapRedTo = persistentPropertyMapperMapRedTo;
        this.persistentPropertyMapperRedMax = persistentPropertyMapperRedMax;
        this.persistentPropertyMapperRedMin = persistentPropertyMapperRedMin;
        this.persistentPropertyMapperUseLayerAsMap = persistentPropertyMapperUseLayerAsMap;
        this.randomSeed = null;
        this.repelAffectsAgeFeather = repelAffectsAgeFeather;
        this.repelAffectsCharacters = repelAffectsCharacters;
        this.repelAffectsOlderYoungerThan = repelAffectsOlderYoungerThan;
        this.repelAffectsParticlesFrom = repelAffectsParticlesFrom;
        this.repelAffectsSelectionMap = repelAffectsSelectionMap;
        this.repelRepelForce = repelRepelForce;
        this.repelRepelForceRadius = repelRepelForceRadius;
        this.repelRepellerAgeFeather = repelRepellerAgeFeather;
        this.repelRepellerCharacters = repelRepellerCharacters;
        this.repelRepellerOlderYoungerThan = repelRepellerOlderYoungerThan;
        this.repelRepellerParticlesFrom = repelRepellerParticlesFrom;
        this.repelRepellerSelectionMap = repelRepellerSelectionMap;
        this.wallAffectsAgeFeather = wallAffectsAgeFeather;
        this.wallAffectsCharacters = wallAffectsCharacters;
        this.wallAffectsOlderYoungerThan = wallAffectsOlderYoungerThan;
        this.wallAffectsParticlesFrom = wallAffectsParticlesFrom;
        this.wallAffectsSelectionMap = wallAffectsSelectionMap;
        this.wallWallBoundary = wallWallBoundary;
    }

    /**
     * Creates options for `CreateParticlePlaygroundOptions` with positional values.
     */
    public CreateParticlePlaygroundOptions(String optionsCannonText, String optionsGridText, Boolean optionsAutoOrientRotation, Vector2 cannonCannonPosition, Double cannonBarrelRadius, Double cannonParticlesPerSecond, Double cannonBarrelAngle, Double cannonDirectionRandomSpread, Double cannonVelocity, Double cannonVelocityRandomSpread, Color4 cannonCannonColor, Double cannonCannonParticleRadius, Vector2 gridGridPosition, Double gridGridWidth, Double gridGridHeight, Double gridParticlesAcross, Double gridParticlesDown, Color4 gridGridColor, Double gridGridParticleRadius, Integer layerExploderExplodeLayer, Double layerExploderRadiusOfNewParticles, Double layerExploderVelocityDispersion, Double particleExploderRadiusOfNewParticles, Double particleExploderVelocityDispersion, Long particleExploderAffectsParticlesFrom, Integer particleExploderAffectsSelectionMap, String particleExploderAffectsCharacters, Double particleExploderAffectsOlderYoungerThan, Double particleExploderAffectsAgeFeather, Integer layerMapLayerMapLayer, Long layerMapTimeOffsetType, Double layerMapTimeOffset, Long layerMapAffectsParticlesFrom, Integer layerMapAffectsSelectionMap, String layerMapAffectsCharacters, Double layerMapAffectsOlderYoungerThan, Double layerMapAffectsAgeFeather, Double gravityGravityForce, Double gravityGravityForceRandomSpread, Double gravityGravityDirection, Long gravityAffectsParticlesFrom, Integer gravityAffectsSelectionMap, String gravityAffectsCharacters, Double gravityAffectsOlderYoungerThan, Double gravityAffectsAgeFeather, Double repelRepelForce, Double repelRepelForceRadius, Long repelRepellerParticlesFrom, Integer repelRepellerSelectionMap, String repelRepellerCharacters, Double repelRepellerOlderYoungerThan, Double repelRepellerAgeFeather, Long repelAffectsParticlesFrom, Integer repelAffectsSelectionMap, String repelAffectsCharacters, Double repelAffectsOlderYoungerThan, Double repelAffectsAgeFeather, Double wallWallBoundary, Long wallAffectsParticlesFrom, Integer wallAffectsSelectionMap, String wallAffectsCharacters, Double wallAffectsOlderYoungerThan, Double wallAffectsAgeFeather, Integer persistentPropertyMapperUseLayerAsMap, Long persistentPropertyMapperMapRedTo, Double persistentPropertyMapperRedMin, Double persistentPropertyMapperRedMax, Long persistentPropertyMapperMapGreenTo, Double persistentPropertyMapperGreenMin, Double persistentPropertyMapperGreenMax, Long persistentPropertyMapperMapBlueTo, Double persistentPropertyMapperBlueMin, Double persistentPropertyMapperBlueMax, Long persistentPropertyMapperAffectsParticlesFrom, Integer persistentPropertyMapperAffectsSelectionMap, String persistentPropertyMapperAffectsCharacters, Double persistentPropertyMapperAffectsOlderYoungerThan, Double persistentPropertyMapperAffectsAgeFeather, Integer ephemeralPropertyMapperUseLayerAsMap, Long ephemeralPropertyMapperMapRedTo, Long ephemeralPropertyMapperRedOperator) {
        this.cannonBarrelAngle = cannonBarrelAngle;
        this.cannonBarrelRadius = cannonBarrelRadius;
        this.cannonCannonColor = cannonCannonColor;
        this.cannonCannonParticleRadius = cannonCannonParticleRadius;
        this.cannonCannonPosition = cannonCannonPosition;
        this.cannonDirectionRandomSpread = cannonDirectionRandomSpread;
        this.cannonParticlesPerSecond = cannonParticlesPerSecond;
        this.cannonVelocity = cannonVelocity;
        this.cannonVelocityRandomSpread = cannonVelocityRandomSpread;
        this.ephemeralPropertyMapperAffectsAgeFeather = null;
        this.ephemeralPropertyMapperAffectsCharacters = null;
        this.ephemeralPropertyMapperAffectsOlderYoungerThan = null;
        this.ephemeralPropertyMapperAffectsParticlesFrom = null;
        this.ephemeralPropertyMapperAffectsSelectionMap = null;
        this.ephemeralPropertyMapperBlueMax = null;
        this.ephemeralPropertyMapperBlueMin = null;
        this.ephemeralPropertyMapperBlueOperator = null;
        this.ephemeralPropertyMapperGreenMax = null;
        this.ephemeralPropertyMapperGreenMin = null;
        this.ephemeralPropertyMapperGreenOperator = null;
        this.ephemeralPropertyMapperMapBlueTo = null;
        this.ephemeralPropertyMapperMapGreenTo = null;
        this.ephemeralPropertyMapperMapRedTo = ephemeralPropertyMapperMapRedTo;
        this.ephemeralPropertyMapperRedMax = null;
        this.ephemeralPropertyMapperRedMin = null;
        this.ephemeralPropertyMapperRedOperator = ephemeralPropertyMapperRedOperator;
        this.ephemeralPropertyMapperUseLayerAsMap = ephemeralPropertyMapperUseLayerAsMap;
        this.gravityAffectsAgeFeather = gravityAffectsAgeFeather;
        this.gravityAffectsCharacters = gravityAffectsCharacters;
        this.gravityAffectsOlderYoungerThan = gravityAffectsOlderYoungerThan;
        this.gravityAffectsParticlesFrom = gravityAffectsParticlesFrom;
        this.gravityAffectsSelectionMap = gravityAffectsSelectionMap;
        this.gravityGravityDirection = gravityGravityDirection;
        this.gravityGravityForce = gravityGravityForce;
        this.gravityGravityForceRandomSpread = gravityGravityForceRandomSpread;
        this.gridGridColor = gridGridColor;
        this.gridGridHeight = gridGridHeight;
        this.gridGridParticleRadius = gridGridParticleRadius;
        this.gridGridPosition = gridGridPosition;
        this.gridGridWidth = gridGridWidth;
        this.gridParticlesAcross = gridParticlesAcross;
        this.gridParticlesDown = gridParticlesDown;
        this.layerExploderExplodeLayer = layerExploderExplodeLayer;
        this.layerExploderRadiusOfNewParticles = layerExploderRadiusOfNewParticles;
        this.layerExploderVelocityDispersion = layerExploderVelocityDispersion;
        this.layerMapAffectsAgeFeather = layerMapAffectsAgeFeather;
        this.layerMapAffectsCharacters = layerMapAffectsCharacters;
        this.layerMapAffectsOlderYoungerThan = layerMapAffectsOlderYoungerThan;
        this.layerMapAffectsParticlesFrom = layerMapAffectsParticlesFrom;
        this.layerMapAffectsSelectionMap = layerMapAffectsSelectionMap;
        this.layerMapLayerMapLayer = layerMapLayerMapLayer;
        this.layerMapTimeOffset = layerMapTimeOffset;
        this.layerMapTimeOffsetType = layerMapTimeOffsetType;
        this.optionsAutoOrientRotation = optionsAutoOrientRotation;
        this.optionsCannonText = optionsCannonText;
        this.optionsGridText = optionsGridText;
        this.particleExploderAffectsAgeFeather = particleExploderAffectsAgeFeather;
        this.particleExploderAffectsCharacters = particleExploderAffectsCharacters;
        this.particleExploderAffectsOlderYoungerThan = particleExploderAffectsOlderYoungerThan;
        this.particleExploderAffectsParticlesFrom = particleExploderAffectsParticlesFrom;
        this.particleExploderAffectsSelectionMap = particleExploderAffectsSelectionMap;
        this.particleExploderRadiusOfNewParticles = particleExploderRadiusOfNewParticles;
        this.particleExploderVelocityDispersion = particleExploderVelocityDispersion;
        this.persistentPropertyMapperAffectsAgeFeather = persistentPropertyMapperAffectsAgeFeather;
        this.persistentPropertyMapperAffectsCharacters = persistentPropertyMapperAffectsCharacters;
        this.persistentPropertyMapperAffectsOlderYoungerThan = persistentPropertyMapperAffectsOlderYoungerThan;
        this.persistentPropertyMapperAffectsParticlesFrom = persistentPropertyMapperAffectsParticlesFrom;
        this.persistentPropertyMapperAffectsSelectionMap = persistentPropertyMapperAffectsSelectionMap;
        this.persistentPropertyMapperBlueMax = persistentPropertyMapperBlueMax;
        this.persistentPropertyMapperBlueMin = persistentPropertyMapperBlueMin;
        this.persistentPropertyMapperGreenMax = persistentPropertyMapperGreenMax;
        this.persistentPropertyMapperGreenMin = persistentPropertyMapperGreenMin;
        this.persistentPropertyMapperMapBlueTo = persistentPropertyMapperMapBlueTo;
        this.persistentPropertyMapperMapGreenTo = persistentPropertyMapperMapGreenTo;
        this.persistentPropertyMapperMapRedTo = persistentPropertyMapperMapRedTo;
        this.persistentPropertyMapperRedMax = persistentPropertyMapperRedMax;
        this.persistentPropertyMapperRedMin = persistentPropertyMapperRedMin;
        this.persistentPropertyMapperUseLayerAsMap = persistentPropertyMapperUseLayerAsMap;
        this.randomSeed = null;
        this.repelAffectsAgeFeather = repelAffectsAgeFeather;
        this.repelAffectsCharacters = repelAffectsCharacters;
        this.repelAffectsOlderYoungerThan = repelAffectsOlderYoungerThan;
        this.repelAffectsParticlesFrom = repelAffectsParticlesFrom;
        this.repelAffectsSelectionMap = repelAffectsSelectionMap;
        this.repelRepelForce = repelRepelForce;
        this.repelRepelForceRadius = repelRepelForceRadius;
        this.repelRepellerAgeFeather = repelRepellerAgeFeather;
        this.repelRepellerCharacters = repelRepellerCharacters;
        this.repelRepellerOlderYoungerThan = repelRepellerOlderYoungerThan;
        this.repelRepellerParticlesFrom = repelRepellerParticlesFrom;
        this.repelRepellerSelectionMap = repelRepellerSelectionMap;
        this.wallAffectsAgeFeather = wallAffectsAgeFeather;
        this.wallAffectsCharacters = wallAffectsCharacters;
        this.wallAffectsOlderYoungerThan = wallAffectsOlderYoungerThan;
        this.wallAffectsParticlesFrom = wallAffectsParticlesFrom;
        this.wallAffectsSelectionMap = wallAffectsSelectionMap;
        this.wallWallBoundary = wallWallBoundary;
    }

    /**
     * Creates options for `CreateParticlePlaygroundOptions` with positional values.
     */
    public CreateParticlePlaygroundOptions(String optionsCannonText, String optionsGridText, Boolean optionsAutoOrientRotation, Vector2 cannonCannonPosition, Double cannonBarrelRadius, Double cannonParticlesPerSecond, Double cannonBarrelAngle, Double cannonDirectionRandomSpread, Double cannonVelocity, Double cannonVelocityRandomSpread, Color4 cannonCannonColor, Double cannonCannonParticleRadius, Vector2 gridGridPosition, Double gridGridWidth, Double gridGridHeight, Double gridParticlesAcross, Double gridParticlesDown, Color4 gridGridColor, Double gridGridParticleRadius, Integer layerExploderExplodeLayer, Double layerExploderRadiusOfNewParticles, Double layerExploderVelocityDispersion, Double particleExploderRadiusOfNewParticles, Double particleExploderVelocityDispersion, Long particleExploderAffectsParticlesFrom, Integer particleExploderAffectsSelectionMap, String particleExploderAffectsCharacters, Double particleExploderAffectsOlderYoungerThan, Double particleExploderAffectsAgeFeather, Integer layerMapLayerMapLayer, Long layerMapTimeOffsetType, Double layerMapTimeOffset, Long layerMapAffectsParticlesFrom, Integer layerMapAffectsSelectionMap, String layerMapAffectsCharacters, Double layerMapAffectsOlderYoungerThan, Double layerMapAffectsAgeFeather, Double gravityGravityForce, Double gravityGravityForceRandomSpread, Double gravityGravityDirection, Long gravityAffectsParticlesFrom, Integer gravityAffectsSelectionMap, String gravityAffectsCharacters, Double gravityAffectsOlderYoungerThan, Double gravityAffectsAgeFeather, Double repelRepelForce, Double repelRepelForceRadius, Long repelRepellerParticlesFrom, Integer repelRepellerSelectionMap, String repelRepellerCharacters, Double repelRepellerOlderYoungerThan, Double repelRepellerAgeFeather, Long repelAffectsParticlesFrom, Integer repelAffectsSelectionMap, String repelAffectsCharacters, Double repelAffectsOlderYoungerThan, Double repelAffectsAgeFeather, Double wallWallBoundary, Long wallAffectsParticlesFrom, Integer wallAffectsSelectionMap, String wallAffectsCharacters, Double wallAffectsOlderYoungerThan, Double wallAffectsAgeFeather, Integer persistentPropertyMapperUseLayerAsMap, Long persistentPropertyMapperMapRedTo, Double persistentPropertyMapperRedMin, Double persistentPropertyMapperRedMax, Long persistentPropertyMapperMapGreenTo, Double persistentPropertyMapperGreenMin, Double persistentPropertyMapperGreenMax, Long persistentPropertyMapperMapBlueTo, Double persistentPropertyMapperBlueMin, Double persistentPropertyMapperBlueMax, Long persistentPropertyMapperAffectsParticlesFrom, Integer persistentPropertyMapperAffectsSelectionMap, String persistentPropertyMapperAffectsCharacters, Double persistentPropertyMapperAffectsOlderYoungerThan, Double persistentPropertyMapperAffectsAgeFeather, Integer ephemeralPropertyMapperUseLayerAsMap, Long ephemeralPropertyMapperMapRedTo, Long ephemeralPropertyMapperRedOperator, Double ephemeralPropertyMapperRedMin) {
        this.cannonBarrelAngle = cannonBarrelAngle;
        this.cannonBarrelRadius = cannonBarrelRadius;
        this.cannonCannonColor = cannonCannonColor;
        this.cannonCannonParticleRadius = cannonCannonParticleRadius;
        this.cannonCannonPosition = cannonCannonPosition;
        this.cannonDirectionRandomSpread = cannonDirectionRandomSpread;
        this.cannonParticlesPerSecond = cannonParticlesPerSecond;
        this.cannonVelocity = cannonVelocity;
        this.cannonVelocityRandomSpread = cannonVelocityRandomSpread;
        this.ephemeralPropertyMapperAffectsAgeFeather = null;
        this.ephemeralPropertyMapperAffectsCharacters = null;
        this.ephemeralPropertyMapperAffectsOlderYoungerThan = null;
        this.ephemeralPropertyMapperAffectsParticlesFrom = null;
        this.ephemeralPropertyMapperAffectsSelectionMap = null;
        this.ephemeralPropertyMapperBlueMax = null;
        this.ephemeralPropertyMapperBlueMin = null;
        this.ephemeralPropertyMapperBlueOperator = null;
        this.ephemeralPropertyMapperGreenMax = null;
        this.ephemeralPropertyMapperGreenMin = null;
        this.ephemeralPropertyMapperGreenOperator = null;
        this.ephemeralPropertyMapperMapBlueTo = null;
        this.ephemeralPropertyMapperMapGreenTo = null;
        this.ephemeralPropertyMapperMapRedTo = ephemeralPropertyMapperMapRedTo;
        this.ephemeralPropertyMapperRedMax = null;
        this.ephemeralPropertyMapperRedMin = ephemeralPropertyMapperRedMin;
        this.ephemeralPropertyMapperRedOperator = ephemeralPropertyMapperRedOperator;
        this.ephemeralPropertyMapperUseLayerAsMap = ephemeralPropertyMapperUseLayerAsMap;
        this.gravityAffectsAgeFeather = gravityAffectsAgeFeather;
        this.gravityAffectsCharacters = gravityAffectsCharacters;
        this.gravityAffectsOlderYoungerThan = gravityAffectsOlderYoungerThan;
        this.gravityAffectsParticlesFrom = gravityAffectsParticlesFrom;
        this.gravityAffectsSelectionMap = gravityAffectsSelectionMap;
        this.gravityGravityDirection = gravityGravityDirection;
        this.gravityGravityForce = gravityGravityForce;
        this.gravityGravityForceRandomSpread = gravityGravityForceRandomSpread;
        this.gridGridColor = gridGridColor;
        this.gridGridHeight = gridGridHeight;
        this.gridGridParticleRadius = gridGridParticleRadius;
        this.gridGridPosition = gridGridPosition;
        this.gridGridWidth = gridGridWidth;
        this.gridParticlesAcross = gridParticlesAcross;
        this.gridParticlesDown = gridParticlesDown;
        this.layerExploderExplodeLayer = layerExploderExplodeLayer;
        this.layerExploderRadiusOfNewParticles = layerExploderRadiusOfNewParticles;
        this.layerExploderVelocityDispersion = layerExploderVelocityDispersion;
        this.layerMapAffectsAgeFeather = layerMapAffectsAgeFeather;
        this.layerMapAffectsCharacters = layerMapAffectsCharacters;
        this.layerMapAffectsOlderYoungerThan = layerMapAffectsOlderYoungerThan;
        this.layerMapAffectsParticlesFrom = layerMapAffectsParticlesFrom;
        this.layerMapAffectsSelectionMap = layerMapAffectsSelectionMap;
        this.layerMapLayerMapLayer = layerMapLayerMapLayer;
        this.layerMapTimeOffset = layerMapTimeOffset;
        this.layerMapTimeOffsetType = layerMapTimeOffsetType;
        this.optionsAutoOrientRotation = optionsAutoOrientRotation;
        this.optionsCannonText = optionsCannonText;
        this.optionsGridText = optionsGridText;
        this.particleExploderAffectsAgeFeather = particleExploderAffectsAgeFeather;
        this.particleExploderAffectsCharacters = particleExploderAffectsCharacters;
        this.particleExploderAffectsOlderYoungerThan = particleExploderAffectsOlderYoungerThan;
        this.particleExploderAffectsParticlesFrom = particleExploderAffectsParticlesFrom;
        this.particleExploderAffectsSelectionMap = particleExploderAffectsSelectionMap;
        this.particleExploderRadiusOfNewParticles = particleExploderRadiusOfNewParticles;
        this.particleExploderVelocityDispersion = particleExploderVelocityDispersion;
        this.persistentPropertyMapperAffectsAgeFeather = persistentPropertyMapperAffectsAgeFeather;
        this.persistentPropertyMapperAffectsCharacters = persistentPropertyMapperAffectsCharacters;
        this.persistentPropertyMapperAffectsOlderYoungerThan = persistentPropertyMapperAffectsOlderYoungerThan;
        this.persistentPropertyMapperAffectsParticlesFrom = persistentPropertyMapperAffectsParticlesFrom;
        this.persistentPropertyMapperAffectsSelectionMap = persistentPropertyMapperAffectsSelectionMap;
        this.persistentPropertyMapperBlueMax = persistentPropertyMapperBlueMax;
        this.persistentPropertyMapperBlueMin = persistentPropertyMapperBlueMin;
        this.persistentPropertyMapperGreenMax = persistentPropertyMapperGreenMax;
        this.persistentPropertyMapperGreenMin = persistentPropertyMapperGreenMin;
        this.persistentPropertyMapperMapBlueTo = persistentPropertyMapperMapBlueTo;
        this.persistentPropertyMapperMapGreenTo = persistentPropertyMapperMapGreenTo;
        this.persistentPropertyMapperMapRedTo = persistentPropertyMapperMapRedTo;
        this.persistentPropertyMapperRedMax = persistentPropertyMapperRedMax;
        this.persistentPropertyMapperRedMin = persistentPropertyMapperRedMin;
        this.persistentPropertyMapperUseLayerAsMap = persistentPropertyMapperUseLayerAsMap;
        this.randomSeed = null;
        this.repelAffectsAgeFeather = repelAffectsAgeFeather;
        this.repelAffectsCharacters = repelAffectsCharacters;
        this.repelAffectsOlderYoungerThan = repelAffectsOlderYoungerThan;
        this.repelAffectsParticlesFrom = repelAffectsParticlesFrom;
        this.repelAffectsSelectionMap = repelAffectsSelectionMap;
        this.repelRepelForce = repelRepelForce;
        this.repelRepelForceRadius = repelRepelForceRadius;
        this.repelRepellerAgeFeather = repelRepellerAgeFeather;
        this.repelRepellerCharacters = repelRepellerCharacters;
        this.repelRepellerOlderYoungerThan = repelRepellerOlderYoungerThan;
        this.repelRepellerParticlesFrom = repelRepellerParticlesFrom;
        this.repelRepellerSelectionMap = repelRepellerSelectionMap;
        this.wallAffectsAgeFeather = wallAffectsAgeFeather;
        this.wallAffectsCharacters = wallAffectsCharacters;
        this.wallAffectsOlderYoungerThan = wallAffectsOlderYoungerThan;
        this.wallAffectsParticlesFrom = wallAffectsParticlesFrom;
        this.wallAffectsSelectionMap = wallAffectsSelectionMap;
        this.wallWallBoundary = wallWallBoundary;
    }

    /**
     * Creates options for `CreateParticlePlaygroundOptions` with positional values.
     */
    public CreateParticlePlaygroundOptions(String optionsCannonText, String optionsGridText, Boolean optionsAutoOrientRotation, Vector2 cannonCannonPosition, Double cannonBarrelRadius, Double cannonParticlesPerSecond, Double cannonBarrelAngle, Double cannonDirectionRandomSpread, Double cannonVelocity, Double cannonVelocityRandomSpread, Color4 cannonCannonColor, Double cannonCannonParticleRadius, Vector2 gridGridPosition, Double gridGridWidth, Double gridGridHeight, Double gridParticlesAcross, Double gridParticlesDown, Color4 gridGridColor, Double gridGridParticleRadius, Integer layerExploderExplodeLayer, Double layerExploderRadiusOfNewParticles, Double layerExploderVelocityDispersion, Double particleExploderRadiusOfNewParticles, Double particleExploderVelocityDispersion, Long particleExploderAffectsParticlesFrom, Integer particleExploderAffectsSelectionMap, String particleExploderAffectsCharacters, Double particleExploderAffectsOlderYoungerThan, Double particleExploderAffectsAgeFeather, Integer layerMapLayerMapLayer, Long layerMapTimeOffsetType, Double layerMapTimeOffset, Long layerMapAffectsParticlesFrom, Integer layerMapAffectsSelectionMap, String layerMapAffectsCharacters, Double layerMapAffectsOlderYoungerThan, Double layerMapAffectsAgeFeather, Double gravityGravityForce, Double gravityGravityForceRandomSpread, Double gravityGravityDirection, Long gravityAffectsParticlesFrom, Integer gravityAffectsSelectionMap, String gravityAffectsCharacters, Double gravityAffectsOlderYoungerThan, Double gravityAffectsAgeFeather, Double repelRepelForce, Double repelRepelForceRadius, Long repelRepellerParticlesFrom, Integer repelRepellerSelectionMap, String repelRepellerCharacters, Double repelRepellerOlderYoungerThan, Double repelRepellerAgeFeather, Long repelAffectsParticlesFrom, Integer repelAffectsSelectionMap, String repelAffectsCharacters, Double repelAffectsOlderYoungerThan, Double repelAffectsAgeFeather, Double wallWallBoundary, Long wallAffectsParticlesFrom, Integer wallAffectsSelectionMap, String wallAffectsCharacters, Double wallAffectsOlderYoungerThan, Double wallAffectsAgeFeather, Integer persistentPropertyMapperUseLayerAsMap, Long persistentPropertyMapperMapRedTo, Double persistentPropertyMapperRedMin, Double persistentPropertyMapperRedMax, Long persistentPropertyMapperMapGreenTo, Double persistentPropertyMapperGreenMin, Double persistentPropertyMapperGreenMax, Long persistentPropertyMapperMapBlueTo, Double persistentPropertyMapperBlueMin, Double persistentPropertyMapperBlueMax, Long persistentPropertyMapperAffectsParticlesFrom, Integer persistentPropertyMapperAffectsSelectionMap, String persistentPropertyMapperAffectsCharacters, Double persistentPropertyMapperAffectsOlderYoungerThan, Double persistentPropertyMapperAffectsAgeFeather, Integer ephemeralPropertyMapperUseLayerAsMap, Long ephemeralPropertyMapperMapRedTo, Long ephemeralPropertyMapperRedOperator, Double ephemeralPropertyMapperRedMin, Double ephemeralPropertyMapperRedMax) {
        this.cannonBarrelAngle = cannonBarrelAngle;
        this.cannonBarrelRadius = cannonBarrelRadius;
        this.cannonCannonColor = cannonCannonColor;
        this.cannonCannonParticleRadius = cannonCannonParticleRadius;
        this.cannonCannonPosition = cannonCannonPosition;
        this.cannonDirectionRandomSpread = cannonDirectionRandomSpread;
        this.cannonParticlesPerSecond = cannonParticlesPerSecond;
        this.cannonVelocity = cannonVelocity;
        this.cannonVelocityRandomSpread = cannonVelocityRandomSpread;
        this.ephemeralPropertyMapperAffectsAgeFeather = null;
        this.ephemeralPropertyMapperAffectsCharacters = null;
        this.ephemeralPropertyMapperAffectsOlderYoungerThan = null;
        this.ephemeralPropertyMapperAffectsParticlesFrom = null;
        this.ephemeralPropertyMapperAffectsSelectionMap = null;
        this.ephemeralPropertyMapperBlueMax = null;
        this.ephemeralPropertyMapperBlueMin = null;
        this.ephemeralPropertyMapperBlueOperator = null;
        this.ephemeralPropertyMapperGreenMax = null;
        this.ephemeralPropertyMapperGreenMin = null;
        this.ephemeralPropertyMapperGreenOperator = null;
        this.ephemeralPropertyMapperMapBlueTo = null;
        this.ephemeralPropertyMapperMapGreenTo = null;
        this.ephemeralPropertyMapperMapRedTo = ephemeralPropertyMapperMapRedTo;
        this.ephemeralPropertyMapperRedMax = ephemeralPropertyMapperRedMax;
        this.ephemeralPropertyMapperRedMin = ephemeralPropertyMapperRedMin;
        this.ephemeralPropertyMapperRedOperator = ephemeralPropertyMapperRedOperator;
        this.ephemeralPropertyMapperUseLayerAsMap = ephemeralPropertyMapperUseLayerAsMap;
        this.gravityAffectsAgeFeather = gravityAffectsAgeFeather;
        this.gravityAffectsCharacters = gravityAffectsCharacters;
        this.gravityAffectsOlderYoungerThan = gravityAffectsOlderYoungerThan;
        this.gravityAffectsParticlesFrom = gravityAffectsParticlesFrom;
        this.gravityAffectsSelectionMap = gravityAffectsSelectionMap;
        this.gravityGravityDirection = gravityGravityDirection;
        this.gravityGravityForce = gravityGravityForce;
        this.gravityGravityForceRandomSpread = gravityGravityForceRandomSpread;
        this.gridGridColor = gridGridColor;
        this.gridGridHeight = gridGridHeight;
        this.gridGridParticleRadius = gridGridParticleRadius;
        this.gridGridPosition = gridGridPosition;
        this.gridGridWidth = gridGridWidth;
        this.gridParticlesAcross = gridParticlesAcross;
        this.gridParticlesDown = gridParticlesDown;
        this.layerExploderExplodeLayer = layerExploderExplodeLayer;
        this.layerExploderRadiusOfNewParticles = layerExploderRadiusOfNewParticles;
        this.layerExploderVelocityDispersion = layerExploderVelocityDispersion;
        this.layerMapAffectsAgeFeather = layerMapAffectsAgeFeather;
        this.layerMapAffectsCharacters = layerMapAffectsCharacters;
        this.layerMapAffectsOlderYoungerThan = layerMapAffectsOlderYoungerThan;
        this.layerMapAffectsParticlesFrom = layerMapAffectsParticlesFrom;
        this.layerMapAffectsSelectionMap = layerMapAffectsSelectionMap;
        this.layerMapLayerMapLayer = layerMapLayerMapLayer;
        this.layerMapTimeOffset = layerMapTimeOffset;
        this.layerMapTimeOffsetType = layerMapTimeOffsetType;
        this.optionsAutoOrientRotation = optionsAutoOrientRotation;
        this.optionsCannonText = optionsCannonText;
        this.optionsGridText = optionsGridText;
        this.particleExploderAffectsAgeFeather = particleExploderAffectsAgeFeather;
        this.particleExploderAffectsCharacters = particleExploderAffectsCharacters;
        this.particleExploderAffectsOlderYoungerThan = particleExploderAffectsOlderYoungerThan;
        this.particleExploderAffectsParticlesFrom = particleExploderAffectsParticlesFrom;
        this.particleExploderAffectsSelectionMap = particleExploderAffectsSelectionMap;
        this.particleExploderRadiusOfNewParticles = particleExploderRadiusOfNewParticles;
        this.particleExploderVelocityDispersion = particleExploderVelocityDispersion;
        this.persistentPropertyMapperAffectsAgeFeather = persistentPropertyMapperAffectsAgeFeather;
        this.persistentPropertyMapperAffectsCharacters = persistentPropertyMapperAffectsCharacters;
        this.persistentPropertyMapperAffectsOlderYoungerThan = persistentPropertyMapperAffectsOlderYoungerThan;
        this.persistentPropertyMapperAffectsParticlesFrom = persistentPropertyMapperAffectsParticlesFrom;
        this.persistentPropertyMapperAffectsSelectionMap = persistentPropertyMapperAffectsSelectionMap;
        this.persistentPropertyMapperBlueMax = persistentPropertyMapperBlueMax;
        this.persistentPropertyMapperBlueMin = persistentPropertyMapperBlueMin;
        this.persistentPropertyMapperGreenMax = persistentPropertyMapperGreenMax;
        this.persistentPropertyMapperGreenMin = persistentPropertyMapperGreenMin;
        this.persistentPropertyMapperMapBlueTo = persistentPropertyMapperMapBlueTo;
        this.persistentPropertyMapperMapGreenTo = persistentPropertyMapperMapGreenTo;
        this.persistentPropertyMapperMapRedTo = persistentPropertyMapperMapRedTo;
        this.persistentPropertyMapperRedMax = persistentPropertyMapperRedMax;
        this.persistentPropertyMapperRedMin = persistentPropertyMapperRedMin;
        this.persistentPropertyMapperUseLayerAsMap = persistentPropertyMapperUseLayerAsMap;
        this.randomSeed = null;
        this.repelAffectsAgeFeather = repelAffectsAgeFeather;
        this.repelAffectsCharacters = repelAffectsCharacters;
        this.repelAffectsOlderYoungerThan = repelAffectsOlderYoungerThan;
        this.repelAffectsParticlesFrom = repelAffectsParticlesFrom;
        this.repelAffectsSelectionMap = repelAffectsSelectionMap;
        this.repelRepelForce = repelRepelForce;
        this.repelRepelForceRadius = repelRepelForceRadius;
        this.repelRepellerAgeFeather = repelRepellerAgeFeather;
        this.repelRepellerCharacters = repelRepellerCharacters;
        this.repelRepellerOlderYoungerThan = repelRepellerOlderYoungerThan;
        this.repelRepellerParticlesFrom = repelRepellerParticlesFrom;
        this.repelRepellerSelectionMap = repelRepellerSelectionMap;
        this.wallAffectsAgeFeather = wallAffectsAgeFeather;
        this.wallAffectsCharacters = wallAffectsCharacters;
        this.wallAffectsOlderYoungerThan = wallAffectsOlderYoungerThan;
        this.wallAffectsParticlesFrom = wallAffectsParticlesFrom;
        this.wallAffectsSelectionMap = wallAffectsSelectionMap;
        this.wallWallBoundary = wallWallBoundary;
    }

    /**
     * Creates options for `CreateParticlePlaygroundOptions` with positional values.
     */
    public CreateParticlePlaygroundOptions(String optionsCannonText, String optionsGridText, Boolean optionsAutoOrientRotation, Vector2 cannonCannonPosition, Double cannonBarrelRadius, Double cannonParticlesPerSecond, Double cannonBarrelAngle, Double cannonDirectionRandomSpread, Double cannonVelocity, Double cannonVelocityRandomSpread, Color4 cannonCannonColor, Double cannonCannonParticleRadius, Vector2 gridGridPosition, Double gridGridWidth, Double gridGridHeight, Double gridParticlesAcross, Double gridParticlesDown, Color4 gridGridColor, Double gridGridParticleRadius, Integer layerExploderExplodeLayer, Double layerExploderRadiusOfNewParticles, Double layerExploderVelocityDispersion, Double particleExploderRadiusOfNewParticles, Double particleExploderVelocityDispersion, Long particleExploderAffectsParticlesFrom, Integer particleExploderAffectsSelectionMap, String particleExploderAffectsCharacters, Double particleExploderAffectsOlderYoungerThan, Double particleExploderAffectsAgeFeather, Integer layerMapLayerMapLayer, Long layerMapTimeOffsetType, Double layerMapTimeOffset, Long layerMapAffectsParticlesFrom, Integer layerMapAffectsSelectionMap, String layerMapAffectsCharacters, Double layerMapAffectsOlderYoungerThan, Double layerMapAffectsAgeFeather, Double gravityGravityForce, Double gravityGravityForceRandomSpread, Double gravityGravityDirection, Long gravityAffectsParticlesFrom, Integer gravityAffectsSelectionMap, String gravityAffectsCharacters, Double gravityAffectsOlderYoungerThan, Double gravityAffectsAgeFeather, Double repelRepelForce, Double repelRepelForceRadius, Long repelRepellerParticlesFrom, Integer repelRepellerSelectionMap, String repelRepellerCharacters, Double repelRepellerOlderYoungerThan, Double repelRepellerAgeFeather, Long repelAffectsParticlesFrom, Integer repelAffectsSelectionMap, String repelAffectsCharacters, Double repelAffectsOlderYoungerThan, Double repelAffectsAgeFeather, Double wallWallBoundary, Long wallAffectsParticlesFrom, Integer wallAffectsSelectionMap, String wallAffectsCharacters, Double wallAffectsOlderYoungerThan, Double wallAffectsAgeFeather, Integer persistentPropertyMapperUseLayerAsMap, Long persistentPropertyMapperMapRedTo, Double persistentPropertyMapperRedMin, Double persistentPropertyMapperRedMax, Long persistentPropertyMapperMapGreenTo, Double persistentPropertyMapperGreenMin, Double persistentPropertyMapperGreenMax, Long persistentPropertyMapperMapBlueTo, Double persistentPropertyMapperBlueMin, Double persistentPropertyMapperBlueMax, Long persistentPropertyMapperAffectsParticlesFrom, Integer persistentPropertyMapperAffectsSelectionMap, String persistentPropertyMapperAffectsCharacters, Double persistentPropertyMapperAffectsOlderYoungerThan, Double persistentPropertyMapperAffectsAgeFeather, Integer ephemeralPropertyMapperUseLayerAsMap, Long ephemeralPropertyMapperMapRedTo, Long ephemeralPropertyMapperRedOperator, Double ephemeralPropertyMapperRedMin, Double ephemeralPropertyMapperRedMax, Long ephemeralPropertyMapperMapGreenTo) {
        this.cannonBarrelAngle = cannonBarrelAngle;
        this.cannonBarrelRadius = cannonBarrelRadius;
        this.cannonCannonColor = cannonCannonColor;
        this.cannonCannonParticleRadius = cannonCannonParticleRadius;
        this.cannonCannonPosition = cannonCannonPosition;
        this.cannonDirectionRandomSpread = cannonDirectionRandomSpread;
        this.cannonParticlesPerSecond = cannonParticlesPerSecond;
        this.cannonVelocity = cannonVelocity;
        this.cannonVelocityRandomSpread = cannonVelocityRandomSpread;
        this.ephemeralPropertyMapperAffectsAgeFeather = null;
        this.ephemeralPropertyMapperAffectsCharacters = null;
        this.ephemeralPropertyMapperAffectsOlderYoungerThan = null;
        this.ephemeralPropertyMapperAffectsParticlesFrom = null;
        this.ephemeralPropertyMapperAffectsSelectionMap = null;
        this.ephemeralPropertyMapperBlueMax = null;
        this.ephemeralPropertyMapperBlueMin = null;
        this.ephemeralPropertyMapperBlueOperator = null;
        this.ephemeralPropertyMapperGreenMax = null;
        this.ephemeralPropertyMapperGreenMin = null;
        this.ephemeralPropertyMapperGreenOperator = null;
        this.ephemeralPropertyMapperMapBlueTo = null;
        this.ephemeralPropertyMapperMapGreenTo = ephemeralPropertyMapperMapGreenTo;
        this.ephemeralPropertyMapperMapRedTo = ephemeralPropertyMapperMapRedTo;
        this.ephemeralPropertyMapperRedMax = ephemeralPropertyMapperRedMax;
        this.ephemeralPropertyMapperRedMin = ephemeralPropertyMapperRedMin;
        this.ephemeralPropertyMapperRedOperator = ephemeralPropertyMapperRedOperator;
        this.ephemeralPropertyMapperUseLayerAsMap = ephemeralPropertyMapperUseLayerAsMap;
        this.gravityAffectsAgeFeather = gravityAffectsAgeFeather;
        this.gravityAffectsCharacters = gravityAffectsCharacters;
        this.gravityAffectsOlderYoungerThan = gravityAffectsOlderYoungerThan;
        this.gravityAffectsParticlesFrom = gravityAffectsParticlesFrom;
        this.gravityAffectsSelectionMap = gravityAffectsSelectionMap;
        this.gravityGravityDirection = gravityGravityDirection;
        this.gravityGravityForce = gravityGravityForce;
        this.gravityGravityForceRandomSpread = gravityGravityForceRandomSpread;
        this.gridGridColor = gridGridColor;
        this.gridGridHeight = gridGridHeight;
        this.gridGridParticleRadius = gridGridParticleRadius;
        this.gridGridPosition = gridGridPosition;
        this.gridGridWidth = gridGridWidth;
        this.gridParticlesAcross = gridParticlesAcross;
        this.gridParticlesDown = gridParticlesDown;
        this.layerExploderExplodeLayer = layerExploderExplodeLayer;
        this.layerExploderRadiusOfNewParticles = layerExploderRadiusOfNewParticles;
        this.layerExploderVelocityDispersion = layerExploderVelocityDispersion;
        this.layerMapAffectsAgeFeather = layerMapAffectsAgeFeather;
        this.layerMapAffectsCharacters = layerMapAffectsCharacters;
        this.layerMapAffectsOlderYoungerThan = layerMapAffectsOlderYoungerThan;
        this.layerMapAffectsParticlesFrom = layerMapAffectsParticlesFrom;
        this.layerMapAffectsSelectionMap = layerMapAffectsSelectionMap;
        this.layerMapLayerMapLayer = layerMapLayerMapLayer;
        this.layerMapTimeOffset = layerMapTimeOffset;
        this.layerMapTimeOffsetType = layerMapTimeOffsetType;
        this.optionsAutoOrientRotation = optionsAutoOrientRotation;
        this.optionsCannonText = optionsCannonText;
        this.optionsGridText = optionsGridText;
        this.particleExploderAffectsAgeFeather = particleExploderAffectsAgeFeather;
        this.particleExploderAffectsCharacters = particleExploderAffectsCharacters;
        this.particleExploderAffectsOlderYoungerThan = particleExploderAffectsOlderYoungerThan;
        this.particleExploderAffectsParticlesFrom = particleExploderAffectsParticlesFrom;
        this.particleExploderAffectsSelectionMap = particleExploderAffectsSelectionMap;
        this.particleExploderRadiusOfNewParticles = particleExploderRadiusOfNewParticles;
        this.particleExploderVelocityDispersion = particleExploderVelocityDispersion;
        this.persistentPropertyMapperAffectsAgeFeather = persistentPropertyMapperAffectsAgeFeather;
        this.persistentPropertyMapperAffectsCharacters = persistentPropertyMapperAffectsCharacters;
        this.persistentPropertyMapperAffectsOlderYoungerThan = persistentPropertyMapperAffectsOlderYoungerThan;
        this.persistentPropertyMapperAffectsParticlesFrom = persistentPropertyMapperAffectsParticlesFrom;
        this.persistentPropertyMapperAffectsSelectionMap = persistentPropertyMapperAffectsSelectionMap;
        this.persistentPropertyMapperBlueMax = persistentPropertyMapperBlueMax;
        this.persistentPropertyMapperBlueMin = persistentPropertyMapperBlueMin;
        this.persistentPropertyMapperGreenMax = persistentPropertyMapperGreenMax;
        this.persistentPropertyMapperGreenMin = persistentPropertyMapperGreenMin;
        this.persistentPropertyMapperMapBlueTo = persistentPropertyMapperMapBlueTo;
        this.persistentPropertyMapperMapGreenTo = persistentPropertyMapperMapGreenTo;
        this.persistentPropertyMapperMapRedTo = persistentPropertyMapperMapRedTo;
        this.persistentPropertyMapperRedMax = persistentPropertyMapperRedMax;
        this.persistentPropertyMapperRedMin = persistentPropertyMapperRedMin;
        this.persistentPropertyMapperUseLayerAsMap = persistentPropertyMapperUseLayerAsMap;
        this.randomSeed = null;
        this.repelAffectsAgeFeather = repelAffectsAgeFeather;
        this.repelAffectsCharacters = repelAffectsCharacters;
        this.repelAffectsOlderYoungerThan = repelAffectsOlderYoungerThan;
        this.repelAffectsParticlesFrom = repelAffectsParticlesFrom;
        this.repelAffectsSelectionMap = repelAffectsSelectionMap;
        this.repelRepelForce = repelRepelForce;
        this.repelRepelForceRadius = repelRepelForceRadius;
        this.repelRepellerAgeFeather = repelRepellerAgeFeather;
        this.repelRepellerCharacters = repelRepellerCharacters;
        this.repelRepellerOlderYoungerThan = repelRepellerOlderYoungerThan;
        this.repelRepellerParticlesFrom = repelRepellerParticlesFrom;
        this.repelRepellerSelectionMap = repelRepellerSelectionMap;
        this.wallAffectsAgeFeather = wallAffectsAgeFeather;
        this.wallAffectsCharacters = wallAffectsCharacters;
        this.wallAffectsOlderYoungerThan = wallAffectsOlderYoungerThan;
        this.wallAffectsParticlesFrom = wallAffectsParticlesFrom;
        this.wallAffectsSelectionMap = wallAffectsSelectionMap;
        this.wallWallBoundary = wallWallBoundary;
    }

    /**
     * Creates options for `CreateParticlePlaygroundOptions` with positional values.
     */
    public CreateParticlePlaygroundOptions(String optionsCannonText, String optionsGridText, Boolean optionsAutoOrientRotation, Vector2 cannonCannonPosition, Double cannonBarrelRadius, Double cannonParticlesPerSecond, Double cannonBarrelAngle, Double cannonDirectionRandomSpread, Double cannonVelocity, Double cannonVelocityRandomSpread, Color4 cannonCannonColor, Double cannonCannonParticleRadius, Vector2 gridGridPosition, Double gridGridWidth, Double gridGridHeight, Double gridParticlesAcross, Double gridParticlesDown, Color4 gridGridColor, Double gridGridParticleRadius, Integer layerExploderExplodeLayer, Double layerExploderRadiusOfNewParticles, Double layerExploderVelocityDispersion, Double particleExploderRadiusOfNewParticles, Double particleExploderVelocityDispersion, Long particleExploderAffectsParticlesFrom, Integer particleExploderAffectsSelectionMap, String particleExploderAffectsCharacters, Double particleExploderAffectsOlderYoungerThan, Double particleExploderAffectsAgeFeather, Integer layerMapLayerMapLayer, Long layerMapTimeOffsetType, Double layerMapTimeOffset, Long layerMapAffectsParticlesFrom, Integer layerMapAffectsSelectionMap, String layerMapAffectsCharacters, Double layerMapAffectsOlderYoungerThan, Double layerMapAffectsAgeFeather, Double gravityGravityForce, Double gravityGravityForceRandomSpread, Double gravityGravityDirection, Long gravityAffectsParticlesFrom, Integer gravityAffectsSelectionMap, String gravityAffectsCharacters, Double gravityAffectsOlderYoungerThan, Double gravityAffectsAgeFeather, Double repelRepelForce, Double repelRepelForceRadius, Long repelRepellerParticlesFrom, Integer repelRepellerSelectionMap, String repelRepellerCharacters, Double repelRepellerOlderYoungerThan, Double repelRepellerAgeFeather, Long repelAffectsParticlesFrom, Integer repelAffectsSelectionMap, String repelAffectsCharacters, Double repelAffectsOlderYoungerThan, Double repelAffectsAgeFeather, Double wallWallBoundary, Long wallAffectsParticlesFrom, Integer wallAffectsSelectionMap, String wallAffectsCharacters, Double wallAffectsOlderYoungerThan, Double wallAffectsAgeFeather, Integer persistentPropertyMapperUseLayerAsMap, Long persistentPropertyMapperMapRedTo, Double persistentPropertyMapperRedMin, Double persistentPropertyMapperRedMax, Long persistentPropertyMapperMapGreenTo, Double persistentPropertyMapperGreenMin, Double persistentPropertyMapperGreenMax, Long persistentPropertyMapperMapBlueTo, Double persistentPropertyMapperBlueMin, Double persistentPropertyMapperBlueMax, Long persistentPropertyMapperAffectsParticlesFrom, Integer persistentPropertyMapperAffectsSelectionMap, String persistentPropertyMapperAffectsCharacters, Double persistentPropertyMapperAffectsOlderYoungerThan, Double persistentPropertyMapperAffectsAgeFeather, Integer ephemeralPropertyMapperUseLayerAsMap, Long ephemeralPropertyMapperMapRedTo, Long ephemeralPropertyMapperRedOperator, Double ephemeralPropertyMapperRedMin, Double ephemeralPropertyMapperRedMax, Long ephemeralPropertyMapperMapGreenTo, Long ephemeralPropertyMapperGreenOperator) {
        this.cannonBarrelAngle = cannonBarrelAngle;
        this.cannonBarrelRadius = cannonBarrelRadius;
        this.cannonCannonColor = cannonCannonColor;
        this.cannonCannonParticleRadius = cannonCannonParticleRadius;
        this.cannonCannonPosition = cannonCannonPosition;
        this.cannonDirectionRandomSpread = cannonDirectionRandomSpread;
        this.cannonParticlesPerSecond = cannonParticlesPerSecond;
        this.cannonVelocity = cannonVelocity;
        this.cannonVelocityRandomSpread = cannonVelocityRandomSpread;
        this.ephemeralPropertyMapperAffectsAgeFeather = null;
        this.ephemeralPropertyMapperAffectsCharacters = null;
        this.ephemeralPropertyMapperAffectsOlderYoungerThan = null;
        this.ephemeralPropertyMapperAffectsParticlesFrom = null;
        this.ephemeralPropertyMapperAffectsSelectionMap = null;
        this.ephemeralPropertyMapperBlueMax = null;
        this.ephemeralPropertyMapperBlueMin = null;
        this.ephemeralPropertyMapperBlueOperator = null;
        this.ephemeralPropertyMapperGreenMax = null;
        this.ephemeralPropertyMapperGreenMin = null;
        this.ephemeralPropertyMapperGreenOperator = ephemeralPropertyMapperGreenOperator;
        this.ephemeralPropertyMapperMapBlueTo = null;
        this.ephemeralPropertyMapperMapGreenTo = ephemeralPropertyMapperMapGreenTo;
        this.ephemeralPropertyMapperMapRedTo = ephemeralPropertyMapperMapRedTo;
        this.ephemeralPropertyMapperRedMax = ephemeralPropertyMapperRedMax;
        this.ephemeralPropertyMapperRedMin = ephemeralPropertyMapperRedMin;
        this.ephemeralPropertyMapperRedOperator = ephemeralPropertyMapperRedOperator;
        this.ephemeralPropertyMapperUseLayerAsMap = ephemeralPropertyMapperUseLayerAsMap;
        this.gravityAffectsAgeFeather = gravityAffectsAgeFeather;
        this.gravityAffectsCharacters = gravityAffectsCharacters;
        this.gravityAffectsOlderYoungerThan = gravityAffectsOlderYoungerThan;
        this.gravityAffectsParticlesFrom = gravityAffectsParticlesFrom;
        this.gravityAffectsSelectionMap = gravityAffectsSelectionMap;
        this.gravityGravityDirection = gravityGravityDirection;
        this.gravityGravityForce = gravityGravityForce;
        this.gravityGravityForceRandomSpread = gravityGravityForceRandomSpread;
        this.gridGridColor = gridGridColor;
        this.gridGridHeight = gridGridHeight;
        this.gridGridParticleRadius = gridGridParticleRadius;
        this.gridGridPosition = gridGridPosition;
        this.gridGridWidth = gridGridWidth;
        this.gridParticlesAcross = gridParticlesAcross;
        this.gridParticlesDown = gridParticlesDown;
        this.layerExploderExplodeLayer = layerExploderExplodeLayer;
        this.layerExploderRadiusOfNewParticles = layerExploderRadiusOfNewParticles;
        this.layerExploderVelocityDispersion = layerExploderVelocityDispersion;
        this.layerMapAffectsAgeFeather = layerMapAffectsAgeFeather;
        this.layerMapAffectsCharacters = layerMapAffectsCharacters;
        this.layerMapAffectsOlderYoungerThan = layerMapAffectsOlderYoungerThan;
        this.layerMapAffectsParticlesFrom = layerMapAffectsParticlesFrom;
        this.layerMapAffectsSelectionMap = layerMapAffectsSelectionMap;
        this.layerMapLayerMapLayer = layerMapLayerMapLayer;
        this.layerMapTimeOffset = layerMapTimeOffset;
        this.layerMapTimeOffsetType = layerMapTimeOffsetType;
        this.optionsAutoOrientRotation = optionsAutoOrientRotation;
        this.optionsCannonText = optionsCannonText;
        this.optionsGridText = optionsGridText;
        this.particleExploderAffectsAgeFeather = particleExploderAffectsAgeFeather;
        this.particleExploderAffectsCharacters = particleExploderAffectsCharacters;
        this.particleExploderAffectsOlderYoungerThan = particleExploderAffectsOlderYoungerThan;
        this.particleExploderAffectsParticlesFrom = particleExploderAffectsParticlesFrom;
        this.particleExploderAffectsSelectionMap = particleExploderAffectsSelectionMap;
        this.particleExploderRadiusOfNewParticles = particleExploderRadiusOfNewParticles;
        this.particleExploderVelocityDispersion = particleExploderVelocityDispersion;
        this.persistentPropertyMapperAffectsAgeFeather = persistentPropertyMapperAffectsAgeFeather;
        this.persistentPropertyMapperAffectsCharacters = persistentPropertyMapperAffectsCharacters;
        this.persistentPropertyMapperAffectsOlderYoungerThan = persistentPropertyMapperAffectsOlderYoungerThan;
        this.persistentPropertyMapperAffectsParticlesFrom = persistentPropertyMapperAffectsParticlesFrom;
        this.persistentPropertyMapperAffectsSelectionMap = persistentPropertyMapperAffectsSelectionMap;
        this.persistentPropertyMapperBlueMax = persistentPropertyMapperBlueMax;
        this.persistentPropertyMapperBlueMin = persistentPropertyMapperBlueMin;
        this.persistentPropertyMapperGreenMax = persistentPropertyMapperGreenMax;
        this.persistentPropertyMapperGreenMin = persistentPropertyMapperGreenMin;
        this.persistentPropertyMapperMapBlueTo = persistentPropertyMapperMapBlueTo;
        this.persistentPropertyMapperMapGreenTo = persistentPropertyMapperMapGreenTo;
        this.persistentPropertyMapperMapRedTo = persistentPropertyMapperMapRedTo;
        this.persistentPropertyMapperRedMax = persistentPropertyMapperRedMax;
        this.persistentPropertyMapperRedMin = persistentPropertyMapperRedMin;
        this.persistentPropertyMapperUseLayerAsMap = persistentPropertyMapperUseLayerAsMap;
        this.randomSeed = null;
        this.repelAffectsAgeFeather = repelAffectsAgeFeather;
        this.repelAffectsCharacters = repelAffectsCharacters;
        this.repelAffectsOlderYoungerThan = repelAffectsOlderYoungerThan;
        this.repelAffectsParticlesFrom = repelAffectsParticlesFrom;
        this.repelAffectsSelectionMap = repelAffectsSelectionMap;
        this.repelRepelForce = repelRepelForce;
        this.repelRepelForceRadius = repelRepelForceRadius;
        this.repelRepellerAgeFeather = repelRepellerAgeFeather;
        this.repelRepellerCharacters = repelRepellerCharacters;
        this.repelRepellerOlderYoungerThan = repelRepellerOlderYoungerThan;
        this.repelRepellerParticlesFrom = repelRepellerParticlesFrom;
        this.repelRepellerSelectionMap = repelRepellerSelectionMap;
        this.wallAffectsAgeFeather = wallAffectsAgeFeather;
        this.wallAffectsCharacters = wallAffectsCharacters;
        this.wallAffectsOlderYoungerThan = wallAffectsOlderYoungerThan;
        this.wallAffectsParticlesFrom = wallAffectsParticlesFrom;
        this.wallAffectsSelectionMap = wallAffectsSelectionMap;
        this.wallWallBoundary = wallWallBoundary;
    }

    /**
     * Creates options for `CreateParticlePlaygroundOptions` with positional values.
     */
    public CreateParticlePlaygroundOptions(String optionsCannonText, String optionsGridText, Boolean optionsAutoOrientRotation, Vector2 cannonCannonPosition, Double cannonBarrelRadius, Double cannonParticlesPerSecond, Double cannonBarrelAngle, Double cannonDirectionRandomSpread, Double cannonVelocity, Double cannonVelocityRandomSpread, Color4 cannonCannonColor, Double cannonCannonParticleRadius, Vector2 gridGridPosition, Double gridGridWidth, Double gridGridHeight, Double gridParticlesAcross, Double gridParticlesDown, Color4 gridGridColor, Double gridGridParticleRadius, Integer layerExploderExplodeLayer, Double layerExploderRadiusOfNewParticles, Double layerExploderVelocityDispersion, Double particleExploderRadiusOfNewParticles, Double particleExploderVelocityDispersion, Long particleExploderAffectsParticlesFrom, Integer particleExploderAffectsSelectionMap, String particleExploderAffectsCharacters, Double particleExploderAffectsOlderYoungerThan, Double particleExploderAffectsAgeFeather, Integer layerMapLayerMapLayer, Long layerMapTimeOffsetType, Double layerMapTimeOffset, Long layerMapAffectsParticlesFrom, Integer layerMapAffectsSelectionMap, String layerMapAffectsCharacters, Double layerMapAffectsOlderYoungerThan, Double layerMapAffectsAgeFeather, Double gravityGravityForce, Double gravityGravityForceRandomSpread, Double gravityGravityDirection, Long gravityAffectsParticlesFrom, Integer gravityAffectsSelectionMap, String gravityAffectsCharacters, Double gravityAffectsOlderYoungerThan, Double gravityAffectsAgeFeather, Double repelRepelForce, Double repelRepelForceRadius, Long repelRepellerParticlesFrom, Integer repelRepellerSelectionMap, String repelRepellerCharacters, Double repelRepellerOlderYoungerThan, Double repelRepellerAgeFeather, Long repelAffectsParticlesFrom, Integer repelAffectsSelectionMap, String repelAffectsCharacters, Double repelAffectsOlderYoungerThan, Double repelAffectsAgeFeather, Double wallWallBoundary, Long wallAffectsParticlesFrom, Integer wallAffectsSelectionMap, String wallAffectsCharacters, Double wallAffectsOlderYoungerThan, Double wallAffectsAgeFeather, Integer persistentPropertyMapperUseLayerAsMap, Long persistentPropertyMapperMapRedTo, Double persistentPropertyMapperRedMin, Double persistentPropertyMapperRedMax, Long persistentPropertyMapperMapGreenTo, Double persistentPropertyMapperGreenMin, Double persistentPropertyMapperGreenMax, Long persistentPropertyMapperMapBlueTo, Double persistentPropertyMapperBlueMin, Double persistentPropertyMapperBlueMax, Long persistentPropertyMapperAffectsParticlesFrom, Integer persistentPropertyMapperAffectsSelectionMap, String persistentPropertyMapperAffectsCharacters, Double persistentPropertyMapperAffectsOlderYoungerThan, Double persistentPropertyMapperAffectsAgeFeather, Integer ephemeralPropertyMapperUseLayerAsMap, Long ephemeralPropertyMapperMapRedTo, Long ephemeralPropertyMapperRedOperator, Double ephemeralPropertyMapperRedMin, Double ephemeralPropertyMapperRedMax, Long ephemeralPropertyMapperMapGreenTo, Long ephemeralPropertyMapperGreenOperator, Double ephemeralPropertyMapperGreenMin) {
        this.cannonBarrelAngle = cannonBarrelAngle;
        this.cannonBarrelRadius = cannonBarrelRadius;
        this.cannonCannonColor = cannonCannonColor;
        this.cannonCannonParticleRadius = cannonCannonParticleRadius;
        this.cannonCannonPosition = cannonCannonPosition;
        this.cannonDirectionRandomSpread = cannonDirectionRandomSpread;
        this.cannonParticlesPerSecond = cannonParticlesPerSecond;
        this.cannonVelocity = cannonVelocity;
        this.cannonVelocityRandomSpread = cannonVelocityRandomSpread;
        this.ephemeralPropertyMapperAffectsAgeFeather = null;
        this.ephemeralPropertyMapperAffectsCharacters = null;
        this.ephemeralPropertyMapperAffectsOlderYoungerThan = null;
        this.ephemeralPropertyMapperAffectsParticlesFrom = null;
        this.ephemeralPropertyMapperAffectsSelectionMap = null;
        this.ephemeralPropertyMapperBlueMax = null;
        this.ephemeralPropertyMapperBlueMin = null;
        this.ephemeralPropertyMapperBlueOperator = null;
        this.ephemeralPropertyMapperGreenMax = null;
        this.ephemeralPropertyMapperGreenMin = ephemeralPropertyMapperGreenMin;
        this.ephemeralPropertyMapperGreenOperator = ephemeralPropertyMapperGreenOperator;
        this.ephemeralPropertyMapperMapBlueTo = null;
        this.ephemeralPropertyMapperMapGreenTo = ephemeralPropertyMapperMapGreenTo;
        this.ephemeralPropertyMapperMapRedTo = ephemeralPropertyMapperMapRedTo;
        this.ephemeralPropertyMapperRedMax = ephemeralPropertyMapperRedMax;
        this.ephemeralPropertyMapperRedMin = ephemeralPropertyMapperRedMin;
        this.ephemeralPropertyMapperRedOperator = ephemeralPropertyMapperRedOperator;
        this.ephemeralPropertyMapperUseLayerAsMap = ephemeralPropertyMapperUseLayerAsMap;
        this.gravityAffectsAgeFeather = gravityAffectsAgeFeather;
        this.gravityAffectsCharacters = gravityAffectsCharacters;
        this.gravityAffectsOlderYoungerThan = gravityAffectsOlderYoungerThan;
        this.gravityAffectsParticlesFrom = gravityAffectsParticlesFrom;
        this.gravityAffectsSelectionMap = gravityAffectsSelectionMap;
        this.gravityGravityDirection = gravityGravityDirection;
        this.gravityGravityForce = gravityGravityForce;
        this.gravityGravityForceRandomSpread = gravityGravityForceRandomSpread;
        this.gridGridColor = gridGridColor;
        this.gridGridHeight = gridGridHeight;
        this.gridGridParticleRadius = gridGridParticleRadius;
        this.gridGridPosition = gridGridPosition;
        this.gridGridWidth = gridGridWidth;
        this.gridParticlesAcross = gridParticlesAcross;
        this.gridParticlesDown = gridParticlesDown;
        this.layerExploderExplodeLayer = layerExploderExplodeLayer;
        this.layerExploderRadiusOfNewParticles = layerExploderRadiusOfNewParticles;
        this.layerExploderVelocityDispersion = layerExploderVelocityDispersion;
        this.layerMapAffectsAgeFeather = layerMapAffectsAgeFeather;
        this.layerMapAffectsCharacters = layerMapAffectsCharacters;
        this.layerMapAffectsOlderYoungerThan = layerMapAffectsOlderYoungerThan;
        this.layerMapAffectsParticlesFrom = layerMapAffectsParticlesFrom;
        this.layerMapAffectsSelectionMap = layerMapAffectsSelectionMap;
        this.layerMapLayerMapLayer = layerMapLayerMapLayer;
        this.layerMapTimeOffset = layerMapTimeOffset;
        this.layerMapTimeOffsetType = layerMapTimeOffsetType;
        this.optionsAutoOrientRotation = optionsAutoOrientRotation;
        this.optionsCannonText = optionsCannonText;
        this.optionsGridText = optionsGridText;
        this.particleExploderAffectsAgeFeather = particleExploderAffectsAgeFeather;
        this.particleExploderAffectsCharacters = particleExploderAffectsCharacters;
        this.particleExploderAffectsOlderYoungerThan = particleExploderAffectsOlderYoungerThan;
        this.particleExploderAffectsParticlesFrom = particleExploderAffectsParticlesFrom;
        this.particleExploderAffectsSelectionMap = particleExploderAffectsSelectionMap;
        this.particleExploderRadiusOfNewParticles = particleExploderRadiusOfNewParticles;
        this.particleExploderVelocityDispersion = particleExploderVelocityDispersion;
        this.persistentPropertyMapperAffectsAgeFeather = persistentPropertyMapperAffectsAgeFeather;
        this.persistentPropertyMapperAffectsCharacters = persistentPropertyMapperAffectsCharacters;
        this.persistentPropertyMapperAffectsOlderYoungerThan = persistentPropertyMapperAffectsOlderYoungerThan;
        this.persistentPropertyMapperAffectsParticlesFrom = persistentPropertyMapperAffectsParticlesFrom;
        this.persistentPropertyMapperAffectsSelectionMap = persistentPropertyMapperAffectsSelectionMap;
        this.persistentPropertyMapperBlueMax = persistentPropertyMapperBlueMax;
        this.persistentPropertyMapperBlueMin = persistentPropertyMapperBlueMin;
        this.persistentPropertyMapperGreenMax = persistentPropertyMapperGreenMax;
        this.persistentPropertyMapperGreenMin = persistentPropertyMapperGreenMin;
        this.persistentPropertyMapperMapBlueTo = persistentPropertyMapperMapBlueTo;
        this.persistentPropertyMapperMapGreenTo = persistentPropertyMapperMapGreenTo;
        this.persistentPropertyMapperMapRedTo = persistentPropertyMapperMapRedTo;
        this.persistentPropertyMapperRedMax = persistentPropertyMapperRedMax;
        this.persistentPropertyMapperRedMin = persistentPropertyMapperRedMin;
        this.persistentPropertyMapperUseLayerAsMap = persistentPropertyMapperUseLayerAsMap;
        this.randomSeed = null;
        this.repelAffectsAgeFeather = repelAffectsAgeFeather;
        this.repelAffectsCharacters = repelAffectsCharacters;
        this.repelAffectsOlderYoungerThan = repelAffectsOlderYoungerThan;
        this.repelAffectsParticlesFrom = repelAffectsParticlesFrom;
        this.repelAffectsSelectionMap = repelAffectsSelectionMap;
        this.repelRepelForce = repelRepelForce;
        this.repelRepelForceRadius = repelRepelForceRadius;
        this.repelRepellerAgeFeather = repelRepellerAgeFeather;
        this.repelRepellerCharacters = repelRepellerCharacters;
        this.repelRepellerOlderYoungerThan = repelRepellerOlderYoungerThan;
        this.repelRepellerParticlesFrom = repelRepellerParticlesFrom;
        this.repelRepellerSelectionMap = repelRepellerSelectionMap;
        this.wallAffectsAgeFeather = wallAffectsAgeFeather;
        this.wallAffectsCharacters = wallAffectsCharacters;
        this.wallAffectsOlderYoungerThan = wallAffectsOlderYoungerThan;
        this.wallAffectsParticlesFrom = wallAffectsParticlesFrom;
        this.wallAffectsSelectionMap = wallAffectsSelectionMap;
        this.wallWallBoundary = wallWallBoundary;
    }

    /**
     * Creates options for `CreateParticlePlaygroundOptions` with positional values.
     */
    public CreateParticlePlaygroundOptions(String optionsCannonText, String optionsGridText, Boolean optionsAutoOrientRotation, Vector2 cannonCannonPosition, Double cannonBarrelRadius, Double cannonParticlesPerSecond, Double cannonBarrelAngle, Double cannonDirectionRandomSpread, Double cannonVelocity, Double cannonVelocityRandomSpread, Color4 cannonCannonColor, Double cannonCannonParticleRadius, Vector2 gridGridPosition, Double gridGridWidth, Double gridGridHeight, Double gridParticlesAcross, Double gridParticlesDown, Color4 gridGridColor, Double gridGridParticleRadius, Integer layerExploderExplodeLayer, Double layerExploderRadiusOfNewParticles, Double layerExploderVelocityDispersion, Double particleExploderRadiusOfNewParticles, Double particleExploderVelocityDispersion, Long particleExploderAffectsParticlesFrom, Integer particleExploderAffectsSelectionMap, String particleExploderAffectsCharacters, Double particleExploderAffectsOlderYoungerThan, Double particleExploderAffectsAgeFeather, Integer layerMapLayerMapLayer, Long layerMapTimeOffsetType, Double layerMapTimeOffset, Long layerMapAffectsParticlesFrom, Integer layerMapAffectsSelectionMap, String layerMapAffectsCharacters, Double layerMapAffectsOlderYoungerThan, Double layerMapAffectsAgeFeather, Double gravityGravityForce, Double gravityGravityForceRandomSpread, Double gravityGravityDirection, Long gravityAffectsParticlesFrom, Integer gravityAffectsSelectionMap, String gravityAffectsCharacters, Double gravityAffectsOlderYoungerThan, Double gravityAffectsAgeFeather, Double repelRepelForce, Double repelRepelForceRadius, Long repelRepellerParticlesFrom, Integer repelRepellerSelectionMap, String repelRepellerCharacters, Double repelRepellerOlderYoungerThan, Double repelRepellerAgeFeather, Long repelAffectsParticlesFrom, Integer repelAffectsSelectionMap, String repelAffectsCharacters, Double repelAffectsOlderYoungerThan, Double repelAffectsAgeFeather, Double wallWallBoundary, Long wallAffectsParticlesFrom, Integer wallAffectsSelectionMap, String wallAffectsCharacters, Double wallAffectsOlderYoungerThan, Double wallAffectsAgeFeather, Integer persistentPropertyMapperUseLayerAsMap, Long persistentPropertyMapperMapRedTo, Double persistentPropertyMapperRedMin, Double persistentPropertyMapperRedMax, Long persistentPropertyMapperMapGreenTo, Double persistentPropertyMapperGreenMin, Double persistentPropertyMapperGreenMax, Long persistentPropertyMapperMapBlueTo, Double persistentPropertyMapperBlueMin, Double persistentPropertyMapperBlueMax, Long persistentPropertyMapperAffectsParticlesFrom, Integer persistentPropertyMapperAffectsSelectionMap, String persistentPropertyMapperAffectsCharacters, Double persistentPropertyMapperAffectsOlderYoungerThan, Double persistentPropertyMapperAffectsAgeFeather, Integer ephemeralPropertyMapperUseLayerAsMap, Long ephemeralPropertyMapperMapRedTo, Long ephemeralPropertyMapperRedOperator, Double ephemeralPropertyMapperRedMin, Double ephemeralPropertyMapperRedMax, Long ephemeralPropertyMapperMapGreenTo, Long ephemeralPropertyMapperGreenOperator, Double ephemeralPropertyMapperGreenMin, Double ephemeralPropertyMapperGreenMax) {
        this.cannonBarrelAngle = cannonBarrelAngle;
        this.cannonBarrelRadius = cannonBarrelRadius;
        this.cannonCannonColor = cannonCannonColor;
        this.cannonCannonParticleRadius = cannonCannonParticleRadius;
        this.cannonCannonPosition = cannonCannonPosition;
        this.cannonDirectionRandomSpread = cannonDirectionRandomSpread;
        this.cannonParticlesPerSecond = cannonParticlesPerSecond;
        this.cannonVelocity = cannonVelocity;
        this.cannonVelocityRandomSpread = cannonVelocityRandomSpread;
        this.ephemeralPropertyMapperAffectsAgeFeather = null;
        this.ephemeralPropertyMapperAffectsCharacters = null;
        this.ephemeralPropertyMapperAffectsOlderYoungerThan = null;
        this.ephemeralPropertyMapperAffectsParticlesFrom = null;
        this.ephemeralPropertyMapperAffectsSelectionMap = null;
        this.ephemeralPropertyMapperBlueMax = null;
        this.ephemeralPropertyMapperBlueMin = null;
        this.ephemeralPropertyMapperBlueOperator = null;
        this.ephemeralPropertyMapperGreenMax = ephemeralPropertyMapperGreenMax;
        this.ephemeralPropertyMapperGreenMin = ephemeralPropertyMapperGreenMin;
        this.ephemeralPropertyMapperGreenOperator = ephemeralPropertyMapperGreenOperator;
        this.ephemeralPropertyMapperMapBlueTo = null;
        this.ephemeralPropertyMapperMapGreenTo = ephemeralPropertyMapperMapGreenTo;
        this.ephemeralPropertyMapperMapRedTo = ephemeralPropertyMapperMapRedTo;
        this.ephemeralPropertyMapperRedMax = ephemeralPropertyMapperRedMax;
        this.ephemeralPropertyMapperRedMin = ephemeralPropertyMapperRedMin;
        this.ephemeralPropertyMapperRedOperator = ephemeralPropertyMapperRedOperator;
        this.ephemeralPropertyMapperUseLayerAsMap = ephemeralPropertyMapperUseLayerAsMap;
        this.gravityAffectsAgeFeather = gravityAffectsAgeFeather;
        this.gravityAffectsCharacters = gravityAffectsCharacters;
        this.gravityAffectsOlderYoungerThan = gravityAffectsOlderYoungerThan;
        this.gravityAffectsParticlesFrom = gravityAffectsParticlesFrom;
        this.gravityAffectsSelectionMap = gravityAffectsSelectionMap;
        this.gravityGravityDirection = gravityGravityDirection;
        this.gravityGravityForce = gravityGravityForce;
        this.gravityGravityForceRandomSpread = gravityGravityForceRandomSpread;
        this.gridGridColor = gridGridColor;
        this.gridGridHeight = gridGridHeight;
        this.gridGridParticleRadius = gridGridParticleRadius;
        this.gridGridPosition = gridGridPosition;
        this.gridGridWidth = gridGridWidth;
        this.gridParticlesAcross = gridParticlesAcross;
        this.gridParticlesDown = gridParticlesDown;
        this.layerExploderExplodeLayer = layerExploderExplodeLayer;
        this.layerExploderRadiusOfNewParticles = layerExploderRadiusOfNewParticles;
        this.layerExploderVelocityDispersion = layerExploderVelocityDispersion;
        this.layerMapAffectsAgeFeather = layerMapAffectsAgeFeather;
        this.layerMapAffectsCharacters = layerMapAffectsCharacters;
        this.layerMapAffectsOlderYoungerThan = layerMapAffectsOlderYoungerThan;
        this.layerMapAffectsParticlesFrom = layerMapAffectsParticlesFrom;
        this.layerMapAffectsSelectionMap = layerMapAffectsSelectionMap;
        this.layerMapLayerMapLayer = layerMapLayerMapLayer;
        this.layerMapTimeOffset = layerMapTimeOffset;
        this.layerMapTimeOffsetType = layerMapTimeOffsetType;
        this.optionsAutoOrientRotation = optionsAutoOrientRotation;
        this.optionsCannonText = optionsCannonText;
        this.optionsGridText = optionsGridText;
        this.particleExploderAffectsAgeFeather = particleExploderAffectsAgeFeather;
        this.particleExploderAffectsCharacters = particleExploderAffectsCharacters;
        this.particleExploderAffectsOlderYoungerThan = particleExploderAffectsOlderYoungerThan;
        this.particleExploderAffectsParticlesFrom = particleExploderAffectsParticlesFrom;
        this.particleExploderAffectsSelectionMap = particleExploderAffectsSelectionMap;
        this.particleExploderRadiusOfNewParticles = particleExploderRadiusOfNewParticles;
        this.particleExploderVelocityDispersion = particleExploderVelocityDispersion;
        this.persistentPropertyMapperAffectsAgeFeather = persistentPropertyMapperAffectsAgeFeather;
        this.persistentPropertyMapperAffectsCharacters = persistentPropertyMapperAffectsCharacters;
        this.persistentPropertyMapperAffectsOlderYoungerThan = persistentPropertyMapperAffectsOlderYoungerThan;
        this.persistentPropertyMapperAffectsParticlesFrom = persistentPropertyMapperAffectsParticlesFrom;
        this.persistentPropertyMapperAffectsSelectionMap = persistentPropertyMapperAffectsSelectionMap;
        this.persistentPropertyMapperBlueMax = persistentPropertyMapperBlueMax;
        this.persistentPropertyMapperBlueMin = persistentPropertyMapperBlueMin;
        this.persistentPropertyMapperGreenMax = persistentPropertyMapperGreenMax;
        this.persistentPropertyMapperGreenMin = persistentPropertyMapperGreenMin;
        this.persistentPropertyMapperMapBlueTo = persistentPropertyMapperMapBlueTo;
        this.persistentPropertyMapperMapGreenTo = persistentPropertyMapperMapGreenTo;
        this.persistentPropertyMapperMapRedTo = persistentPropertyMapperMapRedTo;
        this.persistentPropertyMapperRedMax = persistentPropertyMapperRedMax;
        this.persistentPropertyMapperRedMin = persistentPropertyMapperRedMin;
        this.persistentPropertyMapperUseLayerAsMap = persistentPropertyMapperUseLayerAsMap;
        this.randomSeed = null;
        this.repelAffectsAgeFeather = repelAffectsAgeFeather;
        this.repelAffectsCharacters = repelAffectsCharacters;
        this.repelAffectsOlderYoungerThan = repelAffectsOlderYoungerThan;
        this.repelAffectsParticlesFrom = repelAffectsParticlesFrom;
        this.repelAffectsSelectionMap = repelAffectsSelectionMap;
        this.repelRepelForce = repelRepelForce;
        this.repelRepelForceRadius = repelRepelForceRadius;
        this.repelRepellerAgeFeather = repelRepellerAgeFeather;
        this.repelRepellerCharacters = repelRepellerCharacters;
        this.repelRepellerOlderYoungerThan = repelRepellerOlderYoungerThan;
        this.repelRepellerParticlesFrom = repelRepellerParticlesFrom;
        this.repelRepellerSelectionMap = repelRepellerSelectionMap;
        this.wallAffectsAgeFeather = wallAffectsAgeFeather;
        this.wallAffectsCharacters = wallAffectsCharacters;
        this.wallAffectsOlderYoungerThan = wallAffectsOlderYoungerThan;
        this.wallAffectsParticlesFrom = wallAffectsParticlesFrom;
        this.wallAffectsSelectionMap = wallAffectsSelectionMap;
        this.wallWallBoundary = wallWallBoundary;
    }

    /**
     * Creates options for `CreateParticlePlaygroundOptions` with positional values.
     */
    public CreateParticlePlaygroundOptions(String optionsCannonText, String optionsGridText, Boolean optionsAutoOrientRotation, Vector2 cannonCannonPosition, Double cannonBarrelRadius, Double cannonParticlesPerSecond, Double cannonBarrelAngle, Double cannonDirectionRandomSpread, Double cannonVelocity, Double cannonVelocityRandomSpread, Color4 cannonCannonColor, Double cannonCannonParticleRadius, Vector2 gridGridPosition, Double gridGridWidth, Double gridGridHeight, Double gridParticlesAcross, Double gridParticlesDown, Color4 gridGridColor, Double gridGridParticleRadius, Integer layerExploderExplodeLayer, Double layerExploderRadiusOfNewParticles, Double layerExploderVelocityDispersion, Double particleExploderRadiusOfNewParticles, Double particleExploderVelocityDispersion, Long particleExploderAffectsParticlesFrom, Integer particleExploderAffectsSelectionMap, String particleExploderAffectsCharacters, Double particleExploderAffectsOlderYoungerThan, Double particleExploderAffectsAgeFeather, Integer layerMapLayerMapLayer, Long layerMapTimeOffsetType, Double layerMapTimeOffset, Long layerMapAffectsParticlesFrom, Integer layerMapAffectsSelectionMap, String layerMapAffectsCharacters, Double layerMapAffectsOlderYoungerThan, Double layerMapAffectsAgeFeather, Double gravityGravityForce, Double gravityGravityForceRandomSpread, Double gravityGravityDirection, Long gravityAffectsParticlesFrom, Integer gravityAffectsSelectionMap, String gravityAffectsCharacters, Double gravityAffectsOlderYoungerThan, Double gravityAffectsAgeFeather, Double repelRepelForce, Double repelRepelForceRadius, Long repelRepellerParticlesFrom, Integer repelRepellerSelectionMap, String repelRepellerCharacters, Double repelRepellerOlderYoungerThan, Double repelRepellerAgeFeather, Long repelAffectsParticlesFrom, Integer repelAffectsSelectionMap, String repelAffectsCharacters, Double repelAffectsOlderYoungerThan, Double repelAffectsAgeFeather, Double wallWallBoundary, Long wallAffectsParticlesFrom, Integer wallAffectsSelectionMap, String wallAffectsCharacters, Double wallAffectsOlderYoungerThan, Double wallAffectsAgeFeather, Integer persistentPropertyMapperUseLayerAsMap, Long persistentPropertyMapperMapRedTo, Double persistentPropertyMapperRedMin, Double persistentPropertyMapperRedMax, Long persistentPropertyMapperMapGreenTo, Double persistentPropertyMapperGreenMin, Double persistentPropertyMapperGreenMax, Long persistentPropertyMapperMapBlueTo, Double persistentPropertyMapperBlueMin, Double persistentPropertyMapperBlueMax, Long persistentPropertyMapperAffectsParticlesFrom, Integer persistentPropertyMapperAffectsSelectionMap, String persistentPropertyMapperAffectsCharacters, Double persistentPropertyMapperAffectsOlderYoungerThan, Double persistentPropertyMapperAffectsAgeFeather, Integer ephemeralPropertyMapperUseLayerAsMap, Long ephemeralPropertyMapperMapRedTo, Long ephemeralPropertyMapperRedOperator, Double ephemeralPropertyMapperRedMin, Double ephemeralPropertyMapperRedMax, Long ephemeralPropertyMapperMapGreenTo, Long ephemeralPropertyMapperGreenOperator, Double ephemeralPropertyMapperGreenMin, Double ephemeralPropertyMapperGreenMax, Long ephemeralPropertyMapperMapBlueTo) {
        this.cannonBarrelAngle = cannonBarrelAngle;
        this.cannonBarrelRadius = cannonBarrelRadius;
        this.cannonCannonColor = cannonCannonColor;
        this.cannonCannonParticleRadius = cannonCannonParticleRadius;
        this.cannonCannonPosition = cannonCannonPosition;
        this.cannonDirectionRandomSpread = cannonDirectionRandomSpread;
        this.cannonParticlesPerSecond = cannonParticlesPerSecond;
        this.cannonVelocity = cannonVelocity;
        this.cannonVelocityRandomSpread = cannonVelocityRandomSpread;
        this.ephemeralPropertyMapperAffectsAgeFeather = null;
        this.ephemeralPropertyMapperAffectsCharacters = null;
        this.ephemeralPropertyMapperAffectsOlderYoungerThan = null;
        this.ephemeralPropertyMapperAffectsParticlesFrom = null;
        this.ephemeralPropertyMapperAffectsSelectionMap = null;
        this.ephemeralPropertyMapperBlueMax = null;
        this.ephemeralPropertyMapperBlueMin = null;
        this.ephemeralPropertyMapperBlueOperator = null;
        this.ephemeralPropertyMapperGreenMax = ephemeralPropertyMapperGreenMax;
        this.ephemeralPropertyMapperGreenMin = ephemeralPropertyMapperGreenMin;
        this.ephemeralPropertyMapperGreenOperator = ephemeralPropertyMapperGreenOperator;
        this.ephemeralPropertyMapperMapBlueTo = ephemeralPropertyMapperMapBlueTo;
        this.ephemeralPropertyMapperMapGreenTo = ephemeralPropertyMapperMapGreenTo;
        this.ephemeralPropertyMapperMapRedTo = ephemeralPropertyMapperMapRedTo;
        this.ephemeralPropertyMapperRedMax = ephemeralPropertyMapperRedMax;
        this.ephemeralPropertyMapperRedMin = ephemeralPropertyMapperRedMin;
        this.ephemeralPropertyMapperRedOperator = ephemeralPropertyMapperRedOperator;
        this.ephemeralPropertyMapperUseLayerAsMap = ephemeralPropertyMapperUseLayerAsMap;
        this.gravityAffectsAgeFeather = gravityAffectsAgeFeather;
        this.gravityAffectsCharacters = gravityAffectsCharacters;
        this.gravityAffectsOlderYoungerThan = gravityAffectsOlderYoungerThan;
        this.gravityAffectsParticlesFrom = gravityAffectsParticlesFrom;
        this.gravityAffectsSelectionMap = gravityAffectsSelectionMap;
        this.gravityGravityDirection = gravityGravityDirection;
        this.gravityGravityForce = gravityGravityForce;
        this.gravityGravityForceRandomSpread = gravityGravityForceRandomSpread;
        this.gridGridColor = gridGridColor;
        this.gridGridHeight = gridGridHeight;
        this.gridGridParticleRadius = gridGridParticleRadius;
        this.gridGridPosition = gridGridPosition;
        this.gridGridWidth = gridGridWidth;
        this.gridParticlesAcross = gridParticlesAcross;
        this.gridParticlesDown = gridParticlesDown;
        this.layerExploderExplodeLayer = layerExploderExplodeLayer;
        this.layerExploderRadiusOfNewParticles = layerExploderRadiusOfNewParticles;
        this.layerExploderVelocityDispersion = layerExploderVelocityDispersion;
        this.layerMapAffectsAgeFeather = layerMapAffectsAgeFeather;
        this.layerMapAffectsCharacters = layerMapAffectsCharacters;
        this.layerMapAffectsOlderYoungerThan = layerMapAffectsOlderYoungerThan;
        this.layerMapAffectsParticlesFrom = layerMapAffectsParticlesFrom;
        this.layerMapAffectsSelectionMap = layerMapAffectsSelectionMap;
        this.layerMapLayerMapLayer = layerMapLayerMapLayer;
        this.layerMapTimeOffset = layerMapTimeOffset;
        this.layerMapTimeOffsetType = layerMapTimeOffsetType;
        this.optionsAutoOrientRotation = optionsAutoOrientRotation;
        this.optionsCannonText = optionsCannonText;
        this.optionsGridText = optionsGridText;
        this.particleExploderAffectsAgeFeather = particleExploderAffectsAgeFeather;
        this.particleExploderAffectsCharacters = particleExploderAffectsCharacters;
        this.particleExploderAffectsOlderYoungerThan = particleExploderAffectsOlderYoungerThan;
        this.particleExploderAffectsParticlesFrom = particleExploderAffectsParticlesFrom;
        this.particleExploderAffectsSelectionMap = particleExploderAffectsSelectionMap;
        this.particleExploderRadiusOfNewParticles = particleExploderRadiusOfNewParticles;
        this.particleExploderVelocityDispersion = particleExploderVelocityDispersion;
        this.persistentPropertyMapperAffectsAgeFeather = persistentPropertyMapperAffectsAgeFeather;
        this.persistentPropertyMapperAffectsCharacters = persistentPropertyMapperAffectsCharacters;
        this.persistentPropertyMapperAffectsOlderYoungerThan = persistentPropertyMapperAffectsOlderYoungerThan;
        this.persistentPropertyMapperAffectsParticlesFrom = persistentPropertyMapperAffectsParticlesFrom;
        this.persistentPropertyMapperAffectsSelectionMap = persistentPropertyMapperAffectsSelectionMap;
        this.persistentPropertyMapperBlueMax = persistentPropertyMapperBlueMax;
        this.persistentPropertyMapperBlueMin = persistentPropertyMapperBlueMin;
        this.persistentPropertyMapperGreenMax = persistentPropertyMapperGreenMax;
        this.persistentPropertyMapperGreenMin = persistentPropertyMapperGreenMin;
        this.persistentPropertyMapperMapBlueTo = persistentPropertyMapperMapBlueTo;
        this.persistentPropertyMapperMapGreenTo = persistentPropertyMapperMapGreenTo;
        this.persistentPropertyMapperMapRedTo = persistentPropertyMapperMapRedTo;
        this.persistentPropertyMapperRedMax = persistentPropertyMapperRedMax;
        this.persistentPropertyMapperRedMin = persistentPropertyMapperRedMin;
        this.persistentPropertyMapperUseLayerAsMap = persistentPropertyMapperUseLayerAsMap;
        this.randomSeed = null;
        this.repelAffectsAgeFeather = repelAffectsAgeFeather;
        this.repelAffectsCharacters = repelAffectsCharacters;
        this.repelAffectsOlderYoungerThan = repelAffectsOlderYoungerThan;
        this.repelAffectsParticlesFrom = repelAffectsParticlesFrom;
        this.repelAffectsSelectionMap = repelAffectsSelectionMap;
        this.repelRepelForce = repelRepelForce;
        this.repelRepelForceRadius = repelRepelForceRadius;
        this.repelRepellerAgeFeather = repelRepellerAgeFeather;
        this.repelRepellerCharacters = repelRepellerCharacters;
        this.repelRepellerOlderYoungerThan = repelRepellerOlderYoungerThan;
        this.repelRepellerParticlesFrom = repelRepellerParticlesFrom;
        this.repelRepellerSelectionMap = repelRepellerSelectionMap;
        this.wallAffectsAgeFeather = wallAffectsAgeFeather;
        this.wallAffectsCharacters = wallAffectsCharacters;
        this.wallAffectsOlderYoungerThan = wallAffectsOlderYoungerThan;
        this.wallAffectsParticlesFrom = wallAffectsParticlesFrom;
        this.wallAffectsSelectionMap = wallAffectsSelectionMap;
        this.wallWallBoundary = wallWallBoundary;
    }

    /**
     * Creates options for `CreateParticlePlaygroundOptions` with positional values.
     */
    public CreateParticlePlaygroundOptions(String optionsCannonText, String optionsGridText, Boolean optionsAutoOrientRotation, Vector2 cannonCannonPosition, Double cannonBarrelRadius, Double cannonParticlesPerSecond, Double cannonBarrelAngle, Double cannonDirectionRandomSpread, Double cannonVelocity, Double cannonVelocityRandomSpread, Color4 cannonCannonColor, Double cannonCannonParticleRadius, Vector2 gridGridPosition, Double gridGridWidth, Double gridGridHeight, Double gridParticlesAcross, Double gridParticlesDown, Color4 gridGridColor, Double gridGridParticleRadius, Integer layerExploderExplodeLayer, Double layerExploderRadiusOfNewParticles, Double layerExploderVelocityDispersion, Double particleExploderRadiusOfNewParticles, Double particleExploderVelocityDispersion, Long particleExploderAffectsParticlesFrom, Integer particleExploderAffectsSelectionMap, String particleExploderAffectsCharacters, Double particleExploderAffectsOlderYoungerThan, Double particleExploderAffectsAgeFeather, Integer layerMapLayerMapLayer, Long layerMapTimeOffsetType, Double layerMapTimeOffset, Long layerMapAffectsParticlesFrom, Integer layerMapAffectsSelectionMap, String layerMapAffectsCharacters, Double layerMapAffectsOlderYoungerThan, Double layerMapAffectsAgeFeather, Double gravityGravityForce, Double gravityGravityForceRandomSpread, Double gravityGravityDirection, Long gravityAffectsParticlesFrom, Integer gravityAffectsSelectionMap, String gravityAffectsCharacters, Double gravityAffectsOlderYoungerThan, Double gravityAffectsAgeFeather, Double repelRepelForce, Double repelRepelForceRadius, Long repelRepellerParticlesFrom, Integer repelRepellerSelectionMap, String repelRepellerCharacters, Double repelRepellerOlderYoungerThan, Double repelRepellerAgeFeather, Long repelAffectsParticlesFrom, Integer repelAffectsSelectionMap, String repelAffectsCharacters, Double repelAffectsOlderYoungerThan, Double repelAffectsAgeFeather, Double wallWallBoundary, Long wallAffectsParticlesFrom, Integer wallAffectsSelectionMap, String wallAffectsCharacters, Double wallAffectsOlderYoungerThan, Double wallAffectsAgeFeather, Integer persistentPropertyMapperUseLayerAsMap, Long persistentPropertyMapperMapRedTo, Double persistentPropertyMapperRedMin, Double persistentPropertyMapperRedMax, Long persistentPropertyMapperMapGreenTo, Double persistentPropertyMapperGreenMin, Double persistentPropertyMapperGreenMax, Long persistentPropertyMapperMapBlueTo, Double persistentPropertyMapperBlueMin, Double persistentPropertyMapperBlueMax, Long persistentPropertyMapperAffectsParticlesFrom, Integer persistentPropertyMapperAffectsSelectionMap, String persistentPropertyMapperAffectsCharacters, Double persistentPropertyMapperAffectsOlderYoungerThan, Double persistentPropertyMapperAffectsAgeFeather, Integer ephemeralPropertyMapperUseLayerAsMap, Long ephemeralPropertyMapperMapRedTo, Long ephemeralPropertyMapperRedOperator, Double ephemeralPropertyMapperRedMin, Double ephemeralPropertyMapperRedMax, Long ephemeralPropertyMapperMapGreenTo, Long ephemeralPropertyMapperGreenOperator, Double ephemeralPropertyMapperGreenMin, Double ephemeralPropertyMapperGreenMax, Long ephemeralPropertyMapperMapBlueTo, Long ephemeralPropertyMapperBlueOperator) {
        this.cannonBarrelAngle = cannonBarrelAngle;
        this.cannonBarrelRadius = cannonBarrelRadius;
        this.cannonCannonColor = cannonCannonColor;
        this.cannonCannonParticleRadius = cannonCannonParticleRadius;
        this.cannonCannonPosition = cannonCannonPosition;
        this.cannonDirectionRandomSpread = cannonDirectionRandomSpread;
        this.cannonParticlesPerSecond = cannonParticlesPerSecond;
        this.cannonVelocity = cannonVelocity;
        this.cannonVelocityRandomSpread = cannonVelocityRandomSpread;
        this.ephemeralPropertyMapperAffectsAgeFeather = null;
        this.ephemeralPropertyMapperAffectsCharacters = null;
        this.ephemeralPropertyMapperAffectsOlderYoungerThan = null;
        this.ephemeralPropertyMapperAffectsParticlesFrom = null;
        this.ephemeralPropertyMapperAffectsSelectionMap = null;
        this.ephemeralPropertyMapperBlueMax = null;
        this.ephemeralPropertyMapperBlueMin = null;
        this.ephemeralPropertyMapperBlueOperator = ephemeralPropertyMapperBlueOperator;
        this.ephemeralPropertyMapperGreenMax = ephemeralPropertyMapperGreenMax;
        this.ephemeralPropertyMapperGreenMin = ephemeralPropertyMapperGreenMin;
        this.ephemeralPropertyMapperGreenOperator = ephemeralPropertyMapperGreenOperator;
        this.ephemeralPropertyMapperMapBlueTo = ephemeralPropertyMapperMapBlueTo;
        this.ephemeralPropertyMapperMapGreenTo = ephemeralPropertyMapperMapGreenTo;
        this.ephemeralPropertyMapperMapRedTo = ephemeralPropertyMapperMapRedTo;
        this.ephemeralPropertyMapperRedMax = ephemeralPropertyMapperRedMax;
        this.ephemeralPropertyMapperRedMin = ephemeralPropertyMapperRedMin;
        this.ephemeralPropertyMapperRedOperator = ephemeralPropertyMapperRedOperator;
        this.ephemeralPropertyMapperUseLayerAsMap = ephemeralPropertyMapperUseLayerAsMap;
        this.gravityAffectsAgeFeather = gravityAffectsAgeFeather;
        this.gravityAffectsCharacters = gravityAffectsCharacters;
        this.gravityAffectsOlderYoungerThan = gravityAffectsOlderYoungerThan;
        this.gravityAffectsParticlesFrom = gravityAffectsParticlesFrom;
        this.gravityAffectsSelectionMap = gravityAffectsSelectionMap;
        this.gravityGravityDirection = gravityGravityDirection;
        this.gravityGravityForce = gravityGravityForce;
        this.gravityGravityForceRandomSpread = gravityGravityForceRandomSpread;
        this.gridGridColor = gridGridColor;
        this.gridGridHeight = gridGridHeight;
        this.gridGridParticleRadius = gridGridParticleRadius;
        this.gridGridPosition = gridGridPosition;
        this.gridGridWidth = gridGridWidth;
        this.gridParticlesAcross = gridParticlesAcross;
        this.gridParticlesDown = gridParticlesDown;
        this.layerExploderExplodeLayer = layerExploderExplodeLayer;
        this.layerExploderRadiusOfNewParticles = layerExploderRadiusOfNewParticles;
        this.layerExploderVelocityDispersion = layerExploderVelocityDispersion;
        this.layerMapAffectsAgeFeather = layerMapAffectsAgeFeather;
        this.layerMapAffectsCharacters = layerMapAffectsCharacters;
        this.layerMapAffectsOlderYoungerThan = layerMapAffectsOlderYoungerThan;
        this.layerMapAffectsParticlesFrom = layerMapAffectsParticlesFrom;
        this.layerMapAffectsSelectionMap = layerMapAffectsSelectionMap;
        this.layerMapLayerMapLayer = layerMapLayerMapLayer;
        this.layerMapTimeOffset = layerMapTimeOffset;
        this.layerMapTimeOffsetType = layerMapTimeOffsetType;
        this.optionsAutoOrientRotation = optionsAutoOrientRotation;
        this.optionsCannonText = optionsCannonText;
        this.optionsGridText = optionsGridText;
        this.particleExploderAffectsAgeFeather = particleExploderAffectsAgeFeather;
        this.particleExploderAffectsCharacters = particleExploderAffectsCharacters;
        this.particleExploderAffectsOlderYoungerThan = particleExploderAffectsOlderYoungerThan;
        this.particleExploderAffectsParticlesFrom = particleExploderAffectsParticlesFrom;
        this.particleExploderAffectsSelectionMap = particleExploderAffectsSelectionMap;
        this.particleExploderRadiusOfNewParticles = particleExploderRadiusOfNewParticles;
        this.particleExploderVelocityDispersion = particleExploderVelocityDispersion;
        this.persistentPropertyMapperAffectsAgeFeather = persistentPropertyMapperAffectsAgeFeather;
        this.persistentPropertyMapperAffectsCharacters = persistentPropertyMapperAffectsCharacters;
        this.persistentPropertyMapperAffectsOlderYoungerThan = persistentPropertyMapperAffectsOlderYoungerThan;
        this.persistentPropertyMapperAffectsParticlesFrom = persistentPropertyMapperAffectsParticlesFrom;
        this.persistentPropertyMapperAffectsSelectionMap = persistentPropertyMapperAffectsSelectionMap;
        this.persistentPropertyMapperBlueMax = persistentPropertyMapperBlueMax;
        this.persistentPropertyMapperBlueMin = persistentPropertyMapperBlueMin;
        this.persistentPropertyMapperGreenMax = persistentPropertyMapperGreenMax;
        this.persistentPropertyMapperGreenMin = persistentPropertyMapperGreenMin;
        this.persistentPropertyMapperMapBlueTo = persistentPropertyMapperMapBlueTo;
        this.persistentPropertyMapperMapGreenTo = persistentPropertyMapperMapGreenTo;
        this.persistentPropertyMapperMapRedTo = persistentPropertyMapperMapRedTo;
        this.persistentPropertyMapperRedMax = persistentPropertyMapperRedMax;
        this.persistentPropertyMapperRedMin = persistentPropertyMapperRedMin;
        this.persistentPropertyMapperUseLayerAsMap = persistentPropertyMapperUseLayerAsMap;
        this.randomSeed = null;
        this.repelAffectsAgeFeather = repelAffectsAgeFeather;
        this.repelAffectsCharacters = repelAffectsCharacters;
        this.repelAffectsOlderYoungerThan = repelAffectsOlderYoungerThan;
        this.repelAffectsParticlesFrom = repelAffectsParticlesFrom;
        this.repelAffectsSelectionMap = repelAffectsSelectionMap;
        this.repelRepelForce = repelRepelForce;
        this.repelRepelForceRadius = repelRepelForceRadius;
        this.repelRepellerAgeFeather = repelRepellerAgeFeather;
        this.repelRepellerCharacters = repelRepellerCharacters;
        this.repelRepellerOlderYoungerThan = repelRepellerOlderYoungerThan;
        this.repelRepellerParticlesFrom = repelRepellerParticlesFrom;
        this.repelRepellerSelectionMap = repelRepellerSelectionMap;
        this.wallAffectsAgeFeather = wallAffectsAgeFeather;
        this.wallAffectsCharacters = wallAffectsCharacters;
        this.wallAffectsOlderYoungerThan = wallAffectsOlderYoungerThan;
        this.wallAffectsParticlesFrom = wallAffectsParticlesFrom;
        this.wallAffectsSelectionMap = wallAffectsSelectionMap;
        this.wallWallBoundary = wallWallBoundary;
    }

    /**
     * Creates options for `CreateParticlePlaygroundOptions` with positional values.
     */
    public CreateParticlePlaygroundOptions(String optionsCannonText, String optionsGridText, Boolean optionsAutoOrientRotation, Vector2 cannonCannonPosition, Double cannonBarrelRadius, Double cannonParticlesPerSecond, Double cannonBarrelAngle, Double cannonDirectionRandomSpread, Double cannonVelocity, Double cannonVelocityRandomSpread, Color4 cannonCannonColor, Double cannonCannonParticleRadius, Vector2 gridGridPosition, Double gridGridWidth, Double gridGridHeight, Double gridParticlesAcross, Double gridParticlesDown, Color4 gridGridColor, Double gridGridParticleRadius, Integer layerExploderExplodeLayer, Double layerExploderRadiusOfNewParticles, Double layerExploderVelocityDispersion, Double particleExploderRadiusOfNewParticles, Double particleExploderVelocityDispersion, Long particleExploderAffectsParticlesFrom, Integer particleExploderAffectsSelectionMap, String particleExploderAffectsCharacters, Double particleExploderAffectsOlderYoungerThan, Double particleExploderAffectsAgeFeather, Integer layerMapLayerMapLayer, Long layerMapTimeOffsetType, Double layerMapTimeOffset, Long layerMapAffectsParticlesFrom, Integer layerMapAffectsSelectionMap, String layerMapAffectsCharacters, Double layerMapAffectsOlderYoungerThan, Double layerMapAffectsAgeFeather, Double gravityGravityForce, Double gravityGravityForceRandomSpread, Double gravityGravityDirection, Long gravityAffectsParticlesFrom, Integer gravityAffectsSelectionMap, String gravityAffectsCharacters, Double gravityAffectsOlderYoungerThan, Double gravityAffectsAgeFeather, Double repelRepelForce, Double repelRepelForceRadius, Long repelRepellerParticlesFrom, Integer repelRepellerSelectionMap, String repelRepellerCharacters, Double repelRepellerOlderYoungerThan, Double repelRepellerAgeFeather, Long repelAffectsParticlesFrom, Integer repelAffectsSelectionMap, String repelAffectsCharacters, Double repelAffectsOlderYoungerThan, Double repelAffectsAgeFeather, Double wallWallBoundary, Long wallAffectsParticlesFrom, Integer wallAffectsSelectionMap, String wallAffectsCharacters, Double wallAffectsOlderYoungerThan, Double wallAffectsAgeFeather, Integer persistentPropertyMapperUseLayerAsMap, Long persistentPropertyMapperMapRedTo, Double persistentPropertyMapperRedMin, Double persistentPropertyMapperRedMax, Long persistentPropertyMapperMapGreenTo, Double persistentPropertyMapperGreenMin, Double persistentPropertyMapperGreenMax, Long persistentPropertyMapperMapBlueTo, Double persistentPropertyMapperBlueMin, Double persistentPropertyMapperBlueMax, Long persistentPropertyMapperAffectsParticlesFrom, Integer persistentPropertyMapperAffectsSelectionMap, String persistentPropertyMapperAffectsCharacters, Double persistentPropertyMapperAffectsOlderYoungerThan, Double persistentPropertyMapperAffectsAgeFeather, Integer ephemeralPropertyMapperUseLayerAsMap, Long ephemeralPropertyMapperMapRedTo, Long ephemeralPropertyMapperRedOperator, Double ephemeralPropertyMapperRedMin, Double ephemeralPropertyMapperRedMax, Long ephemeralPropertyMapperMapGreenTo, Long ephemeralPropertyMapperGreenOperator, Double ephemeralPropertyMapperGreenMin, Double ephemeralPropertyMapperGreenMax, Long ephemeralPropertyMapperMapBlueTo, Long ephemeralPropertyMapperBlueOperator, Double ephemeralPropertyMapperBlueMin) {
        this.cannonBarrelAngle = cannonBarrelAngle;
        this.cannonBarrelRadius = cannonBarrelRadius;
        this.cannonCannonColor = cannonCannonColor;
        this.cannonCannonParticleRadius = cannonCannonParticleRadius;
        this.cannonCannonPosition = cannonCannonPosition;
        this.cannonDirectionRandomSpread = cannonDirectionRandomSpread;
        this.cannonParticlesPerSecond = cannonParticlesPerSecond;
        this.cannonVelocity = cannonVelocity;
        this.cannonVelocityRandomSpread = cannonVelocityRandomSpread;
        this.ephemeralPropertyMapperAffectsAgeFeather = null;
        this.ephemeralPropertyMapperAffectsCharacters = null;
        this.ephemeralPropertyMapperAffectsOlderYoungerThan = null;
        this.ephemeralPropertyMapperAffectsParticlesFrom = null;
        this.ephemeralPropertyMapperAffectsSelectionMap = null;
        this.ephemeralPropertyMapperBlueMax = null;
        this.ephemeralPropertyMapperBlueMin = ephemeralPropertyMapperBlueMin;
        this.ephemeralPropertyMapperBlueOperator = ephemeralPropertyMapperBlueOperator;
        this.ephemeralPropertyMapperGreenMax = ephemeralPropertyMapperGreenMax;
        this.ephemeralPropertyMapperGreenMin = ephemeralPropertyMapperGreenMin;
        this.ephemeralPropertyMapperGreenOperator = ephemeralPropertyMapperGreenOperator;
        this.ephemeralPropertyMapperMapBlueTo = ephemeralPropertyMapperMapBlueTo;
        this.ephemeralPropertyMapperMapGreenTo = ephemeralPropertyMapperMapGreenTo;
        this.ephemeralPropertyMapperMapRedTo = ephemeralPropertyMapperMapRedTo;
        this.ephemeralPropertyMapperRedMax = ephemeralPropertyMapperRedMax;
        this.ephemeralPropertyMapperRedMin = ephemeralPropertyMapperRedMin;
        this.ephemeralPropertyMapperRedOperator = ephemeralPropertyMapperRedOperator;
        this.ephemeralPropertyMapperUseLayerAsMap = ephemeralPropertyMapperUseLayerAsMap;
        this.gravityAffectsAgeFeather = gravityAffectsAgeFeather;
        this.gravityAffectsCharacters = gravityAffectsCharacters;
        this.gravityAffectsOlderYoungerThan = gravityAffectsOlderYoungerThan;
        this.gravityAffectsParticlesFrom = gravityAffectsParticlesFrom;
        this.gravityAffectsSelectionMap = gravityAffectsSelectionMap;
        this.gravityGravityDirection = gravityGravityDirection;
        this.gravityGravityForce = gravityGravityForce;
        this.gravityGravityForceRandomSpread = gravityGravityForceRandomSpread;
        this.gridGridColor = gridGridColor;
        this.gridGridHeight = gridGridHeight;
        this.gridGridParticleRadius = gridGridParticleRadius;
        this.gridGridPosition = gridGridPosition;
        this.gridGridWidth = gridGridWidth;
        this.gridParticlesAcross = gridParticlesAcross;
        this.gridParticlesDown = gridParticlesDown;
        this.layerExploderExplodeLayer = layerExploderExplodeLayer;
        this.layerExploderRadiusOfNewParticles = layerExploderRadiusOfNewParticles;
        this.layerExploderVelocityDispersion = layerExploderVelocityDispersion;
        this.layerMapAffectsAgeFeather = layerMapAffectsAgeFeather;
        this.layerMapAffectsCharacters = layerMapAffectsCharacters;
        this.layerMapAffectsOlderYoungerThan = layerMapAffectsOlderYoungerThan;
        this.layerMapAffectsParticlesFrom = layerMapAffectsParticlesFrom;
        this.layerMapAffectsSelectionMap = layerMapAffectsSelectionMap;
        this.layerMapLayerMapLayer = layerMapLayerMapLayer;
        this.layerMapTimeOffset = layerMapTimeOffset;
        this.layerMapTimeOffsetType = layerMapTimeOffsetType;
        this.optionsAutoOrientRotation = optionsAutoOrientRotation;
        this.optionsCannonText = optionsCannonText;
        this.optionsGridText = optionsGridText;
        this.particleExploderAffectsAgeFeather = particleExploderAffectsAgeFeather;
        this.particleExploderAffectsCharacters = particleExploderAffectsCharacters;
        this.particleExploderAffectsOlderYoungerThan = particleExploderAffectsOlderYoungerThan;
        this.particleExploderAffectsParticlesFrom = particleExploderAffectsParticlesFrom;
        this.particleExploderAffectsSelectionMap = particleExploderAffectsSelectionMap;
        this.particleExploderRadiusOfNewParticles = particleExploderRadiusOfNewParticles;
        this.particleExploderVelocityDispersion = particleExploderVelocityDispersion;
        this.persistentPropertyMapperAffectsAgeFeather = persistentPropertyMapperAffectsAgeFeather;
        this.persistentPropertyMapperAffectsCharacters = persistentPropertyMapperAffectsCharacters;
        this.persistentPropertyMapperAffectsOlderYoungerThan = persistentPropertyMapperAffectsOlderYoungerThan;
        this.persistentPropertyMapperAffectsParticlesFrom = persistentPropertyMapperAffectsParticlesFrom;
        this.persistentPropertyMapperAffectsSelectionMap = persistentPropertyMapperAffectsSelectionMap;
        this.persistentPropertyMapperBlueMax = persistentPropertyMapperBlueMax;
        this.persistentPropertyMapperBlueMin = persistentPropertyMapperBlueMin;
        this.persistentPropertyMapperGreenMax = persistentPropertyMapperGreenMax;
        this.persistentPropertyMapperGreenMin = persistentPropertyMapperGreenMin;
        this.persistentPropertyMapperMapBlueTo = persistentPropertyMapperMapBlueTo;
        this.persistentPropertyMapperMapGreenTo = persistentPropertyMapperMapGreenTo;
        this.persistentPropertyMapperMapRedTo = persistentPropertyMapperMapRedTo;
        this.persistentPropertyMapperRedMax = persistentPropertyMapperRedMax;
        this.persistentPropertyMapperRedMin = persistentPropertyMapperRedMin;
        this.persistentPropertyMapperUseLayerAsMap = persistentPropertyMapperUseLayerAsMap;
        this.randomSeed = null;
        this.repelAffectsAgeFeather = repelAffectsAgeFeather;
        this.repelAffectsCharacters = repelAffectsCharacters;
        this.repelAffectsOlderYoungerThan = repelAffectsOlderYoungerThan;
        this.repelAffectsParticlesFrom = repelAffectsParticlesFrom;
        this.repelAffectsSelectionMap = repelAffectsSelectionMap;
        this.repelRepelForce = repelRepelForce;
        this.repelRepelForceRadius = repelRepelForceRadius;
        this.repelRepellerAgeFeather = repelRepellerAgeFeather;
        this.repelRepellerCharacters = repelRepellerCharacters;
        this.repelRepellerOlderYoungerThan = repelRepellerOlderYoungerThan;
        this.repelRepellerParticlesFrom = repelRepellerParticlesFrom;
        this.repelRepellerSelectionMap = repelRepellerSelectionMap;
        this.wallAffectsAgeFeather = wallAffectsAgeFeather;
        this.wallAffectsCharacters = wallAffectsCharacters;
        this.wallAffectsOlderYoungerThan = wallAffectsOlderYoungerThan;
        this.wallAffectsParticlesFrom = wallAffectsParticlesFrom;
        this.wallAffectsSelectionMap = wallAffectsSelectionMap;
        this.wallWallBoundary = wallWallBoundary;
    }

    /**
     * Creates options for `CreateParticlePlaygroundOptions` with positional values.
     */
    public CreateParticlePlaygroundOptions(String optionsCannonText, String optionsGridText, Boolean optionsAutoOrientRotation, Vector2 cannonCannonPosition, Double cannonBarrelRadius, Double cannonParticlesPerSecond, Double cannonBarrelAngle, Double cannonDirectionRandomSpread, Double cannonVelocity, Double cannonVelocityRandomSpread, Color4 cannonCannonColor, Double cannonCannonParticleRadius, Vector2 gridGridPosition, Double gridGridWidth, Double gridGridHeight, Double gridParticlesAcross, Double gridParticlesDown, Color4 gridGridColor, Double gridGridParticleRadius, Integer layerExploderExplodeLayer, Double layerExploderRadiusOfNewParticles, Double layerExploderVelocityDispersion, Double particleExploderRadiusOfNewParticles, Double particleExploderVelocityDispersion, Long particleExploderAffectsParticlesFrom, Integer particleExploderAffectsSelectionMap, String particleExploderAffectsCharacters, Double particleExploderAffectsOlderYoungerThan, Double particleExploderAffectsAgeFeather, Integer layerMapLayerMapLayer, Long layerMapTimeOffsetType, Double layerMapTimeOffset, Long layerMapAffectsParticlesFrom, Integer layerMapAffectsSelectionMap, String layerMapAffectsCharacters, Double layerMapAffectsOlderYoungerThan, Double layerMapAffectsAgeFeather, Double gravityGravityForce, Double gravityGravityForceRandomSpread, Double gravityGravityDirection, Long gravityAffectsParticlesFrom, Integer gravityAffectsSelectionMap, String gravityAffectsCharacters, Double gravityAffectsOlderYoungerThan, Double gravityAffectsAgeFeather, Double repelRepelForce, Double repelRepelForceRadius, Long repelRepellerParticlesFrom, Integer repelRepellerSelectionMap, String repelRepellerCharacters, Double repelRepellerOlderYoungerThan, Double repelRepellerAgeFeather, Long repelAffectsParticlesFrom, Integer repelAffectsSelectionMap, String repelAffectsCharacters, Double repelAffectsOlderYoungerThan, Double repelAffectsAgeFeather, Double wallWallBoundary, Long wallAffectsParticlesFrom, Integer wallAffectsSelectionMap, String wallAffectsCharacters, Double wallAffectsOlderYoungerThan, Double wallAffectsAgeFeather, Integer persistentPropertyMapperUseLayerAsMap, Long persistentPropertyMapperMapRedTo, Double persistentPropertyMapperRedMin, Double persistentPropertyMapperRedMax, Long persistentPropertyMapperMapGreenTo, Double persistentPropertyMapperGreenMin, Double persistentPropertyMapperGreenMax, Long persistentPropertyMapperMapBlueTo, Double persistentPropertyMapperBlueMin, Double persistentPropertyMapperBlueMax, Long persistentPropertyMapperAffectsParticlesFrom, Integer persistentPropertyMapperAffectsSelectionMap, String persistentPropertyMapperAffectsCharacters, Double persistentPropertyMapperAffectsOlderYoungerThan, Double persistentPropertyMapperAffectsAgeFeather, Integer ephemeralPropertyMapperUseLayerAsMap, Long ephemeralPropertyMapperMapRedTo, Long ephemeralPropertyMapperRedOperator, Double ephemeralPropertyMapperRedMin, Double ephemeralPropertyMapperRedMax, Long ephemeralPropertyMapperMapGreenTo, Long ephemeralPropertyMapperGreenOperator, Double ephemeralPropertyMapperGreenMin, Double ephemeralPropertyMapperGreenMax, Long ephemeralPropertyMapperMapBlueTo, Long ephemeralPropertyMapperBlueOperator, Double ephemeralPropertyMapperBlueMin, Double ephemeralPropertyMapperBlueMax) {
        this.cannonBarrelAngle = cannonBarrelAngle;
        this.cannonBarrelRadius = cannonBarrelRadius;
        this.cannonCannonColor = cannonCannonColor;
        this.cannonCannonParticleRadius = cannonCannonParticleRadius;
        this.cannonCannonPosition = cannonCannonPosition;
        this.cannonDirectionRandomSpread = cannonDirectionRandomSpread;
        this.cannonParticlesPerSecond = cannonParticlesPerSecond;
        this.cannonVelocity = cannonVelocity;
        this.cannonVelocityRandomSpread = cannonVelocityRandomSpread;
        this.ephemeralPropertyMapperAffectsAgeFeather = null;
        this.ephemeralPropertyMapperAffectsCharacters = null;
        this.ephemeralPropertyMapperAffectsOlderYoungerThan = null;
        this.ephemeralPropertyMapperAffectsParticlesFrom = null;
        this.ephemeralPropertyMapperAffectsSelectionMap = null;
        this.ephemeralPropertyMapperBlueMax = ephemeralPropertyMapperBlueMax;
        this.ephemeralPropertyMapperBlueMin = ephemeralPropertyMapperBlueMin;
        this.ephemeralPropertyMapperBlueOperator = ephemeralPropertyMapperBlueOperator;
        this.ephemeralPropertyMapperGreenMax = ephemeralPropertyMapperGreenMax;
        this.ephemeralPropertyMapperGreenMin = ephemeralPropertyMapperGreenMin;
        this.ephemeralPropertyMapperGreenOperator = ephemeralPropertyMapperGreenOperator;
        this.ephemeralPropertyMapperMapBlueTo = ephemeralPropertyMapperMapBlueTo;
        this.ephemeralPropertyMapperMapGreenTo = ephemeralPropertyMapperMapGreenTo;
        this.ephemeralPropertyMapperMapRedTo = ephemeralPropertyMapperMapRedTo;
        this.ephemeralPropertyMapperRedMax = ephemeralPropertyMapperRedMax;
        this.ephemeralPropertyMapperRedMin = ephemeralPropertyMapperRedMin;
        this.ephemeralPropertyMapperRedOperator = ephemeralPropertyMapperRedOperator;
        this.ephemeralPropertyMapperUseLayerAsMap = ephemeralPropertyMapperUseLayerAsMap;
        this.gravityAffectsAgeFeather = gravityAffectsAgeFeather;
        this.gravityAffectsCharacters = gravityAffectsCharacters;
        this.gravityAffectsOlderYoungerThan = gravityAffectsOlderYoungerThan;
        this.gravityAffectsParticlesFrom = gravityAffectsParticlesFrom;
        this.gravityAffectsSelectionMap = gravityAffectsSelectionMap;
        this.gravityGravityDirection = gravityGravityDirection;
        this.gravityGravityForce = gravityGravityForce;
        this.gravityGravityForceRandomSpread = gravityGravityForceRandomSpread;
        this.gridGridColor = gridGridColor;
        this.gridGridHeight = gridGridHeight;
        this.gridGridParticleRadius = gridGridParticleRadius;
        this.gridGridPosition = gridGridPosition;
        this.gridGridWidth = gridGridWidth;
        this.gridParticlesAcross = gridParticlesAcross;
        this.gridParticlesDown = gridParticlesDown;
        this.layerExploderExplodeLayer = layerExploderExplodeLayer;
        this.layerExploderRadiusOfNewParticles = layerExploderRadiusOfNewParticles;
        this.layerExploderVelocityDispersion = layerExploderVelocityDispersion;
        this.layerMapAffectsAgeFeather = layerMapAffectsAgeFeather;
        this.layerMapAffectsCharacters = layerMapAffectsCharacters;
        this.layerMapAffectsOlderYoungerThan = layerMapAffectsOlderYoungerThan;
        this.layerMapAffectsParticlesFrom = layerMapAffectsParticlesFrom;
        this.layerMapAffectsSelectionMap = layerMapAffectsSelectionMap;
        this.layerMapLayerMapLayer = layerMapLayerMapLayer;
        this.layerMapTimeOffset = layerMapTimeOffset;
        this.layerMapTimeOffsetType = layerMapTimeOffsetType;
        this.optionsAutoOrientRotation = optionsAutoOrientRotation;
        this.optionsCannonText = optionsCannonText;
        this.optionsGridText = optionsGridText;
        this.particleExploderAffectsAgeFeather = particleExploderAffectsAgeFeather;
        this.particleExploderAffectsCharacters = particleExploderAffectsCharacters;
        this.particleExploderAffectsOlderYoungerThan = particleExploderAffectsOlderYoungerThan;
        this.particleExploderAffectsParticlesFrom = particleExploderAffectsParticlesFrom;
        this.particleExploderAffectsSelectionMap = particleExploderAffectsSelectionMap;
        this.particleExploderRadiusOfNewParticles = particleExploderRadiusOfNewParticles;
        this.particleExploderVelocityDispersion = particleExploderVelocityDispersion;
        this.persistentPropertyMapperAffectsAgeFeather = persistentPropertyMapperAffectsAgeFeather;
        this.persistentPropertyMapperAffectsCharacters = persistentPropertyMapperAffectsCharacters;
        this.persistentPropertyMapperAffectsOlderYoungerThan = persistentPropertyMapperAffectsOlderYoungerThan;
        this.persistentPropertyMapperAffectsParticlesFrom = persistentPropertyMapperAffectsParticlesFrom;
        this.persistentPropertyMapperAffectsSelectionMap = persistentPropertyMapperAffectsSelectionMap;
        this.persistentPropertyMapperBlueMax = persistentPropertyMapperBlueMax;
        this.persistentPropertyMapperBlueMin = persistentPropertyMapperBlueMin;
        this.persistentPropertyMapperGreenMax = persistentPropertyMapperGreenMax;
        this.persistentPropertyMapperGreenMin = persistentPropertyMapperGreenMin;
        this.persistentPropertyMapperMapBlueTo = persistentPropertyMapperMapBlueTo;
        this.persistentPropertyMapperMapGreenTo = persistentPropertyMapperMapGreenTo;
        this.persistentPropertyMapperMapRedTo = persistentPropertyMapperMapRedTo;
        this.persistentPropertyMapperRedMax = persistentPropertyMapperRedMax;
        this.persistentPropertyMapperRedMin = persistentPropertyMapperRedMin;
        this.persistentPropertyMapperUseLayerAsMap = persistentPropertyMapperUseLayerAsMap;
        this.randomSeed = null;
        this.repelAffectsAgeFeather = repelAffectsAgeFeather;
        this.repelAffectsCharacters = repelAffectsCharacters;
        this.repelAffectsOlderYoungerThan = repelAffectsOlderYoungerThan;
        this.repelAffectsParticlesFrom = repelAffectsParticlesFrom;
        this.repelAffectsSelectionMap = repelAffectsSelectionMap;
        this.repelRepelForce = repelRepelForce;
        this.repelRepelForceRadius = repelRepelForceRadius;
        this.repelRepellerAgeFeather = repelRepellerAgeFeather;
        this.repelRepellerCharacters = repelRepellerCharacters;
        this.repelRepellerOlderYoungerThan = repelRepellerOlderYoungerThan;
        this.repelRepellerParticlesFrom = repelRepellerParticlesFrom;
        this.repelRepellerSelectionMap = repelRepellerSelectionMap;
        this.wallAffectsAgeFeather = wallAffectsAgeFeather;
        this.wallAffectsCharacters = wallAffectsCharacters;
        this.wallAffectsOlderYoungerThan = wallAffectsOlderYoungerThan;
        this.wallAffectsParticlesFrom = wallAffectsParticlesFrom;
        this.wallAffectsSelectionMap = wallAffectsSelectionMap;
        this.wallWallBoundary = wallWallBoundary;
    }

    /**
     * Creates options for `CreateParticlePlaygroundOptions` with positional values.
     */
    public CreateParticlePlaygroundOptions(String optionsCannonText, String optionsGridText, Boolean optionsAutoOrientRotation, Vector2 cannonCannonPosition, Double cannonBarrelRadius, Double cannonParticlesPerSecond, Double cannonBarrelAngle, Double cannonDirectionRandomSpread, Double cannonVelocity, Double cannonVelocityRandomSpread, Color4 cannonCannonColor, Double cannonCannonParticleRadius, Vector2 gridGridPosition, Double gridGridWidth, Double gridGridHeight, Double gridParticlesAcross, Double gridParticlesDown, Color4 gridGridColor, Double gridGridParticleRadius, Integer layerExploderExplodeLayer, Double layerExploderRadiusOfNewParticles, Double layerExploderVelocityDispersion, Double particleExploderRadiusOfNewParticles, Double particleExploderVelocityDispersion, Long particleExploderAffectsParticlesFrom, Integer particleExploderAffectsSelectionMap, String particleExploderAffectsCharacters, Double particleExploderAffectsOlderYoungerThan, Double particleExploderAffectsAgeFeather, Integer layerMapLayerMapLayer, Long layerMapTimeOffsetType, Double layerMapTimeOffset, Long layerMapAffectsParticlesFrom, Integer layerMapAffectsSelectionMap, String layerMapAffectsCharacters, Double layerMapAffectsOlderYoungerThan, Double layerMapAffectsAgeFeather, Double gravityGravityForce, Double gravityGravityForceRandomSpread, Double gravityGravityDirection, Long gravityAffectsParticlesFrom, Integer gravityAffectsSelectionMap, String gravityAffectsCharacters, Double gravityAffectsOlderYoungerThan, Double gravityAffectsAgeFeather, Double repelRepelForce, Double repelRepelForceRadius, Long repelRepellerParticlesFrom, Integer repelRepellerSelectionMap, String repelRepellerCharacters, Double repelRepellerOlderYoungerThan, Double repelRepellerAgeFeather, Long repelAffectsParticlesFrom, Integer repelAffectsSelectionMap, String repelAffectsCharacters, Double repelAffectsOlderYoungerThan, Double repelAffectsAgeFeather, Double wallWallBoundary, Long wallAffectsParticlesFrom, Integer wallAffectsSelectionMap, String wallAffectsCharacters, Double wallAffectsOlderYoungerThan, Double wallAffectsAgeFeather, Integer persistentPropertyMapperUseLayerAsMap, Long persistentPropertyMapperMapRedTo, Double persistentPropertyMapperRedMin, Double persistentPropertyMapperRedMax, Long persistentPropertyMapperMapGreenTo, Double persistentPropertyMapperGreenMin, Double persistentPropertyMapperGreenMax, Long persistentPropertyMapperMapBlueTo, Double persistentPropertyMapperBlueMin, Double persistentPropertyMapperBlueMax, Long persistentPropertyMapperAffectsParticlesFrom, Integer persistentPropertyMapperAffectsSelectionMap, String persistentPropertyMapperAffectsCharacters, Double persistentPropertyMapperAffectsOlderYoungerThan, Double persistentPropertyMapperAffectsAgeFeather, Integer ephemeralPropertyMapperUseLayerAsMap, Long ephemeralPropertyMapperMapRedTo, Long ephemeralPropertyMapperRedOperator, Double ephemeralPropertyMapperRedMin, Double ephemeralPropertyMapperRedMax, Long ephemeralPropertyMapperMapGreenTo, Long ephemeralPropertyMapperGreenOperator, Double ephemeralPropertyMapperGreenMin, Double ephemeralPropertyMapperGreenMax, Long ephemeralPropertyMapperMapBlueTo, Long ephemeralPropertyMapperBlueOperator, Double ephemeralPropertyMapperBlueMin, Double ephemeralPropertyMapperBlueMax, Long ephemeralPropertyMapperAffectsParticlesFrom) {
        this.cannonBarrelAngle = cannonBarrelAngle;
        this.cannonBarrelRadius = cannonBarrelRadius;
        this.cannonCannonColor = cannonCannonColor;
        this.cannonCannonParticleRadius = cannonCannonParticleRadius;
        this.cannonCannonPosition = cannonCannonPosition;
        this.cannonDirectionRandomSpread = cannonDirectionRandomSpread;
        this.cannonParticlesPerSecond = cannonParticlesPerSecond;
        this.cannonVelocity = cannonVelocity;
        this.cannonVelocityRandomSpread = cannonVelocityRandomSpread;
        this.ephemeralPropertyMapperAffectsAgeFeather = null;
        this.ephemeralPropertyMapperAffectsCharacters = null;
        this.ephemeralPropertyMapperAffectsOlderYoungerThan = null;
        this.ephemeralPropertyMapperAffectsParticlesFrom = ephemeralPropertyMapperAffectsParticlesFrom;
        this.ephemeralPropertyMapperAffectsSelectionMap = null;
        this.ephemeralPropertyMapperBlueMax = ephemeralPropertyMapperBlueMax;
        this.ephemeralPropertyMapperBlueMin = ephemeralPropertyMapperBlueMin;
        this.ephemeralPropertyMapperBlueOperator = ephemeralPropertyMapperBlueOperator;
        this.ephemeralPropertyMapperGreenMax = ephemeralPropertyMapperGreenMax;
        this.ephemeralPropertyMapperGreenMin = ephemeralPropertyMapperGreenMin;
        this.ephemeralPropertyMapperGreenOperator = ephemeralPropertyMapperGreenOperator;
        this.ephemeralPropertyMapperMapBlueTo = ephemeralPropertyMapperMapBlueTo;
        this.ephemeralPropertyMapperMapGreenTo = ephemeralPropertyMapperMapGreenTo;
        this.ephemeralPropertyMapperMapRedTo = ephemeralPropertyMapperMapRedTo;
        this.ephemeralPropertyMapperRedMax = ephemeralPropertyMapperRedMax;
        this.ephemeralPropertyMapperRedMin = ephemeralPropertyMapperRedMin;
        this.ephemeralPropertyMapperRedOperator = ephemeralPropertyMapperRedOperator;
        this.ephemeralPropertyMapperUseLayerAsMap = ephemeralPropertyMapperUseLayerAsMap;
        this.gravityAffectsAgeFeather = gravityAffectsAgeFeather;
        this.gravityAffectsCharacters = gravityAffectsCharacters;
        this.gravityAffectsOlderYoungerThan = gravityAffectsOlderYoungerThan;
        this.gravityAffectsParticlesFrom = gravityAffectsParticlesFrom;
        this.gravityAffectsSelectionMap = gravityAffectsSelectionMap;
        this.gravityGravityDirection = gravityGravityDirection;
        this.gravityGravityForce = gravityGravityForce;
        this.gravityGravityForceRandomSpread = gravityGravityForceRandomSpread;
        this.gridGridColor = gridGridColor;
        this.gridGridHeight = gridGridHeight;
        this.gridGridParticleRadius = gridGridParticleRadius;
        this.gridGridPosition = gridGridPosition;
        this.gridGridWidth = gridGridWidth;
        this.gridParticlesAcross = gridParticlesAcross;
        this.gridParticlesDown = gridParticlesDown;
        this.layerExploderExplodeLayer = layerExploderExplodeLayer;
        this.layerExploderRadiusOfNewParticles = layerExploderRadiusOfNewParticles;
        this.layerExploderVelocityDispersion = layerExploderVelocityDispersion;
        this.layerMapAffectsAgeFeather = layerMapAffectsAgeFeather;
        this.layerMapAffectsCharacters = layerMapAffectsCharacters;
        this.layerMapAffectsOlderYoungerThan = layerMapAffectsOlderYoungerThan;
        this.layerMapAffectsParticlesFrom = layerMapAffectsParticlesFrom;
        this.layerMapAffectsSelectionMap = layerMapAffectsSelectionMap;
        this.layerMapLayerMapLayer = layerMapLayerMapLayer;
        this.layerMapTimeOffset = layerMapTimeOffset;
        this.layerMapTimeOffsetType = layerMapTimeOffsetType;
        this.optionsAutoOrientRotation = optionsAutoOrientRotation;
        this.optionsCannonText = optionsCannonText;
        this.optionsGridText = optionsGridText;
        this.particleExploderAffectsAgeFeather = particleExploderAffectsAgeFeather;
        this.particleExploderAffectsCharacters = particleExploderAffectsCharacters;
        this.particleExploderAffectsOlderYoungerThan = particleExploderAffectsOlderYoungerThan;
        this.particleExploderAffectsParticlesFrom = particleExploderAffectsParticlesFrom;
        this.particleExploderAffectsSelectionMap = particleExploderAffectsSelectionMap;
        this.particleExploderRadiusOfNewParticles = particleExploderRadiusOfNewParticles;
        this.particleExploderVelocityDispersion = particleExploderVelocityDispersion;
        this.persistentPropertyMapperAffectsAgeFeather = persistentPropertyMapperAffectsAgeFeather;
        this.persistentPropertyMapperAffectsCharacters = persistentPropertyMapperAffectsCharacters;
        this.persistentPropertyMapperAffectsOlderYoungerThan = persistentPropertyMapperAffectsOlderYoungerThan;
        this.persistentPropertyMapperAffectsParticlesFrom = persistentPropertyMapperAffectsParticlesFrom;
        this.persistentPropertyMapperAffectsSelectionMap = persistentPropertyMapperAffectsSelectionMap;
        this.persistentPropertyMapperBlueMax = persistentPropertyMapperBlueMax;
        this.persistentPropertyMapperBlueMin = persistentPropertyMapperBlueMin;
        this.persistentPropertyMapperGreenMax = persistentPropertyMapperGreenMax;
        this.persistentPropertyMapperGreenMin = persistentPropertyMapperGreenMin;
        this.persistentPropertyMapperMapBlueTo = persistentPropertyMapperMapBlueTo;
        this.persistentPropertyMapperMapGreenTo = persistentPropertyMapperMapGreenTo;
        this.persistentPropertyMapperMapRedTo = persistentPropertyMapperMapRedTo;
        this.persistentPropertyMapperRedMax = persistentPropertyMapperRedMax;
        this.persistentPropertyMapperRedMin = persistentPropertyMapperRedMin;
        this.persistentPropertyMapperUseLayerAsMap = persistentPropertyMapperUseLayerAsMap;
        this.randomSeed = null;
        this.repelAffectsAgeFeather = repelAffectsAgeFeather;
        this.repelAffectsCharacters = repelAffectsCharacters;
        this.repelAffectsOlderYoungerThan = repelAffectsOlderYoungerThan;
        this.repelAffectsParticlesFrom = repelAffectsParticlesFrom;
        this.repelAffectsSelectionMap = repelAffectsSelectionMap;
        this.repelRepelForce = repelRepelForce;
        this.repelRepelForceRadius = repelRepelForceRadius;
        this.repelRepellerAgeFeather = repelRepellerAgeFeather;
        this.repelRepellerCharacters = repelRepellerCharacters;
        this.repelRepellerOlderYoungerThan = repelRepellerOlderYoungerThan;
        this.repelRepellerParticlesFrom = repelRepellerParticlesFrom;
        this.repelRepellerSelectionMap = repelRepellerSelectionMap;
        this.wallAffectsAgeFeather = wallAffectsAgeFeather;
        this.wallAffectsCharacters = wallAffectsCharacters;
        this.wallAffectsOlderYoungerThan = wallAffectsOlderYoungerThan;
        this.wallAffectsParticlesFrom = wallAffectsParticlesFrom;
        this.wallAffectsSelectionMap = wallAffectsSelectionMap;
        this.wallWallBoundary = wallWallBoundary;
    }

    /**
     * Creates options for `CreateParticlePlaygroundOptions` with positional values.
     */
    public CreateParticlePlaygroundOptions(String optionsCannonText, String optionsGridText, Boolean optionsAutoOrientRotation, Vector2 cannonCannonPosition, Double cannonBarrelRadius, Double cannonParticlesPerSecond, Double cannonBarrelAngle, Double cannonDirectionRandomSpread, Double cannonVelocity, Double cannonVelocityRandomSpread, Color4 cannonCannonColor, Double cannonCannonParticleRadius, Vector2 gridGridPosition, Double gridGridWidth, Double gridGridHeight, Double gridParticlesAcross, Double gridParticlesDown, Color4 gridGridColor, Double gridGridParticleRadius, Integer layerExploderExplodeLayer, Double layerExploderRadiusOfNewParticles, Double layerExploderVelocityDispersion, Double particleExploderRadiusOfNewParticles, Double particleExploderVelocityDispersion, Long particleExploderAffectsParticlesFrom, Integer particleExploderAffectsSelectionMap, String particleExploderAffectsCharacters, Double particleExploderAffectsOlderYoungerThan, Double particleExploderAffectsAgeFeather, Integer layerMapLayerMapLayer, Long layerMapTimeOffsetType, Double layerMapTimeOffset, Long layerMapAffectsParticlesFrom, Integer layerMapAffectsSelectionMap, String layerMapAffectsCharacters, Double layerMapAffectsOlderYoungerThan, Double layerMapAffectsAgeFeather, Double gravityGravityForce, Double gravityGravityForceRandomSpread, Double gravityGravityDirection, Long gravityAffectsParticlesFrom, Integer gravityAffectsSelectionMap, String gravityAffectsCharacters, Double gravityAffectsOlderYoungerThan, Double gravityAffectsAgeFeather, Double repelRepelForce, Double repelRepelForceRadius, Long repelRepellerParticlesFrom, Integer repelRepellerSelectionMap, String repelRepellerCharacters, Double repelRepellerOlderYoungerThan, Double repelRepellerAgeFeather, Long repelAffectsParticlesFrom, Integer repelAffectsSelectionMap, String repelAffectsCharacters, Double repelAffectsOlderYoungerThan, Double repelAffectsAgeFeather, Double wallWallBoundary, Long wallAffectsParticlesFrom, Integer wallAffectsSelectionMap, String wallAffectsCharacters, Double wallAffectsOlderYoungerThan, Double wallAffectsAgeFeather, Integer persistentPropertyMapperUseLayerAsMap, Long persistentPropertyMapperMapRedTo, Double persistentPropertyMapperRedMin, Double persistentPropertyMapperRedMax, Long persistentPropertyMapperMapGreenTo, Double persistentPropertyMapperGreenMin, Double persistentPropertyMapperGreenMax, Long persistentPropertyMapperMapBlueTo, Double persistentPropertyMapperBlueMin, Double persistentPropertyMapperBlueMax, Long persistentPropertyMapperAffectsParticlesFrom, Integer persistentPropertyMapperAffectsSelectionMap, String persistentPropertyMapperAffectsCharacters, Double persistentPropertyMapperAffectsOlderYoungerThan, Double persistentPropertyMapperAffectsAgeFeather, Integer ephemeralPropertyMapperUseLayerAsMap, Long ephemeralPropertyMapperMapRedTo, Long ephemeralPropertyMapperRedOperator, Double ephemeralPropertyMapperRedMin, Double ephemeralPropertyMapperRedMax, Long ephemeralPropertyMapperMapGreenTo, Long ephemeralPropertyMapperGreenOperator, Double ephemeralPropertyMapperGreenMin, Double ephemeralPropertyMapperGreenMax, Long ephemeralPropertyMapperMapBlueTo, Long ephemeralPropertyMapperBlueOperator, Double ephemeralPropertyMapperBlueMin, Double ephemeralPropertyMapperBlueMax, Long ephemeralPropertyMapperAffectsParticlesFrom, Integer ephemeralPropertyMapperAffectsSelectionMap) {
        this.cannonBarrelAngle = cannonBarrelAngle;
        this.cannonBarrelRadius = cannonBarrelRadius;
        this.cannonCannonColor = cannonCannonColor;
        this.cannonCannonParticleRadius = cannonCannonParticleRadius;
        this.cannonCannonPosition = cannonCannonPosition;
        this.cannonDirectionRandomSpread = cannonDirectionRandomSpread;
        this.cannonParticlesPerSecond = cannonParticlesPerSecond;
        this.cannonVelocity = cannonVelocity;
        this.cannonVelocityRandomSpread = cannonVelocityRandomSpread;
        this.ephemeralPropertyMapperAffectsAgeFeather = null;
        this.ephemeralPropertyMapperAffectsCharacters = null;
        this.ephemeralPropertyMapperAffectsOlderYoungerThan = null;
        this.ephemeralPropertyMapperAffectsParticlesFrom = ephemeralPropertyMapperAffectsParticlesFrom;
        this.ephemeralPropertyMapperAffectsSelectionMap = ephemeralPropertyMapperAffectsSelectionMap;
        this.ephemeralPropertyMapperBlueMax = ephemeralPropertyMapperBlueMax;
        this.ephemeralPropertyMapperBlueMin = ephemeralPropertyMapperBlueMin;
        this.ephemeralPropertyMapperBlueOperator = ephemeralPropertyMapperBlueOperator;
        this.ephemeralPropertyMapperGreenMax = ephemeralPropertyMapperGreenMax;
        this.ephemeralPropertyMapperGreenMin = ephemeralPropertyMapperGreenMin;
        this.ephemeralPropertyMapperGreenOperator = ephemeralPropertyMapperGreenOperator;
        this.ephemeralPropertyMapperMapBlueTo = ephemeralPropertyMapperMapBlueTo;
        this.ephemeralPropertyMapperMapGreenTo = ephemeralPropertyMapperMapGreenTo;
        this.ephemeralPropertyMapperMapRedTo = ephemeralPropertyMapperMapRedTo;
        this.ephemeralPropertyMapperRedMax = ephemeralPropertyMapperRedMax;
        this.ephemeralPropertyMapperRedMin = ephemeralPropertyMapperRedMin;
        this.ephemeralPropertyMapperRedOperator = ephemeralPropertyMapperRedOperator;
        this.ephemeralPropertyMapperUseLayerAsMap = ephemeralPropertyMapperUseLayerAsMap;
        this.gravityAffectsAgeFeather = gravityAffectsAgeFeather;
        this.gravityAffectsCharacters = gravityAffectsCharacters;
        this.gravityAffectsOlderYoungerThan = gravityAffectsOlderYoungerThan;
        this.gravityAffectsParticlesFrom = gravityAffectsParticlesFrom;
        this.gravityAffectsSelectionMap = gravityAffectsSelectionMap;
        this.gravityGravityDirection = gravityGravityDirection;
        this.gravityGravityForce = gravityGravityForce;
        this.gravityGravityForceRandomSpread = gravityGravityForceRandomSpread;
        this.gridGridColor = gridGridColor;
        this.gridGridHeight = gridGridHeight;
        this.gridGridParticleRadius = gridGridParticleRadius;
        this.gridGridPosition = gridGridPosition;
        this.gridGridWidth = gridGridWidth;
        this.gridParticlesAcross = gridParticlesAcross;
        this.gridParticlesDown = gridParticlesDown;
        this.layerExploderExplodeLayer = layerExploderExplodeLayer;
        this.layerExploderRadiusOfNewParticles = layerExploderRadiusOfNewParticles;
        this.layerExploderVelocityDispersion = layerExploderVelocityDispersion;
        this.layerMapAffectsAgeFeather = layerMapAffectsAgeFeather;
        this.layerMapAffectsCharacters = layerMapAffectsCharacters;
        this.layerMapAffectsOlderYoungerThan = layerMapAffectsOlderYoungerThan;
        this.layerMapAffectsParticlesFrom = layerMapAffectsParticlesFrom;
        this.layerMapAffectsSelectionMap = layerMapAffectsSelectionMap;
        this.layerMapLayerMapLayer = layerMapLayerMapLayer;
        this.layerMapTimeOffset = layerMapTimeOffset;
        this.layerMapTimeOffsetType = layerMapTimeOffsetType;
        this.optionsAutoOrientRotation = optionsAutoOrientRotation;
        this.optionsCannonText = optionsCannonText;
        this.optionsGridText = optionsGridText;
        this.particleExploderAffectsAgeFeather = particleExploderAffectsAgeFeather;
        this.particleExploderAffectsCharacters = particleExploderAffectsCharacters;
        this.particleExploderAffectsOlderYoungerThan = particleExploderAffectsOlderYoungerThan;
        this.particleExploderAffectsParticlesFrom = particleExploderAffectsParticlesFrom;
        this.particleExploderAffectsSelectionMap = particleExploderAffectsSelectionMap;
        this.particleExploderRadiusOfNewParticles = particleExploderRadiusOfNewParticles;
        this.particleExploderVelocityDispersion = particleExploderVelocityDispersion;
        this.persistentPropertyMapperAffectsAgeFeather = persistentPropertyMapperAffectsAgeFeather;
        this.persistentPropertyMapperAffectsCharacters = persistentPropertyMapperAffectsCharacters;
        this.persistentPropertyMapperAffectsOlderYoungerThan = persistentPropertyMapperAffectsOlderYoungerThan;
        this.persistentPropertyMapperAffectsParticlesFrom = persistentPropertyMapperAffectsParticlesFrom;
        this.persistentPropertyMapperAffectsSelectionMap = persistentPropertyMapperAffectsSelectionMap;
        this.persistentPropertyMapperBlueMax = persistentPropertyMapperBlueMax;
        this.persistentPropertyMapperBlueMin = persistentPropertyMapperBlueMin;
        this.persistentPropertyMapperGreenMax = persistentPropertyMapperGreenMax;
        this.persistentPropertyMapperGreenMin = persistentPropertyMapperGreenMin;
        this.persistentPropertyMapperMapBlueTo = persistentPropertyMapperMapBlueTo;
        this.persistentPropertyMapperMapGreenTo = persistentPropertyMapperMapGreenTo;
        this.persistentPropertyMapperMapRedTo = persistentPropertyMapperMapRedTo;
        this.persistentPropertyMapperRedMax = persistentPropertyMapperRedMax;
        this.persistentPropertyMapperRedMin = persistentPropertyMapperRedMin;
        this.persistentPropertyMapperUseLayerAsMap = persistentPropertyMapperUseLayerAsMap;
        this.randomSeed = null;
        this.repelAffectsAgeFeather = repelAffectsAgeFeather;
        this.repelAffectsCharacters = repelAffectsCharacters;
        this.repelAffectsOlderYoungerThan = repelAffectsOlderYoungerThan;
        this.repelAffectsParticlesFrom = repelAffectsParticlesFrom;
        this.repelAffectsSelectionMap = repelAffectsSelectionMap;
        this.repelRepelForce = repelRepelForce;
        this.repelRepelForceRadius = repelRepelForceRadius;
        this.repelRepellerAgeFeather = repelRepellerAgeFeather;
        this.repelRepellerCharacters = repelRepellerCharacters;
        this.repelRepellerOlderYoungerThan = repelRepellerOlderYoungerThan;
        this.repelRepellerParticlesFrom = repelRepellerParticlesFrom;
        this.repelRepellerSelectionMap = repelRepellerSelectionMap;
        this.wallAffectsAgeFeather = wallAffectsAgeFeather;
        this.wallAffectsCharacters = wallAffectsCharacters;
        this.wallAffectsOlderYoungerThan = wallAffectsOlderYoungerThan;
        this.wallAffectsParticlesFrom = wallAffectsParticlesFrom;
        this.wallAffectsSelectionMap = wallAffectsSelectionMap;
        this.wallWallBoundary = wallWallBoundary;
    }

    /**
     * Creates options for `CreateParticlePlaygroundOptions` with positional values.
     */
    public CreateParticlePlaygroundOptions(String optionsCannonText, String optionsGridText, Boolean optionsAutoOrientRotation, Vector2 cannonCannonPosition, Double cannonBarrelRadius, Double cannonParticlesPerSecond, Double cannonBarrelAngle, Double cannonDirectionRandomSpread, Double cannonVelocity, Double cannonVelocityRandomSpread, Color4 cannonCannonColor, Double cannonCannonParticleRadius, Vector2 gridGridPosition, Double gridGridWidth, Double gridGridHeight, Double gridParticlesAcross, Double gridParticlesDown, Color4 gridGridColor, Double gridGridParticleRadius, Integer layerExploderExplodeLayer, Double layerExploderRadiusOfNewParticles, Double layerExploderVelocityDispersion, Double particleExploderRadiusOfNewParticles, Double particleExploderVelocityDispersion, Long particleExploderAffectsParticlesFrom, Integer particleExploderAffectsSelectionMap, String particleExploderAffectsCharacters, Double particleExploderAffectsOlderYoungerThan, Double particleExploderAffectsAgeFeather, Integer layerMapLayerMapLayer, Long layerMapTimeOffsetType, Double layerMapTimeOffset, Long layerMapAffectsParticlesFrom, Integer layerMapAffectsSelectionMap, String layerMapAffectsCharacters, Double layerMapAffectsOlderYoungerThan, Double layerMapAffectsAgeFeather, Double gravityGravityForce, Double gravityGravityForceRandomSpread, Double gravityGravityDirection, Long gravityAffectsParticlesFrom, Integer gravityAffectsSelectionMap, String gravityAffectsCharacters, Double gravityAffectsOlderYoungerThan, Double gravityAffectsAgeFeather, Double repelRepelForce, Double repelRepelForceRadius, Long repelRepellerParticlesFrom, Integer repelRepellerSelectionMap, String repelRepellerCharacters, Double repelRepellerOlderYoungerThan, Double repelRepellerAgeFeather, Long repelAffectsParticlesFrom, Integer repelAffectsSelectionMap, String repelAffectsCharacters, Double repelAffectsOlderYoungerThan, Double repelAffectsAgeFeather, Double wallWallBoundary, Long wallAffectsParticlesFrom, Integer wallAffectsSelectionMap, String wallAffectsCharacters, Double wallAffectsOlderYoungerThan, Double wallAffectsAgeFeather, Integer persistentPropertyMapperUseLayerAsMap, Long persistentPropertyMapperMapRedTo, Double persistentPropertyMapperRedMin, Double persistentPropertyMapperRedMax, Long persistentPropertyMapperMapGreenTo, Double persistentPropertyMapperGreenMin, Double persistentPropertyMapperGreenMax, Long persistentPropertyMapperMapBlueTo, Double persistentPropertyMapperBlueMin, Double persistentPropertyMapperBlueMax, Long persistentPropertyMapperAffectsParticlesFrom, Integer persistentPropertyMapperAffectsSelectionMap, String persistentPropertyMapperAffectsCharacters, Double persistentPropertyMapperAffectsOlderYoungerThan, Double persistentPropertyMapperAffectsAgeFeather, Integer ephemeralPropertyMapperUseLayerAsMap, Long ephemeralPropertyMapperMapRedTo, Long ephemeralPropertyMapperRedOperator, Double ephemeralPropertyMapperRedMin, Double ephemeralPropertyMapperRedMax, Long ephemeralPropertyMapperMapGreenTo, Long ephemeralPropertyMapperGreenOperator, Double ephemeralPropertyMapperGreenMin, Double ephemeralPropertyMapperGreenMax, Long ephemeralPropertyMapperMapBlueTo, Long ephemeralPropertyMapperBlueOperator, Double ephemeralPropertyMapperBlueMin, Double ephemeralPropertyMapperBlueMax, Long ephemeralPropertyMapperAffectsParticlesFrom, Integer ephemeralPropertyMapperAffectsSelectionMap, String ephemeralPropertyMapperAffectsCharacters) {
        this.cannonBarrelAngle = cannonBarrelAngle;
        this.cannonBarrelRadius = cannonBarrelRadius;
        this.cannonCannonColor = cannonCannonColor;
        this.cannonCannonParticleRadius = cannonCannonParticleRadius;
        this.cannonCannonPosition = cannonCannonPosition;
        this.cannonDirectionRandomSpread = cannonDirectionRandomSpread;
        this.cannonParticlesPerSecond = cannonParticlesPerSecond;
        this.cannonVelocity = cannonVelocity;
        this.cannonVelocityRandomSpread = cannonVelocityRandomSpread;
        this.ephemeralPropertyMapperAffectsAgeFeather = null;
        this.ephemeralPropertyMapperAffectsCharacters = ephemeralPropertyMapperAffectsCharacters;
        this.ephemeralPropertyMapperAffectsOlderYoungerThan = null;
        this.ephemeralPropertyMapperAffectsParticlesFrom = ephemeralPropertyMapperAffectsParticlesFrom;
        this.ephemeralPropertyMapperAffectsSelectionMap = ephemeralPropertyMapperAffectsSelectionMap;
        this.ephemeralPropertyMapperBlueMax = ephemeralPropertyMapperBlueMax;
        this.ephemeralPropertyMapperBlueMin = ephemeralPropertyMapperBlueMin;
        this.ephemeralPropertyMapperBlueOperator = ephemeralPropertyMapperBlueOperator;
        this.ephemeralPropertyMapperGreenMax = ephemeralPropertyMapperGreenMax;
        this.ephemeralPropertyMapperGreenMin = ephemeralPropertyMapperGreenMin;
        this.ephemeralPropertyMapperGreenOperator = ephemeralPropertyMapperGreenOperator;
        this.ephemeralPropertyMapperMapBlueTo = ephemeralPropertyMapperMapBlueTo;
        this.ephemeralPropertyMapperMapGreenTo = ephemeralPropertyMapperMapGreenTo;
        this.ephemeralPropertyMapperMapRedTo = ephemeralPropertyMapperMapRedTo;
        this.ephemeralPropertyMapperRedMax = ephemeralPropertyMapperRedMax;
        this.ephemeralPropertyMapperRedMin = ephemeralPropertyMapperRedMin;
        this.ephemeralPropertyMapperRedOperator = ephemeralPropertyMapperRedOperator;
        this.ephemeralPropertyMapperUseLayerAsMap = ephemeralPropertyMapperUseLayerAsMap;
        this.gravityAffectsAgeFeather = gravityAffectsAgeFeather;
        this.gravityAffectsCharacters = gravityAffectsCharacters;
        this.gravityAffectsOlderYoungerThan = gravityAffectsOlderYoungerThan;
        this.gravityAffectsParticlesFrom = gravityAffectsParticlesFrom;
        this.gravityAffectsSelectionMap = gravityAffectsSelectionMap;
        this.gravityGravityDirection = gravityGravityDirection;
        this.gravityGravityForce = gravityGravityForce;
        this.gravityGravityForceRandomSpread = gravityGravityForceRandomSpread;
        this.gridGridColor = gridGridColor;
        this.gridGridHeight = gridGridHeight;
        this.gridGridParticleRadius = gridGridParticleRadius;
        this.gridGridPosition = gridGridPosition;
        this.gridGridWidth = gridGridWidth;
        this.gridParticlesAcross = gridParticlesAcross;
        this.gridParticlesDown = gridParticlesDown;
        this.layerExploderExplodeLayer = layerExploderExplodeLayer;
        this.layerExploderRadiusOfNewParticles = layerExploderRadiusOfNewParticles;
        this.layerExploderVelocityDispersion = layerExploderVelocityDispersion;
        this.layerMapAffectsAgeFeather = layerMapAffectsAgeFeather;
        this.layerMapAffectsCharacters = layerMapAffectsCharacters;
        this.layerMapAffectsOlderYoungerThan = layerMapAffectsOlderYoungerThan;
        this.layerMapAffectsParticlesFrom = layerMapAffectsParticlesFrom;
        this.layerMapAffectsSelectionMap = layerMapAffectsSelectionMap;
        this.layerMapLayerMapLayer = layerMapLayerMapLayer;
        this.layerMapTimeOffset = layerMapTimeOffset;
        this.layerMapTimeOffsetType = layerMapTimeOffsetType;
        this.optionsAutoOrientRotation = optionsAutoOrientRotation;
        this.optionsCannonText = optionsCannonText;
        this.optionsGridText = optionsGridText;
        this.particleExploderAffectsAgeFeather = particleExploderAffectsAgeFeather;
        this.particleExploderAffectsCharacters = particleExploderAffectsCharacters;
        this.particleExploderAffectsOlderYoungerThan = particleExploderAffectsOlderYoungerThan;
        this.particleExploderAffectsParticlesFrom = particleExploderAffectsParticlesFrom;
        this.particleExploderAffectsSelectionMap = particleExploderAffectsSelectionMap;
        this.particleExploderRadiusOfNewParticles = particleExploderRadiusOfNewParticles;
        this.particleExploderVelocityDispersion = particleExploderVelocityDispersion;
        this.persistentPropertyMapperAffectsAgeFeather = persistentPropertyMapperAffectsAgeFeather;
        this.persistentPropertyMapperAffectsCharacters = persistentPropertyMapperAffectsCharacters;
        this.persistentPropertyMapperAffectsOlderYoungerThan = persistentPropertyMapperAffectsOlderYoungerThan;
        this.persistentPropertyMapperAffectsParticlesFrom = persistentPropertyMapperAffectsParticlesFrom;
        this.persistentPropertyMapperAffectsSelectionMap = persistentPropertyMapperAffectsSelectionMap;
        this.persistentPropertyMapperBlueMax = persistentPropertyMapperBlueMax;
        this.persistentPropertyMapperBlueMin = persistentPropertyMapperBlueMin;
        this.persistentPropertyMapperGreenMax = persistentPropertyMapperGreenMax;
        this.persistentPropertyMapperGreenMin = persistentPropertyMapperGreenMin;
        this.persistentPropertyMapperMapBlueTo = persistentPropertyMapperMapBlueTo;
        this.persistentPropertyMapperMapGreenTo = persistentPropertyMapperMapGreenTo;
        this.persistentPropertyMapperMapRedTo = persistentPropertyMapperMapRedTo;
        this.persistentPropertyMapperRedMax = persistentPropertyMapperRedMax;
        this.persistentPropertyMapperRedMin = persistentPropertyMapperRedMin;
        this.persistentPropertyMapperUseLayerAsMap = persistentPropertyMapperUseLayerAsMap;
        this.randomSeed = null;
        this.repelAffectsAgeFeather = repelAffectsAgeFeather;
        this.repelAffectsCharacters = repelAffectsCharacters;
        this.repelAffectsOlderYoungerThan = repelAffectsOlderYoungerThan;
        this.repelAffectsParticlesFrom = repelAffectsParticlesFrom;
        this.repelAffectsSelectionMap = repelAffectsSelectionMap;
        this.repelRepelForce = repelRepelForce;
        this.repelRepelForceRadius = repelRepelForceRadius;
        this.repelRepellerAgeFeather = repelRepellerAgeFeather;
        this.repelRepellerCharacters = repelRepellerCharacters;
        this.repelRepellerOlderYoungerThan = repelRepellerOlderYoungerThan;
        this.repelRepellerParticlesFrom = repelRepellerParticlesFrom;
        this.repelRepellerSelectionMap = repelRepellerSelectionMap;
        this.wallAffectsAgeFeather = wallAffectsAgeFeather;
        this.wallAffectsCharacters = wallAffectsCharacters;
        this.wallAffectsOlderYoungerThan = wallAffectsOlderYoungerThan;
        this.wallAffectsParticlesFrom = wallAffectsParticlesFrom;
        this.wallAffectsSelectionMap = wallAffectsSelectionMap;
        this.wallWallBoundary = wallWallBoundary;
    }

    /**
     * Creates options for `CreateParticlePlaygroundOptions` with positional values.
     */
    public CreateParticlePlaygroundOptions(String optionsCannonText, String optionsGridText, Boolean optionsAutoOrientRotation, Vector2 cannonCannonPosition, Double cannonBarrelRadius, Double cannonParticlesPerSecond, Double cannonBarrelAngle, Double cannonDirectionRandomSpread, Double cannonVelocity, Double cannonVelocityRandomSpread, Color4 cannonCannonColor, Double cannonCannonParticleRadius, Vector2 gridGridPosition, Double gridGridWidth, Double gridGridHeight, Double gridParticlesAcross, Double gridParticlesDown, Color4 gridGridColor, Double gridGridParticleRadius, Integer layerExploderExplodeLayer, Double layerExploderRadiusOfNewParticles, Double layerExploderVelocityDispersion, Double particleExploderRadiusOfNewParticles, Double particleExploderVelocityDispersion, Long particleExploderAffectsParticlesFrom, Integer particleExploderAffectsSelectionMap, String particleExploderAffectsCharacters, Double particleExploderAffectsOlderYoungerThan, Double particleExploderAffectsAgeFeather, Integer layerMapLayerMapLayer, Long layerMapTimeOffsetType, Double layerMapTimeOffset, Long layerMapAffectsParticlesFrom, Integer layerMapAffectsSelectionMap, String layerMapAffectsCharacters, Double layerMapAffectsOlderYoungerThan, Double layerMapAffectsAgeFeather, Double gravityGravityForce, Double gravityGravityForceRandomSpread, Double gravityGravityDirection, Long gravityAffectsParticlesFrom, Integer gravityAffectsSelectionMap, String gravityAffectsCharacters, Double gravityAffectsOlderYoungerThan, Double gravityAffectsAgeFeather, Double repelRepelForce, Double repelRepelForceRadius, Long repelRepellerParticlesFrom, Integer repelRepellerSelectionMap, String repelRepellerCharacters, Double repelRepellerOlderYoungerThan, Double repelRepellerAgeFeather, Long repelAffectsParticlesFrom, Integer repelAffectsSelectionMap, String repelAffectsCharacters, Double repelAffectsOlderYoungerThan, Double repelAffectsAgeFeather, Double wallWallBoundary, Long wallAffectsParticlesFrom, Integer wallAffectsSelectionMap, String wallAffectsCharacters, Double wallAffectsOlderYoungerThan, Double wallAffectsAgeFeather, Integer persistentPropertyMapperUseLayerAsMap, Long persistentPropertyMapperMapRedTo, Double persistentPropertyMapperRedMin, Double persistentPropertyMapperRedMax, Long persistentPropertyMapperMapGreenTo, Double persistentPropertyMapperGreenMin, Double persistentPropertyMapperGreenMax, Long persistentPropertyMapperMapBlueTo, Double persistentPropertyMapperBlueMin, Double persistentPropertyMapperBlueMax, Long persistentPropertyMapperAffectsParticlesFrom, Integer persistentPropertyMapperAffectsSelectionMap, String persistentPropertyMapperAffectsCharacters, Double persistentPropertyMapperAffectsOlderYoungerThan, Double persistentPropertyMapperAffectsAgeFeather, Integer ephemeralPropertyMapperUseLayerAsMap, Long ephemeralPropertyMapperMapRedTo, Long ephemeralPropertyMapperRedOperator, Double ephemeralPropertyMapperRedMin, Double ephemeralPropertyMapperRedMax, Long ephemeralPropertyMapperMapGreenTo, Long ephemeralPropertyMapperGreenOperator, Double ephemeralPropertyMapperGreenMin, Double ephemeralPropertyMapperGreenMax, Long ephemeralPropertyMapperMapBlueTo, Long ephemeralPropertyMapperBlueOperator, Double ephemeralPropertyMapperBlueMin, Double ephemeralPropertyMapperBlueMax, Long ephemeralPropertyMapperAffectsParticlesFrom, Integer ephemeralPropertyMapperAffectsSelectionMap, String ephemeralPropertyMapperAffectsCharacters, Double ephemeralPropertyMapperAffectsOlderYoungerThan) {
        this.cannonBarrelAngle = cannonBarrelAngle;
        this.cannonBarrelRadius = cannonBarrelRadius;
        this.cannonCannonColor = cannonCannonColor;
        this.cannonCannonParticleRadius = cannonCannonParticleRadius;
        this.cannonCannonPosition = cannonCannonPosition;
        this.cannonDirectionRandomSpread = cannonDirectionRandomSpread;
        this.cannonParticlesPerSecond = cannonParticlesPerSecond;
        this.cannonVelocity = cannonVelocity;
        this.cannonVelocityRandomSpread = cannonVelocityRandomSpread;
        this.ephemeralPropertyMapperAffectsAgeFeather = null;
        this.ephemeralPropertyMapperAffectsCharacters = ephemeralPropertyMapperAffectsCharacters;
        this.ephemeralPropertyMapperAffectsOlderYoungerThan = ephemeralPropertyMapperAffectsOlderYoungerThan;
        this.ephemeralPropertyMapperAffectsParticlesFrom = ephemeralPropertyMapperAffectsParticlesFrom;
        this.ephemeralPropertyMapperAffectsSelectionMap = ephemeralPropertyMapperAffectsSelectionMap;
        this.ephemeralPropertyMapperBlueMax = ephemeralPropertyMapperBlueMax;
        this.ephemeralPropertyMapperBlueMin = ephemeralPropertyMapperBlueMin;
        this.ephemeralPropertyMapperBlueOperator = ephemeralPropertyMapperBlueOperator;
        this.ephemeralPropertyMapperGreenMax = ephemeralPropertyMapperGreenMax;
        this.ephemeralPropertyMapperGreenMin = ephemeralPropertyMapperGreenMin;
        this.ephemeralPropertyMapperGreenOperator = ephemeralPropertyMapperGreenOperator;
        this.ephemeralPropertyMapperMapBlueTo = ephemeralPropertyMapperMapBlueTo;
        this.ephemeralPropertyMapperMapGreenTo = ephemeralPropertyMapperMapGreenTo;
        this.ephemeralPropertyMapperMapRedTo = ephemeralPropertyMapperMapRedTo;
        this.ephemeralPropertyMapperRedMax = ephemeralPropertyMapperRedMax;
        this.ephemeralPropertyMapperRedMin = ephemeralPropertyMapperRedMin;
        this.ephemeralPropertyMapperRedOperator = ephemeralPropertyMapperRedOperator;
        this.ephemeralPropertyMapperUseLayerAsMap = ephemeralPropertyMapperUseLayerAsMap;
        this.gravityAffectsAgeFeather = gravityAffectsAgeFeather;
        this.gravityAffectsCharacters = gravityAffectsCharacters;
        this.gravityAffectsOlderYoungerThan = gravityAffectsOlderYoungerThan;
        this.gravityAffectsParticlesFrom = gravityAffectsParticlesFrom;
        this.gravityAffectsSelectionMap = gravityAffectsSelectionMap;
        this.gravityGravityDirection = gravityGravityDirection;
        this.gravityGravityForce = gravityGravityForce;
        this.gravityGravityForceRandomSpread = gravityGravityForceRandomSpread;
        this.gridGridColor = gridGridColor;
        this.gridGridHeight = gridGridHeight;
        this.gridGridParticleRadius = gridGridParticleRadius;
        this.gridGridPosition = gridGridPosition;
        this.gridGridWidth = gridGridWidth;
        this.gridParticlesAcross = gridParticlesAcross;
        this.gridParticlesDown = gridParticlesDown;
        this.layerExploderExplodeLayer = layerExploderExplodeLayer;
        this.layerExploderRadiusOfNewParticles = layerExploderRadiusOfNewParticles;
        this.layerExploderVelocityDispersion = layerExploderVelocityDispersion;
        this.layerMapAffectsAgeFeather = layerMapAffectsAgeFeather;
        this.layerMapAffectsCharacters = layerMapAffectsCharacters;
        this.layerMapAffectsOlderYoungerThan = layerMapAffectsOlderYoungerThan;
        this.layerMapAffectsParticlesFrom = layerMapAffectsParticlesFrom;
        this.layerMapAffectsSelectionMap = layerMapAffectsSelectionMap;
        this.layerMapLayerMapLayer = layerMapLayerMapLayer;
        this.layerMapTimeOffset = layerMapTimeOffset;
        this.layerMapTimeOffsetType = layerMapTimeOffsetType;
        this.optionsAutoOrientRotation = optionsAutoOrientRotation;
        this.optionsCannonText = optionsCannonText;
        this.optionsGridText = optionsGridText;
        this.particleExploderAffectsAgeFeather = particleExploderAffectsAgeFeather;
        this.particleExploderAffectsCharacters = particleExploderAffectsCharacters;
        this.particleExploderAffectsOlderYoungerThan = particleExploderAffectsOlderYoungerThan;
        this.particleExploderAffectsParticlesFrom = particleExploderAffectsParticlesFrom;
        this.particleExploderAffectsSelectionMap = particleExploderAffectsSelectionMap;
        this.particleExploderRadiusOfNewParticles = particleExploderRadiusOfNewParticles;
        this.particleExploderVelocityDispersion = particleExploderVelocityDispersion;
        this.persistentPropertyMapperAffectsAgeFeather = persistentPropertyMapperAffectsAgeFeather;
        this.persistentPropertyMapperAffectsCharacters = persistentPropertyMapperAffectsCharacters;
        this.persistentPropertyMapperAffectsOlderYoungerThan = persistentPropertyMapperAffectsOlderYoungerThan;
        this.persistentPropertyMapperAffectsParticlesFrom = persistentPropertyMapperAffectsParticlesFrom;
        this.persistentPropertyMapperAffectsSelectionMap = persistentPropertyMapperAffectsSelectionMap;
        this.persistentPropertyMapperBlueMax = persistentPropertyMapperBlueMax;
        this.persistentPropertyMapperBlueMin = persistentPropertyMapperBlueMin;
        this.persistentPropertyMapperGreenMax = persistentPropertyMapperGreenMax;
        this.persistentPropertyMapperGreenMin = persistentPropertyMapperGreenMin;
        this.persistentPropertyMapperMapBlueTo = persistentPropertyMapperMapBlueTo;
        this.persistentPropertyMapperMapGreenTo = persistentPropertyMapperMapGreenTo;
        this.persistentPropertyMapperMapRedTo = persistentPropertyMapperMapRedTo;
        this.persistentPropertyMapperRedMax = persistentPropertyMapperRedMax;
        this.persistentPropertyMapperRedMin = persistentPropertyMapperRedMin;
        this.persistentPropertyMapperUseLayerAsMap = persistentPropertyMapperUseLayerAsMap;
        this.randomSeed = null;
        this.repelAffectsAgeFeather = repelAffectsAgeFeather;
        this.repelAffectsCharacters = repelAffectsCharacters;
        this.repelAffectsOlderYoungerThan = repelAffectsOlderYoungerThan;
        this.repelAffectsParticlesFrom = repelAffectsParticlesFrom;
        this.repelAffectsSelectionMap = repelAffectsSelectionMap;
        this.repelRepelForce = repelRepelForce;
        this.repelRepelForceRadius = repelRepelForceRadius;
        this.repelRepellerAgeFeather = repelRepellerAgeFeather;
        this.repelRepellerCharacters = repelRepellerCharacters;
        this.repelRepellerOlderYoungerThan = repelRepellerOlderYoungerThan;
        this.repelRepellerParticlesFrom = repelRepellerParticlesFrom;
        this.repelRepellerSelectionMap = repelRepellerSelectionMap;
        this.wallAffectsAgeFeather = wallAffectsAgeFeather;
        this.wallAffectsCharacters = wallAffectsCharacters;
        this.wallAffectsOlderYoungerThan = wallAffectsOlderYoungerThan;
        this.wallAffectsParticlesFrom = wallAffectsParticlesFrom;
        this.wallAffectsSelectionMap = wallAffectsSelectionMap;
        this.wallWallBoundary = wallWallBoundary;
    }

    /**
     * Creates options for `CreateParticlePlaygroundOptions` with positional values.
     */
    public CreateParticlePlaygroundOptions(String optionsCannonText, String optionsGridText, Boolean optionsAutoOrientRotation, Vector2 cannonCannonPosition, Double cannonBarrelRadius, Double cannonParticlesPerSecond, Double cannonBarrelAngle, Double cannonDirectionRandomSpread, Double cannonVelocity, Double cannonVelocityRandomSpread, Color4 cannonCannonColor, Double cannonCannonParticleRadius, Vector2 gridGridPosition, Double gridGridWidth, Double gridGridHeight, Double gridParticlesAcross, Double gridParticlesDown, Color4 gridGridColor, Double gridGridParticleRadius, Integer layerExploderExplodeLayer, Double layerExploderRadiusOfNewParticles, Double layerExploderVelocityDispersion, Double particleExploderRadiusOfNewParticles, Double particleExploderVelocityDispersion, Long particleExploderAffectsParticlesFrom, Integer particleExploderAffectsSelectionMap, String particleExploderAffectsCharacters, Double particleExploderAffectsOlderYoungerThan, Double particleExploderAffectsAgeFeather, Integer layerMapLayerMapLayer, Long layerMapTimeOffsetType, Double layerMapTimeOffset, Long layerMapAffectsParticlesFrom, Integer layerMapAffectsSelectionMap, String layerMapAffectsCharacters, Double layerMapAffectsOlderYoungerThan, Double layerMapAffectsAgeFeather, Double gravityGravityForce, Double gravityGravityForceRandomSpread, Double gravityGravityDirection, Long gravityAffectsParticlesFrom, Integer gravityAffectsSelectionMap, String gravityAffectsCharacters, Double gravityAffectsOlderYoungerThan, Double gravityAffectsAgeFeather, Double repelRepelForce, Double repelRepelForceRadius, Long repelRepellerParticlesFrom, Integer repelRepellerSelectionMap, String repelRepellerCharacters, Double repelRepellerOlderYoungerThan, Double repelRepellerAgeFeather, Long repelAffectsParticlesFrom, Integer repelAffectsSelectionMap, String repelAffectsCharacters, Double repelAffectsOlderYoungerThan, Double repelAffectsAgeFeather, Double wallWallBoundary, Long wallAffectsParticlesFrom, Integer wallAffectsSelectionMap, String wallAffectsCharacters, Double wallAffectsOlderYoungerThan, Double wallAffectsAgeFeather, Integer persistentPropertyMapperUseLayerAsMap, Long persistentPropertyMapperMapRedTo, Double persistentPropertyMapperRedMin, Double persistentPropertyMapperRedMax, Long persistentPropertyMapperMapGreenTo, Double persistentPropertyMapperGreenMin, Double persistentPropertyMapperGreenMax, Long persistentPropertyMapperMapBlueTo, Double persistentPropertyMapperBlueMin, Double persistentPropertyMapperBlueMax, Long persistentPropertyMapperAffectsParticlesFrom, Integer persistentPropertyMapperAffectsSelectionMap, String persistentPropertyMapperAffectsCharacters, Double persistentPropertyMapperAffectsOlderYoungerThan, Double persistentPropertyMapperAffectsAgeFeather, Integer ephemeralPropertyMapperUseLayerAsMap, Long ephemeralPropertyMapperMapRedTo, Long ephemeralPropertyMapperRedOperator, Double ephemeralPropertyMapperRedMin, Double ephemeralPropertyMapperRedMax, Long ephemeralPropertyMapperMapGreenTo, Long ephemeralPropertyMapperGreenOperator, Double ephemeralPropertyMapperGreenMin, Double ephemeralPropertyMapperGreenMax, Long ephemeralPropertyMapperMapBlueTo, Long ephemeralPropertyMapperBlueOperator, Double ephemeralPropertyMapperBlueMin, Double ephemeralPropertyMapperBlueMax, Long ephemeralPropertyMapperAffectsParticlesFrom, Integer ephemeralPropertyMapperAffectsSelectionMap, String ephemeralPropertyMapperAffectsCharacters, Double ephemeralPropertyMapperAffectsOlderYoungerThan, Double ephemeralPropertyMapperAffectsAgeFeather) {
        this.cannonBarrelAngle = cannonBarrelAngle;
        this.cannonBarrelRadius = cannonBarrelRadius;
        this.cannonCannonColor = cannonCannonColor;
        this.cannonCannonParticleRadius = cannonCannonParticleRadius;
        this.cannonCannonPosition = cannonCannonPosition;
        this.cannonDirectionRandomSpread = cannonDirectionRandomSpread;
        this.cannonParticlesPerSecond = cannonParticlesPerSecond;
        this.cannonVelocity = cannonVelocity;
        this.cannonVelocityRandomSpread = cannonVelocityRandomSpread;
        this.ephemeralPropertyMapperAffectsAgeFeather = ephemeralPropertyMapperAffectsAgeFeather;
        this.ephemeralPropertyMapperAffectsCharacters = ephemeralPropertyMapperAffectsCharacters;
        this.ephemeralPropertyMapperAffectsOlderYoungerThan = ephemeralPropertyMapperAffectsOlderYoungerThan;
        this.ephemeralPropertyMapperAffectsParticlesFrom = ephemeralPropertyMapperAffectsParticlesFrom;
        this.ephemeralPropertyMapperAffectsSelectionMap = ephemeralPropertyMapperAffectsSelectionMap;
        this.ephemeralPropertyMapperBlueMax = ephemeralPropertyMapperBlueMax;
        this.ephemeralPropertyMapperBlueMin = ephemeralPropertyMapperBlueMin;
        this.ephemeralPropertyMapperBlueOperator = ephemeralPropertyMapperBlueOperator;
        this.ephemeralPropertyMapperGreenMax = ephemeralPropertyMapperGreenMax;
        this.ephemeralPropertyMapperGreenMin = ephemeralPropertyMapperGreenMin;
        this.ephemeralPropertyMapperGreenOperator = ephemeralPropertyMapperGreenOperator;
        this.ephemeralPropertyMapperMapBlueTo = ephemeralPropertyMapperMapBlueTo;
        this.ephemeralPropertyMapperMapGreenTo = ephemeralPropertyMapperMapGreenTo;
        this.ephemeralPropertyMapperMapRedTo = ephemeralPropertyMapperMapRedTo;
        this.ephemeralPropertyMapperRedMax = ephemeralPropertyMapperRedMax;
        this.ephemeralPropertyMapperRedMin = ephemeralPropertyMapperRedMin;
        this.ephemeralPropertyMapperRedOperator = ephemeralPropertyMapperRedOperator;
        this.ephemeralPropertyMapperUseLayerAsMap = ephemeralPropertyMapperUseLayerAsMap;
        this.gravityAffectsAgeFeather = gravityAffectsAgeFeather;
        this.gravityAffectsCharacters = gravityAffectsCharacters;
        this.gravityAffectsOlderYoungerThan = gravityAffectsOlderYoungerThan;
        this.gravityAffectsParticlesFrom = gravityAffectsParticlesFrom;
        this.gravityAffectsSelectionMap = gravityAffectsSelectionMap;
        this.gravityGravityDirection = gravityGravityDirection;
        this.gravityGravityForce = gravityGravityForce;
        this.gravityGravityForceRandomSpread = gravityGravityForceRandomSpread;
        this.gridGridColor = gridGridColor;
        this.gridGridHeight = gridGridHeight;
        this.gridGridParticleRadius = gridGridParticleRadius;
        this.gridGridPosition = gridGridPosition;
        this.gridGridWidth = gridGridWidth;
        this.gridParticlesAcross = gridParticlesAcross;
        this.gridParticlesDown = gridParticlesDown;
        this.layerExploderExplodeLayer = layerExploderExplodeLayer;
        this.layerExploderRadiusOfNewParticles = layerExploderRadiusOfNewParticles;
        this.layerExploderVelocityDispersion = layerExploderVelocityDispersion;
        this.layerMapAffectsAgeFeather = layerMapAffectsAgeFeather;
        this.layerMapAffectsCharacters = layerMapAffectsCharacters;
        this.layerMapAffectsOlderYoungerThan = layerMapAffectsOlderYoungerThan;
        this.layerMapAffectsParticlesFrom = layerMapAffectsParticlesFrom;
        this.layerMapAffectsSelectionMap = layerMapAffectsSelectionMap;
        this.layerMapLayerMapLayer = layerMapLayerMapLayer;
        this.layerMapTimeOffset = layerMapTimeOffset;
        this.layerMapTimeOffsetType = layerMapTimeOffsetType;
        this.optionsAutoOrientRotation = optionsAutoOrientRotation;
        this.optionsCannonText = optionsCannonText;
        this.optionsGridText = optionsGridText;
        this.particleExploderAffectsAgeFeather = particleExploderAffectsAgeFeather;
        this.particleExploderAffectsCharacters = particleExploderAffectsCharacters;
        this.particleExploderAffectsOlderYoungerThan = particleExploderAffectsOlderYoungerThan;
        this.particleExploderAffectsParticlesFrom = particleExploderAffectsParticlesFrom;
        this.particleExploderAffectsSelectionMap = particleExploderAffectsSelectionMap;
        this.particleExploderRadiusOfNewParticles = particleExploderRadiusOfNewParticles;
        this.particleExploderVelocityDispersion = particleExploderVelocityDispersion;
        this.persistentPropertyMapperAffectsAgeFeather = persistentPropertyMapperAffectsAgeFeather;
        this.persistentPropertyMapperAffectsCharacters = persistentPropertyMapperAffectsCharacters;
        this.persistentPropertyMapperAffectsOlderYoungerThan = persistentPropertyMapperAffectsOlderYoungerThan;
        this.persistentPropertyMapperAffectsParticlesFrom = persistentPropertyMapperAffectsParticlesFrom;
        this.persistentPropertyMapperAffectsSelectionMap = persistentPropertyMapperAffectsSelectionMap;
        this.persistentPropertyMapperBlueMax = persistentPropertyMapperBlueMax;
        this.persistentPropertyMapperBlueMin = persistentPropertyMapperBlueMin;
        this.persistentPropertyMapperGreenMax = persistentPropertyMapperGreenMax;
        this.persistentPropertyMapperGreenMin = persistentPropertyMapperGreenMin;
        this.persistentPropertyMapperMapBlueTo = persistentPropertyMapperMapBlueTo;
        this.persistentPropertyMapperMapGreenTo = persistentPropertyMapperMapGreenTo;
        this.persistentPropertyMapperMapRedTo = persistentPropertyMapperMapRedTo;
        this.persistentPropertyMapperRedMax = persistentPropertyMapperRedMax;
        this.persistentPropertyMapperRedMin = persistentPropertyMapperRedMin;
        this.persistentPropertyMapperUseLayerAsMap = persistentPropertyMapperUseLayerAsMap;
        this.randomSeed = null;
        this.repelAffectsAgeFeather = repelAffectsAgeFeather;
        this.repelAffectsCharacters = repelAffectsCharacters;
        this.repelAffectsOlderYoungerThan = repelAffectsOlderYoungerThan;
        this.repelAffectsParticlesFrom = repelAffectsParticlesFrom;
        this.repelAffectsSelectionMap = repelAffectsSelectionMap;
        this.repelRepelForce = repelRepelForce;
        this.repelRepelForceRadius = repelRepelForceRadius;
        this.repelRepellerAgeFeather = repelRepellerAgeFeather;
        this.repelRepellerCharacters = repelRepellerCharacters;
        this.repelRepellerOlderYoungerThan = repelRepellerOlderYoungerThan;
        this.repelRepellerParticlesFrom = repelRepellerParticlesFrom;
        this.repelRepellerSelectionMap = repelRepellerSelectionMap;
        this.wallAffectsAgeFeather = wallAffectsAgeFeather;
        this.wallAffectsCharacters = wallAffectsCharacters;
        this.wallAffectsOlderYoungerThan = wallAffectsOlderYoungerThan;
        this.wallAffectsParticlesFrom = wallAffectsParticlesFrom;
        this.wallAffectsSelectionMap = wallAffectsSelectionMap;
        this.wallWallBoundary = wallWallBoundary;
    }

    /**
     * Creates options for `CreateParticlePlaygroundOptions` with positional values.
     */
    public CreateParticlePlaygroundOptions(String optionsCannonText, String optionsGridText, Boolean optionsAutoOrientRotation, Vector2 cannonCannonPosition, Double cannonBarrelRadius, Double cannonParticlesPerSecond, Double cannonBarrelAngle, Double cannonDirectionRandomSpread, Double cannonVelocity, Double cannonVelocityRandomSpread, Color4 cannonCannonColor, Double cannonCannonParticleRadius, Vector2 gridGridPosition, Double gridGridWidth, Double gridGridHeight, Double gridParticlesAcross, Double gridParticlesDown, Color4 gridGridColor, Double gridGridParticleRadius, Integer layerExploderExplodeLayer, Double layerExploderRadiusOfNewParticles, Double layerExploderVelocityDispersion, Double particleExploderRadiusOfNewParticles, Double particleExploderVelocityDispersion, Long particleExploderAffectsParticlesFrom, Integer particleExploderAffectsSelectionMap, String particleExploderAffectsCharacters, Double particleExploderAffectsOlderYoungerThan, Double particleExploderAffectsAgeFeather, Integer layerMapLayerMapLayer, Long layerMapTimeOffsetType, Double layerMapTimeOffset, Long layerMapAffectsParticlesFrom, Integer layerMapAffectsSelectionMap, String layerMapAffectsCharacters, Double layerMapAffectsOlderYoungerThan, Double layerMapAffectsAgeFeather, Double gravityGravityForce, Double gravityGravityForceRandomSpread, Double gravityGravityDirection, Long gravityAffectsParticlesFrom, Integer gravityAffectsSelectionMap, String gravityAffectsCharacters, Double gravityAffectsOlderYoungerThan, Double gravityAffectsAgeFeather, Double repelRepelForce, Double repelRepelForceRadius, Long repelRepellerParticlesFrom, Integer repelRepellerSelectionMap, String repelRepellerCharacters, Double repelRepellerOlderYoungerThan, Double repelRepellerAgeFeather, Long repelAffectsParticlesFrom, Integer repelAffectsSelectionMap, String repelAffectsCharacters, Double repelAffectsOlderYoungerThan, Double repelAffectsAgeFeather, Double wallWallBoundary, Long wallAffectsParticlesFrom, Integer wallAffectsSelectionMap, String wallAffectsCharacters, Double wallAffectsOlderYoungerThan, Double wallAffectsAgeFeather, Integer persistentPropertyMapperUseLayerAsMap, Long persistentPropertyMapperMapRedTo, Double persistentPropertyMapperRedMin, Double persistentPropertyMapperRedMax, Long persistentPropertyMapperMapGreenTo, Double persistentPropertyMapperGreenMin, Double persistentPropertyMapperGreenMax, Long persistentPropertyMapperMapBlueTo, Double persistentPropertyMapperBlueMin, Double persistentPropertyMapperBlueMax, Long persistentPropertyMapperAffectsParticlesFrom, Integer persistentPropertyMapperAffectsSelectionMap, String persistentPropertyMapperAffectsCharacters, Double persistentPropertyMapperAffectsOlderYoungerThan, Double persistentPropertyMapperAffectsAgeFeather, Integer ephemeralPropertyMapperUseLayerAsMap, Long ephemeralPropertyMapperMapRedTo, Long ephemeralPropertyMapperRedOperator, Double ephemeralPropertyMapperRedMin, Double ephemeralPropertyMapperRedMax, Long ephemeralPropertyMapperMapGreenTo, Long ephemeralPropertyMapperGreenOperator, Double ephemeralPropertyMapperGreenMin, Double ephemeralPropertyMapperGreenMax, Long ephemeralPropertyMapperMapBlueTo, Long ephemeralPropertyMapperBlueOperator, Double ephemeralPropertyMapperBlueMin, Double ephemeralPropertyMapperBlueMax, Long ephemeralPropertyMapperAffectsParticlesFrom, Integer ephemeralPropertyMapperAffectsSelectionMap, String ephemeralPropertyMapperAffectsCharacters, Double ephemeralPropertyMapperAffectsOlderYoungerThan, Double ephemeralPropertyMapperAffectsAgeFeather, Double randomSeed) {
        this.cannonBarrelAngle = cannonBarrelAngle;
        this.cannonBarrelRadius = cannonBarrelRadius;
        this.cannonCannonColor = cannonCannonColor;
        this.cannonCannonParticleRadius = cannonCannonParticleRadius;
        this.cannonCannonPosition = cannonCannonPosition;
        this.cannonDirectionRandomSpread = cannonDirectionRandomSpread;
        this.cannonParticlesPerSecond = cannonParticlesPerSecond;
        this.cannonVelocity = cannonVelocity;
        this.cannonVelocityRandomSpread = cannonVelocityRandomSpread;
        this.ephemeralPropertyMapperAffectsAgeFeather = ephemeralPropertyMapperAffectsAgeFeather;
        this.ephemeralPropertyMapperAffectsCharacters = ephemeralPropertyMapperAffectsCharacters;
        this.ephemeralPropertyMapperAffectsOlderYoungerThan = ephemeralPropertyMapperAffectsOlderYoungerThan;
        this.ephemeralPropertyMapperAffectsParticlesFrom = ephemeralPropertyMapperAffectsParticlesFrom;
        this.ephemeralPropertyMapperAffectsSelectionMap = ephemeralPropertyMapperAffectsSelectionMap;
        this.ephemeralPropertyMapperBlueMax = ephemeralPropertyMapperBlueMax;
        this.ephemeralPropertyMapperBlueMin = ephemeralPropertyMapperBlueMin;
        this.ephemeralPropertyMapperBlueOperator = ephemeralPropertyMapperBlueOperator;
        this.ephemeralPropertyMapperGreenMax = ephemeralPropertyMapperGreenMax;
        this.ephemeralPropertyMapperGreenMin = ephemeralPropertyMapperGreenMin;
        this.ephemeralPropertyMapperGreenOperator = ephemeralPropertyMapperGreenOperator;
        this.ephemeralPropertyMapperMapBlueTo = ephemeralPropertyMapperMapBlueTo;
        this.ephemeralPropertyMapperMapGreenTo = ephemeralPropertyMapperMapGreenTo;
        this.ephemeralPropertyMapperMapRedTo = ephemeralPropertyMapperMapRedTo;
        this.ephemeralPropertyMapperRedMax = ephemeralPropertyMapperRedMax;
        this.ephemeralPropertyMapperRedMin = ephemeralPropertyMapperRedMin;
        this.ephemeralPropertyMapperRedOperator = ephemeralPropertyMapperRedOperator;
        this.ephemeralPropertyMapperUseLayerAsMap = ephemeralPropertyMapperUseLayerAsMap;
        this.gravityAffectsAgeFeather = gravityAffectsAgeFeather;
        this.gravityAffectsCharacters = gravityAffectsCharacters;
        this.gravityAffectsOlderYoungerThan = gravityAffectsOlderYoungerThan;
        this.gravityAffectsParticlesFrom = gravityAffectsParticlesFrom;
        this.gravityAffectsSelectionMap = gravityAffectsSelectionMap;
        this.gravityGravityDirection = gravityGravityDirection;
        this.gravityGravityForce = gravityGravityForce;
        this.gravityGravityForceRandomSpread = gravityGravityForceRandomSpread;
        this.gridGridColor = gridGridColor;
        this.gridGridHeight = gridGridHeight;
        this.gridGridParticleRadius = gridGridParticleRadius;
        this.gridGridPosition = gridGridPosition;
        this.gridGridWidth = gridGridWidth;
        this.gridParticlesAcross = gridParticlesAcross;
        this.gridParticlesDown = gridParticlesDown;
        this.layerExploderExplodeLayer = layerExploderExplodeLayer;
        this.layerExploderRadiusOfNewParticles = layerExploderRadiusOfNewParticles;
        this.layerExploderVelocityDispersion = layerExploderVelocityDispersion;
        this.layerMapAffectsAgeFeather = layerMapAffectsAgeFeather;
        this.layerMapAffectsCharacters = layerMapAffectsCharacters;
        this.layerMapAffectsOlderYoungerThan = layerMapAffectsOlderYoungerThan;
        this.layerMapAffectsParticlesFrom = layerMapAffectsParticlesFrom;
        this.layerMapAffectsSelectionMap = layerMapAffectsSelectionMap;
        this.layerMapLayerMapLayer = layerMapLayerMapLayer;
        this.layerMapTimeOffset = layerMapTimeOffset;
        this.layerMapTimeOffsetType = layerMapTimeOffsetType;
        this.optionsAutoOrientRotation = optionsAutoOrientRotation;
        this.optionsCannonText = optionsCannonText;
        this.optionsGridText = optionsGridText;
        this.particleExploderAffectsAgeFeather = particleExploderAffectsAgeFeather;
        this.particleExploderAffectsCharacters = particleExploderAffectsCharacters;
        this.particleExploderAffectsOlderYoungerThan = particleExploderAffectsOlderYoungerThan;
        this.particleExploderAffectsParticlesFrom = particleExploderAffectsParticlesFrom;
        this.particleExploderAffectsSelectionMap = particleExploderAffectsSelectionMap;
        this.particleExploderRadiusOfNewParticles = particleExploderRadiusOfNewParticles;
        this.particleExploderVelocityDispersion = particleExploderVelocityDispersion;
        this.persistentPropertyMapperAffectsAgeFeather = persistentPropertyMapperAffectsAgeFeather;
        this.persistentPropertyMapperAffectsCharacters = persistentPropertyMapperAffectsCharacters;
        this.persistentPropertyMapperAffectsOlderYoungerThan = persistentPropertyMapperAffectsOlderYoungerThan;
        this.persistentPropertyMapperAffectsParticlesFrom = persistentPropertyMapperAffectsParticlesFrom;
        this.persistentPropertyMapperAffectsSelectionMap = persistentPropertyMapperAffectsSelectionMap;
        this.persistentPropertyMapperBlueMax = persistentPropertyMapperBlueMax;
        this.persistentPropertyMapperBlueMin = persistentPropertyMapperBlueMin;
        this.persistentPropertyMapperGreenMax = persistentPropertyMapperGreenMax;
        this.persistentPropertyMapperGreenMin = persistentPropertyMapperGreenMin;
        this.persistentPropertyMapperMapBlueTo = persistentPropertyMapperMapBlueTo;
        this.persistentPropertyMapperMapGreenTo = persistentPropertyMapperMapGreenTo;
        this.persistentPropertyMapperMapRedTo = persistentPropertyMapperMapRedTo;
        this.persistentPropertyMapperRedMax = persistentPropertyMapperRedMax;
        this.persistentPropertyMapperRedMin = persistentPropertyMapperRedMin;
        this.persistentPropertyMapperUseLayerAsMap = persistentPropertyMapperUseLayerAsMap;
        this.randomSeed = randomSeed;
        this.repelAffectsAgeFeather = repelAffectsAgeFeather;
        this.repelAffectsCharacters = repelAffectsCharacters;
        this.repelAffectsOlderYoungerThan = repelAffectsOlderYoungerThan;
        this.repelAffectsParticlesFrom = repelAffectsParticlesFrom;
        this.repelAffectsSelectionMap = repelAffectsSelectionMap;
        this.repelRepelForce = repelRepelForce;
        this.repelRepelForceRadius = repelRepelForceRadius;
        this.repelRepellerAgeFeather = repelRepellerAgeFeather;
        this.repelRepellerCharacters = repelRepellerCharacters;
        this.repelRepellerOlderYoungerThan = repelRepellerOlderYoungerThan;
        this.repelRepellerParticlesFrom = repelRepellerParticlesFrom;
        this.repelRepellerSelectionMap = repelRepellerSelectionMap;
        this.wallAffectsAgeFeather = wallAffectsAgeFeather;
        this.wallAffectsCharacters = wallAffectsCharacters;
        this.wallAffectsOlderYoungerThan = wallAffectsOlderYoungerThan;
        this.wallAffectsParticlesFrom = wallAffectsParticlesFrom;
        this.wallAffectsSelectionMap = wallAffectsSelectionMap;
        this.wallWallBoundary = wallWallBoundary;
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
     * Builder for {@link CreateParticlePlaygroundOptions}.
     */
    public static final class Builder {
        private Double cannonBarrelAngle;
        private Double cannonBarrelRadius;
        private Color4 cannonCannonColor;
        private Double cannonCannonParticleRadius;
        private Vector2 cannonCannonPosition;
        private Double cannonDirectionRandomSpread;
        private Double cannonParticlesPerSecond;
        private Double cannonVelocity;
        private Double cannonVelocityRandomSpread;
        private Double ephemeralPropertyMapperAffectsAgeFeather;
        private String ephemeralPropertyMapperAffectsCharacters;
        private Double ephemeralPropertyMapperAffectsOlderYoungerThan;
        private Long ephemeralPropertyMapperAffectsParticlesFrom;
        private Integer ephemeralPropertyMapperAffectsSelectionMap;
        private Double ephemeralPropertyMapperBlueMax;
        private Double ephemeralPropertyMapperBlueMin;
        private Long ephemeralPropertyMapperBlueOperator;
        private Double ephemeralPropertyMapperGreenMax;
        private Double ephemeralPropertyMapperGreenMin;
        private Long ephemeralPropertyMapperGreenOperator;
        private Long ephemeralPropertyMapperMapBlueTo;
        private Long ephemeralPropertyMapperMapGreenTo;
        private Long ephemeralPropertyMapperMapRedTo;
        private Double ephemeralPropertyMapperRedMax;
        private Double ephemeralPropertyMapperRedMin;
        private Long ephemeralPropertyMapperRedOperator;
        private Integer ephemeralPropertyMapperUseLayerAsMap;
        private Double gravityAffectsAgeFeather;
        private String gravityAffectsCharacters;
        private Double gravityAffectsOlderYoungerThan;
        private Long gravityAffectsParticlesFrom;
        private Integer gravityAffectsSelectionMap;
        private Double gravityGravityDirection;
        private Double gravityGravityForce;
        private Double gravityGravityForceRandomSpread;
        private Color4 gridGridColor;
        private Double gridGridHeight;
        private Double gridGridParticleRadius;
        private Vector2 gridGridPosition;
        private Double gridGridWidth;
        private Double gridParticlesAcross;
        private Double gridParticlesDown;
        private Integer layerExploderExplodeLayer;
        private Double layerExploderRadiusOfNewParticles;
        private Double layerExploderVelocityDispersion;
        private Double layerMapAffectsAgeFeather;
        private String layerMapAffectsCharacters;
        private Double layerMapAffectsOlderYoungerThan;
        private Long layerMapAffectsParticlesFrom;
        private Integer layerMapAffectsSelectionMap;
        private Integer layerMapLayerMapLayer;
        private Double layerMapTimeOffset;
        private Long layerMapTimeOffsetType;
        private Boolean optionsAutoOrientRotation;
        private String optionsCannonText;
        private String optionsGridText;
        private Double particleExploderAffectsAgeFeather;
        private String particleExploderAffectsCharacters;
        private Double particleExploderAffectsOlderYoungerThan;
        private Long particleExploderAffectsParticlesFrom;
        private Integer particleExploderAffectsSelectionMap;
        private Double particleExploderRadiusOfNewParticles;
        private Double particleExploderVelocityDispersion;
        private Double persistentPropertyMapperAffectsAgeFeather;
        private String persistentPropertyMapperAffectsCharacters;
        private Double persistentPropertyMapperAffectsOlderYoungerThan;
        private Long persistentPropertyMapperAffectsParticlesFrom;
        private Integer persistentPropertyMapperAffectsSelectionMap;
        private Double persistentPropertyMapperBlueMax;
        private Double persistentPropertyMapperBlueMin;
        private Double persistentPropertyMapperGreenMax;
        private Double persistentPropertyMapperGreenMin;
        private Long persistentPropertyMapperMapBlueTo;
        private Long persistentPropertyMapperMapGreenTo;
        private Long persistentPropertyMapperMapRedTo;
        private Double persistentPropertyMapperRedMax;
        private Double persistentPropertyMapperRedMin;
        private Integer persistentPropertyMapperUseLayerAsMap;
        private Double randomSeed;
        private Double repelAffectsAgeFeather;
        private String repelAffectsCharacters;
        private Double repelAffectsOlderYoungerThan;
        private Long repelAffectsParticlesFrom;
        private Integer repelAffectsSelectionMap;
        private Double repelRepelForce;
        private Double repelRepelForceRadius;
        private Double repelRepellerAgeFeather;
        private String repelRepellerCharacters;
        private Double repelRepellerOlderYoungerThan;
        private Long repelRepellerParticlesFrom;
        private Integer repelRepellerSelectionMap;
        private Double wallAffectsAgeFeather;
        private String wallAffectsCharacters;
        private Double wallAffectsOlderYoungerThan;
        private Long wallAffectsParticlesFrom;
        private Integer wallAffectsSelectionMap;
        private Double wallWallBoundary;

        /**
         * Direction.
         */
        public Builder cannonBarrelAngle(Double value) {
            this.cannonBarrelAngle = value;
            return this;
        }

        /**
         * Barrel Radius [range -1000..1000].
         */
        public Builder cannonBarrelRadius(Double value) {
            this.cannonBarrelRadius = value;
            return this;
        }

        /**
         * Color.
         */
        public Builder cannonCannonColor(Color4 value) {
            this.cannonCannonColor = value;
            return this;
        }

        /**
         * Particle Radius [range 0..500].
         */
        public Builder cannonCannonParticleRadius(Double value) {
            this.cannonCannonParticleRadius = value;
            return this;
        }

        /**
         * Position.
         */
        public Builder cannonCannonPosition(Vector2 value) {
            this.cannonCannonPosition = value;
            return this;
        }

        /**
         * Direction Random Spread [range 0..3600].
         */
        public Builder cannonDirectionRandomSpread(Double value) {
            this.cannonDirectionRandomSpread = value;
            return this;
        }

        /**
         * Particles Per Second [range 0..5000].
         */
        public Builder cannonParticlesPerSecond(Double value) {
            this.cannonParticlesPerSecond = value;
            return this;
        }

        /**
         * Velocity [range 0..10000].
         */
        public Builder cannonVelocity(Double value) {
            this.cannonVelocity = value;
            return this;
        }

        /**
         * Velocity Random Spread [range 0..5000].
         */
        public Builder cannonVelocityRandomSpread(Double value) {
            this.cannonVelocityRandomSpread = value;
            return this;
        }

        /**
         * Age Feather [range 0..1000].
         */
        public Builder ephemeralPropertyMapperAffectsAgeFeather(Double value) {
            this.ephemeralPropertyMapperAffectsAgeFeather = value;
            return this;
        }

        /**
         * Characters.
         */
        public Builder ephemeralPropertyMapperAffectsCharacters(String value) {
            this.ephemeralPropertyMapperAffectsCharacters = value;
            return this;
        }

        /**
         * Older/Younger than [range -1000..1000].
         */
        public Builder ephemeralPropertyMapperAffectsOlderYoungerThan(Double value) {
            this.ephemeralPropertyMapperAffectsOlderYoungerThan = value;
            return this;
        }

        /**
         * Particles From (0: All, 1: Cannon, 2: Grid, 3: Layer Exploder, 4: Particle Exploder, 5: Grid & Layer Exploder, 6: Cannon & Grid, 7: Cannon & Particle Exploder).
         */
        public Builder ephemeralPropertyMapperAffectsParticlesFrom(Long value) {
            this.ephemeralPropertyMapperAffectsParticlesFrom = value;
            return this;
        }

        /**
         * Selection Map.
         */
        public Builder ephemeralPropertyMapperAffectsSelectionMap(Integer value) {
            this.ephemeralPropertyMapperAffectsSelectionMap = value;
            return this;
        }

        /**
         * Max [range -10000..10000].
         */
        public Builder ephemeralPropertyMapperBlueMax(Double value) {
            this.ephemeralPropertyMapperBlueMax = value;
            return this;
        }

        /**
         * Min [range -10000..10000].
         */
        public Builder ephemeralPropertyMapperBlueMin(Double value) {
            this.ephemeralPropertyMapperBlueMin = value;
            return this;
        }

        /**
         * Operator (0: Set, 1: Add, 2: Difference, 3: Subtract, 4: Multiply, 5: Min, 6: Max).
         */
        public Builder ephemeralPropertyMapperBlueOperator(Long value) {
            this.ephemeralPropertyMapperBlueOperator = value;
            return this;
        }

        /**
         * Max [range -10000..10000].
         */
        public Builder ephemeralPropertyMapperGreenMax(Double value) {
            this.ephemeralPropertyMapperGreenMax = value;
            return this;
        }

        /**
         * Min [range -10000..10000].
         */
        public Builder ephemeralPropertyMapperGreenMin(Double value) {
            this.ephemeralPropertyMapperGreenMin = value;
            return this;
        }

        /**
         * Operator (0: Set, 1: Add, 2: Difference, 3: Subtract, 4: Multiply, 5: Min, 6: Max).
         */
        public Builder ephemeralPropertyMapperGreenOperator(Long value) {
            this.ephemeralPropertyMapperGreenOperator = value;
            return this;
        }

        /**
         * Map Blue To (0: None, 1: Red, 2: Green, 3: Blue, 4: Kinetic Friction, 5: Static Friction, 6: Angle, 7: Angular Velocity, 8: Torque, 9: Scale, 10: X Scale, 11: Y Scale, 12: X, 13: Y, 14: Gradient Velocity, 15: X Speed, 16: Y Speed, 17: Gradient Force, 18: X Force, 19: Y Force, 20: Opacity, 21: Mass, 22: Lifespan, 23: Character, 24: Font Size, 25: Time Offset, 26: Scale Speed).
         */
        public Builder ephemeralPropertyMapperMapBlueTo(Long value) {
            this.ephemeralPropertyMapperMapBlueTo = value;
            return this;
        }

        /**
         * Map Green To (0: None, 1: Red, 2: Green, 3: Blue, 4: Kinetic Friction, 5: Static Friction, 6: Angle, 7: Angular Velocity, 8: Torque, 9: Scale, 10: X Scale, 11: Y Scale, 12: X, 13: Y, 14: Gradient Velocity, 15: X Speed, 16: Y Speed, 17: Gradient Force, 18: X Force, 19: Y Force, 20: Opacity, 21: Mass, 22: Lifespan, 23: Character, 24: Font Size, 25: Time Offset, 26: Scale Speed).
         */
        public Builder ephemeralPropertyMapperMapGreenTo(Long value) {
            this.ephemeralPropertyMapperMapGreenTo = value;
            return this;
        }

        /**
         * Map Red To (0: None, 1: Red, 2: Green, 3: Blue, 4: Kinetic Friction, 5: Static Friction, 6: Angle, 7: Angular Velocity, 8: Torque, 9: Scale, 10: X Scale, 11: Y Scale, 12: X, 13: Y, 14: Gradient Velocity, 15: X Speed, 16: Y Speed, 17: Gradient Force, 18: X Force, 19: Y Force, 20: Opacity, 21: Mass, 22: Lifespan, 23: Character, 24: Font Size, 25: Time Offset, 26: Scale Speed).
         */
        public Builder ephemeralPropertyMapperMapRedTo(Long value) {
            this.ephemeralPropertyMapperMapRedTo = value;
            return this;
        }

        /**
         * Max [range -10000..10000].
         */
        public Builder ephemeralPropertyMapperRedMax(Double value) {
            this.ephemeralPropertyMapperRedMax = value;
            return this;
        }

        /**
         * Min [range -10000..10000].
         */
        public Builder ephemeralPropertyMapperRedMin(Double value) {
            this.ephemeralPropertyMapperRedMin = value;
            return this;
        }

        /**
         * Operator (0: Set, 1: Add, 2: Difference, 3: Subtract, 4: Multiply, 5: Min, 6: Max).
         */
        public Builder ephemeralPropertyMapperRedOperator(Long value) {
            this.ephemeralPropertyMapperRedOperator = value;
            return this;
        }

        /**
         * Use Layer As Map.
         */
        public Builder ephemeralPropertyMapperUseLayerAsMap(Integer value) {
            this.ephemeralPropertyMapperUseLayerAsMap = value;
            return this;
        }

        /**
         * Age Feather [range 0..1000].
         */
        public Builder gravityAffectsAgeFeather(Double value) {
            this.gravityAffectsAgeFeather = value;
            return this;
        }

        /**
         * Characters.
         */
        public Builder gravityAffectsCharacters(String value) {
            this.gravityAffectsCharacters = value;
            return this;
        }

        /**
         * Older/Younger than [range -1000..1000].
         */
        public Builder gravityAffectsOlderYoungerThan(Double value) {
            this.gravityAffectsOlderYoungerThan = value;
            return this;
        }

        /**
         * Particles From (0: All, 1: Cannon, 2: Grid, 3: Layer Exploder, 4: Particle Exploder, 5: Grid & Layer Exploder, 6: Cannon & Grid, 7: Cannon & Particle Exploder).
         */
        public Builder gravityAffectsParticlesFrom(Long value) {
            this.gravityAffectsParticlesFrom = value;
            return this;
        }

        /**
         * Selection Map.
         */
        public Builder gravityAffectsSelectionMap(Integer value) {
            this.gravityAffectsSelectionMap = value;
            return this;
        }

        /**
         * Direction.
         */
        public Builder gravityGravityDirection(Double value) {
            this.gravityGravityDirection = value;
            return this;
        }

        /**
         * Force [range 0..10000].
         */
        public Builder gravityGravityForce(Double value) {
            this.gravityGravityForce = value;
            return this;
        }

        /**
         * Force Random Spread [range 0..1000].
         */
        public Builder gravityGravityForceRandomSpread(Double value) {
            this.gravityGravityForceRandomSpread = value;
            return this;
        }

        /**
         * Color.
         */
        public Builder gridGridColor(Color4 value) {
            this.gridGridColor = value;
            return this;
        }

        /**
         * Height [range 0..20000].
         */
        public Builder gridGridHeight(Double value) {
            this.gridGridHeight = value;
            return this;
        }

        /**
         * Particle Radius [range 0..500].
         */
        public Builder gridGridParticleRadius(Double value) {
            this.gridGridParticleRadius = value;
            return this;
        }

        /**
         * Position.
         */
        public Builder gridGridPosition(Vector2 value) {
            this.gridGridPosition = value;
            return this;
        }

        /**
         * Width [range 0..20000].
         */
        public Builder gridGridWidth(Double value) {
            this.gridGridWidth = value;
            return this;
        }

        /**
         * Particles Across [range 0..1000].
         */
        public Builder gridParticlesAcross(Double value) {
            this.gridParticlesAcross = value;
            return this;
        }

        /**
         * Particles Down [range 0..1000].
         */
        public Builder gridParticlesDown(Double value) {
            this.gridParticlesDown = value;
            return this;
        }

        /**
         * Explode Layer.
         */
        public Builder layerExploderExplodeLayer(Integer value) {
            this.layerExploderExplodeLayer = value;
            return this;
        }

        /**
         * Radius of New Particles [range 0..500].
         */
        public Builder layerExploderRadiusOfNewParticles(Double value) {
            this.layerExploderRadiusOfNewParticles = value;
            return this;
        }

        /**
         * Velocity Dispersion [range 0..5000].
         */
        public Builder layerExploderVelocityDispersion(Double value) {
            this.layerExploderVelocityDispersion = value;
            return this;
        }

        /**
         * Age Feather [range 0..1000].
         */
        public Builder layerMapAffectsAgeFeather(Double value) {
            this.layerMapAffectsAgeFeather = value;
            return this;
        }

        /**
         * Characters.
         */
        public Builder layerMapAffectsCharacters(String value) {
            this.layerMapAffectsCharacters = value;
            return this;
        }

        /**
         * Older/Younger than [range -1000..1000].
         */
        public Builder layerMapAffectsOlderYoungerThan(Double value) {
            this.layerMapAffectsOlderYoungerThan = value;
            return this;
        }

        /**
         * Particles From (0: All, 1: Cannon, 2: Grid, 3: Layer Exploder, 4: Particle Exploder, 5: Grid & Layer Exploder, 6: Cannon & Grid, 7: Cannon & Particle Exploder).
         */
        public Builder layerMapAffectsParticlesFrom(Long value) {
            this.layerMapAffectsParticlesFrom = value;
            return this;
        }

        /**
         * Selection Map.
         */
        public Builder layerMapAffectsSelectionMap(Integer value) {
            this.layerMapAffectsSelectionMap = value;
            return this;
        }

        /**
         * Use Layer.
         */
        public Builder layerMapLayerMapLayer(Integer value) {
            this.layerMapLayerMapLayer = value;
            return this;
        }

        /**
         * Time Offset [range -1000..1000].
         */
        public Builder layerMapTimeOffset(Double value) {
            this.layerMapTimeOffset = value;
            return this;
        }

        /**
         * Time Offset Type (0: Relative, 1: Absolute, 2: Relative Random, 3: Absolute Random).
         */
        public Builder layerMapTimeOffsetType(Long value) {
            this.layerMapTimeOffsetType = value;
            return this;
        }

        /**
         * Auto-Orient Rotation.
         */
        public Builder optionsAutoOrientRotation(Boolean value) {
            this.optionsAutoOrientRotation = value;
            return this;
        }

        /**
         * Cannon Text.
         */
        public Builder optionsCannonText(String value) {
            this.optionsCannonText = value;
            return this;
        }

        /**
         * Grid Text.
         */
        public Builder optionsGridText(String value) {
            this.optionsGridText = value;
            return this;
        }

        /**
         * Age Feather [range 0..1000].
         */
        public Builder particleExploderAffectsAgeFeather(Double value) {
            this.particleExploderAffectsAgeFeather = value;
            return this;
        }

        /**
         * Characters.
         */
        public Builder particleExploderAffectsCharacters(String value) {
            this.particleExploderAffectsCharacters = value;
            return this;
        }

        /**
         * Older/Younger than [range -1000..1000].
         */
        public Builder particleExploderAffectsOlderYoungerThan(Double value) {
            this.particleExploderAffectsOlderYoungerThan = value;
            return this;
        }

        /**
         * Particles From (0: All, 1: Cannon, 2: Grid, 3: Layer Exploder, 4: Particle Exploder, 5: Grid & Layer Exploder, 6: Cannon & Grid, 7: Cannon & Particle Exploder).
         */
        public Builder particleExploderAffectsParticlesFrom(Long value) {
            this.particleExploderAffectsParticlesFrom = value;
            return this;
        }

        /**
         * Selection Map.
         */
        public Builder particleExploderAffectsSelectionMap(Integer value) {
            this.particleExploderAffectsSelectionMap = value;
            return this;
        }

        /**
         * Radius of New Particles [range 0..500].
         */
        public Builder particleExploderRadiusOfNewParticles(Double value) {
            this.particleExploderRadiusOfNewParticles = value;
            return this;
        }

        /**
         * Velocity Dispersion [range 0..5000].
         */
        public Builder particleExploderVelocityDispersion(Double value) {
            this.particleExploderVelocityDispersion = value;
            return this;
        }

        /**
         * Age Feather [range 0..1000].
         */
        public Builder persistentPropertyMapperAffectsAgeFeather(Double value) {
            this.persistentPropertyMapperAffectsAgeFeather = value;
            return this;
        }

        /**
         * Characters.
         */
        public Builder persistentPropertyMapperAffectsCharacters(String value) {
            this.persistentPropertyMapperAffectsCharacters = value;
            return this;
        }

        /**
         * Older/Younger than [range -1000..1000].
         */
        public Builder persistentPropertyMapperAffectsOlderYoungerThan(Double value) {
            this.persistentPropertyMapperAffectsOlderYoungerThan = value;
            return this;
        }

        /**
         * Particles From (0: All, 1: Cannon, 2: Grid, 3: Layer Exploder, 4: Particle Exploder, 5: Grid & Layer Exploder, 6: Cannon & Grid, 7: Cannon & Particle Exploder).
         */
        public Builder persistentPropertyMapperAffectsParticlesFrom(Long value) {
            this.persistentPropertyMapperAffectsParticlesFrom = value;
            return this;
        }

        /**
         * Selection Map.
         */
        public Builder persistentPropertyMapperAffectsSelectionMap(Integer value) {
            this.persistentPropertyMapperAffectsSelectionMap = value;
            return this;
        }

        /**
         * Max [range -10000..10000].
         */
        public Builder persistentPropertyMapperBlueMax(Double value) {
            this.persistentPropertyMapperBlueMax = value;
            return this;
        }

        /**
         * Min [range -10000..10000].
         */
        public Builder persistentPropertyMapperBlueMin(Double value) {
            this.persistentPropertyMapperBlueMin = value;
            return this;
        }

        /**
         * Max [range -10000..10000].
         */
        public Builder persistentPropertyMapperGreenMax(Double value) {
            this.persistentPropertyMapperGreenMax = value;
            return this;
        }

        /**
         * Min [range -10000..10000].
         */
        public Builder persistentPropertyMapperGreenMin(Double value) {
            this.persistentPropertyMapperGreenMin = value;
            return this;
        }

        /**
         * Map Blue To (0: None, 1: Red, 2: Green, 3: Blue, 4: Kinetic Friction, 5: Static Friction, 6: Angle, 7: Angular Velocity, 8: Torque, 9: Scale, 10: X Scale, 11: Y Scale, 12: X, 13: Y, 14: Gradient Velocity, 15: X Speed, 16: Y Speed, 17: Gradient Force, 18: X Force, 19: Y Force, 20: Opacity, 21: Mass, 22: Lifespan, 23: Character, 24: Font Size, 25: Time Offset, 26: Scale Speed).
         */
        public Builder persistentPropertyMapperMapBlueTo(Long value) {
            this.persistentPropertyMapperMapBlueTo = value;
            return this;
        }

        /**
         * Map Green To (0: None, 1: Red, 2: Green, 3: Blue, 4: Kinetic Friction, 5: Static Friction, 6: Angle, 7: Angular Velocity, 8: Torque, 9: Scale, 10: X Scale, 11: Y Scale, 12: X, 13: Y, 14: Gradient Velocity, 15: X Speed, 16: Y Speed, 17: Gradient Force, 18: X Force, 19: Y Force, 20: Opacity, 21: Mass, 22: Lifespan, 23: Character, 24: Font Size, 25: Time Offset, 26: Scale Speed).
         */
        public Builder persistentPropertyMapperMapGreenTo(Long value) {
            this.persistentPropertyMapperMapGreenTo = value;
            return this;
        }

        /**
         * Map Red To (0: None, 1: Red, 2: Green, 3: Blue, 4: Kinetic Friction, 5: Static Friction, 6: Angle, 7: Angular Velocity, 8: Torque, 9: Scale, 10: X Scale, 11: Y Scale, 12: X, 13: Y, 14: Gradient Velocity, 15: X Speed, 16: Y Speed, 17: Gradient Force, 18: X Force, 19: Y Force, 20: Opacity, 21: Mass, 22: Lifespan, 23: Character, 24: Font Size, 25: Time Offset, 26: Scale Speed).
         */
        public Builder persistentPropertyMapperMapRedTo(Long value) {
            this.persistentPropertyMapperMapRedTo = value;
            return this;
        }

        /**
         * Max [range -10000..10000].
         */
        public Builder persistentPropertyMapperRedMax(Double value) {
            this.persistentPropertyMapperRedMax = value;
            return this;
        }

        /**
         * Min [range -10000..10000].
         */
        public Builder persistentPropertyMapperRedMin(Double value) {
            this.persistentPropertyMapperRedMin = value;
            return this;
        }

        /**
         * Use Layer As Map.
         */
        public Builder persistentPropertyMapperUseLayerAsMap(Integer value) {
            this.persistentPropertyMapperUseLayerAsMap = value;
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
         * Age Feather [range 0..1000].
         */
        public Builder repelAffectsAgeFeather(Double value) {
            this.repelAffectsAgeFeather = value;
            return this;
        }

        /**
         * Characters.
         */
        public Builder repelAffectsCharacters(String value) {
            this.repelAffectsCharacters = value;
            return this;
        }

        /**
         * Older/Younger than [range -1000..1000].
         */
        public Builder repelAffectsOlderYoungerThan(Double value) {
            this.repelAffectsOlderYoungerThan = value;
            return this;
        }

        /**
         * Particles From (0: All, 1: Cannon, 2: Grid, 3: Layer Exploder, 4: Particle Exploder, 5: Grid & Layer Exploder, 6: Cannon & Grid, 7: Cannon & Particle Exploder).
         */
        public Builder repelAffectsParticlesFrom(Long value) {
            this.repelAffectsParticlesFrom = value;
            return this;
        }

        /**
         * Selection Map.
         */
        public Builder repelAffectsSelectionMap(Integer value) {
            this.repelAffectsSelectionMap = value;
            return this;
        }

        /**
         * Force [range -100..100].
         */
        public Builder repelRepelForce(Double value) {
            this.repelRepelForce = value;
            return this;
        }

        /**
         * Force Radius [range 0..1000].
         */
        public Builder repelRepelForceRadius(Double value) {
            this.repelRepelForceRadius = value;
            return this;
        }

        /**
         * Age Feather [range 0..1000].
         */
        public Builder repelRepellerAgeFeather(Double value) {
            this.repelRepellerAgeFeather = value;
            return this;
        }

        /**
         * Characters.
         */
        public Builder repelRepellerCharacters(String value) {
            this.repelRepellerCharacters = value;
            return this;
        }

        /**
         * Older/Younger than [range -1000..1000].
         */
        public Builder repelRepellerOlderYoungerThan(Double value) {
            this.repelRepellerOlderYoungerThan = value;
            return this;
        }

        /**
         * Particles From (0: All, 1: Cannon, 2: Grid, 3: Layer Exploder, 4: Particle Exploder, 5: Grid & Layer Exploder, 6: Cannon & Grid, 7: Cannon & Particle Exploder).
         */
        public Builder repelRepellerParticlesFrom(Long value) {
            this.repelRepellerParticlesFrom = value;
            return this;
        }

        /**
         * Selection Map.
         */
        public Builder repelRepellerSelectionMap(Integer value) {
            this.repelRepellerSelectionMap = value;
            return this;
        }

        /**
         * Age Feather [range 0..1000].
         */
        public Builder wallAffectsAgeFeather(Double value) {
            this.wallAffectsAgeFeather = value;
            return this;
        }

        /**
         * Characters.
         */
        public Builder wallAffectsCharacters(String value) {
            this.wallAffectsCharacters = value;
            return this;
        }

        /**
         * Older/Younger than [range -1000..1000].
         */
        public Builder wallAffectsOlderYoungerThan(Double value) {
            this.wallAffectsOlderYoungerThan = value;
            return this;
        }

        /**
         * Particles From (0: All, 1: Cannon, 2: Grid, 3: Layer Exploder, 4: Particle Exploder, 5: Grid & Layer Exploder, 6: Cannon & Grid, 7: Cannon & Particle Exploder).
         */
        public Builder wallAffectsParticlesFrom(Long value) {
            this.wallAffectsParticlesFrom = value;
            return this;
        }

        /**
         * Selection Map.
         */
        public Builder wallAffectsSelectionMap(Integer value) {
            this.wallAffectsSelectionMap = value;
            return this;
        }

        /**
         * Boundary.
         */
        public Builder wallWallBoundary(Double value) {
            this.wallWallBoundary = value;
            return this;
        }

        /**
         * Builds the options.
         *
         * @return the built options
         */
        public CreateParticlePlaygroundOptions build() {
            return new CreateParticlePlaygroundOptions(this);
        }
    }
}
