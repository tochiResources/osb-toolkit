package moe.tochi.osbtk.client;

import moe.tochi.osbtk.model.Vector2;
import java.util.List;
import java.util.Map;

/**
 * Request to create the `Foam` Simulation effect.
 */
public final class CreateFoamOptions {
    /**
     * Bubble Growth Speed [range 0.0001..10].
     */
    public final Double bubblesGrowthSpeed;
    /**
     * Lifespan [range 1..30000].
     */
    public final Double bubblesLifespan;
    /**
     * Size [range 0..10].
     */
    public final Double bubblesSize;
    /**
     * Size Variance [range 0..1].
     */
    public final Double bubblesSizeVariance;
    /**
     * Strength [range 0..100].
     */
    public final Double bubblesStrength;
    /**
     * Flow Map.
     */
    public final Integer flowMapFlowMap;
    /**
     * Flow Map Fits (0: Background, 1: Universe).
     */
    public final Long flowMapFlowMapFits;
    /**
     * Flow Map Steepness [range -100..100].
     */
    public final Double flowMapFlowMapSteepness;
    /**
     * Simulation Quality (0: Normal, 1: High, 2: Intense).
     */
    public final Long flowMapSimulationQuality;
    /**
     * Initial Direction.
     */
    public final Double physicsInitialDirection;
    /**
     * Initial Speed [range -100..100].
     */
    public final Double physicsInitialSpeed;
    /**
     * Pop Velocity [range -100..100].
     */
    public final Double physicsPopVelocity;
    /**
     * Repulsion [range 0..10].
     */
    public final Double physicsRepulsion;
    /**
     * Stickiness [range 0..1].
     */
    public final Double physicsStickiness;
    /**
     * Turbulence [range 0..10].
     */
    public final Double physicsTurbulence;
    /**
     * Viscosity [range 0..1].
     */
    public final Double physicsViscosity;
    /**
     * Wind Direction.
     */
    public final Double physicsWindDirection;
    /**
     * Wind Speed [range -100..100].
     */
    public final Double physicsWindSpeed;
    /**
     * Wobble Amount [range 0..10].
     */
    public final Double physicsWobbleAmount;
    /**
     * Producer Orientation.
     */
    public final Double producerProducerOrientation;
    /**
     * Producer Point.
     */
    public final Vector2 producerProducerPoint;
    /**
     * Producer X Size [range 0..2].
     */
    public final Double producerProducerXSize;
    /**
     * Producer Y Size [range 0..2].
     */
    public final Double producerProducerYSize;
    /**
     * Production Rate [range 0..50].
     */
    public final Double producerProductionRate;
    /**
     * Zoom Producer Point.
     */
    public final Boolean producerZoomProducerPoint;
    /**
     * Random Seed [range 0..10000].
     */
    public final Double randomSeed;
    /**
     * Blend Mode (0: Transparent, 1: Solid Old on Top, 2: Solid New on Top).
     */
    public final Long renderingBlendMode;
    /**
     * Bubble Orientation (0: Fixed, 1: Physical Orientation, 2: Bubble Velocity).
     */
    public final Long renderingBubbleOrientation;
    /**
     * Bubble Texture (0: Default Bubble, 1: Spit, 2: Bubblegum, 3: Dishwater, 4: Milky, 5: User Defined).
     */
    public final Long renderingBubbleTexture;
    /**
     * Bubble Texture Layer.
     */
    public final Integer renderingBubbleTextureLayer;
    /**
     * Environment Map.
     */
    public final Integer renderingEnvironmentMap;
    /**
     * Reflection Convergence [range 0..1].
     */
    public final Double renderingReflectionConvergence;
    /**
     * Reflection Strength [range 0..1].
     */
    public final Double renderingReflectionStrength;
    /**
     * Universe Size [range 0.01..10].
     */
    public final Double universeSize;
    /**
     * View (0: Draft, 1: Draft + Flow Map, 2: Rendered).
     */
    public final Long view;
    /**
     * Zoom [range 0.01..50].
     */
    public final Double zoom;

    private CreateFoamOptions(Builder builder) {
        this.bubblesGrowthSpeed = builder.bubblesGrowthSpeed;
        this.bubblesLifespan = builder.bubblesLifespan;
        this.bubblesSize = builder.bubblesSize;
        this.bubblesSizeVariance = builder.bubblesSizeVariance;
        this.bubblesStrength = builder.bubblesStrength;
        this.flowMapFlowMap = builder.flowMapFlowMap;
        this.flowMapFlowMapFits = builder.flowMapFlowMapFits;
        this.flowMapFlowMapSteepness = builder.flowMapFlowMapSteepness;
        this.flowMapSimulationQuality = builder.flowMapSimulationQuality;
        this.physicsInitialDirection = builder.physicsInitialDirection;
        this.physicsInitialSpeed = builder.physicsInitialSpeed;
        this.physicsPopVelocity = builder.physicsPopVelocity;
        this.physicsRepulsion = builder.physicsRepulsion;
        this.physicsStickiness = builder.physicsStickiness;
        this.physicsTurbulence = builder.physicsTurbulence;
        this.physicsViscosity = builder.physicsViscosity;
        this.physicsWindDirection = builder.physicsWindDirection;
        this.physicsWindSpeed = builder.physicsWindSpeed;
        this.physicsWobbleAmount = builder.physicsWobbleAmount;
        this.producerProducerOrientation = builder.producerProducerOrientation;
        this.producerProducerPoint = builder.producerProducerPoint;
        this.producerProducerXSize = builder.producerProducerXSize;
        this.producerProducerYSize = builder.producerProducerYSize;
        this.producerProductionRate = builder.producerProductionRate;
        this.producerZoomProducerPoint = builder.producerZoomProducerPoint;
        this.randomSeed = builder.randomSeed;
        this.renderingBlendMode = builder.renderingBlendMode;
        this.renderingBubbleOrientation = builder.renderingBubbleOrientation;
        this.renderingBubbleTexture = builder.renderingBubbleTexture;
        this.renderingBubbleTextureLayer = builder.renderingBubbleTextureLayer;
        this.renderingEnvironmentMap = builder.renderingEnvironmentMap;
        this.renderingReflectionConvergence = builder.renderingReflectionConvergence;
        this.renderingReflectionStrength = builder.renderingReflectionStrength;
        this.universeSize = builder.universeSize;
        this.view = builder.view;
        this.zoom = builder.zoom;
    }

    /**
     * Creates options for `CreateFoamOptions` with positional values.
     */
    public CreateFoamOptions() {
        this.bubblesGrowthSpeed = null;
        this.bubblesLifespan = null;
        this.bubblesSize = null;
        this.bubblesSizeVariance = null;
        this.bubblesStrength = null;
        this.flowMapFlowMap = null;
        this.flowMapFlowMapFits = null;
        this.flowMapFlowMapSteepness = null;
        this.flowMapSimulationQuality = null;
        this.physicsInitialDirection = null;
        this.physicsInitialSpeed = null;
        this.physicsPopVelocity = null;
        this.physicsRepulsion = null;
        this.physicsStickiness = null;
        this.physicsTurbulence = null;
        this.physicsViscosity = null;
        this.physicsWindDirection = null;
        this.physicsWindSpeed = null;
        this.physicsWobbleAmount = null;
        this.producerProducerOrientation = null;
        this.producerProducerPoint = null;
        this.producerProducerXSize = null;
        this.producerProducerYSize = null;
        this.producerProductionRate = null;
        this.producerZoomProducerPoint = null;
        this.randomSeed = null;
        this.renderingBlendMode = null;
        this.renderingBubbleOrientation = null;
        this.renderingBubbleTexture = null;
        this.renderingBubbleTextureLayer = null;
        this.renderingEnvironmentMap = null;
        this.renderingReflectionConvergence = null;
        this.renderingReflectionStrength = null;
        this.universeSize = null;
        this.view = null;
        this.zoom = null;
    }

    /**
     * Creates options for `CreateFoamOptions` with positional values.
     */
    public CreateFoamOptions(Long view) {
        this.bubblesGrowthSpeed = null;
        this.bubblesLifespan = null;
        this.bubblesSize = null;
        this.bubblesSizeVariance = null;
        this.bubblesStrength = null;
        this.flowMapFlowMap = null;
        this.flowMapFlowMapFits = null;
        this.flowMapFlowMapSteepness = null;
        this.flowMapSimulationQuality = null;
        this.physicsInitialDirection = null;
        this.physicsInitialSpeed = null;
        this.physicsPopVelocity = null;
        this.physicsRepulsion = null;
        this.physicsStickiness = null;
        this.physicsTurbulence = null;
        this.physicsViscosity = null;
        this.physicsWindDirection = null;
        this.physicsWindSpeed = null;
        this.physicsWobbleAmount = null;
        this.producerProducerOrientation = null;
        this.producerProducerPoint = null;
        this.producerProducerXSize = null;
        this.producerProducerYSize = null;
        this.producerProductionRate = null;
        this.producerZoomProducerPoint = null;
        this.randomSeed = null;
        this.renderingBlendMode = null;
        this.renderingBubbleOrientation = null;
        this.renderingBubbleTexture = null;
        this.renderingBubbleTextureLayer = null;
        this.renderingEnvironmentMap = null;
        this.renderingReflectionConvergence = null;
        this.renderingReflectionStrength = null;
        this.universeSize = null;
        this.view = view;
        this.zoom = null;
    }

    /**
     * Creates options for `CreateFoamOptions` with positional values.
     */
    public CreateFoamOptions(Long view, Vector2 producerProducerPoint) {
        this.bubblesGrowthSpeed = null;
        this.bubblesLifespan = null;
        this.bubblesSize = null;
        this.bubblesSizeVariance = null;
        this.bubblesStrength = null;
        this.flowMapFlowMap = null;
        this.flowMapFlowMapFits = null;
        this.flowMapFlowMapSteepness = null;
        this.flowMapSimulationQuality = null;
        this.physicsInitialDirection = null;
        this.physicsInitialSpeed = null;
        this.physicsPopVelocity = null;
        this.physicsRepulsion = null;
        this.physicsStickiness = null;
        this.physicsTurbulence = null;
        this.physicsViscosity = null;
        this.physicsWindDirection = null;
        this.physicsWindSpeed = null;
        this.physicsWobbleAmount = null;
        this.producerProducerOrientation = null;
        this.producerProducerPoint = producerProducerPoint;
        this.producerProducerXSize = null;
        this.producerProducerYSize = null;
        this.producerProductionRate = null;
        this.producerZoomProducerPoint = null;
        this.randomSeed = null;
        this.renderingBlendMode = null;
        this.renderingBubbleOrientation = null;
        this.renderingBubbleTexture = null;
        this.renderingBubbleTextureLayer = null;
        this.renderingEnvironmentMap = null;
        this.renderingReflectionConvergence = null;
        this.renderingReflectionStrength = null;
        this.universeSize = null;
        this.view = view;
        this.zoom = null;
    }

    /**
     * Creates options for `CreateFoamOptions` with positional values.
     */
    public CreateFoamOptions(Long view, Vector2 producerProducerPoint, Double producerProducerXSize) {
        this.bubblesGrowthSpeed = null;
        this.bubblesLifespan = null;
        this.bubblesSize = null;
        this.bubblesSizeVariance = null;
        this.bubblesStrength = null;
        this.flowMapFlowMap = null;
        this.flowMapFlowMapFits = null;
        this.flowMapFlowMapSteepness = null;
        this.flowMapSimulationQuality = null;
        this.physicsInitialDirection = null;
        this.physicsInitialSpeed = null;
        this.physicsPopVelocity = null;
        this.physicsRepulsion = null;
        this.physicsStickiness = null;
        this.physicsTurbulence = null;
        this.physicsViscosity = null;
        this.physicsWindDirection = null;
        this.physicsWindSpeed = null;
        this.physicsWobbleAmount = null;
        this.producerProducerOrientation = null;
        this.producerProducerPoint = producerProducerPoint;
        this.producerProducerXSize = producerProducerXSize;
        this.producerProducerYSize = null;
        this.producerProductionRate = null;
        this.producerZoomProducerPoint = null;
        this.randomSeed = null;
        this.renderingBlendMode = null;
        this.renderingBubbleOrientation = null;
        this.renderingBubbleTexture = null;
        this.renderingBubbleTextureLayer = null;
        this.renderingEnvironmentMap = null;
        this.renderingReflectionConvergence = null;
        this.renderingReflectionStrength = null;
        this.universeSize = null;
        this.view = view;
        this.zoom = null;
    }

