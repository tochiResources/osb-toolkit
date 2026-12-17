package moe.tochi.osbtk.client;

import java.util.List;
import java.util.Map;

/**
 * A world distance query (LOD/DOF).
 */
public final class WorldDistanceOptions {
    /**
     * The distance in world units.
     */
    public final Double distance;

    private WorldDistanceOptions(Builder builder) {
        this.distance = builder.distance;
    }

    /**
     * Creates options for `WorldDistanceOptions` with positional values.
     */
    public WorldDistanceOptions(Double distance) {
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
     * Builder for {@link WorldDistanceOptions}.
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
        public WorldDistanceOptions build() {
            java.util.Objects.requireNonNull(distance, "distance");
            return new WorldDistanceOptions(this);
        }
    }
}
