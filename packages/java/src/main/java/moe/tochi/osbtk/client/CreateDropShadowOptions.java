package moe.tochi.osbtk.client;

import moe.tochi.osbtk.model.Color4;
import java.util.List;
import java.util.Map;

/**
 * Request to create the `Drop Shadow` Perspective effect.
 */
public final class CreateDropShadowOptions {
    /**
     * Shadow Color.
     */
    public final Color4 color;
    /**
     * Direction.
     */
    public final Double direction;
    /**
     * Distance [range 0..32000].
     */
    public final Double distance;
    /**
     * Opacity [range 0..100].
     */
    public final Double opacity;
    /**
     * Shadow Only.
     */
    public final Boolean shadowOnly;
    /**
     * Softness [range 0..30000].
     */
    public final Double softness;

    private CreateDropShadowOptions(Builder builder) {
        this.color = builder.color;
        this.direction = builder.direction;
        this.distance = builder.distance;
        this.opacity = builder.opacity;
        this.shadowOnly = builder.shadowOnly;
        this.softness = builder.softness;
    }

    /**
     * Creates options for `CreateDropShadowOptions` with positional values.
     */
    public CreateDropShadowOptions() {
        this.color = null;
        this.direction = null;
        this.distance = null;
        this.opacity = null;
        this.shadowOnly = null;
        this.softness = null;
    }

    /**
     * Creates options for `CreateDropShadowOptions` with positional values.
     */
    public CreateDropShadowOptions(Color4 color) {
        this.color = color;
        this.direction = null;
        this.distance = null;
        this.opacity = null;
        this.shadowOnly = null;
        this.softness = null;
    }

    /**
     * Creates options for `CreateDropShadowOptions` with positional values.
     */
    public CreateDropShadowOptions(Color4 color, Double opacity) {
        this.color = color;
        this.direction = null;
        this.distance = null;
        this.opacity = opacity;
        this.shadowOnly = null;
        this.softness = null;
    }

    /**
     * Creates options for `CreateDropShadowOptions` with positional values.
     */
    public CreateDropShadowOptions(Color4 color, Double opacity, Double direction) {
        this.color = color;
        this.direction = direction;
        this.distance = null;
        this.opacity = opacity;
        this.shadowOnly = null;
        this.softness = null;
    }

    /**
     * Creates options for `CreateDropShadowOptions` with positional values.
     */
    public CreateDropShadowOptions(Color4 color, Double opacity, Double direction, Double distance) {
        this.color = color;
        this.direction = direction;
        this.distance = distance;
        this.opacity = opacity;
        this.shadowOnly = null;
        this.softness = null;
    }

    /**
     * Creates options for `CreateDropShadowOptions` with positional values.
     */
    public CreateDropShadowOptions(Color4 color, Double opacity, Double direction, Double distance, Double softness) {
        this.color = color;
        this.direction = direction;
        this.distance = distance;
        this.opacity = opacity;
        this.shadowOnly = null;
        this.softness = softness;
    }

    /**
     * Creates options for `CreateDropShadowOptions` with positional values.
     */
    public CreateDropShadowOptions(Color4 color, Double opacity, Double direction, Double distance, Double softness, Boolean shadowOnly) {
        this.color = color;
        this.direction = direction;
        this.distance = distance;
        this.opacity = opacity;
        this.shadowOnly = shadowOnly;
        this.softness = softness;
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
     * Builder for {@link CreateDropShadowOptions}.
     */
    public static final class Builder {
        private Color4 color;
        private Double direction;
        private Double distance;
        private Double opacity;
        private Boolean shadowOnly;
        private Double softness;

        /**
         * Shadow Color.
         */
        public Builder color(Color4 value) {
            this.color = value;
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
         * Distance [range 0..32000].
         */
        public Builder distance(Double value) {
            this.distance = value;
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
         * Shadow Only.
         */
        public Builder shadowOnly(Boolean value) {
            this.shadowOnly = value;
            return this;
        }

        /**
         * Softness [range 0..30000].
         */
        public Builder softness(Double value) {
            this.softness = value;
            return this;
        }

        /**
         * Builds the options.
         *
         * @return the built options
         */
        public CreateDropShadowOptions build() {
            return new CreateDropShadowOptions(this);
        }
    }
}