    /**
     * Creates options for `CreateFoamOptions` with positional values.
     */
    public CreateFoamOptions(Long view, Vector2 producerProducerPoint, Double producerProducerXSize, Double producerProducerYSize) {
        this.bubblesGrowthSpeed = null;
        this.bubblesLifespan = null;
        this.bubblesSize = null;
        this.bubblesSizeVariance = null;
        this.bubblesStrength = null;
        this.flowMapFlowMap = null;
        this.flowMapFlowMapFits = null;
        this.flowMapFlowMapSteepness = null;
        this.flowMapSimulationQuality = null;
        this.physicsInitialDirection = null;
        this.physicsInitialSpeed = null;
        this.physicsPopVelocity = null;
        this.physicsRepulsion = null;
        this.physicsStickiness = null;
        this.physicsTurbulence = null;
        this.physicsViscosity = null;
        this.physicsWindDirection = null;
        this.physicsWindSpeed = null;
        this.physicsWobbleAmount = null;
        this.producerProducerOrientation = null;
        this.producerProducerPoint = producerProducerPoint;
        this.producerProducerXSize = producerProducerXSize;
        this.producerProducerYSize = producerProducerYSize;
        this.producerProductionRate = null;
        this.producerZoomProducerPoint = null;
        this.randomSeed = null;
        this.renderingBlendMode = null;
        this.renderingBubbleOrientation = null;
        this.renderingBubbleTexture = null;
        this.renderingBubbleTextureLayer = null;
        this.renderingEnvironmentMap = null;
        this.renderingReflectionConvergence = null;
        this.renderingReflectionStrength = null;
        this.universeSize = null;
        this.view = view;
        this.zoom = null;
    }

    /**
     * Creates options for `CreateFoamOptions` with positional values.
     */
    public CreateFoamOptions(Long view, Vector2 producerProducerPoint, Double producerProducerXSize, Double producerProducerYSize, Double producerProducerOrientation) {
        this.bubblesGrowthSpeed = null;
        this.bubblesLifespan = null;
        this.bubblesSize = null;
        this.bubblesSizeVariance = null;
        this.bubblesStrength = null;
        this.flowMapFlowMap = null;
        this.flowMapFlowMapFits = null;
        this.flowMapFlowMapSteepness = null;
        this.flowMapSimulationQuality = null;
        this.physicsInitialDirection = null;
        this.physicsInitialSpeed = null;
        this.physicsPopVelocity = null;
        this.physicsRepulsion = null;
        this.physicsStickiness = null;
        this.physicsTurbulence = null;
        this.physicsViscosity = null;
        this.physicsWindDirection = null;
        this.physicsWindSpeed = null;
        this.physicsWobbleAmount = null;
        this.producerProducerOrientation = producerProducerOrientation;
        this.producerProducerPoint = producerProducerPoint;
        this.producerProducerXSize = producerProducerXSize;
        this.producerProducerYSize = producerProducerYSize;
        this.producerProductionRate = null;
        this.producerZoomProducerPoint = null;
        this.randomSeed = null;
        this.renderingBlendMode = null;
        this.renderingBubbleOrientation = null;
        this.renderingBubbleTexture = null;
        this.renderingBubbleTextureLayer = null;
        this.renderingEnvironmentMap = null;
        this.renderingReflectionConvergence = null;
        this.renderingReflectionStrength = null;
        this.universeSize = null;
        this.view = view;
        this.zoom = null;
    }

    /**
     * Creates options for `CreateFoamOptions` with positional values.
     */
    public CreateFoamOptions(Long view, Vector2 producerProducerPoint, Double producerProducerXSize, Double producerProducerYSize, Double producerProducerOrientation, Boolean producerZoomProducerPoint) {
        this.bubblesGrowthSpeed = null;
        this.bubblesLifespan = null;
        this.bubblesSize = null;
        this.bubblesSizeVariance = null;
        this.bubblesStrength = null;
        this.flowMapFlowMap = null;
        this.flowMapFlowMapFits = null;
        this.flowMapFlowMapSteepness = null;
        this.flowMapSimulationQuality = null;
        this.physicsInitialDirection = null;
        this.physicsInitialSpeed = null;
        this.physicsPopVelocity = null;
        this.physicsRepulsion = null;
        this.physicsStickiness = null;
        this.physicsTurbulence = null;
        this.physicsViscosity = null;
        this.physicsWindDirection = null;
        this.physicsWindSpeed = null;
        this.physicsWobbleAmount = null;
        this.producerProducerOrientation = producerProducerOrientation;
        this.producerProducerPoint = producerProducerPoint;
        this.producerProducerXSize = producerProducerXSize;
        this.producerProducerYSize = producerProducerYSize;
        this.producerProductionRate = null;
        this.producerZoomProducerPoint = producerZoomProducerPoint;
        this.randomSeed = null;
        this.renderingBlendMode = null;
        this.renderingBubbleOrientation = null;
        this.renderingBubbleTexture = null;
        this.renderingBubbleTextureLayer = null;
        this.renderingEnvironmentMap = null;
        this.renderingReflectionConvergence = null;
        this.renderingReflectionStrength = null;
        this.universeSize = null;
        this.view = view;
        this.zoom = null;
    }

    /**
     * Creates options for `CreateFoamOptions` with positional values.
     */
    public CreateFoamOptions(Long view, Vector2 producerProducerPoint, Double producerProducerXSize, Double producerProducerYSize, Double producerProducerOrientation, Boolean producerZoomProducerPoint, Double producerProductionRate) {
        this.bubblesGrowthSpeed = null;
        this.bubblesLifespan = null;
        this.bubblesSize = null;
        this.bubblesSizeVariance = null;
        this.bubblesStrength = null;
        this.flowMapFlowMap = null;
        this.flowMapFlowMapFits = null;
        this.flowMapFlowMapSteepness = null;
        this.flowMapSimulationQuality = null;
        this.physicsInitialDirection = null;
        this.physicsInitialSpeed = null;
        this.physicsPopVelocity = null;
        this.physicsRepulsion = null;
        this.physicsStickiness = null;
        this.physicsTurbulence = null;
        this.physicsViscosity = null;
        this.physicsWindDirection = null;
        this.physicsWindSpeed = null;
        this.physicsWobbleAmount = null;
        this.producerProducerOrientation = producerProducerOrientation;
        this.producerProducerPoint = producerProducerPoint;
        this.producerProducerXSize = producerProducerXSize;
        this.producerProducerYSize = producerProducerYSize;
        this.producerProductionRate = producerProductionRate;
        this.producerZoomProducerPoint = producerZoomProducerPoint;
        this.randomSeed = null;
        this.renderingBlendMode = null;
        this.renderingBubbleOrientation = null;
        this.renderingBubbleTexture = null;
        this.renderingBubbleTextureLayer = null;
        this.renderingEnvironmentMap = null;
        this.renderingReflectionConvergence = null;
        this.renderingReflectionStrength = null;
        this.universeSize = null;
        this.view = view;
        this.zoom = null;
    }

    /**
     * Creates options for `CreateFoamOptions` with positional values.
     */
    public CreateFoamOptions(Long view, Vector2 producerProducerPoint, Double producerProducerXSize, Double producerProducerYSize, Double producerProducerOrientation, Boolean producerZoomProducerPoint, Double producerProductionRate, Double bubblesSize) {
        this.bubblesGrowthSpeed = null;
        this.bubblesLifespan = null;
        this.bubblesSize = bubblesSize;
        this.bubblesSizeVariance = null;
        this.bubblesStrength = null;
        this.flowMapFlowMap = null;
        this.flowMapFlowMapFits = null;
        this.flowMapFlowMapSteepness = null;
        this.flowMapSimulationQuality = null;
        this.physicsInitialDirection = null;
        this.physicsInitialSpeed = null;
        this.physicsPopVelocity = null;
        this.physicsRepulsion = null;
        this.physicsStickiness = null;
        this.physicsTurbulence = null;
        this.physicsViscosity = null;
        this.physicsWindDirection = null;
        this.physicsWindSpeed = null;
        this.physicsWobbleAmount = null;
        this.producerProducerOrientation = producerProducerOrientation;
        this.producerProducerPoint = producerProducerPoint;
        this.producerProducerXSize = producerProducerXSize;
        this.producerProducerYSize = producerProducerYSize;
        this.producerProductionRate = producerProductionRate;
        this.producerZoomProducerPoint = producerZoomProducerPoint;
        this.randomSeed = null;
        this.renderingBlendMode = null;
        this.renderingBubbleOrientation = null;
        this.renderingBubbleTexture = null;
        this.renderingBubbleTextureLayer = null;
        this.renderingEnvironmentMap = null;
        this.renderingReflectionConvergence = null;
        this.renderingReflectionStrength = null;
        this.universeSize = null;
        this.view = view;
        this.zoom = null;
    }

    /**
     * Creates options for `CreateFoamOptions` with positional values.
     */
    public CreateFoamOptions(Long view, Vector2 producerProducerPoint, Double producerProducerXSize, Double producerProducerYSize, Double producerProducerOrientation, Boolean producerZoomProducerPoint, Double producerProductionRate, Double bubblesSize, Double bubblesSizeVariance) {
        this.bubblesGrowthSpeed = null;
        this.bubblesLifespan = null;
        this.bubblesSize = bubblesSize;
        this.bubblesSizeVariance = bubblesSizeVariance;
        this.bubblesStrength = null;
        this.flowMapFlowMap = null;
        this.flowMapFlowMapFits = null;
        this.flowMapFlowMapSteepness = null;
        this.flowMapSimulationQuality = null;
        this.physicsInitialDirection = null;
        this.physicsInitialSpeed = null;
        this.physicsPopVelocity = null;
        this.physicsRepulsion = null;
        this.physicsStickiness = null;
        this.physicsTurbulence = null;
        this.physicsViscosity = null;
        this.physicsWindDirection = null;
        this.physicsWindSpeed = null;
        this.physicsWobbleAmount = null;
        this.producerProducerOrientation = producerProducerOrientation;
        this.producerProducerPoint = producerProducerPoint;
        this.producerProducerXSize = producerProducerXSize;
        this.producerProducerYSize = producerProducerYSize;
        this.producerProductionRate = producerProductionRate;
        this.producerZoomProducerPoint = producerZoomProducerPoint;
        this.randomSeed = null;
        this.renderingBlendMode = null;
        this.renderingBubbleOrientation = null;
        this.renderingBubbleTexture = null;
        this.renderingBubbleTextureLayer = null;
        this.renderingEnvironmentMap = null;
        this.renderingReflectionConvergence = null;
        this.renderingReflectionStrength = null;
        this.universeSize = null;
        this.view = view;
        this.zoom = null;
    }

    /**
     * Creates options for `CreateFoamOptions` with positional values.
     */
    public CreateFoamOptions(Long view, Vector2 producerProducerPoint, Double producerProducerXSize, Double producerProducerYSize, Double producerProducerOrientation, Boolean producerZoomProducerPoint, Double producerProductionRate, Double bubblesSize, Double bubblesSizeVariance, Double bubblesLifespan) {
        this.bubblesGrowthSpeed = null;
        this.bubblesLifespan = bubblesLifespan;
        this.bubblesSize = bubblesSize;
        this.bubblesSizeVariance = bubblesSizeVariance;
        this.bubblesStrength = null;
        this.flowMapFlowMap = null;
        this.flowMapFlowMapFits = null;
        this.flowMapFlowMapSteepness = null;
        this.flowMapSimulationQuality = null;
        this.physicsInitialDirection = null;
        this.physicsInitialSpeed = null;
        this.physicsPopVelocity = null;
        this.physicsRepulsion = null;
        this.physicsStickiness = null;
        this.physicsTurbulence = null;
        this.physicsViscosity = null;
        this.physicsWindDirection = null;
        this.physicsWindSpeed = null;
        this.physicsWobbleAmount = null;
        this.producerProducerOrientation = producerProducerOrientation;
        this.producerProducerPoint = producerProducerPoint;
        this.producerProducerXSize = producerProducerXSize;
        this.producerProducerYSize = producerProducerYSize;
        this.producerProductionRate = producerProductionRate;
        this.producerZoomProducerPoint = producerZoomProducerPoint;
        this.randomSeed = null;
        this.renderingBlendMode = null;
        this.renderingBubbleOrientation = null;
        this.renderingBubbleTexture = null;
        this.renderingBubbleTextureLayer = null;
        this.renderingEnvironmentMap = null;
        this.renderingReflectionConvergence = null;
        this.renderingReflectionStrength = null;
        this.universeSize = null;
        this.view = view;
        this.zoom = null;
    }

