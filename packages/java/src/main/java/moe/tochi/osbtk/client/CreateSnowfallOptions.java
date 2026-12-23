package moe.tochi.osbtk.client;

import moe.tochi.osbtk.model.Color4;
import moe.tochi.osbtk.model.Vector2;
import java.util.List;
import java.util.Map;

/**
 * Request to create the `Snowfall` Simulation effect.
 */
public final class CreateSnowfallOptions {
    /**
     * Influence % [range 0..100].
     */
    public final Double backgroundIlluminationInfluence;
    /**
     * Spread Height [range 0..1000].
     */
    public final Double backgroundIlluminationSpreadHeight;
    /**
     * Spread Width [range 0..1000].
     */
    public final Double backgroundIlluminationSpreadWidth;
    /**
     * Color.
     */
    public final Color4 color;
    /**
     * Composite With Original.
     */
    public final Boolean compositeWithOriginal;
    /**
     * Embed Depth % [range 0..100].
     */
    public final Double extrasEmbedDepth;
    /**
     * Ground Level % [range 0..100].
     */
    public final Double extrasGroundLevel;
    /**
     * Offset.
     */
    public final Vector2 extrasOffset;
    /**
     * Random Seed [range 0..10000].
     */
    public final Double extrasRandomSeed;
    /**
     * Flakes [range 0..200000].
     */
    public final Double flakes;
    /**
     * Opacity [range 0..100].
     */
    public final Double opacity;
    /**
     * Scene Depth [range 0..20000].
     */
    public final Double sceneDepth;
    /**
     * Size [range 0..50].
     */
    public final Double size;
    /**
     * Variation % (Size) [range 0..100].
     */
    public final Double sizeVariation;
    /**
     * Speed [range 0..5000].
     */
    public final Double speed;
    /**
     * Variation % (Speed) [range 0..100].
     */
    public final Double speedVariation;
    /**
     * Spread [range 0..1000].
     */
    public final Double spread;
    /**
     * Transfer Mode (0: Composite, 1: Lighten).
     */
    public final Long transferMode;
    /**
     * Flake Flatness % [range 0..100].
     */
    public final Double wiggleFlakeFlatness;
    /**
     * Stochastic Wiggle.
     */
    public final Boolean wiggleStochasticWiggle;
    /**
     * Amount [range 0..100].
     */
    public final Double wiggleWiggleAmount;
    /**
     * Variation % (Amount) [range 0..100].
     */
    public final Double wiggleWiggleAmountVariation;
    /**
     * Frequency [range 0..20].
     */
    public final Double wiggleWiggleFrequency;
    /**
     * Variation % (Frequency) [range 0..100].
     */
    public final Double wiggleWiggleFrequencyVariation;
    /**
     * Wind [range -5000..5000].
     */
    public final Double wind;
    /**
     * Variation % (Wind) [range 0..100].
     */
    public final Double windVariation;

    private CreateSnowfallOptions(Builder builder) {
        this.backgroundIlluminationInfluence = builder.backgroundIlluminationInfluence;
        this.backgroundIlluminationSpreadHeight = builder.backgroundIlluminationSpreadHeight;
        this.backgroundIlluminationSpreadWidth = builder.backgroundIlluminationSpreadWidth;
        this.color = builder.color;
        this.compositeWithOriginal = builder.compositeWithOriginal;
        this.extrasEmbedDepth = builder.extrasEmbedDepth;
        this.extrasGroundLevel = builder.extrasGroundLevel;
        this.extrasOffset = builder.extrasOffset;
        this.extrasRandomSeed = builder.extrasRandomSeed;
        this.flakes = builder.flakes;
        this.opacity = builder.opacity;
        this.sceneDepth = builder.sceneDepth;
        this.size = builder.size;
        this.sizeVariation = builder.sizeVariation;
        this.speed = builder.speed;
        this.speedVariation = builder.speedVariation;
        this.spread = builder.spread;
        this.transferMode = builder.transferMode;
        this.wiggleFlakeFlatness = builder.wiggleFlakeFlatness;
        this.wiggleStochasticWiggle = builder.wiggleStochasticWiggle;
        this.wiggleWiggleAmount = builder.wiggleWiggleAmount;
        this.wiggleWiggleAmountVariation = builder.wiggleWiggleAmountVariation;
        this.wiggleWiggleFrequency = builder.wiggleWiggleFrequency;
        this.wiggleWiggleFrequencyVariation = builder.wiggleWiggleFrequencyVariation;
        this.wind = builder.wind;
        this.windVariation = builder.windVariation;
    }

    /**
     * Creates options for `CreateSnowfallOptions` with positional values.
     */
    public CreateSnowfallOptions() {
        this.backgroundIlluminationInfluence = null;
        this.backgroundIlluminationSpreadHeight = null;
        this.backgroundIlluminationSpreadWidth = null;
        this.color = null;
        this.compositeWithOriginal = null;
        this.extrasEmbedDepth = null;
        this.extrasGroundLevel = null;
        this.extrasOffset = null;
        this.extrasRandomSeed = null;
        this.flakes = null;
        this.opacity = null;
        this.sceneDepth = null;
        this.size = null;
        this.sizeVariation = null;
        this.speed = null;
        this.speedVariation = null;
        this.spread = null;
        this.transferMode = null;
        this.wiggleFlakeFlatness = null;
        this.wiggleStochasticWiggle = null;
        this.wiggleWiggleAmount = null;
        this.wiggleWiggleAmountVariation = null;
        this.wiggleWiggleFrequency = null;
        this.wiggleWiggleFrequencyVariation = null;
        this.wind = null;
        this.windVariation = null;
    }

    /**
     * Creates options for `CreateSnowfallOptions` with positional values.
     */
    public CreateSnowfallOptions(Double flakes) {
        this.backgroundIlluminationInfluence = null;
        this.backgroundIlluminationSpreadHeight = null;
        this.backgroundIlluminationSpreadWidth = null;
        this.color = null;
        this.compositeWithOriginal = null;
        this.extrasEmbedDepth = null;
        this.extrasGroundLevel = null;
        this.extrasOffset = null;
        this.extrasRandomSeed = null;
        this.flakes = flakes;
        this.opacity = null;
        this.sceneDepth = null;
        this.size = null;
        this.sizeVariation = null;
        this.speed = null;
        this.speedVariation = null;
        this.spread = null;
        this.transferMode = null;
        this.wiggleFlakeFlatness = null;
        this.wiggleStochasticWiggle = null;
        this.wiggleWiggleAmount = null;
        this.wiggleWiggleAmountVariation = null;
        this.wiggleWiggleFrequency = null;
        this.wiggleWiggleFrequencyVariation = null;
        this.wind = null;
        this.windVariation = null;
    }

