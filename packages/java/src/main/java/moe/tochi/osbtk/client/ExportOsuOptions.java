package moe.tochi.osbtk.client;

import moe.tochi.osbtk.model.Beatmap;
import java.util.List;
import java.util.Map;

/**
 * A request to export a beatmap as `.osu` text.
 */
public final class ExportOsuOptions {
    /**
     * The beatmap to serialize.
     */
    public final Beatmap beatmap;

    private ExportOsuOptions(Builder builder) {
        this.beatmap = builder.beatmap;
    }

    /**
     * Creates options for `ExportOsuOptions` with positional values.
     */
    public ExportOsuOptions(Beatmap beatmap) {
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
     * Builder for {@link ExportOsuOptions}.
     */
    public static final class Builder {
        private Beatmap beatmap;

        /**
         * The beatmap to serialize.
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
        public ExportOsuOptions build() {
            java.util.Objects.requireNonNull(beatmap, "beatmap");
            return new ExportOsuOptions(this);
        }
    }
}