    /**
     * Creates options for `CreateFoamOptions` with positional values.
     */
    public CreateFoamOptions(Long view, Vector2 producerProducerPoint, Double producerProducerXSize, Double producerProducerYSize, Double producerProducerOrientation, Boolean producerZoomProducerPoint, Double producerProductionRate, Double bubblesSize, Double bubblesSizeVariance, Double bubblesLifespan, Double bubblesGrowthSpeed) {
        this.bubblesGrowthSpeed = bubblesGrowthSpeed;
        this.bubblesLifespan = bubblesLifespan;
        this.bubblesSize = bubblesSize;
        this.bubblesSizeVariance = bubblesSizeVariance;
        this.bubblesStrength = null;
        this.flowMapFlowMap = null;
        this.flowMapFlowMapFits = null;
        this.flowMapFlowMapSteepness = null;
        this.flowMapSimulationQuality = null;
        this.physicsInitialDirection = null;
        this.physicsInitialSpeed = null;
        this.physicsPopVelocity = null;
        this.physicsRepulsion = null;
        this.physicsStickiness = null;
        this.physicsTurbulence = null;
        this.physicsViscosity = null;
        this.physicsWindDirection = null;
        this.physicsWindSpeed = null;
        this.physicsWobbleAmount = null;
        this.producerProducerOrientation = producerProducerOrientation;
        this.producerProducerPoint = producerProducerPoint;
        this.producerProducerXSize = producerProducerXSize;
        this.producerProducerYSize = producerProducerYSize;
        this.producerProductionRate = producerProductionRate;
        this.producerZoomProducerPoint = producerZoomProducerPoint;
        this.randomSeed = null;
        this.renderingBlendMode = null;
        this.renderingBubbleOrientation = null;
        this.renderingBubbleTexture = null;
        this.renderingBubbleTextureLayer = null;
        this.renderingEnvironmentMap = null;
        this.renderingReflectionConvergence = null;
        this.renderingReflectionStrength = null;
        this.universeSize = null;
        this.view = view;
        this.zoom = null;
    }

    /**
     * Creates options for `CreateFoamOptions` with positional values.
     */
    public CreateFoamOptions(Long view, Vector2 producerProducerPoint, Double producerProducerXSize, Double producerProducerYSize, Double producerProducerOrientation, Boolean producerZoomProducerPoint, Double producerProductionRate, Double bubblesSize, Double bubblesSizeVariance, Double bubblesLifespan, Double bubblesGrowthSpeed, Double bubblesStrength) {
        this.bubblesGrowthSpeed = bubblesGrowthSpeed;
        this.bubblesLifespan = bubblesLifespan;
        this.bubblesSize = bubblesSize;
        this.bubblesSizeVariance = bubblesSizeVariance;
        this.bubblesStrength = bubblesStrength;
        this.flowMapFlowMap = null;
        this.flowMapFlowMapFits = null;
        this.flowMapFlowMapSteepness = null;
        this.flowMapSimulationQuality = null;
        this.physicsInitialDirection = null;
        this.physicsInitialSpeed = null;
        this.physicsPopVelocity = null;
        this.physicsRepulsion = null;
        this.physicsStickiness = null;
        this.physicsTurbulence = null;
        this.physicsViscosity = null;
        this.physicsWindDirection = null;
        this.physicsWindSpeed = null;
        this.physicsWobbleAmount = null;
        this.producerProducerOrientation = producerProducerOrientation;
        this.producerProducerPoint = producerProducerPoint;
        this.producerProducerXSize = producerProducerXSize;
        this.producerProducerYSize = producerProducerYSize;
        this.producerProductionRate = producerProductionRate;
        this.producerZoomProducerPoint = producerZoomProducerPoint;
        this.randomSeed = null;
        this.renderingBlendMode = null;
        this.renderingBubbleOrientation = null;
        this.renderingBubbleTexture = null;
        this.renderingBubbleTextureLayer = null;
        this.renderingEnvironmentMap = null;
        this.renderingReflectionConvergence = null;
        this.renderingReflectionStrength = null;
        this.universeSize = null;
        this.view = view;
        this.zoom = null;
    }

    /**
     * Creates options for `CreateFoamOptions` with positional values.
     */
    public CreateFoamOptions(Long view, Vector2 producerProducerPoint, Double producerProducerXSize, Double producerProducerYSize, Double producerProducerOrientation, Boolean producerZoomProducerPoint, Double producerProductionRate, Double bubblesSize, Double bubblesSizeVariance, Double bubblesLifespan, Double bubblesGrowthSpeed, Double bubblesStrength, Double physicsInitialSpeed) {
        this.bubblesGrowthSpeed = bubblesGrowthSpeed;
        this.bubblesLifespan = bubblesLifespan;
        this.bubblesSize = bubblesSize;
        this.bubblesSizeVariance = bubblesSizeVariance;
        this.bubblesStrength = bubblesStrength;
        this.flowMapFlowMap = null;
        this.flowMapFlowMapFits = null;
        this.flowMapFlowMapSteepness = null;
        this.flowMapSimulationQuality = null;
        this.physicsInitialDirection = null;
        this.physicsInitialSpeed = physicsInitialSpeed;
        this.physicsPopVelocity = null;
        this.physicsRepulsion = null;
        this.physicsStickiness = null;
        this.physicsTurbulence = null;
        this.physicsViscosity = null;
        this.physicsWindDirection = null;
        this.physicsWindSpeed = null;
        this.physicsWobbleAmount = null;
        this.producerProducerOrientation = producerProducerOrientation;
        this.producerProducerPoint = producerProducerPoint;
        this.producerProducerXSize = producerProducerXSize;
        this.producerProducerYSize = producerProducerYSize;
        this.producerProductionRate = producerProductionRate;
        this.producerZoomProducerPoint = producerZoomProducerPoint;
        this.randomSeed = null;
        this.renderingBlendMode = null;
        this.renderingBubbleOrientation = null;
        this.renderingBubbleTexture = null;
        this.renderingBubbleTextureLayer = null;
        this.renderingEnvironmentMap = null;
        this.renderingReflectionConvergence = null;
        this.renderingReflectionStrength = null;
        this.universeSize = null;
        this.view = view;
        this.zoom = null;
    }

    /**
     * Creates options for `CreateFoamOptions` with positional values.
     */
    public CreateFoamOptions(Long view, Vector2 producerProducerPoint, Double producerProducerXSize, Double producerProducerYSize, Double producerProducerOrientation, Boolean producerZoomProducerPoint, Double producerProductionRate, Double bubblesSize, Double bubblesSizeVariance, Double bubblesLifespan, Double bubblesGrowthSpeed, Double bubblesStrength, Double physicsInitialSpeed, Double physicsInitialDirection) {
        this.bubblesGrowthSpeed = bubblesGrowthSpeed;
        this.bubblesLifespan = bubblesLifespan;
        this.bubblesSize = bubblesSize;
        this.bubblesSizeVariance = bubblesSizeVariance;
        this.bubblesStrength = bubblesStrength;
        this.flowMapFlowMap = null;
        this.flowMapFlowMapFits = null;
        this.flowMapFlowMapSteepness = null;
        this.flowMapSimulationQuality = null;
        this.physicsInitialDirection = physicsInitialDirection;
        this.physicsInitialSpeed = physicsInitialSpeed;
        this.physicsPopVelocity = null;
        this.physicsRepulsion = null;
        this.physicsStickiness = null;
        this.physicsTurbulence = null;
        this.physicsViscosity = null;
        this.physicsWindDirection = null;
        this.physicsWindSpeed = null;
        this.physicsWobbleAmount = null;
        this.producerProducerOrientation = producerProducerOrientation;
        this.producerProducerPoint = producerProducerPoint;
        this.producerProducerXSize = producerProducerXSize;
        this.producerProducerYSize = producerProducerYSize;
        this.producerProductionRate = producerProductionRate;
        this.producerZoomProducerPoint = producerZoomProducerPoint;
        this.randomSeed = null;
        this.renderingBlendMode = null;
        this.renderingBubbleOrientation = null;
        this.renderingBubbleTexture = null;
        this.renderingBubbleTextureLayer = null;
        this.renderingEnvironmentMap = null;
        this.renderingReflectionConvergence = null;
        this.renderingReflectionStrength = null;
        this.universeSize = null;
        this.view = view;
        this.zoom = null;
    }

    /**
     * Creates options for `CreateFoamOptions` with positional values.
     */
    public CreateFoamOptions(Long view, Vector2 producerProducerPoint, Double producerProducerXSize, Double producerProducerYSize, Double producerProducerOrientation, Boolean producerZoomProducerPoint, Double producerProductionRate, Double bubblesSize, Double bubblesSizeVariance, Double bubblesLifespan, Double bubblesGrowthSpeed, Double bubblesStrength, Double physicsInitialSpeed, Double physicsInitialDirection, Double physicsWindSpeed) {
        this.bubblesGrowthSpeed = bubblesGrowthSpeed;
        this.bubblesLifespan = bubblesLifespan;
        this.bubblesSize = bubblesSize;
        this.bubblesSizeVariance = bubblesSizeVariance;
        this.bubblesStrength = bubblesStrength;
        this.flowMapFlowMap = null;
        this.flowMapFlowMapFits = null;
        this.flowMapFlowMapSteepness = null;
        this.flowMapSimulationQuality = null;
        this.physicsInitialDirection = physicsInitialDirection;
        this.physicsInitialSpeed = physicsInitialSpeed;
        this.physicsPopVelocity = null;
        this.physicsRepulsion = null;
        this.physicsStickiness = null;
        this.physicsTurbulence = null;
        this.physicsViscosity = null;
        this.physicsWindDirection = null;
        this.physicsWindSpeed = physicsWindSpeed;
        this.physicsWobbleAmount = null;
        this.producerProducerOrientation = producerProducerOrientation;
        this.producerProducerPoint = producerProducerPoint;
        this.producerProducerXSize = producerProducerXSize;
        this.producerProducerYSize = producerProducerYSize;
        this.producerProductionRate = producerProductionRate;
        this.producerZoomProducerPoint = producerZoomProducerPoint;
        this.randomSeed = null;
        this.renderingBlendMode = null;
        this.renderingBubbleOrientation = null;
        this.renderingBubbleTexture = null;
        this.renderingBubbleTextureLayer = null;
        this.renderingEnvironmentMap = null;
        this.renderingReflectionConvergence = null;
        this.renderingReflectionStrength = null;
        this.universeSize = null;
        this.view = view;
        this.zoom = null;
    }

    /**
     * Creates options for `CreateFoamOptions` with positional values.
     */
    public CreateFoamOptions(Long view, Vector2 producerProducerPoint, Double producerProducerXSize, Double producerProducerYSize, Double producerProducerOrientation, Boolean producerZoomProducerPoint, Double producerProductionRate, Double bubblesSize, Double bubblesSizeVariance, Double bubblesLifespan, Double bubblesGrowthSpeed, Double bubblesStrength, Double physicsInitialSpeed, Double physicsInitialDirection, Double physicsWindSpeed, Double physicsWindDirection) {
        this.bubblesGrowthSpeed = bubblesGrowthSpeed;
        this.bubblesLifespan = bubblesLifespan;
        this.bubblesSize = bubblesSize;
        this.bubblesSizeVariance = bubblesSizeVariance;
        this.bubblesStrength = bubblesStrength;
        this.flowMapFlowMap = null;
        this.flowMapFlowMapFits = null;
        this.flowMapFlowMapSteepness = null;
        this.flowMapSimulationQuality = null;
        this.physicsInitialDirection = physicsInitialDirection;
        this.physicsInitialSpeed = physicsInitialSpeed;
        this.physicsPopVelocity = null;
        this.physicsRepulsion = null;
        this.physicsStickiness = null;
        this.physicsTurbulence = null;
        this.physicsViscosity = null;
        this.physicsWindDirection = physicsWindDirection;
        this.physicsWindSpeed = physicsWindSpeed;
        this.physicsWobbleAmount = null;
        this.producerProducerOrientation = producerProducerOrientation;
        this.producerProducerPoint = producerProducerPoint;
        this.producerProducerXSize = producerProducerXSize;
        this.producerProducerYSize = producerProducerYSize;
        this.producerProductionRate = producerProductionRate;
        this.producerZoomProducerPoint = producerZoomProducerPoint;
        this.randomSeed = null;
        this.renderingBlendMode = null;
        this.renderingBubbleOrientation = null;
        this.renderingBubbleTexture = null;
        this.renderingBubbleTextureLayer = null;
        this.renderingEnvironmentMap = null;
        this.renderingReflectionConvergence = null;
        this.renderingReflectionStrength = null;
        this.universeSize = null;
        this.view = view;
        this.zoom = null;
    }