    /**
     * Creates options for `CreateSnowfallOptions` with positional values.
     */
    public CreateSnowfallOptions(Double flakes, Double size) {
        this.backgroundIlluminationInfluence = null;
        this.backgroundIlluminationSpreadHeight = null;
        this.backgroundIlluminationSpreadWidth = null;
        this.color = null;
        this.compositeWithOriginal = null;
        this.extrasEmbedDepth = null;
        this.extrasGroundLevel = null;
        this.extrasOffset = null;
        this.extrasRandomSeed = null;
        this.flakes = flakes;
        this.opacity = null;
        this.sceneDepth = null;
        this.size = size;
        this.sizeVariation = null;
        this.speed = null;
        this.speedVariation = null;
        this.spread = null;
        this.transferMode = null;
        this.wiggleFlakeFlatness = null;
        this.wiggleStochasticWiggle = null;
        this.wiggleWiggleAmount = null;
        this.wiggleWiggleAmountVariation = null;
        this.wiggleWiggleFrequency = null;
        this.wiggleWiggleFrequencyVariation = null;
        this.wind = null;
        this.windVariation = null;
    }

    /**
     * Creates options for `CreateSnowfallOptions` with positional values.
     */
    public CreateSnowfallOptions(Double flakes, Double size, Double sizeVariation) {
        this.backgroundIlluminationInfluence = null;
        this.backgroundIlluminationSpreadHeight = null;
        this.backgroundIlluminationSpreadWidth = null;
        this.color = null;
        this.compositeWithOriginal = null;
        this.extrasEmbedDepth = null;
        this.extrasGroundLevel = null;
        this.extrasOffset = null;
        this.extrasRandomSeed = null;
        this.flakes = flakes;
        this.opacity = null;
        this.sceneDepth = null;
        this.size = size;
        this.sizeVariation = sizeVariation;
        this.speed = null;
        this.speedVariation = null;
        this.spread = null;
        this.transferMode = null;
        this.wiggleFlakeFlatness = null;
        this.wiggleStochasticWiggle = null;
        this.wiggleWiggleAmount = null;
        this.wiggleWiggleAmountVariation = null;
        this.wiggleWiggleFrequency = null;
        this.wiggleWiggleFrequencyVariation = null;
        this.wind = null;
        this.windVariation = null;
    }

    /**
     * Creates options for `CreateSnowfallOptions` with positional values.
     */
    public CreateSnowfallOptions(Double flakes, Double size, Double sizeVariation, Double sceneDepth) {
        this.backgroundIlluminationInfluence = null;
        this.backgroundIlluminationSpreadHeight = null;
        this.backgroundIlluminationSpreadWidth = null;
        this.color = null;
        this.compositeWithOriginal = null;
        this.extrasEmbedDepth = null;
        this.extrasGroundLevel = null;
        this.extrasOffset = null;
        this.extrasRandomSeed = null;
        this.flakes = flakes;
        this.opacity = null;
        this.sceneDepth = sceneDepth;
        this.size = size;
        this.sizeVariation = sizeVariation;
        this.speed = null;
        this.speedVariation = null;
        this.spread = null;
        this.transferMode = null;
        this.wiggleFlakeFlatness = null;
        this.wiggleStochasticWiggle = null;
        this.wiggleWiggleAmount = null;
        this.wiggleWiggleAmountVariation = null;
        this.wiggleWiggleFrequency = null;
        this.wiggleWiggleFrequencyVariation = null;
        this.wind = null;
        this.windVariation = null;
    }

    /**
     * Creates options for `CreateSnowfallOptions` with positional values.
     */
    public CreateSnowfallOptions(Double flakes, Double size, Double sizeVariation, Double sceneDepth, Double speed) {
        this.backgroundIlluminationInfluence = null;
        this.backgroundIlluminationSpreadHeight = null;
        this.backgroundIlluminationSpreadWidth = null;
        this.color = null;
        this.compositeWithOriginal = null;
        this.extrasEmbedDepth = null;
        this.extrasGroundLevel = null;
        this.extrasOffset = null;
        this.extrasRandomSeed = null;
        this.flakes = flakes;
        this.opacity = null;
        this.sceneDepth = sceneDepth;
        this.size = size;
        this.sizeVariation = sizeVariation;
        this.speed = speed;
        this.speedVariation = null;
        this.spread = null;
        this.transferMode = null;
        this.wiggleFlakeFlatness = null;
        this.wiggleStochasticWiggle = null;
        this.wiggleWiggleAmount = null;
        this.wiggleWiggleAmountVariation = null;
        this.wiggleWiggleFrequency = null;
        this.wiggleWiggleFrequencyVariation = null;
        this.wind = null;
        this.windVariation = null;
    }

    /**
     * Creates options for `CreateSnowfallOptions` with positional values.
     */
    public CreateSnowfallOptions(Double flakes, Double size, Double sizeVariation, Double sceneDepth, Double speed, Double speedVariation) {
        this.backgroundIlluminationInfluence = null;
        this.backgroundIlluminationSpreadHeight = null;
        this.backgroundIlluminationSpreadWidth = null;
        this.color = null;
        this.compositeWithOriginal = null;
        this.extrasEmbedDepth = null;
        this.extrasGroundLevel = null;
        this.extrasOffset = null;
        this.extrasRandomSeed = null;
        this.flakes = flakes;
        this.opacity = null;
        this.sceneDepth = sceneDepth;
        this.size = size;
        this.sizeVariation = sizeVariation;
        this.speed = speed;
        this.speedVariation = speedVariation;
        this.spread = null;
        this.transferMode = null;
        this.wiggleFlakeFlatness = null;
        this.wiggleStochasticWiggle = null;
        this.wiggleWiggleAmount = null;
        this.wiggleWiggleAmountVariation = null;
        this.wiggleWiggleFrequency = null;
        this.wiggleWiggleFrequencyVariation = null;
        this.wind = null;
        this.windVariation = null;
    }

