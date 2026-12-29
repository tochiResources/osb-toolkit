package moe.tochi.osbtk.client;

import moe.tochi.osbtk.model.Color4;
import moe.tochi.osbtk.model.Vector2;
import java.util.List;
import java.util.Map;

/**
 * Request to create the `Rainfall` Simulation effect.
 */
public final class CreateRainfallOptions {
    /**
     * Influence % [range 0..100].
     */
    public final Double backgroundReflectionInfluence;
    /**
     * Spread Height [range 0..1000].
     */
    public final Double backgroundReflectionSpreadHeight;
    /**
     * Spread Width [range 0..1000].
     */
    public final Double backgroundReflectionSpreadWidth;
    /**
     * Color.
     */
    public final Color4 color;
    /**
     * Composite With Original.
     */
    public final Boolean compositeWithOriginal;
    /**
     * Drops [range 0..100000].
     */
    public final Double drops;
    /**
     * Appearance (0: Refracting, 1: Soft Solid).
     */
    public final Long extrasAppearance;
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
     * Speed [range 0..20000].
     */
    public final Double speed;
    /**
     * Spread [range 0..1000].
     */
    public final Double spread;
    /**
     * Transfer Mode (0: Composite, 1: Lighten).
     */
    public final Long transferMode;
    /**
     * Wind [range -10000..10000].
     */
    public final Double wind;
    /**
     * Variation % (Wind) [range 0..100].
     */
    public final Double windVariation;

    private CreateRainfallOptions(Builder builder) {
        this.backgroundReflectionInfluence = builder.backgroundReflectionInfluence;
        this.backgroundReflectionSpreadHeight = builder.backgroundReflectionSpreadHeight;
        this.backgroundReflectionSpreadWidth = builder.backgroundReflectionSpreadWidth;
        this.color = builder.color;
        this.compositeWithOriginal = builder.compositeWithOriginal;
        this.drops = builder.drops;
        this.extrasAppearance = builder.extrasAppearance;
        this.extrasEmbedDepth = builder.extrasEmbedDepth;
        this.extrasGroundLevel = builder.extrasGroundLevel;
        this.extrasOffset = builder.extrasOffset;
        this.extrasRandomSeed = builder.extrasRandomSeed;
        this.opacity = builder.opacity;
        this.sceneDepth = builder.sceneDepth;
        this.size = builder.size;
        this.speed = builder.speed;
        this.spread = builder.spread;
        this.transferMode = builder.transferMode;
        this.wind = builder.wind;
        this.windVariation = builder.windVariation;
    }

    /**
     * Creates options for `CreateRainfallOptions` with positional values.
     */
    public CreateRainfallOptions() {
        this.backgroundReflectionInfluence = null;
        this.backgroundReflectionSpreadHeight = null;
        this.backgroundReflectionSpreadWidth = null;
        this.color = null;
        this.compositeWithOriginal = null;
        this.drops = null;
        this.extrasAppearance = null;
        this.extrasEmbedDepth = null;
        this.extrasGroundLevel = null;
        this.extrasOffset = null;
        this.extrasRandomSeed = null;
        this.opacity = null;
        this.sceneDepth = null;
        this.size = null;
        this.speed = null;
        this.spread = null;
        this.transferMode = null;
        this.wind = null;
        this.windVariation = null;
    }

    /**
     * Creates options for `CreateRainfallOptions` with positional values.
     */
    public CreateRainfallOptions(Double drops) {
        this.backgroundReflectionInfluence = null;
        this.backgroundReflectionSpreadHeight = null;
        this.backgroundReflectionSpreadWidth = null;
        this.color = null;
        this.compositeWithOriginal = null;
        this.drops = drops;
        this.extrasAppearance = null;
        this.extrasEmbedDepth = null;
        this.extrasGroundLevel = null;
        this.extrasOffset = null;
        this.extrasRandomSeed = null;
        this.opacity = null;
        this.sceneDepth = null;
        this.size = null;
        this.speed = null;
        this.spread = null;
        this.transferMode = null;
        this.wind = null;
        this.windVariation = null;
    }

