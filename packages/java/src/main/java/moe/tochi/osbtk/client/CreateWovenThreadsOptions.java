package moe.tochi.osbtk.client;

import moe.tochi.osbtk.model.Vector2;
import java.util.List;
import java.util.Map;

/**
 * Request to create the `Woven Threads` Generate effect.
 */
public final class CreateWovenThreadsOptions {
    /**
     * Center.
     */
    public final Vector2 center;
    /**
     * Coverage [range 0..100].
     */
    public final Double coverage;
    /**
     * Direction.
     */
    public final Double direction;
    /**
     * Height [range 1..1000].
     */
    public final Double height;
    /**
     * Overlaps [range 1..20].
     */
    public final Double overlaps;
    /**
     * Shadowing [range 0..100].
     */
    public final Double shadowing;
    /**
     * Texture [range 0..100].
     */
    public final Double texture;
    /**
     * Width [range 1..1000].
     */
    public final Double width;

    private CreateWovenThreadsOptions(Builder builder) {
        this.center = builder.center;
        this.coverage = builder.coverage;
        this.direction = builder.direction;
        this.height = builder.height;
        this.overlaps = builder.overlaps;
        this.shadowing = builder.shadowing;
        this.texture = builder.texture;
        this.width = builder.width;
    }

    /**
     * Creates options for `CreateWovenThreadsOptions` with positional values.
     */
    public CreateWovenThreadsOptions() {
        this.center = null;
        this.coverage = null;
        this.direction = null;
        this.height = null;
        this.overlaps = null;
        this.shadowing = null;
        this.texture = null;
        this.width = null;
    }

    /**
     * Creates options for `CreateWovenThreadsOptions` with positional values.
     */
    public CreateWovenThreadsOptions(Double width) {
        this.center = null;
        this.coverage = null;
        this.direction = null;
        this.height = null;
        this.overlaps = null;
        this.shadowing = null;
        this.texture = null;
        this.width = width;
    }

    /**
     * Creates options for `CreateWovenThreadsOptions` with positional values.
     */
    public CreateWovenThreadsOptions(Double width, Double height) {
        this.center = null;
        this.coverage = null;
        this.direction = null;
        this.height = height;
        this.overlaps = null;
        this.shadowing = null;
        this.texture = null;
        this.width = width;
    }

    /**
     * Creates options for `CreateWovenThreadsOptions` with positional values.
     */
    public CreateWovenThreadsOptions(Double width, Double height, Double overlaps) {
        this.center = null;
        this.coverage = null;
        this.direction = null;
        this.height = height;
        this.overlaps = overlaps;
        this.shadowing = null;
        this.texture = null;
        this.width = width;
    }

    /**
     * Creates options for `CreateWovenThreadsOptions` with positional values.
     */
    public CreateWovenThreadsOptions(Double width, Double height, Double overlaps, Double direction) {
        this.center = null;
        this.coverage = null;
        this.direction = direction;
        this.height = height;
        this.overlaps = overlaps;
        this.shadowing = null;
        this.texture = null;
        this.width = width;
    }

    /**
     * Creates options for `CreateWovenThreadsOptions` with positional values.
     */
    public CreateWovenThreadsOptions(Double width, Double height, Double overlaps, Double direction, Vector2 center) {
        this.center = center;
        this.coverage = null;
        this.direction = direction;
        this.height = height;
        this.overlaps = overlaps;
        this.shadowing = null;
        this.texture = null;
        this.width = width;
    }

    /**
     * Creates options for `CreateWovenThreadsOptions` with positional values.
     */
    public CreateWovenThreadsOptions(Double width, Double height, Double overlaps, Double direction, Vector2 center, Double coverage) {
        this.center = center;
        this.coverage = coverage;
        this.direction = direction;
        this.height = height;
        this.overlaps = overlaps;
        this.shadowing = null;
        this.texture = null;
        this.width = width;
    }

    /**
     * Creates options for `CreateWovenThreadsOptions` with positional values.
     */
    public CreateWovenThreadsOptions(Double width, Double height, Double overlaps, Double direction, Vector2 center, Double coverage, Double shadowing) {
        this.center = center;
        this.coverage = coverage;
        this.direction = direction;
        this.height = height;
        this.overlaps = overlaps;
        this.shadowing = shadowing;
        this.texture = null;
        this.width = width;
    }

    /**
     * Creates options for `CreateWovenThreadsOptions` with positional values.
     */
    public CreateWovenThreadsOptions(Double width, Double height, Double overlaps, Double direction, Vector2 center, Double coverage, Double shadowing, Double texture) {
        this.center = center;
        this.coverage = coverage;
        this.direction = direction;
        this.height = height;
        this.overlaps = overlaps;
        this.shadowing = shadowing;
        this.texture = texture;
        this.width = width;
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
     * Builder for {@link CreateWovenThreadsOptions}.
     */
    public static final class Builder {
        private Vector2 center;
        private Double coverage;
        private Double direction;
        private Double height;
        private Double overlaps;
        private Double shadowing;
        private Double texture;
        private Double width;

        /**
         * Center.
         */
        public Builder center(Vector2 value) {
            this.center = value;
            return this;
        }

        /**
         * Coverage [range 0..100].
         */
        public Builder coverage(Double value) {
            this.coverage = value;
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
         * Height [range 1..1000].
         */
        public Builder height(Double value) {
            this.height = value;
            return this;
        }

        /**
         * Overlaps [range 1..20].
         */
        public Builder overlaps(Double value) {
            this.overlaps = value;
            return this;
        }

        /**
         * Shadowing [range 0..100].
         */
        public Builder shadowing(Double value) {
            this.shadowing = value;
            return this;
        }

        /**
         * Texture [range 0..100].
         */
        public Builder texture(Double value) {
            this.texture = value;
            return this;
        }

        /**
         * Width [range 1..1000].
         */
        public Builder width(Double value) {
            this.width = value;
            return this;
        }

        /**
         * Builds the options.
         *
         * @return the built options
         */
        public CreateWovenThreadsOptions build() {
            return new CreateWovenThreadsOptions(this);
        }
    }
}