    /**
     * Creates options for `CreateSnowfallOptions` with positional values.
     */
    public CreateSnowfallOptions(Double flakes, Double size, Double sizeVariation, Double sceneDepth, Double speed, Double speedVariation, Double wind) {
        this.backgroundIlluminationInfluence = null;
        this.backgroundIlluminationSpreadHeight = null;
        this.backgroundIlluminationSpreadWidth = null;
        this.color = null;
        this.compositeWithOriginal = null;
        this.extrasEmbedDepth = null;
        this.extrasGroundLevel = null;
        this.extrasOffset = null;
        this.extrasRandomSeed = null;
        this.flakes = flakes;
        this.opacity = null;
        this.sceneDepth = sceneDepth;
        this.size = size;
        this.sizeVariation = sizeVariation;
        this.speed = speed;
        this.speedVariation = speedVariation;
        this.spread = null;
        this.transferMode = null;
        this.wiggleFlakeFlatness = null;
        this.wiggleStochasticWiggle = null;
        this.wiggleWiggleAmount = null;
        this.wiggleWiggleAmountVariation = null;
        this.wiggleWiggleFrequency = null;
        this.wiggleWiggleFrequencyVariation = null;
        this.wind = wind;
        this.windVariation = null;
    }

    /**
     * Creates options for `CreateSnowfallOptions` with positional values.
     */
    public CreateSnowfallOptions(Double flakes, Double size, Double sizeVariation, Double sceneDepth, Double speed, Double speedVariation, Double wind, Double windVariation) {
        this.backgroundIlluminationInfluence = null;
        this.backgroundIlluminationSpreadHeight = null;
        this.backgroundIlluminationSpreadWidth = null;
        this.color = null;
        this.compositeWithOriginal = null;
        this.extrasEmbedDepth = null;
        this.extrasGroundLevel = null;
        this.extrasOffset = null;
        this.extrasRandomSeed = null;
        this.flakes = flakes;
        this.opacity = null;
        this.sceneDepth = sceneDepth;
        this.size = size;
        this.sizeVariation = sizeVariation;
        this.speed = speed;
        this.speedVariation = speedVariation;
        this.spread = null;
        this.transferMode = null;
        this.wiggleFlakeFlatness = null;
        this.wiggleStochasticWiggle = null;
        this.wiggleWiggleAmount = null;
        this.wiggleWiggleAmountVariation = null;
        this.wiggleWiggleFrequency = null;
        this.wiggleWiggleFrequencyVariation = null;
        this.wind = wind;
        this.windVariation = windVariation;
    }

    /**
     * Creates options for `CreateSnowfallOptions` with positional values.
     */
    public CreateSnowfallOptions(Double flakes, Double size, Double sizeVariation, Double sceneDepth, Double speed, Double speedVariation, Double wind, Double windVariation, Double spread) {
        this.backgroundIlluminationInfluence = null;
        this.backgroundIlluminationSpreadHeight = null;
        this.backgroundIlluminationSpreadWidth = null;
        this.color = null;
        this.compositeWithOriginal = null;
        this.extrasEmbedDepth = null;
        this.extrasGroundLevel = null;
        this.extrasOffset = null;
        this.extrasRandomSeed = null;
        this.flakes = flakes;
        this.opacity = null;
        this.sceneDepth = sceneDepth;
        this.size = size;
        this.sizeVariation = sizeVariation;
        this.speed = speed;
        this.speedVariation = speedVariation;
        this.spread = spread;
        this.transferMode = null;
        this.wiggleFlakeFlatness = null;
        this.wiggleStochasticWiggle = null;
        this.wiggleWiggleAmount = null;
        this.wiggleWiggleAmountVariation = null;
        this.wiggleWiggleFrequency = null;
        this.wiggleWiggleFrequencyVariation = null;
        this.wind = wind;
        this.windVariation = windVariation;
    }

    /**
     * Creates options for `CreateSnowfallOptions` with positional values.
     */
    public CreateSnowfallOptions(Double flakes, Double size, Double sizeVariation, Double sceneDepth, Double speed, Double speedVariation, Double wind, Double windVariation, Double spread, Double wiggleWiggleAmount) {
        this.backgroundIlluminationInfluence = null;
        this.backgroundIlluminationSpreadHeight = null;
        this.backgroundIlluminationSpreadWidth = null;
        this.color = null;
        this.compositeWithOriginal = null;
        this.extrasEmbedDepth = null;
        this.extrasGroundLevel = null;
        this.extrasOffset = null;
        this.extrasRandomSeed = null;
        this.flakes = flakes;
        this.opacity = null;
        this.sceneDepth = sceneDepth;
        this.size = size;
        this.sizeVariation = sizeVariation;
        this.speed = speed;
        this.speedVariation = speedVariation;
        this.spread = spread;
        this.transferMode = null;
        this.wiggleFlakeFlatness = null;
        this.wiggleStochasticWiggle = null;
        this.wiggleWiggleAmount = wiggleWiggleAmount;
        this.wiggleWiggleAmountVariation = null;
        this.wiggleWiggleFrequency = null;
        this.wiggleWiggleFrequencyVariation = null;
        this.wind = wind;
        this.windVariation = windVariation;
    }

    /**
     * Creates options for `CreateSnowfallOptions` with positional values.
     */
    public CreateSnowfallOptions(Double flakes, Double size, Double sizeVariation, Double sceneDepth, Double speed, Double speedVariation, Double wind, Double windVariation, Double spread, Double wiggleWiggleAmount, Double wiggleWiggleAmountVariation) {
        this.backgroundIlluminationInfluence = null;
        this.backgroundIlluminationSpreadHeight = null;
        this.backgroundIlluminationSpreadWidth = null;
        this.color = null;
        this.compositeWithOriginal = null;
        this.extrasEmbedDepth = null;
        this.extrasGroundLevel = null;
        this.extrasOffset = null;
        this.extrasRandomSeed = null;
        this.flakes = flakes;
        this.opacity = null;
        this.sceneDepth = sceneDepth;
        this.size = size;
        this.sizeVariation = sizeVariation;
        this.speed = speed;
        this.speedVariation = speedVariation;
        this.spread = spread;
        this.transferMode = null;
        this.wiggleFlakeFlatness = null;
        this.wiggleStochasticWiggle = null;
        this.wiggleWiggleAmount = wiggleWiggleAmount;
        this.wiggleWiggleAmountVariation = wiggleWiggleAmountVariation;
        this.wiggleWiggleFrequency = null;
        this.wiggleWiggleFrequencyVariation = null;
        this.wind = wind;
        this.windVariation = windVariation;
    }

