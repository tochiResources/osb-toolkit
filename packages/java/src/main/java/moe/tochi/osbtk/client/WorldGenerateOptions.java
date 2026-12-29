package moe.tochi.osbtk.client;

import moe.tochi.osbtk.model.BakeOptions;
import java.util.List;
import java.util.Map;

/**
 * Wire request for `World.generate` with its payload fields.
 */
public final class WorldGenerateOptions {
    /**
     * The bake options.
     */
    public final BakeOptions options;

    private WorldGenerateOptions(Builder builder) {
        this.options = builder.options;
    }

    /**
     * Creates options for `WorldGenerateOptions` with positional values.
     */
    public WorldGenerateOptions() {
        this.options = null;
    }

    /**
     * Creates options for `WorldGenerateOptions` with positional values.
     */
    public WorldGenerateOptions(BakeOptions options) {
        this.options = options;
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

        /**
         * The bake options.
         */
        public Builder options(BakeOptions value) {
            this.options = value;
            return this;
        }

        /**
         * Builds the options.
         *
         * @return the built options
         */
        public WorldGenerateOptions build() {
            return new WorldGenerateOptions(this);
        }
    }
}
