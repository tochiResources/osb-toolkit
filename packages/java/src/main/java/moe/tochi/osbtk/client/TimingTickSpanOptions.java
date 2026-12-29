package moe.tochi.osbtk.client;

import java.util.List;
import java.util.Map;

/**
 * A runtime `Generator.timingTicks` request against the active beatmap.
 */
public final class TimingTickSpanOptions {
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

    private TimingTickSpanOptions(Builder builder) {
        this.endTime = builder.endTime;
        this.snapDivisor = builder.snapDivisor;
        this.startTime = builder.startTime;
    }

    /**
     * Creates options for `TimingTickSpanOptions` with positional values.
     */
    public TimingTickSpanOptions(Double startTime, Double endTime, Integer snapDivisor) {
        java.util.Objects.requireNonNull(startTime, "startTime");
        java.util.Objects.requireNonNull(endTime, "endTime");
        java.util.Objects.requireNonNull(snapDivisor, "snapDivisor");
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
     * Builder for {@link TimingTickSpanOptions}.
     */
    public static final class Builder {
        private Double endTime;
        private Integer snapDivisor;
        private Double startTime;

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
        public TimingTickSpanOptions build() {
            java.util.Objects.requireNonNull(endTime, "endTime");
            java.util.Objects.requireNonNull(snapDivisor, "snapDivisor");
            java.util.Objects.requireNonNull(startTime, "startTime");
            return new TimingTickSpanOptions(this);
        }
    }
}
