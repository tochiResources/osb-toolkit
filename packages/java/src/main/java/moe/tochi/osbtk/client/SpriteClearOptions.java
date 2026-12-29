package moe.tochi.osbtk.client;

import java.util.List;
import java.util.Map;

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

    /**
     * Creates options for `SpriteClearOptions` with positional values.
     */
    public SpriteClearOptions() {
        this.cleanCut = null;
        this.fromTime = null;
        this.toTime = null;
    }

    /**
     * Creates options for `SpriteClearOptions` with positional values.
     */
    public SpriteClearOptions(Boolean cleanCut) {
        this.cleanCut = cleanCut;
        this.fromTime = null;
        this.toTime = null;
    }

    /**
     * Creates options for `SpriteClearOptions` with positional values.
     */
    public SpriteClearOptions(Boolean cleanCut, Double fromTime) {
        this.cleanCut = cleanCut;
        this.fromTime = fromTime;
        this.toTime = null;
    }

    /**
     * Creates options for `SpriteClearOptions` with positional values.
     */
    public SpriteClearOptions(Boolean cleanCut, Double fromTime, Double toTime) {
        this.cleanCut = cleanCut;
        this.fromTime = fromTime;
        this.toTime = toTime;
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
     * Builder for {@link SpriteClearOptions}.
     */
    public static final class Builder {
        private Boolean cleanCut;
        private Double fromTime;
        private Double toTime;

        /**
         * Split/trim overlapping commands at the cut boundaries (default `true`).
         */
        public Builder cleanCut(Boolean value) {
            this.cleanCut = value;
            return this;
        }

        /**
         * The range start in milliseconds (unbounded when omitted).
         */
        public Builder fromTime(Double value) {
            this.fromTime = value;
            return this;
        }

        /**
         * The range end in milliseconds (unbounded when omitted).
         */
        public Builder toTime(Double value) {
            this.toTime = value;
            return this;
        }

        /**
         * Builds the options.
         *
         * @return the built options
         */
        public SpriteClearOptions build() {
            return new SpriteClearOptions(this);
        }
    }
}
