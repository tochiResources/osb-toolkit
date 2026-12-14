package moe.tochi.osbtk.client;

import moe.tochi.osbtk.model.Beatmap;
import java.util.List;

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

    public static Builder builder() {
        return new Builder();
    }

    public static final class Builder {
        private Beatmap beatmap;

        public Builder beatmap(Beatmap value) {
            this.beatmap = value;
            return this;
        }

        public ExportOsuOptions build() {
            java.util.Objects.requireNonNull(beatmap, "beatmap");
            return new ExportOsuOptions(this);
        }
    }
}
