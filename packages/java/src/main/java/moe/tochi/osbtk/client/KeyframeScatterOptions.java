package moe.tochi.osbtk.client;

import moe.tochi.osbtk.model.Vector4;
import java.util.List;
import java.util.Map;

/**
 * Generate seeded scattered 3D points around a center with a spread.
 */
public final class KeyframeScatterOptions {
    /**
     * The point count.
     */
    public final Integer count;
    /**
     * The maximum corner.
     */
    public final Vector4 max;
    /**
     * The minimum corner.
     */
    public final Vector4 min;
    /**
     * The deterministic randomization seed.
     */
    public final Long seed;
    /**
     * The scatter spread.
     */
    public final Double spread;

    private KeyframeScatterOptions(Builder builder) {
        this.count = builder.count;
        this.max = builder.max;
        this.min = builder.min;
        this.seed = builder.seed;
        this.spread = builder.spread;
    }

    /**
     * Creates options for `KeyframeScatterOptions` with positional values.
     */
    public KeyframeScatterOptions() {
        this.count = null;
        this.max = null;
        this.min = null;
        this.seed = null;
        this.spread = null;
    }

    /**
     * Creates options for `KeyframeScatterOptions` with positional values.
     */
    public KeyframeScatterOptions(Integer count) {
        this.count = count;
        this.max = null;
        this.min = null;
        this.seed = null;
        this.spread = null;
    }

    /**
     * Creates options for `KeyframeScatterOptions` with positional values.
     */
    public KeyframeScatterOptions(Integer count, Vector4 max) {
        this.count = count;
        this.max = max;
        this.min = null;
        this.seed = null;
        this.spread = null;
    }

    /**
     * Creates options for `KeyframeScatterOptions` with positional values.
     */
    public KeyframeScatterOptions(Integer count, Vector4 max, Vector4 min) {
        this.count = count;
        this.max = max;
        this.min = min;
        this.seed = null;
        this.spread = null;
    }

    /**
     * Creates options for `KeyframeScatterOptions` with positional values.
     */
    public KeyframeScatterOptions(Integer count, Vector4 max, Vector4 min, Long seed) {
        this.count = count;
        this.max = max;
        this.min = min;
        this.seed = seed;
        this.spread = null;
    }

    /**
     * Creates options for `KeyframeScatterOptions` with positional values.
     */
    public KeyframeScatterOptions(Integer count, Vector4 max, Vector4 min, Long seed, Double spread) {
        this.count = count;
        this.max = max;
        this.min = min;
        this.seed = seed;
        this.spread = spread;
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
     * Builder for {@link KeyframeScatterOptions}.
     */
    public static final class Builder {
        private Integer count;
        private Vector4 max;
        private Vector4 min;
        private Long seed;
        private Double spread;

        /**
         * The point count.
         */
        public Builder count(Integer value) {
            this.count = value;
            return this;
        }

        /**
         * The maximum corner.
         */
        public Builder max(Vector4 value) {
            this.max = value;
            return this;
        }

        /**
         * The minimum corner.
         */
        public Builder min(Vector4 value) {
            this.min = value;
            return this;
        }

        /**
         * The deterministic randomization seed.
         */
        public Builder seed(Long value) {
            this.seed = value;
            return this;
        }

        /**
         * The scatter spread.
         */
        public Builder spread(Double value) {
            this.spread = value;
            return this;
        }

        /**
         * Builds the options.
         *
         * @return the built options
         */
        public KeyframeScatterOptions build() {
            return new KeyframeScatterOptions(this);
        }
    }
}