    /**
     * Creates options for `CreateFoamOptions` with positional values.
     */
    public CreateFoamOptions(Long view, Vector2 producerProducerPoint, Double producerProducerXSize, Double producerProducerYSize, Double producerProducerOrientation, Boolean producerZoomProducerPoint, Double producerProductionRate, Double bubblesSize, Double bubblesSizeVariance, Double bubblesLifespan, Double bubblesGrowthSpeed, Double bubblesStrength, Double physicsInitialSpeed, Double physicsInitialDirection, Double physicsWindSpeed, Double physicsWindDirection, Double physicsTurbulence) {
        this.bubblesGrowthSpeed = bubblesGrowthSpeed;
        this.bubblesLifespan = bubblesLifespan;
        this.bubblesSize = bubblesSize;
        this.bubblesSizeVariance = bubblesSizeVariance;
        this.bubblesStrength = bubblesStrength;
        this.flowMapFlowMap = null;
        this.flowMapFlowMapFits = null;
        this.flowMapFlowMapSteepness = null;
        this.flowMapSimulationQuality = null;
        this.physicsInitialDirection = physicsInitialDirection;
        this.physicsInitialSpeed = physicsInitialSpeed;
        this.physicsPopVelocity = null;
        this.physicsRepulsion = null;
        this.physicsStickiness = null;
        this.physicsTurbulence = physicsTurbulence;
        this.physicsViscosity = null;
        this.physicsWindDirection = physicsWindDirection;
        this.physicsWindSpeed = physicsWindSpeed;
        this.physicsWobbleAmount = null;
        this.producerProducerOrientation = producerProducerOrientation;
        this.producerProducerPoint = producerProducerPoint;
        this.producerProducerXSize = producerProducerXSize;
        this.producerProducerYSize = producerProducerYSize;
        this.producerProductionRate = producerProductionRate;
        this.producerZoomProducerPoint = producerZoomProducerPoint;
        this.randomSeed = null;
        this.renderingBlendMode = null;
        this.renderingBubbleOrientation = null;
        this.renderingBubbleTexture = null;
        this.renderingBubbleTextureLayer = null;
        this.renderingEnvironmentMap = null;
        this.renderingReflectionConvergence = null;
        this.renderingReflectionStrength = null;
        this.universeSize = null;
        this.view = view;
        this.zoom = null;
    }

    /**
     * Creates options for `CreateFoamOptions` with positional values.
     */
    public CreateFoamOptions(Long view, Vector2 producerProducerPoint, Double producerProducerXSize, Double producerProducerYSize, Double producerProducerOrientation, Boolean producerZoomProducerPoint, Double producerProductionRate, Double bubblesSize, Double bubblesSizeVariance, Double bubblesLifespan, Double bubblesGrowthSpeed, Double bubblesStrength, Double physicsInitialSpeed, Double physicsInitialDirection, Double physicsWindSpeed, Double physicsWindDirection, Double physicsTurbulence, Double physicsWobbleAmount) {
        this.bubblesGrowthSpeed = bubblesGrowthSpeed;
        this.bubblesLifespan = bubblesLifespan;
        this.bubblesSize = bubblesSize;
        this.bubblesSizeVariance = bubblesSizeVariance;
        this.bubblesStrength = bubblesStrength;
        this.flowMapFlowMap = null;
        this.flowMapFlowMapFits = null;
        this.flowMapFlowMapSteepness = null;
        this.flowMapSimulationQuality = null;
        this.physicsInitialDirection = physicsInitialDirection;
        this.physicsInitialSpeed = physicsInitialSpeed;
        this.physicsPopVelocity = null;
        this.physicsRepulsion = null;
        this.physicsStickiness = null;
        this.physicsTurbulence = physicsTurbulence;
        this.physicsViscosity = null;
        this.physicsWindDirection = physicsWindDirection;
        this.physicsWindSpeed = physicsWindSpeed;
        this.physicsWobbleAmount = physicsWobbleAmount;
        this.producerProducerOrientation = producerProducerOrientation;
        this.producerProducerPoint = producerProducerPoint;
        this.producerProducerXSize = producerProducerXSize;
        this.producerProducerYSize = producerProducerYSize;
        this.producerProductionRate = producerProductionRate;
        this.producerZoomProducerPoint = producerZoomProducerPoint;
        this.randomSeed = null;
        this.renderingBlendMode = null;
        this.renderingBubbleOrientation = null;
        this.renderingBubbleTexture = null;
        this.renderingBubbleTextureLayer = null;
        this.renderingEnvironmentMap = null;
        this.renderingReflectionConvergence = null;
        this.renderingReflectionStrength = null;
        this.universeSize = null;
        this.view = view;
        this.zoom = null;
    }

    /**
     * Creates options for `CreateFoamOptions` with positional values.
     */
    public CreateFoamOptions(Long view, Vector2 producerProducerPoint, Double producerProducerXSize, Double producerProducerYSize, Double producerProducerOrientation, Boolean producerZoomProducerPoint, Double producerProductionRate, Double bubblesSize, Double bubblesSizeVariance, Double bubblesLifespan, Double bubblesGrowthSpeed, Double bubblesStrength, Double physicsInitialSpeed, Double physicsInitialDirection, Double physicsWindSpeed, Double physicsWindDirection, Double physicsTurbulence, Double physicsWobbleAmount, Double physicsRepulsion) {
        this.bubblesGrowthSpeed = bubblesGrowthSpeed;
        this.bubblesLifespan = bubblesLifespan;
        this.bubblesSize = bubblesSize;
        this.bubblesSizeVariance = bubblesSizeVariance;
        this.bubblesStrength = bubblesStrength;
        this.flowMapFlowMap = null;
        this.flowMapFlowMapFits = null;
        this.flowMapFlowMapSteepness = null;
        this.flowMapSimulationQuality = null;
        this.physicsInitialDirection = physicsInitialDirection;
        this.physicsInitialSpeed = physicsInitialSpeed;
        this.physicsPopVelocity = null;
        this.physicsRepulsion = physicsRepulsion;
        this.physicsStickiness = null;
        this.physicsTurbulence = physicsTurbulence;
        this.physicsViscosity = null;
        this.physicsWindDirection = physicsWindDirection;
        this.physicsWindSpeed = physicsWindSpeed;
        this.physicsWobbleAmount = physicsWobbleAmount;
        this.producerProducerOrientation = producerProducerOrientation;
        this.producerProducerPoint = producerProducerPoint;
        this.producerProducerXSize = producerProducerXSize;
        this.producerProducerYSize = producerProducerYSize;
        this.producerProductionRate = producerProductionRate;
        this.producerZoomProducerPoint = producerZoomProducerPoint;
        this.randomSeed = null;
        this.renderingBlendMode = null;
        this.renderingBubbleOrientation = null;
        this.renderingBubbleTexture = null;
        this.renderingBubbleTextureLayer = null;
        this.renderingEnvironmentMap = null;
        this.renderingReflectionConvergence = null;
        this.renderingReflectionStrength = null;
        this.universeSize = null;
        this.view = view;
        this.zoom = null;
    }

    /**
     * Creates options for `CreateFoamOptions` with positional values.
     */
    public CreateFoamOptions(Long view, Vector2 producerProducerPoint, Double producerProducerXSize, Double producerProducerYSize, Double producerProducerOrientation, Boolean producerZoomProducerPoint, Double producerProductionRate, Double bubblesSize, Double bubblesSizeVariance, Double bubblesLifespan, Double bubblesGrowthSpeed, Double bubblesStrength, Double physicsInitialSpeed, Double physicsInitialDirection, Double physicsWindSpeed, Double physicsWindDirection, Double physicsTurbulence, Double physicsWobbleAmount, Double physicsRepulsion, Double physicsPopVelocity) {
        this.bubblesGrowthSpeed = bubblesGrowthSpeed;
        this.bubblesLifespan = bubblesLifespan;
        this.bubblesSize = bubblesSize;
        this.bubblesSizeVariance = bubblesSizeVariance;
        this.bubblesStrength = bubblesStrength;
        this.flowMapFlowMap = null;
        this.flowMapFlowMapFits = null;
        this.flowMapFlowMapSteepness = null;
        this.flowMapSimulationQuality = null;
        this.physicsInitialDirection = physicsInitialDirection;
        this.physicsInitialSpeed = physicsInitialSpeed;
        this.physicsPopVelocity = physicsPopVelocity;
        this.physicsRepulsion = physicsRepulsion;
        this.physicsStickiness = null;
        this.physicsTurbulence = physicsTurbulence;
        this.physicsViscosity = null;
        this.physicsWindDirection = physicsWindDirection;
        this.physicsWindSpeed = physicsWindSpeed;
        this.physicsWobbleAmount = physicsWobbleAmount;
        this.producerProducerOrientation = producerProducerOrientation;
        this.producerProducerPoint = producerProducerPoint;
        this.producerProducerXSize = producerProducerXSize;
        this.producerProducerYSize = producerProducerYSize;
        this.producerProductionRate = producerProductionRate;
        this.producerZoomProducerPoint = producerZoomProducerPoint;
        this.randomSeed = null;
        this.renderingBlendMode = null;
        this.renderingBubbleOrientation = null;
        this.renderingBubbleTexture = null;
        this.renderingBubbleTextureLayer = null;
        this.renderingEnvironmentMap = null;
        this.renderingReflectionConvergence = null;
        this.renderingReflectionStrength = null;
        this.universeSize = null;
        this.view = view;
        this.zoom = null;
    }

    /**
     * Creates options for `CreateFoamOptions` with positional values.
     */
    public CreateFoamOptions(Long view, Vector2 producerProducerPoint, Double producerProducerXSize, Double producerProducerYSize, Double producerProducerOrientation, Boolean producerZoomProducerPoint, Double producerProductionRate, Double bubblesSize, Double bubblesSizeVariance, Double bubblesLifespan, Double bubblesGrowthSpeed, Double bubblesStrength, Double physicsInitialSpeed, Double physicsInitialDirection, Double physicsWindSpeed, Double physicsWindDirection, Double physicsTurbulence, Double physicsWobbleAmount, Double physicsRepulsion, Double physicsPopVelocity, Double physicsViscosity) {
        this.bubblesGrowthSpeed = bubblesGrowthSpeed;
        this.bubblesLifespan = bubblesLifespan;
        this.bubblesSize = bubblesSize;
        this.bubblesSizeVariance = bubblesSizeVariance;
        this.bubblesStrength = bubblesStrength;
        this.flowMapFlowMap = null;
        this.flowMapFlowMapFits = null;
        this.flowMapFlowMapSteepness = null;
        this.flowMapSimulationQuality = null;
        this.physicsInitialDirection = physicsInitialDirection;
        this.physicsInitialSpeed = physicsInitialSpeed;
        this.physicsPopVelocity = physicsPopVelocity;
        this.physicsRepulsion = physicsRepulsion;
        this.physicsStickiness = null;
        this.physicsTurbulence = physicsTurbulence;
        this.physicsViscosity = physicsViscosity;
        this.physicsWindDirection = physicsWindDirection;
        this.physicsWindSpeed = physicsWindSpeed;
        this.physicsWobbleAmount = physicsWobbleAmount;
        this.producerProducerOrientation = producerProducerOrientation;
        this.producerProducerPoint = producerProducerPoint;
        this.producerProducerXSize = producerProducerXSize;
        this.producerProducerYSize = producerProducerYSize;
        this.producerProductionRate = producerProductionRate;
        this.producerZoomProducerPoint = producerZoomProducerPoint;
        this.randomSeed = null;
        this.renderingBlendMode = null;
        this.renderingBubbleOrientation = null;
        this.renderingBubbleTexture = null;
        this.renderingBubbleTextureLayer = null;
        this.renderingEnvironmentMap = null;
        this.renderingReflectionConvergence = null;
        this.renderingReflectionStrength = null;
        this.universeSize = null;
        this.view = view;
        this.zoom = null;
    }

