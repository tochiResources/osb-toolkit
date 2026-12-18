package moe.tochi.osbtk.client;

import moe.tochi.osbtk.model.Mapset;
import moe.tochi.osbtk.model.TimelineContext;
import java.util.List;
import java.util.Map;

/**
 * Wire request for `TimelineContext.assignMapset` with its payload fields.
 */
public final class TimelineContextAssignMapsetOptions {
    /**
     * The mapset to assign (replaces a same-named mapset).
     */
    public final Mapset mapset;
    /**
     * Whether to select the newly assigned mapset (default `true`).
     */
    public final Boolean select;
    /**
     * The timeline to update.
     */
    public final TimelineContext timeline;

    private TimelineContextAssignMapsetOptions(Builder builder) {
        this.mapset = builder.mapset;
        this.select = builder.select;
        this.timeline = builder.timeline;
    }

    /**
     * Creates options for `TimelineContextAssignMapsetOptions` with positional values.
     */
    public TimelineContextAssignMapsetOptions(TimelineContext timeline, Mapset mapset) {
        java.util.Objects.requireNonNull(timeline, "timeline");
        java.util.Objects.requireNonNull(mapset, "mapset");
        this.mapset = mapset;
        this.select = null;
        this.timeline = timeline;
    }

    /**
     * Creates options for `TimelineContextAssignMapsetOptions` with positional values.
     */
    public TimelineContextAssignMapsetOptions(TimelineContext timeline, Mapset mapset, Boolean select) {
        java.util.Objects.requireNonNull(timeline, "timeline");
        java.util.Objects.requireNonNull(mapset, "mapset");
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
     * Builder for {@link TimelineContextAssignMapsetOptions}.
     */
    public static final class Builder {
        private Mapset mapset;
        private Boolean select;
        private TimelineContext timeline;

        /**
         * The mapset to assign (replaces a same-named mapset).
         */
        public Builder mapset(Mapset value) {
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
        public Builder timeline(TimelineContext value) {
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
