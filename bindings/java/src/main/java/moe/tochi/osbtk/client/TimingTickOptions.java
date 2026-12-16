package moe.tochi.osbtk.client;

import moe.tochi.osbtk.model.Beatmap;
import java.util.List;

/**
 * A stateless `Beatmap.timingTicks` request.
 */
public final class TimingTickOptions {
    /**
     * The beatmap model.
     */
    public final Beatmap beatmap;
    /**
     * The range end time in milliseconds.
     */
    public final Double endTime;
    /**
     * The subdivision count per beat (for example `4` for quarter beats).
     */
    public final Integer snapDivisor;
    /**
     * The range start time in milliseconds.
     */
    public final Double startTime;

    private TimingTickOptions(Builder builder) {
        this.beatmap = builder.beatmap;
        this.endTime = builder.endTime;
        this.snapDivisor = builder.snapDivisor;
        this.startTime = builder.startTime;
    }

    /**
     * Creates options for `TimingTickOptions` with positional values.
     */
    public TimingTickOptions(Beatmap beatmap, Double endTime, Integer snapDivisor, Double startTime) {
        java.util.Objects.requireNonNull(beatmap, "beatmap");
        java.util.Objects.requireNonNull(endTime, "endTime");
        java.util.Objects.requireNonNull(snapDivisor, "snapDivisor");
        java.util.Objects.requireNonNull(startTime, "startTime");
        this.beatmap = beatmap;
        this.endTime = endTime;
        this.snapDivisor = snapDivisor;
        this.startTime = startTime;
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
     * Builder for {@link TimingTickOptions}.
     */
    public static final class Builder {
        private Beatmap beatmap;
        private Double endTime;
        private Integer snapDivisor;
        private Double startTime;

        /**
         * The beatmap model.
         */
        public Builder beatmap(Beatmap value) {
            this.beatmap = value;
            return this;
        }

        /**
         * The range end time in milliseconds.
         */
        public Builder endTime(Double value) {
            this.endTime = value;
            return this;
        }

        /**
         * The subdivision count per beat (for example `4` for quarter beats).
         */
        public Builder snapDivisor(Integer value) {
            this.snapDivisor = value;
            return this;
        }

        /**
         * The range start time in milliseconds.
         */
        public Builder startTime(Double value) {
            this.startTime = value;
            return this;
        }

        /**
         * Builds the options.
         *
         * @return the built options
         */
        public TimingTickOptions build() {
            java.util.Objects.requireNonNull(beatmap, "beatmap");
            java.util.Objects.requireNonNull(endTime, "endTime");
            java.util.Objects.requireNonNull(snapDivisor, "snapDivisor");
            java.util.Objects.requireNonNull(startTime, "startTime");
            return new TimingTickOptions(this);
        }
    }
}
