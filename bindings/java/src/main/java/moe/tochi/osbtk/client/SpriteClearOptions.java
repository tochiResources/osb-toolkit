package moe.tochi.osbtk.client;

import java.util.List;

/**
 * Clear all commands on a sprite, optionally within a time range.
 */
public final class SpriteClearOptions {
    /**
     * Split/trim overlapping commands at the cut boundaries (default `true`).
     */
    public final Boolean cleanCut;
    /**
     * The range start in milliseconds (unbounded when omitted).
     */
    public final Double fromTime;
    /**
     * The range end in milliseconds (unbounded when omitted).
     */
    public final Double toTime;

    private SpriteClearOptions(Builder builder) {
        this.cleanCut = builder.cleanCut;
        this.fromTime = builder.fromTime;
        this.toTime = builder.toTime;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static final class Builder {
        private Boolean cleanCut;
        private Double fromTime;
        private Double toTime;

        public Builder cleanCut(Boolean value) {
            this.cleanCut = value;
            return this;
        }

        public Builder fromTime(Double value) {
            this.fromTime = value;
            return this;
        }

        public Builder toTime(Double value) {
            this.toTime = value;
            return this;
        }

        public SpriteClearOptions build() {
            return new SpriteClearOptions(this);
        }
    }
}
