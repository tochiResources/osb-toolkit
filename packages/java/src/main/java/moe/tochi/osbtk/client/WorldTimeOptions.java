package moe.tochi.osbtk.client;

import java.util.List;
import java.util.Map;

/**
 * A world active-selection query at a time.
 */
public final class WorldTimeOptions {
    /**
     * The query time in milliseconds (any time when omitted).
     */
    public final Double time;

    private WorldTimeOptions(Builder builder) {
        this.time = builder.time;
    }

    /**
     * Creates options for `WorldTimeOptions` with positional values.
     */
    public WorldTimeOptions() {
        this.time = null;
    }

    /**
     * Creates options for `WorldTimeOptions` with positional values.
     */
    public WorldTimeOptions(Double time) {
        this.time = time;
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

        /**
         * The query time in milliseconds (any time when omitted).
         */
        public Builder time(Double value) {
            this.time = value;
            return this;
        }

        /**
         * Builds the options.
         *
         * @return the built options
         */
        public WorldTimeOptions build() {
            return new WorldTimeOptions(this);
        }
    }
}
