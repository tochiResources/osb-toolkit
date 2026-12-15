package moe.tochi.osbtk.client;

import moe.tochi.osbtk.model.WorldInput;
import java.util.List;

/**
 * A world distance query (LOD/DOF).
 */
public final class WorldDistanceOptions {
    /**
     * The distance in world units.
     */
    public final Double distance;
    /**
     * The world to inspect.
     */
    public final WorldInput world;

    private WorldDistanceOptions(Builder builder) {
        this.distance = builder.distance;
        this.world = builder.world;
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
        private WorldInput world;

        /**
         * The distance in world units.
         */
        public Builder distance(Double value) {
            this.distance = value;
            return this;
        }

        /**
         * The world to inspect.
         */
        public Builder world(WorldInput value) {
            this.world = value;
            return this;
        }

        /**
         * Builds the options.
         *
         * @return the built options
         */
        public WorldDistanceOptions build() {
            java.util.Objects.requireNonNull(distance, "distance");
            java.util.Objects.requireNonNull(world, "world");
            return new WorldDistanceOptions(this);
        }
    }
}
