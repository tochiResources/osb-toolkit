package moe.tochi.osbtk.client;

import java.util.List;
import java.util.Map;

/**
 * A 2D camera distance query for DOF/LOD sampling.
 */
public final class Camera2dDistanceOptions {
    /**
     * The distance in world units.
     */
    public final Double distance;

    private Camera2dDistanceOptions(Builder builder) {
        this.distance = builder.distance;
    }

    /**
     * Creates options for `Camera2dDistanceOptions` with positional values.
     */
    public Camera2dDistanceOptions(Double distance) {
        java.util.Objects.requireNonNull(distance, "distance");
        this.distance = distance;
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
     * Builder for {@link Camera2dDistanceOptions}.
     */
    public static final class Builder {
        private Double distance;

        /**
         * The distance in world units.
         */
        public Builder distance(Double value) {
            this.distance = value;
            return this;
        }

        /**
         * Builds the options.
         *
         * @return the built options
         */
        public Camera2dDistanceOptions build() {
            java.util.Objects.requireNonNull(distance, "distance");
            return new Camera2dDistanceOptions(this);
        }
    }
}
