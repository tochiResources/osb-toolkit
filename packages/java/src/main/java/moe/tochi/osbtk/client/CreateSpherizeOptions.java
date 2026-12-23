package moe.tochi.osbtk.client;

import moe.tochi.osbtk.model.Vector2;
import java.util.List;
import java.util.Map;

/**
 * Request to create the `Spherize` Distort effect.
 */
public final class CreateSpherizeOptions {
    /**
     * Center of Sphere.
     */
    public final Vector2 center;
    /**
     * Radius [range 0..2500].
     */
    public final Double radius;

    private CreateSpherizeOptions(Builder builder) {
        this.center = builder.center;
        this.radius = builder.radius;
    }

    /**
     * Creates options for `CreateSpherizeOptions` with positional values.
     */
    public CreateSpherizeOptions() {
        this.center = null;
        this.radius = null;
    }

    /**
     * Creates options for `CreateSpherizeOptions` with positional values.
     */
    public CreateSpherizeOptions(Double radius) {
        this.center = null;
        this.radius = radius;
    }

    /**
     * Creates options for `CreateSpherizeOptions` with positional values.
     */
    public CreateSpherizeOptions(Double radius, Vector2 center) {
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
     * Builder for {@link CreateSpherizeOptions}.
     */
    public static final class Builder {
        private Vector2 center;
        private Double radius;

        /**
         * Center of Sphere.
         */
        public Builder center(Vector2 value) {
            this.center = value;
            return this;
        }

        /**
         * Radius [range 0..2500].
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
        public CreateSpherizeOptions build() {
            return new CreateSpherizeOptions(this);
        }
    }
}
