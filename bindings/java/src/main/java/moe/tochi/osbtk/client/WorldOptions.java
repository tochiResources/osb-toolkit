package moe.tochi.osbtk.client;

import moe.tochi.osbtk.model.WorldInput;
import java.util.List;

/**
 * A world inspection request.
 */
public final class WorldOptions {
    /**
     * The world to inspect.
     */
    public final WorldInput world;

    private WorldOptions(Builder builder) {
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
     * Builder for {@link WorldOptions}.
     */
    public static final class Builder {
        private WorldInput world;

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
        public WorldOptions build() {
            java.util.Objects.requireNonNull(world, "world");
            return new WorldOptions(this);
        }
    }
}
