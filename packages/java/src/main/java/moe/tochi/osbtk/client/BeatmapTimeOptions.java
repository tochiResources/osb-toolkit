package moe.tochi.osbtk.client;

import java.util.List;
import java.util.Map;

/**
 * A timing query against a beatmap model.
 */
public final class BeatmapTimeOptions {
    /**
     * The query time in milliseconds.
     */
    public final Double time;

    private BeatmapTimeOptions(Builder builder) {
        this.time = builder.time;
    }

    /**
     * Creates options for `BeatmapTimeOptions` with positional values.
     */
    public BeatmapTimeOptions(Double time) {
        java.util.Objects.requireNonNull(time, "time");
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
     * Builder for {@link BeatmapTimeOptions}.
     */
    public static final class Builder {
        private Double time;

        /**
         * The query time in milliseconds.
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
        public BeatmapTimeOptions build() {
            java.util.Objects.requireNonNull(time, "time");
            return new BeatmapTimeOptions(this);
        }
    }
}