    /**
     * Creates options for `CreateFoamOptions` with positional values.
     */
    public CreateFoamOptions(Long view, Vector2 producerProducerPoint, Double producerProducerXSize, Double producerProducerYSize, Double producerProducerOrientation, Boolean producerZoomProducerPoint, Double producerProductionRate, Double bubblesSize, Double bubblesSizeVariance, Double bubblesLifespan, Double bubblesGrowthSpeed, Double bubblesStrength, Double physicsInitialSpeed, Double physicsInitialDirection, Double physicsWindSpeed, Double physicsWindDirection, Double physicsTurbulence, Double physicsWobbleAmount, Double physicsRepulsion, Double physicsPopVelocity, Double physicsViscosity, Double physicsStickiness) {
        this.bubblesGrowthSpeed = bubblesGrowthSpeed;
        this.bubblesLifespan = bubblesLifespan;
        this.bubblesSize = bubblesSize;
        this.bubblesSizeVariance = bubblesSizeVariance;
        this.bubblesStrength = bubblesStrength;
        this.flowMapFlowMap = null;
        this.flowMapFlowMapFits = null;
        this.flowMapFlowMapSteepness = null;
        this.flowMapSimulationQuality = null;
        this.physicsInitialDirection = physicsInitialDirection;
        this.physicsInitialSpeed = physicsInitialSpeed;
        this.physicsPopVelocity = physicsPopVelocity;
        this.physicsRepulsion = physicsRepulsion;
        this.physicsStickiness = physicsStickiness;
        this.physicsTurbulence = physicsTurbulence;
        this.physicsViscosity = physicsViscosity;
        this.physicsWindDirection = physicsWindDirection;
        this.physicsWindSpeed = physicsWindSpeed;
        this.physicsWobbleAmount = physicsWobbleAmount;
        this.producerProducerOrientation = producerProducerOrientation;
        this.producerProducerPoint = producerProducerPoint;
        this.producerProducerXSize = producerProducerXSize;
        this.producerProducerYSize = producerProducerYSize;
        this.producerProductionRate = producerProductionRate;
        this.producerZoomProducerPoint = producerZoomProducerPoint;
        this.randomSeed = null;
        this.renderingBlendMode = null;
        this.renderingBubbleOrientation = null;
        this.renderingBubbleTexture = null;
        this.renderingBubbleTextureLayer = null;
        this.renderingEnvironmentMap = null;
        this.renderingReflectionConvergence = null;
        this.renderingReflectionStrength = null;
        this.universeSize = null;
        this.view = view;
        this.zoom = null;
    }

    /**
     * Creates options for `CreateFoamOptions` with positional values.
     */
    public CreateFoamOptions(Long view, Vector2 producerProducerPoint, Double producerProducerXSize, Double producerProducerYSize, Double producerProducerOrientation, Boolean producerZoomProducerPoint, Double producerProductionRate, Double bubblesSize, Double bubblesSizeVariance, Double bubblesLifespan, Double bubblesGrowthSpeed, Double bubblesStrength, Double physicsInitialSpeed, Double physicsInitialDirection, Double physicsWindSpeed, Double physicsWindDirection, Double physicsTurbulence, Double physicsWobbleAmount, Double physicsRepulsion, Double physicsPopVelocity, Double physicsViscosity, Double physicsStickiness, Double zoom) {
        this.bubblesGrowthSpeed = bubblesGrowthSpeed;
        this.bubblesLifespan = bubblesLifespan;
        this.bubblesSize = bubblesSize;
        this.bubblesSizeVariance = bubblesSizeVariance;
        this.bubblesStrength = bubblesStrength;
        this.flowMapFlowMap = null;
        this.flowMapFlowMapFits = null;
        this.flowMapFlowMapSteepness = null;
        this.flowMapSimulationQuality = null;
        this.physicsInitialDirection = physicsInitialDirection;
        this.physicsInitialSpeed = physicsInitialSpeed;
        this.physicsPopVelocity = physicsPopVelocity;
        this.physicsRepulsion = physicsRepulsion;
        this.physicsStickiness = physicsStickiness;
        this.physicsTurbulence = physicsTurbulence;
        this.physicsViscosity = physicsViscosity;
        this.physicsWindDirection = physicsWindDirection;
        this.physicsWindSpeed = physicsWindSpeed;
        this.physicsWobbleAmount = physicsWobbleAmount;
        this.producerProducerOrientation = producerProducerOrientation;
        this.producerProducerPoint = producerProducerPoint;
        this.producerProducerXSize = producerProducerXSize;
        this.producerProducerYSize = producerProducerYSize;
        this.producerProductionRate = producerProductionRate;
        this.producerZoomProducerPoint = producerZoomProducerPoint;
        this.randomSeed = null;
        this.renderingBlendMode = null;
        this.renderingBubbleOrientation = null;
        this.renderingBubbleTexture = null;
        this.renderingBubbleTextureLayer = null;
        this.renderingEnvironmentMap = null;
        this.renderingReflectionConvergence = null;
        this.renderingReflectionStrength = null;
        this.universeSize = null;
        this.view = view;
        this.zoom = zoom;
    }

    /**
     * Creates options for `CreateFoamOptions` with positional values.
     */
    public CreateFoamOptions(Long view, Vector2 producerProducerPoint, Double producerProducerXSize, Double producerProducerYSize, Double producerProducerOrientation, Boolean producerZoomProducerPoint, Double producerProductionRate, Double bubblesSize, Double bubblesSizeVariance, Double bubblesLifespan, Double bubblesGrowthSpeed, Double bubblesStrength, Double physicsInitialSpeed, Double physicsInitialDirection, Double physicsWindSpeed, Double physicsWindDirection, Double physicsTurbulence, Double physicsWobbleAmount, Double physicsRepulsion, Double physicsPopVelocity, Double physicsViscosity, Double physicsStickiness, Double zoom, Double universeSize) {
        this.bubblesGrowthSpeed = bubblesGrowthSpeed;
        this.bubblesLifespan = bubblesLifespan;
        this.bubblesSize = bubblesSize;
        this.bubblesSizeVariance = bubblesSizeVariance;
        this.bubblesStrength = bubblesStrength;
        this.flowMapFlowMap = null;
        this.flowMapFlowMapFits = null;
        this.flowMapFlowMapSteepness = null;
        this.flowMapSimulationQuality = null;
        this.physicsInitialDirection = physicsInitialDirection;
        this.physicsInitialSpeed = physicsInitialSpeed;
        this.physicsPopVelocity = physicsPopVelocity;
        this.physicsRepulsion = physicsRepulsion;
        this.physicsStickiness = physicsStickiness;
        this.physicsTurbulence = physicsTurbulence;
        this.physicsViscosity = physicsViscosity;
        this.physicsWindDirection = physicsWindDirection;
        this.physicsWindSpeed = physicsWindSpeed;
        this.physicsWobbleAmount = physicsWobbleAmount;
        this.producerProducerOrientation = producerProducerOrientation;
        this.producerProducerPoint = producerProducerPoint;
        this.producerProducerXSize = producerProducerXSize;
        this.producerProducerYSize = producerProducerYSize;
        this.producerProductionRate = producerProductionRate;
        this.producerZoomProducerPoint = producerZoomProducerPoint;
        this.randomSeed = null;
        this.renderingBlendMode = null;
        this.renderingBubbleOrientation = null;
        this.renderingBubbleTexture = null;
        this.renderingBubbleTextureLayer = null;
        this.renderingEnvironmentMap = null;
        this.renderingReflectionConvergence = null;
        this.renderingReflectionStrength = null;
        this.universeSize = universeSize;
        this.view = view;
        this.zoom = zoom;
    }

    /**
     * Creates options for `CreateFoamOptions` with positional values.
     */
    public CreateFoamOptions(Long view, Vector2 producerProducerPoint, Double producerProducerXSize, Double producerProducerYSize, Double producerProducerOrientation, Boolean producerZoomProducerPoint, Double producerProductionRate, Double bubblesSize, Double bubblesSizeVariance, Double bubblesLifespan, Double bubblesGrowthSpeed, Double bubblesStrength, Double physicsInitialSpeed, Double physicsInitialDirection, Double physicsWindSpeed, Double physicsWindDirection, Double physicsTurbulence, Double physicsWobbleAmount, Double physicsRepulsion, Double physicsPopVelocity, Double physicsViscosity, Double physicsStickiness, Double zoom, Double universeSize, Long renderingBlendMode) {
        this.bubblesGrowthSpeed = bubblesGrowthSpeed;
        this.bubblesLifespan = bubblesLifespan;
        this.bubblesSize = bubblesSize;
        this.bubblesSizeVariance = bubblesSizeVariance;
        this.bubblesStrength = bubblesStrength;
        this.flowMapFlowMap = null;
        this.flowMapFlowMapFits = null;
        this.flowMapFlowMapSteepness = null;
        this.flowMapSimulationQuality = null;
        this.physicsInitialDirection = physicsInitialDirection;
        this.physicsInitialSpeed = physicsInitialSpeed;
        this.physicsPopVelocity = physicsPopVelocity;
        this.physicsRepulsion = physicsRepulsion;
        this.physicsStickiness = physicsStickiness;
        this.physicsTurbulence = physicsTurbulence;
        this.physicsViscosity = physicsViscosity;
        this.physicsWindDirection = physicsWindDirection;
        this.physicsWindSpeed = physicsWindSpeed;
        this.physicsWobbleAmount = physicsWobbleAmount;
        this.producerProducerOrientation = producerProducerOrientation;
        this.producerProducerPoint = producerProducerPoint;
        this.producerProducerXSize = producerProducerXSize;
        this.producerProducerYSize = producerProducerYSize;
        this.producerProductionRate = producerProductionRate;
        this.producerZoomProducerPoint = producerZoomProducerPoint;
        this.randomSeed = null;
        this.renderingBlendMode = renderingBlendMode;
        this.renderingBubbleOrientation = null;
        this.renderingBubbleTexture = null;
        this.renderingBubbleTextureLayer = null;
        this.renderingEnvironmentMap = null;
        this.renderingReflectionConvergence = null;
        this.renderingReflectionStrength = null;
        this.universeSize = universeSize;
        this.view = view;
        this.zoom = zoom;
    }

    /**
     * Creates options for `CreateFoamOptions` with positional values.
     */
    public CreateFoamOptions(Long view, Vector2 producerProducerPoint, Double producerProducerXSize, Double producerProducerYSize, Double producerProducerOrientation, Boolean producerZoomProducerPoint, Double producerProductionRate, Double bubblesSize, Double bubblesSizeVariance, Double bubblesLifespan, Double bubblesGrowthSpeed, Double bubblesStrength, Double physicsInitialSpeed, Double physicsInitialDirection, Double physicsWindSpeed, Double physicsWindDirection, Double physicsTurbulence, Double physicsWobbleAmount, Double physicsRepulsion, Double physicsPopVelocity, Double physicsViscosity, Double physicsStickiness, Double zoom, Double universeSize, Long renderingBlendMode, Long renderingBubbleTexture) {
        this.bubblesGrowthSpeed = bubblesGrowthSpeed;
        this.bubblesLifespan = bubblesLifespan;
        this.bubblesSize = bubblesSize;
        this.bubblesSizeVariance = bubblesSizeVariance;
        this.bubblesStrength = bubblesStrength;
        this.flowMapFlowMap = null;
        this.flowMapFlowMapFits = null;
        this.flowMapFlowMapSteepness = null;
        this.flowMapSimulationQuality = null;
        this.physicsInitialDirection = physicsInitialDirection;
        this.physicsInitialSpeed = physicsInitialSpeed;
        this.physicsPopVelocity = physicsPopVelocity;
        this.physicsRepulsion = physicsRepulsion;
        this.physicsStickiness = physicsStickiness;
        this.physicsTurbulence = physicsTurbulence;
        this.physicsViscosity = physicsViscosity;
        this.physicsWindDirection = physicsWindDirection;
        this.physicsWindSpeed = physicsWindSpeed;
        this.physicsWobbleAmount = physicsWobbleAmount;
        this.producerProducerOrientation = producerProducerOrientation;
        this.producerProducerPoint = producerProducerPoint;
        this.producerProducerXSize = producerProducerXSize;
        this.producerProducerYSize = producerProducerYSize;
        this.producerProductionRate = producerProductionRate;
        this.producerZoomProducerPoint = producerZoomProducerPoint;
        this.randomSeed = null;
        this.renderingBlendMode = renderingBlendMode;
        this.renderingBubbleOrientation = null;
        this.renderingBubbleTexture = renderingBubbleTexture;
        this.renderingBubbleTextureLayer = null;
        this.renderingEnvironmentMap = null;
        this.renderingReflectionConvergence = null;
        this.renderingReflectionStrength = null;
        this.universeSize = universeSize;
        this.view = view;
        this.zoom = zoom;
    }