    /**
     * Creates options for `CreateSnowfallOptions` with positional values.
     */
    public CreateSnowfallOptions(Double flakes, Double size, Double sizeVariation, Double sceneDepth, Double speed, Double speedVariation, Double wind, Double windVariation, Double spread, Double wiggleWiggleAmount, Double wiggleWiggleAmountVariation, Double wiggleWiggleFrequency) {
        this.backgroundIlluminationInfluence = null;
        this.backgroundIlluminationSpreadHeight = null;
        this.backgroundIlluminationSpreadWidth = null;
        this.color = null;
        this.compositeWithOriginal = null;
        this.extrasEmbedDepth = null;
        this.extrasGroundLevel = null;
        this.extrasOffset = null;
        this.extrasRandomSeed = null;
        this.flakes = flakes;
        this.opacity = null;
        this.sceneDepth = sceneDepth;
        this.size = size;
        this.sizeVariation = sizeVariation;
        this.speed = speed;
        this.speedVariation = speedVariation;
        this.spread = spread;
        this.transferMode = null;
        this.wiggleFlakeFlatness = null;
        this.wiggleStochasticWiggle = null;
        this.wiggleWiggleAmount = wiggleWiggleAmount;
        this.wiggleWiggleAmountVariation = wiggleWiggleAmountVariation;
        this.wiggleWiggleFrequency = wiggleWiggleFrequency;
        this.wiggleWiggleFrequencyVariation = null;
        this.wind = wind;
        this.windVariation = windVariation;
    }

    /**
     * Creates options for `CreateSnowfallOptions` with positional values.
     */
    public CreateSnowfallOptions(Double flakes, Double size, Double sizeVariation, Double sceneDepth, Double speed, Double speedVariation, Double wind, Double windVariation, Double spread, Double wiggleWiggleAmount, Double wiggleWiggleAmountVariation, Double wiggleWiggleFrequency, Double wiggleWiggleFrequencyVariation) {
        this.backgroundIlluminationInfluence = null;
        this.backgroundIlluminationSpreadHeight = null;
        this.backgroundIlluminationSpreadWidth = null;
        this.color = null;
        this.compositeWithOriginal = null;
        this.extrasEmbedDepth = null;
        this.extrasGroundLevel = null;
        this.extrasOffset = null;
        this.extrasRandomSeed = null;
        this.flakes = flakes;
        this.opacity = null;
        this.sceneDepth = sceneDepth;
        this.size = size;
        this.sizeVariation = sizeVariation;
        this.speed = speed;
        this.speedVariation = speedVariation;
        this.spread = spread;
        this.transferMode = null;
        this.wiggleFlakeFlatness = null;
        this.wiggleStochasticWiggle = null;
        this.wiggleWiggleAmount = wiggleWiggleAmount;
        this.wiggleWiggleAmountVariation = wiggleWiggleAmountVariation;
        this.wiggleWiggleFrequency = wiggleWiggleFrequency;
        this.wiggleWiggleFrequencyVariation = wiggleWiggleFrequencyVariation;
        this.wind = wind;
        this.windVariation = windVariation;
    }

    /**
     * Creates options for `CreateSnowfallOptions` with positional values.
     */
    public CreateSnowfallOptions(Double flakes, Double size, Double sizeVariation, Double sceneDepth, Double speed, Double speedVariation, Double wind, Double windVariation, Double spread, Double wiggleWiggleAmount, Double wiggleWiggleAmountVariation, Double wiggleWiggleFrequency, Double wiggleWiggleFrequencyVariation, Boolean wiggleStochasticWiggle) {
        this.backgroundIlluminationInfluence = null;
        this.backgroundIlluminationSpreadHeight = null;
        this.backgroundIlluminationSpreadWidth = null;
        this.color = null;
        this.compositeWithOriginal = null;
        this.extrasEmbedDepth = null;
        this.extrasGroundLevel = null;
        this.extrasOffset = null;
        this.extrasRandomSeed = null;
        this.flakes = flakes;
        this.opacity = null;
        this.sceneDepth = sceneDepth;
        this.size = size;
        this.sizeVariation = sizeVariation;
        this.speed = speed;
        this.speedVariation = speedVariation;
        this.spread = spread;
        this.transferMode = null;
        this.wiggleFlakeFlatness = null;
        this.wiggleStochasticWiggle = wiggleStochasticWiggle;
        this.wiggleWiggleAmount = wiggleWiggleAmount;
        this.wiggleWiggleAmountVariation = wiggleWiggleAmountVariation;
        this.wiggleWiggleFrequency = wiggleWiggleFrequency;
        this.wiggleWiggleFrequencyVariation = wiggleWiggleFrequencyVariation;
        this.wind = wind;
        this.windVariation = windVariation;
    }

    /**
     * Creates options for `CreateSnowfallOptions` with positional values.
     */
    public CreateSnowfallOptions(Double flakes, Double size, Double sizeVariation, Double sceneDepth, Double speed, Double speedVariation, Double wind, Double windVariation, Double spread, Double wiggleWiggleAmount, Double wiggleWiggleAmountVariation, Double wiggleWiggleFrequency, Double wiggleWiggleFrequencyVariation, Boolean wiggleStochasticWiggle, Double wiggleFlakeFlatness) {
        this.backgroundIlluminationInfluence = null;
        this.backgroundIlluminationSpreadHeight = null;
        this.backgroundIlluminationSpreadWidth = null;
        this.color = null;
        this.compositeWithOriginal = null;
        this.extrasEmbedDepth = null;
        this.extrasGroundLevel = null;
        this.extrasOffset = null;
        this.extrasRandomSeed = null;
        this.flakes = flakes;
        this.opacity = null;
        this.sceneDepth = sceneDepth;
        this.size = size;
        this.sizeVariation = sizeVariation;
        this.speed = speed;
        this.speedVariation = speedVariation;
        this.spread = spread;
        this.transferMode = null;
        this.wiggleFlakeFlatness = wiggleFlakeFlatness;
        this.wiggleStochasticWiggle = wiggleStochasticWiggle;
        this.wiggleWiggleAmount = wiggleWiggleAmount;
        this.wiggleWiggleAmountVariation = wiggleWiggleAmountVariation;
        this.wiggleWiggleFrequency = wiggleWiggleFrequency;
        this.wiggleWiggleFrequencyVariation = wiggleWiggleFrequencyVariation;
        this.wind = wind;
        this.windVariation = windVariation;
    }