    /**
     * Creates options for `CreateRainfallOptions` with positional values.
     */
    public CreateRainfallOptions(Double drops, Double size) {
        this.backgroundReflectionInfluence = null;
        this.backgroundReflectionSpreadHeight = null;
        this.backgroundReflectionSpreadWidth = null;
        this.color = null;
        this.compositeWithOriginal = null;
        this.drops = drops;
        this.extrasAppearance = null;
        this.extrasEmbedDepth = null;
        this.extrasGroundLevel = null;
        this.extrasOffset = null;
        this.extrasRandomSeed = null;
        this.opacity = null;
        this.sceneDepth = null;
        this.size = size;
        this.speed = null;
        this.spread = null;
        this.transferMode = null;
        this.wind = null;
        this.windVariation = null;
    }

    /**
     * Creates options for `CreateRainfallOptions` with positional values.
     */
    public CreateRainfallOptions(Double drops, Double size, Double sceneDepth) {
        this.backgroundReflectionInfluence = null;
        this.backgroundReflectionSpreadHeight = null;
        this.backgroundReflectionSpreadWidth = null;
        this.color = null;
        this.compositeWithOriginal = null;
        this.drops = drops;
        this.extrasAppearance = null;
        this.extrasEmbedDepth = null;
        this.extrasGroundLevel = null;
        this.extrasOffset = null;
        this.extrasRandomSeed = null;
        this.opacity = null;
        this.sceneDepth = sceneDepth;
        this.size = size;
        this.speed = null;
        this.spread = null;
        this.transferMode = null;
        this.wind = null;
        this.windVariation = null;
    }

    /**
     * Creates options for `CreateRainfallOptions` with positional values.
     */
    public CreateRainfallOptions(Double drops, Double size, Double sceneDepth, Double speed) {
        this.backgroundReflectionInfluence = null;
        this.backgroundReflectionSpreadHeight = null;
        this.backgroundReflectionSpreadWidth = null;
        this.color = null;
        this.compositeWithOriginal = null;
        this.drops = drops;
        this.extrasAppearance = null;
        this.extrasEmbedDepth = null;
        this.extrasGroundLevel = null;
        this.extrasOffset = null;
        this.extrasRandomSeed = null;
        this.opacity = null;
        this.sceneDepth = sceneDepth;
        this.size = size;
        this.speed = speed;
        this.spread = null;
        this.transferMode = null;
        this.wind = null;
        this.windVariation = null;
    }

    /**
     * Creates options for `CreateRainfallOptions` with positional values.
     */
    public CreateRainfallOptions(Double drops, Double size, Double sceneDepth, Double speed, Double wind) {
        this.backgroundReflectionInfluence = null;
        this.backgroundReflectionSpreadHeight = null;
        this.backgroundReflectionSpreadWidth = null;
        this.color = null;
        this.compositeWithOriginal = null;
        this.drops = drops;
        this.extrasAppearance = null;
        this.extrasEmbedDepth = null;
        this.extrasGroundLevel = null;
        this.extrasOffset = null;
        this.extrasRandomSeed = null;
        this.opacity = null;
        this.sceneDepth = sceneDepth;
        this.size = size;
        this.speed = speed;
        this.spread = null;
        this.transferMode = null;
        this.wind = wind;
        this.windVariation = null;
    }

    /**
     * Creates options for `CreateRainfallOptions` with positional values.
     */
    public CreateRainfallOptions(Double drops, Double size, Double sceneDepth, Double speed, Double wind, Double windVariation) {
        this.backgroundReflectionInfluence = null;
        this.backgroundReflectionSpreadHeight = null;
        this.backgroundReflectionSpreadWidth = null;
        this.color = null;
        this.compositeWithOriginal = null;
        this.drops = drops;
        this.extrasAppearance = null;
        this.extrasEmbedDepth = null;
        this.extrasGroundLevel = null;
        this.extrasOffset = null;
        this.extrasRandomSeed = null;
        this.opacity = null;
        this.sceneDepth = sceneDepth;
        this.size = size;
        this.speed = speed;
        this.spread = null;
        this.transferMode = null;
        this.wind = wind;
        this.windVariation = windVariation;
    }

