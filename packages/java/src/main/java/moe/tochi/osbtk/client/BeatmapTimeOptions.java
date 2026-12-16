package moe.tochi.osbtk.client;

import moe.tochi.osbtk.model.Beatmap;
import java.util.List;

/**
 * A timing query against a beatmap model.
 */
public final class BeatmapTimeOptions {
    /**
     * The beatmap model whose timing is queried.
     */
    public final Beatmap beatmap;
    /**
     * The query time in milliseconds.
     */
    public final Double time;

    private BeatmapTimeOptions(Builder builder) {
        this.beatmap = builder.beatmap;
        this.time = builder.time;
    }

    /**
     * Creates options for `BeatmapTimeOptions` with positional values.
     */
    public BeatmapTimeOptions(Beatmap beatmap, Double time) {
        java.util.Objects.requireNonNull(beatmap, "beatmap");
        java.util.Objects.requireNonNull(time, "time");
        this.beatmap = beatmap;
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
        private Beatmap beatmap;
        private Double time;

        /**
         * The beatmap model whose timing is queried.
         */
        public Builder beatmap(Beatmap value) {
            this.beatmap = value;
            return this;
        }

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
            java.util.Objects.requireNonNull(beatmap, "beatmap");
            java.util.Objects.requireNonNull(time, "time");
            return new BeatmapTimeOptions(this);
        }
    }
}