    /**
     * Creates options for `CreateSnowfallOptions` with positional values.
     */
    public CreateSnowfallOptions(Double flakes, Double size, Double sizeVariation, Double sceneDepth, Double speed, Double speedVariation, Double wind, Double windVariation, Double spread, Double wiggleWiggleAmount, Double wiggleWiggleAmountVariation, Double wiggleWiggleFrequency, Double wiggleWiggleFrequencyVariation, Boolean wiggleStochasticWiggle, Double wiggleFlakeFlatness, Color4 color) {
        this.backgroundIlluminationInfluence = null;
        this.backgroundIlluminationSpreadHeight = null;
        this.backgroundIlluminationSpreadWidth = null;
        this.color = color;
        this.compositeWithOriginal = null;
        this.extrasEmbedDepth = null;
        this.extrasGroundLevel = null;
        this.extrasOffset = null;
        this.extrasRandomSeed = null;
        this.flakes = flakes;
        this.opacity = null;
        this.sceneDepth = sceneDepth;
        this.size = size;
        this.sizeVariation = sizeVariation;
        this.speed = speed;
        this.speedVariation = speedVariation;
        this.spread = spread;
        this.transferMode = null;
        this.wiggleFlakeFlatness = wiggleFlakeFlatness;
        this.wiggleStochasticWiggle = wiggleStochasticWiggle;
        this.wiggleWiggleAmount = wiggleWiggleAmount;
        this.wiggleWiggleAmountVariation = wiggleWiggleAmountVariation;
        this.wiggleWiggleFrequency = wiggleWiggleFrequency;
        this.wiggleWiggleFrequencyVariation = wiggleWiggleFrequencyVariation;
        this.wind = wind;
        this.windVariation = windVariation;
    }

    /**
     * Creates options for `CreateSnowfallOptions` with positional values.
     */
    public CreateSnowfallOptions(Double flakes, Double size, Double sizeVariation, Double sceneDepth, Double speed, Double speedVariation, Double wind, Double windVariation, Double spread, Double wiggleWiggleAmount, Double wiggleWiggleAmountVariation, Double wiggleWiggleFrequency, Double wiggleWiggleFrequencyVariation, Boolean wiggleStochasticWiggle, Double wiggleFlakeFlatness, Color4 color, Double opacity) {
        this.backgroundIlluminationInfluence = null;
        this.backgroundIlluminationSpreadHeight = null;
        this.backgroundIlluminationSpreadWidth = null;
        this.color = color;
        this.compositeWithOriginal = null;
        this.extrasEmbedDepth = null;
        this.extrasGroundLevel = null;
        this.extrasOffset = null;
        this.extrasRandomSeed = null;
        this.flakes = flakes;
        this.opacity = opacity;
        this.sceneDepth = sceneDepth;
        this.size = size;
        this.sizeVariation = sizeVariation;
        this.speed = speed;
        this.speedVariation = speedVariation;
        this.spread = spread;
        this.transferMode = null;
        this.wiggleFlakeFlatness = wiggleFlakeFlatness;
        this.wiggleStochasticWiggle = wiggleStochasticWiggle;
        this.wiggleWiggleAmount = wiggleWiggleAmount;
        this.wiggleWiggleAmountVariation = wiggleWiggleAmountVariation;
        this.wiggleWiggleFrequency = wiggleWiggleFrequency;
        this.wiggleWiggleFrequencyVariation = wiggleWiggleFrequencyVariation;
        this.wind = wind;
        this.windVariation = windVariation;
    }

    /**
     * Creates options for `CreateSnowfallOptions` with positional values.
     */
    public CreateSnowfallOptions(Double flakes, Double size, Double sizeVariation, Double sceneDepth, Double speed, Double speedVariation, Double wind, Double windVariation, Double spread, Double wiggleWiggleAmount, Double wiggleWiggleAmountVariation, Double wiggleWiggleFrequency, Double wiggleWiggleFrequencyVariation, Boolean wiggleStochasticWiggle, Double wiggleFlakeFlatness, Color4 color, Double opacity, Double backgroundIlluminationInfluence) {
        this.backgroundIlluminationInfluence = backgroundIlluminationInfluence;
        this.backgroundIlluminationSpreadHeight = null;
        this.backgroundIlluminationSpreadWidth = null;
        this.color = color;
        this.compositeWithOriginal = null;
        this.extrasEmbedDepth = null;
        this.extrasGroundLevel = null;
        this.extrasOffset = null;
        this.extrasRandomSeed = null;
        this.flakes = flakes;
        this.opacity = opacity;
        this.sceneDepth = sceneDepth;
        this.size = size;
        this.sizeVariation = sizeVariation;
        this.speed = speed;
        this.speedVariation = speedVariation;
        this.spread = spread;
        this.transferMode = null;
        this.wiggleFlakeFlatness = wiggleFlakeFlatness;
        this.wiggleStochasticWiggle = wiggleStochasticWiggle;
        this.wiggleWiggleAmount = wiggleWiggleAmount;
        this.wiggleWiggleAmountVariation = wiggleWiggleAmountVariation;
        this.wiggleWiggleFrequency = wiggleWiggleFrequency;
        this.wiggleWiggleFrequencyVariation = wiggleWiggleFrequencyVariation;
        this.wind = wind;
        this.windVariation = windVariation;
    }

    /**
     * Creates options for `CreateSnowfallOptions` with positional values.
     */
    public CreateSnowfallOptions(Double flakes, Double size, Double sizeVariation, Double sceneDepth, Double speed, Double speedVariation, Double wind, Double windVariation, Double spread, Double wiggleWiggleAmount, Double wiggleWiggleAmountVariation, Double wiggleWiggleFrequency, Double wiggleWiggleFrequencyVariation, Boolean wiggleStochasticWiggle, Double wiggleFlakeFlatness, Color4 color, Double opacity, Double backgroundIlluminationInfluence, Double backgroundIlluminationSpreadWidth) {
        this.backgroundIlluminationInfluence = backgroundIlluminationInfluence;
        this.backgroundIlluminationSpreadHeight = null;
        this.backgroundIlluminationSpreadWidth = backgroundIlluminationSpreadWidth;
        this.color = color;
        this.compositeWithOriginal = null;
        this.extrasEmbedDepth = null;
        this.extrasGroundLevel = null;
        this.extrasOffset = null;
        this.extrasRandomSeed = null;
        this.flakes = flakes;
        this.opacity = opacity;
        this.sceneDepth = sceneDepth;
        this.size = size;
        this.sizeVariation = sizeVariation;
        this.speed = speed;
        this.speedVariation = speedVariation;
        this.spread = spread;
        this.transferMode = null;
        this.wiggleFlakeFlatness = wiggleFlakeFlatness;
        this.wiggleStochasticWiggle = wiggleStochasticWiggle;
        this.wiggleWiggleAmount = wiggleWiggleAmount;
        this.wiggleWiggleAmountVariation = wiggleWiggleAmountVariation;
        this.wiggleWiggleFrequency = wiggleWiggleFrequency;
        this.wiggleWiggleFrequencyVariation = wiggleWiggleFrequencyVariation;
        this.wind = wind;
        this.windVariation = windVariation;
    }