    /**
     * Creates options for `CreateRainfallOptions` with positional values.
     */
    public CreateRainfallOptions(Double drops, Double size, Double sceneDepth, Double speed, Double wind, Double windVariation, Double spread) {
        this.backgroundReflectionInfluence = null;
        this.backgroundReflectionSpreadHeight = null;
        this.backgroundReflectionSpreadWidth = null;
        this.color = null;
        this.compositeWithOriginal = null;
        this.drops = drops;
        this.extrasAppearance = null;
        this.extrasEmbedDepth = null;
        this.extrasGroundLevel = null;
        this.extrasOffset = null;
        this.extrasRandomSeed = null;
        this.opacity = null;
        this.sceneDepth = sceneDepth;
        this.size = size;
        this.speed = speed;
        this.spread = spread;
        this.transferMode = null;
        this.wind = wind;
        this.windVariation = windVariation;
    }

    /**
     * Creates options for `CreateRainfallOptions` with positional values.
     */
    public CreateRainfallOptions(Double drops, Double size, Double sceneDepth, Double speed, Double wind, Double windVariation, Double spread, Color4 color) {
        this.backgroundReflectionInfluence = null;
        this.backgroundReflectionSpreadHeight = null;
        this.backgroundReflectionSpreadWidth = null;
        this.color = color;
        this.compositeWithOriginal = null;
        this.drops = drops;
        this.extrasAppearance = null;
        this.extrasEmbedDepth = null;
        this.extrasGroundLevel = null;
        this.extrasOffset = null;
        this.extrasRandomSeed = null;
        this.opacity = null;
        this.sceneDepth = sceneDepth;
        this.size = size;
        this.speed = speed;
        this.spread = spread;
        this.transferMode = null;
        this.wind = wind;
        this.windVariation = windVariation;
    }

    /**
     * Creates options for `CreateRainfallOptions` with positional values.
     */
    public CreateRainfallOptions(Double drops, Double size, Double sceneDepth, Double speed, Double wind, Double windVariation, Double spread, Color4 color, Double opacity) {
        this.backgroundReflectionInfluence = null;
        this.backgroundReflectionSpreadHeight = null;
        this.backgroundReflectionSpreadWidth = null;
        this.color = color;
        this.compositeWithOriginal = null;
        this.drops = drops;
        this.extrasAppearance = null;
        this.extrasEmbedDepth = null;
        this.extrasGroundLevel = null;
        this.extrasOffset = null;
        this.extrasRandomSeed = null;
        this.opacity = opacity;
        this.sceneDepth = sceneDepth;
        this.size = size;
        this.speed = speed;
        this.spread = spread;
        this.transferMode = null;
        this.wind = wind;
        this.windVariation = windVariation;
    }

    /**
     * Creates options for `CreateRainfallOptions` with positional values.
     */
    public CreateRainfallOptions(Double drops, Double size, Double sceneDepth, Double speed, Double wind, Double windVariation, Double spread, Color4 color, Double opacity, Double backgroundReflectionInfluence) {
        this.backgroundReflectionInfluence = backgroundReflectionInfluence;
        this.backgroundReflectionSpreadHeight = null;
        this.backgroundReflectionSpreadWidth = null;
        this.color = color;
        this.compositeWithOriginal = null;
        this.drops = drops;
        this.extrasAppearance = null;
        this.extrasEmbedDepth = null;
        this.extrasGroundLevel = null;
        this.extrasOffset = null;
        this.extrasRandomSeed = null;
        this.opacity = opacity;
        this.sceneDepth = sceneDepth;
        this.size = size;
        this.speed = speed;
        this.spread = spread;
        this.transferMode = null;
        this.wind = wind;
        this.windVariation = windVariation;
    }

    /**
     * Creates options for `CreateRainfallOptions` with positional values.
     */
    public CreateRainfallOptions(Double drops, Double size, Double sceneDepth, Double speed, Double wind, Double windVariation, Double spread, Color4 color, Double opacity, Double backgroundReflectionInfluence, Double backgroundReflectionSpreadWidth) {
        this.backgroundReflectionInfluence = backgroundReflectionInfluence;
        this.backgroundReflectionSpreadHeight = null;
        this.backgroundReflectionSpreadWidth = backgroundReflectionSpreadWidth;
        this.color = color;
        this.compositeWithOriginal = null;
        this.drops = drops;
        this.extrasAppearance = null;
        this.extrasEmbedDepth = null;
        this.extrasGroundLevel = null;
        this.extrasOffset = null;
        this.extrasRandomSeed = null;
        this.opacity = opacity;
        this.sceneDepth = sceneDepth;
        this.size = size;
        this.speed = speed;
        this.spread = spread;
        this.transferMode = null;
        this.wind = wind;
        this.windVariation = windVariation;
    }

