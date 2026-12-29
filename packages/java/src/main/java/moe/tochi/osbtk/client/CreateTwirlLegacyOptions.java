package moe.tochi.osbtk.client;

import moe.tochi.osbtk.model.Vector2;
import java.util.List;
import java.util.Map;

/**
 * Request to create the `Twirl (Legacy)` Distort effect.
 */
public final class CreateTwirlLegacyOptions {
    /**
     * Angle.
     */
    public final Double angle;
    /**
     * Twirl Center.
     */
    public final Vector2 center;
    /**
     * Twirl Radius [range 0..100].
     */
    public final Double radius;

    private CreateTwirlLegacyOptions(Builder builder) {
        this.angle = builder.angle;
        this.center = builder.center;
        this.radius = builder.radius;
    }

    /**
     * Creates options for `CreateTwirlLegacyOptions` with positional values.
     */
    public CreateTwirlLegacyOptions() {
        this.angle = null;
        this.center = null;
        this.radius = null;
    }

    /**
     * Creates options for `CreateTwirlLegacyOptions` with positional values.
     */
    public CreateTwirlLegacyOptions(Double angle) {
        this.angle = angle;
        this.center = null;
        this.radius = null;
    }

    /**
     * Creates options for `CreateTwirlLegacyOptions` with positional values.
     */
    public CreateTwirlLegacyOptions(Double angle, Double radius) {
        this.angle = angle;
        this.center = null;
        this.radius = radius;
    }

    /**
     * Creates options for `CreateTwirlLegacyOptions` with positional values.
     */
    public CreateTwirlLegacyOptions(Double angle, Double radius, Vector2 center) {
        this.angle = angle;
        this.center = center;
        this.radius = radius;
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
     * Builder for {@link CreateTwirlLegacyOptions}.
     */
    public static final class Builder {
        private Double angle;
        private Vector2 center;
        private Double radius;

        /**
         * Angle.
         */
        public Builder angle(Double value) {
            this.angle = value;
            return this;
        }

        /**
         * Twirl Center.
         */
        public Builder center(Vector2 value) {
            this.center = value;
            return this;
        }

        /**
         * Twirl Radius [range 0..100].
         */
        public Builder radius(Double value) {
            this.radius = value;
            return this;
        }

        /**
         * Builds the options.
         *
         * @return the built options
         */
        public CreateTwirlLegacyOptions build() {
            return new CreateTwirlLegacyOptions(this);
        }
    }
}