    /**
     * Creates options for `CreateFoamOptions` with positional values.
     */
    public CreateFoamOptions(Long view, Vector2 producerProducerPoint, Double producerProducerXSize, Double producerProducerYSize, Double producerProducerOrientation, Boolean producerZoomProducerPoint, Double producerProductionRate, Double bubblesSize, Double bubblesSizeVariance, Double bubblesLifespan, Double bubblesGrowthSpeed, Double bubblesStrength, Double physicsInitialSpeed, Double physicsInitialDirection, Double physicsWindSpeed, Double physicsWindDirection, Double physicsTurbulence, Double physicsWobbleAmount, Double physicsRepulsion, Double physicsPopVelocity, Double physicsViscosity, Double physicsStickiness, Double zoom, Double universeSize, Long renderingBlendMode, Long renderingBubbleTexture, Integer renderingBubbleTextureLayer) {
        this.bubblesGrowthSpeed = bubblesGrowthSpeed;
        this.bubblesLifespan = bubblesLifespan;
        this.bubblesSize = bubblesSize;
        this.bubblesSizeVariance = bubblesSizeVariance;
        this.bubblesStrength = bubblesStrength;
        this.flowMapFlowMap = null;
        this.flowMapFlowMapFits = null;
        this.flowMapFlowMapSteepness = null;
        this.flowMapSimulationQuality = null;
        this.physicsInitialDirection = physicsInitialDirection;
        this.physicsInitialSpeed = physicsInitialSpeed;
        this.physicsPopVelocity = physicsPopVelocity;
        this.physicsRepulsion = physicsRepulsion;
        this.physicsStickiness = physicsStickiness;
        this.physicsTurbulence = physicsTurbulence;
        this.physicsViscosity = physicsViscosity;
        this.physicsWindDirection = physicsWindDirection;
        this.physicsWindSpeed = physicsWindSpeed;
        this.physicsWobbleAmount = physicsWobbleAmount;
        this.producerProducerOrientation = producerProducerOrientation;
        this.producerProducerPoint = producerProducerPoint;
        this.producerProducerXSize = producerProducerXSize;
        this.producerProducerYSize = producerProducerYSize;
        this.producerProductionRate = producerProductionRate;
        this.producerZoomProducerPoint = producerZoomProducerPoint;
        this.randomSeed = null;
        this.renderingBlendMode = renderingBlendMode;
        this.renderingBubbleOrientation = null;
        this.renderingBubbleTexture = renderingBubbleTexture;
        this.renderingBubbleTextureLayer = renderingBubbleTextureLayer;
        this.renderingEnvironmentMap = null;
        this.renderingReflectionConvergence = null;
        this.renderingReflectionStrength = null;
        this.universeSize = universeSize;
        this.view = view;
        this.zoom = zoom;
    }

    /**
     * Creates options for `CreateFoamOptions` with positional values.
     */
    public CreateFoamOptions(Long view, Vector2 producerProducerPoint, Double producerProducerXSize, Double producerProducerYSize, Double producerProducerOrientation, Boolean producerZoomProducerPoint, Double producerProductionRate, Double bubblesSize, Double bubblesSizeVariance, Double bubblesLifespan, Double bubblesGrowthSpeed, Double bubblesStrength, Double physicsInitialSpeed, Double physicsInitialDirection, Double physicsWindSpeed, Double physicsWindDirection, Double physicsTurbulence, Double physicsWobbleAmount, Double physicsRepulsion, Double physicsPopVelocity, Double physicsViscosity, Double physicsStickiness, Double zoom, Double universeSize, Long renderingBlendMode, Long renderingBubbleTexture, Integer renderingBubbleTextureLayer, Long renderingBubbleOrientation) {
        this.bubblesGrowthSpeed = bubblesGrowthSpeed;
        this.bubblesLifespan = bubblesLifespan;
        this.bubblesSize = bubblesSize;
        this.bubblesSizeVariance = bubblesSizeVariance;
        this.bubblesStrength = bubblesStrength;
        this.flowMapFlowMap = null;
        this.flowMapFlowMapFits = null;
        this.flowMapFlowMapSteepness = null;
        this.flowMapSimulationQuality = null;
        this.physicsInitialDirection = physicsInitialDirection;
        this.physicsInitialSpeed = physicsInitialSpeed;
        this.physicsPopVelocity = physicsPopVelocity;
        this.physicsRepulsion = physicsRepulsion;
        this.physicsStickiness = physicsStickiness;
        this.physicsTurbulence = physicsTurbulence;
        this.physicsViscosity = physicsViscosity;
        this.physicsWindDirection = physicsWindDirection;
        this.physicsWindSpeed = physicsWindSpeed;
        this.physicsWobbleAmount = physicsWobbleAmount;
        this.producerProducerOrientation = producerProducerOrientation;
        this.producerProducerPoint = producerProducerPoint;
        this.producerProducerXSize = producerProducerXSize;
        this.producerProducerYSize = producerProducerYSize;
        this.producerProductionRate = producerProductionRate;
        this.producerZoomProducerPoint = producerZoomProducerPoint;
        this.randomSeed = null;
        this.renderingBlendMode = renderingBlendMode;
        this.renderingBubbleOrientation = renderingBubbleOrientation;
        this.renderingBubbleTexture = renderingBubbleTexture;
        this.renderingBubbleTextureLayer = renderingBubbleTextureLayer;
        this.renderingEnvironmentMap = null;
        this.renderingReflectionConvergence = null;
        this.renderingReflectionStrength = null;
        this.universeSize = universeSize;
        this.view = view;
        this.zoom = zoom;
    }

    /**
     * Creates options for `CreateFoamOptions` with positional values.
     */
    public CreateFoamOptions(Long view, Vector2 producerProducerPoint, Double producerProducerXSize, Double producerProducerYSize, Double producerProducerOrientation, Boolean producerZoomProducerPoint, Double producerProductionRate, Double bubblesSize, Double bubblesSizeVariance, Double bubblesLifespan, Double bubblesGrowthSpeed, Double bubblesStrength, Double physicsInitialSpeed, Double physicsInitialDirection, Double physicsWindSpeed, Double physicsWindDirection, Double physicsTurbulence, Double physicsWobbleAmount, Double physicsRepulsion, Double physicsPopVelocity, Double physicsViscosity, Double physicsStickiness, Double zoom, Double universeSize, Long renderingBlendMode, Long renderingBubbleTexture, Integer renderingBubbleTextureLayer, Long renderingBubbleOrientation, Integer renderingEnvironmentMap) {
        this.bubblesGrowthSpeed = bubblesGrowthSpeed;
        this.bubblesLifespan = bubblesLifespan;
        this.bubblesSize = bubblesSize;
        this.bubblesSizeVariance = bubblesSizeVariance;
        this.bubblesStrength = bubblesStrength;
        this.flowMapFlowMap = null;
        this.flowMapFlowMapFits = null;
        this.flowMapFlowMapSteepness = null;
        this.flowMapSimulationQuality = null;
        this.physicsInitialDirection = physicsInitialDirection;
        this.physicsInitialSpeed = physicsInitialSpeed;
        this.physicsPopVelocity = physicsPopVelocity;
        this.physicsRepulsion = physicsRepulsion;
        this.physicsStickiness = physicsStickiness;
        this.physicsTurbulence = physicsTurbulence;
        this.physicsViscosity = physicsViscosity;
        this.physicsWindDirection = physicsWindDirection;
        this.physicsWindSpeed = physicsWindSpeed;
        this.physicsWobbleAmount = physicsWobbleAmount;
        this.producerProducerOrientation = producerProducerOrientation;
        this.producerProducerPoint = producerProducerPoint;
        this.producerProducerXSize = producerProducerXSize;
        this.producerProducerYSize = producerProducerYSize;
        this.producerProductionRate = producerProductionRate;
        this.producerZoomProducerPoint = producerZoomProducerPoint;
        this.randomSeed = null;
        this.renderingBlendMode = renderingBlendMode;
        this.renderingBubbleOrientation = renderingBubbleOrientation;
        this.renderingBubbleTexture = renderingBubbleTexture;
        this.renderingBubbleTextureLayer = renderingBubbleTextureLayer;
        this.renderingEnvironmentMap = renderingEnvironmentMap;
        this.renderingReflectionConvergence = null;
        this.renderingReflectionStrength = null;
        this.universeSize = universeSize;
        this.view = view;
        this.zoom = zoom;
    }

    /**
     * Creates options for `CreateFoamOptions` with positional values.
     */
    public CreateFoamOptions(Long view, Vector2 producerProducerPoint, Double producerProducerXSize, Double producerProducerYSize, Double producerProducerOrientation, Boolean producerZoomProducerPoint, Double producerProductionRate, Double bubblesSize, Double bubblesSizeVariance, Double bubblesLifespan, Double bubblesGrowthSpeed, Double bubblesStrength, Double physicsInitialSpeed, Double physicsInitialDirection, Double physicsWindSpeed, Double physicsWindDirection, Double physicsTurbulence, Double physicsWobbleAmount, Double physicsRepulsion, Double physicsPopVelocity, Double physicsViscosity, Double physicsStickiness, Double zoom, Double universeSize, Long renderingBlendMode, Long renderingBubbleTexture, Integer renderingBubbleTextureLayer, Long renderingBubbleOrientation, Integer renderingEnvironmentMap, Double renderingReflectionStrength) {
        this.bubblesGrowthSpeed = bubblesGrowthSpeed;
        this.bubblesLifespan = bubblesLifespan;
        this.bubblesSize = bubblesSize;
        this.bubblesSizeVariance = bubblesSizeVariance;
        this.bubblesStrength = bubblesStrength;
        this.flowMapFlowMap = null;
        this.flowMapFlowMapFits = null;
        this.flowMapFlowMapSteepness = null;
        this.flowMapSimulationQuality = null;
        this.physicsInitialDirection = physicsInitialDirection;
        this.physicsInitialSpeed = physicsInitialSpeed;
        this.physicsPopVelocity = physicsPopVelocity;
        this.physicsRepulsion = physicsRepulsion;
        this.physicsStickiness = physicsStickiness;
        this.physicsTurbulence = physicsTurbulence;
        this.physicsViscosity = physicsViscosity;
        this.physicsWindDirection = physicsWindDirection;
        this.physicsWindSpeed = physicsWindSpeed;
        this.physicsWobbleAmount = physicsWobbleAmount;
        this.producerProducerOrientation = producerProducerOrientation;
        this.producerProducerPoint = producerProducerPoint;
        this.producerProducerXSize = producerProducerXSize;
        this.producerProducerYSize = producerProducerYSize;
        this.producerProductionRate = producerProductionRate;
        this.producerZoomProducerPoint = producerZoomProducerPoint;
        this.randomSeed = null;
        this.renderingBlendMode = renderingBlendMode;
        this.renderingBubbleOrientation = renderingBubbleOrientation;
        this.renderingBubbleTexture = renderingBubbleTexture;
        this.renderingBubbleTextureLayer = renderingBubbleTextureLayer;
        this.renderingEnvironmentMap = renderingEnvironmentMap;
        this.renderingReflectionConvergence = null;
        this.renderingReflectionStrength = renderingReflectionStrength;
        this.universeSize = universeSize;
        this.view = view;
        this.zoom = zoom;
    }