    /**
     * Creates options for `CreateRainfallOptions` with positional values.
     */
    public CreateRainfallOptions(Double drops, Double size, Double sceneDepth, Double speed, Double wind, Double windVariation, Double spread, Color4 color, Double opacity, Double backgroundReflectionInfluence, Double backgroundReflectionSpreadWidth, Double backgroundReflectionSpreadHeight) {
        this.backgroundReflectionInfluence = backgroundReflectionInfluence;
        this.backgroundReflectionSpreadHeight = backgroundReflectionSpreadHeight;
        this.backgroundReflectionSpreadWidth = backgroundReflectionSpreadWidth;
        this.color = color;
        this.compositeWithOriginal = null;
        this.drops = drops;
        this.extrasAppearance = null;
        this.extrasEmbedDepth = null;
        this.extrasGroundLevel = null;
        this.extrasOffset = null;
        this.extrasRandomSeed = null;
        this.opacity = opacity;
        this.sceneDepth = sceneDepth;
        this.size = size;
        this.speed = speed;
        this.spread = spread;
        this.transferMode = null;
        this.wind = wind;
        this.windVariation = windVariation;
    }

    /**
     * Creates options for `CreateRainfallOptions` with positional values.
     */
    public CreateRainfallOptions(Double drops, Double size, Double sceneDepth, Double speed, Double wind, Double windVariation, Double spread, Color4 color, Double opacity, Double backgroundReflectionInfluence, Double backgroundReflectionSpreadWidth, Double backgroundReflectionSpreadHeight, Long transferMode) {
        this.backgroundReflectionInfluence = backgroundReflectionInfluence;
        this.backgroundReflectionSpreadHeight = backgroundReflectionSpreadHeight;
        this.backgroundReflectionSpreadWidth = backgroundReflectionSpreadWidth;
        this.color = color;
        this.compositeWithOriginal = null;
        this.drops = drops;
        this.extrasAppearance = null;
        this.extrasEmbedDepth = null;
        this.extrasGroundLevel = null;
        this.extrasOffset = null;
        this.extrasRandomSeed = null;
        this.opacity = opacity;
        this.sceneDepth = sceneDepth;
        this.size = size;
        this.speed = speed;
        this.spread = spread;
        this.transferMode = transferMode;
        this.wind = wind;
        this.windVariation = windVariation;
    }

    /**
     * Creates options for `CreateRainfallOptions` with positional values.
     */
    public CreateRainfallOptions(Double drops, Double size, Double sceneDepth, Double speed, Double wind, Double windVariation, Double spread, Color4 color, Double opacity, Double backgroundReflectionInfluence, Double backgroundReflectionSpreadWidth, Double backgroundReflectionSpreadHeight, Long transferMode, Boolean compositeWithOriginal) {
        this.backgroundReflectionInfluence = backgroundReflectionInfluence;
        this.backgroundReflectionSpreadHeight = backgroundReflectionSpreadHeight;
        this.backgroundReflectionSpreadWidth = backgroundReflectionSpreadWidth;
        this.color = color;
        this.compositeWithOriginal = compositeWithOriginal;
        this.drops = drops;
        this.extrasAppearance = null;
        this.extrasEmbedDepth = null;
        this.extrasGroundLevel = null;
        this.extrasOffset = null;
        this.extrasRandomSeed = null;
        this.opacity = opacity;
        this.sceneDepth = sceneDepth;
        this.size = size;
        this.speed = speed;
        this.spread = spread;
        this.transferMode = transferMode;
        this.wind = wind;
        this.windVariation = windVariation;
    }