    /**
     * Creates options for `CreateSnowfallOptions` with positional values.
     */
    public CreateSnowfallOptions(Double flakes, Double size, Double sizeVariation, Double sceneDepth, Double speed, Double speedVariation, Double wind, Double windVariation, Double spread, Double wiggleWiggleAmount, Double wiggleWiggleAmountVariation, Double wiggleWiggleFrequency, Double wiggleWiggleFrequencyVariation, Boolean wiggleStochasticWiggle, Double wiggleFlakeFlatness, Color4 color, Double opacity, Double backgroundIlluminationInfluence, Double backgroundIlluminationSpreadWidth, Double backgroundIlluminationSpreadHeight) {
        this.backgroundIlluminationInfluence = backgroundIlluminationInfluence;
        this.backgroundIlluminationSpreadHeight = backgroundIlluminationSpreadHeight;
        this.backgroundIlluminationSpreadWidth = backgroundIlluminationSpreadWidth;
        this.color = color;
        this.compositeWithOriginal = null;
        this.extrasEmbedDepth = null;
        this.extrasGroundLevel = null;
        this.extrasOffset = null;
        this.extrasRandomSeed = null;
        this.flakes = flakes;
        this.opacity = opacity;
        this.sceneDepth = sceneDepth;
        this.size = size;
        this.sizeVariation = sizeVariation;
        this.speed = speed;
        this.speedVariation = speedVariation;
        this.spread = spread;
        this.transferMode = null;
        this.wiggleFlakeFlatness = wiggleFlakeFlatness;
        this.wiggleStochasticWiggle = wiggleStochasticWiggle;
        this.wiggleWiggleAmount = wiggleWiggleAmount;
        this.wiggleWiggleAmountVariation = wiggleWiggleAmountVariation;
        this.wiggleWiggleFrequency = wiggleWiggleFrequency;
        this.wiggleWiggleFrequencyVariation = wiggleWiggleFrequencyVariation;
        this.wind = wind;
        this.windVariation = windVariation;
    }

    /**
     * Creates options for `CreateSnowfallOptions` with positional values.
     */
    public CreateSnowfallOptions(Double flakes, Double size, Double sizeVariation, Double sceneDepth, Double speed, Double speedVariation, Double wind, Double windVariation, Double spread, Double wiggleWiggleAmount, Double wiggleWiggleAmountVariation, Double wiggleWiggleFrequency, Double wiggleWiggleFrequencyVariation, Boolean wiggleStochasticWiggle, Double wiggleFlakeFlatness, Color4 color, Double opacity, Double backgroundIlluminationInfluence, Double backgroundIlluminationSpreadWidth, Double backgroundIlluminationSpreadHeight, Long transferMode) {
        this.backgroundIlluminationInfluence = backgroundIlluminationInfluence;
        this.backgroundIlluminationSpreadHeight = backgroundIlluminationSpreadHeight;
        this.backgroundIlluminationSpreadWidth = backgroundIlluminationSpreadWidth;
        this.color = color;
        this.compositeWithOriginal = null;
        this.extrasEmbedDepth = null;
        this.extrasGroundLevel = null;
        this.extrasOffset = null;
        this.extrasRandomSeed = null;
        this.flakes = flakes;
        this.opacity = opacity;
        this.sceneDepth = sceneDepth;
        this.size = size;
        this.sizeVariation = sizeVariation;
        this.speed = speed;
        this.speedVariation = speedVariation;
        this.spread = spread;
        this.transferMode = transferMode;
        this.wiggleFlakeFlatness = wiggleFlakeFlatness;
        this.wiggleStochasticWiggle = wiggleStochasticWiggle;
        this.wiggleWiggleAmount = wiggleWiggleAmount;
        this.wiggleWiggleAmountVariation = wiggleWiggleAmountVariation;
        this.wiggleWiggleFrequency = wiggleWiggleFrequency;
        this.wiggleWiggleFrequencyVariation = wiggleWiggleFrequencyVariation;
        this.wind = wind;
        this.windVariation = windVariation;
    }

    /**
     * Creates options for `CreateSnowfallOptions` with positional values.
     */
    public CreateSnowfallOptions(Double flakes, Double size, Double sizeVariation, Double sceneDepth, Double speed, Double speedVariation, Double wind, Double windVariation, Double spread, Double wiggleWiggleAmount, Double wiggleWiggleAmountVariation, Double wiggleWiggleFrequency, Double wiggleWiggleFrequencyVariation, Boolean wiggleStochasticWiggle, Double wiggleFlakeFlatness, Color4 color, Double opacity, Double backgroundIlluminationInfluence, Double backgroundIlluminationSpreadWidth, Double backgroundIlluminationSpreadHeight, Long transferMode, Boolean compositeWithOriginal) {
        this.backgroundIlluminationInfluence = backgroundIlluminationInfluence;
        this.backgroundIlluminationSpreadHeight = backgroundIlluminationSpreadHeight;
        this.backgroundIlluminationSpreadWidth = backgroundIlluminationSpreadWidth;
        this.color = color;
        this.compositeWithOriginal = compositeWithOriginal;
        this.extrasEmbedDepth = null;
        this.extrasGroundLevel = null;
        this.extrasOffset = null;
        this.extrasRandomSeed = null;
        this.flakes = flakes;
        this.opacity = opacity;
        this.sceneDepth = sceneDepth;
        this.size = size;
        this.sizeVariation = sizeVariation;
        this.speed = speed;
        this.speedVariation = speedVariation;
        this.spread = spread;
        this.transferMode = transferMode;
        this.wiggleFlakeFlatness = wiggleFlakeFlatness;
        this.wiggleStochasticWiggle = wiggleStochasticWiggle;
        this.wiggleWiggleAmount = wiggleWiggleAmount;
        this.wiggleWiggleAmountVariation = wiggleWiggleAmountVariation;
        this.wiggleWiggleFrequency = wiggleWiggleFrequency;
        this.wiggleWiggleFrequencyVariation = wiggleWiggleFrequencyVariation;
        this.wind = wind;
        this.windVariation = windVariation;
    }

