package moe.tochi.osbtk.client;

import moe.tochi.osbtk.model.World;
import java.util.List;

/**
 * A world inspection request.
 */
public final class WorldOptions {
    /**
     * The world to inspect.
     */
    public final World world;

    private WorldOptions(Builder builder) {
        this.world = builder.world;
    }

    /**
     * Creates options for `WorldOptions` with positional values.
     */
    public WorldOptions(World world) {
        java.util.Objects.requireNonNull(world, "world");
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
     * Builder for {@link WorldOptions}.
     */
    public static final class Builder {
        private World world;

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
        public WorldOptions build() {
            java.util.Objects.requireNonNull(world, "world");
            return new WorldOptions(this);
        }
    }
}