    /**
     * Creates options for `CreateRainfallOptions` with positional values.
     */
    public CreateRainfallOptions(Double drops, Double size, Double sceneDepth, Double speed, Double wind, Double windVariation, Double spread, Color4 color, Double opacity, Double backgroundReflectionInfluence, Double backgroundReflectionSpreadWidth, Double backgroundReflectionSpreadHeight, Long transferMode, Boolean compositeWithOriginal, Long extrasAppearance) {
        this.backgroundReflectionInfluence = backgroundReflectionInfluence;
        this.backgroundReflectionSpreadHeight = backgroundReflectionSpreadHeight;
        this.backgroundReflectionSpreadWidth = backgroundReflectionSpreadWidth;
        this.color = color;
        this.compositeWithOriginal = compositeWithOriginal;
        this.drops = drops;
        this.extrasAppearance = extrasAppearance;
        this.extrasEmbedDepth = null;
        this.extrasGroundLevel = null;
        this.extrasOffset = null;
        this.extrasRandomSeed = null;
        this.opacity = opacity;
        this.sceneDepth = sceneDepth;
        this.size = size;
        this.speed = speed;
        this.spread = spread;
        this.transferMode = transferMode;
        this.wind = wind;
        this.windVariation = windVariation;
    }

    /**
     * Creates options for `CreateRainfallOptions` with positional values.
     */
    public CreateRainfallOptions(Double drops, Double size, Double sceneDepth, Double speed, Double wind, Double windVariation, Double spread, Color4 color, Double opacity, Double backgroundReflectionInfluence, Double backgroundReflectionSpreadWidth, Double backgroundReflectionSpreadHeight, Long transferMode, Boolean compositeWithOriginal, Long extrasAppearance, Vector2 extrasOffset) {
        this.backgroundReflectionInfluence = backgroundReflectionInfluence;
        this.backgroundReflectionSpreadHeight = backgroundReflectionSpreadHeight;
        this.backgroundReflectionSpreadWidth = backgroundReflectionSpreadWidth;
        this.color = color;
        this.compositeWithOriginal = compositeWithOriginal;
        this.drops = drops;
        this.extrasAppearance = extrasAppearance;
        this.extrasEmbedDepth = null;
        this.extrasGroundLevel = null;
        this.extrasOffset = extrasOffset;
        this.extrasRandomSeed = null;
        this.opacity = opacity;
        this.sceneDepth = sceneDepth;
        this.size = size;
        this.speed = speed;
        this.spread = spread;
        this.transferMode = transferMode;
        this.wind = wind;
        this.windVariation = windVariation;
    }

    /**
     * Creates options for `CreateRainfallOptions` with positional values.
     */
    public CreateRainfallOptions(Double drops, Double size, Double sceneDepth, Double speed, Double wind, Double windVariation, Double spread, Color4 color, Double opacity, Double backgroundReflectionInfluence, Double backgroundReflectionSpreadWidth, Double backgroundReflectionSpreadHeight, Long transferMode, Boolean compositeWithOriginal, Long extrasAppearance, Vector2 extrasOffset, Double extrasGroundLevel) {
        this.backgroundReflectionInfluence = backgroundReflectionInfluence;
        this.backgroundReflectionSpreadHeight = backgroundReflectionSpreadHeight;
        this.backgroundReflectionSpreadWidth = backgroundReflectionSpreadWidth;
        this.color = color;
        this.compositeWithOriginal = compositeWithOriginal;
        this.drops = drops;
        this.extrasAppearance = extrasAppearance;
        this.extrasEmbedDepth = null;
        this.extrasGroundLevel = extrasGroundLevel;
        this.extrasOffset = extrasOffset;
        this.extrasRandomSeed = null;
        this.opacity = opacity;
        this.sceneDepth = sceneDepth;
        this.size = size;
        this.speed = speed;
        this.spread = spread;
        this.transferMode = transferMode;
        this.wind = wind;
        this.windVariation = windVariation;
    }

