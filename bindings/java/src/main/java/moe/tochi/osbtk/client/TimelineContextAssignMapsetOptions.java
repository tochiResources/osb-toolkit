package moe.tochi.osbtk.client;

import moe.tochi.osbtk.model.MapsetInput;
import moe.tochi.osbtk.model.TimelineContextInput;
import java.util.List;

/**
 * Wire request for `TimelineContext.assignMapset` with its payload fields.
 */
public final class TimelineContextAssignMapsetOptions {
    /**
     * The mapset to assign (replaces a same-named mapset).
     */
    public final MapsetInput mapset;
    /**
     * Whether to select the newly assigned mapset (default `true`).
     */
    public final Boolean select;
    /**
     * The timeline to update.
     */
    public final TimelineContextInput timeline;

    private TimelineContextAssignMapsetOptions(Builder builder) {
        this.mapset = builder.mapset;
        this.select = builder.select;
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
     * Builder for {@link TimelineContextAssignMapsetOptions}.
     */
    public static final class Builder {
        private MapsetInput mapset;
        private Boolean select;
        private TimelineContextInput timeline;

        /**
         * The mapset to assign (replaces a same-named mapset).
         */
        public Builder mapset(MapsetInput value) {
            this.mapset = value;
            return this;
        }

        /**
         * Whether to select the newly assigned mapset (default `true`).
         */
        public Builder select(Boolean value) {
            this.select = value;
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
        public TimelineContextAssignMapsetOptions build() {
            java.util.Objects.requireNonNull(mapset, "mapset");
            java.util.Objects.requireNonNull(timeline, "timeline");
            return new TimelineContextAssignMapsetOptions(this);
        }
    }
}