    /**
     * Creates options for `CreateFoamOptions` with positional values.
     */
    public CreateFoamOptions(Long view, Vector2 producerProducerPoint, Double producerProducerXSize, Double producerProducerYSize, Double producerProducerOrientation, Boolean producerZoomProducerPoint, Double producerProductionRate, Double bubblesSize, Double bubblesSizeVariance, Double bubblesLifespan, Double bubblesGrowthSpeed, Double bubblesStrength, Double physicsInitialSpeed, Double physicsInitialDirection, Double physicsWindSpeed, Double physicsWindDirection, Double physicsTurbulence, Double physicsWobbleAmount, Double physicsRepulsion, Double physicsPopVelocity, Double physicsViscosity, Double physicsStickiness, Double zoom, Double universeSize, Long renderingBlendMode, Long renderingBubbleTexture, Integer renderingBubbleTextureLayer, Long renderingBubbleOrientation, Integer renderingEnvironmentMap, Double renderingReflectionStrength, Double renderingReflectionConvergence) {
        this.bubblesGrowthSpeed = bubblesGrowthSpeed;
        this.bubblesLifespan = bubblesLifespan;
        this.bubblesSize = bubblesSize;
        this.bubblesSizeVariance = bubblesSizeVariance;
        this.bubblesStrength = bubblesStrength;
        this.flowMapFlowMap = null;
        this.flowMapFlowMapFits = null;
        this.flowMapFlowMapSteepness = null;
        this.flowMapSimulationQuality = null;
        this.physicsInitialDirection = physicsInitialDirection;
        this.physicsInitialSpeed = physicsInitialSpeed;
        this.physicsPopVelocity = physicsPopVelocity;
        this.physicsRepulsion = physicsRepulsion;
        this.physicsStickiness = physicsStickiness;
        this.physicsTurbulence = physicsTurbulence;
        this.physicsViscosity = physicsViscosity;
        this.physicsWindDirection = physicsWindDirection;
        this.physicsWindSpeed = physicsWindSpeed;
        this.physicsWobbleAmount = physicsWobbleAmount;
        this.producerProducerOrientation = producerProducerOrientation;
        this.producerProducerPoint = producerProducerPoint;
        this.producerProducerXSize = producerProducerXSize;
        this.producerProducerYSize = producerProducerYSize;
        this.producerProductionRate = producerProductionRate;
        this.producerZoomProducerPoint = producerZoomProducerPoint;
        this.randomSeed = null;
        this.renderingBlendMode = renderingBlendMode;
        this.renderingBubbleOrientation = renderingBubbleOrientation;
        this.renderingBubbleTexture = renderingBubbleTexture;
        this.renderingBubbleTextureLayer = renderingBubbleTextureLayer;
        this.renderingEnvironmentMap = renderingEnvironmentMap;
        this.renderingReflectionConvergence = renderingReflectionConvergence;
        this.renderingReflectionStrength = renderingReflectionStrength;
        this.universeSize = universeSize;
        this.view = view;
        this.zoom = zoom;
    }

    /**
     * Creates options for `CreateFoamOptions` with positional values.
     */
    public CreateFoamOptions(Long view, Vector2 producerProducerPoint, Double producerProducerXSize, Double producerProducerYSize, Double producerProducerOrientation, Boolean producerZoomProducerPoint, Double producerProductionRate, Double bubblesSize, Double bubblesSizeVariance, Double bubblesLifespan, Double bubblesGrowthSpeed, Double bubblesStrength, Double physicsInitialSpeed, Double physicsInitialDirection, Double physicsWindSpeed, Double physicsWindDirection, Double physicsTurbulence, Double physicsWobbleAmount, Double physicsRepulsion, Double physicsPopVelocity, Double physicsViscosity, Double physicsStickiness, Double zoom, Double universeSize, Long renderingBlendMode, Long renderingBubbleTexture, Integer renderingBubbleTextureLayer, Long renderingBubbleOrientation, Integer renderingEnvironmentMap, Double renderingReflectionStrength, Double renderingReflectionConvergence, Integer flowMapFlowMap) {
        this.bubblesGrowthSpeed = bubblesGrowthSpeed;
        this.bubblesLifespan = bubblesLifespan;
        this.bubblesSize = bubblesSize;
        this.bubblesSizeVariance = bubblesSizeVariance;
        this.bubblesStrength = bubblesStrength;
        this.flowMapFlowMap = flowMapFlowMap;
        this.flowMapFlowMapFits = null;
        this.flowMapFlowMapSteepness = null;
        this.flowMapSimulationQuality = null;
        this.physicsInitialDirection = physicsInitialDirection;
        this.physicsInitialSpeed = physicsInitialSpeed;
        this.physicsPopVelocity = physicsPopVelocity;
        this.physicsRepulsion = physicsRepulsion;
        this.physicsStickiness = physicsStickiness;
        this.physicsTurbulence = physicsTurbulence;
        this.physicsViscosity = physicsViscosity;
        this.physicsWindDirection = physicsWindDirection;
        this.physicsWindSpeed = physicsWindSpeed;
        this.physicsWobbleAmount = physicsWobbleAmount;
        this.producerProducerOrientation = producerProducerOrientation;
        this.producerProducerPoint = producerProducerPoint;
        this.producerProducerXSize = producerProducerXSize;
        this.producerProducerYSize = producerProducerYSize;
        this.producerProductionRate = producerProductionRate;
        this.producerZoomProducerPoint = producerZoomProducerPoint;
        this.randomSeed = null;
        this.renderingBlendMode = renderingBlendMode;
        this.renderingBubbleOrientation = renderingBubbleOrientation;
        this.renderingBubbleTexture = renderingBubbleTexture;
        this.renderingBubbleTextureLayer = renderingBubbleTextureLayer;
        this.renderingEnvironmentMap = renderingEnvironmentMap;
        this.renderingReflectionConvergence = renderingReflectionConvergence;
        this.renderingReflectionStrength = renderingReflectionStrength;
        this.universeSize = universeSize;
        this.view = view;
        this.zoom = zoom;
    }

    /**
     * Creates options for `CreateFoamOptions` with positional values.
     */
    public CreateFoamOptions(Long view, Vector2 producerProducerPoint, Double producerProducerXSize, Double producerProducerYSize, Double producerProducerOrientation, Boolean producerZoomProducerPoint, Double producerProductionRate, Double bubblesSize, Double bubblesSizeVariance, Double bubblesLifespan, Double bubblesGrowthSpeed, Double bubblesStrength, Double physicsInitialSpeed, Double physicsInitialDirection, Double physicsWindSpeed, Double physicsWindDirection, Double physicsTurbulence, Double physicsWobbleAmount, Double physicsRepulsion, Double physicsPopVelocity, Double physicsViscosity, Double physicsStickiness, Double zoom, Double universeSize, Long renderingBlendMode, Long renderingBubbleTexture, Integer renderingBubbleTextureLayer, Long renderingBubbleOrientation, Integer renderingEnvironmentMap, Double renderingReflectionStrength, Double renderingReflectionConvergence, Integer flowMapFlowMap, Double flowMapFlowMapSteepness) {
        this.bubblesGrowthSpeed = bubblesGrowthSpeed;
        this.bubblesLifespan = bubblesLifespan;
        this.bubblesSize = bubblesSize;
        this.bubblesSizeVariance = bubblesSizeVariance;
        this.bubblesStrength = bubblesStrength;
        this.flowMapFlowMap = flowMapFlowMap;
        this.flowMapFlowMapFits = null;
        this.flowMapFlowMapSteepness = flowMapFlowMapSteepness;
        this.flowMapSimulationQuality = null;
        this.physicsInitialDirection = physicsInitialDirection;
        this.physicsInitialSpeed = physicsInitialSpeed;
        this.physicsPopVelocity = physicsPopVelocity;
        this.physicsRepulsion = physicsRepulsion;
        this.physicsStickiness = physicsStickiness;
        this.physicsTurbulence = physicsTurbulence;
        this.physicsViscosity = physicsViscosity;
        this.physicsWindDirection = physicsWindDirection;
        this.physicsWindSpeed = physicsWindSpeed;
        this.physicsWobbleAmount = physicsWobbleAmount;
        this.producerProducerOrientation = producerProducerOrientation;
        this.producerProducerPoint = producerProducerPoint;
        this.producerProducerXSize = producerProducerXSize;
        this.producerProducerYSize = producerProducerYSize;
        this.producerProductionRate = producerProductionRate;
        this.producerZoomProducerPoint = producerZoomProducerPoint;
        this.randomSeed = null;
        this.renderingBlendMode = renderingBlendMode;
        this.renderingBubbleOrientation = renderingBubbleOrientation;
        this.renderingBubbleTexture = renderingBubbleTexture;
        this.renderingBubbleTextureLayer = renderingBubbleTextureLayer;
        this.renderingEnvironmentMap = renderingEnvironmentMap;
        this.renderingReflectionConvergence = renderingReflectionConvergence;
        this.renderingReflectionStrength = renderingReflectionStrength;
        this.universeSize = universeSize;
        this.view = view;
        this.zoom = zoom;
    }

    /**
     * Creates options for `CreateFoamOptions` with positional values.
     */
    public CreateFoamOptions(Long view, Vector2 producerProducerPoint, Double producerProducerXSize, Double producerProducerYSize, Double producerProducerOrientation, Boolean producerZoomProducerPoint, Double producerProductionRate, Double bubblesSize, Double bubblesSizeVariance, Double bubblesLifespan, Double bubblesGrowthSpeed, Double bubblesStrength, Double physicsInitialSpeed, Double physicsInitialDirection, Double physicsWindSpeed, Double physicsWindDirection, Double physicsTurbulence, Double physicsWobbleAmount, Double physicsRepulsion, Double physicsPopVelocity, Double physicsViscosity, Double physicsStickiness, Double zoom, Double universeSize, Long renderingBlendMode, Long renderingBubbleTexture, Integer renderingBubbleTextureLayer, Long renderingBubbleOrientation, Integer renderingEnvironmentMap, Double renderingReflectionStrength, Double renderingReflectionConvergence, Integer flowMapFlowMap, Double flowMapFlowMapSteepness, Long flowMapFlowMapFits) {
        this.bubblesGrowthSpeed = bubblesGrowthSpeed;
        this.bubblesLifespan = bubblesLifespan;
        this.bubblesSize = bubblesSize;
        this.bubblesSizeVariance = bubblesSizeVariance;
        this.bubblesStrength = bubblesStrength;
        this.flowMapFlowMap = flowMapFlowMap;
        this.flowMapFlowMapFits = flowMapFlowMapFits;
        this.flowMapFlowMapSteepness = flowMapFlowMapSteepness;
        this.flowMapSimulationQuality = null;
        this.physicsInitialDirection = physicsInitialDirection;
        this.physicsInitialSpeed = physicsInitialSpeed;
        this.physicsPopVelocity = physicsPopVelocity;
        this.physicsRepulsion = physicsRepulsion;
        this.physicsStickiness = physicsStickiness;
        this.physicsTurbulence = physicsTurbulence;
        this.physicsViscosity = physicsViscosity;
        this.physicsWindDirection = physicsWindDirection;
        this.physicsWindSpeed = physicsWindSpeed;
        this.physicsWobbleAmount = physicsWobbleAmount;
        this.producerProducerOrientation = producerProducerOrientation;
        this.producerProducerPoint = producerProducerPoint;
        this.producerProducerXSize = producerProducerXSize;
        this.producerProducerYSize = producerProducerYSize;
        this.producerProductionRate = producerProductionRate;
        this.producerZoomProducerPoint = producerZoomProducerPoint;
        this.randomSeed = null;
        this.renderingBlendMode = renderingBlendMode;
        this.renderingBubbleOrientation = renderingBubbleOrientation;
        this.renderingBubbleTexture = renderingBubbleTexture;
        this.renderingBubbleTextureLayer = renderingBubbleTextureLayer;
        this.renderingEnvironmentMap = renderingEnvironmentMap;
        this.renderingReflectionConvergence = renderingReflectionConvergence;
        this.renderingReflectionStrength = renderingReflectionStrength;
        this.universeSize = universeSize;
        this.view = view;
        this.zoom = zoom;
    }