    /**
     * Creates options for `CreateRainfallOptions` with positional values.
     */
    public CreateRainfallOptions(Double drops, Double size, Double sceneDepth, Double speed, Double wind, Double windVariation, Double spread, Color4 color, Double opacity, Double backgroundReflectionInfluence, Double backgroundReflectionSpreadWidth, Double backgroundReflectionSpreadHeight, Long transferMode, Boolean compositeWithOriginal, Long extrasAppearance, Vector2 extrasOffset, Double extrasGroundLevel, Double extrasEmbedDepth) {
        this.backgroundReflectionInfluence = backgroundReflectionInfluence;
        this.backgroundReflectionSpreadHeight = backgroundReflectionSpreadHeight;
        this.backgroundReflectionSpreadWidth = backgroundReflectionSpreadWidth;
        this.color = color;
        this.compositeWithOriginal = compositeWithOriginal;
        this.drops = drops;
        this.extrasAppearance = extrasAppearance;
        this.extrasEmbedDepth = extrasEmbedDepth;
        this.extrasGroundLevel = extrasGroundLevel;
        this.extrasOffset = extrasOffset;
        this.extrasRandomSeed = null;
        this.opacity = opacity;
        this.sceneDepth = sceneDepth;
        this.size = size;
        this.speed = speed;
        this.spread = spread;
        this.transferMode = transferMode;
        this.wind = wind;
        this.windVariation = windVariation;
    }

    /**
     * Creates options for `CreateRainfallOptions` with positional values.
     */
    public CreateRainfallOptions(Double drops, Double size, Double sceneDepth, Double speed, Double wind, Double windVariation, Double spread, Color4 color, Double opacity, Double backgroundReflectionInfluence, Double backgroundReflectionSpreadWidth, Double backgroundReflectionSpreadHeight, Long transferMode, Boolean compositeWithOriginal, Long extrasAppearance, Vector2 extrasOffset, Double extrasGroundLevel, Double extrasEmbedDepth, Double extrasRandomSeed) {
        this.backgroundReflectionInfluence = backgroundReflectionInfluence;
        this.backgroundReflectionSpreadHeight = backgroundReflectionSpreadHeight;
        this.backgroundReflectionSpreadWidth = backgroundReflectionSpreadWidth;
        this.color = color;
        this.compositeWithOriginal = compositeWithOriginal;
        this.drops = drops;
        this.extrasAppearance = extrasAppearance;
        this.extrasEmbedDepth = extrasEmbedDepth;
        this.extrasGroundLevel = extrasGroundLevel;
        this.extrasOffset = extrasOffset;
        this.extrasRandomSeed = extrasRandomSeed;
        this.opacity = opacity;
        this.sceneDepth = sceneDepth;
        this.size = size;
        this.speed = speed;
        this.spread = spread;
        this.transferMode = transferMode;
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
     * Builder for {@link CreateRainfallOptions}.
     */
    public static final class Builder {
        private Double backgroundReflectionInfluence;
        private Double backgroundReflectionSpreadHeight;
        private Double backgroundReflectionSpreadWidth;
        private Color4 color;
        private Boolean compositeWithOriginal;
        private Double drops;
        private Long extrasAppearance;
        private Double extrasEmbedDepth;
        private Double extrasGroundLevel;
        private Vector2 extrasOffset;
        private Double extrasRandomSeed;
        private Double opacity;
        private Double sceneDepth;
        private Double size;
        private Double speed;
        private Double spread;
        private Long transferMode;
        private Double wind;
        private Double windVariation;

        /**
         * Influence % [range 0..100].
         */
        public Builder backgroundReflectionInfluence(Double value) {
            this.backgroundReflectionInfluence = value;
            return this;
        }

        /**
         * Spread Height [range 0..1000].
         */
        public Builder backgroundReflectionSpreadHeight(Double value) {
            this.backgroundReflectionSpreadHeight = value;
            return this;
        }

        /**
         * Spread Width [range 0..1000].
         */
        public Builder backgroundReflectionSpreadWidth(Double value) {
            this.backgroundReflectionSpreadWidth = value;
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
         * Drops [range 0..100000].
         */
        public Builder drops(Double value) {
            this.drops = value;
            return this;
        }

        /**
         * Appearance (0: Refracting, 1: Soft Solid).
         */
        public Builder extrasAppearance(Long value) {
            this.extrasAppearance = value;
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
         * Speed [range 0..20000].
         */
        public Builder speed(Double value) {
            this.speed = value;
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
         * Wind [range -10000..10000].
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
        public CreateRainfallOptions build() {
            return new CreateRainfallOptions(this);
        }
    }
}