    /**
     * Creates options for `CreateSnowfallOptions` with positional values.
     */
    public CreateSnowfallOptions(Double flakes, Double size, Double sizeVariation, Double sceneDepth, Double speed, Double speedVariation, Double wind, Double windVariation, Double spread, Double wiggleWiggleAmount, Double wiggleWiggleAmountVariation, Double wiggleWiggleFrequency, Double wiggleWiggleFrequencyVariation, Boolean wiggleStochasticWiggle, Double wiggleFlakeFlatness, Color4 color, Double opacity, Double backgroundIlluminationInfluence, Double backgroundIlluminationSpreadWidth, Double backgroundIlluminationSpreadHeight, Long transferMode, Boolean compositeWithOriginal, Vector2 extrasOffset) {
        this.backgroundIlluminationInfluence = backgroundIlluminationInfluence;
        this.backgroundIlluminationSpreadHeight = backgroundIlluminationSpreadHeight;
        this.backgroundIlluminationSpreadWidth = backgroundIlluminationSpreadWidth;
        this.color = color;
        this.compositeWithOriginal = compositeWithOriginal;
        this.extrasEmbedDepth = null;
        this.extrasGroundLevel = null;
        this.extrasOffset = extrasOffset;
        this.extrasRandomSeed = null;
        this.flakes = flakes;
        this.opacity = opacity;
        this.sceneDepth = sceneDepth;
        this.size = size;
        this.sizeVariation = sizeVariation;
        this.speed = speed;
        this.speedVariation = speedVariation;
        this.spread = spread;
        this.transferMode = transferMode;
        this.wiggleFlakeFlatness = wiggleFlakeFlatness;
        this.wiggleStochasticWiggle = wiggleStochasticWiggle;
        this.wiggleWiggleAmount = wiggleWiggleAmount;
        this.wiggleWiggleAmountVariation = wiggleWiggleAmountVariation;
        this.wiggleWiggleFrequency = wiggleWiggleFrequency;
        this.wiggleWiggleFrequencyVariation = wiggleWiggleFrequencyVariation;
        this.wind = wind;
        this.windVariation = windVariation;
    }

    /**
     * Creates options for `CreateSnowfallOptions` with positional values.
     */
    public CreateSnowfallOptions(Double flakes, Double size, Double sizeVariation, Double sceneDepth, Double speed, Double speedVariation, Double wind, Double windVariation, Double spread, Double wiggleWiggleAmount, Double wiggleWiggleAmountVariation, Double wiggleWiggleFrequency, Double wiggleWiggleFrequencyVariation, Boolean wiggleStochasticWiggle, Double wiggleFlakeFlatness, Color4 color, Double opacity, Double backgroundIlluminationInfluence, Double backgroundIlluminationSpreadWidth, Double backgroundIlluminationSpreadHeight, Long transferMode, Boolean compositeWithOriginal, Vector2 extrasOffset, Double extrasGroundLevel) {
        this.backgroundIlluminationInfluence = backgroundIlluminationInfluence;
        this.backgroundIlluminationSpreadHeight = backgroundIlluminationSpreadHeight;
        this.backgroundIlluminationSpreadWidth = backgroundIlluminationSpreadWidth;
        this.color = color;
        this.compositeWithOriginal = compositeWithOriginal;
        this.extrasEmbedDepth = null;
        this.extrasGroundLevel = extrasGroundLevel;
        this.extrasOffset = extrasOffset;
        this.extrasRandomSeed = null;
        this.flakes = flakes;
        this.opacity = opacity;
        this.sceneDepth = sceneDepth;
        this.size = size;
        this.sizeVariation = sizeVariation;
        this.speed = speed;
        this.speedVariation = speedVariation;
        this.spread = spread;
        this.transferMode = transferMode;
        this.wiggleFlakeFlatness = wiggleFlakeFlatness;
        this.wiggleStochasticWiggle = wiggleStochasticWiggle;
        this.wiggleWiggleAmount = wiggleWiggleAmount;
        this.wiggleWiggleAmountVariation = wiggleWiggleAmountVariation;
        this.wiggleWiggleFrequency = wiggleWiggleFrequency;
        this.wiggleWiggleFrequencyVariation = wiggleWiggleFrequencyVariation;
        this.wind = wind;
        this.windVariation = windVariation;
    }

    /**
     * Creates options for `CreateSnowfallOptions` with positional values.
     */
    public CreateSnowfallOptions(Double flakes, Double size, Double sizeVariation, Double sceneDepth, Double speed, Double speedVariation, Double wind, Double windVariation, Double spread, Double wiggleWiggleAmount, Double wiggleWiggleAmountVariation, Double wiggleWiggleFrequency, Double wiggleWiggleFrequencyVariation, Boolean wiggleStochasticWiggle, Double wiggleFlakeFlatness, Color4 color, Double opacity, Double backgroundIlluminationInfluence, Double backgroundIlluminationSpreadWidth, Double backgroundIlluminationSpreadHeight, Long transferMode, Boolean compositeWithOriginal, Vector2 extrasOffset, Double extrasGroundLevel, Double extrasEmbedDepth) {
        this.backgroundIlluminationInfluence = backgroundIlluminationInfluence;
        this.backgroundIlluminationSpreadHeight = backgroundIlluminationSpreadHeight;
        this.backgroundIlluminationSpreadWidth = backgroundIlluminationSpreadWidth;
        this.color = color;
        this.compositeWithOriginal = compositeWithOriginal;
        this.extrasEmbedDepth = extrasEmbedDepth;
        this.extrasGroundLevel = extrasGroundLevel;
        this.extrasOffset = extrasOffset;
        this.extrasRandomSeed = null;
        this.flakes = flakes;
        this.opacity = opacity;
        this.sceneDepth = sceneDepth;
        this.size = size;
        this.sizeVariation = sizeVariation;
        this.speed = speed;
        this.speedVariation = speedVariation;
        this.spread = spread;
        this.transferMode = transferMode;
        this.wiggleFlakeFlatness = wiggleFlakeFlatness;
        this.wiggleStochasticWiggle = wiggleStochasticWiggle;
        this.wiggleWiggleAmount = wiggleWiggleAmount;
        this.wiggleWiggleAmountVariation = wiggleWiggleAmountVariation;
        this.wiggleWiggleFrequency = wiggleWiggleFrequency;
        this.wiggleWiggleFrequencyVariation = wiggleWiggleFrequencyVariation;
        this.wind = wind;
        this.windVariation = windVariation;
    }

