package moe.tochi.osbtk.client;

import moe.tochi.osbtk.model.Beatmap;
import java.util.List;

/**
 * A value request carrying a beatmap.
 */
public final class BeatmapValueOptions {
    /**
     * The beatmap model.
     */
    public final Beatmap beatmap;

    private BeatmapValueOptions(Builder builder) {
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

        public BeatmapValueOptions build() {
            java.util.Objects.requireNonNull(beatmap, "beatmap");
            return new BeatmapValueOptions(this);
        }
    }
}
