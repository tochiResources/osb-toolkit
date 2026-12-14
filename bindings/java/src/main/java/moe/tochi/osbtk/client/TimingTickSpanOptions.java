package moe.tochi.osbtk.client;

import java.util.List;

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

    public static Builder builder() {
        return new Builder();
    }

    public static final class Builder {
        private Double endTime;
        private Integer snapDivisor;
        private Double startTime;

        public Builder endTime(Double value) {
            this.endTime = value;
            return this;
        }

        public Builder snapDivisor(Integer value) {
            this.snapDivisor = value;
            return this;
        }

        public Builder startTime(Double value) {
            this.startTime = value;
            return this;
        }

        public TimingTickSpanOptions build() {
            java.util.Objects.requireNonNull(endTime, "endTime");
            java.util.Objects.requireNonNull(snapDivisor, "snapDivisor");
            java.util.Objects.requireNonNull(startTime, "startTime");
            return new TimingTickSpanOptions(this);
        }
    }
}