    /**
     * Creates options for `CreateSnowfallOptions` with positional values.
     */
    public CreateSnowfallOptions(Double flakes, Double size, Double sizeVariation, Double sceneDepth, Double speed, Double speedVariation, Double wind, Double windVariation, Double spread, Double wiggleWiggleAmount, Double wiggleWiggleAmountVariation, Double wiggleWiggleFrequency, Double wiggleWiggleFrequencyVariation, Boolean wiggleStochasticWiggle, Double wiggleFlakeFlatness, Color4 color, Double opacity, Double backgroundIlluminationInfluence, Double backgroundIlluminationSpreadWidth, Double backgroundIlluminationSpreadHeight, Long transferMode, Boolean compositeWithOriginal, Vector2 extrasOffset, Double extrasGroundLevel, Double extrasEmbedDepth, Double extrasRandomSeed) {
        this.backgroundIlluminationInfluence = backgroundIlluminationInfluence;
        this.backgroundIlluminationSpreadHeight = backgroundIlluminationSpreadHeight;
        this.backgroundIlluminationSpreadWidth = backgroundIlluminationSpreadWidth;
        this.color = color;
        this.compositeWithOriginal = compositeWithOriginal;
        this.extrasEmbedDepth = extrasEmbedDepth;
        this.extrasGroundLevel = extrasGroundLevel;
        this.extrasOffset = extrasOffset;
        this.extrasRandomSeed = extrasRandomSeed;
        this.flakes = flakes;
        this.opacity = opacity;
        this.sceneDepth = sceneDepth;
        this.size = size;
        this.sizeVariation = sizeVariation;
        this.speed = speed;
        this.speedVariation = speedVariation;
        this.spread = spread;
        this.transferMode = transferMode;
        this.wiggleFlakeFlatness = wiggleFlakeFlatness;
        this.wiggleStochasticWiggle = wiggleStochasticWiggle;
        this.wiggleWiggleAmount = wiggleWiggleAmount;
        this.wiggleWiggleAmountVariation = wiggleWiggleAmountVariation;
        this.wiggleWiggleFrequency = wiggleWiggleFrequency;
        this.wiggleWiggleFrequencyVariation = wiggleWiggleFrequencyVariation;
        this.wind = wind;
        this.windVariation = windVariation;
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
     * Builder for {@link CreateSnowfallOptions}.
     */
    public static final class Builder {
        private Double backgroundIlluminationInfluence;
        private Double backgroundIlluminationSpreadHeight;
        private Double backgroundIlluminationSpreadWidth;
        private Color4 color;
        private Boolean compositeWithOriginal;
        private Double extrasEmbedDepth;
        private Double extrasGroundLevel;
        private Vector2 extrasOffset;
        private Double extrasRandomSeed;
        private Double flakes;
        private Double opacity;
        private Double sceneDepth;
        private Double size;
        private Double sizeVariation;
        private Double speed;
        private Double speedVariation;
        private Double spread;
        private Long transferMode;
        private Double wiggleFlakeFlatness;
        private Boolean wiggleStochasticWiggle;
        private Double wiggleWiggleAmount;
        private Double wiggleWiggleAmountVariation;
        private Double wiggleWiggleFrequency;
        private Double wiggleWiggleFrequencyVariation;
        private Double wind;
        private Double windVariation;

        /**
         * Influence % [range 0..100].
         */
        public Builder backgroundIlluminationInfluence(Double value) {
            this.backgroundIlluminationInfluence = value;
            return this;
        }

        /**
         * Spread Height [range 0..1000].
         */
        public Builder backgroundIlluminationSpreadHeight(Double value) {
            this.backgroundIlluminationSpreadHeight = value;
            return this;
        }

        /**
         * Spread Width [range 0..1000].
         */
        public Builder backgroundIlluminationSpreadWidth(Double value) {
            this.backgroundIlluminationSpreadWidth = value;
            return this;
        }

        /**
         * Color.
         */
        public Builder color(Color4 value) {
            this.color = value;
            return this;
        }

        /**
         * Composite With Original.
         */
        public Builder compositeWithOriginal(Boolean value) {
            this.compositeWithOriginal = value;
            return this;
        }

        /**
         * Embed Depth % [range 0..100].
         */
        public Builder extrasEmbedDepth(Double value) {
            this.extrasEmbedDepth = value;
            return this;
        }

        /**
         * Ground Level % [range 0..100].
         */
        public Builder extrasGroundLevel(Double value) {
            this.extrasGroundLevel = value;
            return this;
        }

        /**
         * Offset.
         */
        public Builder extrasOffset(Vector2 value) {
            this.extrasOffset = value;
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
         * Flakes [range 0..200000].
         */
        public Builder flakes(Double value) {
            this.flakes = value;
            return this;
        }

        /**
         * Opacity [range 0..100].
         */
        public Builder opacity(Double value) {
            this.opacity = value;
            return this;
        }

        /**
         * Scene Depth [range 0..20000].
         */
        public Builder sceneDepth(Double value) {
            this.sceneDepth = value;
            return this;
        }

        /**
         * Size [range 0..50].
         */
        public Builder size(Double value) {
            this.size = value;
            return this;
        }

        /**
         * Variation % (Size) [range 0..100].
         */
        public Builder sizeVariation(Double value) {
            this.sizeVariation = value;
            return this;
        }

        /**
         * Speed [range 0..5000].
         */
        public Builder speed(Double value) {
            this.speed = value;
            return this;
        }

        /**
         * Variation % (Speed) [range 0..100].
         */
        public Builder speedVariation(Double value) {
            this.speedVariation = value;
            return this;
        }

        /**
         * Spread [range 0..1000].
         */
        public Builder spread(Double value) {
            this.spread = value;
            return this;
        }

        /**
         * Transfer Mode (0: Composite, 1: Lighten).
         */
        public Builder transferMode(Long value) {
            this.transferMode = value;
            return this;
        }

        /**
         * Flake Flatness % [range 0..100].
         */
        public Builder wiggleFlakeFlatness(Double value) {
            this.wiggleFlakeFlatness = value;
            return this;
        }

        /**
         * Stochastic Wiggle.
         */
        public Builder wiggleStochasticWiggle(Boolean value) {
            this.wiggleStochasticWiggle = value;
            return this;
        }

        /**
         * Amount [range 0..100].
         */
        public Builder wiggleWiggleAmount(Double value) {
            this.wiggleWiggleAmount = value;
            return this;
        }

        /**
         * Variation % (Amount) [range 0..100].
         */
        public Builder wiggleWiggleAmountVariation(Double value) {
            this.wiggleWiggleAmountVariation = value;
            return this;
        }

        /**
         * Frequency [range 0..20].
         */
        public Builder wiggleWiggleFrequency(Double value) {
            this.wiggleWiggleFrequency = value;
            return this;
        }

        /**
         * Variation % (Frequency) [range 0..100].
         */
        public Builder wiggleWiggleFrequencyVariation(Double value) {
            this.wiggleWiggleFrequencyVariation = value;
            return this;
        }

        /**
         * Wind [range -5000..5000].
         */
        public Builder wind(Double value) {
            this.wind = value;
            return this;
        }

        /**
         * Variation % (Wind) [range 0..100].
         */
        public Builder windVariation(Double value) {
            this.windVariation = value;
            return this;
        }

        /**
         * Builds the options.
         *
         * @return the built options
         */
        public CreateSnowfallOptions build() {
            return new CreateSnowfallOptions(this);
        }
    }
}
