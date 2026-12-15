package moe.tochi.osbtk.client;

import moe.tochi.osbtk.model.TimelineContextInput;
import java.util.List;

/**
 * Wire request for `TimelineContext.selectDifficulty` with its payload fields.
 */
public final class TimelineContextSelectDifficultyOptions {
    /**
     * The difficulty name (`.osu` `version`) to activate.
     */
    public final String difficulty;
    /**
     * The mapset name (defaults to the active mapset).
     */
    public final String mapset;
    /**
     * The timeline to update.
     */
    public final TimelineContextInput timeline;

    private TimelineContextSelectDifficultyOptions(Builder builder) {
        this.difficulty = builder.difficulty;
        this.mapset = builder.mapset;
        this.timeline = builder.timeline;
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
     * Builder for {@link TimelineContextSelectDifficultyOptions}.
     */
    public static final class Builder {
        private String difficulty;
        private String mapset;
        private TimelineContextInput timeline;

        /**
         * The difficulty name (`.osu` `version`) to activate.
         */
        public Builder difficulty(String value) {
            this.difficulty = value;
            return this;
        }

        /**
         * The mapset name (defaults to the active mapset).
         */
        public Builder mapset(String value) {
            this.mapset = value;
            return this;
        }

        /**
         * The timeline to update.
         */
        public Builder timeline(TimelineContextInput value) {
            this.timeline = value;
            return this;
        }

        /**
         * Builds the options.
         *
         * @return the built options
         */
        public TimelineContextSelectDifficultyOptions build() {
            java.util.Objects.requireNonNull(difficulty, "difficulty");
            java.util.Objects.requireNonNull(timeline, "timeline");
            return new TimelineContextSelectDifficultyOptions(this);
        }
    }
}
