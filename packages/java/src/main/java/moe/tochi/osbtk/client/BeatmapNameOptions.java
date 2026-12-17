package moe.tochi.osbtk.client;

import java.util.List;
import java.util.Map;

/**
 * A request naming a beatmap difficulty.
 */
public final class BeatmapNameOptions {
    /**
     * The beatmap difficulty name (`version`).
     */
    public final String name;

    private BeatmapNameOptions(Builder builder) {
        this.name = builder.name;
    }

    /**
     * Creates options for `BeatmapNameOptions` with positional values.
     */
    public BeatmapNameOptions(String name) {
        java.util.Objects.requireNonNull(name, "name");
        this.name = name;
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
     * Builder for {@link BeatmapNameOptions}.
     */
    public static final class Builder {
        private String name;

        /**
         * The beatmap difficulty name (`version`).
         */
        public Builder name(String value) {
            this.name = value;
            return this;
        }

        /**
         * Builds the options.
         *
         * @return the built options
         */
        public BeatmapNameOptions build() {
            java.util.Objects.requireNonNull(name, "name");
            return new BeatmapNameOptions(this);
        }
    }
}
