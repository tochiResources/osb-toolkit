package moe.tochi.osbtk.client;

import moe.tochi.osbtk.model.BakeOptions;
import moe.tochi.osbtk.model.World;
import java.util.List;

/**
 * Wire request for `World.generate` with its payload fields.
 */
public final class WorldGenerateOptions {
    /**
     * The bake options.
     */
    public final BakeOptions options;
    /**
     * The world to bake.
     */
    public final World world;

    private WorldGenerateOptions(Builder builder) {
        this.options = builder.options;
        this.world = builder.world;
    }

    /**
     * Creates options for `WorldGenerateOptions` with positional values.
     */
    public WorldGenerateOptions(World world) {
        java.util.Objects.requireNonNull(world, "world");
        this.options = null;
        this.world = world;
    }

    /**
     * Creates options for `WorldGenerateOptions` with positional values.
     */
    public WorldGenerateOptions(World world, BakeOptions options) {
        java.util.Objects.requireNonNull(world, "world");
        this.options = options;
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
     * Builder for {@link WorldGenerateOptions}.
     */
    public static final class Builder {
        private BakeOptions options;
        private World world;

        /**
         * The bake options.
         */
        public Builder options(BakeOptions value) {
            this.options = value;
            return this;
        }

        /**
         * The world to bake.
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
        public WorldGenerateOptions build() {
            java.util.Objects.requireNonNull(world, "world");
            return new WorldGenerateOptions(this);
        }
    }
}
