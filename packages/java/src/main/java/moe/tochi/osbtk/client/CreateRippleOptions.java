package moe.tochi.osbtk.client;

import moe.tochi.osbtk.model.Vector2;
import java.util.List;
import java.util.Map;

/**
 * Request to create the `Ripple` Distort effect.
 */
public final class CreateRippleOptions {
    /**
     * Center of Ripple.
     */
    public final Vector2 center;
    /**
     * Type of Conversion (0: Asymmetric, 1: Symmetric).
     */
    public final Long conversion;
    /**
     * Ripple Phase.
     */
    public final Double phase;
    /**
     * Radius [range 0..100].
     */
    public final Double radius;
    /**
     * Wave Speed [range -15..15].
     */
    public final Double speed;
    /**
     * Wave Height [range 0..400].
     */
    public final Double waveHeight;
    /**
     * Wave Width [range 1..1000].
     */
    public final Double waveWidth;

    private CreateRippleOptions(Builder builder) {
        this.center = builder.center;
        this.conversion = builder.conversion;
        this.phase = builder.phase;
        this.radius = builder.radius;
        this.speed = builder.speed;
        this.waveHeight = builder.waveHeight;
        this.waveWidth = builder.waveWidth;
    }

    /**
     * Creates options for `CreateRippleOptions` with positional values.
     */
    public CreateRippleOptions() {
        this.center = null;
        this.conversion = null;
        this.phase = null;
        this.radius = null;
        this.speed = null;
        this.waveHeight = null;
        this.waveWidth = null;
    }

    /**
     * Creates options for `CreateRippleOptions` with positional values.
     */
    public CreateRippleOptions(Double radius) {
        this.center = null;
        this.conversion = null;
        this.phase = null;
        this.radius = radius;
        this.speed = null;
        this.waveHeight = null;
        this.waveWidth = null;
    }

    /**
     * Creates options for `CreateRippleOptions` with positional values.
     */
    public CreateRippleOptions(Double radius, Vector2 center) {
        this.center = center;
        this.conversion = null;
        this.phase = null;
        this.radius = radius;
        this.speed = null;
        this.waveHeight = null;
        this.waveWidth = null;
    }

    /**
     * Creates options for `CreateRippleOptions` with positional values.
     */
    public CreateRippleOptions(Double radius, Vector2 center, Long conversion) {
        this.center = center;
        this.conversion = conversion;
        this.phase = null;
        this.radius = radius;
        this.speed = null;
        this.waveHeight = null;
        this.waveWidth = null;
    }

    /**
     * Creates options for `CreateRippleOptions` with positional values.
     */
    public CreateRippleOptions(Double radius, Vector2 center, Long conversion, Double speed) {
        this.center = center;
        this.conversion = conversion;
        this.phase = null;
        this.radius = radius;
        this.speed = speed;
        this.waveHeight = null;
        this.waveWidth = null;
    }

    /**
     * Creates options for `CreateRippleOptions` with positional values.
     */
    public CreateRippleOptions(Double radius, Vector2 center, Long conversion, Double speed, Double waveWidth) {
        this.center = center;
        this.conversion = conversion;
        this.phase = null;
        this.radius = radius;
        this.speed = speed;
        this.waveHeight = null;
        this.waveWidth = waveWidth;
    }

    /**
     * Creates options for `CreateRippleOptions` with positional values.
     */
    public CreateRippleOptions(Double radius, Vector2 center, Long conversion, Double speed, Double waveWidth, Double waveHeight) {
        this.center = center;
        this.conversion = conversion;
        this.phase = null;
        this.radius = radius;
        this.speed = speed;
        this.waveHeight = waveHeight;
        this.waveWidth = waveWidth;
    }

    /**
     * Creates options for `CreateRippleOptions` with positional values.
     */
    public CreateRippleOptions(Double radius, Vector2 center, Long conversion, Double speed, Double waveWidth, Double waveHeight, Double phase) {
        this.center = center;
        this.conversion = conversion;
        this.phase = phase;
        this.radius = radius;
        this.speed = speed;
        this.waveHeight = waveHeight;
        this.waveWidth = waveWidth;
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
     * Builder for {@link CreateRippleOptions}.
     */
    public static final class Builder {
        private Vector2 center;
        private Long conversion;
        private Double phase;
        private Double radius;
        private Double speed;
        private Double waveHeight;
        private Double waveWidth;

        /**
         * Center of Ripple.
         */
        public Builder center(Vector2 value) {
            this.center = value;
            return this;
        }

        /**
         * Type of Conversion (0: Asymmetric, 1: Symmetric).
         */
        public Builder conversion(Long value) {
            this.conversion = value;
            return this;
        }

        /**
         * Ripple Phase.
         */
        public Builder phase(Double value) {
            this.phase = value;
            return this;
        }

        /**
         * Radius [range 0..100].
         */
        public Builder radius(Double value) {
            this.radius = value;
            return this;
        }

        /**
         * Wave Speed [range -15..15].
         */
        public Builder speed(Double value) {
            this.speed = value;
            return this;
        }

        /**
         * Wave Height [range 0..400].
         */
        public Builder waveHeight(Double value) {
            this.waveHeight = value;
            return this;
        }

        /**
         * Wave Width [range 1..1000].
         */
        public Builder waveWidth(Double value) {
            this.waveWidth = value;
            return this;
        }

        /**
         * Builds the options.
         *
         * @return the built options
         */
        public CreateRippleOptions build() {
            return new CreateRippleOptions(this);
        }
    }
}
