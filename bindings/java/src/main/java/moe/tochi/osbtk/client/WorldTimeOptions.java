package moe.tochi.osbtk.client;

import moe.tochi.osbtk.model.World;
import java.util.List;

/**
 * A world active-selection query at a time.
 */
public final class WorldTimeOptions {
    /**
     * The query time in milliseconds (any time when omitted).
     */
    public final Double time;
    /**
     * The world to inspect.
     */
    public final World world;

    private WorldTimeOptions(Builder builder) {
        this.time = builder.time;
        this.world = builder.world;
    }

    /**
     * Creates options for `WorldTimeOptions` with positional values.
     */
    public WorldTimeOptions(World world) {
        java.util.Objects.requireNonNull(world, "world");
        this.time = null;
        this.world = world;
    }

    /**
     * Creates options for `WorldTimeOptions` with positional values.
     */
    public WorldTimeOptions(World world, Double time) {
        java.util.Objects.requireNonNull(world, "world");
        this.time = time;
        this.world = world;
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
     * Builder for {@link WorldTimeOptions}.
     */
    public static final class Builder {
        private Double time;
        private World world;

        /**
         * The query time in milliseconds (any time when omitted).
         */
        public Builder time(Double value) {
            this.time = value;
            return this;
        }

        /**
         * The world to inspect.
         */
        public Builder world(World value) {
            this.world = value;
            return this;
        }

        /**
         * Builds the options.
         *
         * @return the built options
         */
        public WorldTimeOptions build() {
            java.util.Objects.requireNonNull(world, "world");
            return new WorldTimeOptions(this);
        }
    }
}
