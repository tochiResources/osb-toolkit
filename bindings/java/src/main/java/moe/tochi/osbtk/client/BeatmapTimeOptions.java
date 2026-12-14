package moe.tochi.osbtk.client;

import moe.tochi.osbtk.model.Beatmap;
import java.util.List;

/**
 * A `Beatmap.*` value query.
 */
public final class BeatmapTimeOptions {
    /**
     * The beatmap value.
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

    public static Builder builder() {
        return new Builder();
    }

    public static final class Builder {
        private Beatmap beatmap;
        private Double time;

        public Builder beatmap(Beatmap value) {
            this.beatmap = value;
            return this;
        }

        public Builder time(Double value) {
            this.time = value;
            return this;
        }

        public BeatmapTimeOptions build() {
            java.util.Objects.requireNonNull(beatmap, "beatmap");
            java.util.Objects.requireNonNull(time, "time");
            return new BeatmapTimeOptions(this);
        }
    }
}
