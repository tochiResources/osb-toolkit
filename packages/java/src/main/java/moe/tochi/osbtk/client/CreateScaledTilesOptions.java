package moe.tochi.osbtk.client;

import moe.tochi.osbtk.model.Vector2;
import java.util.List;
import java.util.Map;

/**
 * Request to create the `Scaled Tiles` Distort effect.
 */
public final class CreateScaledTilesOptions {
    /**
     * Blend w. Original [range 0..100].
     */
    public final Double blendWithOriginal;
    /**
     * Center.
     */
    public final Vector2 center;
    /**
     * Scale [range 1..10000].
     */
    public final Double scale;

    private CreateScaledTilesOptions(Builder builder) {
        this.blendWithOriginal = builder.blendWithOriginal;
        this.center = builder.center;
        this.scale = builder.scale;
    }

    /**
     * Creates options for `CreateScaledTilesOptions` with positional values.
     */
    public CreateScaledTilesOptions() {
        this.blendWithOriginal = null;
        this.center = null;
        this.scale = null;
    }

    /**
     * Creates options for `CreateScaledTilesOptions` with positional values.
     */
    public CreateScaledTilesOptions(Double scale) {
        this.blendWithOriginal = null;
        this.center = null;
        this.scale = scale;
    }

    /**
     * Creates options for `CreateScaledTilesOptions` with positional values.
     */
    public CreateScaledTilesOptions(Double scale, Vector2 center) {
        this.blendWithOriginal = null;
        this.center = center;
        this.scale = scale;
    }

    /**
     * Creates options for `CreateScaledTilesOptions` with positional values.
     */
    public CreateScaledTilesOptions(Double scale, Vector2 center, Double blendWithOriginal) {
        this.blendWithOriginal = blendWithOriginal;
        this.center = center;
        this.scale = scale;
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
     * Builder for {@link CreateScaledTilesOptions}.
     */
    public static final class Builder {
        private Double blendWithOriginal;
        private Vector2 center;
        private Double scale;

        /**
         * Blend w. Original [range 0..100].
         */
        public Builder blendWithOriginal(Double value) {
            this.blendWithOriginal = value;
            return this;
        }

        /**
         * Center.
         */
        public Builder center(Vector2 value) {
            this.center = value;
            return this;
        }

        /**
         * Scale [range 1..10000].
         */
        public Builder scale(Double value) {
            this.scale = value;
            return this;
        }

        /**
         * Builds the options.
         *
         * @return the built options
         */
        public CreateScaledTilesOptions build() {
            return new CreateScaledTilesOptions(this);
        }
    }
}
