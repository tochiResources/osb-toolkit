package moe.tochi.osbtk.client;

import moe.tochi.osbtk.model.Beatmap;
import moe.tochi.osbtk.model.TimelineContext;
import java.util.List;
import java.util.Map;

/**
 * Wire request for `TimelineContext.assignDifficulty` with its payload fields.
 */
public final class TimelineContextAssignDifficultyOptions {
    /**
     * The `.osu` beatmap to assign as a difficulty.
     */
    public final Beatmap beatmap;
    /**
     * The target mapset name (defaults to the active mapset).
     */
    public final String mapset;
    /**
     * Whether to select the newly assigned difficulty (default `true`).
     */
    public final Boolean select;
    /**
     * The timeline to update.
     */
    public final TimelineContext timeline;

    private TimelineContextAssignDifficultyOptions(Builder builder) {
        this.beatmap = builder.beatmap;
        this.mapset = builder.mapset;
        this.select = builder.select;
        this.timeline = builder.timeline;
    }

    /**
     * Creates options for `TimelineContextAssignDifficultyOptions` with positional values.
     */
    public TimelineContextAssignDifficultyOptions(TimelineContext timeline, Beatmap beatmap) {
        java.util.Objects.requireNonNull(timeline, "timeline");
        java.util.Objects.requireNonNull(beatmap, "beatmap");
        this.beatmap = beatmap;
        this.mapset = null;
        this.select = null;
        this.timeline = timeline;
    }

    /**
     * Creates options for `TimelineContextAssignDifficultyOptions` with positional values.
     */
    public TimelineContextAssignDifficultyOptions(TimelineContext timeline, Beatmap beatmap, String mapset) {
        java.util.Objects.requireNonNull(timeline, "timeline");
        java.util.Objects.requireNonNull(beatmap, "beatmap");
        this.beatmap = beatmap;
        this.mapset = mapset;
        this.select = null;
        this.timeline = timeline;
    }

    /**
     * Creates options for `TimelineContextAssignDifficultyOptions` with positional values.
     */
    public TimelineContextAssignDifficultyOptions(TimelineContext timeline, Beatmap beatmap, String mapset, Boolean select) {
        java.util.Objects.requireNonNull(timeline, "timeline");
        java.util.Objects.requireNonNull(beatmap, "beatmap");
        this.beatmap = beatmap;
        this.mapset = mapset;
        this.select = select;
        this.timeline = timeline;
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
     * Builder for {@link TimelineContextAssignDifficultyOptions}.
     */
    public static final class Builder {
        private Beatmap beatmap;
        private String mapset;
        private Boolean select;
        private TimelineContext timeline;

        /**
         * The `.osu` beatmap to assign as a difficulty.
         */
        public Builder beatmap(Beatmap value) {
            this.beatmap = value;
            return this;
        }

        /**
         * The target mapset name (defaults to the active mapset).
         */
        public Builder mapset(String value) {
            this.mapset = value;
            return this;
        }

        /**
         * Whether to select the newly assigned difficulty (default `true`).
         */
        public Builder select(Boolean value) {
            this.select = value;
            return this;
        }

        /**
         * The timeline to update.
         */
        public Builder timeline(TimelineContext value) {
            this.timeline = value;
            return this;
        }

        /**
         * Builds the options.
         *
         * @return the built options
         */
        public TimelineContextAssignDifficultyOptions build() {
            java.util.Objects.requireNonNull(beatmap, "beatmap");
            java.util.Objects.requireNonNull(timeline, "timeline");
            return new TimelineContextAssignDifficultyOptions(this);
        }
    }
}
