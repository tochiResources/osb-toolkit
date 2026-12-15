package moe.tochi.osbtk.client;

import moe.tochi.osbtk.model.BakeOptionsInput;
import moe.tochi.osbtk.model.WorldInput;
import java.util.List;

/**
 * Wire request for `World.generate` with its payload fields.
 */
public final class WorldGenerateOptions {
    /**
     * The bake options.
     */
    public final BakeOptionsInput options;
    /**
     * The world to bake.
     */
    public final WorldInput world;

    private WorldGenerateOptions(Builder builder) {
        this.options = builder.options;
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
     * Builder for {@link WorldGenerateOptions}.
     */
    public static final class Builder {
        private BakeOptionsInput options;
        private WorldInput world;

        /**
         * The bake options.
         */
        public Builder options(BakeOptionsInput value) {
            this.options = value;
            return this;
        }

        /**
         * The world to bake.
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
        public WorldGenerateOptions build() {
            java.util.Objects.requireNonNull(world, "world");
            return new WorldGenerateOptions(this);
        }
    }
}
