package moe.tochi.osbtk.client;

import java.util.List;
import java.util.Map;

/**
 * A 3D camera distance query for DOF/LOD sampling.
 */
public final class Camera3dDistanceOptions {
    /**
     * The distance in world units.
     */
    public final Double distance;

    private Camera3dDistanceOptions(Builder builder) {
        this.distance = builder.distance;
    }

    /**
     * Creates options for `Camera3dDistanceOptions` with positional values.
     */
    public Camera3dDistanceOptions(Double distance) {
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
     * Builder for {@link Camera3dDistanceOptions}.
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
        public Camera3dDistanceOptions build() {
            java.util.Objects.requireNonNull(distance, "distance");
            return new Camera3dDistanceOptions(this);
        }
    }
}
