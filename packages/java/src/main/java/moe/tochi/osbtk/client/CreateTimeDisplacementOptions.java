package moe.tochi.osbtk.client;

import java.util.List;
import java.util.Map;

/**
 * Request to create the `Time Displacement` Time effect.
 */
public final class CreateTimeDisplacementOptions {
    /**
     * Time Displacement Layer.
     */
    public final Integer displacementMapLayer;
    /**
     * Max Displacement Time (sec) [range -30..30].
     */
    public final Double maxDisplacementTime;
    /**
     * Stretch Map To Fit.
     */
    public final Boolean stretchMap;
    /**
     * Time Resolution (fps) [range 1..999].
     */
    public final Double timeResolution;

    private CreateTimeDisplacementOptions(Builder builder) {
        this.displacementMapLayer = builder.displacementMapLayer;
        this.maxDisplacementTime = builder.maxDisplacementTime;
        this.stretchMap = builder.stretchMap;
        this.timeResolution = builder.timeResolution;
    }

    /**
     * Creates options for `CreateTimeDisplacementOptions` with positional values.
     */
    public CreateTimeDisplacementOptions() {
        this.displacementMapLayer = null;
        this.maxDisplacementTime = null;
        this.stretchMap = null;
        this.timeResolution = null;
    }

    /**
     * Creates options for `CreateTimeDisplacementOptions` with positional values.
     */
    public CreateTimeDisplacementOptions(Integer displacementMapLayer) {
        this.displacementMapLayer = displacementMapLayer;
        this.maxDisplacementTime = null;
        this.stretchMap = null;
        this.timeResolution = null;
    }

    /**
     * Creates options for `CreateTimeDisplacementOptions` with positional values.
     */
    public CreateTimeDisplacementOptions(Integer displacementMapLayer, Double maxDisplacementTime) {
        this.displacementMapLayer = displacementMapLayer;
        this.maxDisplacementTime = maxDisplacementTime;
        this.stretchMap = null;
        this.timeResolution = null;
    }

    /**
     * Creates options for `CreateTimeDisplacementOptions` with positional values.
     */
    public CreateTimeDisplacementOptions(Integer displacementMapLayer, Double maxDisplacementTime, Double timeResolution) {
        this.displacementMapLayer = displacementMapLayer;
        this.maxDisplacementTime = maxDisplacementTime;
        this.stretchMap = null;
        this.timeResolution = timeResolution;
    }

    /**
     * Creates options for `CreateTimeDisplacementOptions` with positional values.
     */
    public CreateTimeDisplacementOptions(Integer displacementMapLayer, Double maxDisplacementTime, Double timeResolution, Boolean stretchMap) {
        this.displacementMapLayer = displacementMapLayer;
        this.maxDisplacementTime = maxDisplacementTime;
        this.stretchMap = stretchMap;
        this.timeResolution = timeResolution;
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
     * Builder for {@link CreateTimeDisplacementOptions}.
     */
    public static final class Builder {
        private Integer displacementMapLayer;
        private Double maxDisplacementTime;
        private Boolean stretchMap;
        private Double timeResolution;

        /**
         * Time Displacement Layer.
         */
        public Builder displacementMapLayer(Integer value) {
            this.displacementMapLayer = value;
            return this;
        }

        /**
         * Max Displacement Time (sec) [range -30..30].
         */
        public Builder maxDisplacementTime(Double value) {
            this.maxDisplacementTime = value;
            return this;
        }

        /**
         * Stretch Map To Fit.
         */
        public Builder stretchMap(Boolean value) {
            this.stretchMap = value;
            return this;
        }

        /**
         * Time Resolution (fps) [range 1..999].
         */
        public Builder timeResolution(Double value) {
            this.timeResolution = value;
            return this;
        }

        /**
         * Builds the options.
         *
         * @return the built options
         */
        public CreateTimeDisplacementOptions build() {
            return new CreateTimeDisplacementOptions(this);
        }
    }
}