    /**
     * Creates options for `CreateFoamOptions` with positional values.
     */
    public CreateFoamOptions(Long view, Vector2 producerProducerPoint, Double producerProducerXSize, Double producerProducerYSize, Double producerProducerOrientation, Boolean producerZoomProducerPoint, Double producerProductionRate, Double bubblesSize, Double bubblesSizeVariance, Double bubblesLifespan, Double bubblesGrowthSpeed, Double bubblesStrength, Double physicsInitialSpeed, Double physicsInitialDirection, Double physicsWindSpeed, Double physicsWindDirection, Double physicsTurbulence, Double physicsWobbleAmount, Double physicsRepulsion, Double physicsPopVelocity, Double physicsViscosity, Double physicsStickiness, Double zoom, Double universeSize, Long renderingBlendMode, Long renderingBubbleTexture, Integer renderingBubbleTextureLayer, Long renderingBubbleOrientation, Integer renderingEnvironmentMap, Double renderingReflectionStrength, Double renderingReflectionConvergence, Integer flowMapFlowMap, Double flowMapFlowMapSteepness, Long flowMapFlowMapFits, Long flowMapSimulationQuality) {
        this.bubblesGrowthSpeed = bubblesGrowthSpeed;
        this.bubblesLifespan = bubblesLifespan;
        this.bubblesSize = bubblesSize;
        this.bubblesSizeVariance = bubblesSizeVariance;
        this.bubblesStrength = bubblesStrength;
        this.flowMapFlowMap = flowMapFlowMap;
        this.flowMapFlowMapFits = flowMapFlowMapFits;
        this.flowMapFlowMapSteepness = flowMapFlowMapSteepness;
        this.flowMapSimulationQuality = flowMapSimulationQuality;
        this.physicsInitialDirection = physicsInitialDirection;
        this.physicsInitialSpeed = physicsInitialSpeed;
        this.physicsPopVelocity = physicsPopVelocity;
        this.physicsRepulsion = physicsRepulsion;
        this.physicsStickiness = physicsStickiness;
        this.physicsTurbulence = physicsTurbulence;
        this.physicsViscosity = physicsViscosity;
        this.physicsWindDirection = physicsWindDirection;
        this.physicsWindSpeed = physicsWindSpeed;
        this.physicsWobbleAmount = physicsWobbleAmount;
        this.producerProducerOrientation = producerProducerOrientation;
        this.producerProducerPoint = producerProducerPoint;
        this.producerProducerXSize = producerProducerXSize;
        this.producerProducerYSize = producerProducerYSize;
        this.producerProductionRate = producerProductionRate;
        this.producerZoomProducerPoint = producerZoomProducerPoint;
        this.randomSeed = null;
        this.renderingBlendMode = renderingBlendMode;
        this.renderingBubbleOrientation = renderingBubbleOrientation;
        this.renderingBubbleTexture = renderingBubbleTexture;
        this.renderingBubbleTextureLayer = renderingBubbleTextureLayer;
        this.renderingEnvironmentMap = renderingEnvironmentMap;
        this.renderingReflectionConvergence = renderingReflectionConvergence;
        this.renderingReflectionStrength = renderingReflectionStrength;
        this.universeSize = universeSize;
        this.view = view;
        this.zoom = zoom;
    }

    /**
     * Creates options for `CreateFoamOptions` with positional values.
     */
    public CreateFoamOptions(Long view, Vector2 producerProducerPoint, Double producerProducerXSize, Double producerProducerYSize, Double producerProducerOrientation, Boolean producerZoomProducerPoint, Double producerProductionRate, Double bubblesSize, Double bubblesSizeVariance, Double bubblesLifespan, Double bubblesGrowthSpeed, Double bubblesStrength, Double physicsInitialSpeed, Double physicsInitialDirection, Double physicsWindSpeed, Double physicsWindDirection, Double physicsTurbulence, Double physicsWobbleAmount, Double physicsRepulsion, Double physicsPopVelocity, Double physicsViscosity, Double physicsStickiness, Double zoom, Double universeSize, Long renderingBlendMode, Long renderingBubbleTexture, Integer renderingBubbleTextureLayer, Long renderingBubbleOrientation, Integer renderingEnvironmentMap, Double renderingReflectionStrength, Double renderingReflectionConvergence, Integer flowMapFlowMap, Double flowMapFlowMapSteepness, Long flowMapFlowMapFits, Long flowMapSimulationQuality, Double randomSeed) {
        this.bubblesGrowthSpeed = bubblesGrowthSpeed;
        this.bubblesLifespan = bubblesLifespan;
        this.bubblesSize = bubblesSize;
        this.bubblesSizeVariance = bubblesSizeVariance;
        this.bubblesStrength = bubblesStrength;
        this.flowMapFlowMap = flowMapFlowMap;
        this.flowMapFlowMapFits = flowMapFlowMapFits;
        this.flowMapFlowMapSteepness = flowMapFlowMapSteepness;
        this.flowMapSimulationQuality = flowMapSimulationQuality;
        this.physicsInitialDirection = physicsInitialDirection;
        this.physicsInitialSpeed = physicsInitialSpeed;
        this.physicsPopVelocity = physicsPopVelocity;
        this.physicsRepulsion = physicsRepulsion;
        this.physicsStickiness = physicsStickiness;
        this.physicsTurbulence = physicsTurbulence;
        this.physicsViscosity = physicsViscosity;
        this.physicsWindDirection = physicsWindDirection;
        this.physicsWindSpeed = physicsWindSpeed;
        this.physicsWobbleAmount = physicsWobbleAmount;
        this.producerProducerOrientation = producerProducerOrientation;
        this.producerProducerPoint = producerProducerPoint;
        this.producerProducerXSize = producerProducerXSize;
        this.producerProducerYSize = producerProducerYSize;
        this.producerProductionRate = producerProductionRate;
        this.producerZoomProducerPoint = producerZoomProducerPoint;
        this.randomSeed = randomSeed;
        this.renderingBlendMode = renderingBlendMode;
        this.renderingBubbleOrientation = renderingBubbleOrientation;
        this.renderingBubbleTexture = renderingBubbleTexture;
        this.renderingBubbleTextureLayer = renderingBubbleTextureLayer;
        this.renderingEnvironmentMap = renderingEnvironmentMap;
        this.renderingReflectionConvergence = renderingReflectionConvergence;
        this.renderingReflectionStrength = renderingReflectionStrength;
        this.universeSize = universeSize;
        this.view = view;
        this.zoom = zoom;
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
     * Builder for {@link CreateFoamOptions}.
     */
    public static final class Builder {
        private Double bubblesGrowthSpeed;
        private Double bubblesLifespan;
        private Double bubblesSize;
        private Double bubblesSizeVariance;
        private Double bubblesStrength;
        private Integer flowMapFlowMap;
        private Long flowMapFlowMapFits;
        private Double flowMapFlowMapSteepness;
        private Long flowMapSimulationQuality;
        private Double physicsInitialDirection;
        private Double physicsInitialSpeed;
        private Double physicsPopVelocity;
        private Double physicsRepulsion;
        private Double physicsStickiness;
        private Double physicsTurbulence;
        private Double physicsViscosity;
        private Double physicsWindDirection;
        private Double physicsWindSpeed;
        private Double physicsWobbleAmount;
        private Double producerProducerOrientation;
        private Vector2 producerProducerPoint;
        private Double producerProducerXSize;
        private Double producerProducerYSize;
        private Double producerProductionRate;
        private Boolean producerZoomProducerPoint;
        private Double randomSeed;
        private Long renderingBlendMode;
        private Long renderingBubbleOrientation;
        private Long renderingBubbleTexture;
        private Integer renderingBubbleTextureLayer;
        private Integer renderingEnvironmentMap;
        private Double renderingReflectionConvergence;
        private Double renderingReflectionStrength;
        private Double universeSize;
        private Long view;
        private Double zoom;

        /**
         * Bubble Growth Speed [range 0.0001..10].
         */
        public Builder bubblesGrowthSpeed(Double value) {
            this.bubblesGrowthSpeed = value;
            return this;
        }

        /**
         * Lifespan [range 1..30000].
         */
        public Builder bubblesLifespan(Double value) {
            this.bubblesLifespan = value;
            return this;
        }

        /**
         * Size [range 0..10].
         */
        public Builder bubblesSize(Double value) {
            this.bubblesSize = value;
            return this;
        }

        /**
         * Size Variance [range 0..1].
         */
        public Builder bubblesSizeVariance(Double value) {
            this.bubblesSizeVariance = value;
            return this;
        }

        /**
         * Strength [range 0..100].
         */
        public Builder bubblesStrength(Double value) {
            this.bubblesStrength = value;
            return this;
        }

        /**
         * Flow Map.
         */
        public Builder flowMapFlowMap(Integer value) {
            this.flowMapFlowMap = value;
            return this;
        }

        /**
         * Flow Map Fits (0: Background, 1: Universe).
         */
        public Builder flowMapFlowMapFits(Long value) {
            this.flowMapFlowMapFits = value;
            return this;
        }

        /**
         * Flow Map Steepness [range -100..100].
         */
        public Builder flowMapFlowMapSteepness(Double value) {
            this.flowMapFlowMapSteepness = value;
            return this;
        }

        /**
         * Simulation Quality (0: Normal, 1: High, 2: Intense).
         */
        public Builder flowMapSimulationQuality(Long value) {
            this.flowMapSimulationQuality = value;
            return this;
        }

        /**
         * Initial Direction.
         */
        public Builder physicsInitialDirection(Double value) {
            this.physicsInitialDirection = value;
            return this;
        }

        /**
         * Initial Speed [range -100..100].
         */
        public Builder physicsInitialSpeed(Double value) {
            this.physicsInitialSpeed = value;
            return this;
        }

        /**
         * Pop Velocity [range -100..100].
         */
        public Builder physicsPopVelocity(Double value) {
            this.physicsPopVelocity = value;
            return this;
        }

        /**
         * Repulsion [range 0..10].
         */
        public Builder physicsRepulsion(Double value) {
            this.physicsRepulsion = value;
            return this;
        }

        /**
         * Stickiness [range 0..1].
         */
        public Builder physicsStickiness(Double value) {
            this.physicsStickiness = value;
            return this;
        }

        /**
         * Turbulence [range 0..10].
         */
        public Builder physicsTurbulence(Double value) {
            this.physicsTurbulence = value;
            return this;
        }

        /**
         * Viscosity [range 0..1].
         */
        public Builder physicsViscosity(Double value) {
            this.physicsViscosity = value;
            return this;
        }

        /**
         * Wind Direction.
         */
        public Builder physicsWindDirection(Double value) {
            this.physicsWindDirection = value;
            return this;
        }

        /**
         * Wind Speed [range -100..100].
         */
        public Builder physicsWindSpeed(Double value) {
            this.physicsWindSpeed = value;
            return this;
        }

        /**
         * Wobble Amount [range 0..10].
         */
        public Builder physicsWobbleAmount(Double value) {
            this.physicsWobbleAmount = value;
            return this;
        }

        /**
         * Producer Orientation.
         */
        public Builder producerProducerOrientation(Double value) {
            this.producerProducerOrientation = value;
            return this;
        }

        /**
         * Producer Point.
         */
        public Builder producerProducerPoint(Vector2 value) {
            this.producerProducerPoint = value;
            return this;
        }

        /**
         * Producer X Size [range 0..2].
         */
        public Builder producerProducerXSize(Double value) {
            this.producerProducerXSize = value;
            return this;
        }

        /**
         * Producer Y Size [range 0..2].
         */
        public Builder producerProducerYSize(Double value) {
            this.producerProducerYSize = value;
            return this;
        }

        /**
         * Production Rate [range 0..50].
         */
        public Builder producerProductionRate(Double value) {
            this.producerProductionRate = value;
            return this;
        }

        /**
         * Zoom Producer Point.
         */
        public Builder producerZoomProducerPoint(Boolean value) {
            this.producerZoomProducerPoint = value;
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
         * Blend Mode (0: Transparent, 1: Solid Old on Top, 2: Solid New on Top).
         */
        public Builder renderingBlendMode(Long value) {
            this.renderingBlendMode = value;
            return this;
        }

        /**
         * Bubble Orientation (0: Fixed, 1: Physical Orientation, 2: Bubble Velocity).
         */
        public Builder renderingBubbleOrientation(Long value) {
            this.renderingBubbleOrientation = value;
            return this;
        }

        /**
         * Bubble Texture (0: Default Bubble, 1: Spit, 2: Bubblegum, 3: Dishwater, 4: Milky, 5: User Defined).
         */
        public Builder renderingBubbleTexture(Long value) {
            this.renderingBubbleTexture = value;
            return this;
        }

        /**
         * Bubble Texture Layer.
         */
        public Builder renderingBubbleTextureLayer(Integer value) {
            this.renderingBubbleTextureLayer = value;
            return this;
        }

        /**
         * Environment Map.
         */
        public Builder renderingEnvironmentMap(Integer value) {
            this.renderingEnvironmentMap = value;
            return this;
        }

        /**
         * Reflection Convergence [range 0..1].
         */
        public Builder renderingReflectionConvergence(Double value) {
            this.renderingReflectionConvergence = value;
            return this;
        }

        /**
         * Reflection Strength [range 0..1].
         */
        public Builder renderingReflectionStrength(Double value) {
            this.renderingReflectionStrength = value;
            return this;
        }

        /**
         * Universe Size [range 0.01..10].
         */
        public Builder universeSize(Double value) {
            this.universeSize = value;
            return this;
        }

        /**
         * View (0: Draft, 1: Draft + Flow Map, 2: Rendered).
         */
        public Builder view(Long value) {
            this.view = value;
            return this;
        }

        /**
         * Zoom [range 0.01..50].
         */
        public Builder zoom(Double value) {
            this.zoom = value;
            return this;
        }

        /**
         * Builds the options.
         *
         * @return the built options
         */
        public CreateFoamOptions build() {
            return new CreateFoamOptions(this);
        }
    }
}
