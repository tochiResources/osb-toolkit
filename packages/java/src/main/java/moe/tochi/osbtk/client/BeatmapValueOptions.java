package moe.tochi.osbtk.client;

import moe.tochi.osbtk.model.Beatmap;
import java.util.List;

/**
 * A request that carries a beatmap model for property inspection.
 */
public final class BeatmapValueOptions {
    /**
     * The beatmap model.
     */
    public final Beatmap beatmap;

    private BeatmapValueOptions(Builder builder) {
        this.beatmap = builder.beatmap;
    }

    /**
     * Creates options for `BeatmapValueOptions` with positional values.
     */
    public BeatmapValueOptions(Beatmap beatmap) {
        java.util.Objects.requireNonNull(beatmap, "beatmap");
        this.beatmap = beatmap;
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
     * Builder for {@link BeatmapValueOptions}.
     */
    public static final class Builder {
        private Beatmap beatmap;

        /**
         * The beatmap model.
         */
        public Builder beatmap(Beatmap value) {
            this.beatmap = value;
            return this;
        }

        /**
         * Builds the options.
         *
         * @return the built options
         */
        public BeatmapValueOptions build() {
            java.util.Objects.requireNonNull(beatmap, "beatmap");
            return new BeatmapValueOptions(this);
        }
    }
}
