package moe.tochi.osbtk.client;

import moe.tochi.osbtk.model.Beatmap;
import java.util.List;
import java.util.Map;

/**
 * A diagnostics request for the beatmap model.
 */
public final class DiagnoseBeatmapOptions {
    /**
     * The beatmap model.
     */
    public final Beatmap beatmap;

    private DiagnoseBeatmapOptions(Builder builder) {
        this.beatmap = builder.beatmap;
    }

    /**
     * Creates options for `DiagnoseBeatmapOptions` with positional values.
     */
    public DiagnoseBeatmapOptions(Beatmap beatmap) {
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
     * Builder for {@link DiagnoseBeatmapOptions}.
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
        public DiagnoseBeatmapOptions build() {
            java.util.Objects.requireNonNull(beatmap, "beatmap");
            return new DiagnoseBeatmapOptions(this);
        }
    }
}
