package moe.tochi.osbtk.client;

import moe.tochi.osbtk.model.Beatmap;
import java.util.List;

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

    public static Builder builder() {
        return new Builder();
    }

    public static final class Builder {
        private Beatmap beatmap;

        public Builder beatmap(Beatmap value) {
            this.beatmap = value;
            return this;
        }

        public DiagnoseBeatmapOptions build() {
            java.util.Objects.requireNonNull(beatmap, "beatmap");
            return new DiagnoseBeatmapOptions(this);
        }
    }
}
